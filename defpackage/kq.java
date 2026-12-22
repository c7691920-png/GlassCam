package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class kq extends od1 implements lq {
    public final /* synthetic */ int l = 1;
    public final o4 m;
    public final uq n;
    public Object o;

    public kq(o4 o4Var, uq uqVar) {
        this.m = o4Var;
        this.n = uqVar;
    }

    public static boolean Y(float f, EdgeEffect edgeEffect, Canvas canvas) {
        if (f == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int iSave = canvas.save();
        canvas.rotate(f);
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public static boolean Z(float f, long j, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(f);
        canvas.translate(io0.d(j), io0.e(j));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public RenderNode a0() {
        RenderNode renderNode = (RenderNode) this.o;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNodeB = ph.b();
        this.o = renderNodeB;
        return renderNodeB;
    }

    @Override // defpackage.lq
    public final void g(n80 n80Var) {
        boolean Z;
        boolean zY;
        float f;
        switch (this.l) {
            case 0:
                yd ydVar = n80Var.d;
                long jF = ydVar.f();
                o4 o4Var = this.m;
                o4Var.j(jF);
                if (g41.e(ydVar.f())) {
                    n80Var.a();
                    return;
                }
                n80Var.a();
                o4Var.f.getValue();
                Canvas canvasA = q2.a(ydVar.e.h());
                uq uqVar = this.n;
                boolean zF = uq.f(uqVar.f);
                ar0 ar0Var = ((rq0) this.o).b;
                if (zF) {
                    Z = Z(270.0f, wk0.a(-g41.b(ydVar.f()), n80Var.J(ar0Var.a(n80Var.getLayoutDirection()))), uqVar.c(), canvasA);
                } else {
                    Z = false;
                }
                if (uq.f(uqVar.d)) {
                    Z = Z(0.0f, wk0.a(0.0f, n80Var.J(ar0Var.b)), uqVar.e(), canvasA) || Z;
                }
                if (uq.f(uqVar.g)) {
                    Z = Z(90.0f, wk0.a(0.0f, n80Var.J(ar0Var.b(n80Var.getLayoutDirection())) + (-((float) yi0.C(g41.d(ydVar.f()))))), uqVar.d(), canvasA) || Z;
                }
                if (uq.f(uqVar.e)) {
                    Z = Z(180.0f, wk0.a(-g41.d(ydVar.f()), (-g41.b(ydVar.f())) + n80Var.J(ar0Var.d)), uqVar.b(), canvasA) || Z;
                }
                if (Z) {
                    o4Var.c();
                    return;
                }
                return;
            default:
                yd ydVar2 = n80Var.d;
                long jF2 = ydVar2.f();
                o4 o4Var2 = this.m;
                o4Var2.j(jF2);
                if (g41.e(ydVar2.f())) {
                    n80Var.a();
                    return;
                }
                o4Var2.f.getValue();
                float fJ = n80Var.J(fg.a);
                Canvas canvasA2 = q2.a(ydVar2.e.h());
                uq uqVar2 = this.n;
                boolean z = uq.f(uqVar2.d) || uq.g(uqVar2.h) || uq.f(uqVar2.e) || uq.g(uqVar2.i);
                boolean z2 = uq.f(uqVar2.f) || uq.g(uqVar2.j) || uq.f(uqVar2.g) || uq.g(uqVar2.k);
                if (z && z2) {
                    a0().setPosition(0, 0, canvasA2.getWidth(), canvasA2.getHeight());
                } else if (z) {
                    a0().setPosition(0, 0, (yi0.C(fJ) * 2) + canvasA2.getWidth(), canvasA2.getHeight());
                } else {
                    if (!z2) {
                        n80Var.a();
                        return;
                    }
                    a0().setPosition(0, 0, canvasA2.getWidth(), (yi0.C(fJ) * 2) + canvasA2.getHeight());
                }
                RecordingCanvas recordingCanvasBeginRecording = a0().beginRecording();
                if (uq.g(uqVar2.j)) {
                    EdgeEffect edgeEffectA = uqVar2.j;
                    if (edgeEffectA == null) {
                        edgeEffectA = uqVar2.a();
                        uqVar2.j = edgeEffectA;
                    }
                    Y(90.0f, edgeEffectA, recordingCanvasBeginRecording);
                    edgeEffectA.finish();
                }
                boolean zF2 = uq.f(uqVar2.f);
                n7 n7Var = n7.a;
                if (zF2) {
                    EdgeEffect edgeEffectC = uqVar2.c();
                    zY = Y(270.0f, edgeEffectC, recordingCanvasBeginRecording);
                    if (uq.g(uqVar2.f)) {
                        float fE = io0.e(o4Var2.b());
                        EdgeEffect edgeEffectA2 = uqVar2.j;
                        if (edgeEffectA2 == null) {
                            edgeEffectA2 = uqVar2.a();
                            uqVar2.j = edgeEffectA2;
                        }
                        int i = Build.VERSION.SDK_INT;
                        float fB = i >= 31 ? n7Var.b(edgeEffectC) : 0.0f;
                        float f2 = 1 - fE;
                        if (i >= 31) {
                            n7Var.c(edgeEffectA2, fB, f2);
                        } else {
                            edgeEffectA2.onPull(fB, f2);
                        }
                    } else {
                        fJ = fJ;
                    }
                } else {
                    fJ = fJ;
                    zY = false;
                }
                if (uq.g(uqVar2.h)) {
                    EdgeEffect edgeEffectA3 = uqVar2.h;
                    if (edgeEffectA3 == null) {
                        edgeEffectA3 = uqVar2.a();
                        uqVar2.h = edgeEffectA3;
                    }
                    Y(180.0f, edgeEffectA3, recordingCanvasBeginRecording);
                    edgeEffectA3.finish();
                }
                if (uq.f(uqVar2.d)) {
                    EdgeEffect edgeEffectE = uqVar2.e();
                    boolean z3 = Y(0.0f, edgeEffectE, recordingCanvasBeginRecording) || zY;
                    if (uq.g(uqVar2.d)) {
                        float fD = io0.d(o4Var2.b());
                        EdgeEffect edgeEffectA4 = uqVar2.h;
                        if (edgeEffectA4 == null) {
                            edgeEffectA4 = uqVar2.a();
                            uqVar2.h = edgeEffectA4;
                        }
                        int i2 = Build.VERSION.SDK_INT;
                        float fB2 = i2 >= 31 ? n7Var.b(edgeEffectE) : 0.0f;
                        if (i2 >= 31) {
                            n7Var.c(edgeEffectA4, fB2, fD);
                        } else {
                            edgeEffectA4.onPull(fB2, fD);
                        }
                    }
                    zY = z3;
                }
                if (uq.g(uqVar2.k)) {
                    EdgeEffect edgeEffectA5 = uqVar2.k;
                    if (edgeEffectA5 == null) {
                        edgeEffectA5 = uqVar2.a();
                        uqVar2.k = edgeEffectA5;
                    }
                    Y(270.0f, edgeEffectA5, recordingCanvasBeginRecording);
                    edgeEffectA5.finish();
                }
                if (uq.f(uqVar2.g)) {
                    EdgeEffect edgeEffectD = uqVar2.d();
                    boolean z4 = Y(90.0f, edgeEffectD, recordingCanvasBeginRecording) || zY;
                    if (uq.g(uqVar2.g)) {
                        float fE2 = io0.e(o4Var2.b());
                        EdgeEffect edgeEffectA6 = uqVar2.k;
                        if (edgeEffectA6 == null) {
                            edgeEffectA6 = uqVar2.a();
                            uqVar2.k = edgeEffectA6;
                        }
                        int i3 = Build.VERSION.SDK_INT;
                        float fB3 = i3 >= 31 ? n7Var.b(edgeEffectD) : 0.0f;
                        if (i3 >= 31) {
                            n7Var.c(edgeEffectA6, fB3, fE2);
                        } else {
                            edgeEffectA6.onPull(fB3, fE2);
                        }
                    }
                    zY = z4;
                }
                if (uq.g(uqVar2.i)) {
                    EdgeEffect edgeEffectA7 = uqVar2.i;
                    if (edgeEffectA7 == null) {
                        edgeEffectA7 = uqVar2.a();
                        uqVar2.i = edgeEffectA7;
                    }
                    f = 0.0f;
                    Y(0.0f, edgeEffectA7, recordingCanvasBeginRecording);
                    edgeEffectA7.finish();
                } else {
                    f = 0.0f;
                }
                if (uq.f(uqVar2.e)) {
                    EdgeEffect edgeEffectB = uqVar2.b();
                    boolean z5 = Y(180.0f, edgeEffectB, recordingCanvasBeginRecording) || zY;
                    if (uq.g(uqVar2.e)) {
                        float fD2 = io0.d(o4Var2.b());
                        EdgeEffect edgeEffectA8 = uqVar2.i;
                        if (edgeEffectA8 == null) {
                            edgeEffectA8 = uqVar2.a();
                            uqVar2.i = edgeEffectA8;
                        }
                        int i4 = Build.VERSION.SDK_INT;
                        float fB4 = i4 >= 31 ? n7Var.b(edgeEffectB) : f;
                        float f3 = 1 - fD2;
                        if (i4 >= 31) {
                            n7Var.c(edgeEffectA8, fB4, f3);
                        } else {
                            edgeEffectA8.onPull(fB4, f3);
                        }
                    }
                    zY = z5;
                }
                if (zY) {
                    o4Var2.c();
                }
                float f4 = z2 ? f : fJ;
                if (!z) {
                    f = fJ;
                }
                LayoutDirection layoutDirection = n80Var.getLayoutDirection();
                p2 p2Var = new p2();
                p2Var.a = recordingCanvasBeginRecording;
                long jF3 = ydVar2.f();
                rn rnVarJ = ydVar2.e.j();
                LayoutDirection layoutDirectionM = ydVar2.e.m();
                rd rdVarH = ydVar2.e.h();
                long jN = ydVar2.e.n();
                p7 p7Var = ydVar2.e;
                d30 d30Var = (d30) p7Var.b;
                p7Var.u(n80Var);
                p7Var.w(layoutDirection);
                p7Var.t(p2Var);
                p7Var.x(jF3);
                p7Var.b = null;
                p2Var.f();
                try {
                    ((d1) ydVar2.e.a).C(f4, f);
                    try {
                        n80Var.a();
                        float f5 = -f4;
                        float f6 = -f;
                        ((d1) ydVar2.e.a).C(f5, f6);
                        p2Var.a();
                        p7 p7Var2 = ydVar2.e;
                        p7Var2.u(rnVarJ);
                        p7Var2.w(layoutDirectionM);
                        p7Var2.t(rdVarH);
                        p7Var2.x(jN);
                        p7Var2.b = d30Var;
                        a0().endRecording();
                        int iSave = canvasA2.save();
                        canvasA2.translate(f5, f6);
                        canvasA2.drawRenderNode(a0());
                        canvasA2.restoreToCount(iSave);
                        return;
                    } catch (Throwable th) {
                        ((d1) ydVar2.e.a).C(-f4, -f);
                        throw th;
                    }
                } catch (Throwable th2) {
                    p2Var.a();
                    p7 p7Var3 = ydVar2.e;
                    p7Var3.u(rnVarJ);
                    p7Var3.w(layoutDirectionM);
                    p7Var3.t(rdVarH);
                    p7Var3.x(jN);
                    p7Var3.b = d30Var;
                    throw th2;
                }
        }
    }

    public kq(o4 o4Var, uq uqVar, rq0 rq0Var) {
        this.m = o4Var;
        this.n = uqVar;
        this.o = rq0Var;
    }
}
