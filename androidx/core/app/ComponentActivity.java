package androidx.core.app;

import android.app.ActionBar;
import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.lifecycle.Lifecycle$State;
import defpackage.g60;
import defpackage.rb0;
import defpackage.tb0;
import defpackage.uf1;
import defpackage.vf1;
import defpackage.vw0;
import defpackage.wi0;
import defpackage.xw0;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ComponentActivity extends Activity implements rb0 {
    public final tb0 d = new tb0(this);

    public tb0 a() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006c  */
    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zBooleanValue;
        g60.v(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        g60.u(decorView, "window.decorView");
        if (wi0.z(decorView, keyEvent)) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return super.dispatchKeyEvent(keyEvent);
        }
        onUserInteraction();
        Window window = getWindow();
        boolean z = false;
        if (window.hasFeature(8)) {
            ActionBar actionBar = getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                if (!wi0.i) {
                    try {
                        wi0.j = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                    } catch (NoSuchMethodException unused) {
                    }
                    wi0.i = true;
                }
                Method method = wi0.j;
                if (method != null) {
                    try {
                        Object objInvoke = method.invoke(actionBar, keyEvent);
                        if (objInvoke == null) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = ((Boolean) objInvoke).booleanValue();
                        }
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                } else {
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    return true;
                }
            }
        }
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView2 = window.getDecorView();
        Field field = vf1.a;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList = uf1.d;
            uf1 uf1Var = (uf1) decorView2.getTag(2131034188);
            if (uf1Var == null) {
                uf1Var = new uf1();
                uf1Var.a = null;
                uf1Var.b = null;
                uf1Var.c = null;
                decorView2.setTag(2131034188, uf1Var);
            }
            if (keyEvent.getAction() == 0) {
                WeakHashMap weakHashMap = uf1Var.a;
                if (weakHashMap != null) {
                    weakHashMap.clear();
                }
                ArrayList arrayList2 = uf1.d;
                if (!arrayList2.isEmpty()) {
                    synchronized (arrayList2) {
                        try {
                            if (uf1Var.a == null) {
                                uf1Var.a = new WeakHashMap();
                            }
                            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                                ArrayList arrayList3 = uf1.d;
                                View view = (View) ((WeakReference) arrayList3.get(size)).get();
                                if (view == null) {
                                    arrayList3.remove(size);
                                } else {
                                    uf1Var.a.put(view, Boolean.TRUE);
                                    for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                        uf1Var.a.put((View) parent, Boolean.TRUE);
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
            View viewA = uf1Var.a(decorView2);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewA != null && !KeyEvent.isModifierKey(keyCode)) {
                    if (uf1Var.b == null) {
                        uf1Var.b = new SparseArray();
                    }
                    uf1Var.b.put(keyCode, new WeakReference(viewA));
                }
            }
            if (viewA != null) {
                z = true;
            }
        }
        if (z) {
            return true;
        }
        return keyEvent.dispatch(this, decorView2 != null ? decorView2.getKeyDispatcherState() : null, this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        g60.v(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        g60.u(decorView, "window.decorView");
        if (wi0.z(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i = xw0.e;
        vw0.b(this);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        g60.v(bundle, "outState");
        Lifecycle$State lifecycle$State = Lifecycle$State.f;
        tb0 tb0Var = this.d;
        tb0Var.c("setCurrentState");
        tb0Var.e(lifecycle$State);
        super.onSaveInstanceState(bundle);
    }
}
