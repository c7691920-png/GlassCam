package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class bf extends w60 {
    public final /* synthetic */ int h;
    public final pd i;

    public /* synthetic */ bf(pd pdVar, int i) {
        this.h = i;
        this.i = pdVar;
    }

    @Override // defpackage.w60
    public final boolean k() {
        switch (this.h) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.w60
    public final void l(Throwable th) {
        switch (this.h) {
            case 0:
                a70 a70VarJ = j();
                pd pdVar = this.i;
                Throwable thP = pdVar.p(a70VarJ);
                if (pdVar.v()) {
                    io ioVar = (io) pdVar.g;
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = io.k;
                        Object obj = atomicReferenceFieldUpdater.get(ioVar);
                        jr jrVar = wi0.d;
                        if (g60.p(obj, jrVar)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(ioVar, jrVar, thP)) {
                                if (atomicReferenceFieldUpdater.get(ioVar) != jrVar) {
                                }
                            }
                            break;
                        } else if (obj instanceof Throwable) {
                            break;
                        } else {
                            while (true) {
                                if (!atomicReferenceFieldUpdater.compareAndSet(ioVar, obj, null)) {
                                    if (atomicReferenceFieldUpdater.get(ioVar) != obj) {
                                    }
                                }
                            }
                        }
                    }
                }
                pdVar.G(thP);
                if (!pdVar.v()) {
                    pdVar.l();
                }
                break;
            default:
                this.i.o(ie1.a);
                break;
        }
    }
}
