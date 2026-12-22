package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class x60 extends pd {
    public final ai l;

    public x60(hl hlVar, ai aiVar) {
        super(1, hlVar);
        this.l = aiVar;
    }

    @Override // defpackage.pd
    public final Throwable p(a70 a70Var) {
        Throwable thC;
        ai aiVar = this.l;
        aiVar.getClass();
        Object obj = a70.d.get(aiVar);
        if (!(obj instanceof z60) || (thC = ((z60) obj).c()) == null) {
            return obj instanceof di ? ((di) obj).a : a70Var.g();
        }
        return thC;
    }

    @Override // defpackage.pd
    public final String z() {
        return "AwaitContinuation";
    }
}
