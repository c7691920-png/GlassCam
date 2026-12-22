package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class pp {
    public static final float a = ((float) 0.125d) / 18;

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.List] */
    public static final boolean a(jt0 jt0Var, long j) {
        Object obj;
        ?? r6 = jt0Var.a;
        int size = r6.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = r6.get(i);
            if (nt0.a(((ot0) obj).a, j)) {
                break;
            }
            i++;
        }
        ot0 ot0Var = (ot0) obj;
        if (ot0Var != null && ot0Var.d) {
            z = true;
        }
        return true ^ z;
    }
}
