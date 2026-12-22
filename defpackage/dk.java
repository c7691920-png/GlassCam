package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class dk {
    public static final d81 a = new d81(t1.t);
    public static final d81 b = new d81(t1.u);
    public static final d81 c = new d81(t1.v);
    public static final d81 d = new d81(t1.w);
    public static final d81 e = new d81(t1.B);
    public static final d81 f = new d81(t1.x);
    public static final d81 g = new d81(t1.y);
    public static final d81 h = new d81(t1.A);
    public static final d81 i = new d81(t1.z);
    public static final d81 j = new d81(t1.C);
    public static final d81 k = new d81(t1.D);
    public static final d81 l = new d81(t1.E);
    public static final d81 m = new d81(t1.I);
    public static final d81 n = new d81(t1.H);
    public static final d81 o = new d81(ck.f);
    public static final d81 p = new d81(ck.g);
    public static final d81 q = new d81(ck.h);
    public static final d81 r = new d81(ck.i);
    public static final d81 s = new d81(t1.F);
    public static final gk t = new gk(d2.M, t1.G);

    public static final void a(vq0 vq0Var, v5 v5Var, ri riVar, sj sjVar, int i2) {
        int i3;
        sjVar.V(874662829);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? sjVar.f(vq0Var) : sjVar.h(vq0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? sjVar.f(v5Var) : sjVar.h(v5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= sjVar.h(riVar) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && sjVar.B()) {
            sjVar.P();
        } else {
            dv0 dv0VarA = a.a(vq0Var.getAccessibilityManager());
            dv0 dv0VarA2 = b.a(vq0Var.getAutofill());
            dv0 dv0VarA3 = c.a(vq0Var.getAutofillTree());
            dv0 dv0VarA4 = d.a(vq0Var.getClipboardManager());
            dv0 dv0VarA5 = f.a(vq0Var.getDensity());
            dv0 dv0VarA6 = g.a(vq0Var.getFocusOwner());
            dv0 dv0VarA7 = h.a(vq0Var.getFontLoader());
            dv0VarA7.f = false;
            dv0 dv0VarA8 = i.a(vq0Var.getFontFamilyResolver());
            dv0VarA8.f = false;
            vi1.c(new dv0[]{dv0VarA, dv0VarA2, dv0VarA3, dv0VarA4, dv0VarA5, dv0VarA6, dv0VarA7, dv0VarA8, j.a(vq0Var.getHapticFeedBack()), k.a(vq0Var.getInputModeManager()), l.a(vq0Var.getLayoutDirection()), m.a(vq0Var.getTextInputService()), n.a(vq0Var.getSoftwareKeyboardController()), o.a(vq0Var.getTextToolbar()), p.a(v5Var), q.a(vq0Var.getViewConfiguration()), r.a(vq0Var.getWindowInfo()), s.a(vq0Var.getPointerIconService()), e.a(vq0Var.getGraphicsContext())}, riVar, sjVar, ((i3 >> 3) & 112) | 8);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new qi(vq0Var, v5Var, riVar, i2);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
