package defpackage;

import androidx.lifecycle.Lifecycle$Event;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zf {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public zf(HashMap map) {
        this.b = map;
        for (Map.Entry entry : map.entrySet()) {
            Lifecycle$Event lifecycle$Event = (Lifecycle$Event) entry.getValue();
            List arrayList = (List) this.a.get(lifecycle$Event);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.a.put(lifecycle$Event, arrayList);
            }
            arrayList.add((ag) entry.getKey());
        }
    }

    public static void a(List list, rb0 rb0Var, Lifecycle$Event lifecycle$Event, qb0 qb0Var) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ag agVar = (ag) list.get(size);
                agVar.getClass();
                try {
                    int i = agVar.a;
                    Method method = agVar.b;
                    if (i == 0) {
                        method.invoke(qb0Var, null);
                    } else if (i == 1) {
                        method.invoke(qb0Var, rb0Var);
                    } else if (i == 2) {
                        method.invoke(qb0Var, rb0Var, lifecycle$Event);
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException("Failed to call observer method", e2.getCause());
                }
            }
        }
    }
}
