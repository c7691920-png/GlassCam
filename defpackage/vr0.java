package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class vr0 {
    public final ArrayList a;
    public final int b;
    public int c;
    public final ArrayList d;
    public final ml0 e;
    public final k91 f;

    public vr0(int i, ArrayList arrayList) {
        this.a = arrayList;
        this.b = i;
        if (!(i >= 0)) {
            k2.z("Invalid start index");
            throw null;
        }
        this.d = new ArrayList();
        ml0 ml0Var = new ml0();
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            o70 o70Var = (o70) this.a.get(i3);
            int i4 = o70Var.c;
            int i5 = o70Var.d;
            ml0Var.h(i4, new m30(i3, i2, i5));
            i2 += i5;
        }
        this.e = ml0Var;
        this.f = vi1.H(new b(14, this));
    }

    public final boolean a(int i, int i2) {
        int i3;
        ml0 ml0Var = this.e;
        m30 m30Var = (m30) ml0Var.e(i);
        if (m30Var == null) {
            return false;
        }
        int i4 = m30Var.b;
        int i5 = i2 - m30Var.c;
        m30Var.c = i2;
        if (i5 == 0) {
            return true;
        }
        Object[] objArr = ml0Var.c;
        long[] jArr = ml0Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i6 = 0;
        while (true) {
            long j = jArr[i6];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8 - ((~(i6 - length)) >>> 31);
                for (int i8 = 0; i8 < i7; i8++) {
                    if ((255 & j) < 128) {
                        m30 m30Var2 = (m30) objArr[(i6 << 3) + i8];
                        if (m30Var2.b >= i4 && !m30Var2.equals(m30Var) && (i3 = m30Var2.b + i5) >= 0) {
                            m30Var2.b = i3;
                        }
                    }
                    j >>= 8;
                }
                if (i7 != 8) {
                    return true;
                }
            }
            if (i6 == length) {
                return true;
            }
            i6++;
        }
    }
}
