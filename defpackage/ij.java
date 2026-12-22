package defpackage;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class ij implements ScrollCaptureCallback {
    public final b21 a;
    public final w50 b;
    public final i01 c;
    public final gl d;
    public final ew0 e;

    public ij(b21 b21Var, w50 w50Var, gl glVar, i01 i01Var) {
        this.a = b21Var;
        this.b = w50Var;
        this.c = i01Var;
        this.d = new gl(glVar.d.u(ho.e));
        this.e = new ew0(w50Var.d - w50Var.b, new hj(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:53:0x0136  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(ij ijVar, ScrollCaptureSession scrollCaptureSession, w50 w50Var, il ilVar) {
        gj gjVar;
        int i;
        int i2;
        ij ijVar2;
        ScrollCaptureSession scrollCaptureSessionI;
        int i3;
        int i4;
        int iN;
        int iN2;
        int i5;
        un0 un0VarC;
        Canvas canvasLockHardwareCanvas;
        ijVar.getClass();
        if (ilVar instanceof gj) {
            gjVar = (gj) ilVar;
            int i6 = gjVar.n;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                gjVar.n = i6 - Integer.MIN_VALUE;
            } else {
                gjVar = new gj(ijVar, ilVar);
            }
        } else {
            gjVar = new gj(ijVar, ilVar);
        }
        Object obj = gjVar.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i7 = gjVar.n;
        if (i7 != 0) {
            if (i7 == 1) {
                int i8 = gjVar.k;
                int i9 = gjVar.j;
                w50Var = gjVar.i;
                ScrollCaptureSession scrollCaptureSessionI2 = s2.i(gjVar.h);
                ij ijVar3 = gjVar.g;
                k2.B(obj);
                i2 = i8;
                i = i9;
                scrollCaptureSession = scrollCaptureSessionI2;
                ijVar = ijVar3;
            } else {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i4 = gjVar.k;
                i3 = gjVar.j;
                w50Var = gjVar.i;
                scrollCaptureSessionI = s2.i(gjVar.h);
                ijVar2 = gjVar.g;
                k2.B(obj);
            }
            ew0 ew0Var = ijVar2.e;
            iN = vn0.n(i3 - yi0.C(ew0Var.c), 0, ew0Var.a);
            ew0 ew0Var2 = ijVar2.e;
            iN2 = vn0.n(i4 - yi0.C(ew0Var2.c), 0, ew0Var2.a);
            i5 = w50Var.a;
            if (iN == iN2) {
                return w50.e;
            }
            un0VarC = ijVar2.a.c();
            if (un0VarC != null) {
                throw new IllegalStateException("Could not find coordinator for semantics node.");
            }
            canvasLockHardwareCanvas = scrollCaptureSessionI.getSurface().lockHardwareCanvas();
            try {
                canvasLockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
                Canvas canvas = q2.a;
                p2 p2Var = new p2();
                p2Var.a = canvasLockHardwareCanvas;
                p2Var.o(-i5, -iN);
                un0VarC.t0(p2Var, null);
                int iC = yi0.C(ijVar2.e.c);
                return new w50(i5, iN + iC, w50Var.c, iN2 + iC);
            } finally {
                scrollCaptureSessionI.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
            }
        }
        k2.B(obj);
        i = w50Var.b;
        ew0 ew0Var3 = ijVar.e;
        gjVar.g = ijVar;
        gjVar.h = scrollCaptureSession;
        gjVar.i = w50Var;
        gjVar.j = i;
        i2 = w50Var.d;
        gjVar.k = i2;
        gjVar.n = 1;
        if (i > i2) {
            ew0Var3.getClass();
            throw new IllegalArgumentException(("Expected min=" + i + " ≤ max=" + i2).toString());
        }
        int i10 = i2 - i;
        int i11 = ew0Var3.a;
        if (i10 > i11) {
            throw new IllegalArgumentException(z1.n("Expected range (", i10, ") to be ≤ viewportSize=", i11).toString());
        }
        float f = i;
        float f2 = ew0Var3.c;
        Object obj2 = ie1.a;
        if (f < f2 || i2 > i11 + f2) {
            Object objA = ew0Var3.a((f < f2 ? i : i2 - i11) - f2, gjVar);
            if (objA != coroutineSingletons) {
                objA = obj2;
            }
            if (objA == coroutineSingletons) {
                obj2 = objA;
            }
        }
        if (obj2 == coroutineSingletons) {
            return coroutineSingletons;
        }
        i1 i1Var = i1.w;
        gjVar.g = ijVar;
        gjVar.h = scrollCaptureSession;
        gjVar.i = w50Var;
        gjVar.j = i;
        gjVar.k = i2;
        gjVar.n = 2;
        pl plVar = gjVar.e;
        g60.s(plVar);
        if (wk0.x(plVar).l(i1Var, gjVar) == coroutineSingletons) {
            return coroutineSingletons;
        }
        ijVar2 = ijVar;
        scrollCaptureSessionI = scrollCaptureSession;
        i3 = i;
        i4 = i2;
        ew0 ew0Var4 = ijVar2.e;
        iN = vn0.n(i3 - yi0.C(ew0Var4.c), 0, ew0Var4.a);
        ew0 ew0Var5 = ijVar2.e;
        iN2 = vn0.n(i4 - yi0.C(ew0Var5.c), 0, ew0Var5.a);
        i5 = w50Var.a;
        if (iN == iN2) {
            return w50.e;
        }
        un0VarC = ijVar2.a.c();
        if (un0VarC != null) {
            throw new IllegalStateException("Could not find coordinator for semantics node.");
        }
        canvasLockHardwareCanvas = scrollCaptureSessionI.getSurface().lockHardwareCanvas();
        canvasLockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
        Canvas canvas2 = q2.a;
        p2 p2Var2 = new p2();
        p2Var2.a = canvasLockHardwareCanvas;
        p2Var2.o(-i5, -iN);
        un0VarC.t0(p2Var2, null);
        int iC2 = yi0.C(ijVar2.e.c);
        return new w50(i5, iN + iC2, w50Var.c, iN2 + iC2);
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        yi0.y(this.d, yn0.e, null, new ej(this, runnable, null), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        final g71 g71VarY = yi0.y(this.d, null, null, new fj(this, scrollCaptureSession, rect, consumer, null), 3);
        g71VarY.k(new h2(6, cancellationSignal));
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: jj
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                g71VarY.a(null);
            }
        });
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(go0.m(this.b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.e.c = 0.0f;
        i01 i01Var = this.c;
        i01Var.a.setValue(Boolean.TRUE);
        runnable.run();
    }
}
