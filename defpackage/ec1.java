package defpackage;

import androidx.compose.material3.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class ec1 extends z81 implements gx {
    public int h;
    public final /* synthetic */ ic1 i;
    public final /* synthetic */ float j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec1(ic1 ic1Var, float f, hl hlVar) {
        super(2, hlVar);
        this.i = ic1Var;
        this.j = f;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((ec1) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new ec1(this.i, this.j, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            ic1 ic1Var = this.i;
            j6 j6Var = ic1Var.u;
            if (j6Var != null) {
                Float f = new Float(this.j);
                b7 b7Var = ic1Var.s ? c.f : c.g;
                this.h = 1;
                obj = j6.b(j6Var, f, b7Var, null, this, 12);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return ie1.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        k2.B(obj);
        return ie1.a;
    }
}
