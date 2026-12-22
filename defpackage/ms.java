package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class ms extends ls implements ln {
    public final ExecutorService f;

    public ms(ExecutorService executorService) {
        this.f = executorService;
        if (executorService instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executorService).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ExecutorService executorService = this.f;
        if (executorService == null) {
            executorService = null;
        }
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // defpackage.ln
    public final void d(long j, pd pdVar) {
        ExecutorService executorService = this.f;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executorService instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorService : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(new q30(this, pdVar, 2), j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                r60 r60Var = (r60) pdVar.h.c(d2.B);
                if (r60Var != null) {
                    r60Var.a(cancellationException);
                }
            }
        }
        if (scheduledFutureSchedule != null) {
            pdVar.u(new ld(0, scheduledFutureSchedule));
        } else {
            rm.m.d(j, pdVar);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ms) && ((ms) obj).f == this.f;
    }

    @Override // defpackage.rl
    public final void f(pl plVar, Runnable runnable) {
        try {
            this.f.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            r60 r60Var = (r60) plVar.c(d2.B);
            if (r60Var != null) {
                r60Var.a(cancellationException);
            }
            fn fnVar = mo.a;
            zm.f.f(plVar, runnable);
        }
    }

    public final int hashCode() {
        return System.identityHashCode(this.f);
    }

    @Override // defpackage.rl
    public final String toString() {
        return this.f.toString();
    }
}
