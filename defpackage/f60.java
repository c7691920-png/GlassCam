package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.graphics.BlendMode;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.KeyEvent;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.c;
import androidx.compose.ui.focus.CustomDestinationResult;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.focus.a;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class f60 {
    public static final d7 a = new d7(Float.POSITIVE_INFINITY);
    public static final e7 b = new e7(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final f7 c = new f7(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final g7 d = new g7(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final d7 e = new d7(Float.NEGATIVE_INFINITY);
    public static final e7 f = new e7(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final f7 g = new f7(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final g7 h = new g7(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final Object i = new Object();
    public static final sn j = new sn(1.0f, 1.0f);
    public static final jr k = new jr("COMPLETING_ALREADY", 1);
    public static final jr l = new jr("COMPLETING_WAITING_CHILDREN", 1);
    public static final jr m = new jr("COMPLETING_RETRY", 1);
    public static final jr n = new jr("TOO_LATE_TO_CANCEL", 1);
    public static final jr o = new jr("SEALED", 1);
    public static final lr p = new lr(false);
    public static final lr q = new lr(true);
    public static final it0 r = new it0(2);
    public static final jr s = new jr("NO_VALUE", 1);
    public static final jr t = new jr("NO_THREAD_ELEMENTS", 1);
    public static final dd u = new dd(9);
    public static final dd v = new dd(10);
    public static final dd w = new dd(11);

    public static void A(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [ex, java.lang.Object] */
    public static final CustomDestinationResult B(sv svVar, int i2) {
        int iOrdinal = svVar.z0().ordinal();
        CustomDestinationResult customDestinationResult = CustomDestinationResult.d;
        if (iOrdinal == 0) {
            return customDestinationResult;
        }
        CustomDestinationResult customDestinationResult2 = CustomDestinationResult.e;
        if (iOrdinal == 1) {
            sv svVarK = g60.K(svVar);
            if (svVarK == null) {
                throw new IllegalArgumentException("ActiveParent with no focused child");
            }
            CustomDestinationResult customDestinationResultB = B(svVarK, i2);
            if (customDestinationResultB == customDestinationResult) {
                customDestinationResultB = null;
            }
            if (customDestinationResultB != null) {
                return customDestinationResultB;
            }
            if (svVar.q) {
                return customDestinationResult;
            }
            svVar.q = true;
            try {
                qv qvVar = (qv) svVar.y0().k.g(new ev(i2));
                if (qvVar != qv.b) {
                    if (qvVar != qv.c) {
                        customDestinationResult = qvVar.a(i1.F) ? CustomDestinationResult.f : CustomDestinationResult.g;
                    }
                }
                return customDestinationResult;
            } finally {
                svVar.q = false;
            }
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return customDestinationResult;
            }
            throw new ei();
        }
        return customDestinationResult2;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [ex, java.lang.Object] */
    public static final CustomDestinationResult C(sv svVar, int i2) {
        if (!svVar.r) {
            svVar.r = true;
            try {
                qv qvVar = (qv) svVar.y0().j.g(new ev(i2));
                if (qvVar != qv.b) {
                    if (qvVar == qv.c) {
                        return CustomDestinationResult.e;
                    }
                    return qvVar.a(i1.F) ? CustomDestinationResult.f : CustomDestinationResult.g;
                }
            } finally {
                svVar.r = false;
            }
        }
        return CustomDestinationResult.d;
    }

    public static final CustomDestinationResult D(sv svVar, int i2) {
        ok0 ok0VarN;
        xj xjVar;
        int iOrdinal = svVar.z0().ordinal();
        CustomDestinationResult customDestinationResult = CustomDestinationResult.d;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                sv svVarK = g60.K(svVar);
                if (svVarK != null) {
                    return B(svVarK, i2);
                }
                throw new IllegalArgumentException("ActiveParent with no focused child");
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new ei();
                }
                ok0 ok0Var = svVar.d;
                if (!ok0Var.p) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                ok0 ok0Var2 = ok0Var.h;
                l80 l80VarU = g60.U(svVar);
                loop0: while (true) {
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
                                        int i3 = 0;
                                        for (ok0 ok0Var3 = ((nn) ok0VarN).r; ok0Var3 != null; ok0Var3 = ok0Var3.i) {
                                            if ((ok0Var3.f & 1024) != 0) {
                                                i3++;
                                                if (i3 == 1) {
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
                                        if (i3 == 1) {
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
                if (svVar2 == null) {
                    return customDestinationResult;
                }
                int iOrdinal2 = svVar2.z0().ordinal();
                if (iOrdinal2 == 0) {
                    return C(svVar2, i2);
                }
                if (iOrdinal2 == 1) {
                    return D(svVar2, i2);
                }
                if (iOrdinal2 == 2) {
                    return CustomDestinationResult.e;
                }
                if (iOrdinal2 != 3) {
                    throw new ei();
                }
                CustomDestinationResult customDestinationResultD = D(svVar2, i2);
                CustomDestinationResult customDestinationResult2 = customDestinationResultD != customDestinationResult ? customDestinationResultD : null;
                return customDestinationResult2 == null ? C(svVar2, i2) : customDestinationResult2;
            }
        }
        return customDestinationResult;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00c6  */
    public static final boolean E(sv svVar) {
        ok0 ok0VarN;
        xj xjVar;
        int iOrdinal = svVar.z0().ordinal();
        boolean zI = true;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                sv svVarK = g60.K(svVar);
                if (svVarK != null ? j(svVarK, false, true) : true) {
                    s(svVar);
                } else {
                    zI = false;
                }
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new ei();
                }
                ok0 ok0Var = svVar.d;
                if (!ok0Var.p) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                ok0 ok0Var2 = ok0Var.h;
                l80 l80VarU = g60.U(svVar);
                loop0: while (true) {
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
                                        int i2 = 0;
                                        for (ok0 ok0Var3 = ((nn) ok0VarN).r; ok0Var3 != null; ok0Var3 = ok0Var3.i) {
                                            if ((ok0Var3.f & 1024) != 0) {
                                                i2++;
                                                if (i2 == 1) {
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
                                        if (i2 == 1) {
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
                    FocusStateImpl focusStateImplZ0 = svVar2.z0();
                    zI = I(svVar2, svVar);
                    if (zI && focusStateImplZ0 != svVar2.z0()) {
                        od1.R(svVar2);
                    }
                } else if (((Boolean) ((a) g60.V(svVar).getFocusOwner()).a.f(null, null)).booleanValue()) {
                    s(svVar);
                } else {
                    zI = false;
                }
            }
        }
        if (zI) {
            od1.R(svVar);
        }
        return zI;
    }

    public static final boolean G(sv svVar) {
        Boolean boolH = H(svVar, 7);
        if (boolH != null) {
            return boolH.booleanValue();
        }
        return false;
    }

    public static final Boolean H(sv svVar, int i2) {
        Boolean boolValueOf;
        uv uvVarB0 = hm.b0(svVar);
        vv vvVar = new vv(svVar, 1);
        try {
            if (uvVarB0.a) {
                uv.a(uvVarB0);
            }
            uvVarB0.a = true;
            ((lm0) uvVarB0.c).b(vvVar);
            int iOrdinal = D(svVar, i2).ordinal();
            if (iOrdinal == 0) {
                boolValueOf = Boolean.valueOf(E(svVar));
            } else if (iOrdinal == 1) {
                boolValueOf = null;
            } else if (iOrdinal == 2) {
                boolValueOf = Boolean.TRUE;
            } else {
                if (iOrdinal != 3) {
                    throw new ei();
                }
                boolValueOf = null;
            }
            uv.b(uvVarB0);
            return boolValueOf;
        } catch (Throwable th) {
            uv.b(uvVarB0);
            throw th;
        }
    }

    public static final boolean I(sv svVar, sv svVar2) {
        ok0 ok0VarN;
        ok0 ok0VarN2;
        xj xjVar;
        xj xjVar2;
        ok0 ok0Var = svVar2.d;
        if (!ok0Var.p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        ok0 ok0Var2 = ok0Var.h;
        l80 l80VarU = g60.U(svVar2);
        loop0: while (true) {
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
                                int i2 = 0;
                                for (ok0 ok0Var3 = ((nn) ok0VarN).r; ok0Var3 != null; ok0Var3 = ok0Var3.i) {
                                    if ((ok0Var3.f & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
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
                                if (i2 == 1) {
                                }
                            }
                            ok0VarN = g60.n(lm0Var);
                        }
                    }
                    ok0Var2 = ok0Var2.h;
                }
            }
            l80VarU = l80VarU.s();
            ok0Var2 = (l80VarU == null || (xjVar2 = l80VarU.B) == null) ? null : (o91) xjVar2.e;
        }
        if (!g60.p(ok0VarN, svVar)) {
            throw new IllegalStateException("Non child node cannot request focus.");
        }
        int iOrdinal = svVar.z0().ordinal();
        FocusStateImpl focusStateImpl = FocusStateImpl.e;
        if (iOrdinal == 0) {
            s(svVar2);
            svVar.D0(focusStateImpl);
        } else if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return false;
            }
            if (iOrdinal != 3) {
                throw new ei();
            }
            ok0 ok0Var4 = svVar.d;
            if (!ok0Var4.p) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            ok0 ok0Var5 = ok0Var4.h;
            l80 l80VarU2 = g60.U(svVar);
            loop4: while (true) {
                if (l80VarU2 == null) {
                    ok0VarN2 = null;
                    break;
                }
                if ((((ok0) l80VarU2.B.f).g & 1024) != 0) {
                    while (ok0Var5 != null) {
                        if ((ok0Var5.f & 1024) != 0) {
                            ok0VarN2 = ok0Var5;
                            lm0 lm0Var2 = null;
                            while (ok0VarN2 != null) {
                                if (ok0VarN2 instanceof sv) {
                                    break loop4;
                                }
                                if ((ok0VarN2.f & 1024) != 0 && (ok0VarN2 instanceof nn)) {
                                    int i3 = 0;
                                    for (ok0 ok0Var6 = ((nn) ok0VarN2).r; ok0Var6 != null; ok0Var6 = ok0Var6.i) {
                                        if ((ok0Var6.f & 1024) != 0) {
                                            i3++;
                                            if (i3 == 1) {
                                                ok0VarN2 = ok0Var6;
                                            } else {
                                                if (lm0Var2 == null) {
                                                    lm0Var2 = new lm0(new ok0[16]);
                                                }
                                                if (ok0VarN2 != null) {
                                                    lm0Var2.b(ok0VarN2);
                                                    ok0VarN2 = null;
                                                }
                                                lm0Var2.b(ok0Var6);
                                            }
                                        }
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                ok0VarN2 = g60.n(lm0Var2);
                            }
                        }
                        ok0Var5 = ok0Var5.h;
                    }
                }
                l80VarU2 = l80VarU2.s();
                ok0Var5 = (l80VarU2 == null || (xjVar = l80VarU2.B) == null) ? null : (o91) xjVar.e;
            }
            sv svVar3 = (sv) ok0VarN2;
            if (svVar3 != null || !((Boolean) ((a) g60.V(svVar).getFocusOwner()).a.f(null, null)).booleanValue()) {
                if (svVar3 == null || !I(svVar3, svVar)) {
                    return false;
                }
                boolean zI = I(svVar, svVar2);
                if (svVar.z0() != focusStateImpl) {
                    throw new IllegalStateException("Deactivated node is focused");
                }
                if (!zI) {
                    return zI;
                }
                od1.R(svVar3);
                return zI;
            }
            s(svVar2);
            svVar.D0(focusStateImpl);
        } else {
            if (g60.K(svVar) == null) {
                throw new IllegalArgumentException("ActiveParent with no focused child");
            }
            sv svVarK = g60.K(svVar);
            if (!(svVarK != null ? j(svVarK, false, true) : true)) {
                return false;
            }
            s(svVar2);
        }
        return true;
    }

    public static final void J(float[] fArr) {
        int i2 = 0;
        while (i2 < 4) {
            int i3 = 0;
            while (i3 < 4) {
                fArr[(i3 * 4) + i2] = i2 == i3 ? 1.0f : 0.0f;
                i3++;
            }
            i2++;
        }
    }

    public static final void K(pl plVar, Object obj) {
        if (obj == t) {
            return;
        }
        if (!(obj instanceof dc1)) {
            Object objS = plVar.s(null, v);
            g60.t(objS, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            z1.v(objS);
            throw null;
        }
        dc1 dc1Var = (dc1) obj;
        zb1[] zb1VarArr = dc1Var.b;
        int length = zb1VarArr.length - 1;
        if (length < 0) {
            return;
        }
        zb1 zb1Var = zb1VarArr[length];
        g60.s(null);
        Object obj2 = dc1Var.a[length];
        throw null;
    }

    public static final String L(LinkedHashMap linkedHashMap) {
        g60.v(linkedHashMap, "trashedMap");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            try {
                jSONObject.put((String) entry.getKey(), ((Number) entry.getValue()).longValue());
            } catch (Exception unused) {
            }
        }
        String string = jSONObject.toString();
        g60.u(string, "toString(...)");
        return string;
    }

    public static final long M(float f2, long j2) {
        return c(Math.max(0.0f, ll.b(j2) - f2), Math.max(0.0f, ll.c(j2) - f2));
    }

    public static final Object N(pl plVar) {
        Object objS = plVar.s(0, u);
        g60.s(objS);
        return objS;
    }

    public static final void O(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void P(float[] fArr, float[] fArr2) {
        float fJ = g60.j(fArr, fArr2, 0, 0);
        float fJ2 = g60.j(fArr, fArr2, 0, 1);
        float fJ3 = g60.j(fArr, fArr2, 0, 2);
        float fJ4 = g60.j(fArr, fArr2, 0, 3);
        float fJ5 = g60.j(fArr, fArr2, 1, 0);
        float fJ6 = g60.j(fArr, fArr2, 1, 1);
        float fJ7 = g60.j(fArr, fArr2, 1, 2);
        float fJ8 = g60.j(fArr, fArr2, 1, 3);
        float fJ9 = g60.j(fArr, fArr2, 2, 0);
        float fJ10 = g60.j(fArr, fArr2, 2, 1);
        float fJ11 = g60.j(fArr, fArr2, 2, 2);
        float fJ12 = g60.j(fArr, fArr2, 2, 3);
        float fJ13 = g60.j(fArr, fArr2, 3, 0);
        float fJ14 = g60.j(fArr, fArr2, 3, 1);
        float fJ15 = g60.j(fArr, fArr2, 3, 2);
        float fJ16 = g60.j(fArr, fArr2, 3, 3);
        fArr[0] = fJ;
        fArr[1] = fJ2;
        fArr[2] = fJ3;
        fArr[3] = fJ4;
        fArr[4] = fJ5;
        fArr[5] = fJ6;
        fArr[6] = fJ7;
        fArr[7] = fJ8;
        fArr[8] = fJ9;
        fArr[9] = fJ10;
        fArr[10] = fJ11;
        fArr[11] = fJ12;
        fArr[12] = fJ13;
        fArr[13] = fJ14;
        fArr[14] = fJ15;
        fArr[15] = fJ16;
    }

    public static final BlendMode Q(int i2) {
        if (hm.E(i2, 0)) {
            return BlendMode.CLEAR;
        }
        if (hm.E(i2, 1)) {
            return BlendMode.SRC;
        }
        if (hm.E(i2, 2)) {
            return BlendMode.DST;
        }
        if (hm.E(i2, 3)) {
            return BlendMode.SRC_OVER;
        }
        if (hm.E(i2, 4)) {
            return BlendMode.DST_OVER;
        }
        if (hm.E(i2, 5)) {
            return BlendMode.SRC_IN;
        }
        if (hm.E(i2, 6)) {
            return BlendMode.DST_IN;
        }
        if (hm.E(i2, 7)) {
            return BlendMode.SRC_OUT;
        }
        if (hm.E(i2, 8)) {
            return BlendMode.DST_OUT;
        }
        if (hm.E(i2, 9)) {
            return BlendMode.SRC_ATOP;
        }
        if (hm.E(i2, 10)) {
            return BlendMode.DST_ATOP;
        }
        if (hm.E(i2, 11)) {
            return BlendMode.XOR;
        }
        if (hm.E(i2, 12)) {
            return BlendMode.PLUS;
        }
        if (hm.E(i2, 13)) {
            return BlendMode.MODULATE;
        }
        if (hm.E(i2, 14)) {
            return BlendMode.SCREEN;
        }
        if (hm.E(i2, 15)) {
            return BlendMode.OVERLAY;
        }
        if (hm.E(i2, 16)) {
            return BlendMode.DARKEN;
        }
        if (hm.E(i2, 17)) {
            return BlendMode.LIGHTEN;
        }
        if (hm.E(i2, 18)) {
            return BlendMode.COLOR_DODGE;
        }
        if (hm.E(i2, 19)) {
            return BlendMode.COLOR_BURN;
        }
        if (hm.E(i2, 20)) {
            return BlendMode.HARD_LIGHT;
        }
        if (hm.E(i2, 21)) {
            return BlendMode.SOFT_LIGHT;
        }
        if (hm.E(i2, 22)) {
            return BlendMode.DIFFERENCE;
        }
        if (hm.E(i2, 23)) {
            return BlendMode.EXCLUSION;
        }
        if (hm.E(i2, 24)) {
            return BlendMode.MULTIPLY;
        }
        if (hm.E(i2, 25)) {
            return BlendMode.HUE;
        }
        if (hm.E(i2, 26)) {
            return BlendMode.SATURATION;
        }
        if (hm.E(i2, 27)) {
            return BlendMode.COLOR;
        }
        return hm.E(i2, 28) ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    public static final PorterDuff.Mode R(int i2) {
        if (hm.E(i2, 0)) {
            return PorterDuff.Mode.CLEAR;
        }
        if (hm.E(i2, 1)) {
            return PorterDuff.Mode.SRC;
        }
        if (hm.E(i2, 2)) {
            return PorterDuff.Mode.DST;
        }
        if (hm.E(i2, 3)) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (hm.E(i2, 4)) {
            return PorterDuff.Mode.DST_OVER;
        }
        if (hm.E(i2, 5)) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (hm.E(i2, 6)) {
            return PorterDuff.Mode.DST_IN;
        }
        if (hm.E(i2, 7)) {
            return PorterDuff.Mode.SRC_OUT;
        }
        if (hm.E(i2, 8)) {
            return PorterDuff.Mode.DST_OUT;
        }
        if (hm.E(i2, 9)) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        if (hm.E(i2, 10)) {
            return PorterDuff.Mode.DST_ATOP;
        }
        if (hm.E(i2, 11)) {
            return PorterDuff.Mode.XOR;
        }
        if (hm.E(i2, 12)) {
            return PorterDuff.Mode.ADD;
        }
        if (hm.E(i2, 14)) {
            return PorterDuff.Mode.SCREEN;
        }
        if (hm.E(i2, 15)) {
            return PorterDuff.Mode.OVERLAY;
        }
        if (hm.E(i2, 16)) {
            return PorterDuff.Mode.DARKEN;
        }
        if (hm.E(i2, 17)) {
            return PorterDuff.Mode.LIGHTEN;
        }
        return hm.E(i2, 13) ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }

    public static void S(float[] fArr, float f2, float f3) {
        float f4 = (fArr[8] * 0.0f) + (fArr[4] * f3) + (fArr[0] * f2) + fArr[12];
        float f5 = (fArr[9] * 0.0f) + (fArr[5] * f3) + (fArr[1] * f2) + fArr[13];
        float f6 = (fArr[10] * 0.0f) + (fArr[6] * f3) + (fArr[2] * f2) + fArr[14];
        float f7 = (fArr[11] * 0.0f) + (fArr[7] * f3) + (fArr[3] * f2) + fArr[15];
        fArr[12] = f4;
        fArr[13] = f5;
        fArr[14] = f6;
        fArr[15] = f7;
    }

    public static final Object T(Object obj) {
        s40 s40Var;
        t40 t40Var = obj instanceof t40 ? (t40) obj : null;
        return (t40Var == null || (s40Var = t40Var.a) == null) ? obj : s40Var;
    }

    public static final Object U(pl plVar, Object obj) {
        if (obj == null) {
            obj = N(plVar);
        }
        if (obj == 0) {
            return t;
        }
        if (obj instanceof Integer) {
            return plVar.s(new dc1(((Number) obj).intValue(), plVar), w);
        }
        z1.v(obj);
        throw null;
    }

    public static Object V(gx gxVar, Object obj, hl hlVar) {
        g60.v(gxVar, "<this>");
        pl plVarM = hlVar.m();
        Object j60Var = plVarM == or.d ? new j60(hlVar) : new k60(hlVar, plVarM);
        od1.u(2, gxVar);
        return gxVar.f(obj, j60Var);
    }

    /* JADX WARN: Code duplicated, block: B:126:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:129:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:137:0x01e7 A[Catch: all -> 0x01f6, TRY_LEAVE, TryCatch #16 {all -> 0x01f6, blocks: (B:135:0x01db, B:137:0x01e7, B:146:0x01f9), top: B:277:0x01db, outer: #40 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x01f9 A[Catch: all -> 0x01f6, TRY_ENTER, TRY_LEAVE, TryCatch #16 {all -> 0x01f6, blocks: (B:135:0x01db, B:137:0x01e7, B:146:0x01f9), top: B:277:0x01db, outer: #40 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x0217  */
    /* JADX WARN: Code duplicated, block: B:162:0x0221  */
    /* JADX WARN: Code duplicated, block: B:163:0x0225  */
    /* JADX WARN: Code duplicated, block: B:172:0x0245 A[Catch: all -> 0x0284, TryCatch #28 {all -> 0x0284, blocks: (B:170:0x023f, B:172:0x0245, B:173:0x0249, B:175:0x024f), top: B:285:0x023f }] */
    /* JADX WARN: Code duplicated, block: B:175:0x024f A[Catch: all -> 0x0284, TRY_LEAVE, TryCatch #28 {all -> 0x0284, blocks: (B:170:0x023f, B:172:0x0245, B:173:0x0249, B:175:0x024f), top: B:285:0x023f }] */
    /* JADX WARN: Code duplicated, block: B:245:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:248:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:253:0x02ee A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:255:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:285:0x023f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:306:0x010b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x01d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:0x0229 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:0x0254 A[EDGE_INSN: B:313:0x0254->B:177:0x0254 BREAK  A[LOOP:0: B:173:0x0249->B:314:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:55:0x0115 A[Catch: all -> 0x012e, IllegalStateException -> 0x0130, IOException -> 0x0132, TRY_LEAVE, TryCatch #41 {IOException -> 0x0132, IllegalStateException -> 0x0130, blocks: (B:53:0x010b, B:55:0x0115, B:68:0x0134, B:69:0x0139), top: B:306:0x010b, outer: #13 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0134 A[Catch: all -> 0x012e, IllegalStateException -> 0x0130, IOException -> 0x0132, TRY_ENTER, TryCatch #41 {IOException -> 0x0132, IllegalStateException -> 0x0130, blocks: (B:53:0x010b, B:55:0x0115, B:68:0x0134, B:69:0x0139), top: B:306:0x010b, outer: #13 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0168  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r8v0, types: [uu0] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    public static void W(Context context, Executor executor, uu0 uu0Var, boolean z) throws Throwable {
        byte[] bArr;
        FileInputStream fileInputStreamA;
        IOException iOException;
        int i2;
        eo[] eoVarArrG;
        eo[] eoVarArr;
        bo boVar;
        uu0 uu0Var2;
        eo[] eoVarArr2;
        byte[] bArr2;
        ?? r8;
        boolean z2;
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        FileOutputStream fileOutputStream;
        Throwable th2;
        FileChannel channel;
        FileLock fileLockTryLock;
        byte[] bArr3;
        int i3;
        byte[] bArr4;
        ByteArrayOutputStream byteArrayOutputStream;
        ?? r11;
        boolean z3;
        ?? r9 = uu0Var;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            ?? r15 = 1;
            if (!z) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j2 = dataInputStream.readLong();
                            dataInputStream.close();
                            z3 = j2 == packageInfo.lastUpdateTime;
                            if (z3) {
                                r9.d(2, null);
                            }
                        } catch (Throwable th3) {
                            try {
                                dataInputStream.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (IOException unused) {
                        z3 = false;
                    }
                } else {
                    z3 = false;
                }
                if (z3) {
                    Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                    xu0.c(context, false);
                    return;
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            bo boVar2 = new bo(assets, executor, uu0Var, name, file2);
            byte[] bArr5 = boVar2.c;
            if (bArr5 != null) {
                if (!file2.exists()) {
                    try {
                        if (file2.createNewFile()) {
                            boVar2.f = true;
                            bArr = androidx.profileinstaller.a.a;
                            fileInputStreamA = boVar2.a(assets, "dexopt/baseline.prof");
                            if (fileInputStreamA != null) {
                                if (Arrays.equals(bArr, wi0.T(fileInputStreamA, 4))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                eoVarArrG = androidx.profileinstaller.a.g(fileInputStreamA, wi0.T(fileInputStreamA, 4), boVar2.e);
                                fileInputStreamA.close();
                                boVar2.g = eoVarArrG;
                            }
                            eoVarArr = boVar2.g;
                            if (eoVarArr != null) {
                                boVar = boVar2;
                            } else {
                                boVar = boVar2;
                            }
                            uu0Var2 = boVar.b;
                            eoVarArr2 = boVar.g;
                            if (eoVarArr2 != null) {
                                if (boVar.f) {
                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                }
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                byteArrayOutputStream.write(bArr);
                                byteArrayOutputStream.write(bArr4);
                                if (androidx.profileinstaller.a.i(byteArrayOutputStream, bArr4, eoVarArr2)) {
                                    boVar.h = byteArrayOutputStream.toByteArray();
                                    byteArrayOutputStream.close();
                                    boVar.g = null;
                                } else {
                                    uu0Var2.d(5, null);
                                    boVar.g = null;
                                    byteArrayOutputStream.close();
                                }
                            }
                            bArr2 = boVar.h;
                            if (bArr2 != null) {
                                if (boVar.f) {
                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                }
                                byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                fileOutputStream = new FileOutputStream(boVar.d);
                                channel = fileOutputStream.getChannel();
                                fileLockTryLock = channel.tryLock();
                                if (fileLockTryLock != null) {
                                    if (fileLockTryLock.isValid()) {
                                        bArr3 = new byte[512];
                                        while (true) {
                                            i3 = byteArrayInputStream.read(bArr3);
                                            if (i3 > 0) {
                                                break;
                                                break;
                                            }
                                            fileOutputStream.write(bArr3, 0, i3);
                                        }
                                        r15 = 1;
                                        boVar.b(1, null);
                                        fileLockTryLock.close();
                                        channel.close();
                                        fileOutputStream.close();
                                        byteArrayInputStream.close();
                                        boVar.h = null;
                                        boVar.g = null;
                                        z2 = true;
                                    }
                                }
                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                            }
                            z2 = false;
                            r15 = 1;
                            if (z2) {
                                A(packageInfo, filesDir);
                            }
                        } else {
                            boVar2.b(4, null);
                        }
                    } catch (IOException unused2) {
                        boVar2.b(4, null);
                    }
                } else if (file2.canWrite()) {
                    boVar2.f = true;
                    bArr = androidx.profileinstaller.a.a;
                    try {
                        fileInputStreamA = boVar2.a(assets, "dexopt/baseline.prof");
                    } catch (FileNotFoundException e2) {
                        r9.d(6, e2);
                        fileInputStreamA = null;
                    } catch (IOException e3) {
                        r9.d(7, e3);
                        fileInputStreamA = null;
                    }
                    try {
                        if (fileInputStreamA != null) {
                            try {
                                if (Arrays.equals(bArr, wi0.T(fileInputStreamA, 4))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                eoVarArrG = androidx.profileinstaller.a.g(fileInputStreamA, wi0.T(fileInputStreamA, 4), boVar2.e);
                                try {
                                    fileInputStreamA.close();
                                } catch (IOException e4) {
                                    r9.d(7, e4);
                                }
                                boVar2.g = eoVarArrG;
                            } catch (IOException e5) {
                                i2 = 7;
                                r9.d(7, e5);
                                try {
                                    fileInputStreamA.close();
                                } catch (IOException e6) {
                                    iOException = e6;
                                    r9.d(i2, iOException);
                                    eoVarArrG = null;
                                    boVar2.g = eoVarArrG;
                                    eoVarArr = boVar2.g;
                                    if (eoVarArr != null) {
                                        boVar = boVar2;
                                    } else {
                                        boVar = boVar2;
                                    }
                                    uu0Var2 = boVar.b;
                                    eoVarArr2 = boVar.g;
                                    if (eoVarArr2 != null) {
                                        if (boVar.f) {
                                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                        }
                                        try {
                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                            try {
                                                byteArrayOutputStream.write(bArr);
                                                byteArrayOutputStream.write(bArr4);
                                                if (androidx.profileinstaller.a.i(byteArrayOutputStream, bArr4, eoVarArr2)) {
                                                    uu0Var2.d(5, null);
                                                    boVar.g = null;
                                                    byteArrayOutputStream.close();
                                                } else {
                                                    boVar.h = byteArrayOutputStream.toByteArray();
                                                    byteArrayOutputStream.close();
                                                    boVar.g = null;
                                                }
                                            } catch (Throwable th5) {
                                                try {
                                                    byteArrayOutputStream.close();
                                                    throw th5;
                                                } catch (Throwable th6) {
                                                    th5.addSuppressed(th6);
                                                    throw th5;
                                                }
                                            }
                                        } catch (IOException e7) {
                                            uu0Var2.d(7, e7);
                                        } catch (IllegalStateException e8) {
                                            uu0Var2.d(8, e8);
                                        }
                                    }
                                    bArr2 = boVar.h;
                                    if (bArr2 != null) {
                                        z2 = false;
                                        r15 = 1;
                                    } else {
                                        try {
                                            if (boVar.f) {
                                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                            }
                                            try {
                                                try {
                                                    byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                                    try {
                                                        try {
                                                            fileOutputStream = new FileOutputStream(boVar.d);
                                                            try {
                                                                try {
                                                                    channel = fileOutputStream.getChannel();
                                                                    try {
                                                                        fileLockTryLock = channel.tryLock();
                                                                        try {
                                                                            try {
                                                                                if (fileLockTryLock != null) {
                                                                                    try {
                                                                                        if (fileLockTryLock.isValid()) {
                                                                                            bArr3 = new byte[512];
                                                                                            while (true) {
                                                                                                i3 = byteArrayInputStream.read(bArr3);
                                                                                                if (i3 > 0) {
                                                                                                    break;
                                                                                                } else {
                                                                                                    fileOutputStream.write(bArr3, 0, i3);
                                                                                                }
                                                                                            }
                                                                                            r15 = 1;
                                                                                            boVar.b(1, null);
                                                                                            fileLockTryLock.close();
                                                                                            channel.close();
                                                                                            fileOutputStream.close();
                                                                                            byteArrayInputStream.close();
                                                                                            boVar.h = null;
                                                                                            boVar.g = null;
                                                                                            z2 = true;
                                                                                        }
                                                                                    } catch (Throwable th7) {
                                                                                        th = th7;
                                                                                        Throwable th8 = th;
                                                                                        if (fileLockTryLock == null) {
                                                                                            throw th8;
                                                                                        }
                                                                                        try {
                                                                                            fileLockTryLock.close();
                                                                                            throw th8;
                                                                                        } catch (Throwable th9) {
                                                                                            th8.addSuppressed(th9);
                                                                                            throw th8;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                                                            } catch (Throwable th10) {
                                                                                th = th10;
                                                                            }
                                                                        } catch (Throwable th11) {
                                                                            th = th11;
                                                                            Throwable th12 = th;
                                                                            if (channel == null) {
                                                                                throw th12;
                                                                            }
                                                                            try {
                                                                                channel.close();
                                                                                throw th12;
                                                                            } catch (Throwable th13) {
                                                                                th12.addSuppressed(th13);
                                                                                throw th12;
                                                                            }
                                                                        }
                                                                    } catch (Throwable th14) {
                                                                        th = th14;
                                                                    }
                                                                } catch (Throwable th15) {
                                                                    th = th15;
                                                                    th2 = th;
                                                                    try {
                                                                        fileOutputStream.close();
                                                                        throw th2;
                                                                    } catch (Throwable th16) {
                                                                        th2.addSuppressed(th16);
                                                                        throw th2;
                                                                    }
                                                                }
                                                            } catch (Throwable th17) {
                                                                th = th17;
                                                                th2 = th;
                                                                fileOutputStream.close();
                                                                throw th2;
                                                            }
                                                        } catch (Throwable th18) {
                                                            th = th18;
                                                            th = th;
                                                            try {
                                                                byteArrayInputStream.close();
                                                                throw th;
                                                            } catch (Throwable th19) {
                                                                th.addSuppressed(th19);
                                                                throw th;
                                                            }
                                                        }
                                                    } catch (Throwable th20) {
                                                        th = th20;
                                                        th = th;
                                                        byteArrayInputStream.close();
                                                        throw th;
                                                    }
                                                } catch (FileNotFoundException e9) {
                                                    e = e9;
                                                    r9 = 1;
                                                    boVar.b(6, e);
                                                    r8 = r9;
                                                    boVar.h = null;
                                                    boVar.g = null;
                                                    z2 = false;
                                                    r15 = r8;
                                                } catch (IOException e10) {
                                                    e = e10;
                                                    r9 = 1;
                                                    boVar.b(7, e);
                                                    r8 = r9;
                                                    boVar.h = null;
                                                    boVar.g = null;
                                                    z2 = false;
                                                    r15 = r8;
                                                }
                                            } catch (FileNotFoundException e11) {
                                                e = e11;
                                                boVar.b(6, e);
                                                r8 = r9;
                                                boVar.h = null;
                                                boVar.g = null;
                                                z2 = false;
                                                r15 = r8;
                                            } catch (IOException e12) {
                                                e = e12;
                                                boVar.b(7, e);
                                                r8 = r9;
                                                boVar.h = null;
                                                boVar.g = null;
                                                z2 = false;
                                                r15 = r8;
                                            }
                                        } catch (Throwable th21) {
                                            boVar.h = null;
                                            boVar.g = null;
                                            throw th21;
                                        }
                                    }
                                    if (z2) {
                                        A(packageInfo, filesDir);
                                    }
                                    if (z2) {
                                        r11 = 0;
                                    } else {
                                        r11 = 0;
                                    }
                                    xu0.c(context, r11);
                                }
                                eoVarArrG = null;
                            } catch (IllegalStateException e13) {
                                try {
                                    r9.d(8, e13);
                                    try {
                                        fileInputStreamA.close();
                                    } catch (IOException e14) {
                                        iOException = e14;
                                        i2 = 7;
                                        r9.d(i2, iOException);
                                        eoVarArrG = null;
                                        boVar2.g = eoVarArrG;
                                        eoVarArr = boVar2.g;
                                        if (eoVarArr != null) {
                                            boVar = boVar2;
                                        } else {
                                            boVar = boVar2;
                                        }
                                        uu0Var2 = boVar.b;
                                        eoVarArr2 = boVar.g;
                                        if (eoVarArr2 != null) {
                                            if (boVar.f) {
                                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                            }
                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                            byteArrayOutputStream.write(bArr);
                                            byteArrayOutputStream.write(bArr4);
                                            if (androidx.profileinstaller.a.i(byteArrayOutputStream, bArr4, eoVarArr2)) {
                                                uu0Var2.d(5, null);
                                                boVar.g = null;
                                                byteArrayOutputStream.close();
                                            } else {
                                                boVar.h = byteArrayOutputStream.toByteArray();
                                                byteArrayOutputStream.close();
                                                boVar.g = null;
                                            }
                                        }
                                        bArr2 = boVar.h;
                                        if (bArr2 != null) {
                                            if (boVar.f) {
                                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                            }
                                            byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                            fileOutputStream = new FileOutputStream(boVar.d);
                                            channel = fileOutputStream.getChannel();
                                            fileLockTryLock = channel.tryLock();
                                            if (fileLockTryLock != null) {
                                                if (fileLockTryLock.isValid()) {
                                                    bArr3 = new byte[512];
                                                    while (true) {
                                                        i3 = byteArrayInputStream.read(bArr3);
                                                        if (i3 > 0) {
                                                            break;
                                                            break;
                                                        }
                                                        fileOutputStream.write(bArr3, 0, i3);
                                                    }
                                                    r15 = 1;
                                                    boVar.b(1, null);
                                                    fileLockTryLock.close();
                                                    channel.close();
                                                    fileOutputStream.close();
                                                    byteArrayInputStream.close();
                                                    boVar.h = null;
                                                    boVar.g = null;
                                                    z2 = true;
                                                }
                                            }
                                            throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                        }
                                        z2 = false;
                                        r15 = 1;
                                        if (z2) {
                                            A(packageInfo, filesDir);
                                        }
                                        if (z2) {
                                            r11 = 0;
                                        } else {
                                            r11 = 0;
                                        }
                                        xu0.c(context, r11);
                                    }
                                    eoVarArrG = null;
                                } catch (Throwable th22) {
                                    th = th22;
                                    Throwable th23 = th;
                                    try {
                                        fileInputStreamA.close();
                                        throw th23;
                                    } catch (IOException e15) {
                                        r9.d(7, e15);
                                        throw th23;
                                    }
                                }
                            }
                        }
                        eoVarArr = boVar2.g;
                        if (eoVarArr != null || Build.VERSION.SDK_INT < 31) {
                            boVar = boVar2;
                        } else {
                            try {
                                FileInputStream fileInputStreamA2 = boVar2.a(assets, "dexopt/baseline.profm");
                                if (fileInputStreamA2 != null) {
                                    try {
                                        if (!Arrays.equals(androidx.profileinstaller.a.b, wi0.T(fileInputStreamA2, 4))) {
                                            throw new IllegalStateException("Invalid magic");
                                        }
                                        boVar2.g = androidx.profileinstaller.a.d(fileInputStreamA2, wi0.T(fileInputStreamA2, 4), bArr5, eoVarArr);
                                        fileInputStreamA2.close();
                                        boVar = boVar2;
                                    } catch (Throwable th24) {
                                        try {
                                            fileInputStreamA2.close();
                                            throw th24;
                                        } catch (Throwable th25) {
                                            th24.addSuppressed(th25);
                                            throw th24;
                                        }
                                    }
                                } else {
                                    if (fileInputStreamA2 != null) {
                                        fileInputStreamA2.close();
                                    }
                                    boVar = null;
                                }
                            } catch (FileNotFoundException e16) {
                                r9.d(9, e16);
                            } catch (IOException e17) {
                                r9.d(7, e17);
                            } catch (IllegalStateException e18) {
                                boVar2.g = null;
                                r9.d(8, e18);
                            }
                            if (boVar == null) {
                                boVar = boVar2;
                            }
                        }
                        uu0Var2 = boVar.b;
                        eoVarArr2 = boVar.g;
                        if (eoVarArr2 != null && (bArr4 = boVar.c) != null) {
                            if (boVar.f) {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            byteArrayOutputStream.write(bArr);
                            byteArrayOutputStream.write(bArr4);
                            if (androidx.profileinstaller.a.i(byteArrayOutputStream, bArr4, eoVarArr2)) {
                                uu0Var2.d(5, null);
                                boVar.g = null;
                                byteArrayOutputStream.close();
                            } else {
                                boVar.h = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                                boVar.g = null;
                            }
                        }
                        bArr2 = boVar.h;
                        if (bArr2 != null) {
                            if (boVar.f) {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                            byteArrayInputStream = new ByteArrayInputStream(bArr2);
                            fileOutputStream = new FileOutputStream(boVar.d);
                            channel = fileOutputStream.getChannel();
                            fileLockTryLock = channel.tryLock();
                            if (fileLockTryLock != null) {
                                if (fileLockTryLock.isValid()) {
                                    bArr3 = new byte[512];
                                    while (true) {
                                        i3 = byteArrayInputStream.read(bArr3);
                                        if (i3 > 0) {
                                            break;
                                            break;
                                        }
                                        fileOutputStream.write(bArr3, 0, i3);
                                    }
                                    r15 = 1;
                                    boVar.b(1, null);
                                    fileLockTryLock.close();
                                    channel.close();
                                    fileOutputStream.close();
                                    byteArrayInputStream.close();
                                    boVar.h = null;
                                    boVar.g = null;
                                    z2 = true;
                                }
                            }
                            throw new IOException("Unable to acquire a lock on the underlying file channel.");
                        }
                        z2 = false;
                        r15 = 1;
                        if (z2) {
                            A(packageInfo, filesDir);
                        }
                    } catch (Throwable th26) {
                        th = th26;
                    }
                } else {
                    boVar2.b(4, null);
                }
                if (z2 || !z) {
                    r11 = 0;
                } else {
                    r11 = r15;
                }
                xu0.c(context, r11);
            }
            boVar2.b(3, Integer.valueOf(Build.VERSION.SDK_INT));
            z2 = false;
            if (z2) {
                r11 = 0;
            } else {
                r11 = 0;
            }
            xu0.c(context, r11);
        } catch (PackageManager.NameNotFoundException e19) {
            r9.d(7, e19);
            xu0.c(context, false);
        }
    }

    public static j6 a(float f2) {
        return new j6(Float.valueOf(f2), xe1.a, Float.valueOf(0.01f));
    }

    public static final void b(pk0 pk0Var, ex exVar, sj sjVar, int i2) {
        int i3;
        sjVar.V(-932836462);
        if ((i2 & 6) == 0) {
            i3 = (sjVar.f(pk0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= sjVar.h(exVar) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && sjVar.B()) {
            sjVar.P();
        } else {
            en0.b(sjVar, androidx.compose.ui.draw.a.a(pk0Var, exVar));
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new d4(pk0Var, exVar, i2, 1);
        }
    }

    public static final long c(float f2, float f3) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
        int i2 = ll.b;
        return jFloatToRawIntBits;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0149  */
    /* JADX WARN: Code duplicated, block: B:53:0x014d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0168  */
    /* JADX WARN: Code duplicated, block: B:61:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:62:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:68:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:71:0x0245  */
    /* JADX WARN: Code duplicated, block: B:72:0x0247  */
    /* JADX WARN: Code duplicated, block: B:75:0x0253  */
    /* JADX WARN: Code duplicated, block: B:76:0x0255  */
    /* JADX WARN: Code duplicated, block: B:82:0x0264  */
    public static final void d(final at atVar, final ex exVar, ex exVar2, ex exVar3, final cx cxVar, sj sjVar, final int i2) {
        int i3;
        or0 or0Var;
        int i4;
        final or0 or0Var2;
        boolean z;
        boolean zH;
        Object objK;
        ex exVar4;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objK2;
        final ex exVar5;
        final ex exVar6;
        g60.v(atVar, "state");
        sjVar.V(2128082943);
        if ((i2 & 6) == 0) {
            i3 = (sjVar.h(atVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= sjVar.h(exVar) ? 32 : 16;
        }
        int i5 = i3 | 3456;
        if ((i2 & 24576) == 0) {
            i5 |= sjVar.h(cxVar) ? 16384 : 8192;
        }
        if ((i5 & 9363) == 9362 && sjVar.B()) {
            sjVar.P();
            exVar5 = exVar2;
            exVar6 = exVar3;
        } else {
            w4 w4Var = nj.a;
            sjVar.U(520318767);
            Object objK3 = sjVar.K();
            if (objK3 == w4Var) {
                objK3 = new kb(2);
                sjVar.d0(objK3);
            }
            ex exVar7 = (ex) objK3;
            sjVar.p(false);
            sjVar.U(520320591);
            Object objK4 = sjVar.K();
            if (objK4 == w4Var) {
                objK4 = new kb(4);
                sjVar.d0(objK4);
            }
            ex exVar8 = (ex) objK4;
            sjVar.p(false);
            sjVar.U(520322638);
            Object objK5 = sjVar.K();
            if (objK5 == w4Var) {
                objK5 = go0.k(2);
                sjVar.d0(objK5);
            }
            or0 or0Var3 = (or0) objK5;
            sjVar.p(false);
            mk0 mk0Var = mk0.a;
            FillElement fillElement = c.b;
            pk0 pk0VarJ = hl0.j(hl0.l(androidx.compose.foundation.a.b(fillElement, m51.a, yi0.f)));
            ih ihVarA = gh.a(z7.b, d2.p, sjVar, 0);
            int i6 = sjVar.P;
            zr0 zr0VarM = sjVar.m();
            pk0 pk0VarZ = z(sjVar, pk0VarJ);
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
            if (sjVar.O) {
                or0Var = or0Var3;
            } else {
                or0Var = or0Var3;
                if (!g60.p(sjVar.K(), Integer.valueOf(i6))) {
                }
                u3 u3Var4 = kj.c;
                wk0.H(sjVar, u3Var4, pk0VarZ);
                float f2 = 16;
                float f3 = 12;
                pk0 pk0VarB = b.b(c.a, f2, f3);
                sy0 sy0VarA = ry0.a(z7.e, d2.o, sjVar, 54);
                i4 = sjVar.P;
                zr0 zr0VarM2 = sjVar.m();
                pk0 pk0VarZ2 = z(sjVar, pk0VarB);
                sjVar.X();
                if (sjVar.O) {
                    sjVar.l(ckVar);
                } else {
                    sjVar.g0();
                }
                wk0.H(sjVar, u3Var, sy0VarA);
                wk0.H(sjVar, u3Var2, zr0VarM2);
                if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i4))) {
                    z1.s(i4, sjVar, i4, u3Var3);
                }
                wk0.H(sjVar, u3Var4, pk0VarZ2);
                or0Var2 = or0Var;
                hm.e(k(c.f(38), false, cxVar, 7), 20, null, false, vi.a, sjVar, 24624, 12);
                hb1.b("Experimental LUT & ISP Lab", null, sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar.k(ae1.a)).h, sjVar, 390, 0, 65530);
                sjVar.U(-199566974);
                if ((i5 & 7168) == 2048) {
                    z = true;
                } else {
                    z = false;
                }
                zH = sjVar.h(atVar) | z;
                objK = sjVar.K();
                if (!zH || objK == w4Var) {
                    exVar4 = exVar8;
                    objK = new rb(1, exVar4, atVar);
                    sjVar.d0(objK);
                } else {
                    exVar4 = exVar8;
                }
                sjVar.p(false);
                ex exVar9 = exVar4;
                hm.e(k(mk0Var, false, (cx) objK, 7), f2, null, true, vi.b, sjVar, 27696, 4);
                sjVar.p(true);
                pk0 pk0VarC = b.c(fillElement, f2, 0.0f, 2);
                w7 w7Var = new w7(f3);
                sjVar.U(768359111);
                if ((i5 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zH2 = sjVar.h(atVar) | z2;
                if ((i5 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zH2 | z3;
                objK2 = sjVar.K();
                if (!z4 || objK2 == w4Var) {
                    exVar5 = exVar7;
                    objK2 = new ex() { // from class: ss
                        @Override // defpackage.ex
                        public final Object g(Object obj) {
                            ka0 ka0Var = (ka0) obj;
                            g60.v(ka0Var, "$this$LazyColumn");
                            ka0.c(ka0Var, new ri(1732183049, new vb(2, exVar5), true));
                            or0 or0Var4 = or0Var2;
                            at atVar2 = atVar;
                            ex exVar10 = exVar;
                            ka0.c(ka0Var, new ri(187320896, new ys(atVar2, exVar10, or0Var4), true));
                            ka0.c(ka0Var, new ri(1412986689, new ub(2, atVar2, exVar10), true));
                            return ie1.a;
                        }
                    };
                    sjVar.d0(objK2);
                } else {
                    exVar5 = exVar7;
                }
                sjVar.p(false);
                od1.l(pk0VarC, null, null, false, w7Var, null, null, false, (ex) objK2, sjVar, 24582);
                sjVar.p(true);
                exVar6 = exVar9;
            }
            z1.s(i6, sjVar, i6, u3Var3);
            u3 u3Var5 = kj.c;
            wk0.H(sjVar, u3Var5, pk0VarZ);
            float f4 = 16;
            float f5 = 12;
            pk0 pk0VarB2 = b.b(c.a, f4, f5);
            sy0 sy0VarA2 = ry0.a(z7.e, d2.o, sjVar, 54);
            i4 = sjVar.P;
            zr0 zr0VarM3 = sjVar.m();
            pk0 pk0VarZ3 = z(sjVar, pk0VarB2);
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(ckVar);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, u3Var, sy0VarA2);
            wk0.H(sjVar, u3Var2, zr0VarM3);
            if (sjVar.O) {
                z1.s(i4, sjVar, i4, u3Var3);
            } else {
                z1.s(i4, sjVar, i4, u3Var3);
            }
            wk0.H(sjVar, u3Var5, pk0VarZ3);
            or0Var2 = or0Var;
            hm.e(k(c.f(38), false, cxVar, 7), 20, null, false, vi.a, sjVar, 24624, 12);
            hb1.b("Experimental LUT & ISP Lab", null, sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar.k(ae1.a)).h, sjVar, 390, 0, 65530);
            sjVar.U(-199566974);
            if ((i5 & 7168) == 2048) {
                z = true;
            } else {
                z = false;
            }
            zH = sjVar.h(atVar) | z;
            objK = sjVar.K();
            if (zH) {
                exVar4 = exVar8;
                objK = new rb(1, exVar4, atVar);
                sjVar.d0(objK);
            } else {
                exVar4 = exVar8;
                objK = new rb(1, exVar4, atVar);
                sjVar.d0(objK);
            }
            sjVar.p(false);
            ex exVar10 = exVar4;
            hm.e(k(mk0Var, false, (cx) objK, 7), f4, null, true, vi.b, sjVar, 27696, 4);
            sjVar.p(true);
            pk0 pk0VarC2 = b.c(fillElement, f4, 0.0f, 2);
            w7 w7Var2 = new w7(f5);
            sjVar.U(768359111);
            if ((i5 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zH3 = sjVar.h(atVar) | z2;
            if ((i5 & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = zH3 | z3;
            objK2 = sjVar.K();
            if (z4) {
                exVar5 = exVar7;
                objK2 = new ex() { // from class: ss
                    @Override // defpackage.ex
                    public final Object g(Object obj) {
                        ka0 ka0Var = (ka0) obj;
                        g60.v(ka0Var, "$this$LazyColumn");
                        ka0.c(ka0Var, new ri(1732183049, new vb(2, exVar5), true));
                        or0 or0Var4 = or0Var2;
                        at atVar2 = atVar;
                        ex exVar11 = exVar;
                        ka0.c(ka0Var, new ri(187320896, new ys(atVar2, exVar11, or0Var4), true));
                        ka0.c(ka0Var, new ri(1412986689, new ub(2, atVar2, exVar11), true));
                        return ie1.a;
                    }
                };
                sjVar.d0(objK2);
            } else {
                exVar5 = exVar7;
                objK2 = new ex() { // from class: ss
                    @Override // defpackage.ex
                    public final Object g(Object obj) {
                        ka0 ka0Var = (ka0) obj;
                        g60.v(ka0Var, "$this$LazyColumn");
                        ka0.c(ka0Var, new ri(1732183049, new vb(2, exVar5), true));
                        or0 or0Var4 = or0Var2;
                        at atVar2 = atVar;
                        ex exVar11 = exVar;
                        ka0.c(ka0Var, new ri(187320896, new ys(atVar2, exVar11, or0Var4), true));
                        ka0.c(ka0Var, new ri(1412986689, new ub(2, atVar2, exVar11), true));
                        return ie1.a;
                    }
                };
                sjVar.d0(objK2);
            }
            sjVar.p(false);
            od1.l(pk0VarC2, null, null, false, w7Var2, null, null, false, (ex) objK2, sjVar, 24582);
            sjVar.p(true);
            exVar6 = exVar10;
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new gx() { // from class: ts
                @Override // defpackage.gx
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iO = eo0.o(i2 | 1);
                    ex exVar11 = exVar6;
                    cx cxVar2 = cxVar;
                    f60.d(atVar, exVar, exVar5, exVar11, cxVar2, (sj) obj, iO);
                    return ie1.a;
                }
            };
        }
    }

    public static final void e(final String str, final float f2, final hg hgVar, final long j2, final ex exVar, sj sjVar, final int i2) {
        int i3;
        sjVar.V(-291008055);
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
            i3 |= sjVar.e(j2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= sjVar.h(exVar) ? 16384 : 8192;
        }
        if ((i3 & 9363) == 9362 && sjVar.B()) {
            sjVar.P();
        } else {
            FillElement fillElement = c.a;
            sy0 sy0VarA = ry0.a(z7.e, d2.n, sjVar, 6);
            int i4 = sjVar.P;
            zr0 zr0VarM = sjVar.m();
            pk0 pk0VarZ = z(sjVar, fillElement);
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
            if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i4))) {
                z1.s(i4, sjVar, i4, u3Var);
            }
            wk0.H(sjVar, kj.c, pk0VarZ);
            d81 d81Var = ae1.a;
            hb1.b(str, null, sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar.k(d81Var)).l, sjVar, (i3 & 14) | 384, 0, 65530);
            hb1.b(String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1)), null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar.k(d81Var)).o, sjVar, (i3 >> 3) & 896, 0, 65530);
            sjVar.p(true);
            float fM = vn0.m(f2, hgVar.a, hgVar.b);
            p41 p41Var = p41.a;
            androidx.compose.material3.b.a(fM, exVar, null, false, hgVar, 0, null, p41.c(j2, j2, sjVar), null, sjVar, ((i3 >> 9) & 112) | ((i3 << 6) & 57344));
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new gx() { // from class: us
                @Override // defpackage.gx
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    f60.e(str, f2, hgVar, j2, exVar, (sj) obj, eo0.o(i2 | 1));
                    return ie1.a;
                }
            };
        }
    }

    public static final void f(Object[] objArr, long j2, Object obj) {
        objArr[((int) j2) & (objArr.length - 1)] = obj;
    }

    public static final boolean g(Object[] objArr, int i2, int i3, List list) {
        if (i3 != list.size()) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!g60.p(objArr[i2 + i4], list.get(i4))) {
                return false;
            }
        }
        return true;
    }

    public static final String h(Object[] objArr, int i2, int i3, x xVar) {
        StringBuilder sb = new StringBuilder((i3 * 3) + 2);
        sb.append("[");
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i2 + i4];
            if (obj == xVar) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        String string = sb.toString();
        g60.u(string, "toString(...)");
        return string;
    }

    public static final void i(oz0 oz0Var, rz0 rz0Var, tb0 tb0Var) {
        AutoCloseable autoCloseable;
        g60.v(rz0Var, "registry");
        g60.v(tb0Var, "lifecycle");
        hg1 hg1Var = oz0Var.a;
        if (hg1Var != null) {
            synchronized (hg1Var.a) {
                autoCloseable = (AutoCloseable) hg1Var.b.get("androidx.lifecycle.savedstate.vm.tag");
            }
        } else {
            autoCloseable = null;
        }
    }

    public static final boolean j(sv svVar, boolean z, boolean z2) {
        int iOrdinal = svVar.z0().ordinal();
        FocusStateImpl focusStateImpl = FocusStateImpl.f;
        if (iOrdinal == 0) {
            svVar.D0(focusStateImpl);
            if (z2) {
                od1.R(svVar);
            }
        } else if (iOrdinal == 1) {
            sv svVarK = g60.K(svVar);
            if (!(svVarK != null ? j(svVarK, z, z2) : true)) {
                return false;
            }
            svVar.D0(focusStateImpl);
            if (z2) {
                od1.R(svVar);
            }
        } else {
            if (iOrdinal == 2) {
                if (!z) {
                    return z;
                }
                svVar.D0(focusStateImpl);
                if (!z2) {
                    return z;
                }
                od1.R(svVar);
                return z;
            }
            if (iOrdinal != 3) {
                throw new ei();
            }
        }
        return true;
    }

    public static pk0 k(pk0 pk0Var, boolean z, cx cxVar, int i2) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        return m(pk0Var, new androidx.compose.foundation.b(z, null, null, cxVar));
    }

    public static int l(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static final pk0 m(pk0 pk0Var, hx hxVar) {
        return pk0Var.h(new mj(hxVar));
    }

    public static float[] n() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static hl o(hl hlVar, hl hlVar2, gx gxVar) {
        g60.v(gxVar, "<this>");
        if (gxVar instanceof b9) {
            return ((b9) gxVar).h(hlVar2, hlVar);
        }
        pl plVarM = hlVar2.m();
        return plVarM == or.d ? new h60(hlVar2, hlVar, gxVar) : new i60(hlVar2, plVarM, gxVar, hlVar);
    }

    public static final Object p(long j2, il ilVar) {
        ie1 ie1Var = ie1.a;
        if (j2 <= 0) {
            return ie1Var;
        }
        pd pdVar = new pd(1, t(ilVar));
        pdVar.r();
        if (j2 < Long.MAX_VALUE) {
            nl nlVarC = pdVar.h.c(d2.s);
            ln lnVar = nlVarC instanceof ln ? (ln) nlVarC : null;
            if (lnVar == null) {
                lnVar = sm.a;
            }
            lnVar.d(j2, pdVar);
        }
        Object objQ = pdVar.q();
        return objQ == CoroutineSingletons.d ? objQ : ie1Var;
    }

    public static final void q(fl0 fl0Var, rd rdVar, ta taVar, float f2, r31 r31Var, ya1 ya1Var, g60 g60Var, int i2) {
        ArrayList arrayList = fl0Var.h;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            hr0 hr0Var = (hr0) arrayList.get(i3);
            hr0Var.a.f(rdVar, taVar, f2, r31Var, ya1Var, g60Var, i2);
            rdVar.o(0.0f, hr0Var.a.b());
        }
    }

    public static final int r(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    public static final void s(sv svVar) {
        go0.l(svVar, new vv(svVar, 0));
        int iOrdinal = svVar.z0().ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            svVar.D0(FocusStateImpl.d);
        }
    }

    public static hl t(hl hlVar) {
        g60.v(hlVar, "<this>");
        il ilVar = hlVar instanceof il ? (il) hlVar : null;
        if (ilVar == null) {
            return hlVar;
        }
        hl hlVar2 = ilVar.f;
        if (hlVar2 != null) {
            return hlVar2;
        }
        jl jlVar = (jl) ilVar.m().c(d2.s);
        hl ioVar = jlVar != null ? new io((rl) jlVar, ilVar) : ilVar;
        ilVar.f = ioVar;
        return ioVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void u(mq mqVar) {
        if (((ok0) mqVar).d.p) {
            g60.S(mqVar, 1).H0();
        }
    }

    public static final void v(androidx.compose.ui.node.a aVar) {
        g60.U(aVar).A();
    }

    public static final long w(long j2, float[] fArr) {
        float fD = io0.d(j2);
        float fE = io0.e(j2);
        float f2 = 1 / (((fArr[7] * fE) + (fArr[3] * fD)) + fArr[15]);
        if (Float.isInfinite(f2) || Float.isNaN(f2)) {
            f2 = 0.0f;
        }
        return wk0.a(((fArr[4] * fE) + (fArr[0] * fD) + fArr[12]) * f2, ((fArr[5] * fE) + (fArr[1] * fD) + fArr[13]) * f2);
    }

    public static final void x(float[] fArr, zl0 zl0Var) {
        long jW = w(wk0.a(zl0Var.a, zl0Var.b), fArr);
        long jW2 = w(wk0.a(zl0Var.a, zl0Var.d), fArr);
        long jW3 = w(wk0.a(zl0Var.c, zl0Var.b), fArr);
        long jW4 = w(wk0.a(zl0Var.c, zl0Var.d), fArr);
        zl0Var.a = Math.min(Math.min(io0.d(jW), io0.d(jW2)), Math.min(io0.d(jW3), io0.d(jW4)));
        zl0Var.b = Math.min(Math.min(io0.e(jW), io0.e(jW2)), Math.min(io0.e(jW3), io0.e(jW4)));
        zl0Var.c = Math.max(Math.max(io0.d(jW), io0.d(jW2)), Math.max(io0.d(jW3), io0.d(jW4)));
        zl0Var.d = Math.max(Math.max(io0.e(jW), io0.e(jW2)), Math.max(io0.e(jW3), io0.e(jW4)));
    }

    public static final pk0 y(sj sjVar, pk0 pk0Var) {
        if (pk0Var.c(i1.x)) {
            return pk0Var;
        }
        sjVar.Q(null, 1219399079, null, 0);
        pk0 pk0Var2 = (pk0) pk0Var.f(mk0.a, new n(1, sjVar));
        sjVar.p(false);
        return pk0Var2;
    }

    public static final pk0 z(sj sjVar, pk0 pk0Var) {
        sjVar.U(439770924);
        pk0 pk0VarY = y(sjVar, pk0Var);
        sjVar.p(false);
        return pk0VarY;
    }

    public abstract void F();
}
