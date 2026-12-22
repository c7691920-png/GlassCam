package defpackage;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.focus.a;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: loaded from: classes.dex */
public final class e3 extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ AndroidComposeView f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e3(AndroidComposeView androidComposeView, int i) {
        super(1);
        this.e = i;
        this.f = androidComposeView;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        ev evVar;
        switch (this.e) {
            case 0:
                KeyEvent keyEvent = ((n70) obj).a;
                AndroidComposeView androidComposeView = this.f;
                androidComposeView.getClass();
                long jC = g60.c(keyEvent.getKeyCode());
                if (m70.a(jC, m70.h)) {
                    evVar = new ev(keyEvent.isShiftPressed() ? 2 : 1);
                } else if (m70.a(jC, m70.f)) {
                    evVar = new ev(4);
                } else if (m70.a(jC, m70.e)) {
                    evVar = new ev(3);
                } else {
                    if (m70.a(jC, m70.c) ? true : m70.a(jC, m70.k)) {
                        evVar = new ev(5);
                    } else {
                        if (m70.a(jC, m70.d) ? true : m70.a(jC, m70.l)) {
                            evVar = new ev(6);
                        } else {
                            if (m70.a(jC, m70.g) ? true : m70.a(jC, m70.i) ? true : m70.a(jC, m70.m)) {
                                evVar = new ev(7);
                            } else {
                                evVar = m70.a(jC, m70.b) ? true : m70.a(jC, m70.j) ? new ev(8) : null;
                            }
                        }
                    }
                }
                if (evVar == null || !hm.F(f60.r(keyEvent), 2)) {
                    return Boolean.FALSE;
                }
                vv0 vv0VarW = androidComposeView.w();
                kv focusOwner = androidComposeView.getFocusOwner();
                d3 d3Var = new d3(evVar, 1);
                int i = evVar.a;
                Boolean boolC = ((a) focusOwner).c(i, vv0VarW, d3Var);
                if (boolC != null ? boolC.booleanValue() : true) {
                    return Boolean.TRUE;
                }
                if (!(ev.a(i, 1) ? true : ev.a(i, 2))) {
                    return Boolean.FALSE;
                }
                Integer numC0 = wi0.c0(i);
                if (numC0 == null) {
                    throw new IllegalStateException("Invalid focus direction");
                }
                int iIntValue = numC0.intValue();
                Rect rectN = vv0VarW != null ? go0.n(vv0VarW) : null;
                if (rectN == null) {
                    throw new IllegalStateException("Invalid rect");
                }
                View viewFindNextFocus = androidComposeView;
                while (true) {
                    if (viewFindNextFocus != null) {
                        FocusFinder focusFinder = FocusFinder.getInstance();
                        View rootView = androidComposeView.getRootView();
                        g60.t(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                        viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, viewFindNextFocus, iIntValue);
                        if (viewFindNextFocus != null) {
                            if (!viewFindNextFocus.equals(androidComposeView)) {
                                ViewParent parent = viewFindNextFocus.getParent();
                                while (true) {
                                    if (parent != null) {
                                        if (parent != androidComposeView) {
                                            parent = parent.getParent();
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        viewFindNextFocus = null;
                    }
                }
                if (g60.p(viewFindNextFocus, androidComposeView)) {
                    viewFindNextFocus = null;
                }
                if ((viewFindNextFocus == null || !wi0.Y(viewFindNextFocus, Integer.valueOf(iIntValue), rectN)) && ((a) androidComposeView.getFocusOwner()).a(i, false, false)) {
                    Boolean boolC2 = ((a) androidComposeView.getFocusOwner()).c(i, null, new d3(evVar, 0));
                    return Boolean.valueOf(boolC2 != null ? boolC2.booleanValue() : true);
                }
                return Boolean.TRUE;
            default:
                cx cxVar = (cx) obj;
                AndroidComposeView androidComposeView2 = this.f;
                Handler handler = androidComposeView2.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    cxVar.a();
                } else {
                    Handler handler2 = androidComposeView2.getHandler();
                    if (handler2 != null) {
                        handler2.post(new x1(2, cxVar));
                    }
                }
                return ie1.a;
        }
    }
}
