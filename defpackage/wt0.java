package defpackage;

import android.content.Context;
import java.io.BufferedWriter;
import java.io.File;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wt0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ Context e;

    public /* synthetic */ wt0(Context context, int i) {
        this.d = i;
        this.e = context;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.d) {
            case 0:
                xt0.a(this.e);
                return;
            case 1:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new wt0(this.e, 2));
                return;
            case 2:
                f60.W(this.e, new tu0(), f60.r, false);
                return;
            default:
                Context context = this.e;
                hm.r(false);
                synchronized (hm.o) {
                    try {
                        if (hm.w) {
                            hm.j0(hm.e0() + " [SESSION] === ENDED (duration=" + Math.max(0L, (System.currentTimeMillis() - hm.v) / 1000) + "s) ===");
                            hm.I();
                            BufferedWriter bufferedWriter = hm.t;
                            if (bufferedWriter != null) {
                                try {
                                    bufferedWriter.close();
                                    break;
                                } catch (Throwable unused) {
                                }
                                hm.t = null;
                            }
                            hm.w = false;
                            File file = hm.s;
                            if (file != null && context != null) {
                                hm.f0(context, file);
                                hm.X(context);
                                hm.Y(context);
                            }
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}
