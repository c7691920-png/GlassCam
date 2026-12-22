package defpackage;

import android.os.Handler;
import android.os.Trace;

/* JADX INFO: loaded from: classes.dex */
public final class fr implements Runnable {
    public final /* synthetic */ int d;

    public /* synthetic */ fr(int i) {
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.d) {
            case 0:
                try {
                    int i = oc1.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (cr.k != null) {
                        cr.a().c();
                        break;
                    }
                    return;
                } finally {
                    int i2 = oc1.a;
                    Trace.endSection();
                }
            default:
                synchronized (hm.o) {
                    try {
                        if (hm.w) {
                            hm.r(false);
                            Handler handler = hm.q;
                            if (handler == null || !hm.w) {
                                return;
                            }
                            handler.postDelayed(this, 8000L);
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
