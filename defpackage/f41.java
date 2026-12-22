package defpackage;

import androidx.compose.ui.node.a;

/* JADX INFO: loaded from: classes.dex */
public final class f41 extends ok0 implements a {
    public long A;
    public t31 B;
    public boolean C;
    public jw0 D;
    public long E;
    public long F;
    public int G;
    public h2 H;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public float w;
    public float x;
    public float y;
    public float z;

    @Override // androidx.compose.ui.node.a
    public final dj0 W(ej0 ej0Var, zi0 zi0Var, long j) {
        vs0 vs0VarB = zi0Var.b(j);
        return ej0Var.D(vs0VarB.d, vs0VarB.e, rr.d, new f4(20, vs0VarB, this));
    }

    @Override // defpackage.ok0
    public final boolean n0() {
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb.append(this.q);
        sb.append(", scaleY=");
        sb.append(this.r);
        sb.append(", alpha = ");
        sb.append(this.s);
        sb.append(", translationX=");
        sb.append(this.t);
        sb.append(", translationY=");
        sb.append(this.u);
        sb.append(", shadowElevation=");
        sb.append(this.v);
        sb.append(", rotationX=");
        sb.append(this.w);
        sb.append(", rotationY=");
        sb.append(this.x);
        sb.append(", rotationZ=");
        sb.append(this.y);
        sb.append(", cameraDistance=");
        sb.append(this.z);
        sb.append(", transformOrigin=");
        sb.append((Object) rc1.c(this.A));
        sb.append(", shape=");
        sb.append(this.B);
        sb.append(", clip=");
        sb.append(this.C);
        sb.append(", renderEffect=");
        sb.append(this.D);
        sb.append(", ambientShadowColor=");
        z1.u(this.E, sb, ", spotShadowColor=");
        z1.u(this.F, sb, ", compositingStrategy=");
        sb.append((Object) ("CompositingStrategy(value=" + this.G + ')'));
        sb.append(')');
        return sb.toString();
    }
}
