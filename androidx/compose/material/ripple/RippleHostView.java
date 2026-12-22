package androidx.compose.material.ripple;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.animation.AnimationUtils;
import defpackage.cx;
import defpackage.g41;
import defpackage.g60;
import defpackage.io0;
import defpackage.ju0;
import defpackage.ne1;
import defpackage.oe1;
import defpackage.s70;
import defpackage.sg;
import defpackage.vn0;
import defpackage.wi0;
import defpackage.x1;
import defpackage.yi0;

/* JADX INFO: loaded from: classes.dex */
public final class RippleHostView extends View {
    public static final int[] i = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] j = new int[0];
    public oe1 d;
    public Boolean e;
    public Long f;
    public x1 g;
    public s70 h;

    public RippleHostView(Context context) {
        super(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(ju0 ju0Var, boolean z, long j2, int i2, long j3, float f, cx cxVar) {
        if (this.d == null || !Boolean.valueOf(z).equals(this.e)) {
            oe1 oe1Var = new oe1(z);
            setBackground(oe1Var);
            this.d = oe1Var;
            this.e = Boolean.valueOf(z);
        }
        oe1 oe1Var2 = this.d;
        g60.s(oe1Var2);
        this.h = (s70) cxVar;
        Integer num = oe1Var2.f;
        if (num == null || num.intValue() != i2) {
            oe1Var2.f = Integer.valueOf(i2);
            ne1.a.a(oe1Var2, i2);
        }
        m0setRippleProperties07v42R4(j2, j3, f);
        if (z) {
            oe1Var2.setHotspot(io0.d(ju0Var.a), io0.e(ju0Var.a));
        } else {
            oe1Var2.setHotspot(oe1Var2.getBounds().centerX(), oe1Var2.getBounds().centerY());
        }
        c(true);
    }

    public final void b() {
        this.h = null;
        x1 x1Var = this.g;
        if (x1Var != null) {
            removeCallbacks(x1Var);
            x1 x1Var2 = this.g;
            g60.s(x1Var2);
            x1Var2.run();
        } else {
            oe1 oe1Var = this.d;
            if (oe1Var != null) {
                oe1Var.setState(j);
            }
        }
        oe1 oe1Var2 = this.d;
        if (oe1Var2 == null) {
            return;
        }
        oe1Var2.setVisible(false, false);
        unscheduleDrawable(oe1Var2);
    }

    public final void c(boolean z) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.g;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l = this.f;
        long jLongValue = jCurrentAnimationTimeMillis - (l != null ? l.longValue() : 0L);
        if (z || jLongValue >= 5) {
            int[] iArr = z ? i : j;
            oe1 oe1Var = this.d;
            if (oe1Var != null) {
                oe1Var.setState(iArr);
            }
        } else {
            x1 x1Var = new x1(26, this);
            this.g = x1Var;
            postDelayed(x1Var, 50L);
        }
        this.f = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [cx, s70] */
    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        ?? r1 = this.h;
        if (r1 != 0) {
            r1.a();
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }

    /* JADX INFO: renamed from: setRippleProperties-07v42R4, reason: not valid java name */
    public final void m0setRippleProperties07v42R4(long j2, long j3, float f) {
        oe1 oe1Var = this.d;
        if (oe1Var == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28) {
            f *= 2;
        }
        long jB = sg.b(vn0.k(f, 1.0f), j3);
        sg sgVar = oe1Var.e;
        if (!(sgVar == null ? false : sg.c(sgVar.a, jB))) {
            oe1Var.e = new sg(jB);
            oe1Var.setColor(ColorStateList.valueOf(wi0.d0(jB)));
        }
        Rect rect = new Rect(0, 0, yi0.C(g41.d(j2)), yi0.C(g41.b(j2)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        oe1Var.setBounds(rect);
    }
}
