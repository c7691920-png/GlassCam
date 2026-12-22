package defpackage;

import androidx.compose.material3.c;

/* JADX INFO: loaded from: classes.dex */
public final class i91 extends s70 implements gx {
    public final /* synthetic */ int e = 1;
    public final /* synthetic */ pk0 f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ h91 i;
    public final /* synthetic */ gx j;
    public final /* synthetic */ ol0 k;
    public final /* synthetic */ int l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i91(pk0 pk0Var, boolean z, boolean z2, h91 h91Var, gx gxVar, ol0 ol0Var, t31 t31Var, int i) {
        super(2);
        this.f = pk0Var;
        this.g = z;
        this.h = z2;
        this.i = h91Var;
        this.j = gxVar;
        this.k = ol0Var;
        this.m = t31Var;
        this.l = i;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        switch (this.e) {
            case 0:
                ((Number) obj2).intValue();
                int iO = eo0.o(this.l | 1);
                gx gxVar = this.j;
                boolean z = this.h;
                c.a(this.g, (ex) this.m, this.f, gxVar, z, this.i, this.k, (sj) obj, iO);
                break;
            default:
                ((Number) obj2).intValue();
                int iO2 = eo0.o(this.l | 1);
                h91 h91Var = this.i;
                gx gxVar2 = this.j;
                c.b(this.f, this.g, this.h, h91Var, gxVar2, this.k, (t31) this.m, (sj) obj, iO2);
                break;
        }
        return ie1.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i91(boolean z, ex exVar, pk0 pk0Var, gx gxVar, boolean z2, h91 h91Var, ol0 ol0Var, int i) {
        super(2);
        this.g = z;
        this.m = exVar;
        this.f = pk0Var;
        this.j = gxVar;
        this.h = z2;
        this.i = h91Var;
        this.k = ol0Var;
        this.l = i;
    }
}
