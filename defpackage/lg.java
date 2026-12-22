package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class lg extends rg {
    public static boolean h0(Iterable iterable, Object obj) {
        int iIndexOf;
        g60.v(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (iterable instanceof List) {
            iIndexOf = ((List) iterable).indexOf(obj);
        } else {
            int i = 0;
            for (Object obj2 : iterable) {
                if (i < 0) {
                    mg.d0();
                    throw null;
                }
                if (g60.p(obj, obj2)) {
                    iIndexOf = i;
                } else {
                    i++;
                }
            }
            iIndexOf = -1;
        }
        return iIndexOf >= 0;
    }

    public static Object i0(List list) {
        g60.v(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static Object j0(List list) {
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static final void k0(Collection collection, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, ex exVar) {
        g60.v(collection, "<this>");
        g60.v(charSequence, "separator");
        g60.v(charSequence2, "prefix");
        g60.v(charSequence3, "postfix");
        g60.v(charSequence4, "truncated");
        sb.append(charSequence2);
        Iterator it = collection.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i2++;
            if (i2 > 1) {
                sb.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            if (exVar != null) {
                sb.append((CharSequence) exVar.g(next));
            } else {
                if (next != null ? next instanceof CharSequence : true) {
                    sb.append((CharSequence) next);
                } else if (next instanceof Character) {
                    sb.append(((Character) next).charValue());
                } else {
                    sb.append((CharSequence) next.toString());
                }
            }
        }
        if (i >= 0 && i2 > i) {
            sb.append(charSequence4);
        }
        sb.append(charSequence3);
    }

    public static String l0(Collection collection, String str, String str2, String str3, ex exVar, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i & 2) != 0 ? "" : str2;
        String str6 = (i & 4) != 0 ? "" : str3;
        if ((i & 32) != 0) {
            exVar = null;
        }
        g60.v(collection, "<this>");
        g60.v(str4, "separator");
        g60.v(str5, "prefix");
        g60.v(str6, "postfix");
        StringBuilder sb = new StringBuilder();
        k0(collection, sb, str4, str5, str6, -1, "...", exVar);
        return sb.toString();
    }

    public static Object m0(List list) {
        g60.v(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(mg.Z(list));
    }

    public static ArrayList n0(Collection collection, List list) {
        g60.v(collection, "<this>");
        ArrayList arrayList = new ArrayList(list.size() + collection.size());
        arrayList.addAll(collection);
        arrayList.addAll(list);
        return arrayList;
    }

    public static ArrayList o0(List list, Serializable serializable) {
        g60.v(list, "<this>");
        ArrayList arrayList = new ArrayList(list.size() + 1);
        arrayList.addAll(list);
        arrayList.add(serializable);
        return arrayList;
    }

    public static int[] p0(ArrayList arrayList) {
        int[] iArr = new int[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = ((Number) it.next()).intValue();
            i++;
        }
        return iArr;
    }

    public static List q0(Iterable iterable) {
        ArrayList arrayListR0;
        g60.v(iterable, "<this>");
        boolean z = iterable instanceof Collection;
        qr qrVar = qr.d;
        if (z) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                return qrVar;
            }
            if (size != 1) {
                return r0(collection);
            }
            return od1.L(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
        }
        if (z) {
            arrayListR0 = r0((Collection) iterable);
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            arrayListR0 = arrayList;
        }
        int size2 = arrayListR0.size();
        if (size2 != 0) {
            return size2 != 1 ? arrayListR0 : od1.L(arrayListR0.get(0));
        }
        return qrVar;
    }

    public static ArrayList r0(Collection collection) {
        g60.v(collection, "<this>");
        return new ArrayList(collection);
    }
}
