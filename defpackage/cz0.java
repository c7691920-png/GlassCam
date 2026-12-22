package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class cz0 implements Iterable {
    public zy0 d;
    public zy0 e;
    public final WeakHashMap f = new WeakHashMap();
    public int g = 0;

    public zy0 a(Object obj) {
        zy0 zy0Var = this.d;
        while (zy0Var != null && !zy0Var.d.equals(obj)) {
            zy0Var = zy0Var.f;
        }
        return zy0Var;
    }

    public Object b(Object obj) {
        zy0 zy0VarA = a(obj);
        if (zy0VarA == null) {
            return null;
        }
        this.g--;
        WeakHashMap weakHashMap = this.f;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((bz0) it.next()).a(zy0VarA);
            }
        }
        zy0 zy0Var = zy0VarA.g;
        if (zy0Var != null) {
            zy0Var.f = zy0VarA.f;
        } else {
            this.d = zy0VarA.f;
        }
        zy0 zy0Var2 = zy0VarA.f;
        if (zy0Var2 != null) {
            zy0Var2.g = zy0Var;
        } else {
            this.e = zy0Var;
        }
        zy0VarA.f = null;
        zy0VarA.g = null;
        return zy0VarA.e;
    }

    public final boolean equals(Object obj) {
        yy0 yy0Var;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cz0)) {
            return false;
        }
        cz0 cz0Var = (cz0) obj;
        if (this.g != cz0Var.g) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = cz0Var.iterator();
        while (true) {
            yy0Var = (yy0) it;
            if (!yy0Var.hasNext()) {
                break;
            }
            yy0 yy0Var2 = (yy0) it2;
            if (!yy0Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) yy0Var.next();
            Object next = yy0Var2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (yy0Var.hasNext() || ((yy0) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            yy0 yy0Var = (yy0) it;
            if (!yy0Var.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) yy0Var.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        yy0 yy0Var = new yy0(this.d, this.e, 0);
        this.f.put(yy0Var, Boolean.FALSE);
        return yy0Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            yy0 yy0Var = (yy0) it;
            if (!yy0Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) yy0Var.next()).toString());
            if (yy0Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
