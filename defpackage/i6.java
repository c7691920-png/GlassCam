package defpackage;

import androidx.compose.animation.core.AnimationEndReason;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class i6 extends z81 implements ex {
    public c7 h;
    public wv0 i;
    public int j;
    public final /* synthetic */ j6 k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ oa1 m;
    public final /* synthetic */ long n;
    public final /* synthetic */ ex o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(j6 j6Var, Object obj, oa1 oa1Var, long j, ex exVar, hl hlVar) {
        super(1, hlVar);
        this.k = j6Var;
        this.l = obj;
        this.m = oa1Var;
        this.n = j;
        this.o = exVar;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        oa1 oa1Var = this.m;
        return new i6(this.k, this.l, oa1Var, this.n, this.o, (hl) obj).k(ie1.a);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        c7 c7Var;
        wv0 wv0Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.j;
        j6 j6Var = this.k;
        try {
            if (i == 0) {
                k2.B(obj);
                j6Var.c.f = (h7) ((ex) j6Var.a.e).g(this.l);
                oa1 oa1Var = this.m;
                j6Var.e.setValue(oa1Var.c);
                j6Var.d.setValue(Boolean.TRUE);
                c7 c7Var2 = j6Var.c;
                c7 c7Var3 = new c7(c7Var2.d, c7Var2.e.getValue(), wi0.w(c7Var2.f), c7Var2.g, Long.MIN_VALUE, c7Var2.i);
                wv0 wv0Var2 = new wv0();
                long j = this.n;
                h6 h6Var = new h6(j6Var, c7Var3, this.o, wv0Var2, 0);
                this.h = c7Var3;
                this.i = wv0Var2;
                this.j = 1;
                if (k2.e(c7Var3, oa1Var, j, h6Var, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                c7Var = c7Var3;
                wv0Var = wv0Var2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wv0Var = this.i;
                c7Var = this.h;
                k2.B(obj);
            }
            AnimationEndReason animationEndReason = wv0Var.d ? AnimationEndReason.d : AnimationEndReason.e;
            j6.a(j6Var);
            return new z6(c7Var, animationEndReason);
        } catch (CancellationException e) {
            j6.a(j6Var);
            throw e;
        }
    }
}
