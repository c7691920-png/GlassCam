package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class mw0 implements co {
    public final RenderNode a = i30.e();

    @Override // defpackage.co
    public final int A() {
        return this.a.getLeft();
    }

    @Override // defpackage.co
    public final void B(boolean z) {
        this.a.setClipToOutline(z);
    }

    @Override // defpackage.co
    public final void C(int i) {
        RenderNode renderNode = this.a;
        if (yi0.l(i, 1)) {
            renderNode.setUseCompositingLayer(true, null);
            renderNode.setHasOverlappingRendering(true);
        } else if (yi0.l(i, 2)) {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // defpackage.co
    public final void D(float f) {
        this.a.setPivotX(f);
    }

    @Override // defpackage.co
    public final void E(boolean z) {
        this.a.setClipToBounds(z);
    }

    @Override // defpackage.co
    public final void F(Outline outline) {
        this.a.setOutline(outline);
    }

    @Override // defpackage.co
    public final void G(int i) {
        this.a.setSpotShadowColor(i);
    }

    @Override // defpackage.co
    public final boolean H(int i, int i2, int i3, int i4) {
        return this.a.setPosition(i, i2, i3, i4);
    }

    @Override // defpackage.co
    public final boolean I() {
        return this.a.setHasOverlappingRendering(true);
    }

    @Override // defpackage.co
    public final void J(Matrix matrix) {
        this.a.getMatrix(matrix);
    }

    @Override // defpackage.co
    public final float K() {
        return this.a.getElevation();
    }

    @Override // defpackage.co
    public final void L(int i) {
        this.a.setAmbientShadowColor(i);
    }

    @Override // defpackage.co
    public final float a() {
        return this.a.getAlpha();
    }

    @Override // defpackage.co
    public final void b(float f) {
        this.a.setRotationY(f);
    }

    @Override // defpackage.co
    public final void c(float f) {
        this.a.setTranslationX(f);
    }

    @Override // defpackage.co
    public final void d(float f) {
        this.a.setAlpha(f);
    }

    @Override // defpackage.co
    public final void e(float f) {
        this.a.setScaleY(f);
    }

    @Override // defpackage.co
    public final int f() {
        return this.a.getWidth();
    }

    @Override // defpackage.co
    public final int g() {
        return this.a.getHeight();
    }

    @Override // defpackage.co
    public final void h(float f) {
        this.a.setRotationZ(f);
    }

    @Override // defpackage.co
    public final void i(float f) {
        this.a.setTranslationY(f);
    }

    @Override // defpackage.co
    public final void j(float f) {
        this.a.setCameraDistance(f);
    }

    @Override // defpackage.co
    public final boolean k() {
        return this.a.hasDisplayList();
    }

    @Override // defpackage.co
    public final void l(jw0 jw0Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            nw0.a.a(this.a, jw0Var);
        }
    }

    @Override // defpackage.co
    public final void m(float f) {
        this.a.setScaleX(f);
    }

    @Override // defpackage.co
    public final void n(float f) {
        this.a.setRotationX(f);
    }

    @Override // defpackage.co
    public final void o() {
        this.a.discardDisplayList();
    }

    @Override // defpackage.co
    public final void p(zd zdVar, tr0 tr0Var, h2 h2Var) {
        RecordingCanvas recordingCanvasBeginRecording = this.a.beginRecording();
        p2 p2Var = zdVar.a;
        Canvas canvas = p2Var.a;
        p2Var.a = recordingCanvasBeginRecording;
        if (tr0Var != null) {
            p2Var.f();
            p2Var.k(tr0Var, 1);
        }
        h2Var.g(p2Var);
        if (tr0Var != null) {
            p2Var.a();
        }
        zdVar.a.a = canvas;
        this.a.endRecording();
    }

    @Override // defpackage.co
    public final void q(float f) {
        this.a.setPivotY(f);
    }

    @Override // defpackage.co
    public final void r(float f) {
        this.a.setElevation(f);
    }

    @Override // defpackage.co
    public final void s(int i) {
        this.a.offsetLeftAndRight(i);
    }

    @Override // defpackage.co
    public final int t() {
        return this.a.getBottom();
    }

    @Override // defpackage.co
    public final int u() {
        return this.a.getRight();
    }

    @Override // defpackage.co
    public final boolean v() {
        return this.a.getClipToOutline();
    }

    @Override // defpackage.co
    public final void w(int i) {
        this.a.offsetTopAndBottom(i);
    }

    @Override // defpackage.co
    public final boolean x() {
        return this.a.getClipToBounds();
    }

    @Override // defpackage.co
    public final void y(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // defpackage.co
    public final int z() {
        return this.a.getTop();
    }
}
