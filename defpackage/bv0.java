package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class bv0 {
    public final gb0 a;

    public bv0(cx cxVar) {
        this.a = new gb0(cxVar);
    }

    public abstract dv0 a(Object obj);

    public ue1 b() {
        return this.a;
    }

    public final ue1 c(dv0 dv0Var, ue1 ue1Var) {
        ue1 e81Var;
        ue1 ue1Var2 = null;
        ue1Var2 = null;
        ue1Var2 = null;
        ue1Var2 = null;
        ue1Var2 = null;
        ue1Var2 = null;
        if (ue1Var instanceof pq) {
            if (dv0Var.d) {
                pq pqVar = (pq) ue1Var;
                pqVar.a.setValue(dv0Var.a());
                ue1Var2 = pqVar;
            }
        } else if (ue1Var instanceof e81) {
            if ((dv0Var.b || dv0Var.e != null) && !dv0Var.d) {
                e81 e81Var2 = (e81) ue1Var;
                if (g60.p(dv0Var.a(), e81Var2.a)) {
                    ue1Var2 = e81Var2;
                }
            }
        } else if (ue1Var instanceof hk) {
            dv0Var.getClass();
            ((hk) ue1Var).getClass();
        }
        if (ue1Var2 != null) {
            return ue1Var2;
        }
        if (dv0Var.d) {
            d61 d61Var = dv0Var.c;
            if (d61Var == null) {
                d61Var = d2.M;
            }
            e81Var = new pq(wk0.E(dv0Var.e, d61Var));
        } else {
            e81Var = new e81(dv0Var.a());
        }
        return e81Var;
    }
}
