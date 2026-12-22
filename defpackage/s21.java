package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class s21 extends t21 {
    public static Object E(fu fuVar) {
        eu euVar = new eu(fuVar);
        if (euVar.hasNext()) {
            return euVar.next();
        }
        return null;
    }

    public static q21 F(Object obj, ex exVar) {
        return obj == null ? ur.a : new fu(new u21(0, obj), exVar, 1);
    }

    public static fu G(q21 q21Var, ex exVar) {
        return new fu(new fu(q21Var, exVar), new kb(6), 0);
    }

    public static List H(q21 q21Var) {
        Iterator it = q21Var.iterator();
        if (!it.hasNext()) {
            return qr.d;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return od1.L(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
