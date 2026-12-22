package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class ac1 {
    public static final ThreadLocal a = new ThreadLocal();

    public static js a() {
        ThreadLocal threadLocal = a;
        js jsVar = (js) threadLocal.get();
        if (jsVar != null) {
            return jsVar;
        }
        o9 o9Var = new o9(Thread.currentThread());
        threadLocal.set(o9Var);
        return o9Var;
    }
}
