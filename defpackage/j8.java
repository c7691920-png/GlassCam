package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class j8 extends f60 {
    public static void X(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        g60.v(iArr, "<this>");
        g60.v(iArr2, "destination");
        System.arraycopy(iArr, i2, iArr2, i, i3 - i2);
    }

    public static void Y(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        g60.v(objArr, "<this>");
        g60.v(objArr2, "destination");
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
    }

    public static /* synthetic */ void Z(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = iArr.length;
        }
        X(i, 0, i2, iArr, iArr2);
    }

    public static /* synthetic */ void a0(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        Y(objArr, objArr2, 0, i, i2);
    }

    public static Object[] b0(Object[] objArr, int i, int i2) {
        g60.v(objArr, "<this>");
        int length = objArr.length;
        if (i2 <= length) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i, i2);
            g60.u(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i2 + ") is greater than size (" + length + ").");
    }

    public static void c0(Object[] objArr, int i, int i2) {
        g60.v(objArr, "<this>");
        Arrays.fill(objArr, i, i2, (Object) null);
    }

    public static void d0(long[] jArr) {
        int length = jArr.length;
        g60.v(jArr, "<this>");
        Arrays.fill(jArr, 0, length, -9187201950435737472L);
    }

    public static v50 e0(int[] iArr) {
        return new v50(0, iArr.length - 1, 1);
    }

    public static int f0(Object[] objArr, Object obj) {
        g60.v(objArr, "<this>");
        int i = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i < length2) {
            if (obj.equals(objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }
}
