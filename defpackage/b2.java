package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Log;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: loaded from: classes.dex */
public final class b2 {
    public static final float[] w0 = {-0.35024f, 0.0921f, -0.46001f, 0.43921f, 0.03409f, -0.12938f, 1.13349f, 0.68517f, 0.0639f, -0.3057f, 0.32134f, 0.8005f, 0.40518f, -0.00769f, -0.22028f, 0.70577f, 0.51073f, 0.70023f, -0.31249f, 0.54837f, -0.10211f, -0.41147f, 0.64381f, -0.3814f, -0.74034f, 0.40499f, 0.3301f, 0.29433f, -0.13582f, -0.57493f, 0.39347f, 0.58198f, -0.00221f, -0.48045f, -0.29905f, 0.90439f, 0.75746f, 0.54256f, -0.30281f, -0.60717f, 0.23833f, 0.19399f, -0.20788f, 0.36465f, -0.38712f, 0.14164f, 0.39117f, 0.85753f, 0.46119f, 0.99902f, 0.73478f, -0.74378f, 0.68658f, 0.91447f, 0.2353f, -0.78808f, 0.64988f, 0.4175f, -0.62342f, -1.70382f, -0.65298f, -0.71275f, -0.36065f, -0.38356f, 1.22224f, -0.4362f, 0.68805f, 0.54001f, 0.433f, -0.48007f, -0.2022f, 0.87847f, -0.08391f, -0.28963f, -0.16169f, 0.52018f, 0.04179f, -0.61138f, -0.27363f, 0.04549f, -0.66677f, -0.36294f, -0.07895f, 0.21236f, 0.36619f, 1.01106f, 0.00661f, -1.01941f, -0.56357f, 0.00201f, -0.38041f, -0.60243f, 0.08436f, -0.47289f, -0.52858f, -0.18353f, 0.30633f, 0.59684f, -0.1951f, -0.11071f, 0.80474f, -0.49309f, 0.15808f, 0.88492f, 0.07549f, 0.15796f, 0.31543f, 0.16969f, -0.04861f, 0.57286f, -0.56006f, -0.33066f, -0.41566f, -0.1048f, -0.20215f, -1.00629f, 0.05005f, -0.23161f, -0.05128f, 0.46688f, -0.52722f, -0.70661f, 0.2379f, 0.05701f, -0.2489f, -0.21485f, 0.3632f, 0.198f, 0.02364f, 0.28175f, -0.08306f, -0.00893f, 0.39572f, 1.00794f, 0.06507f, -0.01316f, -0.03978f, 0.47318f, 0.4802f, -0.54561f, -0.24913f, 0.36889f, -0.09753f, -0.51601f, -0.43014f, -0.0772f, -0.20045f, 0.51205f, -0.9485f, -0.64644f, 0.24036f, 0.26086f, 0.16125f, -0.30111f, -0.43977f, 0.65944f, 0.80039f, -0.07922f, -0.01867f, -0.8284f, -1.08243f, 0.85171f, -0.1153f, -0.29662f, -0.23373f, -0.39137f, -0.29873f, 0.19284f, -0.49526f, 0.34869f, 0.37405f, 0.79414f, 0.0251f, 0.4711f, 0.26002f, 0.03048f, -0.67852f, -0.23179f, 0.18332f, 0.35958f, 0.25942f, 0.22064f, 0.06874f, -0.05983f, -0.55087f, 0.96923f, -0.06722f, 0.12352f, -0.52906f, -0.24174f, 0.30078f, -0.64658f, 1.19069f, 1.10905f, 0.09127f, -0.63011f, 0.36889f, 0.42107f, 0.16902f, -0.19719f, 0.43812f, 0.78796f, 0.16136f, -0.30088f, -0.7122f, 0.03287f, 0.43432f, -0.20262f, 0.38595f, -0.56843f, 0.03264f, 0.13685f, 0.96333f, -0.6174f, 0.08545f, 0.1287f, 0.12914f, 0.11821f, -0.24858f, 1.19048f, -0.84041f, 0.68207f, 0.51816f, -0.48963f, -0.85512f, -0.21094f, -0.4345f, 0.91739f, 0.35593f, 0.21358f, -0.65254f, -1.03274f, -1.47849f, -0.03276f, 0.0334f, -0.57165f, -0.24754f, 0.20941f, 0.89296f, -0.15817f, 0.41809f, -0.27482f, -0.04701f, 0.27283f, 0.11554f, 0.0427f, -0.39027f, 0.19959f, 0.29482f, -0.06641f, 0.23811f, 0.88118f, 0.37094f, -0.2212f, 0.11551f, 0.0695f, 0.12304f, 0.0103f, 0.32358f, 0.75142f, -0.05296f, 0.21926f, -0.25244f, -0.12855f, 0.37688f, 0.17092f, 0.31633f, 0.36103f, -0.33731f, 0.54693f, -0.19009f, -0.15314f, 0.16867f, 0.12198f, -0.43655f, 0.34495f, 0.05386f, 0.23946f, -0.41683f, -0.02306f, 0.17895f, 0.18471f, 0.05722f, 0.46485f, 8.2E-4f, -0.39536f, -0.00768f, 0.41524f};
    public static final float[] x0 = {0.77868f, 0.2051f, 0.39965f, -0.11429f, 0.44758f, 0.70631f, -0.19546f, -0.13175f, 0.48292f, 0.57177f, -0.16483f, -0.02721f, -0.05193f, -0.19491f, -0.09236f, -0.11761f, 1.24322f, -0.1993f, 0.47145f, 0.74763f, 0.55616f, 0.0f, -0.24064f, 0.26725f};
    public static final float[] y0 = {-0.72452f, -0.6037f, -0.74708f, 0.65952f, -0.67786f, -0.38081f, 0.44629f, 0.66618f, -0.67209f, -0.88479f, -0.28792f, 0.518f, 0.77935f, 0.54065f, 0.26346f, 0.07355f, -1.21278f, 0.56392f, -0.78244f, -0.89525f, -0.97228f, 0.18599f, 0.25155f, -0.38343f};
    public float[][][] B;
    public float[][][] C;
    public float[] D;
    public float[] E;
    public float[] F;
    public float[] G;
    public float[][][] H;
    public float[][] I;
    public float[][] J;
    public float[] K;
    public final Context b;
    public final boolean c;
    public final if0 d;
    public HandlerThread e;
    public Handler f;
    public Interpreter j;
    public Interpreter k;
    public ByteBuffer l;
    public ByteBuffer r;
    public final float[] a = new float[12];
    public volatile boolean g = false;
    public volatile boolean h = false;
    public long i = 0;
    public final float[][] m = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 1, 1);
    public final float[] n = new float[27648];
    public int o = 320;
    public int p = 320;
    public boolean q = true;
    public int[] s = new int[0];
    public int t = 25;
    public int u = 0;
    public int v = 1;
    public int w = 2;
    public int x = 3;
    public boolean y = false;
    public int z = 0;
    public int A = 90;
    public final HashMap L = new HashMap();
    public final int[] M = new int[12288];
    public final float[] N = new float[12288];
    public final float[] O = new float[12288];
    public final float[] P = new float[12513];
    public final float[] Q = new float[128];
    public boolean R = false;
    public float S = 0.15f;
    public float T = 0.15f;
    public float U = 0.85f;
    public float V = 0.85f;
    public float W = 1.0f;
    public boolean X = false;
    public float Y = 0.0f;
    public float Z = 0.0f;
    public float a0 = 0.0f;
    public float b0 = 0.0f;
    public int c0 = -1;
    public boolean d0 = false;
    public String e0 = null;
    public int f0 = 0;
    public int g0 = -1;
    public int h0 = 0;
    public volatile boolean i0 = false;
    public volatile float j0 = 1.0f;
    public float k0 = 1.0f;
    public float l0 = 1.0f;
    public float m0 = 0.5f;
    public float n0 = 0.5f;
    public volatile float o0 = 0.0f;
    public volatile float p0 = 0.0f;
    public boolean q0 = false;
    public final float[] r0 = new float[256];
    public String s0 = "";
    public String t0 = "";
    public volatile RectF[] u0 = null;
    public volatile float v0 = 0.0f;

    public b2(Context context, boolean z, if0 if0Var) {
        this.b = context.getApplicationContext();
        this.c = z;
        this.d = if0Var;
    }

    public static String c(boolean z, boolean z2, boolean z3, boolean z4, int i, String str, float f, float f2) {
        if (z) {
            return r7.c("ai_compose_ideal");
        }
        if (z3 && z2) {
            if (str == null) {
                str = "Portrait";
            }
            return r7.b("ai_insight_portrait", str, Float.valueOf(f));
        }
        if (z2 && i >= 39 && i <= 55) {
            if (str == null) {
                str = "Food";
            }
            return r7.b("ai_insight_food", str, Float.valueOf(f));
        }
        if (!z2 || str == null) {
            return (z4 || f2 > 155.0f) ? r7.b("ai_insight_outdoor", Float.valueOf(f)) : r7.b("ai_insight_indoor", Float.valueOf(f));
        }
        return r7.b("ai_insight_subject", str, Float.valueOf(f));
    }

    public static float d(float f) {
        float f2 = 0.0f;
        if (f >= 0.0f) {
            f2 = 1.0f;
            if (f <= 1.0f) {
                return f;
            }
        }
        return f2;
    }

    public static String e(int i) {
        switch (i) {
            case 0:
                return "Portrait";
            case 1:
            case 2:
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return "Vehicle";
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                return "Street";
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                return "Animal";
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
                return "Lifestyle";
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
                return "Sport";
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
                return "Drink";
            case 46:
            case 47:
            case NativeBridge.FRAME_RESULT_BYTES /* 48 */:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
                return "Food";
            case 56:
            case 57:
            case 59:
            case 60:
            case 61:
                return "Interior";
            case 58:
                return "Plant";
            case 62:
                return "Screen";
            case 63:
                return "Laptop";
            case NativeBridge.MAX_SENSOR_BATCH /* 64 */:
            case 65:
            case 66:
                return "Workspace";
            case 67:
                return "Phone";
            case 68:
            case 69:
            case 70:
            case 71:
            case 72:
                return "Home";
            case 73:
                return "Book";
            case 74:
                return "Clock";
            case 75:
                return "Decor";
            case 76:
            default:
                return "Object";
            case 77:
                return "Toy";
        }
    }

    public static float g(float[] fArr) {
        float f = -0.18744f;
        for (int i = 0; i < 24; i++) {
            float f2 = x0[i];
            for (int i2 = 0; i2 < 12; i2++) {
                f2 += fArr[i2] * w0[(i2 * 24) + i];
            }
            if (f2 > 0.0f) {
                f = (f2 * y0[i]) + f;
            }
        }
        return 1.0f / (((float) Math.exp(-Math.max(-15.0f, Math.min(15.0f, f)))) + 1.0f);
    }

    /* JADX WARN: Code duplicated, block: B:150:0x0361  */
    /* JADX WARN: Code duplicated, block: B:187:0x044e  */
    /* JADX WARN: Code duplicated, block: B:192:0x045a  */
    /* JADX WARN: Code duplicated, block: B:194:0x0460 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:198:0x0468  */
    /* JADX WARN: Code duplicated, block: B:215:0x04e8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:227:0x0523  */
    /* JADX WARN: Code duplicated, block: B:229:0x052b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:235:0x0539  */
    /* JADX WARN: Code duplicated, block: B:237:0x053d  */
    /* JADX WARN: Code duplicated, block: B:238:0x0558  */
    /* JADX WARN: Code duplicated, block: B:240:0x055c  */
    /* JADX WARN: Code duplicated, block: B:251:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:254:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:256:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:262:0x063a  */
    /* JADX WARN: Code duplicated, block: B:264:0x0642  */
    /* JADX WARN: Code duplicated, block: B:268:0x064b  */
    /* JADX WARN: Code duplicated, block: B:271:0x0652  */
    /* JADX WARN: Code duplicated, block: B:272:0x0654  */
    /* JADX WARN: Code duplicated, block: B:276:0x065e  */
    /* JADX WARN: Code duplicated, block: B:278:0x069d  */
    /* JADX WARN: Code duplicated, block: B:284:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:286:0x06af  */
    /* JADX WARN: Code duplicated, block: B:293:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:299:0x070e  */
    /* JADX WARN: Code duplicated, block: B:300:0x0711  */
    /* JADX WARN: Code duplicated, block: B:303:0x0720  */
    /* JADX WARN: Code duplicated, block: B:307:0x0733  */
    /* JADX WARN: Code duplicated, block: B:309:0x074e  */
    /* JADX WARN: Code duplicated, block: B:311:0x0775  */
    /* JADX WARN: Code duplicated, block: B:314:0x078b  */
    /* JADX WARN: Code duplicated, block: B:316:0x078e  */
    /* JADX WARN: Code duplicated, block: B:319:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:324:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:326:0x080c A[LOOP:8: B:325:0x080a->B:326:0x080c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:331:0x083e  */
    /* JADX WARN: Code duplicated, block: B:333:0x0853  */
    /* JADX WARN: Code duplicated, block: B:338:0x08ba  */
    /* JADX WARN: Code duplicated, block: B:340:0x08c8  */
    /* JADX WARN: Code duplicated, block: B:342:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:345:0x08e0  */
    /* JADX WARN: Code duplicated, block: B:346:0x08e8  */
    /* JADX WARN: Code duplicated, block: B:349:0x08f2  */
    /* JADX WARN: Code duplicated, block: B:350:0x08f8  */
    /* JADX WARN: Code duplicated, block: B:353:0x0904  */
    /* JADX WARN: Code duplicated, block: B:355:0x0911  */
    /* JADX WARN: Code duplicated, block: B:358:0x091a  */
    /* JADX WARN: Code duplicated, block: B:359:0x0925  */
    /* JADX WARN: Code duplicated, block: B:362:0x0964  */
    /* JADX WARN: Code duplicated, block: B:365:0x098f  */
    /* JADX WARN: Code duplicated, block: B:367:0x0997  */
    /* JADX WARN: Code duplicated, block: B:368:0x0999  */
    /* JADX WARN: Code duplicated, block: B:370:0x099e  */
    /* JADX WARN: Code duplicated, block: B:371:0x09a1  */
    /* JADX WARN: Code duplicated, block: B:373:0x09a5  */
    /* JADX WARN: Code duplicated, block: B:375:0x09ee  */
    /* JADX WARN: Code duplicated, block: B:379:0x09f8  */
    /* JADX WARN: Code duplicated, block: B:381:0x09ff  */
    /* JADX WARN: Code duplicated, block: B:384:0x0a0a  */
    /* JADX WARN: Code duplicated, block: B:387:0x0a16  */
    /* JADX WARN: Code duplicated, block: B:388:0x0a1a  */
    /* JADX WARN: Code duplicated, block: B:391:0x0a6c  */
    /* JADX WARN: Code duplicated, block: B:394:0x0b04  */
    /* JADX WARN: Code duplicated, block: B:396:0x0b09  */
    /* JADX WARN: Code duplicated, block: B:399:0x0b0f  */
    /* JADX WARN: Code duplicated, block: B:400:0x0b12  */
    /* JADX WARN: Code duplicated, block: B:403:0x0b1d  */
    /* JADX WARN: Code duplicated, block: B:404:0x0b20  */
    /* JADX WARN: Code duplicated, block: B:407:0x0b26  */
    /* JADX WARN: Code duplicated, block: B:409:0x0b3f  */
    /* JADX WARN: Code duplicated, block: B:412:0x0b4d  */
    /* JADX WARN: Code duplicated, block: B:416:0x0b5c  */
    /* JADX WARN: Code duplicated, block: B:418:0x0b64  */
    /* JADX WARN: Code duplicated, block: B:422:0x0b6e  */
    /* JADX WARN: Code duplicated, block: B:428:0x0c1d  */
    /* JADX WARN: Code duplicated, block: B:471:0x0d3d  */
    /* JADX WARN: Code duplicated, block: B:473:0x0d42  */
    /* JADX WARN: Code duplicated, block: B:475:0x0d56  */
    /* JADX WARN: Code duplicated, block: B:476:0x0d59  */
    /* JADX WARN: Code duplicated, block: B:479:0x0d5f  */
    /* JADX WARN: Code duplicated, block: B:480:0x0d63  */
    /* JADX WARN: Code duplicated, block: B:483:0x0d7f  */
    /* JADX WARN: Code duplicated, block: B:484:0x0d86  */
    /* JADX WARN: Code duplicated, block: B:488:0x0da2  */
    /* JADX WARN: Code duplicated, block: B:491:0x0dc0  */
    /* JADX WARN: Code duplicated, block: B:498:0x0dd4  */
    /* JADX WARN: Code duplicated, block: B:501:0x0dde  */
    /* JADX WARN: Code duplicated, block: B:502:0x0dea  */
    /* JADX WARN: Code duplicated, block: B:504:0x0e1e  */
    /* JADX WARN: Code duplicated, block: B:507:0x0e5e  */
    /* JADX WARN: Code duplicated, block: B:510:0x0e78  */
    /* JADX WARN: Code duplicated, block: B:517:0x0e9a  */
    /* JADX WARN: Code duplicated, block: B:519:0x0e9d  */
    /* JADX WARN: Code duplicated, block: B:521:0x0eaa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:522:0x0eac  */
    /* JADX WARN: Code duplicated, block: B:524:0x0ec2  */
    /* JADX WARN: Code duplicated, block: B:573:0x0856 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:574:0x0c05 A[EDGE_INSN: B:574:0x0c05->B:426:0x0c05 BREAK  A[LOOP:10: B:336:0x08af->B:425:0x0bcf], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:578:0x0b78 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:581:0x0b65 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x024e  */
    public final a2 a(Bitmap bitmap, Bitmap bitmap2) {
        int i;
        int i2;
        float fD;
        float fD2;
        float fD3;
        boolean z;
        boolean z2;
        float f;
        boolean z3;
        boolean z4;
        float f2;
        String str;
        int i3;
        boolean z5;
        boolean z6;
        float f3;
        int i4;
        float f4;
        int i5;
        int i6;
        float f5;
        float f6;
        float f7;
        float f8;
        int i7;
        String str2;
        float f9;
        float f10;
        float f11;
        float f12;
        boolean z7;
        float length;
        float f13;
        float f14;
        float f15;
        float f16;
        int i8;
        int i9;
        int i10;
        int i11;
        float fMax;
        int i12;
        int i13;
        float f17;
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4;
        float[] fArr5;
        float[] fArr6;
        float[] fArr7;
        float[] fArr8;
        float f18;
        float f19;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        int i14;
        float f26;
        float f27;
        float f28;
        float f29;
        float f30;
        boolean z8;
        float f31;
        float fMax2;
        float f32;
        float fMin;
        boolean z9;
        float fMax3;
        float fMax4;
        boolean z10;
        String str3;
        String str4;
        String strC;
        float fMax5;
        float f33;
        float f34;
        float f35;
        float fMax6;
        float f36;
        float f37;
        float f38;
        int i15;
        int i16;
        float f39;
        float f40;
        float f41;
        float f42;
        float f43;
        float[] fArr9;
        int i17;
        int i18;
        float f44;
        float f45;
        float f46;
        float f47;
        float f48;
        float[] fArr10;
        float[] fArr11;
        float[] fArr12;
        float fMax7;
        float f49;
        float f50;
        float f51;
        float f52;
        float f53;
        float f54;
        float f55;
        float fMax8;
        float fMax9;
        float f56;
        float f57;
        float f58;
        float f59;
        int i19;
        int i20;
        float fAbs;
        float f60;
        float f61;
        float f62;
        float f63;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        float f64;
        int i26;
        int i27;
        float fAbs2;
        float f65;
        int i28;
        float fAbs3;
        float fAbs4;
        int i29;
        boolean z11;
        boolean z12;
        int i30;
        int i31;
        float f66;
        float f67;
        float f68;
        int i32;
        RectF rectF;
        float f69;
        int i33;
        float f70;
        int i34;
        int i35;
        float f71;
        float f72;
        float fSqrt;
        int i36;
        float f73;
        boolean z13;
        float f74;
        float f75;
        float f76;
        int i37 = 1;
        if (this.i0 && this.R) {
            return l(bitmap);
        }
        float f77 = -1.0f;
        float f78 = 1.0f;
        int i38 = 0;
        String strE = null;
        if (this.j == null || bitmap2 == null) {
            i = 0;
            i2 = -1;
            fD = 0.0f;
            fD2 = 0.0f;
            fD3 = 0.0f;
            z = false;
            z2 = false;
            f = 0.0f;
        } else {
            int[] iArr = this.s;
            int i39 = this.o;
            bitmap2.getPixels(iArr, 0, i39, 0, 0, i39, this.p);
            this.r.rewind();
            if (!this.q) {
                int i40 = 0;
                while (true) {
                    int[] iArr2 = this.s;
                    if (i40 >= iArr2.length) {
                        break;
                    }
                    int i41 = iArr2[i40];
                    this.r.putFloat(((i41 >> 16) & 255) / 255.0f);
                    this.r.putFloat(((i41 >> 8) & 255) / 255.0f);
                    this.r.putFloat((i41 & 255) / 255.0f);
                    i40++;
                }
            } else {
                int i42 = 0;
                while (true) {
                    int[] iArr3 = this.s;
                    if (i42 >= iArr3.length) {
                        break;
                    }
                    int i43 = iArr3[i42];
                    this.r.put((byte) ((i43 >> 16) & 255));
                    this.r.put((byte) ((i43 >> 8) & 255));
                    this.r.put((byte) (i43 & 255));
                    i42++;
                }
            }
            this.r.rewind();
            try {
                this.j.runForMultipleInputsOutputs(new Object[]{this.r}, this.L);
                if (!this.y || this.B == null || this.C == null || this.D == null) {
                    float[] fArr13 = this.K;
                    if (fArr13 == null || this.J == null || this.H == null || this.I == null) {
                        i2 = -1;
                        fD = 0.0f;
                        fD2 = 0.0f;
                        fD3 = 0.0f;
                        z = false;
                        z2 = false;
                        i33 = 0;
                        f = 0.0f;
                    } else {
                        char c = 0;
                        int iMin = Math.min(this.t, Math.max(0, Math.round(fArr13[0])));
                        int i44 = 0;
                        z = false;
                        z2 = false;
                        i33 = 0;
                        float f79 = -1.0f;
                        i2 = -1;
                        float f80 = 0.0f;
                        float f81 = 0.0f;
                        fD3 = 0.0f;
                        fD = 0.0f;
                        while (i44 < iMin) {
                            try {
                                float f82 = this.J[c][i44];
                                if (f82 < 0.38f) {
                                    i34 = iMin;
                                    i35 = i2;
                                    f70 = f80;
                                    f71 = f81;
                                    f81 = f71;
                                    f80 = f70;
                                    i36 = 1;
                                } else {
                                    float fD4 = d(this.H[c][i44][c]);
                                    float fD5 = d(this.H[c][i44][1]);
                                    float fD6 = d(this.H[c][i44][2]);
                                    float fD7 = d(this.H[c][i44][3]);
                                    float f83 = (fD7 - fD5) * (fD6 - fD4);
                                    if (f83 < 0.02f || f83 > 0.88f) {
                                        i34 = iMin;
                                        i35 = i2;
                                        f70 = f80;
                                        f71 = f81;
                                    } else {
                                        int iRound = Math.round(this.I[0][i44]);
                                        i34 = iMin;
                                        float f84 = iRound == 0 ? 1.65f : (iRound < 14 || iRound > 23) ? 1.0f : 1.4f;
                                        float f85 = (fD5 + fD7) * 0.5f;
                                        float f86 = (fD4 + fD6) * 0.5f;
                                        i35 = i2;
                                        f70 = f80;
                                        try {
                                            float fHypot = 1.15f - (((float) Math.hypot(f85 - 0.5f, f86 - 0.5f)) * 0.35f);
                                            if (this.X) {
                                                float f87 = (this.Y + this.a0) * 0.5f;
                                                float f88 = (this.Z + this.b0) * 0.5f;
                                                if (iRound != this.c0) {
                                                    double d = f85 - f87;
                                                    f71 = f81;
                                                    try {
                                                        if (Math.hypot(d, f86 - f88) < 0.18000000715255737d) {
                                                        }
                                                        fSqrt = ((float) Math.sqrt(f83)) * f82 * f84 * fHypot * f72;
                                                        if (iRound == 0 && f82 >= 0.45f) {
                                                            i33++;
                                                        }
                                                        if (fSqrt > f79) {
                                                            if (iRound != 0 || (iRound >= 14 && iRound <= 23)) {
                                                                z2 = true;
                                                            } else {
                                                                z2 = false;
                                                            }
                                                            try {
                                                                i35 = iRound;
                                                                f79 = fSqrt;
                                                                strE = e(iRound);
                                                                f81 = fD4;
                                                                fD = fD6;
                                                                f80 = fD5;
                                                                fD3 = fD7;
                                                                i36 = 1;
                                                                z = true;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                i2 = iRound;
                                                                f69 = fD4;
                                                                fD = fD6;
                                                                fD2 = fD5;
                                                                fD3 = fD7;
                                                                z = true;
                                                                Log.w("AiCompose", "TFLite infer fallback to saliency: " + th.getMessage());
                                                                f = f69;
                                                                i = i33;
                                                                RectF[] rectFArr = this.u0;
                                                                if (z) {
                                                                    z3 = z;
                                                                    z4 = z2;
                                                                    f2 = f;
                                                                } else {
                                                                    z3 = z;
                                                                    z4 = z2;
                                                                    f2 = f;
                                                                }
                                                                if (z3) {
                                                                    strE = "Group";
                                                                }
                                                                str = strE;
                                                                if (!z3) {
                                                                    if (!this.X) {
                                                                        this.Y = fD2;
                                                                        this.Z = f2;
                                                                        this.a0 = fD3;
                                                                        this.b0 = fD;
                                                                        this.c0 = i2;
                                                                        this.d0 = z4;
                                                                        this.e0 = str;
                                                                        this.X = true;
                                                                        this.f0 = 0;
                                                                        this.g0 = -1;
                                                                        this.h0 = 0;
                                                                    } else if (i2 != this.c0) {
                                                                        float f89 = this.Y;
                                                                        this.Y = z1.a(fD2, f89, 0.32f, f89);
                                                                        float f90 = this.Z;
                                                                        this.Z = z1.a(f2, f90, 0.32f, f90);
                                                                        float f91 = this.a0;
                                                                        this.a0 = z1.a(fD3, f91, 0.32f, f91);
                                                                        float f92 = this.b0;
                                                                        this.b0 = z1.a(fD, f92, 0.32f, f92);
                                                                        this.c0 = i2;
                                                                        this.d0 = z4;
                                                                        this.e0 = str;
                                                                        this.f0 = 0;
                                                                        this.g0 = -1;
                                                                        this.h0 = 0;
                                                                    } else {
                                                                        float f810 = this.Y;
                                                                        this.Y = z1.a(fD2, f810, 0.32f, f810);
                                                                        float f93 = this.Z;
                                                                        this.Z = z1.a(f2, f93, 0.32f, f93);
                                                                        float f94 = this.a0;
                                                                        this.a0 = z1.a(fD3, f94, 0.32f, f94);
                                                                        float f95 = this.b0;
                                                                        this.b0 = z1.a(fD, f95, 0.32f, f95);
                                                                        this.c0 = i2;
                                                                        this.d0 = z4;
                                                                        this.e0 = str;
                                                                        this.f0 = 0;
                                                                        this.g0 = -1;
                                                                        this.h0 = 0;
                                                                    }
                                                                    fD2 = this.Y;
                                                                    f2 = this.Z;
                                                                    fD3 = this.a0;
                                                                    fD = this.b0;
                                                                } else {
                                                                    if (this.X) {
                                                                    }
                                                                    this.X = false;
                                                                    this.f0 = 0;
                                                                    this.g0 = -1;
                                                                    this.h0 = 0;
                                                                }
                                                                z6 = z3;
                                                                z5 = z4;
                                                                bitmap.getPixels(this.M, 0, 96, 0, 0, 96, 128);
                                                                int i45 = i2;
                                                                f3 = 0.0f;
                                                                f4 = 0.0f;
                                                                i5 = 0;
                                                                i6 = 0;
                                                                f5 = 0.0f;
                                                                f6 = 0.0f;
                                                                f7 = 0.0f;
                                                                f8 = 0.0f;
                                                                i7 = 0;
                                                                for (i4 = 128; i7 < i4; i4 = 128) {
                                                                    i29 = i7 * 96;
                                                                    if (i7 >= 8) {
                                                                        z11 = true;
                                                                    } else {
                                                                        z11 = true;
                                                                    }
                                                                    if (i7 < 48) {
                                                                        z12 = true;
                                                                    } else {
                                                                        z12 = false;
                                                                    }
                                                                    float f96 = fD;
                                                                    float f97 = fD3;
                                                                    i30 = 0;
                                                                    while (i30 < 96) {
                                                                        int i46 = i29 + i30;
                                                                        float f98 = f2;
                                                                        int i47 = this.M[i46];
                                                                        float f99 = fD2;
                                                                        int i48 = (i47 >> 16) & 255;
                                                                        int i49 = i7;
                                                                        int i50 = (i47 >> 8) & 255;
                                                                        int i51 = i47 & 255;
                                                                        i31 = i5;
                                                                        f66 = i48;
                                                                        f67 = i50;
                                                                        f68 = i51;
                                                                        float f100 = (f68 * 0.114f) + (f67 * 0.587f) + (f66 * 0.299f);
                                                                        this.N[i46] = f100;
                                                                        f3 += f66;
                                                                        f4 += f67;
                                                                        f5 += f68;
                                                                        if (z11) {
                                                                            f6 += f66;
                                                                            f7 += f67;
                                                                            f8 += f68;
                                                                            i32 = 1;
                                                                            i6++;
                                                                        } else {
                                                                            f6 += f66;
                                                                            f7 += f67;
                                                                            f8 += f68;
                                                                            i32 = 1;
                                                                            i6++;
                                                                        }
                                                                        i5 = !z12 ? i31 : i31;
                                                                        i30 += i32;
                                                                        f2 = f98;
                                                                        fD2 = f99;
                                                                        i7 = i49;
                                                                    }
                                                                    i7++;
                                                                    str = str;
                                                                    fD = f96;
                                                                    fD3 = f97;
                                                                    f2 = f2;
                                                                    fD2 = fD2;
                                                                }
                                                                str2 = str;
                                                                f9 = f2;
                                                                f10 = fD;
                                                                f11 = fD2;
                                                                f12 = fD3;
                                                                if (i5 / Math.max(1, 4608) > 0.24f) {
                                                                    z7 = true;
                                                                } else {
                                                                    z7 = false;
                                                                }
                                                                length = 1.0f / this.M.length;
                                                                f13 = f3 * length;
                                                                float f101 = f4 * length;
                                                                float f102 = f5 * length;
                                                                if (i6 > 0) {
                                                                    length = 1.0f / i6;
                                                                }
                                                                f14 = f6 * length;
                                                                f15 = f7 * length;
                                                                f16 = f8 * length;
                                                                Arrays.fill(this.Q, 0.0f);
                                                                while (i8 < 128) {
                                                                    i27 = i8 * 96;
                                                                    fAbs2 = 1.0f - ((Math.abs((i8 / 128.0f) - 0.5f) * 0.18f) * 2.0f);
                                                                    f65 = 0.0f;
                                                                    i28 = 0;
                                                                    for (i26 = 96; i28 < i26; i26 = 96) {
                                                                        int i52 = i27 + i28;
                                                                        int i53 = this.M[i52];
                                                                        float f103 = ((i53 >> 16) & 255) - f14;
                                                                        float f104 = ((i53 >> 8) & 255) - f15;
                                                                        float f105 = (i53 & 255) - f16;
                                                                        float fSqrt2 = ((float) Math.sqrt((f105 * f105) + ((f104 * f104) + (f103 * f103)))) / 255.0f;
                                                                        if (i28 > 0) {
                                                                            fAbs3 = 0.0f;
                                                                        } else {
                                                                            fAbs3 = 0.0f;
                                                                        }
                                                                        if (i8 > 0) {
                                                                            fAbs4 = 0.0f;
                                                                        } else {
                                                                            fAbs4 = 0.0f;
                                                                        }
                                                                        f65 += fAbs4;
                                                                        this.O[i52] = ((fSqrt2 * 0.48f) + (Math.min(1.0f, (fAbs3 + fAbs4) / 140.0f) * 0.52f)) * (1.0f - ((Math.abs((i28 / 96.0f) - 0.5f) * 0.15f) * 2.0f)) * fAbs2;
                                                                        i28++;
                                                                        i27 = i27;
                                                                    }
                                                                    this.Q[i8] = f65 / 96.0f;
                                                                }
                                                                i9 = 1;
                                                                Arrays.fill(this.P, 0.0f);
                                                                i10 = 1;
                                                                i11 = 128;
                                                                while (i10 <= i11) {
                                                                    int i54 = i10 - 1;
                                                                    i22 = i54 * 96;
                                                                    i23 = i10 * 97;
                                                                    i24 = i54 * 97;
                                                                    i25 = i9;
                                                                    f64 = 0.0f;
                                                                    for (i21 = 96; i25 <= i21; i21 = 96) {
                                                                        f64 += this.O[(i25 - 1) + i22];
                                                                        float[] fArr14 = this.P;
                                                                        fArr14[i23 + i25] = fArr14[i24 + i25] + f64;
                                                                        i25 += i9;
                                                                    }
                                                                    i10 += i9;
                                                                    i11 = 128;
                                                                    i9 = 1;
                                                                }
                                                                fMax = Math.max(0.001f, this.P[12512]);
                                                                i12 = 20;
                                                                i13 = 42;
                                                                while (i12 <= 107) {
                                                                    float[] fArr15 = this.Q;
                                                                    int i55 = i12 + 1;
                                                                    f63 = ((fArr15[i12 - 1] + fArr15[i55]) * 0.5f) + fArr15[i12];
                                                                    if (f63 > f77) {
                                                                        i13 = i12;
                                                                        f77 = f63;
                                                                    }
                                                                    i12 = i55;
                                                                }
                                                                f17 = i13 / 128.0f;
                                                                fArr = new float[]{-1.0E9f, -1.0E9f, -1.0E9f, -1.0E9f};
                                                                fArr2 = new float[4];
                                                                fArr3 = new float[4];
                                                                fArr4 = new float[4];
                                                                fArr5 = new float[4];
                                                                fArr6 = new float[]{0.38f, 0.46f, 0.56f};
                                                                fArr7 = new float[]{0.26f, 0.36f, 0.46f, 0.54f, 0.64f, 0.74f};
                                                                fArr8 = new float[]{0.34f, 0.42f, 0.48f, 0.54f};
                                                                float f106 = this.S;
                                                                float f107 = this.U;
                                                                f18 = (f106 + f107) * 0.5f;
                                                                f19 = (this.T + this.V) * 0.5f;
                                                                f20 = f107 - f106;
                                                                f21 = 0.16f;
                                                                f22 = 0.7f;
                                                                f23 = -1.0E9f;
                                                                f24 = 0.78f;
                                                                f25 = 0.16f;
                                                                i14 = 0;
                                                                while (true) {
                                                                    f26 = f21;
                                                                    if (i14 >= 3) {
                                                                        break;
                                                                    }
                                                                    f36 = fArr6[i14];
                                                                    f37 = f36 * 0.5f;
                                                                    float f108 = f13;
                                                                    f38 = f23;
                                                                    float[] fArr16 = fArr6;
                                                                    i16 = 0;
                                                                    for (i15 = 4; i16 < i15; i15 = 4) {
                                                                        f39 = fArr8[i16];
                                                                        f40 = f39 - f37;
                                                                        f41 = f39 + f37;
                                                                        if (f40 < 0.14f) {
                                                                            f41 = f36 + 0.14f;
                                                                            f40 = 0.14f;
                                                                        }
                                                                        if (f41 > 0.72f) {
                                                                            f40 = 0.72f - f36;
                                                                            f42 = 0.72f;
                                                                        } else {
                                                                            f42 = f41;
                                                                        }
                                                                        if (f40 < 0.14f) {
                                                                            f43 = 0.14f;
                                                                        } else {
                                                                            f43 = f40;
                                                                        }
                                                                        int i56 = i16;
                                                                        fArr9 = fArr5;
                                                                        i17 = 0;
                                                                        i18 = 6;
                                                                        while (i17 < i18) {
                                                                            f44 = fArr7[i17];
                                                                            f45 = f44 - f37;
                                                                            f46 = f44 + f37;
                                                                            if (f45 < 0.04f) {
                                                                                f46 = f36 + 0.04f;
                                                                                f45 = 0.04f;
                                                                            }
                                                                            if (f46 > 0.96f) {
                                                                                f47 = 0.96f - f36;
                                                                                f48 = 0.96f;
                                                                            } else {
                                                                                f47 = f45;
                                                                                f48 = f46;
                                                                            }
                                                                            float f109 = f(f47, f43, f48, f42);
                                                                            fArr10 = fArr4;
                                                                            fArr11 = fArr3;
                                                                            float fMax10 = f109 / Math.max(1.0f, (f36 * 128.0f) * (f36 * 96.0f));
                                                                            fArr12 = fArr2;
                                                                            float fMax11 = fMax10 / Math.max(1.0E-4f, fMax / 12288.0f);
                                                                            float f110 = f109 / fMax;
                                                                            if (f17 >= f43 + 0.06f) {
                                                                                fMax7 = 0.5f;
                                                                            } else {
                                                                                fMax7 = 0.5f;
                                                                            }
                                                                            if (z6) {
                                                                                f49 = 0.0f;
                                                                            } else {
                                                                                f49 = 0.72f;
                                                                            }
                                                                            if (z6) {
                                                                                f50 = 0.5f;
                                                                            } else {
                                                                                f50 = 0.75f;
                                                                            }
                                                                            if (z6) {
                                                                                f55 = f11;
                                                                                float f111 = f9;
                                                                                float f112 = f12;
                                                                                f52 = f10;
                                                                                float f113 = f52 - f111;
                                                                                float fMax12 = (Math.max(0.0f, Math.min(f42, f52) - Math.max(f43, f111)) * Math.max(0.0f, Math.min(f48, f112) - Math.max(f47, f55))) / Math.max(1.0E-4f, (f112 - f55) * f113);
                                                                                f60 = (f111 - f43) / f36;
                                                                                float f114 = (f42 - f52) / f36;
                                                                                if (!z5) {
                                                                                    if (f60 > 0.05f) {
                                                                                        f61 = 0.55f;
                                                                                    } else {
                                                                                        f61 = 0.55f;
                                                                                    }
                                                                                } else if (f60 > 0.05f) {
                                                                                    f61 = 0.55f;
                                                                                } else {
                                                                                    f61 = 0.55f;
                                                                                }
                                                                                f50 = f61;
                                                                                float f115 = (((f55 + f112) * 0.5f) - f47) / f36;
                                                                                if (z5) {
                                                                                    f62 = 0.32f;
                                                                                } else {
                                                                                    f62 = 0.5f;
                                                                                }
                                                                                float f116 = (((f62 * f113) + f111) - f43) / f36;
                                                                                f51 = fMax12;
                                                                                float fMin2 = Math.min(Math.abs(f115 - 0.333f), Math.abs(f115 - 0.667f));
                                                                                f54 = f111;
                                                                                float fMin3 = Math.min(Math.abs(f116 - 0.333f), Math.abs(f116 - 0.667f));
                                                                                f53 = f112;
                                                                                float fHypot2 = (float) Math.hypot(f115 - 0.5f, f116 - 0.5f);
                                                                                fMax8 = Math.max(0.0f, 1.0f - ((fMin2 + fMin3) / 0.35f));
                                                                                fMax9 = Math.max(0.0f, 1.0f - (fHypot2 / 0.25f));
                                                                            } else {
                                                                                f51 = f49;
                                                                                f52 = f10;
                                                                                f53 = f12;
                                                                                f54 = f9;
                                                                                f55 = f11;
                                                                                fMax8 = 0.55f;
                                                                                fMax9 = 0.45f;
                                                                            }
                                                                            float f117 = f36 - 0.08f;
                                                                            float fMin4 = Math.min(2.5f, ((f109 - f(f47 + 0.04f, f43 + 0.04f, f48 - 0.04f, f42 - 0.04f)) / Math.max(1.0E-4f, fMax)) / Math.max(1.0E-4f, (f36 * f36) - Math.max(0.01f, f117 * f117)));
                                                                            this.a[0] = Math.min(2.4f, fMax11);
                                                                            this.a[1] = Math.min(1.0f, f110);
                                                                            float[] fArr17 = this.a;
                                                                            fArr17[2] = fMin4;
                                                                            fArr17[3] = fMax7;
                                                                            fArr17[4] = f51;
                                                                            fArr17[5] = f50;
                                                                            fArr17[6] = fMax8;
                                                                            fArr17[7] = fMax9;
                                                                            fArr17[8] = f36;
                                                                            fArr17[9] = Math.min(1.0f, 2.2f * fMax10);
                                                                            float[] fArr18 = this.a;
                                                                            if (z5) {
                                                                                f56 = 1.0f;
                                                                            } else {
                                                                                f56 = 0.0f;
                                                                            }
                                                                            fArr18[10] = f56;
                                                                            if (z7) {
                                                                                f57 = 1.0f;
                                                                            } else {
                                                                                f57 = 0.0f;
                                                                            }
                                                                            fArr18[11] = f57;
                                                                            float fG = g(fArr18);
                                                                            if (z6) {
                                                                                f58 = f51 * 0.85f;
                                                                            } else {
                                                                                f58 = 0.0f;
                                                                            }
                                                                            f59 = fG + f58;
                                                                            if (this.R) {
                                                                                fAbs = Math.abs(f36 - f20) + ((float) Math.hypot(f44 - f18, f39 - f19));
                                                                                if (fAbs < 0.14f) {
                                                                                    f59 += (1.0f - (fAbs / 0.14f)) * 0.08f;
                                                                                }
                                                                            }
                                                                            if (f59 > f38) {
                                                                                f38 = f59;
                                                                                f25 = f43;
                                                                                f24 = f48;
                                                                                f26 = f47;
                                                                                f22 = f42;
                                                                            }
                                                                            i19 = 0;
                                                                            for (i20 = 1; i20 < 4; i20++) {
                                                                                if (fArr[i20] < fArr[i19]) {
                                                                                    i19 = i20;
                                                                                }
                                                                            }
                                                                            if (f59 > fArr[i19]) {
                                                                                fArr[i19] = f59;
                                                                                fArr12[i19] = f47;
                                                                                fArr11[i19] = f43;
                                                                                fArr10[i19] = f48;
                                                                                fArr9[i19] = f42;
                                                                            }
                                                                            i17++;
                                                                            i18 = 6;
                                                                            f11 = f55;
                                                                            f10 = f52;
                                                                            f36 = f36;
                                                                            fArr7 = fArr7;
                                                                            fArr3 = fArr11;
                                                                            fArr2 = fArr12;
                                                                            fArr4 = fArr10;
                                                                            f9 = f54;
                                                                            f12 = f53;
                                                                            fArr = fArr;
                                                                            f17 = f17;
                                                                            f20 = f20;
                                                                            f39 = f39;
                                                                            f19 = f19;
                                                                        }
                                                                        i16 = i56 + 1;
                                                                        f36 = f36;
                                                                        fArr8 = fArr8;
                                                                        i14 = i14;
                                                                        fArr5 = fArr9;
                                                                        fArr3 = fArr3;
                                                                        f9 = f9;
                                                                        fArr = fArr;
                                                                        f19 = f19;
                                                                    }
                                                                    i14++;
                                                                    fArr6 = fArr16;
                                                                    f21 = f26;
                                                                    f23 = f38;
                                                                    f13 = f108;
                                                                    fArr3 = fArr3;
                                                                    fArr = fArr;
                                                                    f19 = f19;
                                                                }
                                                                float f118 = f13;
                                                                float[] fArr19 = fArr;
                                                                float[] fArr20 = fArr2;
                                                                float[] fArr21 = fArr3;
                                                                float[] fArr22 = fArr4;
                                                                float[] fArr23 = fArr5;
                                                                f27 = f10;
                                                                f28 = f12;
                                                                f29 = f9;
                                                                f30 = f11;
                                                                if (this.k != null) {
                                                                    z8 = false;
                                                                    f31 = f26;
                                                                } else {
                                                                    z8 = false;
                                                                    f31 = f26;
                                                                }
                                                                if (z6) {
                                                                    float fMax13 = Math.max(0.1f, f28 - f30);
                                                                    fMax5 = Math.max(0.1f, f27 - f29);
                                                                    if (z5) {
                                                                        f33 = 1.75f;
                                                                    } else {
                                                                        f33 = 1.55f;
                                                                    }
                                                                    float f119 = fMax13 * f33;
                                                                    if (z5) {
                                                                        f34 = 1.55f;
                                                                    } else {
                                                                        f34 = 1.45f;
                                                                    }
                                                                    float fMax14 = Math.max(0.4f, Math.min(0.92f, Math.max(f119, f34 * fMax5)));
                                                                    float f120 = (f30 + f28) * 0.5f;
                                                                    if (z5) {
                                                                        f35 = (fMax5 * 0.36f) + f29;
                                                                    } else {
                                                                        f35 = (f29 + f27) * 0.5f;
                                                                    }
                                                                    fMax6 = Math.max(0.04f, Math.min(0.96f - fMax14, f120 - (fMax14 * 0.5f)));
                                                                    fMax2 = Math.max(0.14f, Math.min(0.72f - fMax14, f35 - ((z5 ? 0.38f : 0.5f) * fMax14)));
                                                                    f32 = fMax6 + fMax14;
                                                                    fMin = Math.min(0.72f, fMax14 + fMax2);
                                                                    if (fMax6 <= f30 + 0.02f) {
                                                                        fMax2 = f25;
                                                                        f32 = f24;
                                                                        fMin = f22;
                                                                    } else {
                                                                        fMax2 = f25;
                                                                        f32 = f24;
                                                                        fMin = f22;
                                                                    }
                                                                } else {
                                                                    fMax2 = f25;
                                                                    f32 = f24;
                                                                    fMin = f22;
                                                                }
                                                                if (this.R) {
                                                                    z9 = true;
                                                                    if (Math.max(Math.max(Math.abs(f31 - this.S), Math.abs(fMax2 - this.T)), Math.max(Math.abs(f32 - this.U), Math.abs(fMin - this.V))) > 0.025f) {
                                                                        float f121 = this.S;
                                                                        this.S = z1.a(f31, f121, 0.22f, f121);
                                                                        float f122 = this.T;
                                                                        this.T = z1.a(fMax2, f122, 0.22f, f122);
                                                                        float f123 = this.U;
                                                                        this.U = z1.a(f32, f123, 0.22f, f123);
                                                                        float f124 = this.V;
                                                                        this.V = z1.a(fMin, f124, 0.22f, f124);
                                                                    }
                                                                } else {
                                                                    this.S = f31;
                                                                    this.T = fMax2;
                                                                    this.U = f32;
                                                                    this.V = fMin;
                                                                    z9 = true;
                                                                    this.R = true;
                                                                }
                                                                fMax3 = Math.max(0.25f, this.U - this.S);
                                                                fMax4 = Math.max(1.0f, Math.min(3.5f, 1.0f / fMax3));
                                                                if (this.R) {
                                                                    float f125 = this.W;
                                                                    fMax4 = z1.a(fMax4, f125, 0.25f, f125);
                                                                }
                                                                this.W = fMax4;
                                                                float f126 = (this.S + this.U) * 0.5f;
                                                                float f127 = (this.T + this.V) * 0.5f;
                                                                if (fMax3 >= 0.85f) {
                                                                    z10 = z8;
                                                                } else {
                                                                    z10 = z8;
                                                                }
                                                                if (z10) {
                                                                    strC = r7.c("ai_compose_aligned");
                                                                    str3 = str2;
                                                                } else {
                                                                    if (str2 != null) {
                                                                        str3 = str2;
                                                                        str4 = String.format(Locale.US, "%s · %.1f×", str3, Float.valueOf(this.W));
                                                                    } else {
                                                                        str3 = str2;
                                                                        str4 = String.format(Locale.US, "%.1f×", Float.valueOf(this.W));
                                                                    }
                                                                    strC = str4;
                                                                }
                                                                String strC2 = c(z10, z6, z5, z7, i45, str3, this.W, (f102 * 0.114f) + (0.587f * f101) + (0.299f * f118));
                                                                this.s0 = strC;
                                                                this.t0 = strC2;
                                                                return new a2(this.S, this.T, this.U, this.V, this.W, z10, strC, strC2);
                                                            }
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        f69 = f71;
                                                        i2 = i35;
                                                        fD2 = f70;
                                                        Log.w("AiCompose", "TFLite infer fallback to saliency: " + th.getMessage());
                                                        f = f69;
                                                        i = i33;
                                                        RectF[] rectFArr2 = this.u0;
                                                        if (z) {
                                                            z3 = z;
                                                            z4 = z2;
                                                            f2 = f;
                                                        } else {
                                                            z3 = z;
                                                            z4 = z2;
                                                            f2 = f;
                                                        }
                                                        if (z3) {
                                                            strE = "Group";
                                                        }
                                                        str = strE;
                                                        if (!z3) {
                                                            if (!this.X) {
                                                                this.Y = fD2;
                                                                this.Z = f2;
                                                                this.a0 = fD3;
                                                                this.b0 = fD;
                                                                this.c0 = i2;
                                                                this.d0 = z4;
                                                                this.e0 = str;
                                                                this.X = true;
                                                                this.f0 = 0;
                                                                this.g0 = -1;
                                                                this.h0 = 0;
                                                            } else if (i2 != this.c0) {
                                                                float f811 = this.Y;
                                                                this.Y = z1.a(fD2, f811, 0.32f, f811);
                                                                float f910 = this.Z;
                                                                this.Z = z1.a(f2, f910, 0.32f, f910);
                                                                float f911 = this.a0;
                                                                this.a0 = z1.a(fD3, f911, 0.32f, f911);
                                                                float f912 = this.b0;
                                                                this.b0 = z1.a(fD, f912, 0.32f, f912);
                                                                this.c0 = i2;
                                                                this.d0 = z4;
                                                                this.e0 = str;
                                                                this.f0 = 0;
                                                                this.g0 = -1;
                                                                this.h0 = 0;
                                                            } else {
                                                                float f812 = this.Y;
                                                                this.Y = z1.a(fD2, f812, 0.32f, f812);
                                                                float f913 = this.Z;
                                                                this.Z = z1.a(f2, f913, 0.32f, f913);
                                                                float f914 = this.a0;
                                                                this.a0 = z1.a(fD3, f914, 0.32f, f914);
                                                                float f915 = this.b0;
                                                                this.b0 = z1.a(fD, f915, 0.32f, f915);
                                                                this.c0 = i2;
                                                                this.d0 = z4;
                                                                this.e0 = str;
                                                                this.f0 = 0;
                                                                this.g0 = -1;
                                                                this.h0 = 0;
                                                            }
                                                            fD2 = this.Y;
                                                            f2 = this.Z;
                                                            fD3 = this.a0;
                                                            fD = this.b0;
                                                        } else {
                                                            if (this.X) {
                                                            }
                                                            this.X = false;
                                                            this.f0 = 0;
                                                            this.g0 = -1;
                                                            this.h0 = 0;
                                                        }
                                                        z6 = z3;
                                                        z5 = z4;
                                                        bitmap.getPixels(this.M, 0, 96, 0, 0, 96, 128);
                                                        int i410 = i2;
                                                        f3 = 0.0f;
                                                        f4 = 0.0f;
                                                        i5 = 0;
                                                        i6 = 0;
                                                        f5 = 0.0f;
                                                        f6 = 0.0f;
                                                        f7 = 0.0f;
                                                        f8 = 0.0f;
                                                        i7 = 0;
                                                        while (i7 < i4) {
                                                            i29 = i7 * 96;
                                                            if (i7 >= 8) {
                                                                z11 = true;
                                                            } else {
                                                                z11 = true;
                                                            }
                                                            if (i7 < 48) {
                                                                z12 = true;
                                                            } else {
                                                                z12 = false;
                                                            }
                                                            float f916 = fD;
                                                            float f917 = fD3;
                                                            i30 = 0;
                                                            while (i30 < 96) {
                                                                int i411 = i29 + i30;
                                                                float f918 = f2;
                                                                int i412 = this.M[i411];
                                                                float f919 = fD2;
                                                                int i413 = (i412 >> 16) & 255;
                                                                int i414 = i7;
                                                                int i57 = (i412 >> 8) & 255;
                                                                int i58 = i412 & 255;
                                                                i31 = i5;
                                                                f66 = i413;
                                                                f67 = i57;
                                                                f68 = i58;
                                                                float f1010 = (f68 * 0.114f) + (f67 * 0.587f) + (f66 * 0.299f);
                                                                this.N[i411] = f1010;
                                                                f3 += f66;
                                                                f4 += f67;
                                                                f5 += f68;
                                                                if (z11) {
                                                                    f6 += f66;
                                                                    f7 += f67;
                                                                    f8 += f68;
                                                                    i32 = 1;
                                                                    i6++;
                                                                } else {
                                                                    f6 += f66;
                                                                    f7 += f67;
                                                                    f8 += f68;
                                                                    i32 = 1;
                                                                    i6++;
                                                                }
                                                                if (!z12) {
                                                                }
                                                                i30 += i32;
                                                                f2 = f918;
                                                                fD2 = f919;
                                                                i7 = i414;
                                                            }
                                                            i7++;
                                                            str = str;
                                                            fD = f916;
                                                            fD3 = f917;
                                                            f2 = f2;
                                                            fD2 = fD2;
                                                        }
                                                        str2 = str;
                                                        f9 = f2;
                                                        f10 = fD;
                                                        f11 = fD2;
                                                        f12 = fD3;
                                                        if (i5 / Math.max(1, 4608) > 0.24f) {
                                                            z7 = true;
                                                        } else {
                                                            z7 = false;
                                                        }
                                                        length = 1.0f / this.M.length;
                                                        f13 = f3 * length;
                                                        float f1011 = f4 * length;
                                                        float f1012 = f5 * length;
                                                        if (i6 > 0) {
                                                            length = 1.0f / i6;
                                                        }
                                                        f14 = f6 * length;
                                                        f15 = f7 * length;
                                                        f16 = f8 * length;
                                                        Arrays.fill(this.Q, 0.0f);
                                                        while (i8 < 128) {
                                                            i27 = i8 * 96;
                                                            fAbs2 = 1.0f - ((Math.abs((i8 / 128.0f) - 0.5f) * 0.18f) * 2.0f);
                                                            f65 = 0.0f;
                                                            i28 = 0;
                                                            while (i28 < i26) {
                                                                int i59 = i27 + i28;
                                                                int i510 = this.M[i59];
                                                                float f1013 = ((i510 >> 16) & 255) - f14;
                                                                float f1014 = ((i510 >> 8) & 255) - f15;
                                                                float f1015 = (i510 & 255) - f16;
                                                                float fSqrt3 = ((float) Math.sqrt((f1015 * f1015) + ((f1014 * f1014) + (f1013 * f1013)))) / 255.0f;
                                                                if (i28 > 0) {
                                                                    fAbs3 = 0.0f;
                                                                } else {
                                                                    fAbs3 = 0.0f;
                                                                }
                                                                if (i8 > 0) {
                                                                    fAbs4 = 0.0f;
                                                                } else {
                                                                    fAbs4 = 0.0f;
                                                                }
                                                                f65 += fAbs4;
                                                                this.O[i59] = ((fSqrt3 * 0.48f) + (Math.min(1.0f, (fAbs3 + fAbs4) / 140.0f) * 0.52f)) * (1.0f - ((Math.abs((i28 / 96.0f) - 0.5f) * 0.15f) * 2.0f)) * fAbs2;
                                                                i28++;
                                                                i27 = i27;
                                                            }
                                                            this.Q[i8] = f65 / 96.0f;
                                                        }
                                                        i9 = 1;
                                                        Arrays.fill(this.P, 0.0f);
                                                        i10 = 1;
                                                        i11 = 128;
                                                        while (i10 <= i11) {
                                                            int i511 = i10 - 1;
                                                            i22 = i511 * 96;
                                                            i23 = i10 * 97;
                                                            i24 = i511 * 97;
                                                            i25 = i9;
                                                            f64 = 0.0f;
                                                            while (i25 <= i21) {
                                                                f64 += this.O[(i25 - 1) + i22];
                                                                float[] fArr110 = this.P;
                                                                fArr110[i23 + i25] = fArr110[i24 + i25] + f64;
                                                                i25 += i9;
                                                            }
                                                            i10 += i9;
                                                            i11 = 128;
                                                            i9 = 1;
                                                        }
                                                        fMax = Math.max(0.001f, this.P[12512]);
                                                        i12 = 20;
                                                        i13 = 42;
                                                        while (i12 <= 107) {
                                                            float[] fArr111 = this.Q;
                                                            int i512 = i12 + 1;
                                                            f63 = ((fArr111[i12 - 1] + fArr111[i512]) * 0.5f) + fArr111[i12];
                                                            if (f63 > f77) {
                                                                i13 = i12;
                                                                f77 = f63;
                                                            }
                                                            i12 = i512;
                                                        }
                                                        f17 = i13 / 128.0f;
                                                        fArr = new float[]{-1.0E9f, -1.0E9f, -1.0E9f, -1.0E9f};
                                                        fArr2 = new float[4];
                                                        fArr3 = new float[4];
                                                        fArr4 = new float[4];
                                                        fArr5 = new float[4];
                                                        fArr6 = new float[]{0.38f, 0.46f, 0.56f};
                                                        fArr7 = new float[]{0.26f, 0.36f, 0.46f, 0.54f, 0.64f, 0.74f};
                                                        fArr8 = new float[]{0.34f, 0.42f, 0.48f, 0.54f};
                                                        float f1016 = this.S;
                                                        float f1017 = this.U;
                                                        f18 = (f1016 + f1017) * 0.5f;
                                                        f19 = (this.T + this.V) * 0.5f;
                                                        f20 = f1017 - f1016;
                                                        f21 = 0.16f;
                                                        f22 = 0.7f;
                                                        f23 = -1.0E9f;
                                                        f24 = 0.78f;
                                                        f25 = 0.16f;
                                                        i14 = 0;
                                                        while (true) {
                                                            f26 = f21;
                                                            if (i14 >= 3) {
                                                                break;
                                                                break;
                                                            }
                                                            f36 = fArr6[i14];
                                                            f37 = f36 * 0.5f;
                                                            float f1018 = f13;
                                                            f38 = f23;
                                                            float[] fArr112 = fArr6;
                                                            i16 = 0;
                                                            while (i16 < i15) {
                                                                f39 = fArr8[i16];
                                                                f40 = f39 - f37;
                                                                f41 = f39 + f37;
                                                                if (f40 < 0.14f) {
                                                                    f41 = f36 + 0.14f;
                                                                    f40 = 0.14f;
                                                                }
                                                                if (f41 > 0.72f) {
                                                                    f40 = 0.72f - f36;
                                                                    f42 = 0.72f;
                                                                } else {
                                                                    f42 = f41;
                                                                }
                                                                if (f40 < 0.14f) {
                                                                    f43 = 0.14f;
                                                                } else {
                                                                    f43 = f40;
                                                                }
                                                                int i513 = i16;
                                                                fArr9 = fArr5;
                                                                i17 = 0;
                                                                i18 = 6;
                                                                while (i17 < i18) {
                                                                    f44 = fArr7[i17];
                                                                    f45 = f44 - f37;
                                                                    f46 = f44 + f37;
                                                                    if (f45 < 0.04f) {
                                                                        f46 = f36 + 0.04f;
                                                                        f45 = 0.04f;
                                                                    }
                                                                    if (f46 > 0.96f) {
                                                                        f47 = 0.96f - f36;
                                                                        f48 = 0.96f;
                                                                    } else {
                                                                        f47 = f45;
                                                                        f48 = f46;
                                                                    }
                                                                    float f1019 = f(f47, f43, f48, f42);
                                                                    fArr10 = fArr4;
                                                                    fArr11 = fArr3;
                                                                    float fMax15 = f1019 / Math.max(1.0f, (f36 * 128.0f) * (f36 * 96.0f));
                                                                    fArr12 = fArr2;
                                                                    float fMax16 = fMax15 / Math.max(1.0E-4f, fMax / 12288.0f);
                                                                    float f1110 = f1019 / fMax;
                                                                    if (f17 >= f43 + 0.06f) {
                                                                        fMax7 = 0.5f;
                                                                    } else {
                                                                        fMax7 = 0.5f;
                                                                    }
                                                                    if (z6) {
                                                                        f49 = 0.0f;
                                                                    } else {
                                                                        f49 = 0.72f;
                                                                    }
                                                                    if (z6) {
                                                                        f50 = 0.5f;
                                                                    } else {
                                                                        f50 = 0.75f;
                                                                    }
                                                                    if (z6) {
                                                                        f55 = f11;
                                                                        float f1111 = f9;
                                                                        float f1112 = f12;
                                                                        f52 = f10;
                                                                        float f1113 = f52 - f1111;
                                                                        float fMax17 = (Math.max(0.0f, Math.min(f42, f52) - Math.max(f43, f1111)) * Math.max(0.0f, Math.min(f48, f1112) - Math.max(f47, f55))) / Math.max(1.0E-4f, (f1112 - f55) * f1113);
                                                                        f60 = (f1111 - f43) / f36;
                                                                        float f1114 = (f42 - f52) / f36;
                                                                        if (!z5) {
                                                                            if (f60 > 0.05f) {
                                                                                f61 = 0.55f;
                                                                            } else {
                                                                                f61 = 0.55f;
                                                                            }
                                                                        } else if (f60 > 0.05f) {
                                                                            f61 = 0.55f;
                                                                        } else {
                                                                            f61 = 0.55f;
                                                                        }
                                                                        f50 = f61;
                                                                        float f1115 = (((f55 + f1112) * 0.5f) - f47) / f36;
                                                                        if (z5) {
                                                                            f62 = 0.32f;
                                                                        } else {
                                                                            f62 = 0.5f;
                                                                        }
                                                                        float f1116 = (((f62 * f1113) + f1111) - f43) / f36;
                                                                        f51 = fMax17;
                                                                        float fMin5 = Math.min(Math.abs(f1115 - 0.333f), Math.abs(f1115 - 0.667f));
                                                                        f54 = f1111;
                                                                        float fMin6 = Math.min(Math.abs(f1116 - 0.333f), Math.abs(f1116 - 0.667f));
                                                                        f53 = f1112;
                                                                        float fHypot3 = (float) Math.hypot(f1115 - 0.5f, f1116 - 0.5f);
                                                                        fMax8 = Math.max(0.0f, 1.0f - ((fMin5 + fMin6) / 0.35f));
                                                                        fMax9 = Math.max(0.0f, 1.0f - (fHypot3 / 0.25f));
                                                                    } else {
                                                                        f51 = f49;
                                                                        f52 = f10;
                                                                        f53 = f12;
                                                                        f54 = f9;
                                                                        f55 = f11;
                                                                        fMax8 = 0.55f;
                                                                        fMax9 = 0.45f;
                                                                    }
                                                                    float f1117 = f36 - 0.08f;
                                                                    float fMin7 = Math.min(2.5f, ((f1019 - f(f47 + 0.04f, f43 + 0.04f, f48 - 0.04f, f42 - 0.04f)) / Math.max(1.0E-4f, fMax)) / Math.max(1.0E-4f, (f36 * f36) - Math.max(0.01f, f1117 * f1117)));
                                                                    this.a[0] = Math.min(2.4f, fMax16);
                                                                    this.a[1] = Math.min(1.0f, f1110);
                                                                    float[] fArr113 = this.a;
                                                                    fArr113[2] = fMin7;
                                                                    fArr113[3] = fMax7;
                                                                    fArr113[4] = f51;
                                                                    fArr113[5] = f50;
                                                                    fArr113[6] = fMax8;
                                                                    fArr113[7] = fMax9;
                                                                    fArr113[8] = f36;
                                                                    fArr113[9] = Math.min(1.0f, 2.2f * fMax15);
                                                                    float[] fArr114 = this.a;
                                                                    if (z5) {
                                                                        f56 = 1.0f;
                                                                    } else {
                                                                        f56 = 0.0f;
                                                                    }
                                                                    fArr114[10] = f56;
                                                                    if (z7) {
                                                                        f57 = 1.0f;
                                                                    } else {
                                                                        f57 = 0.0f;
                                                                    }
                                                                    fArr114[11] = f57;
                                                                    float fG2 = g(fArr114);
                                                                    if (z6) {
                                                                        f58 = f51 * 0.85f;
                                                                    } else {
                                                                        f58 = 0.0f;
                                                                    }
                                                                    f59 = fG2 + f58;
                                                                    if (this.R) {
                                                                        fAbs = Math.abs(f36 - f20) + ((float) Math.hypot(f44 - f18, f39 - f19));
                                                                        if (fAbs < 0.14f) {
                                                                            f59 += (1.0f - (fAbs / 0.14f)) * 0.08f;
                                                                        }
                                                                    }
                                                                    if (f59 > f38) {
                                                                        f38 = f59;
                                                                        f25 = f43;
                                                                        f24 = f48;
                                                                        f26 = f47;
                                                                        f22 = f42;
                                                                    }
                                                                    i19 = 0;
                                                                    while (i20 < 4) {
                                                                        if (fArr[i20] < fArr[i19]) {
                                                                            i19 = i20;
                                                                        }
                                                                    }
                                                                    if (f59 > fArr[i19]) {
                                                                        fArr[i19] = f59;
                                                                        fArr12[i19] = f47;
                                                                        fArr11[i19] = f43;
                                                                        fArr10[i19] = f48;
                                                                        fArr9[i19] = f42;
                                                                    }
                                                                    i17++;
                                                                    i18 = 6;
                                                                    f11 = f55;
                                                                    f10 = f52;
                                                                    f36 = f36;
                                                                    fArr7 = fArr7;
                                                                    fArr3 = fArr11;
                                                                    fArr2 = fArr12;
                                                                    fArr4 = fArr10;
                                                                    f9 = f54;
                                                                    f12 = f53;
                                                                    fArr = fArr;
                                                                    f17 = f17;
                                                                    f20 = f20;
                                                                    f39 = f39;
                                                                    f19 = f19;
                                                                }
                                                                i16 = i513 + 1;
                                                                f36 = f36;
                                                                fArr8 = fArr8;
                                                                i14 = i14;
                                                                fArr5 = fArr9;
                                                                fArr3 = fArr3;
                                                                f9 = f9;
                                                                fArr = fArr;
                                                                f19 = f19;
                                                            }
                                                            i14++;
                                                            fArr6 = fArr112;
                                                            f21 = f26;
                                                            f23 = f38;
                                                            f13 = f1018;
                                                            fArr3 = fArr3;
                                                            fArr = fArr;
                                                            f19 = f19;
                                                        }
                                                        float f1118 = f13;
                                                        float[] fArr115 = fArr;
                                                        float[] fArr24 = fArr2;
                                                        float[] fArr25 = fArr3;
                                                        float[] fArr26 = fArr4;
                                                        float[] fArr27 = fArr5;
                                                        f27 = f10;
                                                        f28 = f12;
                                                        f29 = f9;
                                                        f30 = f11;
                                                        if (this.k != null) {
                                                            z8 = false;
                                                            f31 = f26;
                                                        } else {
                                                            z8 = false;
                                                            f31 = f26;
                                                        }
                                                        if (z6) {
                                                            float fMax18 = Math.max(0.1f, f28 - f30);
                                                            fMax5 = Math.max(0.1f, f27 - f29);
                                                            if (z5) {
                                                                f33 = 1.75f;
                                                            } else {
                                                                f33 = 1.55f;
                                                            }
                                                            float f1119 = fMax18 * f33;
                                                            if (z5) {
                                                                f34 = 1.55f;
                                                            } else {
                                                                f34 = 1.45f;
                                                            }
                                                            float fMax19 = Math.max(0.4f, Math.min(0.92f, Math.max(f1119, f34 * fMax5)));
                                                            float f128 = (f30 + f28) * 0.5f;
                                                            if (z5) {
                                                                f35 = (fMax5 * 0.36f) + f29;
                                                            } else {
                                                                f35 = (f29 + f27) * 0.5f;
                                                            }
                                                            fMax6 = Math.max(0.04f, Math.min(0.96f - fMax19, f128 - (fMax19 * 0.5f)));
                                                            fMax2 = Math.max(0.14f, Math.min(0.72f - fMax19, f35 - ((z5 ? 0.38f : 0.5f) * fMax19)));
                                                            f32 = fMax6 + fMax19;
                                                            fMin = Math.min(0.72f, fMax19 + fMax2);
                                                            if (fMax6 <= f30 + 0.02f) {
                                                                fMax2 = f25;
                                                                f32 = f24;
                                                                fMin = f22;
                                                            } else {
                                                                fMax2 = f25;
                                                                f32 = f24;
                                                                fMin = f22;
                                                            }
                                                        } else {
                                                            fMax2 = f25;
                                                            f32 = f24;
                                                            fMin = f22;
                                                        }
                                                        if (this.R) {
                                                            this.S = f31;
                                                            this.T = fMax2;
                                                            this.U = f32;
                                                            this.V = fMin;
                                                            z9 = true;
                                                            this.R = true;
                                                        } else {
                                                            z9 = true;
                                                            if (Math.max(Math.max(Math.abs(f31 - this.S), Math.abs(fMax2 - this.T)), Math.max(Math.abs(f32 - this.U), Math.abs(fMin - this.V))) > 0.025f) {
                                                                float f129 = this.S;
                                                                this.S = z1.a(f31, f129, 0.22f, f129);
                                                                float f1210 = this.T;
                                                                this.T = z1.a(fMax2, f1210, 0.22f, f1210);
                                                                float f1211 = this.U;
                                                                this.U = z1.a(f32, f1211, 0.22f, f1211);
                                                                float f1212 = this.V;
                                                                this.V = z1.a(fMin, f1212, 0.22f, f1212);
                                                            }
                                                        }
                                                        fMax3 = Math.max(0.25f, this.U - this.S);
                                                        fMax4 = Math.max(1.0f, Math.min(3.5f, 1.0f / fMax3));
                                                        if (this.R) {
                                                            float f1213 = this.W;
                                                            fMax4 = z1.a(fMax4, f1213, 0.25f, f1213);
                                                        }
                                                        this.W = fMax4;
                                                        float f1214 = (this.S + this.U) * 0.5f;
                                                        float f1215 = (this.T + this.V) * 0.5f;
                                                        if (fMax3 >= 0.85f) {
                                                            z10 = z8;
                                                        } else {
                                                            z10 = z8;
                                                        }
                                                        if (z10) {
                                                            strC = r7.c("ai_compose_aligned");
                                                            str3 = str2;
                                                        } else {
                                                            if (str2 != null) {
                                                                str3 = str2;
                                                                str4 = String.format(Locale.US, "%s · %.1f×", str3, Float.valueOf(this.W));
                                                            } else {
                                                                str3 = str2;
                                                                str4 = String.format(Locale.US, "%.1f×", Float.valueOf(this.W));
                                                            }
                                                            strC = str4;
                                                        }
                                                        String strC3 = c(z10, z6, z5, z7, i410, str3, this.W, (f1012 * 0.114f) + (0.587f * f1011) + (0.299f * f1118));
                                                        this.s0 = strC;
                                                        this.t0 = strC3;
                                                        return new a2(this.S, this.T, this.U, this.V, this.W, z10, strC, strC3);
                                                    }
                                                } else {
                                                    f71 = f81;
                                                }
                                                f72 = 1.5f;
                                                fSqrt = ((float) Math.sqrt(f83)) * f82 * f84 * fHypot * f72;
                                                if (iRound == 0) {
                                                    i33++;
                                                }
                                                if (fSqrt > f79) {
                                                    if (iRound != 0) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = true;
                                                    }
                                                    i35 = iRound;
                                                    f79 = fSqrt;
                                                    strE = e(iRound);
                                                    f81 = fD4;
                                                    fD = fD6;
                                                    f80 = fD5;
                                                    fD3 = fD7;
                                                    i36 = 1;
                                                    z = true;
                                                }
                                            } else {
                                                f71 = f81;
                                            }
                                            f72 = 1.0f;
                                            fSqrt = ((float) Math.sqrt(f83)) * f82 * f84 * fHypot * f72;
                                            if (iRound == 0) {
                                                i33++;
                                            }
                                            if (fSqrt > f79) {
                                                if (iRound != 0) {
                                                    z2 = true;
                                                } else {
                                                    z2 = true;
                                                }
                                                i35 = iRound;
                                                f79 = fSqrt;
                                                strE = e(iRound);
                                                f81 = fD4;
                                                fD = fD6;
                                                f80 = fD5;
                                                fD3 = fD7;
                                                i36 = 1;
                                                z = true;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            f71 = f81;
                                        }
                                    }
                                    f81 = f71;
                                    f80 = f70;
                                    i36 = 1;
                                }
                                i44 += i36;
                                iMin = i34;
                                i2 = i35;
                                c = 0;
                            } catch (Throwable th4) {
                                th = th4;
                                f70 = f80;
                                f69 = f81;
                            }
                        }
                        f = f81;
                        fD3 = fD3;
                        fD = fD;
                        fD2 = f80;
                    }
                } else {
                    int iMin2 = Math.min(64, this.z);
                    boolean z14 = false;
                    for (int i60 = 0; i60 < iMin2 && !z14; i60++) {
                        for (int i61 = 0; i61 < Math.min(10, this.A); i61++) {
                            try {
                                float f130 = this.C[0][i60][i61];
                                if (f130 < -0.01f || f130 > 1.01f) {
                                    z14 = true;
                                    break;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                z = false;
                                z2 = false;
                                i33 = 0;
                                i2 = -1;
                                fD = 0.0f;
                                fD2 = 0.0f;
                                f69 = 0.0f;
                                fD3 = 0.0f;
                                Log.w("AiCompose", "TFLite infer fallback to saliency: " + th.getMessage());
                                f = f69;
                                i = i33;
                                RectF[] rectFArr3 = this.u0;
                                if (z) {
                                    z3 = z;
                                    z4 = z2;
                                    f2 = f;
                                } else {
                                    z3 = z;
                                    z4 = z2;
                                    f2 = f;
                                }
                                if (z3) {
                                    strE = "Group";
                                }
                                str = strE;
                                if (!z3) {
                                    if (!this.X) {
                                        this.Y = fD2;
                                        this.Z = f2;
                                        this.a0 = fD3;
                                        this.b0 = fD;
                                        this.c0 = i2;
                                        this.d0 = z4;
                                        this.e0 = str;
                                        this.X = true;
                                        this.f0 = 0;
                                        this.g0 = -1;
                                        this.h0 = 0;
                                    } else if (i2 != this.c0) {
                                        float f813 = this.Y;
                                        this.Y = z1.a(fD2, f813, 0.32f, f813);
                                        float f9110 = this.Z;
                                        this.Z = z1.a(f2, f9110, 0.32f, f9110);
                                        float f9111 = this.a0;
                                        this.a0 = z1.a(fD3, f9111, 0.32f, f9111);
                                        float f9112 = this.b0;
                                        this.b0 = z1.a(fD, f9112, 0.32f, f9112);
                                        this.c0 = i2;
                                        this.d0 = z4;
                                        this.e0 = str;
                                        this.f0 = 0;
                                        this.g0 = -1;
                                        this.h0 = 0;
                                    } else {
                                        float f814 = this.Y;
                                        this.Y = z1.a(fD2, f814, 0.32f, f814);
                                        float f9113 = this.Z;
                                        this.Z = z1.a(f2, f9113, 0.32f, f9113);
                                        float f9114 = this.a0;
                                        this.a0 = z1.a(fD3, f9114, 0.32f, f9114);
                                        float f9115 = this.b0;
                                        this.b0 = z1.a(fD, f9115, 0.32f, f9115);
                                        this.c0 = i2;
                                        this.d0 = z4;
                                        this.e0 = str;
                                        this.f0 = 0;
                                        this.g0 = -1;
                                        this.h0 = 0;
                                    }
                                    fD2 = this.Y;
                                    f2 = this.Z;
                                    fD3 = this.a0;
                                    fD = this.b0;
                                } else {
                                    if (this.X) {
                                    }
                                    this.X = false;
                                    this.f0 = 0;
                                    this.g0 = -1;
                                    this.h0 = 0;
                                }
                                z6 = z3;
                                z5 = z4;
                                bitmap.getPixels(this.M, 0, 96, 0, 0, 96, 128);
                                int i415 = i2;
                                f3 = 0.0f;
                                f4 = 0.0f;
                                i5 = 0;
                                i6 = 0;
                                f5 = 0.0f;
                                f6 = 0.0f;
                                f7 = 0.0f;
                                f8 = 0.0f;
                                i7 = 0;
                                while (i7 < i4) {
                                    i29 = i7 * 96;
                                    if (i7 >= 8) {
                                        z11 = true;
                                    } else {
                                        z11 = true;
                                    }
                                    if (i7 < 48) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    float f9116 = fD;
                                    float f9117 = fD3;
                                    i30 = 0;
                                    while (i30 < 96) {
                                        int i416 = i29 + i30;
                                        float f9118 = f2;
                                        int i417 = this.M[i416];
                                        float f9119 = fD2;
                                        int i418 = (i417 >> 16) & 255;
                                        int i419 = i7;
                                        int i514 = (i417 >> 8) & 255;
                                        int i515 = i417 & 255;
                                        i31 = i5;
                                        f66 = i418;
                                        f67 = i514;
                                        f68 = i515;
                                        float f10110 = (f68 * 0.114f) + (f67 * 0.587f) + (f66 * 0.299f);
                                        this.N[i416] = f10110;
                                        f3 += f66;
                                        f4 += f67;
                                        f5 += f68;
                                        if (z11) {
                                            f6 += f66;
                                            f7 += f67;
                                            f8 += f68;
                                            i32 = 1;
                                            i6++;
                                        } else {
                                            f6 += f66;
                                            f7 += f67;
                                            f8 += f68;
                                            i32 = 1;
                                            i6++;
                                        }
                                        if (!z12) {
                                        }
                                        i30 += i32;
                                        f2 = f9118;
                                        fD2 = f9119;
                                        i7 = i419;
                                    }
                                    i7++;
                                    str = str;
                                    fD = f9116;
                                    fD3 = f9117;
                                    f2 = f2;
                                    fD2 = fD2;
                                }
                                str2 = str;
                                f9 = f2;
                                f10 = fD;
                                f11 = fD2;
                                f12 = fD3;
                                if (i5 / Math.max(1, 4608) > 0.24f) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                length = 1.0f / this.M.length;
                                f13 = f3 * length;
                                float f10111 = f4 * length;
                                float f10112 = f5 * length;
                                if (i6 > 0) {
                                    length = 1.0f / i6;
                                }
                                f14 = f6 * length;
                                f15 = f7 * length;
                                f16 = f8 * length;
                                Arrays.fill(this.Q, 0.0f);
                                while (i8 < 128) {
                                    i27 = i8 * 96;
                                    fAbs2 = 1.0f - ((Math.abs((i8 / 128.0f) - 0.5f) * 0.18f) * 2.0f);
                                    f65 = 0.0f;
                                    i28 = 0;
                                    while (i28 < i26) {
                                        int i516 = i27 + i28;
                                        int i517 = this.M[i516];
                                        float f10113 = ((i517 >> 16) & 255) - f14;
                                        float f10114 = ((i517 >> 8) & 255) - f15;
                                        float f10115 = (i517 & 255) - f16;
                                        float fSqrt4 = ((float) Math.sqrt((f10115 * f10115) + ((f10114 * f10114) + (f10113 * f10113)))) / 255.0f;
                                        if (i28 > 0) {
                                            fAbs3 = 0.0f;
                                        } else {
                                            fAbs3 = 0.0f;
                                        }
                                        if (i8 > 0) {
                                            fAbs4 = 0.0f;
                                        } else {
                                            fAbs4 = 0.0f;
                                        }
                                        f65 += fAbs4;
                                        this.O[i516] = ((fSqrt4 * 0.48f) + (Math.min(1.0f, (fAbs3 + fAbs4) / 140.0f) * 0.52f)) * (1.0f - ((Math.abs((i28 / 96.0f) - 0.5f) * 0.15f) * 2.0f)) * fAbs2;
                                        i28++;
                                        i27 = i27;
                                    }
                                    this.Q[i8] = f65 / 96.0f;
                                }
                                i9 = 1;
                                Arrays.fill(this.P, 0.0f);
                                i10 = 1;
                                i11 = 128;
                                while (i10 <= i11) {
                                    int i518 = i10 - 1;
                                    i22 = i518 * 96;
                                    i23 = i10 * 97;
                                    i24 = i518 * 97;
                                    i25 = i9;
                                    f64 = 0.0f;
                                    while (i25 <= i21) {
                                        f64 += this.O[(i25 - 1) + i22];
                                        float[] fArr116 = this.P;
                                        fArr116[i23 + i25] = fArr116[i24 + i25] + f64;
                                        i25 += i9;
                                    }
                                    i10 += i9;
                                    i11 = 128;
                                    i9 = 1;
                                }
                                fMax = Math.max(0.001f, this.P[12512]);
                                i12 = 20;
                                i13 = 42;
                                while (i12 <= 107) {
                                    float[] fArr117 = this.Q;
                                    int i519 = i12 + 1;
                                    f63 = ((fArr117[i12 - 1] + fArr117[i519]) * 0.5f) + fArr117[i12];
                                    if (f63 > f77) {
                                        i13 = i12;
                                        f77 = f63;
                                    }
                                    i12 = i519;
                                }
                                f17 = i13 / 128.0f;
                                fArr = new float[]{-1.0E9f, -1.0E9f, -1.0E9f, -1.0E9f};
                                fArr2 = new float[4];
                                fArr3 = new float[4];
                                fArr4 = new float[4];
                                fArr5 = new float[4];
                                fArr6 = new float[]{0.38f, 0.46f, 0.56f};
                                fArr7 = new float[]{0.26f, 0.36f, 0.46f, 0.54f, 0.64f, 0.74f};
                                fArr8 = new float[]{0.34f, 0.42f, 0.48f, 0.54f};
                                float f10116 = this.S;
                                float f10117 = this.U;
                                f18 = (f10116 + f10117) * 0.5f;
                                f19 = (this.T + this.V) * 0.5f;
                                f20 = f10117 - f10116;
                                f21 = 0.16f;
                                f22 = 0.7f;
                                f23 = -1.0E9f;
                                f24 = 0.78f;
                                f25 = 0.16f;
                                i14 = 0;
                                while (true) {
                                    f26 = f21;
                                    if (i14 >= 3) {
                                        break;
                                        break;
                                    }
                                    f36 = fArr6[i14];
                                    f37 = f36 * 0.5f;
                                    float f10118 = f13;
                                    f38 = f23;
                                    float[] fArr118 = fArr6;
                                    i16 = 0;
                                    while (i16 < i15) {
                                        f39 = fArr8[i16];
                                        f40 = f39 - f37;
                                        f41 = f39 + f37;
                                        if (f40 < 0.14f) {
                                            f41 = f36 + 0.14f;
                                            f40 = 0.14f;
                                        }
                                        if (f41 > 0.72f) {
                                            f40 = 0.72f - f36;
                                            f42 = 0.72f;
                                        } else {
                                            f42 = f41;
                                        }
                                        if (f40 < 0.14f) {
                                            f43 = 0.14f;
                                        } else {
                                            f43 = f40;
                                        }
                                        int i5110 = i16;
                                        fArr9 = fArr5;
                                        i17 = 0;
                                        i18 = 6;
                                        while (i17 < i18) {
                                            f44 = fArr7[i17];
                                            f45 = f44 - f37;
                                            f46 = f44 + f37;
                                            if (f45 < 0.04f) {
                                                f46 = f36 + 0.04f;
                                                f45 = 0.04f;
                                            }
                                            if (f46 > 0.96f) {
                                                f47 = 0.96f - f36;
                                                f48 = 0.96f;
                                            } else {
                                                f47 = f45;
                                                f48 = f46;
                                            }
                                            float f10119 = f(f47, f43, f48, f42);
                                            fArr10 = fArr4;
                                            fArr11 = fArr3;
                                            float fMax110 = f10119 / Math.max(1.0f, (f36 * 128.0f) * (f36 * 96.0f));
                                            fArr12 = fArr2;
                                            float fMax111 = fMax110 / Math.max(1.0E-4f, fMax / 12288.0f);
                                            float f11110 = f10119 / fMax;
                                            if (f17 >= f43 + 0.06f) {
                                                fMax7 = 0.5f;
                                            } else {
                                                fMax7 = 0.5f;
                                            }
                                            if (z6) {
                                                f49 = 0.0f;
                                            } else {
                                                f49 = 0.72f;
                                            }
                                            if (z6) {
                                                f50 = 0.5f;
                                            } else {
                                                f50 = 0.75f;
                                            }
                                            if (z6) {
                                                f55 = f11;
                                                float f11111 = f9;
                                                float f11112 = f12;
                                                f52 = f10;
                                                float f11113 = f52 - f11111;
                                                float fMax112 = (Math.max(0.0f, Math.min(f42, f52) - Math.max(f43, f11111)) * Math.max(0.0f, Math.min(f48, f11112) - Math.max(f47, f55))) / Math.max(1.0E-4f, (f11112 - f55) * f11113);
                                                f60 = (f11111 - f43) / f36;
                                                float f11114 = (f42 - f52) / f36;
                                                if (!z5) {
                                                    if (f60 > 0.05f) {
                                                        f61 = 0.55f;
                                                    } else {
                                                        f61 = 0.55f;
                                                    }
                                                } else if (f60 > 0.05f) {
                                                    f61 = 0.55f;
                                                } else {
                                                    f61 = 0.55f;
                                                }
                                                f50 = f61;
                                                float f11115 = (((f55 + f11112) * 0.5f) - f47) / f36;
                                                if (z5) {
                                                    f62 = 0.32f;
                                                } else {
                                                    f62 = 0.5f;
                                                }
                                                float f11116 = (((f62 * f11113) + f11111) - f43) / f36;
                                                f51 = fMax112;
                                                float fMin8 = Math.min(Math.abs(f11115 - 0.333f), Math.abs(f11115 - 0.667f));
                                                f54 = f11111;
                                                float fMin9 = Math.min(Math.abs(f11116 - 0.333f), Math.abs(f11116 - 0.667f));
                                                f53 = f11112;
                                                float fHypot4 = (float) Math.hypot(f11115 - 0.5f, f11116 - 0.5f);
                                                fMax8 = Math.max(0.0f, 1.0f - ((fMin8 + fMin9) / 0.35f));
                                                fMax9 = Math.max(0.0f, 1.0f - (fHypot4 / 0.25f));
                                            } else {
                                                f51 = f49;
                                                f52 = f10;
                                                f53 = f12;
                                                f54 = f9;
                                                f55 = f11;
                                                fMax8 = 0.55f;
                                                fMax9 = 0.45f;
                                            }
                                            float f11117 = f36 - 0.08f;
                                            float fMin10 = Math.min(2.5f, ((f10119 - f(f47 + 0.04f, f43 + 0.04f, f48 - 0.04f, f42 - 0.04f)) / Math.max(1.0E-4f, fMax)) / Math.max(1.0E-4f, (f36 * f36) - Math.max(0.01f, f11117 * f11117)));
                                            this.a[0] = Math.min(2.4f, fMax111);
                                            this.a[1] = Math.min(1.0f, f11110);
                                            float[] fArr119 = this.a;
                                            fArr119[2] = fMin10;
                                            fArr119[3] = fMax7;
                                            fArr119[4] = f51;
                                            fArr119[5] = f50;
                                            fArr119[6] = fMax8;
                                            fArr119[7] = fMax9;
                                            fArr119[8] = f36;
                                            fArr119[9] = Math.min(1.0f, 2.2f * fMax110);
                                            float[] fArr1110 = this.a;
                                            if (z5) {
                                                f56 = 1.0f;
                                            } else {
                                                f56 = 0.0f;
                                            }
                                            fArr1110[10] = f56;
                                            if (z7) {
                                                f57 = 1.0f;
                                            } else {
                                                f57 = 0.0f;
                                            }
                                            fArr1110[11] = f57;
                                            float fG3 = g(fArr1110);
                                            if (z6) {
                                                f58 = f51 * 0.85f;
                                            } else {
                                                f58 = 0.0f;
                                            }
                                            f59 = fG3 + f58;
                                            if (this.R) {
                                                fAbs = Math.abs(f36 - f20) + ((float) Math.hypot(f44 - f18, f39 - f19));
                                                if (fAbs < 0.14f) {
                                                    f59 += (1.0f - (fAbs / 0.14f)) * 0.08f;
                                                }
                                            }
                                            if (f59 > f38) {
                                                f38 = f59;
                                                f25 = f43;
                                                f24 = f48;
                                                f26 = f47;
                                                f22 = f42;
                                            }
                                            i19 = 0;
                                            while (i20 < 4) {
                                                if (fArr[i20] < fArr[i19]) {
                                                    i19 = i20;
                                                }
                                            }
                                            if (f59 > fArr[i19]) {
                                                fArr[i19] = f59;
                                                fArr12[i19] = f47;
                                                fArr11[i19] = f43;
                                                fArr10[i19] = f48;
                                                fArr9[i19] = f42;
                                            }
                                            i17++;
                                            i18 = 6;
                                            f11 = f55;
                                            f10 = f52;
                                            f36 = f36;
                                            fArr7 = fArr7;
                                            fArr3 = fArr11;
                                            fArr2 = fArr12;
                                            fArr4 = fArr10;
                                            f9 = f54;
                                            f12 = f53;
                                            fArr = fArr;
                                            f17 = f17;
                                            f20 = f20;
                                            f39 = f39;
                                            f19 = f19;
                                        }
                                        i16 = i5110 + 1;
                                        f36 = f36;
                                        fArr8 = fArr8;
                                        i14 = i14;
                                        fArr5 = fArr9;
                                        fArr3 = fArr3;
                                        f9 = f9;
                                        fArr = fArr;
                                        f19 = f19;
                                    }
                                    i14++;
                                    fArr6 = fArr118;
                                    f21 = f26;
                                    f23 = f38;
                                    f13 = f10118;
                                    fArr3 = fArr3;
                                    fArr = fArr;
                                    f19 = f19;
                                }
                                float f11118 = f13;
                                float[] fArr1111 = fArr;
                                float[] fArr28 = fArr2;
                                float[] fArr29 = fArr3;
                                float[] fArr210 = fArr4;
                                float[] fArr211 = fArr5;
                                f27 = f10;
                                f28 = f12;
                                f29 = f9;
                                f30 = f11;
                                if (this.k != null) {
                                    z8 = false;
                                    f31 = f26;
                                } else {
                                    z8 = false;
                                    f31 = f26;
                                }
                                if (z6) {
                                    float fMax113 = Math.max(0.1f, f28 - f30);
                                    fMax5 = Math.max(0.1f, f27 - f29);
                                    if (z5) {
                                        f33 = 1.75f;
                                    } else {
                                        f33 = 1.55f;
                                    }
                                    float f11119 = fMax113 * f33;
                                    if (z5) {
                                        f34 = 1.55f;
                                    } else {
                                        f34 = 1.45f;
                                    }
                                    float fMax114 = Math.max(0.4f, Math.min(0.92f, Math.max(f11119, f34 * fMax5)));
                                    float f1216 = (f30 + f28) * 0.5f;
                                    if (z5) {
                                        f35 = (fMax5 * 0.36f) + f29;
                                    } else {
                                        f35 = (f29 + f27) * 0.5f;
                                    }
                                    fMax6 = Math.max(0.04f, Math.min(0.96f - fMax114, f1216 - (fMax114 * 0.5f)));
                                    fMax2 = Math.max(0.14f, Math.min(0.72f - fMax114, f35 - ((z5 ? 0.38f : 0.5f) * fMax114)));
                                    f32 = fMax6 + fMax114;
                                    fMin = Math.min(0.72f, fMax114 + fMax2);
                                    if (fMax6 <= f30 + 0.02f) {
                                        fMax2 = f25;
                                        f32 = f24;
                                        fMin = f22;
                                    } else {
                                        fMax2 = f25;
                                        f32 = f24;
                                        fMin = f22;
                                    }
                                } else {
                                    fMax2 = f25;
                                    f32 = f24;
                                    fMin = f22;
                                }
                                if (this.R) {
                                    this.S = f31;
                                    this.T = fMax2;
                                    this.U = f32;
                                    this.V = fMin;
                                    z9 = true;
                                    this.R = true;
                                } else {
                                    z9 = true;
                                    if (Math.max(Math.max(Math.abs(f31 - this.S), Math.abs(fMax2 - this.T)), Math.max(Math.abs(f32 - this.U), Math.abs(fMin - this.V))) > 0.025f) {
                                        float f1217 = this.S;
                                        this.S = z1.a(f31, f1217, 0.22f, f1217);
                                        float f1218 = this.T;
                                        this.T = z1.a(fMax2, f1218, 0.22f, f1218);
                                        float f1219 = this.U;
                                        this.U = z1.a(f32, f1219, 0.22f, f1219);
                                        float f12110 = this.V;
                                        this.V = z1.a(fMin, f12110, 0.22f, f12110);
                                    }
                                }
                                fMax3 = Math.max(0.25f, this.U - this.S);
                                fMax4 = Math.max(1.0f, Math.min(3.5f, 1.0f / fMax3));
                                if (this.R) {
                                    float f12111 = this.W;
                                    fMax4 = z1.a(fMax4, f12111, 0.25f, f12111);
                                }
                                this.W = fMax4;
                                float f12112 = (this.S + this.U) * 0.5f;
                                float f12113 = (this.T + this.V) * 0.5f;
                                if (fMax3 >= 0.85f) {
                                    z10 = z8;
                                } else {
                                    z10 = z8;
                                }
                                if (z10) {
                                    strC = r7.c("ai_compose_aligned");
                                    str3 = str2;
                                } else {
                                    if (str2 != null) {
                                        str3 = str2;
                                        str4 = String.format(Locale.US, "%s · %.1f×", str3, Float.valueOf(this.W));
                                    } else {
                                        str3 = str2;
                                        str4 = String.format(Locale.US, "%.1f×", Float.valueOf(this.W));
                                    }
                                    strC = str4;
                                }
                                String strC4 = c(z10, z6, z5, z7, i415, str3, this.W, (f10112 * 0.114f) + (0.587f * f10111) + (0.299f * f11118));
                                this.s0 = strC;
                                this.t0 = strC4;
                                return new a2(this.S, this.T, this.U, this.V, this.W, z10, strC, strC4);
                            }
                        }
                    }
                    float f131 = z14 ? -0.49f : 0.38f;
                    int i62 = 0;
                    z = false;
                    z2 = false;
                    i33 = 0;
                    float f132 = -1.0f;
                    i2 = -1;
                    fD2 = 0.0f;
                    f69 = 0.0f;
                    fD3 = 0.0f;
                    float fA = 0.0f;
                    while (i62 < this.z) {
                        try {
                            float[] fArr30 = this.C[i38][i62];
                            float fExp = f131;
                            int i63 = -1;
                            for (int i64 = i38; i64 < this.A; i64 += i37) {
                                float f133 = fArr30[i64];
                                if (f133 > fExp) {
                                    fExp = f133;
                                    i63 = i64;
                                }
                            }
                            if (i63 >= 0) {
                                if (z14) {
                                    fExp = f78 / (((float) Math.exp(-fExp)) + f78);
                                }
                                if (fExp < 0.38f) {
                                    f73 = f131;
                                    i62 = i62;
                                    z13 = z14;
                                    fD = fA;
                                    f76 = f132;
                                    f132 = f76;
                                    fA = fD;
                                } else {
                                    float[] fArr31 = this.B[i38][i62];
                                    float f134 = fArr31[i38];
                                    float f135 = fArr31[i37];
                                    float fMax20 = Math.max(-4.0f, Math.min(4.0f, fArr31[2]));
                                    float fMax21 = Math.max(-4.0f, Math.min(4.0f, this.B[i38][i62][3]));
                                    float f136 = (f134 * this.F[i62]) + this.D[i62];
                                    float f137 = (f135 * this.G[i62]) + this.E[i62];
                                    float fExp2 = ((float) Math.exp(fMax20)) * this.F[i62];
                                    float fExp3 = ((float) Math.exp(fMax21)) * this.G[i62] * 0.5f;
                                    float fD8 = d(f137 - fExp3);
                                    float f138 = fExp2 * 0.5f;
                                    float fD9 = d(f136 - f138);
                                    float fD10 = d(fExp3 + f137);
                                    float fD11 = d(f138 + f136);
                                    f73 = f131;
                                    float f139 = (fD11 - fD9) * (fD10 - fD8);
                                    if (f139 < 0.02f || f139 > 0.85f) {
                                        i62 = i62;
                                        z13 = z14;
                                        fD = fA;
                                        f76 = f132;
                                    } else {
                                        if (i63 == 0) {
                                            z13 = z14;
                                            f74 = 1.65f;
                                        } else {
                                            z13 = z14;
                                            f74 = (i63 < 14 || i63 > 23) ? 1.0f : 1.4f;
                                        }
                                        float fHypot5 = 1.15f - (((float) Math.hypot(f137 - 0.5f, f136 - 0.5f)) * 0.35f);
                                        if (this.X) {
                                            float f140 = (this.Y + this.a0) * 0.5f;
                                            float f141 = (this.Z + this.b0) * 0.5f;
                                            if (i63 == this.c0 || Math.hypot(f137 - f140, f136 - f141) < 0.18000000715255737d) {
                                                f75 = 1.5f;
                                            } else {
                                                f75 = 1.0f;
                                            }
                                        } else {
                                            f75 = 1.0f;
                                        }
                                        float fSqrt5 = ((float) Math.sqrt(f139)) * fExp * f74 * fHypot5 * f75;
                                        if (i63 == 0 && fExp >= 0.45f) {
                                            i33++;
                                        }
                                        f76 = f132;
                                        if (fSqrt5 > f76) {
                                            z2 = i63 == 0 || (i63 >= 14 && i63 <= 23);
                                            try {
                                                f132 = fSqrt5;
                                                strE = e(i63);
                                                i2 = i63;
                                                fD3 = fD10;
                                                fA = fD11;
                                                fD2 = fD8;
                                                f69 = fD9;
                                                z = true;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                i2 = i63;
                                                fD3 = fD10;
                                                fD = fD11;
                                                fD2 = fD8;
                                                f69 = fD9;
                                                z = true;
                                                Log.w("AiCompose", "TFLite infer fallback to saliency: " + th.getMessage());
                                                f = f69;
                                                i = i33;
                                                RectF[] rectFArr4 = this.u0;
                                                if (z) {
                                                    z3 = z;
                                                    z4 = z2;
                                                    f2 = f;
                                                } else {
                                                    z3 = z;
                                                    z4 = z2;
                                                    f2 = f;
                                                }
                                                if (z3) {
                                                    strE = "Group";
                                                }
                                                str = strE;
                                                if (!z3) {
                                                    if (!this.X) {
                                                        this.Y = fD2;
                                                        this.Z = f2;
                                                        this.a0 = fD3;
                                                        this.b0 = fD;
                                                        this.c0 = i2;
                                                        this.d0 = z4;
                                                        this.e0 = str;
                                                        this.X = true;
                                                        this.f0 = 0;
                                                        this.g0 = -1;
                                                        this.h0 = 0;
                                                    } else if (i2 != this.c0) {
                                                        float f815 = this.Y;
                                                        this.Y = z1.a(fD2, f815, 0.32f, f815);
                                                        float f91110 = this.Z;
                                                        this.Z = z1.a(f2, f91110, 0.32f, f91110);
                                                        float f91111 = this.a0;
                                                        this.a0 = z1.a(fD3, f91111, 0.32f, f91111);
                                                        float f91112 = this.b0;
                                                        this.b0 = z1.a(fD, f91112, 0.32f, f91112);
                                                        this.c0 = i2;
                                                        this.d0 = z4;
                                                        this.e0 = str;
                                                        this.f0 = 0;
                                                        this.g0 = -1;
                                                        this.h0 = 0;
                                                    } else {
                                                        float f816 = this.Y;
                                                        this.Y = z1.a(fD2, f816, 0.32f, f816);
                                                        float f91113 = this.Z;
                                                        this.Z = z1.a(f2, f91113, 0.32f, f91113);
                                                        float f91114 = this.a0;
                                                        this.a0 = z1.a(fD3, f91114, 0.32f, f91114);
                                                        float f91115 = this.b0;
                                                        this.b0 = z1.a(fD, f91115, 0.32f, f91115);
                                                        this.c0 = i2;
                                                        this.d0 = z4;
                                                        this.e0 = str;
                                                        this.f0 = 0;
                                                        this.g0 = -1;
                                                        this.h0 = 0;
                                                    }
                                                    fD2 = this.Y;
                                                    f2 = this.Z;
                                                    fD3 = this.a0;
                                                    fD = this.b0;
                                                } else {
                                                    if (this.X) {
                                                    }
                                                    this.X = false;
                                                    this.f0 = 0;
                                                    this.g0 = -1;
                                                    this.h0 = 0;
                                                }
                                                z6 = z3;
                                                z5 = z4;
                                                bitmap.getPixels(this.M, 0, 96, 0, 0, 96, 128);
                                                int i4110 = i2;
                                                f3 = 0.0f;
                                                f4 = 0.0f;
                                                i5 = 0;
                                                i6 = 0;
                                                f5 = 0.0f;
                                                f6 = 0.0f;
                                                f7 = 0.0f;
                                                f8 = 0.0f;
                                                i7 = 0;
                                                while (i7 < i4) {
                                                    i29 = i7 * 96;
                                                    if (i7 >= 8) {
                                                        z11 = true;
                                                    } else {
                                                        z11 = true;
                                                    }
                                                    if (i7 < 48) {
                                                        z12 = true;
                                                    } else {
                                                        z12 = false;
                                                    }
                                                    float f91116 = fD;
                                                    float f91117 = fD3;
                                                    i30 = 0;
                                                    while (i30 < 96) {
                                                        int i4111 = i29 + i30;
                                                        float f91118 = f2;
                                                        int i4112 = this.M[i4111];
                                                        float f91119 = fD2;
                                                        int i4113 = (i4112 >> 16) & 255;
                                                        int i4114 = i7;
                                                        int i5111 = (i4112 >> 8) & 255;
                                                        int i5112 = i4112 & 255;
                                                        i31 = i5;
                                                        f66 = i4113;
                                                        f67 = i5111;
                                                        f68 = i5112;
                                                        float f101110 = (f68 * 0.114f) + (f67 * 0.587f) + (f66 * 0.299f);
                                                        this.N[i4111] = f101110;
                                                        f3 += f66;
                                                        f4 += f67;
                                                        f5 += f68;
                                                        if (z11) {
                                                            f6 += f66;
                                                            f7 += f67;
                                                            f8 += f68;
                                                            i32 = 1;
                                                            i6++;
                                                        } else {
                                                            f6 += f66;
                                                            f7 += f67;
                                                            f8 += f68;
                                                            i32 = 1;
                                                            i6++;
                                                        }
                                                        if (!z12) {
                                                        }
                                                        i30 += i32;
                                                        f2 = f91118;
                                                        fD2 = f91119;
                                                        i7 = i4114;
                                                    }
                                                    i7++;
                                                    str = str;
                                                    fD = f91116;
                                                    fD3 = f91117;
                                                    f2 = f2;
                                                    fD2 = fD2;
                                                }
                                                str2 = str;
                                                f9 = f2;
                                                f10 = fD;
                                                f11 = fD2;
                                                f12 = fD3;
                                                if (i5 / Math.max(1, 4608) > 0.24f) {
                                                    z7 = true;
                                                } else {
                                                    z7 = false;
                                                }
                                                length = 1.0f / this.M.length;
                                                f13 = f3 * length;
                                                float f101111 = f4 * length;
                                                float f101112 = f5 * length;
                                                if (i6 > 0) {
                                                    length = 1.0f / i6;
                                                }
                                                f14 = f6 * length;
                                                f15 = f7 * length;
                                                f16 = f8 * length;
                                                Arrays.fill(this.Q, 0.0f);
                                                while (i8 < 128) {
                                                    i27 = i8 * 96;
                                                    fAbs2 = 1.0f - ((Math.abs((i8 / 128.0f) - 0.5f) * 0.18f) * 2.0f);
                                                    f65 = 0.0f;
                                                    i28 = 0;
                                                    while (i28 < i26) {
                                                        int i5113 = i27 + i28;
                                                        int i5114 = this.M[i5113];
                                                        float f101113 = ((i5114 >> 16) & 255) - f14;
                                                        float f101114 = ((i5114 >> 8) & 255) - f15;
                                                        float f101115 = (i5114 & 255) - f16;
                                                        float fSqrt6 = ((float) Math.sqrt((f101115 * f101115) + ((f101114 * f101114) + (f101113 * f101113)))) / 255.0f;
                                                        if (i28 > 0) {
                                                            fAbs3 = 0.0f;
                                                        } else {
                                                            fAbs3 = 0.0f;
                                                        }
                                                        if (i8 > 0) {
                                                            fAbs4 = 0.0f;
                                                        } else {
                                                            fAbs4 = 0.0f;
                                                        }
                                                        f65 += fAbs4;
                                                        this.O[i5113] = ((fSqrt6 * 0.48f) + (Math.min(1.0f, (fAbs3 + fAbs4) / 140.0f) * 0.52f)) * (1.0f - ((Math.abs((i28 / 96.0f) - 0.5f) * 0.15f) * 2.0f)) * fAbs2;
                                                        i28++;
                                                        i27 = i27;
                                                    }
                                                    this.Q[i8] = f65 / 96.0f;
                                                }
                                                i9 = 1;
                                                Arrays.fill(this.P, 0.0f);
                                                i10 = 1;
                                                i11 = 128;
                                                while (i10 <= i11) {
                                                    int i5115 = i10 - 1;
                                                    i22 = i5115 * 96;
                                                    i23 = i10 * 97;
                                                    i24 = i5115 * 97;
                                                    i25 = i9;
                                                    f64 = 0.0f;
                                                    while (i25 <= i21) {
                                                        f64 += this.O[(i25 - 1) + i22];
                                                        float[] fArr1112 = this.P;
                                                        fArr1112[i23 + i25] = fArr1112[i24 + i25] + f64;
                                                        i25 += i9;
                                                    }
                                                    i10 += i9;
                                                    i11 = 128;
                                                    i9 = 1;
                                                }
                                                fMax = Math.max(0.001f, this.P[12512]);
                                                i12 = 20;
                                                i13 = 42;
                                                while (i12 <= 107) {
                                                    float[] fArr1113 = this.Q;
                                                    int i5116 = i12 + 1;
                                                    f63 = ((fArr1113[i12 - 1] + fArr1113[i5116]) * 0.5f) + fArr1113[i12];
                                                    if (f63 > f77) {
                                                        i13 = i12;
                                                        f77 = f63;
                                                    }
                                                    i12 = i5116;
                                                }
                                                f17 = i13 / 128.0f;
                                                fArr = new float[]{-1.0E9f, -1.0E9f, -1.0E9f, -1.0E9f};
                                                fArr2 = new float[4];
                                                fArr3 = new float[4];
                                                fArr4 = new float[4];
                                                fArr5 = new float[4];
                                                fArr6 = new float[]{0.38f, 0.46f, 0.56f};
                                                fArr7 = new float[]{0.26f, 0.36f, 0.46f, 0.54f, 0.64f, 0.74f};
                                                fArr8 = new float[]{0.34f, 0.42f, 0.48f, 0.54f};
                                                float f101116 = this.S;
                                                float f101117 = this.U;
                                                f18 = (f101116 + f101117) * 0.5f;
                                                f19 = (this.T + this.V) * 0.5f;
                                                f20 = f101117 - f101116;
                                                f21 = 0.16f;
                                                f22 = 0.7f;
                                                f23 = -1.0E9f;
                                                f24 = 0.78f;
                                                f25 = 0.16f;
                                                i14 = 0;
                                                while (true) {
                                                    f26 = f21;
                                                    if (i14 >= 3) {
                                                        break;
                                                        break;
                                                    }
                                                    f36 = fArr6[i14];
                                                    f37 = f36 * 0.5f;
                                                    float f101118 = f13;
                                                    f38 = f23;
                                                    float[] fArr1114 = fArr6;
                                                    i16 = 0;
                                                    while (i16 < i15) {
                                                        f39 = fArr8[i16];
                                                        f40 = f39 - f37;
                                                        f41 = f39 + f37;
                                                        if (f40 < 0.14f) {
                                                            f41 = f36 + 0.14f;
                                                            f40 = 0.14f;
                                                        }
                                                        if (f41 > 0.72f) {
                                                            f40 = 0.72f - f36;
                                                            f42 = 0.72f;
                                                        } else {
                                                            f42 = f41;
                                                        }
                                                        if (f40 < 0.14f) {
                                                            f43 = 0.14f;
                                                        } else {
                                                            f43 = f40;
                                                        }
                                                        int i5117 = i16;
                                                        fArr9 = fArr5;
                                                        i17 = 0;
                                                        i18 = 6;
                                                        while (i17 < i18) {
                                                            f44 = fArr7[i17];
                                                            f45 = f44 - f37;
                                                            f46 = f44 + f37;
                                                            if (f45 < 0.04f) {
                                                                f46 = f36 + 0.04f;
                                                                f45 = 0.04f;
                                                            }
                                                            if (f46 > 0.96f) {
                                                                f47 = 0.96f - f36;
                                                                f48 = 0.96f;
                                                            } else {
                                                                f47 = f45;
                                                                f48 = f46;
                                                            }
                                                            float f101119 = f(f47, f43, f48, f42);
                                                            fArr10 = fArr4;
                                                            fArr11 = fArr3;
                                                            float fMax115 = f101119 / Math.max(1.0f, (f36 * 128.0f) * (f36 * 96.0f));
                                                            fArr12 = fArr2;
                                                            float fMax116 = fMax115 / Math.max(1.0E-4f, fMax / 12288.0f);
                                                            float f111110 = f101119 / fMax;
                                                            if (f17 >= f43 + 0.06f) {
                                                                fMax7 = 0.5f;
                                                            } else {
                                                                fMax7 = 0.5f;
                                                            }
                                                            if (z6) {
                                                                f49 = 0.0f;
                                                            } else {
                                                                f49 = 0.72f;
                                                            }
                                                            if (z6) {
                                                                f50 = 0.5f;
                                                            } else {
                                                                f50 = 0.75f;
                                                            }
                                                            if (z6) {
                                                                f55 = f11;
                                                                float f111111 = f9;
                                                                float f111112 = f12;
                                                                f52 = f10;
                                                                float f111113 = f52 - f111111;
                                                                float fMax117 = (Math.max(0.0f, Math.min(f42, f52) - Math.max(f43, f111111)) * Math.max(0.0f, Math.min(f48, f111112) - Math.max(f47, f55))) / Math.max(1.0E-4f, (f111112 - f55) * f111113);
                                                                f60 = (f111111 - f43) / f36;
                                                                float f111114 = (f42 - f52) / f36;
                                                                if (!z5) {
                                                                    if (f60 > 0.05f) {
                                                                        f61 = 0.55f;
                                                                    } else {
                                                                        f61 = 0.55f;
                                                                    }
                                                                } else if (f60 > 0.05f) {
                                                                    f61 = 0.55f;
                                                                } else {
                                                                    f61 = 0.55f;
                                                                }
                                                                f50 = f61;
                                                                float f111115 = (((f55 + f111112) * 0.5f) - f47) / f36;
                                                                if (z5) {
                                                                    f62 = 0.32f;
                                                                } else {
                                                                    f62 = 0.5f;
                                                                }
                                                                float f111116 = (((f62 * f111113) + f111111) - f43) / f36;
                                                                f51 = fMax117;
                                                                float fMin11 = Math.min(Math.abs(f111115 - 0.333f), Math.abs(f111115 - 0.667f));
                                                                f54 = f111111;
                                                                float fMin12 = Math.min(Math.abs(f111116 - 0.333f), Math.abs(f111116 - 0.667f));
                                                                f53 = f111112;
                                                                float fHypot6 = (float) Math.hypot(f111115 - 0.5f, f111116 - 0.5f);
                                                                fMax8 = Math.max(0.0f, 1.0f - ((fMin11 + fMin12) / 0.35f));
                                                                fMax9 = Math.max(0.0f, 1.0f - (fHypot6 / 0.25f));
                                                            } else {
                                                                f51 = f49;
                                                                f52 = f10;
                                                                f53 = f12;
                                                                f54 = f9;
                                                                f55 = f11;
                                                                fMax8 = 0.55f;
                                                                fMax9 = 0.45f;
                                                            }
                                                            float f111117 = f36 - 0.08f;
                                                            float fMin13 = Math.min(2.5f, ((f101119 - f(f47 + 0.04f, f43 + 0.04f, f48 - 0.04f, f42 - 0.04f)) / Math.max(1.0E-4f, fMax)) / Math.max(1.0E-4f, (f36 * f36) - Math.max(0.01f, f111117 * f111117)));
                                                            this.a[0] = Math.min(2.4f, fMax116);
                                                            this.a[1] = Math.min(1.0f, f111110);
                                                            float[] fArr1115 = this.a;
                                                            fArr1115[2] = fMin13;
                                                            fArr1115[3] = fMax7;
                                                            fArr1115[4] = f51;
                                                            fArr1115[5] = f50;
                                                            fArr1115[6] = fMax8;
                                                            fArr1115[7] = fMax9;
                                                            fArr1115[8] = f36;
                                                            fArr1115[9] = Math.min(1.0f, 2.2f * fMax115);
                                                            float[] fArr1116 = this.a;
                                                            if (z5) {
                                                                f56 = 1.0f;
                                                            } else {
                                                                f56 = 0.0f;
                                                            }
                                                            fArr1116[10] = f56;
                                                            if (z7) {
                                                                f57 = 1.0f;
                                                            } else {
                                                                f57 = 0.0f;
                                                            }
                                                            fArr1116[11] = f57;
                                                            float fG4 = g(fArr1116);
                                                            if (z6) {
                                                                f58 = f51 * 0.85f;
                                                            } else {
                                                                f58 = 0.0f;
                                                            }
                                                            f59 = fG4 + f58;
                                                            if (this.R) {
                                                                fAbs = Math.abs(f36 - f20) + ((float) Math.hypot(f44 - f18, f39 - f19));
                                                                if (fAbs < 0.14f) {
                                                                    f59 += (1.0f - (fAbs / 0.14f)) * 0.08f;
                                                                }
                                                            }
                                                            if (f59 > f38) {
                                                                f38 = f59;
                                                                f25 = f43;
                                                                f24 = f48;
                                                                f26 = f47;
                                                                f22 = f42;
                                                            }
                                                            i19 = 0;
                                                            while (i20 < 4) {
                                                                if (fArr[i20] < fArr[i19]) {
                                                                    i19 = i20;
                                                                }
                                                            }
                                                            if (f59 > fArr[i19]) {
                                                                fArr[i19] = f59;
                                                                fArr12[i19] = f47;
                                                                fArr11[i19] = f43;
                                                                fArr10[i19] = f48;
                                                                fArr9[i19] = f42;
                                                            }
                                                            i17++;
                                                            i18 = 6;
                                                            f11 = f55;
                                                            f10 = f52;
                                                            f36 = f36;
                                                            fArr7 = fArr7;
                                                            fArr3 = fArr11;
                                                            fArr2 = fArr12;
                                                            fArr4 = fArr10;
                                                            f9 = f54;
                                                            f12 = f53;
                                                            fArr = fArr;
                                                            f17 = f17;
                                                            f20 = f20;
                                                            f39 = f39;
                                                            f19 = f19;
                                                        }
                                                        i16 = i5117 + 1;
                                                        f36 = f36;
                                                        fArr8 = fArr8;
                                                        i14 = i14;
                                                        fArr5 = fArr9;
                                                        fArr3 = fArr3;
                                                        f9 = f9;
                                                        fArr = fArr;
                                                        f19 = f19;
                                                    }
                                                    i14++;
                                                    fArr6 = fArr1114;
                                                    f21 = f26;
                                                    f23 = f38;
                                                    f13 = f101118;
                                                    fArr3 = fArr3;
                                                    fArr = fArr;
                                                    f19 = f19;
                                                }
                                                float f111118 = f13;
                                                float[] fArr1117 = fArr;
                                                float[] fArr212 = fArr2;
                                                float[] fArr213 = fArr3;
                                                float[] fArr214 = fArr4;
                                                float[] fArr215 = fArr5;
                                                f27 = f10;
                                                f28 = f12;
                                                f29 = f9;
                                                f30 = f11;
                                                if (this.k != null) {
                                                    z8 = false;
                                                    f31 = f26;
                                                } else {
                                                    z8 = false;
                                                    f31 = f26;
                                                }
                                                if (z6) {
                                                    float fMax118 = Math.max(0.1f, f28 - f30);
                                                    fMax5 = Math.max(0.1f, f27 - f29);
                                                    if (z5) {
                                                        f33 = 1.75f;
                                                    } else {
                                                        f33 = 1.55f;
                                                    }
                                                    float f111119 = fMax118 * f33;
                                                    if (z5) {
                                                        f34 = 1.55f;
                                                    } else {
                                                        f34 = 1.45f;
                                                    }
                                                    float fMax119 = Math.max(0.4f, Math.min(0.92f, Math.max(f111119, f34 * fMax5)));
                                                    float f12114 = (f30 + f28) * 0.5f;
                                                    if (z5) {
                                                        f35 = (fMax5 * 0.36f) + f29;
                                                    } else {
                                                        f35 = (f29 + f27) * 0.5f;
                                                    }
                                                    fMax6 = Math.max(0.04f, Math.min(0.96f - fMax119, f12114 - (fMax119 * 0.5f)));
                                                    fMax2 = Math.max(0.14f, Math.min(0.72f - fMax119, f35 - ((z5 ? 0.38f : 0.5f) * fMax119)));
                                                    f32 = fMax6 + fMax119;
                                                    fMin = Math.min(0.72f, fMax119 + fMax2);
                                                    if (fMax6 <= f30 + 0.02f) {
                                                        fMax2 = f25;
                                                        f32 = f24;
                                                        fMin = f22;
                                                    } else {
                                                        fMax2 = f25;
                                                        f32 = f24;
                                                        fMin = f22;
                                                    }
                                                } else {
                                                    fMax2 = f25;
                                                    f32 = f24;
                                                    fMin = f22;
                                                }
                                                if (this.R) {
                                                    this.S = f31;
                                                    this.T = fMax2;
                                                    this.U = f32;
                                                    this.V = fMin;
                                                    z9 = true;
                                                    this.R = true;
                                                } else {
                                                    z9 = true;
                                                    if (Math.max(Math.max(Math.abs(f31 - this.S), Math.abs(fMax2 - this.T)), Math.max(Math.abs(f32 - this.U), Math.abs(fMin - this.V))) > 0.025f) {
                                                        float f12115 = this.S;
                                                        this.S = z1.a(f31, f12115, 0.22f, f12115);
                                                        float f12116 = this.T;
                                                        this.T = z1.a(fMax2, f12116, 0.22f, f12116);
                                                        float f12117 = this.U;
                                                        this.U = z1.a(f32, f12117, 0.22f, f12117);
                                                        float f12118 = this.V;
                                                        this.V = z1.a(fMin, f12118, 0.22f, f12118);
                                                    }
                                                }
                                                fMax3 = Math.max(0.25f, this.U - this.S);
                                                fMax4 = Math.max(1.0f, Math.min(3.5f, 1.0f / fMax3));
                                                if (this.R) {
                                                    float f12119 = this.W;
                                                    fMax4 = z1.a(fMax4, f12119, 0.25f, f12119);
                                                }
                                                this.W = fMax4;
                                                float f121110 = (this.S + this.U) * 0.5f;
                                                float f121111 = (this.T + this.V) * 0.5f;
                                                if (fMax3 >= 0.85f) {
                                                    z10 = z8;
                                                } else {
                                                    z10 = z8;
                                                }
                                                if (z10) {
                                                    strC = r7.c("ai_compose_aligned");
                                                    str3 = str2;
                                                } else {
                                                    if (str2 != null) {
                                                        str3 = str2;
                                                        str4 = String.format(Locale.US, "%s · %.1f×", str3, Float.valueOf(this.W));
                                                    } else {
                                                        str3 = str2;
                                                        str4 = String.format(Locale.US, "%.1f×", Float.valueOf(this.W));
                                                    }
                                                    strC = str4;
                                                }
                                                String strC5 = c(z10, z6, z5, z7, i4110, str3, this.W, (f101112 * 0.114f) + (0.587f * f101111) + (0.299f * f111118));
                                                this.s0 = strC;
                                                this.t0 = strC5;
                                                return new a2(this.S, this.T, this.U, this.V, this.W, z10, strC, strC5);
                                            }
                                        } else if (z && i63 == i2 && fSqrt5 > f76 * 0.65f) {
                                            fD = fA;
                                            try {
                                                if (Math.hypot(f137 - ((fD2 + fD3) * 0.5f), f136 - ((f69 + fD) * 0.5f)) < 0.11999999731779099d) {
                                                    float fMax22 = (fSqrt5 / Math.max(1.0E-4f, f76)) * 0.25f;
                                                    float fA2 = z1.a(fD8, fD2, fMax22, fD2);
                                                    float fA3 = z1.a(fD9, f69, fMax22, f69);
                                                    float fA4 = z1.a(fD10, fD3, fMax22, fD3);
                                                    fA = z1.a(fD11, fD, fMax22, fD);
                                                    f132 = f76;
                                                    f69 = fA3;
                                                    fD3 = fA4;
                                                    fD2 = fA2;
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                Log.w("AiCompose", "TFLite infer fallback to saliency: " + th.getMessage());
                                                f = f69;
                                                i = i33;
                                                RectF[] rectFArr5 = this.u0;
                                                if (z) {
                                                    z3 = z;
                                                    z4 = z2;
                                                    f2 = f;
                                                } else {
                                                    z3 = z;
                                                    z4 = z2;
                                                    f2 = f;
                                                }
                                                if (z3) {
                                                    strE = "Group";
                                                }
                                                str = strE;
                                                if (!z3) {
                                                    if (!this.X) {
                                                        this.Y = fD2;
                                                        this.Z = f2;
                                                        this.a0 = fD3;
                                                        this.b0 = fD;
                                                        this.c0 = i2;
                                                        this.d0 = z4;
                                                        this.e0 = str;
                                                        this.X = true;
                                                        this.f0 = 0;
                                                        this.g0 = -1;
                                                        this.h0 = 0;
                                                    } else if (i2 != this.c0) {
                                                        float f817 = this.Y;
                                                        this.Y = z1.a(fD2, f817, 0.32f, f817);
                                                        float f911110 = this.Z;
                                                        this.Z = z1.a(f2, f911110, 0.32f, f911110);
                                                        float f911111 = this.a0;
                                                        this.a0 = z1.a(fD3, f911111, 0.32f, f911111);
                                                        float f911112 = this.b0;
                                                        this.b0 = z1.a(fD, f911112, 0.32f, f911112);
                                                        this.c0 = i2;
                                                        this.d0 = z4;
                                                        this.e0 = str;
                                                        this.f0 = 0;
                                                        this.g0 = -1;
                                                        this.h0 = 0;
                                                    } else {
                                                        float f818 = this.Y;
                                                        this.Y = z1.a(fD2, f818, 0.32f, f818);
                                                        float f911113 = this.Z;
                                                        this.Z = z1.a(f2, f911113, 0.32f, f911113);
                                                        float f911114 = this.a0;
                                                        this.a0 = z1.a(fD3, f911114, 0.32f, f911114);
                                                        float f911115 = this.b0;
                                                        this.b0 = z1.a(fD, f911115, 0.32f, f911115);
                                                        this.c0 = i2;
                                                        this.d0 = z4;
                                                        this.e0 = str;
                                                        this.f0 = 0;
                                                        this.g0 = -1;
                                                        this.h0 = 0;
                                                    }
                                                    fD2 = this.Y;
                                                    f2 = this.Z;
                                                    fD3 = this.a0;
                                                    fD = this.b0;
                                                } else {
                                                    if (this.X) {
                                                    }
                                                    this.X = false;
                                                    this.f0 = 0;
                                                    this.g0 = -1;
                                                    this.h0 = 0;
                                                }
                                                z6 = z3;
                                                z5 = z4;
                                                bitmap.getPixels(this.M, 0, 96, 0, 0, 96, 128);
                                                int i4115 = i2;
                                                f3 = 0.0f;
                                                f4 = 0.0f;
                                                i5 = 0;
                                                i6 = 0;
                                                f5 = 0.0f;
                                                f6 = 0.0f;
                                                f7 = 0.0f;
                                                f8 = 0.0f;
                                                i7 = 0;
                                                while (i7 < i4) {
                                                    i29 = i7 * 96;
                                                    if (i7 >= 8) {
                                                        z11 = true;
                                                    } else {
                                                        z11 = true;
                                                    }
                                                    if (i7 < 48) {
                                                        z12 = true;
                                                    } else {
                                                        z12 = false;
                                                    }
                                                    float f911116 = fD;
                                                    float f911117 = fD3;
                                                    i30 = 0;
                                                    while (i30 < 96) {
                                                        int i4116 = i29 + i30;
                                                        float f911118 = f2;
                                                        int i4117 = this.M[i4116];
                                                        float f911119 = fD2;
                                                        int i4118 = (i4117 >> 16) & 255;
                                                        int i4119 = i7;
                                                        int i5118 = (i4117 >> 8) & 255;
                                                        int i5119 = i4117 & 255;
                                                        i31 = i5;
                                                        f66 = i4118;
                                                        f67 = i5118;
                                                        f68 = i5119;
                                                        float f1011110 = (f68 * 0.114f) + (f67 * 0.587f) + (f66 * 0.299f);
                                                        this.N[i4116] = f1011110;
                                                        f3 += f66;
                                                        f4 += f67;
                                                        f5 += f68;
                                                        if (z11) {
                                                            f6 += f66;
                                                            f7 += f67;
                                                            f8 += f68;
                                                            i32 = 1;
                                                            i6++;
                                                        } else {
                                                            f6 += f66;
                                                            f7 += f67;
                                                            f8 += f68;
                                                            i32 = 1;
                                                            i6++;
                                                        }
                                                        if (!z12) {
                                                        }
                                                        i30 += i32;
                                                        f2 = f911118;
                                                        fD2 = f911119;
                                                        i7 = i4119;
                                                    }
                                                    i7++;
                                                    str = str;
                                                    fD = f911116;
                                                    fD3 = f911117;
                                                    f2 = f2;
                                                    fD2 = fD2;
                                                }
                                                str2 = str;
                                                f9 = f2;
                                                f10 = fD;
                                                f11 = fD2;
                                                f12 = fD3;
                                                if (i5 / Math.max(1, 4608) > 0.24f) {
                                                    z7 = true;
                                                } else {
                                                    z7 = false;
                                                }
                                                length = 1.0f / this.M.length;
                                                f13 = f3 * length;
                                                float f1011111 = f4 * length;
                                                float f1011112 = f5 * length;
                                                if (i6 > 0) {
                                                    length = 1.0f / i6;
                                                }
                                                f14 = f6 * length;
                                                f15 = f7 * length;
                                                f16 = f8 * length;
                                                Arrays.fill(this.Q, 0.0f);
                                                while (i8 < 128) {
                                                    i27 = i8 * 96;
                                                    fAbs2 = 1.0f - ((Math.abs((i8 / 128.0f) - 0.5f) * 0.18f) * 2.0f);
                                                    f65 = 0.0f;
                                                    i28 = 0;
                                                    while (i28 < i26) {
                                                        int i51110 = i27 + i28;
                                                        int i51111 = this.M[i51110];
                                                        float f1011113 = ((i51111 >> 16) & 255) - f14;
                                                        float f1011114 = ((i51111 >> 8) & 255) - f15;
                                                        float f1011115 = (i51111 & 255) - f16;
                                                        float fSqrt7 = ((float) Math.sqrt((f1011115 * f1011115) + ((f1011114 * f1011114) + (f1011113 * f1011113)))) / 255.0f;
                                                        if (i28 > 0) {
                                                            fAbs3 = 0.0f;
                                                        } else {
                                                            fAbs3 = 0.0f;
                                                        }
                                                        if (i8 > 0) {
                                                            fAbs4 = 0.0f;
                                                        } else {
                                                            fAbs4 = 0.0f;
                                                        }
                                                        f65 += fAbs4;
                                                        this.O[i51110] = ((fSqrt7 * 0.48f) + (Math.min(1.0f, (fAbs3 + fAbs4) / 140.0f) * 0.52f)) * (1.0f - ((Math.abs((i28 / 96.0f) - 0.5f) * 0.15f) * 2.0f)) * fAbs2;
                                                        i28++;
                                                        i27 = i27;
                                                    }
                                                    this.Q[i8] = f65 / 96.0f;
                                                }
                                                i9 = 1;
                                                Arrays.fill(this.P, 0.0f);
                                                i10 = 1;
                                                i11 = 128;
                                                while (i10 <= i11) {
                                                    int i51112 = i10 - 1;
                                                    i22 = i51112 * 96;
                                                    i23 = i10 * 97;
                                                    i24 = i51112 * 97;
                                                    i25 = i9;
                                                    f64 = 0.0f;
                                                    while (i25 <= i21) {
                                                        f64 += this.O[(i25 - 1) + i22];
                                                        float[] fArr1118 = this.P;
                                                        fArr1118[i23 + i25] = fArr1118[i24 + i25] + f64;
                                                        i25 += i9;
                                                    }
                                                    i10 += i9;
                                                    i11 = 128;
                                                    i9 = 1;
                                                }
                                                fMax = Math.max(0.001f, this.P[12512]);
                                                i12 = 20;
                                                i13 = 42;
                                                while (i12 <= 107) {
                                                    float[] fArr1119 = this.Q;
                                                    int i51113 = i12 + 1;
                                                    f63 = ((fArr1119[i12 - 1] + fArr1119[i51113]) * 0.5f) + fArr1119[i12];
                                                    if (f63 > f77) {
                                                        i13 = i12;
                                                        f77 = f63;
                                                    }
                                                    i12 = i51113;
                                                }
                                                f17 = i13 / 128.0f;
                                                fArr = new float[]{-1.0E9f, -1.0E9f, -1.0E9f, -1.0E9f};
                                                fArr2 = new float[4];
                                                fArr3 = new float[4];
                                                fArr4 = new float[4];
                                                fArr5 = new float[4];
                                                fArr6 = new float[]{0.38f, 0.46f, 0.56f};
                                                fArr7 = new float[]{0.26f, 0.36f, 0.46f, 0.54f, 0.64f, 0.74f};
                                                fArr8 = new float[]{0.34f, 0.42f, 0.48f, 0.54f};
                                                float f1011116 = this.S;
                                                float f1011117 = this.U;
                                                f18 = (f1011116 + f1011117) * 0.5f;
                                                f19 = (this.T + this.V) * 0.5f;
                                                f20 = f1011117 - f1011116;
                                                f21 = 0.16f;
                                                f22 = 0.7f;
                                                f23 = -1.0E9f;
                                                f24 = 0.78f;
                                                f25 = 0.16f;
                                                i14 = 0;
                                                while (true) {
                                                    f26 = f21;
                                                    if (i14 >= 3) {
                                                        break;
                                                        break;
                                                    }
                                                    f36 = fArr6[i14];
                                                    f37 = f36 * 0.5f;
                                                    float f1011118 = f13;
                                                    f38 = f23;
                                                    float[] fArr11110 = fArr6;
                                                    i16 = 0;
                                                    while (i16 < i15) {
                                                        f39 = fArr8[i16];
                                                        f40 = f39 - f37;
                                                        f41 = f39 + f37;
                                                        if (f40 < 0.14f) {
                                                            f41 = f36 + 0.14f;
                                                            f40 = 0.14f;
                                                        }
                                                        if (f41 > 0.72f) {
                                                            f40 = 0.72f - f36;
                                                            f42 = 0.72f;
                                                        } else {
                                                            f42 = f41;
                                                        }
                                                        if (f40 < 0.14f) {
                                                            f43 = 0.14f;
                                                        } else {
                                                            f43 = f40;
                                                        }
                                                        int i51114 = i16;
                                                        fArr9 = fArr5;
                                                        i17 = 0;
                                                        i18 = 6;
                                                        while (i17 < i18) {
                                                            f44 = fArr7[i17];
                                                            f45 = f44 - f37;
                                                            f46 = f44 + f37;
                                                            if (f45 < 0.04f) {
                                                                f46 = f36 + 0.04f;
                                                                f45 = 0.04f;
                                                            }
                                                            if (f46 > 0.96f) {
                                                                f47 = 0.96f - f36;
                                                                f48 = 0.96f;
                                                            } else {
                                                                f47 = f45;
                                                                f48 = f46;
                                                            }
                                                            float f1011119 = f(f47, f43, f48, f42);
                                                            fArr10 = fArr4;
                                                            fArr11 = fArr3;
                                                            float fMax1110 = f1011119 / Math.max(1.0f, (f36 * 128.0f) * (f36 * 96.0f));
                                                            fArr12 = fArr2;
                                                            float fMax1111 = fMax1110 / Math.max(1.0E-4f, fMax / 12288.0f);
                                                            float f1111110 = f1011119 / fMax;
                                                            if (f17 >= f43 + 0.06f) {
                                                                fMax7 = 0.5f;
                                                            } else {
                                                                fMax7 = 0.5f;
                                                            }
                                                            if (z6) {
                                                                f49 = 0.0f;
                                                            } else {
                                                                f49 = 0.72f;
                                                            }
                                                            if (z6) {
                                                                f50 = 0.5f;
                                                            } else {
                                                                f50 = 0.75f;
                                                            }
                                                            if (z6) {
                                                                f55 = f11;
                                                                float f1111111 = f9;
                                                                float f1111112 = f12;
                                                                f52 = f10;
                                                                float f1111113 = f52 - f1111111;
                                                                float fMax1112 = (Math.max(0.0f, Math.min(f42, f52) - Math.max(f43, f1111111)) * Math.max(0.0f, Math.min(f48, f1111112) - Math.max(f47, f55))) / Math.max(1.0E-4f, (f1111112 - f55) * f1111113);
                                                                f60 = (f1111111 - f43) / f36;
                                                                float f1111114 = (f42 - f52) / f36;
                                                                if (!z5) {
                                                                    if (f60 > 0.05f) {
                                                                        f61 = 0.55f;
                                                                    } else {
                                                                        f61 = 0.55f;
                                                                    }
                                                                } else if (f60 > 0.05f) {
                                                                    f61 = 0.55f;
                                                                } else {
                                                                    f61 = 0.55f;
                                                                }
                                                                f50 = f61;
                                                                float f1111115 = (((f55 + f1111112) * 0.5f) - f47) / f36;
                                                                if (z5) {
                                                                    f62 = 0.32f;
                                                                } else {
                                                                    f62 = 0.5f;
                                                                }
                                                                float f1111116 = (((f62 * f1111113) + f1111111) - f43) / f36;
                                                                f51 = fMax1112;
                                                                float fMin14 = Math.min(Math.abs(f1111115 - 0.333f), Math.abs(f1111115 - 0.667f));
                                                                f54 = f1111111;
                                                                float fMin15 = Math.min(Math.abs(f1111116 - 0.333f), Math.abs(f1111116 - 0.667f));
                                                                f53 = f1111112;
                                                                float fHypot7 = (float) Math.hypot(f1111115 - 0.5f, f1111116 - 0.5f);
                                                                fMax8 = Math.max(0.0f, 1.0f - ((fMin14 + fMin15) / 0.35f));
                                                                fMax9 = Math.max(0.0f, 1.0f - (fHypot7 / 0.25f));
                                                            } else {
                                                                f51 = f49;
                                                                f52 = f10;
                                                                f53 = f12;
                                                                f54 = f9;
                                                                f55 = f11;
                                                                fMax8 = 0.55f;
                                                                fMax9 = 0.45f;
                                                            }
                                                            float f1111117 = f36 - 0.08f;
                                                            float fMin16 = Math.min(2.5f, ((f1011119 - f(f47 + 0.04f, f43 + 0.04f, f48 - 0.04f, f42 - 0.04f)) / Math.max(1.0E-4f, fMax)) / Math.max(1.0E-4f, (f36 * f36) - Math.max(0.01f, f1111117 * f1111117)));
                                                            this.a[0] = Math.min(2.4f, fMax1111);
                                                            this.a[1] = Math.min(1.0f, f1111110);
                                                            float[] fArr11111 = this.a;
                                                            fArr11111[2] = fMin16;
                                                            fArr11111[3] = fMax7;
                                                            fArr11111[4] = f51;
                                                            fArr11111[5] = f50;
                                                            fArr11111[6] = fMax8;
                                                            fArr11111[7] = fMax9;
                                                            fArr11111[8] = f36;
                                                            fArr11111[9] = Math.min(1.0f, 2.2f * fMax1110);
                                                            float[] fArr11112 = this.a;
                                                            if (z5) {
                                                                f56 = 1.0f;
                                                            } else {
                                                                f56 = 0.0f;
                                                            }
                                                            fArr11112[10] = f56;
                                                            if (z7) {
                                                                f57 = 1.0f;
                                                            } else {
                                                                f57 = 0.0f;
                                                            }
                                                            fArr11112[11] = f57;
                                                            float fG5 = g(fArr11112);
                                                            if (z6) {
                                                                f58 = f51 * 0.85f;
                                                            } else {
                                                                f58 = 0.0f;
                                                            }
                                                            f59 = fG5 + f58;
                                                            if (this.R) {
                                                                fAbs = Math.abs(f36 - f20) + ((float) Math.hypot(f44 - f18, f39 - f19));
                                                                if (fAbs < 0.14f) {
                                                                    f59 += (1.0f - (fAbs / 0.14f)) * 0.08f;
                                                                }
                                                            }
                                                            if (f59 > f38) {
                                                                f38 = f59;
                                                                f25 = f43;
                                                                f24 = f48;
                                                                f26 = f47;
                                                                f22 = f42;
                                                            }
                                                            i19 = 0;
                                                            while (i20 < 4) {
                                                                if (fArr[i20] < fArr[i19]) {
                                                                    i19 = i20;
                                                                }
                                                            }
                                                            if (f59 > fArr[i19]) {
                                                                fArr[i19] = f59;
                                                                fArr12[i19] = f47;
                                                                fArr11[i19] = f43;
                                                                fArr10[i19] = f48;
                                                                fArr9[i19] = f42;
                                                            }
                                                            i17++;
                                                            i18 = 6;
                                                            f11 = f55;
                                                            f10 = f52;
                                                            f36 = f36;
                                                            fArr7 = fArr7;
                                                            fArr3 = fArr11;
                                                            fArr2 = fArr12;
                                                            fArr4 = fArr10;
                                                            f9 = f54;
                                                            f12 = f53;
                                                            fArr = fArr;
                                                            f17 = f17;
                                                            f20 = f20;
                                                            f39 = f39;
                                                            f19 = f19;
                                                        }
                                                        i16 = i51114 + 1;
                                                        f36 = f36;
                                                        fArr8 = fArr8;
                                                        i14 = i14;
                                                        fArr5 = fArr9;
                                                        fArr3 = fArr3;
                                                        f9 = f9;
                                                        fArr = fArr;
                                                        f19 = f19;
                                                    }
                                                    i14++;
                                                    fArr6 = fArr11110;
                                                    f21 = f26;
                                                    f23 = f38;
                                                    f13 = f1011118;
                                                    fArr3 = fArr3;
                                                    fArr = fArr;
                                                    f19 = f19;
                                                }
                                                float f1111118 = f13;
                                                float[] fArr11113 = fArr;
                                                float[] fArr216 = fArr2;
                                                float[] fArr217 = fArr3;
                                                float[] fArr218 = fArr4;
                                                float[] fArr219 = fArr5;
                                                f27 = f10;
                                                f28 = f12;
                                                f29 = f9;
                                                f30 = f11;
                                                if (this.k != null) {
                                                    z8 = false;
                                                    f31 = f26;
                                                } else {
                                                    z8 = false;
                                                    f31 = f26;
                                                }
                                                if (z6) {
                                                    float fMax1113 = Math.max(0.1f, f28 - f30);
                                                    fMax5 = Math.max(0.1f, f27 - f29);
                                                    if (z5) {
                                                        f33 = 1.75f;
                                                    } else {
                                                        f33 = 1.55f;
                                                    }
                                                    float f1111119 = fMax1113 * f33;
                                                    if (z5) {
                                                        f34 = 1.55f;
                                                    } else {
                                                        f34 = 1.45f;
                                                    }
                                                    float fMax1114 = Math.max(0.4f, Math.min(0.92f, Math.max(f1111119, f34 * fMax5)));
                                                    float f121112 = (f30 + f28) * 0.5f;
                                                    if (z5) {
                                                        f35 = (fMax5 * 0.36f) + f29;
                                                    } else {
                                                        f35 = (f29 + f27) * 0.5f;
                                                    }
                                                    fMax6 = Math.max(0.04f, Math.min(0.96f - fMax1114, f121112 - (fMax1114 * 0.5f)));
                                                    fMax2 = Math.max(0.14f, Math.min(0.72f - fMax1114, f35 - ((z5 ? 0.38f : 0.5f) * fMax1114)));
                                                    f32 = fMax6 + fMax1114;
                                                    fMin = Math.min(0.72f, fMax1114 + fMax2);
                                                    if (fMax6 <= f30 + 0.02f) {
                                                        fMax2 = f25;
                                                        f32 = f24;
                                                        fMin = f22;
                                                    } else {
                                                        fMax2 = f25;
                                                        f32 = f24;
                                                        fMin = f22;
                                                    }
                                                } else {
                                                    fMax2 = f25;
                                                    f32 = f24;
                                                    fMin = f22;
                                                }
                                                if (this.R) {
                                                    this.S = f31;
                                                    this.T = fMax2;
                                                    this.U = f32;
                                                    this.V = fMin;
                                                    z9 = true;
                                                    this.R = true;
                                                } else {
                                                    z9 = true;
                                                    if (Math.max(Math.max(Math.abs(f31 - this.S), Math.abs(fMax2 - this.T)), Math.max(Math.abs(f32 - this.U), Math.abs(fMin - this.V))) > 0.025f) {
                                                        float f121113 = this.S;
                                                        this.S = z1.a(f31, f121113, 0.22f, f121113);
                                                        float f121114 = this.T;
                                                        this.T = z1.a(fMax2, f121114, 0.22f, f121114);
                                                        float f121115 = this.U;
                                                        this.U = z1.a(f32, f121115, 0.22f, f121115);
                                                        float f121116 = this.V;
                                                        this.V = z1.a(fMin, f121116, 0.22f, f121116);
                                                    }
                                                }
                                                fMax3 = Math.max(0.25f, this.U - this.S);
                                                fMax4 = Math.max(1.0f, Math.min(3.5f, 1.0f / fMax3));
                                                if (this.R) {
                                                    float f121117 = this.W;
                                                    fMax4 = z1.a(fMax4, f121117, 0.25f, f121117);
                                                }
                                                this.W = fMax4;
                                                float f121118 = (this.S + this.U) * 0.5f;
                                                float f121119 = (this.T + this.V) * 0.5f;
                                                if (fMax3 >= 0.85f) {
                                                    z10 = z8;
                                                } else {
                                                    z10 = z8;
                                                }
                                                if (z10) {
                                                    strC = r7.c("ai_compose_aligned");
                                                    str3 = str2;
                                                } else {
                                                    if (str2 != null) {
                                                        str3 = str2;
                                                        str4 = String.format(Locale.US, "%s · %.1f×", str3, Float.valueOf(this.W));
                                                    } else {
                                                        str3 = str2;
                                                        str4 = String.format(Locale.US, "%.1f×", Float.valueOf(this.W));
                                                    }
                                                    strC = str4;
                                                }
                                                String strC6 = c(z10, z6, z5, z7, i4115, str3, this.W, (f1011112 * 0.114f) + (0.587f * f1011111) + (0.299f * f1111118));
                                                this.s0 = strC;
                                                this.t0 = strC6;
                                                return new a2(this.S, this.T, this.U, this.V, this.W, z10, strC, strC6);
                                            }
                                        } else {
                                            fD = fA;
                                        }
                                    }
                                    f132 = f76;
                                    fA = fD;
                                }
                            } else {
                                f73 = f131;
                                i62 = i62;
                                z13 = z14;
                                fD = fA;
                                f76 = f132;
                                f132 = f76;
                                fA = fD;
                            }
                            int i65 = i62;
                            i62 = (i65 < 14400 ? this.c ? 3 : 2 : 1) + i65;
                            z14 = z13;
                            f131 = f73;
                            i37 = 1;
                            f78 = 1.0f;
                            i38 = 0;
                        } catch (Throwable th8) {
                            th = th8;
                            fD = fA;
                        }
                    }
                    fD = fA;
                    f = f69;
                }
            } catch (Throwable th9) {
                th = th9;
                i2 = -1;
                fD = 0.0f;
                fD2 = 0.0f;
                f69 = 0.0f;
                fD3 = 0.0f;
                z = false;
                z2 = false;
                i33 = 0;
            }
            i = i33;
        }
        RectF[] rectFArr6 = this.u0;
        if (z || rectFArr6 == null || rectFArr6.length <= 0 || (rectF = rectFArr6[0]) == null) {
            z3 = z;
            z4 = z2;
            f2 = f;
        } else {
            fD2 = d(rectF.left);
            float fD12 = d(rectF.top);
            fD3 = d(rectF.right);
            fD = d(rectF.bottom);
            z3 = fD3 - fD2 > 0.03f && fD - fD12 > 0.03f;
            strE = "Portrait";
            f2 = fD12;
            i2 = 0;
            z4 = true;
        }
        if (z3 && i2 == 0 && i >= 2) {
            strE = "Group";
        }
        str = strE;
        if (!z3) {
            if (this.X || (i3 = this.f0) >= 3) {
                this.X = false;
                this.f0 = 0;
                this.g0 = -1;
                this.h0 = 0;
            } else {
                this.f0 = i3 + 1;
                fD2 = this.Y;
                f2 = this.Z;
                fD3 = this.a0;
                fD = this.b0;
                z5 = this.d0;
                str = this.e0;
                z6 = true;
            }
            bitmap.getPixels(this.M, 0, 96, 0, 0, 96, 128);
            int i41110 = i2;
            f3 = 0.0f;
            f4 = 0.0f;
            i5 = 0;
            i6 = 0;
            f5 = 0.0f;
            f6 = 0.0f;
            f7 = 0.0f;
            f8 = 0.0f;
            i7 = 0;
            while (i7 < i4) {
                i29 = i7 * 96;
                if (i7 >= 8 || i7 >= 120) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (i7 < 48) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                float f9111110 = fD;
                float f9111111 = fD3;
                i30 = 0;
                while (i30 < 96) {
                    int i41111 = i29 + i30;
                    float f9111112 = f2;
                    int i41112 = this.M[i41111];
                    float f9111113 = fD2;
                    int i41113 = (i41112 >> 16) & 255;
                    int i41114 = i7;
                    int i51115 = (i41112 >> 8) & 255;
                    int i51116 = i41112 & 255;
                    i31 = i5;
                    f66 = i41113;
                    f67 = i51115;
                    f68 = i51116;
                    float f10111110 = (f68 * 0.114f) + (f67 * 0.587f) + (f66 * 0.299f);
                    this.N[i41111] = f10111110;
                    f3 += f66;
                    f4 += f67;
                    f5 += f68;
                    if (z11 || i30 < 8 || i30 >= 88) {
                        f6 += f66;
                        f7 += f67;
                        f8 += f68;
                        i32 = 1;
                        i6++;
                    } else {
                        i32 = 1;
                    }
                    if (!z12 && f10111110 > 130.0f && i51116 >= i41113 - 10) {
                        if (Math.abs(i51115 - i51116) < 42) {
                            i5 = i31 + 1;
                        }
                        i30 += i32;
                        f2 = f9111112;
                        fD2 = f9111113;
                        i7 = i41114;
                    }
                    i30 += i32;
                    f2 = f9111112;
                    fD2 = f9111113;
                    i7 = i41114;
                }
                i7++;
                str = str;
                fD = f9111110;
                fD3 = f9111111;
                f2 = f2;
                fD2 = fD2;
            }
            str2 = str;
            f9 = f2;
            f10 = fD;
            f11 = fD2;
            f12 = fD3;
            if (i5 / Math.max(1, 4608) > 0.24f) {
                z7 = true;
            } else {
                z7 = false;
            }
            length = 1.0f / this.M.length;
            f13 = f3 * length;
            float f10111111 = f4 * length;
            float f10111112 = f5 * length;
            if (i6 > 0) {
                length = 1.0f / i6;
            }
            f14 = f6 * length;
            f15 = f7 * length;
            f16 = f8 * length;
            Arrays.fill(this.Q, 0.0f);
            for (i8 = 0; i8 < 128; i8++) {
                i27 = i8 * 96;
                fAbs2 = 1.0f - ((Math.abs((i8 / 128.0f) - 0.5f) * 0.18f) * 2.0f);
                f65 = 0.0f;
                i28 = 0;
                while (i28 < i26) {
                    int i51117 = i27 + i28;
                    int i51118 = this.M[i51117];
                    float f10111113 = ((i51118 >> 16) & 255) - f14;
                    float f10111114 = ((i51118 >> 8) & 255) - f15;
                    float f10111115 = (i51118 & 255) - f16;
                    float fSqrt8 = ((float) Math.sqrt((f10111115 * f10111115) + ((f10111114 * f10111114) + (f10111113 * f10111113)))) / 255.0f;
                    if (i28 > 0 || i28 >= 95) {
                        fAbs3 = 0.0f;
                    } else {
                        float[] fArr32 = this.N;
                        fAbs3 = Math.abs(fArr32[i51117 + 1] - fArr32[i51117 - 1]);
                    }
                    if (i8 > 0 || i8 >= 127) {
                        fAbs4 = 0.0f;
                    } else {
                        float[] fArr33 = this.N;
                        fAbs4 = Math.abs(fArr33[i51117 + 96] - fArr33[i51117 - 96]);
                    }
                    f65 += fAbs4;
                    this.O[i51117] = ((fSqrt8 * 0.48f) + (Math.min(1.0f, (fAbs3 + fAbs4) / 140.0f) * 0.52f)) * (1.0f - ((Math.abs((i28 / 96.0f) - 0.5f) * 0.15f) * 2.0f)) * fAbs2;
                    i28++;
                    i27 = i27;
                }
                this.Q[i8] = f65 / 96.0f;
            }
            i9 = 1;
            Arrays.fill(this.P, 0.0f);
            i10 = 1;
            i11 = 128;
            while (i10 <= i11) {
                int i51119 = i10 - 1;
                i22 = i51119 * 96;
                i23 = i10 * 97;
                i24 = i51119 * 97;
                i25 = i9;
                f64 = 0.0f;
                while (i25 <= i21) {
                    f64 += this.O[(i25 - 1) + i22];
                    float[] fArr11114 = this.P;
                    fArr11114[i23 + i25] = fArr11114[i24 + i25] + f64;
                    i25 += i9;
                }
                i10 += i9;
                i11 = 128;
                i9 = 1;
            }
            fMax = Math.max(0.001f, this.P[12512]);
            i12 = 20;
            i13 = 42;
            while (i12 <= 107) {
                float[] fArr11115 = this.Q;
                int i511110 = i12 + 1;
                f63 = ((fArr11115[i12 - 1] + fArr11115[i511110]) * 0.5f) + fArr11115[i12];
                if (f63 > f77) {
                    i13 = i12;
                    f77 = f63;
                }
                i12 = i511110;
            }
            f17 = i13 / 128.0f;
            fArr = new float[]{-1.0E9f, -1.0E9f, -1.0E9f, -1.0E9f};
            fArr2 = new float[4];
            fArr3 = new float[4];
            fArr4 = new float[4];
            fArr5 = new float[4];
            fArr6 = new float[]{0.38f, 0.46f, 0.56f};
            fArr7 = new float[]{0.26f, 0.36f, 0.46f, 0.54f, 0.64f, 0.74f};
            fArr8 = new float[]{0.34f, 0.42f, 0.48f, 0.54f};
            float f10111116 = this.S;
            float f10111117 = this.U;
            f18 = (f10111116 + f10111117) * 0.5f;
            f19 = (this.T + this.V) * 0.5f;
            f20 = f10111117 - f10111116;
            f21 = 0.16f;
            f22 = 0.7f;
            f23 = -1.0E9f;
            f24 = 0.78f;
            f25 = 0.16f;
            i14 = 0;
            while (true) {
                f26 = f21;
                if (i14 >= 3) {
                    break;
                    break;
                }
                f36 = fArr6[i14];
                f37 = f36 * 0.5f;
                float f10111118 = f13;
                f38 = f23;
                float[] fArr11116 = fArr6;
                i16 = 0;
                while (i16 < i15) {
                    f39 = fArr8[i16];
                    f40 = f39 - f37;
                    f41 = f39 + f37;
                    if (f40 < 0.14f) {
                        f41 = f36 + 0.14f;
                        f40 = 0.14f;
                    }
                    if (f41 > 0.72f) {
                        f40 = 0.72f - f36;
                        f42 = 0.72f;
                    } else {
                        f42 = f41;
                    }
                    if (f40 < 0.14f) {
                        f43 = 0.14f;
                    } else {
                        f43 = f40;
                    }
                    int i511111 = i16;
                    fArr9 = fArr5;
                    i17 = 0;
                    i18 = 6;
                    while (i17 < i18) {
                        f44 = fArr7[i17];
                        f45 = f44 - f37;
                        f46 = f44 + f37;
                        if (f45 < 0.04f) {
                            f46 = f36 + 0.04f;
                            f45 = 0.04f;
                        }
                        if (f46 > 0.96f) {
                            f47 = 0.96f - f36;
                            f48 = 0.96f;
                        } else {
                            f47 = f45;
                            f48 = f46;
                        }
                        float f10111119 = f(f47, f43, f48, f42);
                        fArr10 = fArr4;
                        fArr11 = fArr3;
                        float fMax1115 = f10111119 / Math.max(1.0f, (f36 * 128.0f) * (f36 * 96.0f));
                        fArr12 = fArr2;
                        float fMax1116 = fMax1115 / Math.max(1.0E-4f, fMax / 12288.0f);
                        float f11111110 = f10111119 / fMax;
                        if (f17 >= f43 + 0.06f || f17 > f42 - 0.06f) {
                            fMax7 = 0.5f;
                        } else {
                            float f142 = (f17 - f43) / f36;
                            fMax7 = Math.max(0.0f, 1.0f - (Math.min(Math.abs(f142 - 0.333f), Math.abs(f142 - 0.667f)) / 0.25f));
                        }
                        if (z6) {
                            f49 = 0.0f;
                        } else {
                            f49 = 0.72f;
                        }
                        if (z6) {
                            f50 = 0.5f;
                        } else {
                            f50 = 0.75f;
                        }
                        if (z6) {
                            f55 = f11;
                            float f11111111 = f9;
                            float f11111112 = f12;
                            f52 = f10;
                            float f11111113 = f52 - f11111111;
                            float fMax1117 = (Math.max(0.0f, Math.min(f42, f52) - Math.max(f43, f11111111)) * Math.max(0.0f, Math.min(f48, f11111112) - Math.max(f47, f55))) / Math.max(1.0E-4f, (f11111112 - f55) * f11111113);
                            f60 = (f11111111 - f43) / f36;
                            float f11111114 = (f42 - f52) / f36;
                            if (!z5 && f60 < 0.06f) {
                                f61 = 0.15f;
                            } else if (f60 > 0.05f || f11111114 <= 0.04f) {
                                f61 = 0.55f;
                            } else {
                                f61 = 0.92f;
                            }
                            f50 = f61;
                            float f11111115 = (((f55 + f11111112) * 0.5f) - f47) / f36;
                            if (z5) {
                                f62 = 0.32f;
                            } else {
                                f62 = 0.5f;
                            }
                            float f11111116 = (((f62 * f11111113) + f11111111) - f43) / f36;
                            f51 = fMax1117;
                            float fMin17 = Math.min(Math.abs(f11111115 - 0.333f), Math.abs(f11111115 - 0.667f));
                            f54 = f11111111;
                            float fMin18 = Math.min(Math.abs(f11111116 - 0.333f), Math.abs(f11111116 - 0.667f));
                            f53 = f11111112;
                            float fHypot8 = (float) Math.hypot(f11111115 - 0.5f, f11111116 - 0.5f);
                            fMax8 = Math.max(0.0f, 1.0f - ((fMin17 + fMin18) / 0.35f));
                            fMax9 = Math.max(0.0f, 1.0f - (fHypot8 / 0.25f));
                        } else {
                            f51 = f49;
                            f52 = f10;
                            f53 = f12;
                            f54 = f9;
                            f55 = f11;
                            fMax8 = 0.55f;
                            fMax9 = 0.45f;
                        }
                        float f11111117 = f36 - 0.08f;
                        float fMin19 = Math.min(2.5f, ((f10111119 - f(f47 + 0.04f, f43 + 0.04f, f48 - 0.04f, f42 - 0.04f)) / Math.max(1.0E-4f, fMax)) / Math.max(1.0E-4f, (f36 * f36) - Math.max(0.01f, f11111117 * f11111117)));
                        this.a[0] = Math.min(2.4f, fMax1116);
                        this.a[1] = Math.min(1.0f, f11111110);
                        float[] fArr11117 = this.a;
                        fArr11117[2] = fMin19;
                        fArr11117[3] = fMax7;
                        fArr11117[4] = f51;
                        fArr11117[5] = f50;
                        fArr11117[6] = fMax8;
                        fArr11117[7] = fMax9;
                        fArr11117[8] = f36;
                        fArr11117[9] = Math.min(1.0f, 2.2f * fMax1115);
                        float[] fArr11118 = this.a;
                        if (z5) {
                            f56 = 1.0f;
                        } else {
                            f56 = 0.0f;
                        }
                        fArr11118[10] = f56;
                        if (z7) {
                            f57 = 1.0f;
                        } else {
                            f57 = 0.0f;
                        }
                        fArr11118[11] = f57;
                        float fG6 = g(fArr11118);
                        if (z6) {
                            f58 = f51 * 0.85f;
                        } else {
                            f58 = 0.0f;
                        }
                        f59 = fG6 + f58;
                        if (this.R) {
                            fAbs = Math.abs(f36 - f20) + ((float) Math.hypot(f44 - f18, f39 - f19));
                            if (fAbs < 0.14f) {
                                f59 += (1.0f - (fAbs / 0.14f)) * 0.08f;
                            }
                        }
                        if (f59 > f38) {
                            f38 = f59;
                            f25 = f43;
                            f24 = f48;
                            f26 = f47;
                            f22 = f42;
                        }
                        i19 = 0;
                        while (i20 < 4) {
                            if (fArr[i20] < fArr[i19]) {
                                i19 = i20;
                            }
                        }
                        if (f59 > fArr[i19]) {
                            fArr[i19] = f59;
                            fArr12[i19] = f47;
                            fArr11[i19] = f43;
                            fArr10[i19] = f48;
                            fArr9[i19] = f42;
                        }
                        i17++;
                        i18 = 6;
                        f11 = f55;
                        f10 = f52;
                        f36 = f36;
                        fArr7 = fArr7;
                        fArr3 = fArr11;
                        fArr2 = fArr12;
                        fArr4 = fArr10;
                        f9 = f54;
                        f12 = f53;
                        fArr = fArr;
                        f17 = f17;
                        f20 = f20;
                        f39 = f39;
                        f19 = f19;
                    }
                    i16 = i511111 + 1;
                    f36 = f36;
                    fArr8 = fArr8;
                    i14 = i14;
                    fArr5 = fArr9;
                    fArr3 = fArr3;
                    f9 = f9;
                    fArr = fArr;
                    f19 = f19;
                }
                i14++;
                fArr6 = fArr11116;
                f21 = f26;
                f23 = f38;
                f13 = f10111118;
                fArr3 = fArr3;
                fArr = fArr;
                f19 = f19;
            }
            float f11111118 = f13;
            float[] fArr11119 = fArr;
            float[] fArr2110 = fArr2;
            float[] fArr2111 = fArr3;
            float[] fArr2112 = fArr4;
            float[] fArr2113 = fArr5;
            f27 = f10;
            f28 = f12;
            f29 = f9;
            f30 = f11;
            if (this.k != null || this.l == null || this.c) {
                z8 = false;
                f31 = f26;
            } else {
                int i66 = 96;
                int i67 = 0;
                while (i67 < i66) {
                    try {
                        int i68 = ((i67 * 128) / i66) * i66;
                        int i69 = i67 * 288;
                        int i70 = 0;
                        while (i70 < i66) {
                            int i71 = this.M[i68 + i70];
                            float[] fArr34 = this.n;
                            int i72 = (i70 * 3) + i69;
                            fArr34[i72] = ((i71 >> 16) & 255) / 255.0f;
                            fArr34[i72 + 1] = ((i71 >> 8) & 255) / 255.0f;
                            fArr34[i72 + 2] = (i71 & 255) / 255.0f;
                            i70++;
                            i66 = 96;
                        }
                        i67++;
                        i66 = 96;
                    } catch (Throwable unused) {
                        f31 = f26;
                    }
                }
                f31 = f26;
                int i73 = 0;
                float f143 = -1.0E9f;
                for (int i74 = 4; i73 < i74; i74 = 4) {
                    try {
                        if (fArr11119[i73] >= -1.0E8f) {
                            int iRound2 = Math.round(fArr2110[i73] * 96.0f);
                            int iRound3 = Math.round(fArr2112[i73] * 96.0f);
                            int iRound4 = Math.round(fArr2111[i73] * 96.0f);
                            int iRound5 = Math.round(fArr2113[i73] * 96.0f);
                            this.l.rewind();
                            int i75 = 0;
                            while (true) {
                                if (i75 >= 96) {
                                    break;
                                }
                                boolean z15 = i75 >= iRound4 && i75 < iRound5;
                                int i76 = i75 * 288;
                                int i77 = 0;
                                for (int i78 = 96; i77 < i78; i78 = 96) {
                                    int i79 = (i77 * 3) + i76;
                                    this.l.putFloat(this.n[i79]);
                                    this.l.putFloat(this.n[i79 + 1]);
                                    this.l.putFloat(this.n[i79 + 2]);
                                    this.l.putFloat((!z15 || i77 < iRound2 || i77 >= iRound3) ? 0.0f : 1.0f);
                                    i77++;
                                }
                                i75++;
                            }
                            this.l.rewind();
                            this.k.run(this.l, this.m);
                            z8 = false;
                            try {
                                float f144 = (this.m[0][0] * 0.42f) + fArr11119[i73];
                                if (f144 > f143) {
                                    f31 = fArr2110[i73];
                                    f25 = fArr2111[i73];
                                    f24 = fArr2112[i73];
                                    f22 = fArr2113[i73];
                                    f143 = f144;
                                } else {
                                    continue;
                                }
                            } catch (Throwable unused2) {
                            }
                        }
                        i73++;
                    } catch (Throwable unused3) {
                        z8 = false;
                    }
                }
                z8 = false;
            }
            if (z6) {
                float fMax1118 = Math.max(0.1f, f28 - f30);
                fMax5 = Math.max(0.1f, f27 - f29);
                if (z5) {
                    f33 = 1.75f;
                } else {
                    f33 = 1.55f;
                }
                float f11111119 = fMax1118 * f33;
                if (z5) {
                    f34 = 1.55f;
                } else {
                    f34 = 1.45f;
                }
                float fMax1119 = Math.max(0.4f, Math.min(0.92f, Math.max(f11111119, f34 * fMax5)));
                float f1211110 = (f30 + f28) * 0.5f;
                if (z5) {
                    f35 = (fMax5 * 0.36f) + f29;
                } else {
                    f35 = (f29 + f27) * 0.5f;
                }
                fMax6 = Math.max(0.04f, Math.min(0.96f - fMax1119, f1211110 - (fMax1119 * 0.5f)));
                fMax2 = Math.max(0.14f, Math.min(0.72f - fMax1119, f35 - ((z5 ? 0.38f : 0.5f) * fMax1119)));
                f32 = fMax6 + fMax1119;
                fMin = Math.min(0.72f, fMax1119 + fMax2);
                if (fMax6 <= f30 + 0.02f || f32 < f28 - 0.02f || fMax2 > f29 + 0.02f || fMin < f27 - 0.02f) {
                    fMax2 = f25;
                    f32 = f24;
                    fMin = f22;
                } else {
                    f31 = fMax6;
                }
            } else {
                fMax2 = f25;
                f32 = f24;
                fMin = f22;
            }
            if (this.R) {
                this.S = f31;
                this.T = fMax2;
                this.U = f32;
                this.V = fMin;
                z9 = true;
                this.R = true;
            } else {
                z9 = true;
                if (Math.max(Math.max(Math.abs(f31 - this.S), Math.abs(fMax2 - this.T)), Math.max(Math.abs(f32 - this.U), Math.abs(fMin - this.V))) > 0.025f) {
                    float f1211111 = this.S;
                    this.S = z1.a(f31, f1211111, 0.22f, f1211111);
                    float f1211112 = this.T;
                    this.T = z1.a(fMax2, f1211112, 0.22f, f1211112);
                    float f1211113 = this.U;
                    this.U = z1.a(f32, f1211113, 0.22f, f1211113);
                    float f1211114 = this.V;
                    this.V = z1.a(fMin, f1211114, 0.22f, f1211114);
                }
            }
            fMax3 = Math.max(0.25f, this.U - this.S);
            fMax4 = Math.max(1.0f, Math.min(3.5f, 1.0f / fMax3));
            if (this.R) {
                float f1211115 = this.W;
                fMax4 = z1.a(fMax4, f1211115, 0.25f, f1211115);
            }
            this.W = fMax4;
            float f1211116 = (this.S + this.U) * 0.5f;
            float f1211117 = (this.T + this.V) * 0.5f;
            if (fMax3 >= 0.85f || Math.abs(f1211116 - 0.5f) >= 0.06f || Math.abs(f1211117 - 0.5f) >= 0.06f || Math.abs(this.v0) > 2.5f) {
                z10 = z8;
            } else {
                z10 = z9;
            }
            if (z10) {
                strC = r7.c("ai_compose_aligned");
                str3 = str2;
            } else {
                if (str2 != null) {
                    str3 = str2;
                    str4 = String.format(Locale.US, "%s · %.1f×", str3, Float.valueOf(this.W));
                } else {
                    str3 = str2;
                    str4 = String.format(Locale.US, "%.1f×", Float.valueOf(this.W));
                }
                strC = str4;
            }
            String strC7 = c(z10, z6, z5, z7, i41110, str3, this.W, (f10111112 * 0.114f) + (0.587f * f10111111) + (0.299f * f11111118));
            this.s0 = strC;
            this.t0 = strC7;
            return new a2(this.S, this.T, this.U, this.V, this.W, z10, strC, strC7);
        }
        if (!this.X) {
            this.Y = fD2;
            this.Z = f2;
            this.a0 = fD3;
            this.b0 = fD;
            this.c0 = i2;
            this.d0 = z4;
            this.e0 = str;
            this.X = true;
            this.f0 = 0;
            this.g0 = -1;
            this.h0 = 0;
        } else if (i2 != this.c0 || Math.hypot((((fD2 + fD3) - this.Y) - this.a0) * 0.5f, (((f2 + fD) - this.Z) - this.b0) * 0.5f) < 0.1599999964237213d) {
            float f819 = this.Y;
            this.Y = z1.a(fD2, f819, 0.32f, f819);
            float f9111114 = this.Z;
            this.Z = z1.a(f2, f9111114, 0.32f, f9111114);
            float f9111115 = this.a0;
            this.a0 = z1.a(fD3, f9111115, 0.32f, f9111115);
            float f9111116 = this.b0;
            this.b0 = z1.a(fD, f9111116, 0.32f, f9111116);
            this.c0 = i2;
            this.d0 = z4;
            this.e0 = str;
            this.f0 = 0;
            this.g0 = -1;
            this.h0 = 0;
        } else {
            if (i2 == this.g0) {
                this.h0++;
            } else {
                this.g0 = i2;
                this.h0 = 1;
            }
            if (this.h0 >= 2) {
                this.Y = fD2;
                this.Z = f2;
                this.a0 = fD3;
                this.b0 = fD;
                this.c0 = i2;
                this.d0 = z4;
                this.e0 = str;
                this.f0 = 0;
                this.g0 = -1;
                this.h0 = 0;
            } else {
                z4 = this.d0;
                str = this.e0;
            }
        }
        fD2 = this.Y;
        f2 = this.Z;
        fD3 = this.a0;
        fD = this.b0;
        z6 = z3;
        z5 = z4;
        bitmap.getPixels(this.M, 0, 96, 0, 0, 96, 128);
        int i41115 = i2;
        f3 = 0.0f;
        f4 = 0.0f;
        i5 = 0;
        i6 = 0;
        f5 = 0.0f;
        f6 = 0.0f;
        f7 = 0.0f;
        f8 = 0.0f;
        i7 = 0;
        while (i7 < i4) {
            i29 = i7 * 96;
            if (i7 >= 8) {
                z11 = true;
            } else {
                z11 = true;
            }
            if (i7 < 48) {
                z12 = true;
            } else {
                z12 = false;
            }
            float f9111117 = fD;
            float f9111118 = fD3;
            i30 = 0;
            while (i30 < 96) {
                int i41116 = i29 + i30;
                float f9111119 = f2;
                int i41117 = this.M[i41116];
                float f91111110 = fD2;
                int i41118 = (i41117 >> 16) & 255;
                int i41119 = i7;
                int i511112 = (i41117 >> 8) & 255;
                int i511113 = i41117 & 255;
                i31 = i5;
                f66 = i41118;
                f67 = i511112;
                f68 = i511113;
                float f101111110 = (f68 * 0.114f) + (f67 * 0.587f) + (f66 * 0.299f);
                this.N[i41116] = f101111110;
                f3 += f66;
                f4 += f67;
                f5 += f68;
                if (z11) {
                    f6 += f66;
                    f7 += f67;
                    f8 += f68;
                    i32 = 1;
                    i6++;
                } else {
                    f6 += f66;
                    f7 += f67;
                    f8 += f68;
                    i32 = 1;
                    i6++;
                }
                if (!z12) {
                }
                i30 += i32;
                f2 = f9111119;
                fD2 = f91111110;
                i7 = i41119;
            }
            i7++;
            str = str;
            fD = f9111117;
            fD3 = f9111118;
            f2 = f2;
            fD2 = fD2;
        }
        str2 = str;
        f9 = f2;
        f10 = fD;
        f11 = fD2;
        f12 = fD3;
        if (i5 / Math.max(1, 4608) > 0.24f) {
            z7 = true;
        } else {
            z7 = false;
        }
        length = 1.0f / this.M.length;
        f13 = f3 * length;
        float f101111111 = f4 * length;
        float f101111112 = f5 * length;
        if (i6 > 0) {
            length = 1.0f / i6;
        }
        f14 = f6 * length;
        f15 = f7 * length;
        f16 = f8 * length;
        Arrays.fill(this.Q, 0.0f);
        while (i8 < 128) {
            i27 = i8 * 96;
            fAbs2 = 1.0f - ((Math.abs((i8 / 128.0f) - 0.5f) * 0.18f) * 2.0f);
            f65 = 0.0f;
            i28 = 0;
            while (i28 < i26) {
                int i511114 = i27 + i28;
                int i511115 = this.M[i511114];
                float f101111113 = ((i511115 >> 16) & 255) - f14;
                float f101111114 = ((i511115 >> 8) & 255) - f15;
                float f101111115 = (i511115 & 255) - f16;
                float fSqrt9 = ((float) Math.sqrt((f101111115 * f101111115) + ((f101111114 * f101111114) + (f101111113 * f101111113)))) / 255.0f;
                if (i28 > 0) {
                    fAbs3 = 0.0f;
                } else {
                    fAbs3 = 0.0f;
                }
                if (i8 > 0) {
                    fAbs4 = 0.0f;
                } else {
                    fAbs4 = 0.0f;
                }
                f65 += fAbs4;
                this.O[i511114] = ((fSqrt9 * 0.48f) + (Math.min(1.0f, (fAbs3 + fAbs4) / 140.0f) * 0.52f)) * (1.0f - ((Math.abs((i28 / 96.0f) - 0.5f) * 0.15f) * 2.0f)) * fAbs2;
                i28++;
                i27 = i27;
            }
            this.Q[i8] = f65 / 96.0f;
        }
        i9 = 1;
        Arrays.fill(this.P, 0.0f);
        i10 = 1;
        i11 = 128;
        while (i10 <= i11) {
            int i511116 = i10 - 1;
            i22 = i511116 * 96;
            i23 = i10 * 97;
            i24 = i511116 * 97;
            i25 = i9;
            f64 = 0.0f;
            while (i25 <= i21) {
                f64 += this.O[(i25 - 1) + i22];
                float[] fArr111110 = this.P;
                fArr111110[i23 + i25] = fArr111110[i24 + i25] + f64;
                i25 += i9;
            }
            i10 += i9;
            i11 = 128;
            i9 = 1;
        }
        fMax = Math.max(0.001f, this.P[12512]);
        i12 = 20;
        i13 = 42;
        while (i12 <= 107) {
            float[] fArr111111 = this.Q;
            int i511117 = i12 + 1;
            f63 = ((fArr111111[i12 - 1] + fArr111111[i511117]) * 0.5f) + fArr111111[i12];
            if (f63 > f77) {
                i13 = i12;
                f77 = f63;
            }
            i12 = i511117;
        }
        f17 = i13 / 128.0f;
        fArr = new float[]{-1.0E9f, -1.0E9f, -1.0E9f, -1.0E9f};
        fArr2 = new float[4];
        fArr3 = new float[4];
        fArr4 = new float[4];
        fArr5 = new float[4];
        fArr6 = new float[]{0.38f, 0.46f, 0.56f};
        fArr7 = new float[]{0.26f, 0.36f, 0.46f, 0.54f, 0.64f, 0.74f};
        fArr8 = new float[]{0.34f, 0.42f, 0.48f, 0.54f};
        float f101111116 = this.S;
        float f101111117 = this.U;
        f18 = (f101111116 + f101111117) * 0.5f;
        f19 = (this.T + this.V) * 0.5f;
        f20 = f101111117 - f101111116;
        f21 = 0.16f;
        f22 = 0.7f;
        f23 = -1.0E9f;
        f24 = 0.78f;
        f25 = 0.16f;
        i14 = 0;
        while (true) {
            f26 = f21;
            if (i14 >= 3) {
                break;
                break;
            }
            f36 = fArr6[i14];
            f37 = f36 * 0.5f;
            float f101111118 = f13;
            f38 = f23;
            float[] fArr111112 = fArr6;
            i16 = 0;
            while (i16 < i15) {
                f39 = fArr8[i16];
                f40 = f39 - f37;
                f41 = f39 + f37;
                if (f40 < 0.14f) {
                    f41 = f36 + 0.14f;
                    f40 = 0.14f;
                }
                if (f41 > 0.72f) {
                    f40 = 0.72f - f36;
                    f42 = 0.72f;
                } else {
                    f42 = f41;
                }
                if (f40 < 0.14f) {
                    f43 = 0.14f;
                } else {
                    f43 = f40;
                }
                int i511118 = i16;
                fArr9 = fArr5;
                i17 = 0;
                i18 = 6;
                while (i17 < i18) {
                    f44 = fArr7[i17];
                    f45 = f44 - f37;
                    f46 = f44 + f37;
                    if (f45 < 0.04f) {
                        f46 = f36 + 0.04f;
                        f45 = 0.04f;
                    }
                    if (f46 > 0.96f) {
                        f47 = 0.96f - f36;
                        f48 = 0.96f;
                    } else {
                        f47 = f45;
                        f48 = f46;
                    }
                    float f101111119 = f(f47, f43, f48, f42);
                    fArr10 = fArr4;
                    fArr11 = fArr3;
                    float fMax11110 = f101111119 / Math.max(1.0f, (f36 * 128.0f) * (f36 * 96.0f));
                    fArr12 = fArr2;
                    float fMax11111 = fMax11110 / Math.max(1.0E-4f, fMax / 12288.0f);
                    float f111111110 = f101111119 / fMax;
                    if (f17 >= f43 + 0.06f) {
                        fMax7 = 0.5f;
                    } else {
                        fMax7 = 0.5f;
                    }
                    if (z6) {
                        f49 = 0.0f;
                    } else {
                        f49 = 0.72f;
                    }
                    if (z6) {
                        f50 = 0.5f;
                    } else {
                        f50 = 0.75f;
                    }
                    if (z6) {
                        f55 = f11;
                        float f111111111 = f9;
                        float f111111112 = f12;
                        f52 = f10;
                        float f111111113 = f52 - f111111111;
                        float fMax11112 = (Math.max(0.0f, Math.min(f42, f52) - Math.max(f43, f111111111)) * Math.max(0.0f, Math.min(f48, f111111112) - Math.max(f47, f55))) / Math.max(1.0E-4f, (f111111112 - f55) * f111111113);
                        f60 = (f111111111 - f43) / f36;
                        float f111111114 = (f42 - f52) / f36;
                        if (!z5) {
                            if (f60 > 0.05f) {
                                f61 = 0.55f;
                            } else {
                                f61 = 0.55f;
                            }
                        } else if (f60 > 0.05f) {
                            f61 = 0.55f;
                        } else {
                            f61 = 0.55f;
                        }
                        f50 = f61;
                        float f111111115 = (((f55 + f111111112) * 0.5f) - f47) / f36;
                        if (z5) {
                            f62 = 0.32f;
                        } else {
                            f62 = 0.5f;
                        }
                        float f111111116 = (((f62 * f111111113) + f111111111) - f43) / f36;
                        f51 = fMax11112;
                        float fMin110 = Math.min(Math.abs(f111111115 - 0.333f), Math.abs(f111111115 - 0.667f));
                        f54 = f111111111;
                        float fMin111 = Math.min(Math.abs(f111111116 - 0.333f), Math.abs(f111111116 - 0.667f));
                        f53 = f111111112;
                        float fHypot9 = (float) Math.hypot(f111111115 - 0.5f, f111111116 - 0.5f);
                        fMax8 = Math.max(0.0f, 1.0f - ((fMin110 + fMin111) / 0.35f));
                        fMax9 = Math.max(0.0f, 1.0f - (fHypot9 / 0.25f));
                    } else {
                        f51 = f49;
                        f52 = f10;
                        f53 = f12;
                        f54 = f9;
                        f55 = f11;
                        fMax8 = 0.55f;
                        fMax9 = 0.45f;
                    }
                    float f111111117 = f36 - 0.08f;
                    float fMin112 = Math.min(2.5f, ((f101111119 - f(f47 + 0.04f, f43 + 0.04f, f48 - 0.04f, f42 - 0.04f)) / Math.max(1.0E-4f, fMax)) / Math.max(1.0E-4f, (f36 * f36) - Math.max(0.01f, f111111117 * f111111117)));
                    this.a[0] = Math.min(2.4f, fMax11111);
                    this.a[1] = Math.min(1.0f, f111111110);
                    float[] fArr111113 = this.a;
                    fArr111113[2] = fMin112;
                    fArr111113[3] = fMax7;
                    fArr111113[4] = f51;
                    fArr111113[5] = f50;
                    fArr111113[6] = fMax8;
                    fArr111113[7] = fMax9;
                    fArr111113[8] = f36;
                    fArr111113[9] = Math.min(1.0f, 2.2f * fMax11110);
                    float[] fArr111114 = this.a;
                    if (z5) {
                        f56 = 1.0f;
                    } else {
                        f56 = 0.0f;
                    }
                    fArr111114[10] = f56;
                    if (z7) {
                        f57 = 1.0f;
                    } else {
                        f57 = 0.0f;
                    }
                    fArr111114[11] = f57;
                    float fG7 = g(fArr111114);
                    if (z6) {
                        f58 = f51 * 0.85f;
                    } else {
                        f58 = 0.0f;
                    }
                    f59 = fG7 + f58;
                    if (this.R) {
                        fAbs = Math.abs(f36 - f20) + ((float) Math.hypot(f44 - f18, f39 - f19));
                        if (fAbs < 0.14f) {
                            f59 += (1.0f - (fAbs / 0.14f)) * 0.08f;
                        }
                    }
                    if (f59 > f38) {
                        f38 = f59;
                        f25 = f43;
                        f24 = f48;
                        f26 = f47;
                        f22 = f42;
                    }
                    i19 = 0;
                    while (i20 < 4) {
                        if (fArr[i20] < fArr[i19]) {
                            i19 = i20;
                        }
                    }
                    if (f59 > fArr[i19]) {
                        fArr[i19] = f59;
                        fArr12[i19] = f47;
                        fArr11[i19] = f43;
                        fArr10[i19] = f48;
                        fArr9[i19] = f42;
                    }
                    i17++;
                    i18 = 6;
                    f11 = f55;
                    f10 = f52;
                    f36 = f36;
                    fArr7 = fArr7;
                    fArr3 = fArr11;
                    fArr2 = fArr12;
                    fArr4 = fArr10;
                    f9 = f54;
                    f12 = f53;
                    fArr = fArr;
                    f17 = f17;
                    f20 = f20;
                    f39 = f39;
                    f19 = f19;
                }
                i16 = i511118 + 1;
                f36 = f36;
                fArr8 = fArr8;
                i14 = i14;
                fArr5 = fArr9;
                fArr3 = fArr3;
                f9 = f9;
                fArr = fArr;
                f19 = f19;
            }
            i14++;
            fArr6 = fArr111112;
            f21 = f26;
            f23 = f38;
            f13 = f101111118;
            fArr3 = fArr3;
            fArr = fArr;
            f19 = f19;
        }
        float f111111118 = f13;
        float[] fArr111115 = fArr;
        float[] fArr2114 = fArr2;
        float[] fArr2115 = fArr3;
        float[] fArr2116 = fArr4;
        float[] fArr2117 = fArr5;
        f27 = f10;
        f28 = f12;
        f29 = f9;
        f30 = f11;
        if (this.k != null) {
            z8 = false;
            f31 = f26;
        } else {
            z8 = false;
            f31 = f26;
        }
        if (z6) {
            float fMax11113 = Math.max(0.1f, f28 - f30);
            fMax5 = Math.max(0.1f, f27 - f29);
            if (z5) {
                f33 = 1.75f;
            } else {
                f33 = 1.55f;
            }
            float f111111119 = fMax11113 * f33;
            if (z5) {
                f34 = 1.55f;
            } else {
                f34 = 1.45f;
            }
            float fMax11114 = Math.max(0.4f, Math.min(0.92f, Math.max(f111111119, f34 * fMax5)));
            float f1211118 = (f30 + f28) * 0.5f;
            if (z5) {
                f35 = (fMax5 * 0.36f) + f29;
            } else {
                f35 = (f29 + f27) * 0.5f;
            }
            fMax6 = Math.max(0.04f, Math.min(0.96f - fMax11114, f1211118 - (fMax11114 * 0.5f)));
            fMax2 = Math.max(0.14f, Math.min(0.72f - fMax11114, f35 - ((z5 ? 0.38f : 0.5f) * fMax11114)));
            f32 = fMax6 + fMax11114;
            fMin = Math.min(0.72f, fMax11114 + fMax2);
            if (fMax6 <= f30 + 0.02f) {
                fMax2 = f25;
                f32 = f24;
                fMin = f22;
            } else {
                fMax2 = f25;
                f32 = f24;
                fMin = f22;
            }
        } else {
            fMax2 = f25;
            f32 = f24;
            fMin = f22;
        }
        if (this.R) {
            this.S = f31;
            this.T = fMax2;
            this.U = f32;
            this.V = fMin;
            z9 = true;
            this.R = true;
        } else {
            z9 = true;
            if (Math.max(Math.max(Math.abs(f31 - this.S), Math.abs(fMax2 - this.T)), Math.max(Math.abs(f32 - this.U), Math.abs(fMin - this.V))) > 0.025f) {
                float f1211119 = this.S;
                this.S = z1.a(f31, f1211119, 0.22f, f1211119);
                float f12111110 = this.T;
                this.T = z1.a(fMax2, f12111110, 0.22f, f12111110);
                float f12111111 = this.U;
                this.U = z1.a(f32, f12111111, 0.22f, f12111111);
                float f12111112 = this.V;
                this.V = z1.a(fMin, f12111112, 0.22f, f12111112);
            }
        }
        fMax3 = Math.max(0.25f, this.U - this.S);
        fMax4 = Math.max(1.0f, Math.min(3.5f, 1.0f / fMax3));
        if (this.R) {
            float f12111113 = this.W;
            fMax4 = z1.a(fMax4, f12111113, 0.25f, f12111113);
        }
        this.W = fMax4;
        float f12111114 = (this.S + this.U) * 0.5f;
        float f12111115 = (this.T + this.V) * 0.5f;
        if (fMax3 >= 0.85f) {
            z10 = z8;
        } else {
            z10 = z8;
        }
        if (z10) {
            strC = r7.c("ai_compose_aligned");
            str3 = str2;
        } else {
            if (str2 != null) {
                str3 = str2;
                str4 = String.format(Locale.US, "%s · %.1f×", str3, Float.valueOf(this.W));
            } else {
                str3 = str2;
                str4 = String.format(Locale.US, "%.1f×", Float.valueOf(this.W));
            }
            strC = str4;
        }
        String strC8 = c(z10, z6, z5, z7, i41115, str3, this.W, (f101111112 * 0.114f) + (0.587f * f101111111) + (0.299f * f111111118));
        this.s0 = strC;
        this.t0 = strC8;
        return new a2(this.S, this.T, this.U, this.V, this.W, z10, strC, strC8);
    }

    public final void b(int i) {
        this.D = new float[i];
        this.E = new float[i];
        this.F = new float[i];
        this.G = new float[i];
        int[] iArr = {8, 16, 32, 64, 128};
        float[] fArr = {1.0f, 1.259921f, 1.587401f};
        float[] fArr2 = {1.0f, 1.4142135f, 0.7071068f};
        int i2 = 0;
        for (int i3 = 0; i3 < 5; i3++) {
            int i4 = iArr[i3];
            int i5 = ((this.p + i4) - 1) / i4;
            int i6 = ((this.o + i4) - 1) / i4;
            float f = i4;
            float f2 = 4.0f * f;
            for (int i7 = 0; i7 < i5; i7++) {
                float f3 = 0.5f;
                float f4 = ((i7 + 0.5f) * f) / this.p;
                int i8 = 0;
                while (i8 < i6) {
                    float f5 = ((i8 + f3) * f) / this.o;
                    int[] iArr2 = iArr;
                    int i9 = 3;
                    int i10 = 0;
                    while (i10 < i9) {
                        float f6 = fArr[i10];
                        float[] fArr3 = fArr;
                        int i11 = 0;
                        while (i11 < i9) {
                            float f7 = fArr2[i11];
                            if (i2 >= i) {
                                return;
                            }
                            float f8 = f2 * f6;
                            float f9 = (f8 / f7) / this.p;
                            float f10 = (f8 * f7) / this.o;
                            this.D[i2] = f4;
                            this.E[i2] = f5;
                            this.F[i2] = f9;
                            this.G[i2] = f10;
                            i2++;
                            i11++;
                            i9 = 3;
                        }
                        i10++;
                        fArr = fArr3;
                        i9 = 3;
                    }
                    i8++;
                    iArr = iArr2;
                    f3 = 0.5f;
                }
            }
        }
    }

    public final float f(float f, float f2, float f3, float f4) {
        int iF = z1.f(f, 96.0f, 96, 0);
        int iF2 = z1.f(f2, 128.0f, 128, 0);
        int iF3 = z1.f(f3, 96.0f, 96, iF);
        int iMax = Math.max(iF2, Math.min(128, Math.round(f4 * 128.0f))) * 97;
        float[] fArr = this.P;
        int i = iF2 * 97;
        return ((fArr[iMax + iF3] - fArr[iF3 + i]) - fArr[iMax + iF]) + fArr[i + iF];
    }

    public final void h() {
        if (!this.i0) {
            float fMax = Math.max(0.5f, this.j0);
            this.k0 = fMax;
            this.l0 = fMax;
            this.m0 = Math.max(0.25f, this.U - this.S);
            this.n0 = Math.max(0.25f, this.V - this.T);
        }
        this.i0 = true;
        this.o0 = 0.0f;
        this.p0 = 0.0f;
    }

    public final synchronized void i() {
        if (this.g) {
            return;
        }
        this.g = true;
        this.R = false;
        this.X = false;
        this.f0 = 0;
        this.i0 = false;
        this.q0 = false;
        HandlerThread handlerThread = new HandlerThread("AiCompose", 10);
        this.e = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(this.e.getLooper());
        this.f = handler;
        handler.post(new x1(0, this));
    }

    public final synchronized void j() {
        try {
            this.g = false;
            this.u0 = null;
            this.R = false;
            this.X = false;
            this.f0 = 0;
            this.i0 = false;
            this.q0 = false;
            Handler handler = this.f;
            HandlerThread handlerThread = this.e;
            this.f = null;
            this.e = null;
            if (handler != null) {
                handler.post(new w1(0, this, handlerThread));
            } else if (handlerThread != null) {
                handlerThread.quitSafely();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void k(Bitmap bitmap) {
        Bitmap bitmapCreateScaledBitmap;
        if (!this.g || this.h || this.f == null || bitmap.isRecycled()) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis - this.i < (this.c ? 520L : 320L)) {
            return;
        }
        this.h = true;
        this.i = jUptimeMillis;
        Bitmap bitmapCreateScaledBitmap2 = (bitmap.getWidth() == 96 && bitmap.getHeight() == 128) ? bitmap : Bitmap.createScaledBitmap(bitmap, 96, 128, true);
        if (this.i0 || this.j == null || this.c) {
            bitmapCreateScaledBitmap = (this.i0 || this.j == null) ? null : Bitmap.createScaledBitmap(bitmap, this.o, this.p, false);
        } else {
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, this.o, this.p, true);
        }
        if (bitmap != bitmapCreateScaledBitmap2 && bitmap != bitmapCreateScaledBitmap && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        this.f.post(new y1(this, bitmapCreateScaledBitmap2, bitmapCreateScaledBitmap, 0));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00e5  */
    public final a2 l(Bitmap bitmap) {
        boolean z;
        boolean z2;
        RectF rectF;
        bitmap.getPixels(this.M, 0, 96, 0, 0, 96, 128);
        int i = 0;
        while (true) {
            int[] iArr = this.M;
            if (i >= iArr.length) {
                break;
            }
            int i2 = iArr[i];
            this.N[i] = ((i2 & 255) * 0.114f) + (((i2 >> 8) & 255) * 0.587f) + (((i2 >> 16) & 255) * 0.299f);
            i++;
        }
        float fMax = Math.max(0.5f, Math.min(4.0f, this.j0 / Math.max(0.5f, this.k0)));
        float fMax2 = Math.max(0.25f, Math.min(0.96f, this.m0 * fMax));
        float fMax3 = Math.max(0.25f, Math.min(0.84f, this.n0 * fMax));
        float fA = ((this.S + this.U) * 0.5f) + this.o0;
        float fA2 = ((this.T + this.V) * 0.5f) + this.p0;
        this.o0 = 0.0f;
        this.p0 = 0.0f;
        if (!this.q0 || Math.abs(this.j0 - this.l0) >= 0.12f) {
            if (fA <= 0.1f || fA >= 0.9f || fA2 <= 0.1f || fA2 >= 0.9f) {
                z = true;
            } else {
                int iF = z1.f(fA, 96.0f, 88, 8);
                int iF2 = z1.f(fA2, 128.0f, 120, 8);
                int i3 = -8;
                int i4 = 0;
                for (int i5 = 8; i3 < i5; i5 = 8) {
                    int i6 = (iF - 8) + ((iF2 + i3) * 96);
                    int i7 = 0;
                    while (i7 < 16) {
                        this.r0[i4] = this.N[i6 + i7];
                        i7++;
                        i4++;
                    }
                    i3++;
                }
                z = true;
                this.q0 = true;
            }
            this.l0 = this.j0;
            float f = fA - (fMax2 * 0.5f);
            float f2 = fA2 - (0.5f * fMax3);
            this.S = f;
            this.T = f2;
            this.U = f + fMax2;
            this.V = f2 + fMax3;
            return new a2(this.S, this.T, this.U, this.V, Math.max(1.0f, 1.0f / fMax2), fMax2 >= 0.86f ? z : false, fMax2 >= 0.86f ? r7.c("ai_compose_aligned") : this.s0, this.t0);
        }
        RectF[] rectFArr = this.u0;
        if (!this.X || !this.d0 || rectFArr == null || rectFArr.length <= 0 || (rectF = rectFArr[0]) == null) {
            z2 = false;
        } else {
            float f3 = (rectF.left + rectF.right) * 0.5f;
            float f4 = rectF.top;
            float f5 = f3 - fA;
            float fA3 = z1.a(rectF.bottom, f4, 0.36f, f4) - fA2;
            if (Math.hypot(f5, fA3) < 0.2800000011920929d) {
                fA += f5 * 0.42f;
                fA2 += fA3 * 0.42f;
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (!z2 && this.q0 && fA > 0.09f && fA < 0.91f && fA2 > 0.09f && fA2 < 0.91f) {
            int iF3 = z1.f(fA, 96.0f, 88, 8);
            int iF4 = z1.f(fA2, 128.0f, 120, 8);
            int iMax = Math.max(8, iF3 - 24);
            int iMin = Math.min(88, iF3 + 24);
            int iMin2 = Math.min(120, iF4 + 24);
            float f6 = 0.0f;
            for (int i8 = 0; i8 < 256; i8++) {
                f6 += this.r0[i8];
            }
            float f7 = f6 * 0.00390625f;
            float f8 = 1.0E9f;
            for (int iMax2 = Math.max(8, iF4 - 24); iMax2 <= iMin2; iMax2 += 2) {
                int i9 = iMax;
                while (i9 <= iMin) {
                    int i10 = -8;
                    float f9 = 0.0f;
                    for (int i11 = 8; i10 < i11; i11 = 8) {
                        int i12 = (i9 - 8) + ((iMax2 + i10) * 96);
                        int i13 = iMin2;
                        for (int i14 = 0; i14 < 16; i14++) {
                            f9 += this.N[i12 + i14];
                        }
                        i10++;
                        iMin2 = i13;
                    }
                    int i15 = iMin2;
                    float f10 = f9 * 0.00390625f;
                    int i16 = -8;
                    float fAbs = 0.0f;
                    int i17 = 0;
                    for (int i18 = 8; i16 < i18; i18 = 8) {
                        int i19 = (i9 - 8) + ((iMax2 + i16) * 96);
                        int i20 = iF3;
                        int i21 = 0;
                        for (int i22 = 16; i21 < i22; i22 = 16) {
                            fAbs += Math.abs((this.N[i19 + i21] - f10) - (this.r0[i17] - f7));
                            i21++;
                            iF4 = iF4;
                            i17++;
                        }
                        i16++;
                        iF3 = i20;
                    }
                    int i23 = iF3;
                    int i24 = iF4;
                    if (fAbs < f8) {
                        iF3 = i9;
                        iF4 = iMax2;
                        f8 = fAbs;
                    } else {
                        iF3 = i23;
                        iF4 = i24;
                    }
                    i9 += 2;
                    iMin2 = i15;
                }
            }
            int i25 = 8;
            int iMax3 = Math.max(8, iF3 - 1);
            int iMin3 = Math.min(88, iF3 + 1);
            int iMax4 = Math.max(8, iF4 - 1);
            int iMin4 = Math.min(120, iF4 + 1);
            while (iMax4 <= iMin4) {
                int i26 = iMax3;
                while (i26 <= iMin3) {
                    int i27 = -8;
                    float f11 = 0.0f;
                    while (i27 < i25) {
                        int i28 = (i26 - 8) + ((iMax4 + i27) * 96);
                        int i29 = iMax3;
                        for (int i30 = 0; i30 < 16; i30++) {
                            f11 += this.N[i28 + i30];
                        }
                        i27++;
                        iMax3 = i29;
                        i25 = 8;
                    }
                    int i31 = iMax3;
                    float f12 = f11 * 0.00390625f;
                    int i32 = -8;
                    float fAbs2 = 0.0f;
                    int i33 = 0;
                    for (int i34 = 8; i32 < i34; i34 = 8) {
                        int i35 = (i26 - 8) + ((iMax4 + i32) * 96);
                        int i36 = 0;
                        while (i36 < 16) {
                            fAbs2 = Math.abs((this.N[i35 + i36] - f12) - (this.r0[i33] - f7)) + fAbs2;
                            i36++;
                            iF3 = iF3;
                            i33++;
                        }
                        i32++;
                    }
                    int i37 = iF3;
                    if (fAbs2 < f8) {
                        iF4 = iMax4;
                        iF3 = i26;
                        f8 = fAbs2;
                    } else {
                        iF3 = i37;
                    }
                    i26++;
                    iMax3 = i31;
                    i25 = 8;
                }
                iMax4++;
                i25 = 8;
            }
            if (f8 / 256.0f < 32.0f) {
                fA = z1.a(iF3 / 96.0f, fA, 0.58f, fA);
                fA2 = z1.a(iF4 / 128.0f, fA2, 0.58f, fA2);
                int iF5 = z1.f(fA, 96.0f, 88, 8);
                int iF6 = z1.f(fA2, 128.0f, 120, 8);
                int i38 = -8;
                int i39 = 0;
                for (int i40 = 8; i38 < i40; i40 = 8) {
                    int i41 = (iF5 - 8) + ((iF6 + i38) * 96);
                    int i42 = 0;
                    for (int i43 = 16; i42 < i43; i43 = 16) {
                        float[] fArr = this.r0;
                        fArr[i39] = (this.N[i41 + i42] * 0.14f) + (fArr[i39] * 0.86f);
                        i39++;
                        i42++;
                    }
                    i38++;
                }
            }
        }
        float fMax4 = Math.max(-1.8f, Math.min(2.8f - fMax2, fA - (fMax2 * 0.5f)));
        float fMax5 = Math.max(-1.8f, Math.min(2.8f - fMax3, fA2 - (0.5f * fMax3)));
        this.S = fMax4;
        this.T = fMax5;
        this.U = fMax4 + fMax2;
        this.V = fMax5 + fMax3;
        float fMax6 = Math.max(1.0f, 1.0f / fMax2);
        boolean z3 = fMax2 >= 0.86f;
        return new a2(this.S, this.T, this.U, this.V, fMax6, z3, z3 ? r7.c("ai_compose_aligned") : this.s0, this.t0);
    }
}
