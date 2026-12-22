package defpackage;

import androidx.compose.animation.EnterExitState;

/* JADX INFO: loaded from: classes.dex */
public final class as extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ cs f;
    public final /* synthetic */ long g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ as(cs csVar, long j, int i) {
        super(1);
        this.e = i;
        this.f = csVar;
        this.g = j;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        int iOrdinal;
        switch (this.e) {
            case 0:
                this.f.getClass();
                int iOrdinal2 = ((EnterExitState) obj).ordinal();
                long j = this.g;
                if (iOrdinal2 == 0 || iOrdinal2 == 1 || iOrdinal2 == 2) {
                    return new z50(j);
                }
                throw new ei();
            default:
                EnterExitState enterExitState = (EnterExitState) obj;
                cs csVar = this.f;
                if (csVar.y == null || csVar.y0() == null || g60.p(csVar.y, csVar.y0()) || (iOrdinal = enterExitState.ordinal()) == 0 || iOrdinal == 1 || iOrdinal == 2) {
                    return new s50(0L);
                }
                throw new ei();
        }
    }
}
