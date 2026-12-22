package defpackage;

import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public abstract class ng extends mg {
    public static int e0(Iterable iterable) {
        g60.v(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        return 10;
    }
}
