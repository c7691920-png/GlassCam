package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qb1 extends s70 implements cx {
    public static final qb1 f = new qb1(0, 0);
    public static final qb1 g = new qb1(0, 1);
    public static final qb1 h = new qb1(0, 2);
    public static final qb1 i = new qb1(0, 3);
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qb1(int i2, int i3) {
        super(i2);
        this.e = i3;
    }

    @Override // defpackage.cx
    public final Object a() {
        switch (this.e) {
            case 0:
                return rb1.b;
            case 1:
                p61 p61Var = new p61(yz0.z);
                p61Var.b();
                return p61Var;
            case 2:
                return new zd1(null, null, null, null, null, null, null, 32767);
            default:
                return new hu();
        }
    }
}
