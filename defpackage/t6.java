package defpackage;

import androidx.compose.animation.a;
import androidx.compose.material3.b;

/* JADX INFO: loaded from: classes.dex */
public final class t6 extends s70 implements gx {
    public final /* synthetic */ int e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ pk0 g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ hx k;
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t6(pk0 pk0Var, c51 c51Var, boolean z, ol0 ol0Var, hx hxVar, hx hxVar2, int i) {
        super(2);
        this.e = 2;
        this.g = pk0Var;
        this.h = c51Var;
        this.f = z;
        this.i = ol0Var;
        this.j = hxVar;
        this.k = hxVar2;
        this.l = i;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        switch (this.e) {
            case 0:
                ((Number) obj2).intValue();
                int iO = eo0.o(this.l | 1);
                ri riVar = (ri) this.k;
                ds dsVar = (ds) this.h;
                ns nsVar = (ns) this.i;
                a.b(this.f, this.g, dsVar, nsVar, (String) this.j, riVar, (sj) obj, iO);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iO2 = eo0.o(this.l | 1);
                ri riVar2 = (ri) this.k;
                ds dsVar2 = (ds) this.h;
                ns nsVar2 = (ns) this.i;
                a.c(this.f, this.g, dsVar2, nsVar2, (String) this.j, riVar2, (sj) obj, iO2);
                break;
            default:
                ((Number) obj2).intValue();
                int iO3 = eo0.o(this.l | 1);
                hx hxVar = (hx) this.j;
                hx hxVar2 = this.k;
                b.d(this.g, (c51) this.h, this.f, (ol0) this.i, hxVar, hxVar2, (sj) obj, iO3);
                break;
        }
        return ie1.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t6(boolean z, pk0 pk0Var, ds dsVar, ns nsVar, String str, ri riVar, int i, int i2) {
        super(2);
        this.e = i2;
        this.f = z;
        this.g = pk0Var;
        this.h = dsVar;
        this.i = nsVar;
        this.j = str;
        this.k = riVar;
        this.l = i;
    }
}
