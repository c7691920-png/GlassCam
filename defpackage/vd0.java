package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class vd0 {
    public static final bv0 a;

    static {
        Object objM;
        try {
            ClassLoader classLoader = rb0.class.getClassLoader();
            g60.s(classLoader);
            Method method = classLoader.loadClass("i4").getMethod("getLocalLifecycleOwner", null);
            Annotation[] annotations = method.getAnnotations();
            int length = annotations.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof bv0) {
                        objM = (bv0) objInvoke;
                        break;
                    }
                } else if (!(annotations[i] instanceof un)) {
                    i++;
                }
                objM = null;
                break;
            }
        } catch (Throwable th) {
            objM = k2.m(th);
        }
        bv0 d81Var = (bv0) (objM instanceof ex0 ? null : objM);
        if (d81Var == null) {
            d81Var = new d81(ck.x);
        }
        a = d81Var;
    }
}
