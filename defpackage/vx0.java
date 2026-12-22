package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class vx0 {
    public io0 a;
    public final float b;
    public final boolean c;
    public Float d;
    public io0 e;
    public final j6 f = f60.a(0.0f);
    public final j6 g = f60.a(0.0f);
    public final j6 h = f60.a(0.0f);
    public final ai i;
    public final qr0 j;
    public final qr0 k;

    public vx0(io0 io0Var, float f, boolean z) {
        this.a = io0Var;
        this.b = f;
        this.c = z;
        ai aiVar = new ai(true);
        aiVar.Q(null);
        this.i = aiVar;
        Boolean bool = Boolean.FALSE;
        d2 d2Var = d2.M;
        this.j = wk0.E(bool, d2Var);
        this.k = wk0.E(bool, d2Var);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(il ilVar) throws Throwable {
        ox0 ox0Var;
        vx0 vx0Var;
        Object objT;
        Object objX;
        if (ilVar instanceof ox0) {
            ox0Var = (ox0) ilVar;
            int i = ox0Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                ox0Var.j = i - Integer.MIN_VALUE;
            } else {
                ox0Var = new ox0(this, ilVar);
            }
        } else {
            ox0Var = new ox0(this, ilVar);
        }
        Object obj = ox0Var.h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i2 = ox0Var.j;
        ie1 ie1Var = ie1.a;
        if (i2 != 0) {
            if (i2 == 1) {
                vx0Var = ox0Var.g;
                k2.B(obj);
            } else if (i2 == 2) {
                vx0Var = ox0Var.g;
                k2.B(obj);
                ox0Var.g = null;
                ox0Var.j = 3;
                vx0Var.getClass();
                objX = wi0.x(new ux0(vx0Var, null), ox0Var);
                if (objX != coroutineSingletons) {
                    objX = ie1Var;
                }
                if (objX == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                k2.B(obj);
            }
            return ie1Var;
        }
        k2.B(obj);
        ox0Var.g = this;
        ox0Var.j = 1;
        Object objX2 = wi0.x(new sx0(this, null), ox0Var);
        if (objX2 != coroutineSingletons) {
            objX2 = ie1Var;
        }
        if (objX2 == coroutineSingletons) {
            return coroutineSingletons;
        }
        vx0Var = this;
        vx0Var.j.setValue(Boolean.TRUE);
        ox0Var.g = vx0Var;
        ox0Var.j = 2;
        ai aiVar = vx0Var.i;
        aiVar.getClass();
        while (true) {
            Object obj2 = a70.d.get(aiVar);
            if (!(obj2 instanceof s40)) {
                if (!(obj2 instanceof di)) {
                    objT = f60.T(obj2);
                    break;
                }
                throw ((di) obj2).a;
            }
            if (aiVar.b0(obj2) >= 0) {
                x60 x60Var = new x60(f60.t(ox0Var), aiVar);
                x60Var.r();
                x60Var.u(new ld(2, yi0.v(aiVar, true, new p60(1, x60Var))));
                objT = x60Var.q();
                break;
            }
        }
        if (objT == coroutineSingletons) {
            return coroutineSingletons;
        }
        ox0Var.g = null;
        ox0Var.j = 3;
        vx0Var.getClass();
        objX = wi0.x(new ux0(vx0Var, null), ox0Var);
        if (objX != coroutineSingletons) {
            objX = ie1Var;
        }
        if (objX == coroutineSingletons) {
            return coroutineSingletons;
        }
        return ie1Var;
    }
}
