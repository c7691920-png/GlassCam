package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class z21 {
    public final cx a;
    public final ex b;
    public final ex c;
    public final hx d;
    public final gx e;
    public final gx f;
    public final ex g;
    public final cx h;
    public final cx i;

    public z21(cx cxVar, ex exVar, ex exVar2, hx hxVar, gx gxVar, ex exVar3, cx cxVar2, int i) {
        cxVar = (i & 1) != 0 ? new lb(0) : cxVar;
        exVar = (i & 2) != 0 ? new kb(1) : exVar;
        exVar2 = (i & 4) != 0 ? new kb(7) : exVar2;
        hxVar = (i & 8) != 0 ? new mb(1) : hxVar;
        gxVar = (i & 16) != 0 ? new dd(7) : gxVar;
        dd ddVar = new dd(8);
        exVar3 = (i & 64) != 0 ? new kb(8) : exVar3;
        cxVar2 = (i & 128) != 0 ? new lb(0) : cxVar2;
        lb lbVar = new lb(0);
        g60.v(cxVar, "onBack");
        g60.v(exVar, "onUiScaleSelected");
        g60.v(exVar2, "onGlassModeSelected");
        g60.v(hxVar, "onHapticsChanged");
        g60.v(gxVar, "onStabilizationChanged");
        g60.v(exVar3, "onLanguageSelected");
        g60.v(cxVar2, "onOpenExperimentalLab");
        this.a = cxVar;
        this.b = exVar;
        this.c = exVar2;
        this.d = hxVar;
        this.e = gxVar;
        this.f = ddVar;
        this.g = exVar3;
        this.h = cxVar2;
        this.i = lbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z21)) {
            return false;
        }
        z21 z21Var = (z21) obj;
        return g60.p(this.a, z21Var.a) && g60.p(this.b, z21Var.b) && g60.p(this.c, z21Var.c) && g60.p(this.d, z21Var.d) && g60.p(this.e, z21Var.e) && g60.p(this.f, z21Var.f) && g60.p(this.g, z21Var.g) && g60.p(this.h, z21Var.h) && g60.p(this.i, z21Var.i);
    }

    public final int hashCode() {
        return this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SettingsCallbacks(onBack=" + this.a + ", onUiScaleSelected=" + this.b + ", onGlassModeSelected=" + this.c + ", onHapticsChanged=" + this.d + ", onStabilizationChanged=" + this.e + ", onTogglePreference=" + this.f + ", onLanguageSelected=" + this.g + ", onOpenExperimentalLab=" + this.h + ", onImportGcamXml=" + this.i + ")";
    }
}
