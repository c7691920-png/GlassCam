package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.SystemClock;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class wf {
    public volatile if0 b;
    public float[] m;
    public float[] n;
    public float[] o;
    public float[] p;
    public final Object a = new Object();
    public final float[] c = new float[169];
    public final float[] d = new float[169];
    public final float[] e = new float[169];
    public final float[] f = new float[169];
    public final float[] g = new float[169];
    public final float[] h = new float[169];
    public final float[] i = new float[169];
    public final float[] j = new float[169];
    public float k = -1.0f;
    public int l = 0;
    public boolean q = false;
    public boolean r = false;
    public boolean s = false;
    public float t = 0.5f;
    public float u = 0.48f;
    public float v = 0.5f;
    public float w = 0.48f;
    public float x = 0.24f;
    public float y = 0.24f;
    public float z = 0.0f;
    public float A = 0.0f;
    public float B = 0.0f;
    public int C = 0;
    public long D = 0;
    public float E = 0.5f;
    public float F = 0.45f;
    public float G = 0.0f;
    public float H = 0.0f;
    public long I = 0;
    public volatile vf J = new vf(0, 0.5f, 0.48f, 0.22f, 0.22f, 0);

    public static float a(float f, float f2, float f3) {
        if (f < f2) {
            return f2;
        }
        return f > f3 ? f3 : f;
    }

    public static int b(int i, int i2, int i3) {
        if (i < i2) {
            return i2;
        }
        return i > i3 ? i3 : i;
    }

    public static void j(float[] fArr) {
        float f = 0.0f;
        for (int i = 0; i < 169; i++) {
            f += fArr[i];
        }
        float f2 = f / 169.0f;
        float f3 = 0.0f;
        for (int i2 = 0; i2 < 169; i2++) {
            float f4 = fArr[i2] - f2;
            fArr[i2] = f4;
            f3 += f4 * f4;
        }
        float fSqrt = f3 > 1.0E-4f ? 1.0f / ((float) Math.sqrt(f3)) : 0.0f;
        for (int i3 = 0; i3 < 169; i3++) {
            fArr[i3] = fArr[i3] * fSqrt;
        }
    }

    public static float k(int i, int i2, int i3, int i4, float[] fArr) {
        if (fArr == null || fArr.length < i * i2) {
            return -1.0f;
        }
        float f = 0.0f;
        int i5 = 0;
        for (int i6 = -2; i6 <= 2; i6++) {
            int iB = b(i4 + i6, 0, i2 - 1) * i;
            for (int i7 = -2; i7 <= 2; i7++) {
                f += fArr[b(i3 + i7, 0, i - 1) + iB];
                i5++;
            }
        }
        if (i5 > 0) {
            return f / i5;
        }
        return -1.0f;
    }

    public final void c() {
        vf vfVar;
        synchronized (this.a) {
            this.q = false;
            this.r = false;
            this.s = false;
            this.z = 0.0f;
            this.A = 0.0f;
            this.B = 0.0f;
            this.C = 0;
            this.k = -1.0f;
            vfVar = new vf(0, 0.5f, 0.48f, 0.22f, 0.22f, this.D);
            this.J = vfVar;
        }
        g(vfVar);
    }

    public final void d(int i, int i2, int i3, int i4, float[] fArr) {
        int i5 = (i4 * i) + i3;
        float f = this.m[i5];
        float f2 = this.n[i5];
        float f3 = this.o[i5];
        float f4 = (fArr == null || fArr.length < i * i2) ? -1.0f : fArr[i5];
        int iRound = Math.round(i * 0.24f);
        int iRound2 = Math.round(i2 * 0.24f);
        int iL = l(i, i2, i3, i4, -1, 0, iRound, f, f2, f3, f4, fArr);
        int iL2 = l(i, i2, i3, i4, 1, 0, iRound, f, f2, f3, f4, fArr);
        int iL3 = l(i, i2, i3, i4, 0, -1, iRound2, f, f2, f3, f4, fArr);
        int iL4 = l(i, i2, i3, i4, 0, 1, iRound2, f, f2, f3, f4, fArr);
        float fMax = (iL + iL2) / Math.max(1, i);
        float fMax2 = (iL3 + iL4) / Math.max(1, i2);
        this.x = a(Math.max(fMax * 1.15f, 0.18f), 0.18f, 0.44f);
        this.y = a(Math.max(fMax2 * 1.15f, 0.18f), 0.18f, 0.44f);
    }

    public final void e(int i, int i2, int i3, int i4, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
        int i5 = 0;
        for (int i6 = -6; i6 <= 6; i6++) {
            int iB = b((i6 * 2) + i4, 0, i2 - 1) * i;
            for (int i7 = -6; i7 <= 6; i7++) {
                int iB2 = b((i7 * 2) + i3, 0, i - 1) + iB;
                fArr[i5] = this.m[iB2];
                fArr2[i5] = this.n[iB2];
                fArr3[i5] = this.o[iB2];
                fArr4[i5] = this.p[iB2];
                i5++;
            }
        }
        j(fArr);
    }

    public final void f(float f, float f2, boolean z) {
        vf vfVar;
        synchronized (this.a) {
            try {
                this.t = a(f, 0.04f, 0.96f);
                float fA = a(f2, 0.04f, 0.96f);
                this.u = fA;
                this.v = this.t;
                this.w = fA;
                if (SystemClock.uptimeMillis() > this.I || this.G <= 0.05f || this.H <= 0.05f || Math.abs(this.t - this.E) > this.G * 0.7f || Math.abs(this.u - this.F) > this.H * 0.7f) {
                    this.x = 0.24f;
                    this.y = 0.24f;
                } else {
                    this.x = a(this.G * 1.18f, 0.16f, 0.46f);
                    this.y = a(this.H * 1.18f, 0.16f, 0.48f);
                }
                this.z = 0.0f;
                this.A = 0.0f;
                this.B = 1.0f;
                this.C = 0;
                this.q = false;
                this.r = true;
                this.s = z;
                long j = this.D + 1;
                this.D = j;
                vfVar = new vf(z ? 3 : 2, this.v, this.w, this.x, this.y, j);
                this.J = vfVar;
            } catch (Throwable th) {
                throw th;
            }
        }
        g(vfVar);
    }

    public final void g(vf vfVar) {
        Rect rect;
        if0 if0Var = this.b;
        if (if0Var != null) {
            MainActivity mainActivity = if0Var.b;
            mainActivity.k.post(new w1(17, mainActivity, vfVar));
            if (!mainActivity.o1() || vfVar.a < 2 || mainActivity.F4) {
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            float fHypot = mainActivity.G2 < 0.0f ? 1.0f : (float) Math.hypot(vfVar.b - mainActivity.G2, vfVar.c - mainActivity.H2);
            if (jUptimeMillis - mainActivity.F2 < 320 || fHypot < 0.045f) {
                return;
            }
            mainActivity.F2 = jUptimeMillis;
            mainActivity.G2 = vfVar.b;
            mainActivity.H2 = vfVar.c;
            float f = vfVar.b;
            float f2 = vfVar.c;
            CameraCharacteristics cameraCharacteristics = mainActivity.q;
            pi0 pi0Var = mainActivity.e0;
            if (cameraCharacteristics == null || pi0Var == null || (rect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE)) == null || rect.width() <= 0 || rect.height() <= 0) {
                return;
            }
            int i = pi0Var.h;
            boolean z = pi0Var.b == 0;
            if (i == 270) {
                f2 = 1.0f - f2;
            } else {
                f = 1.0f - f;
            }
            if (z) {
                f = 1.0f - f;
            }
            float fMax = Math.max(1.0f, mainActivity.k2);
            float fWidth = rect.width() / fMax;
            float fHeight = rect.height() / fMax;
            float fA = z1.a(rect.width(), fWidth, 0.5f, rect.left);
            float fA2 = z1.a(rect.height(), fHeight, 0.5f, rect.top);
            int iD = z1.d(f2, fWidth, fA);
            int iD2 = z1.d(f, fHeight, fA2);
            int iMax = Math.max(80, Math.round(Math.min(fWidth, fHeight) * 0.09f));
            int iMax2 = Math.max(rect.left, Math.min(rect.right - 2, iD - iMax));
            int iMax3 = Math.max(rect.top, Math.min(rect.bottom - 2, iD2 - iMax));
            MeteringRectangle meteringRectangle = new MeteringRectangle(iMax2, iMax3, Math.max(iMax2 + 1, Math.min(rect.right, iD + iMax)) - iMax2, Math.max(iMax3 + 1, Math.min(rect.bottom, iD2 + iMax)) - iMax3, 850);
            Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
            Integer num2 = (Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AE);
            boolean z2 = num != null && num.intValue() > 0;
            boolean z3 = num2 != null && num2.intValue() > 0;
            if (z2 || z3) {
                mainActivity.j.post(new gg0(mainActivity, z2, meteringRectangle, z3));
            }
        }
    }

    public final void h(int i, int i2, int[] iArr) {
        int i3 = i * i2;
        if (i3 > this.l) {
            this.l = i3;
            this.m = new float[i3];
            this.n = new float[i3];
            this.o = new float[i3];
            this.p = new float[i3];
        }
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = iArr[i4];
            float f = ((i5 >> 16) & 255) * 0.003921569f;
            float f2 = ((i5 >> 8) & 255) * 0.003921569f;
            float f3 = (i5 & 255) * 0.003921569f;
            float f4 = (0.114f * f3) + (f2 * 0.587f) + (0.299f * f);
            this.m[i4] = f4;
            this.n[i4] = (f3 - f4) * 0.564f;
            this.o[i4] = (f - f4) * 0.713f;
        }
        int i6 = 0;
        while (i6 < i2) {
            int i7 = i6 * i;
            int i8 = (i6 > 0 ? i6 - 1 : 0) * i;
            i6++;
            int i9 = (i6 < i2 ? i6 : i2 - 1) * i;
            int i10 = 0;
            while (i10 < i) {
                int i11 = i10 > 0 ? i10 - 1 : 0;
                int i12 = i10 + 1;
                int i13 = i12 < i ? i12 : i - 1;
                float[] fArr = this.m;
                this.p[i10 + i7] = Math.abs(fArr[i9 + i10] - fArr[i8 + i10]) + Math.abs(fArr[i13 + i7] - fArr[i11 + i7]);
                i10 = i12;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x04ff A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:10:0x001a, B:12:0x0030, B:14:0x0034, B:16:0x003a, B:18:0x0040, B:22:0x007f, B:23:0x0084, B:21:0x0067, B:25:0x0086, B:27:0x0096, B:31:0x012a, B:32:0x0148, B:34:0x014a, B:38:0x0189, B:42:0x01e4, B:45:0x021d, B:46:0x0235, B:47:0x0259, B:51:0x0290, B:54:0x02b5, B:55:0x02be, B:56:0x02cd, B:59:0x02dc, B:61:0x0321, B:66:0x0344, B:68:0x037c, B:72:0x0390, B:74:0x039b, B:81:0x03dc, B:83:0x0415, B:85:0x041b, B:87:0x0435, B:90:0x0481, B:93:0x0499, B:94:0x04d7, B:96:0x04eb, B:100:0x04fb, B:99:0x04f2, B:114:0x057e, B:118:0x0587, B:119:0x0599, B:101:0x04ff, B:103:0x0522, B:105:0x0526, B:107:0x0530, B:109:0x0536, B:111:0x0577, B:112:0x057c, B:110:0x055f), top: B:126:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0530 A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:10:0x001a, B:12:0x0030, B:14:0x0034, B:16:0x003a, B:18:0x0040, B:22:0x007f, B:23:0x0084, B:21:0x0067, B:25:0x0086, B:27:0x0096, B:31:0x012a, B:32:0x0148, B:34:0x014a, B:38:0x0189, B:42:0x01e4, B:45:0x021d, B:46:0x0235, B:47:0x0259, B:51:0x0290, B:54:0x02b5, B:55:0x02be, B:56:0x02cd, B:59:0x02dc, B:61:0x0321, B:66:0x0344, B:68:0x037c, B:72:0x0390, B:74:0x039b, B:81:0x03dc, B:83:0x0415, B:85:0x041b, B:87:0x0435, B:90:0x0481, B:93:0x0499, B:94:0x04d7, B:96:0x04eb, B:100:0x04fb, B:99:0x04f2, B:114:0x057e, B:118:0x0587, B:119:0x0599, B:101:0x04ff, B:103:0x0522, B:105:0x0526, B:107:0x0530, B:109:0x0536, B:111:0x0577, B:112:0x057c, B:110:0x055f), top: B:126:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0536 A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:10:0x001a, B:12:0x0030, B:14:0x0034, B:16:0x003a, B:18:0x0040, B:22:0x007f, B:23:0x0084, B:21:0x0067, B:25:0x0086, B:27:0x0096, B:31:0x012a, B:32:0x0148, B:34:0x014a, B:38:0x0189, B:42:0x01e4, B:45:0x021d, B:46:0x0235, B:47:0x0259, B:51:0x0290, B:54:0x02b5, B:55:0x02be, B:56:0x02cd, B:59:0x02dc, B:61:0x0321, B:66:0x0344, B:68:0x037c, B:72:0x0390, B:74:0x039b, B:81:0x03dc, B:83:0x0415, B:85:0x041b, B:87:0x0435, B:90:0x0481, B:93:0x0499, B:94:0x04d7, B:96:0x04eb, B:100:0x04fb, B:99:0x04f2, B:114:0x057e, B:118:0x0587, B:119:0x0599, B:101:0x04ff, B:103:0x0522, B:105:0x0526, B:107:0x0530, B:109:0x0536, B:111:0x0577, B:112:0x057c, B:110:0x055f), top: B:126:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:110:0x055f A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:10:0x001a, B:12:0x0030, B:14:0x0034, B:16:0x003a, B:18:0x0040, B:22:0x007f, B:23:0x0084, B:21:0x0067, B:25:0x0086, B:27:0x0096, B:31:0x012a, B:32:0x0148, B:34:0x014a, B:38:0x0189, B:42:0x01e4, B:45:0x021d, B:46:0x0235, B:47:0x0259, B:51:0x0290, B:54:0x02b5, B:55:0x02be, B:56:0x02cd, B:59:0x02dc, B:61:0x0321, B:66:0x0344, B:68:0x037c, B:72:0x0390, B:74:0x039b, B:81:0x03dc, B:83:0x0415, B:85:0x041b, B:87:0x0435, B:90:0x0481, B:93:0x0499, B:94:0x04d7, B:96:0x04eb, B:100:0x04fb, B:99:0x04f2, B:114:0x057e, B:118:0x0587, B:119:0x0599, B:101:0x04ff, B:103:0x0522, B:105:0x0526, B:107:0x0530, B:109:0x0536, B:111:0x0577, B:112:0x057c, B:110:0x055f), top: B:126:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0582  */
    /* JADX WARN: Code duplicated, block: B:117:0x0585  */
    /* JADX WARN: Code duplicated, block: B:21:0x0067 A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:10:0x001a, B:12:0x0030, B:14:0x0034, B:16:0x003a, B:18:0x0040, B:22:0x007f, B:23:0x0084, B:21:0x0067, B:25:0x0086, B:27:0x0096, B:31:0x012a, B:32:0x0148, B:34:0x014a, B:38:0x0189, B:42:0x01e4, B:45:0x021d, B:46:0x0235, B:47:0x0259, B:51:0x0290, B:54:0x02b5, B:55:0x02be, B:56:0x02cd, B:59:0x02dc, B:61:0x0321, B:66:0x0344, B:68:0x037c, B:72:0x0390, B:74:0x039b, B:81:0x03dc, B:83:0x0415, B:85:0x041b, B:87:0x0435, B:90:0x0481, B:93:0x0499, B:94:0x04d7, B:96:0x04eb, B:100:0x04fb, B:99:0x04f2, B:114:0x057e, B:118:0x0587, B:119:0x0599, B:101:0x04ff, B:103:0x0522, B:105:0x0526, B:107:0x0530, B:109:0x0536, B:111:0x0577, B:112:0x057c, B:110:0x055f), top: B:126:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:74:0x039b A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:10:0x001a, B:12:0x0030, B:14:0x0034, B:16:0x003a, B:18:0x0040, B:22:0x007f, B:23:0x0084, B:21:0x0067, B:25:0x0086, B:27:0x0096, B:31:0x012a, B:32:0x0148, B:34:0x014a, B:38:0x0189, B:42:0x01e4, B:45:0x021d, B:46:0x0235, B:47:0x0259, B:51:0x0290, B:54:0x02b5, B:55:0x02be, B:56:0x02cd, B:59:0x02dc, B:61:0x0321, B:66:0x0344, B:68:0x037c, B:72:0x0390, B:74:0x039b, B:81:0x03dc, B:83:0x0415, B:85:0x041b, B:87:0x0435, B:90:0x0481, B:93:0x0499, B:94:0x04d7, B:96:0x04eb, B:100:0x04fb, B:99:0x04f2, B:114:0x057e, B:118:0x0587, B:119:0x0599, B:101:0x04ff, B:103:0x0522, B:105:0x0526, B:107:0x0530, B:109:0x0536, B:111:0x0577, B:112:0x057c, B:110:0x055f), top: B:126:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:76:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:77:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:79:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:80:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:90:0x0481 A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:10:0x001a, B:12:0x0030, B:14:0x0034, B:16:0x003a, B:18:0x0040, B:22:0x007f, B:23:0x0084, B:21:0x0067, B:25:0x0086, B:27:0x0096, B:31:0x012a, B:32:0x0148, B:34:0x014a, B:38:0x0189, B:42:0x01e4, B:45:0x021d, B:46:0x0235, B:47:0x0259, B:51:0x0290, B:54:0x02b5, B:55:0x02be, B:56:0x02cd, B:59:0x02dc, B:61:0x0321, B:66:0x0344, B:68:0x037c, B:72:0x0390, B:74:0x039b, B:81:0x03dc, B:83:0x0415, B:85:0x041b, B:87:0x0435, B:90:0x0481, B:93:0x0499, B:94:0x04d7, B:96:0x04eb, B:100:0x04fb, B:99:0x04f2, B:114:0x057e, B:118:0x0587, B:119:0x0599, B:101:0x04ff, B:103:0x0522, B:105:0x0526, B:107:0x0530, B:109:0x0536, B:111:0x0577, B:112:0x057c, B:110:0x055f), top: B:126:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0499 A[Catch: all -> 0x0064, LOOP:4: B:91:0x0495->B:93:0x0499, LOOP_END, TryCatch #0 {all -> 0x0064, blocks: (B:10:0x001a, B:12:0x0030, B:14:0x0034, B:16:0x003a, B:18:0x0040, B:22:0x007f, B:23:0x0084, B:21:0x0067, B:25:0x0086, B:27:0x0096, B:31:0x012a, B:32:0x0148, B:34:0x014a, B:38:0x0189, B:42:0x01e4, B:45:0x021d, B:46:0x0235, B:47:0x0259, B:51:0x0290, B:54:0x02b5, B:55:0x02be, B:56:0x02cd, B:59:0x02dc, B:61:0x0321, B:66:0x0344, B:68:0x037c, B:72:0x0390, B:74:0x039b, B:81:0x03dc, B:83:0x0415, B:85:0x041b, B:87:0x0435, B:90:0x0481, B:93:0x0499, B:94:0x04d7, B:96:0x04eb, B:100:0x04fb, B:99:0x04f2, B:114:0x057e, B:118:0x0587, B:119:0x0599, B:101:0x04ff, B:103:0x0522, B:105:0x0526, B:107:0x0530, B:109:0x0536, B:111:0x0577, B:112:0x057c, B:110:0x055f), top: B:126:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:96:0x04eb A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:10:0x001a, B:12:0x0030, B:14:0x0034, B:16:0x003a, B:18:0x0040, B:22:0x007f, B:23:0x0084, B:21:0x0067, B:25:0x0086, B:27:0x0096, B:31:0x012a, B:32:0x0148, B:34:0x014a, B:38:0x0189, B:42:0x01e4, B:45:0x021d, B:46:0x0235, B:47:0x0259, B:51:0x0290, B:54:0x02b5, B:55:0x02be, B:56:0x02cd, B:59:0x02dc, B:61:0x0321, B:66:0x0344, B:68:0x037c, B:72:0x0390, B:74:0x039b, B:81:0x03dc, B:83:0x0415, B:85:0x041b, B:87:0x0435, B:90:0x0481, B:93:0x0499, B:94:0x04d7, B:96:0x04eb, B:100:0x04fb, B:99:0x04f2, B:114:0x057e, B:118:0x0587, B:119:0x0599, B:101:0x04ff, B:103:0x0522, B:105:0x0526, B:107:0x0530, B:109:0x0536, B:111:0x0577, B:112:0x057c, B:110:0x055f), top: B:126:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:98:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:99:0x04f2 A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:10:0x001a, B:12:0x0030, B:14:0x0034, B:16:0x003a, B:18:0x0040, B:22:0x007f, B:23:0x0084, B:21:0x0067, B:25:0x0086, B:27:0x0096, B:31:0x012a, B:32:0x0148, B:34:0x014a, B:38:0x0189, B:42:0x01e4, B:45:0x021d, B:46:0x0235, B:47:0x0259, B:51:0x0290, B:54:0x02b5, B:55:0x02be, B:56:0x02cd, B:59:0x02dc, B:61:0x0321, B:66:0x0344, B:68:0x037c, B:72:0x0390, B:74:0x039b, B:81:0x03dc, B:83:0x0415, B:85:0x041b, B:87:0x0435, B:90:0x0481, B:93:0x0499, B:94:0x04d7, B:96:0x04eb, B:100:0x04fb, B:99:0x04f2, B:114:0x057e, B:118:0x0587, B:119:0x0599, B:101:0x04ff, B:103:0x0522, B:105:0x0526, B:107:0x0530, B:109:0x0536, B:111:0x0577, B:112:0x057c, B:110:0x055f), top: B:126:0x001a }] */
    public final vf i(int[] iArr, int i, int i2, float[] fArr) {
        int i3;
        int i4;
        float f;
        float f2;
        float fA;
        long j;
        float f3;
        int i5;
        float fA2;
        float fA3;
        int i6;
        vf vfVar;
        float f4;
        int i7;
        float fHypot;
        float f5;
        int i8;
        float fK;
        float f6;
        vf vfVar2;
        if (i < 24 || i2 < 24 || iArr.length < i * i2) {
            return this.J;
        }
        synchronized (this.a) {
            try {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (!this.r && !this.q) {
                    if (jUptimeMillis <= this.I) {
                        float f7 = this.G;
                        if (f7 > 0.03f) {
                            vfVar2 = new vf(1, this.E, this.F, a(f7 * 1.15f, 0.14f, 0.48f), a(this.H * 1.15f, 0.14f, 0.5f), this.D);
                        } else {
                            vfVar2 = new vf(0, 0.5f, 0.48f, 0.22f, 0.22f, this.D);
                        }
                    } else {
                        vfVar2 = new vf(0, 0.5f, 0.48f, 0.22f, 0.22f, this.D);
                    }
                    this.J = vfVar2;
                    g(vfVar2);
                    return vfVar2;
                }
                h(i, i2, iArr);
                if (this.r) {
                    this.r = false;
                    float fA4 = a(this.t * (i - 1), 14.0f, i - 15);
                    float fA5 = a(this.u * (i2 - 1), 14.0f, i2 - 15);
                    e(i, i2, Math.round(fA4), Math.round(fA5), this.c, this.d, this.e, this.f);
                    this.k = k(i, i2, Math.round(fA4), Math.round(fA5), fArr);
                    d(i, i2, Math.round(fA4), Math.round(fA5), fArr);
                    this.v = fA4 / Math.max(1.0f, i - 1.0f);
                    float fMax = fA5 / Math.max(1.0f, i2 - 1.0f);
                    this.w = fMax;
                    this.z = 0.0f;
                    this.A = 0.0f;
                    this.B = 1.0f;
                    this.C = 0;
                    this.q = true;
                    vf vfVar3 = new vf(this.s ? 3 : 2, this.v, fMax, this.x, this.y, this.D);
                    this.J = vfVar3;
                    g(vfVar3);
                    return vfVar3;
                }
                float fA6 = a((this.z * 0.65f) + this.v, 0.05f, 0.95f);
                float fA7 = a((this.A * 0.65f) + this.w, 0.05f, 0.95f);
                int iRound = Math.round(fA6 * (i - 1));
                int iRound2 = Math.round(fA7 * (i2 - 1));
                float f8 = this.C > 0 ? 0.3f : 0.21f;
                float f9 = i;
                int iMax = Math.max(10, Math.round(f9 * f8));
                float f10 = i2;
                int iMax2 = Math.max(10, Math.round(f8 * f10));
                int iMax3 = Math.max(13, iRound - iMax);
                int i9 = i - 14;
                int iMin = Math.min(i9, iRound + iMax);
                int iMax4 = Math.max(13, iRound2 - iMax2);
                int i10 = i2 - 14;
                float f11 = f9;
                int iMin2 = Math.min(i10, iRound2 + iMax2);
                int iB = b(iRound, iMax3, iMin);
                int iB2 = b(iRound2, iMax4, iMin2);
                float fMax2 = Math.max(iMax, iMax2);
                char c = 0;
                float fMax3 = 1.0f / Math.max(1.0f, fMax2);
                float f12 = -2.0f;
                while (iMax4 <= iMin2) {
                    int i11 = iB2;
                    int i12 = iB;
                    float f13 = f12;
                    int i13 = iMax3;
                    while (i13 <= iMin) {
                        int i14 = i13;
                        int i15 = iMin2;
                        float f14 = f11;
                        int i16 = iRound;
                        int i17 = iMax3;
                        float f15 = f10;
                        int i18 = iMin;
                        int i19 = iMax4;
                        int i20 = i10;
                        float fM = m(i, i2, i14, iMax4, i16, iRound2, fMax3, fArr);
                        if (fM > f13) {
                            f13 = fM;
                            i11 = i19;
                            i12 = i14;
                        }
                        i13 = i14 + 3;
                        i10 = i20;
                        iMin = i18;
                        iMax4 = i19;
                        f10 = f15;
                        f11 = f14;
                        iMin2 = i15;
                        iRound = i16;
                        iMax3 = i17;
                        c = 0;
                    }
                    iMax4 += 3;
                    f12 = f13;
                    iB = i12;
                    iB2 = i11;
                    f11 = f11;
                    c = 0;
                }
                int i21 = iRound;
                float f16 = f10;
                int i22 = i10;
                float f17 = f11;
                int iMax5 = Math.max(13, iB - 3);
                int iMin3 = Math.min(i9, iB + 3);
                int iMax6 = Math.max(13, iB2 - 3);
                int iMin4 = Math.min(i22, iB2 + 3);
                float f18 = f12;
                int i23 = iMax6;
                int i24 = iB;
                int i25 = iB2;
                while (i23 <= iMin4) {
                    int i26 = i25;
                    int i27 = i24;
                    float f19 = f18;
                    int i28 = iMax5;
                    while (i28 <= iMin3) {
                        int i29 = i23;
                        int i30 = i28;
                        int i31 = iMin4;
                        int i32 = iMin3;
                        float fM2 = m(i, i2, i28, i23, i21, iRound2, fMax3, fArr);
                        if (fM2 > f19) {
                            f19 = fM2;
                            i26 = i29;
                            i27 = i30;
                        }
                        i28 = i30 + 1;
                        i23 = i29;
                        iMin4 = i31;
                        iMin3 = i32;
                    }
                    i23++;
                    i25 = i26;
                    i24 = i27;
                    f18 = f19;
                }
                float f20 = i24;
                float f21 = i25;
                if (i24 <= 13 || i24 >= i9) {
                    i3 = i25;
                    i4 = i24;
                    f = f18;
                    f2 = f21;
                    fA = f20;
                    j = jUptimeMillis;
                    f3 = -0.5f;
                } else {
                    i3 = i25;
                    i4 = i24;
                    j = jUptimeMillis;
                    f3 = -0.5f;
                    f = f18;
                    f2 = f21;
                    fA = f20;
                    float fM3 = m(i, i2, i24 - 1, i3, i21, iRound2, fMax3, fArr);
                    float fM4 = m(i, i2, i4 + 1, i3, i21, iRound2, fMax3, fArr);
                    float f22 = ((fM3 - (f * 2.0f)) + fM4) * 2.0f;
                    if (Math.abs(f22) > 1.0E-4f) {
                        fA += a((fM3 - fM4) / f22, -0.5f, 0.5f);
                    }
                }
                int i33 = i3;
                if (i33 > 13 && i33 < i22) {
                    i5 = i33;
                    float fM5 = m(i, i2, i4, i33 - 1, i21, iRound2, fMax3, fArr);
                    float fM6 = m(i, i2, i4, i5 + 1, i21, iRound2, fMax3, fArr);
                    float f23 = ((fM5 - (f * 2.0f)) + fM6) * 2.0f;
                    if (Math.abs(f23) > 1.0E-4f) {
                        fA2 = f2 + a((fM5 - fM6) / f23, f3, 0.5f);
                    }
                    fA3 = a(f, 0.0f, 1.0f);
                    if (fA3 >= 0.44f) {
                        float fA8 = a(fA / Math.max(1.0f, f17 - 1.0f), 0.04f, 0.96f);
                        float fA9 = a(fA2 / Math.max(1.0f, f16 - 1.0f), 0.04f, 0.96f);
                        float f24 = fA8 - this.v;
                        float f25 = fA9 - this.w;
                        fHypot = (float) Math.hypot(f24, f25);
                        if (fHypot < 0.008f) {
                            f5 = 0.32f;
                        } else if (fHypot < 0.03f) {
                            f5 = 0.62f;
                        } else {
                            f5 = 0.84f;
                        }
                        float f26 = this.v;
                        float f27 = (f24 * f5) + f26;
                        float f28 = this.w;
                        float f29 = (f25 * f5) + f28;
                        this.z = z1.a(f27, f26, 0.55f, this.z * 0.45f);
                        this.A = z1.a(f29, f28, 0.55f, this.A * 0.45f);
                        this.v = f27;
                        this.w = f29;
                        this.B = (0.65f * fA3) + (this.B * 0.35f);
                        this.C = 0;
                        if (j <= this.I && this.G > 0.04f && Math.hypot(f27 - this.E, f29 - this.F) < Math.max(this.G, this.H) * 0.55f) {
                            this.v = (this.E * 0.32f) + (this.v * 0.68f);
                            this.w = (this.F * 0.32f) + (this.w * 0.68f);
                            this.x = z1.a(a(this.G * 1.15f, 0.15f, 0.46f), this.x, 0.16f, this.x);
                            this.y = z1.a(a(this.H * 1.15f, 0.15f, 0.48f), this.y, 0.16f, this.y);
                        }
                        if (fA3 >= 0.72f) {
                            e(i, i2, i4, i5, this.g, this.h, this.i, this.j);
                            for (i8 = 0; i8 < 169; i8++) {
                                float[] fArr2 = this.c;
                                float f30 = fArr2[i8];
                                fArr2[i8] = z1.a(this.g[i8], f30, 0.07f, f30);
                                float[] fArr3 = this.d;
                                float f31 = fArr3[i8];
                                fArr3[i8] = z1.a(this.h[i8], f31, 0.07f, f31);
                                float[] fArr4 = this.e;
                                float f32 = fArr4[i8];
                                fArr4[i8] = z1.a(this.i[i8], f32, 0.07f, f32);
                                float[] fArr5 = this.f;
                                float f33 = fArr5[i8];
                                fArr5[i8] = z1.a(this.j[i8], f33, 0.07f, f33);
                            }
                            j(this.c);
                            fK = k(i, i2, i4, i5, fArr);
                            if (fK >= 0.0f) {
                                f6 = this.k;
                                if (f6 < 0.0f) {
                                    fK = (fK * 0.1f) + (f6 * 0.9f);
                                }
                                this.k = fK;
                            }
                        }
                    } else {
                        i6 = this.C + 1;
                        this.C = i6;
                        this.z *= 0.6f;
                        this.A *= 0.6f;
                        this.B *= 0.8f;
                        if (i6 >= 18 && !this.s) {
                            this.q = false;
                            this.C = 0;
                            if (j <= this.I) {
                                f4 = this.G;
                                if (f4 > 0.03f) {
                                    vfVar = new vf(1, this.E, this.F, a(f4 * 1.15f, 0.14f, 0.48f), a(this.H * 1.15f, 0.14f, 0.5f), this.D);
                                } else {
                                    vfVar = new vf(0, 0.5f, 0.48f, 0.22f, 0.22f, this.D);
                                }
                            } else {
                                vfVar = new vf(0, 0.5f, 0.48f, 0.22f, 0.22f, this.D);
                            }
                            this.J = vfVar;
                            g(vfVar);
                            return vfVar;
                        }
                    }
                    if (this.s) {
                        i7 = 3;
                    } else {
                        i7 = 2;
                    }
                    vf vfVar4 = new vf(i7, this.v, this.w, this.x, this.y, this.D);
                    this.J = vfVar4;
                    g(vfVar4);
                    return vfVar4;
                }
                i5 = i33;
                fA2 = f2;
                fA3 = a(f, 0.0f, 1.0f);
                if (fA3 >= 0.44f) {
                    float fA10 = a(fA / Math.max(1.0f, f17 - 1.0f), 0.04f, 0.96f);
                    float fA11 = a(fA2 / Math.max(1.0f, f16 - 1.0f), 0.04f, 0.96f);
                    float f210 = fA10 - this.v;
                    float f211 = fA11 - this.w;
                    fHypot = (float) Math.hypot(f210, f211);
                    if (fHypot < 0.008f) {
                        f5 = 0.32f;
                    } else if (fHypot < 0.03f) {
                        f5 = 0.62f;
                    } else {
                        f5 = 0.84f;
                    }
                    float f212 = this.v;
                    float f213 = (f210 * f5) + f212;
                    float f214 = this.w;
                    float f215 = (f211 * f5) + f214;
                    this.z = z1.a(f213, f212, 0.55f, this.z * 0.45f);
                    this.A = z1.a(f215, f214, 0.55f, this.A * 0.45f);
                    this.v = f213;
                    this.w = f215;
                    this.B = (0.65f * fA3) + (this.B * 0.35f);
                    this.C = 0;
                    if (j <= this.I) {
                        this.v = (this.E * 0.32f) + (this.v * 0.68f);
                        this.w = (this.F * 0.32f) + (this.w * 0.68f);
                        this.x = z1.a(a(this.G * 1.15f, 0.15f, 0.46f), this.x, 0.16f, this.x);
                        this.y = z1.a(a(this.H * 1.15f, 0.15f, 0.48f), this.y, 0.16f, this.y);
                    }
                    if (fA3 >= 0.72f) {
                        e(i, i2, i4, i5, this.g, this.h, this.i, this.j);
                        while (i8 < 169) {
                            float[] fArr6 = this.c;
                            float f34 = fArr6[i8];
                            fArr6[i8] = z1.a(this.g[i8], f34, 0.07f, f34);
                            float[] fArr7 = this.d;
                            float f35 = fArr7[i8];
                            fArr7[i8] = z1.a(this.h[i8], f35, 0.07f, f35);
                            float[] fArr8 = this.e;
                            float f36 = fArr8[i8];
                            fArr8[i8] = z1.a(this.i[i8], f36, 0.07f, f36);
                            float[] fArr9 = this.f;
                            float f37 = fArr9[i8];
                            fArr9[i8] = z1.a(this.j[i8], f37, 0.07f, f37);
                        }
                        j(this.c);
                        fK = k(i, i2, i4, i5, fArr);
                        if (fK >= 0.0f) {
                            f6 = this.k;
                            if (f6 < 0.0f) {
                                fK = (fK * 0.1f) + (f6 * 0.9f);
                            }
                            this.k = fK;
                        }
                    }
                } else {
                    i6 = this.C + 1;
                    this.C = i6;
                    this.z *= 0.6f;
                    this.A *= 0.6f;
                    this.B *= 0.8f;
                    if (i6 >= 18) {
                        this.q = false;
                        this.C = 0;
                        if (j <= this.I) {
                            f4 = this.G;
                            if (f4 > 0.03f) {
                                vfVar = new vf(1, this.E, this.F, a(f4 * 1.15f, 0.14f, 0.48f), a(this.H * 1.15f, 0.14f, 0.5f), this.D);
                            } else {
                                vfVar = new vf(0, 0.5f, 0.48f, 0.22f, 0.22f, this.D);
                            }
                        } else {
                            vfVar = new vf(0, 0.5f, 0.48f, 0.22f, 0.22f, this.D);
                        }
                        this.J = vfVar;
                        g(vfVar);
                        return vfVar;
                    }
                }
                if (this.s) {
                    i7 = 3;
                } else {
                    i7 = 2;
                }
                vf vfVar5 = new vf(i7, this.v, this.w, this.x, this.y, this.D);
                this.J = vfVar5;
                g(vfVar5);
                return vfVar5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int l(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f, float f2, float f3, float f4, float[] fArr) {
        int iMax = Math.max(4, i7 / 3);
        int i8 = 0;
        for (int i9 = 2; i9 <= i7; i9 += 2) {
            int i10 = (i5 * i9) + i3;
            int i11 = (i6 * i9) + i4;
            if (i10 < 1 || i10 >= i - 1 || i11 < 1 || i11 >= i2 - 1) {
                break;
            }
            int i12 = (i11 * i) + i10;
            float fAbs = (Math.abs(this.o[i12] - f3) * 2.2f) + (Math.abs(this.n[i12] - f2) * 2.2f) + (Math.abs(this.m[i12] - f) * 0.7f);
            boolean z = f4 < 0.0f || fArr == null || fArr.length < i * i2 || Math.abs(fArr[i12] - f4) < 0.22f;
            if (fAbs >= 0.34f || !z) {
                i8++;
                if (i8 >= 3) {
                    break;
                }
            } else {
                i8 = 0;
                iMax = i9;
            }
        }
        return iMax;
    }

    public final float m(int i, int i2, int i3, int i4, int i5, int i6, float f, float[] fArr) {
        float[] fArr2;
        float[] fArr3;
        float[] fArr4;
        float[] fArr5;
        float f2 = 0.0f;
        int i7 = -6;
        int i8 = 0;
        while (true) {
            fArr2 = this.j;
            fArr3 = this.i;
            fArr4 = this.h;
            fArr5 = this.g;
            if (i7 > 6) {
                break;
            }
            int i9 = ((i7 * 2) + i4) * i;
            for (int i10 = -6; i10 <= 6; i10++) {
                int i11 = (i10 * 2) + i9 + i3;
                float f3 = this.m[i11];
                fArr5[i8] = f3;
                fArr4[i8] = this.n[i11];
                fArr3[i8] = this.o[i11];
                fArr2[i8] = this.p[i11];
                f2 += f3;
                i8++;
            }
            i7++;
        }
        float f4 = f2 / 169.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        float fAbs = 0.0f;
        float fAbs2 = 0.0f;
        for (int i12 = 0; i12 < 169; i12++) {
            float f7 = fArr5[i12] - f4;
            f5 += f7 * f7;
            f6 += f7 * this.c[i12];
            fAbs += Math.abs(fArr3[i12] - this.e[i12]) + Math.abs(fArr4[i12] - this.d[i12]);
            fAbs2 += Math.abs(fArr2[i12] - this.f[i12]);
        }
        float fA = a(((f5 > 1.0E-4f ? f6 / ((float) Math.sqrt(f5)) : 0.35f) * 0.5f) + 0.5f, 0.0f, 1.0f);
        float fExp = (float) Math.exp((-(fAbs / 169.0f)) * 5.5f);
        float fExp2 = (float) Math.exp((-(fAbs2 / 169.0f)) * 4.5f);
        float fHypot = ((float) Math.hypot(i3 - i5, i4 - i6)) * f;
        float fX = z1.x(fExp2, 0.18f, (fExp * 0.32f) + (fA * 0.5f), 1.0f - (Math.min(1.5f, fHypot * fHypot) * 0.14f));
        float f8 = this.k;
        return (f8 < 0.0f || fArr == null || fArr.length < i * i2) ? fX : fX * (1.0f - (Math.min(1.0f, Math.abs(fArr[(i4 * i) + i3] - f8) * 2.5f) * 0.18f));
    }

    public final void n(if0 if0Var) {
        this.b = if0Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00c5  */
    public final void o(float f, float f2, float f3, float f4) {
        vf vfVar;
        synchronized (this.a) {
            try {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (f3 <= 0.03f || f4 <= 0.03f) {
                    vfVar = null;
                } else {
                    if (jUptimeMillis > this.I) {
                        this.E = a(f, 0.05f, 0.95f);
                        this.F = a(f2, 0.05f, 0.95f);
                        this.G = a(f3, 0.08f, 0.55f);
                        this.H = a(f4, 0.08f, 0.58f);
                    } else {
                        this.E = z1.a(a(f, 0.05f, 0.95f), this.E, 0.35f, this.E);
                        this.F = z1.a(a(f2, 0.05f, 0.95f), this.F, 0.35f, this.F);
                        this.G = z1.a(a(f3, 0.08f, 0.55f), this.G, 0.28f, this.G);
                        this.H = z1.a(a(f4, 0.08f, 0.58f), this.H, 0.28f, this.H);
                    }
                    this.I = jUptimeMillis + 750;
                    if (this.q || this.r) {
                        vfVar = null;
                    } else {
                        this.v = this.E;
                        this.w = this.F;
                        this.x = a(this.G * 1.15f, 0.14f, 0.48f);
                        float fA = a(this.H * 1.15f, 0.14f, 0.5f);
                        this.y = fA;
                        vfVar = new vf(1, this.v, this.w, this.x, fA, this.D);
                        this.J = vfVar;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (vfVar != null) {
            g(vfVar);
        }
    }
}
