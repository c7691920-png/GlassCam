package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class fz0 {
    public final Object a;
    public boolean b = true;
    public final jz0 c;

    public fz0(hz0 hz0Var, Object obj) {
        this.a = obj;
        Map map = (Map) hz0Var.a.get(obj);
        h2 h2Var = new h2(23, hz0Var);
        d81 d81Var = kz0.a;
        this.c = new jz0(map, h2Var);
    }
}
