package defpackage;

import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.ui.platform.AbstractComposeView;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class l3 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ l3(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.d) {
            case 0:
                v3 v3Var = (v3) this.e;
                AccessibilityManager accessibilityManager = v3Var.g;
                accessibilityManager.addAccessibilityStateChangeListener(v3Var.i);
                accessibilityManager.addTouchExplorationStateChangeListener(v3Var.j);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean z;
        switch (this.d) {
            case 0:
                v3 v3Var = (v3) this.e;
                v3Var.l.removeCallbacks(v3Var.K);
                AccessibilityManager accessibilityManager = v3Var.g;
                accessibilityManager.removeAccessibilityStateChangeListener(v3Var.i);
                accessibilityManager.removeTouchExplorationStateChangeListener(v3Var.j);
                break;
            case 1:
                AbstractComposeView abstractComposeView = (AbstractComposeView) this.e;
                g60.v(abstractComposeView, "<this>");
                Iterator it = s21.F(abstractComposeView.getParent(), dg1.l).iterator();
                while (true) {
                    z = false;
                    if (it.hasNext()) {
                        Object obj = (ViewParent) it.next();
                        if (obj instanceof View) {
                            View view2 = (View) obj;
                            g60.v(view2, "<this>");
                            Object tag = view2.getTag(2131034166);
                            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                            if (bool != null ? bool.booleanValue() : false) {
                                z = true;
                            }
                        }
                    }
                }
                if (!z) {
                    qi1 qi1Var = abstractComposeView.f;
                    if (qi1Var != null) {
                        qi1Var.e();
                    }
                    abstractComposeView.f = null;
                    abstractComposeView.requestLayout();
                }
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((g71) this.e).a(null);
                break;
        }
    }
}
