package androidx.compose.ui.graphics;

import defpackage.f41;
import defpackage.g60;
import defpackage.h2;
import defpackage.jw0;
import defpackage.ok0;
import defpackage.r71;
import defpackage.rc1;
import defpackage.sg;
import defpackage.t31;
import defpackage.uk0;
import defpackage.un0;
import defpackage.yi0;
import defpackage.z1;

/* JADX INFO: loaded from: classes.dex */
final class GraphicsLayerElement extends uk0 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final long k;
    public final t31 l;
    public final boolean m;
    public final jw0 n;
    public final long o;
    public final long p;
    public final int q;

    public GraphicsLayerElement(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, t31 t31Var, boolean z, jw0 jw0Var, long j2, long j3, int i) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
        this.h = f8;
        this.i = f9;
        this.j = f10;
        this.k = j;
        this.l = t31Var;
        this.m = z;
        this.n = jw0Var;
        this.o = j2;
        this.p = j3;
        this.q = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GraphicsLayerElement)) {
            return false;
        }
        GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) obj;
        if (Float.compare(this.a, graphicsLayerElement.a) != 0 || Float.compare(this.b, graphicsLayerElement.b) != 0 || Float.compare(this.c, graphicsLayerElement.c) != 0 || Float.compare(this.d, graphicsLayerElement.d) != 0 || Float.compare(this.e, graphicsLayerElement.e) != 0 || Float.compare(this.f, graphicsLayerElement.f) != 0 || Float.compare(this.g, graphicsLayerElement.g) != 0 || Float.compare(this.h, graphicsLayerElement.h) != 0 || Float.compare(this.i, graphicsLayerElement.i) != 0 || Float.compare(this.j, graphicsLayerElement.j) != 0) {
            return false;
        }
        int i = rc1.b;
        return this.k == graphicsLayerElement.k && g60.p(this.l, graphicsLayerElement.l) && this.m == graphicsLayerElement.m && g60.p(this.n, graphicsLayerElement.n) && sg.c(this.o, graphicsLayerElement.o) && sg.c(this.p, graphicsLayerElement.p) && yi0.l(this.q, graphicsLayerElement.q);
    }

    public final int hashCode() {
        int iG = z1.g(this.j, z1.g(this.i, z1.g(this.h, z1.g(this.g, z1.g(this.f, z1.g(this.e, z1.g(this.d, z1.g(this.c, z1.g(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i = rc1.b;
        int iB = r71.b((this.l.hashCode() + z1.h(this.k, iG, 31)) * 31, 31, this.m);
        jw0 jw0Var = this.n;
        int iHashCode = (iB + (jw0Var == null ? 0 : jw0Var.hashCode())) * 31;
        int i2 = sg.h;
        return Integer.hashCode(this.q) + z1.h(this.p, z1.h(this.o, iHashCode, 31), 31);
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        f41 f41Var = new f41();
        f41Var.q = this.a;
        f41Var.r = this.b;
        f41Var.s = this.c;
        f41Var.t = this.d;
        f41Var.u = this.e;
        f41Var.v = this.f;
        f41Var.w = this.g;
        f41Var.x = this.h;
        f41Var.y = this.i;
        f41Var.z = this.j;
        f41Var.A = this.k;
        f41Var.B = this.l;
        f41Var.C = this.m;
        f41Var.D = this.n;
        f41Var.E = this.o;
        f41Var.F = this.p;
        f41Var.G = this.q;
        f41Var.H = new h2(29, f41Var);
        return f41Var;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        f41 f41Var = (f41) ok0Var;
        f41Var.q = this.a;
        f41Var.r = this.b;
        f41Var.s = this.c;
        f41Var.t = this.d;
        f41Var.u = this.e;
        f41Var.v = this.f;
        f41Var.w = this.g;
        f41Var.x = this.h;
        f41Var.y = this.i;
        f41Var.z = this.j;
        f41Var.A = this.k;
        f41Var.B = this.l;
        f41Var.C = this.m;
        f41Var.D = this.n;
        f41Var.E = this.o;
        f41Var.F = this.p;
        f41Var.G = this.q;
        un0 un0Var = g60.S(f41Var, 2).p;
        if (un0Var != null) {
            un0Var.T0(f41Var.H, true);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GraphicsLayerElement(scaleX=");
        sb.append(this.a);
        sb.append(", scaleY=");
        sb.append(this.b);
        sb.append(", alpha=");
        sb.append(this.c);
        sb.append(", translationX=");
        sb.append(this.d);
        sb.append(", translationY=");
        sb.append(this.e);
        sb.append(", shadowElevation=");
        sb.append(this.f);
        sb.append(", rotationX=");
        sb.append(this.g);
        sb.append(", rotationY=");
        sb.append(this.h);
        sb.append(", rotationZ=");
        sb.append(this.i);
        sb.append(", cameraDistance=");
        sb.append(this.j);
        sb.append(", transformOrigin=");
        sb.append((Object) rc1.c(this.k));
        sb.append(", shape=");
        sb.append(this.l);
        sb.append(", clip=");
        sb.append(this.m);
        sb.append(", renderEffect=");
        sb.append(this.n);
        sb.append(", ambientShadowColor=");
        z1.u(this.o, sb, ", spotShadowColor=");
        sb.append((Object) sg.i(this.p));
        sb.append(", compositingStrategy=");
        sb.append((Object) ("CompositingStrategy(value=" + this.q + ')'));
        sb.append(')');
        return sb.toString();
    }
}
