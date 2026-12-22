package defpackage;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public final class er extends od1 {
    public final /* synthetic */ od1 l;
    public final /* synthetic */ ThreadPoolExecutor m;

    public er(od1 od1Var, ThreadPoolExecutor threadPoolExecutor) {
        this.l = od1Var;
        this.m = threadPoolExecutor;
    }

    @Override // defpackage.od1
    public final void M(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.m;
        try {
            this.l.M(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // defpackage.od1
    public final void N(mw mwVar) {
        ThreadPoolExecutor threadPoolExecutor = this.m;
        try {
            this.l.N(mwVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
