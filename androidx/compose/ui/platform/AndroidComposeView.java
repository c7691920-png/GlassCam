package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.focus.a;
import androidx.compose.ui.node.LayoutNode$UsageByParent;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.semantics.EmptySemanticsElement;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.a01;
import defpackage.a3;
import defpackage.a4;
import defpackage.ag1;
import defpackage.ah1;
import defpackage.aj0;
import defpackage.am0;
import defpackage.b3;
import defpackage.bg1;
import defpackage.bj0;
import defpackage.bl0;
import defpackage.c3;
import defpackage.c30;
import defpackage.ck;
import defpackage.cn;
import defpackage.cx;
import defpackage.d1;
import defpackage.d2;
import defpackage.de0;
import defpackage.e21;
import defpackage.e3;
import defpackage.e50;
import defpackage.ef;
import defpackage.ei;
import defpackage.em0;
import defpackage.ev;
import defpackage.ew;
import defpackage.ex;
import defpackage.f3;
import defpackage.f50;
import defpackage.f60;
import defpackage.fa;
import defpackage.fb1;
import defpackage.fd0;
import defpackage.fp;
import defpackage.fw;
import defpackage.g3;
import defpackage.g50;
import defpackage.g60;
import defpackage.g91;
import defpackage.gb;
import defpackage.go0;
import defpackage.gp;
import defpackage.gx0;
import defpackage.h3;
import defpackage.h50;
import defpackage.hb;
import defpackage.hm;
import defpackage.i01;
import defpackage.i1;
import defpackage.i50;
import defpackage.ie0;
import defpackage.ie1;
import defpackage.io0;
import defpackage.iy0;
import defpackage.j4;
import defpackage.j8;
import defpackage.jy0;
import defpackage.k2;
import defpackage.kv;
import defpackage.ky0;
import defpackage.l2;
import defpackage.l8;
import defpackage.l80;
import defpackage.lm0;
import defpackage.m2;
import defpackage.m8;
import defpackage.m80;
import defpackage.mg;
import defpackage.mt0;
import defpackage.n8;
import defpackage.n80;
import defpackage.nn;
import defpackage.o61;
import defpackage.o8;
import defpackage.o91;
import defpackage.od1;
import defpackage.ok0;
import defpackage.p2;
import defpackage.p61;
import defpackage.p7;
import defpackage.pk0;
import defpackage.pl;
import defpackage.q7;
import defpackage.q8;
import defpackage.q80;
import defpackage.qk0;
import defpackage.ql0;
import defpackage.qr0;
import defpackage.qt0;
import defpackage.r2;
import defpackage.rb0;
import defpackage.rk;
import defpackage.rn;
import defpackage.rt0;
import defpackage.s21;
import defpackage.s80;
import defpackage.sv;
import defpackage.sz0;
import defpackage.t2;
import defpackage.t30;
import defpackage.tb0;
import defpackage.tn;
import defpackage.tr;
import defpackage.tt0;
import defpackage.u2;
import defpackage.u61;
import defpackage.un;
import defpackage.un0;
import defpackage.uq0;
import defpackage.us0;
import defpackage.uv;
import defpackage.v2;
import defpackage.v3;
import defpackage.vf1;
import defpackage.vi1;
import defpackage.vq0;
import defpackage.vv0;
import defpackage.w00;
import defpackage.w2;
import defpackage.w3;
import defpackage.w4;
import defpackage.w5;
import defpackage.wb1;
import defpackage.we1;
import defpackage.wi0;
import defpackage.wk0;
import defpackage.ws0;
import defpackage.x1;
import defpackage.x3;
import defpackage.x51;
import defpackage.xj;
import defpackage.xn;
import defpackage.xq0;
import defpackage.y2;
import defpackage.y20;
import defpackage.y30;
import defpackage.y4;
import defpackage.yi0;
import defpackage.yl;
import defpackage.z2;
import defpackage.z3;
import defpackage.zd;
import defpackage.zg1;
import defpackage.zk0;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidComposeView extends ViewGroup implements vq0, iy0, cn {
    public static Class B0;
    public static Method C0;
    public ex A;
    public final d2 A0;
    public final m2 B;
    public boolean C;
    public final r2 D;
    public final xq0 E;
    public boolean F;
    public AndroidViewsHandler G;
    public DrawChildContainer H;
    public rk I;
    public boolean J;
    public final bj0 K;
    public final w5 L;
    public long M;
    public final int[] N;
    public final float[] O;
    public final float[] P;
    public long Q;
    public boolean R;
    public long S;
    public boolean T;
    public final qr0 U;
    public final xn V;
    public ex W;
    public final t2 a0;
    public final u2 b0;
    public final v2 c0;
    public long d;
    public final f50 d0;
    public final boolean e;
    public final fb1 e0;
    public final n80 f;
    public final AtomicReference f0;
    public final qr0 g;
    public final w4 g0;
    public final a h;
    public final w4 h0;
    public pl i;
    public final qr0 i0;
    public final gp j;
    public int j0;
    public final ah1 k;
    public final qr0 k0;
    public final zd l;
    public final w4 l0;
    public final l80 m;
    public final i50 m0;
    public final AndroidComposeView n;
    public final qk0 n0;
    public final e21 o;
    public final w4 o0;
    public final v3 p;
    public MotionEvent p0;
    public androidx.compose.ui.contentcapture.a q;
    public long q0;
    public final l2 r;
    public final q7 r0;
    public final y4 s;
    public final lm0 s0;
    public final q8 t;
    public final h3 t0;
    public final ArrayList u;
    public final x1 u0;
    public ArrayList v;
    public boolean v0;
    public boolean w;
    public final g3 w0;
    public boolean x;
    public final gb x0;
    public final zk0 y;
    public boolean y0;
    public final ef z;
    public final i01 z0;

    /* JADX WARN: Type inference failed for: r3v17, types: [t2] */
    /* JADX WARN: Type inference failed for: r3v18, types: [u2] */
    /* JADX WARN: Type inference failed for: r3v19, types: [v2] */
    public AndroidComposeView(Context context, pl plVar) {
        LayoutDirection layoutDirection;
        super(context);
        this.d = 9205357640488583168L;
        this.e = true;
        this.f = new n80();
        tn tnVarA = yi0.a(context);
        d2 d2Var = d2.K;
        this.g = wk0.E(tnVarA, d2Var);
        tr trVar = new tr();
        EmptySemanticsElement emptySemanticsElement = new EmptySemanticsElement(trVar);
        this.h = new a(new a3(1, this, AndroidComposeView.class, "registerOnEndApplyChangesListener", "registerOnEndApplyChangesListener(Lkotlin/jvm/functions/Function0;)V", 0, 0), new b3(2, 0, AndroidComposeView.class, this, "onRequestFocusForOwner", "onRequestFocusForOwner-7o62pno(Landroidx/compose/ui/focus/FocusDirection;Landroidx/compose/ui/geometry/Rect;)Z"), new y2(0, this, AndroidComposeView.class, "onClearFocusForOwner", "onClearFocusForOwner()V", 0, 1), new c3(this, AndroidComposeView.class, "layoutDirection", "getLayoutDirection()Landroidx/compose/ui/unit/LayoutDirection;", 0));
        gp gpVar = new gp();
        this.i = plVar;
        this.j = gpVar;
        this.k = new ah1();
        pk0 pk0VarA = androidx.compose.ui.input.key.a.a(new e3(this, 0));
        pk0 pk0VarA2 = androidx.compose.ui.input.rotary.a.a();
        this.l = new zd();
        l80 l80Var = new l80(3, 0, false);
        l80Var.W(jy0.c);
        l80Var.U(getDensity());
        l80Var.X(emptySemanticsElement.h(pk0VarA2).h(pk0VarA).h(((a) getFocusOwner()).g).h(gpVar.c));
        this.m = l80Var;
        this.n = this;
        this.o = new e21(getRoot(), trVar);
        v3 v3Var = new v3(this);
        this.p = v3Var;
        this.q = new androidx.compose.ui.contentcapture.a(this, new y2(0, this, wi0.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", 1, 0));
        l2 l2Var = new l2();
        Object systemService = context.getSystemService("accessibility");
        g60.t(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.r = l2Var;
        this.s = new y4(this);
        this.t = new q8();
        this.u = new ArrayList();
        this.y = new zk0();
        l80 root = getRoot();
        ef efVar = new ef();
        efVar.b = root;
        e50 e50Var = (e50) root.B.c;
        p7 p7Var = new p7();
        p7Var.a = e50Var;
        p7Var.b = new fa(2);
        ql0 ql0Var = new ql0();
        ql0Var.a = a01.a;
        ql0Var.b = de0.a;
        ql0Var.c = od1.d;
        ql0Var.c(a01.f(10));
        p7Var.c = ql0Var;
        efVar.c = p7Var;
        efVar.d = new d1(17);
        efVar.e = new y30();
        this.z = efVar;
        this.A = i1.g;
        this.B = new m2(this, getAutofillTree());
        this.D = new r2(context);
        this.E = new xq0(new e3(this, 1));
        this.K = new bj0(getRoot());
        this.L = new w5(ViewConfiguration.get(context));
        this.M = vi1.d(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.N = new int[]{0, 0};
        float[] fArrN = f60.n();
        this.O = f60.n();
        this.P = f60.n();
        this.Q = -1L;
        this.S = 9187343241974906880L;
        this.T = true;
        d2 d2Var2 = d2.M;
        this.U = wk0.E(null, d2Var2);
        this.V = wk0.u(new g3(this, 1));
        this.a0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: t2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                Class cls = AndroidComposeView.B0;
                this.a.H();
            }
        };
        this.b0 = new ViewTreeObserver.OnScrollChangedListener() { // from class: u2
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                Class cls = AndroidComposeView.B0;
                this.a.H();
            }
        };
        this.c0 = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: v2
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z) {
                i50 i50Var = this.a.m0;
                int i = z ? 1 : 2;
                i50Var.getClass();
                i50Var.a.setValue(new g50(i));
            }
        };
        this.d0 = new f50(getView(), this);
        fb1 fb1Var = new fb1();
        new AtomicReference(null);
        this.e0 = fb1Var;
        this.f0 = new AtomicReference(null);
        getTextInputService();
        this.g0 = new w4(14, false);
        this.h0 = new w4(0, false);
        this.i0 = wk0.E(yi0.g(context), d2Var);
        Configuration configuration = context.getResources().getConfiguration();
        int i = Build.VERSION.SDK_INT;
        this.j0 = i >= 31 ? configuration.fontWeightAdjustment : 0;
        int layoutDirection2 = context.getResources().getConfiguration().getLayoutDirection();
        LayoutDirection layoutDirection3 = LayoutDirection.d;
        if (layoutDirection2 != 0) {
            layoutDirection = layoutDirection2 != 1 ? null : LayoutDirection.e;
        } else {
            layoutDirection = layoutDirection3;
        }
        this.k0 = wk0.E(layoutDirection != null ? layoutDirection : layoutDirection3, d2Var2);
        this.l0 = new w4(28, false);
        this.m0 = new i50(isInTouchMode() ? 1 : 2);
        this.n0 = new qk0(this);
        this.o0 = new w4(1, false);
        this.r0 = new q7(21);
        this.s0 = new lm0(new cx[16]);
        this.t0 = new h3(this, 0);
        this.u0 = new x1(1, this);
        this.w0 = new g3(this, 0);
        this.x0 = i < 29 ? new q7(fArrN) : new hb();
        addOnAttachStateChangeListener(this.q);
        setWillNotDraw(false);
        setFocusable(true);
        a4.a.a(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        vf1.a(this, v3Var);
        setOnDragListener(gpVar);
        getRoot().b(this);
        if (i >= 29) {
            x3.a.a(this);
        }
        this.z0 = i >= 31 ? new i01() : null;
        this.A0 = new d2(this);
    }

    public static final void e(AndroidComposeView androidComposeView, int i, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        int iE;
        v3 v3Var = androidComposeView.p;
        if (g60.p(str, v3Var.E)) {
            int iE2 = v3Var.C.e(i);
            if (iE2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iE2);
                return;
            }
            return;
        }
        if (!g60.p(str, v3Var.F) || (iE = v3Var.D.e(i)) == -1) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, iE);
    }

    public static final boolean g(AndroidComposeView androidComposeView, ev evVar, vv0 vv0Var) {
        Integer numC0;
        if (androidComposeView.isFocused() || androidComposeView.hasFocus()) {
            return true;
        }
        return super.requestFocus((evVar == null || (numC0 = wi0.c0(evVar.a)) == null) ? 130 : numC0.intValue(), vv0Var != null ? go0.n(vv0Var) : null);
    }

    @un
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    public static void h(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof AndroidComposeView) {
                ((AndroidComposeView) childAt).v();
            } else if (childAt instanceof ViewGroup) {
                h((ViewGroup) childAt);
            }
        }
    }

    public static long i(int i) {
        long j;
        long j2;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                j = ((long) 0) << 32;
                size = Integer.MAX_VALUE;
            } else {
                if (mode != 1073741824) {
                    throw new IllegalStateException();
                }
                j2 = size;
                j = j2 << 32;
            }
            return j | j2;
        }
        j = ((long) 0) << 32;
        j2 = size;
        return j | j2;
    }

    public static View j(View view, int i) throws NoSuchMethodException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (g60.p(declaredMethod.invoke(view, null), Integer.valueOf(i))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View viewJ = j(viewGroup.getChildAt(i2), i);
                    if (viewJ != null) {
                        return viewJ;
                    }
                }
            }
        }
        return null;
    }

    public static void m(l80 l80Var) {
        l80Var.z();
        lm0 lm0VarV = l80Var.v();
        int i = lm0VarV.f;
        if (i > 0) {
            Object[] objArr = lm0VarV.d;
            int i2 = 0;
            do {
                m((l80) objArr[i2]);
                i2++;
            } while (i2 < i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    public static boolean o(MotionEvent motionEvent) {
        boolean z;
        float x = motionEvent.getX();
        if (Float.isInfinite(x) || Float.isNaN(x)) {
            z = true;
        } else {
            float y = motionEvent.getY();
            if (Float.isInfinite(y) || Float.isNaN(y)) {
                z = true;
            } else {
                float rawX = motionEvent.getRawX();
                if (Float.isInfinite(rawX) || Float.isNaN(rawX)) {
                    z = true;
                } else {
                    float rawY = motionEvent.getRawY();
                    if (Float.isInfinite(rawY) || Float.isNaN(rawY)) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
        }
        if (!z) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i = 1; i < pointerCount; i++) {
                float x2 = motionEvent.getX(i);
                if (Float.isInfinite(x2) || Float.isNaN(x2)) {
                    z = true;
                } else {
                    float y2 = motionEvent.getY(i);
                    if (Float.isInfinite(y2) || Float.isNaN(y2) || (Build.VERSION.SDK_INT >= 29 && !bl0.a.a(motionEvent, i))) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    break;
                }
            }
        }
        return z;
    }

    public final void A() {
        v3 v3Var = this.p;
        v3Var.y = true;
        if (v3Var.t() && !v3Var.J) {
            v3Var.J = true;
            v3Var.l.post(v3Var.K);
        }
        androidx.compose.ui.contentcapture.a aVar = this.q;
        aVar.k = true;
        if (!aVar.g() || aVar.s) {
            return;
        }
        aVar.s = true;
        aVar.n.post(aVar.t);
    }

    public final void B() {
        if (this.R) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.Q) {
            this.Q = jCurrentAnimationTimeMillis;
            gb gbVar = this.x0;
            float[] fArr = this.O;
            gbVar.d(this, fArr);
            g60.M(fArr, this.P);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.N;
            view.getLocationOnScreen(iArr);
            float f = iArr[0];
            float f2 = iArr[1];
            view.getLocationInWindow(iArr);
            this.S = wk0.a(f - iArr[0], f2 - iArr[1]);
        }
    }

    public final void C(uq0 uq0Var) {
        q7 q7Var;
        Reference referencePoll;
        lm0 lm0Var;
        if (this.H != null) {
            fd0 fd0Var = ViewLayer.s;
        }
        do {
            q7Var = this.r0;
            referencePoll = ((ReferenceQueue) q7Var.f).poll();
            lm0Var = (lm0) q7Var.e;
            if (referencePoll != null) {
                lm0Var.m(referencePoll);
            }
        } while (referencePoll != null);
        lm0Var.b(new WeakReference(uq0Var, (ReferenceQueue) q7Var.f));
    }

    public final void D(l80 l80Var) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (l80Var != null) {
            while (l80Var != null && l80Var.C.r.n == LayoutNode$UsageByParent.d) {
                if (!this.J) {
                    l80 l80VarS = l80Var.s();
                    if (l80VarS == null) {
                        break;
                    }
                    long j = ((e50) l80VarS.B.c).g;
                    if (rk.f(j) && rk.e(j)) {
                        break;
                    }
                }
                l80Var = l80Var.s();
            }
            if (l80Var == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long E(long j) {
        B();
        float fD = io0.d(j) - io0.d(this.S);
        float fE = io0.e(j) - io0.e(this.S);
        return f60.w(wk0.a(fD, fE), this.P);
    }

    public final int F(MotionEvent motionEvent) {
        Object obj;
        int iG = 0;
        if (this.y0) {
            this.y0 = false;
            int metaState = motionEvent.getMetaState();
            this.k.getClass();
            ah1.b.setValue(new tt0(metaState));
        }
        zk0 zk0Var = this.y;
        q7 q7VarA = zk0Var.a(motionEvent, this);
        ef efVar = this.z;
        if (q7VarA != null) {
            ArrayList arrayList = (ArrayList) q7VarA.e;
            int size = arrayList.size() - 1;
            if (size < 0) {
                obj = null;
                break;
            }
            while (true) {
                int i = size - 1;
                obj = arrayList.get(size);
                if (((qt0) obj).e) {
                    break;
                }
                if (i < 0) {
                    obj = null;
                    break;
                }
                size = i;
            }
            qt0 qt0Var = (qt0) obj;
            if (qt0Var != null) {
                this.d = qt0Var.d;
            }
            iG = efVar.g(q7VarA, this, p(motionEvent));
            int actionMasked = motionEvent.getActionMasked();
            if ((actionMasked == 0 || actionMasked == 5) && (iG & 1) == 0) {
                int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                zk0Var.c.delete(pointerId);
                zk0Var.b.delete(pointerId);
            }
        } else {
            efVar.h();
        }
        return iG;
    }

    public final void G(MotionEvent motionEvent, int i, long j, boolean z) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i != 9 && i != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i2 = 0; i2 < pointerCount; i2++) {
            pointerPropertiesArr[i2] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            pointerCoordsArr[i3] = new MotionEvent.PointerCoords();
        }
        int i4 = 0;
        while (i4 < pointerCount) {
            int i5 = ((actionIndex < 0 || i4 < actionIndex) ? 0 : 1) + i4;
            motionEvent.getPointerProperties(i5, pointerPropertiesArr[i4]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i4];
            motionEvent.getPointerCoords(i5, pointerCoords);
            long jR = r(wk0.a(pointerCoords.x, pointerCoords.y));
            pointerCoords.x = io0.d(jR);
            pointerCoords.y = io0.e(jR);
            i4++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j : motionEvent.getDownTime(), j, i, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        q7 q7VarA = this.y.a(motionEventObtain, this);
        g60.s(q7VarA);
        this.z.g(q7VarA, this, true);
        motionEventObtain.recycle();
    }

    public final void H() {
        int[] iArr = this.N;
        getLocationOnScreen(iArr);
        long j = this.M;
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        boolean z = false;
        int i3 = iArr[0];
        if (i != i3 || i2 != iArr[1]) {
            this.M = vi1.d(i3, iArr[1]);
            if (i != Integer.MAX_VALUE && i2 != Integer.MAX_VALUE) {
                getRoot().C.r.a0();
                z = true;
            }
        }
        this.K.a(z);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        m2 m2Var = this.B;
        if (m2Var != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                int iKeyAt = sparseArray.keyAt(i);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(iKeyAt);
                n8 n8Var = n8.a;
                if (n8Var.d(autofillValue)) {
                    n8Var.i(autofillValue).toString();
                    if (m2Var.b.a.get(Integer.valueOf(iKeyAt)) != null) {
                        throw new ClassCastException();
                    }
                } else {
                    if (n8Var.b(autofillValue)) {
                        throw new yl("An operation is not implemented: b/138604541: Add onFill() callback for date");
                    }
                    if (n8Var.c(autofillValue)) {
                        throw new yl("An operation is not implemented: b/138604541: Add onFill() callback for list");
                    }
                    if (n8Var.e(autofillValue)) {
                        throw new yl("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.p.h(i, this.d, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.p.h(i, this.d, true);
    }

    @Override // defpackage.cn
    public final void d(rb0 rb0Var) {
        setShowLayoutBounds(d2.n());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        if (!isAttachedToWindow()) {
            m(getRoot());
        }
        s(true);
        synchronized (x51.b) {
            em0 em0Var = ((y20) x51.i.get()).h;
            z = em0Var != null && em0Var.h();
        }
        if (z) {
            x51.a();
        }
        this.w = true;
        zd zdVar = this.l;
        p2 p2Var = zdVar.a;
        Canvas canvas2 = p2Var.a;
        p2Var.a = canvas;
        getRoot().j(p2Var, null);
        zdVar.a.a = canvas2;
        if (!this.u.isEmpty()) {
            int size = this.u.size();
            for (int i = 0; i < size; i++) {
                ((uq0) this.u.get(i)).g();
            }
        }
        if (ViewLayer.w) {
            int iSave = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
        }
        this.u.clear();
        this.w = false;
        ArrayList arrayList = this.v;
        if (arrayList != null) {
            this.u.addAll(arrayList);
            arrayList.clear();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        ky0 ky0Var;
        int size;
        xj xjVar;
        ok0 ok0VarN;
        xj xjVar2;
        if (this.v0) {
            x1 x1Var = this.u0;
            removeCallbacks(x1Var);
            if (motionEvent.getActionMasked() == 8) {
                this.v0 = false;
            } else {
                x1Var.run();
            }
        }
        if (motionEvent.getActionMasked() != 8) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (o(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (!motionEvent.isFromSource(4194304)) {
            return (l(motionEvent) & 1) != 0;
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        motionEvent.getAxisValue(26);
        getContext();
        bg1.b(viewConfiguration);
        getContext();
        bg1.a(viewConfiguration);
        motionEvent.getEventTime();
        motionEvent.getDeviceId();
        a aVar = (a) getFocusOwner();
        if (aVar.e.a()) {
            throw new IllegalStateException("Dispatching rotary event while focus system is invalidated.");
        }
        sv svVarF = g60.F(aVar.d);
        if (svVarF != null) {
            ok0 ok0Var = svVarF.d;
            if (!ok0Var.p) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            l80 l80VarU = g60.U(svVarF);
            loop0: while (true) {
                if (l80VarU == null) {
                    ok0VarN = null;
                    break;
                }
                if ((((ok0) l80VarU.B.f).g & 16384) != 0) {
                    while (ok0Var != null) {
                        if ((ok0Var.f & 16384) != 0) {
                            lm0 lm0Var = null;
                            ok0VarN = ok0Var;
                            while (ok0VarN != null) {
                                if (ok0VarN instanceof ky0) {
                                    break loop0;
                                }
                                if ((ok0VarN.f & 16384) != 0 && (ok0VarN instanceof nn)) {
                                    int i = 0;
                                    for (ok0 ok0Var2 = ((nn) ok0VarN).r; ok0Var2 != null; ok0Var2 = ok0Var2.i) {
                                        if ((ok0Var2.f & 16384) != 0) {
                                            i++;
                                            if (i == 1) {
                                                ok0VarN = ok0Var2;
                                            } else {
                                                if (lm0Var == null) {
                                                    lm0Var = new lm0(new ok0[16]);
                                                }
                                                if (ok0VarN != null) {
                                                    lm0Var.b(ok0VarN);
                                                    ok0VarN = null;
                                                }
                                                lm0Var.b(ok0Var2);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                ok0VarN = g60.n(lm0Var);
                            }
                        }
                        ok0Var = ok0Var.h;
                    }
                }
                l80VarU = l80VarU.s();
                ok0Var = (l80VarU == null || (xjVar2 = l80VarU.B) == null) ? null : (o91) xjVar2.e;
            }
            ky0Var = (ky0) ok0VarN;
        } else {
            ky0Var = null;
        }
        if (ky0Var == null) {
            return false;
        }
        ky0 ky0Var2 = ky0Var;
        ok0 ok0Var3 = ky0Var2.d;
        if (!ok0Var3.p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        ok0 ok0Var4 = ok0Var3.h;
        l80 l80VarU2 = g60.U(ky0Var);
        ArrayList arrayList = null;
        while (l80VarU2 != null) {
            if ((((ok0) l80VarU2.B.f).g & 16384) != 0) {
                while (ok0Var4 != null) {
                    if ((ok0Var4.f & 16384) != 0) {
                        ok0 ok0VarN2 = ok0Var4;
                        lm0 lm0Var2 = null;
                        while (ok0VarN2 != null) {
                            if (ok0VarN2 instanceof ky0) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(ok0VarN2);
                            } else if ((ok0VarN2.f & 16384) != 0 && (ok0VarN2 instanceof nn)) {
                                int i2 = 0;
                                for (ok0 ok0Var5 = ((nn) ok0VarN2).r; ok0Var5 != null; ok0Var5 = ok0Var5.i) {
                                    if ((ok0Var5.f & 16384) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            ok0VarN2 = ok0Var5;
                                        } else {
                                            if (lm0Var2 == null) {
                                                lm0Var2 = new lm0(new ok0[16]);
                                            }
                                            if (ok0VarN2 != null) {
                                                lm0Var2.b(ok0VarN2);
                                                ok0VarN2 = null;
                                            }
                                            lm0Var2.b(ok0Var5);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            ok0VarN2 = g60.n(lm0Var2);
                        }
                    }
                    ok0Var4 = ok0Var4.h;
                }
            }
            l80VarU2 = l80VarU2.s();
            ok0Var4 = (l80VarU2 == null || (xjVar = l80VarU2.B) == null) ? null : (o91) xjVar.e;
        }
        if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
            while (true) {
                int i3 = size - 1;
                ((ky0) arrayList.get(size)).getClass();
                if (i3 < 0) {
                    break;
                }
                size = i3;
            }
        }
        ok0 ok0VarN3 = ky0Var2.d;
        lm0 lm0Var3 = null;
        while (ok0VarN3 != null) {
            if (ok0VarN3 instanceof ky0) {
            } else if ((ok0VarN3.f & 16384) != 0 && (ok0VarN3 instanceof nn)) {
                int i4 = 0;
                for (ok0 ok0Var6 = ((nn) ok0VarN3).r; ok0Var6 != null; ok0Var6 = ok0Var6.i) {
                    if ((ok0Var6.f & 16384) != 0) {
                        i4++;
                        if (i4 == 1) {
                            ok0VarN3 = ok0Var6;
                        } else {
                            if (lm0Var3 == null) {
                                lm0Var3 = new lm0(new ok0[16]);
                            }
                            if (ok0VarN3 != null) {
                                lm0Var3.b(ok0VarN3);
                                ok0VarN3 = null;
                            }
                            lm0Var3.b(ok0Var6);
                        }
                    }
                }
                if (i4 == 1) {
                }
            }
            ok0VarN3 = g60.n(lm0Var3);
        }
        ok0 ok0VarN4 = ky0Var2.d;
        lm0 lm0Var4 = null;
        while (ok0VarN4 != null) {
            if (ok0VarN4 instanceof ky0) {
            } else if ((ok0VarN4.f & 16384) != 0 && (ok0VarN4 instanceof nn)) {
                int i5 = 0;
                for (ok0 ok0Var7 = ((nn) ok0VarN4).r; ok0Var7 != null; ok0Var7 = ok0Var7.i) {
                    if ((ok0Var7.f & 16384) != 0) {
                        i5++;
                        if (i5 == 1) {
                            ok0VarN4 = ok0Var7;
                        } else {
                            if (lm0Var4 == null) {
                                lm0Var4 = new lm0(new ok0[16]);
                            }
                            if (ok0VarN4 != null) {
                                lm0Var4.b(ok0VarN4);
                                ok0VarN4 = null;
                            }
                            lm0Var4.b(ok0Var7);
                        }
                    }
                }
                if (i5 == 1) {
                }
            }
            ok0VarN4 = g60.n(lm0Var4);
        }
        if (arrayList == null) {
            return false;
        }
        int size2 = arrayList.size();
        for (int i6 = 0; i6 < size2; i6++) {
            i1 i1Var = ((ky0) arrayList.get(i6)).q;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i;
        boolean z = this.v0;
        x1 x1Var = this.u0;
        if (z) {
            removeCallbacks(x1Var);
            x1Var.run();
        }
        if (o(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        v3 v3Var = this.p;
        AccessibilityManager accessibilityManager = v3Var.g;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            AndroidComposeView androidComposeView = v3Var.d;
            if (action == 7 || action == 9) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                androidComposeView.s(true);
                y30 y30Var = new y30();
                l80 root = androidComposeView.getRoot();
                long jA = wk0.a(x, y);
                xj xjVar = root.B;
                un0 un0Var = (un0) xjVar.d;
                gx0 gx0Var = un0.H;
                ((un0) xjVar.d).F0(un0.K, un0Var.y0(jA, true), y30Var, true, true);
                int iZ = mg.Z(y30Var);
                while (true) {
                    if (-1 < iZ) {
                        Object obj = y30Var.d[iZ];
                        g60.t(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                        l80 l80VarU = g60.U((ok0) obj);
                        if (androidComposeView.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(l80VarU) == null) {
                            if (l80VarU.B.f(8)) {
                                int iZ2 = v3Var.z(l80VarU.e);
                                if (wi0.L(k2.a(l80VarU, false))) {
                                    i = iZ2;
                                    break;
                                }
                            }
                            iZ--;
                        }
                    }
                    i = Integer.MIN_VALUE;
                    break;
                }
                androidComposeView.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                int i2 = v3Var.e;
                if (i2 != i) {
                    v3Var.e = i;
                    v3.D(v3Var, i, 128, null, 12);
                    v3.D(v3Var, i2, 256, null, 12);
                }
            } else if (action == 10) {
                int i3 = v3Var.e;
                if (i3 == Integer.MIN_VALUE) {
                    androidComposeView.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                } else if (i3 != Integer.MIN_VALUE) {
                    v3Var.e = Integer.MIN_VALUE;
                    v3.D(v3Var, Integer.MIN_VALUE, 128, null, 12);
                    v3.D(v3Var, i3, 256, null, 12);
                }
            }
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10 && p(motionEvent)) {
                if (motionEvent.getToolType(0) == 3 && motionEvent.getButtonState() != 0) {
                    return false;
                }
                MotionEvent motionEvent2 = this.p0;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                this.p0 = MotionEvent.obtainNoHistory(motionEvent);
                this.v0 = true;
                postDelayed(x1Var, 8L);
                return false;
            }
        } else if (!q(motionEvent)) {
            return false;
        }
        return (l(motionEvent) & 1) != 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return ((a) getFocusOwner()).b(keyEvent, new z2(0, this, keyEvent));
        }
        int metaState = keyEvent.getMetaState();
        this.k.getClass();
        ah1.b.setValue(new tt0(metaState));
        return ((a) getFocusOwner()).b(keyEvent, ck.q) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        xj xjVar;
        if (isFocused()) {
            a aVar = (a) getFocusOwner();
            if (aVar.e.a()) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            } else {
                sv svVarF = g60.F(aVar.d);
                if (svVarF != null) {
                    ok0 ok0Var = svVarF.d;
                    if (!ok0Var.p) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    l80 l80VarU = g60.U(svVarF);
                    while (l80VarU != null) {
                        if ((((ok0) l80VarU.B.f).g & 131072) != 0) {
                            while (ok0Var != null) {
                                if ((ok0Var.f & 131072) != 0) {
                                    ok0 ok0VarN = ok0Var;
                                    lm0 lm0Var = null;
                                    while (ok0VarN != null) {
                                        if ((ok0VarN.f & 131072) != 0 && (ok0VarN instanceof nn)) {
                                            int i = 0;
                                            for (ok0 ok0Var2 = ((nn) ok0VarN).r; ok0Var2 != null; ok0Var2 = ok0Var2.i) {
                                                if ((ok0Var2.f & 131072) != 0) {
                                                    i++;
                                                    if (i == 1) {
                                                        ok0VarN = ok0Var2;
                                                    } else {
                                                        if (lm0Var == null) {
                                                            lm0Var = new lm0(new ok0[16]);
                                                        }
                                                        if (ok0VarN != null) {
                                                            lm0Var.b(ok0VarN);
                                                            ok0VarN = null;
                                                        }
                                                        lm0Var.b(ok0Var2);
                                                    }
                                                }
                                            }
                                            if (i == 1) {
                                            }
                                        }
                                        ok0VarN = g60.n(lm0Var);
                                    }
                                }
                                ok0Var = ok0Var.h;
                            }
                        }
                        l80VarU = l80VarU.s();
                        ok0Var = (l80VarU == null || (xjVar = l80VarU.B) == null) ? null : (o91) xjVar.e;
                    }
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT < 28) {
            w3.a.a(viewStructure, getView());
        } else {
            super.dispatchProvideStructure(viewStructure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.v0) {
            x1 x1Var = this.u0;
            removeCallbacks(x1Var);
            MotionEvent motionEvent2 = this.p0;
            g60.s(motionEvent2);
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.v0 = false;
            } else {
                x1Var.run();
            }
        }
        if (o(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && !q(motionEvent)) {
            return false;
        }
        int iL = l(motionEvent);
        if ((iL & 2) != 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return (iL & 1) != 0;
    }

    public final View findViewByAccessibilityIdTraversal(int i) throws IllegalAccessException, InvocationTargetException {
        View viewJ = null;
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i));
                if (objInvoke instanceof View) {
                    viewJ = (View) objInvoke;
                }
            } else {
                viewJ = j(this, i);
            }
        } catch (NoSuchMethodException unused) {
        }
        return viewJ;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        if (view != null) {
            vv0 vv0VarR = wi0.r(view);
            ev evVarH0 = wi0.h0(i);
            if (g60.p(((a) getFocusOwner()).c(evVarH0 != null ? evVarH0.a : 6, vv0VarR, i1.h), Boolean.TRUE)) {
                return this;
            }
        }
        return super.focusSearch(view, i);
    }

    public final AndroidViewsHandler getAndroidViewsHandler$ui_release() {
        if (this.G == null) {
            AndroidViewsHandler androidViewsHandler = new AndroidViewsHandler(getContext());
            this.G = androidViewsHandler;
            addView(androidViewsHandler, -1);
            requestLayout();
        }
        AndroidViewsHandler androidViewsHandler2 = this.G;
        g60.s(androidViewsHandler2);
        return androidViewsHandler2;
    }

    @Override // defpackage.vq0
    public l8 getAutofill() {
        return this.B;
    }

    @Override // defpackage.vq0
    public q8 getAutofillTree() {
        return this.t;
    }

    public final ex getConfigurationChangeObserver() {
        return this.A;
    }

    public final androidx.compose.ui.contentcapture.a getContentCaptureManager$ui_release() {
        return this.q;
    }

    @Override // defpackage.vq0
    public pl getCoroutineContext() {
        return this.i;
    }

    @Override // defpackage.vq0
    public rn getDensity() {
        return (rn) this.g.getValue();
    }

    @Override // defpackage.vq0
    public fp getDragAndDropManager() {
        return this.j;
    }

    @Override // defpackage.vq0
    public kv getFocusOwner() {
        return this.h;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        ie1 ie1Var;
        vv0 vv0VarW = w();
        if (vv0VarW != null) {
            rect.left = Math.round(vv0VarW.a);
            rect.top = Math.round(vv0VarW.b);
            rect.right = Math.round(vv0VarW.c);
            rect.bottom = Math.round(vv0VarW.d);
            ie1Var = ie1.a;
        } else {
            ie1Var = null;
        }
        if (ie1Var == null) {
            super.getFocusedRect(rect);
        }
    }

    @Override // defpackage.vq0
    public fw getFontFamilyResolver() {
        return (fw) this.i0.getValue();
    }

    @Override // defpackage.vq0
    public ew getFontLoader() {
        return this.h0;
    }

    @Override // defpackage.vq0
    public c30 getGraphicsContext() {
        return this.s;
    }

    @Override // defpackage.vq0
    public t30 getHapticFeedBack() {
        return this.l0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.K.b.l();
    }

    @Override // defpackage.vq0
    public h50 getInputModeManager() {
        return this.m0;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.Q;
    }

    @Override // android.view.View, android.view.ViewParent, defpackage.vq0
    public LayoutDirection getLayoutDirection() {
        return (LayoutDirection) this.k0.getValue();
    }

    public long getMeasureIteration() {
        bj0 bj0Var = this.K;
        if (bj0Var.c) {
            return bj0Var.g;
        }
        g60.Y("measureIteration should be only used during the measure/layout pass");
        throw null;
    }

    @Override // defpackage.vq0
    public qk0 getModifierLocalManager() {
        return this.n0;
    }

    @Override // defpackage.vq0
    public us0 getPlacementScope() {
        int i = ws0.b;
        return new ie0(1, this);
    }

    @Override // defpackage.vq0
    public mt0 getPointerIconService() {
        return this.A0;
    }

    @Override // defpackage.vq0
    public l80 getRoot() {
        return this.m;
    }

    public iy0 getRootForTest() {
        return this.n;
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
        i01 i01Var;
        if (Build.VERSION.SDK_INT < 31 || (i01Var = this.z0) == null) {
            return false;
        }
        return ((Boolean) i01Var.a.getValue()).booleanValue();
    }

    public e21 getSemanticsOwner() {
        return this.o;
    }

    @Override // defpackage.vq0
    public n80 getSharedDrawScope() {
        return this.f;
    }

    @Override // defpackage.vq0
    public boolean getShowLayoutBounds() {
        return this.F;
    }

    @Override // defpackage.vq0
    public xq0 getSnapshotObserver() {
        return this.E;
    }

    @Override // defpackage.vq0
    public u61 getSoftwareKeyboardController() {
        return this.g0;
    }

    @Override // defpackage.vq0
    public fb1 getTextInputService() {
        return this.e0;
    }

    @Override // defpackage.vq0
    public wb1 getTextToolbar() {
        return this.o0;
    }

    public View getView() {
        return this;
    }

    @Override // defpackage.vq0
    public ag1 getViewConfiguration() {
        return this.L;
    }

    public final w2 getViewTreeOwners() {
        return (w2) this.V.getValue();
    }

    @Override // defpackage.vq0
    public zg1 getWindowInfo() {
        return this.k;
    }

    public final void k(l80 l80Var, boolean z) {
        this.K.f(l80Var, z);
    }

    public final int l(MotionEvent motionEvent) {
        int actionMasked;
        float[] fArr = this.O;
        removeCallbacks(this.t0);
        try {
            this.Q = AnimationUtils.currentAnimationTimeMillis();
            this.x0.d(this, fArr);
            g60.M(fArr, this.P);
            long jW = f60.w(wk0.a(motionEvent.getX(), motionEvent.getY()), fArr);
            this.S = wk0.a(motionEvent.getRawX() - io0.d(jW), motionEvent.getRawY() - io0.e(jW));
            boolean z = true;
            this.R = true;
            s(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent2 = this.p0;
                boolean z2 = motionEvent2 != null && motionEvent2.getToolType(0) == 3;
                ef efVar = this.z;
                if (motionEvent2 != null) {
                    if ((motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) ? false : true) {
                        if (motionEvent2.getButtonState() != 0 || (actionMasked = motionEvent2.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                            efVar.h();
                        } else if (motionEvent2.getActionMasked() != 10 && z2) {
                            G(motionEvent2, 10, motionEvent2.getEventTime(), true);
                        }
                    }
                }
                boolean z3 = motionEvent.getToolType(0) == 3;
                if (!z2 && z3 && actionMasked2 != 3 && actionMasked2 != 9 && p(motionEvent)) {
                    G(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                MotionEvent motionEvent3 = this.p0;
                if (motionEvent3 != null && motionEvent3.getAction() == 10) {
                    MotionEvent motionEvent4 = this.p0;
                    int pointerId = motionEvent4 != null ? motionEvent4.getPointerId(0) : -1;
                    int action = motionEvent.getAction();
                    zk0 zk0Var = this.y;
                    if (action == 9 && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            zk0Var.c.delete(pointerId);
                            zk0Var.b.delete(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent5 = this.p0;
                        float x = motionEvent5 != null ? motionEvent5.getX() : Float.NaN;
                        MotionEvent motionEvent6 = this.p0;
                        boolean z4 = (x == motionEvent.getX() && (motionEvent6 != null ? motionEvent6.getY() : Float.NaN) == motionEvent.getY()) ? false : true;
                        MotionEvent motionEvent7 = this.p0;
                        if ((motionEvent7 != null ? motionEvent7.getEventTime() : -1L) == motionEvent.getEventTime()) {
                            z = false;
                        }
                        if (z4 || z) {
                            if (pointerId >= 0) {
                                zk0Var.c.delete(pointerId);
                                zk0Var.b.delete(pointerId);
                            }
                            ((fa) ((p7) efVar.c).b).a.g();
                        }
                    }
                }
                this.p0 = MotionEvent.obtainNoHistory(motionEvent);
                int iF = F(motionEvent);
                Trace.endSection();
                this.R = false;
                return iF;
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            this.R = false;
            throw th2;
        }
    }

    public final void n(l80 l80Var) {
        int i = 0;
        this.K.p(l80Var, false);
        lm0 lm0VarV = l80Var.v();
        int i2 = lm0VarV.f;
        if (i2 > 0) {
            Object[] objArr = lm0VarV.d;
            do {
                n((l80) objArr[i]);
                i++;
            } while (i < i2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        tb0 tb0VarA;
        rb0 rb0Var;
        super.onAttachedToWindow();
        this.k.a.setValue(Boolean.valueOf(hasWindowFocus()));
        n(getRoot());
        m(getRoot());
        getSnapshotObserver().a.b();
        m2 m2Var = this.B;
        if (m2Var != null) {
            o8.a.a(m2Var);
        }
        rb0 rb0VarE = go0.e(this);
        sz0 sz0Var = (sz0) s21.E(s21.G(s21.F(this, we1.q), we1.r));
        w2 viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (rb0VarE != null && sz0Var != null && (rb0VarE != (rb0Var = viewTreeOwners.a) || sz0Var != rb0Var))) {
            if (rb0VarE == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (sz0Var == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (tb0VarA = viewTreeOwners.a.a()) != null) {
                tb0VarA.f(this);
            }
            rb0VarE.a().a(this);
            w2 w2Var = new w2(rb0VarE, sz0Var);
            this.U.setValue(w2Var);
            ex exVar = this.W;
            if (exVar != null) {
                exVar.g(w2Var);
            }
            this.W = null;
        }
        int i = isInTouchMode() ? 1 : 2;
        i50 i50Var = this.m0;
        i50Var.getClass();
        i50Var.a.setValue(new g50(i));
        w2 viewTreeOwners2 = getViewTreeOwners();
        tb0 tb0VarA2 = viewTreeOwners2 != null ? viewTreeOwners2.a.a() : null;
        if (tb0VarA2 == null) {
            g60.a0("No lifecycle owner exists");
            throw null;
        }
        tb0VarA2.a(this);
        tb0VarA2.a(this.q);
        getViewTreeObserver().addOnGlobalLayoutListener(this.a0);
        getViewTreeObserver().addOnScrollChangedListener(this.b0);
        getViewTreeObserver().addOnTouchModeChangeListener(this.c0);
        if (Build.VERSION.SDK_INT >= 31) {
            z3.a.b(this);
        }
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        if (this.f0.get() != null) {
            throw new ClassCastException();
        }
        this.d0.getClass();
        return false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.g.setValue(yi0.a(getContext()));
        int i = Build.VERSION.SDK_INT;
        if ((i >= 31 ? configuration.fontWeightAdjustment : 0) != this.j0) {
            this.j0 = i >= 31 ? configuration.fontWeightAdjustment : 0;
            this.i0.setValue(yi0.g(getContext()));
        }
        this.A.g(configuration);
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        if (this.f0.get() != null) {
            throw new ClassCastException();
        }
        this.d0.getClass();
        return null;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        androidx.compose.ui.contentcapture.a aVar = this.q;
        aVar.getClass();
        j4.a.b(aVar, jArr, iArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        p61 p61Var = getSnapshotObserver().a;
        w00 w00Var = p61Var.g;
        if (w00Var != null) {
            w00Var.a();
        }
        synchronized (p61Var.f) {
            lm0 lm0Var = p61Var.f;
            int i = lm0Var.f;
            if (i > 0) {
                Object[] objArr = lm0Var.d;
                int i2 = 0;
                do {
                    o61 o61Var = (o61) objArr[i2];
                    ((am0) o61Var.e.e).a();
                    o61Var.f.a();
                    ((am0) o61Var.k.e).a();
                    o61Var.l.clear();
                    i2++;
                } while (i2 < i);
            }
        }
        w2 viewTreeOwners = getViewTreeOwners();
        tb0 tb0VarA = viewTreeOwners != null ? viewTreeOwners.a.a() : null;
        if (tb0VarA == null) {
            g60.a0("No lifecycle owner exists");
            throw null;
        }
        tb0VarA.f(this.q);
        tb0VarA.f(this);
        m2 m2Var = this.B;
        if (m2Var != null) {
            o8.a.b(m2Var);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.a0);
        getViewTreeObserver().removeOnScrollChangedListener(this.b0);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.c0);
        if (Build.VERSION.SDK_INT >= 31) {
            z3.a.a(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z || hasFocus()) {
            return;
        }
        a aVar = (a) getFocusOwner();
        uv uvVar = aVar.f;
        boolean z2 = uvVar.a;
        sv svVar = aVar.d;
        if (z2) {
            f60.j(svVar, true, true);
            return;
        }
        try {
            uvVar.a = true;
            f60.j(svVar, true, true);
        } finally {
            uv.b(uvVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.K.j(this.w0);
        this.I = null;
        H();
        if (this.G != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i3 - i, i4 - i2);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        bj0 bj0Var = this.K;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                n(getRoot());
            }
            long jI = i(i);
            int i3 = (int) (jI >>> 32);
            int i4 = (int) (jI & 4294967295L);
            long jI2 = i(i2);
            int i5 = (int) (4294967295L & jI2);
            int iMin = Math.min((int) (jI2 >>> 32), 262142);
            int iMin2 = Integer.MAX_VALUE;
            int iMin3 = i5 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i5, 262142);
            int iJ = hm.j(iMin3 == Integer.MAX_VALUE ? iMin : iMin3);
            if (i4 != Integer.MAX_VALUE) {
                iMin2 = Math.min(iJ, i4);
            }
            long jA = hm.a(Math.min(iJ, i3), iMin2, iMin, iMin3);
            rk rkVar = this.I;
            if (rkVar == null) {
                this.I = new rk(jA);
                this.J = false;
            } else if (!rk.b(rkVar.a, jA)) {
                this.J = true;
            }
            bj0Var.q(jA);
            bj0Var.l();
            setMeasuredDimension(getRoot().C.r.d, getRoot().C.r.e);
            if (this.G != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().C.r.d, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().C.r.e, 1073741824));
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        m2 m2Var;
        if (viewStructure == null || (m2Var = this.B) == null) {
            return;
        }
        m8 m8Var = m8.a;
        q8 q8Var = m2Var.b;
        int iA = m8Var.a(viewStructure, q8Var.a.size());
        for (Map.Entry entry : q8Var.a.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            if (entry.getValue() != null) {
                throw new ClassCastException();
            }
            ViewStructure viewStructureB = m8Var.b(viewStructure, iA);
            if (viewStructureB != null) {
                n8 n8Var = n8.a;
                AutofillId autofillIdA = n8Var.a(viewStructure);
                g60.s(autofillIdA);
                n8Var.g(viewStructureB, autofillIdA, iIntValue);
                m8Var.d(viewStructureB, iIntValue, m2Var.a.getContext().getPackageName(), null, null);
                n8Var.h(viewStructureB, 1);
                throw null;
            }
            iA++;
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        LayoutDirection layoutDirection;
        if (this.e) {
            LayoutDirection layoutDirection2 = LayoutDirection.d;
            if (i != 0) {
                layoutDirection = i != 1 ? null : LayoutDirection.e;
            } else {
                layoutDirection = layoutDirection2;
            }
            if (layoutDirection != null) {
                layoutDirection2 = layoutDirection;
            }
            this.k0.setValue(layoutDirection2);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        i01 i01Var;
        if (Build.VERSION.SDK_INT < 31 || (i01Var = this.z0) == null) {
            return;
        }
        i01Var.a(this, getSemanticsOwner(), getCoroutineContext(), consumer);
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        androidx.compose.ui.contentcapture.a aVar = this.q;
        aVar.getClass();
        j4.a.c(aVar, longSparseArray);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        boolean zN;
        this.k.a.setValue(Boolean.valueOf(z));
        this.y0 = true;
        super.onWindowFocusChanged(z);
        if (!z || getShowLayoutBounds() == (zN = d2.n())) {
            return;
        }
        setShowLayoutBounds(zN);
        m(getRoot());
    }

    public final boolean p(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return 0.0f <= x && x <= ((float) getWidth()) && 0.0f <= y && y <= ((float) getHeight());
    }

    public final boolean q(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.p0) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    public final long r(long j) {
        B();
        long jW = f60.w(j, this.O);
        return wk0.a(io0.d(this.S) + io0.d(jW), io0.e(this.S) + io0.e(jW));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        if (isFocused()) {
            return true;
        }
        int iOrdinal = ((a) getFocusOwner()).d.z0().ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return super.requestFocus(i, rect);
        }
        if (iOrdinal != 3) {
            throw new ei();
        }
        ev evVarH0 = wi0.h0(i);
        int i2 = evVarH0 != null ? evVarH0.a : 7;
        Boolean boolC = ((a) getFocusOwner()).c(i2, rect != null ? new vv0(rect.left, rect.top, rect.right, rect.bottom) : null, new f3(i2));
        if (boolC != null) {
            return boolC.booleanValue();
        }
        return false;
    }

    public final void s(boolean z) {
        g3 g3Var;
        bj0 bj0Var = this.K;
        if (bj0Var.b.l() || ((lm0) bj0Var.e.e).l()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z) {
                try {
                    g3Var = this.w0;
                } finally {
                    Trace.endSection();
                }
            } else {
                g3Var = null;
            }
            if (bj0Var.j(g3Var)) {
                requestLayout();
            }
            bj0Var.a(false);
            if (this.x) {
                getViewTreeObserver().dispatchOnGlobalLayout();
                this.x = false;
            }
        }
    }

    public void setAccessibilityEventBatchIntervalMillis(long j) {
        this.p.h = j;
    }

    public final void setConfigurationChangeObserver(ex exVar) {
        this.A = exVar;
    }

    public final void setContentCaptureManager$ui_release(androidx.compose.ui.contentcapture.a aVar) {
        this.q = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [ok0] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [ok0] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [lm0] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [lm0] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public void setCoroutineContext(pl plVar) {
        int i;
        int i2;
        this.i = plVar;
        ok0 ok0Var = (ok0) getRoot().B.f;
        if (ok0Var instanceof g91) {
            ((g91) ok0Var).z0();
        }
        ok0 ok0Var2 = ok0Var.d;
        if (!ok0Var2.p) {
            g60.Z("visitSubtree called on an unattached node");
            throw null;
        }
        ok0 ok0Var3 = ok0Var2.i;
        l80 l80VarU = g60.U(ok0Var);
        int[] iArrCopyOf = new int[16];
        lm0[] lm0VarArr = new lm0[16];
        int i3 = 0;
        while (l80VarU != null) {
            if (ok0Var3 == null) {
                ok0Var3 = (ok0) l80VarU.B.f;
            }
            if ((ok0Var3.g & 16) != 0) {
                while (ok0Var3 != null) {
                    if ((ok0Var3.f & 16) != 0) {
                        ?? N = ok0Var3;
                        ?? lm0Var = 0;
                        while (N != 0) {
                            if (N instanceof rt0) {
                                rt0 rt0Var = (rt0) N;
                                if (rt0Var instanceof g91) {
                                    ((g91) rt0Var).z0();
                                }
                            } else if ((N.f & 16) != 0 && (N instanceof nn)) {
                                ok0 ok0Var4 = ((nn) N).r;
                                int i4 = 0;
                                N = N;
                                lm0Var = lm0Var;
                                while (ok0Var4 != null) {
                                    if ((ok0Var4.f & 16) != 0) {
                                        i4++;
                                        lm0Var = lm0Var;
                                        if (i4 == 1) {
                                            N = ok0Var4;
                                        } else {
                                            if (lm0Var == 0) {
                                                lm0Var = new lm0(new ok0[16]);
                                            }
                                            if (N != 0) {
                                                lm0Var.b(N);
                                                N = 0;
                                            }
                                            lm0Var.b(ok0Var4);
                                        }
                                    }
                                    ok0Var4 = ok0Var4.i;
                                    N = N;
                                    lm0Var = lm0Var;
                                }
                                if (i4 == 1) {
                                }
                            }
                            N = g60.n(lm0Var);
                        }
                    }
                    ok0Var3 = ok0Var3.i;
                }
            }
            lm0 lm0VarV = l80VarU.v();
            if (!lm0VarV.k()) {
                if (i3 >= iArrCopyOf.length) {
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
                    g60.u(iArrCopyOf, "copyOf(this, newSize)");
                    Object[] objArrCopyOf = Arrays.copyOf(lm0VarArr, lm0VarArr.length * 2);
                    g60.u(objArrCopyOf, "copyOf(this, newSize)");
                    lm0VarArr = (lm0[]) objArrCopyOf;
                }
                iArrCopyOf[i3] = lm0VarV.f - 1;
                lm0VarArr[i3] = lm0VarV;
                i3++;
            }
            if (i3 <= 0 || (i2 = iArrCopyOf[(i = i3 - 1)]) < 0) {
                l80VarU = null;
            } else {
                if (i3 <= 0) {
                    throw new IllegalStateException("Cannot call pop() on an empty stack. Guard with a call to isNotEmpty()");
                }
                lm0 lm0Var2 = lm0VarArr[i];
                g60.s(lm0Var2);
                if (i2 > 0) {
                    iArrCopyOf[i] = iArrCopyOf[i] - 1;
                } else if (i2 == 0) {
                    lm0VarArr[i] = null;
                    i3--;
                }
                l80VarU = (l80) lm0Var2.d[i2];
            }
            ok0Var3 = null;
        }
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j) {
        this.Q = j;
    }

    public final void setOnViewTreeOwnersAvailable(ex exVar) {
        w2 viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            exVar.g(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.W = exVar;
    }

    @Override // defpackage.vq0
    public void setShowLayoutBounds(boolean z) {
        this.F = z;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void t(l80 l80Var, long j) {
        bj0 bj0Var = this.K;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            bj0Var.k(l80Var, j);
            if (!bj0Var.b.l()) {
                bj0Var.a(false);
                if (this.x) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.x = false;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void u(uq0 uq0Var, boolean z) {
        ArrayList arrayList = this.u;
        if (!z) {
            if (this.w) {
                return;
            }
            arrayList.remove(uq0Var);
            ArrayList arrayList2 = this.v;
            if (arrayList2 != null) {
                arrayList2.remove(uq0Var);
                return;
            }
            return;
        }
        if (!this.w) {
            arrayList.add(uq0Var);
            return;
        }
        ArrayList arrayList3 = this.v;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            this.v = arrayList3;
        }
        arrayList3.add(uq0Var);
    }

    public final void v() {
        if (this.C) {
            p61 p61Var = getSnapshotObserver().a;
            synchronized (p61Var.f) {
                try {
                    lm0 lm0Var = p61Var.f;
                    int i = lm0Var.f;
                    int i2 = 0;
                    for (int i3 = 0; i3 < i; i3++) {
                        o61 o61Var = (o61) lm0Var.d[i3];
                        o61Var.e();
                        if (!(o61Var.f.e != 0)) {
                            i2++;
                        } else if (i2 > 0) {
                            Object[] objArr = lm0Var.d;
                            objArr[i3 - i2] = objArr[i3];
                        }
                    }
                    int i4 = i - i2;
                    j8.c0(lm0Var.d, i4, i);
                    lm0Var.f = i4;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.C = false;
        }
        AndroidViewsHandler androidViewsHandler = this.G;
        if (androidViewsHandler != null) {
            h(androidViewsHandler);
        }
        while (this.s0.l()) {
            int i5 = this.s0.f;
            for (int i6 = 0; i6 < i5; i6++) {
                Object[] objArr2 = this.s0.d;
                cx cxVar = (cx) objArr2[i6];
                objArr2[i6] = null;
                if (cxVar != null) {
                    cxVar.a();
                }
            }
            this.s0.o(0, i5);
        }
    }

    public final vv0 w() {
        if (isFocused()) {
            sv svVarF = g60.F(((a) getFocusOwner()).d);
            if (svVarF != null) {
                return g60.I(svVarF);
            }
            return null;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return wi0.r(viewFindFocus);
        }
        return null;
    }

    public final void x(l80 l80Var) {
        v3 v3Var = this.p;
        v3Var.y = true;
        if (v3Var.t()) {
            v3Var.v(l80Var);
        }
        androidx.compose.ui.contentcapture.a aVar = this.q;
        aVar.k = true;
        if (aVar.g() && aVar.l.add(l80Var)) {
            aVar.m.n(ie1.a);
        }
    }

    public final void y(l80 l80Var, boolean z, boolean z2, boolean z3) {
        l80 l80VarS;
        l80 l80VarS2;
        q80 q80Var;
        m80 m80Var;
        bj0 bj0Var = this.K;
        if (!z) {
            if (bj0Var.p(l80Var, z2) && z3) {
                D(l80Var);
                return;
            }
            return;
        }
        bj0Var.getClass();
        if (l80Var.f == null) {
            g60.Z("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
            throw null;
        }
        s80 s80Var = l80Var.C;
        int iOrdinal = s80Var.c.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return;
            }
            if (iOrdinal != 2 && iOrdinal != 3) {
                if (iOrdinal != 4) {
                    throw new ei();
                }
                if (!s80Var.g || z2) {
                    s80Var.g = true;
                    s80Var.d = true;
                    if (l80Var.L) {
                        return;
                    }
                    boolean zP = g60.p(l80Var.F(), Boolean.TRUE);
                    q7 q7Var = bj0Var.b;
                    if ((zP || (s80Var.g && (l80Var.q() == LayoutNode$UsageByParent.d || !((q80Var = s80Var.s) == null || (m80Var = q80Var.s) == null || !m80Var.e())))) && ((l80VarS = l80Var.s()) == null || !l80VarS.C.g)) {
                        q7Var.h(l80Var, true);
                    } else if ((l80Var.E() || bj0.h(l80Var)) && ((l80VarS2 = l80Var.s()) == null || !l80VarS2.C.d)) {
                        q7Var.h(l80Var, false);
                    }
                    if (bj0Var.d || !z3) {
                        return;
                    }
                    D(l80Var);
                    return;
                }
                return;
            }
        }
        bj0Var.h.b(new aj0(l80Var, true, z2));
    }

    public final void z(l80 l80Var, boolean z, boolean z2) {
        bj0 bj0Var = this.K;
        if (!z) {
            bj0Var.getClass();
            int iOrdinal = l80Var.C.c.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                return;
            }
            if (iOrdinal != 4) {
                throw new ei();
            }
            s80 s80Var = l80Var.C;
            if (!z2 && l80Var.E() == s80Var.r.u && (s80Var.d || s80Var.e)) {
                return;
            }
            s80Var.e = true;
            s80Var.f = true;
            if (!l80Var.L && s80Var.r.u) {
                l80 l80VarS = l80Var.s();
                if ((l80VarS == null || !l80VarS.C.e) && (l80VarS == null || !l80VarS.C.d)) {
                    bj0Var.b.h(l80Var, false);
                }
                if (bj0Var.d) {
                    return;
                }
                D(null);
                return;
            }
            return;
        }
        bj0Var.getClass();
        int iOrdinal2 = l80Var.C.c.ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                return;
            }
            if (iOrdinal2 != 2) {
                if (iOrdinal2 == 3) {
                    return;
                }
                if (iOrdinal2 != 4) {
                    throw new ei();
                }
            }
        }
        s80 s80Var2 = l80Var.C;
        if ((s80Var2.g || s80Var2.h) && !z2) {
            return;
        }
        s80Var2.h = true;
        s80Var2.i = true;
        s80Var2.e = true;
        s80Var2.f = true;
        if (l80Var.L) {
            return;
        }
        l80 l80VarS2 = l80Var.s();
        boolean zP = g60.p(l80Var.F(), Boolean.TRUE);
        q7 q7Var = bj0Var.b;
        if (zP && ((l80VarS2 == null || !l80VarS2.C.g) && (l80VarS2 == null || !l80VarS2.C.h))) {
            q7Var.h(l80Var, true);
        } else if (l80Var.E() && ((l80VarS2 == null || !l80VarS2.C.e) && (l80VarS2 == null || !l80VarS2.C.d))) {
            q7Var.h(l80Var, false);
        }
        if (bj0Var.d) {
            return;
        }
        D(null);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        g60.s(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // defpackage.vq0
    public l2 getAccessibilityManager() {
        return this.r;
    }

    @Override // defpackage.vq0
    public r2 getClipboardManager() {
        return this.D;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i;
        layoutParamsGenerateDefaultLayoutParams.height = i2;
        addViewInLayout(view, -1, layoutParamsGenerateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }
}
