package defpackage;

import androidx.compose.animation.EnterExitState;

/* JADX INFO: loaded from: classes.dex */
public final class xr extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ ds f;
    public final /* synthetic */ ns g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xr(ds dsVar, ns nsVar, int i) {
        super(1);
        this.e = i;
        this.f = dsVar;
        this.g = nsVar;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        gu guVar;
        gu guVar2;
        switch (this.e) {
            case 0:
                vc1 vc1Var = (vc1) obj;
                EnterExitState enterExitState = EnterExitState.d;
                EnterExitState enterExitState2 = EnterExitState.e;
                if (vc1Var.a(enterExitState, enterExitState2)) {
                    wt wtVar = this.f.a.a;
                    return (wtVar == null || (guVar2 = wtVar.b) == null) ? zr.a : guVar2;
                }
                if (!vc1Var.a(enterExitState2, EnterExitState.f)) {
                    return zr.a;
                }
                wt wtVar2 = this.g.a.a;
                return (wtVar2 == null || (guVar = wtVar2.b) == null) ? zr.a : guVar;
            default:
                int iOrdinal = ((EnterExitState) obj).ordinal();
                float f = 1.0f;
                if (iOrdinal == 0) {
                    wt wtVar3 = this.f.a.a;
                    if (wtVar3 != null) {
                        f = wtVar3.a;
                    }
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        throw new ei();
                    }
                    wt wtVar4 = this.g.a.a;
                    if (wtVar4 != null) {
                        f = wtVar4.a;
                    }
                }
                return Float.valueOf(f);
        }
    }
}
