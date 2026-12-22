package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class ka extends ok0 implements ea, y70, fd1 {
    public static final w4 s = new w4(7, false);
    public dl q;
    public boolean r;

    public static final vv0 y0(ka kaVar, un0 un0Var, cx cxVar) {
        vv0 vv0Var;
        if (!kaVar.p || !kaVar.r) {
            return null;
        }
        un0 un0VarT = g60.T(kaVar);
        if (!un0Var.B0().p) {
            un0Var = null;
        }
        if (un0Var == null || (vv0Var = (vv0) cxVar.a()) == null) {
            return null;
        }
        vv0 vv0VarQ = un0VarT.q(un0Var, false);
        return vv0Var.e(wk0.a(vv0VarQ.a, vv0VarQ.b));
    }

    @Override // defpackage.ea
    public final Object k0(un0 un0Var, cx cxVar, z81 z81Var) {
        Object objX = wi0.x(new ja(this, un0Var, cxVar, new u8(this, un0Var, cxVar), null), z81Var);
        return objX == CoroutineSingletons.d ? objX : ie1.a;
    }

    @Override // defpackage.ok0
    public final boolean n0() {
        return false;
    }

    @Override // defpackage.y70
    public final void r(a80 a80Var) {
        this.r = true;
    }

    @Override // defpackage.fd1
    public final Object s() {
        return s;
    }
}
