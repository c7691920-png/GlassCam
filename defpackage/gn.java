package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class gn extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ jn j;
    public final /* synthetic */ gx k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gn(jn jnVar, gx gxVar, hl hlVar) {
        super(2, hlVar);
        this.j = jnVar;
        this.k = gxVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((gn) h((hl) obj2, (m01) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        gn gnVar = new gn(this.j, this.k, hlVar);
        gnVar.i = obj;
        return gnVar;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        jn jnVar = this.j;
        try {
            if (i == 0) {
                k2.B(obj);
                m01 m01Var = (m01) this.i;
                jnVar.d.setValue(Boolean.TRUE);
                gx gxVar = this.k;
                this.h = 1;
                if (gxVar.f(m01Var, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                k2.B(obj);
            }
            jnVar.d.setValue(Boolean.FALSE);
            return ie1.a;
        } catch (Throwable th) {
            jnVar.d.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
