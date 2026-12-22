package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class xy0 implements hl, xl {
    public static final AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(xy0.class, Object.class, "result");
    public final hl d;
    private volatile Object result;

    public xy0(hl hlVar, CoroutineSingletons coroutineSingletons) {
        this.d = hlVar;
        this.result = coroutineSingletons;
    }

    public final Object a() throws Throwable {
        Object obj = this.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.e;
        if (obj == coroutineSingletons) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.d;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, coroutineSingletons, coroutineSingletons2)) {
                if (atomicReferenceFieldUpdater.get(this) != coroutineSingletons) {
                    obj = this.result;
                }
            }
            return CoroutineSingletons.d;
        }
        if (obj == CoroutineSingletons.f) {
            return CoroutineSingletons.d;
        }
        if (obj instanceof ex0) {
            throw ((ex0) obj).d;
        }
        return obj;
    }

    @Override // defpackage.xl
    public final xl i() {
        hl hlVar = this.d;
        if (hlVar instanceof xl) {
            return (xl) hlVar;
        }
        return null;
    }

    @Override // defpackage.hl
    public final pl m() {
        return this.d.m();
    }

    @Override // defpackage.hl
    public final void o(Object obj) {
        while (true) {
            Object obj2 = this.result;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.e;
            if (obj2 == coroutineSingletons) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, coroutineSingletons, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != coroutineSingletons) {
                    }
                }
                return;
            }
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.d;
            if (obj2 != coroutineSingletons2) {
                throw new IllegalStateException("Already resumed");
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = e;
            CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.f;
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(this, coroutineSingletons2, coroutineSingletons3)) {
                    this.d.o(obj);
                    return;
                }
            } while (atomicReferenceFieldUpdater2.get(this) == coroutineSingletons2);
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.d;
    }
}
