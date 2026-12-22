package defpackage;

import java.util.ArrayList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class xs extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ or0 j;
    public final /* synthetic */ at k;
    public final /* synthetic */ ex l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xs(or0 or0Var, at atVar, ex exVar, hl hlVar) {
        super(2, hlVar);
        this.j = or0Var;
        this.k = atVar;
        this.l = exVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((xs) h((hl) obj2, (g91) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        xs xsVar = new xs(this.j, this.k, this.l, hlVar);
        xsVar.i = obj;
        return xsVar;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        ie1 ie1Var = ie1.a;
        if (i == 0) {
            k2.B(obj);
            final g91 g91Var = (g91) this.i;
            final or0 or0Var = this.j;
            ed edVar = new ed(2, g91Var, or0Var);
            final at atVar = this.k;
            final ex exVar = this.l;
            gx gxVar = new gx() { // from class: ws
                @Override // defpackage.gx
                public final Object f(Object obj2, Object obj3) {
                    ot0 ot0Var = (ot0) obj2;
                    ot0Var.a();
                    float fE = io0.e(ot0Var.c);
                    int i2 = (int) (g91Var.z & 4294967295L);
                    if (i2 < 1) {
                        i2 = 1;
                    }
                    float fM = 1.0f - vn0.m(fE / i2, 0.0f, 1.0f);
                    at atVar2 = atVar;
                    ArrayList arrayListR0 = lg.r0(atVar2.b);
                    int size = arrayListR0.size();
                    or0 or0Var2 = or0Var;
                    int iG = or0Var2.g();
                    if (iG >= 0 && iG < size) {
                        arrayListR0.set(or0Var2.g(), Float.valueOf(fM));
                        exVar.g(at.a(atVar2, arrayListR0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8189));
                    }
                    return ie1.a;
                }
            };
            this.h = 1;
            float f = pp.a;
            ck ckVar = ck.m;
            ck ckVar2 = ck.n;
            Object objK = vi1.k(g91Var, new op(ck.o, new zv0(), null, new np(edVar), gxVar, ckVar2, new h2(9, ckVar), null), this);
            if (objK != coroutineSingletons) {
                objK = ie1Var;
            }
            if (objK != coroutineSingletons) {
                objK = ie1Var;
            }
            if (objK == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2.B(obj);
        }
        return ie1Var;
    }
}
