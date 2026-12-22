package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class j30 implements e30 {
    public final zd b;
    public final yd c;
    public final RenderNode d;
    public long e;
    public Matrix f;
    public boolean g;
    public float h;
    public final int i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public long o;
    public long p;
    public float q;
    public float r;
    public float s;
    public float t;
    public boolean u;
    public boolean v;
    public boolean w;
    public jw0 x;
    public int y;

    public j30() {
        zd zdVar = new zd();
        yd ydVar = new yd();
        this.b = zdVar;
        this.c = ydVar;
        RenderNode renderNodeO = ph.o();
        this.d = renderNodeO;
        this.e = 0L;
        renderNodeO.setClipToBounds(false);
        N(renderNodeO, 0);
        this.h = 1.0f;
        this.i = 3;
        this.j = 1.0f;
        this.k = 1.0f;
        long j = sg.b;
        this.o = j;
        this.p = j;
        this.t = 8.0f;
        this.y = 0;
    }

    public static void N(RenderNode renderNode, int i) {
        if (g60.E(i, 1)) {
            renderNode.setUseCompositingLayer(true, null);
            renderNode.setHasOverlappingRendering(true);
        } else if (g60.E(i, 2)) {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // defpackage.e30
    public final float A() {
        return this.k;
    }

    @Override // defpackage.e30
    public final float B() {
        return this.t;
    }

    @Override // defpackage.e30
    public final float C() {
        return this.s;
    }

    @Override // defpackage.e30
    public final int D() {
        return this.i;
    }

    @Override // defpackage.e30
    public final void E(long j) {
        if (wk0.D(j)) {
            this.d.resetPivot();
        } else {
            this.d.setPivotX(io0.d(j));
            this.d.setPivotY(io0.e(j));
        }
    }

    @Override // defpackage.e30
    public final long F() {
        return this.o;
    }

    @Override // defpackage.e30
    public final void G(long j, int i, int i2) {
        this.d.setPosition(i, i2, ((int) (j >> 32)) + i, ((int) (4294967295L & j)) + i2);
        this.e = wi0.i0(j);
    }

    @Override // defpackage.e30
    public final float H() {
        return this.l;
    }

    @Override // defpackage.e30
    public final void I(rd rdVar) {
        q2.a(rdVar).drawRenderNode(this.d);
    }

    @Override // defpackage.e30
    public final void J(boolean z) {
        this.u = z;
        M();
    }

    @Override // defpackage.e30
    public final int K() {
        return this.y;
    }

    @Override // defpackage.e30
    public final float L() {
        return this.q;
    }

    public final void M() {
        boolean z = this.u;
        boolean z2 = false;
        boolean z3 = z && !this.g;
        if (z && this.g) {
            z2 = true;
        }
        if (z3 != this.v) {
            this.v = z3;
            this.d.setClipToBounds(z3);
        }
        if (z2 != this.w) {
            this.w = z2;
            this.d.setClipToOutline(z2);
        }
    }

    @Override // defpackage.e30
    public final float a() {
        return this.h;
    }

    @Override // defpackage.e30
    public final void b(float f) {
        this.r = f;
        this.d.setRotationY(f);
    }

    @Override // defpackage.e30
    public final void c(float f) {
        this.l = f;
        this.d.setTranslationX(f);
    }

    @Override // defpackage.e30
    public final void d(float f) {
        this.h = f;
        this.d.setAlpha(f);
    }

    @Override // defpackage.e30
    public final void e(float f) {
        this.k = f;
        this.d.setScaleY(f);
    }

    @Override // defpackage.e30
    public final void f(int i) {
        this.y = i;
        if (!g60.E(i, 1) && hm.E(this.i, 3) && this.x == null) {
            N(this.d, this.y);
        } else {
            N(this.d, 1);
        }
    }

    @Override // defpackage.e30
    public final void g(long j) {
        this.p = j;
        this.d.setSpotShadowColor(wi0.d0(j));
    }

    @Override // defpackage.e30
    public final void h(float f) {
        this.s = f;
        this.d.setRotationZ(f);
    }

    @Override // defpackage.e30
    public final void i(float f) {
        this.m = f;
        this.d.setTranslationY(f);
    }

    @Override // defpackage.e30
    public final void j(float f) {
        this.t = f;
        this.d.setCameraDistance(f);
    }

    @Override // defpackage.e30
    public final boolean k() {
        return this.d.hasDisplayList();
    }

    @Override // defpackage.e30
    public final void l(jw0 jw0Var) {
        this.x = jw0Var;
        if (Build.VERSION.SDK_INT >= 31) {
            tw0.a.a(this.d, jw0Var);
        }
    }

    @Override // defpackage.e30
    public final void m(float f) {
        this.j = f;
        this.d.setScaleX(f);
    }

    @Override // defpackage.e30
    public final void n(float f) {
        this.q = f;
        this.d.setRotationX(f);
    }

    @Override // defpackage.e30
    public final void o() {
        this.d.discardDisplayList();
    }

    @Override // defpackage.e30
    public final float p() {
        return this.j;
    }

    @Override // defpackage.e30
    public final Matrix q() {
        Matrix matrix = this.f;
        if (matrix == null) {
            matrix = new Matrix();
            this.f = matrix;
        }
        this.d.getMatrix(matrix);
        return matrix;
    }

    @Override // defpackage.e30
    public final void r(float f) {
        this.n = f;
        this.d.setElevation(f);
    }

    @Override // defpackage.e30
    public final float s() {
        return this.m;
    }

    @Override // defpackage.e30
    public final jw0 t() {
        return this.x;
    }

    @Override // defpackage.e30
    public final float u() {
        return this.r;
    }

    @Override // defpackage.e30
    public final void v(rn rnVar, LayoutDirection layoutDirection, d30 d30Var, h2 h2Var) {
        yd ydVar = this.c;
        RecordingCanvas recordingCanvasBeginRecording = this.d.beginRecording();
        try {
            zd zdVar = this.b;
            p2 p2Var = zdVar.a;
            Canvas canvas = p2Var.a;
            p2Var.a = recordingCanvasBeginRecording;
            p7 p7Var = ydVar.e;
            p7Var.u(rnVar);
            p7Var.w(layoutDirection);
            p7Var.b = d30Var;
            p7Var.x(this.e);
            p7Var.t(p2Var);
            h2Var.g(ydVar);
            zdVar.a.a = canvas;
        } finally {
            this.d.endRecording();
        }
    }

    @Override // defpackage.e30
    public final long w() {
        return this.p;
    }

    @Override // defpackage.e30
    public final void x(long j) {
        this.o = j;
        this.d.setAmbientShadowColor(wi0.d0(j));
    }

    @Override // defpackage.e30
    public final float y() {
        return this.n;
    }

    @Override // defpackage.e30
    public final void z(Outline outline, long j) {
        this.d.setOutline(outline);
        this.g = outline != null;
        M();
    }
}
