package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class sm {
    public static final ln a;

    static {
        String property;
        ln lnVar;
        int i = m91.a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            fn fnVar = mo.a;
            jl jlVar = ui0.a;
            r30 r30Var = ((r30) jlVar).i;
            lnVar = !(jlVar instanceof ln) ? rm.m : (ln) jlVar;
        } else {
            lnVar = rm.m;
        }
        a = lnVar;
    }
}
