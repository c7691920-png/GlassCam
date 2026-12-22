package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class if1 {
    public final h8 a;
    public final h8 b;
    public final h8 c;

    public if1(h8 h8Var, h8 h8Var2, h8 h8Var3) {
        this.a = h8Var;
        this.b = h8Var2;
        this.c = h8Var3;
    }

    public abstract jf1 a();

    public final Class b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        h8 h8Var = this.c;
        Class cls2 = (Class) h8Var.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        h8Var.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) throws NoSuchMethodException {
        h8 h8Var = this.a;
        Method method = (Method) h8Var.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, if1.class.getClassLoader()).getDeclaredMethod("read", if1.class);
        h8Var.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        h8 h8Var = this.b;
        Method method = (Method) h8Var.get(name);
        if (method != null) {
            return method;
        }
        Class clsB = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, if1.class);
        h8Var.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final Parcelable f(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((jf1) this).e.readParcelable(jf1.class.getClassLoader());
    }

    public abstract void g(int i);

    public final void h(kf1 kf1Var) {
        if (kf1Var == null) {
            ((jf1) this).e.writeString(null);
            return;
        }
        try {
            ((jf1) this).e.writeString(b(kf1Var.getClass()).getName());
            jf1 jf1VarA = a();
            try {
                d(kf1Var.getClass()).invoke(null, kf1Var, jf1VarA);
                int i = jf1VarA.i;
                if (i >= 0) {
                    int i2 = jf1VarA.d.get(i);
                    Parcel parcel = jf1VarA.e;
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (!(e4.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
                }
                throw ((RuntimeException) e4.getCause());
            }
        } catch (ClassNotFoundException e5) {
            throw new RuntimeException(kf1Var.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
