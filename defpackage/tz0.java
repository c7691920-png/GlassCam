package defpackage;

import android.app.Application;
import android.os.Bundle;
import androidx.activity.ComponentActivity;

/* JADX INFO: loaded from: classes.dex */
public final class tz0 {
    public final tb0 a;
    public final rz0 b;

    public tz0(Application application, sz0 sz0Var, Bundle bundle) {
        g60.v(sz0Var, "owner");
        ComponentActivity componentActivity = (ComponentActivity) sz0Var;
        this.b = (rz0) componentActivity.g.c;
        this.a = componentActivity.d;
        if (application == null) {
            new ig1(null);
            return;
        }
        if (ig1.a == null) {
            ig1.a = new ig1(application);
        }
        g60.s(ig1.a);
    }
}
