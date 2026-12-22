package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ke0 implements a80 {
    public final je0 d;

    public ke0(je0 je0Var) {
        this.d = je0Var;
    }

    public final long a(a80 a80Var, long j) {
        boolean z = a80Var instanceof ke0;
        je0 je0Var = this.d;
        if (!z) {
            je0 je0VarH = od1.H(je0Var);
            long jA = a(je0VarH.r, j);
            un0 un0Var = je0VarH.o;
            un0Var.getClass();
            return io0.h(jA, un0Var.J0(a80Var, 0L));
        }
        je0 je0Var2 = ((ke0) a80Var).d;
        je0Var2.o.K0();
        je0 je0VarZ0 = je0Var.o.x0(je0Var2.o).z0();
        if (je0VarZ0 != null) {
            long jB = s50.b(s50.c(je0Var2.s0(je0VarZ0, false), (((long) Math.round(io0.e(j))) & 4294967295L) | (((long) Math.round(io0.d(j))) << 32)), je0Var.s0(je0VarZ0, false));
            return wk0.a((int) (jB >> 32), (int) (jB & 4294967295L));
        }
        je0 je0VarH2 = od1.H(je0Var2);
        long jC = s50.c(s50.c(je0Var2.s0(je0VarH2, false), je0VarH2.p), (((long) Math.round(io0.e(j))) & 4294967295L) | (((long) Math.round(io0.d(j))) << 32));
        je0 je0VarH3 = od1.H(je0Var);
        long jB2 = s50.b(jC, s50.c(je0Var.s0(je0VarH3, false), je0VarH3.p));
        long jA2 = wk0.a((int) (jB2 >> 32), (int) (jB2 & 4294967295L));
        un0 un0Var2 = je0VarH3.o.q;
        g60.s(un0Var2);
        un0 un0Var3 = je0VarH2.o.q;
        g60.s(un0Var3);
        return un0Var2.J0(un0Var3, jA2);
    }

    @Override // defpackage.a80
    public final long i(long j) {
        je0 je0Var = this.d;
        un0 un0Var = je0Var.o;
        je0 je0VarH = od1.H(je0Var);
        return un0Var.i(io0.h(j, io0.g(a(je0VarH.r, 0L), je0Var.o.J0(je0VarH.o, 0L))));
    }

    @Override // defpackage.a80
    public final boolean j() {
        return this.d.o.B0().p;
    }

    @Override // defpackage.a80
    public final a80 n() {
        je0 je0VarZ0;
        if (!j()) {
            g60.Z("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        un0 un0Var = ((un0) this.d.o.o.B.d).q;
        if (un0Var == null || (je0VarZ0 = un0Var.z0()) == null) {
            return null;
        }
        return je0VarZ0.r;
    }

    @Override // defpackage.a80
    public final vv0 q(a80 a80Var, boolean z) {
        return this.d.o.q(a80Var, z);
    }

    @Override // defpackage.a80
    public final long s() {
        je0 je0Var = this.d;
        return wi0.l(je0Var.d, je0Var.e);
    }

    @Override // defpackage.a80
    public final long w(long j) {
        je0 je0Var = this.d;
        un0 un0Var = je0Var.o;
        je0 je0VarH = od1.H(je0Var);
        return un0Var.w(io0.h(0L, io0.g(a(je0VarH.r, 0L), je0Var.o.J0(je0VarH.o, 0L))));
    }
}
