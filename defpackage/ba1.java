package defpackage;

import androidx.compose.ui.input.pointer.PointerEventPass;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class ba1 extends dx0 implements gx {
    public int f;
    public /* synthetic */ Object g;

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((ba1) h((hl) obj2, (e91) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        ba1 ba1Var = new ba1(hlVar);
        ba1Var.g = obj;
        return ba1Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.f;
        if (i == 0) {
            k2.B(obj);
            e91 e91Var = (e91) this.g;
            this.f = 1;
            obj = na1.e(e91Var, PointerEventPass.e, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2.B(obj);
        }
        return obj;
    }
}
