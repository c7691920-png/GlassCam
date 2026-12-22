package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class pa0 {
    public final ma0 a;
    public final u90 b;
    public final long c;
    public final /* synthetic */ u90 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ h9 g;
    public final /* synthetic */ i9 h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;
    public final /* synthetic */ long l;
    public final /* synthetic */ za0 m;

    public pa0(long j, ma0 ma0Var, u90 u90Var, int i, int i2, h9 h9Var, i9 i9Var, boolean z, int i3, int i4, long j2, za0 za0Var) {
        this.d = u90Var;
        this.e = i;
        this.f = i2;
        this.g = h9Var;
        this.h = i9Var;
        this.i = z;
        this.j = i3;
        this.k = i4;
        this.l = j2;
        this.m = za0Var;
        this.a = ma0Var;
        this.b = u90Var;
        this.c = hm.b(rk.h(j), Integer.MAX_VALUE, 5);
    }

    public final ta0 a(long j, int i) {
        List list;
        ma0 ma0Var = this.a;
        Object objE = ma0Var.e(i);
        Object objA = ma0Var.b.a(i);
        u90 u90Var = this.b;
        HashMap map = u90Var.g;
        List list2 = (List) map.get(Integer.valueOf(i));
        if (list2 != null) {
            list = list2;
        } else {
            ma0 ma0Var2 = u90Var.f;
            Object objE2 = ma0Var2.e(i);
            List listA = u90Var.e.A(objE2, u90Var.d.a(i, objE2, ma0Var2.b(i)));
            int size = listA.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(((zi0) listA.get(i2)).b(j));
            }
            map.put(Integer.valueOf(i), arrayList);
            list = arrayList;
        }
        int i3 = i == this.e + (-1) ? 0 : this.f;
        return new ta0(i, list, this.g, this.h, this.d.e.getLayoutDirection(), this.i, this.j, this.k, i3, this.l, objE, objA, this.m.m, j);
    }
}
