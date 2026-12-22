package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class e71 implements hl, xl {
    public final hl d;
    public final pl e;

    public e71(hl hlVar, pl plVar) {
        this.d = hlVar;
        this.e = plVar;
    }

    @Override // defpackage.xl
    public final xl i() {
        hl hlVar = this.d;
        if (hlVar instanceof xl) {
            return (xl) hlVar;
        }
        return null;
    }

    @Override // defpackage.hl
    public final pl m() {
        return this.e;
    }

    @Override // defpackage.hl
    public final void o(Object obj) {
        this.d.o(obj);
    }
}
