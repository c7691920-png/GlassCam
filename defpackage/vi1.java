package defpackage;

import android.app.Application;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Layout;
import android.view.View;
import android.view.ViewParent;
import androidx.activity.ComponentActivity;
import androidx.compose.ui.focus.a;
import androidx.compose.ui.viewinterop.ViewFactoryHolder;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import java.util.zip.InflaterInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes.dex */
public abstract class vi1 {
    public static final xe a = new xe();
    public static final gt0 b = new gt0(new bt0());
    public static final int[] c = new int[2];
    public static final jr d = new jr("NO_OWNER", 1);
    public static final it0 e = new it0(10);
    public static final it0 f = new it0(11);
    public static final it0 g = new it0(9);
    public static final x71 h = new x71();
    public static final int i = 66305;

    public static final void A(pl plVar, Throwable th) {
        try {
            CoroutineExceptionHandler coroutineExceptionHandler = (CoroutineExceptionHandler) plVar.c(d2.t);
            if (coroutineExceptionHandler != null) {
                coroutineExceptionHandler.e(plVar, th);
            } else {
                od1.I(plVar, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                hm.m(runtimeException, th);
                th = runtimeException;
            }
            od1.I(plVar, th);
        }
    }

    public static boolean B(byte[] bArr, String str) {
        if (bArr != null && bArr.length >= 6) {
            byte b2 = bArr[0];
            if (b2 == 80 && bArr[1] == 75 && bArr[2] == 3 && bArr[3] == 4) {
                return true;
            }
            if ((b2 & 255) == 55 && (bArr[1] & 255) == 122 && (bArr[2] & 255) == 188 && (bArr[3] & 255) == 175 && (bArr[4] & 255) == 39 && (bArr[5] & 255) == 28) {
                return true;
            }
            if (((b2 & 255) == 31 && (bArr[1] & 255) == 139) || F(bArr)) {
                return true;
            }
        }
        return C(str);
    }

    public static boolean C(String str) {
        if (str == null) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        return lowerCase.endsWith(".zip") || lowerCase.endsWith(".7z") || lowerCase.endsWith(".tar") || lowerCase.endsWith(".tgz") || lowerCase.endsWith(".tar.gz") || lowerCase.endsWith(".gz");
    }

    public static boolean D(String str) {
        if (str == null) {
            return false;
        }
        String strReplace = str.replace('\\', '/');
        if (strReplace.contains("__MACOSX/") || strReplace.startsWith("__MACOSX/")) {
            return false;
        }
        int iLastIndexOf = strReplace.lastIndexOf(47);
        if (iLastIndexOf >= 0) {
            strReplace = strReplace.substring(iLastIndexOf + 1);
        }
        if (strReplace.isEmpty() || strReplace.startsWith(".") || strReplace.startsWith("._")) {
            return false;
        }
        String lowerCase = strReplace.toLowerCase(Locale.US);
        return lowerCase.endsWith(".cube") || lowerCase.endsWith(".png") || lowerCase.endsWith(".xmp");
    }

    public static boolean E(byte[] bArr, String str) {
        if (bArr != null && bArr.length >= 7 && bArr[0] == 82 && bArr[1] == 97 && bArr[2] == 114 && bArr[3] == 33 && bArr[4] == 26 && bArr[5] == 7) {
            return true;
        }
        return str != null && str.toLowerCase(Locale.US).endsWith(".rar");
    }

    public static boolean F(byte[] bArr) {
        if (bArr == null || bArr.length < 512) {
            return false;
        }
        if (bArr[257] == 117 && bArr[258] == 115 && bArr[259] == 116 && bArr[260] == 97 && bArr[261] == 114) {
            return true;
        }
        int iJ = (int) J(bArr, 148, 8);
        if (iJ <= 0) {
            return false;
        }
        int i2 = 0;
        int i3 = 0;
        while (i2 < 512) {
            i3 += (i2 < 148 || i2 >= 156) ? bArr[i2] & 255 : 32;
            i2++;
        }
        return i3 == iJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static d90 G(cx cxVar) {
        d2 d2Var = d2.O;
        pe1 pe1Var = new pe1();
        pe1Var.d = (s70) cxVar;
        pe1Var.e = d2Var;
        return pe1Var;
    }

    public static k91 H(cx cxVar) {
        g60.v(cxVar, "initializer");
        return new k91(cxVar);
    }

    public static long I(byte[] bArr, int i2) {
        return ((((long) bArr[i2 + 7]) & 255) << 56) | (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48);
    }

    public static long J(byte[] bArr, int i2, int i3) {
        int i4 = i3 + i2;
        while (i2 < i4) {
            byte b2 = bArr[i2];
            if (b2 != 32 && b2 != 0) {
                break;
            }
            i2++;
        }
        long j = 0;
        if (i2 >= i4 || (bArr[i2] & 128) == 0) {
            while (i2 < i4) {
                byte b3 = bArr[i2];
                if (b3 < 48 || b3 > 55) {
                    break;
                }
                j = (j << 3) + ((long) (b3 - 48));
                i2++;
            }
            return j;
        }
        while (true) {
            i2++;
            if (i2 >= i4) {
                return j;
            }
            j = (j << 8) | ((long) (bArr[i2] & 255));
        }
    }

    public static byte[] K(InflaterInputStream inflaterInputStream, long j) throws IOException {
        long j2 = 0;
        long jMax = Math.max(0L, Math.min(j, 268435456L));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(32768);
        byte[] bArr = new byte[16384];
        while (true) {
            int i2 = inflaterInputStream.read(bArr);
            if (i2 <= 0) {
                return byteArrayOutputStream.toByteArray();
            }
            j2 += (long) i2;
            if (j2 > jMax) {
                throw new IOException("Archive entry exceeds size limit");
            }
            byteArrayOutputStream.write(bArr, 0, i2);
        }
    }

    /* JADX WARN: Type inference failed for: r12v2, types: [java.io.Serializable, of[]] */
    public static qe0 L(pe0 pe0Var) throws IOException {
        qe0 qe0Var = new qe0();
        int i2 = 0;
        qe0Var.b = new long[0];
        qe0Var.c = new me0[0];
        qe0Var.d = new long[0];
        while (true) {
            int iD = pe0Var.d();
            if (iD == 0) {
                if (qe0Var.d.length == 0) {
                    me0[] me0VarArr = qe0Var.c;
                    if (me0VarArr.length > 0) {
                        qe0Var.d = new long[me0VarArr.length];
                        while (true) {
                            me0[] me0VarArr2 = qe0Var.c;
                            if (i2 >= me0VarArr2.length) {
                                break;
                            }
                            qe0Var.d[i2] = me0VarArr2[i2].c();
                            i2++;
                        }
                    }
                }
                return qe0Var;
            }
            if (iD == 6) {
                qe0Var.a = pe0Var.f();
                int iF = (int) pe0Var.f();
                qe0Var.b = new long[iF];
                while (true) {
                    int iD2 = pe0Var.d();
                    if (iD2 == 0) {
                        break;
                    }
                    if (iD2 == 9) {
                        for (int i3 = i2; i3 < iF; i3++) {
                            qe0Var.b[i3] = pe0Var.f();
                        }
                    } else {
                        if (iD2 != 10) {
                            throw new IOException("Unexpected PackInfo id 0x" + Integer.toHexString(iD2));
                        }
                        boolean[] zArrC = new boolean[iF];
                        if (pe0Var.d() != 0) {
                            Arrays.fill(zArrC, true);
                        } else {
                            zArrC = pe0Var.c(iF);
                        }
                        int length = zArrC.length;
                        for (int i4 = i2; i4 < length; i4++) {
                            if (zArrC[i4]) {
                                pe0Var.k(4L);
                            }
                        }
                    }
                }
            } else if (iD == 7) {
                if (pe0Var.d() != 11) {
                    throw new IOException("Expected kFolder in UnpackInfo");
                }
                int iF2 = (int) pe0Var.f();
                if (pe0Var.d() != 0) {
                    throw new IOException("External folder table unsupported");
                }
                qe0Var.c = new me0[iF2];
                for (int i5 = i2; i5 < iF2; i5++) {
                    me0[] me0VarArr3 = qe0Var.c;
                    me0 me0Var = new me0();
                    me0Var.c = 1;
                    int iF3 = (int) pe0Var.f();
                    me0Var.d = new of[iF3];
                    int i6 = i2;
                    int i7 = i6;
                    int i8 = i7;
                    while (i6 < iF3) {
                        of ofVar = new of();
                        int iD3 = pe0Var.d();
                        int i9 = iD3 & 15;
                        int i10 = (iD3 & 16) != 0 ? 1 : i2;
                        int i11 = (iD3 & 32) != 0 ? 1 : i2;
                        ofVar.c = pe0Var.e(i9);
                        if (i10 != 0) {
                            ofVar.a = (int) pe0Var.f();
                            ofVar.b = (int) pe0Var.f();
                        } else {
                            ofVar.a = 1;
                            ofVar.b = 1;
                        }
                        if (i11 != 0) {
                            ofVar.d = pe0Var.e((int) pe0Var.f());
                        } else {
                            ofVar.d = new byte[i2];
                        }
                        i7 += ofVar.a;
                        i8 += ofVar.b;
                        ((of[]) me0Var.d)[i6] = ofVar;
                        i6++;
                    }
                    me0Var.b = i8;
                    int iMax = Math.max(i2, i8 - 1);
                    me0Var.e = new int[iMax];
                    me0Var.f = new int[iMax];
                    for (int i12 = i2; i12 < iMax; i12++) {
                        ((int[]) me0Var.e)[i12] = (int) pe0Var.f();
                        ((int[]) me0Var.f)[i12] = (int) pe0Var.f();
                    }
                    int i13 = i7 - iMax;
                    me0Var.g = new int[i13];
                    if (i13 == 1) {
                        int i14 = i2;
                        while (true) {
                            if (i14 >= i7) {
                                i14 = i2;
                                break;
                            }
                            int[] iArr = (int[]) me0Var.e;
                            int length2 = iArr.length;
                            int i15 = i2;
                            while (true) {
                                if (i15 >= length2) {
                                    break;
                                }
                                if (iArr[i15] == i14) {
                                    break;
                                }
                                i15++;
                            }
                            i14++;
                        }
                        ((int[]) me0Var.g)[i2] = i14;
                    } else {
                        for (int i16 = i2; i16 < i13; i16++) {
                            ((int[]) me0Var.g)[i16] = (int) pe0Var.f();
                        }
                    }
                    me0VarArr3[i5] = me0Var;
                }
                while (true) {
                    int iD4 = pe0Var.d();
                    if (iD4 == 0) {
                        break;
                    }
                    if (iD4 == 12) {
                        me0[] me0VarArr4 = qe0Var.c;
                        int length3 = me0VarArr4.length;
                        for (int i17 = i2; i17 < length3; i17++) {
                            me0 me0Var2 = me0VarArr4[i17];
                            me0Var2.h = new long[me0Var2.b];
                            for (int i18 = i2; i18 < me0Var2.b; i18++) {
                                ((long[]) me0Var2.h)[i18] = pe0Var.f();
                            }
                        }
                    } else {
                        if (iD4 != 10) {
                            throw new IOException("Unexpected UnpackInfo id 0x" + Integer.toHexString(iD4));
                        }
                        boolean[] zArrC2 = new boolean[iF2];
                        if (pe0Var.d() != 0) {
                            Arrays.fill(zArrC2, true);
                        } else {
                            zArrC2 = pe0Var.c(iF2);
                        }
                        for (int i19 = i2; i19 < iF2; i19++) {
                            me0 me0Var3 = qe0Var.c[i19];
                            boolean z = zArrC2[i19];
                            me0Var3.a = z;
                            if (z) {
                                pe0Var.k(4L);
                            }
                        }
                    }
                }
            } else {
                if (iD != 8) {
                    throw new IOException("Unexpected StreamsInfo id 0x" + Integer.toHexString(iD));
                }
                me0[] me0VarArr5 = qe0Var.c;
                int length4 = me0VarArr5.length;
                for (int i20 = i2; i20 < length4; i20++) {
                    me0VarArr5[i20].c = 1;
                }
                int i21 = i2;
                while (true) {
                    int iD5 = pe0Var.d();
                    if (iD5 == 0) {
                        if (i21 != 0) {
                            break;
                        }
                        me0[] me0VarArr6 = qe0Var.c;
                        int length5 = me0VarArr6.length;
                        int i22 = i2;
                        int i23 = i22;
                        while (i22 < length5) {
                            i23 += me0VarArr6[i22].c;
                            i22++;
                        }
                        qe0Var.d = new long[i23];
                        me0[] me0VarArr7 = qe0Var.c;
                        int length6 = me0VarArr7.length;
                        int i24 = i2;
                        int i25 = i24;
                        while (i24 < length6) {
                            me0 me0Var4 = me0VarArr7[i24];
                            if (me0Var4.c == 1) {
                                qe0Var.d[i25] = me0Var4.c();
                                i25++;
                            }
                            i24++;
                        }
                        break;
                    }
                    if (iD5 == 13) {
                        me0[] me0VarArr8 = qe0Var.c;
                        int length7 = me0VarArr8.length;
                        for (int i26 = i2; i26 < length7; i26++) {
                            me0VarArr8[i26].c = (int) pe0Var.f();
                        }
                    } else if (iD5 == 9) {
                        me0[] me0VarArr9 = qe0Var.c;
                        int length8 = me0VarArr9.length;
                        int i27 = i2;
                        int i28 = i27;
                        while (i27 < length8) {
                            i28 += me0VarArr9[i27].c;
                            i27++;
                        }
                        qe0Var.d = new long[i28];
                        me0[] me0VarArr10 = qe0Var.c;
                        int length9 = me0VarArr10.length;
                        int i29 = i2;
                        int i30 = i29;
                        while (i29 < length9) {
                            me0 me0Var5 = me0VarArr10[i29];
                            if (me0Var5.c != 0) {
                                long j = 0;
                                int i31 = i2;
                                while (i31 < me0Var5.c - 1) {
                                    long jF = pe0Var.f();
                                    qe0Var.d[i30] = jF;
                                    j += jF;
                                    i31++;
                                    i30++;
                                }
                                qe0Var.d[i30] = me0Var5.c() - j;
                                i30++;
                            }
                            i29++;
                            i2 = 0;
                        }
                        i21 = 1;
                    } else {
                        if (iD5 != 10) {
                            throw new IOException("Unexpected SubStreamsInfo id 0x" + Integer.toHexString(iD5));
                        }
                        int i32 = 0;
                        for (me0 me0Var6 : qe0Var.c) {
                            int i33 = me0Var6.c;
                            if (i33 != 1 || !me0Var6.a) {
                                i32 += i33;
                            }
                        }
                        boolean[] zArrC3 = new boolean[i32];
                        if (pe0Var.d() != 0) {
                            Arrays.fill(zArrC3, true);
                        } else {
                            zArrC3 = pe0Var.c(i32);
                        }
                        for (boolean z2 : zArrC3) {
                            if (z2) {
                                pe0Var.k(4L);
                            }
                        }
                    }
                    i2 = 0;
                }
            }
        }
    }

    public static final Object M(Object obj) {
        return obj instanceof di ? k2.m(((di) obj).a) : obj;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00a9 A[PHI: r0
  0x00a9: PHI (r0v27 int) = (r0v4 int), (r0v5 int), (r0v6 int), (r0v7 int) binds: [B:53:0x00a7, B:56:0x00b0, B:59:0x00b8, B:62:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object, java.util.List] */
    public static final Object N(sv svVar, int i2, ex exVar) {
        int i3;
        Object objG;
        ok0 ok0VarN;
        xj xjVar;
        ok0 ok0Var = svVar.d;
        if (!ok0Var.p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        ok0 ok0Var2 = ok0Var.h;
        l80 l80VarU = g60.U(svVar);
        loop0: while (true) {
            i3 = 1;
            objG = null;
            if (l80VarU == null) {
                ok0VarN = null;
                break;
            }
            if ((((ok0) l80VarU.B.f).g & 1024) != 0) {
                while (ok0Var2 != null) {
                    if ((ok0Var2.f & 1024) != 0) {
                        ok0VarN = ok0Var2;
                        lm0 lm0Var = null;
                        while (ok0VarN != null) {
                            if (ok0VarN instanceof sv) {
                                break loop0;
                            }
                            if ((ok0VarN.f & 1024) != 0 && (ok0VarN instanceof nn)) {
                                int i4 = 0;
                                for (ok0 ok0Var3 = ((nn) ok0VarN).r; ok0Var3 != null; ok0Var3 = ok0Var3.i) {
                                    if ((ok0Var3.f & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            ok0VarN = ok0Var3;
                                        } else {
                                            if (lm0Var == null) {
                                                lm0Var = new lm0(new ok0[16]);
                                            }
                                            if (ok0VarN != null) {
                                                lm0Var.b(ok0VarN);
                                                ok0VarN = null;
                                            }
                                            lm0Var.b(ok0Var3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            ok0VarN = g60.n(lm0Var);
                        }
                    }
                    ok0Var2 = ok0Var2.h;
                }
            }
            l80VarU = l80VarU.s();
            ok0Var2 = (l80VarU == null || (xjVar = l80VarU.B) == null) ? null : (o91) xjVar.e;
        }
        sv svVar2 = (sv) ok0VarN;
        if (svVar2 != null) {
            cv0 cv0Var = g9.a;
            if (g60.p((j90) svVar2.c(cv0Var), (j90) svVar.c(cv0Var))) {
                return null;
            }
        }
        j90 j90Var = (j90) svVar.c(g9.a);
        if (j90Var == null) {
            return null;
        }
        int i5 = 5;
        if (ev.a(i2, 5)) {
            i3 = i5;
        } else {
            i5 = 6;
            if (ev.a(i2, 6)) {
                i3 = i5;
            } else {
                i5 = 3;
                if (ev.a(i2, 3)) {
                    i3 = i5;
                } else {
                    i5 = 4;
                    if (ev.a(i2, 4)) {
                        i3 = i5;
                    } else if (ev.a(i2, 1)) {
                        i3 = 2;
                    } else if (!ev.a(i2, 2)) {
                        throw new IllegalStateException("Unsupported direction for beyond bounds layout");
                    }
                }
            }
        }
        ha0 ha0Var = j90Var.a;
        if (ha0Var.a() <= 0 || ha0Var.a.g().j.isEmpty()) {
            return exVar.g(j90.f);
        }
        int iMin = j90Var.j(i3) ? Math.min(ha0Var.a() - 1, ((ta0) lg.m0(ha0Var.a.g().j)).a + ha0Var.b) : Math.max(0, ((or0) ha0Var.a.d.b).g() - ha0Var.b);
        aw0 aw0Var = new aw0();
        fa faVar = j90Var.b;
        faVar.getClass();
        g90 g90Var = new g90(iMin, iMin);
        lm0 lm0Var2 = faVar.a;
        lm0Var2.b(g90Var);
        aw0Var.d = g90Var;
        while (objG == null && j90Var.i((g90) aw0Var.d, i3)) {
            g90 g90Var2 = (g90) aw0Var.d;
            int i6 = g90Var2.a;
            boolean zJ = j90Var.j(i3);
            int i7 = g90Var2.b;
            if (zJ) {
                i7++;
            } else {
                i6--;
            }
            g90 g90Var3 = new g90(i6, i7);
            lm0Var2.b(g90Var3);
            lm0Var2.m((g90) aw0Var.d);
            aw0Var.d = g90Var3;
            ha0Var.b();
            objG = exVar.g(new i90(j90Var, aw0Var, i3));
        }
        lm0Var2.m((g90) aw0Var.d);
        ha0Var.b();
        return objG;
    }

    public static c71 O(float f2, float f3, Object obj, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 1.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 1500.0f;
        }
        if ((i2 & 4) != 0) {
            obj = null;
        }
        return new c71(f2, f3, obj);
    }

    public static String P(int i2) {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("LineBreak(strategy=");
        int i3 = i2 & 255;
        String str3 = "Invalid";
        if (yi0.n(i3, 1)) {
            str = "Strategy.Simple";
        } else if (yi0.n(i3, 2)) {
            str = "Strategy.HighQuality";
        } else if (yi0.n(i3, 3)) {
            str = "Strategy.Balanced";
        } else {
            str = yi0.n(i3, 0) ? "Strategy.Unspecified" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", strictness=");
        int i4 = (i2 >> 8) & 255;
        if (od1.E(i4, 1)) {
            str2 = "Strictness.None";
        } else if (od1.E(i4, 2)) {
            str2 = "Strictness.Loose";
        } else if (od1.E(i4, 3)) {
            str2 = "Strictness.Normal";
        } else if (od1.E(i4, 4)) {
            str2 = "Strictness.Strict";
        } else {
            str2 = od1.E(i4, 0) ? "Strictness.Unspecified" : "Invalid";
        }
        sb.append((Object) str2);
        sb.append(", wordBreak=");
        int i5 = (i2 >> 16) & 255;
        if (i5 == 1) {
            str3 = "WordBreak.None";
        } else if (i5 == 2) {
            str3 = "WordBreak.Phrase";
        } else if (i5 == 0) {
            str3 = "WordBreak.Unspecified";
        }
        sb.append((Object) str3);
        sb.append(')');
        return sb.toString();
    }

    public static nd1 Q(int i2, qq qqVar) {
        return new nd1(i2, 0, qqVar);
    }

    public static ab a(int i2, int i3, BufferOverflow bufferOverflow) {
        ab lkVar;
        int i4 = i3 & 2;
        BufferOverflow bufferOverflow2 = BufferOverflow.d;
        if (i4 != 0) {
            bufferOverflow = bufferOverflow2;
        }
        if (i2 != -2) {
            if (i2 == -1) {
                if (bufferOverflow == bufferOverflow2) {
                    return new lk(1, BufferOverflow.e, null);
                }
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            }
            if (i2 != 0) {
                if (i2 != Integer.MAX_VALUE) {
                    return bufferOverflow == bufferOverflow2 ? new ab(i2, null) : new lk(i2, bufferOverflow, null);
                }
                return new ab(Integer.MAX_VALUE, null);
            }
            lkVar = bufferOverflow == bufferOverflow2 ? new ab(0, null) : new lk(1, bufferOverflow, null);
        } else if (bufferOverflow == bufferOverflow2) {
            le.a.getClass();
            lkVar = new ab(ke.b, null);
        } else {
            lkVar = new lk(1, bufferOverflow, null);
        }
        return lkVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0049  */
    /* JADX WARN: Code duplicated, block: B:18:0x005b  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void b(dv0 dv0Var, gx gxVar, sj sjVar, int i2) {
        ue1 ue1Var;
        zr0 yr0Var;
        boolean z;
        zr0 zr0Var;
        iv0 iv0VarT;
        zr0 zr0Var2;
        yr0 yr0Var2;
        xw xwVarU;
        zr0 yr0Var3;
        sjVar.V(-1350970552);
        zr0 zr0VarM = sjVar.m();
        sjVar.S(201, hm.c);
        Object objK = sjVar.K();
        if (g60.p(objK, nj.a)) {
            ue1Var = null;
        } else {
            g60.t(objK, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            ue1Var = (ue1) objK;
        }
        bv0 bv0Var = dv0Var.a;
        Object objC = bv0Var.c(dv0Var, ue1Var);
        boolean zEquals = objC.equals(ue1Var);
        if (!zEquals) {
            sjVar.d0(objC);
        }
        if (!sjVar.O) {
            e51 e51Var = sjVar.F;
            Object objB = e51Var.b(e51Var.g, e51Var.b);
            g60.t(objB, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            zr0 zr0Var3 = (zr0) objB;
            if (!(sjVar.B() && zEquals) && (dv0Var.f || !((yr0) zr0VarM).containsKey(bv0Var))) {
                yr0 yr0Var4 = (yr0) zr0VarM;
                yr0Var4.getClass();
                xw xwVarU2 = yr0Var4.d.u(bv0Var, bv0Var.hashCode(), objC, 0);
                yr0Var = yr0Var4;
                if (xwVarU2 != null) {
                    yr0Var = new yr0((jd1) xwVarU2.b, yr0Var4.e + xwVarU2.a);
                }
            } else {
                yr0Var = zr0Var3;
            }
            zr0Var2 = yr0Var;
            if (sjVar.x || zr0Var3 != yr0Var) {
                z = true;
                zr0Var = yr0Var;
            }
            if (z && !sjVar.O) {
                sjVar.I(zr0Var);
            }
            boolean z2 = sjVar.v;
            a60 a60Var = sjVar.w;
            a60Var.b(z2 ? 1 : 0);
            sjVar.v = z;
            sjVar.J = zr0Var;
            sjVar.Q(hm.d, 202, zr0Var, 0);
            gxVar.f(sjVar, Integer.valueOf((i2 >> 3) & 14));
            sjVar.p(false);
            sjVar.p(false);
            sjVar.v = a60Var.a() != 0;
            sjVar.J = null;
            iv0VarT = sjVar.t();
            if (iv0VarT != null) {
                iv0VarT.d = new d4(dv0Var, gxVar, i2, 4);
            }
        }
        if (dv0Var.f) {
            yr0Var2 = (yr0) zr0VarM;
            yr0Var2.getClass();
            xwVarU = yr0Var2.d.u(bv0Var, bv0Var.hashCode(), objC, 0);
            yr0Var3 = yr0Var2;
            if (xwVarU != null) {
                yr0Var3 = new yr0((jd1) xwVarU.b, yr0Var2.e + xwVarU.a);
            }
        } else {
            boolean zContainsKey = ((yr0) zr0VarM).containsKey(bv0Var);
            yr0Var3 = zr0VarM;
            if (!zContainsKey) {
                yr0Var2 = (yr0) zr0VarM;
                yr0Var2.getClass();
                xwVarU = yr0Var2.d.u(bv0Var, bv0Var.hashCode(), objC, 0);
                yr0Var3 = yr0Var2;
                if (xwVarU != null) {
                    yr0Var3 = new yr0((jd1) xwVarU.b, yr0Var2.e + xwVarU.a);
                }
            }
        }
        sjVar.I = true;
        zr0Var2 = yr0Var3;
        z = false;
        zr0Var = zr0Var2;
        if (z) {
            sjVar.I(zr0Var);
        }
        boolean z3 = sjVar.v;
        a60 a60Var2 = sjVar.w;
        a60Var2.b(z3 ? 1 : 0);
        sjVar.v = z;
        sjVar.J = zr0Var;
        sjVar.Q(hm.d, 202, zr0Var, 0);
        gxVar.f(sjVar, Integer.valueOf((i2 >> 3) & 14));
        sjVar.p(false);
        sjVar.p(false);
        sjVar.v = a60Var2.a() != 0;
        sjVar.J = null;
        iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new d4(dv0Var, gxVar, i2, 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void c(dv0[] dv0VarArr, ri riVar, sj sjVar, int i2) {
        zr0 zr0VarC0;
        boolean z;
        iv0 iv0VarT;
        sjVar.V(-1390796515);
        zr0 zr0VarM = sjVar.m();
        sjVar.S(201, hm.c);
        if (sjVar.O) {
            zr0VarC0 = sjVar.c0(zr0VarM, wi0.k0(dv0VarArr, zr0VarM, yr0.g));
            sjVar.I = true;
        } else {
            e51 e51Var = sjVar.F;
            Object objG = e51Var.g(e51Var.g, 0);
            g60.t(objG, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            zr0 zr0Var = (zr0) objG;
            e51 e51Var2 = sjVar.F;
            Object objG2 = e51Var2.g(e51Var2.g, 1);
            g60.t(objG2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            zr0 zr0Var2 = (zr0) objG2;
            yr0 yr0VarK0 = wi0.k0(dv0VarArr, zr0VarM, zr0Var2);
            if (!sjVar.B() || sjVar.x || !zr0Var2.equals(yr0VarK0)) {
                zr0VarC0 = sjVar.c0(zr0VarM, yr0VarK0);
                if (sjVar.x || !g60.p(zr0VarC0, zr0Var)) {
                    z = true;
                }
                if (z && !sjVar.O) {
                    sjVar.I(zr0VarC0);
                }
                boolean z2 = sjVar.v;
                a60 a60Var = sjVar.w;
                a60Var.b(z2 ? 1 : 0);
                sjVar.v = z;
                sjVar.J = zr0VarC0;
                sjVar.Q(hm.d, 202, zr0VarC0, 0);
                riVar.f(sjVar, Integer.valueOf((i2 >> 3) & 14));
                sjVar.p(false);
                sjVar.p(false);
                sjVar.v = a60Var.a() != 0;
                sjVar.J = null;
                iv0VarT = sjVar.t();
                if (iv0VarT != null) {
                    iv0VarT.d = new d4(dv0VarArr, riVar, i2, 3);
                }
            }
            sjVar.k = sjVar.F.l() + sjVar.k;
            zr0VarC0 = zr0Var;
        }
        z = false;
        if (z) {
            sjVar.I(zr0VarC0);
        }
        boolean z3 = sjVar.v;
        a60 a60Var2 = sjVar.w;
        a60Var2.b(z3 ? 1 : 0);
        sjVar.v = z;
        sjVar.J = zr0VarC0;
        sjVar.Q(hm.d, 202, zr0VarC0, 0);
        riVar.f(sjVar, Integer.valueOf((i2 >> 3) & 14));
        sjVar.p(false);
        sjVar.p(false);
        sjVar.v = a60Var2.a() != 0;
        sjVar.J = null;
        iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new d4(dv0VarArr, riVar, i2, 3);
        }
    }

    public static final long d(int i2, int i3) {
        return (((long) i3) & 4294967295L) | (((long) i2) << 32);
    }

    public static final void e(Object obj, int i2, x90 x90Var, ri riVar, sj sjVar, int i3) {
        int i4;
        sjVar.V(-2079116560);
        if ((i3 & 6) == 0) {
            i4 = (sjVar.h(obj) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= sjVar.d(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= sjVar.h(x90Var) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= sjVar.h(riVar) ? 2048 : 1024;
        }
        if ((i4 & 1171) == 1170 && sjVar.B()) {
            sjVar.P();
        } else {
            boolean zF = sjVar.f(obj) | sjVar.f(x90Var);
            Object objK = sjVar.K();
            Object obj2 = nj.a;
            if (zF || objK == obj2) {
                objK = new w90(obj, x90Var);
                sjVar.d0(objK);
            }
            w90 w90Var = (w90) objK;
            or0 or0Var = w90Var.c;
            qr0 qr0Var = w90Var.e;
            qr0 qr0Var2 = w90Var.f;
            or0Var.h(i2);
            bv0 bv0Var = ts0.a;
            w90 w90Var2 = (w90) sjVar.k(bv0Var);
            r51 r51VarM = en0.m();
            ex exVarF = r51VarM != null ? r51VarM.f() : null;
            r51 r51VarS = en0.s(r51VarM);
            try {
                if (w90Var2 != ((w90) qr0Var2.getValue())) {
                    qr0Var2.setValue(w90Var2);
                    if (w90Var.d.g() > 0) {
                        w90 w90Var3 = (w90) qr0Var.getValue();
                        if (w90Var3 != null) {
                            w90Var3.b();
                        }
                        if (w90Var2 != null) {
                            w90Var2.a();
                        } else {
                            w90Var2 = null;
                        }
                        qr0Var.setValue(w90Var2);
                    }
                }
                en0.A(r51VarM, r51VarS, exVarF);
                boolean zF2 = sjVar.f(w90Var);
                Object objK2 = sjVar.K();
                if (zF2 || objK2 == obj2) {
                    objK2 = new h2(16, w90Var);
                    sjVar.d0(objK2);
                }
                g60.b(w90Var, (ex) objK2, sjVar);
                b(bv0Var.a(w90Var), riVar, sjVar, ((i4 >> 6) & 112) | 8);
            } catch (Throwable th) {
                en0.A(r51VarM, r51VarS, exVarF);
                throw th;
            }
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new q90(obj, i2, x90Var, riVar, i3);
        }
    }

    public static final long f(float f2, boolean z) {
        return ((z ? 1L : 0L) & 4294967295L) | (((long) Float.floatToIntBits(f2)) << 32);
    }

    public static final boolean g(View view, View view2) {
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view.getParent()) {
                return true;
            }
        }
        return false;
    }

    public static final Rect h(kv kvVar, View view, View view2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        view2.getLocationOnScreen(iArr2);
        sv svVarF = g60.F(((a) kvVar).d);
        vv0 vv0VarI = svVarF != null ? g60.I(svVarF) : null;
        if (vv0VarI == null) {
            return null;
        }
        int i2 = (int) vv0VarI.a;
        int i3 = iArr[0];
        int i4 = iArr2[0];
        int i5 = (int) vv0VarI.b;
        int i6 = iArr[1];
        int i7 = iArr2[1];
        return new Rect((i2 + i3) - i4, (i5 + i6) - i7, (((int) vv0VarI.c) + i3) - i4, (((int) vv0VarI.d) + i6) - i7);
    }

    public static final View i(ok0 ok0Var) {
        ViewFactoryHolder viewFactoryHolder = g60.U(ok0Var.d).m;
        View interopView = viewFactoryHolder != null ? viewFactoryHolder.getInteropView() : null;
        if (interopView != null) {
            return interopView;
        }
        throw new IllegalStateException("Could not fetch interop view");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x006f A[LOOP:0: B:22:0x0062->B:26:0x006f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x004c A[EDGE_INSN: B:31:0x004c->B:18:0x004c BREAK  A[LOOP:0: B:22:0x0062->B:26:0x006f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0056 -> B:21:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object j(defpackage.e91 r7, defpackage.b9 r8) {
        /*
            boolean r0 = r8 instanceof defpackage.zw
            if (r0 == 0) goto L13
            r0 = r8
            zw r0 = (defpackage.zw) r0
            int r1 = r0.i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.i = r1
            goto L18
        L13:
            zw r0 = new zw
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.h
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.d
            int r2 = r0.i
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            e91 r7 = r0.g
            defpackage.k2.B(r8)
            goto L59
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            defpackage.k2.B(r8)
            g91 r8 = r7.h
            jt0 r8 = r8.v
            java.lang.Object r8 = r8.a
            int r2 = r8.size()
            r5 = r4
        L40:
            if (r5 >= r2) goto L75
            java.lang.Object r6 = r8.get(r5)
            ot0 r6 = (defpackage.ot0) r6
            boolean r6 = r6.d
            if (r6 == 0) goto L72
        L4c:
            androidx.compose.ui.input.pointer.PointerEventPass r8 = androidx.compose.ui.input.pointer.PointerEventPass.f
            r0.g = r7
            r0.i = r3
            java.lang.Object r8 = r7.a(r8, r0)
            if (r8 != r1) goto L59
            return r1
        L59:
            jt0 r8 = (defpackage.jt0) r8
            java.lang.Object r8 = r8.a
            int r2 = r8.size()
            r5 = r4
        L62:
            if (r5 >= r2) goto L75
            java.lang.Object r6 = r8.get(r5)
            ot0 r6 = (defpackage.ot0) r6
            boolean r6 = r6.d
            if (r6 == 0) goto L6f
            goto L4c
        L6f:
            int r5 = r5 + 1
            goto L62
        L72:
            int r5 = r5 + 1
            goto L40
        L75:
            ie1 r7 = defpackage.ie1.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vi1.j(e91, b9):java.lang.Object");
    }

    public static final Object k(g91 g91Var, gx gxVar, z81 z81Var) {
        CoroutineSingletons coroutineSingletons;
        ie1 ie1Var;
        pl plVar = z81Var.e;
        g60.s(plVar);
        ax axVar = new ax(plVar, gxVar, null);
        g91Var.getClass();
        pd pdVar = new pd(1, f60.t(z81Var));
        pdVar.r();
        e91 e91Var = new e91(g91Var, pdVar);
        synchronized (g91Var.w) {
            g91Var.w.b(e91Var);
            hl hlVarT = f60.t(f60.o(e91Var, e91Var, axVar));
            coroutineSingletons = CoroutineSingletons.d;
            xy0 xy0Var = new xy0(hlVarT, coroutineSingletons);
            ie1Var = ie1.a;
            xy0Var.o(ie1Var);
        }
        pdVar.t(new k61(3, e91Var));
        Object objQ = pdVar.q();
        return objQ == coroutineSingletons ? objQ : ie1Var;
    }

    public static final int l(long j, long j2) {
        boolean z = ((int) (j & 4294967295L)) != 0;
        if (z != (((int) (4294967295L & j2)) != 0)) {
            return z ? -1 : 1;
        }
        return (int) Math.signum(Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32)));
    }

    public static void m(int i2, String str, ArrayList arrayList, byte[] bArr, long[] jArr) {
        String strReplace;
        if (bArr == null || bArr.length == 0 || arrayList.size() >= 128) {
            return;
        }
        if (str == null) {
            strReplace = "LUT.cube";
        } else {
            strReplace = str.replace('\\', '/');
            int iLastIndexOf = strReplace.lastIndexOf(47);
            if (iLastIndexOf >= 0) {
                strReplace = strReplace.substring(iLastIndexOf + 1);
            }
        }
        if (strReplace.isEmpty() || strReplace.startsWith(".") || strReplace.startsWith("._")) {
            return;
        }
        String strReplace2 = str != null ? str.replace('\\', '/') : strReplace;
        if (strReplace2.contains("__MACOSX/")) {
            return;
        }
        if (!D(strReplace2)) {
            if (i2 >= 2 || !B(bArr, strReplace)) {
                return;
            }
            try {
                p(i2 + 1, strReplace, arrayList, bArr, jArr);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (bArr.length > 33554432) {
            return;
        }
        long length = jArr[0] + ((long) bArr.length);
        jArr[0] = length;
        if (length > 268435456) {
            return;
        }
        arrayList.add(new le0(bArr, strReplace));
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0311 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] o(byte[] r20, defpackage.qe0 r21, int r22) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 939
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vi1.o(byte[], qe0, int):byte[]");
    }

    public static void p(int i2, String str, ArrayList arrayList, byte[] bArr, long[] jArr) throws IOException {
        byte b2;
        byte b3;
        int i3;
        qe0 qe0Var;
        int i4;
        long length;
        char cD;
        String strSubstring = str;
        byte[] bArr2 = bArr;
        if (bArr2 == null || bArr2.length < 4) {
            return;
        }
        int i5 = 2;
        if (i2 > 2) {
            return;
        }
        String lowerCase = strSubstring != null ? strSubstring.toLowerCase(Locale.US) : "";
        int i6 = 1;
        if (bArr2.length < 32 || (bArr2[0] & 255) != 55 || (bArr2[1] & 255) != 122 || (bArr2[2] & 255) != 188 || (bArr2[3] & 255) != 175 || (bArr2[4] & 255) != 39 || (bArr2[5] & 255) != 28) {
            if (bArr.length < 4 || bArr[0] != 80 || bArr[1] != 75 || (((b2 = bArr[2]) != 3 && b2 != 5) || ((b3 = bArr[3]) != 4 && b3 != 6))) {
                if (bArr.length < 10 || (bArr[0] & 255) != 31 || (bArr[1] & 255) != 139) {
                    if (!F(bArr) && !lowerCase.endsWith(".tar")) {
                        throw new IOException("Unsupported archive format: " + strSubstring);
                    }
                    q(bArr, arrayList, jArr, i2);
                    return;
                }
                byte[] bArrK = K(new GZIPInputStream(new ByteArrayInputStream(bArr)), 268435456 - jArr[0]);
                if (F(bArrK) || lowerCase.endsWith(".tar.gz") || lowerCase.endsWith(".tgz")) {
                    q(bArrK, arrayList, jArr, i2);
                    return;
                }
                if (lowerCase.endsWith(".gz")) {
                    strSubstring = strSubstring.substring(0, str.length() - 3);
                }
                if (B(bArrK, strSubstring)) {
                    p(i2 + 1, strSubstring, arrayList, bArrK, jArr);
                    return;
                } else {
                    m(i2, strSubstring, arrayList, bArrK, jArr);
                    return;
                }
            }
            ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(bArr));
            while (true) {
                try {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry == null || arrayList.size() >= 128) {
                        break;
                    }
                    try {
                        try {
                            if (!nextEntry.isDirectory()) {
                                String name = nextEntry.getName();
                                if (!D(name)) {
                                    if (i2 < 2) {
                                        try {
                                            if (!C(name)) {
                                            }
                                        } catch (IOException unused) {
                                            zipInputStream.closeEntry();
                                        }
                                    }
                                }
                                try {
                                    long jMin = Math.min(33554432L, 268435456 - jArr[0]);
                                    if (jMin <= 0) {
                                        try {
                                            zipInputStream.closeEntry();
                                            break;
                                        } catch (Exception unused2) {
                                        }
                                    } else {
                                        try {
                                            m(i2, name, arrayList, K(zipInputStream, jMin), jArr);
                                        } catch (IOException unused3) {
                                        }
                                    }
                                } catch (IOException unused4) {
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                zipInputStream.closeEntry();
                            } catch (Exception unused5) {
                            }
                            throw th;
                        }
                    } catch (IOException unused6) {
                    }
                    try {
                        zipInputStream.closeEntry();
                    } catch (Exception unused7) {
                    }
                } catch (Throwable th2) {
                    try {
                        zipInputStream.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
            zipInputStream.close();
            return;
        }
        if (bArr2.length < 32) {
            throw new IOException("Truncated 7z header");
        }
        long jI = I(bArr2, 12);
        long jI2 = I(bArr2, 20);
        long j = jI + 32;
        if (j < 32 || jI2 <= 0 || j + jI2 > bArr2.length) {
            throw new IOException("Invalid 7z NextHeader bounds");
        }
        pe0 pe0Var = new pe0(bArr2, (int) j, (int) jI2);
        int iD = pe0Var.d();
        if (iD == 23) {
            qe0 qe0VarL = L(pe0Var);
            if (qe0VarL.c.length != 1) {
                throw new IOException("Unsupported multi-folder 7z encoded header");
            }
            byte[] bArrO = o(bArr2, qe0VarL, 0);
            pe0 pe0Var2 = new pe0(bArrO, 0, bArrO.length);
            iD = pe0Var2.d();
            pe0Var = pe0Var2;
        }
        if (iD != 1) {
            throw new IOException("Expected 7z kHeader, got 0x" + Integer.toHexString(iD));
        }
        qe0 qe0VarL2 = null;
        String[] strArr = null;
        boolean[] zArr = null;
        while (true) {
            int iD2 = pe0Var.d();
            if (iD2 == 0) {
                if (qe0VarL2 == null || strArr == null || qe0VarL2.c.length == 0) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                for (int i7 = 0; i7 < strArr.length; i7++) {
                    if (zArr == null || !zArr[i7]) {
                        arrayList2.add(strArr[i7]);
                    }
                }
                int i8 = 0;
                int i9 = 0;
                while (i8 < qe0VarL2.c.length && arrayList.size() < 128) {
                    me0 me0Var = qe0VarL2.c[i8];
                    int iMax = Math.max(i6, me0Var.c);
                    int i10 = 0;
                    while (true) {
                        if (i10 < iMax) {
                            int i11 = i9 + i10;
                            if (i11 < arrayList2.size()) {
                                String str2 = (String) arrayList2.get(i11);
                                if (D(str2) || (i2 < i5 && C(str2))) {
                                    long jC = me0Var.c();
                                    if (jC > 0 && jC <= 268435456) {
                                        byte[] bArrO2 = o(bArr2, qe0VarL2, i8);
                                        int i12 = 0;
                                        int i13 = 0;
                                        while (true) {
                                            if (i12 < iMax && arrayList.size() < 128) {
                                                int i14 = i9 + i12;
                                                long[] jArr2 = qe0VarL2.d;
                                                if (i14 < jArr2.length) {
                                                    bArrO2 = bArrO2;
                                                    length = jArr2[i14];
                                                } else {
                                                    length = iMax == i6 ? bArrO2.length : 0;
                                                }
                                                if (length >= 0) {
                                                    i3 = i8;
                                                    qe0Var = qe0VarL2;
                                                    byte[] bArr3 = bArrO2;
                                                    i4 = iMax;
                                                    int i15 = i12;
                                                    if (((long) i13) + length > bArr3.length) {
                                                        break;
                                                    }
                                                    if (i14 < arrayList2.size() && length > 0 && length <= 33554432) {
                                                        String str3 = (String) arrayList2.get(i14);
                                                        if (D(str3) || (i2 < 2 && C(str3))) {
                                                            m(i2, str3, arrayList, Arrays.copyOfRange(bArr3, i13, ((int) length) + i13), jArr);
                                                        }
                                                    }
                                                    i13 += (int) length;
                                                    i12 = i15 + 1;
                                                    iMax = i4;
                                                    bArrO2 = bArr3;
                                                    qe0VarL2 = qe0Var;
                                                    i8 = i3;
                                                    i6 = 1;
                                                }
                                            }
                                        }
                                    }
                                    i9 += i4;
                                    i8 = i3 + 1;
                                    bArr2 = bArr;
                                    qe0VarL2 = qe0Var;
                                    i5 = 2;
                                    i6 = 1;
                                }
                            }
                            i10++;
                            iMax = iMax;
                            bArr2 = bArr;
                            qe0VarL2 = qe0VarL2;
                            i8 = i8;
                            i5 = 2;
                            i6 = 1;
                        }
                        i3 = i8;
                        qe0Var = qe0VarL2;
                        i4 = iMax;
                        i9 += i4;
                        i8 = i3 + 1;
                        bArr2 = bArr;
                        qe0VarL2 = qe0Var;
                        i5 = 2;
                        i6 = 1;
                    }
                }
                return;
            }
            qe0 qe0Var2 = qe0VarL2;
            if (iD2 == i5) {
                while (pe0Var.d() != 0) {
                    pe0Var.k(pe0Var.f());
                }
            } else {
                if (iD2 == 4) {
                    qe0VarL2 = L(pe0Var);
                } else {
                    if (iD2 != 5) {
                        throw new IOException("Unknown 7z header section 0x" + Integer.toHexString(iD2));
                    }
                    int iF = (int) pe0Var.f();
                    String[] strArr2 = new String[iF];
                    boolean[] zArrC = new boolean[iF];
                    while (true) {
                        int iD3 = pe0Var.d();
                        if (iD3 == 0) {
                            break;
                        }
                        int iF2 = pe0Var.d + ((int) pe0Var.f());
                        if (iD3 == 14) {
                            zArrC = pe0Var.c(iF);
                        } else if (iD3 == 17 && pe0Var.d() == 0) {
                            for (int i16 = 0; i16 < iF; i16++) {
                                StringBuilder sb = new StringBuilder();
                                while (pe0Var.d + 1 < iF2 && (cD = (char) (pe0Var.d() | (pe0Var.d() << 8))) != 0) {
                                    sb.append(cD);
                                }
                                strArr2[i16] = sb.toString();
                            }
                        }
                        pe0Var.d = Math.min(pe0Var.e, iF2);
                    }
                    strArr = strArr2;
                    zArr = zArrC;
                }
                bArr2 = bArr;
                i5 = 2;
                i6 = 1;
            }
            qe0VarL2 = qe0Var2;
            bArr2 = bArr;
            i5 = 2;
            i6 = 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00e3  */
    public static void q(byte[] bArr, ArrayList arrayList, long[] jArr, int i2) {
        int i3;
        int iIndexOf;
        int i4 = 0;
        String strSubstring = null;
        while (true) {
            int i5 = i4 + 512;
            if (i5 > bArr.length || arrayList.size() >= 128) {
                return;
            }
            for (int i6 = 0; i6 < 512; i6++) {
                if (bArr[i4 + i6] != 0) {
                    int iMin = Math.min(bArr.length, i4 + 100);
                    int i7 = i4;
                    while (i7 < iMin && bArr[i7] != 0) {
                        i7++;
                    }
                    String str = new String(bArr, i4, i7 - i4, StandardCharsets.UTF_8);
                    int i8 = i4 + 345;
                    int iMin2 = Math.min(bArr.length, i4 + 500);
                    int i9 = i8;
                    while (i9 < iMin2 && bArr[i9] != 0) {
                        i9++;
                    }
                    Charset charset = StandardCharsets.UTF_8;
                    String str2 = new String(bArr, i8, i9 - i8, charset);
                    if (!str2.isEmpty()) {
                        str = str2 + "/" + str;
                    }
                    long J = J(bArr, i4 + 124, 12);
                    byte b2 = bArr[i4 + 156];
                    if (J < 0) {
                        return;
                    }
                    long j = i5;
                    if (j + J > bArr.length) {
                        return;
                    }
                    if (b2 == 76) {
                        int iMin3 = (int) Math.min(J, 4096L);
                        while (iMin3 > 0 && bArr[(i5 + iMin3) - 1] == 0) {
                            iMin3--;
                        }
                        strSubstring = new String(bArr, i5, iMin3, StandardCharsets.UTF_8);
                    } else if (b2 == 120) {
                        String str3 = new String(bArr, i5, (int) Math.min(J, 8192L), charset);
                        int iIndexOf2 = str3.indexOf(" path=");
                        if (iIndexOf2 >= 0 && (iIndexOf = str3.indexOf(10, (i3 = iIndexOf2 + 6))) > i3) {
                            strSubstring = str3.substring(i3, iIndexOf);
                        }
                    } else {
                        if (b2 == 0 || b2 == 48) {
                            if (strSubstring == null) {
                                strSubstring = str;
                            }
                            if (J > 0 && J <= 33554432 && (D(strSubstring) || C(strSubstring))) {
                                m(i2, strSubstring, arrayList, Arrays.copyOfRange(bArr, i5, ((int) J) + i5), jArr);
                            }
                        }
                        strSubstring = null;
                    }
                    long j2 = (J + 511) & (-512);
                    if (j + j2 > bArr.length) {
                        return;
                    } else {
                        i4 = i5 + ((int) j2);
                    }
                }
            }
            return;
        }
    }

    public static String r(int i2, long j, boolean z) {
        if (j < 0) {
            j = 0;
        }
        if (!z) {
            return String.format(Locale.US, "● %02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j / 60), Long.valueOf(j % 60)}, 2));
        }
        if (i2 < 1) {
            i2 = 1;
        }
        long j2 = j / ((long) i2);
        return String.format(Locale.US, "● %02d:%02d ▸ %02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j / 60), Long.valueOf(j % 60), Long.valueOf(j2 / 60), Long.valueOf(j2 % 60)}, 4));
    }

    public static final int t(vw vwVar, int i2) {
        boolean z = g60.A(vwVar.d, vw.e.d) >= 0;
        boolean zA = tw.a(i2, 1);
        if (zA && z) {
            return 3;
        }
        if (z) {
            return 1;
        }
        return zA ? 2 : 0;
    }

    public static long u() {
        return sg.b;
    }

    public static Set v() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.emptySet();
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.emptySet();
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.emptySet();
        }
    }

    public static final Class w(yf yfVar) {
        Class clsA = yfVar.a();
        g60.t(clsA, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return clsA;
    }

    public static final Class x(d70 d70Var) {
        g60.v(d70Var, "<this>");
        Class clsA = ((xf) d70Var).a();
        if (!clsA.isPrimitive()) {
            return clsA;
        }
        String name = clsA.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return !name.equals("double") ? clsA : Double.class;
            case 104431:
                return !name.equals("int") ? clsA : Integer.class;
            case 3039496:
                return !name.equals("byte") ? clsA : Byte.class;
            case 3052374:
                return !name.equals("char") ? clsA : Character.class;
            case 3327612:
                return !name.equals("long") ? clsA : Long.class;
            case 3625364:
                return !name.equals("void") ? clsA : Void.class;
            case 64711720:
                return !name.equals("boolean") ? clsA : Boolean.class;
            case 97526364:
                return !name.equals("float") ? clsA : Float.class;
            case 109413500:
                return !name.equals("short") ? clsA : Short.class;
            default:
                return clsA;
        }
    }

    public static final int y(Layout layout, int i2, boolean z) {
        if (i2 <= 0) {
            return 0;
        }
        if (i2 >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i2);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        if (lineStart != i2 && lineEnd != i2) {
            return lineForOffset;
        }
        if (lineStart == i2) {
            return z ? lineForOffset - 1 : lineForOffset;
        }
        return z ? lineForOffset : lineForOffset + 1;
    }

    public static final oz0 z(jg1 jg1Var) {
        am jl0Var;
        boolean zIsInstance;
        oz0 oz0Var;
        new it0(12);
        pg1 pg1VarC = ((ComponentActivity) jg1Var).c();
        if (jg1Var instanceof u30) {
            ComponentActivity componentActivity = (ComponentActivity) ((u30) jg1Var);
            zl zlVar = zl.b;
            g60.v(zlVar, "initialExtras");
            jl0Var = new jl0();
            jl0Var.a.putAll(zlVar.a);
            Application application = componentActivity.getApplication();
            LinkedHashMap linkedHashMap = jl0Var.a;
            if (application != null) {
                it0 it0Var = ig1.b;
                Application application2 = componentActivity.getApplication();
                g60.u(application2, "application");
                linkedHashMap.put(it0Var, application2);
            }
            linkedHashMap.put(e, componentActivity);
            linkedHashMap.put(f, componentActivity);
            Intent intent = componentActivity.getIntent();
            Bundle extras = intent != null ? intent.getExtras() : null;
            if (extras != null) {
                linkedHashMap.put(g, extras);
            }
        } else {
            jl0Var = zl.b;
        }
        g60.v(jl0Var, "defaultCreationExtras");
        yf yfVarA = bw0.a(oz0.class);
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) pg1VarC.a;
        oz0 oz0Var2 = (oz0) linkedHashMap2.get("androidx.lifecycle.internal.SavedStateHandlesVM");
        Class clsX = yfVarA.a;
        g60.v(clsX, "jClass");
        Map map = yf.b;
        g60.t(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = (Integer) map.get(clsX);
        if (num != null) {
            zIsInstance = od1.K(num.intValue(), oz0Var2);
        } else {
            if (clsX.isPrimitive()) {
                clsX = x(bw0.a(clsX));
            }
            zIsInstance = clsX.isInstance(oz0Var2);
        }
        if (zIsInstance) {
            g60.t(oz0Var2, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
        } else {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.putAll(jl0Var.a);
            linkedHashMap3.put(d2.P, "androidx.lifecycle.internal.SavedStateHandlesVM");
            try {
                try {
                    w(yfVarA);
                    oz0Var = new oz0();
                } catch (AbstractMethodError unused) {
                    w(yfVarA);
                    throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
                }
            } catch (AbstractMethodError unused2) {
                w(yfVarA);
                oz0Var = new oz0();
            }
            oz0Var2 = oz0Var;
            oz0 oz0Var3 = (oz0) linkedHashMap2.put("androidx.lifecycle.internal.SavedStateHandlesVM", oz0Var2);
            if (oz0Var3 != null) {
                oz0Var3.a();
            }
        }
        return oz0Var2;
    }

    public abstract boolean n(cv0 cv0Var);

    public abstract Object s(cv0 cv0Var);
}
