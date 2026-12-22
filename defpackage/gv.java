package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.ui.focus.a;

/* JADX INFO: loaded from: classes.dex */
public final class gv extends ok0 implements ov, ViewTreeObserver.OnGlobalFocusChangeListener, View.OnAttachStateChangeListener {
    public View q;

    @Override // defpackage.ov
    public final void n(lv lvVar) {
        lvVar.c(false);
        lvVar.d(new a3(1, this, gv.class, "onEnter", "onEnter-3ESFkO8(I)Landroidx/compose/ui/focus/FocusRequester;", 0, 1));
        lvVar.a(new a3(1, this, gv.class, "onExit", "onExit-3ESFkO8(I)Landroidx/compose/ui/focus/FocusRequester;", 0, 2));
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        if (g60.U(this).l == null) {
            return;
        }
        View viewI = vi1.i(this);
        kv focusOwner = g60.V(this).getFocusOwner();
        vq0 vq0VarV = g60.V(this);
        boolean z = (view == null || view.equals(vq0VarV) || !vi1.g(viewI, view)) ? false : true;
        boolean z2 = (view2 == null || view2.equals(vq0VarV) || !vi1.g(viewI, view2)) ? false : true;
        if (z && z2) {
            this.q = view2;
            return;
        }
        if (!z2) {
            if (!z) {
                this.q = null;
                return;
            }
            this.q = null;
            if (y0().z0().a()) {
                ((a) focusOwner).a(8, false, false);
                return;
            }
            return;
        }
        this.q = view2;
        sv svVarY0 = y0();
        int iOrdinal = svVarY0.z0().ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return;
        }
        if (iOrdinal != 3) {
            throw new ei();
        }
        uv uvVar = ((a) focusOwner).f;
        try {
            if (uvVar.a) {
                uv.a(uvVar);
            }
            uvVar.a = true;
            f60.E(svVarY0);
        } finally {
            uv.b(uvVar);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.getViewTreeObserver().addOnGlobalFocusChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
    }

    @Override // defpackage.ok0
    public final void q0() {
        vi1.i(this).addOnAttachStateChangeListener(this);
    }

    @Override // defpackage.ok0
    public final void r0() {
        vi1.i(this).removeOnAttachStateChangeListener(this);
        this.q = null;
    }

    public final sv y0() {
        ok0 ok0Var = this.d;
        if (!ok0Var.p) {
            g60.Z("visitLocalDescendants called on an unattached node");
            throw null;
        }
        if ((ok0Var.g & 1024) != 0) {
            boolean z = false;
            for (ok0 ok0Var2 = ok0Var.i; ok0Var2 != null; ok0Var2 = ok0Var2.i) {
                if ((ok0Var2.f & 1024) != 0) {
                    ok0 ok0VarN = ok0Var2;
                    lm0 lm0Var = null;
                    while (ok0VarN != null) {
                        if (ok0VarN instanceof sv) {
                            sv svVar = (sv) ok0VarN;
                            if (z) {
                                return svVar;
                            }
                            z = true;
                        } else if ((ok0VarN.f & 1024) != 0 && (ok0VarN instanceof nn)) {
                            int i = 0;
                            for (ok0 ok0Var3 = ((nn) ok0VarN).r; ok0Var3 != null; ok0Var3 = ok0Var3.i) {
                                if ((ok0Var3.f & 1024) != 0) {
                                    i++;
                                    if (i == 1) {
                                        ok0VarN = ok0Var3;
                                    } else {
                                        if (lm0Var == null) {
                                            lm0Var = new lm0(new ok0[16]);
                                        }
                                        if (ok0VarN != null) {
                                            lm0Var.b(ok0VarN);
                                            ok0VarN = null;
                                        }
                                        lm0Var.b(ok0Var3);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        ok0VarN = g60.n(lm0Var);
                    }
                }
            }
        }
        throw new IllegalStateException("Could not find focus target of embedded view wrapper");
    }
}
