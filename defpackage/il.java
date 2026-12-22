package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class il extends b9 {
    public final pl e;
    public transient hl f;

    public il(hl hlVar, pl plVar) {
        super(hlVar);
        this.e = plVar;
    }

    @Override // defpackage.b9
    public void l() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        hl hlVar = this.f;
        if (hlVar != null && hlVar != this) {
            nl nlVarC = m().c(d2.s);
            g60.s(nlVarC);
            io ioVar = (io) hlVar;
            do {
                atomicReferenceFieldUpdater = io.k;
            } while (atomicReferenceFieldUpdater.get(ioVar) == wi0.d);
            Object obj = atomicReferenceFieldUpdater.get(ioVar);
            pd pdVar = obj instanceof pd ? (pd) obj : null;
            if (pdVar != null) {
                pdVar.l();
            }
        }
        this.f = ci.e;
    }

    @Override // defpackage.hl
    public pl m() {
        pl plVar = this.e;
        g60.s(plVar);
        return plVar;
    }

    public il(hl hlVar) {
        this(hlVar, hlVar != null ? hlVar.m() : null);
    }
}
