package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nb {
    public final ex a;
    public final ex b;
    public final ex c;
    public final ex d;
    public final cx e;
    public final cx f;
    public final cx g;
    public final cx h;
    public final cx i;
    public final cx j;
    public final cx k;
    public final cx l;
    public final cx m;
    public final cx n;
    public final hx o;
    public final cx p;

    public nb(ex exVar, ex exVar2, cx cxVar, cx cxVar2, cx cxVar3, cx cxVar4, hx hxVar, cx cxVar5, int i) {
        ex kbVar = (i & 1) != 0 ? new kb(0) : exVar;
        ex kbVar2 = (i & 2) != 0 ? new kb(1) : exVar2;
        kb kbVar3 = new kb(1);
        kb kbVar4 = new kb(2);
        lb lbVar = new lb(0);
        cx lbVar2 = (i & 32) != 0 ? new lb(0) : cxVar;
        lb lbVar3 = new lb(0);
        lb lbVar4 = new lb(0);
        lb lbVar5 = new lb(0);
        lb lbVar6 = new lb(0);
        lb lbVar7 = new lb(0);
        cx lbVar8 = (i & 2048) != 0 ? new lb(0) : cxVar2;
        cx lbVar9 = (i & 4096) != 0 ? new lb(0) : cxVar3;
        cx lbVar10 = (i & 8192) != 0 ? new lb(0) : cxVar4;
        hx mbVar = (i & 16384) != 0 ? new mb(0) : hxVar;
        cx lbVar11 = (i & 32768) != 0 ? new lb(0) : cxVar5;
        g60.v(kbVar, "onModeSelected");
        g60.v(kbVar2, "onZoomSelected");
        g60.v(lbVar2, "onToggleStabilization");
        g60.v(lbVar8, "onOpenGallery");
        g60.v(lbVar9, "onOpenSettings");
        g60.v(lbVar10, "onOpenExperimentalLab");
        g60.v(mbVar, "onSurfaceReady");
        g60.v(lbVar11, "onSurfaceDestroyed");
        this.a = kbVar;
        this.b = kbVar2;
        this.c = kbVar3;
        this.d = kbVar4;
        this.e = lbVar;
        this.f = lbVar2;
        this.g = lbVar3;
        this.h = lbVar4;
        this.i = lbVar5;
        this.j = lbVar6;
        this.k = lbVar7;
        this.l = lbVar8;
        this.m = lbVar9;
        this.n = lbVar10;
        this.o = mbVar;
        this.p = lbVar11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nb)) {
            return false;
        }
        nb nbVar = (nb) obj;
        return g60.p(this.a, nbVar.a) && g60.p(this.b, nbVar.b) && g60.p(this.c, nbVar.c) && g60.p(this.d, nbVar.d) && g60.p(this.e, nbVar.e) && g60.p(this.f, nbVar.f) && g60.p(this.g, nbVar.g) && g60.p(this.h, nbVar.h) && g60.p(this.i, nbVar.i) && g60.p(this.j, nbVar.j) && g60.p(this.k, nbVar.k) && g60.p(this.l, nbVar.l) && g60.p(this.m, nbVar.m) && g60.p(this.n, nbVar.n) && g60.p(this.o, nbVar.o) && g60.p(this.p, nbVar.p);
    }

    public final int hashCode() {
        return this.p.hashCode() + ((this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CameraChromeCallbacks(onModeSelected=" + this.a + ", onZoomSelected=" + this.b + ", onApertureChanged=" + this.c + ", onAiEngineSelected=" + this.d + ", onToggleDepthHeatmap=" + this.e + ", onToggleStabilization=" + this.f + ", onToggleLut=" + this.g + ", onToggleLog=" + this.h + ", onToggleFullRes=" + this.i + ", onShutterClick=" + this.j + ", onFlipCamera=" + this.k + ", onOpenGallery=" + this.l + ", onOpenSettings=" + this.m + ", onOpenExperimentalLab=" + this.n + ", onSurfaceReady=" + this.o + ", onSurfaceDestroyed=" + this.p + ")";
    }
}
