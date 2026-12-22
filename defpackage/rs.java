package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public abstract class rs {
    public static final float[] a = {0.0f, 34.0f, 62.0f, 128.0f, 214.0f, 294.0f};
    public static final float[] b = {32.0f, 26.0f, 30.0f, 52.0f, 54.0f, 52.0f};
    public static final int[] c = {-47814, -24822, -10742, -13577896, -16087809, -4236558};
    public static final qs d = new qs();
    public static final ps e;
    public static volatile boolean f;

    static {
        ps psVar = new ps();
        psVar.a = false;
        psVar.b = 1.0f;
        psVar.c = 1.0f;
        psVar.d = 1.0f;
        psVar.e = 1.0f;
        psVar.f = 1.0f;
        psVar.g = 1.0f;
        psVar.h = 1.0f;
        psVar.i = 1.0f;
        psVar.j = 0.0f;
        psVar.k = 0.0f;
        psVar.l = 0.0f;
        psVar.m = 0.0f;
        psVar.n = 95;
        e = psVar;
        f = false;
    }

    public static void a(StringBuilder sb, float f2) {
        int iF = z1.f(f2, 100000.0f, 100000, 0);
        int i = iF / 100000;
        int i2 = iF % 100000;
        sb.append(i);
        sb.append('.');
        if (i2 < 10000) {
            sb.append('0');
        }
        if (i2 < 1000) {
            sb.append('0');
        }
        if (i2 < 100) {
            sb.append('0');
        }
        if (i2 < 10) {
            sb.append('0');
        }
        sb.append(i2);
    }

    public static void b(int[] iArr, int i, int i2, float f2) {
        int[] iArr2 = (int[]) iArr.clone();
        float fE = e(f2, -0.45f, 0.9f);
        int i3 = 1;
        int i4 = 1;
        while (i4 < i2 - 1) {
            int i5 = i4 * i;
            for (int i6 = i3; i6 < i - 1; i6++) {
                int i7 = i5 + i6;
                int i8 = iArr2[i7];
                int i9 = iArr2[i7 - 1];
                int i10 = iArr2[i7 + 1];
                int i11 = iArr2[i7 - i];
                int i12 = iArr2[i7 + i];
                int i13 = (i8 >> 16) & 255;
                int i14 = (i8 >> 8) & 255;
                int i15 = i8 & 255;
                int i16 = (((((i9 >> 16) & 255) + ((i10 >> 16) & 255)) + ((i11 >> 16) & 255)) + ((i12 >> 16) & 255)) >> 2;
                int i17 = (((((i9 >> 8) & 255) + ((i10 >> 8) & 255)) + ((i11 >> 8) & 255)) + ((i12 >> 8) & 255)) >> 2;
                int i18 = ((((i9 & 255) + (i10 & 255)) + (i11 & 255)) + (i12 & 255)) >> 2;
                int iF = f(((i13 - i16) * fE) + i13);
                iArr[i7] = (f(((i14 - i17) * fE) + i14) << 8) | (-16777216) | (iF << 16) | f(((i15 - i18) * fE) + i15);
            }
            i4++;
            i3 = 1;
        }
    }

    public static float[] c(float[] fArr) {
        float[] fArr2 = new float[256];
        float[] fArr3 = new float[4];
        int i = 0;
        int i2 = 0;
        while (i2 < 4) {
            int i3 = i2 + 1;
            fArr3[i2] = (fArr[i3] - fArr[i2]) * 4.0f;
            i2 = i3;
        }
        float[] fArr4 = new float[5];
        fArr4[0] = fArr3[0];
        fArr4[4] = fArr3[3];
        for (int i4 = 1; i4 < 4; i4++) {
            float f2 = fArr3[i4 - 1];
            float f3 = fArr3[i4];
            if (f2 * f3 <= 0.0f) {
                fArr4[i4] = 0.0f;
            } else {
                fArr4[i4] = (f2 + f3) * 0.5f;
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (Math.abs(fArr3[i5]) < 1.0E-6f) {
                fArr4[i5] = 0.0f;
                fArr4[i5 + 1] = 0.0f;
            } else {
                float f4 = fArr4[i5];
                float f5 = fArr3[i5];
                float f6 = f4 / f5;
                int i6 = i5 + 1;
                float f7 = fArr4[i6] / f5;
                float f8 = (f7 * f7) + (f6 * f6);
                if (f8 > 9.0f) {
                    float fSqrt = 3.0f / ((float) Math.sqrt(f8));
                    fArr4[i5] = f6 * fSqrt * fArr3[i5];
                    fArr4[i6] = fSqrt * f7 * fArr3[i5];
                }
            }
        }
        for (int i7 = 256; i < i7; i7 = 256) {
            float f9 = i / 255.0f;
            int iMin = Math.min(3, (int) (f9 * 4.0f));
            float fC = z1.C(iMin, 0.25f, f9, 4.0f);
            float f10 = fC * fC;
            float f11 = f10 * fC;
            float f12 = f10 * 3.0f;
            float f13 = (f11 - (2.0f * f10)) + fC;
            float f14 = (f13 * 0.25f * fArr4[iMin]) + ((((f11 * 2.0f) - f12) + 1.0f) * fArr[iMin]);
            int i8 = iMin + 1;
            fArr2[i] = e(((f11 - f10) * 0.25f * fArr4[i8]) + ((((-2.0f) * f11) + f12) * fArr[i8]) + f14, 0.0f, 1.0f);
            i++;
        }
        return fArr2;
    }

    public static float[] d(ps psVar) {
        float[] fArr = new float[256];
        float f2 = psVar.g * 0.17639999f;
        float f3 = psVar.d * 0.042f;
        float fE = e(0.73f / e(psVar.h, 0.55f, 1.75f), 0.52f, 0.85f);
        float f4 = psVar.j + 0.13f;
        for (int i = 0; i < 256; i++) {
            float f5 = i / 255.0f;
            float f6 = 1.0f - f5;
            float fMax = Math.max(0.0f, f5 - ((0.185f * f4) * ((l(f5, 0.022f, 0.22f) * f6) * f6)));
            float f7 = 1.0f - fMax;
            float fL = (f7 * f7 * f7 * f2 * l(fMax, 0.012f, 0.125f)) + fMax;
            if (fL > fE) {
                float f8 = fL - fE;
                float f9 = 1.0f - fE;
                fL = Math.min(1.0f, (l(fMax, 0.84f, 1.0f) * 0.075f) + ((f8 * f9) / ((f9 * 0.85f) + f8)) + fE);
            }
            fArr[i] = e(fL - (((float) Math.sin((((double) fL) * 3.141592653589793d) * 2.0d)) * f3), 0.0f, 1.0f);
        }
        return fArr;
    }

    public static float e(float f2, float f3, float f4) {
        if (f2 < f3) {
            return f3;
        }
        return f2 > f4 ? f4 : f2;
    }

    public static int f(float f2) {
        int iRound = Math.round(f2);
        if (iRound < 0) {
            return 0;
        }
        if (iRound > 255) {
            return 255;
        }
        return iRound;
    }

    public static String g(String str) {
        String strReplace;
        qs qsVar = d;
        if (str == null || str.trim().isEmpty()) {
            String str2 = qsVar.a;
            strReplace = (str2 == null || str2.trim().isEmpty()) ? "Smooth Camera Custom LUT" : qsVar.a.trim().replace("\"", "'");
        } else {
            strReplace = str.trim().replace("\"", "'");
        }
        os osVar = new os();
        float[] fArr = new float[3];
        StringBuilder sb = new StringBuilder(934618);
        sb.append("# Created with Smooth Camera Experimental LUT Studio\nTITLE \"");
        sb.append(strReplace);
        sb.append("\"\nLUT_3D_SIZE 33\nDOMAIN_MIN 0.0 0.0 0.0\nDOMAIN_MAX 1.0 1.0 1.0\n");
        for (int i = 0; i < 33; i++) {
            float f2 = i * 0.03125f;
            for (int i2 = 0; i2 < 33; i2++) {
                float f3 = i2 * 0.03125f;
                for (int i3 = 0; i3 < 33; i3++) {
                    osVar.a(i3 * 0.03125f, f3, f2, fArr);
                    a(sb, fArr[0]);
                    sb.append(' ');
                    a(sb, fArr[1]);
                    sb.append(' ');
                    a(sb, fArr[2]);
                    sb.append('\n');
                }
            }
        }
        return sb.toString();
    }

    public static synchronized void h(Context context) {
        if (context != null) {
            if (!f) {
                f = true;
                try {
                    SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("smoothcam_experimental_lab", 0);
                    ps psVar = e;
                    psVar.a = sharedPreferences.getBoolean("isp_en", false);
                    psVar.b = e(sharedPreferences.getFloat("isp_sharp", 1.0f), 0.4f, 2.0f);
                    psVar.c = e(sharedPreferences.getFloat("isp_clar", 1.0f), 0.4f, 2.0f);
                    psVar.d = e(sharedPreferences.getFloat("isp_con", 1.0f), 0.55f, 1.65f);
                    psVar.e = e(sharedPreferences.getFloat("isp_sat", 1.0f), 0.5f, 1.6f);
                    psVar.f = e(sharedPreferences.getFloat("isp_vib", 1.0f), 0.0f, 1.8f);
                    psVar.g = e(sharedPreferences.getFloat("isp_shd", 1.0f), 0.4f, 1.8f);
                    psVar.h = e(sharedPreferences.getFloat("isp_hi", 1.0f), 0.55f, 1.75f);
                    psVar.i = e(sharedPreferences.getFloat("isp_nr", 1.0f), 0.25f, 1.9f);
                    psVar.j = e(sharedPreferences.getFloat("isp_dh", 0.0f), 0.0f, 0.3f);
                    psVar.k = e(sharedPreferences.getFloat("isp_warm", 0.0f), -0.18f, 0.18f);
                    psVar.l = e(sharedPreferences.getFloat("isp_tint", 0.0f), -0.14f, 0.14f);
                    psVar.m = e(sharedPreferences.getFloat("isp_vig", 0.0f), 0.0f, 0.45f);
                    psVar.n = Math.max(85, Math.min(100, sharedPreferences.getInt("isp_jpgq", 95)));
                    String string = sharedPreferences.getString("lut_name", "My Custom LUT");
                    qs qsVar = d;
                    if (string == null || string.trim().isEmpty()) {
                        string = "My Custom LUT";
                    }
                    qsVar.a = string;
                    qsVar.f = e(sharedPreferences.getFloat("lut_gamma", 1.0f), 0.5f, 2.0f);
                    qsVar.g = e(sharedPreferences.getFloat("lut_bri", 0.0f), -0.5f, 0.5f);
                    qsVar.h = e(sharedPreferences.getFloat("lut_con", 0.0f), -0.6f, 0.6f);
                    qsVar.i = e(sharedPreferences.getFloat("lut_sat", 0.0f), -1.0f, 1.0f);
                    qsVar.j = e(sharedPreferences.getFloat("lut_vib", 0.0f), -1.0f, 1.0f);
                    qsVar.k = e(sharedPreferences.getFloat("lut_temp", 0.0f), -1.0f, 1.0f);
                    qsVar.l = e(sharedPreferences.getFloat("lut_tint", 0.0f), -1.0f, 1.0f);
                    qsVar.m = e(sharedPreferences.getFloat("lut_fade", 0.0f), 0.0f, 0.35f);
                    qsVar.n = e(sharedPreferences.getFloat("lut_gr", 1.0f), 0.5f, 1.5f);
                    qsVar.o = e(sharedPreferences.getFloat("lut_gg", 1.0f), 0.5f, 1.5f);
                    qsVar.p = e(sharedPreferences.getFloat("lut_gb", 1.0f), 0.5f, 1.5f);
                    for (int i = 0; i < 5; i++) {
                        float f2 = i * 0.25f;
                        qs qsVar2 = d;
                        qsVar2.b[i] = e(sharedPreferences.getFloat("lut_cm_" + i, f2), 0.0f, 1.0f);
                        qsVar2.c[i] = e(sharedPreferences.getFloat("lut_cr_" + i, f2), 0.0f, 1.0f);
                        qsVar2.d[i] = e(sharedPreferences.getFloat("lut_cg_" + i, f2), 0.0f, 1.0f);
                        qsVar2.e[i] = e(sharedPreferences.getFloat("lut_cb_" + i, f2), 0.0f, 1.0f);
                    }
                    for (int i2 = 0; i2 < 6; i2++) {
                        qs qsVar3 = d;
                        qsVar3.q[i2] = e(sharedPreferences.getFloat("lut_hh_" + i2, 0.0f), -30.0f, 30.0f);
                        qsVar3.r[i2] = e(sharedPreferences.getFloat("lut_hs_" + i2, 0.0f), -1.0f, 1.0f);
                        qsVar3.s[i2] = e(sharedPreferences.getFloat("lut_hl_" + i2, 0.0f), -0.5f, 0.5f);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static o20 i(o20 o20Var) {
        if (o20Var == null) {
            o20Var = o20.y;
        }
        ps psVar = e;
        if (!psVar.a) {
            return o20Var;
        }
        o20 o20Var2 = new o20("exp_isp_custom", "Experimental ISP", "SmoothISP Lab", o20Var.d, o20Var.e + 12);
        o20Var2.f = e(o20Var.f * psVar.b, 0.35f, 2.2f);
        o20Var2.j = e(o20Var.j * psVar.c, 0.35f, 2.2f);
        o20Var2.i = e(o20Var.i * psVar.d, 0.5f, 1.85f);
        o20Var2.g = e(o20Var.g * psVar.e, 0.45f, 1.85f);
        o20Var2.h = e(o20Var.h * psVar.f, 0.0f, 1.95f);
        o20Var2.k = e(o20Var.k * psVar.g, 0.35f, 2.0f);
        o20Var2.l = e(o20Var.l * psVar.h, 0.5f, 1.9f);
        o20Var2.m = e(o20Var.m * psVar.i, 0.2f, 2.0f);
        o20Var2.q = e(o20Var.q + psVar.j, 0.0f, 0.38f);
        o20Var2.n = e(o20Var.n + psVar.k, -0.22f, 0.22f);
        o20Var2.o = e(o20Var.o + psVar.l, -0.18f, 0.18f);
        o20Var2.p = e(o20Var.p + psVar.m, 0.0f, 0.5f);
        o20Var2.r = o20Var.r;
        o20Var2.s = o20Var.s;
        o20Var2.t = o20Var.t;
        o20Var2.u = psVar.n;
        o20Var2.v = o20Var.v;
        o20Var2.w = o20Var.w;
        o20Var2.x = o20Var.x;
        return o20Var2;
    }

    public static float j(float[] fArr, float f2) {
        float fE = e(f2, 0.0f, 1.0f) * 255.0f;
        int iMin = Math.min(254, Math.max(0, (int) fE));
        float f3 = fE - iMin;
        float f4 = fArr[iMin];
        return z1.a(fArr[iMin + 1], f4, f3, f4);
    }

    public static synchronized void k(Context context) {
        if (context == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences("smoothcam_experimental_lab", 0).edit();
            ps psVar = e;
            SharedPreferences.Editor editorPutInt = editorEdit.putBoolean("isp_en", psVar.a).putFloat("isp_sharp", psVar.b).putFloat("isp_clar", psVar.c).putFloat("isp_con", psVar.d).putFloat("isp_sat", psVar.e).putFloat("isp_vib", psVar.f).putFloat("isp_shd", psVar.g).putFloat("isp_hi", psVar.h).putFloat("isp_nr", psVar.i).putFloat("isp_dh", psVar.j).putFloat("isp_warm", psVar.k).putFloat("isp_tint", psVar.l).putFloat("isp_vig", psVar.m).putInt("isp_jpgq", psVar.n);
            qs qsVar = d;
            editorPutInt.putString("lut_name", qsVar.a).putFloat("lut_gamma", qsVar.f).putFloat("lut_bri", qsVar.g).putFloat("lut_con", qsVar.h).putFloat("lut_sat", qsVar.i).putFloat("lut_vib", qsVar.j).putFloat("lut_temp", qsVar.k).putFloat("lut_tint", qsVar.l).putFloat("lut_fade", qsVar.m).putFloat("lut_gr", qsVar.n).putFloat("lut_gg", qsVar.o).putFloat("lut_gb", qsVar.p);
            for (int i = 0; i < 5; i++) {
                qs qsVar2 = d;
                editorEdit.putFloat("lut_cm_" + i, qsVar2.b[i]).putFloat("lut_cr_" + i, qsVar2.c[i]).putFloat("lut_cg_" + i, qsVar2.d[i]).putFloat("lut_cb_" + i, qsVar2.e[i]);
            }
            for (int i2 = 0; i2 < 6; i2++) {
                qs qsVar3 = d;
                editorEdit.putFloat("lut_hh_" + i2, qsVar3.q[i2]).putFloat("lut_hs_" + i2, qsVar3.r[i2]).putFloat("lut_hl_" + i2, qsVar3.s[i2]);
            }
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    public static float l(float f2, float f3, float f4) {
        if (f2 <= f3) {
            return 0.0f;
        }
        if (f2 >= f4) {
            return 1.0f;
        }
        float f5 = (f2 - f3) / (f4 - f3);
        return z1.C(f5, 2.0f, 3.0f, f5 * f5);
    }
}
