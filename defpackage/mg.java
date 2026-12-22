package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class mg extends od1 {
    public static ArrayList Y(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new a8(objArr, true));
    }

    public static int Z(List list) {
        g60.v(list, "<this>");
        return list.size() - 1;
    }

    public static List a0(Object... objArr) {
        if (objArr.length <= 0) {
            return qr.d;
        }
        List listAsList = Arrays.asList(objArr);
        g60.u(listAsList, "asList(...)");
        return listAsList;
    }

    public static ArrayList b0(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new a8(objArr, true));
    }

    public static final void c0(int i, int i2, int i3) {
        if (i2 > i3) {
            throw new IllegalArgumentException("fromIndex (" + i2 + ") is greater than toIndex (" + i3 + ").");
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException(z1.m("fromIndex (", i2, ") is less than zero."));
        }
        if (i3 <= i) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i3 + ") is greater than size (" + i + ").");
    }

    public static void d0() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
