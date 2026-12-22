package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class nw implements br {
    public final Context d;
    public final mw e;
    public final w4 f;
    public final Object g;
    public Handler h;
    public ThreadPoolExecutor i;
    public ThreadPoolExecutor j;
    public od1 k;

    public nw(Context context, mw mwVar) {
        w4 w4Var = ow.d;
        this.g = new Object();
        hl0.b(context, "Context cannot be null");
        this.d = context.getApplicationContext();
        this.e = mwVar;
        this.f = w4Var;
    }

    public final void a() {
        synchronized (this.g) {
            try {
                this.k = null;
                Handler handler = this.h;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.h = null;
                ThreadPoolExecutor threadPoolExecutor = this.j;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.i = null;
                this.j = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final yw b() {
        try {
            w4 w4Var = this.f;
            Context context = this.d;
            mw mwVar = this.e;
            w4Var.getClass();
            xw xwVarG = wi0.G(context, mwVar);
            int i = xwVarG.a;
            if (i != 0) {
                throw new RuntimeException(z1.m("fetchFonts failed (", i, ")"));
            }
            yw[] ywVarArr = (yw[]) xwVarG.b;
            if (ywVarArr == null || ywVarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return ywVarArr[0];
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("provider not found", e);
        }
    }

    @Override // defpackage.br
    public final void k(od1 od1Var) {
        synchronized (this.g) {
            this.k = od1Var;
        }
        synchronized (this.g) {
            try {
                if (this.k == null) {
                    return;
                }
                if (this.i == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ik("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.j = threadPoolExecutor;
                    this.i = threadPoolExecutor;
                }
                this.i.execute(new x1(10, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
