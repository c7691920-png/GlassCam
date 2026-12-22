package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import defpackage.b;
import defpackage.d30;
import defpackage.eg1;
import defpackage.eo0;
import defpackage.f60;
import defpackage.fd0;
import defpackage.fg1;
import defpackage.g60;
import defpackage.gg1;
import defpackage.gx0;
import defpackage.io0;
import defpackage.it0;
import defpackage.n;
import defpackage.oq0;
import defpackage.p2;
import defpackage.pq0;
import defpackage.rc1;
import defpackage.rd;
import defpackage.tr0;
import defpackage.uq0;
import defpackage.w70;
import defpackage.wi0;
import defpackage.wz0;
import defpackage.yi0;
import defpackage.zd;
import defpackage.zl0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class ViewLayer extends View implements uq0 {
    public static final fd0 s = new fd0(2);
    public static Method t;
    public static Field u;
    public static boolean v;
    public static boolean w;
    public final AndroidComposeView d;
    public final DrawChildContainer e;
    public n f;
    public b g;
    public final pq0 h;
    public boolean i;
    public Rect j;
    public boolean k;
    public boolean l;
    public final zd m;
    public final w70 n;
    public long o;
    public boolean p;
    public final long q;
    public int r;

    public ViewLayer(AndroidComposeView androidComposeView, DrawChildContainer drawChildContainer, n nVar, b bVar) {
        super(androidComposeView.getContext());
        this.d = androidComposeView;
        this.e = drawChildContainer;
        this.f = nVar;
        this.g = bVar;
        this.h = new pq0();
        this.m = new zd();
        this.n = new w70(wz0.I);
        this.o = rc1.a;
        this.p = true;
        setWillNotDraw(false);
        drawChildContainer.addView(this);
        this.q = View.generateViewId();
    }

    @Override // defpackage.uq0
    public final void a(rd rdVar, d30 d30Var) {
        boolean z = getElevation() > 0.0f;
        this.l = z;
        if (z) {
            rdVar.m();
        }
        this.e.a(rdVar, this, getDrawingTime());
        if (this.l) {
            rdVar.h();
        }
    }

    @Override // defpackage.uq0
    public final void b(gx0 gx0Var) {
        b bVar;
        int i = gx0Var.d | this.r;
        if ((i & 4096) != 0) {
            long j = gx0Var.q;
            this.o = j;
            setPivotX(rc1.a(j) * getWidth());
            setPivotY(rc1.b(this.o) * getHeight());
        }
        if ((i & 1) != 0) {
            setScaleX(gx0Var.e);
        }
        if ((i & 2) != 0) {
            setScaleY(gx0Var.f);
        }
        if ((i & 4) != 0) {
            setAlpha(gx0Var.g);
        }
        if ((i & 8) != 0) {
            setTranslationX(gx0Var.h);
        }
        if ((i & 16) != 0) {
            setTranslationY(gx0Var.i);
        }
        if ((i & 32) != 0) {
            setElevation(gx0Var.j);
        }
        if ((i & 1024) != 0) {
            setRotation(gx0Var.o);
        }
        if ((i & 256) != 0) {
            setRotationX(gx0Var.m);
        }
        if ((i & 512) != 0) {
            setRotationY(gx0Var.n);
        }
        if ((i & 2048) != 0) {
            setCameraDistancePx(gx0Var.p);
        }
        boolean z = true;
        boolean z2 = k() != null;
        boolean z3 = gx0Var.s;
        it0 it0Var = yi0.f;
        boolean z4 = z3 && gx0Var.r != it0Var;
        if ((i & 24576) != 0) {
            this.i = z3 && gx0Var.r == it0Var;
            l();
            setClipToOutline(z4);
        }
        boolean zC = this.h.c(gx0Var.y, gx0Var.g, z4, gx0Var.j, gx0Var.u);
        pq0 pq0Var = this.h;
        if (pq0Var.f) {
            setOutlineProvider(pq0Var.b() != null ? s : null);
        }
        boolean z5 = k() != null;
        if (z2 != z5 || (z5 && zC)) {
            invalidate();
        }
        if (!this.l && getElevation() > 0.0f && (bVar = this.g) != null) {
            bVar.a();
        }
        if ((i & 7963) != 0) {
            this.n.c();
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            int i3 = i & 64;
            fg1 fg1Var = fg1.a;
            if (i3 != 0) {
                fg1Var.a(this, wi0.d0(gx0Var.k));
            }
            if ((i & 128) != 0) {
                fg1Var.b(this, wi0.d0(gx0Var.l));
            }
        }
        if (i2 >= 31 && (131072 & i) != 0) {
            gg1.a.a(this, gx0Var.x);
        }
        if ((i & 32768) != 0) {
            int i4 = gx0Var.t;
            if (yi0.l(i4, 1)) {
                setLayerType(2, null);
            } else if (yi0.l(i4, 2)) {
                setLayerType(0, null);
                z = false;
            } else {
                setLayerType(0, null);
            }
            this.p = z;
        }
        this.r = gx0Var.d;
    }

    @Override // defpackage.uq0
    public final void c(n nVar, b bVar) {
        this.e.addView(this);
        this.i = false;
        this.l = false;
        this.o = rc1.a;
        this.f = nVar;
        this.g = bVar;
    }

    @Override // defpackage.uq0
    public final void d() {
        m(false);
        AndroidComposeView androidComposeView = this.d;
        androidComposeView.C = true;
        this.f = null;
        this.g = null;
        androidComposeView.C(this);
        this.e.removeViewInLayout(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        zd zdVar = this.m;
        p2 p2Var = zdVar.a;
        Canvas canvas2 = p2Var.a;
        p2Var.a = canvas;
        if (k() == null && canvas.isHardwareAccelerated()) {
            z = false;
        } else {
            p2Var.f();
            this.h.a(p2Var);
            z = true;
        }
        n nVar = this.f;
        if (nVar != null) {
            nVar.f(p2Var, null);
        }
        if (z) {
            p2Var.a();
        }
        zdVar.a.a = canvas2;
        m(false);
    }

    @Override // defpackage.uq0
    public final long e(long j, boolean z) {
        w70 w70Var = this.n;
        if (!z) {
            return f60.w(j, w70Var.b(this));
        }
        float[] fArrA = w70Var.a(this);
        if (fArrA != null) {
            return f60.w(j, fArrA);
        }
        return 9187343241974906880L;
    }

    @Override // defpackage.uq0
    public final void f(long j) {
        int i = (int) (j >> 32);
        int left = getLeft();
        w70 w70Var = this.n;
        if (i != left) {
            offsetLeftAndRight(i - getLeft());
            w70Var.c();
        }
        int i2 = (int) (j & 4294967295L);
        if (i2 != getTop()) {
            offsetTopAndBottom(i2 - getTop());
            w70Var.c();
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // defpackage.uq0
    public final void g() {
        if (!this.k || w) {
            return;
        }
        eo0.p(this);
        m(false);
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    public final DrawChildContainer getContainer() {
        return this.e;
    }

    public long getLayerId() {
        return this.q;
    }

    public final AndroidComposeView getOwnerView() {
        return this.d;
    }

    public long getOwnerViewId() {
        if (Build.VERSION.SDK_INT >= 29) {
            return eg1.a(this.d);
        }
        return -1L;
    }

    @Override // defpackage.uq0
    public final void h(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        if (i == getWidth() && i2 == getHeight()) {
            return;
        }
        setPivotX(rc1.a(this.o) * i);
        setPivotY(rc1.b(this.o) * i2);
        setOutlineProvider(this.h.b() != null ? s : null);
        layout(getLeft(), getTop(), getLeft() + i, getTop() + i2);
        l();
        this.n.c();
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.p;
    }

    @Override // defpackage.uq0
    public final void i(zl0 zl0Var, boolean z) {
        w70 w70Var = this.n;
        if (!z) {
            f60.x(w70Var.b(this), zl0Var);
            return;
        }
        float[] fArrA = w70Var.a(this);
        if (fArrA != null) {
            f60.x(fArrA, zl0Var);
            return;
        }
        zl0Var.a = 0.0f;
        zl0Var.b = 0.0f;
        zl0Var.c = 0.0f;
        zl0Var.d = 0.0f;
    }

    @Override // android.view.View, defpackage.uq0
    public final void invalidate() {
        if (this.k) {
            return;
        }
        m(true);
        super.invalidate();
        this.d.invalidate();
    }

    @Override // defpackage.uq0
    public final boolean j(long j) {
        oq0 oq0Var;
        float fD = io0.d(j);
        float fE = io0.e(j);
        if (this.i) {
            return 0.0f <= fD && fD < ((float) getWidth()) && 0.0f <= fE && fE < ((float) getHeight());
        }
        if (!getClipToOutline()) {
            return true;
        }
        pq0 pq0Var = this.h;
        if (pq0Var.m && (oq0Var = pq0Var.c) != null) {
            return eo0.j(oq0Var, io0.d(j), io0.e(j), null, null);
        }
        return true;
    }

    public final tr0 k() {
        if (getClipToOutline()) {
            pq0 pq0Var = this.h;
            if (pq0Var.g) {
                pq0Var.d();
                return pq0Var.e;
            }
        }
        return null;
    }

    public final void l() {
        Rect rect;
        if (this.i) {
            Rect rect2 = this.j;
            if (rect2 == null) {
                this.j = new Rect(0, 0, getWidth(), getHeight());
            } else {
                g60.s(rect2);
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.j;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    public final void m(boolean z) {
        if (z != this.k) {
            this.k = z;
            this.d.u(this, z);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final void setCameraDistancePx(float f) {
        setCameraDistance(f * getResources().getDisplayMetrics().densityDpi);
    }
}
