package defpackage;

import androidx.compose.animation.EnterExitState;

/* JADX INFO: loaded from: classes.dex */
public final class bs extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ cs f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bs(cs csVar, int i) {
        super(1);
        this.e = i;
        this.f = csVar;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        switch (this.e) {
            case 0:
                vc1 vc1Var = (vc1) obj;
                EnterExitState enterExitState = EnterExitState.d;
                EnterExitState enterExitState2 = EnterExitState.e;
                boolean zA = vc1Var.a(enterExitState, enterExitState2);
                c71 c71Var = null;
                cs csVar = this.f;
                if (zA) {
                    ds dsVar = csVar.t;
                } else if (vc1Var.a(enterExitState2, EnterExitState.f)) {
                    ns nsVar = csVar.u;
                } else {
                    c71Var = zr.c;
                }
                return c71Var == null ? zr.c : c71Var;
            default:
                vc1 vc1Var2 = (vc1) obj;
                EnterExitState enterExitState3 = EnterExitState.d;
                EnterExitState enterExitState4 = EnterExitState.e;
                boolean zA2 = vc1Var2.a(enterExitState3, enterExitState4);
                cs csVar2 = this.f;
                if (zA2) {
                    ds dsVar2 = csVar2.t;
                    return zr.b;
                }
                if (!vc1Var2.a(enterExitState4, EnterExitState.f)) {
                    return zr.b;
                }
                ns nsVar2 = csVar2.u;
                return zr.b;
        }
    }
}
