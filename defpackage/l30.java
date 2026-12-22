package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RenderEffect;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.ui.graphics.layer.ViewLayer;
import androidx.compose.ui.graphics.layer.view.DrawChildContainer;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class l30 implements e30 {
    public static final k30 B = new k30();
    public jw0 A;
    public final DrawChildContainer b;
    public final zd c;
    public final ViewLayer d;
    public final Resources e;
    public final Rect f;
    public int g;
    public int h;
    public long i;
    public boolean j;
    public boolean k;
    public boolean l;
    public final int m;
    public int n;
    public float o;
    public boolean p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public long v;
    public long w;
    public float x;
    public float y;
    public float z;

    public l30(DrawChildContainer drawChildContainer) {
        zd zdVar = new zd();
        yd ydVar = new yd();
        this.b = drawChildContainer;
        this.c = zdVar;
        ViewLayer viewLayer = new ViewLayer(drawChildContainer, zdVar, ydVar);
        this.d = viewLayer;
        this.e = drawChildContainer.getResources();
        this.f = new Rect();
        drawChildContainer.addView(viewLayer);
        viewLayer.setClipBounds(null);
        this.i = 0L;
        View.generateViewId();
        this.m = 3;
        this.n = 0;
        this.o = 1.0f;
        this.q = 1.0f;
        this.r = 1.0f;
        long j = sg.b;
        this.v = j;
        this.w = j;
    }

    @Override // defpackage.e30
    public final float A() {
        return this.r;
    }

    @Override // defpackage.e30
    public final float B() {
        return this.d.getCameraDistance() / this.e.getDisplayMetrics().densityDpi;
    }

    @Override // defpackage.e30
    public final float C() {
        return this.z;
    }

    @Override // defpackage.e30
    public final int D() {
        return this.m;
    }

    @Override // defpackage.e30
    public final void E(long j) {
        boolean zD = wk0.D(j);
        ViewLayer viewLayer = this.d;
        if (!zD) {
            this.p = false;
            viewLayer.setPivotX(io0.d(j));
            viewLayer.setPivotY(io0.e(j));
        } else {
            if (Build.VERSION.SDK_INT >= 28) {
                viewLayer.resetPivot();
                return;
            }
            this.p = true;
            viewLayer.setPivotX(((int) (this.i >> 32)) / 2.0f);
            viewLayer.setPivotY(((int) (this.i & 4294967295L)) / 2.0f);
        }
    }

    @Override // defpackage.e30
    public final long F() {
        return this.v;
    }

    @Override // defpackage.e30
    public final void G(long j, int i, int i2) {
        boolean zA = z50.a(this.i, j);
        ViewLayer viewLayer = this.d;
        if (zA) {
            int i3 = this.g;
            if (i3 != i) {
                viewLayer.offsetLeftAndRight(i - i3);
            }
            int i4 = this.h;
            if (i4 != i2) {
                viewLayer.offsetTopAndBottom(i2 - i4);
            }
        } else {
            if (N()) {
                this.j = true;
            }
            int i5 = (int) (j >> 32);
            int i6 = (int) (4294967295L & j);
            viewLayer.layout(i, i2, i + i5, i2 + i6);
            this.i = j;
            if (this.p) {
                viewLayer.setPivotX(i5 / 2.0f);
                viewLayer.setPivotY(i6 / 2.0f);
            }
        }
        this.g = i;
        this.h = i2;
    }

    @Override // defpackage.e30
    public final float H() {
        return this.s;
    }

    @Override // defpackage.e30
    public final void I(rd rdVar) {
        Rect rect;
        boolean z = this.j;
        ViewLayer viewLayer = this.d;
        if (z) {
            if (!N() || this.k) {
                rect = null;
            } else {
                rect = this.f;
                rect.left = 0;
                rect.top = 0;
                rect.right = viewLayer.getWidth();
                rect.bottom = viewLayer.getHeight();
            }
            viewLayer.setClipBounds(rect);
        }
        if (q2.a(rdVar).isHardwareAccelerated()) {
            this.b.a(rdVar, viewLayer, viewLayer.getDrawingTime());
        }
    }

    @Override // defpackage.e30
    public final void J(boolean z) {
        boolean z2 = false;
        this.l = z && !this.k;
        this.j = true;
        if (z && this.k) {
            z2 = true;
        }
        this.d.setClipToOutline(z2);
    }

    @Override // defpackage.e30
    public final int K() {
        return this.n;
    }

    @Override // defpackage.e30
    public final float L() {
        return this.x;
    }

    public final void M(int i) {
        boolean z = true;
        boolean zE = g60.E(i, 1);
        ViewLayer viewLayer = this.d;
        if (zE) {
            viewLayer.setLayerType(2, null);
        } else if (g60.E(i, 2)) {
            viewLayer.setLayerType(0, null);
            z = false;
        } else {
            viewLayer.setLayerType(0, null);
        }
        viewLayer.setCanUseCompositingLayer$ui_graphics_release(z);
    }

    public final boolean N() {
        return this.l || this.d.getClipToOutline();
    }

    @Override // defpackage.e30
    public final float a() {
        return this.o;
    }

    @Override // defpackage.e30
    public final void b(float f) {
        this.y = f;
        this.d.setRotationY(f);
    }

    @Override // defpackage.e30
    public final void c(float f) {
        this.s = f;
        this.d.setTranslationX(f);
    }

    @Override // defpackage.e30
    public final void d(float f) {
        this.o = f;
        this.d.setAlpha(f);
    }

    @Override // defpackage.e30
    public final void e(float f) {
        this.r = f;
        this.d.setScaleY(f);
    }

    @Override // defpackage.e30
    public final void f(int i) {
        this.n = i;
        if (g60.E(i, 1) || !hm.E(this.m, 3)) {
            M(1);
        } else {
            M(this.n);
        }
    }

    @Override // defpackage.e30
    public final void g(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.w = j;
            this.d.setOutlineSpotShadowColor(wi0.d0(j));
        }
    }

    @Override // defpackage.e30
    public final void h(float f) {
        this.z = f;
        this.d.setRotation(f);
    }

    @Override // defpackage.e30
    public final void i(float f) {
        this.t = f;
        this.d.setTranslationY(f);
    }

    @Override // defpackage.e30
    public final void j(float f) {
        this.d.setCameraDistance(f * this.e.getDisplayMetrics().densityDpi);
    }

    @Override // defpackage.e30
    public final void l(jw0 jw0Var) {
        RenderEffect renderEffect;
        this.A = jw0Var;
        if (Build.VERSION.SDK_INT >= 31) {
            if (jw0Var != null) {
                renderEffect = jw0Var.a;
                if (renderEffect == null) {
                    renderEffect = ((k5) jw0Var).b;
                    jw0Var.a = renderEffect;
                }
            } else {
                renderEffect = null;
            }
            this.d.setRenderEffect(renderEffect);
        }
    }

    @Override // defpackage.e30
    public final void m(float f) {
        this.q = f;
        this.d.setScaleX(f);
    }

    @Override // defpackage.e30
    public final void n(float f) {
        this.x = f;
        this.d.setRotationX(f);
    }

    @Override // defpackage.e30
    public final void o() {
        this.b.removeViewInLayout(this.d);
    }

    @Override // defpackage.e30
    public final float p() {
        return this.q;
    }

    @Override // defpackage.e30
    public final Matrix q() {
        return this.d.getMatrix();
    }

    @Override // defpackage.e30
    public final void r(float f) {
        this.u = f;
        this.d.setElevation(f);
    }

    @Override // defpackage.e30
    public final float s() {
        return this.t;
    }

    @Override // defpackage.e30
    public final jw0 t() {
        return this.A;
    }

    @Override // defpackage.e30
    public final float u() {
        return this.y;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.e30
    public final void v(rn rnVar, LayoutDirection layoutDirection, d30 d30Var, h2 h2Var) {
        ViewLayer viewLayer = this.d;
        ViewParent parent = viewLayer.getParent();
        DrawChildContainer drawChildContainer = this.b;
        if (parent == null) {
            drawChildContainer.addView(viewLayer);
        }
        viewLayer.setDrawParams(rnVar, layoutDirection, d30Var, h2Var);
        if (viewLayer.isAttachedToWindow()) {
            viewLayer.setVisibility(4);
            viewLayer.setVisibility(0);
            try {
                zd zdVar = this.c;
                k30 k30Var = B;
                p2 p2Var = zdVar.a;
                Canvas canvas = p2Var.a;
                p2Var.a = k30Var;
                drawChildContainer.a(p2Var, viewLayer, viewLayer.getDrawingTime());
                zdVar.a.a = canvas;
            } catch (Throwable unused) {
            }
        }
    }

    @Override // defpackage.e30
    public final long w() {
        return this.w;
    }

    @Override // defpackage.e30
    public final void x(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.v = j;
            this.d.setOutlineAmbientShadowColor(wi0.d0(j));
        }
    }

    @Override // defpackage.e30
    public final float y() {
        return this.u;
    }

    @Override // defpackage.e30
    public final void z(Outline outline, long j) {
        ViewLayer viewLayer = this.d;
        viewLayer.h = outline;
        viewLayer.invalidateOutline();
        if (N() && outline != null) {
            viewLayer.setClipToOutline(true);
            if (this.l) {
                this.l = false;
                this.j = true;
            }
        }
        this.k = outline != null;
    }
}
