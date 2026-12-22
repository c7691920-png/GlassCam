package defpackage;

import androidx.compose.animation.EnterExitState;

/* JADX INFO: loaded from: classes.dex */
public final class q6 extends s70 implements cx {
    public final /* synthetic */ int e;
    public final /* synthetic */ ad1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q6(ad1 ad1Var, int i) {
        super(0);
        this.e = i;
        this.f = ad1Var;
    }

    @Override // defpackage.cx
    public final Object a() {
        switch (this.e) {
            case 0:
                ad1 ad1Var = this.f;
                Object objC = ad1Var.c();
                EnterExitState enterExitState = EnterExitState.f;
                return Boolean.valueOf(objC == enterExitState && ad1Var.d.getValue() == enterExitState);
            default:
                return Long.valueOf(this.f.b());
        }
    }
}
