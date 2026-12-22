package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gk extends bv0 {
    public final /* synthetic */ int b = 0;
    public final Object c;

    public gk(d61 d61Var, cx cxVar) {
        super(cxVar);
        this.c = d61Var;
    }

    @Override // defpackage.bv0
    public final dv0 a(Object obj) {
        switch (this.b) {
            case 0:
                return new dv0(this, obj, obj == null, null, true);
            default:
                return new dv0(this, obj, obj == null, (d61) this.c, true);
        }
    }

    @Override // defpackage.bv0
    public ue1 b() {
        switch (this.b) {
            case 0:
                return (hk) this.c;
            default:
                return super.b();
        }
    }

    public gk() {
        super(ck.j);
        this.c = new hk();
    }
}
