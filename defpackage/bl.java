package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class bl extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ se1 j;
    public final /* synthetic */ dl k;
    public final /* synthetic */ oa l;
    public final /* synthetic */ r60 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl(se1 se1Var, dl dlVar, oa oaVar, r60 r60Var, hl hlVar) {
        super(2, hlVar);
        this.j = se1Var;
        this.k = dlVar;
        this.l = oaVar;
        this.m = r60Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((bl) h((hl) obj2, (m11) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        bl blVar = new bl(this.j, this.k, this.l, this.m, hlVar);
        blVar.i = obj;
        return blVar;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            m11 m11Var = (m11) this.i;
            oa oaVar = this.l;
            dl dlVar = this.k;
            float fY0 = dl.y0(dlVar, oaVar);
            se1 se1Var = this.j;
            se1Var.e = fY0;
            a6 a6Var = new a6(dlVar, this.m, m11Var, 1);
            u8 u8Var = new u8(dlVar, se1Var, oaVar, 2);
            this.h = 1;
            if (se1Var.a(a6Var, u8Var, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2.B(obj);
        }
        return ie1.a;
    }
}
