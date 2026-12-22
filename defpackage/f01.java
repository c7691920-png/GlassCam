package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class f01 extends o implements xl {
    public final hl g;

    public f01(hl hlVar, pl plVar) {
        super(plVar, true);
        this.g = hlVar;
    }

    @Override // defpackage.a70
    public final boolean S() {
        return true;
    }

    @Override // defpackage.xl
    public final xl i() {
        hl hlVar = this.g;
        if (hlVar instanceof xl) {
            return (xl) hlVar;
        }
        return null;
    }

    @Override // defpackage.a70
    public void x(Object obj) {
        wi0.Z(f60.t(this.g), vi1.M(obj));
    }

    @Override // defpackage.a70
    public void z(Object obj) {
        this.g.o(vi1.M(obj));
    }
}
