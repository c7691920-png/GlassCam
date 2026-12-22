package defpackage;

import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class qf1 {
    public static void a(View view, tf1 tf1Var) {
        e41 e41Var = (e41) view.getTag(2131034189);
        if (e41Var == null) {
            e41Var = new e41();
            view.setTag(2131034189, e41Var);
        }
        Objects.requireNonNull(tf1Var);
        View.OnUnhandledKeyEventListener pf1Var = new pf1();
        e41Var.put(tf1Var, pf1Var);
        view.addOnUnhandledKeyEventListener(pf1Var);
    }

    public static CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    public static boolean c(View view) {
        return view.isAccessibilityHeading();
    }

    public static boolean d(View view) {
        return view.isScreenReaderFocusable();
    }

    public static void e(View view, tf1 tf1Var) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        e41 e41Var = (e41) view.getTag(2131034189);
        if (e41Var == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) e41Var.get(tf1Var)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    public static <T> T f(View view, int i) {
        return (T) view.requireViewById(i);
    }

    public static void g(View view, boolean z) {
        view.setAccessibilityHeading(z);
    }

    public static void h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void i(View view, p8 p8Var) {
        view.setAutofillId(null);
    }

    public static void j(View view, boolean z) {
        view.setScreenReaderFocusable(z);
    }
}
