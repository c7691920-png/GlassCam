package defpackage;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public abstract class xg {
    public static final d81 a = new d81(t1.r);

    static {
        vi1.H(t1.s);
    }

    public static final long a(wg wgVar, ColorSchemeKeyTokens colorSchemeKeyTokens) {
        switch (colorSchemeKeyTokens.ordinal()) {
            case 0:
                return wgVar.n;
            case 1:
                return wgVar.w;
            case 2:
                return wgVar.y;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                return wgVar.v;
            case 4:
                return wgVar.e;
            case 5:
                return wgVar.u;
            case 6:
                return wgVar.o;
            case 7:
                return wgVar.x;
            case 8:
                return wgVar.z;
            case 9:
                return wgVar.b;
            case 10:
                return wgVar.d;
            case 11:
            case 12:
            case 15:
            case 16:
            case 21:
            case 22:
            case 27:
            case 28:
            case 32:
            case 33:
            default:
                return sg.g;
            case 13:
                return wgVar.g;
            case 14:
                return wgVar.i;
            case 17:
                return wgVar.q;
            case 18:
                return wgVar.s;
            case 19:
                return wgVar.k;
            case 20:
                return wgVar.m;
            case 23:
                return wgVar.A;
            case 24:
                return wgVar.B;
            case 25:
                return wgVar.a;
            case 26:
                return wgVar.c;
            case 29:
                return wgVar.C;
            case 30:
                return wgVar.f;
            case 31:
                return wgVar.h;
            case 34:
                return wgVar.p;
            case 35:
                return wgVar.D;
            case 36:
                return wgVar.F;
            case 37:
                return wgVar.G;
            case 38:
                return wgVar.H;
            case 39:
                return wgVar.I;
            case 40:
                return wgVar.J;
            case 41:
                return wgVar.E;
            case 42:
                return wgVar.t;
            case 43:
                return wgVar.r;
            case 44:
                return wgVar.j;
            case 45:
                return wgVar.l;
        }
    }

    public static final long b(ColorSchemeKeyTokens colorSchemeKeyTokens, sj sjVar) {
        return a((wg) sjVar.k(a), colorSchemeKeyTokens);
    }

    public static wg c(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, int i) {
        long j10 = (i & 1) != 0 ? ug.t : j;
        return new wg(j10, (i & 2) != 0 ? ug.j : j2, ug.u, ug.k, ug.e, (i & 32) != 0 ? ug.w : j3, (i & 64) != 0 ? ug.l : j4, ug.x, ug.m, ug.H, ug.p, ug.I, ug.q, (i & 8192) != 0 ? ug.a : j5, (i & 16384) != 0 ? ug.g : j6, (32768 & i) != 0 ? ug.y : j7, (65536 & i) != 0 ? ug.n : j8, ug.G, ug.o, j10, ug.f, ug.d, (i & 4194304) != 0 ? ug.b : j9, ug.h, ug.c, ug.i, ug.r, ug.s, ug.v, ug.z, ug.F, ug.A, ug.B, ug.C, ug.D, ug.E);
    }
}
