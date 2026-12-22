package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class o31 {
    public final bd a;
    public final ld0 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final wm0 o;

    public o31(bd bdVar, ld0 ld0Var, String str, wm0 wm0Var) {
        g60.v(bdVar, "cameraState");
        g60.v(ld0Var, "glassState");
        g60.v(str, "selectedLanguageCode");
        this.a = bdVar;
        this.b = ld0Var;
        this.c = true;
        this.d = true;
        this.e = true;
        this.f = false;
        this.g = false;
        this.h = str;
        this.i = "Auto (ID 0)";
        this.j = "Auto (ID 2)";
        this.k = "Auto";
        this.l = "Auto";
        this.m = "Auto";
        this.n = "Auto (ID 1)";
        this.o = wm0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o31)) {
            return false;
        }
        o31 o31Var = (o31) obj;
        return g60.p(this.a, o31Var.a) && g60.p(this.b, o31Var.b) && this.c == o31Var.c && this.d == o31Var.d && this.e == o31Var.e && this.f == o31Var.f && this.g == o31Var.g && g60.p(this.h, o31Var.h) && g60.p(this.i, o31Var.i) && g60.p(this.j, o31Var.j) && g60.p(this.k, o31Var.k) && g60.p(this.l, o31Var.l) && g60.p(this.m, o31Var.m) && g60.p(this.n, o31Var.n) && g60.p(this.o, o31Var.o);
    }

    public final int hashCode() {
        int iHashCode = (this.n.hashCode() + ((this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + r71.b(r71.b(r71.b(r71.b(r71.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        wm0 wm0Var = this.o;
        return iHashCode + (wm0Var == null ? 0 : wm0Var.hashCode());
    }

    public final String toString() {
        return "SettingsScreenState(cameraState=" + this.a + ", glassState=" + this.b + ", preserveCameraMode=" + this.c + ", preserveCreativeControls=" + this.d + ", preserveDepthControl=" + this.e + ", preserveExposureAdj=" + this.f + ", openGateEnabled=" + this.g + ", selectedLanguageCode=" + this.h + ", mainCamId=" + this.i + ", ultrawideCamId=" + this.j + ", teleCamId=" + this.k + ", periscopeCamId=" + this.l + ", macroCamId=" + this.m + ", frontCamId=" + this.n + ", engineCaps=" + this.o + ")";
    }
}
