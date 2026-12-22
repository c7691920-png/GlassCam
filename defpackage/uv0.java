package defpackage;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle$Event;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class uv0 implements pb0 {
    public final /* synthetic */ int d;
    public final ComponentActivity e;

    public /* synthetic */ uv0(ComponentActivity componentActivity, int i) {
        this.d = i;
        this.e = componentActivity;
    }

    @Override // defpackage.pb0
    public final void a(rb0 rb0Var, Lifecycle$Event lifecycle$Event) {
        ComponentActivity componentActivity = this.e;
        switch (this.d) {
            case 0:
                if (lifecycle$Event != Lifecycle$Event.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                rb0Var.a().f(this);
                uv uvVar = componentActivity.g;
                Bundle bundleA = ((rz0) uvVar.c).a("androidx.savedstate.Restarter");
                if (bundleA == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleA.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                for (String str : stringArrayList) {
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(str, false, uv0.class.getClassLoader()).asSubclass(pz0.class);
                        g60.u(clsAsSubclass, "{\n                Class.…class.java)\n            }");
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object objNewInstance = declaredConstructor.newInstance(null);
                                g60.u(objNewInstance, "{\n                constr…wInstance()\n            }");
                                pg1 pg1VarC = componentActivity.c();
                                rz0 rz0Var = (rz0) uvVar.c;
                                LinkedHashMap linkedHashMap = (LinkedHashMap) pg1VarC.a;
                                for (String str2 : new HashSet(linkedHashMap.keySet())) {
                                    g60.v(str2, "key");
                                    oz0 oz0Var = (oz0) linkedHashMap.get(str2);
                                    g60.s(oz0Var);
                                    f60.i(oz0Var, rz0Var, componentActivity.d);
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    rz0Var.c();
                                }
                            } catch (Exception e) {
                                throw new RuntimeException("Failed to instantiate " + str, e);
                            }
                        } catch (NoSuchMethodException e2) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                        }
                    } catch (ClassNotFoundException e3) {
                        throw new RuntimeException("Class " + str + " wasn't found", e3);
                    }
                }
                return;
            default:
                int i = ComponentActivity.u;
                if (componentActivity.h == null) {
                    li liVar = (li) componentActivity.getLastNonConfigurationInstance();
                    if (liVar != null) {
                        componentActivity.h = liVar.a;
                    }
                    if (componentActivity.h == null) {
                        componentActivity.h = new pg1();
                    }
                }
                componentActivity.d.f(this);
                return;
        }
    }
}
