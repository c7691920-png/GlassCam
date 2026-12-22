package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.viewinterop.AndroidViewHolder;

/* JADX INFO: loaded from: classes.dex */
public final class x2 extends n0 {
    public final /* synthetic */ AndroidComposeView d;
    public final /* synthetic */ l80 e;
    public final /* synthetic */ AndroidComposeView f;

    public x2(AndroidComposeView androidComposeView, l80 l80Var, AndroidComposeView androidComposeView2) {
        this.d = androidComposeView;
        this.e = l80Var;
        this.f = androidComposeView2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    @Override // defpackage.n0
    public final void c(View view, e1 e1Var) {
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        AccessibilityNodeInfo accessibilityNodeInfo = e1Var.a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        AndroidComposeView androidComposeView = this.d;
        v3 v3Var = androidComposeView.p;
        if (v3Var.t()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        }
        l80 l80Var = this.e;
        l80 l80VarS = l80Var.s();
        while (true) {
            if (l80VarS == null) {
                l80VarS = null;
                break;
            } else if (l80VarS.B.f(8)) {
                break;
            } else {
                l80VarS = l80VarS.s();
            }
        }
        Integer numValueOf = l80VarS != null ? Integer.valueOf(l80VarS.e) : null;
        if (numValueOf != null) {
            if (numValueOf.intValue() == androidComposeView.getSemanticsOwner().a().g) {
                numValueOf = -1;
            }
        } else {
            numValueOf = -1;
        }
        int iIntValue = numValueOf.intValue();
        AndroidComposeView androidComposeView2 = this.f;
        e1Var.b = iIntValue;
        accessibilityNodeInfo.setParent(androidComposeView2, iIntValue);
        int i = l80Var.e;
        int iE = v3Var.C.e(i);
        if (iE != -1) {
            AndroidViewHolder androidViewHolderB0 = wi0.b0(androidComposeView.getAndroidViewsHandler$ui_release(), iE);
            if (androidViewHolderB0 != null) {
                accessibilityNodeInfo.setTraversalBefore(androidViewHolderB0);
            } else {
                accessibilityNodeInfo.setTraversalBefore(androidComposeView2, iE);
            }
            AndroidComposeView.e(androidComposeView, i, accessibilityNodeInfo, v3Var.E);
        }
        int iE2 = v3Var.D.e(i);
        if (iE2 != -1) {
            AndroidViewHolder androidViewHolderB1 = wi0.b0(androidComposeView.getAndroidViewsHandler$ui_release(), iE2);
            if (androidViewHolderB1 != null) {
                accessibilityNodeInfo.setTraversalAfter(androidViewHolderB1);
            } else {
                accessibilityNodeInfo.setTraversalAfter(androidComposeView2, iE2);
            }
            AndroidComposeView.e(androidComposeView, i, accessibilityNodeInfo, v3Var.F);
        }
    }
}
