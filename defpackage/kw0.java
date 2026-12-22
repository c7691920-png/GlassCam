package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: loaded from: classes.dex */
public final class kw0 implements co {
    public static boolean g = true;
    public final RenderNode a;
    public int b;
    public int c;
    public int d;
    public int e;
    public boolean f;

    public kw0(AndroidComposeView androidComposeView) {
        RenderNode renderNodeCreate = RenderNode.create("Compose", androidComposeView);
        this.a = renderNodeCreate;
        if (g) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            if (Build.VERSION.SDK_INT >= 28) {
                rw0 rw0Var = rw0.a;
                rw0Var.c(renderNodeCreate, rw0Var.a(renderNodeCreate));
                rw0Var.d(renderNodeCreate, rw0Var.b(renderNodeCreate));
            }
            pw0.a.a(renderNodeCreate);
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
            g = false;
        }
    }

    @Override // defpackage.co
    public final int A() {
        return this.b;
    }

    @Override // defpackage.co
    public final void B(boolean z) {
        this.a.setClipToOutline(z);
    }

    @Override // defpackage.co
    public final void C(int i) {
        if (yi0.l(i, 1)) {
            this.a.setLayerType(2);
            this.a.setHasOverlappingRendering(true);
        } else if (yi0.l(i, 2)) {
            this.a.setLayerType(0);
            this.a.setHasOverlappingRendering(false);
        } else {
            this.a.setLayerType(0);
            this.a.setHasOverlappingRendering(true);
        }
    }

    @Override // defpackage.co
    public final void D(float f) {
        this.a.setPivotX(f);
    }

    @Override // defpackage.co
    public final void E(boolean z) {
        this.f = z;
        this.a.setClipToBounds(z);
    }

    @Override // defpackage.co
    public final void F(Outline outline) {
        this.a.setOutline(outline);
    }

    @Override // defpackage.co
    public final void G(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            rw0.a.d(this.a, i);
        }
    }

    @Override // defpackage.co
    public final boolean H(int i, int i2, int i3, int i4) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        return this.a.setLeftTopRightBottom(i, i2, i3, i4);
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
        if (Build.VERSION.SDK_INT >= 28) {
            rw0.a.c(this.a, i);
        }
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
        return this.d - this.b;
    }

    @Override // defpackage.co
    public final int g() {
        return this.e - this.c;
    }

    @Override // defpackage.co
    public final void h(float f) {
        this.a.setRotation(f);
    }

    @Override // defpackage.co
    public final void i(float f) {
        this.a.setTranslationY(f);
    }

    @Override // defpackage.co
    public final void j(float f) {
        this.a.setCameraDistance(-f);
    }

    @Override // defpackage.co
    public final boolean k() {
        return this.a.isValid();
    }

    @Override // defpackage.co
    public final void l(jw0 jw0Var) {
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
        pw0.a.a(this.a);
    }

    @Override // defpackage.co
    public final void p(zd zdVar, tr0 tr0Var, h2 h2Var) {
        DisplayListCanvas displayListCanvasStart = this.a.start(f(), g());
        Canvas canvasR = zdVar.a().r();
        zdVar.a().s((Canvas) displayListCanvasStart);
        p2 p2VarA = zdVar.a();
        if (tr0Var != null) {
            p2VarA.f();
            p2VarA.k(tr0Var, 1);
        }
        h2Var.g(p2VarA);
        if (tr0Var != null) {
            p2VarA.a();
        }
        zdVar.a().s(canvasR);
        this.a.end(displayListCanvasStart);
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
        this.b += i;
        this.d += i;
        this.a.offsetLeftAndRight(i);
    }

    @Override // defpackage.co
    public final int t() {
        return this.e;
    }

    @Override // defpackage.co
    public final int u() {
        return this.d;
    }

    @Override // defpackage.co
    public final boolean v() {
        return this.a.getClipToOutline();
    }

    @Override // defpackage.co
    public final void w(int i) {
        this.c += i;
        this.e += i;
        this.a.offsetTopAndBottom(i);
    }

    @Override // defpackage.co
    public final boolean x() {
        return this.f;
    }

    @Override // defpackage.co
    public final void y(Canvas canvas) {
        ((DisplayListCanvas) canvas).drawRenderNode(this.a);
    }

    @Override // defpackage.co
    public final int z() {
        return this.c;
    }
}
