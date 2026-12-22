package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class p90 {
    public final ez0 a;
    public final s90 b;
    public final LinkedHashMap c = new LinkedHashMap();

    public p90(ez0 ez0Var, s90 s90Var) {
        this.a = ez0Var;
        this.b = s90Var;
    }

    public final gx a(int i, Object obj, Object obj2) {
        ri riVar;
        LinkedHashMap linkedHashMap = this.c;
        o90 o90Var = (o90) linkedHashMap.get(obj);
        if (o90Var != null && o90Var.c == i && g60.p(o90Var.b, obj2)) {
            ri riVar2 = o90Var.d;
            if (riVar2 != null) {
                return riVar2;
            }
            riVar = new ri(1403994769, new rp(2, o90Var.e, o90Var), true);
            o90Var.d = riVar;
        } else {
            o90 o90Var2 = new o90(this, i, obj, obj2);
            linkedHashMap.put(obj, o90Var2);
            ri riVar3 = o90Var2.d;
            if (riVar3 != null) {
                return riVar3;
            }
            riVar = new ri(1403994769, new rp(2, this, o90Var2), true);
            o90Var2.d = riVar;
        }
        return riVar;
    }

    public final Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        o90 o90Var = (o90) this.c.get(obj);
        if (o90Var != null) {
            return o90Var.b;
        }
        ma0 ma0Var = (ma0) this.b.a();
        int iC = ma0Var.c(obj);
        if (iC != -1) {
            return ma0Var.b(iC);
        }
        return null;
    }
}
