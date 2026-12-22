package defpackage;

import androidx.compose.animation.a;

/* JADX INFO: loaded from: classes.dex */
public final class p6 extends s70 implements gx {
    public final /* synthetic */ int e;
    public final /* synthetic */ ad1 f;
    public final /* synthetic */ s70 g;
    public final /* synthetic */ pk0 h;
    public final /* synthetic */ ds i;
    public final /* synthetic */ ns j;
    public final /* synthetic */ ri k;
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public p6(ad1 ad1Var, ex exVar, pk0 pk0Var, ds dsVar, ns nsVar, ri riVar, int i, int i2) {
        super(2);
        this.e = i2;
        switch (i2) {
            case 1:
                this.f = ad1Var;
                this.g = (s70) exVar;
                this.h = pk0Var;
                this.i = dsVar;
                this.j = nsVar;
                this.k = riVar;
                this.l = i;
                super(2);
                break;
            default:
                this.f = ad1Var;
                this.g = (s70) exVar;
                this.h = pk0Var;
                this.i = dsVar;
                this.j = nsVar;
                this.k = riVar;
                this.l = i;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [ex, s70] */
    /* JADX WARN: Type inference failed for: r2v1, types: [ex, s70] */
    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        switch (this.e) {
            case 0:
                ((Number) obj2).intValue();
                int iO = eo0.o(this.l | 1);
                ri riVar = this.k;
                ad1 ad1Var = this.f;
                ?? r1 = this.g;
                ds dsVar = this.i;
                ns nsVar = this.j;
                a.a(ad1Var, r1, this.h, dsVar, nsVar, riVar, (sj) obj, iO);
                break;
            default:
                ((Number) obj2).intValue();
                int iO2 = eo0.o(this.l | 1);
                ri riVar2 = this.k;
                a.d(this.f, this.g, this.h, this.i, this.j, riVar2, (sj) obj, iO2);
                break;
        }
        return ie1.a;
    }
}
