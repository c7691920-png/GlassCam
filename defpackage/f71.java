package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class f71 {
    public static final /* synthetic */ int a = 0;

    static {
        Object objM;
        Object objM2;
        Exception exc = new Exception();
        String simpleName = vi1.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            objM = b9.class.getCanonicalName();
        } catch (Throwable th) {
            objM = k2.m(th);
        }
        if (fx0.a(objM) != null) {
            objM = "b9";
        }
        try {
            objM2 = f71.class.getCanonicalName();
        } catch (Throwable th2) {
            objM2 = k2.m(th2);
        }
        if (fx0.a(objM2) != null) {
            objM2 = "f71";
        }
    }
}
