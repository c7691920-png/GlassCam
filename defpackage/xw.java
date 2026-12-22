package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class xw {
    public int a;
    public Object b;

    public xw(jd1 jd1Var, int i) {
        this.b = jd1Var;
        this.a = i;
    }

    public void a(long j) {
        if (b(j)) {
            return;
        }
        int i = this.a;
        long[] jArr = (long[]) this.b;
        if (i >= jArr.length) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i + 1, jArr.length * 2));
            g60.u(jArrCopyOf, "copyOf(this, newSize)");
            this.b = jArrCopyOf;
        }
        ((long[]) this.b)[i] = j;
        if (i >= this.a) {
            this.a = i + 1;
        }
    }

    public boolean b(long j) {
        int i = this.a;
        for (int i2 = 0; i2 < i; i2++) {
            if (((long[]) this.b)[i2] == j) {
                return true;
            }
        }
        return false;
    }

    public void c(int i) {
        int i2 = this.a;
        if (i < i2) {
            int i3 = i2 - 1;
            while (i < i3) {
                long[] jArr = (long[]) this.b;
                int i4 = i + 1;
                jArr[i] = jArr[i4];
                i = i4;
            }
            this.a--;
        }
    }

    public xw(int i, yw[] ywVarArr) {
        this.a = i;
        this.b = ywVarArr;
    }
}
