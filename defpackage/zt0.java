package defpackage;

import android.opengl.GLES20;

/* JADX INFO: loaded from: classes.dex */
public abstract class zt0 {
    public static final float[] a = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
    public static final float[] b = new float[57];

    static {
        float f = 0.0f;
        for (int i = -28; i <= 28; i++) {
            float f2 = i / 13.5f;
            float fExp = ((float) Math.exp((-0.5f) * f2 * f2)) * ((float) Math.cos((((double) i) * 1.5707963267948966d) / 29.0d));
            b[i + 28] = fExp;
            f += fExp;
        }
        int i2 = 0;
        while (true) {
            float[] fArr = b;
            if (i2 >= fArr.length) {
                return;
            }
            fArr[i2] = fArr[i2] / f;
            i2++;
        }
    }

    public static int a() {
        int iGlCreateShader = GLES20.glCreateShader(35633);
        GLES20.glShaderSource(iGlCreateShader, "attribute vec4 aPos;\nvarying vec2 vNdc;\nvoid main() {\n  gl_Position = aPos;\n  vNdc = aPos.xy;\n}\n");
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] == 0) {
            GLES20.glDeleteShader(iGlCreateShader);
            iGlCreateShader = 0;
        }
        int iGlCreateShader2 = GLES20.glCreateShader(35632);
        GLES20.glShaderSource(iGlCreateShader2, "#extension GL_OES_EGL_image_external : require\n#ifdef GL_FRAGMENT_PRECISION_HIGH\nprecision highp float;\n#else\nprecision mediump float;\n#endif\nvarying vec2 vNdc;\nuniform samplerExternalOES sTex;\nuniform mat4 uTexMatrix;\nuniform vec4 uEis2D;\nuniform vec2 uHalf;\nuniform vec2 uCropXY;\nuniform int uRotDeg;\nvoid main() {\n  // Map encoded buffer NDC into upright portrait camera space (exact match to RecorderPipe encRot90!)\n  vec2 up = vNdc;\n  if (uRotDeg == 90) { up = vec2(vNdc.y, -vNdc.x); }\n  else if (uRotDeg == 270) { up = vec2(-vNdc.y, vNdc.x); }\n  else if (uRotDeg == 180) { up = vec2(-vNdc.x, -vNdc.y); }\n  vec2 pCam = vec2(up.x * uHalf.x * uCropXY.x, -up.y * uHalf.y * uCropXY.y);\n  vec2 qCam = vec2(pCam.x * uEis2D.z - pCam.y * uEis2D.w, pCam.x * uEis2D.w + pCam.y * uEis2D.z) + uEis2D.xy;\n  vec2 qUp = vec2(qCam.x / max(uHalf.x, 1e-4), -qCam.y / max(uHalf.y, 1e-4));\n  // Inverse map stabilized upright NDC back into raw encoded buffer NDC\n  vec2 dstNdc = qUp;\n  if (uRotDeg == 90) { dstNdc = vec2(-qUp.y, qUp.x); }\n  else if (uRotDeg == 270) { dstNdc = vec2(qUp.y, -qUp.x); }\n  else if (uRotDeg == 180) { dstNdc = vec2(-qUp.x, -qUp.y); }\n  vec2 st = clamp(dstNdc * 0.5 + 0.5, 0.0, 1.0);\n  vec2 uv = (uTexMatrix * vec4(st, 0.0, 1.0)).xy;\n  gl_FragColor = vec4(texture2D(sTex, uv).rgb, 1.0);\n}\n");
        GLES20.glCompileShader(iGlCreateShader2);
        int[] iArr2 = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader2, 35713, iArr2, 0);
        if (iArr2[0] == 0) {
            GLES20.glDeleteShader(iGlCreateShader2);
            iGlCreateShader2 = 0;
        }
        if (iGlCreateShader == 0 || iGlCreateShader2 == 0) {
            return 0;
        }
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iGlCreateShader);
        GLES20.glAttachShader(iGlCreateProgram, iGlCreateShader2);
        GLES20.glLinkProgram(iGlCreateProgram);
        GLES20.glDeleteShader(iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader2);
        int[] iArr3 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr3, 0);
        if (iArr3[0] != 0) {
            return iGlCreateProgram;
        }
        GLES20.glDeleteProgram(iGlCreateProgram);
        return 0;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.getSVar()" because the return value of "jadx.core.dex.instructions.PhiInsn.getResult()" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:117)
        	at jadx.core.dex.visitors.InitCodeVariables.lambda$collectConnectedVars$0(InitCodeVariables.java:124)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:121)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public static boolean b(java.io.File r75, java.io.File r76, defpackage.q61 r77, defpackage.if0 r78) {
        /*
            Method dump skipped, instruction units count: 3578
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zt0.b(java.io.File, java.io.File, q61, if0):boolean");
    }
}
