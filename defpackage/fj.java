package defpackage;

import android.graphics.Rect;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class fj extends z81 implements gx {
    public int h;
    public final /* synthetic */ ij i;
    public final /* synthetic */ ScrollCaptureSession j;
    public final /* synthetic */ Rect k;
    public final /* synthetic */ Consumer l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj(ij ijVar, ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer consumer, hl hlVar) {
        super(2, hlVar);
        this.i = ijVar;
        this.j = scrollCaptureSession;
        this.k = rect;
        this.l = consumer;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((fj) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new fj(this.i, this.j, this.k, this.l, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            ScrollCaptureSession scrollCaptureSession = this.j;
            Rect rect = this.k;
            w50 w50Var = new w50(rect.left, rect.top, rect.right, rect.bottom);
            this.h = 1;
            obj = ij.a(this.i, scrollCaptureSession, w50Var, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2.B(obj);
        }
        this.l.accept(go0.m((w50) obj));
        return ie1.a;
    }
}
