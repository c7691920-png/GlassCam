package androidx.compose.ui.platform;

import android.content.Context;
import android.util.AttributeSet;
import defpackage.d2;
import defpackage.gx;
import defpackage.iv0;
import defpackage.qr0;
import defpackage.sj;
import defpackage.wk0;
import defpackage.y9;

/* JADX INFO: loaded from: classes.dex */
public final class ComposeView extends AbstractComposeView {
    public final qr0 l;
    public boolean m;

    public ComposeView(Context context) {
        this(context, null, 6, 0);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final void a(sj sjVar, int i) {
        int i2;
        sjVar.V(420213850);
        if ((i & 6) == 0) {
            i2 = (sjVar.h(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && sjVar.B()) {
            sjVar.P();
        } else {
            gx gxVar = (gx) this.l.getValue();
            if (gxVar == null) {
                sjVar.U(358373017);
            } else {
                sjVar.U(150107752);
                gxVar.f(sjVar, 0);
            }
            sjVar.p(false);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new y9(i, 1, this);
        }
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final boolean d() {
        return this.m;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.compose.ui.platform.ComposeView";
    }

    public final void setContent(gx gxVar) {
        this.m = true;
        this.l.setValue(gxVar);
        if (isAttachedToWindow()) {
            if (this.g == null && !isAttachedToWindow()) {
                throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
            }
            c();
        }
    }

    public ComposeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    public /* synthetic */ ComposeView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    public ComposeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.l = wk0.E(null, d2.M);
    }
}
