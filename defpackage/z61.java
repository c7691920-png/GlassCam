package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class z61 implements Cloneable {
    public /* synthetic */ int[] d;
    public /* synthetic */ Object[] e;
    public /* synthetic */ int f;

    public z61() {
        int i;
        int i2 = 4;
        while (true) {
            i = 40;
            if (i2 >= 32) {
                break;
            }
            int i3 = (1 << i2) - 12;
            if (40 <= i3) {
                i = i3;
                break;
            }
            i2++;
        }
        int i4 = i / 4;
        this.d = new int[i4];
        this.e = new Object[i4];
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final z61 clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        g60.t(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        z61 z61Var = (z61) objClone;
        z61Var.d = (int[]) this.d.clone();
        z61Var.e = (Object[]) this.e.clone();
        return z61Var;
    }

    public final Object b(int i) {
        Object obj;
        int iV = od1.v(this.f, i, this.d);
        if (iV < 0 || (obj = this.e[iV]) == yi0.g) {
            return null;
        }
        return obj;
    }

    public final void c(int i, Object obj) {
        int iV = od1.v(this.f, i, this.d);
        if (iV >= 0) {
            this.e[iV] = obj;
            return;
        }
        int i2 = ~iV;
        int i3 = this.f;
        if (i2 < i3) {
            Object[] objArr = this.e;
            if (objArr[i2] == yi0.g) {
                this.d[i2] = i;
                objArr[i2] = obj;
                return;
            }
        }
        if (i3 >= this.d.length) {
            int i4 = (i3 + 1) * 4;
            for (int i5 = 4; i5 < 32; i5++) {
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
            }
            int i7 = i4 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.d, i7);
            g60.u(iArrCopyOf, "copyOf(this, newSize)");
            this.d = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.e, i7);
            g60.u(objArrCopyOf, "copyOf(this, newSize)");
            this.e = objArrCopyOf;
        }
        int i8 = this.f;
        if (i8 - i2 != 0) {
            int[] iArr = this.d;
            int i9 = i2 + 1;
            j8.X(i9, i2, i8, iArr, iArr);
            Object[] objArr2 = this.e;
            j8.Y(objArr2, objArr2, i9, i2, this.f);
        }
        this.d[i2] = i;
        this.e[i2] = obj;
        this.f++;
    }

    public final String toString() {
        int i = this.f;
        if (i <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i * 28);
        sb.append('{');
        int i2 = this.f;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(this.d[i3]);
            sb.append('=');
            Object obj = this.e[i3];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        g60.u(string, "buffer.toString()");
        return string;
    }
}
