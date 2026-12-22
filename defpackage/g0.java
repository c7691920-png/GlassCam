package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class g0 implements Future {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(g0.class.getName());
    public static final od1 f;
    public static final Object g;
    public volatile Object a;
    public volatile c0 b;
    public volatile f0 c;

    static {
        od1 e0Var;
        try {
            e0Var = new d0(AtomicReferenceFieldUpdater.newUpdater(f0.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(f0.class, f0.class, "b"), AtomicReferenceFieldUpdater.newUpdater(g0.class, f0.class, "c"), AtomicReferenceFieldUpdater.newUpdater(g0.class, c0.class, "b"), AtomicReferenceFieldUpdater.newUpdater(g0.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            e0Var = new e0();
        }
        f = e0Var;
        if (th != null) {
            e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        g = new Object();
    }

    public static void b(g0 g0Var) {
        f0 f0Var;
        c0 c0Var;
        do {
            f0Var = g0Var.c;
        } while (!f.z(g0Var, f0Var, f0.c));
        while (f0Var != null) {
            Thread thread = f0Var.a;
            if (thread != null) {
                f0Var.a = null;
                LockSupport.unpark(thread);
            }
            f0Var = f0Var.b;
        }
        do {
            c0Var = g0Var.b;
        } while (!f.x(g0Var, c0Var));
        c0 c0Var2 = null;
        while (c0Var != null) {
            c0 c0Var3 = c0Var.a;
            c0Var.a = c0Var2;
            c0Var2 = c0Var;
            c0Var = c0Var3;
        }
        while (c0Var2 != null) {
            c0Var2 = c0Var2.a;
            try {
                throw null;
            } catch (RuntimeException e2) {
                e.log(Level.SEVERE, "RuntimeException while executing runnable null with executor null", (Throwable) e2);
            }
        }
    }

    public static Object c(Object obj) throws ExecutionException {
        if (obj instanceof a0) {
            CancellationException cancellationException = ((a0) obj).a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof b0) {
            ((b0) obj).getClass();
            throw new ExecutionException((Throwable) null);
        }
        if (obj == g) {
            return null;
        }
        return obj;
    }

    public static Object d(g0 g0Var) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = g0Var.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public final void a(StringBuilder sb) {
        try {
            Object objD = d(this);
            sb.append("SUCCESS, result=[");
            sb.append(objD == this ? "this future" : String.valueOf(objD));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e3) {
            sb.append("FAILURE, cause=[");
            sb.append(e3.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        a0 a0Var;
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (d) {
            a0Var = new a0(z, new CancellationException("Future.cancel() was called."));
        } else {
            a0Var = z ? a0.b : a0.c;
        }
        if (!f.y(this, obj, a0Var)) {
            return false;
        }
        b(this);
        return true;
    }

    public final void e(f0 f0Var) {
        f0Var.a = null;
        while (true) {
            f0 f0Var2 = this.c;
            if (f0Var2 == f0.c) {
                return;
            }
            f0 f0Var3 = null;
            while (f0Var2 != null) {
                f0 f0Var4 = f0Var2.b;
                if (f0Var2.a != null) {
                    f0Var3 = f0Var2;
                } else if (f0Var3 != null) {
                    f0Var3.b = f0Var4;
                    if (f0Var3.a == null) {
                    }
                } else if (!f.z(this, f0Var2, f0Var4)) {
                }
                f0Var2 = f0Var4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if (obj != null) {
            return c(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            f0 f0Var = this.c;
            f0 f0Var2 = f0.c;
            if (f0Var != f0Var2) {
                f0 f0Var3 = new f0();
                while (true) {
                    od1 od1Var = f;
                    od1Var.O(f0Var3, f0Var);
                    if (od1Var.z(this, f0Var, f0Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                e(f0Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return c(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        e(f0Var3);
                        break;
                    }
                    f0Var = this.c;
                    if (f0Var == f0Var2) {
                    }
                }
            }
            return c(this.a);
        }
        while (nanos > 0) {
            Object obj3 = this.a;
            if (obj3 != null) {
                return c(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof a0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.a != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.a instanceof a0) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e2) {
                str = "Exception thrown from implementation: " + e2.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return c(obj2);
            }
            f0 f0Var = this.c;
            f0 f0Var2 = f0.c;
            if (f0Var != f0Var2) {
                f0 f0Var3 = new f0();
                do {
                    od1 od1Var = f;
                    od1Var.O(f0Var3, f0Var);
                    if (od1Var.z(this, f0Var, f0Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                e(f0Var3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return c(obj);
                    }
                    f0Var = this.c;
                } while (f0Var != f0Var2);
            }
            return c(this.a);
        }
        throw new InterruptedException();
    }
}
