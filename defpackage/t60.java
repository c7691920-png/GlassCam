package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class t60 extends a70 {
    public final boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t60(r60 r60Var) {
        super(true);
        boolean z = true;
        Q(r60Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a70.e;
        cf cfVar = (cf) atomicReferenceFieldUpdater.get(this);
        df dfVar = cfVar instanceof df ? (df) cfVar : null;
        if (dfVar == null) {
            z = false;
            break;
        }
        a70 a70VarJ = dfVar.j();
        while (!a70VarJ.L()) {
            cf cfVar2 = (cf) atomicReferenceFieldUpdater.get(a70VarJ);
            df dfVar2 = cfVar2 instanceof df ? (df) cfVar2 : null;
            if (dfVar2 == null) {
                z = false;
                break;
            }
            a70VarJ = dfVar2.j();
        }
        this.f = z;
    }

    @Override // defpackage.a70
    public final boolean L() {
        return this.f;
    }

    @Override // defpackage.a70
    public final boolean M() {
        return true;
    }
}
