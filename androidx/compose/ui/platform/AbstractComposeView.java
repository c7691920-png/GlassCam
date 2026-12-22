package androidx.compose.ui.platform;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.runtime.Recomposer$State;
import defpackage.ai1;
import defpackage.aw0;
import defpackage.bi1;
import defpackage.ci1;
import defpackage.d2;
import defpackage.g60;
import defpackage.gi1;
import defpackage.gl;
import defpackage.go0;
import defpackage.ji1;
import defpackage.k91;
import defpackage.l3;
import defpackage.n;
import defpackage.or;
import defpackage.ot;
import defpackage.ov0;
import defpackage.pl;
import defpackage.qi1;
import defpackage.r30;
import defpackage.rb0;
import defpackage.ri;
import defpackage.s30;
import defpackage.s5;
import defpackage.sj;
import defpackage.t70;
import defpackage.tb0;
import defpackage.ti1;
import defpackage.u5;
import defpackage.u8;
import defpackage.v20;
import defpackage.vj;
import defpackage.vk0;
import defpackage.vn0;
import defpackage.vq0;
import defpackage.wi0;
import defpackage.wk0;
import defpackage.xk0;
import defpackage.yi0;
import defpackage.yk0;
import defpackage.zf1;
import defpackage.zh1;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractComposeView extends ViewGroup {
    public WeakReference d;
    public IBinder e;
    public qi1 f;
    public vj g;
    public u8 h;
    public boolean i;
    public boolean j;
    public boolean k;

    public AbstractComposeView(Context context) {
        this(context, null, 6, 0);
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    public abstract void a(sj sjVar, int i);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        b();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        b();
        return super.addViewInLayout(view, i, layoutParams);
    }

    public final void b() {
        if (this.j) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public final void c() {
        if (this.f == null) {
            try {
                this.j = true;
                this.f = ti1.a(this, g(), new ri(-656146368, new n(0, this), true));
            } finally {
                this.j = false;
            }
        }
    }

    public boolean d() {
        return true;
    }

    public void e(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }

    public void f(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i, i2);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i2)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [vj] */
    /* JADX WARN: Type inference failed for: r1v1, types: [vj] */
    /* JADX WARN: Type inference failed for: r1v17, types: [ov0] */
    /* JADX WARN: Type inference failed for: r1v2, types: [vj] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v36 */
    public final vj g() {
        pl plVar;
        u5 u5Var;
        vj vjVar;
        int i = 2;
        ?? B = this.g;
        if (B == 0) {
            B = ji1.b(this);
            if (B == 0) {
                ViewParent parent = getParent();
                B = B;
                while (B == 0 && (parent instanceof View)) {
                    vj vjVarB = ji1.b((View) parent);
                    parent = parent.getParent();
                    B = vjVarB;
                }
            }
            if (B != 0) {
                ?? r3 = (!(B instanceof ov0) || ((Recomposer$State) ((ov0) B).r.getValue()).compareTo(Recomposer$State.e) > 0) ? B : 0;
                if (r3 != 0) {
                    this.d = new WeakReference(r3);
                }
            } else {
                B = 0;
            }
            if (B == 0) {
                WeakReference weakReference = this.d;
                if (weakReference == null || (vjVar = (vj) weakReference.get()) == null) {
                    B = 0;
                } else {
                    boolean z = vjVar instanceof ov0;
                    B = vjVar;
                    if (z) {
                        int iCompareTo = ((Recomposer$State) ((ov0) vjVar).r.getValue()).compareTo(Recomposer$State.e);
                        B = vjVar;
                        if (iCompareTo <= 0) {
                            B = 0;
                        }
                    }
                }
                if (B == 0) {
                    if (!isAttachedToWindow()) {
                        g60.Z("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
                        throw null;
                    }
                    Object parent2 = getParent();
                    View view = this;
                    while (parent2 instanceof View) {
                        View view2 = (View) parent2;
                        if (view2.getId() == 16908290) {
                            break;
                        }
                        view = view2;
                        parent2 = view2.getParent();
                    }
                    vj vjVarB2 = ji1.b(view);
                    if (vjVarB2 == null) {
                        ((zh1) bi1.a.get()).getClass();
                        pl plVar2 = or.d;
                        k91 k91Var = s5.p;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            plVar = (pl) s5.p.getValue();
                        } else {
                            plVar = (pl) s5.q.get();
                            if (plVar == null) {
                                throw new IllegalStateException("no AndroidUiDispatcher for this thread");
                            }
                        }
                        pl plVarU = plVar.u(plVar2);
                        vk0 vk0Var = (vk0) plVarU.c(d2.D);
                        if (vk0Var != null) {
                            u5Var = new u5(vk0Var);
                            t70 t70Var = (t70) u5Var.f;
                            synchronized (t70Var.b) {
                                t70Var.a = false;
                            }
                        } else {
                            u5Var = null;
                        }
                        aw0 aw0Var = new aw0();
                        pl yk0Var = (xk0) plVarU.c(d2.E);
                        if (yk0Var == null) {
                            yk0Var = new yk0();
                            aw0Var.d = yk0Var;
                        }
                        if (u5Var != null) {
                            plVar2 = u5Var;
                        }
                        pl plVarU2 = plVarU.u(plVar2).u(yk0Var);
                        ov0 ov0Var = new ov0(plVarU2);
                        synchronized (ov0Var.b) {
                            ov0Var.q = true;
                        }
                        gl glVarG = wi0.g(plVarU2);
                        rb0 rb0VarE = go0.e(view);
                        tb0 tb0VarA = rb0VarE != null ? rb0VarE.a() : null;
                        if (tb0VarA == null) {
                            g60.a0("ViewTreeLifecycleOwner not found from " + view);
                            throw null;
                        }
                        view.addOnAttachStateChangeListener(new ci1(view, ov0Var));
                        tb0VarA.a(new gi1(glVarG, u5Var, ov0Var, aw0Var, view));
                        view.setTag(2131034150, ov0Var);
                        v20 v20Var = v20.d;
                        Handler handler = view.getHandler();
                        int i2 = s30.a;
                        view.addOnAttachStateChangeListener(new l3(i, yi0.y(v20Var, new r30(handler, "windowRecomposer cleanup", false).i, null, new ai1(ov0Var, view, null), 2)));
                        B = ov0Var;
                    } else {
                        if (!(vjVarB2 instanceof ov0)) {
                            throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
                        }
                        B = (ov0) vjVarB2;
                    }
                    ?? r2 = ((Recomposer$State) B.r.getValue()).compareTo(Recomposer$State.e) > 0 ? B : 0;
                    if (r2 != 0) {
                        this.d = new WeakReference(r2);
                    }
                }
            }
        }
        return B;
    }

    public final boolean getHasComposition() {
        return this.f != null;
    }

    public final boolean getShowLayoutBounds() {
        return this.i;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.k || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        IBinder windowToken = getWindowToken();
        if (this.e != windowToken) {
            this.e = windowToken;
            this.d = null;
        }
        if (d()) {
            c();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        e(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        c();
        f(i, i2);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        childAt.setLayoutDirection(i);
    }

    public final void setParentCompositionContext(vj vjVar) {
        if (this.g != vjVar) {
            this.g = vjVar;
            if (vjVar != null) {
                this.d = null;
            }
            qi1 qi1Var = this.f;
            if (qi1Var != null) {
                qi1Var.e();
                this.f = null;
                if (isAttachedToWindow()) {
                    c();
                }
            }
        }
    }

    public final void setShowLayoutBounds(boolean z) {
        this.i = z;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((vq0) childAt).setShowLayoutBounds(z);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.k = true;
    }

    public final void setViewCompositionStrategy(zf1 zf1Var) {
        u8 u8Var = this.h;
        if (u8Var != null) {
            u8Var.a();
        }
        ((vn0) zf1Var).getClass();
        l3 l3Var = new l3(1, this);
        addOnAttachStateChangeListener(l3Var);
        ot otVar = new ot(4);
        wk0.z(this).a.add(otVar);
        this.h = new u8(this, l3Var, otVar, 6);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public AbstractComposeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    public /* synthetic */ AbstractComposeView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        b();
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        b();
        return super.addViewInLayout(view, i, layoutParams, z);
    }

    public AbstractComposeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setClipChildren(false);
        setClipToPadding(false);
        l3 l3Var = new l3(1, this);
        addOnAttachStateChangeListener(l3Var);
        ot otVar = new ot(4);
        wk0.z(this).a.add(otVar);
        this.h = new u8(this, l3Var, otVar, 6);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        b();
        super.addView(view, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, i, layoutParams);
    }
}
