package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class es extends u implements Serializable {
    public final Enum[] d;

    public es(Enum[] enumArr) {
        this.d = enumArr;
    }

    @Override // defpackage.m
    public final int a() {
        return this.d.length;
    }

    @Override // defpackage.m, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r5 = (Enum) obj;
        g60.v(r5, "element");
        int iOrdinal = r5.ordinal();
        Enum[] enumArr = this.d;
        g60.v(enumArr, "<this>");
        return ((iOrdinal < 0 || iOrdinal >= enumArr.length) ? null : enumArr[iOrdinal]) == r5;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Enum[] enumArr = this.d;
        int length = enumArr.length;
        if (i < 0 || i >= length) {
            throw new IndexOutOfBoundsException(z1.n("index: ", i, ", size: ", length));
        }
        return enumArr[i];
    }

    @Override // defpackage.u, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r5 = (Enum) obj;
        g60.v(r5, "element");
        int iOrdinal = r5.ordinal();
        Enum[] enumArr = this.d;
        g60.v(enumArr, "<this>");
        if (((iOrdinal < 0 || iOrdinal >= enumArr.length) ? null : enumArr[iOrdinal]) == r5) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // defpackage.u, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r2 = (Enum) obj;
        g60.v(r2, "element");
        return indexOf(r2);
    }
}
