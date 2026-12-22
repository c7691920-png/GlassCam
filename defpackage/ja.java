package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ja extends z81 implements gx {
    public /* synthetic */ Object h;
    public final /* synthetic */ ka i;
    public final /* synthetic */ un0 j;
    public final /* synthetic */ s70 k;
    public final /* synthetic */ u8 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ja(ka kaVar, un0 un0Var, cx cxVar, u8 u8Var, hl hlVar) {
        super(2, hlVar);
        this.i = kaVar;
        this.j = un0Var;
        this.k = (s70) cxVar;
        this.l = u8Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((ja) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [cx, s70] */
    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        ?? r3 = this.k;
        u8 u8Var = this.l;
        ja jaVar = new ja(this.i, this.j, r3, u8Var, hlVar);
        jaVar.h = obj;
        return jaVar;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [cx, s70] */
    @Override // defpackage.b9
    public final Object k(Object obj) {
        k2.B(obj);
        wl wlVar = (wl) this.h;
        un0 un0Var = this.j;
        ?? r2 = this.k;
        ka kaVar = this.i;
        yi0.y(wlVar, null, null, new ha(kaVar, un0Var, r2, null), 3);
        return yi0.y(wlVar, null, null, new ia(kaVar, this.l, null), 3);
    }
}
