/*
 * Eksekutor rencana lintasan efek pada GLES software (Mesa llvmpipe, EGL tanpa layar).
 * Penggunaan: gltest <berkas.plan> <masukan.raw> <keluaran.raw>
 * Berkas mentah = RGBA 8-bit premultiplied, baris pertama = tepi atas (t = 0), ukuran sesuai SIZE di rencana.
 * Meniru PreviewRenderer.drawWithFx: target per (tingkat resolusi, slot), tekstur LINEAR + CLAMP_TO_EDGE, kuad layar penuh
 * dengan PASS_VERTEX, uSize = ukuran keluaran, uTexel = 1/ukuran sumber, uOrig di unit 1.
 */
#define EGL_EGLEXT_PROTOTYPES
#define GL_GLES_PROTOTYPES 1
#include <EGL/egl.h>
#include <EGL/eglext.h>
#include <GLES2/gl2.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

typedef struct { GLuint tex, fbo; int w, h, used; } Target;
static Target targets[64];
static int W, H;
static char dir[512];
static struct { char name[256]; GLuint prog; } progs[256];
static int nprogs;
static GLuint vbo;

static int key(int shift, int slot) { return shift * 8 + slot; }

static char *slurp(const char *path) {
    FILE *f = fopen(path, "rb"); if (!f) { fprintf(stderr, "tak bisa buka %s\n", path); exit(3); }
    fseek(f, 0, SEEK_END); long n = ftell(f); fseek(f, 0, SEEK_SET);
    char *s = malloc(n + 1); if (fread(s, 1, n, f) != (size_t)n) exit(3); s[n] = 0; fclose(f); return s;
}

static GLuint compile(GLenum type, const char *src, const char *what) {
    GLuint s = glCreateShader(type); glShaderSource(s, 1, &src, NULL); glCompileShader(s);
    GLint ok; glGetShaderiv(s, GL_COMPILE_STATUS, &ok);
    if (!ok) { char log[2048]; glGetShaderInfoLog(s, sizeof log, NULL, log); fprintf(stderr, "GAGAL KOMPILASI %s:\n%s\n", what, log); exit(4); }
    return s;
}

static GLuint program(const char *fragfile) {
    for (int i = 0; i < nprogs; i++) if (!strcmp(progs[i].name, fragfile)) return progs[i].prog;
    char path[1024]; snprintf(path, sizeof path, "%s/pass.vert", dir);
    char *vs = slurp(path); snprintf(path, sizeof path, "%s/%s", dir, fragfile); char *fs = slurp(path);
    GLuint p = glCreateProgram();
    glAttachShader(p, compile(GL_VERTEX_SHADER, vs, "pass.vert")); glAttachShader(p, compile(GL_FRAGMENT_SHADER, fs, fragfile));
    glLinkProgram(p); GLint ok; glGetProgramiv(p, GL_LINK_STATUS, &ok);
    if (!ok) { char log[2048]; glGetProgramInfoLog(p, sizeof log, NULL, log); fprintf(stderr, "GAGAL LINK %s:\n%s\n", fragfile, log); exit(5); }
    strcpy(progs[nprogs].name, fragfile); progs[nprogs].prog = p; return progs[nprogs++].prog;
}

static Target *ensure(int shift, int slot, const unsigned char *data) {
    Target *t = &targets[key(shift, slot)];
    if (t->used) return t;
    t->w = (W + (1 << shift) - 1) >> shift; t->h = (H + (1 << shift) - 1) >> shift; if (t->w < 1) t->w = 1; if (t->h < 1) t->h = 1;
    unsigned char *junk = NULL;
    if (!data) { junk = malloc((size_t)t->w * t->h * 4); memset(junk, 0xCD, (size_t)t->w * t->h * 4); data = junk; } /* isi sampah: membaca buffer yang belum ditulis akan terlihat */
    glGenTextures(1, &t->tex); glBindTexture(GL_TEXTURE_2D, t->tex);
    glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_LINEAR); glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_LINEAR);
    glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE); glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
    glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA, t->w, t->h, 0, GL_RGBA, GL_UNSIGNED_BYTE, data);
    glGenFramebuffers(1, &t->fbo); glBindFramebuffer(GL_FRAMEBUFFER, t->fbo);
    glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, t->tex, 0);
    if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) { fprintf(stderr, "FBO tidak lengkap\n"); exit(6); }
    free(junk); t->used = 1; return t;
}

int main(int argc, char **argv) {
    if (argc < 4) { fprintf(stderr, "pakai: gltest plan in.raw out.raw\n"); return 1; }
    strncpy(dir, argv[1], sizeof dir - 1); char *slash = strrchr(dir, '/'); if (slash) *slash = 0; else strcpy(dir, ".");
    FILE *pf = fopen(argv[1], "r"); if (!pf) { fprintf(stderr, "tak bisa buka rencana\n"); return 2; }
    int finalSlot = 0, nsteps = 0;
    if (fscanf(pf, " SIZE %d %d", &W, &H) != 2 || fscanf(pf, " FINAL %d", &finalSlot) != 1 || fscanf(pf, " STEPS %d", &nsteps) != 1) { fprintf(stderr, "rencana rusak\n"); return 2; }

    PFNEGLGETPLATFORMDISPLAYEXTPROC getPD = (PFNEGLGETPLATFORMDISPLAYEXTPROC)eglGetProcAddress("eglGetPlatformDisplayEXT");
    EGLDisplay d = getPD(EGL_PLATFORM_SURFACELESS_MESA, EGL_DEFAULT_DISPLAY, NULL);
    EGLint maj, min; eglInitialize(d, &maj, &min); eglBindAPI(EGL_OPENGL_ES_API);
    EGLint ca[] = {EGL_RENDERABLE_TYPE, EGL_OPENGL_ES2_BIT, EGL_SURFACE_TYPE, 0, EGL_NONE}; EGLConfig cfg; EGLint n; eglChooseConfig(d, ca, &cfg, 1, &n);
    EGLint xa[] = {EGL_CONTEXT_CLIENT_VERSION, 2, EGL_NONE}; EGLContext c = eglCreateContext(d, cfg, EGL_NO_CONTEXT, xa);
    if (!eglMakeCurrent(d, EGL_NO_SURFACE, EGL_NO_SURFACE, c)) { fprintf(stderr, "makecurrent gagal\n"); return 2; }

    size_t bytes = (size_t)W * H * 4; unsigned char *in = malloc(bytes);
    FILE *fi = fopen(argv[2], "rb"); if (!fi || fread(in, 1, bytes, fi) != bytes) { fprintf(stderr, "masukan salah ukuran\n"); return 2; } fclose(fi);
    ensure(0, 0, in);
    float quad[8] = {-1, -1, 1, -1, -1, 1, 1, 1};
    glGenBuffers(1, &vbo); glBindBuffer(GL_ARRAY_BUFFER, vbo); glBufferData(GL_ARRAY_BUFFER, sizeof quad, quad, GL_STATIC_DRAW);
    glDisable(GL_BLEND); glDisable(GL_SCISSOR_TEST);

    for (int s = 0; s < nsteps; s++) {
        char file[256]; int ss, sl, ds, dl, os, nu;
        if (fscanf(pf, " STEP %255s %d %d %d %d %d %d", file, &ss, &sl, &ds, &dl, &os, &nu) != 7) { fprintf(stderr, "langkah rusak\n"); return 2; }
        Target *src = &targets[key(ss, sl)]; if (!src->used) { fprintf(stderr, "LANGKAH %d membaca buffer (%d,%d) yang belum pernah ditulis\n", s, ss, sl); return 7; }
        Target *dst = ensure(ds, dl, NULL);
        if (src == dst) { fprintf(stderr, "LANGKAH %d membaca dan menulis buffer yang sama\n", s); return 7; }
        if (os >= 0 && &targets[key(0, os)] == dst) { fprintf(stderr, "LANGKAH %d menimpa gambar asli\n", s); return 7; }
        GLuint p = program(file);
        glBindFramebuffer(GL_FRAMEBUFFER, dst->fbo); glViewport(0, 0, dst->w, dst->h); glUseProgram(p);
        glActiveTexture(GL_TEXTURE0); glBindTexture(GL_TEXTURE_2D, src->tex); glUniform1i(glGetUniformLocation(p, "uTex"), 0);
        if (os >= 0) { glActiveTexture(GL_TEXTURE1); glBindTexture(GL_TEXTURE_2D, targets[key(0, os)].tex); glUniform1i(glGetUniformLocation(p, "uOrig"), 1); glActiveTexture(GL_TEXTURE0); }
        glUniform2f(glGetUniformLocation(p, "uSize"), (float)dst->w, (float)dst->h);
        glUniform2f(glGetUniformLocation(p, "uTexel"), 1.0f / src->w, 1.0f / src->h);
        for (int u = 0; u < nu; u++) {
            char kind[4], name[128];
            if (fscanf(pf, " %3s %127s", kind, name) != 2) return 2;
            if (kind[0] == 'F') { float v; fscanf(pf, "%f", &v); glUniform1f(glGetUniformLocation(p, name), v); }
            else { float r, g, b, a; fscanf(pf, "%f %f %f %f", &r, &g, &b, &a); glUniform4f(glGetUniformLocation(p, name), r, g, b, a); }
        }
        GLint pos = glGetAttribLocation(p, "aPos"); glBindBuffer(GL_ARRAY_BUFFER, vbo);
        glVertexAttribPointer(pos, 2, GL_FLOAT, GL_FALSE, 0, 0); glEnableVertexAttribArray(pos);
        glDrawArrays(GL_TRIANGLE_STRIP, 0, 4); glDisableVertexAttribArray(pos);
        if (os >= 0) { glActiveTexture(GL_TEXTURE1); glBindTexture(GL_TEXTURE_2D, 0); glActiveTexture(GL_TEXTURE0); }
        GLenum err = glGetError(); if (err != GL_NO_ERROR) { fprintf(stderr, "GL error 0x%x pada langkah %d (%s)\n", err, s, file); return 8; }
    }
    Target *fin = &targets[key(0, finalSlot)]; if (!fin->used) { fprintf(stderr, "slot akhir kosong\n"); return 7; }
    glBindFramebuffer(GL_FRAMEBUFFER, fin->fbo); glFinish();
    unsigned char *out = malloc(bytes); glReadPixels(0, 0, W, H, GL_RGBA, GL_UNSIGNED_BYTE, out);
    FILE *fo = fopen(argv[3], "wb"); fwrite(out, 1, bytes, fo); fclose(fo);
    return 0;
}
