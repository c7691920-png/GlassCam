package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class h30 implements e30 {
    public static final AtomicBoolean B = new AtomicBoolean(true);
    public jw0 A;
    public final zd b;
    public final yd c;
    public final RenderNode d;
    public long e;
    public Matrix f;
    public boolean g;
    public long h;
    public int i;
    public final int j;
    public float k;
    public boolean l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public long r;
    public long s;
    public float t;
    public float u;
    public float v;
    public float w;
    public boolean x;
    public boolean y;
    public boolean z;

    public h30(AndroidComposeView androidComposeView, zd zdVar, yd ydVar) {
        this.b = zdVar;
        this.c = ydVar;
        RenderNode renderNodeCreate = RenderNode.create("Compose", androidComposeView);
        this.d = renderNodeCreate;
        this.e = 0L;
        this.h = 0L;
        if (B.getAndSet(false)) {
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
                sw0 sw0Var = sw0.a;
                sw0Var.c(renderNodeCreate, sw0Var.a(renderNodeCreate));
                sw0Var.d(renderNodeCreate, sw0Var.b(renderNodeCreate));
            }
            qw0.a.a(renderNodeCreate);
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
        }
        renderNodeCreate.setClipToBounds(false);
        N(0);
        this.i = 0;
        this.j = 3;
        this.k = 1.0f;
        this.m = 1.0f;
        this.n = 1.0f;
        int i = sg.h;
        this.r = vi1.u();
        this.s = vi1.u();
        this.w = 8.0f;
    }

    @Override // defpackage.e30
    public final float A() {
        return this.n;
    }

    @Override // defpackage.e30
    public final float B() {
        return this.w;
    }

    @Override // defpackage.e30
    public final float C() {
        return this.v;
    }

    @Override // defpackage.e30
    public final int D() {
        return this.j;
    }

    @Override // defpackage.e30
    public final void E(long j) {
        if (wk0.D(j)) {
            this.l = true;
            this.d.setPivotX(z50.c(this.e) / 2.0f);
            this.d.setPivotY(z50.b(this.e) / 2.0f);
        } else {
            this.l = false;
            this.d.setPivotX(io0.d(j));
            this.d.setPivotY(io0.e(j));
        }
    }

    @Override // defpackage.e30
    public final long F() {
        return this.r;
    }

    @Override // defpackage.e30
    public final void G(long j, int i, int i2) {
        this.d.setLeftTopRightBottom(i, i2, z50.c(j) + i, z50.b(j) + i2);
        if (z50.a(this.e, j)) {
            return;
        }
        if (this.l) {
            this.d.setPivotX(z50.c(j) / 2.0f);
            this.d.setPivotY(z50.b(j) / 2.0f);
        }
        this.e = j;
    }

    @Override // defpackage.e30
    public final float H() {
        return this.o;
    }

    @Override // defpackage.e30
    public final void I(rd rdVar) {
        DisplayListCanvas displayListCanvasA = q2.a(rdVar);
        g60.t(displayListCanvasA, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        displayListCanvasA.drawRenderNode(this.d);
    }

    @Override // defpackage.e30
    public final void J(boolean z) {
        this.x = z;
        M();
    }

    @Override // defpackage.e30
    public final int K() {
        return this.i;
    }

    @Override // defpackage.e30
    public final float L() {
        return this.t;
    }

    public final void M() {
        boolean z = this.x;
        boolean z2 = false;
        boolean z3 = z && !this.g;
        if (z && this.g) {
            z2 = true;
        }
        if (z3 != this.y) {
            this.y = z3;
            this.d.setClipToBounds(z3);
        }
        if (z2 != this.z) {
            this.z = z2;
            this.d.setClipToOutline(z2);
        }
    }

    public final void N(int i) {
        RenderNode renderNode = this.d;
        if (g60.E(i, 1)) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint((Paint) null);
            renderNode.setHasOverlappingRendering(true);
        } else if (g60.E(i, 2)) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint((Paint) null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint((Paint) null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // defpackage.e30
    public final float a() {
        return this.k;
    }

    @Override // defpackage.e30
    public final void b(float f) {
        this.u = f;
        this.d.setRotationY(f);
    }

    @Override // defpackage.e30
    public final void c(float f) {
        this.o = f;
        this.d.setTranslationX(f);
    }

    @Override // defpackage.e30
    public final void d(float f) {
        this.k = f;
        this.d.setAlpha(f);
    }

    @Override // defpackage.e30
    public final void e(float f) {
        this.n = f;
        this.d.setScaleY(f);
    }

    @Override // defpackage.e30
    public final void f(int i) {
        this.i = i;
        if (g60.E(i, 1) || !hm.E(this.j, 3)) {
            N(1);
        } else {
            N(this.i);
        }
    }

    @Override // defpackage.e30
    public final void g(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.s = j;
            sw0.a.d(this.d, wi0.d0(j));
        }
    }

    @Override // defpackage.e30
    public final void h(float f) {
        this.v = f;
        this.d.setRotation(f);
    }

    @Override // defpackage.e30
    public final void i(float f) {
        this.p = f;
        this.d.setTranslationY(f);
    }

    @Override // defpackage.e30
    public final void j(float f) {
        this.w = f;
        this.d.setCameraDistance(-f);
    }

    @Override // defpackage.e30
    public final boolean k() {
        return this.d.isValid();
    }

    @Override // defpackage.e30
    public final void l(jw0 jw0Var) {
        this.A = jw0Var;
    }

    @Override // defpackage.e30
    public final void m(float f) {
        this.m = f;
        this.d.setScaleX(f);
    }

    @Override // defpackage.e30
    public final void n(float f) {
        this.t = f;
        this.d.setRotationX(f);
    }

    @Override // defpackage.e30
    public final void o() {
        qw0.a.a(this.d);
    }

    @Override // defpackage.e30
    public final float p() {
        return this.m;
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
        this.q = f;
        this.d.setElevation(f);
    }

    @Override // defpackage.e30
    public final float s() {
        return this.p;
    }

    @Override // defpackage.e30
    public final jw0 t() {
        return this.A;
    }

    @Override // defpackage.e30
    public final float u() {
        return this.u;
    }

    @Override // defpackage.e30
    public final void v(rn rnVar, LayoutDirection layoutDirection, d30 d30Var, h2 h2Var) {
        Canvas canvasStart = this.d.start(Math.max(z50.c(this.e), z50.c(this.h)), Math.max(z50.b(this.e), z50.b(this.h)));
        try {
            zd zdVar = this.b;
            Canvas canvasR = zdVar.a().r();
            zdVar.a().s(canvasStart);
            p2 p2VarA = zdVar.a();
            yd ydVar = this.c;
            long jI0 = wi0.i0(this.e);
            rn rnVarJ = ydVar.V().j();
            LayoutDirection layoutDirectionM = ydVar.V().m();
            rd rdVarH = ydVar.V().h();
            long jN = ydVar.V().n();
            d30 d30VarK = ydVar.V().k();
            p7 p7VarV = ydVar.V();
            p7VarV.u(rnVar);
            p7VarV.w(layoutDirection);
            p7VarV.t(p2VarA);
            p7VarV.x(jI0);
            p7VarV.v(d30Var);
            p2VarA.f();
            try {
                h2Var.g(ydVar);
                p2VarA.a();
                p7 p7VarV2 = ydVar.V();
                p7VarV2.u(rnVarJ);
                p7VarV2.w(layoutDirectionM);
                p7VarV2.t(rdVarH);
                p7VarV2.x(jN);
                p7VarV2.v(d30VarK);
                zdVar.a().s(canvasR);
                this.d.end(canvasStart);
            } catch (Throwable th) {
                p2VarA.a();
                p7 p7VarV3 = ydVar.V();
                p7VarV3.u(rnVarJ);
                p7VarV3.w(layoutDirectionM);
                p7VarV3.t(rdVarH);
                p7VarV3.x(jN);
                p7VarV3.v(d30VarK);
                throw th;
            }
        } catch (Throwable th2) {
            this.d.end(canvasStart);
            throw th2;
        }
    }

    @Override // defpackage.e30
    public final long w() {
        return this.s;
    }

    @Override // defpackage.e30
    public final void x(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.r = j;
            sw0.a.c(this.d, wi0.d0(j));
        }
    }

    @Override // defpackage.e30
    public final float y() {
        return this.q;
    }

    @Override // defpackage.e30
    public final void z(Outline outline, long j) {
        this.h = j;
        this.d.setOutline(outline);
        this.g = outline != null;
        M();
    }
}
