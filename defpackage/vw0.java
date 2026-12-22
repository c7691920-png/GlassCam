package defpackage;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;
import androidx.lifecycle.Lifecycle$Event;

/* JADX INFO: loaded from: classes.dex */
public abstract class vw0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, Lifecycle$Event lifecycle$Event) {
        tb0 tb0VarA;
        g60.v(activity, "activity");
        g60.v(lifecycle$Event, "event");
        if (!(activity instanceof rb0) || (tb0VarA = ((rb0) activity).a()) == null) {
            return;
        }
        tb0VarA.d(lifecycle$Event);
    }

    public static void b(Activity activity) {
        g60.v(activity, "activity");
        if (Build.VERSION.SDK_INT >= 29) {
            xw0.a.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new xw0.a());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new xw0(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
