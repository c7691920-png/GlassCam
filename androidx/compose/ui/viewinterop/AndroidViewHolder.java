package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import defpackage.a6;
import defpackage.b6;
import defpackage.c6;
import defpackage.cj;
import defpackage.cx;
import defpackage.d6;
import defpackage.dn0;
import defpackage.en0;
import defpackage.ex;
import defpackage.f4;
import defpackage.g60;
import defpackage.go0;
import defpackage.h2;
import defpackage.hn0;
import defpackage.i1;
import defpackage.io0;
import defpackage.j8;
import defpackage.ji1;
import defpackage.k2;
import defpackage.l80;
import defpackage.lm0;
import defpackage.mk0;
import defpackage.mn0;
import defpackage.nn0;
import defpackage.o61;
import defpackage.p61;
import defpackage.pk0;
import defpackage.rb0;
import defpackage.rn;
import defpackage.s70;
import defpackage.st0;
import defpackage.sz0;
import defpackage.t1;
import defpackage.ul0;
import defpackage.vj;
import defpackage.vn0;
import defpackage.vq0;
import defpackage.wk0;
import defpackage.wq0;
import defpackage.x1;
import defpackage.x5;
import defpackage.y5;
import defpackage.yi0;
import defpackage.yw0;
import defpackage.z5;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public class AndroidViewHolder extends ViewGroup implements mn0, cj, wq0 {
    public static final /* synthetic */ int z = 0;
    public final dn0 d;
    public final View e;
    public final vq0 f;
    public s70 g;
    public boolean h;
    public s70 i;
    public s70 j;
    public pk0 k;
    public ex l;
    public rn m;
    public ex n;
    public rb0 o;
    public sz0 p;
    public final d6 q;
    public final d6 r;
    public ex s;
    public final int[] t;
    public int u;
    public int v;
    public final nn0 w;
    public boolean x;
    public final l80 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidViewHolder(Context context, vj vjVar, int i, dn0 dn0Var, View view, vq0 vq0Var) {
        super(context);
        int i2 = 3;
        int i3 = 1;
        int i4 = 0;
        this.d = dn0Var;
        this.e = view;
        this.f = vq0Var;
        if (vjVar != null) {
            LinkedHashMap linkedHashMap = ji1.a;
            setTag(2131034150, vjVar);
        }
        setSaveFromParentEnabled(false);
        addView(view);
        this.g = t1.p;
        this.i = t1.o;
        this.j = t1.n;
        this.k = mk0.a;
        this.m = yi0.b();
        ViewFactoryHolder viewFactoryHolder = (ViewFactoryHolder) this;
        this.q = new d6(viewFactoryHolder, i3);
        this.r = new d6(viewFactoryHolder, i4);
        this.t = new int[2];
        this.u = Integer.MIN_VALUE;
        this.v = Integer.MIN_VALUE;
        this.w = new nn0();
        l80 l80Var = new l80(3, 0, false);
        l80Var.m = viewFactoryHolder;
        pk0 pk0VarH = androidx.compose.ui.input.nestedscroll.a.a(dn0Var).h(new AppendedSemanticsElement(i1.n, true));
        st0 st0Var = new st0();
        st0Var.a = new y5(viewFactoryHolder, i3);
        yw0 yw0Var = new yw0();
        yw0 yw0Var2 = st0Var.b;
        if (yw0Var2 != null) {
            yw0Var2.d = null;
        }
        st0Var.b = yw0Var;
        yw0Var.d = st0Var;
        setOnRequestDisallowInterceptTouchEvent$ui_release(yw0Var);
        pk0 pk0VarC = androidx.compose.ui.layout.a.c(androidx.compose.ui.draw.a.a(pk0VarH.h(st0Var), new a6(viewFactoryHolder, l80Var, viewFactoryHolder)), new x5(viewFactoryHolder, l80Var, 2));
        l80Var.X(this.k.h(pk0VarC));
        this.l = new f4(5, l80Var, pk0VarC);
        l80Var.U(this.m);
        this.n = new h2(i2, l80Var);
        l80Var.I = new x5(viewFactoryHolder, l80Var, 0);
        l80Var.J = new y5(viewFactoryHolder, i4);
        l80Var.W(new z5(viewFactoryHolder, l80Var));
        this.y = l80Var;
    }

    public static final int j(ViewFactoryHolder viewFactoryHolder, int i, int i2, int i3) {
        if (i3 >= 0 || i == i2) {
            return View.MeasureSpec.makeMeasureSpec(vn0.n(i3, i, i2), 1073741824);
        }
        if (i3 != -2 || i2 == Integer.MAX_VALUE) {
            return (i3 != -1 || i2 == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
        }
        return View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
    }

    @Override // defpackage.wq0
    public final boolean M() {
        return isAttachedToWindow();
    }

    @Override // defpackage.mn0
    public final void a(View view, View view2, int i, int i2) {
        nn0 nn0Var = this.w;
        if (i2 == 1) {
            nn0Var.b = i;
        } else {
            nn0Var.a = i;
        }
    }

    @Override // defpackage.mn0
    public final void b(View view, int i) {
        nn0 nn0Var = this.w;
        if (i == 1) {
            nn0Var.b = 0;
        } else {
            nn0Var.a = 0;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [cx, s70] */
    @Override // defpackage.cj
    public final void c() {
        this.i.a();
        removeAllViewsInLayout();
    }

    @Override // defpackage.mn0
    public final void d(int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (this.e.isNestedScrollingEnabled()) {
            float f = -1;
            long jA = wk0.a(i * f, i2 * f);
            long jA2 = wk0.a(i3 * f, i4 * f);
            int i6 = i5 == 0 ? 1 : 2;
            hn0 hn0Var = this.d.a;
            hn0 hn0Var2 = null;
            if (hn0Var != null && hn0Var.p) {
                hn0Var2 = (hn0) go0.d(hn0Var);
            }
            hn0 hn0Var3 = hn0Var2;
            long jG = hn0Var3 != null ? hn0Var3.G(jA, jA2, i6) : 0L;
            iArr[0] = en0.f(io0.d(jG));
            iArr[1] = en0.f(io0.e(jG));
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [cx, s70] */
    @Override // defpackage.cj
    public final void e() {
        View view = this.e;
        if (view.getParent() != this) {
            addView(view);
        } else {
            this.i.a();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [cx, s70] */
    @Override // defpackage.cj
    public final void f() {
        this.j.a();
    }

    @Override // defpackage.mn0
    public final void g(int i, int i2, int i3, int i4, int i5) {
        if (this.e.isNestedScrollingEnabled()) {
            float f = -1;
            long jA = wk0.a(i * f, i2 * f);
            long jA2 = wk0.a(i3 * f, i4 * f);
            int i6 = i5 == 0 ? 1 : 2;
            hn0 hn0Var = this.d.a;
            hn0 hn0Var2 = null;
            if (hn0Var != null && hn0Var.p) {
                hn0Var2 = (hn0) go0.d(hn0Var);
            }
            hn0 hn0Var3 = hn0Var2;
            if (hn0Var3 != null) {
                hn0Var3.G(jA, jA2, i6);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        int[] iArr = this.t;
        getLocationInWindow(iArr);
        int i = iArr[0];
        region.op(i, iArr[1], getWidth() + i, getHeight() + iArr[1], Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final rn getDensity() {
        return this.m;
    }

    public final View getInteropView() {
        return this.e;
    }

    public final l80 getLayoutNode() {
        return this.y;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final rb0 getLifecycleOwner() {
        return this.o;
    }

    public final pk0 getModifier() {
        return this.k;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        nn0 nn0Var = this.w;
        return nn0Var.b | nn0Var.a;
    }

    public final ex getOnDensityChanged$ui_release() {
        return this.n;
    }

    public final ex getOnModifierChanged$ui_release() {
        return this.l;
    }

    public final ex getOnRequestDisallowInterceptTouchEvent$ui_release() {
        return this.s;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [cx, s70] */
    public final cx getRelease() {
        return this.j;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [cx, s70] */
    public final cx getReset() {
        return this.i;
    }

    public final sz0 getSavedStateRegistryOwner() {
        return this.p;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [cx, s70] */
    public final cx getUpdate() {
        return this.g;
    }

    public final View getView() {
        return this.e;
    }

    @Override // defpackage.mn0
    public final boolean h(int i) {
        return ((i & 2) == 0 && (i & 1) == 0) ? false : true;
    }

    @Override // defpackage.mn0
    public final void i(int i, int i2, int i3, int[] iArr) {
        if (this.e.isNestedScrollingEnabled()) {
            float f = -1;
            long jA = wk0.a(i * f, i2 * f);
            int i4 = i3 == 0 ? 1 : 2;
            hn0 hn0Var = this.d.a;
            hn0 hn0Var2 = null;
            if (hn0Var != null && hn0Var.p) {
                hn0Var2 = (hn0) go0.d(hn0Var);
            }
            long jO = hn0Var2 != null ? hn0Var2.o(jA, i4) : 0L;
            iArr[0] = en0.f(io0.d(jO));
            iArr[1] = en0.f(io0.e(jO));
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        if (!this.x) {
            this.y.y();
            return null;
        }
        this.e.postOnAnimation(new x1(5, this.r));
        return null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.e.isNestedScrollingEnabled();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.q.a();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (!this.x) {
            this.y.y();
            return;
        }
        this.e.postOnAnimation(new x1(5, this.r));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e  */
    /* JADX WARN: Code duplicated, block: B:23:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x007d A[Catch: all -> 0x009b, LOOP:1: B:14:0x003d->B:24:0x007d, LOOP_END, TryCatch #0 {all -> 0x009b, blocks: (B:6:0x0016, B:8:0x001e, B:25:0x0082, B:30:0x008d, B:35:0x009d, B:32:0x0092, B:11:0x0031, B:14:0x003d, B:16:0x0052, B:18:0x005e, B:20:0x0068, B:21:0x0075, B:24:0x007d, B:36:0x00a1), top: B:43:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0082 A[EDGE_INSN: B:50:0x0082->B:25:0x0082 BREAK  A[LOOP:1: B:14:0x003d->B:24:0x007d], SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        int i;
        super.onDetachedFromWindow();
        if (!isAttachedToWindow()) {
            g60.Z("Expected AndroidViewHolder to be attached when observing reads.");
            throw null;
        }
        p61 p61Var = this.f.getSnapshotObserver().a;
        synchronized (p61Var.f) {
            try {
                lm0 lm0Var = p61Var.f;
                int i2 = lm0Var.f;
                int i3 = 0;
                int i4 = 0;
                while (i3 < i2) {
                    o61 o61Var = (o61) lm0Var.d[i3];
                    ul0 ul0Var = (ul0) o61Var.f.g(this);
                    if (ul0Var == null) {
                        i = i3;
                    } else {
                        Object[] objArr = ul0Var.b;
                        int[] iArr = ul0Var.c;
                        long[] jArr = ul0Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i5 = 0;
                            while (true) {
                                long j = jArr[i5];
                                i = i3;
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i6 = 8;
                                    int i7 = 8 - ((~(i5 - length)) >>> 31);
                                    for (int i8 = 0; i8 < i7; i8++) {
                                        if ((j & 255) < 128) {
                                            int i9 = (i5 << 3) + i8;
                                            Object obj = objArr[i9];
                                            int i10 = iArr[i9];
                                            o61Var.d(this, obj);
                                            i6 = 8;
                                        }
                                        j >>= i6;
                                    }
                                    if (i7 != i6) {
                                        break;
                                    }
                                    if (i5 != length) {
                                        break;
                                    }
                                    i5++;
                                    i3 = i;
                                } else if (i5 != length) {
                                    break;
                                    break;
                                } else {
                                    i5++;
                                    i3 = i;
                                }
                            }
                        } else {
                            i = i3;
                        }
                    }
                    if (!(o61Var.f.e != 0)) {
                        i4++;
                    } else if (i4 > 0) {
                        Object[] objArr2 = lm0Var.d;
                        objArr2[i - i4] = objArr2[i];
                    }
                    i3 = i + 1;
                }
                int i11 = i2 - i4;
                j8.c0(lm0Var.d, i11, i2);
                lm0Var.f = i11;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        this.e.layout(0, 0, i3 - i, i4 - i2);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        View view = this.e;
        if (view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        if (view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        view.measure(i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        this.u = i;
        this.v = i2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z2) {
        if (!this.e.isNestedScrollingEnabled()) {
            return false;
        }
        yi0.y(this.d.c(), null, null, new b6(z2, this, k2.b(f * (-1.0f), f2 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        if (!this.e.isNestedScrollingEnabled()) {
            return false;
        }
        yi0.y(this.d.c(), null, null, new c6(this, k2.b(f * (-1.0f), f2 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z2) {
        ex exVar = this.s;
        if (exVar != null) {
            exVar.g(Boolean.valueOf(z2));
        }
        super.requestDisallowInterceptTouchEvent(z2);
    }

    public final void setDensity(rn rnVar) {
        if (rnVar != this.m) {
            this.m = rnVar;
            ex exVar = this.n;
            if (exVar != null) {
                exVar.g(rnVar);
            }
        }
    }

    public final void setLifecycleOwner(rb0 rb0Var) {
        if (rb0Var != this.o) {
            this.o = rb0Var;
            setTag(2131034196, rb0Var);
        }
    }

    public final void setModifier(pk0 pk0Var) {
        if (pk0Var != this.k) {
            this.k = pk0Var;
            ex exVar = this.l;
            if (exVar != null) {
                exVar.g(pk0Var);
            }
        }
    }

    public final void setOnDensityChanged$ui_release(ex exVar) {
        this.n = exVar;
    }

    public final void setOnModifierChanged$ui_release(ex exVar) {
        this.l = exVar;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui_release(ex exVar) {
        this.s = exVar;
    }

    public final void setSavedStateRegistryOwner(sz0 sz0Var) {
        if (sz0Var != this.p) {
            this.p = sz0Var;
            setTag(2131034198, sz0Var);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }
}
