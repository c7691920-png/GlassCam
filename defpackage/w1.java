package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.hardware.camera2.CaptureResult;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Build;
import android.widget.Toast;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.b;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w1 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ w1(int i, Object obj, Object obj2) {
        this.d = i;
        this.e = obj;
        this.f = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0304  */
    /* JADX WARN: Code duplicated, block: B:106:0x035a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x035c A[Catch: all -> 0x0374, TRY_ENTER, TryCatch #10 {all -> 0x0374, blocks: (B:107:0x035c, B:109:0x0367, B:110:0x036a, B:112:0x036e, B:113:0x0371, B:117:0x0382, B:119:0x0386, B:121:0x0391, B:122:0x0394, B:124:0x0398), top: B:345:0x0358 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0367 A[Catch: all -> 0x0374, TryCatch #10 {all -> 0x0374, blocks: (B:107:0x035c, B:109:0x0367, B:110:0x036a, B:112:0x036e, B:113:0x0371, B:117:0x0382, B:119:0x0386, B:121:0x0391, B:122:0x0394, B:124:0x0398), top: B:345:0x0358 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x036e A[Catch: all -> 0x0374, TryCatch #10 {all -> 0x0374, blocks: (B:107:0x035c, B:109:0x0367, B:110:0x036a, B:112:0x036e, B:113:0x0371, B:117:0x0382, B:119:0x0386, B:121:0x0391, B:122:0x0394, B:124:0x0398), top: B:345:0x0358 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0378 A[Catch: all -> 0x04b8, TRY_ENTER, TRY_LEAVE, TryCatch #12 {all -> 0x04b8, blocks: (B:104:0x0352, B:115:0x0378, B:127:0x039e, B:129:0x03be), top: B:333:0x0352 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0382 A[Catch: all -> 0x0374, TRY_ENTER, TryCatch #10 {all -> 0x0374, blocks: (B:107:0x035c, B:109:0x0367, B:110:0x036a, B:112:0x036e, B:113:0x0371, B:117:0x0382, B:119:0x0386, B:121:0x0391, B:122:0x0394, B:124:0x0398), top: B:345:0x0358 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0386 A[Catch: all -> 0x0374, TryCatch #10 {all -> 0x0374, blocks: (B:107:0x035c, B:109:0x0367, B:110:0x036a, B:112:0x036e, B:113:0x0371, B:117:0x0382, B:119:0x0386, B:121:0x0391, B:122:0x0394, B:124:0x0398), top: B:345:0x0358 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0391 A[Catch: all -> 0x0374, TryCatch #10 {all -> 0x0374, blocks: (B:107:0x035c, B:109:0x0367, B:110:0x036a, B:112:0x036e, B:113:0x0371, B:117:0x0382, B:119:0x0386, B:121:0x0391, B:122:0x0394, B:124:0x0398), top: B:345:0x0358 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0398 A[Catch: all -> 0x0374, TRY_LEAVE, TryCatch #10 {all -> 0x0374, blocks: (B:107:0x035c, B:109:0x0367, B:110:0x036a, B:112:0x036e, B:113:0x0371, B:117:0x0382, B:119:0x0386, B:121:0x0391, B:122:0x0394, B:124:0x0398), top: B:345:0x0358 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x039c  */
    /* JADX WARN: Code duplicated, block: B:131:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:147:0x0411 A[Catch: all -> 0x04eb, PHI: r7 r8 r26
  0x0411: PHI (r7v15 android.opengl.EGLDisplay) = 
  (r7v14 android.opengl.EGLDisplay)
  (r7v30 android.opengl.EGLDisplay)
  (r7v30 android.opengl.EGLDisplay)
  (r7v30 android.opengl.EGLDisplay)
  (r7v30 android.opengl.EGLDisplay)
  (r7v30 android.opengl.EGLDisplay)
 binds: [B:209:0x04e7, B:202:0x04d1, B:193:0x04b6, B:169:0x0460, B:159:0x0443, B:146:0x040f] A[DONT_GENERATE, DONT_INLINE]
  0x0411: PHI (r8v10 android.opengl.EGLContext) = 
  (r8v9 android.opengl.EGLContext)
  (r8v8 android.opengl.EGLContext)
  (r8v33 android.opengl.EGLContext)
  (r8v33 android.opengl.EGLContext)
  (r8v33 android.opengl.EGLContext)
  (r8v33 android.opengl.EGLContext)
 binds: [B:209:0x04e7, B:202:0x04d1, B:193:0x04b6, B:169:0x0460, B:159:0x0443, B:146:0x040f] A[DONT_GENERATE, DONT_INLINE]
  0x0411: PHI (r26v4 java.lang.String) = 
  (r26v2 java.lang.String)
  (r26v7 java.lang.String)
  (r26v8 java.lang.String)
  (r26v8 java.lang.String)
  (r26v8 java.lang.String)
  (r26v8 java.lang.String)
 binds: [B:209:0x04e7, B:202:0x04d1, B:193:0x04b6, B:169:0x0460, B:159:0x0443, B:146:0x040f] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {all -> 0x04eb, blocks: (B:140:0x03fb, B:142:0x03ff, B:144:0x040a, B:145:0x040d, B:147:0x0411, B:148:0x0414, B:153:0x042f, B:155:0x0433, B:157:0x043e, B:158:0x0441, B:163:0x044c, B:165:0x0450, B:167:0x045b, B:168:0x045e, B:186:0x04a0, B:188:0x04a4, B:190:0x04af, B:191:0x04b2, B:203:0x04d3, B:205:0x04d7, B:207:0x04e2, B:208:0x04e5, B:195:0x04bb, B:197:0x04bf, B:199:0x04ca, B:200:0x04cd), top: B:333:0x0352 }] */
    /* JADX WARN: Code duplicated, block: B:197:0x04bf A[Catch: all -> 0x04eb, TryCatch #4 {all -> 0x04eb, blocks: (B:140:0x03fb, B:142:0x03ff, B:144:0x040a, B:145:0x040d, B:147:0x0411, B:148:0x0414, B:153:0x042f, B:155:0x0433, B:157:0x043e, B:158:0x0441, B:163:0x044c, B:165:0x0450, B:167:0x045b, B:168:0x045e, B:186:0x04a0, B:188:0x04a4, B:190:0x04af, B:191:0x04b2, B:203:0x04d3, B:205:0x04d7, B:207:0x04e2, B:208:0x04e5, B:195:0x04bb, B:197:0x04bf, B:199:0x04ca, B:200:0x04cd), top: B:333:0x0352 }] */
    /* JADX WARN: Code duplicated, block: B:199:0x04ca A[Catch: all -> 0x04eb, TryCatch #4 {all -> 0x04eb, blocks: (B:140:0x03fb, B:142:0x03ff, B:144:0x040a, B:145:0x040d, B:147:0x0411, B:148:0x0414, B:153:0x042f, B:155:0x0433, B:157:0x043e, B:158:0x0441, B:163:0x044c, B:165:0x0450, B:167:0x045b, B:168:0x045e, B:186:0x04a0, B:188:0x04a4, B:190:0x04af, B:191:0x04b2, B:203:0x04d3, B:205:0x04d7, B:207:0x04e2, B:208:0x04e5, B:195:0x04bb, B:197:0x04bf, B:199:0x04ca, B:200:0x04cd), top: B:333:0x0352 }] */
    /* JADX WARN: Code duplicated, block: B:202:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:214:0x0508  */
    /* JADX WARN: Code duplicated, block: B:217:0x0517 A[LOOP:2: B:212:0x0504->B:217:0x0517, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:221:0x0523  */
    /* JADX WARN: Code duplicated, block: B:223:0x0527  */
    /* JADX WARN: Code duplicated, block: B:225:0x052b  */
    /* JADX WARN: Code duplicated, block: B:226:0x052d  */
    /* JADX WARN: Code duplicated, block: B:229:0x0541  */
    /* JADX WARN: Code duplicated, block: B:230:0x0555  */
    /* JADX WARN: Code duplicated, block: B:233:0x057d  */
    /* JADX WARN: Code duplicated, block: B:234:0x0580 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:235:0x0582  */
    /* JADX WARN: Code duplicated, block: B:236:0x0585  */
    /* JADX WARN: Code duplicated, block: B:239:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:240:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:246:0x05da  */
    /* JADX WARN: Code duplicated, block: B:249:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:250:0x05e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:251:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:252:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:255:0x0618  */
    /* JADX WARN: Code duplicated, block: B:256:0x0629  */
    /* JADX WARN: Code duplicated, block: B:258:0x0641  */
    /* JADX WARN: Code duplicated, block: B:260:0x0647  */
    /* JADX WARN: Code duplicated, block: B:261:0x064c  */
    /* JADX WARN: Code duplicated, block: B:264:0x0652  */
    /* JADX WARN: Code duplicated, block: B:265:0x0663  */
    /* JADX WARN: Code duplicated, block: B:267:0x06a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:268:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:269:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:272:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:273:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:276:0x06f2  */
    /* JADX WARN: Code duplicated, block: B:277:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:280:0x070b  */
    /* JADX WARN: Code duplicated, block: B:281:0x070e  */
    /* JADX WARN: Code duplicated, block: B:283:0x0711  */
    /* JADX WARN: Code duplicated, block: B:284:0x0714  */
    /* JADX WARN: Code duplicated, block: B:291:0x075d  */
    /* JADX WARN: Code duplicated, block: B:297:0x0769  */
    /* JADX WARN: Code duplicated, block: B:300:0x076e  */
    /* JADX WARN: Code duplicated, block: B:301:0x0778  */
    /* JADX WARN: Code duplicated, block: B:303:0x0780  */
    /* JADX WARN: Code duplicated, block: B:304:0x0787  */
    /* JADX WARN: Code duplicated, block: B:307:0x078e  */
    /* JADX WARN: Code duplicated, block: B:309:0x0796 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:310:0x0798  */
    /* JADX WARN: Code duplicated, block: B:311:0x079f  */
    /* JADX WARN: Code duplicated, block: B:361:0x051a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:362:0x0515 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:99:0x02fb  */
    /* JADX WARN: Instruction removed from duplicated block: B:229:0x0541, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:268:0x06a9, please report this as an issue */
    private final void a() {
        String strTrim;
        String str;
        String str2;
        String str3;
        long j;
        String str4;
        double d;
        EGLDisplay eGLDisplayEglGetDisplay;
        EGLContext eGLContextEglCreateContext;
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        String str5;
        String[] strArr;
        int i;
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        Matcher matcher;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        StringBuilder sb;
        SensorManager sensorManager;
        Sensor defaultSensor;
        Sensor defaultSensor2;
        Sensor defaultSensor3;
        Sensor defaultSensor4;
        String name;
        String name2;
        int i3;
        String str12;
        char c;
        String string;
        int minDelay;
        float f;
        String str13;
        int[] iArr;
        int[] iArr2;
        int i4;
        boolean z4;
        int i5;
        boolean z5;
        long j2;
        long j3;
        String str14;
        EGLDisplay eGLDisplay;
        int[] iArr3;
        EGLConfig[] eGLConfigArr;
        int[] iArr4;
        ActivityManager activityManager;
        boolean z6;
        Context context = (Context) this.e;
        yn ynVar = new yn();
        ynVar.a = "-";
        ynVar.b = "-";
        ynVar.c = 0;
        ynVar.d = 0L;
        ynVar.e = "-";
        ynVar.f = 0.0d;
        ynVar.g = false;
        ynVar.h = "Unknown";
        ynVar.i = "Unknown";
        ynVar.j = "Unknown";
        ynVar.k = "OpenGL ES";
        ynVar.l = 0;
        ynVar.m = false;
        ynVar.n = "Tidak ada";
        ynVar.o = 0.0f;
        ynVar.p = 3;
        ynVar.q = false;
        ynVar.r = 1920;
        ynVar.s = 1080;
        ynVar.t = 0;
        ynVar.u = false;
        ynVar.v = false;
        ynVar.w = false;
        ynVar.x = false;
        ynVar.y = "STANDARD";
        ynVar.z = 1;
        ynVar.A = 0;
        ynVar.B = 0;
        ynVar.C = 100;
        ynVar.D = 16;
        ynVar.E = 10;
        ynVar.F = 1080;
        ynVar.G = 4;
        ynVar.H = Long.MAX_VALUE;
        ynVar.I = "";
        ynVar.J = "Memeriksa SoC & RAM...";
        ynVar.K = "Memeriksa OpenGL & OpenCL...";
        ynVar.L = "Memeriksa Gyro & akselerometer...";
        ynVar.M = "Memindai HAL kamera & codec...";
        ynVar.N = "Menunggu hasil inspeksi...";
        ynVar.O = "";
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder("[1] SISTEM, SoC & MEMORI\n• Perangkat : ");
        sb3.append(Build.MANUFACTURER + " " + Build.MODEL);
        sb3.append(" (");
        sb3.append(Build.DEVICE);
        sb3.append(")\n• Android   : ");
        sb3.append(Build.VERSION.RELEASE);
        sb3.append(" (API ");
        int i6 = Build.VERSION.SDK_INT;
        sb3.append(i6);
        sb3.append(")");
        String str15 = Build.VERSION.SECURITY_PATCH;
        if (str15 != null) {
            sb3.append(" · Patch ");
            sb3.append(str15);
        }
        sb3.append('\n');
        String strP = Build.HARDWARE;
        if (i6 < 31 || Build.SOC_MODEL == null || Build.SOC_MODEL.isEmpty()) {
            ynVar.b = strP;
        } else {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(Build.SOC_MANUFACTURER);
            sb4.append(" ");
            sb4.append(Build.SOC_MODEL);
            sb4.append(" (");
            strP = z1.p(sb4, Build.BOARD, ")");
            ynVar.b = Build.SOC_MODEL;
        }
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"));
                                while (true) {
                                    try {
                                        String line = bufferedReader.readLine();
                                        if (line == null) {
                                            bufferedReader.close();
                                            strTrim = "";
                                            break;
                                        } else if (line.startsWith("Hardware") || line.startsWith("model name")) {
                                            int iIndexOf = line.indexOf(58);
                                            if (iIndexOf >= 0) {
                                                strTrim = line.substring(iIndexOf + 1).trim();
                                                bufferedReader.close();
                                                break;
                                            }
                                            strTrim = "";
                                            break;
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            bufferedReader.close();
                                            throw th;
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                            throw th;
                                        }
                                    }
                                }
                                while (true) {
                                    if (i < 10) {
                                        z = false;
                                        break;
                                    } else {
                                        if (new File(strArr[i]).exists()) {
                                            z = true;
                                            break;
                                        }
                                        i++;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                            if (activityManager != null) {
                                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                                activityManager.getMemoryInfo(memoryInfo);
                                ynVar.f = memoryInfo.totalMem / 1.073741824E9d;
                                if (!activityManager.isLowRamDevice()) {
                                    long j4 = memoryInfo.totalMem;
                                    z6 = j4 > 0 && j4 <= 4500000000L;
                                }
                                ynVar.g = z6;
                                str = " (";
                                str2 = ")";
                                try {
                                    str3 = "";
                                    try {
                                        ynVar.e = String.format(Locale.US, "%.2f GB (Tersedia %.2f GB)", Double.valueOf(ynVar.f), Double.valueOf(memoryInfo.availMem / 1.073741824E9d));
                                        sb3.append("• RAM       : ");
                                        sb3.append(ynVar.e);
                                        sb3.append(" · Heap ");
                                        sb3.append(activityManager.getLargeMemoryClass());
                                        sb3.append(" MB");
                                        sb3.append(ynVar.g ? " [Profil Hemat RAM]" : " [Profil High-RAM]");
                                        sb3.append('\n');
                                        while (true) {
                                            if (i < 10) {
                                                z = false;
                                                break;
                                            } else {
                                                if (new File(strArr[i]).exists()) {
                                                    z = true;
                                                    break;
                                                }
                                                i++;
                                            }
                                        }
                                    } catch (Exception unused2) {
                                    }
                                } catch (Exception unused3) {
                                    str3 = "";
                                }
                                j = ynVar.d;
                                if (j > 0) {
                                    str4 = String.format(Locale.US, " @ %.1f GHz", Double.valueOf(j / 1000000.0d));
                                } else {
                                    str4 = str3;
                                }
                                d = ynVar.f;
                                if (d > 0.0d) {
                                    String.format(Locale.US, "%.1f GB RAM", Double.valueOf(d));
                                }
                                StringBuilder sb5 = new StringBuilder();
                                sb5.append(ynVar.b);
                                sb5.append(" · ");
                                z1.w(sb5, ynVar.c, " Core", str4, " · Android ");
                                sb5.append(Build.VERSION.RELEASE);
                                ynVar.J = sb5.toString();
                                sb2.append(sb3.toString());
                                sb2.append('\n');
                                zn.e(220L);
                                StringBuilder sb6 = new StringBuilder("[2] GPU, OPENGL ES & AKSELERASI\n");
                                eGLDisplayEglGetDisplay = EGL14.EGL_NO_DISPLAY;
                                eGLContextEglCreateContext = EGL14.EGL_NO_CONTEXT;
                                eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
                                eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
                                eGLDisplay = EGL14.EGL_NO_DISPLAY;
                                if (eGLDisplayEglGetDisplay == eGLDisplay) {
                                    if (eGLDisplayEglGetDisplay != eGLDisplay) {
                                        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                                        EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
                                        if (eGLSurfaceEglCreatePbufferSurface != EGL14.EGL_NO_SURFACE) {
                                            EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                        }
                                        if (eGLContextEglCreateContext != EGL14.EGL_NO_CONTEXT) {
                                            EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                        }
                                        EGL14.eglReleaseThread();
                                    }
                                    str5 = "OpenGL ES";
                                } else {
                                    iArr3 = new int[2];
                                    if (EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr3, 0, iArr3, 1)) {
                                        eGLConfigArr = new EGLConfig[1];
                                        iArr4 = new int[1];
                                        if (EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12352, 4, 12339, 1, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12344}, 0, eGLConfigArr, 0, 1, iArr4, 0) || iArr4[0] <= 0) {
                                            str5 = "OpenGL ES";
                                            if (eGLDisplayEglGetDisplay != EGL14.EGL_NO_DISPLAY) {
                                                EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
                                                EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface2, eGLSurface2, EGL14.EGL_NO_CONTEXT);
                                                if (eGLSurfaceEglCreatePbufferSurface != EGL14.EGL_NO_SURFACE) {
                                                    EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                                }
                                                if (eGLContextEglCreateContext != EGL14.EGL_NO_CONTEXT) {
                                                    EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                                }
                                                EGL14.eglReleaseThread();
                                            }
                                        } else {
                                            str5 = "OpenGL ES";
                                            try {
                                                eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 3, 12344}, 0);
                                                if (eGLContextEglCreateContext == EGL14.EGL_NO_CONTEXT || EGL14.eglGetError() != 12288) {
                                                    eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
                                                }
                                                if (eGLContextEglCreateContext != EGL14.EGL_NO_CONTEXT) {
                                                    eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfigArr[0], new int[]{12375, 1, 12374, 1, 12344}, 0);
                                                    if (eGLSurfaceEglCreatePbufferSurface == EGL14.EGL_NO_SURFACE) {
                                                        if (eGLDisplayEglGetDisplay != EGL14.EGL_NO_DISPLAY) {
                                                            EGLSurface eGLSurface3 = EGL14.EGL_NO_SURFACE;
                                                            EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface3, eGLSurface3, EGL14.EGL_NO_CONTEXT);
                                                            if (eGLSurfaceEglCreatePbufferSurface != EGL14.EGL_NO_SURFACE) {
                                                                EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                                            }
                                                            if (eGLContextEglCreateContext != EGL14.EGL_NO_CONTEXT) {
                                                                EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                                            }
                                                            EGL14.eglReleaseThread();
                                                        }
                                                    } else if (EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext)) {
                                                        String strGlGetString = GLES20.glGetString(7937);
                                                        String strGlGetString2 = GLES20.glGetString(7936);
                                                        String strGlGetString3 = GLES20.glGetString(7938);
                                                        if (strGlGetString != null && !strGlGetString.isEmpty()) {
                                                            ynVar.h = strGlGetString;
                                                        }
                                                        if (strGlGetString2 != null && !strGlGetString2.isEmpty()) {
                                                            ynVar.i = strGlGetString2;
                                                        }
                                                        if (strGlGetString3 != null && !strGlGetString3.isEmpty()) {
                                                            ynVar.j = strGlGetString3;
                                                        }
                                                        int[] iArr5 = new int[1];
                                                        GLES20.glGetIntegerv(3379, iArr5, 0);
                                                        ynVar.l = iArr5[0];
                                                        if (eGLDisplayEglGetDisplay != EGL14.EGL_NO_DISPLAY) {
                                                            EGLSurface eGLSurface4 = EGL14.EGL_NO_SURFACE;
                                                            EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface4, eGLSurface4, EGL14.EGL_NO_CONTEXT);
                                                            if (eGLSurfaceEglCreatePbufferSurface != EGL14.EGL_NO_SURFACE) {
                                                                EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                                            }
                                                            if (eGLContextEglCreateContext != EGL14.EGL_NO_CONTEXT) {
                                                                EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                                            }
                                                            EGL14.eglReleaseThread();
                                                        }
                                                    } else if (eGLDisplayEglGetDisplay != EGL14.EGL_NO_DISPLAY) {
                                                        EGLSurface eGLSurface5 = EGL14.EGL_NO_SURFACE;
                                                        EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface5, eGLSurface5, EGL14.EGL_NO_CONTEXT);
                                                        if (eGLSurfaceEglCreatePbufferSurface != EGL14.EGL_NO_SURFACE) {
                                                            EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                                        }
                                                        if (eGLContextEglCreateContext != EGL14.EGL_NO_CONTEXT) {
                                                            EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                                        }
                                                        EGL14.eglReleaseThread();
                                                    }
                                                } else if (eGLDisplayEglGetDisplay != EGL14.EGL_NO_DISPLAY) {
                                                    EGLSurface eGLSurface6 = EGL14.EGL_NO_SURFACE;
                                                    EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface6, eGLSurface6, EGL14.EGL_NO_CONTEXT);
                                                    if (eGLSurfaceEglCreatePbufferSurface != EGL14.EGL_NO_SURFACE) {
                                                        EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                                    }
                                                    if (eGLContextEglCreateContext != EGL14.EGL_NO_CONTEXT) {
                                                        EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                                    }
                                                    EGL14.eglReleaseThread();
                                                }
                                            } catch (Throwable unused4) {
                                                if (eGLDisplayEglGetDisplay != EGL14.EGL_NO_DISPLAY) {
                                                    EGLSurface eGLSurface7 = EGL14.EGL_NO_SURFACE;
                                                    EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface7, eGLSurface7, EGL14.EGL_NO_CONTEXT);
                                                    if (eGLSurfaceEglCreatePbufferSurface != EGL14.EGL_NO_SURFACE) {
                                                        EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                                    }
                                                    if (eGLContextEglCreateContext != EGL14.EGL_NO_CONTEXT) {
                                                        EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                                    }
                                                    EGL14.eglReleaseThread();
                                                }
                                            }
                                        }
                                    } else {
                                        if (eGLDisplayEglGetDisplay != EGL14.EGL_NO_DISPLAY) {
                                            EGLSurface eGLSurface8 = EGL14.EGL_NO_SURFACE;
                                            EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface8, eGLSurface8, EGL14.EGL_NO_CONTEXT);
                                            if (eGLSurfaceEglCreatePbufferSurface != EGL14.EGL_NO_SURFACE) {
                                                EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                            }
                                            if (eGLContextEglCreateContext != EGL14.EGL_NO_CONTEXT) {
                                                EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                            }
                                            EGL14.eglReleaseThread();
                                        }
                                        str5 = "OpenGL ES";
                                    }
                                }
                                strArr = new String[]{"/vendor/lib64/libOpenCL.so", "/vendor/lib64/libOpenCL-pixel.so", "/vendor/lib64/libOpenCL-mali.so", "/vendor/lib64/egl/libGLES_mali.so", "/vendor/lib64/libPVROCL.so", "/system/vendor/lib64/libOpenCL.so", "/system/vendor/lib64/egl/libGLES_mali.so", "/vendor/lib/libOpenCL.so", "/vendor/lib/libOpenCL-mali.so", "/vendor/lib/egl/libGLES_mali.so"};
                                i = 0;
                                ynVar.m = z;
                                i2 = Build.VERSION.SDK_INT;
                                if (i2 >= 33) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (i2 >= 31) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                matcher = Pattern.compile("OpenGL\\s+ES\\s+([0-9]+\\.[0-9]+)", 2).matcher(ynVar.j);
                                if (matcher.find()) {
                                    str6 = "GLES " + matcher.group(1);
                                } else {
                                    str6 = str5;
                                }
                                ynVar.k = str6;
                                StringBuilder sb7 = new StringBuilder();
                                sb7.append(ynVar.h.replace("(TM)", str3).replace("  ", " ").trim());
                                sb7.append(" · ");
                                sb7.append(ynVar.k);
                                if (z2) {
                                    str7 = " · AGSL";
                                } else if (z3) {
                                    str7 = " · RenderFX";
                                } else {
                                    str7 = " · GL2";
                                }
                                sb7.append(str7);
                                ynVar.K = sb7.toString();
                                sb6.append("• GPU       : ");
                                sb6.append(ynVar.h);
                                str8 = str;
                                sb6.append(str8);
                                sb6.append(ynVar.i);
                                sb6.append(")\n• OpenGL    : ");
                                sb6.append(ynVar.j);
                                sb6.append(" · MaxTex ");
                                sb6.append(ynVar.l);
                                sb6.append("px\n• OpenCL    : ");
                                if (ynVar.m) {
                                    str10 = "Tersedia (libOpenCL / Mali OpenCL untuk TFLite GPU FP16)";
                                } else {
                                    str9 = ynVar.j;
                                    if (!str9.contains("3.1") || str9.contains("3.2")) {
                                        str10 = "Tidak terekspos langsung (Fallback GLES 3.1 Compute / XNNPACK)";
                                    } else {
                                        str10 = "Tidak terdeteksi (CPU XNNPACK)";
                                    }
                                }
                                sb6.append(str10);
                                sb6.append("\n• UI Glass  : ");
                                if (z2) {
                                    str11 = "AGSL RuntimeShader Penuh (API 33+)";
                                } else if (z3) {
                                    str11 = "RenderEffect Blur (API 31-32)";
                                } else {
                                    str11 = "GLES LiquidGlass Fallback (API 26-30)";
                                }
                                sb6.append(str11);
                                sb6.append('\n');
                                sb2.append(sb6.toString());
                                sb2.append('\n');
                                zn.e(240L);
                                sb = new StringBuilder("[3] SENSOR & STABILISASI GYRO\n");
                                sensorManager = (SensorManager) context.getSystemService("sensor");
                                if (sensorManager == null) {
                                    ynVar.L = "Sensor gerak tidak tersedia";
                                    sb.append("• SensorManager tidak tersedia\n");
                                    string = sb.toString();
                                    c = '\n';
                                } else {
                                    defaultSensor = sensorManager.getDefaultSensor(4);
                                    defaultSensor2 = sensorManager.getDefaultSensor(1);
                                    defaultSensor3 = sensorManager.getDefaultSensor(15);
                                    defaultSensor4 = sensorManager.getDefaultSensor(9);
                                    if (defaultSensor != null) {
                                        minDelay = defaultSensor.getMinDelay();
                                        if (minDelay > 0) {
                                            f = (float) (1000000.0d / ((double) minDelay));
                                        } else {
                                            f = 100.0f;
                                        }
                                        ynVar.o = f;
                                        if (minDelay > 0) {
                                            str13 = String.format(Locale.US, "%.0f Hz max", Float.valueOf(f));
                                        } else {
                                            str13 = "Active";
                                        }
                                        ynVar.n = defaultSensor.getName() + str8 + defaultSensor.getVendor() + ", " + str13 + str2;
                                        ynVar.p = 1;
                                        String.format(Locale.US, "TIER 1 · %.0fHz", Float.valueOf(ynVar.o));
                                        ynVar.L = "Gyroscope aktif · Horizon Lock 360° & Soft EIS siap";
                                    } else if (defaultSensor3 != null) {
                                        ynVar.n = "RotationVector Fallback: " + defaultSensor3.getName();
                                        ynVar.p = 2;
                                        ynVar.L = "Rotation Vector · Horizon Lock 360° OS Fusion";
                                    } else {
                                        ynVar.n = "Accel/Gravity Only (Tanpa Gyro Hardware)";
                                        ynVar.p = 3;
                                        ynVar.L = "Tanpa Gyro Hardware · Horizon Leveling via Gravity";
                                    }
                                    sb.append("• Gyroscope : ");
                                    sb.append(ynVar.n);
                                    sb.append("\n• Accel     : ");
                                    if (defaultSensor2 != null) {
                                        name = defaultSensor2.getName();
                                    } else {
                                        name = "Tidak ada";
                                    }
                                    sb.append(name);
                                    sb.append("\n• Gravity   : ");
                                    if (defaultSensor4 != null) {
                                        name2 = defaultSensor4.getName();
                                    } else {
                                        name2 = "Virtual/Fallback";
                                    }
                                    sb.append(name2);
                                    sb.append("\n• Horizon   : Tier ");
                                    sb.append(ynVar.p);
                                    i3 = ynVar.p;
                                    if (i3 == 1) {
                                        str12 = " (Gyro+Acc Mahony 360° Lock)";
                                    } else if (i3 == 2) {
                                        str12 = " (OS Quaternion 360° Lock)";
                                    } else {
                                        str12 = " (Gravity Tilt Fallback)";
                                    }
                                    sb.append(str12);
                                    c = '\n';
                                    sb.append('\n');
                                    string = sb.toString();
                                }
                                sb2.append(string);
                                sb2.append(c);
                                zn.e(220L);
                                StringBuilder sb8 = new StringBuilder("[4] HARDWARE VIDEO & AUDIO CODEC\n• H.264 AVC : ");
                                iArr = new int[]{0, 0};
                                String strC = zn.c("video/avc", iArr);
                                iArr2 = new int[]{0, 0};
                                String strC2 = zn.c("video/hevc", iArr2);
                                String strC3 = zn.c("audio/mp4a-latm", null);
                                i4 = iArr[0];
                                if (i4 > 0 || iArr[1] <= 0) {
                                    z4 = false;
                                } else {
                                    z4 = true;
                                }
                                i5 = iArr2[0];
                                if (i5 > 0 || iArr2[1] <= 0) {
                                    z5 = false;
                                } else {
                                    z5 = true;
                                }
                                ynVar.q = z5;
                                if (z4) {
                                    j2 = ((long) iArr[1]) * ((long) i4);
                                } else {
                                    j2 = 0;
                                }
                                if (z5) {
                                    j3 = ((long) iArr2[1]) * ((long) i5);
                                } else {
                                    j3 = 0;
                                }
                                if (j3 > j2) {
                                    ynVar.r = i5;
                                    ynVar.s = iArr2[1];
                                } else if (z4) {
                                    ynVar.r = i4;
                                    ynVar.s = iArr[1];
                                } else {
                                    ynVar.r = 1920;
                                    ynVar.s = 1080;
                                }
                                sb8.append(strC);
                                sb8.append("\n• H.265 HEVC: ");
                                sb8.append(strC2);
                                sb8.append("\n• Audio AAC : ");
                                sb8.append(strC3);
                                sb8.append('\n');
                                sb2.append(sb8.toString());
                                sb2.append('\n');
                                zn.e(200L);
                                sb2.append(zn.d(context, ynVar));
                                sb2.append('\n');
                                zn.e(260L);
                                sb2.append(zn.b(context, ynVar));
                                StringBuilder sb9 = new StringBuilder();
                                str14 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                                sb9.append("=== SMOOTHCAM v" + str14 + " DEEP HARDWARE AUDIT ===\n\n");
                                sb9.append(sb2.toString());
                                ynVar.O = sb9.toString();
                                p7 p7Var = (p7) this.f;
                                zn.e(200L);
                                ((b) p7Var.c).g.post(new y1((yn[]) p7Var.a, ynVar, (ob) p7Var.b, 12));
                            }
                            str = " (";
                            str2 = ")";
                            if (eGLDisplayEglGetDisplay == eGLDisplay) {
                                if (eGLDisplayEglGetDisplay != eGLDisplay) {
                                    EGLSurface eGLSurface9 = EGL14.EGL_NO_SURFACE;
                                    EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface9, eGLSurface9, EGL14.EGL_NO_CONTEXT);
                                    if (eGLSurfaceEglCreatePbufferSurface != EGL14.EGL_NO_SURFACE) {
                                        EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                    }
                                    if (eGLContextEglCreateContext != EGL14.EGL_NO_CONTEXT) {
                                        EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                    }
                                    EGL14.eglReleaseThread();
                                }
                                str5 = "OpenGL ES";
                            } else {
                                iArr3 = new int[2];
                                if (EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr3, 0, iArr3, 1)) {
                                    if (eGLDisplayEglGetDisplay != EGL14.EGL_NO_DISPLAY) {
                                        EGLSurface eGLSurface10 = EGL14.EGL_NO_SURFACE;
                                        EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface10, eGLSurface10, EGL14.EGL_NO_CONTEXT);
                                        if (eGLSurfaceEglCreatePbufferSurface != EGL14.EGL_NO_SURFACE) {
                                            EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                        }
                                        if (eGLContextEglCreateContext != EGL14.EGL_NO_CONTEXT) {
                                            EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                        }
                                        EGL14.eglReleaseThread();
                                    }
                                    str5 = "OpenGL ES";
                                } else {
                                    eGLConfigArr = new EGLConfig[1];
                                    iArr4 = new int[1];
                                    if (EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12352, 4, 12339, 1, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12344}, 0, eGLConfigArr, 0, 1, iArr4, 0)) {
                                        str5 = "OpenGL ES";
                                        if (eGLDisplayEglGetDisplay != EGL14.EGL_NO_DISPLAY) {
                                            EGLSurface eGLSurface11 = EGL14.EGL_NO_SURFACE;
                                            EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface11, eGLSurface11, EGL14.EGL_NO_CONTEXT);
                                            if (eGLSurfaceEglCreatePbufferSurface != EGL14.EGL_NO_SURFACE) {
                                                EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                            }
                                            if (eGLContextEglCreateContext != EGL14.EGL_NO_CONTEXT) {
                                                EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                            }
                                            EGL14.eglReleaseThread();
                                        }
                                    } else {
                                        str5 = "OpenGL ES";
                                        if (eGLDisplayEglGetDisplay != EGL14.EGL_NO_DISPLAY) {
                                            EGLSurface eGLSurface12 = EGL14.EGL_NO_SURFACE;
                                            EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface12, eGLSurface12, EGL14.EGL_NO_CONTEXT);
                                            if (eGLSurfaceEglCreatePbufferSurface != EGL14.EGL_NO_SURFACE) {
                                                EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                            }
                                            if (eGLContextEglCreateContext != EGL14.EGL_NO_CONTEXT) {
                                                EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                            }
                                            EGL14.eglReleaseThread();
                                        }
                                    }
                                }
                            }
                        } catch (Throwable unused5) {
                        }
                        eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
                        eGLDisplay = EGL14.EGL_NO_DISPLAY;
                    } catch (Throwable unused6) {
                        str5 = "OpenGL ES";
                    }
                } catch (Throwable unused7) {
                }
                str14 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (Exception unused8) {
                str14 = "6.0 Alpha";
            }
            activityManager = (ActivityManager) context.getSystemService("activity");
        } catch (Exception unused9) {
        }
        if (!strTrim.isEmpty() && !strP.contains(strTrim)) {
            strP = strP + " / " + strTrim;
        }
        ynVar.a = strP;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        ynVar.c = iAvailableProcessors;
        int i7 = 1;
        int i8 = 0;
        long j5 = 0;
        while (i8 < Math.min(16, Math.max(i7, iAvailableProcessors))) {
            int i9 = iAvailableProcessors;
            File file = new File(z1.m("/sys/devices/system/cpu/cpu", i8, "/cpufreq/cpuinfo_max_freq"));
            if (file.exists()) {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                    try {
                        String line2 = bufferedReader2.readLine();
                        if (line2 != null) {
                            long j6 = Long.parseLong(line2.trim());
                            if (j6 > j5) {
                                j5 = j6;
                            }
                        }
                        bufferedReader2.close();
                    } catch (Throwable th3) {
                        try {
                            bufferedReader2.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                } catch (Exception unused10) {
                }
            }
            i8++;
            i7 = 1;
            iAvailableProcessors = i9;
        }
        ynVar.d = j5;
        String[] strArr2 = Build.SUPPORTED_ABIS;
        String string2 = strArr2 != null ? Arrays.toString(strArr2) : "-";
        sb3.append("• SoC / CPU : ");
        sb3.append(ynVar.a);
        sb3.append(" · ");
        sb3.append(ynVar.c);
        sb3.append(" Core");
        long j7 = ynVar.d;
        if (j7 > 0) {
            sb3.append(String.format(Locale.US, " @ %.2f GHz", Double.valueOf(j7 / 1000000.0d)));
        }
        sb3.append("\n• ABI       : ");
        sb3.append(string2);
        sb3.append('\n');
        str3 = "";
        j = ynVar.d;
        if (j > 0) {
            str4 = String.format(Locale.US, " @ %.1f GHz", Double.valueOf(j / 1000000.0d));
        } else {
            str4 = str3;
        }
        d = ynVar.f;
        if (d > 0.0d) {
            String.format(Locale.US, "%.1f GB RAM", Double.valueOf(d));
        }
        StringBuilder sb10 = new StringBuilder();
        sb10.append(ynVar.b);
        sb10.append(" · ");
        z1.w(sb10, ynVar.c, " Core", str4, " · Android ");
        sb10.append(Build.VERSION.RELEASE);
        ynVar.J = sb10.toString();
        sb2.append(sb3.toString());
        sb2.append('\n');
        zn.e(220L);
        StringBuilder sb11 = new StringBuilder("[2] GPU, OPENGL ES & AKSELERASI\n");
        eGLDisplayEglGetDisplay = EGL14.EGL_NO_DISPLAY;
        eGLContextEglCreateContext = EGL14.EGL_NO_CONTEXT;
        eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        strArr = new String[]{"/vendor/lib64/libOpenCL.so", "/vendor/lib64/libOpenCL-pixel.so", "/vendor/lib64/libOpenCL-mali.so", "/vendor/lib64/egl/libGLES_mali.so", "/vendor/lib64/libPVROCL.so", "/system/vendor/lib64/libOpenCL.so", "/system/vendor/lib64/egl/libGLES_mali.so", "/vendor/lib/libOpenCL.so", "/vendor/lib/libOpenCL-mali.so", "/vendor/lib/egl/libGLES_mali.so"};
        i = 0;
        ynVar.m = z;
        i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i2 >= 31) {
            z3 = true;
        } else {
            z3 = false;
        }
        matcher = Pattern.compile("OpenGL\\s+ES\\s+([0-9]+\\.[0-9]+)", 2).matcher(ynVar.j);
        if (matcher.find()) {
            str6 = "GLES " + matcher.group(1);
        } else {
            str6 = str5;
        }
        ynVar.k = str6;
        StringBuilder sb12 = new StringBuilder();
        sb12.append(ynVar.h.replace("(TM)", str3).replace("  ", " ").trim());
        sb12.append(" · ");
        sb12.append(ynVar.k);
        if (z2) {
            str7 = " · AGSL";
        } else if (z3) {
            str7 = " · RenderFX";
        } else {
            str7 = " · GL2";
        }
        sb12.append(str7);
        ynVar.K = sb12.toString();
        sb11.append("• GPU       : ");
        sb11.append(ynVar.h);
        str8 = str;
        sb11.append(str8);
        sb11.append(ynVar.i);
        sb11.append(")\n• OpenGL    : ");
        sb11.append(ynVar.j);
        sb11.append(" · MaxTex ");
        sb11.append(ynVar.l);
        sb11.append("px\n• OpenCL    : ");
        if (ynVar.m) {
            str10 = "Tersedia (libOpenCL / Mali OpenCL untuk TFLite GPU FP16)";
        } else {
            str9 = ynVar.j;
            if (str9.contains("3.1")) {
                str10 = "Tidak terekspos langsung (Fallback GLES 3.1 Compute / XNNPACK)";
            } else {
                str10 = "Tidak terekspos langsung (Fallback GLES 3.1 Compute / XNNPACK)";
            }
        }
        sb11.append(str10);
        sb11.append("\n• UI Glass  : ");
        if (z2) {
            str11 = "AGSL RuntimeShader Penuh (API 33+)";
        } else if (z3) {
            str11 = "RenderEffect Blur (API 31-32)";
        } else {
            str11 = "GLES LiquidGlass Fallback (API 26-30)";
        }
        sb11.append(str11);
        sb11.append('\n');
        sb2.append(sb11.toString());
        sb2.append('\n');
        zn.e(240L);
        sb = new StringBuilder("[3] SENSOR & STABILISASI GYRO\n");
        sensorManager = (SensorManager) context.getSystemService("sensor");
        if (sensorManager == null) {
            ynVar.L = "Sensor gerak tidak tersedia";
            sb.append("• SensorManager tidak tersedia\n");
            string = sb.toString();
            c = '\n';
        } else {
            defaultSensor = sensorManager.getDefaultSensor(4);
            defaultSensor2 = sensorManager.getDefaultSensor(1);
            defaultSensor3 = sensorManager.getDefaultSensor(15);
            defaultSensor4 = sensorManager.getDefaultSensor(9);
            if (defaultSensor != null) {
                minDelay = defaultSensor.getMinDelay();
                if (minDelay > 0) {
                    f = (float) (1000000.0d / ((double) minDelay));
                } else {
                    f = 100.0f;
                }
                ynVar.o = f;
                if (minDelay > 0) {
                    str13 = String.format(Locale.US, "%.0f Hz max", Float.valueOf(f));
                } else {
                    str13 = "Active";
                }
                ynVar.n = defaultSensor.getName() + str8 + defaultSensor.getVendor() + ", " + str13 + str2;
                ynVar.p = 1;
                String.format(Locale.US, "TIER 1 · %.0fHz", Float.valueOf(ynVar.o));
                ynVar.L = "Gyroscope aktif · Horizon Lock 360° & Soft EIS siap";
            } else if (defaultSensor3 != null) {
                ynVar.n = "RotationVector Fallback: " + defaultSensor3.getName();
                ynVar.p = 2;
                ynVar.L = "Rotation Vector · Horizon Lock 360° OS Fusion";
            } else {
                ynVar.n = "Accel/Gravity Only (Tanpa Gyro Hardware)";
                ynVar.p = 3;
                ynVar.L = "Tanpa Gyro Hardware · Horizon Leveling via Gravity";
            }
            sb.append("• Gyroscope : ");
            sb.append(ynVar.n);
            sb.append("\n• Accel     : ");
            if (defaultSensor2 != null) {
                name = defaultSensor2.getName();
            } else {
                name = "Tidak ada";
            }
            sb.append(name);
            sb.append("\n• Gravity   : ");
            if (defaultSensor4 != null) {
                name2 = defaultSensor4.getName();
            } else {
                name2 = "Virtual/Fallback";
            }
            sb.append(name2);
            sb.append("\n• Horizon   : Tier ");
            sb.append(ynVar.p);
            i3 = ynVar.p;
            if (i3 == 1) {
                str12 = " (Gyro+Acc Mahony 360° Lock)";
            } else if (i3 == 2) {
                str12 = " (OS Quaternion 360° Lock)";
            } else {
                str12 = " (Gravity Tilt Fallback)";
            }
            sb.append(str12);
            c = '\n';
            sb.append('\n');
            string = sb.toString();
        }
        sb2.append(string);
        sb2.append(c);
        zn.e(220L);
        StringBuilder sb13 = new StringBuilder("[4] HARDWARE VIDEO & AUDIO CODEC\n• H.264 AVC : ");
        iArr = new int[]{0, 0};
        String strC4 = zn.c("video/avc", iArr);
        iArr2 = new int[]{0, 0};
        String strC5 = zn.c("video/hevc", iArr2);
        String strC6 = zn.c("audio/mp4a-latm", null);
        i4 = iArr[0];
        if (i4 > 0) {
            z4 = false;
        } else {
            z4 = false;
        }
        i5 = iArr2[0];
        if (i5 > 0) {
            z5 = false;
        } else {
            z5 = false;
        }
        ynVar.q = z5;
        if (z4) {
            j2 = ((long) iArr[1]) * ((long) i4);
        } else {
            j2 = 0;
        }
        if (z5) {
            j3 = ((long) iArr2[1]) * ((long) i5);
        } else {
            j3 = 0;
        }
        if (j3 > j2) {
            ynVar.r = i5;
            ynVar.s = iArr2[1];
        } else if (z4) {
            ynVar.r = i4;
            ynVar.s = iArr[1];
        } else {
            ynVar.r = 1920;
            ynVar.s = 1080;
        }
        sb13.append(strC4);
        sb13.append("\n• H.265 HEVC: ");
        sb13.append(strC5);
        sb13.append("\n• Audio AAC : ");
        sb13.append(strC6);
        sb13.append('\n');
        sb2.append(sb13.toString());
        sb2.append('\n');
        zn.e(200L);
        sb2.append(zn.d(context, ynVar));
        sb2.append('\n');
        zn.e(260L);
        sb2.append(zn.b(context, ynVar));
        StringBuilder sb14 = new StringBuilder();
        sb14.append("=== SMOOTHCAM v" + str14 + " DEEP HARDWARE AUDIT ===\n\n");
        sb14.append(sb2.toString());
        ynVar.O = sb14.toString();
        p7 p7Var2 = (p7) this.f;
        zn.e(200L);
        ((b) p7Var2.c).g.post(new y1((yn[]) p7Var2.a, ynVar, (ob) p7Var2.b, 12));
    }

    private final void b() {
        MainActivity mainActivity = (MainActivity) this.e;
        pi0 pi0Var = (pi0) this.f;
        mainActivity.x1 = null;
        if (mainActivity.e0 == pi0Var) {
            mainActivity.w2(pi0Var);
        }
    }

    private final void c() {
        Intent intent = (Intent) this.f;
        CaptureResult.Key key = MainActivity.Gb;
        MainActivity mainActivity = (MainActivity) this.e;
        mainActivity.getClass();
        try {
            mainActivity.startActivity(Intent.createChooser(intent, "Live Text / Lens"));
        } catch (Exception unused) {
        }
    }

    private final void d() {
        Throwable th = (Throwable) this.f;
        CaptureResult.Key key = MainActivity.Gb;
        MainActivity mainActivity = (MainActivity) this.e;
        mainActivity.getClass();
        try {
            Context applicationContext = mainActivity.getApplicationContext();
            StringBuilder sb = new StringBuilder("Dump EIS gagal: ");
            sb.append(th.getMessage() != null ? th.getMessage() : th.getClass().getSimpleName());
            Toast.makeText(applicationContext, sb.toString(), 1).show();
        } catch (Throwable unused) {
        }
    }

    private final void e() {
        wh0 wh0Var = (wh0) this.e;
        pi0 pi0Var = (pi0) this.f;
        MainActivity mainActivity = wh0Var.c;
        mainActivity.k.removeCallbacks(mainActivity.j0);
        wh0Var.c.i0 = false;
        if (wh0Var.c.E4 && wh0Var.c.e0 == pi0Var && wh0Var.c.s1 < 3) {
            wh0Var.c.s1++;
            wh0Var.c.r3(pi0Var, 500L);
        }
    }

    private final void f() {
        bi0 bi0Var = (bi0) this.e;
        bi0Var.getClass();
        CaptureResult.Key key = MainActivity.Gb;
        MainActivity mainActivity = bi0Var.n;
        mainActivity.c(false);
        Toast.makeText(mainActivity, r7.b("quickvideo_fail", ((Exception) this.f).getMessage()), 0).show();
    }

    private final void g() {
        Toast.makeText(((fi0) this.e).u, (String) this.f, 1).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:223:0x048a
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // java.lang.Runnable
    public final void run() {
        /*
            Method dump skipped, instruction units count: 1900
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w1.run():void");
    }

    public /* synthetic */ w1(vt vtVar, y1 y1Var) {
        this.d = 7;
        float[] fArr = rs.a;
        this.e = vtVar;
        this.f = y1Var;
    }
}
