package defpackage;

import android.view.DragEvent;

/* JADX INFO: loaded from: classes.dex */
public final class hp extends ok0 implements fd1, mn {
    public hp q;

    public final void A0(d1 d1Var) {
        hp hpVar = this.q;
        if (hpVar != null) {
            hpVar.A0(d1Var);
        }
        this.q = null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    public final void B0(d1 d1Var) {
        fd1 fd1Var;
        hp hpVar;
        hp hpVar2 = this.q;
        if (hpVar2 != null) {
            DragEvent dragEvent = (DragEvent) d1Var.e;
            if (hm.h(hpVar2, wk0.a(dragEvent.getX(), dragEvent.getY()))) {
                hpVar = hpVar2;
            } else {
                if (this.d.p) {
                    aw0 aw0Var = new aw0();
                    go0.o(this, new a6(aw0Var, this, d1Var, 2));
                    fd1Var = (fd1) aw0Var.d;
                } else {
                    fd1Var = null;
                }
                hpVar = (hp) fd1Var;
            }
        } else {
            if (this.d.p) {
                fd1Var = null;
            } else {
                aw0 aw0Var2 = new aw0();
                go0.o(this, new a6(aw0Var2, this, d1Var, 2));
                fd1Var = (fd1) aw0Var2.d;
            }
            hpVar = (hp) fd1Var;
        }
        if (hpVar != null && hpVar2 == null) {
            hpVar.z0(d1Var);
            hpVar.B0(d1Var);
        } else if (hpVar == null && hpVar2 != null) {
            hpVar2.A0(d1Var);
        } else if (!g60.p(hpVar, hpVar2)) {
            if (hpVar != null) {
                hpVar.z0(d1Var);
                hpVar.B0(d1Var);
            }
            if (hpVar2 != null) {
                hpVar2.A0(d1Var);
            }
        } else if (hpVar != null) {
            hpVar.B0(d1Var);
        }
        this.q = hpVar;
    }

    public final void C0(d1 d1Var) {
        hp hpVar = this.q;
        if (hpVar != null) {
            hpVar.C0(d1Var);
        }
    }

    @Override // defpackage.ok0
    public final void r0() {
        this.q = null;
    }

    @Override // defpackage.fd1
    public final Object s() {
        return d2.u;
    }

    public final boolean y0(d1 d1Var) {
        hp hpVar = this.q;
        if (hpVar == null) {
            return false;
        }
        return hpVar.y0(d1Var);
    }

    public final void z0(d1 d1Var) {
        hp hpVar = this.q;
        if (hpVar != null) {
            hpVar.z0(d1Var);
        }
    }
}
