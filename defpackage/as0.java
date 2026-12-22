package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class as0 extends w {
    public static final as0 f = new as0(jd1.e, 0);
    public final jd1 d;
    public final int e;

    public as0(jd1 jd1Var, int i) {
        this.d = jd1Var;
        this.e = i;
    }

    public final as0 a(Object obj, fc0 fc0Var) {
        xw xwVarU = this.d.u(obj, obj != null ? obj.hashCode() : 0, fc0Var, 0);
        return xwVarU == null ? this : new as0((jd1) xwVarU.b, this.e + xwVarU.a);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.d.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.d.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }
}
