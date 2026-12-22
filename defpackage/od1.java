package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Gainmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextPaint;
import android.util.Base64;
import android.util.Log;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.c;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.viewinterop.a;
import com.ellioxf.smoothcam.camera.CameraUiStateHolder$CameraMode;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: classes.dex */
public abstract class od1 {
    public static final p7 g;
    public static p7 h;
    public static final jr a = new jr("RESUME_TOKEN", 1);
    public static final int[] b = new int[0];
    public static final long[] c = new long[0];
    public static final Object[] d = new Object[0];
    public static final jr e = new jr("REMOVED_TASK", 1);
    public static final jr f = new jr("CLOSED_EMPTY", 1);
    public static final nx0 i = new nx0(0.16f, 0.1f, 0.08f, 0.1f);
    public static final jr j = new jr("NONE", 1);
    public static final jr k = new jr("PENDING", 1);

    static {
        Object obj = null;
        g = new p7(obj, obj, obj);
    }

    public static Handler A(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return p30.a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException e2) {
            e = e2;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InstantiationException e3) {
            e = e3;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (NoSuchMethodException e4) {
            e = e4;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InvocationTargetException e5) {
            Throwable cause = e5.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object B(zj zjVar, bv0 bv0Var) {
        if (!((ok0) zjVar).d.p) {
            g60.Z("Cannot read CompositionLocal because the Modifier node is not currently attached.");
            throw null;
        }
        yr0 yr0Var = (yr0) g60.U(zjVar).x;
        yr0Var.getClass();
        return wi0.S(yr0Var, bv0Var);
    }

    public static final boolean C(int i2, int i3) {
        return i2 == i3;
    }

    public static final boolean D(int i2, int i3) {
        return i2 == i3;
    }

    public static final boolean E(int i2, int i3) {
        return i2 == i3;
    }

    public static jk0 F(jk0 jk0Var, LayoutDirection layoutDirection, vb1 vb1Var, rn rnVar, fw fwVar) {
        if (jk0Var != null && layoutDirection == jk0Var.a && g60.p(vb1Var, jk0Var.b) && rnVar.getDensity() == jk0Var.c.d && fwVar == jk0Var.d) {
            return jk0Var;
        }
        jk0 jk0Var2 = jk0.h;
        if (jk0Var2 != null && layoutDirection == jk0Var2.a && g60.p(vb1Var, jk0Var2.b) && rnVar.getDensity() == jk0Var2.c.d && fwVar == jk0Var2.d) {
            return jk0Var2;
        }
        jk0 jk0Var3 = new jk0(layoutDirection, k2.x(vb1Var, layoutDirection), new sn(rnVar.getDensity(), rnVar.p()), fwVar);
        jk0.h = jk0Var3;
        return jk0Var3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final FocusStateImpl G(fv fvVar) {
        ok0 ok0Var = (ok0) fvVar;
        ok0 ok0VarN = ok0Var.d;
        lm0 lm0Var = null;
        while (true) {
            int i2 = 0;
            if (ok0VarN == null) {
                ok0 ok0Var2 = ok0Var.d;
                if (!ok0Var2.p) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                lm0 lm0Var2 = new lm0(new ok0[16]);
                ok0 ok0Var3 = ok0Var2.i;
                if (ok0Var3 == null) {
                    g60.i(lm0Var2, ok0Var2);
                } else {
                    lm0Var2.b(ok0Var3);
                }
                while (lm0Var2.l()) {
                    ok0 ok0VarN2 = (ok0) lm0Var2.n(lm0Var2.f - 1);
                    if ((ok0VarN2.g & 1024) == 0) {
                        g60.i(lm0Var2, ok0VarN2);
                    } else {
                        while (ok0VarN2 != null) {
                            if ((ok0VarN2.f & 1024) != 0) {
                                lm0 lm0Var3 = null;
                                while (ok0VarN2 != null) {
                                    if (ok0VarN2 instanceof sv) {
                                        FocusStateImpl focusStateImplZ0 = ((sv) ok0VarN2).z0();
                                        int iOrdinal = focusStateImplZ0.ordinal();
                                        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                                            return focusStateImplZ0;
                                        }
                                    } else if ((ok0VarN2.f & 1024) != 0 && (ok0VarN2 instanceof nn)) {
                                        int i3 = 0;
                                        for (ok0 ok0Var4 = ((nn) ok0VarN2).r; ok0Var4 != null; ok0Var4 = ok0Var4.i) {
                                            if ((ok0Var4.f & 1024) != 0) {
                                                i3++;
                                                if (i3 == 1) {
                                                    ok0VarN2 = ok0Var4;
                                                } else {
                                                    if (lm0Var3 == null) {
                                                        lm0Var3 = new lm0(new ok0[16]);
                                                    }
                                                    if (ok0VarN2 != null) {
                                                        lm0Var3.b(ok0VarN2);
                                                        ok0VarN2 = null;
                                                    }
                                                    lm0Var3.b(ok0Var4);
                                                }
                                            }
                                        }
                                        if (i3 == 1) {
                                        }
                                    }
                                    ok0VarN2 = g60.n(lm0Var3);
                                }
                                break;
                            }
                            ok0VarN2 = ok0VarN2.i;
                        }
                    }
                }
                return FocusStateImpl.f;
            }
            if (ok0VarN instanceof sv) {
                FocusStateImpl focusStateImplZ1 = ((sv) ok0VarN).z0();
                int iOrdinal2 = focusStateImplZ1.ordinal();
                if (iOrdinal2 == 0 || iOrdinal2 == 1 || iOrdinal2 == 2) {
                    return focusStateImplZ1;
                }
            } else if ((ok0VarN.f & 1024) != 0 && (ok0VarN instanceof nn)) {
                for (ok0 ok0Var5 = ((nn) ok0VarN).r; ok0Var5 != null; ok0Var5 = ok0Var5.i) {
                    if ((ok0Var5.f & 1024) != 0) {
                        i2++;
                        if (i2 == 1) {
                            ok0VarN = ok0Var5;
                        } else {
                            if (lm0Var == null) {
                                lm0Var = new lm0(new ok0[16]);
                            }
                            if (ok0VarN != null) {
                                lm0Var.b(ok0VarN);
                                ok0VarN = null;
                            }
                            lm0Var.b(ok0Var5);
                        }
                    }
                }
                if (i2 == 1) {
                }
            }
            ok0VarN = g60.n(lm0Var);
        }
    }

    public static final je0 H(je0 je0Var) {
        l80 l80Var = je0Var.o.o;
        while (true) {
            l80 l80VarS = l80Var.s();
            l80 l80Var2 = null;
            if ((l80VarS != null ? l80VarS.f : null) == null) {
                je0 je0VarZ0 = ((un0) l80Var.B.d).z0();
                g60.s(je0VarZ0);
                return je0VarZ0;
            }
            l80 l80VarS2 = l80Var.s();
            if (l80VarS2 != null) {
                l80Var2 = l80VarS2.f;
            }
            g60.s(l80Var2);
            l80 l80VarS3 = l80Var.s();
            g60.s(l80VarS3);
            l80Var = l80VarS3.f;
            g60.s(l80Var);
        }
    }

    public static final void I(pl plVar, Throwable th) {
        Throwable runtimeException;
        Iterator it = sl.a.iterator();
        while (it.hasNext()) {
            try {
                ((CoroutineExceptionHandler) it.next()).e(plVar, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    hm.m(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            hm.m(th, new fo(plVar));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static final boolean J(int i2) {
        return i2 == 1 || i2 == 2;
    }

    public static boolean K(int i2, Object obj) {
        int iC;
        if (!(obj instanceof kx)) {
            return false;
        }
        if (obj instanceof lx) {
            iC = ((lx) obj).c();
        } else if (obj instanceof cx) {
            iC = 0;
        } else if (obj instanceof ex) {
            iC = 1;
        } else if (obj instanceof gx) {
            iC = 2;
        } else if (obj instanceof hx) {
            iC = 3;
        } else if (obj instanceof ix) {
            iC = 4;
        } else if (obj instanceof jx) {
            iC = 5;
        } else {
            boolean z = obj instanceof ri;
            if (z) {
                iC = 6;
            } else if (z) {
                iC = 7;
            } else if (z) {
                iC = 8;
            } else if (z) {
                iC = 9;
            } else if (z) {
                iC = 10;
            } else if (z) {
                iC = 11;
            } else if (z) {
                iC = 13;
            } else if (z) {
                iC = 14;
            } else if (z) {
                iC = 15;
            } else if (z) {
                iC = 16;
            } else if (z) {
                iC = 17;
            } else if (z) {
                iC = 18;
            } else if (z) {
                iC = 19;
            } else if (z) {
                iC = 20;
            } else {
                iC = z ? 21 : -1;
            }
        }
        return iC == i2;
    }

    public static List L(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        g60.u(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static List Q(Resources resources, int i2) {
        if (i2 == 0) {
            return Collections.emptyList();
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i2);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (pw.a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i3 = 0; i3 < typedArrayObtainTypedArray.length(); i3++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i3, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i2);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [ok0] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [ok0] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [lm0] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [lm0] */
    /* JADX WARN: Type inference failed for: r5v5 */
    public static final void R(sv svVar) {
        xj xjVar;
        ok0 ok0Var = svVar.d;
        if (!ok0Var.p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        l80 l80VarU = g60.U(svVar);
        ok0 ok0Var2 = ok0Var;
        while (l80VarU != null) {
            if ((((ok0) l80VarU.B.f).g & 5120) != 0) {
                while (ok0Var2 != null) {
                    int i2 = ok0Var2.f;
                    if ((i2 & 5120) != 0) {
                        if (ok0Var2 != ok0Var && (i2 & 1024) != 0) {
                            return;
                        }
                        if ((i2 & 4096) != 0) {
                            ?? N = ok0Var2;
                            ?? lm0Var = 0;
                            while (N != 0) {
                                if (N instanceof fv) {
                                    fv fvVar = (fv) N;
                                    fvVar.N(G(fvVar));
                                } else if ((N.f & 4096) != 0 && (N instanceof nn)) {
                                    ok0 ok0Var3 = ((nn) N).r;
                                    int i3 = 0;
                                    N = N;
                                    lm0Var = lm0Var;
                                    while (ok0Var3 != null) {
                                        if ((ok0Var3.f & 4096) != 0) {
                                            i3++;
                                            lm0Var = lm0Var;
                                            if (i3 == 1) {
                                                N = ok0Var3;
                                            } else {
                                                if (lm0Var == 0) {
                                                    lm0Var = new lm0(new ok0[16]);
                                                }
                                                if (N != 0) {
                                                    lm0Var.b(N);
                                                    N = 0;
                                                }
                                                lm0Var.b(ok0Var3);
                                            }
                                        }
                                        ok0Var3 = ok0Var3.i;
                                        N = N;
                                        lm0Var = lm0Var;
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                N = g60.n(lm0Var);
                            }
                        }
                    }
                    ok0Var2 = ok0Var2.h;
                }
            }
            l80VarU = l80VarU.s();
            ok0Var2 = (l80VarU == null || (xjVar = l80VarU.B) == null) ? null : (o91) xjVar.e;
        }
    }

    public static final void S(pd pdVar, hl hlVar, boolean z) {
        Object obj = pd.j.get(pdVar);
        Throwable thD = pdVar.d(obj);
        Object objM = thD != null ? k2.m(thD) : pdVar.e(obj);
        if (!z) {
            hlVar.o(objM);
            return;
        }
        g60.t(hlVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        io ioVar = (io) hlVar;
        il ilVar = ioVar.h;
        pl plVarM = ilVar.m();
        Object objU = f60.U(plVarM, ioVar.j);
        fe1 fe1VarG = objU != f60.t ? yi0.G(ilVar, plVarM, objU) : null;
        try {
            ilVar.o(objM);
        } finally {
            if (fe1VarG == null || fe1VarG.i0()) {
                f60.K(plVarM, objU);
            }
        }
    }

    public static final void T(TextPaint textPaint, float f2) {
        if (Float.isNaN(f2)) {
            return;
        }
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        textPaint.setAlpha(Math.round(f2 * 255));
    }

    public static final String U(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }

    public static void V(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
        g60.W(classCastException, od1.class.getName());
        throw classCastException;
    }

    public static void W(Bitmap bitmap, Bitmap bitmap2, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2) {
        Gainmap gainmap;
        Bitmap gainmapContents;
        Bitmap bitmapCreateBitmap;
        if (!bitmap.hasGainmap() || (gainmap = bitmap.getGainmap()) == null || (gainmapContents = gainmap.getGainmapContents()) == null || gainmapContents.isRecycled()) {
            return;
        }
        int iMax = Math.max(1, bitmap.getWidth());
        int iMax2 = Math.max(1, bitmap.getHeight());
        float width = gainmapContents.getWidth() / iMax;
        float height = gainmapContents.getHeight() / iMax2;
        float f2 = i4 * width;
        float f3 = i5 * height;
        float fMax = Math.max(1.0f, i2 * width);
        float fMax2 = Math.max(1.0f, i3 * height);
        Matrix matrix = new Matrix();
        matrix.setTranslate(-f2, -f3);
        if (!z && i6 != 0) {
            matrix.postRotate(i6);
        }
        if (z2) {
            if (!z || i6 % 180 == 0) {
                matrix.postScale(-1.0f, 1.0f);
            } else {
                matrix.postScale(1.0f, -1.0f);
            }
        }
        RectF rectF = new RectF(f2, f3, fMax + f2, fMax2 + f3);
        matrix.mapRect(rectF);
        int iMax3 = Math.max(1, Math.round(rectF.width()));
        int iMax4 = Math.max(1, Math.round(rectF.height()));
        matrix.postTranslate(-rectF.left, -rectF.top);
        if (gainmapContents.getConfig() == Bitmap.Config.ALPHA_8) {
            int width2 = gainmapContents.getWidth();
            int height2 = gainmapContents.getHeight();
            int i7 = width2 * height2;
            byte[] bArr = new byte[i7];
            gainmapContents.copyPixelsToBuffer(ByteBuffer.wrap(bArr));
            int[] iArr = new int[i7];
            for (int i8 = 0; i8 < i7; i8++) {
                int i9 = bArr[i8] & 255;
                iArr[i8] = i9 | (i9 << 16) | (-16777216) | (i9 << 8);
            }
            bitmapCreateBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.setPixels(iArr, 0, width2, 0, 0, width2, height2);
        } else {
            bitmapCreateBitmap = gainmapContents;
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iMax3, iMax4, Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap2).drawBitmap(bitmapCreateBitmap, matrix, new Paint(2));
        if (bitmapCreateBitmap != gainmapContents) {
            bitmapCreateBitmap.recycle();
        }
        Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(iMax3, iMax4, Bitmap.Config.ALPHA_8);
        int i10 = iMax3 * iMax4;
        int[] iArr2 = new int[i10];
        bitmapCreateBitmap2.getPixels(iArr2, 0, iMax3, 0, 0, iMax3, iMax4);
        bitmapCreateBitmap2.recycle();
        byte[] bArr2 = new byte[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            bArr2[i11] = (byte) ((iArr2[i11] >> 16) & 255);
        }
        bitmapCreateBitmap3.copyPixelsFromBuffer(ByteBuffer.wrap(bArr2));
        Gainmap gainmapC = wh.c(bitmapCreateBitmap3);
        float[] ratioMin = gainmap.getRatioMin();
        float[] ratioMax = gainmap.getRatioMax();
        float[] gamma = gainmap.getGamma();
        float[] epsilonSdr = gainmap.getEpsilonSdr();
        float[] epsilonHdr = gainmap.getEpsilonHdr();
        gainmapC.setRatioMin(ratioMin[0], ratioMin[1], ratioMin[2]);
        gainmapC.setRatioMax(ratioMax[0], ratioMax[1], ratioMax[2]);
        gainmapC.setGamma(gamma[0], gamma[1], gamma[2]);
        gainmapC.setEpsilonSdr(epsilonSdr[0], epsilonSdr[1], epsilonSdr[2]);
        gainmapC.setEpsilonHdr(epsilonHdr[0], epsilonHdr[1], epsilonHdr[2]);
        gainmapC.setMinDisplayRatioForHdrTransition(gainmap.getMinDisplayRatioForHdrTransition());
        gainmapC.setDisplayRatioForFullHdr(gainmap.getDisplayRatioForFullHdr());
        bitmap2.setGainmap(gainmapC);
    }

    public static final Object X(pl plVar, Object obj, Object obj2, gx gxVar, hl hlVar) {
        Object objF;
        Object objU = f60.U(plVar, obj2);
        try {
            e71 e71Var = new e71(hlVar, plVar);
            if (gxVar instanceof b9) {
                u(2, gxVar);
                objF = gxVar.f(obj, e71Var);
            } else {
                objF = f60.V(gxVar, obj, e71Var);
            }
            f60.K(plVar, objU);
            if (objF == CoroutineSingletons.d) {
                g60.v(hlVar, "frame");
            }
            return objF;
        } catch (Throwable th) {
            f60.K(plVar, objU);
            throw th;
        }
    }

    public static final void i(pk0 pk0Var, boolean z, long j2, int i2, boolean z2, ex exVar, sj sjVar, int i3) {
        int i4;
        int i5;
        int i6;
        boolean z3;
        long j3;
        long j4;
        int i7;
        boolean z4;
        sjVar.V(640888974);
        if ((i3 & 6) == 0) {
            i4 = (sjVar.f(pk0Var) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= sjVar.g(z) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= 128;
        }
        int i8 = i4 | 27648;
        if ((196608 & i3) == 0) {
            i8 |= sjVar.h(exVar) ? 131072 : 65536;
        }
        if ((74899 & i8) == 74898 && sjVar.B()) {
            sjVar.P();
            j4 = j2;
            i7 = i2;
            z4 = z2;
        } else {
            sjVar.R();
            if ((i3 & 1) == 0 || sjVar.z()) {
                i5 = i8 & (-897);
                i6 = 0;
                z3 = false;
                j3 = 0;
            } else {
                sjVar.P();
                i6 = i2;
                z3 = z2;
                i5 = i8 & (-897);
                j3 = j2;
            }
            sjVar.q();
            Object objK = sjVar.K();
            w4 w4Var = nj.a;
            if (objK == w4Var) {
                fk fkVar = new fk(g60.B(sjVar));
                sjVar.d0(fkVar);
                objK = fkVar;
            }
            gl glVar = ((fk) objK).d;
            Object objK2 = sjVar.K();
            if (objK2 == w4Var) {
                objK2 = new q4(glVar);
                sjVar.d0(objK2);
            }
            q4 q4Var = (q4) objK2;
            boolean zH = ((458752 & i5) == 131072) | sjVar.h(q4Var);
            Object objK3 = sjVar.K();
            if (zH || objK3 == w4Var) {
                objK3 = new f4(2, exVar, q4Var);
                sjVar.d0(objK3);
            }
            ex exVar2 = (ex) objK3;
            i1 i1Var = i1.k;
            boolean zE = ((i5 & 112) == 32) | sjVar.e(j3) | ((i5 & 7168) == 2048) | ((57344 & i5) == 16384);
            Object objK4 = sjVar.K();
            if (zE || objK4 == w4Var) {
                objK4 = new r4(j3, z, i6, z3);
                sjVar.d0(objK4);
            }
            a.a(exVar2, pk0Var, i1Var, null, (ex) objK4, sjVar, ((i5 << 3) & 112) | 384);
            j4 = j3;
            i7 = i6;
            z4 = z3;
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new s4(pk0Var, z, j4, i7, z4, exVar, i3);
        }
    }

    public static final void j(final bd bdVar, String str, String str2, boolean z, boolean z2, String str3, pc1 pc1Var, final nb nbVar, sj sjVar, final int i2) {
        int i3;
        pc1 pc1Var2;
        String str4;
        String str5;
        String str6;
        boolean z3;
        boolean z4;
        w4 w4Var;
        boolean z5;
        float f2;
        CameraUiStateHolder$CameraMode cameraUiStateHolder$CameraMode;
        i9 i9Var;
        mk0 mk0Var;
        androidx.compose.foundation.layout.a aVar;
        mk0 mk0Var2;
        i9 i9Var2;
        float f3;
        w4 w4Var2;
        final boolean z6;
        final pc1 pc1Var3;
        final String str7;
        final boolean z7;
        final String str8;
        final String str9;
        w4 w4Var3;
        g60.v(bdVar, "state");
        sjVar.V(-1330506736);
        int i4 = (i2 & 6) == 0 ? i2 | (sjVar.f(bdVar) ? 4 : 2) : i2;
        int i5 = 224688 | i4;
        if ((i2 & 1572864) == 0) {
            i5 = 748976 | i4;
        }
        if ((i2 & 12582912) == 0) {
            i5 |= sjVar.f(nbVar) ? 8388608 : 4194304;
        }
        if ((4793491 & i5) == 4793490 && sjVar.B()) {
            sjVar.P();
            str8 = str;
            str9 = str2;
            z7 = z;
            z6 = z2;
            str7 = str3;
            pc1Var3 = pc1Var;
        } else {
            sjVar.R();
            if ((i2 & 1) == 0 || sjVar.z()) {
                i3 = i5 & (-3670017);
                pc1Var2 = new pc1();
                str4 = null;
                str5 = "4K";
                str6 = "30";
                z3 = false;
                z4 = false;
            } else {
                sjVar.P();
                str6 = str2;
                z3 = z;
                z4 = z2;
                str4 = str3;
                pc1Var2 = pc1Var;
                i3 = i5 & (-3670017);
                str5 = str;
            }
            sjVar.q();
            Context context = (Context) sjVar.k(i4.b);
            l51 l51Var = (l51) sjVar.k(p51.a);
            sjVar.U(1844092565);
            Object objK = sjVar.K();
            w4 w4Var4 = nj.a;
            d2 d2Var = d2.M;
            if (objK == w4Var4) {
                objK = wk0.E(Boolean.FALSE, d2Var);
                sjVar.d0(objK);
            }
            gm0 gm0Var = (gm0) objK;
            sjVar.p(false);
            sjVar.U(1844094389);
            Object objK2 = sjVar.K();
            if (objK2 == w4Var4) {
                objK2 = wk0.E(Boolean.FALSE, d2Var);
                sjVar.d0(objK2);
            }
            gm0 gm0Var2 = (gm0) objK2;
            sjVar.p(false);
            sjVar.U(1844096373);
            Object objK3 = sjVar.K();
            if (objK3 == w4Var4) {
                objK3 = wk0.E(Boolean.FALSE, d2Var);
                sjVar.d0(objK3);
            }
            gm0 gm0Var3 = (gm0) objK3;
            sjVar.p(false);
            CameraUiStateHolder$CameraMode cameraUiStateHolder$CameraMode2 = CameraUiStateHolder$CameraMode.g;
            CameraUiStateHolder$CameraMode cameraUiStateHolder$CameraMode3 = CameraUiStateHolder$CameraMode.e;
            CameraUiStateHolder$CameraMode cameraUiStateHolder$CameraMode4 = CameraUiStateHolder$CameraMode.f;
            CameraUiStateHolder$CameraMode cameraUiStateHolder$CameraMode5 = CameraUiStateHolder$CameraMode.d;
            CameraUiStateHolder$CameraMode cameraUiStateHolder$CameraMode6 = bdVar.a;
            boolean z8 = cameraUiStateHolder$CameraMode6 == cameraUiStateHolder$CameraMode2 || cameraUiStateHolder$CameraMode6 == cameraUiStateHolder$CameraMode4 || cameraUiStateHolder$CameraMode6 == cameraUiStateHolder$CameraMode3 || cameraUiStateHolder$CameraMode6 == cameraUiStateHolder$CameraMode5;
            CameraUiStateHolder$CameraMode cameraUiStateHolder$CameraMode7 = CameraUiStateHolder$CameraMode.i;
            boolean z9 = cameraUiStateHolder$CameraMode6 == cameraUiStateHolder$CameraMode4 || bdVar.b() == cameraUiStateHolder$CameraMode7;
            mk0 mk0Var3 = mk0.a;
            pk0 pk0VarB = androidx.compose.foundation.a.b(c.a(), m51.a(), yi0.f);
            j9 j9Var = d2.e;
            cj0 cj0VarE = aa.e(j9Var);
            int iJ = hm.J(sjVar);
            String str10 = str4;
            zr0 zr0VarX = sjVar.x();
            pk0 pk0VarZ = f60.z(sjVar, pk0VarB);
            lj.b.getClass();
            boolean z10 = z3;
            ck ckVarA = kj.a();
            sjVar.X();
            if (sjVar.A()) {
                sjVar.l(ckVarA);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, kj.c(), cj0VarE);
            wk0.H(sjVar, kj.e(), zr0VarX);
            u3 u3VarB = kj.b();
            if (sjVar.A() || !g60.p(sjVar.K(), Integer.valueOf(iJ))) {
                z1.s(iJ, sjVar, iJ, u3VarB);
            }
            wk0.H(sjVar, kj.d(), pk0VarZ);
            androidx.compose.foundation.layout.a aVar2 = androidx.compose.foundation.layout.a.a;
            pk0 pk0VarJ = hl0.j(hl0.l(c.a()));
            ih ihVarA = gh.a(z7.b, d2.p, sjVar, 0);
            int iJ2 = hm.J(sjVar);
            zr0 zr0VarX2 = sjVar.x();
            pk0 pk0VarZ2 = f60.z(sjVar, pk0VarJ);
            ck ckVarA2 = kj.a();
            sjVar.X();
            if (sjVar.A()) {
                sjVar.l(ckVarA2);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, kj.c(), ihVarA);
            wk0.H(sjVar, kj.e(), zr0VarX2);
            u3 u3VarB2 = kj.b();
            if (sjVar.A() || !g60.p(sjVar.K(), Integer.valueOf(iJ2))) {
                z1.s(iJ2, sjVar, iJ2, u3VarB2);
            }
            wk0.H(sjVar, kj.d(), pk0VarZ2);
            float f4 = 14;
            float f5 = 10;
            pk0 pk0VarB2 = b.b(c.b(mk0Var3), f4, f5);
            i9 i9Var3 = d2.o;
            t7 t7Var = z7.e;
            sy0 sy0VarA = ry0.a(t7Var, i9Var3, sjVar, 54);
            int iJ3 = hm.J(sjVar);
            zr0 zr0VarX3 = sjVar.x();
            pk0 pk0VarZ3 = f60.z(sjVar, pk0VarB2);
            ck ckVarA3 = kj.a();
            sjVar.X();
            if (sjVar.A()) {
                sjVar.l(ckVarA3);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, kj.c(), sy0VarA);
            wk0.H(sjVar, kj.e(), zr0VarX3);
            u3 u3VarB3 = kj.b();
            if (sjVar.A() || !g60.p(sjVar.K(), Integer.valueOf(iJ3))) {
                z1.s(iJ3, sjVar, iJ3, u3VarB3);
            }
            wk0.H(sjVar, kj.d(), pk0VarZ3);
            float f6 = 8;
            sy0 sy0VarA2 = ry0.a(z7.g(f6), i9Var3, sjVar, 54);
            int iJ4 = hm.J(sjVar);
            zr0 zr0VarX4 = sjVar.x();
            pk0 pk0VarZ4 = f60.z(sjVar, mk0Var3);
            ck ckVarA4 = kj.a();
            sjVar.X();
            if (sjVar.A()) {
                sjVar.l(ckVarA4);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, kj.c(), sy0VarA2);
            wk0.H(sjVar, kj.e(), zr0VarX4);
            u3 u3VarB4 = kj.b();
            if (sjVar.A() || !g60.p(sjVar.K(), Integer.valueOf(iJ4))) {
                z1.s(iJ4, sjVar, iJ4, u3VarB4);
            }
            wk0.H(sjVar, kj.d(), pk0VarZ4);
            float f7 = 20;
            sjVar.U(-991549963);
            Object objK4 = sjVar.K();
            if (objK4 == w4Var4) {
                objK4 = new qb(gm0Var3, 0);
                sjVar.d0(objK4);
            }
            sjVar.s();
            hm.e(f60.k(mk0Var3, false, (cx) objK4, 7), f7, null, false, wi0.W(-1540162519, new ub(0, str5, str6), sjVar), sjVar, 24624, 12);
            sjVar.U(-991514825);
            if (z9) {
                float f8 = 18;
                boolean zK = k(gm0Var2);
                pk0 pk0VarF = c.f(34);
                sjVar.U(-991506101);
                Object objK5 = sjVar.K();
                if (objK5 == w4Var4) {
                    objK5 = new qb(gm0Var2, 1);
                    sjVar.d0(objK5);
                }
                sjVar.s();
                w4Var = w4Var4;
                hm.e(f60.k(pk0VarF, false, (cx) objK5, 7), f8, null, zK, wi0.W(-2000831484, new vb(0, gm0Var2), sjVar), sjVar, 24624, 4);
            } else {
                w4Var = w4Var4;
            }
            sjVar.s();
            sjVar.r();
            hm.e(null, f7, null, false, wi0.W(-1471098235, new wb(bdVar, nbVar, context, z4, gm0Var3), sjVar), sjVar, 24624, 13);
            sjVar.r();
            androidx.compose.animation.a.c(k(gm0Var2) && z9, null, zr.a(), zr.b(), null, wi0.W(-44527388, new yb(z10, nbVar, bdVar, 1), sjVar), sjVar, 1600518);
            sjVar.U(471233361);
            j9 j9Var2 = d2.i;
            boolean z11 = bdVar.i;
            if (z11) {
                float f9 = 4;
                pk0 pk0VarC = b.c(c.b(mk0Var3), 0.0f, f9, 1);
                cj0 cj0VarE2 = aa.e(j9Var2);
                int iJ5 = hm.J(sjVar);
                zr0 zr0VarX5 = sjVar.x();
                pk0 pk0VarZ5 = f60.z(sjVar, pk0VarC);
                ck ckVarA5 = kj.a();
                sjVar.X();
                if (sjVar.A()) {
                    sjVar.l(ckVarA5);
                } else {
                    sjVar.g0();
                }
                wk0.H(sjVar, kj.c(), cj0VarE2);
                wk0.H(sjVar, kj.e(), zr0VarX5);
                u3 u3VarB5 = kj.b();
                if (sjVar.A() || !g60.p(sjVar.K(), Integer.valueOf(iJ5))) {
                    z1.s(iJ5, sjVar, iJ5, u3VarB5);
                }
                wk0.H(sjVar, kj.d(), pk0VarZ5);
                pk0 pk0VarB3 = b.b(androidx.compose.foundation.a.b(g60.z(mk0Var3, oy0.a(f4)), m51.f, yi0.f), 12, f9);
                sy0 sy0VarA3 = ry0.a(z7.g(6), i9Var3, sjVar, 54);
                int iJ6 = hm.J(sjVar);
                zr0 zr0VarX6 = sjVar.x();
                pk0 pk0VarZ6 = f60.z(sjVar, pk0VarB3);
                ck ckVarA6 = kj.a();
                sjVar.X();
                if (sjVar.A()) {
                    sjVar.l(ckVarA6);
                } else {
                    sjVar.g0();
                }
                wk0.H(sjVar, kj.c(), sy0VarA3);
                wk0.H(sjVar, kj.e(), zr0VarX6);
                u3 u3VarB6 = kj.b();
                if (sjVar.A() || !g60.p(sjVar.K(), Integer.valueOf(iJ6))) {
                    z1.s(iJ6, sjVar, iJ6, u3VarB6);
                }
                wk0.H(sjVar, kj.d(), pk0VarZ6);
                pk0 pk0VarZ7 = g60.z(c.f(7), oy0.a);
                long j2 = sg.c;
                aa.a(androidx.compose.foundation.a.b(pk0VarZ7, j2, yi0.f), sjVar, 0);
                cameraUiStateHolder$CameraMode = cameraUiStateHolder$CameraMode5;
                z5 = z11;
                mk0Var = mk0Var3;
                i9Var = i9Var3;
                f2 = 0.0f;
                hb1.b(vi1.r(bdVar.k, bdVar.j, bdVar.b() == cameraUiStateHolder$CameraMode5), null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar.k(ae1.a)).m, sjVar, 384, 0, 65530);
                sjVar.r();
                sjVar.r();
            } else {
                z5 = z11;
                f2 = 0.0f;
                cameraUiStateHolder$CameraMode = cameraUiStateHolder$CameraMode5;
                i9Var = i9Var3;
                mk0Var = mk0Var3;
            }
            sjVar.s();
            float f10 = 4;
            pk0 pk0VarZ8 = g60.z(b.c(c.b(jh.a()), f10, f2, 2), oy0.a(18));
            cj0 cj0VarE3 = aa.e(j9Var);
            int iJ7 = hm.J(sjVar);
            zr0 zr0VarX7 = sjVar.x();
            pk0 pk0VarZ9 = f60.z(sjVar, pk0VarZ8);
            ck ckVarA7 = kj.a();
            sjVar.X();
            if (sjVar.A()) {
                sjVar.l(ckVarA7);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, kj.c(), cj0VarE3);
            wk0.H(sjVar, kj.e(), zr0VarX7);
            u3 u3VarB7 = kj.b();
            if (sjVar.A() || !g60.p(sjVar.K(), Integer.valueOf(iJ7))) {
                z1.s(iJ7, sjVar, iJ7, u3VarB7);
            }
            wk0.H(sjVar, kj.d(), pk0VarZ9);
            pk0 pk0VarA = c.a();
            CameraUiStateHolder$CameraMode cameraUiStateHolder$CameraModeB = bdVar.b();
            CameraUiStateHolder$CameraMode cameraUiStateHolder$CameraMode8 = CameraUiStateHolder$CameraMode.l;
            wi0.b(pk0VarA, true, cameraUiStateHolder$CameraModeB == cameraUiStateHolder$CameraMode8, 0.0f, false, pc1Var2, null, nbVar.o, nbVar.p, null, null, sjVar, 54, 0);
            sjVar.U(848075528);
            j9 j9Var3 = d2.l;
            if (str10 == null || k81.t(str10)) {
                aVar = aVar2;
            } else {
                aVar = aVar2;
                hm.e(b.d(aVar2.a(j9Var3), f2, 12, 7), 16, null, true, wi0.W(100733122, new vb(1, str10), sjVar), sjVar, 27696, 4);
            }
            sjVar.s();
            sjVar.r();
            mk0 mk0Var4 = mk0Var;
            en0.b(sjVar, c.c(mk0Var4, f6));
            if (((Boolean) gm0Var.getValue()).booleanValue() && z9) {
                sjVar.U(1726542634);
                f3 = f10;
                mk0Var2 = mk0Var4;
                hm.e(b.b(c.b(mk0Var4), f4, f10), 24, null, false, wi0.W(1111379379, new bc(bdVar, nbVar, gm0Var, gm0Var2), sjVar), sjVar, 24630, 12);
                sjVar.s();
                i9Var2 = i9Var;
            } else {
                mk0Var2 = mk0Var4;
                sjVar.U(1729138202);
                pk0 pk0VarC2 = b.c(c.b(mk0Var2), f2, f10, 1);
                i9 i9Var4 = i9Var;
                sy0 sy0VarA4 = ry0.a(z7.c, i9Var4, sjVar, 54);
                int iJ8 = hm.J(sjVar);
                zr0 zr0VarX8 = sjVar.x();
                pk0 pk0VarZ10 = f60.z(sjVar, pk0VarC2);
                ck ckVarA8 = kj.a();
                sjVar.X();
                if (sjVar.A()) {
                    sjVar.l(ckVarA8);
                } else {
                    sjVar.g0();
                }
                wk0.H(sjVar, kj.c(), sy0VarA4);
                wk0.H(sjVar, kj.e(), zr0VarX8);
                u3 u3VarB8 = kj.b();
                if (sjVar.A() || !g60.p(sjVar.K(), Integer.valueOf(iJ8))) {
                    z1.s(iJ8, sjVar, iJ8, u3VarB8);
                }
                wk0.H(sjVar, kj.d(), pk0VarZ10);
                i9Var2 = i9Var4;
                f3 = f10;
                hm.e(null, f7, null, false, wi0.W(425949024, new ub(1, bdVar, nbVar), sjVar), sjVar, 24624, 13);
                sjVar.r();
                sjVar.s();
            }
            float f11 = (float) 24;
            pk0 pk0VarB4 = b.b(c.b(mk0Var2), f11, f5);
            i9 i9Var5 = i9Var2;
            sy0 sy0VarA5 = ry0.a(t7Var, i9Var5, sjVar, 54);
            int iJ9 = hm.J(sjVar);
            zr0 zr0VarX9 = sjVar.x();
            pk0 pk0VarZ11 = f60.z(sjVar, pk0VarB4);
            ck ckVarA9 = kj.a();
            sjVar.X();
            if (sjVar.A()) {
                sjVar.l(ckVarA9);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, kj.c(), sy0VarA5);
            wk0.H(sjVar, kj.e(), zr0VarX9);
            u3 u3VarB9 = kj.b();
            if (sjVar.A() || !g60.p(sjVar.K(), Integer.valueOf(iJ9))) {
                z1.s(iJ9, sjVar, iJ9, u3VarB9);
            }
            wk0.H(sjVar, kj.d(), pk0VarZ11);
            sy0 sy0VarA6 = ry0.a(z7.g(f5), i9Var5, sjVar, 54);
            int iJ10 = hm.J(sjVar);
            zr0 zr0VarX10 = sjVar.x();
            mk0 mk0Var5 = mk0Var2;
            pk0 pk0VarZ12 = f60.z(sjVar, mk0Var5);
            ck ckVarA10 = kj.a();
            sjVar.X();
            if (sjVar.A()) {
                sjVar.l(ckVarA10);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, kj.c(), sy0VarA6);
            wk0.H(sjVar, kj.e(), zr0VarX10);
            u3 u3VarB10 = kj.b();
            if (sjVar.A() || !g60.p(sjVar.K(), Integer.valueOf(iJ10))) {
                z1.s(iJ10, sjVar, iJ10, u3VarB10);
            }
            wk0.H(sjVar, kj.d(), pk0VarZ12);
            float f12 = 48;
            mk0 mk0Var6 = mk0Var5;
            hm.e(f60.k(c.f(f12), false, nbVar.l, 7), f11, null, false, ti.a, sjVar, 24624, 12);
            sjVar.U(-991089266);
            if (z9) {
                boolean zBooleanValue = ((Boolean) gm0Var.getValue()).booleanValue();
                pk0 pk0VarF2 = c.f(40);
                sjVar.U(-991080263);
                Object objK6 = sjVar.K();
                w4 w4Var5 = w4Var;
                if (objK6 == w4Var5) {
                    objK6 = new qb(gm0Var, 2);
                    sjVar.d0(objK6);
                }
                sjVar.s();
                w4Var2 = w4Var5;
                hm.e(f60.k(pk0VarF2, false, (cx) objK6, 7), f7, null, zBooleanValue, ti.b, sjVar, 24624, 4);
            } else {
                w4Var2 = w4Var;
            }
            sjVar.s();
            sjVar.r();
            m71 m71VarA = m6.a(z5 ? 0.56f : 1.0f, l51Var.b, "shutterInner", sjVar);
            pk0 pk0VarF3 = c.f(78);
            ny0 ny0Var = oy0.a;
            pk0 pk0VarZ13 = g60.z(pk0VarF3, ny0Var);
            long j3 = sg.c;
            u9 u9Var = new u9((float) 3.5d, new v61(j3));
            float f13 = 6;
            pk0 pk0VarA2 = b.a(f60.k(pk0VarZ13.h(new BorderModifierNodeElement(u9Var.a, u9Var.b, ny0Var)), false, nbVar.j, 7), f13);
            cj0 cj0VarE4 = aa.e(j9Var2);
            int iJ11 = hm.J(sjVar);
            zr0 zr0VarX11 = sjVar.x();
            pk0 pk0VarZ14 = f60.z(sjVar, pk0VarA2);
            ck ckVarA11 = kj.a();
            sjVar.X();
            if (sjVar.A()) {
                sjVar.l(ckVarA11);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, kj.c(), cj0VarE4);
            wk0.H(sjVar, kj.e(), zr0VarX11);
            u3 u3VarB11 = kj.b();
            if (sjVar.A() || !g60.p(sjVar.K(), Integer.valueOf(iJ11))) {
                z1.s(iJ11, sjVar, iJ11, u3VarB11);
            }
            wk0.H(sjVar, kj.d(), pk0VarZ14);
            ny0 ny0VarA = z5 ? oy0.a(f5) : ny0Var;
            pk0 pk0VarA3 = c.a();
            float fFloatValue = ((Number) m71VarA.getValue()).floatValue();
            if (fFloatValue != 1.0f || fFloatValue != 1.0f) {
                pk0VarA3 = androidx.compose.ui.graphics.a.b(pk0VarA3, fFloatValue, fFloatValue, 0.0f, null, false, 131068);
            }
            pk0 pk0VarZ15 = g60.z(pk0VarA3, ny0VarA);
            if (z8) {
                j3 = m51.f;
            }
            aa.a(androidx.compose.foundation.a.b(pk0VarZ15, j3, yi0.f), sjVar, 0);
            sjVar.r();
            hm.e(f60.k(c.f(f12), false, nbVar.k, 7), f11, null, false, ti.c, sjVar, 24624, 12);
            sjVar.r();
            pk0 pk0VarB5 = b.b(en0.p(c.b(mk0Var6), en0.z(sjVar)), 16, f13);
            sy0 sy0VarA7 = ry0.a(z7.g(f4), i9Var5, sjVar, 54);
            int iJ12 = hm.J(sjVar);
            zr0 zr0VarX12 = sjVar.x();
            pk0 pk0VarZ16 = f60.z(sjVar, pk0VarB5);
            ck ckVarA12 = kj.a();
            sjVar.X();
            if (sjVar.A()) {
                sjVar.l(ckVarA12);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, kj.c(), sy0VarA7);
            wk0.H(sjVar, kj.e(), zr0VarX12);
            u3 u3VarB12 = kj.b();
            if (sjVar.A() || !g60.p(sjVar.K(), Integer.valueOf(iJ12))) {
                z1.s(iJ12, sjVar, iJ12, u3VarB12);
            }
            wk0.H(sjVar, kj.d(), pk0VarZ16);
            Context context2 = context;
            List<er0> listA0 = mg.a0(hl0.m(cameraUiStateHolder$CameraMode, o51.b(context2, "mode_timelapse", "TIME-LAPSE")), hl0.m(cameraUiStateHolder$CameraMode3, o51.b(context2, "mode_slomo", "SLO-MO")), hl0.m(cameraUiStateHolder$CameraMode4, o51.b(context2, "mode_cine", "CINEMATIC")), hl0.m(cameraUiStateHolder$CameraMode2, o51.b(context2, "mode_video", "VIDEO")), hl0.m(CameraUiStateHolder$CameraMode.h, o51.b(context2, "mode_photo", "PHOTO")), hl0.m(cameraUiStateHolder$CameraMode7, o51.b(context2, "mode_portrait", "PORTRAIT")), hl0.m(CameraUiStateHolder$CameraMode.j, o51.b(context2, "mode_night", "NIGHT")), hl0.m(CameraUiStateHolder$CameraMode.k, o51.b(context2, "mode_pro", "PRO")), hl0.m(cameraUiStateHolder$CameraMode8, "XPAN"));
            sjVar.U(848415788);
            for (er0 er0Var : listA0) {
                CameraUiStateHolder$CameraMode cameraUiStateHolder$CameraMode9 = (CameraUiStateHolder$CameraMode) er0Var.d;
                String str11 = (String) er0Var.e;
                boolean z12 = bdVar.b() == cameraUiStateHolder$CameraMode9;
                vb1 vb1Var = ((zd1) sjVar.k(ae1.a)).m;
                long jB = z12 ? m51.e : sg.b(0.68f, sg.c);
                mk0 mk0Var7 = mk0Var6;
                pk0 pk0VarZ17 = g60.z(mk0Var7, oy0.a(12));
                sjVar.U(-990950066);
                boolean zF = ((((i3 & 29360128) ^ 12582912) > 8388608 && sjVar.f(nbVar)) || (i3 & 12582912) == 8388608) | sjVar.f(cameraUiStateHolder$CameraMode9);
                Object objK7 = sjVar.K();
                if (zF) {
                    w4Var3 = w4Var2;
                } else {
                    w4Var3 = w4Var2;
                    if (objK7 == w4Var3) {
                    }
                    sjVar.s();
                    hb1.b(str11, b.b(f60.k(pk0VarZ17, false, (cx) objK7, 7), f6, f3), jB, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, vb1Var, sjVar, 0, 0, 65528);
                    w4Var2 = w4Var3;
                    mk0Var6 = mk0Var7;
                    context2 = context2;
                }
                objK7 = new rb(0, nbVar, cameraUiStateHolder$CameraMode9);
                sjVar.d0(objK7);
                sjVar.s();
                hb1.b(str11, b.b(f60.k(pk0VarZ17, false, (cx) objK7, 7), f6, f3), jB, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, vb1Var, sjVar, 0, 0, 65528);
                w4Var2 = w4Var3;
                mk0Var6 = mk0Var7;
                context2 = context2;
            }
            sjVar.s();
            sjVar.r();
            sjVar.r();
            androidx.compose.animation.a.b(((Boolean) gm0Var3.getValue()).booleanValue(), b.b(aVar.a(j9Var3), f4, 96), zr.a(), zr.b(), null, wi0.W(980297966, new bc(context2, bdVar, nbVar, gm0Var3, 1), sjVar), sjVar, 200064);
            sjVar.r();
            z6 = z4;
            pc1Var3 = pc1Var2;
            str7 = str10;
            z7 = z10;
            str8 = str5;
            str9 = str6;
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new gx() { // from class: sb
                @Override // defpackage.gx
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iO = eo0.o(i2 | 1);
                    pc1 pc1Var4 = pc1Var3;
                    nb nbVar2 = nbVar;
                    od1.j(bdVar, str8, str9, z7, z6, str7, pc1Var4, nbVar2, (sj) obj, iO);
                    return ie1.a;
                }
            };
        }
    }

    public static final boolean k(gm0 gm0Var) {
        return ((Boolean) gm0Var.getValue()).booleanValue();
    }

    public static final void l(pk0 pk0Var, za0 za0Var, ar0 ar0Var, boolean z, y7 y7Var, h9 h9Var, um umVar, boolean z2, ex exVar, sj sjVar, int i2) {
        int i3;
        um umVar2;
        boolean z3;
        int i4;
        boolean z4;
        za0 za0Var2;
        h9 h9Var2;
        ar0 ar0Var2;
        za0 za0Var3;
        ar0 ar0Var3;
        boolean z5;
        h9 h9Var3;
        um umVar3;
        boolean z6;
        Object obj = nj.a;
        sjVar.V(-740714857);
        if ((i2 & 6) == 0) {
            i3 = (sjVar.f(pk0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= 16;
        }
        int i5 = i3 | 3456;
        if ((i2 & 24576) == 0) {
            i5 |= sjVar.f(y7Var) ? 16384 : 8192;
        }
        int i6 = 196608 | i5;
        if ((1572864 & i2) == 0) {
            i6 = 720896 | i5;
        }
        int i7 = 12582912 | i6;
        if ((100663296 & i2) == 0) {
            i7 |= sjVar.h(exVar) ? 67108864 : 33554432;
        }
        if ((38347923 & i7) == 38347922 && sjVar.B()) {
            sjVar.P();
            za0Var3 = za0Var;
            ar0Var3 = ar0Var;
            z5 = z;
            h9Var3 = h9Var;
            umVar3 = umVar;
            z6 = z2;
        } else {
            sjVar.R();
            if ((i2 & 1) == 0 || sjVar.z()) {
                float f2 = cb0.a;
                Object[] objArr = new Object[0];
                q7 q7Var = za0.w;
                boolean zD = sjVar.d(0) | sjVar.d(0);
                Object objK = sjVar.K();
                if (zD || objK == obj) {
                    objK = new bb0(0, 0);
                    sjVar.d0(objK);
                }
                za0 za0Var4 = (za0) hl0.k(objArr, q7Var, (cx) objK, sjVar, 0);
                float f3 = 0;
                ar0 ar0Var4 = new ar0(f3, f3, f3, f3);
                h9 h9Var4 = d2.p;
                float f4 = a71.a;
                rn rnVar = (rn) sjVar.k(dk.f);
                boolean zC = sjVar.c(rnVar.getDensity());
                Object objK2 = sjVar.K();
                if (zC || objK2 == obj) {
                    objK2 = new jm(new d1(rnVar));
                    sjVar.d0(objK2);
                }
                jm jmVar = (jm) objK2;
                boolean zF = sjVar.f(jmVar);
                Object objK3 = sjVar.K();
                if (zF || objK3 == obj) {
                    objK3 = new um(jmVar);
                    sjVar.d0(objK3);
                }
                umVar2 = (um) objK3;
                z3 = true;
                i4 = i7 & (-3670129);
                z4 = false;
                za0Var2 = za0Var4;
                h9Var2 = h9Var4;
                ar0Var2 = ar0Var4;
            } else {
                sjVar.P();
                i4 = i7 & (-3670129);
                za0Var2 = za0Var;
                ar0Var2 = ar0Var;
                z4 = z;
                h9Var2 = h9Var;
                umVar2 = umVar;
                z3 = z2;
            }
            sjVar.q();
            wi0.m(pk0Var, za0Var2, ar0Var2, z4, umVar2, z3, 0, h9Var2, y7Var, null, null, exVar, sjVar, (i4 & 14) | 24576 | (i4 & 896) | (i4 & 7168) | ((i4 >> 3) & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & 896);
            za0Var3 = za0Var2;
            ar0Var3 = ar0Var2;
            z5 = z4;
            h9Var3 = h9Var2;
            umVar3 = umVar2;
            z6 = z3;
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new e90(pk0Var, za0Var3, ar0Var3, z5, y7Var, h9Var3, umVar3, z6, exVar, i2);
        }
    }

    public static final void m(j70 j70Var, pk0 pk0Var, aa0 aa0Var, gx gxVar, sj sjVar, int i2) {
        int i3;
        sjVar.V(2002163445);
        if ((i2 & 6) == 0) {
            i3 = (sjVar.h(j70Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= sjVar.f(pk0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= sjVar.f(aa0Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= sjVar.h(gxVar) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && sjVar.B()) {
            sjVar.P();
        } else {
            hm.d(wi0.W(-1488997347, new androidx.compose.foundation.lazy.layout.b(aa0Var, pk0Var, gxVar, wk0.F(j70Var, sjVar)), sjVar), sjVar, 6);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new t90(j70Var, pk0Var, aa0Var, gxVar, i2, 0);
        }
    }

    public static final p71 n(Object obj) {
        if (obj == null) {
            obj = wi0.f;
        }
        return new p71(obj);
    }

    public static final void o(String str, boolean z, cx cxVar, sj sjVar, int i2) {
        int i3;
        sjVar.V(661859166);
        if ((i2 & 6) == 0) {
            i3 = (sjVar.f(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= sjVar.g(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= sjVar.h(cxVar) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && sjVar.B()) {
            sjVar.P();
        } else {
            h9 h9Var = d2.q;
            mk0 mk0Var = mk0.a;
            pk0 pk0VarA = b.a(f60.k(g60.z(mk0Var, oy0.a(16)), false, cxVar, 7), 6);
            ih ihVarA = gh.a(z7.b, h9Var, sjVar, 48);
            int i4 = sjVar.P;
            zr0 zr0VarM = sjVar.m();
            pk0 pk0VarZ = f60.z(sjVar, pk0VarA);
            lj.b.getClass();
            ck ckVar = kj.b;
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(ckVar);
            } else {
                sjVar.g0();
            }
            u3 u3Var = kj.e;
            wk0.H(sjVar, u3Var, ihVarA);
            u3 u3Var2 = kj.d;
            wk0.H(sjVar, u3Var2, zr0VarM);
            u3 u3Var3 = kj.f;
            if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i4))) {
                z1.s(i4, sjVar, i4, u3Var3);
            }
            u3 u3Var4 = kj.c;
            wk0.H(sjVar, u3Var4, pk0VarZ);
            pk0 pk0VarF = c.f(46);
            ny0 ny0Var = oy0.a;
            pk0 pk0VarH = androidx.compose.foundation.a.b(g60.z(pk0VarF, ny0Var), z ? sg.b(0.25f, m51.e) : wi0.d(872415231), yi0.f).h(new BorderModifierNodeElement(1, new v61(z ? m51.e : wi0.d(872415231)), ny0Var));
            cj0 cj0VarE = aa.e(d2.i);
            int i5 = sjVar.P;
            zr0 zr0VarM2 = sjVar.m();
            pk0 pk0VarZ2 = f60.z(sjVar, pk0VarH);
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(ckVar);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, u3Var, cj0VarE);
            wk0.H(sjVar, u3Var2, zr0VarM2);
            if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i5))) {
                z1.s(i5, sjVar, i5, u3Var3);
            }
            wk0.H(sjVar, u3Var4, pk0VarZ2);
            g60.v(str, "<this>");
            int length = str.length();
            if (3 <= length) {
                length = 3;
            }
            String strSubstring = str.substring(0, length);
            g60.u(strSubstring, "substring(...)");
            d81 d81Var = ae1.a;
            int i6 = i3;
            hb1.b(strSubstring, null, z ? m51.e : sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar.k(d81Var)).o, sjVar, 0, 0, 65530);
            sjVar.p(true);
            en0.b(sjVar, c.c(mk0Var, 4));
            hb1.b(str, null, z ? m51.e : sg.b(0.85f, sg.c), 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((zd1) sjVar.k(d81Var)).o, sjVar, i6 & 14, 3072, 57338);
            sjVar.p(true);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new tb(str, z, cxVar, i2, 1);
        }
    }

    public static final void p(String str, boolean z, cx cxVar, sj sjVar, int i2) {
        int i3;
        sjVar.V(2040904511);
        if ((i2 & 6) == 0) {
            i3 = (sjVar.f(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= sjVar.g(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= sjVar.h(cxVar) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && sjVar.B()) {
            sjVar.P();
        } else {
            float f2 = 14;
            pk0 pk0VarB = b.b(f60.k(androidx.compose.foundation.a.b(g60.z(mk0.a, oy0.a(f2)), z ? sg.b(0.24f, m51.e) : wi0.d(1157627903), yi0.f).h(new BorderModifierNodeElement((float) 0.8d, new v61(z ? m51.e : wi0.d(872415231)), oy0.a(f2))), false, cxVar, 7), 10, 5);
            cj0 cj0VarE = aa.e(d2.e);
            int i4 = sjVar.P;
            zr0 zr0VarM = sjVar.m();
            pk0 pk0VarZ = f60.z(sjVar, pk0VarB);
            lj.b.getClass();
            ck ckVar = kj.b;
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(ckVar);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, kj.e, cj0VarE);
            wk0.H(sjVar, kj.d, zr0VarM);
            u3 u3Var = kj.f;
            if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i4))) {
                z1.s(i4, sjVar, i4, u3Var);
            }
            wk0.H(sjVar, kj.c, pk0VarZ);
            hb1.b(str, null, z ? m51.e : sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar.k(ae1.a)).n, sjVar, i3 & 14, 0, 65530);
            sjVar.p(true);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new tb(str, z, cxVar, i2, 2);
        }
    }

    public static final void q(String str, boolean z, cx cxVar, sj sjVar, int i2) {
        int i3;
        sjVar.V(-252762096);
        if ((i2 & 6) == 0) {
            i3 = (sjVar.f(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= sjVar.g(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= sjVar.h(cxVar) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && sjVar.B()) {
            sjVar.P();
        } else {
            hb1.b(str, b.b(f60.k(g60.z(mk0.a, oy0.a(8)), false, cxVar, 7), 4, 2), z ? m51.e : sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar.k(ae1.a)).n, sjVar, i3 & 14, 0, 65528);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new tb(str, z, cxVar, i2, 0);
        }
    }

    public static Collection r(LinkedHashSet linkedHashSet) {
        if (!(linkedHashSet instanceof e70) || (linkedHashSet instanceof f70)) {
            return linkedHashSet;
        }
        V(linkedHashSet, "kotlin.collections.MutableCollection");
        throw null;
    }

    public static List s(Object obj) {
        if ((obj instanceof e70) && !(obj instanceof g70)) {
            V(obj, "kotlin.collections.MutableList");
            throw null;
        }
        try {
            return (List) obj;
        } catch (ClassCastException e2) {
            g60.W(e2, od1.class.getName());
            throw e2;
        }
    }

    public static Map t(Object obj) {
        if ((obj instanceof e70) && !(obj instanceof h70)) {
            V(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e2) {
            g60.W(e2, od1.class.getName());
            throw e2;
        }
    }

    public static void u(int i2, Object obj) {
        if (obj == null || K(i2, obj)) {
            return;
        }
        V(obj, "kotlin.jvm.functions.Function" + i2);
        throw null;
    }

    public static final int v(int i2, int i3, int[] iArr) {
        g60.v(iArr, "array");
        int i4 = i2 - 1;
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = (i5 + i4) >>> 1;
            int i7 = iArr[i6];
            if (i7 < i3) {
                i5 = i6 + 1;
            } else {
                if (i7 <= i3) {
                    return i6;
                }
                i4 = i6 - 1;
            }
        }
        return ~i5;
    }

    public static final int w(long[] jArr, int i2, long j2) {
        g60.v(jArr, "array");
        int i3 = i2 - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            long j3 = jArr[i5];
            if (j3 < j2) {
                i4 = i5 + 1;
            } else {
                if (j3 <= j2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public abstract void M(Throwable th);

    public abstract void N(mw mwVar);

    public abstract void O(f0 f0Var, f0 f0Var2);

    public abstract void P(f0 f0Var, Thread thread);

    public abstract boolean x(g0 g0Var, c0 c0Var);

    public abstract boolean y(g0 g0Var, Object obj, Object obj2);

    public abstract boolean z(g0 g0Var, f0 f0Var, f0 f0Var2);
}
