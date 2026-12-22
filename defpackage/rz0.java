package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class rz0 {
    public boolean b;
    public Bundle c;
    public boolean d;
    public tv0 e;
    public final cz0 a = new cz0();
    public boolean f = true;

    public final Bundle a(String str) {
        g60.v(str, "key");
        if (!this.d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = this.c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.c;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.c = null;
        }
        return bundle2;
    }

    public final void b(String str, qz0 qz0Var) {
        Object obj;
        g60.v(qz0Var, "provider");
        cz0 cz0Var = this.a;
        zy0 zy0VarA = cz0Var.a(str);
        if (zy0VarA != null) {
            obj = zy0VarA.e;
        } else {
            zy0 zy0Var = new zy0(str, qz0Var);
            cz0Var.g++;
            zy0 zy0Var2 = cz0Var.e;
            if (zy0Var2 == null) {
                cz0Var.d = zy0Var;
                cz0Var.e = zy0Var;
            } else {
                zy0Var2.f = zy0Var;
                zy0Var.g = zy0Var2;
                cz0Var.e = zy0Var;
            }
            obj = null;
        }
        if (((qz0) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public final void c() {
        if (!this.f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        tv0 tv0Var = this.e;
        if (tv0Var == null) {
            tv0Var = new tv0(this);
        }
        this.e = tv0Var;
        try {
            ib0.class.getDeclaredConstructor(null);
            tv0 tv0Var2 = this.e;
            if (tv0Var2 != null) {
                tv0Var2.a.add(ib0.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + ib0.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }
}
