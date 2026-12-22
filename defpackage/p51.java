package defpackage;

import android.content.Context;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public abstract class p51 {
    public static final d81 a = new d81(new lb(3));
    public static final d81 b = new d81(new lb(4));
    public static final wg c;
    public static final wg d;

    static {
        long j = m51.e;
        long j2 = m51.a;
        long j3 = m51.g;
        long j4 = sg.c;
        long j5 = m51.f;
        long j6 = m51.i;
        long j7 = m51.b;
        long j8 = m51.c;
        long j9 = m51.j;
        d81 d81Var = xg.a;
        c = new wg(j, j2, tg.m, tg.g, tg.c, j3, j4, tg.o, tg.h, tg.w, tg.i, tg.x, tg.j, j2, j6, j7, j6, j8, j9, j, tg.d, tg.b, j5, tg.e, tg.a, tg.f, tg.k, tg.l, tg.n, tg.p, tg.v, tg.q, tg.r, tg.s, tg.t, tg.u);
        long j10 = m51.k;
        d = xg.c(j3, j4, j, j2, j4, j10, m51.d, j10, j5, -4317284);
    }

    public static final void a(ld0 ld0Var, Float f, ri riVar, sj sjVar, int i) {
        int i2;
        Object objM;
        sjVar.V(2075668135);
        if ((i & 6) == 0) {
            i2 = (sjVar.f(ld0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= sjVar.f(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= sjVar.h(riVar) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && sjVar.B()) {
            sjVar.P();
        } else {
            sjVar.R();
            if ((i & 1) != 0 && !sjVar.z()) {
                sjVar.P();
            }
            sjVar.q();
            Context context = (Context) sjVar.k(i4.b);
            rn rnVar = (rn) sjVar.k(dk.f);
            float fFloatValue = f != null ? f.floatValue() : ld0Var.e;
            p71 p71Var = nd0.a;
            float fM = vn0.m(fFloatValue, 0.78f, 1.15f);
            sjVar.U(1191772199);
            boolean zF = sjVar.f(rnVar) | sjVar.c(fM);
            Object objK = sjVar.K();
            Object obj = nj.a;
            if (zF || objK == obj) {
                objK = new sn(rnVar.getDensity() * fM, rnVar.p());
                sjVar.d0(objK);
            }
            rn rnVar2 = (rn) objK;
            sjVar.p(false);
            sjVar.U(1191778534);
            boolean zF2 = sjVar.f(context);
            Object objK2 = sjVar.K();
            if (zF2 || objK2 == obj) {
                Object obj2 = gw.a;
                if (context != null && !ad0.f) {
                    try {
                        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), "Inter-Medium.ttf");
                        g60.s(typefaceCreateFromAsset);
                        objM = new ud0(new d1(2, typefaceCreateFromAsset));
                    } catch (Throwable th) {
                        objM = k2.m(th);
                    }
                    if (!(objM instanceof ex0)) {
                        obj2 = objM;
                    }
                    obj2 = (gw) obj2;
                }
                objK2 = obj2;
                sjVar.d0(objK2);
            }
            gw gwVar = (gw) objK2;
            sjVar.p(false);
            sjVar.U(1191780849);
            boolean zF3 = sjVar.f(gwVar);
            Object objK3 = sjVar.K();
            if (zF3 || objK3 == obj) {
                g60.v(gwVar, "fontFamily");
                vb1 vb1Var = new vb1(en0.o(20), vw.i, gwVar, en0.n(-0.3d), 16777049);
                vw vwVar = vw.h;
                vb1 vb1Var2 = new vb1(en0.o(16), vwVar, gwVar, en0.n(-0.2d), 16777049);
                vw vwVar2 = vw.f;
                objK3 = new zd1(vb1Var, vb1Var2, new vb1(en0.o(14), vwVar2, gwVar, 0L, 16777177), new vb1(en0.o(12), vwVar2, gwVar, 0L, 16777177), new vb1(en0.o(13), vwVar, gwVar, en0.n(0.2d), 16777049), new vb1(en0.o(11), vw.g, gwVar, en0.n(0.35d), 16777049), new vb1(en0.o(10), vwVar, gwVar, en0.n(0.45d), 16777049), 831);
                sjVar.d0(objK3);
            }
            zd1 zd1Var = (zd1) objK3;
            sjVar.p(false);
            int i3 = ld0Var.g;
            float f2 = ld0Var.f;
            sjVar.U(1191783959);
            boolean zD = sjVar.d(i3) | sjVar.c(f2);
            Object objK4 = sjVar.K();
            if (zD || objK4 == obj) {
                float fN = vn0.n(ld0Var.g, 0, 100) / 100.0f;
                float fM2 = 1.0f / vn0.m(ld0Var.f, 0.4f, 2.5f);
                objK4 = new l51(vi1.O(vn0.m(0.96f - (0.48f * fN), 0.35f, 0.98f), 420.0f * fM2, null, 4), vi1.O(vn0.m(0.92f - (0.56f * fN), 0.3f, 0.95f), 350.0f * fM2, null, 4), vi1.O(vn0.m(0.96f - (fN * 0.38f), 0.45f, 0.98f), fM2 * 560.0f, null, 4), ld0Var.f);
                sjVar.d0(objK4);
            }
            sjVar.p(false);
            vi1.c(new dv0[]{dk.f.a(rnVar2), a.a((l51) objK4), b.a(ld0Var)}, wi0.W(-2100415641, new g31(ld0Var, zd1Var, riVar, 2), sjVar), sjVar, 56);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new e31(ld0Var, f, riVar, i, 1);
        }
    }
}
