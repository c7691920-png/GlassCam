package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.os.Build;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ac0 extends p31 {
    public final List c;
    public final long d;
    public final long e;
    public final int f;

    public ac0(List list, long j, long j2, int i) {
        this.c = list;
        this.d = j;
        this.e = j2;
        this.f = i;
    }

    @Override // defpackage.p31
    public final Shader b(long j) {
        Shader.TileMode tileModeB;
        long j2 = this.d;
        float fD = io0.d(j2) == Float.POSITIVE_INFINITY ? g41.d(j) : io0.d(j2);
        float fB = io0.e(j2) == Float.POSITIVE_INFINITY ? g41.b(j) : io0.e(j2);
        long j3 = this.e;
        float fD2 = io0.d(j3) == Float.POSITIVE_INFINITY ? g41.d(j) : io0.d(j3);
        float fB2 = io0.e(j3) == Float.POSITIVE_INFINITY ? g41.b(j) : io0.e(j3);
        long jA = wk0.a(fD, fB);
        long jA2 = wk0.a(fD2, fB2);
        List list = this.c;
        if (list.size() < 2) {
            throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
        }
        float fD3 = io0.d(jA);
        float fE = io0.e(jA);
        float fD4 = io0.d(jA2);
        float fE2 = io0.e(jA2);
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = wi0.d0(((sg) list.get(i)).a);
        }
        int i2 = this.f;
        if (vn0.p(i2, 0)) {
            tileModeB = Shader.TileMode.CLAMP;
        } else if (vn0.p(i2, 1)) {
            tileModeB = Shader.TileMode.REPEAT;
        } else if (vn0.p(i2, 2)) {
            tileModeB = Shader.TileMode.MIRROR;
        } else {
            tileModeB = (!vn0.p(i2, 3) || Build.VERSION.SDK_INT < 31) ? Shader.TileMode.CLAMP : jc1.a.b();
        }
        return new LinearGradient(fD3, fE, fD4, fE2, iArr, (float[]) null, tileModeB);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ac0)) {
            return false;
        }
        ac0 ac0Var = (ac0) obj;
        return this.c.equals(ac0Var.c) && g60.p(null, null) && io0.b(this.d, ac0Var.d) && io0.b(this.e, ac0Var.e) && vn0.p(this.f, ac0Var.f);
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + z1.h(this.e, z1.h(this.d, this.c.hashCode() * 961, 31), 31);
    }

    public final String toString() {
        String str;
        String str2;
        long j = this.d;
        String str3 = "";
        if (wk0.C(j)) {
            str = "start=" + ((Object) io0.j(j)) + ", ";
        } else {
            str = "";
        }
        long j2 = this.e;
        if (wk0.C(j2)) {
            str3 = "end=" + ((Object) io0.j(j2)) + ", ";
        }
        StringBuilder sb = new StringBuilder("LinearGradient(colors=");
        sb.append(this.c);
        sb.append(", stops=null, ");
        sb.append(str);
        sb.append(str3);
        sb.append("tileMode=");
        int i = this.f;
        if (vn0.p(i, 0)) {
            str2 = "Clamp";
        } else if (vn0.p(i, 1)) {
            str2 = "Repeated";
        } else if (vn0.p(i, 2)) {
            str2 = "Mirror";
        } else {
            str2 = vn0.p(i, 3) ? "Decal" : "Unknown";
        }
        sb.append((Object) str2);
        sb.append(')');
        return sb.toString();
    }
}
