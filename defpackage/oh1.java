package defpackage;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class oh1 extends uh1 {
    public static boolean h = false;
    public static Method i;
    public static Class j;
    public static Field k;
    public static Field l;
    public final WindowInsets c;
    public k50[] d;
    public k50 e;
    public wh1 f;
    public k50 g;

    public oh1(wh1 wh1Var, WindowInsets windowInsets) {
        super(wh1Var);
        this.e = null;
        this.c = windowInsets;
    }

    @SuppressLint({"WrongConstant"})
    private k50 s(int i2, boolean z) {
        k50 k50VarA = k50.e;
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                k50VarA = k50.a(k50VarA, t(i3, z));
            }
        }
        return k50VarA;
    }

    private k50 u() {
        wh1 wh1Var = this.f;
        return wh1Var != null ? wh1Var.a.i() : k50.e;
    }

    private k50 v(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!h) {
            x();
        }
        Method method = i;
        if (method != null && j != null && k != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) k.get(l.get(objInvoke));
                if (rect != null) {
                    return k50.b(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    private static void x() {
        try {
            i = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            j = cls;
            k = cls.getDeclaredField("mVisibleInsets");
            l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            k.setAccessible(true);
            l.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        h = true;
    }

    @Override // defpackage.uh1
    public void d(View view) {
        k50 k50VarV = v(view);
        if (k50VarV == null) {
            k50VarV = k50.e;
        }
        y(k50VarV);
    }

    @Override // defpackage.uh1
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.g, ((oh1) obj).g);
        }
        return false;
    }

    @Override // defpackage.uh1
    public k50 f(int i2) {
        return s(i2, false);
    }

    @Override // defpackage.uh1
    public k50 g(int i2) {
        return s(i2, true);
    }

    @Override // defpackage.uh1
    public final k50 k() {
        if (this.e == null) {
            WindowInsets windowInsets = this.c;
            this.e = k50.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.e;
    }

    @Override // defpackage.uh1
    public boolean n() {
        return this.c.isRound();
    }

    @Override // defpackage.uh1
    @SuppressLint({"WrongConstant"})
    public boolean o(int i2) {
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0 && !w(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.uh1
    public void p(k50[] k50VarArr) {
        this.d = k50VarArr;
    }

    @Override // defpackage.uh1
    public void q(wh1 wh1Var) {
        this.f = wh1Var;
    }

    public k50 t(int i2, boolean z) {
        k50 k50VarI;
        int i3;
        if (i2 == 1) {
            return z ? k50.b(0, Math.max(u().b, k().b), 0, 0) : k50.b(0, k().b, 0, 0);
        }
        if (i2 == 2) {
            if (z) {
                k50 k50VarU = u();
                k50 k50VarI2 = i();
                return k50.b(Math.max(k50VarU.a, k50VarI2.a), 0, Math.max(k50VarU.c, k50VarI2.c), Math.max(k50VarU.d, k50VarI2.d));
            }
            k50 k50VarK = k();
            wh1 wh1Var = this.f;
            k50VarI = wh1Var != null ? wh1Var.a.i() : null;
            int iMin = k50VarK.d;
            if (k50VarI != null) {
                iMin = Math.min(iMin, k50VarI.d);
            }
            return k50.b(k50VarK.a, 0, k50VarK.c, iMin);
        }
        k50 k50Var = k50.e;
        if (i2 == 8) {
            k50[] k50VarArr = this.d;
            k50VarI = k50VarArr != null ? k50VarArr[wk0.A(8)] : null;
            if (k50VarI != null) {
                return k50VarI;
            }
            k50 k50VarK2 = k();
            k50 k50VarU2 = u();
            int i4 = k50VarK2.d;
            if (i4 > k50VarU2.d) {
                return k50.b(0, 0, 0, i4);
            }
            k50 k50Var2 = this.g;
            return (k50Var2 == null || k50Var2.equals(k50Var) || (i3 = this.g.d) <= k50VarU2.d) ? k50Var : k50.b(0, 0, 0, i3);
        }
        if (i2 == 16) {
            return j();
        }
        if (i2 == 32) {
            return h();
        }
        if (i2 == 64) {
            return l();
        }
        if (i2 != 128) {
            return k50Var;
        }
        wh1 wh1Var2 = this.f;
        po poVarE = wh1Var2 != null ? wh1Var2.a.e() : e();
        if (poVarE == null) {
            return k50Var;
        }
        int i5 = Build.VERSION.SDK_INT;
        return k50.b(i5 >= 28 ? no.d(poVarE.a) : 0, i5 >= 28 ? no.f(poVarE.a) : 0, i5 >= 28 ? no.e(poVarE.a) : 0, i5 >= 28 ? no.c(poVarE.a) : 0);
    }

    public boolean w(int i2) {
        if (i2 != 1 && i2 != 2) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 8 && i2 != 128) {
                return true;
            }
        }
        return !t(i2, false).equals(k50.e);
    }

    public void y(k50 k50Var) {
        this.g = k50Var;
    }
}
