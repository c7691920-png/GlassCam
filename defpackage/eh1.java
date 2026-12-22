package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;

/* JADX INFO: loaded from: classes.dex */
public final class eh1 extends hh1 {
    public static final PathInterpolator d = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final xt e = new xt(xt.c);
    public static final DecelerateInterpolator f = new DecelerateInterpolator();

    public static void d(View view, ih1 ih1Var) {
        l50 l50VarI = i(view);
        if (l50VarI != null) {
            l50VarI.b(ih1Var);
            if (l50VarI.e == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                d(viewGroup.getChildAt(i), ih1Var);
            }
        }
    }

    public static void e(View view, WindowInsets windowInsets, boolean z) {
        l50 l50VarI = i(view);
        if (l50VarI != null) {
            l50VarI.d = windowInsets;
            if (!z) {
                z = true;
                l50VarI.g = true;
                l50VarI.h = true;
                if (l50VarI.e != 0) {
                    z = false;
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                e(viewGroup.getChildAt(i), windowInsets, z);
            }
        }
    }

    public static void f(View view, wh1 wh1Var) {
        l50 l50VarI = i(view);
        if (l50VarI != null) {
            xh1 xh1Var = l50VarI.f;
            xh1.a(xh1Var, wh1Var);
            if (xh1Var.r) {
                wh1Var = wh1.b;
            }
            if (l50VarI.e == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                f(viewGroup.getChildAt(i), wh1Var);
            }
        }
    }

    public static void g(View view) {
        l50 l50VarI = i(view);
        if (l50VarI != null) {
            l50VarI.g = false;
            if (l50VarI.e == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                g(viewGroup.getChildAt(i));
            }
        }
    }

    public static WindowInsets h(View view, WindowInsets windowInsets) {
        return view.getTag(2131034182) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static l50 i(View view) {
        Object tag = view.getTag(2131034190);
        if (tag instanceof dh1) {
            return ((dh1) tag).a;
        }
        return null;
    }
}
