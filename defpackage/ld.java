package defpackage;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes.dex */
public final class ld implements bo0 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ ld(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) this.b) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((ex) this.b).getClass().getSimpleName() + '@' + hm.M(this) + ']';
            default:
                return "DisposeOnCancel[" + ((to) this.b) + ']';
        }
    }
}
