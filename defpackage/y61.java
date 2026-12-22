package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class y61 {
    public static final long a = en0.o(14);
    public static final long b = en0.o(0);
    public static final long c = sg.f;
    public static final cb1 d;

    static {
        long j = sg.b;
        d = j != 16 ? new eh(j) : d2.N;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0113  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    public static final x61 a(x61 x61Var, long j, ta taVar, float f, long j2, vw vwVar, tw twVar, uw uwVar, gw gwVar, String str, long j3, c9 c9Var, db1 db1Var, xd0 xd0Var, long j4, ya1 ya1Var, r31 r31Var, g60 g60Var) {
        db1 db1Var2;
        long j5;
        g60 g60Var2;
        cb1 ehVar;
        c9 c9Var2 = c9Var;
        if (!en0.q(j2) && !xb1.a(j2, x61Var.b)) {
            db1Var2 = db1Var;
            j5 = j4;
            g60Var2 = g60Var;
        } else if ((taVar != null || j == 16 || sg.c(j, x61Var.a.c())) && ((twVar == null || twVar.equals(x61Var.d)) && ((vwVar == null || vwVar.equals(x61Var.c)) && ((gwVar == null || gwVar == x61Var.f) && (en0.q(j3) || xb1.a(j3, x61Var.h)))))) {
            if ((ya1Var == null || ya1Var.equals(x61Var.m)) && g60.p(taVar, x61Var.a.g()) && ((taVar == null || f == x61Var.a.a()) && ((uwVar == null || uwVar.equals(x61Var.e)) && ((str == null || str.equals(x61Var.g)) && (c9Var2 == null || c9Var2.equals(x61Var.i)))))) {
                db1Var2 = db1Var;
                if ((db1Var2 == null || db1Var2.equals(x61Var.j)) && (xd0Var == null || xd0Var.equals(x61Var.k))) {
                    j5 = j4;
                    if ((j5 == 16 || sg.c(j5, x61Var.l)) && (r31Var == null || r31Var.equals(x61Var.n))) {
                        g60Var2 = g60Var;
                        if (g60Var2 == null || g60Var2.equals(x61Var.o)) {
                            return x61Var;
                        }
                    }
                }
                g60Var2 = g60Var;
            } else {
                db1Var2 = db1Var;
            }
            j5 = j4;
            g60Var2 = g60Var;
        } else {
            db1Var2 = db1Var;
            j5 = j4;
            g60Var2 = g60Var;
        }
        d2 d2Var = d2.N;
        if (taVar != null) {
            if (taVar instanceof v61) {
                long j6 = go0.j(f, ((v61) taVar).a);
                if (j6 != 16) {
                    ehVar = new eh(j6);
                } else {
                    ehVar = d2Var;
                }
            } else {
                if (!(taVar instanceof p31)) {
                    throw new ei();
                }
                ehVar = new va((p31) taVar, f);
            }
        } else if (j != 16) {
            ehVar = new eh(j);
        } else {
            ehVar = d2Var;
        }
        cb1 cb1Var = x61Var.a;
        cb1Var.getClass();
        boolean z = ehVar instanceof va;
        if (z && (cb1Var instanceof va)) {
            va vaVar = (va) ehVar;
            float fA = ((va) ehVar).e;
            if (Float.isNaN(fA)) {
                fA = cb1Var.a();
            }
            ehVar = new va(vaVar.d, fA);
        } else if ((!z || (cb1Var instanceof va)) && ((!z && (cb1Var instanceof va)) || ehVar.equals(d2Var))) {
            ehVar = cb1Var;
        }
        gw gwVar2 = gwVar == null ? x61Var.f : gwVar;
        long j7 = !en0.q(j2) ? j2 : x61Var.b;
        vw vwVar2 = vwVar == null ? x61Var.c : vwVar;
        tw twVar2 = twVar == null ? x61Var.d : twVar;
        uw uwVar2 = uwVar == null ? x61Var.e : uwVar;
        String str2 = str == null ? x61Var.g : str;
        long j8 = !en0.q(j3) ? j3 : x61Var.h;
        if (c9Var2 == null) {
            c9Var2 = x61Var.i;
        }
        if (db1Var2 == null) {
            db1Var2 = x61Var.j;
        }
        xd0 xd0Var2 = xd0Var == null ? x61Var.k : xd0Var;
        if (j5 == 16) {
            j5 = x61Var.l;
        }
        long j9 = j5;
        ya1 ya1Var2 = ya1Var == null ? x61Var.m : ya1Var;
        r31 r31Var2 = r31Var == null ? x61Var.n : r31Var;
        if (g60Var2 == null) {
            g60Var2 = x61Var.o;
        }
        return new x61(ehVar, j7, vwVar2, twVar2, uwVar2, gwVar2, str2, j8, c9Var2, db1Var2, xd0Var2, j9, ya1Var2, r31Var2, g60Var2);
    }
}
