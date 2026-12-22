package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class t90 extends s70 implements gx {
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ gx j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t90(Object obj, Object obj2, Object obj3, gx gxVar, int i, int i2) {
        super(2);
        this.e = i2;
        this.g = obj;
        this.h = obj2;
        this.i = obj3;
        this.j = gxVar;
        this.f = i;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        switch (this.e) {
            case 0:
                ((Number) obj2).intValue();
                od1.m((j70) this.g, (pk0) this.h, (aa0) this.i, this.j, (sj) obj, eo0.o(this.f | 1));
                break;
            default:
                ((Number) obj2).intValue();
                int iO = eo0.o(this.f | 1);
                ri riVar = (ri) this.j;
                xi0.a((wg) this.g, (w31) this.h, (zd1) this.i, riVar, (sj) obj, iO);
                break;
        }
        return ie1.a;
    }
}
