package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import defpackage.b50;
import defpackage.g60;
import defpackage.nb0;
import defpackage.ob0;
import defpackage.ou0;
import defpackage.p7;
import defpackage.pu0;
import defpackage.qr;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements b50 {
    @Override // defpackage.b50
    public final List a() {
        return qr.d;
    }

    @Override // defpackage.b50
    public final Object b(Context context) {
        g60.v(context, "context");
        p7 p7VarL = p7.l(context);
        g60.u(p7VarL, "getInstance(context)");
        if (!((HashSet) p7VarL.b).contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!ob0.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            g60.t(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new nb0());
        }
        pu0 pu0Var = pu0.l;
        pu0Var.getClass();
        pu0Var.h = new Handler();
        pu0Var.i.d(Lifecycle$Event.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        g60.t(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new ou0(pu0Var));
        return pu0Var;
    }
}
