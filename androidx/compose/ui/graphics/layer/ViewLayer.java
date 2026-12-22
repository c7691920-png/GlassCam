package androidx.compose.ui.graphics.layer;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;
import androidx.compose.ui.graphics.layer.view.DrawChildContainer;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.d30;
import defpackage.e30;
import defpackage.ex;
import defpackage.f60;
import defpackage.fd0;
import defpackage.go0;
import defpackage.i1;
import defpackage.p2;
import defpackage.p7;
import defpackage.rd;
import defpackage.rn;
import defpackage.yd;
import defpackage.zd;

/* JADX INFO: loaded from: classes.dex */
public final class ViewLayer extends View {
    public static final fd0 n = new fd0(1);
    public final DrawChildContainer d;
    public final zd e;
    public final yd f;
    public boolean g;
    public Outline h;
    public boolean i;
    public rn j;
    public LayoutDirection k;
    public ex l;
    public d30 m;

    public ViewLayer(DrawChildContainer drawChildContainer, zd zdVar, yd ydVar) {
        super(drawChildContainer.getContext());
        this.d = drawChildContainer;
        this.e = zdVar;
        this.f = ydVar;
        setOutlineProvider(n);
        this.i = true;
        this.j = f60.j;
        this.k = LayoutDirection.d;
        e30.a.getClass();
        this.l = i1.I;
        setWillNotDraw(false);
        setClipBounds(null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zd zdVar = this.e;
        p2 p2Var = zdVar.a;
        Canvas canvas2 = p2Var.a;
        p2Var.a = canvas;
        rn rnVar = this.j;
        LayoutDirection layoutDirection = this.k;
        long jA = go0.a(getWidth(), getHeight());
        d30 d30Var = this.m;
        ex exVar = this.l;
        yd ydVar = this.f;
        rn rnVarJ = ydVar.V().j();
        LayoutDirection layoutDirectionM = ydVar.V().m();
        rd rdVarH = ydVar.V().h();
        long jN = ydVar.V().n();
        d30 d30Var2 = (d30) ydVar.V().b;
        p7 p7VarV = ydVar.V();
        p7VarV.u(rnVar);
        p7VarV.w(layoutDirection);
        p7VarV.t(p2Var);
        p7VarV.x(jA);
        p7VarV.b = d30Var;
        p2Var.f();
        try {
            exVar.g(ydVar);
            p2Var.a();
            p7 p7VarV2 = ydVar.V();
            p7VarV2.u(rnVarJ);
            p7VarV2.w(layoutDirectionM);
            p7VarV2.t(rdVarH);
            p7VarV2.x(jN);
            p7VarV2.b = d30Var2;
            zdVar.a.a = canvas2;
            this.g = false;
        } catch (Throwable th) {
            p2Var.a();
            p7 p7VarV3 = ydVar.V();
            p7VarV3.u(rnVarJ);
            p7VarV3.w(layoutDirectionM);
            p7VarV3.t(rdVarH);
            p7VarV3.x(jN);
            p7VarV3.b = d30Var2;
            throw th;
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    public final boolean getCanUseCompositingLayer$ui_graphics_release() {
        return this.i;
    }

    public final zd getCanvasHolder() {
        return this.e;
    }

    public final View getOwnerView() {
        return this.d;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.i;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.g) {
            return;
        }
        this.g = true;
        super.invalidate();
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final void setCanUseCompositingLayer$ui_graphics_release(boolean z) {
        if (this.i != z) {
            this.i = z;
            invalidate();
        }
    }

    public final void setDrawParams(rn rnVar, LayoutDirection layoutDirection, d30 d30Var, ex exVar) {
        this.j = rnVar;
        this.k = layoutDirection;
        this.l = exVar;
        this.m = d30Var;
    }

    public final void setInvalidated(boolean z) {
        this.g = z;
    }
}
