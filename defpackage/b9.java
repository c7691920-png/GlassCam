package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public abstract class b9 implements hl, xl, Serializable {
    public final hl d;

    public b9(hl hlVar) {
        this.d = hlVar;
    }

    public hl h(hl hlVar, Object obj) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    @Override // defpackage.xl
    public xl i() {
        hl hlVar = this.d;
        if (hlVar instanceof xl) {
            return (xl) hlVar;
        }
        return null;
    }

    public StackTraceElement j() {
        int iIntValue;
        String strC;
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        gm gmVar = (gm) getClass().getAnnotation(gm.class);
        String str = null;
        if (gmVar == null) {
            return null;
        }
        int iV = gmVar.v();
        if (iV > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + iV + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i = iIntValue >= 0 ? gmVar.l()[iIntValue] : -1;
        p7 p7Var = od1.h;
        p7 p7Var2 = od1.g;
        if (p7Var == null) {
            try {
                p7 p7Var3 = new p7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                od1.h = p7Var3;
                p7Var = p7Var3;
            } catch (Exception unused2) {
                od1.h = p7Var2;
                p7Var = p7Var2;
            }
        }
        if (p7Var != p7Var2 && (method = (Method) p7Var.a) != null && (objInvoke = method.invoke(getClass(), null)) != null && (method2 = (Method) p7Var.b) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = (Method) p7Var.c;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                str = (String) objInvoke3;
            }
        }
        if (str == null) {
            strC = gmVar.c();
        } else {
            strC = str + '/' + gmVar.c();
        }
        return new StackTraceElement(strC, gmVar.m(), gmVar.f(), i);
    }

    public abstract Object k(Object obj);

    public void l() {
    }

    @Override // defpackage.hl
    public final void o(Object obj) {
        hl hlVar = this;
        while (true) {
            b9 b9Var = (b9) hlVar;
            hl hlVar2 = b9Var.d;
            g60.s(hlVar2);
            try {
                obj = b9Var.k(obj);
                if (obj == CoroutineSingletons.d) {
                    return;
                }
            } catch (Throwable th) {
                obj = k2.m(th);
            }
            b9Var.l();
            if (!(hlVar2 instanceof b9)) {
                hlVar2.o(obj);
                return;
            }
            hlVar = hlVar2;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object objJ = j();
        if (objJ == null) {
            objJ = getClass().getName();
        }
        sb.append(objJ);
        return sb.toString();
    }
}
