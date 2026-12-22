package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class wq {
    public static volatile Object f;
    public final int a = 24;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final p71 d;
    public final fv0 e;

    public wq() {
        p71 p71VarN = od1.n(new vq(0, 0, false, false));
        this.d = p71VarN;
        this.e = new fv0(p71VarN);
    }

    public final void a() {
        p71 p71Var;
        Object value;
        ArrayDeque arrayDeque;
        boolean z;
        ArrayDeque arrayDeque2;
        do {
            p71Var = this.d;
            value = p71Var.getValue();
            arrayDeque = this.b;
            z = !arrayDeque.isEmpty();
            arrayDeque2 = this.c;
        } while (!p71Var.i(value, new vq(arrayDeque.size(), arrayDeque2.size(), z, !arrayDeque2.isEmpty())));
    }

    public final void b(Object obj) {
        g60.v(obj, "snapshot");
        ArrayDeque arrayDeque = this.b;
        arrayDeque.addLast(obj);
        while (arrayDeque.size() > this.a) {
            arrayDeque.removeFirst();
        }
        this.c.clear();
        a();
    }

    public final Object c(Object obj) {
        g60.v(obj, "currentSnapshot");
        ArrayDeque arrayDeque = this.c;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        ArrayDeque arrayDeque2 = this.b;
        arrayDeque2.addLast(obj);
        while (arrayDeque2.size() > this.a) {
            arrayDeque2.removeFirst();
        }
        Object objRemoveLast = arrayDeque.removeLast();
        a();
        return objRemoveLast;
    }
}
