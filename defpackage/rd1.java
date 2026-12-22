package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class rd1 extends en0 {
    public final Class a;
    public final Constructor b;
    public final Method c;
    public final Method d;
    public final Method e;
    public final Method f;
    public final Method g;

    public rd1() throws NoSuchMethodException {
        Method methodH;
        Constructor<?> constructor;
        Method methodG;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodG = G(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodH = H(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e.getClass().getName()), e);
            methodH = null;
            constructor = null;
            methodG = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.a = cls;
        this.b = constructor;
        this.c = methodG;
        this.d = method;
        this.e = method2;
        this.f = method3;
        this.g = methodH;
    }

    public static Method G(Class cls) {
        Class cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public final void E(Object obj) {
        try {
            this.f.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public Typeface F(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.a, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.g.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method H(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // defpackage.en0
    public final Typeface g(Context context, yw[] ywVarArr) {
        Object objNewInstance;
        boolean zBooleanValue;
        Typeface typefaceF;
        boolean zBooleanValue2;
        if (ywVarArr.length < 1) {
            return null;
        }
        Method method = this.c;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            yw ywVarJ = j(ywVarArr);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(ywVarJ.a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(ywVarJ.c).setItalic(ywVarJ.d).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } catch (Throwable th) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException unused) {
                return null;
            }
        }
        HashMap map = new HashMap();
        for (yw ywVar : ywVarArr) {
            if (ywVar.e == 0) {
                Uri uri = ywVar.a;
                if (!map.containsKey(uri)) {
                    map.put(uri, vn0.s(context, uri));
                }
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        try {
            objNewInstance = this.b.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused2) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        int length = ywVarArr.length;
        int i = 0;
        boolean z = false;
        while (i < length) {
            yw ywVar2 = ywVarArr[i];
            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(ywVar2.a);
            if (byteBuffer != null) {
                try {
                    zBooleanValue2 = ((Boolean) this.d.invoke(objNewInstance, byteBuffer, Integer.valueOf(ywVar2.b), null, Integer.valueOf(ywVar2.c), Integer.valueOf(ywVar2.d ? 1 : 0))).booleanValue();
                } catch (IllegalAccessException | InvocationTargetException unused3) {
                    zBooleanValue2 = false;
                }
                if (!zBooleanValue2) {
                    E(objNewInstance);
                    return null;
                }
                z = true;
            }
            i++;
            z = z;
        }
        if (!z) {
            E(objNewInstance);
            return null;
        }
        try {
            zBooleanValue = ((Boolean) this.e.invoke(objNewInstance, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused4) {
            zBooleanValue = false;
        }
        if (zBooleanValue && (typefaceF = F(objNewInstance)) != null) {
            return Typeface.create(typefaceF, 0);
        }
        return null;
    }
}
