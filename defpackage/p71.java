package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes.dex */
public final class p71 extends i0 implements hm0, su, nx {
    public static final /* synthetic */ AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(p71.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;
    public int h;

    public p71(Object obj) {
        this._state$volatile = obj;
    }

    @Override // defpackage.tu
    public final Object b(Object obj, hl hlVar) {
        if (obj == null) {
            obj = wi0.f;
        }
        j(null, obj);
        return ie1.a;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00e8 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:14:0x0039, B:28:0x007e, B:30:0x0086, B:33:0x008d, B:34:0x0091, B:36:0x0094, B:46:0x00b5, B:49:0x00c5, B:50:0x00df, B:56:0x00f1, B:53:0x00e8, B:55:0x00ee, B:38:0x009a, B:42:0x00a1, B:21:0x0053, B:24:0x005d, B:27:0x006e), top: B:63:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[LOOP:0: B:50:0x00df->B:68:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00c4 -> B:28:0x007e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.su
    public final java.lang.Object c(defpackage.tu r17, defpackage.hl r18) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p71.c(tu, hl):java.lang.Object");
    }

    @Override // defpackage.i0
    public final j0 d() {
        return new q71();
    }

    @Override // defpackage.nx
    public final su e(pl plVar, int i2, BufferOverflow bufferOverflow) {
        return ((((i2 < 0 || i2 >= 2) && i2 != -2) || bufferOverflow != BufferOverflow.e) && !((i2 == 0 || i2 == -3) && bufferOverflow == BufferOverflow.d)) ? new qe(this, plVar, i2, bufferOverflow) : this;
    }

    @Override // defpackage.i0
    public final j0[] f() {
        return new q71[2];
    }

    @Override // defpackage.n71
    public final Object getValue() {
        jr jrVar = wi0.f;
        Object obj = i.get(this);
        if (obj == jrVar) {
            return null;
        }
        return obj;
    }

    public final boolean i(Object obj, Object obj2) {
        jr jrVar = wi0.f;
        if (obj == null) {
            obj = jrVar;
        }
        return j(obj, obj2);
    }

    public final boolean j(Object obj, Object obj2) {
        int i2;
        j0[] j0VarArr;
        jr jrVar;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !g60.p(obj3, obj)) {
                return false;
            }
            if (g60.p(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i3 = this.h;
            if ((i3 & 1) != 0) {
                this.h = i3 + 2;
                return true;
            }
            int i4 = i3 + 1;
            this.h = i4;
            j0[] j0VarArr2 = this.d;
            while (true) {
                q71[] q71VarArr = (q71[]) j0VarArr2;
                if (q71VarArr != null) {
                    for (q71 q71Var : q71VarArr) {
                        if (q71Var != null) {
                            AtomicReference atomicReference = q71Var.a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 == null || obj4 == (jrVar = od1.k)) {
                                    break;
                                }
                                jr jrVar2 = od1.j;
                                if (obj4 != jrVar2) {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, jrVar2)) {
                                            ((pd) obj4).o(ie1.a);
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                } else {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, jrVar)) {
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i2 = this.h;
                    if (i2 == i4) {
                        this.h = i4 + 1;
                        return true;
                    }
                    j0VarArr = this.d;
                }
                j0VarArr2 = j0VarArr;
                i4 = i2;
            }
        }
    }
}
