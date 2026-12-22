package androidx.activity;

import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle$State;
import defpackage.az0;
import defpackage.bx;
import defpackage.cx;
import defpackage.cz0;
import defpackage.d1;
import defpackage.eo0;
import defpackage.fl;
import defpackage.g60;
import defpackage.gi;
import defpackage.hi;
import defpackage.ii;
import defpackage.jg1;
import defpackage.k91;
import defpackage.li;
import defpackage.mi;
import defpackage.ni;
import defpackage.nz0;
import defpackage.oi;
import defpackage.pg1;
import defpackage.po0;
import defpackage.qz0;
import defpackage.rz0;
import defpackage.sz0;
import defpackage.tb0;
import defpackage.tj;
import defpackage.tk;
import defpackage.u30;
import defpackage.uv;
import defpackage.uv0;
import defpackage.vi1;
import defpackage.vw0;
import defpackage.w4;
import defpackage.xw0;
import defpackage.yy0;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class ComponentActivity extends androidx.core.app.ComponentActivity implements jg1, u30, sz0 {
    public static final /* synthetic */ int u = 0;
    public final fl e;
    public final d1 f;
    public final uv g;
    public pg1 h;
    public final mi i;
    public final k91 j;
    public final ni k;
    public final CopyOnWriteArrayList l;
    public final CopyOnWriteArrayList m;
    public final CopyOnWriteArrayList n;
    public final CopyOnWriteArrayList o;
    public final CopyOnWriteArrayList p;
    public final CopyOnWriteArrayList q;
    public boolean r;
    public boolean s;
    public final k91 t;

    public ComponentActivity() {
        qz0 qz0Var;
        String str;
        fl flVar = new fl();
        this.e = flVar;
        this.f = new d1(13);
        uv uvVar = new uv(this);
        this.g = uvVar;
        this.i = new mi(this);
        this.j = vi1.H(new oi(this, 2));
        new AtomicInteger();
        this.k = new ni();
        this.l = new CopyOnWriteArrayList();
        this.m = new CopyOnWriteArrayList();
        this.n = new CopyOnWriteArrayList();
        this.o = new CopyOnWriteArrayList();
        this.p = new CopyOnWriteArrayList();
        this.q = new CopyOnWriteArrayList();
        tb0 tb0Var = this.d;
        if (tb0Var == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        tb0Var.a(new gi(0, this));
        this.d.a(new gi(1, this));
        this.d.a(new uv0(this, 1));
        uvVar.d();
        tb0 tb0Var2 = this.d;
        Lifecycle$State lifecycle$State = tb0Var2.c;
        if (lifecycle$State != Lifecycle$State.e && lifecycle$State != Lifecycle$State.f) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Iterator it = ((rz0) uvVar.c).a.iterator();
        do {
            yy0 yy0Var = (yy0) it;
            if (!yy0Var.hasNext()) {
                qz0Var = null;
                break;
            }
            Map.Entry entry = (Map.Entry) yy0Var.next();
            g60.u(entry, "components");
            str = (String) entry.getKey();
            qz0Var = (qz0) entry.getValue();
        } while (!g60.p(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        if (qz0Var == null) {
            nz0 nz0Var = new nz0((rz0) uvVar.c, this);
            ((rz0) uvVar.c).b("androidx.lifecycle.internal.SavedStateHandlesProvider", nz0Var);
            tb0Var2.a(new tj(1, nz0Var));
        }
        ((rz0) uvVar.c).b("android:support:activity-result", new hi(0, this));
        ii iiVar = new ii(this);
        ComponentActivity componentActivity = flVar.b;
        if (componentActivity != null) {
            iiVar.a(componentActivity);
        }
        flVar.a.add(iiVar);
        vi1.H(new oi(this, 0));
        this.t = vi1.H(new oi(this, 3));
    }

    @Override // androidx.core.app.ComponentActivity, defpackage.rb0
    public final tb0 a() {
        return this.d;
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        d();
        View decorView = getWindow().getDecorView();
        g60.u(decorView, "window.decorView");
        this.i.a(decorView);
        super.addContentView(view, layoutParams);
    }

    public final pg1 c() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this.h == null) {
            li liVar = (li) getLastNonConfigurationInstance();
            if (liVar != null) {
                this.h = liVar.a;
            }
            if (this.h == null) {
                this.h = new pg1();
            }
        }
        pg1 pg1Var = this.h;
        g60.s(pg1Var);
        return pg1Var;
    }

    public final void d() {
        View decorView = getWindow().getDecorView();
        g60.u(decorView, "window.decorView");
        decorView.setTag(2131034196, this);
        View decorView2 = getWindow().getDecorView();
        g60.u(decorView2, "window.decorView");
        decorView2.setTag(2131034199, this);
        View decorView3 = getWindow().getDecorView();
        g60.u(decorView3, "window.decorView");
        decorView3.setTag(2131034198, this);
        View decorView4 = getWindow().getDecorView();
        g60.u(decorView4, "window.decorView");
        decorView4.setTag(2131034197, this);
        View decorView5 = getWindow().getDecorView();
        g60.u(decorView5, "window.decorView");
        decorView5.setTag(2131034175, this);
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (this.k.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        ((po0) this.t.getValue()).a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        g60.v(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Iterator it = this.l.iterator();
        while (it.hasNext()) {
            ((tk) it.next()).accept(configuration);
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        uv uvVar = this.g;
        if (!uvVar.a) {
            uvVar.d();
        }
        tb0 tb0Var = ((ComponentActivity) uvVar.b).d;
        if (tb0Var.c.compareTo(Lifecycle$State.g) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + tb0Var.c).toString());
        }
        rz0 rz0Var = (rz0) uvVar.c;
        if (!rz0Var.b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (rz0Var.d) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        rz0Var.c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        rz0Var.d = true;
        fl flVar = this.e;
        flVar.getClass();
        flVar.b = this;
        Iterator it = flVar.a.iterator();
        while (it.hasNext()) {
            ((ii) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i = xw0.e;
        vw0.b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        g60.v(menu, "menu");
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.f.e).iterator();
        if (!it.hasNext()) {
            return true;
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        g60.v(menuItem, "item");
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i != 0) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) this.f.e).iterator();
        if (!it.hasNext()) {
            return false;
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        if (this.r) {
            return;
        }
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            ((tk) it.next()).accept(new w4(23, false));
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        g60.v(intent, "intent");
        super.onNewIntent(intent);
        Iterator it = this.n.iterator();
        while (it.hasNext()) {
            ((tk) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        g60.v(menu, "menu");
        Iterator it = ((CopyOnWriteArrayList) this.f.e).iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.s) {
            return;
        }
        Iterator it = this.p.iterator();
        while (it.hasNext()) {
            ((tk) it.next()).accept(new w4(27, false));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        g60.v(menu, "menu");
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.f.e).iterator();
        if (!it.hasNext()) {
            return true;
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        g60.v(strArr, "permissions");
        g60.v(iArr, "grantResults");
        if (this.k.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        li liVar;
        pg1 pg1Var = this.h;
        if (pg1Var == null && (liVar = (li) getLastNonConfigurationInstance()) != null) {
            pg1Var = liVar.a;
        }
        if (pg1Var == null) {
            return null;
        }
        li liVar2 = new li();
        liVar2.a = pg1Var;
        return liVar2;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        g60.v(bundle, "outState");
        tb0 tb0Var = this.d;
        if (tb0Var != null) {
            Lifecycle$State lifecycle$State = Lifecycle$State.f;
            tb0Var.c("setCurrentState");
            tb0Var.e(lifecycle$State);
        }
        super.onSaveInstanceState(bundle);
        uv uvVar = this.g;
        uvVar.getClass();
        rz0 rz0Var = (rz0) uvVar.c;
        rz0Var.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = rz0Var.c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        cz0 cz0Var = rz0Var.a;
        cz0Var.getClass();
        az0 az0Var = new az0(cz0Var);
        cz0Var.f.put(az0Var, Boolean.FALSE);
        while (az0Var.hasNext()) {
            Map.Entry entry = (Map.Entry) az0Var.next();
            bundle2.putBundle((String) entry.getKey(), ((qz0) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            ((tk) it.next()).accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.q.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (eo0.i()) {
                Trace.beginSection("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            bx bxVar = (bx) this.j.getValue();
            synchronized (bxVar.a) {
                try {
                    bxVar.b = true;
                    Iterator it = bxVar.c.iterator();
                    while (it.hasNext()) {
                        ((cx) it.next()).a();
                    }
                    bxVar.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i) {
        d();
        View decorView = getWindow().getDecorView();
        g60.u(decorView, "window.decorView");
        this.i.a(decorView);
        super.setContentView(i);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        g60.v(intent, "intent");
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        g60.v(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        g60.v(intent, "intent");
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        g60.v(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity
    public final void setContentView(View view) {
        d();
        View decorView = getWindow().getDecorView();
        g60.u(decorView, "window.decorView");
        this.i.a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        g60.v(configuration, "newConfig");
        this.r = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.r = false;
            Iterator it = this.o.iterator();
            while (it.hasNext()) {
                ((tk) it.next()).accept(new w4(23, false));
            }
        } catch (Throwable th) {
            this.r = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        g60.v(configuration, "newConfig");
        this.s = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.s = false;
            Iterator it = this.p.iterator();
            while (it.hasNext()) {
                ((tk) it.next()).accept(new w4(27, false));
            }
        } catch (Throwable th) {
            this.s = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        d();
        View decorView = getWindow().getDecorView();
        g60.u(decorView, "window.decorView");
        this.i.a(decorView);
        super.setContentView(view, layoutParams);
    }
}
