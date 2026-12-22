package defpackage;

import androidx.compose.ui.platform.AndroidComposeView;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class oi1 extends z81 implements gx {
    public int h;
    public final /* synthetic */ qi1 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi1(qi1 qi1Var, hl hlVar) {
        super(2, hlVar);
        this.i = qi1Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((oi1) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new oi1(this.i, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        ie1 ie1Var = ie1.a;
        if (i == 0) {
            k2.B(obj);
            AndroidComposeView androidComposeView = this.i.d;
            this.h = 1;
            Object objE = androidComposeView.q.e(this);
            if (objE != coroutineSingletons) {
                objE = ie1Var;
            }
            if (objE == coroutineSingletons) {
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
