package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class p80 extends s70 implements cx {
    public final /* synthetic */ s80 e;
    public final /* synthetic */ vq0 f;
    public final /* synthetic */ long g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p80(s80 s80Var, vq0 vq0Var, long j) {
        super(0);
        this.e = s80Var;
        this.f = vq0Var;
        this.g = j;
    }

    @Override // defpackage.cx
    public final Object a() {
        je0 je0VarZ0;
        s80 s80Var = this.e;
        us0 placementScope = null;
        if (g60.O(s80Var.a)) {
            un0 un0Var = s80Var.a().q;
            if (un0Var != null) {
                placementScope = un0Var.l;
            }
        } else {
            un0 un0Var2 = s80Var.a().q;
            if (un0Var2 != null && (je0VarZ0 = un0Var2.z0()) != null) {
                placementScope = je0VarZ0.l;
            }
        }
        if (placementScope == null) {
            placementScope = this.f.getPlacementScope();
        }
        je0 je0VarZ1 = s80Var.a().z0();
        g60.s(je0VarZ1);
        us0.e(placementScope, je0VarZ1, this.g);
        return ie1.a;
    }
}
