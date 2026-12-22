package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d71 implements i7 {
    public final ArrayList d;

    public d71() {
        this.d = new ArrayList();
    }

    @Override // defpackage.i7
    public ou get(int i) {
        return (qu) this.d.get(i);
    }

    public d71(float f, float f2, h7 h7Var) {
        v50 v50VarX = vn0.x(0, h7Var.b());
        ArrayList arrayList = new ArrayList(ng.e0(v50VarX));
        Iterator it = v50VarX.iterator();
        while (((u50) it).f) {
            arrayList.add(new qu(f, f2, h7Var.a(((u50) it).a())));
        }
        this.d = arrayList;
    }
}
