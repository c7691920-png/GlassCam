package defpackage;

import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: loaded from: classes.dex */
public final class s3 extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ v3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s3(v3 v3Var, int i) {
        super(1);
        this.e = i;
        this.f = v3Var;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        switch (this.e) {
            case 0:
                v3 v3Var = this.f;
                return Boolean.valueOf(v3Var.d.getParent().requestSendAccessibilityEvent(v3Var.d, (AccessibilityEvent) obj));
            default:
                l01 l01Var = (l01) obj;
                v3 v3Var2 = this.f;
                v3Var2.getClass();
                if (l01Var.e.contains(l01Var)) {
                    v3Var2.d.getSnapshotObserver().a(l01Var, v3Var2.M, new z2(2, l01Var, v3Var2));
                }
                return ie1.a;
        }
    }
}
