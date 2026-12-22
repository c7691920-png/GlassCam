package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class sa implements vk0 {
    public final b d;
    public Throwable f;
    public final Object e = new Object();
    public ArrayList g = new ArrayList();
    public ArrayList h = new ArrayList();
    public final k8 i = new k8(0);

    public sa(b bVar) {
        this.d = bVar;
    }

    @Override // defpackage.pl
    public final nl c(ol olVar) {
        return g60.J(this, olVar);
    }

    public final void d(long j) {
        Object objM;
        synchronized (this.e) {
            try {
                ArrayList arrayList = this.g;
                this.g = this.h;
                this.h = arrayList;
                this.i.set(0);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ra raVar = (ra) arrayList.get(i);
                    raVar.getClass();
                    try {
                        objM = raVar.a.g(Long.valueOf(j));
                    } catch (Throwable th) {
                        objM = k2.m(th);
                    }
                    raVar.b.o(objM);
                }
                arrayList.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.vk0
    public final Object l(ex exVar, il ilVar) {
        pd pdVar = new pd(1, f60.t(ilVar));
        pdVar.r();
        ra raVar = new ra(pdVar, exVar);
        synchronized (this.e) {
            Throwable th = this.f;
            if (th != null) {
                pdVar.o(k2.m(th));
            } else {
                boolean zIsEmpty = this.g.isEmpty();
                this.g.add(raVar);
                if (zIsEmpty) {
                    this.i.set(1);
                }
                pdVar.t(new f4(10, this, raVar));
                if (zIsEmpty) {
                    try {
                        this.d.a();
                    } catch (Throwable th2) {
                        synchronized (this.e) {
                            try {
                                if (this.f == null) {
                                    this.f = th2;
                                    ArrayList arrayList = this.g;
                                    int size = arrayList.size();
                                    for (int i = 0; i < size; i++) {
                                        ((ra) arrayList.get(i)).b.o(k2.m(th2));
                                    }
                                    this.g.clear();
                                    this.i.set(0);
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                }
            }
        }
        return pdVar.q();
    }

    @Override // defpackage.pl
    public final pl q(ol olVar) {
        return g60.Q(this, olVar);
    }

    @Override // defpackage.pl
    public final Object s(Object obj, gx gxVar) {
        return gxVar.f(obj, this);
    }

    @Override // defpackage.pl
    public final pl u(pl plVar) {
        return g60.R(this, plVar);
    }
}
