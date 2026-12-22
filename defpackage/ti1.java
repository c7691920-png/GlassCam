package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.platform.AndroidComposeView;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class ti1 {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    /* JADX WARN: Code duplicated, block: B:23:0x008d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0092  */
    /* JADX WARN: Code duplicated, block: B:28:0x00af  */
    public static final qi1 a(AbstractComposeView abstractComposeView, vj vjVar, ri riVar) {
        AndroidComposeView androidComposeView;
        yj yjVar;
        qi1 qi1Var;
        if (a30.a.compareAndSet(false, true)) {
            ab abVarA = vi1.a(1, 6, null);
            yi0.y(wi0.g((pl) s5.p.getValue()), null, null, new z20(abVarA, null), 3);
            h2 h2Var = new h2(12, abVarA);
            synchronized (x51.b) {
                x51.h = lg.o0((List) x51.h, h2Var);
            }
            x51.a();
        }
        if (abstractComposeView.getChildCount() > 0) {
            View childAt = abstractComposeView.getChildAt(0);
            if (childAt instanceof AndroidComposeView) {
                androidComposeView = (AndroidComposeView) childAt;
            }
            if (androidComposeView == null) {
                androidComposeView = new AndroidComposeView(abstractComposeView.getContext(), vjVar.h());
                abstractComposeView.addView(androidComposeView.getView(), a);
            }
            yjVar = new yj(vjVar, new p7(androidComposeView.getRoot()));
            Object tag = androidComposeView.getView().getTag(2131034200);
            qi1Var = tag instanceof qi1 ? (qi1) tag : null;
            if (qi1Var == null) {
                qi1Var = new qi1(androidComposeView, yjVar);
                androidComposeView.getView().setTag(2131034200, qi1Var);
            }
            qi1Var.f(riVar);
            if (!g60.p(androidComposeView.getCoroutineContext(), vjVar.h())) {
                androidComposeView.setCoroutineContext(vjVar.h());
            }
            return qi1Var;
        }
        abstractComposeView.removeAllViews();
        androidComposeView = null;
        if (androidComposeView == null) {
            androidComposeView = new AndroidComposeView(abstractComposeView.getContext(), vjVar.h());
            abstractComposeView.addView(androidComposeView.getView(), a);
        }
        yjVar = new yj(vjVar, new p7(androidComposeView.getRoot()));
        Object tag2 = androidComposeView.getView().getTag(2131034200);
        if (tag2 instanceof qi1) {
        }
        if (qi1Var == null) {
            qi1Var = new qi1(androidComposeView, yjVar);
            androidComposeView.getView().setTag(2131034200, qi1Var);
        }
        qi1Var.f(riVar);
        if (!g60.p(androidComposeView.getCoroutineContext(), vjVar.h())) {
            androidComposeView.setCoroutineContext(vjVar.h());
        }
        return qi1Var;
    }
}
