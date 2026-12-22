package defpackage;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Region;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.a;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.c;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.AndroidViewsHandler;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public abstract class wi0 {
    public static final jr c;
    public static final jr d;
    public static boolean i = false;
    public static Method j;
    public static final hl[] a = new hl[0];
    public static final Object[] b = new Object[0];
    public static final i3 e = new i3(2);
    public static final jr f = new jr("NULL", 1);
    public static final vv0 g = new vv0(0.0f, 0.0f, 10.0f, 10.0f);
    public static final it0 h = new it0(16);

    static {
        int i2 = 1;
        c = new jr("UNDEFINED", i2);
        d = new jr("REUSABLE_CLAIMED", i2);
    }

    public static final float A(float[] fArr, float[] fArr2, int i2, int i3) {
        int i4 = i2 * 4;
        return (fArr[i4 + 3] * fArr2[12 + i3]) + (fArr[i4 + 2] * fArr2[8 + i3]) + (fArr[i4 + 1] * fArr2[4 + i3]) + (fArr[i4] * fArr2[i3]);
    }

    public static final boolean B(char c2, char c3, boolean z) {
        if (c2 == c3) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c2);
        char upperCase2 = Character.toUpperCase(c3);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static final boolean C(int i2, int i3) {
        return i2 == i3;
    }

    public static final a80 D(a80 a80Var) {
        a80 a80Var2;
        a80 a80VarN = a80Var.n();
        while (true) {
            a80 a80Var3 = a80VarN;
            a80Var2 = a80Var;
            a80Var = a80Var3;
            if (a80Var == null) {
                break;
            }
            a80VarN = a80Var.n();
        }
        un0 un0Var = a80Var2 instanceof un0 ? (un0) a80Var2 : null;
        if (un0Var == null) {
            return a80Var2;
        }
        un0 un0Var2 = un0Var.q;
        while (true) {
            un0 un0Var3 = un0Var2;
            un0 un0Var4 = un0Var;
            un0Var = un0Var3;
            if (un0Var == null) {
                return un0Var4;
            }
            un0Var2 = un0Var.q;
        }
    }

    public static final ml0 E(e21 e21Var) {
        b21 b21VarA = e21Var.a();
        ml0 ml0Var = r50.a;
        ml0 ml0Var2 = new ml0();
        l80 l80Var = b21VarA.c;
        if (l80Var.E() && l80Var.D()) {
            vv0 vv0VarE = b21VarA.e();
            F(new Region(Math.round(vv0VarE.a), Math.round(vv0VarE.b), Math.round(vv0VarE.c), Math.round(vv0VarE.d)), b21VarA, ml0Var2, b21VarA, new Region());
        }
        return ml0Var2;
    }

    public static final void F(Region region, b21 b21Var, ml0 ml0Var, b21 b21Var2, Region region2) {
        l80 l80Var;
        mn mnVarU;
        boolean zE = b21Var2.c.E();
        l80 l80Var2 = b21Var2.c;
        boolean z = (zE && l80Var2.D()) ? false : true;
        boolean zIsEmpty = region.isEmpty();
        int i2 = b21Var.g;
        int i3 = b21Var2.g;
        if (!zIsEmpty || i3 == i2) {
            if (!z || b21Var2.e) {
                x11 x11Var = b21Var2.d;
                boolean z2 = x11Var.e;
                mn mnVar = b21Var2.a;
                if (z2 && (mnVarU = k2.u(l80Var2)) != null) {
                    mnVar = mnVarU;
                }
                ok0 ok0Var = ((ok0) mnVar).d;
                Object obj = x11Var.d.get(w11.b);
                if (obj == null) {
                    obj = null;
                }
                boolean z3 = obj != null;
                boolean z4 = ok0Var.d.p;
                vv0 vv0Var = vv0.e;
                if (z4) {
                    if (z3) {
                        un0 un0VarS = g60.S(ok0Var, 8);
                        if (un0VarS.B0().p) {
                            a80 a80VarD = D(un0VarS);
                            zl0 zl0Var = un0VarS.B;
                            if (zl0Var == null) {
                                zl0Var = new zl0();
                                zl0Var.a = 0.0f;
                                zl0Var.b = 0.0f;
                                zl0Var.c = 0.0f;
                                zl0Var.d = 0.0f;
                                un0VarS.B = zl0Var;
                            }
                            long jR0 = un0VarS.r0(un0VarS.A0());
                            zl0Var.a = -g41.d(jR0);
                            zl0Var.b = -g41.b(jR0);
                            zl0Var.c = g41.d(jR0) + un0VarS.N();
                            zl0Var.d = g41.b(jR0) + ((int) (un0VarS.f & 4294967295L));
                            while (true) {
                                if (un0VarS == a80VarD) {
                                    vv0Var = new vv0(zl0Var.a, zl0Var.b, zl0Var.c, zl0Var.d);
                                    break;
                                }
                                un0VarS.P0(zl0Var, false, true);
                                if (zl0Var.b()) {
                                    break;
                                }
                                un0VarS = un0VarS.q;
                                g60.s(un0VarS);
                            }
                        }
                    } else {
                        un0 un0VarS2 = g60.S(ok0Var, 8);
                        vv0Var = D(un0VarS2).q(un0VarS2, true);
                    }
                }
                int iRound = Math.round(vv0Var.a);
                int iRound2 = Math.round(vv0Var.b);
                int iRound3 = Math.round(vv0Var.c);
                int iRound4 = Math.round(vv0Var.d);
                region2.set(iRound, iRound2, iRound3, iRound4);
                if (i3 == i2) {
                    i3 = -1;
                }
                if (!region2.op(region, Region.Op.INTERSECT)) {
                    if (b21Var2.e) {
                        b21 b21VarJ = b21Var2.j();
                        vv0 vv0VarE = (b21VarJ == null || (l80Var = b21VarJ.c) == null || !l80Var.E()) ? g : b21VarJ.e();
                        ml0Var.h(i3, new d21(b21Var2, new Rect(Math.round(vv0VarE.a), Math.round(vv0VarE.b), Math.round(vv0VarE.c), Math.round(vv0VarE.d))));
                        return;
                    } else {
                        if (i3 == -1) {
                            ml0Var.h(i3, new d21(b21Var2, region2.getBounds()));
                            return;
                        }
                        return;
                    }
                }
                ml0Var.h(i3, new d21(b21Var2, region2.getBounds()));
                List listH = b21.h(b21Var2, true, 4);
                for (int size = listH.size() - 1; -1 < size; size--) {
                    F(region, b21Var, ml0Var, (b21) listH.get(size), region2);
                }
                if (L(b21Var2)) {
                    region.op(iRound, iRound2, iRound3, iRound4, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static xw G(Context context, mw mwVar) throws PackageManager.NameNotFoundException {
        Cursor cursorQuery;
        PackageManager packageManager = context.getPackageManager();
        Resources resources = context.getResources();
        String str = (String) mwVar.e;
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0);
        if (providerInfoResolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + str);
        }
        String str2 = providerInfoResolveContentProvider.packageName;
        String str3 = (String) mwVar.f;
        if (!str2.equals(str3)) {
            throw new PackageManager.NameNotFoundException("Found content provider " + str + ", but package was not " + str3);
        }
        Signature[] signatureArr = packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures;
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        i3 i3Var = e;
        Collections.sort(arrayList, i3Var);
        List listQ = (List) mwVar.h;
        if (listQ == null) {
            listQ = od1.Q(resources, 0);
        }
        int i2 = 0;
        loop1: while (true) {
            cursorQuery = null;
            if (i2 >= listQ.size()) {
                providerInfoResolveContentProvider = null;
                break;
            }
            ArrayList arrayList2 = new ArrayList((Collection) listQ.get(i2));
            Collections.sort(arrayList2, i3Var);
            if (arrayList.size() == arrayList2.size()) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        break loop1;
                    }
                    if (!Arrays.equals((byte[]) arrayList.get(i3), (byte[]) arrayList2.get(i3))) {
                        break;
                    }
                    i3++;
                }
            }
            i2++;
        }
        if (providerInfoResolveContentProvider == null) {
            return new xw(1, (yw[]) null);
        }
        String str4 = providerInfoResolveContentProvider.authority;
        ArrayList arrayList3 = new ArrayList();
        Uri uriBuild = new Uri.Builder().scheme("content").authority(str4).build();
        Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str4).appendPath("file").build();
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
        try {
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            String[] strArr2 = {(String) mwVar.g};
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                try {
                    cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, strArr, "query = ?", strArr2, null, null);
                } catch (RemoteException e2) {
                    Log.w("FontsProvider", "Unable to query the content provider", e2);
                }
            }
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                int columnIndex = cursorQuery.getColumnIndex("result_code");
                arrayList3 = new ArrayList();
                int columnIndex2 = cursorQuery.getColumnIndex("_id");
                int columnIndex3 = cursorQuery.getColumnIndex("file_id");
                int columnIndex4 = cursorQuery.getColumnIndex("font_ttc_index");
                int columnIndex5 = cursorQuery.getColumnIndex("font_weight");
                int columnIndex6 = cursorQuery.getColumnIndex("font_italic");
                while (cursorQuery.moveToNext()) {
                    arrayList3.add(new yw(columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, cursorQuery.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, cursorQuery.getLong(columnIndex3)), columnIndex4 != -1 ? cursorQuery.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursorQuery.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursorQuery.getInt(columnIndex6) == 1, columnIndex != -1 ? cursorQuery.getInt(columnIndex) : 0));
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                contentProviderClientAcquireUnstableContentProviderClient.close();
            }
            return new xw(0, (yw[]) arrayList3.toArray(new yw[0]));
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                contentProviderClientAcquireUnstableContentProviderClient.close();
            }
            throw th;
        }
    }

    public static final kb1 H(x11 x11Var) {
        ex exVar;
        ArrayList arrayList = new ArrayList();
        Object obj = x11Var.d.get(w11.a);
        if (obj == null) {
            obj = null;
        }
        k0 k0Var = (k0) obj;
        if (k0Var == null || (exVar = (ex) k0Var.b) == null || !((Boolean) exVar.g(arrayList)).booleanValue()) {
            return null;
        }
        return (kb1) arrayList.get(0);
    }

    public static float I(float f2) {
        float fMax = 1.0f - Math.max(0.0f, Math.min(1.0f, f2));
        return (float) Math.pow(Math.max(0.0f, 1.0f - (((fMax * fMax) * fMax) * fMax)), 0.25d);
    }

    public static final void J(sj sjVar, gx gxVar) {
        g60.t(gxVar, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>");
        od1.u(2, gxVar);
        gxVar.f(sjVar, 1);
    }

    public static final boolean K(wl wlVar) {
        r60 r60Var = (r60) wlVar.getCoroutineContext().c(d2.B);
        if (r60Var != null) {
            return r60Var.b();
        }
        return true;
    }

    public static final boolean L(b21 b21Var) {
        if (M(b21Var)) {
            x11 x11Var = b21Var.d;
            if (!x11Var.e) {
                Set setKeySet = x11Var.d.keySet();
                if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                    Iterator it = setKeySet.iterator();
                    while (it.hasNext()) {
                        if (((i21) it.next()).c) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean M(b21 b21Var) {
        un0 un0VarC = b21Var.c();
        if (un0VarC != null ? un0VarC.I0() : false) {
            return false;
        }
        return !b21Var.d.d.containsKey(f21.m);
    }

    public static boolean N(char c2) {
        return Character.isWhitespace(c2) || Character.isSpaceChar(c2);
    }

    public static final float O(long j2) {
        yg ygVarF = sg.f(j2);
        if (!vg.a(ygVarF.b, vg.a)) {
            throw new IllegalArgumentException("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) vg.b(ygVarF.b)));
        }
        double dH = sg.h(j2);
        hx0 hx0Var = ((lx0) ygVarF).p;
        double dB = hx0Var.b(dH);
        float fB = (float) ((hx0Var.b(sg.e(j2)) * 0.0722d) + (hx0Var.b(sg.g(j2)) * 0.7152d) + (dB * 0.2126d));
        if (fB < 0.0f) {
            fB = 0.0f;
        }
        if (fB > 1.0f) {
            return 1.0f;
        }
        return fB;
    }

    public static int P(int i2) {
        if (i2 < 0) {
            return i2;
        }
        if (i2 < 3) {
            return i2 + 1;
        }
        if (i2 < 1073741824) {
            return (int) ((i2 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map Q(er0... er0VarArr) {
        if (er0VarArr.length <= 0) {
            return rr.d;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(P(er0VarArr.length));
        for (er0 er0Var : er0VarArr) {
            linkedHashMap.put(er0Var.d, er0Var.e);
        }
        return linkedHashMap;
    }

    public static final void R(float[] fArr, float[] fArr2) {
        float fA = A(fArr2, fArr, 0, 0);
        float fA2 = A(fArr2, fArr, 0, 1);
        float fA3 = A(fArr2, fArr, 0, 2);
        float fA4 = A(fArr2, fArr, 0, 3);
        float fA5 = A(fArr2, fArr, 1, 0);
        float fA6 = A(fArr2, fArr, 1, 1);
        float fA7 = A(fArr2, fArr, 1, 2);
        float fA8 = A(fArr2, fArr, 1, 3);
        float fA9 = A(fArr2, fArr, 2, 0);
        float fA10 = A(fArr2, fArr, 2, 1);
        float fA11 = A(fArr2, fArr, 2, 2);
        float fA12 = A(fArr2, fArr, 2, 3);
        float fA13 = A(fArr2, fArr, 3, 0);
        float fA14 = A(fArr2, fArr, 3, 1);
        float fA15 = A(fArr2, fArr, 3, 2);
        float fA16 = A(fArr2, fArr, 3, 3);
        fArr[0] = fA;
        fArr[1] = fA2;
        fArr[2] = fA3;
        fArr[3] = fA4;
        fArr[4] = fA5;
        fArr[5] = fA6;
        fArr[6] = fA7;
        fArr[7] = fA8;
        fArr[8] = fA9;
        fArr[9] = fA10;
        fArr[10] = fA11;
        fArr[11] = fA12;
        fArr[12] = fA13;
        fArr[13] = fA14;
        fArr[14] = fA15;
        fArr[15] = fA16;
    }

    public static final Object S(zr0 zr0Var, bv0 bv0Var) {
        g60.t(bv0Var, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        yr0 yr0Var = (yr0) zr0Var;
        Object objB = yr0Var.get(bv0Var);
        if (objB == null) {
            objB = bv0Var.b();
        }
        return ((ue1) objB).a(yr0Var);
    }

    public static byte[] T(InputStream inputStream, int i2) throws IOException {
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i3, i2 - i3);
            if (i4 < 0) {
                throw new IllegalStateException(z1.l("Not enough bytes to read: ", i2));
            }
            i3 += i4;
        }
        return bArr;
    }

    public static byte[] U(FileInputStream fileInputStream, int i2, int i3) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i3];
            byte[] bArr2 = new byte[2048];
            int i4 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i4 < i2) {
                int i5 = fileInputStream.read(bArr2);
                if (i5 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i2 + " bytes");
                }
                inflater.setInput(bArr2, 0, i5);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i3 - iInflate);
                    i4 += i5;
                } catch (DataFormatException e2) {
                    throw new IllegalStateException(e2.getMessage());
                }
            }
            if (i4 == i2) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i2 + " actual=" + i4);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static long V(InputStream inputStream, int i2) throws IOException {
        byte[] bArrT = T(inputStream, i2);
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j2 += ((long) (bArrT[i3] & 255)) << (i3 * 8);
        }
        return j2;
    }

    public static final ri W(int i2, kx kxVar, sj sjVar) {
        Object objK = sjVar.K();
        if (objK == nj.a) {
            objK = new ri(i2, kxVar, true);
            sjVar.d0(objK);
        }
        ri riVar = (ri) objK;
        if (!g60.p(riVar.f, kxVar)) {
            boolean z = riVar.f == null;
            riVar.f = kxVar;
            if (!z && riVar.e) {
                iv0 iv0Var = riVar.g;
                if (iv0Var != null) {
                    yj yjVar = iv0Var.b;
                    if (yjVar != null) {
                        yjVar.p(iv0Var, null);
                    }
                    riVar.g = null;
                }
                ArrayList arrayList = riVar.h;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        iv0 iv0Var2 = (iv0) arrayList.get(i3);
                        yj yjVar2 = iv0Var2.b;
                        if (yjVar2 != null) {
                            yjVar2.p(iv0Var2, null);
                        }
                    }
                    arrayList.clear();
                }
            }
        }
        return riVar;
    }

    public static final boolean X(iv0 iv0Var, iv0 iv0Var2) {
        return iv0Var == null || ((iv0Var instanceof iv0) && (!iv0Var.b() || iv0Var.equals(iv0Var2) || g60.p(iv0Var.c, iv0Var2.c)));
    }

    public static final boolean Y(View view, Integer num, Rect rect) {
        if (num == null) {
            return view.requestFocus();
        }
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if ((!viewGroup.isFocusable() || view.hasFocus()) && !(view instanceof AndroidComposeView)) {
            if (rect != null) {
                View viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
                return viewFindNextFocusFromRect != null ? viewFindNextFocusFromRect.requestFocus(num.intValue(), rect) : view.requestFocus(num.intValue(), rect);
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, view.hasFocus() ? view.findFocus() : null, num.intValue());
            return viewFindNextFocus != null ? viewFindNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
        }
        return view.requestFocus(num.intValue(), rect);
    }

    public static final void Z(hl hlVar, Object obj) {
        if (!(hlVar instanceof io)) {
            hlVar.o(obj);
            return;
        }
        io ioVar = (io) hlVar;
        Throwable thA = fx0.a(obj);
        Object diVar = thA == null ? obj : new di(thA, false);
        rl rlVar = ioVar.g;
        il ilVar = ioVar.h;
        if (rlVar.i(ilVar.m())) {
            ioVar.i = diVar;
            ioVar.f = 1;
            rlVar.f(ilVar.m(), ioVar);
            return;
        }
        js jsVarA = ac1.a();
        if (jsVarA.x()) {
            ioVar.i = diVar;
            ioVar.f = 1;
            jsVarA.n(ioVar);
            return;
        }
        jsVarA.w(true);
        try {
            r60 r60Var = (r60) ilVar.m().c(d2.B);
            if (r60Var == null || r60Var.b()) {
                Object obj2 = ioVar.j;
                pl plVarM = ilVar.m();
                Object objU = f60.U(plVarM, obj2);
                fe1 fe1VarG = objU != f60.t ? yi0.G(ilVar, plVarM, objU) : null;
                try {
                    ilVar.o(obj);
                    if (fe1VarG == null || fe1VarG.i0()) {
                        f60.K(plVarM, objU);
                    }
                } catch (Throwable th) {
                    if (fe1VarG == null || fe1VarG.i0()) {
                        f60.K(plVarM, objU);
                    }
                    throw th;
                }
            } else {
                ioVar.o(k2.m(r60Var.g()));
            }
            while (jsVarA.z()) {
            }
        } catch (Throwable th2) {
            try {
                ioVar.f(th2);
            } finally {
                jsVarA.m(true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:46:0x0088  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00db  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:61:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x010b  */
    /* JADX WARN: Code duplicated, block: B:63:0x010e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0147  */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    public static final void a(final String str, final boolean z, boolean z2, final cx cxVar, sj sjVar, final int i2, final int i3) {
        int i4;
        boolean z3;
        boolean z4;
        long jB;
        int i5;
        ck ckVar;
        u3 u3Var;
        long jB2;
        iv0 iv0VarT;
        int i6;
        sjVar.V(1976373178);
        if ((i2 & 6) == 0) {
            i4 = (sjVar.f(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= sjVar.g(z) ? 32 : 16;
        }
        int i7 = i3 & 4;
        if (i7 == 0) {
            if ((i2 & 384) == 0) {
                z3 = z2;
                i4 |= sjVar.g(z3) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                if (sjVar.h(cxVar)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            if ((i4 & 1171) == 1170 || !sjVar.B()) {
                if (i7 != 0) {
                    z4 = false;
                } else {
                    z4 = z3;
                }
                pk0 pk0VarZ = g60.z(mk0.a, oy0.a(12));
                if (z4) {
                    jB = sg.b(0.25f, m51.e);
                } else {
                    jB = m51.c;
                }
                pk0 pk0VarB = b.b(f60.k(a.b(pk0VarZ, jB, yi0.f), z, cxVar, 6), 10, 6);
                cj0 cj0VarE = aa.e(d2.e);
                i5 = sjVar.P;
                zr0 zr0VarM = sjVar.m();
                pk0 pk0VarZ2 = f60.z(sjVar, pk0VarB);
                lj.b.getClass();
                ckVar = kj.b;
                sjVar.X();
                if (sjVar.O) {
                    sjVar.l(ckVar);
                } else {
                    sjVar.g0();
                }
                wk0.H(sjVar, kj.e, cj0VarE);
                wk0.H(sjVar, kj.d, zr0VarM);
                u3Var = kj.f;
                if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i5))) {
                    z1.s(i5, sjVar, i5, u3Var);
                }
                wk0.H(sjVar, kj.c, pk0VarZ2);
                vb1 vb1Var = ((zd1) sjVar.k(ae1.a)).n;
                if (!z) {
                    jB2 = sg.b(0.3f, sg.c);
                } else if (z4) {
                    jB2 = m51.e;
                } else {
                    jB2 = sg.c;
                }
                hb1.b(str, null, jB2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, vb1Var, sjVar, i4 & 14, 0, 65530);
                sjVar.p(true);
            } else {
                sjVar.P();
                z4 = z3;
            }
            iv0VarT = sjVar.t();
            if (iv0VarT != null) {
                final boolean z5 = z4;
                iv0VarT.d = new gx() { // from class: f20
                    @Override // defpackage.gx
                    public final Object f(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iO = eo0.o(i2 | 1);
                        cx cxVar2 = cxVar;
                        wi0.a(str, z, z5, cxVar2, (sj) obj, iO, i3);
                        return ie1.a;
                    }
                };
            }
        }
        i4 |= 384;
        z3 = z2;
        if ((i2 & 3072) == 0) {
            if (sjVar.h(cxVar)) {
                i6 = 2048;
            } else {
                i6 = 1024;
            }
            i4 |= i6;
        }
        if ((i4 & 1171) == 1170) {
            if (i7 != 0) {
                z4 = false;
            } else {
                z4 = z3;
            }
            pk0 pk0VarZ3 = g60.z(mk0.a, oy0.a(12));
            if (z4) {
                jB = sg.b(0.25f, m51.e);
            } else {
                jB = m51.c;
            }
            pk0 pk0VarB2 = b.b(f60.k(a.b(pk0VarZ3, jB, yi0.f), z, cxVar, 6), 10, 6);
            cj0 cj0VarE2 = aa.e(d2.e);
            i5 = sjVar.P;
            zr0 zr0VarM2 = sjVar.m();
            pk0 pk0VarZ4 = f60.z(sjVar, pk0VarB2);
            lj.b.getClass();
            ckVar = kj.b;
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(ckVar);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, kj.e, cj0VarE2);
            wk0.H(sjVar, kj.d, zr0VarM2);
            u3Var = kj.f;
            if (sjVar.O) {
                z1.s(i5, sjVar, i5, u3Var);
            } else {
                z1.s(i5, sjVar, i5, u3Var);
            }
            wk0.H(sjVar, kj.c, pk0VarZ4);
            vb1 vb1Var2 = ((zd1) sjVar.k(ae1.a)).n;
            if (!z) {
                jB2 = sg.b(0.3f, sg.c);
            } else if (z4) {
                jB2 = m51.e;
            } else {
                jB2 = sg.c;
            }
            hb1.b(str, null, jB2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, vb1Var2, sjVar, i4 & 14, 0, 65530);
            sjVar.p(true);
        } else {
            if (i7 != 0) {
                z4 = false;
            } else {
                z4 = z3;
            }
            pk0 pk0VarZ5 = g60.z(mk0.a, oy0.a(12));
            if (z4) {
                jB = sg.b(0.25f, m51.e);
            } else {
                jB = m51.c;
            }
            pk0 pk0VarB3 = b.b(f60.k(a.b(pk0VarZ5, jB, yi0.f), z, cxVar, 6), 10, 6);
            cj0 cj0VarE3 = aa.e(d2.e);
            i5 = sjVar.P;
            zr0 zr0VarM3 = sjVar.m();
            pk0 pk0VarZ6 = f60.z(sjVar, pk0VarB3);
            lj.b.getClass();
            ckVar = kj.b;
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(ckVar);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, kj.e, cj0VarE3);
            wk0.H(sjVar, kj.d, zr0VarM3);
            u3Var = kj.f;
            if (sjVar.O) {
                z1.s(i5, sjVar, i5, u3Var);
            } else {
                z1.s(i5, sjVar, i5, u3Var);
            }
            wk0.H(sjVar, kj.c, pk0VarZ6);
            vb1 vb1Var3 = ((zd1) sjVar.k(ae1.a)).n;
            if (!z) {
                jB2 = sg.b(0.3f, sg.c);
            } else if (z4) {
                jB2 = m51.e;
            } else {
                jB2 = sg.c;
            }
            hb1.b(str, null, jB2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, vb1Var3, sjVar, i4 & 14, 0, 65530);
            sjVar.p(true);
        }
        iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            final boolean z6 = z4;
            iv0VarT.d = new gx() { // from class: f20
                @Override // defpackage.gx
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iO = eo0.o(i2 | 1);
                    cx cxVar2 = cxVar;
                    wi0.a(str, z, z6, cxVar2, (sj) obj, iO, i3);
                    return ie1.a;
                }
            };
        }
    }

    public static float a0(float f2, float f3, float f4, float f5, float f6) {
        float fAbs = (Math.abs(f2) - f4) + f6;
        float fAbs2 = (Math.abs(f3) - f5) + f6;
        return (Math.min(Math.max(fAbs, fAbs2), 0.0f) + ((float) Math.hypot(Math.max(fAbs, 0.0f), Math.max(fAbs2, 0.0f)))) - f6;
    }

    public static final void b(final pk0 pk0Var, final boolean z, final boolean z2, float f2, boolean z3, final pc1 pc1Var, c2 c2Var, final hx hxVar, final cx cxVar, gx gxVar, gx gxVar2, sj sjVar, final int i2, final int i3) {
        int i4;
        int i5;
        gx gxVar3;
        float f3;
        boolean z4;
        c2 c2Var2;
        gx gxVar4;
        boolean z5;
        Object obj;
        gx gxVar5;
        gx gxVar6;
        Object obj2;
        final gx gxVar7;
        final c2 c2Var3;
        final gx gxVar8;
        final float f4;
        final boolean z6;
        int i6 = 0;
        sjVar.V(1575134072);
        if ((i2 & 6) == 0) {
            i4 = (sjVar.f(pk0Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= sjVar.g(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= sjVar.g(z2) ? 256 : 128;
        }
        int i7 = i4 | 27648;
        if ((i2 & 196608) == 0) {
            i7 |= sjVar.f(pc1Var) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i7 |= 524288;
        }
        if ((i2 & 12582912) == 0) {
            i7 |= sjVar.h(hxVar) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i7 |= sjVar.h(cxVar) ? 67108864 : 33554432;
        }
        int i8 = i7 | 805306368;
        int i9 = i3 | 6;
        if ((i8 & 306783379) == 306783378 && (i9 & 3) == 2 && sjVar.B()) {
            sjVar.P();
            f4 = f2;
            z6 = z3;
            c2Var3 = c2Var;
            gxVar7 = gxVar;
            gxVar8 = gxVar2;
        } else {
            sjVar.R();
            int i10 = i2 & 1;
            Object obj3 = nj.a;
            if (i10 == 0 || sjVar.z()) {
                c2 c2Var4 = new c2();
                i5 = i8 & (-3670017);
                sjVar.U(-1770534554);
                Object objK = sjVar.K();
                Object obj4 = objK;
                if (objK == obj3) {
                    Object ddVar = new dd(i6);
                    sjVar.d0(ddVar);
                    obj4 = ddVar;
                }
                gxVar3 = (gx) obj4;
                sjVar.p(false);
                sjVar.U(-1770532410);
                Object objK2 = sjVar.K();
                Object obj5 = objK2;
                if (objK2 == obj3) {
                    Object ddVar2 = new dd(i6);
                    sjVar.d0(ddVar2);
                    obj5 = ddVar2;
                }
                gx gxVar9 = (gx) obj5;
                sjVar.p(false);
                f3 = 0.0f;
                z4 = false;
                c2Var2 = c2Var4;
                gxVar4 = gxVar9;
            } else {
                sjVar.P();
                i5 = i8 & (-3670017);
                f3 = f2;
                z4 = z3;
                c2Var2 = c2Var;
                gxVar3 = gxVar;
                gxVar4 = gxVar2;
            }
            sjVar.q();
            l51 l51Var = (l51) sjVar.k(p51.a);
            gx gxVar10 = gxVar4;
            final m71 m71VarA = m6.a(pc1Var.c, l51Var.c, "trackCx", sjVar);
            final m71 m71VarA2 = m6.a(pc1Var.d, l51Var.c, "trackCy", sjVar);
            c71 c71Var = l51Var.a;
            final m71 m71VarA3 = m6.a(pc1Var.e, c71Var, "trackBw", sjVar);
            final m71 m71VarA4 = m6.a(pc1Var.f, c71Var, "trackBh", sjVar);
            cj0 cj0VarE = aa.e(d2.e);
            int i11 = sjVar.P;
            zr0 zr0VarM = sjVar.m();
            pk0 pk0VarZ = f60.z(sjVar, pk0Var);
            lj.b.getClass();
            cx cxVar2 = kj.b;
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(cxVar2);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, kj.e, cj0VarE);
            wk0.H(sjVar, kj.d, zr0VarM);
            u3 u3Var = kj.f;
            if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i11))) {
                z1.s(i11, sjVar, i11, u3Var);
            }
            wk0.H(sjVar, kj.c, pk0VarZ);
            FillElement fillElement = c.b;
            sjVar.U(858764605);
            boolean z7 = ((29360128 & i5) == 8388608) | ((234881024 & i5) == 67108864);
            Object objK3 = sjVar.K();
            if (z7 || objK3 == obj3) {
                z5 = false;
                Object edVar = new ed(false ? 1 : 0, hxVar, cxVar);
                sjVar.d0(edVar);
                obj = edVar;
            } else {
                z5 = false;
                obj = objK3;
            }
            sjVar.p(z5);
            int i12 = i5;
            gx gxVar11 = gxVar3;
            od1.i(fillElement, true, 0L, 0, false, (ex) obj, sjVar, 54);
            ie1 ie1Var = ie1.a;
            sjVar.U(858779359);
            boolean z8 = ((1879048192 & i12) == 536870912) | ((i9 & 14) == 4);
            Object objK4 = sjVar.K();
            if (z8 || objK4 == obj3) {
                gxVar5 = gxVar10;
                gxVar6 = gxVar11;
                Object jdVar = new jd(gxVar5, gxVar6, null);
                sjVar.d0(jdVar);
                obj2 = jdVar;
            } else {
                gxVar5 = gxVar10;
                gxVar6 = gxVar11;
                obj2 = objK4;
            }
            sjVar.p(false);
            jt0 jt0Var = a91.a;
            pk0 pk0VarH = fillElement.h(new SuspendPointerInputElement(ie1Var, null, (gx) obj2, 6));
            sjVar.U(858811629);
            boolean zF = ((i12 & 112) == 32) | ((i12 & 896) == 256) | ((57344 & i12) == 16384) | ((i12 & 7168) == 2048) | ((((458752 & i12) ^ 196608) > 131072 && sjVar.f(pc1Var)) || (i12 & 196608) == 131072) | sjVar.f(m71VarA3) | sjVar.f(m71VarA4) | sjVar.f(m71VarA) | sjVar.f(m71VarA2) | sjVar.f(c2Var2);
            Object objK5 = sjVar.K();
            if (zF || objK5 == obj3) {
                final boolean z9 = z4;
                final float f5 = f3;
                final c2 c2Var5 = c2Var2;
                Object obj6 = new ex() { // from class: fd
                    @Override // defpackage.ex
                    public final Object g(Object obj7) {
                        float f6;
                        float f7;
                        nq nqVar = (nq) obj7;
                        g60.v(nqVar, "$this$Canvas");
                        float fD = g41.d(nqVar.f());
                        float fB = g41.b(nqVar.f());
                        if (z) {
                            long jB = sg.b(0.22f, sg.c);
                            float f8 = fD / 3.0f;
                            nqVar.k(jB, wk0.a(f8, 0.0f), wk0.a(f8, fB), 1.0f, 0, 1.0f, null, 3);
                            float f9 = (fD * 2.0f) / 3.0f;
                            nqVar.k(jB, wk0.a(f9, 0.0f), wk0.a(f9, fB), 1.0f, 0, 1.0f, null, 3);
                            float f10 = fB / 3.0f;
                            nqVar.k(jB, wk0.a(0.0f, f10), wk0.a(fD, f10), 1.0f, 0, 1.0f, null, 3);
                            float f11 = (fB * 2.0f) / 3.0f;
                            f6 = 0.0f;
                            nqVar.k(jB, wk0.a(0.0f, f11), wk0.a(fD, f11), 1.0f, 0, 1.0f, null, 3);
                        } else {
                            f6 = 0.0f;
                        }
                        if (z2 && fD > f6 && fB > f6) {
                            float fJ = vn0.j((fB - vn0.k((24.0f * fD) / 65.0f, fB * 0.85f)) * 0.5f, f6);
                            long jB2 = sg.b(0.78f, sg.b);
                            nq.u(nqVar, jB2, 0L, go0.a(fD, fJ), null, 120);
                            float f12 = fB - fJ;
                            nq.u(nqVar, jB2, wk0.a(f6, f12), go0.a(fD, fJ), null, 120);
                            long j2 = sg.c;
                            nqVar.k(sg.b(0.35f, j2), wk0.a(f6, fJ), wk0.a(fD, fJ), 1.5f, 0, 1.0f, null, 3);
                            nqVar.k(sg.b(0.35f, j2), wk0.a(0.0f, f12), wk0.a(fD, f12), 1.5f, 0, 1.0f, null, 3);
                        }
                        if (z9) {
                            long jB3 = Math.abs(f5) <= 1.2f ? m51.e : sg.b(0.65f, sg.c);
                            float f13 = fB * 0.5f;
                            nqVar.k(jB3, wk0.a(0.34f * fD, f13), wk0.a(0.44f * fD, f13), 2.5f, 0, 1.0f, null, 3);
                            nqVar.k(jB3, wk0.a(0.56f * fD, f13), wk0.a(0.66f * fD, f13), 2.5f, 0, 1.0f, null, 3);
                        }
                        pc1 pc1Var2 = pc1Var;
                        if (pc1Var2.a) {
                            float fFloatValue = ((Number) m71VarA3.getValue()).floatValue() * fD;
                            float fFloatValue2 = ((Number) m71VarA4.getValue()).floatValue() * fB;
                            float fM = vn0.m((((Number) m71VarA.getValue()).floatValue() * fD) - (fFloatValue * 0.5f), 8.0f, vn0.j((fD - fFloatValue) - 8.0f, 8.0f));
                            float fM2 = vn0.m((((Number) m71VarA2.getValue()).floatValue() * fB) - (0.5f * fFloatValue2), 8.0f, vn0.j((fB - fFloatValue2) - 8.0f, 8.0f));
                            long j3 = m51.e;
                            boolean z10 = pc1Var2.b;
                            float f14 = z10 ? 4.5f : 3.0f;
                            float fM3 = vn0.m(Math.min(fFloatValue, fFloatValue2) * 0.22f, 14.0f, 34.0f);
                            float f15 = fM + fM3;
                            nqVar.k(j3, wk0.a(fM, fM2), wk0.a(f15, fM2), f14, 0, 1.0f, null, 3);
                            long jA = wk0.a(fM, fM2);
                            float f16 = fM2 + fM3;
                            f7 = fD;
                            nqVar.k(j3, jA, wk0.a(fM, f16), f14, 0, 1.0f, null, 3);
                            float f17 = fM + fFloatValue;
                            float f18 = f17 - fM3;
                            nqVar.k(j3, wk0.a(f17, fM2), wk0.a(f18, fM2), f14, 0, 1.0f, null, 3);
                            nqVar.k(j3, wk0.a(f17, fM2), wk0.a(f17, f16), f14, 0, 1.0f, null, 3);
                            float f19 = fM2 + fFloatValue2;
                            nqVar.k(j3, wk0.a(fM, f19), wk0.a(f15, f19), f14, 0, 1.0f, null, 3);
                            long jA2 = wk0.a(fM, f19);
                            float f20 = f19 - fM3;
                            nqVar.k(j3, jA2, wk0.a(fM, f20), f14, 0, 1.0f, null, 3);
                            nqVar.k(j3, wk0.a(f17, f19), wk0.a(f18, f19), f14, 0, 1.0f, null, 3);
                            nqVar.k(j3, wk0.a(f17, f19), wk0.a(f17, f20), f14, 0, 1.0f, null, 3);
                            if (z10) {
                                nq.u(nqVar, sg.b(0.35f, j3), wk0.a(fM + 6.0f, fM2 + 6.0f), go0.a(vn0.j(fFloatValue - 12.0f, 2.0f), vn0.j(fFloatValue2 - 12.0f, 2.0f)), new l81(2.0f), 104);
                            }
                        } else {
                            f7 = fD;
                        }
                        c2 c2Var6 = c2Var5;
                        if (c2Var6.a) {
                            long jB4 = sg.b(0.85f, c2Var6.f ? m51.h : m51.e);
                            float f21 = c2Var6.b;
                            float f22 = c2Var6.c;
                            nq.u(nqVar, jB4, wk0.a(f21 * f7, f22 * fB), go0.a((c2Var6.d - f21) * f7, (c2Var6.e - f22) * fB), new l81(3.0f), 104);
                        }
                        return ie1.a;
                    }
                };
                sjVar.d0(obj6);
                objK5 = obj6;
            }
            sjVar.p(false);
            f60.b(pk0VarH, (ex) objK5, sjVar, 0);
            sjVar.p(true);
            gxVar7 = gxVar6;
            c2Var3 = c2Var2;
            gxVar8 = gxVar5;
            f4 = f3;
            z6 = z4;
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new gx() { // from class: gd
                @Override // defpackage.gx
                public final Object f(Object obj7, Object obj8) {
                    ((Integer) obj8).getClass();
                    int iO = eo0.o(i2 | 1);
                    int iO2 = eo0.o(i3);
                    gx gxVar12 = gxVar7;
                    gx gxVar13 = gxVar8;
                    wi0.b(pk0Var, z, z2, f4, z6, pc1Var, c2Var3, hxVar, cxVar, gxVar12, gxVar13, (sj) obj7, iO, iO2);
                    return ie1.a;
                }
            };
        }
    }

    public static final AndroidViewHolder b0(AndroidViewsHandler androidViewsHandler, int i2) {
        Object next;
        Iterator<T> it = androidViewsHandler.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((l80) ((Map.Entry) next).getKey()).e != i2);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (AndroidViewHolder) entry.getValue();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x014b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0152  */
    /* JADX WARN: Code duplicated, block: B:111:0x015f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0161  */
    /* JADX WARN: Code duplicated, block: B:113:0x0164  */
    /* JADX WARN: Code duplicated, block: B:115:0x0168  */
    /* JADX WARN: Code duplicated, block: B:116:0x016a A[PHI: r2
  0x016a: PHI (r2v5 int) = (r2v2 int), (r2v4 int), (r2v0 int) binds: [B:123:0x017f, B:115:0x0168, B:111:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:117:0x016c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x016e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0170  */
    /* JADX WARN: Code duplicated, block: B:121:0x0178  */
    /* JADX WARN: Code duplicated, block: B:123:0x017f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0181  */
    /* JADX WARN: Code duplicated, block: B:126:0x0187  */
    /* JADX WARN: Code duplicated, block: B:128:0x0190  */
    /* JADX WARN: Code duplicated, block: B:133:0x019d  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0101  */
    /* JADX WARN: Code duplicated, block: B:82:0x0104  */
    /* JADX WARN: Code duplicated, block: B:84:0x0107  */
    /* JADX WARN: Code duplicated, block: B:86:0x010b  */
    /* JADX WARN: Code duplicated, block: B:87:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0113  */
    /* JADX WARN: Code duplicated, block: B:91:0x011c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0122  */
    /* JADX WARN: Code duplicated, block: B:95:0x0124  */
    /* JADX WARN: Code duplicated, block: B:97:0x012a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0134  */
    public static final long c(float f2, float f3, float f4, float f5, yg ygVar) {
        int i2;
        int i3;
        int i4;
        float fB;
        float fA;
        int iFloatToRawIntBits;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        float fB2;
        float fA2;
        int iFloatToRawIntBits2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        float f6;
        int i20 = 31;
        if (ygVar.c()) {
            float f7 = f5 < 0.0f ? 0.0f : f5;
            if (f7 > 1.0f) {
                f7 = 1.0f;
            }
            int i21 = ((int) ((f7 * 255.0f) + 0.5f)) << 24;
            float f8 = f2 < 0.0f ? 0.0f : f2;
            if (f8 > 1.0f) {
                f8 = 1.0f;
            }
            int i22 = i21 | (((int) ((f8 * 255.0f) + 0.5f)) << 16);
            float f9 = f3 < 0.0f ? 0.0f : f3;
            if (f9 > 1.0f) {
                f9 = 1.0f;
            }
            int i23 = i22 | (((int) ((f9 * 255.0f) + 0.5f)) << 8);
            f6 = f4 >= 0.0f ? f4 : 0.0f;
            long j2 = ((long) (i23 | ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 255.0f) + 0.5f)))) << 32;
            int i24 = sg.h;
            return j2;
        }
        int i25 = vg.e;
        if (((int) (ygVar.b >> 32)) != 3) {
            throw new IllegalArgumentException("Color only works with ColorSpaces with 3 components");
        }
        int i26 = ygVar.c;
        if (i26 == -1) {
            throw new IllegalArgumentException("Unknown color space, please use a color space in ColorSpaces");
        }
        float fB3 = ygVar.b(0);
        float fA3 = ygVar.a(0);
        if (f2 >= fB3) {
            fB3 = f2;
        }
        if (fB3 <= fA3) {
            fA3 = fB3;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(fA3);
        int i27 = iFloatToRawIntBits3 >>> 31;
        int i28 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i29 = iFloatToRawIntBits3 & 8388607;
        if (i28 == 255) {
            i3 = i29 != 0 ? 512 : 0;
            i2 = 31;
        } else {
            i2 = i28 - 112;
            if (i2 >= 31) {
                i2 = 49;
                i3 = 0;
            } else {
                if (i2 > 0) {
                    int i30 = i29 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i4 = (((i2 << 10) | i30) + 1) | (i27 << 15);
                    } else {
                        i3 = i30;
                    }
                    short s = (short) i4;
                    fB = ygVar.b(1);
                    fA = ygVar.a(1);
                    if (f3 >= fB) {
                        fB = f3;
                    }
                    if (fB <= fA) {
                        fA = fB;
                    }
                    iFloatToRawIntBits = Float.floatToRawIntBits(fA);
                    i5 = iFloatToRawIntBits >>> 31;
                    i6 = (iFloatToRawIntBits >>> 23) & 255;
                    i7 = iFloatToRawIntBits & 8388607;
                    if (i6 == 255) {
                        if (i7 != 0) {
                            i10 = 512;
                        } else {
                            i10 = 0;
                        }
                        i8 = 31;
                    } else {
                        i8 = i6 - 112;
                        if (i8 >= 31) {
                            i8 = 49;
                            i10 = 0;
                        } else {
                            if (i8 <= 0) {
                                i9 = i7 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i11 = (((i8 << 10) | i9) + 1) | (i5 << 15);
                                } else {
                                    i10 = i9;
                                }
                                short s2 = (short) i11;
                                fB2 = ygVar.b(2);
                                fA2 = ygVar.a(2);
                                if (f4 >= fB2) {
                                    fB2 = f4;
                                }
                                if (fB2 <= fA2) {
                                    fA2 = fB2;
                                }
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                                i13 = iFloatToRawIntBits2 >>> 31;
                                i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i15 = 8388607 & iFloatToRawIntBits2;
                                if (i14 == 255) {
                                    if (i15 != 0) {
                                        i17 = 512;
                                    } else {
                                        i17 = 0;
                                    }
                                    i18 = (i13 << 15) | (i20 << 10) | i17;
                                } else {
                                    i16 = i14 - 112;
                                    if (i16 >= 31) {
                                        i20 = 49;
                                    } else {
                                        if (i16 <= 0) {
                                            i17 = i15 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i18 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                                            } else {
                                                i20 = i16;
                                            }
                                        } else if (i16 >= -10) {
                                            i19 = (i15 | 8388608) >> (1 - i16);
                                            if ((i19 & 4096) != 0) {
                                                i19 += 8192;
                                            }
                                            i17 = i19 >> 13;
                                            i20 = 0;
                                        } else {
                                            i20 = 0;
                                        }
                                        i18 = (i13 << 15) | (i20 << 10) | i17;
                                    }
                                    i17 = 0;
                                    i18 = (i13 << 15) | (i20 << 10) | i17;
                                }
                                short s3 = (short) i18;
                                f6 = f5 >= 0.0f ? f5 : 0.0f;
                                long j3 = ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | (((long) i26) & 63);
                                int i31 = sg.h;
                                return j3;
                            }
                            if (i8 >= -10) {
                                i12 = (i7 | 8388608) >> (1 - i8);
                                if ((i12 & 4096) != 0) {
                                    i12 += 8192;
                                }
                                i10 = i12 >> 13;
                            } else {
                                i10 = 0;
                            }
                            i8 = 0;
                        }
                    }
                    i11 = i10 | (i5 << 15) | (i8 << 10);
                    short s4 = (short) i11;
                    fB2 = ygVar.b(2);
                    fA2 = ygVar.a(2);
                    if (f4 >= fB2) {
                        fB2 = f4;
                    }
                    if (fB2 <= fA2) {
                        fA2 = fB2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                    i13 = iFloatToRawIntBits2 >>> 31;
                    i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i15 = 8388607 & iFloatToRawIntBits2;
                    if (i14 == 255) {
                        if (i15 != 0) {
                            i17 = 512;
                        } else {
                            i17 = 0;
                        }
                        i18 = (i13 << 15) | (i20 << 10) | i17;
                    } else {
                        i16 = i14 - 112;
                        if (i16 >= 31) {
                            i20 = 49;
                        } else {
                            if (i16 <= 0) {
                                i17 = i15 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i18 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                                } else {
                                    i20 = i16;
                                }
                            } else if (i16 >= -10) {
                                i19 = (i15 | 8388608) >> (1 - i16);
                                if ((i19 & 4096) != 0) {
                                    i19 += 8192;
                                }
                                i17 = i19 >> 13;
                                i20 = 0;
                            } else {
                                i20 = 0;
                            }
                            i18 = (i13 << 15) | (i20 << 10) | i17;
                        }
                        i17 = 0;
                        i18 = (i13 << 15) | (i20 << 10) | i17;
                    }
                    short s5 = (short) i18;
                    if (f5 >= 0.0f) {
                    }
                    long j4 = ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s) & 65535) << 48) | ((((long) s4) & 65535) << 32) | ((((long) s5) & 65535) << 16) | (((long) i26) & 63);
                    int i32 = sg.h;
                    return j4;
                }
                if (i2 >= -10) {
                    int i33 = (i29 | 8388608) >> (1 - i2);
                    if ((i33 & 4096) != 0) {
                        i33 += 8192;
                    }
                    i3 = i33 >> 13;
                } else {
                    i3 = 0;
                }
                i2 = 0;
            }
        }
        i4 = i3 | (i27 << 15) | (i2 << 10);
        short s6 = (short) i4;
        fB = ygVar.b(1);
        fA = ygVar.a(1);
        if (f3 >= fB) {
            fB = f3;
        }
        if (fB <= fA) {
            fA = fB;
        }
        iFloatToRawIntBits = Float.floatToRawIntBits(fA);
        i5 = iFloatToRawIntBits >>> 31;
        i6 = (iFloatToRawIntBits >>> 23) & 255;
        i7 = iFloatToRawIntBits & 8388607;
        if (i6 == 255) {
            if (i7 != 0) {
                i10 = 512;
            } else {
                i10 = 0;
            }
            i8 = 31;
        } else {
            i8 = i6 - 112;
            if (i8 >= 31) {
                i8 = 49;
                i10 = 0;
            } else {
                if (i8 <= 0) {
                    i9 = i7 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i11 = (((i8 << 10) | i9) + 1) | (i5 << 15);
                    } else {
                        i10 = i9;
                    }
                    short s7 = (short) i11;
                    fB2 = ygVar.b(2);
                    fA2 = ygVar.a(2);
                    if (f4 >= fB2) {
                        fB2 = f4;
                    }
                    if (fB2 <= fA2) {
                        fA2 = fB2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                    i13 = iFloatToRawIntBits2 >>> 31;
                    i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i15 = 8388607 & iFloatToRawIntBits2;
                    if (i14 == 255) {
                        if (i15 != 0) {
                            i17 = 512;
                        } else {
                            i17 = 0;
                        }
                        i18 = (i13 << 15) | (i20 << 10) | i17;
                    } else {
                        i16 = i14 - 112;
                        if (i16 >= 31) {
                            i20 = 49;
                        } else {
                            if (i16 <= 0) {
                                i17 = i15 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i18 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                                } else {
                                    i20 = i16;
                                }
                            } else if (i16 >= -10) {
                                i19 = (i15 | 8388608) >> (1 - i16);
                                if ((i19 & 4096) != 0) {
                                    i19 += 8192;
                                }
                                i17 = i19 >> 13;
                                i20 = 0;
                            } else {
                                i20 = 0;
                            }
                            i18 = (i13 << 15) | (i20 << 10) | i17;
                        }
                        i17 = 0;
                        i18 = (i13 << 15) | (i20 << 10) | i17;
                    }
                    short s8 = (short) i18;
                    if (f5 >= 0.0f) {
                    }
                    long j5 = ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s6) & 65535) << 48) | ((((long) s7) & 65535) << 32) | ((((long) s8) & 65535) << 16) | (((long) i26) & 63);
                    int i34 = sg.h;
                    return j5;
                }
                if (i8 >= -10) {
                    i12 = (i7 | 8388608) >> (1 - i8);
                    if ((i12 & 4096) != 0) {
                        i12 += 8192;
                    }
                    i10 = i12 >> 13;
                } else {
                    i10 = 0;
                }
                i8 = 0;
            }
        }
        i11 = i10 | (i5 << 15) | (i8 << 10);
        short s9 = (short) i11;
        fB2 = ygVar.b(2);
        fA2 = ygVar.a(2);
        if (f4 >= fB2) {
            fB2 = f4;
        }
        if (fB2 <= fA2) {
            fA2 = fB2;
        }
        iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
        i13 = iFloatToRawIntBits2 >>> 31;
        i14 = (iFloatToRawIntBits2 >>> 23) & 255;
        i15 = 8388607 & iFloatToRawIntBits2;
        if (i14 == 255) {
            if (i15 != 0) {
                i17 = 512;
            } else {
                i17 = 0;
            }
            i18 = (i13 << 15) | (i20 << 10) | i17;
        } else {
            i16 = i14 - 112;
            if (i16 >= 31) {
                i20 = 49;
            } else {
                if (i16 <= 0) {
                    i17 = i15 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i18 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                    } else {
                        i20 = i16;
                    }
                } else if (i16 >= -10) {
                    i19 = (i15 | 8388608) >> (1 - i16);
                    if ((i19 & 4096) != 0) {
                        i19 += 8192;
                    }
                    i17 = i19 >> 13;
                    i20 = 0;
                } else {
                    i20 = 0;
                }
                i18 = (i13 << 15) | (i20 << 10) | i17;
            }
            i17 = 0;
            i18 = (i13 << 15) | (i20 << 10) | i17;
        }
        short s10 = (short) i18;
        if (f5 >= 0.0f) {
        }
        long j6 = ((((long) ((int) (((f6 <= 1.0f ? f6 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s6) & 65535) << 48) | ((((long) s9) & 65535) << 32) | ((((long) s10) & 65535) << 16) | (((long) i26) & 63);
        int i35 = sg.h;
        return j6;
    }

    public static final Integer c0(int i2) {
        if (ev.a(i2, 5)) {
            return 33;
        }
        if (ev.a(i2, 6)) {
            return 130;
        }
        if (ev.a(i2, 3)) {
            return 17;
        }
        if (ev.a(i2, 4)) {
            return 66;
        }
        if (ev.a(i2, 1)) {
            return 2;
        }
        return ev.a(i2, 2) ? 1 : null;
    }

    public static final long d(int i2) {
        long j2 = ((long) i2) << 32;
        int i3 = sg.h;
        return j2;
    }

    public static final int d0(long j2) {
        float[] fArr = dh.a;
        return (int) (sg.a(j2, dh.c) >>> 32);
    }

    public static final long e(long j2) {
        long j3 = j2 << 32;
        int i2 = sg.h;
        return j3;
    }

    public static final Object[] e0(Collection collection) {
        g60.v(collection, "collection");
        int size = collection.size();
        Object[] objArr = b;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArrCopyOf = new Object[size];
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            objArrCopyOf[i2] = it.next();
            if (i3 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i4 = ((i3 * 3) + 1) >>> 1;
                if (i4 <= i3) {
                    i4 = 2147483645;
                    if (i3 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i4);
            } else if (!it.hasNext()) {
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i3);
                g60.u(objArrCopyOf2, "copyOf(...)");
                return objArrCopyOf2;
            }
            i2 = i3;
        }
    }

    public static long f(int i2, int i3, int i4) {
        return d(((i2 & 255) << 16) | (-16777216) | ((i3 & 255) << 8) | (i4 & 255));
    }

    public static final Object[] f0(Collection collection, Object[] objArr) {
        Object[] objArrCopyOf;
        g60.v(collection, "collection");
        objArr.getClass();
        int size = collection.size();
        int i2 = 0;
        if (size == 0) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        if (size <= objArr.length) {
            objArrCopyOf = objArr;
        } else {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
            g60.t(objNewInstance, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf = (Object[]) objNewInstance;
        }
        while (true) {
            int i3 = i2 + 1;
            objArrCopyOf[i2] = it.next();
            if (i3 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i4 = ((i3 * 3) + 1) >>> 1;
                if (i4 <= i3) {
                    i4 = 2147483645;
                    if (i3 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i4);
            } else if (!it.hasNext()) {
                if (objArrCopyOf == objArr) {
                    objArr[i3] = null;
                    return objArr;
                }
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i3);
                g60.u(objArrCopyOf2, "copyOf(...)");
                return objArrCopyOf2;
            }
            i2 = i3;
        }
    }

    public static final gl g(pl plVar) {
        if (plVar.c(d2.B) == null) {
            plVar = plVar.u(new t60(null));
        }
        return new gl(plVar);
    }

    public static final Bitmap.Config g0(int i2) {
        if (l40.a(i2, 0)) {
            return Bitmap.Config.ARGB_8888;
        }
        if (l40.a(i2, 1)) {
            return Bitmap.Config.ALPHA_8;
        }
        if (l40.a(i2, 2)) {
            return Bitmap.Config.RGB_565;
        }
        if (l40.a(i2, 3)) {
            return Bitmap.Config.RGBA_F16;
        }
        return l40.a(i2, 4) ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    public static final void h(final String str, final float f2, final hg hgVar, final ex exVar, sj sjVar, final int i2) {
        int i3;
        sjVar.V(354738375);
        if ((i2 & 6) == 0) {
            i3 = (sjVar.f(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= sjVar.c(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= sjVar.f(hgVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= sjVar.h(exVar) ? 2048 : 1024;
        }
        int i4 = i3;
        if ((i4 & 1171) == 1170 && sjVar.B()) {
            sjVar.P();
        } else {
            FillElement fillElement = c.a;
            sy0 sy0VarA = ry0.a(z7.e, d2.n, sjVar, 6);
            int i5 = sjVar.P;
            zr0 zr0VarM = sjVar.m();
            pk0 pk0VarZ = f60.z(sjVar, fillElement);
            lj.b.getClass();
            ck ckVar = kj.b;
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(ckVar);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, kj.e, sy0VarA);
            wk0.H(sjVar, kj.d, zr0VarM);
            u3 u3Var = kj.f;
            if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i5))) {
                z1.s(i5, sjVar, i5, u3Var);
            }
            wk0.H(sjVar, kj.c, pk0VarZ);
            d81 d81Var = ae1.a;
            hb1.b(str, null, sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar.k(d81Var)).n, sjVar, (i4 & 14) | 384, 0, 65530);
            String str2 = String.format(Locale.US, "%+.2f", Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1));
            vb1 vb1Var = ((zd1) sjVar.k(d81Var)).o;
            long j2 = m51.e;
            hb1.b(str2, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, vb1Var, sjVar, 384, 0, 65530);
            sjVar.p(true);
            p41 p41Var = p41.a;
            androidx.compose.material3.b.a(f2, exVar, null, false, hgVar, 0, null, p41.c(j2, j2, sjVar), null, sjVar, ((i4 >> 3) & 14) | ((i4 >> 6) & 112) | (57344 & (i4 << 6)));
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new gx() { // from class: g20
                @Override // defpackage.gx
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    wi0.h(str, f2, hgVar, exVar, (sj) obj, eo0.o(i2 | 1));
                    return ie1.a;
                }
            };
        }
    }

    public static final ev h0(int i2) {
        if (i2 == 1) {
            return new ev(2);
        }
        if (i2 == 2) {
            return new ev(1);
        }
        if (i2 == 17) {
            return new ev(3);
        }
        if (i2 == 33) {
            return new ev(5);
        }
        if (i2 == 66) {
            return new ev(4);
        }
        if (i2 != 130) {
            return null;
        }
        return new ev(6);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0336  */
    /* JADX WARN: Code duplicated, block: B:104:0x036b  */
    /* JADX WARN: Code duplicated, block: B:105:0x036d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0376  */
    /* JADX WARN: Code duplicated, block: B:112:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:113:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:118:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:59:0x0173  */
    /* JADX WARN: Code duplicated, block: B:60:0x0177  */
    /* JADX WARN: Code duplicated, block: B:65:0x0192  */
    /* JADX WARN: Code duplicated, block: B:68:0x0222  */
    /* JADX WARN: Code duplicated, block: B:69:0x0228  */
    /* JADX WARN: Code duplicated, block: B:74:0x0247  */
    /* JADX WARN: Code duplicated, block: B:83:0x0276  */
    /* JADX WARN: Code duplicated, block: B:89:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:92:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:93:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:96:0x0321  */
    /* JADX WARN: Code duplicated, block: B:97:0x0323  */
    public static final void i(final wq wqVar, xq xqVar, ex exVar, cx cxVar, sj sjVar, int i2) {
        int i3;
        int i4;
        xq xqVar2;
        or0 or0Var;
        int i5;
        int i6;
        int i7;
        ck ckVar;
        u3 u3Var;
        boolean zH;
        Object objK;
        final gm0 gm0Var;
        gm0 gm0Var2;
        boolean zH2;
        Object objK2;
        final gm0 gm0Var3;
        gm0 gm0Var4;
        Object objK3;
        gm0 gm0Var5;
        u3 u3Var2;
        final gm0 gm0Var6;
        boolean z;
        boolean zH3;
        Object objK4;
        boolean z2;
        Object objK5;
        int i8;
        xq xqVar3;
        g60.v(wqVar, "history");
        sjVar.V(-658083536);
        if ((i2 & 6) == 0) {
            i3 = (sjVar.h(wqVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= sjVar.h(exVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= sjVar.h(cxVar) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && sjVar.B()) {
            sjVar.P();
            xqVar3 = xqVar;
        } else {
            sjVar.R();
            int i9 = i2 & 1;
            w4 w4Var = nj.a;
            if (i9 == 0 || sjVar.z()) {
                i4 = i3 & (-113);
                xqVar2 = new xq(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0);
            } else {
                sjVar.P();
                i4 = i3 & (-113);
                xqVar2 = xqVar;
            }
            sjVar.q();
            Context context = (Context) sjVar.k(i4.b);
            gm0 gm0VarR = wk0.r(wqVar.e, sjVar);
            sjVar.U(-2000545934);
            Object objK6 = sjVar.K();
            if (objK6 == w4Var) {
                objK6 = wk0.E(xqVar2, d2.M);
                sjVar.d0(objK6);
            }
            gm0 gm0Var7 = (gm0) objK6;
            sjVar.p(false);
            sjVar.U(-2000543863);
            Object objK7 = sjVar.K();
            if (objK7 == w4Var) {
                objK7 = go0.k(0);
                sjVar.d0(objK7);
            }
            or0 or0Var2 = (or0) objK7;
            sjVar.p(false);
            mk0 mk0Var = mk0.a;
            FillElement fillElement = c.b;
            long j2 = m51.a;
            it0 it0Var = yi0.f;
            pk0 pk0VarJ = hl0.j(hl0.l(a.b(fillElement, j2, it0Var)));
            ih ihVarA = gh.a(z7.b, d2.p, sjVar, 0);
            int i10 = sjVar.P;
            zr0 zr0VarM = sjVar.m();
            pk0 pk0VarZ = f60.z(sjVar, pk0VarJ);
            lj.b.getClass();
            ck ckVar2 = kj.b;
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(ckVar2);
            } else {
                sjVar.g0();
            }
            u3 u3Var3 = kj.e;
            wk0.H(sjVar, u3Var3, ihVarA);
            u3 u3Var4 = kj.d;
            wk0.H(sjVar, u3Var4, zr0VarM);
            u3 u3Var5 = kj.f;
            xq xqVar4 = xqVar2;
            if (sjVar.O) {
                or0Var = or0Var2;
            } else {
                or0Var = or0Var2;
                if (!g60.p(sjVar.K(), Integer.valueOf(i10))) {
                }
                u3 u3Var6 = kj.c;
                wk0.H(sjVar, u3Var6, pk0VarZ);
                FillElement fillElement2 = c.a;
                float f2 = 14;
                float f3 = 10;
                pk0 pk0VarB = b.b(fillElement2, f2, f3);
                sy0 sy0VarA = ry0.a(z7.e, d2.o, sjVar, 54);
                i5 = sjVar.P;
                zr0 zr0VarM2 = sjVar.m();
                pk0 pk0VarZ2 = f60.z(sjVar, pk0VarB);
                sjVar.X();
                i6 = i4;
                if (sjVar.O) {
                    sjVar.l(ckVar2);
                } else {
                    sjVar.g0();
                }
                wk0.H(sjVar, u3Var3, sy0VarA);
                wk0.H(sjVar, u3Var4, zr0VarM2);
                if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i5))) {
                    z1.s(i5, sjVar, i5, u3Var5);
                }
                wk0.H(sjVar, u3Var6, pk0VarZ2);
                String strA = o51.a(context, "Cancel");
                d81 d81Var = ae1.a;
                vb1 vb1Var = ((zd1) sjVar.k(d81Var)).h;
                long j3 = m51.j;
                or0 or0Var3 = or0Var;
                hb1.b(strA, f60.k(mk0Var, false, cxVar, 7), j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, vb1Var, sjVar, 384, 0, 65528);
                sy0 sy0VarA2 = ry0.a(new w7(f3), d2.n, sjVar, 6);
                i7 = sjVar.P;
                zr0 zr0VarM3 = sjVar.m();
                pk0 pk0VarZ3 = f60.z(sjVar, mk0Var);
                sjVar.X();
                if (sjVar.O) {
                    ckVar = ckVar2;
                    sjVar.l(ckVar);
                } else {
                    ckVar = ckVar2;
                    sjVar.g0();
                }
                wk0.H(sjVar, u3Var3, sy0VarA2);
                wk0.H(sjVar, u3Var4, zr0VarM3);
                if (sjVar.O && g60.p(sjVar.K(), Integer.valueOf(i7))) {
                    u3Var = u3Var5;
                } else {
                    u3Var = u3Var5;
                    z1.s(i7, sjVar, i7, u3Var);
                }
                wk0.H(sjVar, u3Var6, pk0VarZ3);
                boolean z3 = ((vq) gm0VarR.getValue()).a;
                sjVar.U(934371126);
                zH = sjVar.h(wqVar);
                objK = sjVar.K();
                if (!zH || objK == w4Var) {
                    final int i11 = 0;
                    gm0Var = gm0Var7;
                    objK = new cx() { // from class: d20
                        @Override // defpackage.cx
                        public final Object a() {
                            Object objRemoveLast;
                            switch (i11) {
                                case 0:
                                    gm0 gm0Var8 = gm0Var;
                                    xq xqVar5 = (xq) gm0Var8.getValue();
                                    wq wqVar2 = wqVar;
                                    wqVar2.getClass();
                                    g60.v(xqVar5, "currentSnapshot");
                                    ArrayDeque arrayDeque = wqVar2.b;
                                    if (arrayDeque.isEmpty()) {
                                        objRemoveLast = null;
                                    } else {
                                        wqVar2.c.addLast(xqVar5);
                                        objRemoveLast = arrayDeque.removeLast();
                                        wqVar2.a();
                                    }
                                    xq xqVar6 = (xq) objRemoveLast;
                                    if (xqVar6 != null) {
                                        gm0Var8.setValue(xqVar6);
                                    }
                                    break;
                                case 1:
                                    gm0 gm0Var9 = gm0Var;
                                    xq xqVar7 = (xq) wqVar.c((xq) gm0Var9.getValue());
                                    if (xqVar7 != null) {
                                        gm0Var9.setValue(xqVar7);
                                    }
                                    break;
                                default:
                                    wq wqVar3 = wqVar;
                                    gm0 gm0Var10 = gm0Var;
                                    Object obj = wq.f;
                                    if (obj == null || !xq.class.isInstance(obj)) {
                                        obj = null;
                                    }
                                    xq xqVar8 = (xq) obj;
                                    if (xqVar8 != null) {
                                        wi0.j(wqVar3, gm0Var10, xqVar8);
                                    }
                                    break;
                            }
                            return ie1.a;
                        }
                    };
                    sjVar.d0(objK);
                } else {
                    gm0Var = gm0Var7;
                }
                sjVar.p(false);
                gm0Var2 = gm0Var;
                a("↺", z3, false, (cx) objK, sjVar, 6, 4);
                boolean z4 = ((vq) gm0VarR.getValue()).b;
                sjVar.U(934375830);
                zH2 = sjVar.h(wqVar);
                objK2 = sjVar.K();
                if (!zH2 || objK2 == w4Var) {
                    final int i12 = 1;
                    gm0Var3 = gm0Var2;
                    objK2 = new cx() { // from class: d20
                        @Override // defpackage.cx
                        public final Object a() {
                            Object objRemoveLast;
                            switch (i12) {
                                case 0:
                                    gm0 gm0Var8 = gm0Var3;
                                    xq xqVar5 = (xq) gm0Var8.getValue();
                                    wq wqVar2 = wqVar;
                                    wqVar2.getClass();
                                    g60.v(xqVar5, "currentSnapshot");
                                    ArrayDeque arrayDeque = wqVar2.b;
                                    if (arrayDeque.isEmpty()) {
                                        objRemoveLast = null;
                                    } else {
                                        wqVar2.c.addLast(xqVar5);
                                        objRemoveLast = arrayDeque.removeLast();
                                        wqVar2.a();
                                    }
                                    xq xqVar6 = (xq) objRemoveLast;
                                    if (xqVar6 != null) {
                                        gm0Var8.setValue(xqVar6);
                                    }
                                    break;
                                case 1:
                                    gm0 gm0Var9 = gm0Var3;
                                    xq xqVar7 = (xq) wqVar.c((xq) gm0Var9.getValue());
                                    if (xqVar7 != null) {
                                        gm0Var9.setValue(xqVar7);
                                    }
                                    break;
                                default:
                                    wq wqVar3 = wqVar;
                                    gm0 gm0Var10 = gm0Var3;
                                    Object obj = wq.f;
                                    if (obj == null || !xq.class.isInstance(obj)) {
                                        obj = null;
                                    }
                                    xq xqVar8 = (xq) obj;
                                    if (xqVar8 != null) {
                                        wi0.j(wqVar3, gm0Var10, xqVar8);
                                    }
                                    break;
                            }
                            return ie1.a;
                        }
                    };
                    sjVar.d0(objK2);
                } else {
                    gm0Var3 = gm0Var2;
                }
                sjVar.p(false);
                gm0Var4 = gm0Var3;
                a("↻", z4, false, (cx) objK2, sjVar, 6, 4);
                sjVar.U(934380121);
                objK3 = sjVar.K();
                if (objK3 == w4Var) {
                    gm0Var5 = gm0Var4;
                    objK3 = new qb(gm0Var5, 6);
                    sjVar.d0(objK3);
                } else {
                    gm0Var5 = gm0Var4;
                }
                sjVar.p(false);
                u3Var2 = u3Var;
                gm0Var6 = gm0Var5;
                a("Copy", true, false, (cx) objK3, sjVar, 3126, 4);
                if (wq.f != null) {
                    z = true;
                } else {
                    z = false;
                }
                sjVar.U(934385720);
                zH3 = sjVar.h(wqVar);
                objK4 = sjVar.K();
                if (zH3 || objK4 == w4Var) {
                    final int i13 = 2;
                    objK4 = new cx() { // from class: d20
                        @Override // defpackage.cx
                        public final Object a() {
                            Object objRemoveLast;
                            switch (i13) {
                                case 0:
                                    gm0 gm0Var8 = gm0Var6;
                                    xq xqVar5 = (xq) gm0Var8.getValue();
                                    wq wqVar2 = wqVar;
                                    wqVar2.getClass();
                                    g60.v(xqVar5, "currentSnapshot");
                                    ArrayDeque arrayDeque = wqVar2.b;
                                    if (arrayDeque.isEmpty()) {
                                        objRemoveLast = null;
                                    } else {
                                        wqVar2.c.addLast(xqVar5);
                                        objRemoveLast = arrayDeque.removeLast();
                                        wqVar2.a();
                                    }
                                    xq xqVar6 = (xq) objRemoveLast;
                                    if (xqVar6 != null) {
                                        gm0Var8.setValue(xqVar6);
                                    }
                                    break;
                                case 1:
                                    gm0 gm0Var9 = gm0Var6;
                                    xq xqVar7 = (xq) wqVar.c((xq) gm0Var9.getValue());
                                    if (xqVar7 != null) {
                                        gm0Var9.setValue(xqVar7);
                                    }
                                    break;
                                default:
                                    wq wqVar3 = wqVar;
                                    gm0 gm0Var10 = gm0Var6;
                                    Object obj = wq.f;
                                    if (obj == null || !xq.class.isInstance(obj)) {
                                        obj = null;
                                    }
                                    xq xqVar8 = (xq) obj;
                                    if (xqVar8 != null) {
                                        wi0.j(wqVar3, gm0Var10, xqVar8);
                                    }
                                    break;
                            }
                            return ie1.a;
                        }
                    };
                    sjVar.d0(objK4);
                }
                sjVar.p(false);
                a("Paste", z, false, (cx) objK4, sjVar, 6, 4);
                sjVar.p(true);
                float f4 = 16;
                sjVar.U(539474296);
                if ((i6 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objK5 = sjVar.K();
                if (z2 || objK5 == w4Var) {
                    objK5 = new rb(2, exVar, gm0Var6);
                    sjVar.d0(objK5);
                }
                sjVar.p(false);
                hm.e(f60.k(mk0Var, false, (cx) objK5, 7), f4, null, true, wi.a, sjVar, 27696, 4);
                sjVar.p(true);
                pk0 pk0VarB2 = a.b(g60.z(b.a(jh.a().h(fillElement2), 12), oy0.a(18)), m51.b, it0Var);
                cj0 cj0VarE = aa.e(d2.i);
                i8 = sjVar.P;
                zr0 zr0VarM4 = sjVar.m();
                pk0 pk0VarZ4 = f60.z(sjVar, pk0VarB2);
                sjVar.X();
                if (sjVar.O) {
                    sjVar.l(ckVar);
                } else {
                    sjVar.g0();
                }
                wk0.H(sjVar, u3Var3, cj0VarE);
                wk0.H(sjVar, u3Var4, zr0VarM4);
                if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i8))) {
                    z1.s(i8, sjVar, i8, u3Var2);
                }
                wk0.H(sjVar, u3Var6, pk0VarZ4);
                hb1.b(String.format(Locale.US, "EV %+.2f · Contrast %+.2f · Sat %+.2f · Filter #%d", Arrays.copyOf(new Object[]{Float.valueOf(((xq) gm0Var6.getValue()).a), Float.valueOf(((xq) gm0Var6.getValue()).b), Float.valueOf(((xq) gm0Var6.getValue()).c), Integer.valueOf(((xq) gm0Var6.getValue()).g)}, 4)), null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar.k(d81Var)).l, sjVar, 384, 0, 65530);
                sjVar.p(true);
                hm.e(b.b(fillElement2, f2, 8), 24, null, false, W(-1716045755, new ys(wqVar, or0Var3, gm0Var6), sjVar), sjVar, 24630, 12);
                sjVar.p(true);
                xqVar3 = xqVar4;
            }
            z1.s(i10, sjVar, i10, u3Var5);
            u3 u3Var7 = kj.c;
            wk0.H(sjVar, u3Var7, pk0VarZ);
            FillElement fillElement3 = c.a;
            float f5 = 14;
            float f6 = 10;
            pk0 pk0VarB3 = b.b(fillElement3, f5, f6);
            sy0 sy0VarA3 = ry0.a(z7.e, d2.o, sjVar, 54);
            i5 = sjVar.P;
            zr0 zr0VarM5 = sjVar.m();
            pk0 pk0VarZ5 = f60.z(sjVar, pk0VarB3);
            sjVar.X();
            i6 = i4;
            if (sjVar.O) {
                sjVar.l(ckVar2);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, u3Var3, sy0VarA3);
            wk0.H(sjVar, u3Var4, zr0VarM5);
            if (sjVar.O) {
                z1.s(i5, sjVar, i5, u3Var5);
            } else {
                z1.s(i5, sjVar, i5, u3Var5);
            }
            wk0.H(sjVar, u3Var7, pk0VarZ5);
            String strA2 = o51.a(context, "Cancel");
            d81 d81Var2 = ae1.a;
            vb1 vb1Var2 = ((zd1) sjVar.k(d81Var2)).h;
            long j4 = m51.j;
            or0 or0Var4 = or0Var;
            hb1.b(strA2, f60.k(mk0Var, false, cxVar, 7), j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, vb1Var2, sjVar, 384, 0, 65528);
            sy0 sy0VarA4 = ry0.a(new w7(f6), d2.n, sjVar, 6);
            i7 = sjVar.P;
            zr0 zr0VarM6 = sjVar.m();
            pk0 pk0VarZ6 = f60.z(sjVar, mk0Var);
            sjVar.X();
            if (sjVar.O) {
                ckVar = ckVar2;
                sjVar.l(ckVar);
            } else {
                ckVar = ckVar2;
                sjVar.g0();
            }
            wk0.H(sjVar, u3Var3, sy0VarA4);
            wk0.H(sjVar, u3Var4, zr0VarM6);
            if (sjVar.O) {
                u3Var = u3Var5;
                z1.s(i7, sjVar, i7, u3Var);
            } else {
                u3Var = u3Var5;
                z1.s(i7, sjVar, i7, u3Var);
            }
            wk0.H(sjVar, u3Var7, pk0VarZ6);
            boolean z5 = ((vq) gm0VarR.getValue()).a;
            sjVar.U(934371126);
            zH = sjVar.h(wqVar);
            objK = sjVar.K();
            if (zH) {
                final int i14 = 0;
                gm0Var = gm0Var7;
                objK = new cx() { // from class: d20
                    @Override // defpackage.cx
                    public final Object a() {
                        Object objRemoveLast;
                        switch (i14) {
                            case 0:
                                gm0 gm0Var8 = gm0Var;
                                xq xqVar5 = (xq) gm0Var8.getValue();
                                wq wqVar2 = wqVar;
                                wqVar2.getClass();
                                g60.v(xqVar5, "currentSnapshot");
                                ArrayDeque arrayDeque = wqVar2.b;
                                if (arrayDeque.isEmpty()) {
                                    objRemoveLast = null;
                                } else {
                                    wqVar2.c.addLast(xqVar5);
                                    objRemoveLast = arrayDeque.removeLast();
                                    wqVar2.a();
                                }
                                xq xqVar6 = (xq) objRemoveLast;
                                if (xqVar6 != null) {
                                    gm0Var8.setValue(xqVar6);
                                }
                                break;
                            case 1:
                                gm0 gm0Var9 = gm0Var;
                                xq xqVar7 = (xq) wqVar.c((xq) gm0Var9.getValue());
                                if (xqVar7 != null) {
                                    gm0Var9.setValue(xqVar7);
                                }
                                break;
                            default:
                                wq wqVar3 = wqVar;
                                gm0 gm0Var10 = gm0Var;
                                Object obj = wq.f;
                                if (obj == null || !xq.class.isInstance(obj)) {
                                    obj = null;
                                }
                                xq xqVar8 = (xq) obj;
                                if (xqVar8 != null) {
                                    wi0.j(wqVar3, gm0Var10, xqVar8);
                                }
                                break;
                        }
                        return ie1.a;
                    }
                };
                sjVar.d0(objK);
            } else {
                final int i15 = 0;
                gm0Var = gm0Var7;
                objK = new cx() { // from class: d20
                    @Override // defpackage.cx
                    public final Object a() {
                        Object objRemoveLast;
                        switch (i15) {
                            case 0:
                                gm0 gm0Var8 = gm0Var;
                                xq xqVar5 = (xq) gm0Var8.getValue();
                                wq wqVar2 = wqVar;
                                wqVar2.getClass();
                                g60.v(xqVar5, "currentSnapshot");
                                ArrayDeque arrayDeque = wqVar2.b;
                                if (arrayDeque.isEmpty()) {
                                    objRemoveLast = null;
                                } else {
                                    wqVar2.c.addLast(xqVar5);
                                    objRemoveLast = arrayDeque.removeLast();
                                    wqVar2.a();
                                }
                                xq xqVar6 = (xq) objRemoveLast;
                                if (xqVar6 != null) {
                                    gm0Var8.setValue(xqVar6);
                                }
                                break;
                            case 1:
                                gm0 gm0Var9 = gm0Var;
                                xq xqVar7 = (xq) wqVar.c((xq) gm0Var9.getValue());
                                if (xqVar7 != null) {
                                    gm0Var9.setValue(xqVar7);
                                }
                                break;
                            default:
                                wq wqVar3 = wqVar;
                                gm0 gm0Var10 = gm0Var;
                                Object obj = wq.f;
                                if (obj == null || !xq.class.isInstance(obj)) {
                                    obj = null;
                                }
                                xq xqVar8 = (xq) obj;
                                if (xqVar8 != null) {
                                    wi0.j(wqVar3, gm0Var10, xqVar8);
                                }
                                break;
                        }
                        return ie1.a;
                    }
                };
                sjVar.d0(objK);
            }
            sjVar.p(false);
            gm0Var2 = gm0Var;
            a("↺", z5, false, (cx) objK, sjVar, 6, 4);
            boolean z6 = ((vq) gm0VarR.getValue()).b;
            sjVar.U(934375830);
            zH2 = sjVar.h(wqVar);
            objK2 = sjVar.K();
            if (zH2) {
                final int i16 = 1;
                gm0Var3 = gm0Var2;
                objK2 = new cx() { // from class: d20
                    @Override // defpackage.cx
                    public final Object a() {
                        Object objRemoveLast;
                        switch (i16) {
                            case 0:
                                gm0 gm0Var8 = gm0Var3;
                                xq xqVar5 = (xq) gm0Var8.getValue();
                                wq wqVar2 = wqVar;
                                wqVar2.getClass();
                                g60.v(xqVar5, "currentSnapshot");
                                ArrayDeque arrayDeque = wqVar2.b;
                                if (arrayDeque.isEmpty()) {
                                    objRemoveLast = null;
                                } else {
                                    wqVar2.c.addLast(xqVar5);
                                    objRemoveLast = arrayDeque.removeLast();
                                    wqVar2.a();
                                }
                                xq xqVar6 = (xq) objRemoveLast;
                                if (xqVar6 != null) {
                                    gm0Var8.setValue(xqVar6);
                                }
                                break;
                            case 1:
                                gm0 gm0Var9 = gm0Var3;
                                xq xqVar7 = (xq) wqVar.c((xq) gm0Var9.getValue());
                                if (xqVar7 != null) {
                                    gm0Var9.setValue(xqVar7);
                                }
                                break;
                            default:
                                wq wqVar3 = wqVar;
                                gm0 gm0Var10 = gm0Var3;
                                Object obj = wq.f;
                                if (obj == null || !xq.class.isInstance(obj)) {
                                    obj = null;
                                }
                                xq xqVar8 = (xq) obj;
                                if (xqVar8 != null) {
                                    wi0.j(wqVar3, gm0Var10, xqVar8);
                                }
                                break;
                        }
                        return ie1.a;
                    }
                };
                sjVar.d0(objK2);
            } else {
                final int i17 = 1;
                gm0Var3 = gm0Var2;
                objK2 = new cx() { // from class: d20
                    @Override // defpackage.cx
                    public final Object a() {
                        Object objRemoveLast;
                        switch (i17) {
                            case 0:
                                gm0 gm0Var8 = gm0Var3;
                                xq xqVar5 = (xq) gm0Var8.getValue();
                                wq wqVar2 = wqVar;
                                wqVar2.getClass();
                                g60.v(xqVar5, "currentSnapshot");
                                ArrayDeque arrayDeque = wqVar2.b;
                                if (arrayDeque.isEmpty()) {
                                    objRemoveLast = null;
                                } else {
                                    wqVar2.c.addLast(xqVar5);
                                    objRemoveLast = arrayDeque.removeLast();
                                    wqVar2.a();
                                }
                                xq xqVar6 = (xq) objRemoveLast;
                                if (xqVar6 != null) {
                                    gm0Var8.setValue(xqVar6);
                                }
                                break;
                            case 1:
                                gm0 gm0Var9 = gm0Var3;
                                xq xqVar7 = (xq) wqVar.c((xq) gm0Var9.getValue());
                                if (xqVar7 != null) {
                                    gm0Var9.setValue(xqVar7);
                                }
                                break;
                            default:
                                wq wqVar3 = wqVar;
                                gm0 gm0Var10 = gm0Var3;
                                Object obj = wq.f;
                                if (obj == null || !xq.class.isInstance(obj)) {
                                    obj = null;
                                }
                                xq xqVar8 = (xq) obj;
                                if (xqVar8 != null) {
                                    wi0.j(wqVar3, gm0Var10, xqVar8);
                                }
                                break;
                        }
                        return ie1.a;
                    }
                };
                sjVar.d0(objK2);
            }
            sjVar.p(false);
            gm0Var4 = gm0Var3;
            a("↻", z6, false, (cx) objK2, sjVar, 6, 4);
            sjVar.U(934380121);
            objK3 = sjVar.K();
            if (objK3 == w4Var) {
                gm0Var5 = gm0Var4;
                objK3 = new qb(gm0Var5, 6);
                sjVar.d0(objK3);
            } else {
                gm0Var5 = gm0Var4;
            }
            sjVar.p(false);
            u3Var2 = u3Var;
            gm0Var6 = gm0Var5;
            a("Copy", true, false, (cx) objK3, sjVar, 3126, 4);
            if (wq.f != null) {
                z = true;
            } else {
                z = false;
            }
            sjVar.U(934385720);
            zH3 = sjVar.h(wqVar);
            objK4 = sjVar.K();
            if (zH3) {
                final int i18 = 2;
                objK4 = new cx() { // from class: d20
                    @Override // defpackage.cx
                    public final Object a() {
                        Object objRemoveLast;
                        switch (i18) {
                            case 0:
                                gm0 gm0Var8 = gm0Var6;
                                xq xqVar5 = (xq) gm0Var8.getValue();
                                wq wqVar2 = wqVar;
                                wqVar2.getClass();
                                g60.v(xqVar5, "currentSnapshot");
                                ArrayDeque arrayDeque = wqVar2.b;
                                if (arrayDeque.isEmpty()) {
                                    objRemoveLast = null;
                                } else {
                                    wqVar2.c.addLast(xqVar5);
                                    objRemoveLast = arrayDeque.removeLast();
                                    wqVar2.a();
                                }
                                xq xqVar6 = (xq) objRemoveLast;
                                if (xqVar6 != null) {
                                    gm0Var8.setValue(xqVar6);
                                }
                                break;
                            case 1:
                                gm0 gm0Var9 = gm0Var6;
                                xq xqVar7 = (xq) wqVar.c((xq) gm0Var9.getValue());
                                if (xqVar7 != null) {
                                    gm0Var9.setValue(xqVar7);
                                }
                                break;
                            default:
                                wq wqVar3 = wqVar;
                                gm0 gm0Var10 = gm0Var6;
                                Object obj = wq.f;
                                if (obj == null || !xq.class.isInstance(obj)) {
                                    obj = null;
                                }
                                xq xqVar8 = (xq) obj;
                                if (xqVar8 != null) {
                                    wi0.j(wqVar3, gm0Var10, xqVar8);
                                }
                                break;
                        }
                        return ie1.a;
                    }
                };
                sjVar.d0(objK4);
            } else {
                final int i19 = 2;
                objK4 = new cx() { // from class: d20
                    @Override // defpackage.cx
                    public final Object a() {
                        Object objRemoveLast;
                        switch (i19) {
                            case 0:
                                gm0 gm0Var8 = gm0Var6;
                                xq xqVar5 = (xq) gm0Var8.getValue();
                                wq wqVar2 = wqVar;
                                wqVar2.getClass();
                                g60.v(xqVar5, "currentSnapshot");
                                ArrayDeque arrayDeque = wqVar2.b;
                                if (arrayDeque.isEmpty()) {
                                    objRemoveLast = null;
                                } else {
                                    wqVar2.c.addLast(xqVar5);
                                    objRemoveLast = arrayDeque.removeLast();
                                    wqVar2.a();
                                }
                                xq xqVar6 = (xq) objRemoveLast;
                                if (xqVar6 != null) {
                                    gm0Var8.setValue(xqVar6);
                                }
                                break;
                            case 1:
                                gm0 gm0Var9 = gm0Var6;
                                xq xqVar7 = (xq) wqVar.c((xq) gm0Var9.getValue());
                                if (xqVar7 != null) {
                                    gm0Var9.setValue(xqVar7);
                                }
                                break;
                            default:
                                wq wqVar3 = wqVar;
                                gm0 gm0Var10 = gm0Var6;
                                Object obj = wq.f;
                                if (obj == null || !xq.class.isInstance(obj)) {
                                    obj = null;
                                }
                                xq xqVar8 = (xq) obj;
                                if (xqVar8 != null) {
                                    wi0.j(wqVar3, gm0Var10, xqVar8);
                                }
                                break;
                        }
                        return ie1.a;
                    }
                };
                sjVar.d0(objK4);
            }
            sjVar.p(false);
            a("Paste", z, false, (cx) objK4, sjVar, 6, 4);
            sjVar.p(true);
            float f7 = 16;
            sjVar.U(539474296);
            if ((i6 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            objK5 = sjVar.K();
            if (z2) {
                objK5 = new rb(2, exVar, gm0Var6);
                sjVar.d0(objK5);
            } else {
                objK5 = new rb(2, exVar, gm0Var6);
                sjVar.d0(objK5);
            }
            sjVar.p(false);
            hm.e(f60.k(mk0Var, false, (cx) objK5, 7), f7, null, true, wi.a, sjVar, 27696, 4);
            sjVar.p(true);
            pk0 pk0VarB4 = a.b(g60.z(b.a(jh.a().h(fillElement3), 12), oy0.a(18)), m51.b, it0Var);
            cj0 cj0VarE2 = aa.e(d2.i);
            i8 = sjVar.P;
            zr0 zr0VarM7 = sjVar.m();
            pk0 pk0VarZ7 = f60.z(sjVar, pk0VarB4);
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(ckVar);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, u3Var3, cj0VarE2);
            wk0.H(sjVar, u3Var4, zr0VarM7);
            if (sjVar.O) {
                z1.s(i8, sjVar, i8, u3Var2);
            } else {
                z1.s(i8, sjVar, i8, u3Var2);
            }
            wk0.H(sjVar, u3Var7, pk0VarZ7);
            hb1.b(String.format(Locale.US, "EV %+.2f · Contrast %+.2f · Sat %+.2f · Filter #%d", Arrays.copyOf(new Object[]{Float.valueOf(((xq) gm0Var6.getValue()).a), Float.valueOf(((xq) gm0Var6.getValue()).b), Float.valueOf(((xq) gm0Var6.getValue()).c), Integer.valueOf(((xq) gm0Var6.getValue()).g)}, 4)), null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar.k(d81Var2)).l, sjVar, 384, 0, 65530);
            sjVar.p(true);
            hm.e(b.b(fillElement3, f5, 8), 24, null, false, W(-1716045755, new ys(wqVar, or0Var4, gm0Var6), sjVar), sjVar, 24630, 12);
            sjVar.p(true);
            xqVar3 = xqVar4;
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new e20(wqVar, xqVar3, exVar, cxVar, i2);
        }
    }

    public static final long i0(long j2) {
        return go0.a((int) (j2 >> 32), (int) (j2 & 4294967295L));
    }

    public static final void j(wq wqVar, gm0 gm0Var, xq xqVar) {
        wqVar.b((xq) gm0Var.getValue());
        gm0Var.setValue(xqVar);
    }

    public static String j0(int i2) {
        if (C(i2, 1)) {
            return "Hyphens.None";
        }
        if (C(i2, 2)) {
            return "Hyphens.Auto";
        }
        return C(i2, Integer.MIN_VALUE) ? "Hyphens.Unspecified" : "Invalid";
    }

    public static final void k(pk0 pk0Var, float f2, long j2, sj sjVar, int i2) {
        int i3;
        sjVar.V(75144485);
        if ((i2 & 6) == 0) {
            i3 = (sjVar.f(pk0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= sjVar.c(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= sjVar.e(j2) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && sjVar.B()) {
            sjVar.P();
        } else {
            sjVar.R();
            if ((i2 & 1) != 0 && !sjVar.z()) {
                sjVar.P();
            }
            sjVar.q();
            pk0 pk0VarC = c.c(pk0Var.h(c.a), f2);
            boolean z = true;
            boolean z2 = (i3 & 112) == 32;
            if ((((i3 & 896) ^ 384) <= 256 || !sjVar.e(j2)) && (i3 & 384) != 256) {
                z = false;
            }
            boolean z3 = z2 | z;
            Object objK = sjVar.K();
            if (z3 || objK == nj.a) {
                objK = new yo(f2, j2);
                sjVar.d0(objK);
            }
            f60.b(pk0VarC, (ex) objK, sjVar, 0);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new zo(pk0Var, f2, j2, i2);
        }
    }

    public static final yr0 k0(dv0[] dv0VarArr, zr0 zr0Var, zr0 zr0Var2) {
        xr0 xr0Var = new xr0(yr0.g);
        for (dv0 dv0Var : dv0VarArr) {
            bv0 bv0Var = dv0Var.a;
            if (dv0Var.f || !((yr0) zr0Var).containsKey(bv0Var)) {
                xr0Var.put(bv0Var, bv0Var.c(dv0Var, (ue1) ((yr0) zr0Var2).get(bv0Var)));
            }
        }
        return xr0Var.a();
    }

    public static final long l(int i2, int i3) {
        return (((long) i3) & 4294967295L) | (((long) i2) << 32);
    }

    public static void l0(ByteArrayOutputStream byteArrayOutputStream, long j2, int i2) throws IOException {
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i3] = (byte) ((j2 >> (i3 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    /* JADX WARN: Code duplicated, block: B:210:0x0398  */
    /* JADX WARN: Code duplicated, block: B:211:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:254:0x0423  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [u7] */
    /* JADX WARN: Type inference failed for: r11v6 */
    public static final void m(pk0 pk0Var, za0 za0Var, ar0 ar0Var, boolean z, um umVar, boolean z2, int i2, h9 h9Var, y7 y7Var, i9 i9Var, u7 u7Var, ex exVar, sj sjVar, int i3, int i4) {
        int i5;
        i9 i9Var2;
        boolean z3;
        int i6;
        w4 w4Var;
        ha0 ha0Var;
        LayoutDirection layoutDirection;
        int i7;
        fa faVar;
        boolean z4;
        Object objK;
        ?? r11;
        int i8;
        sj sjVar2 = sjVar;
        w4 w4Var2 = nj.a;
        sjVar2.V(620764179);
        if ((i3 & 6) == 0) {
            i5 = (sjVar2.f(pk0Var) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= sjVar2.f(za0Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= sjVar2.f(ar0Var) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= sjVar2.g(z) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= sjVar2.g(true) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i5 |= sjVar2.f(umVar) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= sjVar2.g(z2) ? 1048576 : 524288;
        }
        int i9 = i5 | 12582912;
        if ((i3 & 100663296) == 0) {
            i9 |= sjVar2.f(h9Var) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i9 |= sjVar2.f(y7Var) ? 536870912 : 268435456;
        }
        int i10 = i4 | 54;
        if ((i4 & 384) == 0) {
            i10 |= sjVar2.h(exVar) ? 256 : 128;
        }
        int i11 = i10;
        if ((i9 & 306783379) == 306783378 && (i11 & 147) == 146 && sjVar.B()) {
            sjVar.P();
            i8 = i2;
            i9Var2 = i9Var;
            r11 = u7Var;
        } else {
            int i12 = (i9 >> 3) & 14;
            int i13 = i12 | ((i11 >> 3) & 112);
            gm0 gm0VarF = wk0.F(exVar, sjVar);
            boolean z5 = (((i13 & 14) ^ 6) > 4 && sjVar2.f(za0Var)) || (i13 & 6) == 4;
            Object objK2 = sjVar.K();
            if (z5 || objK2 == w4Var2) {
                f90 f90Var = new f90();
                f90Var.a = go0.k(Integer.MAX_VALUE);
                f90Var.b = go0.k(Integer.MAX_VALUE);
                s90 s90Var = new s90(gm0VarF, 1);
                d2 d2Var = d2.K;
                p7 p7Var = e61.a;
                objK2 = new na0(0, 0, m71.class, new xn(new u8(new xn(s90Var, d2Var), za0Var, f90Var, 4), d2Var), "value", "getValue()Ljava/lang/Object;");
                sjVar2.d0(objK2);
            }
            j70 j70Var = (j70) objK2;
            int i14 = i12 | ((i9 >> 9) & 112);
            boolean z6 = ((((i14 & 112) ^ 48) > 32 && sjVar2.g(true)) || (i14 & 48) == 32) | ((((i14 & 14) ^ 6) > 4 && sjVar2.f(za0Var)) || (i14 & 6) == 4);
            Object objK3 = sjVar.K();
            if (z6 || objK3 == w4Var2) {
                objK3 = new ca0(za0Var);
                sjVar2.d0(objK3);
            }
            ca0 ca0Var = (ca0) objK3;
            Object objK4 = sjVar.K();
            if (objK4 == w4Var2) {
                fk fkVar = new fk(g60.B(sjVar));
                sjVar2.d0(fkVar);
                objK4 = fkVar;
            }
            gl glVar = ((fk) objK4).d;
            c30 c30Var = (c30) sjVar2.k(dk.e);
            boolean z7 = !((Boolean) sjVar2.k(dk.t)).booleanValue();
            int i15 = i9 & 7168;
            int i16 = i9 >> 6;
            int i17 = i11 << 21;
            int i18 = (i9 & 65520) | (i16 & 458752) | (i16 & 3670016) | (i17 & 29360128) | (i17 & 234881024) | (i9 & 1879048192);
            int i19 = i9;
            i9Var2 = null;
            boolean zF = ((((i18 & 1879048192) ^ 805306368) > 536870912 && sjVar2.f(y7Var)) || (i18 & 805306368) == 536870912) | ((((i18 & 896) ^ 384) > 256 && sjVar2.f(ar0Var)) || (i18 & 384) == 256) | ((((i18 & 112) ^ 48) > 32 && sjVar2.f(za0Var)) || (i18 & 48) == 32) | ((((i18 & 7168) ^ 3072) > 2048 && sjVar2.g(z)) || (i18 & 3072) == 2048) | ((((i18 & 57344) ^ 24576) > 16384 && sjVar2.g(true)) || (i18 & 24576) == 16384) | ((((i18 & 3670016) ^ 1572864) > 1048576 && sjVar2.f(h9Var)) || (i18 & 1572864) == 1048576) | (((i18 & 29360128) ^ 12582912) > 8388608 && sjVar2.f(null)) | (((i18 & 234881024) ^ 100663296) > 67108864 && sjVar2.f(null)) | sjVar2.f(c30Var) | sjVar2.g(z7);
            Object objK5 = sjVar.K();
            if (zF || objK5 == w4Var2) {
                z3 = true;
                i6 = 0;
                qa0 qa0Var = new qa0(za0Var, ar0Var, z, j70Var, y7Var, null, z7, 0, glVar, c30Var, h9Var, null);
                sjVar2 = sjVar;
                sjVar2.d0(qa0Var);
                objK5 = qa0Var;
            } else {
                i6 = 0;
                z3 = true;
            }
            gx gxVar = (gx) objK5;
            Orientation orientation = Orientation.d;
            pk0 pk0VarA = androidx.compose.foundation.lazy.layout.c.a(pk0Var.h(za0Var.k).h(za0Var.l), j70Var, ca0Var, orientation, z2, z);
            int i20 = i12 | ((i19 >> 18) & 112);
            int i21 = i6;
            boolean z8 = ((((i20 & 112) ^ 48) <= 32 || !sjVar2.d(i21)) ? false : z3) | (((((i20 & 14) ^ 6) <= 4 || !sjVar2.f(za0Var)) && (i20 & 6) != 4) ? false : z3);
            Object objK6 = sjVar.K();
            if (z8) {
                w4Var = w4Var2;
            } else {
                w4Var = w4Var2;
                if (objK6 == w4Var) {
                }
                ha0Var = (ha0) objK6;
                layoutDirection = (LayoutDirection) sjVar2.k(dk.l);
                i7 = 512 | i15 | (i19 & 3670016);
                faVar = za0Var.n;
                if (z2) {
                    sjVar2.U(-1890632411);
                    boolean z9 = (((((i7 & 112) ^ 48) > 32 || !sjVar2.f(ha0Var)) && (i7 & 48) != 32) ? false : z3) | (((((i7 & 896) ^ 384) > 256 || !sjVar2.f(faVar)) && (i7 & 384) != 256) ? false : z3) | (((((i7 & 7168) ^ 3072) > 2048 || !sjVar2.g(z)) && (i7 & 3072) != 2048) ? false : z3) | (((((i7 & 57344) ^ 24576) > 16384 || !sjVar2.f(layoutDirection)) && (i7 & 24576) != 16384) ? false : z3);
                    if ((((i7 & 458752) ^ 196608) > 131072 || !sjVar2.f(orientation)) && (i7 & 196608) != 131072) {
                    }
                    z4 = z9 | z3;
                    objK = sjVar.K();
                    if (z4 || objK == w4Var) {
                        j90 j90Var = new j90(ha0Var, faVar, z, layoutDirection, orientation);
                        sjVar2.d0(j90Var);
                        objK = j90Var;
                    }
                    pk0VarA = pk0VarA.h((j90) objK);
                    sjVar2.p(false);
                } else {
                    sjVar2.U(-1890658823);
                    sjVar2.p(false);
                }
                od1.m(j70Var, eo0.m(pk0VarA.h(za0Var.m.i), za0Var, orientation, z2, z, umVar, za0Var.f, sjVar), za0Var.o, gxVar, sjVar, 0);
                r11 = i9Var2;
                i8 = 0;
            }
            objK6 = new ha0(za0Var, i21);
            sjVar2.d0(objK6);
            ha0Var = (ha0) objK6;
            layoutDirection = (LayoutDirection) sjVar2.k(dk.l);
            i7 = 512 | i15 | (i19 & 3670016);
            faVar = za0Var.n;
            if (z2) {
                sjVar2.U(-1890658823);
                sjVar2.p(false);
            } else {
                sjVar2.U(-1890632411);
                boolean z10 = (((((i7 & 112) ^ 48) > 32 || !sjVar2.f(ha0Var)) && (i7 & 48) != 32) ? false : z3) | (((((i7 & 896) ^ 384) > 256 || !sjVar2.f(faVar)) && (i7 & 384) != 256) ? false : z3) | (((((i7 & 7168) ^ 3072) > 2048 || !sjVar2.g(z)) && (i7 & 3072) != 2048) ? false : z3) | (((((i7 & 57344) ^ 24576) > 16384 || !sjVar2.f(layoutDirection)) && (i7 & 24576) != 16384) ? false : z3);
                z3 = ((i7 & 458752) ^ 196608) > 131072 ? false : false;
                z4 = z10 | z3;
                objK = sjVar.K();
                if (z4) {
                    j90 j90Var2 = new j90(ha0Var, faVar, z, layoutDirection, orientation);
                    sjVar2.d0(j90Var2);
                    objK = j90Var2;
                } else {
                    j90 j90Var3 = new j90(ha0Var, faVar, z, layoutDirection, orientation);
                    sjVar2.d0(j90Var3);
                    objK = j90Var3;
                }
                pk0VarA = pk0VarA.h((j90) objK);
                sjVar2.p(false);
            }
            od1.m(j70Var, eo0.m(pk0VarA.h(za0Var.m.i), za0Var, orientation, z2, z, umVar, za0Var.f, sjVar), za0Var.o, gxVar, sjVar, 0);
            r11 = i9Var2;
            i8 = 0;
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new oa0(pk0Var, za0Var, ar0Var, z, umVar, z2, i8, h9Var, y7Var, i9Var2, r11, exVar, i3, i4);
        }
    }

    public static void m0(ByteArrayOutputStream byteArrayOutputStream, int i2) throws IOException {
        l0(byteArrayOutputStream, i2, 2);
    }

    public static final void n(q81 q81Var, pk0 pk0Var, gx gxVar, sj sjVar, int i2) {
        int i3;
        sjVar.V(-511989831);
        if ((i2 & 6) == 0) {
            i3 = (sjVar.h(q81Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= sjVar.f(pk0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= sjVar.h(gxVar) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && sjVar.B()) {
            sjVar.P();
        } else {
            int i4 = sjVar.P;
            qj qjVarZ = hm.Z(sjVar);
            pk0 pk0VarZ = f60.z(sjVar, pk0Var);
            zr0 zr0VarM = sjVar.m();
            ck ckVar = ck.w;
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(ckVar);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, q81Var.c, q81Var);
            wk0.H(sjVar, q81Var.d, qjVarZ);
            wk0.H(sjVar, q81Var.e, gxVar);
            lj.b.getClass();
            wk0.H(sjVar, kj.d, zr0VarM);
            wk0.H(sjVar, kj.c, pk0VarZ);
            u3 u3Var = kj.f;
            if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i4))) {
                z1.s(i4, sjVar, i4, u3Var);
            }
            sjVar.p(true);
            if (sjVar.B()) {
                sjVar.U(-26502501);
                sjVar.p(false);
            } else {
                sjVar.U(-26580342);
                boolean zH = sjVar.h(q81Var);
                Object objK = sjVar.K();
                if (zH || objK == nj.a) {
                    objK = new b(21, q81Var);
                    sjVar.d0(objK);
                }
                g60.g((cx) objK, sjVar);
                sjVar.p(false);
            }
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new qi(q81Var, pk0Var, gxVar, i2, 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000d A[PHI: r0
  0x000d: PHI (r0v2 float) = (r0v1 float), (r0v0 float) binds: [B:11:0x001c, B:5:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    public static final int n0(float f2, float[] fArr, int i2) {
        float f3 = 0.0f;
        if (f2 >= 0.0f) {
            f3 = 1.0f;
            if (f2 > 1.0f) {
                if (f2 <= 1.0000008f) {
                    f2 = f3;
                } else {
                    f2 = Float.NaN;
                }
            }
        } else if (f2 >= -8.34465E-7f) {
            f2 = f3;
        } else {
            f2 = Float.NaN;
        }
        fArr[i2] = f2;
        return !Float.isNaN(f2) ? 1 : 0;
    }

    public static final int o(int i2, int i3) {
        return i2 << (((i3 % 10) * 3) + 1);
    }

    public static final vv0 p(a80 a80Var) {
        a80 a80VarN = a80Var.n();
        return a80VarN != null ? a80VarN.q(a80Var, true) : new vv0(0.0f, 0.0f, (int) (a80Var.s() >> 32), (int) (a80Var.s() & 4294967295L));
    }

    public static final vv0 q(un0 un0Var) {
        a80 a80VarD = D(un0Var);
        float fS = (int) (a80VarD.s() >> 32);
        float fS2 = (int) (a80VarD.s() & 4294967295L);
        vv0 vv0VarQ = D(un0Var).q(un0Var, true);
        float f2 = vv0VarQ.a;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 > fS) {
            f2 = fS;
        }
        float f3 = vv0VarQ.b;
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        if (f3 > fS2) {
            f3 = fS2;
        }
        float f4 = vv0VarQ.c;
        if (f4 < 0.0f) {
            f4 = 0.0f;
        }
        if (f4 <= fS) {
            fS = f4;
        }
        float f5 = vv0VarQ.d;
        float f6 = f5 >= 0.0f ? f5 : 0.0f;
        if (f6 <= fS2) {
            fS2 = f6;
        }
        if (f2 == fS || f3 == fS2) {
            return vv0.e;
        }
        long jI = a80VarD.i(wk0.a(f2, f3));
        long jI2 = a80VarD.i(wk0.a(fS, f3));
        long jI3 = a80VarD.i(wk0.a(fS, fS2));
        long jI4 = a80VarD.i(wk0.a(f2, fS2));
        float fD = io0.d(jI);
        float fD2 = io0.d(jI2);
        float fD3 = io0.d(jI4);
        float fD4 = io0.d(jI3);
        float fMin = Math.min(fD, Math.min(fD2, Math.min(fD3, fD4)));
        float fMax = Math.max(fD, Math.max(fD2, Math.max(fD3, fD4)));
        float fE = io0.e(jI);
        float fE2 = io0.e(jI2);
        float fE3 = io0.e(jI4);
        float fE4 = io0.e(jI3);
        return new vv0(fMin, Math.min(fE, Math.min(fE2, Math.min(fE3, fE4))), fMax, Math.max(fE, Math.max(fE2, Math.max(fE3, fE4))));
    }

    public static final vv0 r(View view) {
        int[] iArr = vi1.c;
        view.getLocationInWindow(iArr);
        float f2 = iArr[0];
        return new vv0(f2, iArr[1], view.getWidth() + f2, iArr[1] + view.getHeight());
    }

    public static final void s(gl glVar, CancellationException cancellationException) {
        r60 r60Var = (r60) glVar.d.c(d2.B);
        if (r60Var != null) {
            r60Var.a(cancellationException);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + glVar).toString());
        }
    }

    public static void t(int i2) {
        if (2 > i2 || i2 >= 37) {
            throw new IllegalArgumentException("radix " + i2 + " was not in valid range " + new v50(2, 36, 1));
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:52:0x0105  */
    /* JADX WARN: Code duplicated, block: B:54:0x010c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0110  */
    /* JADX WARN: Code duplicated, block: B:57:0x0116  */
    /* JADX WARN: Code duplicated, block: B:59:0x0120  */
    /* JADX WARN: Code duplicated, block: B:63:0x0134 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0137  */
    /* JADX WARN: Code duplicated, block: B:67:0x013c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0140  */
    /* JADX WARN: Code duplicated, block: B:70:0x0143 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0147  */
    /* JADX WARN: Code duplicated, block: B:74:0x0150  */
    /* JADX WARN: Code duplicated, block: B:76:0x0159  */
    /* JADX WARN: Code duplicated, block: B:77:0x015c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0162  */
    /* JADX WARN: Code duplicated, block: B:81:0x016d  */
    public static final long u(long j2, long j3) {
        float f2;
        float f3;
        float f4;
        int i2;
        int i3;
        int i4;
        int iFloatToRawIntBits;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int iFloatToRawIntBits2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        long jA = sg.a(j2, sg.f(j3));
        float fD = sg.d(j3);
        float fD2 = sg.d(jA);
        float f5 = 1.0f - fD2;
        float f6 = (fD * f5) + fD2;
        float fH = sg.h(jA);
        float fH2 = sg.h(j3);
        if (f6 == 0.0f) {
            f2 = 0.0f;
        } else {
            f2 = (((fH2 * fD) * f5) + (fH * fD2)) / f6;
        }
        float fG = sg.g(jA);
        float fG2 = sg.g(j3);
        if (f6 == 0.0f) {
            f3 = 0.0f;
        } else {
            f3 = (((fG2 * fD) * f5) + (fG * fD2)) / f6;
        }
        float fE = sg.e(jA);
        float fE2 = sg.e(j3);
        if (f6 == 0.0f) {
            f4 = 0.0f;
        } else {
            f4 = (((fE2 * fD) * f5) + (fE * fD2)) / f6;
        }
        yg ygVarF = sg.f(j3);
        if (ygVarF.c()) {
            return ((long) (((int) ((f4 * 255.0f) + 0.5f)) | (((((int) ((f6 * 255.0f) + 0.5f)) << 24) | (((int) ((f2 * 255.0f) + 0.5f)) << 16)) | (((int) ((f3 * 255.0f) + 0.5f)) << 8)))) << 32;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(f2);
        int i19 = iFloatToRawIntBits3 >>> 31;
        int i20 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i21 = iFloatToRawIntBits3 & 8388607;
        int i22 = 31;
        int i23 = 0;
        if (i20 == 255) {
            i3 = i21 != 0 ? 512 : 0;
            i2 = 31;
        } else {
            i2 = i20 - 112;
            if (i2 >= 31) {
                i2 = 49;
                i3 = 0;
            } else {
                if (i2 > 0) {
                    int i24 = i21 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i4 = (((i2 << 10) | i24) + 1) | (i19 << 15);
                    } else {
                        i3 = i24;
                    }
                    short s = (short) i4;
                    iFloatToRawIntBits = Float.floatToRawIntBits(f3);
                    i5 = iFloatToRawIntBits >>> 31;
                    i6 = (iFloatToRawIntBits >>> 23) & 255;
                    i7 = iFloatToRawIntBits & 8388607;
                    if (i6 == 255) {
                        if (i7 != 0) {
                            i10 = 512;
                        } else {
                            i10 = 0;
                        }
                        i8 = 31;
                    } else {
                        i8 = i6 - 112;
                        if (i8 >= 31) {
                            i8 = 49;
                            i10 = 0;
                        } else {
                            if (i8 <= 0) {
                                i9 = i7 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i11 = (((i8 << 10) | i9) + 1) | (i5 << 15);
                                } else {
                                    i10 = i9;
                                }
                                short s2 = (short) i11;
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(f4);
                                i13 = iFloatToRawIntBits2 >>> 31;
                                i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i15 = 8388607 & iFloatToRawIntBits2;
                                if (i14 == 255) {
                                    i23 = i15 == 0 ? 0 : 512;
                                } else {
                                    i16 = i14 - 112;
                                    if (i16 >= 31) {
                                        i22 = 49;
                                    } else {
                                        if (i16 <= 0) {
                                            i23 = i15 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i17 = (((i16 << 10) | i23) + 1) | (i13 << 15);
                                            } else {
                                                i22 = i16;
                                            }
                                            return ((((long) s2) & 65535) << 32) | ((((long) s) & 65535) << 48) | ((((long) ((short) i17)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f6, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) ygVarF.c) & 63);
                                        }
                                        if (i16 >= -10) {
                                            i18 = (i15 | 8388608) >> (1 - i16);
                                            if ((i18 & 4096) != 0) {
                                                i18 += 8192;
                                            }
                                            i22 = 0;
                                            i23 = i18 >> 13;
                                        } else {
                                            i22 = 0;
                                        }
                                    }
                                }
                                i17 = (i13 << 15) | (i22 << 10) | i23;
                                return ((((long) s2) & 65535) << 32) | ((((long) s) & 65535) << 48) | ((((long) ((short) i17)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f6, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) ygVarF.c) & 63);
                            }
                            if (i8 >= -10) {
                                i12 = (i7 | 8388608) >> (1 - i8);
                                if ((i12 & 4096) != 0) {
                                    i12 += 8192;
                                }
                                i10 = i12 >> 13;
                                i8 = 0;
                            } else {
                                i10 = 0;
                                i8 = 0;
                            }
                        }
                    }
                    i11 = i10 | (i5 << 15) | (i8 << 10);
                    short s3 = (short) i11;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f4);
                    i13 = iFloatToRawIntBits2 >>> 31;
                    i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i15 = 8388607 & iFloatToRawIntBits2;
                    if (i14 == 255) {
                        i23 = i15 == 0 ? 0 : 512;
                    } else {
                        i16 = i14 - 112;
                        if (i16 >= 31) {
                            i22 = 49;
                        } else {
                            if (i16 <= 0) {
                                i23 = i15 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i17 = (((i16 << 10) | i23) + 1) | (i13 << 15);
                                } else {
                                    i22 = i16;
                                }
                                return ((((long) s3) & 65535) << 32) | ((((long) s) & 65535) << 48) | ((((long) ((short) i17)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f6, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) ygVarF.c) & 63);
                            }
                            if (i16 >= -10) {
                                i18 = (i15 | 8388608) >> (1 - i16);
                                if ((i18 & 4096) != 0) {
                                    i18 += 8192;
                                }
                                i22 = 0;
                                i23 = i18 >> 13;
                            } else {
                                i22 = 0;
                            }
                        }
                    }
                    i17 = (i13 << 15) | (i22 << 10) | i23;
                    return ((((long) s3) & 65535) << 32) | ((((long) s) & 65535) << 48) | ((((long) ((short) i17)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f6, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) ygVarF.c) & 63);
                }
                if (i2 >= -10) {
                    int i25 = (i21 | 8388608) >> (1 - i2);
                    if ((i25 & 4096) != 0) {
                        i25 += 8192;
                    }
                    i3 = i25 >> 13;
                    i2 = 0;
                } else {
                    i3 = 0;
                    i2 = 0;
                }
            }
        }
        i4 = i3 | (i19 << 15) | (i2 << 10);
        short s4 = (short) i4;
        iFloatToRawIntBits = Float.floatToRawIntBits(f3);
        i5 = iFloatToRawIntBits >>> 31;
        i6 = (iFloatToRawIntBits >>> 23) & 255;
        i7 = iFloatToRawIntBits & 8388607;
        if (i6 == 255) {
            if (i7 != 0) {
                i10 = 512;
            } else {
                i10 = 0;
            }
            i8 = 31;
        } else {
            i8 = i6 - 112;
            if (i8 >= 31) {
                i8 = 49;
                i10 = 0;
            } else {
                if (i8 <= 0) {
                    i9 = i7 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i11 = (((i8 << 10) | i9) + 1) | (i5 << 15);
                    } else {
                        i10 = i9;
                    }
                    short s5 = (short) i11;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f4);
                    i13 = iFloatToRawIntBits2 >>> 31;
                    i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i15 = 8388607 & iFloatToRawIntBits2;
                    if (i14 == 255) {
                        i23 = i15 == 0 ? 0 : 512;
                    } else {
                        i16 = i14 - 112;
                        if (i16 >= 31) {
                            i22 = 49;
                        } else {
                            if (i16 <= 0) {
                                i23 = i15 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i17 = (((i16 << 10) | i23) + 1) | (i13 << 15);
                                } else {
                                    i22 = i16;
                                }
                                return ((((long) s5) & 65535) << 32) | ((((long) s4) & 65535) << 48) | ((((long) ((short) i17)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f6, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) ygVarF.c) & 63);
                            }
                            if (i16 >= -10) {
                                i18 = (i15 | 8388608) >> (1 - i16);
                                if ((i18 & 4096) != 0) {
                                    i18 += 8192;
                                }
                                i22 = 0;
                                i23 = i18 >> 13;
                            } else {
                                i22 = 0;
                            }
                        }
                    }
                    i17 = (i13 << 15) | (i22 << 10) | i23;
                    return ((((long) s5) & 65535) << 32) | ((((long) s4) & 65535) << 48) | ((((long) ((short) i17)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f6, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) ygVarF.c) & 63);
                }
                if (i8 >= -10) {
                    i12 = (i7 | 8388608) >> (1 - i8);
                    if ((i12 & 4096) != 0) {
                        i12 += 8192;
                    }
                    i10 = i12 >> 13;
                    i8 = 0;
                } else {
                    i10 = 0;
                    i8 = 0;
                }
            }
        }
        i11 = i10 | (i5 << 15) | (i8 << 10);
        short s6 = (short) i11;
        iFloatToRawIntBits2 = Float.floatToRawIntBits(f4);
        i13 = iFloatToRawIntBits2 >>> 31;
        i14 = (iFloatToRawIntBits2 >>> 23) & 255;
        i15 = 8388607 & iFloatToRawIntBits2;
        if (i14 == 255) {
            i23 = i15 == 0 ? 0 : 512;
        } else {
            i16 = i14 - 112;
            if (i16 >= 31) {
                i22 = 49;
            } else {
                if (i16 <= 0) {
                    i23 = i15 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i17 = (((i16 << 10) | i23) + 1) | (i13 << 15);
                    } else {
                        i22 = i16;
                    }
                    return ((((long) s6) & 65535) << 32) | ((((long) s4) & 65535) << 48) | ((((long) ((short) i17)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f6, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) ygVarF.c) & 63);
                }
                if (i16 >= -10) {
                    i18 = (i15 | 8388608) >> (1 - i16);
                    if ((i18 & 4096) != 0) {
                        i18 += 8192;
                    }
                    i22 = 0;
                    i23 = i18 >> 13;
                } else {
                    i22 = 0;
                }
            }
        }
        i17 = (i13 << 15) | (i22 << 10) | i23;
        return ((((long) s6) & 65535) << 32) | ((((long) s4) & 65535) << 48) | ((((long) ((short) i17)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f6, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) ygVarF.c) & 63);
    }

    public static byte[] v(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    public static final h7 w(h7 h7Var) {
        h7 h7VarC = h7Var.c();
        int iB = h7VarC.b();
        for (int i2 = 0; i2 < iB; i2++) {
            h7VarC.e(h7Var.a(i2), i2);
        }
        return h7VarC;
    }

    public static final Object x(gx gxVar, hl hlVar) {
        f01 f01Var = new f01(hlVar, hlVar.m());
        return eo0.n(f01Var, f01Var, gxVar);
    }

    public static final long y() {
        return Thread.currentThread().getId();
    }

    public static boolean z(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        Field field = vf1.a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList2 = uf1.d;
        uf1 uf1Var = (uf1) view.getTag(2131034188);
        WeakReference weakReference = null;
        if (uf1Var == null) {
            uf1Var = new uf1();
            uf1Var.a = null;
            uf1Var.b = null;
            uf1Var.c = null;
            view.setTag(2131034188, uf1Var);
        }
        WeakReference weakReference2 = uf1Var.c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        uf1Var.c = new WeakReference(keyEvent);
        if (uf1Var.b == null) {
            uf1Var.b = new SparseArray();
        }
        SparseArray sparseArray = uf1Var.b;
        if (keyEvent.getAction() == 1 && (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
            weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
            sparseArray.removeAt(iIndexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view2 = (View) weakReference.get();
        if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(2131034189)) == null || (size = arrayList.size() - 1) < 0) {
            return true;
        }
        arrayList.get(size).getClass();
        throw new ClassCastException();
    }
}
