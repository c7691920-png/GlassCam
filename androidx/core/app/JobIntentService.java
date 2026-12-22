package androidx.core.app;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import defpackage.u60;
import defpackage.v60;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class JobIntentService extends Service {
    public v60 d;
    public u60 e;

    static {
        new HashMap();
    }

    public abstract void a();

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        v60 v60Var = this.d;
        if (v60Var != null) {
            return v60Var.getBinder();
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.d = new v60(this);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        return 2;
    }
}
