package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class gz0 implements ro {
    public final /* synthetic */ fz0 a;
    public final /* synthetic */ hz0 b;
    public final /* synthetic */ Object c;

    public gz0(fz0 fz0Var, hz0 hz0Var, Object obj) {
        this.a = fz0Var;
        this.b = hz0Var;
        this.c = obj;
    }

    @Override // defpackage.ro
    public final void a() {
        hz0 hz0Var = this.b;
        Map map = hz0Var.a;
        fz0 fz0Var = this.a;
        if (fz0Var.b) {
            Map mapB = fz0Var.c.b();
            boolean zIsEmpty = mapB.isEmpty();
            Object obj = fz0Var.a;
            if (zIsEmpty) {
                map.remove(obj);
            } else {
                map.put(obj, mapB);
            }
        }
        hz0Var.b.remove(this.c);
    }
}
