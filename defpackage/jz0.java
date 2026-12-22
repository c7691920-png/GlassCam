package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class jz0 implements iz0 {
    public final s70 a;
    public final LinkedHashMap b;
    public final LinkedHashMap c;

    /* JADX WARN: Multi-variable type inference failed */
    public jz0(Map map, ex exVar) {
        this.a = (s70) exVar;
        this.b = map != null ? new LinkedHashMap(map) : new LinkedHashMap();
        this.c = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.iz0
    public final p7 a(String str, cx cxVar) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!wi0.N(str.charAt(i))) {
                LinkedHashMap linkedHashMap = this.c;
                Object arrayList = linkedHashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(str, arrayList);
                }
                ((List) arrayList).add(cxVar);
                p7 p7Var = new p7();
                p7Var.a = this;
                p7Var.b = str;
                p7Var.c = (s70) cxVar;
                return p7Var;
            }
        }
        throw new IllegalArgumentException("Registered key is empty or blank");
    }

    public final Map b() {
        LinkedHashMap linkedHashMap = this.b;
        g60.v(linkedHashMap, "<this>");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        for (Map.Entry entry : this.c.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() == 1) {
                Object objA = ((cx) list.get(0)).a();
                if (objA == null) {
                    continue;
                } else {
                    if (!d(objA)) {
                        throw new IllegalStateException(hl0.f(objA).toString());
                    }
                    linkedHashMap2.put(str, mg.Y(objA));
                }
            } else {
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    Object objA2 = ((cx) list.get(i)).a();
                    if (objA2 != null && !d(objA2)) {
                        throw new IllegalStateException(hl0.f(objA2).toString());
                    }
                    arrayList.add(objA2);
                }
                linkedHashMap2.put(str, arrayList);
            }
        }
        return linkedHashMap2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ex, s70] */
    @Override // defpackage.iz0
    public final boolean d(Object obj) {
        return ((Boolean) this.a.g(obj)).booleanValue();
    }

    @Override // defpackage.iz0
    public final Object e(String str) {
        LinkedHashMap linkedHashMap = this.b;
        List list = (List) linkedHashMap.remove(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1) {
            linkedHashMap.put(str, list.subList(1, list.size()));
        }
        return list.get(0);
    }
}
