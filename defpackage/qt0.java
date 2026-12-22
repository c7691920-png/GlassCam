package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class qt0 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final float f;
    public final int g;
    public final boolean h;
    public final ArrayList i;
    public final long j;
    public final long k;

    public qt0(long j, long j2, long j3, long j4, boolean z, float f, int i, boolean z2, ArrayList arrayList, long j5, long j6) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = z;
        this.f = f;
        this.g = i;
        this.h = z2;
        this.i = arrayList;
        this.j = j5;
        this.k = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qt0)) {
            return false;
        }
        qt0 qt0Var = (qt0) obj;
        return nt0.a(this.a, qt0Var.a) && this.b == qt0Var.b && io0.b(this.c, qt0Var.c) && io0.b(this.d, qt0Var.d) && this.e == qt0Var.e && Float.compare(this.f, qt0Var.f) == 0 && go0.b(this.g, qt0Var.g) && this.h == qt0Var.h && this.i.equals(qt0Var.i) && io0.b(this.j, qt0Var.j) && io0.b(this.k, qt0Var.k);
    }

    public final int hashCode() {
        return Long.hashCode(this.k) + z1.h(this.j, (this.i.hashCode() + r71.b(r71.a(this.g, z1.g(this.f, r71.b(z1.h(this.d, z1.h(this.c, z1.h(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31, this.e), 31), 31), 31, this.h)) * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PointerInputEventData(id=");
        sb.append((Object) nt0.b(this.a));
        sb.append(", uptime=");
        sb.append(this.b);
        sb.append(", positionOnScreen=");
        sb.append((Object) io0.j(this.c));
        sb.append(", position=");
        sb.append((Object) io0.j(this.d));
        sb.append(", down=");
        sb.append(this.e);
        sb.append(", pressure=");
        sb.append(this.f);
        sb.append(", type=");
        int i = this.g;
        if (i == 1) {
            str = "Touch";
        } else if (i == 2) {
            str = "Mouse";
        } else if (i != 3) {
            str = i != 4 ? "Unknown" : "Eraser";
        } else {
            str = "Stylus";
        }
        sb.append((Object) str);
        sb.append(", activeHover=");
        sb.append(this.h);
        sb.append(", historical=");
        sb.append(this.i);
        sb.append(", scrollDelta=");
        sb.append((Object) io0.j(this.j));
        sb.append(", originalEventPosition=");
        sb.append((Object) io0.j(this.k));
        sb.append(')');
        return sb.toString();
    }
}
