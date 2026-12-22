package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.lifecycle.Lifecycle$Event;

/* JADX INFO: loaded from: classes.dex */
public final class ou0 extends mr {
    final /* synthetic */ pu0 this$0;

    public static final class a extends mr {
        final /* synthetic */ pu0 this$0;

        public a(pu0 pu0Var) {
            this.this$0 = pu0Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            g60.v(activity, "activity");
            this.this$0.b();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            g60.v(activity, "activity");
            pu0 pu0Var = this.this$0;
            int i = pu0Var.d + 1;
            pu0Var.d = i;
            if (i == 1 && pu0Var.g) {
                pu0Var.i.d(Lifecycle$Event.ON_START);
                pu0Var.g = false;
            }
        }
    }

    public ou0(pu0 pu0Var) {
        this.this$0 = pu0Var;
    }

    @Override // defpackage.mr, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        g60.v(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i = xw0.e;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            g60.t(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((xw0) fragmentFindFragmentByTag).d = this.this$0.k;
        }
    }

    @Override // defpackage.mr, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        g60.v(activity, "activity");
        pu0 pu0Var = this.this$0;
        int i = pu0Var.e - 1;
        pu0Var.e = i;
        if (i == 0) {
            Handler handler = pu0Var.h;
            g60.s(handler);
            handler.postDelayed(pu0Var.j, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        g60.v(activity, "activity");
        nu0.a(activity, new a(this.this$0));
    }

    @Override // defpackage.mr, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        g60.v(activity, "activity");
        pu0 pu0Var = this.this$0;
        int i = pu0Var.d - 1;
        pu0Var.d = i;
        if (i == 0 && pu0Var.f) {
            pu0Var.i.d(Lifecycle$Event.ON_STOP);
            pu0Var.g = true;
        }
    }
}
