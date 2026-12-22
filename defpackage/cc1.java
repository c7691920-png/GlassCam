package defpackage;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class cc1 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(cc1.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;
    public gs[] a;

    public final void a(gs gsVar) {
        gsVar.d((hs) this);
        gs[] gsVarArr = this.a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        if (gsVarArr == null) {
            gsVarArr = new gs[4];
            this.a = gsVarArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= gsVarArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(gsVarArr, atomicIntegerFieldUpdater.get(this) * 2);
            g60.u(objArrCopyOf, "copyOf(...)");
            gsVarArr = (gs[]) objArrCopyOf;
            this.a = gsVarArr;
        }
        int i = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i + 1);
        gsVarArr[i] = gsVar;
        gsVar.e = i;
        c(i);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075 A[LOOP:0: B:9:0x003a->B:21:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007a A[EDGE_INSN: B:24:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[EDGE_INSN: B:25:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    public final gs b(int i) {
        int i2;
        int i3;
        Object[] objArr;
        int i4;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.a;
        g60.s(objArr2);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i < atomicIntegerFieldUpdater.get(this)) {
            d(i, atomicIntegerFieldUpdater.get(this));
            int i5 = (i - 1) / 2;
            if (i > 0) {
                gs gsVar = objArr2[i];
                g60.s(gsVar);
                Object obj2 = objArr2[i5];
                g60.s(obj2);
                if (gsVar.compareTo(obj2) < 0) {
                    d(i, i5);
                    c(i5);
                } else {
                    while (true) {
                        i2 = i * 2;
                        i3 = i2 + 1;
                        if (i3 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        objArr = this.a;
                        g60.s(objArr);
                        i4 = i2 + 2;
                        if (i4 < atomicIntegerFieldUpdater.get(this)) {
                            comparable3 = objArr[i4];
                            g60.s(comparable3);
                            obj = objArr[i3];
                            g60.s(obj);
                            if (comparable3.compareTo(obj) >= 0) {
                                i4 = i3;
                            }
                        } else {
                            i4 = i3;
                        }
                        comparable = objArr[i];
                        g60.s(comparable);
                        comparable2 = objArr[i4];
                        g60.s(comparable2);
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        d(i, i4);
                        i = i4;
                    }
                }
            } else {
                while (true) {
                    i2 = i * 2;
                    i3 = i2 + 1;
                    if (i3 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                        break;
                    }
                    objArr = this.a;
                    g60.s(objArr);
                    i4 = i2 + 2;
                    if (i4 < atomicIntegerFieldUpdater.get(this)) {
                        comparable3 = objArr[i4];
                        g60.s(comparable3);
                        obj = objArr[i3];
                        g60.s(obj);
                        if (comparable3.compareTo(obj) >= 0) {
                            i4 = i3;
                        }
                    } else {
                        i4 = i3;
                    }
                    comparable = objArr[i];
                    g60.s(comparable);
                    comparable2 = objArr[i4];
                    g60.s(comparable2);
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    d(i, i4);
                    i = i4;
                }
            }
        }
        gs gsVar2 = objArr2[atomicIntegerFieldUpdater.get(this)];
        g60.s(gsVar2);
        gsVar2.d(null);
        gsVar2.e = -1;
        objArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return gsVar2;
    }

    public final void c(int i) {
        while (i > 0) {
            gs[] gsVarArr = this.a;
            g60.s(gsVarArr);
            int i2 = (i - 1) / 2;
            gs gsVar = gsVarArr[i2];
            g60.s(gsVar);
            gs gsVar2 = gsVarArr[i];
            g60.s(gsVar2);
            if (gsVar.compareTo(gsVar2) <= 0) {
                return;
            }
            d(i, i2);
            i = i2;
        }
    }

    public final void d(int i, int i2) {
        gs[] gsVarArr = this.a;
        g60.s(gsVarArr);
        gs gsVar = gsVarArr[i2];
        g60.s(gsVar);
        gs gsVar2 = gsVarArr[i];
        g60.s(gsVar2);
        gsVarArr[i] = gsVar;
        gsVarArr[i2] = gsVar2;
        gsVar.e = i;
        gsVar2.e = i2;
    }
}
