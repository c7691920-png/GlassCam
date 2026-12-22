package defpackage;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.database.Cursor;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Parcelable;
import android.os.Process;
import android.provider.MediaStore;
import android.text.Layout;
import android.util.Log;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.c;
import androidx.compose.ui.focus.a;
import androidx.compose.ui.viewinterop.ViewFactoryHolder;
import com.ellioxf.smoothcam.gallery.GalleryStateHolder$Filter;
import com.ellioxf.smoothcam.ui.glass.LiquidGlassThemeEngine$OpticalMode;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class hm {
    public static final fr A;
    public static final i3 g;
    public static HandlerThread p = null;
    public static Handler q = null;
    public static Context r = null;
    public static File s = null;
    public static BufferedWriter t = null;
    public static long u = 0;
    public static long v = 0;
    public static boolean w = false;
    public static boolean x = false;
    public static Thread.UncaughtExceptionHandler y = null;
    public static String z = "";
    public static final w4 a = new w4(2, false);
    public static final jp0 b = new jp0("provider");
    public static final jp0 c = new jp0("provider");
    public static final jp0 d = new jp0("compositionLocalMap");
    public static final jp0 e = new jp0("providers");
    public static final jp0 f = new jp0("reference");
    public static final Class[] h = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};
    public static final yg1 i = new yg1(0.31006f, 0.31616f);
    public static final yg1 j = new yg1(0.34567f, 0.3585f);
    public static final yg1 k = new yg1(0.32168f, 0.33767f);
    public static final yg1 l = new yg1(0.31271f, 0.32902f);
    public static final float[] m = {0.964212f, 1.0f, 0.825188f};
    public static final Object[] n = new Object[0];
    public static final Object o = new Object();
    public static final StackTraceElement[] B = new StackTraceElement[0];

    static {
        int i2 = 1;
        g = new i3(i2);
        A = new fr(i2);
    }

    public static ow A(Context context) {
        ProviderInfo providerInfo;
        mw mwVar;
        ApplicationInfo applicationInfo;
        w4 qmVar = Build.VERSION.SDK_INT >= 28 ? new qm(13, false) : new w4(13, false);
        PackageManager packageManager = context.getPackageManager();
        hl0.b(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            mwVar = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrK = qmVar.k(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrK) {
                    arrayList.add(signature.toByteArray());
                }
                mwVar = new mw(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e2) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e2);
                mwVar = null;
            }
        }
        if (mwVar == null) {
            return null;
        }
        return new ow(new nw(context, mwVar));
    }

    public static final ok B(yg ygVar, yg ygVar2, int i2) {
        if (ygVar == ygVar2) {
            return new mk(ygVar, ygVar, 1);
        }
        long j2 = vg.a;
        return (vg.a(ygVar.b, j2) && vg.a(ygVar2.b, j2)) ? new nk((lx0) ygVar, (lx0) ygVar2, i2) : new ok(ygVar, ygVar2, i2);
    }

    public static final long C(int i2, int i3, int i4, int i5) {
        int i6 = i5 == Integer.MAX_VALUE ? i4 : i5;
        int iP = p(i6);
        int i7 = i3 == Integer.MAX_VALUE ? i2 : i3;
        int iP2 = p(i7);
        if (iP + iP2 > 31) {
            throw new IllegalArgumentException("Can't represent a width of " + i7 + " and height of " + i6 + " in Constraints");
        }
        int i8 = i3 + 1;
        int i9 = i8 & (~(i8 >> 31));
        int i10 = i5 + 1;
        int i11 = i10 & (~(i10 >> 31));
        int i12 = 0;
        if (iP2 != 13) {
            if (iP2 == 18) {
                i12 = 3;
            } else if (iP2 == 15) {
                i12 = 1;
            } else if (iP2 == 16) {
                i12 = 2;
            }
        }
        int i13 = (((i12 & 2) >> 1) * 3) + ((i12 & 1) << 1);
        return (((long) i9) << 33) | ((long) i12) | (((long) i2) << 2) | (((long) i4) << (i13 + 15)) | (((long) i11) << (i13 + 46));
    }

    public static final void D(h51 h51Var, xj xjVar) {
        int i2;
        int iC;
        int iO;
        int i3 = h51Var.t;
        int i4 = h51Var.u;
        while (i3 < i4) {
            Object objW = h51Var.w(i3);
            if (objW instanceof cj) {
                cj cjVar = (cj) objW;
                xjVar.h(cjVar, h51Var.o() - h51Var.E(h51Var.p(i3), h51Var.b), -1, -1);
            }
            int iE = h51Var.E(h51Var.p(i3), h51Var.b);
            int i5 = i3 + 1;
            int iF = h51Var.f(h51Var.p(i5), h51Var.b);
            int i6 = iE;
            while (i6 < iF) {
                int i7 = i6 - iE;
                Object obj = h51Var.c[h51Var.g(i6)];
                boolean z2 = obj instanceof gw0;
                w4 w4Var = nj.a;
                if (z2) {
                    gw0 gw0Var = (gw0) obj;
                    fw0 fw0Var = gw0Var.a;
                    if (fw0Var instanceof pj) {
                        i2 = i4;
                    } else {
                        int iG = h51Var.g(h51Var.F(i3, i7));
                        Object[] objArr = h51Var.c;
                        i2 = i4;
                        Object obj2 = objArr[iG];
                        objArr[iG] = w4Var;
                        if (obj != obj2) {
                            v("Slot table is out of sync");
                            throw null;
                        }
                        int iO2 = h51Var.o() - i7;
                        j2 j2Var = gw0Var.b;
                        if (j2Var == null || !j2Var.a()) {
                            iC = -1;
                            iO = -1;
                        } else {
                            iC = h51Var.c(j2Var);
                            iO = h51Var.o() - h51Var.f(h51Var.p(h51Var.q(iC) + iC), h51Var.b);
                        }
                        xjVar.h(fw0Var, iO2, iC, iO);
                    }
                } else {
                    i2 = i4;
                    if (obj instanceof iv0) {
                        int iG2 = h51Var.g(h51Var.F(i3, i7));
                        Object[] objArr2 = h51Var.c;
                        Object obj3 = objArr2[iG2];
                        objArr2[iG2] = w4Var;
                        if (obj != obj3) {
                            v("Slot table is out of sync");
                            throw null;
                        }
                        ((iv0) obj).d();
                    } else {
                        continue;
                    }
                }
                i6++;
                i4 = i2;
            }
            i3 = i5;
        }
    }

    public static final boolean E(int i2, int i3) {
        return i2 == i3;
    }

    public static final boolean F(int i2, int i3) {
        return i2 == i3;
    }

    public static final float G(float f2) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((((long) Float.floatToRawIntBits(f2)) & 8589934591L) / ((long) 3))) + 709952852);
        float f3 = fIntBitsToFloat - ((fIntBitsToFloat - (f2 / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f3 - ((f3 - (f2 / (f3 * f3))) * 0.33333334f);
    }

    public static final int H(int i2, ArrayList arrayList) {
        int size = arrayList.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            int iA = g60.A(((n60) arrayList.get(i4)).b, i2);
            if (iA < 0) {
                i3 = i4 + 1;
            } else {
                if (iA <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static void I() {
        BufferedWriter bufferedWriter = t;
        if (bufferedWriter == null) {
            return;
        }
        try {
            bufferedWriter.flush();
        } catch (Throwable unused) {
        }
    }

    public static final int J(sj sjVar) {
        return sjVar.P;
    }

    public static final float K(Layout layout, int i2, Paint paint) {
        float fAbs;
        float width;
        float lineLeft = layout.getLineLeft(i2);
        ua1 ua1Var = lb1.a;
        if (layout.getEllipsisCount(i2) <= 0 || layout.getParagraphDirection(i2) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i2) + layout.getLineStart(i2)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i2);
        if ((paragraphAlignment == null ? -1 : v40.a[paragraphAlignment.ordinal()]) == 1) {
            fAbs = Math.abs(lineLeft);
            width = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            fAbs = Math.abs(lineLeft);
            width = layout.getWidth() - fMeasureText;
        }
        return width + fAbs;
    }

    public static final float L(Layout layout, int i2, Paint paint) {
        float width;
        float width2;
        ua1 ua1Var = lb1.a;
        if (layout.getEllipsisCount(i2) <= 0) {
            return 0.0f;
        }
        if (layout.getParagraphDirection(i2) != -1 || layout.getWidth() >= layout.getLineRight(i2)) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getLineRight(i2) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i2) + layout.getLineStart(i2)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i2);
        if ((paragraphAlignment != null ? v40.a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i2);
            width2 = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i2);
            width2 = layout.getWidth() - fMeasureText;
        }
        return width - width2;
    }

    public static final String M(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static File N(Context context) {
        return new File(context.getFilesDir(), "session_logs");
    }

    public static final pd O(hl hlVar) {
        pd pdVar;
        pd pdVar2;
        if (!(hlVar instanceof io)) {
            return new pd(1, hlVar);
        }
        io ioVar = (io) hlVar;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = io.k;
            Object obj = atomicReferenceFieldUpdater.get(ioVar);
            jr jrVar = wi0.d;
            pdVar = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(ioVar, jrVar);
                pdVar2 = null;
                break;
            }
            if (obj instanceof pd) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(ioVar, obj, jrVar)) {
                        pdVar2 = (pd) obj;
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(ioVar) == obj);
            } else if (obj != jrVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (pdVar2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = pd.j;
            Object obj2 = atomicReferenceFieldUpdater2.get(pdVar2);
            if (!(obj2 instanceof bi) || ((bi) obj2).d == null) {
                pd.i.set(pdVar2, 536870911);
                atomicReferenceFieldUpdater2.set(pdVar2, r1.a);
                pdVar = pdVar2;
            } else {
                pdVar2.l();
            }
            if (pdVar != null) {
                return pdVar;
            }
        }
        return new pd(2, hlVar);
    }

    public static final int P(i8 i8Var, Object obj, int i2) {
        g60.v(i8Var, "<this>");
        int i3 = i8Var.f;
        if (i3 == 0) {
            return -1;
        }
        try {
            int iV = od1.v(i8Var.f, i2, i8Var.d);
            if (iV < 0 || g60.p(obj, i8Var.e[iV])) {
                return iV;
            }
            int i4 = iV + 1;
            while (i4 < i3 && i8Var.d[i4] == i2) {
                if (g60.p(obj, i8Var.e[i4])) {
                    return i4;
                }
                i4++;
            }
            for (int i5 = iV - 1; i5 >= 0 && i8Var.d[i5] == i2; i5--) {
                if (g60.p(obj, i8Var.e[i5])) {
                    return i5;
                }
            }
            return ~i4;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static void Q(Context context) {
        synchronized (o) {
            try {
                File fileN = N(context);
                if (!fileN.exists()) {
                    fileN.mkdirs();
                }
                File[] fileArrListFiles = fileN.listFiles(new w21(1));
                if (fileArrListFiles != null && fileArrListFiles.length >= 3) {
                    Arrays.sort(fileArrListFiles, new i3(13));
                    int length = fileArrListFiles.length - 2;
                    for (int i2 = 0; i2 < length; i2++) {
                        try {
                            fileArrListFiles[i2].delete();
                        } catch (Throwable unused) {
                        }
                    }
                }
                s = new File(fileN, "smoothcam_log_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date(v)) + ".txt");
                t = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(s, true), StandardCharsets.UTF_8), 8192);
                u = s.length();
                h0(context);
                I();
                f0(context, s);
                Y(context);
            } catch (Throwable unused2) {
            }
        }
    }

    public static final float[] R(float[] fArr) {
        float f2 = fArr[0];
        float f3 = fArr[3];
        float f4 = fArr[6];
        float f5 = fArr[1];
        float f6 = fArr[4];
        float f7 = fArr[7];
        float f8 = fArr[2];
        float f9 = fArr[5];
        float f10 = fArr[8];
        float f11 = (f6 * f10) - (f7 * f9);
        float f12 = (f7 * f8) - (f5 * f10);
        float f13 = (f5 * f9) - (f6 * f8);
        float f14 = (f4 * f13) + (f3 * f12) + (f2 * f11);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f11 / f14;
        fArr2[1] = f12 / f14;
        fArr2[2] = f13 / f14;
        fArr2[3] = ((f4 * f9) - (f3 * f10)) / f14;
        fArr2[4] = ((f10 * f2) - (f4 * f8)) / f14;
        fArr2[5] = ((f8 * f3) - (f9 * f2)) / f14;
        fArr2[6] = ((f3 * f7) - (f4 * f6)) / f14;
        fArr2[7] = ((f4 * f5) - (f7 * f2)) / f14;
        fArr2[8] = ((f2 * f6) - (f3 * f5)) / f14;
        return fArr2;
    }

    public static final float S(float f2, float f3, float f4) {
        return (f4 * f3) + ((1 - f4) * f2);
    }

    public static final float[] T(float[] fArr, float[] fArr2) {
        float f2 = fArr[0];
        float f3 = fArr2[0];
        float f4 = fArr[3];
        float f5 = fArr2[1];
        float f6 = fArr[6];
        float f7 = fArr2[2];
        float f8 = (f6 * f7) + (f4 * f5) + (f2 * f3);
        float f9 = fArr[1];
        float f10 = fArr[4];
        float f11 = fArr[7];
        float f12 = (f11 * f7) + (f10 * f5) + (f9 * f3);
        float f13 = fArr[2];
        float f14 = fArr[5];
        float f15 = fArr[8];
        float f16 = (f7 * f15) + (f5 * f14) + (f3 * f13);
        float f17 = fArr2[3];
        float f18 = fArr2[4];
        float f19 = fArr2[5];
        float f20 = (f6 * f19) + (f4 * f18) + (f2 * f17);
        float f21 = (f11 * f19) + (f10 * f18) + (f9 * f17);
        float f22 = (f19 * f15) + (f18 * f14) + (f17 * f13);
        float f23 = fArr2[6];
        float f24 = fArr2[7];
        float f25 = (f4 * f24) + (f2 * f23);
        float f26 = fArr2[8];
        return new float[]{f8, f12, f16, f20, f21, f22, (f6 * f26) + f25, (f11 * f26) + (f10 * f24) + (f9 * f23), (f15 * f26) + (f14 * f24) + (f13 * f23)};
    }

    public static final float[] U(float[] fArr, float[] fArr2) {
        float f2 = fArr[0];
        float f3 = fArr2[0] * f2;
        float f4 = fArr[1];
        float f5 = fArr2[1] * f4;
        float f6 = fArr[2];
        return new float[]{f3, f5, fArr2[2] * f6, fArr2[3] * f2, fArr2[4] * f4, fArr2[5] * f6, f2 * fArr2[6], f4 * fArr2[7], f6 * fArr2[8]};
    }

    public static final void V(float[] fArr, float[] fArr2) {
        float f2 = fArr2[0];
        float f3 = fArr2[1];
        float f4 = fArr2[2];
        fArr2[0] = (fArr[6] * f4) + (fArr[3] * f3) + (fArr[0] * f2);
        fArr2[1] = (fArr[7] * f4) + (fArr[4] * f3) + (fArr[1] * f2);
        fArr2[2] = (fArr[8] * f4) + (fArr[5] * f3) + (fArr[2] * f2);
    }

    public static final long W(long j2, int i2, int i3) {
        int iJ = rk.j(j2) + i2;
        if (iJ < 0) {
            iJ = 0;
        }
        int iH = rk.h(j2);
        if (iH != Integer.MAX_VALUE && (iH = iH + i2) < 0) {
            iH = 0;
        }
        int i4 = rk.i(j2) + i3;
        if (i4 < 0) {
            i4 = 0;
        }
        int iG = rk.g(j2);
        if (iG != Integer.MAX_VALUE) {
            int i5 = iG + i3;
            iG = i5 >= 0 ? i5 : 0;
        }
        return a(iJ, iH, i4, iG);
    }

    public static void X(Context context) {
        File[] fileArrListFiles = N(context).listFiles(new w21(3));
        if (fileArrListFiles == null || fileArrListFiles.length <= 3) {
            return;
        }
        Arrays.sort(fileArrListFiles, new i3(11));
        int length = fileArrListFiles.length - 3;
        for (int i2 = 0; i2 < length; i2++) {
            try {
                fileArrListFiles[i2].delete();
            } catch (Throwable unused) {
            }
        }
    }

    public static void Y(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT < 29) {
                File[] fileArrListFiles = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "SmoothCam Log").listFiles(new w21(2));
                if (fileArrListFiles == null || fileArrListFiles.length <= 3) {
                    return;
                }
                Arrays.sort(fileArrListFiles, new i3(14));
                int length = fileArrListFiles.length - 3;
                for (int i2 = 0; i2 < length; i2++) {
                    try {
                        fileArrListFiles[i2].delete();
                    } catch (Throwable unused) {
                    }
                }
                return;
            }
            ContentResolver contentResolver = context.getContentResolver();
            Uri uri = MediaStore.Downloads.EXTERNAL_CONTENT_URI;
            Cursor cursorQuery = contentResolver.query(uri, new String[]{"_id"}, "relative_path LIKE ? AND _display_name LIKE ?", new String[]{"%SmoothCam Log%", "smoothcam_log_%.txt"}, "date_modified DESC");
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 3) {
                        int i3 = 0;
                        while (cursorQuery.moveToNext()) {
                            if (i3 >= 3) {
                                contentResolver.delete(ContentUris.withAppendedId(uri, cursorQuery.getLong(0)), null, null);
                            }
                            i3++;
                        }
                    }
                } catch (Throwable th) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Throwable unused2) {
        }
    }

    public static final qj Z(sj sjVar) {
        sjVar.S(206, f);
        if (sjVar.O) {
            h51 h51Var = sjVar.H;
            int i2 = h51Var.v;
            int iP = h51Var.p(i2);
            int[] iArr = h51Var.b;
            int i3 = (iP * 5) + 1;
            int i4 = iArr[i3];
            if ((i4 & 134217728) == 0) {
                iArr[i3] = i4 | 134217728;
                if (!wk0.c(iP, iArr)) {
                    h51Var.L(h51Var.x(i2, h51Var.b));
                }
            }
        }
        Object objD = sjVar.D();
        pj pjVar = objD instanceof pj ? (pj) objD : null;
        if (pjVar == null) {
            pjVar = new pj(new qj(sjVar, sjVar.P, sjVar.p, sjVar.B, sjVar.g.s));
            sjVar.e0(pjVar);
        }
        zr0 zr0VarM = sjVar.m();
        qj qjVar = pjVar.d;
        qjVar.f.setValue(zr0VarM);
        sjVar.p(false);
        return qjVar;
    }

    public static final long a(int i2, int i3, int i4, int i5) {
        boolean z2 = false;
        if (!(i3 >= i2)) {
            f60.O("maxWidth(" + i3 + ") must be >= than minWidth(" + i2 + ')');
            throw null;
        }
        if (!(i5 >= i4)) {
            f60.O("maxHeight(" + i5 + ") must be >= than minHeight(" + i4 + ')');
            throw null;
        }
        if (i2 >= 0 && i4 >= 0) {
            z2 = true;
        }
        if (z2) {
            return C(i2, i3, i4, i5);
        }
        f60.O("minWidth(" + i2 + ") and minHeight(" + i4 + ") must be >= 0");
        throw null;
    }

    public static final void a0(h51 h51Var, xj xjVar) {
        int iO;
        int[] iArr = h51Var.b;
        int i2 = h51Var.t;
        int iF = h51Var.f(h51Var.p(h51Var.q(i2) + i2), iArr);
        for (int iF2 = h51Var.f(h51Var.p(h51Var.t), h51Var.b); iF2 < iF; iF2++) {
            Object obj = h51Var.c[h51Var.g(iF2)];
            int iC = -1;
            if (obj instanceof cj) {
                int iO2 = h51Var.o() - iF2;
                cj cjVar = (cj) obj;
                em0 em0Var = (em0) xjVar.g;
                if (em0Var == null) {
                    int i3 = b01.a;
                    em0Var = new em0();
                    xjVar.g = em0Var;
                }
                em0Var.b[em0Var.d(cjVar)] = cjVar;
                xjVar.h(cjVar, iO2, -1, -1);
            }
            if (obj instanceof gw0) {
                int iO3 = h51Var.o() - iF2;
                gw0 gw0Var = (gw0) obj;
                j2 j2Var = gw0Var.b;
                if (j2Var == null || !j2Var.a()) {
                    iO = -1;
                } else {
                    iC = h51Var.c(j2Var);
                    iO = h51Var.o() - h51Var.f(h51Var.p(h51Var.q(iC) + iC), h51Var.b);
                }
                xjVar.h(gw0Var.a, iO3, iC, iO);
            }
            if (obj instanceof iv0) {
                ((iv0) obj).d();
            }
        }
        h51Var.A();
    }

    public static /* synthetic */ long b(int i2, int i3, int i4) {
        if ((i4 & 2) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        if ((i4 & 8) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return a(0, i2, 0, i3);
    }

    public static final uv b0(sv svVar) {
        return ((a) g60.V(svVar).getFocusOwner()).f;
    }

    public static final void c(final l20 l20Var, List list, final ex exVar, ex exVar2, final ex exVar3, final cx cxVar, sj sjVar, final int i2) {
        int i3;
        mk0 mk0Var;
        final List list2;
        final ex exVar4;
        w4 w4Var;
        g60.v(l20Var, "galleryState");
        sjVar.V(-1329319677);
        if ((i2 & 6) == 0) {
            i3 = (sjVar.f(l20Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if ((i2 & 384) == 0) {
            i4 |= sjVar.h(exVar) ? 256 : 128;
        }
        int i5 = i4 | 3072;
        if ((i2 & 24576) == 0) {
            i5 |= sjVar.h(exVar3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i5 |= sjVar.h(cxVar) ? 131072 : 65536;
        }
        if ((74899 & i5) == 74898 && sjVar.B()) {
            sjVar.P();
            list2 = list;
            exVar4 = exVar2;
        } else {
            qr qrVar = qr.d;
            w4 w4Var2 = nj.a;
            sjVar.U(592987389);
            Object objK = sjVar.K();
            if (objK == w4Var2) {
                objK = new kb(5);
                sjVar.d0(objK);
            }
            ex exVar5 = (ex) objK;
            sjVar.p(false);
            Context context = (Context) sjVar.k(i4.b);
            pk0 pk0VarJ = hl0.j(hl0.l(androidx.compose.foundation.a.b(c.b, m51.a, yi0.f)));
            ih ihVarA = gh.a(z7.b, d2.p, sjVar, 0);
            int i6 = sjVar.P;
            zr0 zr0VarM = sjVar.m();
            pk0 pk0VarZ = f60.z(sjVar, pk0VarJ);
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
            if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i6))) {
                z1.s(i6, sjVar, i6, u3Var3);
            }
            u3 u3Var4 = kj.c;
            wk0.H(sjVar, u3Var4, pk0VarZ);
            FillElement fillElement = c.a;
            float f2 = 16;
            pk0 pk0VarB = b.b(fillElement, f2, 12);
            sy0 sy0VarA = ry0.a(z7.e, d2.o, sjVar, 54);
            int i7 = sjVar.P;
            zr0 zr0VarM2 = sjVar.m();
            pk0 pk0VarZ2 = f60.z(sjVar, pk0VarB);
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(ckVar);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, u3Var, sy0VarA);
            wk0.H(sjVar, u3Var2, zr0VarM2);
            if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i7))) {
                z1.s(i7, sjVar, i7, u3Var3);
            }
            wk0.H(sjVar, u3Var4, pk0VarZ2);
            w4 w4Var3 = w4Var2;
            e(f60.k(c.f(38), false, cxVar, 7), 20, null, false, xi.a, sjVar, 24624, 12);
            hb1.b(o51.a(context, "Library"), null, sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar.k(ae1.a)).g, sjVar, 384, 0, 65530);
            e(null, f2, null, false, wi0.W(388759017, new vb(3, l20Var), sjVar), sjVar, 24624, 13);
            boolean z2 = true;
            sjVar.p(true);
            float f3 = f2;
            pk0 pk0VarB2 = b.b(fillElement, f3, 4);
            float f4 = 8;
            sy0 sy0VarA2 = ry0.a(new w7(f4), d2.n, sjVar, 6);
            int i8 = sjVar.P;
            zr0 zr0VarM3 = sjVar.m();
            pk0 pk0VarZ3 = f60.z(sjVar, pk0VarB2);
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(ckVar);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, u3Var, sy0VarA2);
            wk0.H(sjVar, u3Var2, zr0VarM3);
            if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i8))) {
                z1.s(i8, sjVar, i8, u3Var3);
            }
            wk0.H(sjVar, u3Var4, pk0VarZ3);
            List listA0 = mg.a0(new er0(GalleryStateHolder$Filter.ALL, o51.a(context, "All")), new er0(GalleryStateHolder$Filter.PHOTOS, o51.a(context, "Photos")), new er0(GalleryStateHolder$Filter.VIDEOS, o51.a(context, "Videos")), new er0(GalleryStateHolder$Filter.LIVE, o51.a(context, "Live Photos")), new er0(GalleryStateHolder$Filter.FAVORITES, o51.a(context, "Favorites")));
            sjVar.U(-114691029);
            Iterator it = listA0.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                mk0Var = mk0.a;
                if (!zHasNext) {
                    break;
                }
                er0 er0Var = (er0) it.next();
                GalleryStateHolder$Filter galleryStateHolder$Filter = (GalleryStateHolder$Filter) er0Var.d;
                String str = (String) er0Var.e;
                boolean z3 = l20Var.f == galleryStateHolder$Filter ? z2 : false;
                sjVar.U(584721558);
                boolean zF = ((i5 & 896) == 256 ? z2 : false) | sjVar.f(galleryStateHolder$Filter);
                Object objK2 = sjVar.K();
                if (zF) {
                    w4Var = w4Var3;
                } else {
                    w4Var = w4Var3;
                    if (objK2 == w4Var) {
                    }
                    sjVar.p(false);
                    e(f60.k(mk0Var, false, (cx) objK2, 7), f3, null, z3, wi0.W(1523408312, new k20(z3, str), sjVar), sjVar, 24624, 4);
                    f3 = f3;
                    w4Var3 = w4Var;
                    f4 = f4;
                    z2 = true;
                }
                objK2 = new rb(3, exVar, galleryStateHolder$Filter);
                sjVar.d0(objK2);
                sjVar.p(false);
                e(f60.k(mk0Var, false, (cx) objK2, 7), f3, null, z3, wi0.W(1523408312, new k20(z3, str), sjVar), sjVar, 24624, 4);
                f3 = f3;
                w4Var3 = w4Var;
                f4 = f4;
                z2 = true;
            }
            sjVar.p(false);
            sjVar.p(true);
            en0.b(sjVar, c.c(mk0Var, f4));
            sjVar.U(-2089804663);
            pk0 pk0VarA = b.a(jh.a().h(c.a), 24);
            cj0 cj0VarE = aa.e(d2.i);
            int i9 = sjVar.P;
            zr0 zr0VarM4 = sjVar.m();
            pk0 pk0VarZ4 = f60.z(sjVar, pk0VarA);
            lj.b.getClass();
            ck ckVar2 = kj.b;
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(ckVar2);
            } else {
                sjVar.g0();
            }
            u3 u3Var5 = kj.e;
            wk0.H(sjVar, u3Var5, cj0VarE);
            u3 u3Var6 = kj.d;
            wk0.H(sjVar, u3Var6, zr0VarM4);
            u3 u3Var7 = kj.f;
            if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i9))) {
                z1.s(i9, sjVar, i9, u3Var7);
            }
            u3 u3Var8 = kj.c;
            wk0.H(sjVar, u3Var8, pk0VarZ4);
            ih ihVarA2 = gh.a(z7.b, d2.q, sjVar, 48);
            int i10 = sjVar.P;
            zr0 zr0VarM5 = sjVar.m();
            pk0 pk0VarZ5 = f60.z(sjVar, mk0Var);
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(ckVar2);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, u3Var5, ihVarA2);
            wk0.H(sjVar, u3Var6, zr0VarM5);
            if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i10))) {
                z1.s(i10, sjVar, i10, u3Var7);
            }
            wk0.H(sjVar, u3Var8, pk0VarZ5);
            String strA = o51.a(context, "Belum ada foto atau video");
            d81 d81Var = ae1.a;
            hb1.b(strA, null, sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar.k(d81Var)).h, sjVar, 384, 0, 65530);
            en0.b(sjVar, c.c(mk0Var, 6));
            hb1.b(o51.a(context, "Foto, Live Photo, dan Video SmoothCam akan muncul di sini."), null, m51.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar.k(d81Var)).l, sjVar, 384, 0, 65530);
            sjVar.p(true);
            sjVar.p(true);
            sjVar.p(false);
            sjVar.p(true);
            list2 = qrVar;
            exVar4 = exVar5;
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new gx() { // from class: j20
                @Override // defpackage.gx
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iO = eo0.o(i2 | 1);
                    ex exVar6 = exVar3;
                    cx cxVar2 = cxVar;
                    hm.c(l20Var, list2, exVar, exVar4, exVar6, cxVar2, (sj) obj, iO);
                    return ie1.a;
                }
            };
        }
    }

    public static final void c0(boolean z2) {
        if (z2) {
            return;
        }
        v("Check failed");
        throw null;
    }

    public static final void d(ri riVar, sj sjVar, int i2) {
        int i3;
        int i4 = 3;
        int i5 = 4;
        sjVar.V(674185128);
        if ((i2 & 6) == 0) {
            i3 = (sjVar.h(riVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && sjVar.B()) {
            sjVar.P();
        } else {
            bv0 bv0Var = kz0.a;
            iz0 iz0Var = (iz0) sjVar.k(bv0Var);
            Object[] objArr = {iz0Var};
            u3 u3Var = u3.C;
            db0 db0Var = new db0(iz0Var, 1);
            int i6 = vz0.a;
            q7 q7Var = new q7(16, u3Var, db0Var);
            boolean zH = sjVar.h(iz0Var);
            Object objK = sjVar.K();
            if (zH || objK == nj.a) {
                objK = new b(8, iz0Var);
                sjVar.d0(objK);
            }
            Object obj = (eb0) hl0.k(objArr, q7Var, (cx) objK, sjVar, 0);
            vi1.b(bv0Var.a(obj), wi0.W(1863926504, new rp(i5, obj, riVar), sjVar), sjVar, 56);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new y9(i2, i4, riVar);
        }
    }

    public static final void d0(float[] fArr, Matrix matrix) {
        matrix.getValues(fArr);
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float f8 = fArr[6];
        float f9 = fArr[7];
        float f10 = fArr[8];
        fArr[0] = f2;
        fArr[1] = f5;
        fArr[2] = 0.0f;
        fArr[3] = f8;
        fArr[4] = f3;
        fArr[5] = f6;
        fArr[6] = 0.0f;
        fArr[7] = f9;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f4;
        fArr[13] = f7;
        fArr[14] = 0.0f;
        fArr[15] = f10;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0260  */
    /* JADX WARN: Code duplicated, block: B:101:0x0264  */
    /* JADX WARN: Code duplicated, block: B:104:0x0277  */
    /* JADX WARN: Code duplicated, block: B:106:0x0285  */
    /* JADX WARN: Code duplicated, block: B:109:0x0295  */
    /* JADX WARN: Code duplicated, block: B:113:0x029c  */
    /* JADX WARN: Code duplicated, block: B:116:0x02ba A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x02bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x02be  */
    /* JADX WARN: Code duplicated, block: B:129:0x0309  */
    /* JADX WARN: Code duplicated, block: B:133:0x0323  */
    /* JADX WARN: Code duplicated, block: B:134:0x0328  */
    /* JADX WARN: Code duplicated, block: B:138:0x035e  */
    /* JADX WARN: Code duplicated, block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x0088  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:57:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:61:0x00df  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:68:0x0100  */
    /* JADX WARN: Code duplicated, block: B:70:0x0106  */
    /* JADX WARN: Code duplicated, block: B:71:0x0110  */
    /* JADX WARN: Code duplicated, block: B:74:0x0129  */
    /* JADX WARN: Code duplicated, block: B:75:0x012b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0135  */
    /* JADX WARN: Code duplicated, block: B:81:0x013a  */
    /* JADX WARN: Code duplicated, block: B:82:0x014b  */
    /* JADX WARN: Code duplicated, block: B:84:0x014f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0184  */
    /* JADX WARN: Code duplicated, block: B:88:0x018c  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:93:0x020b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x020d  */
    /* JADX WARN: Code duplicated, block: B:97:0x022b  */
    public static final void e(pk0 pk0Var, final float f2, sg sgVar, boolean z2, final hx hxVar, sj sjVar, final int i2, final int i3) {
        pk0 pk0Var2;
        int i4;
        final boolean z3;
        mk0 mk0Var;
        final ld0 ld0Var;
        boolean z4;
        Object objK;
        w4 w4Var;
        ny0 ny0Var;
        Object objK2;
        final gm0 gm0Var;
        long jD;
        boolean z5;
        boolean z6;
        Object objK3;
        boolean z7;
        Object obj;
        boolean z8;
        int i5;
        mk0 mk0Var2;
        Object objL;
        final float fJ;
        boolean zF;
        Object objK4;
        Object objK5;
        int i6;
        cx cxVar;
        u3 u3Var;
        boolean z9;
        boolean zF2;
        Object objK6;
        ta taVar;
        pk0 pk0VarA;
        final pk0 pk0Var3;
        final sg sgVar2;
        iv0 iv0VarT;
        int i7;
        g60.v(hxVar, "content");
        sjVar.V(-283150500);
        int i8 = i3 & 1;
        if (i8 != 0) {
            i4 = i2 | 6;
            pk0Var2 = pk0Var;
        } else if ((i2 & 6) == 0) {
            pk0Var2 = pk0Var;
            i4 = (sjVar.f(pk0Var2) ? 4 : 2) | i2;
        } else {
            pk0Var2 = pk0Var;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= sjVar.c(f2) ? 32 : 16;
        }
        int i9 = i4 | 384;
        int i10 = i3 & 8;
        if (i10 == 0) {
            if ((i2 & 3072) == 0) {
                z3 = z2;
                i9 |= sjVar.g(z3) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                if (sjVar.h(hxVar)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i9 |= i7;
            }
            if ((i9 & 9363) == 9362 || !sjVar.B()) {
                mk0Var = mk0.a;
                if (i8 != 0) {
                    pk0Var2 = mk0Var;
                }
                if (i10 != 0) {
                    z3 = false;
                }
                ld0Var = (ld0) sjVar.k(p51.b);
                rn rnVar = (rn) sjVar.k(dk.f);
                sjVar.U(1810711188);
                if ((i9 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objK = sjVar.K();
                w4Var = nj.a;
                if (z4 || objK == w4Var) {
                    objK = oy0.a(f2);
                    sjVar.d0(objK);
                }
                ny0Var = (ny0) objK;
                sjVar.p(false);
                sjVar.U(1810713698);
                objK2 = sjVar.K();
                if (objK2 == w4Var) {
                    objK2 = wk0.E(new z50(0L), d2.M);
                    sjVar.d0(objK2);
                }
                gm0Var = (gm0) objK2;
                sjVar.p(false);
                if (z3) {
                    jD = sg.b(0.22f, m51.e);
                } else if (ld0Var.h) {
                    jD = wi0.e(3439329279L);
                } else {
                    if (ld0Var.a == LiquidGlassThemeEngine$OpticalMode.e) {
                        jD = wi0.e(3642103320L);
                    } else {
                        jD = wi0.d(1797004322);
                    }
                }
                boolean z10 = ld0Var.h;
                sjVar.U(1810728804);
                boolean zG = sjVar.g(z10);
                if ((i9 & 7168) == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = zG | z5;
                objK3 = sjVar.K();
                z7 = ld0Var.h;
                if (z6) {
                    obj = w4Var;
                } else {
                    obj = w4Var;
                    if (objK3 != obj) {
                        z8 = z3;
                        objL = objK3;
                        i5 = i9;
                        mk0Var2 = mk0Var;
                        jD = jD;
                    }
                    ta taVar2 = (ta) objL;
                    sjVar.p(false);
                    fJ = rnVar.J(f2);
                    sjVar.U(1810758697);
                    zF = sjVar.f(ld0Var) | sjVar.c(fJ);
                    objK4 = sjVar.K();
                    if (zF || objK4 == obj) {
                        objK4 = new ex() { // from class: id0
                            @Override // defpackage.ex
                            public final Object g(Object obj2) {
                                Object objM;
                                Object obj3;
                                float f3 = fJ;
                                gx0 gx0Var = (gx0) obj2;
                                g60.v(gx0Var, "$this$graphicsLayer");
                                if (Build.VERSION.SDK_INT >= 33) {
                                    ld0 ld0Var2 = ld0Var;
                                    if (!ld0Var2.i) {
                                        LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode = LiquidGlassThemeEngine$OpticalMode.e;
                                        LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode2 = ld0Var2.a;
                                        if (liquidGlassThemeEngine$OpticalMode2 != liquidGlassThemeEngine$OpticalMode) {
                                            gm0 gm0Var2 = gm0Var;
                                            if (((int) (((z50) gm0Var2.getValue()).a >> 32)) > 4 && ((int) (((z50) gm0Var2.getValue()).a & 4294967295L)) > 4) {
                                                float fM = vn0.m(z1.B(ld0Var2.c, 100.0f, 18.0f, 4.0f), 2.0f, 24.0f);
                                                RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fM, fM, Shader.TileMode.CLAMP);
                                                g60.u(renderEffectCreateBlurEffect, "createBlurEffect(...)");
                                                RenderEffect renderEffectD = renderEffectCreateBlurEffect;
                                                if (liquidGlassThemeEngine$OpticalMode2 == LiquidGlassThemeEngine$OpticalMode.d) {
                                                    try {
                                                        w0.n();
                                                        RuntimeShader runtimeShaderC = w0.c(nd0.c);
                                                        runtimeShaderC.setFloatUniform("uSize", (int) (((z50) gm0Var2.getValue()).a >> 32), (int) (((z50) gm0Var2.getValue()).a & 4294967295L));
                                                        runtimeShaderC.setFloatUniform("uRadius", f3);
                                                        runtimeShaderC.setFloatUniform("uRefract", ((ld0Var2.d / 100.0f) * 9.5f) + 3.5f);
                                                        RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShaderC, "content");
                                                        g60.u(renderEffectCreateRuntimeShaderEffect, "createRuntimeShaderEffect(...)");
                                                        objM = RenderEffect.createChainEffect(renderEffectCreateRuntimeShaderEffect, renderEffectCreateBlurEffect);
                                                    } catch (Throwable th) {
                                                        objM = k2.m(th);
                                                    }
                                                    if (fx0.a(objM) == null) {
                                                        obj3 = objM;
                                                    } else {
                                                        nd0.a();
                                                        obj3 = renderEffectCreateBlurEffect;
                                                    }
                                                    renderEffectD = n00.d(obj3);
                                                }
                                                g60.s(renderEffectD);
                                                gx0Var.b(new k5(renderEffectD));
                                            }
                                        }
                                    }
                                }
                                return ie1.a;
                            }
                        };
                        sjVar.d0(objK4);
                    }
                    sjVar.p(false);
                    pk0 pk0VarA2 = androidx.compose.ui.graphics.a.a((ex) objK4);
                    sjVar.U(1810803977);
                    objK5 = sjVar.K();
                    if (objK5 == obj) {
                        objK5 = new jd0(gm0Var, 0);
                        sjVar.d0(objK5);
                    }
                    sjVar.p(false);
                    pk0 pk0VarZ = g60.z(androidx.compose.ui.layout.a.d(pk0Var2, (ex) objK5), ny0Var);
                    cj0 cj0VarE = aa.e(d2.e);
                    i6 = sjVar.P;
                    zr0 zr0VarM = sjVar.m();
                    pk0 pk0VarZ2 = f60.z(sjVar, pk0VarZ);
                    lj.b.getClass();
                    cxVar = kj.b;
                    sjVar.X();
                    if (sjVar.O) {
                        sjVar.l(cxVar);
                    } else {
                        sjVar.g0();
                    }
                    wk0.H(sjVar, kj.e, cj0VarE);
                    wk0.H(sjVar, kj.d, zr0VarM);
                    u3Var = kj.f;
                    if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i6))) {
                        z1.s(i6, sjVar, i6, u3Var);
                    }
                    wk0.H(sjVar, kj.c, pk0VarZ2);
                    androidx.compose.foundation.layout.a aVar = androidx.compose.foundation.layout.a.a;
                    if (Build.VERSION.SDK_INT >= 33 || ld0Var.i) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    sjVar.U(744593754);
                    boolean zG2 = sjVar.g(z7) | sjVar.g(z9);
                    Object obj2 = ld0Var.a;
                    zF2 = zG2 | sjVar.f(obj2);
                    objK6 = sjVar.K();
                    if (zF2 || objK6 == obj) {
                        if (z9 || obj2 == LiquidGlassThemeEngine$OpticalMode.e) {
                            objK6 = null;
                        } else {
                            long j2 = sg.c;
                            objK6 = new ac0(mg.a0(new sg(sg.b(z7 ? 0.24f : 0.11f, j2)), new sg(sg.f), new sg(sg.b(z7 ? 0.12f : 0.045f, j2))), 0L, 9187343241974906880L, 0);
                        }
                        sjVar.d0(objK6);
                    }
                    taVar = (ta) objK6;
                    sjVar.p(false);
                    pk0 pk0VarB = androidx.compose.foundation.a.b(aVar.b().h(pk0VarA2), jD, ny0Var);
                    if (taVar != null) {
                        pk0VarA = androidx.compose.foundation.a.a(taVar, ny0Var);
                    } else {
                        pk0VarA = mk0Var2;
                    }
                    aa.a(pk0VarB.h(pk0VarA).h(new BorderModifierNodeElement((float) 0.85d, taVar2, ny0Var)), sjVar, 0);
                    hxVar.e(aVar, sjVar, Integer.valueOf(((i5 >> 9) & 112) | 6));
                    sjVar.p(true);
                    z3 = z8;
                    pk0Var3 = pk0Var2;
                    sgVar2 = null;
                }
                if (z3) {
                    z8 = z3;
                    long j3 = m51.e;
                    i5 = i9;
                    mk0Var2 = mk0Var;
                    objL = w4.l(mg.a0(new sg(sg.b(0.65f, j3)), new sg(sg.b(0.28f, j3))));
                } else {
                    z8 = z3;
                    i5 = i9;
                    mk0Var2 = mk0Var;
                    if (z7) {
                        objL = w4.l(mg.a0(new sg(sg.b(0.72f, sg.c)), new sg(sg.b(0.1f, sg.b))));
                    } else {
                        long j4 = sg.c;
                        objL = w4.l(mg.a0(new sg(sg.b(0.24f, j4)), new sg(sg.b(0.05f, j4)), new sg(sg.b(0.12f, j4))));
                    }
                    sjVar.d0(objL);
                    ta taVar3 = (ta) objL;
                    sjVar.p(false);
                    fJ = rnVar.J(f2);
                    sjVar.U(1810758697);
                    zF = sjVar.f(ld0Var) | sjVar.c(fJ);
                    objK4 = sjVar.K();
                    if (zF) {
                        objK4 = new ex() { // from class: id0
                            @Override // defpackage.ex
                            public final Object g(Object obj3) {
                                Object objM;
                                Object obj4;
                                float f3 = fJ;
                                gx0 gx0Var = (gx0) obj3;
                                g60.v(gx0Var, "$this$graphicsLayer");
                                if (Build.VERSION.SDK_INT >= 33) {
                                    ld0 ld0Var2 = ld0Var;
                                    if (!ld0Var2.i) {
                                        LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode = LiquidGlassThemeEngine$OpticalMode.e;
                                        LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode2 = ld0Var2.a;
                                        if (liquidGlassThemeEngine$OpticalMode2 != liquidGlassThemeEngine$OpticalMode) {
                                            gm0 gm0Var2 = gm0Var;
                                            if (((int) (((z50) gm0Var2.getValue()).a >> 32)) > 4 && ((int) (((z50) gm0Var2.getValue()).a & 4294967295L)) > 4) {
                                                float fM = vn0.m(z1.B(ld0Var2.c, 100.0f, 18.0f, 4.0f), 2.0f, 24.0f);
                                                RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fM, fM, Shader.TileMode.CLAMP);
                                                g60.u(renderEffectCreateBlurEffect, "createBlurEffect(...)");
                                                RenderEffect renderEffectD = renderEffectCreateBlurEffect;
                                                if (liquidGlassThemeEngine$OpticalMode2 == LiquidGlassThemeEngine$OpticalMode.d) {
                                                    try {
                                                        w0.n();
                                                        RuntimeShader runtimeShaderC = w0.c(nd0.c);
                                                        runtimeShaderC.setFloatUniform("uSize", (int) (((z50) gm0Var2.getValue()).a >> 32), (int) (((z50) gm0Var2.getValue()).a & 4294967295L));
                                                        runtimeShaderC.setFloatUniform("uRadius", f3);
                                                        runtimeShaderC.setFloatUniform("uRefract", ((ld0Var2.d / 100.0f) * 9.5f) + 3.5f);
                                                        RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShaderC, "content");
                                                        g60.u(renderEffectCreateRuntimeShaderEffect, "createRuntimeShaderEffect(...)");
                                                        objM = RenderEffect.createChainEffect(renderEffectCreateRuntimeShaderEffect, renderEffectCreateBlurEffect);
                                                    } catch (Throwable th) {
                                                        objM = k2.m(th);
                                                    }
                                                    if (fx0.a(objM) == null) {
                                                        obj4 = objM;
                                                    } else {
                                                        nd0.a();
                                                        obj4 = renderEffectCreateBlurEffect;
                                                    }
                                                    renderEffectD = n00.d(obj4);
                                                }
                                                g60.s(renderEffectD);
                                                gx0Var.b(new k5(renderEffectD));
                                            }
                                        }
                                    }
                                }
                                return ie1.a;
                            }
                        };
                        sjVar.d0(objK4);
                    } else {
                        objK4 = new ex() { // from class: id0
                            @Override // defpackage.ex
                            public final Object g(Object obj3) {
                                Object objM;
                                Object obj4;
                                float f3 = fJ;
                                gx0 gx0Var = (gx0) obj3;
                                g60.v(gx0Var, "$this$graphicsLayer");
                                if (Build.VERSION.SDK_INT >= 33) {
                                    ld0 ld0Var2 = ld0Var;
                                    if (!ld0Var2.i) {
                                        LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode = LiquidGlassThemeEngine$OpticalMode.e;
                                        LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode2 = ld0Var2.a;
                                        if (liquidGlassThemeEngine$OpticalMode2 != liquidGlassThemeEngine$OpticalMode) {
                                            gm0 gm0Var2 = gm0Var;
                                            if (((int) (((z50) gm0Var2.getValue()).a >> 32)) > 4 && ((int) (((z50) gm0Var2.getValue()).a & 4294967295L)) > 4) {
                                                float fM = vn0.m(z1.B(ld0Var2.c, 100.0f, 18.0f, 4.0f), 2.0f, 24.0f);
                                                RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fM, fM, Shader.TileMode.CLAMP);
                                                g60.u(renderEffectCreateBlurEffect, "createBlurEffect(...)");
                                                RenderEffect renderEffectD = renderEffectCreateBlurEffect;
                                                if (liquidGlassThemeEngine$OpticalMode2 == LiquidGlassThemeEngine$OpticalMode.d) {
                                                    try {
                                                        w0.n();
                                                        RuntimeShader runtimeShaderC = w0.c(nd0.c);
                                                        runtimeShaderC.setFloatUniform("uSize", (int) (((z50) gm0Var2.getValue()).a >> 32), (int) (((z50) gm0Var2.getValue()).a & 4294967295L));
                                                        runtimeShaderC.setFloatUniform("uRadius", f3);
                                                        runtimeShaderC.setFloatUniform("uRefract", ((ld0Var2.d / 100.0f) * 9.5f) + 3.5f);
                                                        RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShaderC, "content");
                                                        g60.u(renderEffectCreateRuntimeShaderEffect, "createRuntimeShaderEffect(...)");
                                                        objM = RenderEffect.createChainEffect(renderEffectCreateRuntimeShaderEffect, renderEffectCreateBlurEffect);
                                                    } catch (Throwable th) {
                                                        objM = k2.m(th);
                                                    }
                                                    if (fx0.a(objM) == null) {
                                                        obj4 = objM;
                                                    } else {
                                                        nd0.a();
                                                        obj4 = renderEffectCreateBlurEffect;
                                                    }
                                                    renderEffectD = n00.d(obj4);
                                                }
                                                g60.s(renderEffectD);
                                                gx0Var.b(new k5(renderEffectD));
                                            }
                                        }
                                    }
                                }
                                return ie1.a;
                            }
                        };
                        sjVar.d0(objK4);
                    }
                    sjVar.p(false);
                    pk0 pk0VarA3 = androidx.compose.ui.graphics.a.a((ex) objK4);
                    sjVar.U(1810803977);
                    objK5 = sjVar.K();
                    if (objK5 == obj) {
                        objK5 = new jd0(gm0Var, 0);
                        sjVar.d0(objK5);
                    }
                    sjVar.p(false);
                    pk0 pk0VarZ3 = g60.z(androidx.compose.ui.layout.a.d(pk0Var2, (ex) objK5), ny0Var);
                    cj0 cj0VarE2 = aa.e(d2.e);
                    i6 = sjVar.P;
                    zr0 zr0VarM2 = sjVar.m();
                    pk0 pk0VarZ4 = f60.z(sjVar, pk0VarZ3);
                    lj.b.getClass();
                    cxVar = kj.b;
                    sjVar.X();
                    if (sjVar.O) {
                        sjVar.l(cxVar);
                    } else {
                        sjVar.g0();
                    }
                    wk0.H(sjVar, kj.e, cj0VarE2);
                    wk0.H(sjVar, kj.d, zr0VarM2);
                    u3Var = kj.f;
                    if (sjVar.O) {
                        z1.s(i6, sjVar, i6, u3Var);
                    } else {
                        z1.s(i6, sjVar, i6, u3Var);
                    }
                    wk0.H(sjVar, kj.c, pk0VarZ4);
                    androidx.compose.foundation.layout.a aVar2 = androidx.compose.foundation.layout.a.a;
                    if (Build.VERSION.SDK_INT >= 33) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    sjVar.U(744593754);
                    boolean zG3 = sjVar.g(z7) | sjVar.g(z9);
                    Object obj3 = ld0Var.a;
                    zF2 = zG3 | sjVar.f(obj3);
                    objK6 = sjVar.K();
                    if (zF2) {
                        if (z9) {
                            objK6 = null;
                        } else {
                            objK6 = null;
                        }
                        sjVar.d0(objK6);
                    } else {
                        if (z9) {
                            objK6 = null;
                        } else {
                            objK6 = null;
                        }
                        sjVar.d0(objK6);
                    }
                    taVar = (ta) objK6;
                    sjVar.p(false);
                    pk0 pk0VarB2 = androidx.compose.foundation.a.b(aVar2.b().h(pk0VarA3), jD, ny0Var);
                    if (taVar != null) {
                        pk0VarA = androidx.compose.foundation.a.a(taVar, ny0Var);
                    } else {
                        pk0VarA = mk0Var2;
                    }
                    aa.a(pk0VarB2.h(pk0VarA).h(new BorderModifierNodeElement((float) 0.85d, taVar3, ny0Var)), sjVar, 0);
                    hxVar.e(aVar2, sjVar, Integer.valueOf(((i5 >> 9) & 112) | 6));
                    sjVar.p(true);
                    z3 = z8;
                    pk0Var3 = pk0Var2;
                    sgVar2 = null;
                }
                sjVar.d0(objL);
                ta taVar4 = (ta) objL;
                sjVar.p(false);
                fJ = rnVar.J(f2);
                sjVar.U(1810758697);
                zF = sjVar.f(ld0Var) | sjVar.c(fJ);
                objK4 = sjVar.K();
                if (zF) {
                    objK4 = new ex() { // from class: id0
                        @Override // defpackage.ex
                        public final Object g(Object obj4) {
                            Object objM;
                            Object obj5;
                            float f3 = fJ;
                            gx0 gx0Var = (gx0) obj4;
                            g60.v(gx0Var, "$this$graphicsLayer");
                            if (Build.VERSION.SDK_INT >= 33) {
                                ld0 ld0Var2 = ld0Var;
                                if (!ld0Var2.i) {
                                    LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode = LiquidGlassThemeEngine$OpticalMode.e;
                                    LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode2 = ld0Var2.a;
                                    if (liquidGlassThemeEngine$OpticalMode2 != liquidGlassThemeEngine$OpticalMode) {
                                        gm0 gm0Var2 = gm0Var;
                                        if (((int) (((z50) gm0Var2.getValue()).a >> 32)) > 4 && ((int) (((z50) gm0Var2.getValue()).a & 4294967295L)) > 4) {
                                            float fM = vn0.m(z1.B(ld0Var2.c, 100.0f, 18.0f, 4.0f), 2.0f, 24.0f);
                                            RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fM, fM, Shader.TileMode.CLAMP);
                                            g60.u(renderEffectCreateBlurEffect, "createBlurEffect(...)");
                                            RenderEffect renderEffectD = renderEffectCreateBlurEffect;
                                            if (liquidGlassThemeEngine$OpticalMode2 == LiquidGlassThemeEngine$OpticalMode.d) {
                                                try {
                                                    w0.n();
                                                    RuntimeShader runtimeShaderC = w0.c(nd0.c);
                                                    runtimeShaderC.setFloatUniform("uSize", (int) (((z50) gm0Var2.getValue()).a >> 32), (int) (((z50) gm0Var2.getValue()).a & 4294967295L));
                                                    runtimeShaderC.setFloatUniform("uRadius", f3);
                                                    runtimeShaderC.setFloatUniform("uRefract", ((ld0Var2.d / 100.0f) * 9.5f) + 3.5f);
                                                    RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShaderC, "content");
                                                    g60.u(renderEffectCreateRuntimeShaderEffect, "createRuntimeShaderEffect(...)");
                                                    objM = RenderEffect.createChainEffect(renderEffectCreateRuntimeShaderEffect, renderEffectCreateBlurEffect);
                                                } catch (Throwable th) {
                                                    objM = k2.m(th);
                                                }
                                                if (fx0.a(objM) == null) {
                                                    obj5 = objM;
                                                } else {
                                                    nd0.a();
                                                    obj5 = renderEffectCreateBlurEffect;
                                                }
                                                renderEffectD = n00.d(obj5);
                                            }
                                            g60.s(renderEffectD);
                                            gx0Var.b(new k5(renderEffectD));
                                        }
                                    }
                                }
                            }
                            return ie1.a;
                        }
                    };
                    sjVar.d0(objK4);
                } else {
                    objK4 = new ex() { // from class: id0
                        @Override // defpackage.ex
                        public final Object g(Object obj4) {
                            Object objM;
                            Object obj5;
                            float f3 = fJ;
                            gx0 gx0Var = (gx0) obj4;
                            g60.v(gx0Var, "$this$graphicsLayer");
                            if (Build.VERSION.SDK_INT >= 33) {
                                ld0 ld0Var2 = ld0Var;
                                if (!ld0Var2.i) {
                                    LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode = LiquidGlassThemeEngine$OpticalMode.e;
                                    LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode2 = ld0Var2.a;
                                    if (liquidGlassThemeEngine$OpticalMode2 != liquidGlassThemeEngine$OpticalMode) {
                                        gm0 gm0Var2 = gm0Var;
                                        if (((int) (((z50) gm0Var2.getValue()).a >> 32)) > 4 && ((int) (((z50) gm0Var2.getValue()).a & 4294967295L)) > 4) {
                                            float fM = vn0.m(z1.B(ld0Var2.c, 100.0f, 18.0f, 4.0f), 2.0f, 24.0f);
                                            RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fM, fM, Shader.TileMode.CLAMP);
                                            g60.u(renderEffectCreateBlurEffect, "createBlurEffect(...)");
                                            RenderEffect renderEffectD = renderEffectCreateBlurEffect;
                                            if (liquidGlassThemeEngine$OpticalMode2 == LiquidGlassThemeEngine$OpticalMode.d) {
                                                try {
                                                    w0.n();
                                                    RuntimeShader runtimeShaderC = w0.c(nd0.c);
                                                    runtimeShaderC.setFloatUniform("uSize", (int) (((z50) gm0Var2.getValue()).a >> 32), (int) (((z50) gm0Var2.getValue()).a & 4294967295L));
                                                    runtimeShaderC.setFloatUniform("uRadius", f3);
                                                    runtimeShaderC.setFloatUniform("uRefract", ((ld0Var2.d / 100.0f) * 9.5f) + 3.5f);
                                                    RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShaderC, "content");
                                                    g60.u(renderEffectCreateRuntimeShaderEffect, "createRuntimeShaderEffect(...)");
                                                    objM = RenderEffect.createChainEffect(renderEffectCreateRuntimeShaderEffect, renderEffectCreateBlurEffect);
                                                } catch (Throwable th) {
                                                    objM = k2.m(th);
                                                }
                                                if (fx0.a(objM) == null) {
                                                    obj5 = objM;
                                                } else {
                                                    nd0.a();
                                                    obj5 = renderEffectCreateBlurEffect;
                                                }
                                                renderEffectD = n00.d(obj5);
                                            }
                                            g60.s(renderEffectD);
                                            gx0Var.b(new k5(renderEffectD));
                                        }
                                    }
                                }
                            }
                            return ie1.a;
                        }
                    };
                    sjVar.d0(objK4);
                }
                sjVar.p(false);
                pk0 pk0VarA4 = androidx.compose.ui.graphics.a.a((ex) objK4);
                sjVar.U(1810803977);
                objK5 = sjVar.K();
                if (objK5 == obj) {
                    objK5 = new jd0(gm0Var, 0);
                    sjVar.d0(objK5);
                }
                sjVar.p(false);
                pk0 pk0VarZ5 = g60.z(androidx.compose.ui.layout.a.d(pk0Var2, (ex) objK5), ny0Var);
                cj0 cj0VarE3 = aa.e(d2.e);
                i6 = sjVar.P;
                zr0 zr0VarM3 = sjVar.m();
                pk0 pk0VarZ6 = f60.z(sjVar, pk0VarZ5);
                lj.b.getClass();
                cxVar = kj.b;
                sjVar.X();
                if (sjVar.O) {
                    sjVar.l(cxVar);
                } else {
                    sjVar.g0();
                }
                wk0.H(sjVar, kj.e, cj0VarE3);
                wk0.H(sjVar, kj.d, zr0VarM3);
                u3Var = kj.f;
                if (sjVar.O) {
                    z1.s(i6, sjVar, i6, u3Var);
                } else {
                    z1.s(i6, sjVar, i6, u3Var);
                }
                wk0.H(sjVar, kj.c, pk0VarZ6);
                androidx.compose.foundation.layout.a aVar3 = androidx.compose.foundation.layout.a.a;
                if (Build.VERSION.SDK_INT >= 33) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                sjVar.U(744593754);
                boolean zG4 = sjVar.g(z7) | sjVar.g(z9);
                Object obj4 = ld0Var.a;
                zF2 = zG4 | sjVar.f(obj4);
                objK6 = sjVar.K();
                if (zF2) {
                    if (z9) {
                        objK6 = null;
                    } else {
                        objK6 = null;
                    }
                    sjVar.d0(objK6);
                } else {
                    if (z9) {
                        objK6 = null;
                    } else {
                        objK6 = null;
                    }
                    sjVar.d0(objK6);
                }
                taVar = (ta) objK6;
                sjVar.p(false);
                pk0 pk0VarB3 = androidx.compose.foundation.a.b(aVar3.b().h(pk0VarA4), jD, ny0Var);
                if (taVar != null) {
                    pk0VarA = androidx.compose.foundation.a.a(taVar, ny0Var);
                } else {
                    pk0VarA = mk0Var2;
                }
                aa.a(pk0VarB3.h(pk0VarA).h(new BorderModifierNodeElement((float) 0.85d, taVar4, ny0Var)), sjVar, 0);
                hxVar.e(aVar3, sjVar, Integer.valueOf(((i5 >> 9) & 112) | 6));
                sjVar.p(true);
                z3 = z8;
                pk0Var3 = pk0Var2;
                sgVar2 = null;
            } else {
                sjVar.P();
                pk0Var3 = pk0Var2;
                sgVar2 = sgVar;
            }
            iv0VarT = sjVar.t();
            if (iv0VarT != null) {
                iv0VarT.d = new gx() { // from class: kd0
                    @Override // defpackage.gx
                    public final Object f(Object obj5, Object obj6) {
                        ((Integer) obj6).getClass();
                        int iO = eo0.o(i2 | 1);
                        hx hxVar2 = hxVar;
                        hm.e(pk0Var3, f2, sgVar2, z3, hxVar2, (sj) obj5, iO, i3);
                        return ie1.a;
                    }
                };
            }
        }
        i9 = i4 | 3456;
        z3 = z2;
        if ((i2 & 24576) == 0) {
            if (sjVar.h(hxVar)) {
                i7 = 16384;
            } else {
                i7 = 8192;
            }
            i9 |= i7;
        }
        if ((i9 & 9363) == 9362) {
            mk0Var = mk0.a;
            if (i8 != 0) {
                pk0Var2 = mk0Var;
            }
            if (i10 != 0) {
                z3 = false;
            }
            ld0Var = (ld0) sjVar.k(p51.b);
            rn rnVar2 = (rn) sjVar.k(dk.f);
            sjVar.U(1810711188);
            if ((i9 & 112) == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            objK = sjVar.K();
            w4Var = nj.a;
            if (z4) {
                objK = oy0.a(f2);
                sjVar.d0(objK);
            } else {
                objK = oy0.a(f2);
                sjVar.d0(objK);
            }
            ny0Var = (ny0) objK;
            sjVar.p(false);
            sjVar.U(1810713698);
            objK2 = sjVar.K();
            if (objK2 == w4Var) {
                objK2 = wk0.E(new z50(0L), d2.M);
                sjVar.d0(objK2);
            }
            gm0Var = (gm0) objK2;
            sjVar.p(false);
            if (z3) {
                jD = sg.b(0.22f, m51.e);
            } else if (ld0Var.h) {
                jD = wi0.e(3439329279L);
            } else {
                if (ld0Var.a == LiquidGlassThemeEngine$OpticalMode.e) {
                    jD = wi0.e(3642103320L);
                } else {
                    jD = wi0.d(1797004322);
                }
            }
            boolean z11 = ld0Var.h;
            sjVar.U(1810728804);
            boolean zG5 = sjVar.g(z11);
            if ((i9 & 7168) == 2048) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = zG5 | z5;
            objK3 = sjVar.K();
            z7 = ld0Var.h;
            if (z6) {
                obj = w4Var;
                if (objK3 != obj) {
                    z8 = z3;
                    objL = objK3;
                    i5 = i9;
                    mk0Var2 = mk0Var;
                    jD = jD;
                }
                ta taVar5 = (ta) objL;
                sjVar.p(false);
                fJ = rnVar2.J(f2);
                sjVar.U(1810758697);
                zF = sjVar.f(ld0Var) | sjVar.c(fJ);
                objK4 = sjVar.K();
                if (zF) {
                    objK4 = new ex() { // from class: id0
                        @Override // defpackage.ex
                        public final Object g(Object obj5) {
                            Object objM;
                            Object obj6;
                            float f3 = fJ;
                            gx0 gx0Var = (gx0) obj5;
                            g60.v(gx0Var, "$this$graphicsLayer");
                            if (Build.VERSION.SDK_INT >= 33) {
                                ld0 ld0Var2 = ld0Var;
                                if (!ld0Var2.i) {
                                    LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode = LiquidGlassThemeEngine$OpticalMode.e;
                                    LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode2 = ld0Var2.a;
                                    if (liquidGlassThemeEngine$OpticalMode2 != liquidGlassThemeEngine$OpticalMode) {
                                        gm0 gm0Var2 = gm0Var;
                                        if (((int) (((z50) gm0Var2.getValue()).a >> 32)) > 4 && ((int) (((z50) gm0Var2.getValue()).a & 4294967295L)) > 4) {
                                            float fM = vn0.m(z1.B(ld0Var2.c, 100.0f, 18.0f, 4.0f), 2.0f, 24.0f);
                                            RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fM, fM, Shader.TileMode.CLAMP);
                                            g60.u(renderEffectCreateBlurEffect, "createBlurEffect(...)");
                                            RenderEffect renderEffectD = renderEffectCreateBlurEffect;
                                            if (liquidGlassThemeEngine$OpticalMode2 == LiquidGlassThemeEngine$OpticalMode.d) {
                                                try {
                                                    w0.n();
                                                    RuntimeShader runtimeShaderC = w0.c(nd0.c);
                                                    runtimeShaderC.setFloatUniform("uSize", (int) (((z50) gm0Var2.getValue()).a >> 32), (int) (((z50) gm0Var2.getValue()).a & 4294967295L));
                                                    runtimeShaderC.setFloatUniform("uRadius", f3);
                                                    runtimeShaderC.setFloatUniform("uRefract", ((ld0Var2.d / 100.0f) * 9.5f) + 3.5f);
                                                    RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShaderC, "content");
                                                    g60.u(renderEffectCreateRuntimeShaderEffect, "createRuntimeShaderEffect(...)");
                                                    objM = RenderEffect.createChainEffect(renderEffectCreateRuntimeShaderEffect, renderEffectCreateBlurEffect);
                                                } catch (Throwable th) {
                                                    objM = k2.m(th);
                                                }
                                                if (fx0.a(objM) == null) {
                                                    obj6 = objM;
                                                } else {
                                                    nd0.a();
                                                    obj6 = renderEffectCreateBlurEffect;
                                                }
                                                renderEffectD = n00.d(obj6);
                                            }
                                            g60.s(renderEffectD);
                                            gx0Var.b(new k5(renderEffectD));
                                        }
                                    }
                                }
                            }
                            return ie1.a;
                        }
                    };
                    sjVar.d0(objK4);
                } else {
                    objK4 = new ex() { // from class: id0
                        @Override // defpackage.ex
                        public final Object g(Object obj5) {
                            Object objM;
                            Object obj6;
                            float f3 = fJ;
                            gx0 gx0Var = (gx0) obj5;
                            g60.v(gx0Var, "$this$graphicsLayer");
                            if (Build.VERSION.SDK_INT >= 33) {
                                ld0 ld0Var2 = ld0Var;
                                if (!ld0Var2.i) {
                                    LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode = LiquidGlassThemeEngine$OpticalMode.e;
                                    LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode2 = ld0Var2.a;
                                    if (liquidGlassThemeEngine$OpticalMode2 != liquidGlassThemeEngine$OpticalMode) {
                                        gm0 gm0Var2 = gm0Var;
                                        if (((int) (((z50) gm0Var2.getValue()).a >> 32)) > 4 && ((int) (((z50) gm0Var2.getValue()).a & 4294967295L)) > 4) {
                                            float fM = vn0.m(z1.B(ld0Var2.c, 100.0f, 18.0f, 4.0f), 2.0f, 24.0f);
                                            RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fM, fM, Shader.TileMode.CLAMP);
                                            g60.u(renderEffectCreateBlurEffect, "createBlurEffect(...)");
                                            RenderEffect renderEffectD = renderEffectCreateBlurEffect;
                                            if (liquidGlassThemeEngine$OpticalMode2 == LiquidGlassThemeEngine$OpticalMode.d) {
                                                try {
                                                    w0.n();
                                                    RuntimeShader runtimeShaderC = w0.c(nd0.c);
                                                    runtimeShaderC.setFloatUniform("uSize", (int) (((z50) gm0Var2.getValue()).a >> 32), (int) (((z50) gm0Var2.getValue()).a & 4294967295L));
                                                    runtimeShaderC.setFloatUniform("uRadius", f3);
                                                    runtimeShaderC.setFloatUniform("uRefract", ((ld0Var2.d / 100.0f) * 9.5f) + 3.5f);
                                                    RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShaderC, "content");
                                                    g60.u(renderEffectCreateRuntimeShaderEffect, "createRuntimeShaderEffect(...)");
                                                    objM = RenderEffect.createChainEffect(renderEffectCreateRuntimeShaderEffect, renderEffectCreateBlurEffect);
                                                } catch (Throwable th) {
                                                    objM = k2.m(th);
                                                }
                                                if (fx0.a(objM) == null) {
                                                    obj6 = objM;
                                                } else {
                                                    nd0.a();
                                                    obj6 = renderEffectCreateBlurEffect;
                                                }
                                                renderEffectD = n00.d(obj6);
                                            }
                                            g60.s(renderEffectD);
                                            gx0Var.b(new k5(renderEffectD));
                                        }
                                    }
                                }
                            }
                            return ie1.a;
                        }
                    };
                    sjVar.d0(objK4);
                }
                sjVar.p(false);
                pk0 pk0VarA5 = androidx.compose.ui.graphics.a.a((ex) objK4);
                sjVar.U(1810803977);
                objK5 = sjVar.K();
                if (objK5 == obj) {
                    objK5 = new jd0(gm0Var, 0);
                    sjVar.d0(objK5);
                }
                sjVar.p(false);
                pk0 pk0VarZ7 = g60.z(androidx.compose.ui.layout.a.d(pk0Var2, (ex) objK5), ny0Var);
                cj0 cj0VarE4 = aa.e(d2.e);
                i6 = sjVar.P;
                zr0 zr0VarM4 = sjVar.m();
                pk0 pk0VarZ8 = f60.z(sjVar, pk0VarZ7);
                lj.b.getClass();
                cxVar = kj.b;
                sjVar.X();
                if (sjVar.O) {
                    sjVar.l(cxVar);
                } else {
                    sjVar.g0();
                }
                wk0.H(sjVar, kj.e, cj0VarE4);
                wk0.H(sjVar, kj.d, zr0VarM4);
                u3Var = kj.f;
                if (sjVar.O) {
                    z1.s(i6, sjVar, i6, u3Var);
                } else {
                    z1.s(i6, sjVar, i6, u3Var);
                }
                wk0.H(sjVar, kj.c, pk0VarZ8);
                androidx.compose.foundation.layout.a aVar4 = androidx.compose.foundation.layout.a.a;
                if (Build.VERSION.SDK_INT >= 33) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                sjVar.U(744593754);
                boolean zG6 = sjVar.g(z7) | sjVar.g(z9);
                Object obj5 = ld0Var.a;
                zF2 = zG6 | sjVar.f(obj5);
                objK6 = sjVar.K();
                if (zF2) {
                    if (z9) {
                        objK6 = null;
                    } else {
                        objK6 = null;
                    }
                    sjVar.d0(objK6);
                } else {
                    if (z9) {
                        objK6 = null;
                    } else {
                        objK6 = null;
                    }
                    sjVar.d0(objK6);
                }
                taVar = (ta) objK6;
                sjVar.p(false);
                pk0 pk0VarB4 = androidx.compose.foundation.a.b(aVar4.b().h(pk0VarA5), jD, ny0Var);
                if (taVar != null) {
                    pk0VarA = androidx.compose.foundation.a.a(taVar, ny0Var);
                } else {
                    pk0VarA = mk0Var2;
                }
                aa.a(pk0VarB4.h(pk0VarA).h(new BorderModifierNodeElement((float) 0.85d, taVar5, ny0Var)), sjVar, 0);
                hxVar.e(aVar4, sjVar, Integer.valueOf(((i5 >> 9) & 112) | 6));
                sjVar.p(true);
                z3 = z8;
                pk0Var3 = pk0Var2;
                sgVar2 = null;
            } else {
                obj = w4Var;
            }
            if (z3) {
                z8 = z3;
                long j5 = m51.e;
                i5 = i9;
                mk0Var2 = mk0Var;
                objL = w4.l(mg.a0(new sg(sg.b(0.65f, j5)), new sg(sg.b(0.28f, j5))));
            } else {
                z8 = z3;
                i5 = i9;
                mk0Var2 = mk0Var;
                if (z7) {
                    objL = w4.l(mg.a0(new sg(sg.b(0.72f, sg.c)), new sg(sg.b(0.1f, sg.b))));
                } else {
                    long j6 = sg.c;
                    objL = w4.l(mg.a0(new sg(sg.b(0.24f, j6)), new sg(sg.b(0.05f, j6)), new sg(sg.b(0.12f, j6))));
                }
                sjVar.d0(objL);
                ta taVar6 = (ta) objL;
                sjVar.p(false);
                fJ = rnVar2.J(f2);
                sjVar.U(1810758697);
                zF = sjVar.f(ld0Var) | sjVar.c(fJ);
                objK4 = sjVar.K();
                if (zF) {
                    objK4 = new ex() { // from class: id0
                        @Override // defpackage.ex
                        public final Object g(Object obj6) {
                            Object objM;
                            Object obj7;
                            float f3 = fJ;
                            gx0 gx0Var = (gx0) obj6;
                            g60.v(gx0Var, "$this$graphicsLayer");
                            if (Build.VERSION.SDK_INT >= 33) {
                                ld0 ld0Var2 = ld0Var;
                                if (!ld0Var2.i) {
                                    LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode = LiquidGlassThemeEngine$OpticalMode.e;
                                    LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode2 = ld0Var2.a;
                                    if (liquidGlassThemeEngine$OpticalMode2 != liquidGlassThemeEngine$OpticalMode) {
                                        gm0 gm0Var2 = gm0Var;
                                        if (((int) (((z50) gm0Var2.getValue()).a >> 32)) > 4 && ((int) (((z50) gm0Var2.getValue()).a & 4294967295L)) > 4) {
                                            float fM = vn0.m(z1.B(ld0Var2.c, 100.0f, 18.0f, 4.0f), 2.0f, 24.0f);
                                            RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fM, fM, Shader.TileMode.CLAMP);
                                            g60.u(renderEffectCreateBlurEffect, "createBlurEffect(...)");
                                            RenderEffect renderEffectD = renderEffectCreateBlurEffect;
                                            if (liquidGlassThemeEngine$OpticalMode2 == LiquidGlassThemeEngine$OpticalMode.d) {
                                                try {
                                                    w0.n();
                                                    RuntimeShader runtimeShaderC = w0.c(nd0.c);
                                                    runtimeShaderC.setFloatUniform("uSize", (int) (((z50) gm0Var2.getValue()).a >> 32), (int) (((z50) gm0Var2.getValue()).a & 4294967295L));
                                                    runtimeShaderC.setFloatUniform("uRadius", f3);
                                                    runtimeShaderC.setFloatUniform("uRefract", ((ld0Var2.d / 100.0f) * 9.5f) + 3.5f);
                                                    RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShaderC, "content");
                                                    g60.u(renderEffectCreateRuntimeShaderEffect, "createRuntimeShaderEffect(...)");
                                                    objM = RenderEffect.createChainEffect(renderEffectCreateRuntimeShaderEffect, renderEffectCreateBlurEffect);
                                                } catch (Throwable th) {
                                                    objM = k2.m(th);
                                                }
                                                if (fx0.a(objM) == null) {
                                                    obj7 = objM;
                                                } else {
                                                    nd0.a();
                                                    obj7 = renderEffectCreateBlurEffect;
                                                }
                                                renderEffectD = n00.d(obj7);
                                            }
                                            g60.s(renderEffectD);
                                            gx0Var.b(new k5(renderEffectD));
                                        }
                                    }
                                }
                            }
                            return ie1.a;
                        }
                    };
                    sjVar.d0(objK4);
                } else {
                    objK4 = new ex() { // from class: id0
                        @Override // defpackage.ex
                        public final Object g(Object obj6) {
                            Object objM;
                            Object obj7;
                            float f3 = fJ;
                            gx0 gx0Var = (gx0) obj6;
                            g60.v(gx0Var, "$this$graphicsLayer");
                            if (Build.VERSION.SDK_INT >= 33) {
                                ld0 ld0Var2 = ld0Var;
                                if (!ld0Var2.i) {
                                    LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode = LiquidGlassThemeEngine$OpticalMode.e;
                                    LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode2 = ld0Var2.a;
                                    if (liquidGlassThemeEngine$OpticalMode2 != liquidGlassThemeEngine$OpticalMode) {
                                        gm0 gm0Var2 = gm0Var;
                                        if (((int) (((z50) gm0Var2.getValue()).a >> 32)) > 4 && ((int) (((z50) gm0Var2.getValue()).a & 4294967295L)) > 4) {
                                            float fM = vn0.m(z1.B(ld0Var2.c, 100.0f, 18.0f, 4.0f), 2.0f, 24.0f);
                                            RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fM, fM, Shader.TileMode.CLAMP);
                                            g60.u(renderEffectCreateBlurEffect, "createBlurEffect(...)");
                                            RenderEffect renderEffectD = renderEffectCreateBlurEffect;
                                            if (liquidGlassThemeEngine$OpticalMode2 == LiquidGlassThemeEngine$OpticalMode.d) {
                                                try {
                                                    w0.n();
                                                    RuntimeShader runtimeShaderC = w0.c(nd0.c);
                                                    runtimeShaderC.setFloatUniform("uSize", (int) (((z50) gm0Var2.getValue()).a >> 32), (int) (((z50) gm0Var2.getValue()).a & 4294967295L));
                                                    runtimeShaderC.setFloatUniform("uRadius", f3);
                                                    runtimeShaderC.setFloatUniform("uRefract", ((ld0Var2.d / 100.0f) * 9.5f) + 3.5f);
                                                    RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShaderC, "content");
                                                    g60.u(renderEffectCreateRuntimeShaderEffect, "createRuntimeShaderEffect(...)");
                                                    objM = RenderEffect.createChainEffect(renderEffectCreateRuntimeShaderEffect, renderEffectCreateBlurEffect);
                                                } catch (Throwable th) {
                                                    objM = k2.m(th);
                                                }
                                                if (fx0.a(objM) == null) {
                                                    obj7 = objM;
                                                } else {
                                                    nd0.a();
                                                    obj7 = renderEffectCreateBlurEffect;
                                                }
                                                renderEffectD = n00.d(obj7);
                                            }
                                            g60.s(renderEffectD);
                                            gx0Var.b(new k5(renderEffectD));
                                        }
                                    }
                                }
                            }
                            return ie1.a;
                        }
                    };
                    sjVar.d0(objK4);
                }
                sjVar.p(false);
                pk0 pk0VarA6 = androidx.compose.ui.graphics.a.a((ex) objK4);
                sjVar.U(1810803977);
                objK5 = sjVar.K();
                if (objK5 == obj) {
                    objK5 = new jd0(gm0Var, 0);
                    sjVar.d0(objK5);
                }
                sjVar.p(false);
                pk0 pk0VarZ9 = g60.z(androidx.compose.ui.layout.a.d(pk0Var2, (ex) objK5), ny0Var);
                cj0 cj0VarE5 = aa.e(d2.e);
                i6 = sjVar.P;
                zr0 zr0VarM5 = sjVar.m();
                pk0 pk0VarZ10 = f60.z(sjVar, pk0VarZ9);
                lj.b.getClass();
                cxVar = kj.b;
                sjVar.X();
                if (sjVar.O) {
                    sjVar.l(cxVar);
                } else {
                    sjVar.g0();
                }
                wk0.H(sjVar, kj.e, cj0VarE5);
                wk0.H(sjVar, kj.d, zr0VarM5);
                u3Var = kj.f;
                if (sjVar.O) {
                    z1.s(i6, sjVar, i6, u3Var);
                } else {
                    z1.s(i6, sjVar, i6, u3Var);
                }
                wk0.H(sjVar, kj.c, pk0VarZ10);
                androidx.compose.foundation.layout.a aVar5 = androidx.compose.foundation.layout.a.a;
                if (Build.VERSION.SDK_INT >= 33) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                sjVar.U(744593754);
                boolean zG7 = sjVar.g(z7) | sjVar.g(z9);
                Object obj6 = ld0Var.a;
                zF2 = zG7 | sjVar.f(obj6);
                objK6 = sjVar.K();
                if (zF2) {
                    if (z9) {
                        objK6 = null;
                    } else {
                        objK6 = null;
                    }
                    sjVar.d0(objK6);
                } else {
                    if (z9) {
                        objK6 = null;
                    } else {
                        objK6 = null;
                    }
                    sjVar.d0(objK6);
                }
                taVar = (ta) objK6;
                sjVar.p(false);
                pk0 pk0VarB5 = androidx.compose.foundation.a.b(aVar5.b().h(pk0VarA6), jD, ny0Var);
                if (taVar != null) {
                    pk0VarA = androidx.compose.foundation.a.a(taVar, ny0Var);
                } else {
                    pk0VarA = mk0Var2;
                }
                aa.a(pk0VarB5.h(pk0VarA).h(new BorderModifierNodeElement((float) 0.85d, taVar6, ny0Var)), sjVar, 0);
                hxVar.e(aVar5, sjVar, Integer.valueOf(((i5 >> 9) & 112) | 6));
                sjVar.p(true);
                z3 = z8;
                pk0Var3 = pk0Var2;
                sgVar2 = null;
            }
            sjVar.d0(objL);
            ta taVar7 = (ta) objL;
            sjVar.p(false);
            fJ = rnVar2.J(f2);
            sjVar.U(1810758697);
            zF = sjVar.f(ld0Var) | sjVar.c(fJ);
            objK4 = sjVar.K();
            if (zF) {
                objK4 = new ex() { // from class: id0
                    @Override // defpackage.ex
                    public final Object g(Object obj7) {
                        Object objM;
                        Object obj8;
                        float f3 = fJ;
                        gx0 gx0Var = (gx0) obj7;
                        g60.v(gx0Var, "$this$graphicsLayer");
                        if (Build.VERSION.SDK_INT >= 33) {
                            ld0 ld0Var2 = ld0Var;
                            if (!ld0Var2.i) {
                                LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode = LiquidGlassThemeEngine$OpticalMode.e;
                                LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode2 = ld0Var2.a;
                                if (liquidGlassThemeEngine$OpticalMode2 != liquidGlassThemeEngine$OpticalMode) {
                                    gm0 gm0Var2 = gm0Var;
                                    if (((int) (((z50) gm0Var2.getValue()).a >> 32)) > 4 && ((int) (((z50) gm0Var2.getValue()).a & 4294967295L)) > 4) {
                                        float fM = vn0.m(z1.B(ld0Var2.c, 100.0f, 18.0f, 4.0f), 2.0f, 24.0f);
                                        RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fM, fM, Shader.TileMode.CLAMP);
                                        g60.u(renderEffectCreateBlurEffect, "createBlurEffect(...)");
                                        RenderEffect renderEffectD = renderEffectCreateBlurEffect;
                                        if (liquidGlassThemeEngine$OpticalMode2 == LiquidGlassThemeEngine$OpticalMode.d) {
                                            try {
                                                w0.n();
                                                RuntimeShader runtimeShaderC = w0.c(nd0.c);
                                                runtimeShaderC.setFloatUniform("uSize", (int) (((z50) gm0Var2.getValue()).a >> 32), (int) (((z50) gm0Var2.getValue()).a & 4294967295L));
                                                runtimeShaderC.setFloatUniform("uRadius", f3);
                                                runtimeShaderC.setFloatUniform("uRefract", ((ld0Var2.d / 100.0f) * 9.5f) + 3.5f);
                                                RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShaderC, "content");
                                                g60.u(renderEffectCreateRuntimeShaderEffect, "createRuntimeShaderEffect(...)");
                                                objM = RenderEffect.createChainEffect(renderEffectCreateRuntimeShaderEffect, renderEffectCreateBlurEffect);
                                            } catch (Throwable th) {
                                                objM = k2.m(th);
                                            }
                                            if (fx0.a(objM) == null) {
                                                obj8 = objM;
                                            } else {
                                                nd0.a();
                                                obj8 = renderEffectCreateBlurEffect;
                                            }
                                            renderEffectD = n00.d(obj8);
                                        }
                                        g60.s(renderEffectD);
                                        gx0Var.b(new k5(renderEffectD));
                                    }
                                }
                            }
                        }
                        return ie1.a;
                    }
                };
                sjVar.d0(objK4);
            } else {
                objK4 = new ex() { // from class: id0
                    @Override // defpackage.ex
                    public final Object g(Object obj7) {
                        Object objM;
                        Object obj8;
                        float f3 = fJ;
                        gx0 gx0Var = (gx0) obj7;
                        g60.v(gx0Var, "$this$graphicsLayer");
                        if (Build.VERSION.SDK_INT >= 33) {
                            ld0 ld0Var2 = ld0Var;
                            if (!ld0Var2.i) {
                                LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode = LiquidGlassThemeEngine$OpticalMode.e;
                                LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode2 = ld0Var2.a;
                                if (liquidGlassThemeEngine$OpticalMode2 != liquidGlassThemeEngine$OpticalMode) {
                                    gm0 gm0Var2 = gm0Var;
                                    if (((int) (((z50) gm0Var2.getValue()).a >> 32)) > 4 && ((int) (((z50) gm0Var2.getValue()).a & 4294967295L)) > 4) {
                                        float fM = vn0.m(z1.B(ld0Var2.c, 100.0f, 18.0f, 4.0f), 2.0f, 24.0f);
                                        RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fM, fM, Shader.TileMode.CLAMP);
                                        g60.u(renderEffectCreateBlurEffect, "createBlurEffect(...)");
                                        RenderEffect renderEffectD = renderEffectCreateBlurEffect;
                                        if (liquidGlassThemeEngine$OpticalMode2 == LiquidGlassThemeEngine$OpticalMode.d) {
                                            try {
                                                w0.n();
                                                RuntimeShader runtimeShaderC = w0.c(nd0.c);
                                                runtimeShaderC.setFloatUniform("uSize", (int) (((z50) gm0Var2.getValue()).a >> 32), (int) (((z50) gm0Var2.getValue()).a & 4294967295L));
                                                runtimeShaderC.setFloatUniform("uRadius", f3);
                                                runtimeShaderC.setFloatUniform("uRefract", ((ld0Var2.d / 100.0f) * 9.5f) + 3.5f);
                                                RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShaderC, "content");
                                                g60.u(renderEffectCreateRuntimeShaderEffect, "createRuntimeShaderEffect(...)");
                                                objM = RenderEffect.createChainEffect(renderEffectCreateRuntimeShaderEffect, renderEffectCreateBlurEffect);
                                            } catch (Throwable th) {
                                                objM = k2.m(th);
                                            }
                                            if (fx0.a(objM) == null) {
                                                obj8 = objM;
                                            } else {
                                                nd0.a();
                                                obj8 = renderEffectCreateBlurEffect;
                                            }
                                            renderEffectD = n00.d(obj8);
                                        }
                                        g60.s(renderEffectD);
                                        gx0Var.b(new k5(renderEffectD));
                                    }
                                }
                            }
                        }
                        return ie1.a;
                    }
                };
                sjVar.d0(objK4);
            }
            sjVar.p(false);
            pk0 pk0VarA7 = androidx.compose.ui.graphics.a.a((ex) objK4);
            sjVar.U(1810803977);
            objK5 = sjVar.K();
            if (objK5 == obj) {
                objK5 = new jd0(gm0Var, 0);
                sjVar.d0(objK5);
            }
            sjVar.p(false);
            pk0 pk0VarZ11 = g60.z(androidx.compose.ui.layout.a.d(pk0Var2, (ex) objK5), ny0Var);
            cj0 cj0VarE6 = aa.e(d2.e);
            i6 = sjVar.P;
            zr0 zr0VarM6 = sjVar.m();
            pk0 pk0VarZ12 = f60.z(sjVar, pk0VarZ11);
            lj.b.getClass();
            cxVar = kj.b;
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(cxVar);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, kj.e, cj0VarE6);
            wk0.H(sjVar, kj.d, zr0VarM6);
            u3Var = kj.f;
            if (sjVar.O) {
                z1.s(i6, sjVar, i6, u3Var);
            } else {
                z1.s(i6, sjVar, i6, u3Var);
            }
            wk0.H(sjVar, kj.c, pk0VarZ12);
            androidx.compose.foundation.layout.a aVar6 = androidx.compose.foundation.layout.a.a;
            if (Build.VERSION.SDK_INT >= 33) {
                z9 = true;
            } else {
                z9 = true;
            }
            sjVar.U(744593754);
            boolean zG8 = sjVar.g(z7) | sjVar.g(z9);
            Object obj7 = ld0Var.a;
            zF2 = zG8 | sjVar.f(obj7);
            objK6 = sjVar.K();
            if (zF2) {
                if (z9) {
                    objK6 = null;
                } else {
                    objK6 = null;
                }
                sjVar.d0(objK6);
            } else {
                if (z9) {
                    objK6 = null;
                } else {
                    objK6 = null;
                }
                sjVar.d0(objK6);
            }
            taVar = (ta) objK6;
            sjVar.p(false);
            pk0 pk0VarB6 = androidx.compose.foundation.a.b(aVar6.b().h(pk0VarA7), jD, ny0Var);
            if (taVar != null) {
                pk0VarA = androidx.compose.foundation.a.a(taVar, ny0Var);
            } else {
                pk0VarA = mk0Var2;
            }
            aa.a(pk0VarB6.h(pk0VarA).h(new BorderModifierNodeElement((float) 0.85d, taVar7, ny0Var)), sjVar, 0);
            hxVar.e(aVar6, sjVar, Integer.valueOf(((i5 >> 9) & 112) | 6));
            sjVar.p(true);
            z3 = z8;
            pk0Var3 = pk0Var2;
            sgVar2 = null;
        } else {
            mk0Var = mk0.a;
            if (i8 != 0) {
                pk0Var2 = mk0Var;
            }
            if (i10 != 0) {
                z3 = false;
            }
            ld0Var = (ld0) sjVar.k(p51.b);
            rn rnVar3 = (rn) sjVar.k(dk.f);
            sjVar.U(1810711188);
            if ((i9 & 112) == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            objK = sjVar.K();
            w4Var = nj.a;
            if (z4) {
                objK = oy0.a(f2);
                sjVar.d0(objK);
            } else {
                objK = oy0.a(f2);
                sjVar.d0(objK);
            }
            ny0Var = (ny0) objK;
            sjVar.p(false);
            sjVar.U(1810713698);
            objK2 = sjVar.K();
            if (objK2 == w4Var) {
                objK2 = wk0.E(new z50(0L), d2.M);
                sjVar.d0(objK2);
            }
            gm0Var = (gm0) objK2;
            sjVar.p(false);
            if (z3) {
                jD = sg.b(0.22f, m51.e);
            } else if (ld0Var.h) {
                jD = wi0.e(3439329279L);
            } else {
                if (ld0Var.a == LiquidGlassThemeEngine$OpticalMode.e) {
                    jD = wi0.e(3642103320L);
                } else {
                    jD = wi0.d(1797004322);
                }
            }
            boolean z12 = ld0Var.h;
            sjVar.U(1810728804);
            boolean zG9 = sjVar.g(z12);
            if ((i9 & 7168) == 2048) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = zG9 | z5;
            objK3 = sjVar.K();
            z7 = ld0Var.h;
            if (z6) {
                obj = w4Var;
                if (objK3 != obj) {
                    z8 = z3;
                    objL = objK3;
                    i5 = i9;
                    mk0Var2 = mk0Var;
                    jD = jD;
                }
                ta taVar8 = (ta) objL;
                sjVar.p(false);
                fJ = rnVar3.J(f2);
                sjVar.U(1810758697);
                zF = sjVar.f(ld0Var) | sjVar.c(fJ);
                objK4 = sjVar.K();
                if (zF) {
                    objK4 = new ex() { // from class: id0
                        @Override // defpackage.ex
                        public final Object g(Object obj8) {
                            Object objM;
                            Object obj9;
                            float f3 = fJ;
                            gx0 gx0Var = (gx0) obj8;
                            g60.v(gx0Var, "$this$graphicsLayer");
                            if (Build.VERSION.SDK_INT >= 33) {
                                ld0 ld0Var2 = ld0Var;
                                if (!ld0Var2.i) {
                                    LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode = LiquidGlassThemeEngine$OpticalMode.e;
                                    LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode2 = ld0Var2.a;
                                    if (liquidGlassThemeEngine$OpticalMode2 != liquidGlassThemeEngine$OpticalMode) {
                                        gm0 gm0Var2 = gm0Var;
                                        if (((int) (((z50) gm0Var2.getValue()).a >> 32)) > 4 && ((int) (((z50) gm0Var2.getValue()).a & 4294967295L)) > 4) {
                                            float fM = vn0.m(z1.B(ld0Var2.c, 100.0f, 18.0f, 4.0f), 2.0f, 24.0f);
                                            RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fM, fM, Shader.TileMode.CLAMP);
                                            g60.u(renderEffectCreateBlurEffect, "createBlurEffect(...)");
                                            RenderEffect renderEffectD = renderEffectCreateBlurEffect;
                                            if (liquidGlassThemeEngine$OpticalMode2 == LiquidGlassThemeEngine$OpticalMode.d) {
                                                try {
                                                    w0.n();
                                                    RuntimeShader runtimeShaderC = w0.c(nd0.c);
                                                    runtimeShaderC.setFloatUniform("uSize", (int) (((z50) gm0Var2.getValue()).a >> 32), (int) (((z50) gm0Var2.getValue()).a & 4294967295L));
                                                    runtimeShaderC.setFloatUniform("uRadius", f3);
                                                    runtimeShaderC.setFloatUniform("uRefract", ((ld0Var2.d / 100.0f) * 9.5f) + 3.5f);
                                                    RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShaderC, "content");
                                                    g60.u(renderEffectCreateRuntimeShaderEffect, "createRuntimeShaderEffect(...)");
                                                    objM = RenderEffect.createChainEffect(renderEffectCreateRuntimeShaderEffect, renderEffectCreateBlurEffect);
                                                } catch (Throwable th) {
                                                    objM = k2.m(th);
                                                }
                                                if (fx0.a(objM) == null) {
                                                    obj9 = objM;
                                                } else {
                                                    nd0.a();
                                                    obj9 = renderEffectCreateBlurEffect;
                                                }
                                                renderEffectD = n00.d(obj9);
                                            }
                                            g60.s(renderEffectD);
                                            gx0Var.b(new k5(renderEffectD));
                                        }
                                    }
                                }
                            }
                            return ie1.a;
                        }
                    };
                    sjVar.d0(objK4);
                } else {
                    objK4 = new ex() { // from class: id0
                        @Override // defpackage.ex
                        public final Object g(Object obj8) {
                            Object objM;
                            Object obj9;
                            float f3 = fJ;
                            gx0 gx0Var = (gx0) obj8;
                            g60.v(gx0Var, "$this$graphicsLayer");
                            if (Build.VERSION.SDK_INT >= 33) {
                                ld0 ld0Var2 = ld0Var;
                                if (!ld0Var2.i) {
                                    LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode = LiquidGlassThemeEngine$OpticalMode.e;
                                    LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode2 = ld0Var2.a;
                                    if (liquidGlassThemeEngine$OpticalMode2 != liquidGlassThemeEngine$OpticalMode) {
                                        gm0 gm0Var2 = gm0Var;
                                        if (((int) (((z50) gm0Var2.getValue()).a >> 32)) > 4 && ((int) (((z50) gm0Var2.getValue()).a & 4294967295L)) > 4) {
                                            float fM = vn0.m(z1.B(ld0Var2.c, 100.0f, 18.0f, 4.0f), 2.0f, 24.0f);
                                            RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fM, fM, Shader.TileMode.CLAMP);
                                            g60.u(renderEffectCreateBlurEffect, "createBlurEffect(...)");
                                            RenderEffect renderEffectD = renderEffectCreateBlurEffect;
                                            if (liquidGlassThemeEngine$OpticalMode2 == LiquidGlassThemeEngine$OpticalMode.d) {
                                                try {
                                                    w0.n();
                                                    RuntimeShader runtimeShaderC = w0.c(nd0.c);
                                                    runtimeShaderC.setFloatUniform("uSize", (int) (((z50) gm0Var2.getValue()).a >> 32), (int) (((z50) gm0Var2.getValue()).a & 4294967295L));
                                                    runtimeShaderC.setFloatUniform("uRadius", f3);
                                                    runtimeShaderC.setFloatUniform("uRefract", ((ld0Var2.d / 100.0f) * 9.5f) + 3.5f);
                                                    RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShaderC, "content");
                                                    g60.u(renderEffectCreateRuntimeShaderEffect, "createRuntimeShaderEffect(...)");
                                                    objM = RenderEffect.createChainEffect(renderEffectCreateRuntimeShaderEffect, renderEffectCreateBlurEffect);
                                                } catch (Throwable th) {
                                                    objM = k2.m(th);
                                                }
                                                if (fx0.a(objM) == null) {
                                                    obj9 = objM;
                                                } else {
                                                    nd0.a();
                                                    obj9 = renderEffectCreateBlurEffect;
                                                }
                                                renderEffectD = n00.d(obj9);
                                            }
                                            g60.s(renderEffectD);
                                            gx0Var.b(new k5(renderEffectD));
                                        }
                                    }
                                }
                            }
                            return ie1.a;
                        }
                    };
                    sjVar.d0(objK4);
                }
                sjVar.p(false);
                pk0 pk0VarA8 = androidx.compose.ui.graphics.a.a((ex) objK4);
                sjVar.U(1810803977);
                objK5 = sjVar.K();
                if (objK5 == obj) {
                    objK5 = new jd0(gm0Var, 0);
                    sjVar.d0(objK5);
                }
                sjVar.p(false);
                pk0 pk0VarZ13 = g60.z(androidx.compose.ui.layout.a.d(pk0Var2, (ex) objK5), ny0Var);
                cj0 cj0VarE7 = aa.e(d2.e);
                i6 = sjVar.P;
                zr0 zr0VarM7 = sjVar.m();
                pk0 pk0VarZ14 = f60.z(sjVar, pk0VarZ13);
                lj.b.getClass();
                cxVar = kj.b;
                sjVar.X();
                if (sjVar.O) {
                    sjVar.l(cxVar);
                } else {
                    sjVar.g0();
                }
                wk0.H(sjVar, kj.e, cj0VarE7);
                wk0.H(sjVar, kj.d, zr0VarM7);
                u3Var = kj.f;
                if (sjVar.O) {
                    z1.s(i6, sjVar, i6, u3Var);
                } else {
                    z1.s(i6, sjVar, i6, u3Var);
                }
                wk0.H(sjVar, kj.c, pk0VarZ14);
                androidx.compose.foundation.layout.a aVar7 = androidx.compose.foundation.layout.a.a;
                if (Build.VERSION.SDK_INT >= 33) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                sjVar.U(744593754);
                boolean zG10 = sjVar.g(z7) | sjVar.g(z9);
                Object obj8 = ld0Var.a;
                zF2 = zG10 | sjVar.f(obj8);
                objK6 = sjVar.K();
                if (zF2) {
                    if (z9) {
                        objK6 = null;
                    } else {
                        objK6 = null;
                    }
                    sjVar.d0(objK6);
                } else {
                    if (z9) {
                        objK6 = null;
                    } else {
                        objK6 = null;
                    }
                    sjVar.d0(objK6);
                }
                taVar = (ta) objK6;
                sjVar.p(false);
                pk0 pk0VarB7 = androidx.compose.foundation.a.b(aVar7.b().h(pk0VarA8), jD, ny0Var);
                if (taVar != null) {
                    pk0VarA = androidx.compose.foundation.a.a(taVar, ny0Var);
                } else {
                    pk0VarA = mk0Var2;
                }
                aa.a(pk0VarB7.h(pk0VarA).h(new BorderModifierNodeElement((float) 0.85d, taVar8, ny0Var)), sjVar, 0);
                hxVar.e(aVar7, sjVar, Integer.valueOf(((i5 >> 9) & 112) | 6));
                sjVar.p(true);
                z3 = z8;
                pk0Var3 = pk0Var2;
                sgVar2 = null;
            } else {
                obj = w4Var;
            }
            if (z3) {
                z8 = z3;
                long j7 = m51.e;
                i5 = i9;
                mk0Var2 = mk0Var;
                objL = w4.l(mg.a0(new sg(sg.b(0.65f, j7)), new sg(sg.b(0.28f, j7))));
            } else {
                z8 = z3;
                i5 = i9;
                mk0Var2 = mk0Var;
                if (z7) {
                    objL = w4.l(mg.a0(new sg(sg.b(0.72f, sg.c)), new sg(sg.b(0.1f, sg.b))));
                } else {
                    long j8 = sg.c;
                    objL = w4.l(mg.a0(new sg(sg.b(0.24f, j8)), new sg(sg.b(0.05f, j8)), new sg(sg.b(0.12f, j8))));
                }
                sjVar.d0(objL);
                ta taVar9 = (ta) objL;
                sjVar.p(false);
                fJ = rnVar3.J(f2);
                sjVar.U(1810758697);
                zF = sjVar.f(ld0Var) | sjVar.c(fJ);
                objK4 = sjVar.K();
                if (zF) {
                    objK4 = new ex() { // from class: id0
                        @Override // defpackage.ex
                        public final Object g(Object obj9) {
                            Object objM;
                            Object obj10;
                            float f3 = fJ;
                            gx0 gx0Var = (gx0) obj9;
                            g60.v(gx0Var, "$this$graphicsLayer");
                            if (Build.VERSION.SDK_INT >= 33) {
                                ld0 ld0Var2 = ld0Var;
                                if (!ld0Var2.i) {
                                    LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode = LiquidGlassThemeEngine$OpticalMode.e;
                                    LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode2 = ld0Var2.a;
                                    if (liquidGlassThemeEngine$OpticalMode2 != liquidGlassThemeEngine$OpticalMode) {
                                        gm0 gm0Var2 = gm0Var;
                                        if (((int) (((z50) gm0Var2.getValue()).a >> 32)) > 4 && ((int) (((z50) gm0Var2.getValue()).a & 4294967295L)) > 4) {
                                            float fM = vn0.m(z1.B(ld0Var2.c, 100.0f, 18.0f, 4.0f), 2.0f, 24.0f);
                                            RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fM, fM, Shader.TileMode.CLAMP);
                                            g60.u(renderEffectCreateBlurEffect, "createBlurEffect(...)");
                                            RenderEffect renderEffectD = renderEffectCreateBlurEffect;
                                            if (liquidGlassThemeEngine$OpticalMode2 == LiquidGlassThemeEngine$OpticalMode.d) {
                                                try {
                                                    w0.n();
                                                    RuntimeShader runtimeShaderC = w0.c(nd0.c);
                                                    runtimeShaderC.setFloatUniform("uSize", (int) (((z50) gm0Var2.getValue()).a >> 32), (int) (((z50) gm0Var2.getValue()).a & 4294967295L));
                                                    runtimeShaderC.setFloatUniform("uRadius", f3);
                                                    runtimeShaderC.setFloatUniform("uRefract", ((ld0Var2.d / 100.0f) * 9.5f) + 3.5f);
                                                    RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShaderC, "content");
                                                    g60.u(renderEffectCreateRuntimeShaderEffect, "createRuntimeShaderEffect(...)");
                                                    objM = RenderEffect.createChainEffect(renderEffectCreateRuntimeShaderEffect, renderEffectCreateBlurEffect);
                                                } catch (Throwable th) {
                                                    objM = k2.m(th);
                                                }
                                                if (fx0.a(objM) == null) {
                                                    obj10 = objM;
                                                } else {
                                                    nd0.a();
                                                    obj10 = renderEffectCreateBlurEffect;
                                                }
                                                renderEffectD = n00.d(obj10);
                                            }
                                            g60.s(renderEffectD);
                                            gx0Var.b(new k5(renderEffectD));
                                        }
                                    }
                                }
                            }
                            return ie1.a;
                        }
                    };
                    sjVar.d0(objK4);
                } else {
                    objK4 = new ex() { // from class: id0
                        @Override // defpackage.ex
                        public final Object g(Object obj9) {
                            Object objM;
                            Object obj10;
                            float f3 = fJ;
                            gx0 gx0Var = (gx0) obj9;
                            g60.v(gx0Var, "$this$graphicsLayer");
                            if (Build.VERSION.SDK_INT >= 33) {
                                ld0 ld0Var2 = ld0Var;
                                if (!ld0Var2.i) {
                                    LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode = LiquidGlassThemeEngine$OpticalMode.e;
                                    LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode2 = ld0Var2.a;
                                    if (liquidGlassThemeEngine$OpticalMode2 != liquidGlassThemeEngine$OpticalMode) {
                                        gm0 gm0Var2 = gm0Var;
                                        if (((int) (((z50) gm0Var2.getValue()).a >> 32)) > 4 && ((int) (((z50) gm0Var2.getValue()).a & 4294967295L)) > 4) {
                                            float fM = vn0.m(z1.B(ld0Var2.c, 100.0f, 18.0f, 4.0f), 2.0f, 24.0f);
                                            RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fM, fM, Shader.TileMode.CLAMP);
                                            g60.u(renderEffectCreateBlurEffect, "createBlurEffect(...)");
                                            RenderEffect renderEffectD = renderEffectCreateBlurEffect;
                                            if (liquidGlassThemeEngine$OpticalMode2 == LiquidGlassThemeEngine$OpticalMode.d) {
                                                try {
                                                    w0.n();
                                                    RuntimeShader runtimeShaderC = w0.c(nd0.c);
                                                    runtimeShaderC.setFloatUniform("uSize", (int) (((z50) gm0Var2.getValue()).a >> 32), (int) (((z50) gm0Var2.getValue()).a & 4294967295L));
                                                    runtimeShaderC.setFloatUniform("uRadius", f3);
                                                    runtimeShaderC.setFloatUniform("uRefract", ((ld0Var2.d / 100.0f) * 9.5f) + 3.5f);
                                                    RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShaderC, "content");
                                                    g60.u(renderEffectCreateRuntimeShaderEffect, "createRuntimeShaderEffect(...)");
                                                    objM = RenderEffect.createChainEffect(renderEffectCreateRuntimeShaderEffect, renderEffectCreateBlurEffect);
                                                } catch (Throwable th) {
                                                    objM = k2.m(th);
                                                }
                                                if (fx0.a(objM) == null) {
                                                    obj10 = objM;
                                                } else {
                                                    nd0.a();
                                                    obj10 = renderEffectCreateBlurEffect;
                                                }
                                                renderEffectD = n00.d(obj10);
                                            }
                                            g60.s(renderEffectD);
                                            gx0Var.b(new k5(renderEffectD));
                                        }
                                    }
                                }
                            }
                            return ie1.a;
                        }
                    };
                    sjVar.d0(objK4);
                }
                sjVar.p(false);
                pk0 pk0VarA9 = androidx.compose.ui.graphics.a.a((ex) objK4);
                sjVar.U(1810803977);
                objK5 = sjVar.K();
                if (objK5 == obj) {
                    objK5 = new jd0(gm0Var, 0);
                    sjVar.d0(objK5);
                }
                sjVar.p(false);
                pk0 pk0VarZ15 = g60.z(androidx.compose.ui.layout.a.d(pk0Var2, (ex) objK5), ny0Var);
                cj0 cj0VarE8 = aa.e(d2.e);
                i6 = sjVar.P;
                zr0 zr0VarM8 = sjVar.m();
                pk0 pk0VarZ16 = f60.z(sjVar, pk0VarZ15);
                lj.b.getClass();
                cxVar = kj.b;
                sjVar.X();
                if (sjVar.O) {
                    sjVar.l(cxVar);
                } else {
                    sjVar.g0();
                }
                wk0.H(sjVar, kj.e, cj0VarE8);
                wk0.H(sjVar, kj.d, zr0VarM8);
                u3Var = kj.f;
                if (sjVar.O) {
                    z1.s(i6, sjVar, i6, u3Var);
                } else {
                    z1.s(i6, sjVar, i6, u3Var);
                }
                wk0.H(sjVar, kj.c, pk0VarZ16);
                androidx.compose.foundation.layout.a aVar8 = androidx.compose.foundation.layout.a.a;
                if (Build.VERSION.SDK_INT >= 33) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                sjVar.U(744593754);
                boolean zG11 = sjVar.g(z7) | sjVar.g(z9);
                Object obj9 = ld0Var.a;
                zF2 = zG11 | sjVar.f(obj9);
                objK6 = sjVar.K();
                if (zF2) {
                    if (z9) {
                        objK6 = null;
                    } else {
                        objK6 = null;
                    }
                    sjVar.d0(objK6);
                } else {
                    if (z9) {
                        objK6 = null;
                    } else {
                        objK6 = null;
                    }
                    sjVar.d0(objK6);
                }
                taVar = (ta) objK6;
                sjVar.p(false);
                pk0 pk0VarB8 = androidx.compose.foundation.a.b(aVar8.b().h(pk0VarA9), jD, ny0Var);
                if (taVar != null) {
                    pk0VarA = androidx.compose.foundation.a.a(taVar, ny0Var);
                } else {
                    pk0VarA = mk0Var2;
                }
                aa.a(pk0VarB8.h(pk0VarA).h(new BorderModifierNodeElement((float) 0.85d, taVar9, ny0Var)), sjVar, 0);
                hxVar.e(aVar8, sjVar, Integer.valueOf(((i5 >> 9) & 112) | 6));
                sjVar.p(true);
                z3 = z8;
                pk0Var3 = pk0Var2;
                sgVar2 = null;
            }
            sjVar.d0(objL);
            ta taVar10 = (ta) objL;
            sjVar.p(false);
            fJ = rnVar3.J(f2);
            sjVar.U(1810758697);
            zF = sjVar.f(ld0Var) | sjVar.c(fJ);
            objK4 = sjVar.K();
            if (zF) {
                objK4 = new ex() { // from class: id0
                    @Override // defpackage.ex
                    public final Object g(Object obj10) {
                        Object objM;
                        Object obj11;
                        float f3 = fJ;
                        gx0 gx0Var = (gx0) obj10;
                        g60.v(gx0Var, "$this$graphicsLayer");
                        if (Build.VERSION.SDK_INT >= 33) {
                            ld0 ld0Var2 = ld0Var;
                            if (!ld0Var2.i) {
                                LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode = LiquidGlassThemeEngine$OpticalMode.e;
                                LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode2 = ld0Var2.a;
                                if (liquidGlassThemeEngine$OpticalMode2 != liquidGlassThemeEngine$OpticalMode) {
                                    gm0 gm0Var2 = gm0Var;
                                    if (((int) (((z50) gm0Var2.getValue()).a >> 32)) > 4 && ((int) (((z50) gm0Var2.getValue()).a & 4294967295L)) > 4) {
                                        float fM = vn0.m(z1.B(ld0Var2.c, 100.0f, 18.0f, 4.0f), 2.0f, 24.0f);
                                        RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fM, fM, Shader.TileMode.CLAMP);
                                        g60.u(renderEffectCreateBlurEffect, "createBlurEffect(...)");
                                        RenderEffect renderEffectD = renderEffectCreateBlurEffect;
                                        if (liquidGlassThemeEngine$OpticalMode2 == LiquidGlassThemeEngine$OpticalMode.d) {
                                            try {
                                                w0.n();
                                                RuntimeShader runtimeShaderC = w0.c(nd0.c);
                                                runtimeShaderC.setFloatUniform("uSize", (int) (((z50) gm0Var2.getValue()).a >> 32), (int) (((z50) gm0Var2.getValue()).a & 4294967295L));
                                                runtimeShaderC.setFloatUniform("uRadius", f3);
                                                runtimeShaderC.setFloatUniform("uRefract", ((ld0Var2.d / 100.0f) * 9.5f) + 3.5f);
                                                RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShaderC, "content");
                                                g60.u(renderEffectCreateRuntimeShaderEffect, "createRuntimeShaderEffect(...)");
                                                objM = RenderEffect.createChainEffect(renderEffectCreateRuntimeShaderEffect, renderEffectCreateBlurEffect);
                                            } catch (Throwable th) {
                                                objM = k2.m(th);
                                            }
                                            if (fx0.a(objM) == null) {
                                                obj11 = objM;
                                            } else {
                                                nd0.a();
                                                obj11 = renderEffectCreateBlurEffect;
                                            }
                                            renderEffectD = n00.d(obj11);
                                        }
                                        g60.s(renderEffectD);
                                        gx0Var.b(new k5(renderEffectD));
                                    }
                                }
                            }
                        }
                        return ie1.a;
                    }
                };
                sjVar.d0(objK4);
            } else {
                objK4 = new ex() { // from class: id0
                    @Override // defpackage.ex
                    public final Object g(Object obj10) {
                        Object objM;
                        Object obj11;
                        float f3 = fJ;
                        gx0 gx0Var = (gx0) obj10;
                        g60.v(gx0Var, "$this$graphicsLayer");
                        if (Build.VERSION.SDK_INT >= 33) {
                            ld0 ld0Var2 = ld0Var;
                            if (!ld0Var2.i) {
                                LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode = LiquidGlassThemeEngine$OpticalMode.e;
                                LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode2 = ld0Var2.a;
                                if (liquidGlassThemeEngine$OpticalMode2 != liquidGlassThemeEngine$OpticalMode) {
                                    gm0 gm0Var2 = gm0Var;
                                    if (((int) (((z50) gm0Var2.getValue()).a >> 32)) > 4 && ((int) (((z50) gm0Var2.getValue()).a & 4294967295L)) > 4) {
                                        float fM = vn0.m(z1.B(ld0Var2.c, 100.0f, 18.0f, 4.0f), 2.0f, 24.0f);
                                        RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fM, fM, Shader.TileMode.CLAMP);
                                        g60.u(renderEffectCreateBlurEffect, "createBlurEffect(...)");
                                        RenderEffect renderEffectD = renderEffectCreateBlurEffect;
                                        if (liquidGlassThemeEngine$OpticalMode2 == LiquidGlassThemeEngine$OpticalMode.d) {
                                            try {
                                                w0.n();
                                                RuntimeShader runtimeShaderC = w0.c(nd0.c);
                                                runtimeShaderC.setFloatUniform("uSize", (int) (((z50) gm0Var2.getValue()).a >> 32), (int) (((z50) gm0Var2.getValue()).a & 4294967295L));
                                                runtimeShaderC.setFloatUniform("uRadius", f3);
                                                runtimeShaderC.setFloatUniform("uRefract", ((ld0Var2.d / 100.0f) * 9.5f) + 3.5f);
                                                RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShaderC, "content");
                                                g60.u(renderEffectCreateRuntimeShaderEffect, "createRuntimeShaderEffect(...)");
                                                objM = RenderEffect.createChainEffect(renderEffectCreateRuntimeShaderEffect, renderEffectCreateBlurEffect);
                                            } catch (Throwable th) {
                                                objM = k2.m(th);
                                            }
                                            if (fx0.a(objM) == null) {
                                                obj11 = objM;
                                            } else {
                                                nd0.a();
                                                obj11 = renderEffectCreateBlurEffect;
                                            }
                                            renderEffectD = n00.d(obj11);
                                        }
                                        g60.s(renderEffectD);
                                        gx0Var.b(new k5(renderEffectD));
                                    }
                                }
                            }
                        }
                        return ie1.a;
                    }
                };
                sjVar.d0(objK4);
            }
            sjVar.p(false);
            pk0 pk0VarA10 = androidx.compose.ui.graphics.a.a((ex) objK4);
            sjVar.U(1810803977);
            objK5 = sjVar.K();
            if (objK5 == obj) {
                objK5 = new jd0(gm0Var, 0);
                sjVar.d0(objK5);
            }
            sjVar.p(false);
            pk0 pk0VarZ17 = g60.z(androidx.compose.ui.layout.a.d(pk0Var2, (ex) objK5), ny0Var);
            cj0 cj0VarE9 = aa.e(d2.e);
            i6 = sjVar.P;
            zr0 zr0VarM9 = sjVar.m();
            pk0 pk0VarZ18 = f60.z(sjVar, pk0VarZ17);
            lj.b.getClass();
            cxVar = kj.b;
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(cxVar);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, kj.e, cj0VarE9);
            wk0.H(sjVar, kj.d, zr0VarM9);
            u3Var = kj.f;
            if (sjVar.O) {
                z1.s(i6, sjVar, i6, u3Var);
            } else {
                z1.s(i6, sjVar, i6, u3Var);
            }
            wk0.H(sjVar, kj.c, pk0VarZ18);
            androidx.compose.foundation.layout.a aVar9 = androidx.compose.foundation.layout.a.a;
            if (Build.VERSION.SDK_INT >= 33) {
                z9 = true;
            } else {
                z9 = true;
            }
            sjVar.U(744593754);
            boolean zG12 = sjVar.g(z7) | sjVar.g(z9);
            Object obj10 = ld0Var.a;
            zF2 = zG12 | sjVar.f(obj10);
            objK6 = sjVar.K();
            if (zF2) {
                if (z9) {
                    objK6 = null;
                } else {
                    objK6 = null;
                }
                sjVar.d0(objK6);
            } else {
                if (z9) {
                    objK6 = null;
                } else {
                    objK6 = null;
                }
                sjVar.d0(objK6);
            }
            taVar = (ta) objK6;
            sjVar.p(false);
            pk0 pk0VarB9 = androidx.compose.foundation.a.b(aVar9.b().h(pk0VarA10), jD, ny0Var);
            if (taVar != null) {
                pk0VarA = androidx.compose.foundation.a.a(taVar, ny0Var);
            } else {
                pk0VarA = mk0Var2;
            }
            aa.a(pk0VarB9.h(pk0VarA).h(new BorderModifierNodeElement((float) 0.85d, taVar10, ny0Var)), sjVar, 0);
            hxVar.e(aVar9, sjVar, Integer.valueOf(((i5 >> 9) & 112) | 6));
            sjVar.p(true);
            z3 = z8;
            pk0Var3 = pk0Var2;
            sgVar2 = null;
        }
        iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new gx() { // from class: kd0
                @Override // defpackage.gx
                public final Object f(Object obj11, Object obj12) {
                    ((Integer) obj12).getClass();
                    int iO = eo0.o(i2 | 1);
                    hx hxVar2 = hxVar;
                    hm.e(pk0Var3, f2, sgVar2, z3, hxVar2, (sj) obj11, iO, i3);
                    return ie1.a;
                }
            };
        }
    }

    public static String e0() {
        return new SimpleDateFormat("HH:mm:ss.SSS", Locale.US).format(new Date());
    }

    public static final int f(int i2, lm0 lm0Var) {
        int i3 = lm0Var.f - 1;
        int i4 = 0;
        while (i4 < i3) {
            int i5 = ((i3 - i4) / 2) + i4;
            Object[] objArr = lm0Var.d;
            int i6 = ((d60) objArr[i5]).a;
            if (i6 != i2) {
                if (i6 < i2) {
                    i4 = i5 + 1;
                    if (i2 < ((d60) objArr[i4]).a) {
                    }
                } else {
                    i3 = i5 - 1;
                }
            }
            return i5;
        }
        return i4;
    }

    /* JADX WARN: Code duplicated, block: B:98:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void f0(Context context, File file) {
        File externalFilesDir;
        if (context == null || file == null || !file.exists()) {
            return;
        }
        String name = file.getName();
        try {
            if (Build.VERSION.SDK_INT < 29) {
                File file2 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "SmoothCam Log");
                if (!file2.exists() && !file2.mkdirs() && (externalFilesDir = context.getExternalFilesDir("SmoothCam Log")) != null) {
                    file2 = externalFilesDir;
                }
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                File file3 = new File(file2, name);
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file3, false);
                    try {
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int i2 = fileInputStream.read(bArr);
                            if (i2 <= 0) {
                                fileOutputStream.flush();
                                fileOutputStream.close();
                                fileInputStream.close();
                                return;
                            }
                            fileOutputStream.write(bArr, 0, i2);
                            try {
                                fileInputStream.close();
                            } catch (Throwable th) {
                                th.addSuppressed(th);
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    fileInputStream.close();
                    throw th4;
                }
            }
            ContentResolver contentResolver = context.getContentResolver();
            Uri uri = MediaStore.Downloads.EXTERNAL_CONTENT_URI;
            Uri uriInsert = null;
            try {
                Cursor cursorQuery = contentResolver.query(uri, new String[]{"_id"}, "_display_name=? AND relative_path LIKE ?", new String[]{name, "%SmoothCam Log%"}, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            uriInsert = ContentUris.withAppendedId(uri, cursorQuery.getLong(0));
                        }
                    } catch (Throwable th5) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                        throw th5;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable unused) {
            }
            if (uriInsert == null) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("_display_name", name);
                contentValues.put("mime_type", "text/plain");
                contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS + "/SmoothCam Log");
                uriInsert = contentResolver.insert(uri, contentValues);
            }
            if (uriInsert != null) {
                OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert, "wt");
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(file);
                    if (outputStreamOpenOutputStream != null) {
                        try {
                            byte[] bArr2 = new byte[8192];
                            while (true) {
                                int i3 = fileInputStream2.read(bArr2);
                                if (i3 <= 0) {
                                    break;
                                } else {
                                    outputStreamOpenOutputStream.write(bArr2, 0, i3);
                                }
                                if (outputStreamOpenOutputStream != null) {
                                    try {
                                        outputStreamOpenOutputStream.close();
                                    } catch (Throwable th7) {
                                        th.addSuppressed(th7);
                                    }
                                }
                                throw th;
                            }
                            outputStreamOpenOutputStream.flush();
                        } catch (Throwable th8) {
                            try {
                                fileInputStream2.close();
                            } catch (Throwable th9) {
                                th8.addSuppressed(th9);
                            }
                            throw th8;
                        }
                    }
                    fileInputStream2.close();
                    if (outputStreamOpenOutputStream != null) {
                        outputStreamOpenOutputStream.close();
                    }
                } catch (Throwable th10) {
                    if (outputStreamOpenOutputStream != null) {
                        outputStreamOpenOutputStream.close();
                    }
                    throw th10;
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public static final int g(he0 he0Var, z30 z30Var) {
        he0 he0VarA0 = he0Var.a0();
        if (he0VarA0 == null) {
            g60.Z("Child of " + he0Var + " cannot be null when calculating alignment line");
            throw null;
        }
        if (he0Var.h0().a().containsKey(z30Var)) {
            Integer num = (Integer) he0Var.h0().a().get(z30Var);
            if (num != null) {
                return num.intValue();
            }
            return Integer.MIN_VALUE;
        }
        int iZ = he0VarA0.Z(z30Var);
        if (iZ == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        he0VarA0.j = true;
        he0Var.k = true;
        he0Var.o0();
        he0VarA0.j = false;
        he0Var.k = false;
        return iZ + ((int) (z30Var instanceof z30 ? he0VarA0.m0() & 4294967295L : he0VarA0.m0() >> 32));
    }

    public static final String g0(hl hlVar) {
        Object objM;
        if (hlVar instanceof io) {
            return ((io) hlVar).toString();
        }
        try {
            objM = hlVar + '@' + M(hlVar);
        } catch (Throwable th) {
            objM = k2.m(th);
        }
        if (fx0.a(objM) != null) {
            objM = hlVar.getClass().getName() + '@' + M(hlVar);
        }
        return (String) objM;
    }

    public static final boolean h(hp hpVar, long j2) {
        if (!hpVar.d.p) {
            return false;
        }
        e50 e50Var = (e50) g60.U(hpVar).B.c;
        if (!e50Var.L.p) {
            return false;
        }
        long j3 = e50Var.f;
        long jW = e50Var.w(0L);
        float fD = io0.d(jW);
        float fE = io0.e(jW);
        float f2 = ((int) (j3 >> 32)) + fD;
        float f3 = ((int) (j3 & 4294967295L)) + fE;
        float fD2 = io0.d(j2);
        if (fD > fD2 || fD2 > f2) {
            return false;
        }
        float fE2 = io0.e(j2);
        return fE <= fE2 && fE2 <= f3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0028, code lost:
    
        r3 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void h0(android.content.Context r11) {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hm.h0(android.content.Context):void");
    }

    public static final void i(ViewFactoryHolder viewFactoryHolder, l80 l80Var) {
        long jW = ((e50) l80Var.B.c).w(0L);
        int iRound = Math.round(io0.d(jW));
        int iRound2 = Math.round(io0.e(jW));
        viewFactoryHolder.layout(iRound, iRound2, viewFactoryHolder.getMeasuredWidth() + iRound, viewFactoryHolder.getMeasuredHeight() + iRound2);
    }

    public static void i0(String str, String str2, String str3) {
        Handler handler = q;
        if (handler == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(e0());
        sb.append(" [");
        sb.append(str);
        sb.append("/");
        sb.append(str2);
        handler.post(new x1(27, z1.p(sb, "] ", str3)));
    }

    public static final int j(int i2) {
        if (i2 < 8191) {
            return 262142;
        }
        if (i2 < 32767) {
            return 65534;
        }
        if (i2 < 65535) {
            return 32766;
        }
        if (i2 < 262143) {
            return 8190;
        }
        throw new IllegalArgumentException(z1.m("Can't represent a size of ", i2, " in Constraints"));
    }

    public static void j0(String str) {
        BufferedWriter bufferedWriter = t;
        if (bufferedWriter == null || str == null || u >= 5242880) {
            return;
        }
        try {
            bufferedWriter.write(str);
            t.newLine();
            u = ((long) str.length()) + 1 + u;
        } catch (Throwable unused) {
        }
    }

    public static final void k(ArrayList arrayList, int i2, int i3) {
        int iH = H(i2, arrayList);
        if (iH < 0) {
            iH = -(iH + 1);
        }
        while (iH < arrayList.size() && ((n60) arrayList.get(iH)).b < i3) {
            arrayList.remove(iH);
        }
    }

    public static yg l(yg ygVar) {
        yg1 yg1Var = j;
        v1 v1Var = v1.c;
        if (!vg.a(ygVar.b, vg.a)) {
            return ygVar;
        }
        lx0 lx0Var = (lx0) ygVar;
        yg1 yg1Var2 = lx0Var.d;
        if (u(yg1Var2, yg1Var)) {
            return ygVar;
        }
        return new lx0(lx0Var.a, lx0Var.h, yg1Var, T(t(v1Var.b, yg1Var2.a(), yg1Var.a()), lx0Var.i), lx0Var.k, lx0Var.n, lx0Var.e, lx0Var.f, lx0Var.g, -1);
    }

    public static void m(Throwable th, Throwable th2) {
        g60.v(th, "<this>");
        g60.v(th2, "exception");
        if (th != th2) {
            Integer num = q60.a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = zs0.a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static final void n(i8 i8Var, int i2) {
        g60.v(i8Var, "<this>");
        i8Var.d = new int[i2];
        i8Var.e = new Object[i2];
    }

    public static final boolean o(Object obj, Object obj2) {
        return obj.getClass() == obj2.getClass();
    }

    public static final int p(int i2) {
        if (i2 < 8191) {
            return 13;
        }
        if (i2 < 32767) {
            return 15;
        }
        if (i2 < 65535) {
            return 16;
        }
        return i2 < 262143 ? 18 : 255;
    }

    public static final boolean q(Object obj) {
        if (obj instanceof b61) {
            b61 b61Var = (b61) obj;
            if (b61Var.d() != d2.G && b61Var.d() != d2.M && b61Var.d() != d2.K) {
                return false;
            }
            Object value = b61Var.getValue();
            if (value == null) {
                return true;
            }
            return q(value);
        }
        if ((obj instanceof kx) && (obj instanceof Serializable)) {
            return false;
        }
        Class[] clsArr = h;
        for (int i2 = 0; i2 < 7; i2++) {
            if (clsArr[i2].isInstance(obj)) {
                return true;
            }
        }
        return false;
    }

    public static void r(boolean z2) {
        Process processStart = null;
        try {
            processStart = new ProcessBuilder("logcat", "-d", "-v", "threadtime", "--pid=" + Process.myPid()).redirectErrorStream(true).start();
            ArrayList arrayList = new ArrayList();
            String str = z;
            boolean z3 = str == null || str.isEmpty();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream(), StandardCharsets.UTF_8));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (!line.startsWith("---------")) {
                        if (z3) {
                            arrayList.add(line);
                            str = line;
                        } else if (line.equals(z)) {
                            z3 = true;
                        }
                    }
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            bufferedReader.close();
            if (!z3 && !arrayList.isEmpty()) {
                str = (String) arrayList.get(arrayList.size() - 1);
            }
            z = str;
            if (!arrayList.isEmpty()) {
                synchronized (o) {
                    try {
                        if (w || z2) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                j0("[LOGCAT] " + ((String) it.next()));
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        } catch (Throwable unused) {
            if (processStart == null) {
                return;
            }
        }
        try {
            processStart.destroy();
        } catch (Throwable unused2) {
        }
    }

    public static final void s(long j2, Orientation orientation) {
        if (orientation == Orientation.d) {
            if (rk.g(j2) == Integer.MAX_VALUE) {
                throw new IllegalStateException("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
            }
        } else if (rk.h(j2) == Integer.MAX_VALUE) {
            throw new IllegalStateException("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        }
    }

    public static final float[] t(float[] fArr, float[] fArr2, float[] fArr3) {
        V(fArr, fArr2);
        V(fArr, fArr3);
        return T(R(fArr), U(new float[]{fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]}, fArr));
    }

    public static final boolean u(yg1 yg1Var, yg1 yg1Var2) {
        if (yg1Var == yg1Var2) {
            return true;
        }
        return Math.abs(yg1Var.a - yg1Var2.a) < 0.001f && Math.abs(yg1Var.b - yg1Var2.b) < 0.001f;
    }

    public static final void v(String str) {
        throw new dj("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final void w(String str) {
        throw new dj("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final long x(long j2, long j3) {
        return wi0.l(vn0.n((int) (j3 >> 32), rk.j(j2), rk.h(j2)), vn0.n((int) (j3 & 4294967295L), rk.i(j2), rk.g(j2)));
    }

    public static final int y(long j2, int i2) {
        return vn0.n(i2, rk.i(j2), rk.g(j2));
    }

    public static final int z(long j2, int i2) {
        return vn0.n(i2, rk.j(j2), rk.h(j2));
    }
}
