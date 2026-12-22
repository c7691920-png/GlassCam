package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x21 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        hm.r(false);
        synchronized (hm.o) {
            try {
                hm.I();
                File file = hm.s;
                if (file != null && (context = hm.r) != null) {
                    hm.f0(context, file);
                    hm.Y(hm.r);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
