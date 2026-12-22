package defpackage;

import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle$Event;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gi implements pb0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gi(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    @Override // defpackage.pb0
    public final void a(rb0 rb0Var, Lifecycle$Event lifecycle$Event) {
        Window window;
        View viewPeekDecorView;
        switch (this.d) {
            case 0:
                int i = ComponentActivity.u;
                if (lifecycle$Event == Lifecycle$Event.ON_STOP && (window = ((ComponentActivity) this.e).getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                    viewPeekDecorView.cancelPendingInputEvents();
                    break;
                }
                break;
            case 1:
                ComponentActivity componentActivity = (ComponentActivity) this.e;
                int i2 = ComponentActivity.u;
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    componentActivity.e.b = null;
                    if (!componentActivity.isChangingConfigurations()) {
                        LinkedHashMap linkedHashMap = (LinkedHashMap) componentActivity.c().a;
                        Iterator it = linkedHashMap.values().iterator();
                        while (it.hasNext()) {
                            ((oz0) it.next()).a();
                        }
                        linkedHashMap.clear();
                    }
                    mi miVar = componentActivity.i;
                    ComponentActivity componentActivity2 = miVar.g;
                    componentActivity2.getWindow().getDecorView().removeCallbacks(miVar);
                    componentActivity2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(miVar);
                }
                break;
            default:
                rz0 rz0Var = (rz0) this.e;
                g60.v(rz0Var, "this$0");
                if (lifecycle$Event == Lifecycle$Event.ON_START) {
                    rz0Var.f = true;
                } else if (lifecycle$Event == Lifecycle$Event.ON_STOP) {
                    rz0Var.f = false;
                }
                break;
        }
    }
}
