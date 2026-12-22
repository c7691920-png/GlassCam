package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class hs0 extends h0 {
    public final /* synthetic */ int d;
    public final as0 e;

    public /* synthetic */ hs0(as0 as0Var, int i) {
        this.d = i;
        this.e = as0Var;
    }

    @Override // defpackage.m
    public final int a() {
        switch (this.d) {
            case 0:
                as0 as0Var = this.e;
                as0Var.getClass();
                return as0Var.e;
            default:
                as0 as0Var2 = this.e;
                as0Var2.getClass();
                return as0Var2.e;
        }
    }

    @Override // defpackage.m, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        Map.Entry entry;
        switch (this.d) {
            case 0:
                if (!(obj instanceof Map.Entry) || (entry = (Map.Entry) obj) == null) {
                    return false;
                }
                Object key = entry.getKey();
                as0 as0Var = this.e;
                Object obj2 = as0Var.get(key);
                if (obj2 != null) {
                    return obj2.equals(entry.getValue());
                }
                return entry.getValue() == null && as0Var.containsKey(entry.getKey());
            default:
                return this.e.containsKey(obj);
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.d) {
            case 0:
                as0 as0Var = this.e;
                kd1[] kd1VarArr = new kd1[8];
                for (int i = 0; i < 8; i++) {
                    kd1VarArr[i] = new ld1(0);
                }
                return new is0(as0Var.d, kd1VarArr);
            default:
                as0 as0Var2 = this.e;
                kd1[] kd1VarArr2 = new kd1[8];
                for (int i2 = 0; i2 < 8; i2++) {
                    kd1VarArr2[i2] = new ld1(1);
                }
                return new is0(as0Var2.d, kd1VarArr2);
        }
    }
}
