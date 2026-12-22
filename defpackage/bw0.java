package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class bw0 {
    public static final cw0 a;

    static {
        cw0 cw0Var = null;
        try {
            cw0Var = (cw0) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (cw0Var == null) {
            cw0Var = new cw0();
        }
        a = cw0Var;
    }

    public static yf a(Class cls) {
        a.getClass();
        return new yf(cls);
    }
}
