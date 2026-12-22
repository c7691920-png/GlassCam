package defpackage;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a3 extends mx implements ex {
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a3(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, i2, cls, obj, str, str2);
        this.l = i3;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        switch (this.l) {
            case 0:
                cx cxVar = (cx) obj;
                lm0 lm0Var = ((AndroidComposeView) this.e).s0;
                if (!lm0Var.h(cxVar)) {
                    lm0Var.b(cxVar);
                }
                return ie1.a;
            case 1:
                int i = ((ev) obj).a;
                gv gvVar = (gv) this.e;
                gvVar.getClass();
                View viewI = vi1.i(gvVar);
                if (viewI.isFocused() || viewI.hasFocus()) {
                    return qv.b;
                }
                return wi0.Y(viewI, wi0.c0(i), vi1.h(g60.V(gvVar).getFocusOwner(), (View) g60.V(gvVar), viewI)) ? qv.b : qv.c;
            case 2:
                int i2 = ((ev) obj).a;
                gv gvVar2 = (gv) this.e;
                gvVar2.getClass();
                View viewI2 = vi1.i(gvVar2);
                if (!viewI2.hasFocus()) {
                    return qv.b;
                }
                kv focusOwner = g60.V(gvVar2).getFocusOwner();
                View view = (View) g60.V(gvVar2);
                if (!(viewI2 instanceof ViewGroup)) {
                    if (view.requestFocus()) {
                        return qv.b;
                    }
                    throw new IllegalStateException("host view did not take focus");
                }
                Rect rectH = vi1.h(focusOwner, view, viewI2);
                Integer numC0 = wi0.c0(i2);
                int iIntValue = numC0 != null ? numC0.intValue() : 130;
                FocusFinder focusFinder = FocusFinder.getInstance();
                View view2 = gvVar2.q;
                View viewFindNextFocus = view2 != null ? focusFinder.findNextFocus((ViewGroup) view, view2, iIntValue) : focusFinder.findNextFocusFromRect((ViewGroup) view, rectH, iIntValue);
                if (viewFindNextFocus != null && vi1.g(viewI2, viewFindNextFocus)) {
                    viewFindNextFocus.requestFocus(iIntValue, rectH);
                    return qv.c;
                }
                if (view.requestFocus()) {
                    return qv.b;
                }
                throw new IllegalStateException("host view did not take focus");
            default:
                ((w60) this.e).l((Throwable) obj);
                return ie1.a;
        }
    }
}
