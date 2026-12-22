package defpackage;

import android.util.Log;
import android.view.ViewParent;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ef {
    public boolean a;
    public Object b;
    public Object c = f60.a(0.0f);
    public Object d = new ArrayList();
    public Object e;

    /* JADX WARN: Multi-variable type inference failed */
    public ef(boolean z, cx cxVar) {
        this.a = z;
        this.b = (s70) cxVar;
    }

    public boolean a(float f, float f2) {
        ViewParent viewParentE;
        if (!this.a || (viewParentE = e(0)) == null) {
            return false;
        }
        try {
            return kg1.b(viewParentE, (NestedScrollView) this.d, f, f2);
        } catch (AbstractMethodError e) {
            Log.e("ViewParentCompat", "ViewParent " + viewParentE + " does not implement interface method onNestedPreFling", e);
            return false;
        }
    }

    public boolean b(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        ViewParent viewParentE;
        int i4;
        int i5;
        if (!this.a || (viewParentE = e(i3)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        NestedScrollView nestedScrollView = (NestedScrollView) this.d;
        if (iArr2 != null) {
            nestedScrollView.getLocationInWindow(iArr2);
            i4 = iArr2[0];
            i5 = iArr2[1];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (iArr == null) {
            if (((int[]) this.e) == null) {
                this.e = new int[2];
            }
            iArr = (int[]) this.e;
        }
        iArr[0] = 0;
        iArr[1] = 0;
        if (viewParentE instanceof mn0) {
            ((mn0) viewParentE).i(i, i2, i3, iArr);
        } else if (i3 == 0) {
            try {
                kg1.c(viewParentE, nestedScrollView, i, i2, iArr);
            } catch (AbstractMethodError e) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentE + " does not implement interface method onNestedPreScroll", e);
            }
        }
        if (iArr2 != null) {
            nestedScrollView.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i4;
            iArr2[1] = iArr2[1] - i5;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    public boolean c(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent viewParentE;
        int i6;
        int i7;
        int[] iArr3;
        if (!this.a || (viewParentE = e(i5)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        NestedScrollView nestedScrollView = (NestedScrollView) this.d;
        if (iArr != null) {
            nestedScrollView.getLocationInWindow(iArr);
            i6 = iArr[0];
            i7 = iArr[1];
        } else {
            i6 = 0;
            i7 = 0;
        }
        if (iArr2 == null) {
            if (((int[]) this.e) == null) {
                this.e = new int[2];
            }
            int[] iArr4 = (int[]) this.e;
            iArr4[0] = 0;
            iArr4[1] = 0;
            iArr3 = iArr4;
        } else {
            iArr3 = iArr2;
        }
        boolean z = viewParentE instanceof mn0;
        if (z) {
            ((mn0) viewParentE).d(i, i2, i3, i4, i5, iArr3);
        } else {
            iArr3[0] = iArr3[0] + i3;
            iArr3[1] = iArr3[1] + i4;
            if (z) {
                ((mn0) viewParentE).g(i, i2, i3, i4, i5);
            } else if (i5 == 0) {
                try {
                    kg1.d(viewParentE, nestedScrollView, i, i2, i3, i4);
                } catch (AbstractMethodError e) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentE + " does not implement interface method onNestedScroll", e);
                }
            }
        }
        if (iArr != null) {
            nestedScrollView.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i6;
            iArr[1] = iArr[1] - i7;
        }
        return true;
    }

    public void d(n80 n80Var, float f, long j) {
        float fFloatValue = ((Number) ((j6) this.c).c()).floatValue();
        if (fFloatValue > 0.0f) {
            long jB = sg.b(fFloatValue, j);
            if (!this.a) {
                n80Var.Y(jB, f, (120 & 4) != 0 ? n80Var.t() : 0L, 1.0f, bu.q, null, 3);
                return;
            }
            yd ydVar = n80Var.d;
            float fD = g41.d(ydVar.f());
            float fB = g41.b(ydVar.f());
            p7 p7Var = ydVar.e;
            long jN = p7Var.n();
            p7Var.h().f();
            try {
                ((p7) ((d1) p7Var.a).e).h().n(0.0f, 0.0f, fD, fB, 1);
                n80Var.Y(jB, f, (120 & 4) != 0 ? n80Var.t() : 0L, 1.0f, bu.q, null, 3);
            } finally {
                p7Var.h().a();
                p7Var.x(jN);
            }
        }
    }

    public ViewParent e(int i) {
        if (i == 0) {
            return (ViewParent) this.b;
        }
        if (i != 1) {
            return null;
        }
        return (ViewParent) this.c;
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [cx, s70] */
    public void f(b60 b60Var, wl wlVar) {
        float f;
        boolean z = b60Var instanceof a40;
        ArrayList arrayList = (ArrayList) this.d;
        if (z) {
            arrayList.add(b60Var);
        } else if (b60Var instanceof b40) {
            arrayList.remove(((b40) b60Var).a);
        } else if (b60Var instanceof hv) {
            arrayList.add(b60Var);
        } else if (b60Var instanceof iv) {
            arrayList.remove(((iv) b60Var).a);
        } else if (b60Var instanceof bq) {
            arrayList.add(b60Var);
        } else if (b60Var instanceof cq) {
            arrayList.remove(((cq) b60Var).a);
        } else if (!(b60Var instanceof aq)) {
            return;
        } else {
            arrayList.remove(((aq) b60Var).a);
        }
        g60.v(arrayList, "<this>");
        b60 b60Var2 = (b60) (arrayList.isEmpty() ? null : r71.c(1, arrayList));
        if (g60.p((b60) this.e, b60Var2)) {
            return;
        }
        if (b60Var2 != null) {
            nx0 nx0Var = (nx0) ((s70) this.b).a();
            if (z) {
                f = nx0Var.c;
            } else if (b60Var instanceof hv) {
                f = nx0Var.b;
            } else {
                f = b60Var instanceof bq ? nx0Var.a : 0.0f;
            }
            nd1 nd1Var = ay0.a;
            boolean z2 = b60Var2 instanceof a40;
            nd1 nd1Var2 = ay0.a;
            if (!z2 && ((b60Var2 instanceof hv) || (b60Var2 instanceof bq))) {
                nd1Var2 = new nd1(45, rq.b, 2);
            }
            yi0.y(wlVar, null, null, new s71(this, f, nd1Var2, null), 3);
        } else {
            b60 b60Var3 = (b60) this.e;
            nd1 nd1Var3 = ay0.a;
            boolean z3 = b60Var3 instanceof a40;
            nd1 nd1Var4 = ay0.a;
            if (!z3 && !(b60Var3 instanceof hv) && (b60Var3 instanceof bq)) {
                nd1Var4 = new nd1(150, rq.b, 2);
            }
            yi0.y(wlVar, null, null, new t71(this, nd1Var4, null), 3);
        }
        this.e = b60Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int g(q7 q7Var, AndroidComposeView androidComposeView, boolean z) {
        int i;
        byte b;
        p7 p7Var;
        int i2;
        y30 y30Var = (y30) this.e;
        if (this.a) {
            return 0;
        }
        try {
            this.a = true;
            uv uvVarY = ((d1) this.d).y(q7Var, androidComposeView);
            ee0 ee0Var = (ee0) uvVarY.b;
            int iC = ee0Var.c();
            while (true) {
                if (i >= iC) {
                    b = true;
                    break;
                }
                ot0 ot0Var = (ot0) ee0Var.d(i);
                i = (ot0Var.d || ot0Var.h) ? 0 : i + 1;
                b = false;
                break;
            }
            int iC2 = ee0Var.c();
            int i3 = 0;
            while (true) {
                p7Var = (p7) this.c;
                if (i3 >= iC2) {
                    break;
                }
                ot0 ot0Var2 = (ot0) ee0Var.d(i3);
                if (b != false || vn0.h(ot0Var2)) {
                    ((l80) this.b).w(ot0Var2.c, (y30) this.e, go0.b(ot0Var2.i, 1), true);
                    if (!y30Var.isEmpty()) {
                        p7Var.a(ot0Var2.a, y30Var, vn0.h(ot0Var2));
                        y30Var.clear();
                    }
                }
                i3++;
            }
            ((fa) p7Var.b).d();
            boolean zD = p7Var.d(uvVarY, z);
            if (!uvVarY.a) {
                int iC3 = ee0Var.c();
                for (int i4 = 0; i4 < iC3; i4++) {
                    ot0 ot0Var3 = (ot0) ee0Var.d(i4);
                    if (!io0.b(vn0.t(ot0Var3, true), 0L) && ot0Var3.b()) {
                        i2 = 2;
                        int i5 = (zD ? 1 : 0) | i2;
                        this.a = false;
                        return i5;
                    }
                }
            }
            i2 = 0;
            int i6 = (zD ? 1 : 0) | i2;
            this.a = false;
            return i6;
        } catch (Throwable th) {
            this.a = false;
            throw th;
        }
    }

    public void h() {
        if (this.a) {
            return;
        }
        ee0 ee0Var = (ee0) ((d1) this.d).e;
        int i = ee0Var.g;
        Object[] objArr = ee0Var.f;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            objArr[i3] = null;
        }
        ee0Var.g = 0;
        ee0Var.d = false;
        p7 p7Var = (p7) this.c;
        lm0 lm0Var = ((fa) p7Var.b).a;
        int i4 = lm0Var.f;
        if (i4 > 0) {
            Object[] objArr2 = lm0Var.d;
            do {
                ((on0) objArr2[i2]).f();
                i2++;
            } while (i2 < i4);
        }
        ((fa) p7Var.b).a.g();
    }

    public void i(int i, int i2) {
        if (i >= 0.0f) {
            ((or0) this.b).h(i);
            ((v90) this.e).a(i);
            ((or0) this.c).h(i2);
        } else {
            throw new IllegalArgumentException(("Index should be non-negative (" + i + ')').toString());
        }
    }
}
