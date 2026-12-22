package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vw implements Comparable {
    public static final vw e;
    public static final vw f;
    public static final vw g;
    public static final vw h;
    public static final vw i;
    public final int d;

    static {
        vw vwVar = new vw(100);
        vw vwVar2 = new vw(200);
        vw vwVar3 = new vw(300);
        vw vwVar4 = new vw(400);
        vw vwVar5 = new vw(500);
        vw vwVar6 = new vw(600);
        e = vwVar6;
        vw vwVar7 = new vw(700);
        vw vwVar8 = new vw(800);
        vw vwVar9 = new vw(900);
        f = vwVar4;
        g = vwVar5;
        h = vwVar6;
        i = vwVar7;
        mg.a0(vwVar, vwVar2, vwVar3, vwVar4, vwVar5, vwVar6, vwVar7, vwVar8, vwVar9);
    }

    public vw(int i2) {
        this.d = i2;
        if (1 > i2 || i2 >= 1001) {
            throw new IllegalArgumentException(z1.l("Font weight can be in range [1, 1000]. Current value: ", i2).toString());
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return g60.A(this.d, ((vw) obj).d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vw) {
            return this.d == ((vw) obj).d;
        }
        return false;
    }

    public final int hashCode() {
        return this.d;
    }

    public final String toString() {
        return "FontWeight(weight=" + this.d + ')';
    }
}
