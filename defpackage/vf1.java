package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import java.lang.reflect.Field;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class vf1 {
    public static Field a = null;
    public static boolean b = false;

    static {
        new WeakHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034 A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #0 {all -> 0x0037, blocks: (B:15:0x002a, B:17:0x0034), top: B:31:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    public static void a(ViewGroup viewGroup, n0 n0Var) {
        Object obj;
        View.AccessibilityDelegate accessibilityDelegateA;
        if (n0Var == null) {
            if (Build.VERSION.SDK_INT >= 29) {
                accessibilityDelegateA = rf1.a(viewGroup);
            } else if (b) {
                accessibilityDelegateA = null;
            } else if (a == null) {
                try {
                    Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                    a = declaredField;
                    declaredField.setAccessible(true);
                    try {
                        obj = a.get(viewGroup);
                        if (obj instanceof View.AccessibilityDelegate) {
                            accessibilityDelegateA = (View.AccessibilityDelegate) obj;
                        } else {
                            accessibilityDelegateA = null;
                        }
                    } catch (Throwable unused) {
                        b = true;
                    }
                } catch (Throwable unused2) {
                    b = true;
                }
            } else {
                obj = a.get(viewGroup);
                if (obj instanceof View.AccessibilityDelegate) {
                    accessibilityDelegateA = (View.AccessibilityDelegate) obj;
                } else {
                    accessibilityDelegateA = null;
                }
            }
            if (accessibilityDelegateA instanceof m0) {
                n0Var = new n0();
            }
        }
        if (viewGroup.getImportantForAccessibility() == 0) {
            viewGroup.setImportantForAccessibility(1);
        }
        viewGroup.setAccessibilityDelegate(n0Var != null ? n0Var.b : null);
    }

    public static void b(View view, l50 l50Var) {
        if (Build.VERSION.SDK_INT >= 30) {
            view.setWindowInsetsAnimationCallback(l50Var != null ? new fh1(l50Var) : null);
            return;
        }
        PathInterpolator pathInterpolator = eh1.d;
        Object tag = view.getTag(2131034182);
        if (l50Var == null) {
            view.setTag(2131034190, null);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener(null);
                return;
            }
            return;
        }
        View.OnApplyWindowInsetsListener dh1Var = new dh1(view, l50Var);
        view.setTag(2131034190, dh1Var);
        if (tag == null) {
            view.setOnApplyWindowInsetsListener(dh1Var);
        }
    }
}
