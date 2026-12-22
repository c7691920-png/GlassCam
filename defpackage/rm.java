package defpackage;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class rm extends is implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final rm m;
    public static final long n;

    static {
        Long l;
        rm rmVar = new rm();
        m = rmVar;
        rmVar.w(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        n = timeUnit.toNanos(l.longValue());
    }

    @Override // defpackage.js
    public final void A(long j, gs gsVar) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // defpackage.is, defpackage.js
    public final void B() {
        debugStatus = 4;
        super.B();
    }

    @Override // defpackage.is
    public final void C(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.C(runnable);
    }

    public final synchronized void H() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            is.j.set(this, null);
            is.k.set(this, null);
            notifyAll();
        }
    }

    @Override // defpackage.js
    public final Thread o() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "rm");
                    _thread = thread;
                    thread.setContextClassLoader(m.getClass().getClassLoader());
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ac1.a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    _thread = null;
                    H();
                    if (F()) {
                        return;
                    }
                    o();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jY = y();
                    if (jY == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = n + jNanoTime;
                        }
                        long j2 = j - jNanoTime;
                        if (j2 <= 0) {
                            _thread = null;
                            H();
                            if (F()) {
                                return;
                            }
                            o();
                            return;
                        }
                        if (jY > j2) {
                            jY = j2;
                        }
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (jY > 0) {
                        int i2 = debugStatus;
                        if (i2 == 2 || i2 == 3) {
                            _thread = null;
                            H();
                            if (F()) {
                                return;
                            }
                            o();
                            return;
                        }
                        LockSupport.parkNanos(this, jY);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            H();
            if (!F()) {
                o();
            }
            throw th;
        }
    }

    @Override // defpackage.rl
    public final String toString() {
        return "DefaultExecutor";
    }
}
