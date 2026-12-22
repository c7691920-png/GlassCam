package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class sl0 extends vi0 {
    public final es0 f;
    public Object g;

    public sl0(es0 es0Var, Object obj, Object obj2) {
        super(obj, obj2);
        this.f = es0Var;
        this.g = obj2;
    }

    @Override // defpackage.vi0, java.util.Map.Entry
    public final Object getValue() {
        return this.g;
    }

    @Override // defpackage.vi0, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.g;
        this.g = obj;
        cs0 cs0Var = this.f.d;
        xr0 xr0Var = cs0Var.g;
        Object obj3 = this.d;
        if (xr0Var.containsKey(obj3)) {
            boolean z = cs0Var.f;
            if (!z) {
                xr0Var.put(obj3, obj);
            } else {
                if (!z) {
                    throw new NoSuchElementException();
                }
                kd1 kd1Var = cs0Var.d[cs0Var.e];
                Object obj4 = kd1Var.d[kd1Var.f];
                xr0Var.put(obj3, obj);
                cs0Var.c(obj4 != null ? obj4.hashCode() : 0, xr0Var.e, obj4, 0);
            }
            cs0Var.j = xr0Var.g;
        }
        return obj2;
    }
}
