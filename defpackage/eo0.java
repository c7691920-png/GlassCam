package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Trace;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.a;
import androidx.compose.ui.platform.ViewLayer;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public abstract class eo0 {
    public static long a;
    public static Method b;

    public static final int a(int i, int[] iArr) {
        int length = iArr.length - 1;
        int i2 = 0;
        while (i2 <= length) {
            int i3 = (i2 + length) >>> 1;
            int i4 = iArr[i3];
            if (i > i4) {
                i2 = i3 + 1;
            } else {
                if (i >= i4) {
                    return i3;
                }
                length = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final int b(float f) {
        return Math.round((float) Math.ceil(f));
    }

    public static gm0 c() {
        return wk0.E(ie1.a, d2.G);
    }

    public static final boolean d(int i, int i2) {
        return i == i2;
    }

    public static final boolean e(int i, int i2) {
        return i == i2;
    }

    public static final qy0 f(zi0 zi0Var) {
        Object objM = zi0Var.m();
        if (objM instanceof qy0) {
            return (qy0) objM;
        }
        return null;
    }

    public static final float g(qy0 qy0Var) {
        if (qy0Var != null) {
            return qy0Var.a;
        }
        return 0.0f;
    }

    public static final boolean h(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    public static boolean i() {
        try {
            if (b == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (b == null) {
                a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) b.invoke(null, Long.valueOf(a))).booleanValue();
        } catch (Exception e) {
            if (!(e instanceof InvocationTargetException)) {
                Log.v("Trace", "Unable to call isTagEnabled via reflection", e);
                return false;
            }
            Throwable cause = e.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static final boolean j(oq0 oq0Var, float f, float f2, tr0 tr0Var, tr0 tr0Var2) {
        boolean zL;
        if (!(oq0Var instanceof mq0)) {
            if (!(oq0Var instanceof nq0)) {
                if (oq0Var instanceof lq0) {
                    return k(((lq0) oq0Var).a, f, f2, tr0Var, tr0Var2);
                }
                throw new ei();
            }
            my0 my0Var = ((nq0) oq0Var).a;
            float f3 = my0Var.a;
            if (f < f3) {
                return false;
            }
            float f4 = my0Var.c;
            if (f >= f4) {
                return false;
            }
            float f5 = my0Var.b;
            if (f2 < f5) {
                return false;
            }
            float f6 = my0Var.d;
            if (f2 >= f6) {
                return false;
            }
            long j = my0Var.e;
            float fB = ll.b(j);
            long j2 = my0Var.f;
            if (ll.b(j2) + fB <= my0Var.b()) {
                long j3 = my0Var.h;
                float fB2 = ll.b(j3);
                long j4 = my0Var.g;
                if (ll.b(j4) + fB2 <= my0Var.b()) {
                    if (ll.c(j3) + ll.c(j) <= my0Var.a()) {
                        if (ll.c(j4) + ll.c(j2) <= my0Var.a()) {
                            float fB3 = ll.b(j) + f3;
                            float fC = ll.c(j) + f5;
                            float fB4 = f4 - ll.b(j2);
                            float fC2 = f5 + ll.c(j2);
                            float fB5 = f4 - ll.b(j4);
                            float fC3 = f6 - ll.c(j4);
                            float fC4 = f6 - ll.c(j3);
                            float fB6 = ll.b(j3) + f3;
                            if (f < fB3 && f2 < fC) {
                                zL = l(f, f2, my0Var.e, fB3, fC);
                            } else if (f < fB6 && f2 > fC4) {
                                zL = l(f, f2, my0Var.h, fB6, fC4);
                            } else if (f > fB4 && f2 < fC2) {
                                zL = l(f, f2, my0Var.f, fB4, fC2);
                            } else if (f > fB5 && f2 > fC3) {
                                zL = l(f, f2, my0Var.g, fB5, fC3);
                            }
                            return zL;
                        }
                    }
                }
            }
            tr0 tr0VarC = tr0Var2 == null ? yi0.c() : tr0Var2;
            tr0.a(tr0VarC, my0Var);
            return k(tr0VarC, f, f2, tr0Var, tr0Var2);
        }
        vv0 vv0Var = ((mq0) oq0Var).a;
        if (vv0Var.a > f || f >= vv0Var.c || vv0Var.b > f2 || f2 >= vv0Var.d) {
            return false;
        }
        return true;
    }

    public static final boolean k(tr0 tr0Var, float f, float f2, tr0 tr0Var2, tr0 tr0Var3) {
        vv0 vv0Var = new vv0(f - 0.005f, f2 - 0.005f, f + 0.005f, f2 + 0.005f);
        if (tr0Var2 == null) {
            tr0Var2 = yi0.c();
        }
        tr0.b(tr0Var2, vv0Var);
        if (tr0Var3 == null) {
            tr0Var3 = yi0.c();
        }
        h5 h5Var = (h5) tr0Var3;
        h5Var.d(tr0Var, tr0Var2, 1);
        boolean zIsEmpty = h5Var.a.isEmpty();
        h5Var.e();
        ((h5) tr0Var2).e();
        return !zIsEmpty;
    }

    public static final boolean l(float f, float f2, long j, float f3, float f4) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        float fB = ll.b(j);
        float fC = ll.c(j);
        return ((f6 * f6) / (fC * fC)) + ((f5 * f5) / (fB * fB)) <= 1.0f;
    }

    public static final pk0 m(pk0 pk0Var, h11 h11Var, Orientation orientation, boolean z, boolean z2, um umVar, ol0 ol0Var, sj sjVar) {
        tq0 tq0Var;
        Context context = (Context) sjVar.k(i4.b);
        rq0 rq0Var = (rq0) sjVar.k(sq0.a);
        if (rq0Var != null) {
            sjVar.U(1586021609);
            boolean zF = sjVar.f(context) | sjVar.f(rq0Var);
            Object objK = sjVar.K();
            if (zF || objK == nj.a) {
                objK = new o4(context, rq0Var);
                sjVar.d0(objK);
            }
            sjVar.p(false);
            tq0Var = (o4) objK;
        } else {
            sjVar.U(1586120933);
            sjVar.p(false);
            tq0Var = d2.I;
        }
        Orientation orientation2 = Orientation.d;
        pk0 pk0VarH = pk0Var.h(orientation == orientation2 ? fg.c : fg.b).h(tq0Var.i());
        boolean z3 = !z2;
        if (((LayoutDirection) sjVar.k(dk.l)) == LayoutDirection.e && orientation != orientation2) {
            z3 = z2;
        }
        return a.b(pk0VarH, h11Var, orientation, tq0Var, z, z3, umVar, ol0Var, null);
    }

    public static final Object n(f01 f01Var, f01 f01Var2, gx gxVar) throws Throwable {
        Object diVar;
        Object objU;
        try {
            od1.u(2, gxVar);
            diVar = gxVar.f(f01Var2, f01Var);
        } catch (Throwable th) {
            diVar = new di(th, false);
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        if (diVar == coroutineSingletons || (objU = f01Var.U(diVar)) == f60.l) {
            return coroutineSingletons;
        }
        if (objU instanceof di) {
            throw ((di) objU).a;
        }
        return f60.T(objU);
    }

    public static final int o(int i) {
        int i2 = 306783378 & i;
        int i3 = 613566756 & i;
        return (i & (-920350135)) | (i3 >> 1) | i2 | ((i2 << 1) & i3);
    }

    public static void p(View view) {
        try {
            if (!ViewLayer.v) {
                ViewLayer.v = true;
                if (Build.VERSION.SDK_INT < 28) {
                    ViewLayer.t = View.class.getDeclaredMethod("updateDisplayListIfDirty", null);
                    ViewLayer.u = View.class.getDeclaredField("mRecreateDisplayList");
                } else {
                    ViewLayer.t = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                    ViewLayer.u = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                }
                Method method = ViewLayer.t;
                if (method != null) {
                    method.setAccessible(true);
                }
                Field field = ViewLayer.u;
                if (field != null) {
                    field.setAccessible(true);
                }
            }
            Field field2 = ViewLayer.u;
            if (field2 != null) {
                field2.setBoolean(view, true);
            }
            Method method2 = ViewLayer.t;
            if (method2 != null) {
                method2.invoke(view, null);
            }
        } catch (Throwable unused) {
            ViewLayer.w = true;
        }
    }
}
