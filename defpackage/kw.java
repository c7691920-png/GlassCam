package defpackage;

import android.util.Log;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: classes.dex */
public final class kw extends p implements CoroutineExceptionHandler {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kw(ol olVar, int i) {
        super(olVar);
        this.e = i;
    }

    private final void f(pl plVar, Throwable th) {
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void e(pl plVar, Throwable th) {
        switch (this.e) {
            case 0:
                break;
            default:
                Log.e("SmoothCamConc", "Uncaught coroutine failure", th);
                break;
        }
    }
}
