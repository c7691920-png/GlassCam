package androidx.compose.ui.input.pointer;

import android.os.SystemClock;
import android.view.MotionEvent;
import defpackage.a80;
import defpackage.io0;
import defpackage.jt0;
import defpackage.ot0;
import defpackage.st0;
import defpackage.uv;
import defpackage.vn0;
import defpackage.y5;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public a80 a;
    public PointerInteropFilter$DispatchToViewState b = PointerInteropFilter$DispatchToViewState.d;
    public final /* synthetic */ st0 c;

    public a(st0 st0Var) {
        this.c = st0Var;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    public final void a(jt0 jt0Var) {
        ?? r0 = jt0Var.a;
        int size = r0.size();
        int i = 0;
        while (true) {
            PointerInteropFilter$DispatchToViewState pointerInteropFilter$DispatchToViewState = PointerInteropFilter$DispatchToViewState.e;
            PointerInteropFilter$DispatchToViewState pointerInteropFilter$DispatchToViewState2 = PointerInteropFilter$DispatchToViewState.f;
            st0 st0Var = this.c;
            if (i >= size) {
                a80 a80Var = this.a;
                if (a80Var == null) {
                    throw new IllegalStateException("layoutCoordinates not set");
                }
                long jW = a80Var.w(0L);
                MotionEvent motionEventA = jt0Var.a();
                if (motionEventA == null) {
                    throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.");
                }
                int action = motionEventA.getAction();
                motionEventA.offsetLocation(-io0.d(jW), -io0.e(jW));
                if (motionEventA.getActionMasked() == 0) {
                    if (((Boolean) ((y5) st0Var.i()).g(motionEventA)).booleanValue()) {
                        pointerInteropFilter$DispatchToViewState2 = pointerInteropFilter$DispatchToViewState;
                    }
                    this.b = pointerInteropFilter$DispatchToViewState2;
                } else {
                    ((y5) st0Var.i()).g(motionEventA);
                }
                motionEventA.offsetLocation(io0.d(jW), io0.e(jW));
                motionEventA.setAction(action);
                if (this.b == pointerInteropFilter$DispatchToViewState) {
                    int size2 = r0.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((ot0) r0.get(i2)).a();
                    }
                    uv uvVar = jt0Var.b;
                    if (uvVar == null) {
                        return;
                    }
                    uvVar.a = !st0Var.c;
                    return;
                }
                return;
            }
            if (((ot0) r0.get(i)).b()) {
                if (this.b == pointerInteropFilter$DispatchToViewState) {
                    a80 a80Var2 = this.a;
                    if (a80Var2 == null) {
                        throw new IllegalStateException("layoutCoordinates not set");
                    }
                    long jW2 = a80Var2.w(0L);
                    MotionEvent motionEventA2 = jt0Var.a();
                    if (motionEventA2 == null) {
                        throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.");
                    }
                    int action2 = motionEventA2.getAction();
                    motionEventA2.setAction(3);
                    motionEventA2.offsetLocation(-io0.d(jW2), -io0.e(jW2));
                    ((y5) st0Var.i()).g(motionEventA2);
                    motionEventA2.offsetLocation(io0.d(jW2), io0.e(jW2));
                    motionEventA2.setAction(action2);
                }
                this.b = pointerInteropFilter$DispatchToViewState2;
                return;
            }
            i++;
        }
    }

    public final void b() {
        if (this.b == PointerInteropFilter$DispatchToViewState.e) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            motionEventObtain.setSource(0);
            st0 st0Var = this.c;
            st0Var.i().g(motionEventObtain);
            motionEventObtain.recycle();
            this.b = PointerInteropFilter$DispatchToViewState.d;
            st0Var.c = false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    public final void c(jt0 jt0Var, PointerEventPass pointerEventPass) {
        boolean z;
        ?? r0 = jt0Var.a;
        st0 st0Var = this.c;
        if (st0Var.c) {
            z = true;
            break;
        }
        int size = r0.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                z = false;
                break;
            }
            ot0 ot0Var = (ot0) r0.get(i);
            if (vn0.h(ot0Var) || vn0.i(ot0Var)) {
                z = true;
                break;
            }
            i++;
        }
        PointerInteropFilter$DispatchToViewState pointerInteropFilter$DispatchToViewState = this.b;
        PointerInteropFilter$DispatchToViewState pointerInteropFilter$DispatchToViewState2 = PointerInteropFilter$DispatchToViewState.f;
        PointerEventPass pointerEventPass2 = PointerEventPass.f;
        if (pointerInteropFilter$DispatchToViewState != pointerInteropFilter$DispatchToViewState2) {
            if (pointerEventPass == PointerEventPass.d && z) {
                a(jt0Var);
            }
            if (pointerEventPass == pointerEventPass2 && !z) {
                a(jt0Var);
            }
        }
        if (pointerEventPass == pointerEventPass2) {
            int size2 = r0.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (!vn0.i((ot0) r0.get(i2))) {
                    return;
                }
            }
            this.b = PointerInteropFilter$DispatchToViewState.d;
            st0Var.c = false;
        }
    }
}
