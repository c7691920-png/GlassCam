package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.text.Layout;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.state.ToggleableState;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class v3 extends n0 {
    public static final ll0 N;
    public ml0 A;
    public final nl0 B;
    public final kl0 C;
    public final kl0 D;
    public final String E;
    public final String F;
    public final p7 G;
    public final ml0 H;
    public c21 I;
    public boolean J;
    public final x1 K;
    public final ArrayList L;
    public final s3 M;
    public final AndroidComposeView d;
    public int e = Integer.MIN_VALUE;
    public final s3 f = new s3(this, 0);
    public final AccessibilityManager g;
    public long h;
    public final j3 i;
    public final k3 j;
    public List k;
    public final Handler l;
    public final o3 m;
    public int n;
    public e1 o;
    public boolean p;
    public final ml0 q;
    public final ml0 r;
    public final z61 s;
    public final z61 t;
    public int u;
    public Integer v;
    public final i8 w;
    public final ab x;
    public boolean y;
    public q3 z;

    static {
        int[] iArr = {2131034113, 2131034114, 2131034125, 2131034136, 2131034139, 2131034140, 2131034141, 2131034142, 2131034143, 2131034144, 2131034115, 2131034116, 2131034117, 2131034118, 2131034119, 2131034120, 2131034121, 2131034122, 2131034123, 2131034124, 2131034126, 2131034127, 2131034128, 2131034129, 2131034130, 2131034131, 2131034132, 2131034133, 2131034134, 2131034135, 2131034137, 2131034138};
        int i = q50.a;
        ll0 ll0Var = new ll0(32);
        int i2 = ll0Var.b;
        if (i2 < 0) {
            throw new IndexOutOfBoundsException("Index " + i2 + " must be in 0.." + ll0Var.b);
        }
        int i3 = i2 + 32;
        int[] iArr2 = ll0Var.a;
        if (iArr2.length < i3) {
            int[] iArrCopyOf = Arrays.copyOf(iArr2, Math.max(i3, (iArr2.length * 3) / 2));
            g60.u(iArrCopyOf, "copyOf(this, newSize)");
            ll0Var.a = iArrCopyOf;
        }
        int[] iArr3 = ll0Var.a;
        int i4 = ll0Var.b;
        if (i2 != i4) {
            j8.X(i3, i2, i4, iArr3, iArr3);
        }
        j8.Z(i2, 0, 12, iArr, iArr3);
        ll0Var.b += 32;
        N = ll0Var;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [j3] */
    /* JADX WARN: Type inference failed for: r2v5, types: [k3] */
    public v3(AndroidComposeView androidComposeView) {
        this.d = androidComposeView;
        Object systemService = androidComposeView.getContext().getSystemService("accessibility");
        g60.t(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        this.g = accessibilityManager;
        this.h = 100L;
        this.i = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: j3
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z) {
                v3 v3Var = this.a;
                v3Var.k = z ? v3Var.g.getEnabledAccessibilityServiceList(-1) : qr.d;
            }
        };
        this.j = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: k3
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z) {
                v3 v3Var = this.a;
                v3Var.k = v3Var.g.getEnabledAccessibilityServiceList(-1);
            }
        };
        this.k = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.l = new Handler(Looper.getMainLooper());
        this.m = new o3(this);
        this.n = Integer.MIN_VALUE;
        this.q = new ml0();
        this.r = new ml0();
        this.s = new z61();
        this.t = new z61();
        this.u = -1;
        this.w = new i8();
        this.x = vi1.a(1, 6, null);
        this.y = true;
        ml0 ml0Var = r50.a;
        g60.t(ml0Var, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.A = ml0Var;
        this.B = new nl0();
        this.C = new kl0();
        this.D = new kl0();
        this.E = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.F = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.G = new p7(11);
        this.H = new ml0();
        b21 b21VarA = androidComposeView.getSemanticsOwner().a();
        g60.t(ml0Var, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.I = new c21(b21VarA, ml0Var);
        androidComposeView.addOnAttachStateChangeListener(new l3(0, this));
        this.K = new x1(3, this);
        this.L = new ArrayList();
        this.M = new s3(this, 1);
    }

    public static /* synthetic */ void D(v3 v3Var, int i, int i2, Integer num, int i3) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        v3Var.C(i, i2, num, null);
    }

    public static CharSequence L(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i = 99999;
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(0, i);
                g60.t(charSequenceSubSequence, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
                return charSequenceSubSequence;
            }
        }
        return charSequence;
    }

    public static boolean p(b21 b21Var) {
        Object obj = b21Var.d.d.get(f21.y);
        if (obj == null) {
            obj = null;
        }
        ToggleableState toggleableState = (ToggleableState) obj;
        i21 i21Var = f21.q;
        LinkedHashMap linkedHashMap = b21Var.d.d;
        Object obj2 = linkedHashMap.get(i21Var);
        if (obj2 == null) {
            obj2 = null;
        }
        boolean z = toggleableState != null;
        Object obj3 = linkedHashMap.get(f21.x);
        if (((Boolean) (obj3 != null ? obj3 : null)) != null) {
            return true;
        }
        return z;
    }

    public static k7 r(b21 b21Var) {
        Object obj = b21Var.d.d.get(f21.v);
        if (obj == null) {
            obj = null;
        }
        k7 k7Var = (k7) obj;
        Object obj2 = b21Var.d.d.get(f21.s);
        if (obj2 == null) {
            obj2 = null;
        }
        List list = (List) obj2;
        return k7Var == null ? list != null ? (k7) lg.j0(list) : null : k7Var;
    }

    public static String s(b21 b21Var) {
        k7 k7Var;
        if (b21Var == null) {
            return null;
        }
        i21 i21Var = f21.a;
        x11 x11Var = b21Var.d;
        LinkedHashMap linkedHashMap = x11Var.d;
        if (linkedHashMap.containsKey(i21Var)) {
            return yi0.o((List) x11Var.b(i21Var), ",");
        }
        i21 i21Var2 = f21.v;
        if (linkedHashMap.containsKey(i21Var2)) {
            Object obj = linkedHashMap.get(i21Var2);
            if (obj == null) {
                obj = null;
            }
            k7 k7Var2 = (k7) obj;
            if (k7Var2 != null) {
                return k7Var2.a;
            }
            return null;
        }
        Object obj2 = linkedHashMap.get(f21.s);
        if (obj2 == null) {
            obj2 = null;
        }
        List list = (List) obj2;
        if (list == null || (k7Var = (k7) lg.j0(list)) == null) {
            return null;
        }
        return k7Var.a;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [cx, s70] */
    /* JADX WARN: Type inference failed for: r3v2, types: [cx, s70] */
    public static final boolean w(g01 g01Var, float f) {
        ?? r2 = g01Var.a;
        return (f < 0.0f && ((Number) r2.a()).floatValue() > 0.0f) || (f > 0.0f && ((Number) r2.a()).floatValue() < ((Number) g01Var.b.a()).floatValue());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [cx, s70] */
    /* JADX WARN: Type inference failed for: r3v1, types: [cx, s70] */
    public static final boolean x(g01 g01Var) {
        ?? r0 = g01Var.a;
        float fFloatValue = ((Number) r0.a()).floatValue();
        boolean z = g01Var.c;
        return (fFloatValue > 0.0f && !z) || (((Number) r0.a()).floatValue() < ((Number) g01Var.b.a()).floatValue() && z);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [cx, s70] */
    /* JADX WARN: Type inference failed for: r2v0, types: [cx, s70] */
    public static final boolean y(g01 g01Var) {
        ?? r0 = g01Var.a;
        float fFloatValue = ((Number) r0.a()).floatValue();
        float fFloatValue2 = ((Number) g01Var.b.a()).floatValue();
        boolean z = g01Var.c;
        return (fFloatValue < fFloatValue2 && !z) || (((Number) r0.a()).floatValue() > 0.0f && z);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x008a A[LOOP:1: B:16:0x004d->B:29:0x008a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x008c A[EDGE_INSN: B:43:0x008c->B:30:0x008c BREAK  A[LOOP:1: B:16:0x004d->B:29:0x008a], SYNTHETIC] */
    public final void A(b21 b21Var, c21 c21Var) {
        int[] iArr = y50.a;
        nl0 nl0Var = new nl0();
        List listH = b21.h(b21Var, true, 4);
        int size = listH.size();
        int i = 0;
        while (true) {
            l80 l80Var = b21Var.c;
            if (i >= size) {
                nl0 nl0Var2 = c21Var.b;
                int[] iArr2 = nl0Var2.b;
                long[] jArr = nl0Var2.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i2 != length) {
                                break;
                                break;
                            }
                            i2++;
                        } else {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((j & 255) < 128 && !nl0Var.c(iArr2[(i2 << 3) + i4])) {
                                    v(l80Var);
                                    return;
                                }
                                j >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            } else if (i2 != length) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                List listH2 = b21.h(b21Var, true, 4);
                int size2 = listH2.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    b21 b21Var2 = (b21) listH2.get(i5);
                    if (o().b(b21Var2.g)) {
                        Object objE = this.H.e(b21Var2.g);
                        g60.s(objE);
                        A(b21Var2, (c21) objE);
                    }
                }
                return;
            }
            b21 b21Var3 = (b21) listH.get(i);
            if (o().b(b21Var3.g)) {
                nl0 nl0Var3 = c21Var.b;
                int i6 = b21Var3.g;
                if (!nl0Var3.c(i6)) {
                    v(l80Var);
                    return;
                }
                nl0Var.a(i6);
            }
            i++;
        }
    }

    public final boolean B(AccessibilityEvent accessibilityEvent) {
        if (!t()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.p = true;
        }
        try {
            return ((Boolean) this.f.g(accessibilityEvent)).booleanValue();
        } finally {
            this.p = false;
        }
    }

    public final boolean C(int i, int i2, Integer num, List list) {
        if (i == Integer.MIN_VALUE || !t()) {
            return false;
        }
        AccessibilityEvent accessibilityEventJ = j(i, i2);
        if (num != null) {
            accessibilityEventJ.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventJ.setContentDescription(yi0.o(list, ","));
        }
        Trace.beginSection("sendEvent");
        try {
            return B(accessibilityEventJ);
        } finally {
            Trace.endSection();
        }
    }

    public final void E(String str, int i, int i2) {
        AccessibilityEvent accessibilityEventJ = j(z(i), 32);
        accessibilityEventJ.setContentChangeTypes(i2);
        if (str != null) {
            accessibilityEventJ.getText().add(str);
        }
        B(accessibilityEventJ);
    }

    public final void F(int i) {
        q3 q3Var = this.z;
        if (q3Var != null) {
            b21 b21Var = q3Var.a;
            if (i != b21Var.g) {
                return;
            }
            if (SystemClock.uptimeMillis() - q3Var.f <= 1000) {
                AccessibilityEvent accessibilityEventJ = j(z(b21Var.g), 131072);
                accessibilityEventJ.setFromIndex(q3Var.d);
                accessibilityEventJ.setToIndex(q3Var.e);
                accessibilityEventJ.setAction(q3Var.b);
                accessibilityEventJ.setMovementGranularity(q3Var.c);
                accessibilityEventJ.getText().add(s(b21Var));
                B(accessibilityEventJ);
            }
        }
        this.z = null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x025d  */
    /* JADX WARN: Code duplicated, block: B:104:0x026a A[LOOP:3: B:99:0x0259->B:104:0x026a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x0278  */
    /* JADX WARN: Code duplicated, block: B:112:0x028c A[LOOP:4: B:107:0x0274->B:112:0x028c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x02a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:118:0x02af  */
    /* JADX WARN: Code duplicated, block: B:120:0x02b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:125:0x02bb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:128:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:131:0x0315 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:132:0x0317  */
    /* JADX WARN: Code duplicated, block: B:133:0x0332  */
    /* JADX WARN: Code duplicated, block: B:134:0x0352  */
    /* JADX WARN: Code duplicated, block: B:136:0x036d  */
    /* JADX WARN: Code duplicated, block: B:138:0x0373  */
    /* JADX WARN: Code duplicated, block: B:141:0x0379  */
    /* JADX WARN: Code duplicated, block: B:146:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:148:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:149:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:151:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:153:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:156:0x03e5 A[LOOP:5: B:152:0x03d2->B:156:0x03e5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:160:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:163:0x0401  */
    /* JADX WARN: Code duplicated, block: B:167:0x0411  */
    /* JADX WARN: Code duplicated, block: B:168:0x0424  */
    /* JADX WARN: Code duplicated, block: B:170:0x042c  */
    /* JADX WARN: Code duplicated, block: B:172:0x043d  */
    /* JADX WARN: Code duplicated, block: B:174:0x0457  */
    /* JADX WARN: Code duplicated, block: B:176:0x045f  */
    /* JADX WARN: Code duplicated, block: B:178:0x046b  */
    /* JADX WARN: Code duplicated, block: B:181:0x0471  */
    /* JADX WARN: Code duplicated, block: B:183:0x047c  */
    /* JADX WARN: Code duplicated, block: B:185:0x0487  */
    /* JADX WARN: Code duplicated, block: B:187:0x048d  */
    /* JADX WARN: Code duplicated, block: B:190:0x0494  */
    /* JADX WARN: Code duplicated, block: B:198:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:200:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:201:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:203:0x04de  */
    /* JADX WARN: Code duplicated, block: B:205:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:207:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:208:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:211:0x0502  */
    /* JADX WARN: Code duplicated, block: B:214:0x050f  */
    /* JADX WARN: Code duplicated, block: B:216:0x0515 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:218:0x0518 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:237:0x0572  */
    /* JADX WARN: Code duplicated, block: B:247:0x04bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x04ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x0271 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x0273 A[EDGE_INSN: B:259:0x0273->B:106:0x0273 BREAK  A[LOOP:3: B:99:0x0259->B:104:0x026a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x0291 A[EDGE_INSN: B:261:0x0291->B:113:0x0291 BREAK  A[LOOP:4: B:107:0x0274->B:112:0x028c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x03e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x03de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:52:0x010a  */
    /* JADX WARN: Code duplicated, block: B:54:0x011b  */
    /* JADX WARN: Code duplicated, block: B:56:0x012e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0136  */
    /* JADX WARN: Code duplicated, block: B:59:0x0139  */
    /* JADX WARN: Code duplicated, block: B:62:0x0143  */
    /* JADX WARN: Code duplicated, block: B:63:0x016b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0179  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:69:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:73:0x01db  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:76:0x020a  */
    /* JADX WARN: Code duplicated, block: B:78:0x021b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0223  */
    /* JADX WARN: Code duplicated, block: B:82:0x0229  */
    /* JADX WARN: Code duplicated, block: B:86:0x0230  */
    /* JADX WARN: Code duplicated, block: B:89:0x0238  */
    /* JADX WARN: Code duplicated, block: B:93:0x023f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0253  */
    /* JADX WARN: Code duplicated, block: B:97:0x0255  */
    public final void G(ml0 ml0Var) {
        ArrayList arrayList;
        int[] iArr;
        long[] jArr;
        int i;
        int i2;
        int i3;
        ArrayList arrayList2;
        int[] iArr2;
        long[] jArr2;
        int i4;
        int i5;
        c21 c21Var;
        l01 l01Var;
        boolean z;
        LinkedHashMap linkedHashMap;
        i21 i21Var;
        i21 i21Var2;
        boolean zP;
        boolean zP2;
        LinkedHashMap linkedHashMap2;
        i21 i21Var3;
        String str;
        char c;
        int i6;
        i21 i21Var4;
        boolean zP3;
        int i7;
        boolean zP4;
        i21 i21Var5;
        k0 k0Var;
        Object obj;
        k0 k0Var2;
        boolean z2;
        List list;
        Object obj2;
        List list2;
        LinkedHashSet linkedHashSet;
        LinkedHashSet linkedHashSet2;
        Object value;
        int size;
        int i8;
        l01 l01Var2;
        Object obj3;
        Object obj4;
        Object obj5;
        k7 k7Var;
        String str2;
        Object obj6;
        k7 k7Var2;
        Object obj7;
        CharSequence charSequence;
        CharSequence charSequenceL;
        int length;
        int length2;
        int i9;
        int i10;
        int i11;
        boolean zContainsKey;
        boolean z3;
        AccessibilityEvent accessibilityEventK;
        int i12;
        Object obj8;
        String str3;
        Object value2;
        Object obj9;
        ml0 ml0Var2 = ml0Var;
        ArrayList arrayList3 = this.L;
        ArrayList arrayList4 = new ArrayList(arrayList3);
        arrayList3.clear();
        int[] iArr3 = ml0Var2.b;
        long[] jArr3 = ml0Var2.a;
        int length3 = jArr3.length - 2;
        if (length3 < 0) {
            return;
        }
        int i13 = 0;
        while (true) {
            long j = jArr3[i13];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i14 = 8;
                int i15 = 8 - ((~(i13 - length3)) >>> 31);
                long j2 = j;
                int i16 = 0;
                while (i16 < i15) {
                    if ((j2 & 255) < 128) {
                        int i17 = iArr3[(i13 << 3) + i16];
                        c21 c21Var2 = (c21) this.H.e(i17);
                        if (c21Var2 == null) {
                            i2 = i16;
                            i3 = i14;
                            arrayList2 = arrayList4;
                            iArr2 = iArr3;
                            jArr2 = jArr3;
                            i4 = length3;
                            i5 = i15;
                        } else {
                            d21 d21Var = (d21) ml0Var2.e(i17);
                            b21 b21Var = d21Var != null ? d21Var.a : null;
                            if (b21Var == null) {
                                g60.a0("no value for specified key");
                                throw null;
                            }
                            x11 x11Var = b21Var.d;
                            Iterator it = x11Var.iterator();
                            boolean z4 = false;
                            while (true) {
                                boolean zHasNext = it.hasNext();
                                x11 x11Var2 = c21Var2.a;
                                if (!zHasNext) {
                                    i2 = i16;
                                    arrayList2 = arrayList4;
                                    iArr2 = iArr3;
                                    jArr2 = jArr3;
                                    i4 = length3;
                                    i3 = 8;
                                    b21 b21Var2 = b21Var;
                                    int i18 = i17;
                                    i5 = i15;
                                    if (!z4) {
                                        Iterator it2 = x11Var2.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                z4 = false;
                                                break;
                                            } else {
                                                if (!b21Var2.i().d.containsKey((i21) ((Map.Entry) it2.next()).getKey())) {
                                                    z4 = true;
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    if (!z4) {
                                        break;
                                    }
                                    D(this, z(i18), 2048, 0, 8);
                                    break;
                                }
                                Map.Entry entry = (Map.Entry) it.next();
                                Object key = entry.getKey();
                                b21 b21Var3 = b21Var;
                                i21 i21Var6 = f21.o;
                                if (g60.p(key, i21Var6)) {
                                    c21Var = c21Var2;
                                } else {
                                    c21Var = c21Var2;
                                    if (!g60.p(entry.getKey(), f21.p)) {
                                        z = false;
                                    }
                                    linkedHashMap = x11Var2.d;
                                    if (z) {
                                        i21Var = (i21) entry.getKey();
                                        i21Var2 = f21.d;
                                        if (g60.p(i21Var, i21Var2)) {
                                            Object value3 = entry.getValue();
                                            g60.t(value3, "null cannot be cast to non-null type kotlin.String");
                                            str3 = (String) value3;
                                            if (linkedHashMap.containsKey(i21Var2)) {
                                                E(str3, i17, 8);
                                                c = '\b';
                                            }
                                            i16 = i16;
                                            c = '\b';
                                            i17 = i17;
                                            i6 = i15;
                                            b21Var = b21Var3;
                                            i15 = i6;
                                            i17 = i17;
                                        } else {
                                            if (g60.p(i21Var, f21.b)) {
                                                zP = true;
                                            } else {
                                                zP = g60.p(i21Var, f21.y);
                                            }
                                            if (zP) {
                                                D(this, z(i17), 2048, 64, 8);
                                                D(this, z(i17), 2048, 0, 8);
                                                c = '\b';
                                            } else {
                                                i16 = i16;
                                                if (g60.p(i21Var, f21.c)) {
                                                    D(this, z(i17), 2048, 64, 8);
                                                    D(this, z(i17), 2048, 0, 8);
                                                    c = '\b';
                                                } else {
                                                    zP2 = g60.p(i21Var, f21.x);
                                                    linkedHashMap2 = x11Var.d;
                                                    if (zP2) {
                                                        obj8 = linkedHashMap2.get(f21.q);
                                                        if (obj8 == null) {
                                                            obj8 = null;
                                                        }
                                                        D(this, z(i17), 2048, 64, 8);
                                                        D(this, z(i17), 2048, 0, 8);
                                                        c = '\b';
                                                    } else if (g60.p(i21Var, f21.a)) {
                                                        int iZ = z(i17);
                                                        Object value4 = entry.getValue();
                                                        g60.t(value4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                        C(iZ, 2048, 4, (List) value4);
                                                        i16 = i16;
                                                        c = '\b';
                                                        i17 = i17;
                                                        i6 = i15;
                                                        b21Var = b21Var3;
                                                        i15 = i6;
                                                        i17 = i17;
                                                    } else {
                                                        i21Var3 = f21.v;
                                                        str = "";
                                                        if (g60.p(i21Var, i21Var3)) {
                                                            arrayList4 = arrayList4;
                                                            iArr3 = iArr3;
                                                            jArr3 = jArr3;
                                                            length3 = length3;
                                                            b21Var3 = b21Var3;
                                                            i16 = i16;
                                                            c = '\b';
                                                            i17 = i17;
                                                            i6 = i15;
                                                            i21Var4 = f21.w;
                                                            zP3 = g60.p(i21Var, i21Var4);
                                                            i7 = b21Var3.g;
                                                            if (zP3) {
                                                                obj5 = linkedHashMap2.get(i21Var3);
                                                                if (obj5 == null) {
                                                                    obj5 = null;
                                                                }
                                                                k7Var = (k7) obj5;
                                                                if (k7Var != null) {
                                                                    str = str2;
                                                                }
                                                                ob1 ob1Var = (ob1) x11Var.b(i21Var4);
                                                                int iZ2 = z(i17);
                                                                long j3 = ob1Var.a;
                                                                B(k(iZ2, Integer.valueOf((int) (j3 >> 32)), Integer.valueOf((int) (j3 & 4294967295L)), Integer.valueOf(str.length()), L(str)));
                                                                F(i7);
                                                            } else {
                                                                if (g60.p(i21Var, i21Var6)) {
                                                                    zP4 = true;
                                                                } else {
                                                                    zP4 = g60.p(i21Var, f21.p);
                                                                }
                                                                if (zP4) {
                                                                    v(b21Var3.c);
                                                                    size = arrayList3.size();
                                                                    i8 = 0;
                                                                    while (true) {
                                                                        if (i8 < size) {
                                                                            l01Var2 = null;
                                                                            break;
                                                                        } else {
                                                                            if (((l01) arrayList3.get(i8)).d == i17) {
                                                                                l01Var2 = (l01) arrayList3.get(i8);
                                                                                break;
                                                                            }
                                                                            i8++;
                                                                        }
                                                                    }
                                                                    g60.s(l01Var2);
                                                                    obj3 = linkedHashMap2.get(i21Var6);
                                                                    if (obj3 == null) {
                                                                        obj3 = null;
                                                                    }
                                                                    l01Var2.h = (g01) obj3;
                                                                    obj4 = linkedHashMap2.get(f21.p);
                                                                    if (obj4 == null) {
                                                                        obj4 = null;
                                                                    }
                                                                    l01Var2.i = (g01) obj4;
                                                                    if (l01Var2.e.contains(l01Var2)) {
                                                                        this.d.getSnapshotObserver().a(l01Var2, this.M, new z2(2, l01Var2, this));
                                                                    }
                                                                } else if (g60.p(i21Var, f21.k)) {
                                                                    value = entry.getValue();
                                                                    g60.t(value, "null cannot be cast to non-null type kotlin.Boolean");
                                                                    if (((Boolean) value).booleanValue()) {
                                                                        B(j(z(i7), 8));
                                                                    }
                                                                    D(this, z(i7), 2048, 0, 8);
                                                                } else {
                                                                    i21Var5 = w11.u;
                                                                    if (g60.p(i21Var, i21Var5)) {
                                                                        list = (List) x11Var.b(i21Var5);
                                                                        obj2 = linkedHashMap.get(i21Var5);
                                                                        if (obj2 == null) {
                                                                            obj2 = null;
                                                                        }
                                                                        list2 = (List) obj2;
                                                                        if (list2 != null) {
                                                                            linkedHashSet = new LinkedHashSet();
                                                                            if (list.size() <= 0) {
                                                                                list.get(0).getClass();
                                                                                throw new ClassCastException();
                                                                            }
                                                                            linkedHashSet2 = new LinkedHashSet();
                                                                            if (list2.size() <= 0) {
                                                                                list2.get(0).getClass();
                                                                                throw new ClassCastException();
                                                                            }
                                                                            if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                            }
                                                                            z4 = true;
                                                                        } else if (!list.isEmpty()) {
                                                                            b21Var = b21Var3;
                                                                            i15 = i6;
                                                                            i17 = i17;
                                                                            z4 = true;
                                                                        }
                                                                    } else {
                                                                        if (entry.getValue() instanceof k0) {
                                                                            Object value5 = entry.getValue();
                                                                            g60.t(value5, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                            k0Var = (k0) value5;
                                                                            obj = linkedHashMap.get((i21) entry.getKey());
                                                                            if (obj == null) {
                                                                                obj = null;
                                                                            }
                                                                            if (k0Var != obj) {
                                                                                if (obj instanceof k0) {
                                                                                    k0Var2 = (k0) obj;
                                                                                    if (g60.p(k0Var.a, k0Var2.a)) {
                                                                                        kx kxVar = k0Var2.b;
                                                                                        kx kxVar2 = k0Var.b;
                                                                                        if (kxVar2 == null) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (!z2) {
                                                                                z4 = false;
                                                                            }
                                                                        }
                                                                        z4 = true;
                                                                    }
                                                                }
                                                            }
                                                        } else if (linkedHashMap2.containsKey(w11.i)) {
                                                            obj6 = linkedHashMap.get(i21Var3);
                                                            if (obj6 == null) {
                                                                obj6 = null;
                                                            }
                                                            k7Var2 = (k7) obj6;
                                                            if (k7Var2 == null) {
                                                                k7Var2 = "";
                                                            }
                                                            obj7 = linkedHashMap2.get(i21Var3);
                                                            if (obj7 == null) {
                                                                obj7 = null;
                                                            }
                                                            charSequence = (k7) obj7;
                                                            if (charSequence == null) {
                                                                charSequence = "";
                                                            }
                                                            charSequenceL = L(charSequence);
                                                            i6 = i15;
                                                            length = k7Var2.length();
                                                            length2 = charSequence.length();
                                                            arrayList4 = arrayList4;
                                                            if (length > length2) {
                                                                i9 = length2;
                                                            } else {
                                                                i9 = length;
                                                            }
                                                            iArr3 = iArr3;
                                                            i10 = 0;
                                                            while (true) {
                                                                jArr3 = jArr3;
                                                                if (i10 < i9) {
                                                                    length3 = length3;
                                                                    break;
                                                                }
                                                                length3 = length3;
                                                                if (k7Var2.charAt(i10) != charSequence.charAt(i10)) {
                                                                    break;
                                                                    break;
                                                                } else {
                                                                    i10++;
                                                                    jArr3 = jArr3;
                                                                    length3 = length3;
                                                                }
                                                            }
                                                            i11 = 0;
                                                            while (i11 < i9 - i10) {
                                                                i12 = i9;
                                                                if (k7Var2.charAt((length - 1) - i11) != charSequence.charAt((length2 - 1) - i11)) {
                                                                    break;
                                                                    break;
                                                                } else {
                                                                    i11++;
                                                                    i9 = i12;
                                                                }
                                                            }
                                                            int i19 = (length - i11) - i10;
                                                            int i20 = (length2 - i11) - i10;
                                                            i21 i21Var7 = f21.z;
                                                            boolean zContainsKey2 = linkedHashMap.containsKey(i21Var7);
                                                            boolean zContainsKey3 = linkedHashMap2.containsKey(i21Var7);
                                                            zContainsKey = linkedHashMap.containsKey(f21.v);
                                                            if (zContainsKey) {
                                                                z3 = false;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            if (zContainsKey) {
                                                            }
                                                            if (z3) {
                                                                int iZ3 = z(i17);
                                                                Integer numValueOf = Integer.valueOf(length2);
                                                                c = '\b';
                                                                accessibilityEventK = k(iZ3, 0, 0, numValueOf, charSequenceL);
                                                            } else {
                                                                int iZ4 = z(i17);
                                                                Integer numValueOf2 = Integer.valueOf(length2);
                                                                c = '\b';
                                                                accessibilityEventK = k(iZ4, 0, 0, numValueOf2, charSequenceL);
                                                            }
                                                            accessibilityEventK.setClassName("android.widget.EditText");
                                                            B(accessibilityEventK);
                                                            if (z3) {
                                                                long j4 = ((ob1) x11Var.b(f21.w)).a;
                                                                accessibilityEventK.setFromIndex((int) (j4 >> 32));
                                                                accessibilityEventK.setToIndex((int) (j4 & 4294967295L));
                                                                B(accessibilityEventK);
                                                            } else {
                                                                long j5 = ((ob1) x11Var.b(f21.w)).a;
                                                                accessibilityEventK.setFromIndex((int) (j5 >> 32));
                                                                accessibilityEventK.setToIndex((int) (j5 & 4294967295L));
                                                                B(accessibilityEventK);
                                                            }
                                                        } else {
                                                            arrayList4 = arrayList4;
                                                            iArr3 = iArr3;
                                                            jArr3 = jArr3;
                                                            length3 = length3;
                                                            b21Var3 = b21Var3;
                                                            i16 = i16;
                                                            c = '\b';
                                                            i17 = i17;
                                                            i6 = i15;
                                                            D(this, z(i17), 2048, 2, 8);
                                                        }
                                                        b21Var = b21Var3;
                                                        i15 = i6;
                                                        i17 = i17;
                                                    }
                                                }
                                                b21Var3 = b21Var3;
                                                i16 = i16;
                                                i17 = i17;
                                                i6 = i15;
                                                b21Var = b21Var3;
                                                i15 = i6;
                                                i17 = i17;
                                            }
                                        }
                                        b21Var3 = b21Var3;
                                        i17 = i17;
                                        i6 = i15;
                                        b21Var = b21Var3;
                                        i15 = i6;
                                        i17 = i17;
                                    } else {
                                        value2 = entry.getValue();
                                        obj9 = linkedHashMap.get((i21) entry.getKey());
                                        if (obj9 == null) {
                                            obj9 = null;
                                        }
                                        if (g60.p(value2, obj9)) {
                                            i16 = i16;
                                            c = '\b';
                                            i17 = i17;
                                            i6 = i15;
                                            b21Var = b21Var3;
                                            i15 = i6;
                                            i17 = i17;
                                        } else {
                                            i21Var = (i21) entry.getKey();
                                            i21Var2 = f21.d;
                                            if (g60.p(i21Var, i21Var2)) {
                                                Object value6 = entry.getValue();
                                                g60.t(value6, "null cannot be cast to non-null type kotlin.String");
                                                str3 = (String) value6;
                                                if (linkedHashMap.containsKey(i21Var2)) {
                                                    E(str3, i17, 8);
                                                    c = '\b';
                                                }
                                                i16 = i16;
                                                c = '\b';
                                                i17 = i17;
                                                i6 = i15;
                                                b21Var = b21Var3;
                                                i15 = i6;
                                                i17 = i17;
                                            } else {
                                                if (g60.p(i21Var, f21.b)) {
                                                    zP = true;
                                                } else {
                                                    zP = g60.p(i21Var, f21.y);
                                                }
                                                if (zP) {
                                                    D(this, z(i17), 2048, 64, 8);
                                                    D(this, z(i17), 2048, 0, 8);
                                                    c = '\b';
                                                } else {
                                                    i16 = i16;
                                                    if (g60.p(i21Var, f21.c)) {
                                                        D(this, z(i17), 2048, 64, 8);
                                                        D(this, z(i17), 2048, 0, 8);
                                                        c = '\b';
                                                    } else {
                                                        zP2 = g60.p(i21Var, f21.x);
                                                        linkedHashMap2 = x11Var.d;
                                                        if (zP2) {
                                                            obj8 = linkedHashMap2.get(f21.q);
                                                            if (obj8 == null) {
                                                                obj8 = null;
                                                            }
                                                            D(this, z(i17), 2048, 64, 8);
                                                            D(this, z(i17), 2048, 0, 8);
                                                            c = '\b';
                                                        } else if (g60.p(i21Var, f21.a)) {
                                                            int iZ5 = z(i17);
                                                            Object value7 = entry.getValue();
                                                            g60.t(value7, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                            C(iZ5, 2048, 4, (List) value7);
                                                            i16 = i16;
                                                            c = '\b';
                                                            i17 = i17;
                                                            i6 = i15;
                                                            b21Var = b21Var3;
                                                            i15 = i6;
                                                            i17 = i17;
                                                        } else {
                                                            i21Var3 = f21.v;
                                                            str = "";
                                                            if (g60.p(i21Var, i21Var3)) {
                                                                arrayList4 = arrayList4;
                                                                iArr3 = iArr3;
                                                                jArr3 = jArr3;
                                                                length3 = length3;
                                                                b21Var3 = b21Var3;
                                                                i16 = i16;
                                                                c = '\b';
                                                                i17 = i17;
                                                                i6 = i15;
                                                                i21Var4 = f21.w;
                                                                zP3 = g60.p(i21Var, i21Var4);
                                                                i7 = b21Var3.g;
                                                                if (zP3) {
                                                                    obj5 = linkedHashMap2.get(i21Var3);
                                                                    if (obj5 == null) {
                                                                        obj5 = null;
                                                                    }
                                                                    k7Var = (k7) obj5;
                                                                    if (k7Var != null && (str2 = k7Var.a) != null) {
                                                                        str = str2;
                                                                    }
                                                                    ob1 ob1Var2 = (ob1) x11Var.b(i21Var4);
                                                                    int iZ6 = z(i17);
                                                                    long j6 = ob1Var2.a;
                                                                    B(k(iZ6, Integer.valueOf((int) (j6 >> 32)), Integer.valueOf((int) (j6 & 4294967295L)), Integer.valueOf(str.length()), L(str)));
                                                                    F(i7);
                                                                } else {
                                                                    if (g60.p(i21Var, i21Var6)) {
                                                                        zP4 = true;
                                                                    } else {
                                                                        zP4 = g60.p(i21Var, f21.p);
                                                                    }
                                                                    if (zP4) {
                                                                        v(b21Var3.c);
                                                                        size = arrayList3.size();
                                                                        i8 = 0;
                                                                        while (true) {
                                                                            if (i8 < size) {
                                                                                l01Var2 = null;
                                                                                break;
                                                                            } else {
                                                                                if (((l01) arrayList3.get(i8)).d == i17) {
                                                                                    l01Var2 = (l01) arrayList3.get(i8);
                                                                                    break;
                                                                                }
                                                                                i8++;
                                                                            }
                                                                        }
                                                                        g60.s(l01Var2);
                                                                        obj3 = linkedHashMap2.get(i21Var6);
                                                                        if (obj3 == null) {
                                                                            obj3 = null;
                                                                        }
                                                                        l01Var2.h = (g01) obj3;
                                                                        obj4 = linkedHashMap2.get(f21.p);
                                                                        if (obj4 == null) {
                                                                            obj4 = null;
                                                                        }
                                                                        l01Var2.i = (g01) obj4;
                                                                        if (l01Var2.e.contains(l01Var2)) {
                                                                            this.d.getSnapshotObserver().a(l01Var2, this.M, new z2(2, l01Var2, this));
                                                                        }
                                                                    } else if (g60.p(i21Var, f21.k)) {
                                                                        value = entry.getValue();
                                                                        g60.t(value, "null cannot be cast to non-null type kotlin.Boolean");
                                                                        if (((Boolean) value).booleanValue()) {
                                                                            B(j(z(i7), 8));
                                                                        }
                                                                        D(this, z(i7), 2048, 0, 8);
                                                                    } else {
                                                                        i21Var5 = w11.u;
                                                                        if (g60.p(i21Var, i21Var5)) {
                                                                            list = (List) x11Var.b(i21Var5);
                                                                            obj2 = linkedHashMap.get(i21Var5);
                                                                            if (obj2 == null) {
                                                                                obj2 = null;
                                                                            }
                                                                            list2 = (List) obj2;
                                                                            if (list2 != null) {
                                                                                linkedHashSet = new LinkedHashSet();
                                                                                if (list.size() <= 0) {
                                                                                    list.get(0).getClass();
                                                                                    throw new ClassCastException();
                                                                                }
                                                                                linkedHashSet2 = new LinkedHashSet();
                                                                                if (list2.size() <= 0) {
                                                                                    list2.get(0).getClass();
                                                                                    throw new ClassCastException();
                                                                                }
                                                                                if (linkedHashSet.containsAll(linkedHashSet2) || !linkedHashSet2.containsAll(linkedHashSet)) {
                                                                                    z4 = true;
                                                                                } else {
                                                                                    z4 = false;
                                                                                }
                                                                            } else if (!list.isEmpty()) {
                                                                                b21Var = b21Var3;
                                                                                i15 = i6;
                                                                                i17 = i17;
                                                                                z4 = true;
                                                                            }
                                                                        } else {
                                                                            if (entry.getValue() instanceof k0) {
                                                                                Object value8 = entry.getValue();
                                                                                g60.t(value8, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                                k0Var = (k0) value8;
                                                                                obj = linkedHashMap.get((i21) entry.getKey());
                                                                                if (obj == null) {
                                                                                    obj = null;
                                                                                }
                                                                                if (k0Var != obj) {
                                                                                    if (obj instanceof k0) {
                                                                                        k0Var2 = (k0) obj;
                                                                                        if (g60.p(k0Var.a, k0Var2.a)) {
                                                                                            kx kxVar3 = k0Var2.b;
                                                                                            kx kxVar4 = k0Var.b;
                                                                                            z2 = (kxVar4 == null || kxVar3 == null) && (kxVar4 == null || kxVar3 != null);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                if (!z2) {
                                                                                    z4 = false;
                                                                                }
                                                                            }
                                                                            z4 = true;
                                                                        }
                                                                    }
                                                                }
                                                            } else if (linkedHashMap2.containsKey(w11.i)) {
                                                                obj6 = linkedHashMap.get(i21Var3);
                                                                if (obj6 == null) {
                                                                    obj6 = null;
                                                                }
                                                                k7Var2 = (k7) obj6;
                                                                if (k7Var2 == null) {
                                                                    k7Var2 = "";
                                                                }
                                                                obj7 = linkedHashMap2.get(i21Var3);
                                                                if (obj7 == null) {
                                                                    obj7 = null;
                                                                }
                                                                charSequence = (k7) obj7;
                                                                if (charSequence == null) {
                                                                    charSequence = "";
                                                                }
                                                                charSequenceL = L(charSequence);
                                                                i6 = i15;
                                                                length = k7Var2.length();
                                                                length2 = charSequence.length();
                                                                arrayList4 = arrayList4;
                                                                if (length > length2) {
                                                                    i9 = length2;
                                                                } else {
                                                                    i9 = length;
                                                                }
                                                                iArr3 = iArr3;
                                                                i10 = 0;
                                                                while (true) {
                                                                    jArr3 = jArr3;
                                                                    if (i10 < i9) {
                                                                        length3 = length3;
                                                                        break;
                                                                    }
                                                                    length3 = length3;
                                                                    if (k7Var2.charAt(i10) != charSequence.charAt(i10)) {
                                                                        break;
                                                                    }
                                                                    i10++;
                                                                    jArr3 = jArr3;
                                                                    length3 = length3;
                                                                }
                                                                i11 = 0;
                                                                while (i11 < i9 - i10) {
                                                                    i12 = i9;
                                                                    if (k7Var2.charAt((length - 1) - i11) != charSequence.charAt((length2 - 1) - i11)) {
                                                                        break;
                                                                    }
                                                                    i11++;
                                                                    i9 = i12;
                                                                }
                                                                int i110 = (length - i11) - i10;
                                                                int i21 = (length2 - i11) - i10;
                                                                i21 i21Var8 = f21.z;
                                                                boolean zContainsKey4 = linkedHashMap.containsKey(i21Var8);
                                                                boolean zContainsKey5 = linkedHashMap2.containsKey(i21Var8);
                                                                zContainsKey = linkedHashMap.containsKey(f21.v);
                                                                if (zContainsKey || zContainsKey4 || !zContainsKey5) {
                                                                    z3 = false;
                                                                } else {
                                                                    z3 = true;
                                                                }
                                                                boolean z5 = (zContainsKey || !zContainsKey4 || zContainsKey5) ? false : true;
                                                                if (z3 || z5) {
                                                                    int iZ7 = z(i17);
                                                                    Integer numValueOf3 = Integer.valueOf(length2);
                                                                    c = '\b';
                                                                    accessibilityEventK = k(iZ7, 0, 0, numValueOf3, charSequenceL);
                                                                } else {
                                                                    accessibilityEventK = j(z(i17), 16);
                                                                    accessibilityEventK.setFromIndex(i10);
                                                                    accessibilityEventK.setRemovedCount(i110);
                                                                    accessibilityEventK.setAddedCount(i21);
                                                                    accessibilityEventK.setBeforeText(k7Var2);
                                                                    accessibilityEventK.getText().add(charSequenceL);
                                                                    c = '\b';
                                                                }
                                                                accessibilityEventK.setClassName("android.widget.EditText");
                                                                B(accessibilityEventK);
                                                                if (z3 || z5) {
                                                                    long j7 = ((ob1) x11Var.b(f21.w)).a;
                                                                    accessibilityEventK.setFromIndex((int) (j7 >> 32));
                                                                    accessibilityEventK.setToIndex((int) (j7 & 4294967295L));
                                                                    B(accessibilityEventK);
                                                                }
                                                            } else {
                                                                arrayList4 = arrayList4;
                                                                iArr3 = iArr3;
                                                                jArr3 = jArr3;
                                                                length3 = length3;
                                                                b21Var3 = b21Var3;
                                                                i16 = i16;
                                                                c = '\b';
                                                                i17 = i17;
                                                                i6 = i15;
                                                                D(this, z(i17), 2048, 2, 8);
                                                            }
                                                            b21Var = b21Var3;
                                                            i15 = i6;
                                                            i17 = i17;
                                                        }
                                                    }
                                                    b21Var3 = b21Var3;
                                                    i16 = i16;
                                                    i17 = i17;
                                                    i6 = i15;
                                                    b21Var = b21Var3;
                                                    i15 = i6;
                                                    i17 = i17;
                                                }
                                            }
                                            b21Var3 = b21Var3;
                                            i17 = i17;
                                            i6 = i15;
                                            b21Var = b21Var3;
                                            i15 = i6;
                                            i17 = i17;
                                        }
                                    }
                                    i16 = i16;
                                    c21Var2 = c21Var;
                                    arrayList4 = arrayList4;
                                    iArr3 = iArr3;
                                    jArr3 = jArr3;
                                    length3 = length3;
                                }
                                int size2 = arrayList4.size();
                                int i22 = 0;
                                while (true) {
                                    if (i22 >= size2) {
                                        l01Var = null;
                                        break;
                                    }
                                    int i23 = size2;
                                    if (((l01) arrayList4.get(i22)).d == i17) {
                                        l01Var = (l01) arrayList4.get(i22);
                                        break;
                                    } else {
                                        i22++;
                                        size2 = i23;
                                    }
                                }
                                if (l01Var != null) {
                                    z = false;
                                } else {
                                    l01Var = new l01(i17, arrayList3);
                                    z = true;
                                }
                                arrayList3.add(l01Var);
                                linkedHashMap = x11Var2.d;
                                if (z) {
                                    value2 = entry.getValue();
                                    obj9 = linkedHashMap.get((i21) entry.getKey());
                                    if (obj9 == null) {
                                        obj9 = null;
                                    }
                                    if (g60.p(value2, obj9)) {
                                        i16 = i16;
                                        c = '\b';
                                        i17 = i17;
                                        i6 = i15;
                                        b21Var = b21Var3;
                                        i15 = i6;
                                        i17 = i17;
                                    } else {
                                        i21Var = (i21) entry.getKey();
                                        i21Var2 = f21.d;
                                        if (g60.p(i21Var, i21Var2)) {
                                            Object value9 = entry.getValue();
                                            g60.t(value9, "null cannot be cast to non-null type kotlin.String");
                                            str3 = (String) value9;
                                            if (linkedHashMap.containsKey(i21Var2)) {
                                                E(str3, i17, 8);
                                                c = '\b';
                                            }
                                            i16 = i16;
                                            c = '\b';
                                            i17 = i17;
                                            i6 = i15;
                                            b21Var = b21Var3;
                                            i15 = i6;
                                            i17 = i17;
                                        } else {
                                            if (g60.p(i21Var, f21.b)) {
                                                zP = true;
                                            } else {
                                                zP = g60.p(i21Var, f21.y);
                                            }
                                            if (zP) {
                                                D(this, z(i17), 2048, 64, 8);
                                                D(this, z(i17), 2048, 0, 8);
                                                c = '\b';
                                            } else {
                                                i16 = i16;
                                                if (g60.p(i21Var, f21.c)) {
                                                    D(this, z(i17), 2048, 64, 8);
                                                    D(this, z(i17), 2048, 0, 8);
                                                    c = '\b';
                                                } else {
                                                    zP2 = g60.p(i21Var, f21.x);
                                                    linkedHashMap2 = x11Var.d;
                                                    if (zP2) {
                                                        obj8 = linkedHashMap2.get(f21.q);
                                                        if (obj8 == null) {
                                                            obj8 = null;
                                                        }
                                                        D(this, z(i17), 2048, 64, 8);
                                                        D(this, z(i17), 2048, 0, 8);
                                                        c = '\b';
                                                    } else if (g60.p(i21Var, f21.a)) {
                                                        int iZ8 = z(i17);
                                                        Object value10 = entry.getValue();
                                                        g60.t(value10, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                        C(iZ8, 2048, 4, (List) value10);
                                                        i16 = i16;
                                                        c = '\b';
                                                        i17 = i17;
                                                        i6 = i15;
                                                        b21Var = b21Var3;
                                                        i15 = i6;
                                                        i17 = i17;
                                                    } else {
                                                        i21Var3 = f21.v;
                                                        str = "";
                                                        if (g60.p(i21Var, i21Var3)) {
                                                            arrayList4 = arrayList4;
                                                            iArr3 = iArr3;
                                                            jArr3 = jArr3;
                                                            length3 = length3;
                                                            b21Var3 = b21Var3;
                                                            i16 = i16;
                                                            c = '\b';
                                                            i17 = i17;
                                                            i6 = i15;
                                                            i21Var4 = f21.w;
                                                            zP3 = g60.p(i21Var, i21Var4);
                                                            i7 = b21Var3.g;
                                                            if (zP3) {
                                                                obj5 = linkedHashMap2.get(i21Var3);
                                                                if (obj5 == null) {
                                                                    obj5 = null;
                                                                }
                                                                k7Var = (k7) obj5;
                                                                if (k7Var != null) {
                                                                    str = str2;
                                                                }
                                                                ob1 ob1Var3 = (ob1) x11Var.b(i21Var4);
                                                                int iZ9 = z(i17);
                                                                long j8 = ob1Var3.a;
                                                                B(k(iZ9, Integer.valueOf((int) (j8 >> 32)), Integer.valueOf((int) (j8 & 4294967295L)), Integer.valueOf(str.length()), L(str)));
                                                                F(i7);
                                                            } else {
                                                                if (g60.p(i21Var, i21Var6)) {
                                                                    zP4 = true;
                                                                } else {
                                                                    zP4 = g60.p(i21Var, f21.p);
                                                                }
                                                                if (zP4) {
                                                                    v(b21Var3.c);
                                                                    size = arrayList3.size();
                                                                    i8 = 0;
                                                                    while (true) {
                                                                        if (i8 < size) {
                                                                            l01Var2 = null;
                                                                            break;
                                                                        } else {
                                                                            if (((l01) arrayList3.get(i8)).d == i17) {
                                                                                l01Var2 = (l01) arrayList3.get(i8);
                                                                                break;
                                                                            }
                                                                            i8++;
                                                                        }
                                                                    }
                                                                    g60.s(l01Var2);
                                                                    obj3 = linkedHashMap2.get(i21Var6);
                                                                    if (obj3 == null) {
                                                                        obj3 = null;
                                                                    }
                                                                    l01Var2.h = (g01) obj3;
                                                                    obj4 = linkedHashMap2.get(f21.p);
                                                                    if (obj4 == null) {
                                                                        obj4 = null;
                                                                    }
                                                                    l01Var2.i = (g01) obj4;
                                                                    if (l01Var2.e.contains(l01Var2)) {
                                                                        this.d.getSnapshotObserver().a(l01Var2, this.M, new z2(2, l01Var2, this));
                                                                    }
                                                                } else if (g60.p(i21Var, f21.k)) {
                                                                    value = entry.getValue();
                                                                    g60.t(value, "null cannot be cast to non-null type kotlin.Boolean");
                                                                    if (((Boolean) value).booleanValue()) {
                                                                        B(j(z(i7), 8));
                                                                    }
                                                                    D(this, z(i7), 2048, 0, 8);
                                                                } else {
                                                                    i21Var5 = w11.u;
                                                                    if (g60.p(i21Var, i21Var5)) {
                                                                        list = (List) x11Var.b(i21Var5);
                                                                        obj2 = linkedHashMap.get(i21Var5);
                                                                        if (obj2 == null) {
                                                                            obj2 = null;
                                                                        }
                                                                        list2 = (List) obj2;
                                                                        if (list2 != null) {
                                                                            linkedHashSet = new LinkedHashSet();
                                                                            if (list.size() <= 0) {
                                                                                list.get(0).getClass();
                                                                                throw new ClassCastException();
                                                                            }
                                                                            linkedHashSet2 = new LinkedHashSet();
                                                                            if (list2.size() <= 0) {
                                                                                list2.get(0).getClass();
                                                                                throw new ClassCastException();
                                                                            }
                                                                            if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                            }
                                                                            z4 = true;
                                                                        } else if (!list.isEmpty()) {
                                                                            b21Var = b21Var3;
                                                                            i15 = i6;
                                                                            i17 = i17;
                                                                            z4 = true;
                                                                        }
                                                                    } else {
                                                                        if (entry.getValue() instanceof k0) {
                                                                            Object value11 = entry.getValue();
                                                                            g60.t(value11, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                            k0Var = (k0) value11;
                                                                            obj = linkedHashMap.get((i21) entry.getKey());
                                                                            if (obj == null) {
                                                                                obj = null;
                                                                            }
                                                                            if (k0Var != obj) {
                                                                                if (obj instanceof k0) {
                                                                                    k0Var2 = (k0) obj;
                                                                                    if (g60.p(k0Var.a, k0Var2.a)) {
                                                                                        kx kxVar5 = k0Var2.b;
                                                                                        kx kxVar6 = k0Var.b;
                                                                                        if (kxVar6 == null) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (!z2) {
                                                                                z4 = false;
                                                                            }
                                                                        }
                                                                        z4 = true;
                                                                    }
                                                                }
                                                            }
                                                        } else if (linkedHashMap2.containsKey(w11.i)) {
                                                            obj6 = linkedHashMap.get(i21Var3);
                                                            if (obj6 == null) {
                                                                obj6 = null;
                                                            }
                                                            k7Var2 = (k7) obj6;
                                                            if (k7Var2 == null) {
                                                                k7Var2 = "";
                                                            }
                                                            obj7 = linkedHashMap2.get(i21Var3);
                                                            if (obj7 == null) {
                                                                obj7 = null;
                                                            }
                                                            charSequence = (k7) obj7;
                                                            if (charSequence == null) {
                                                                charSequence = "";
                                                            }
                                                            charSequenceL = L(charSequence);
                                                            i6 = i15;
                                                            length = k7Var2.length();
                                                            length2 = charSequence.length();
                                                            arrayList4 = arrayList4;
                                                            if (length > length2) {
                                                                i9 = length2;
                                                            } else {
                                                                i9 = length;
                                                            }
                                                            iArr3 = iArr3;
                                                            i10 = 0;
                                                            while (true) {
                                                                jArr3 = jArr3;
                                                                if (i10 < i9) {
                                                                    length3 = length3;
                                                                    break;
                                                                }
                                                                length3 = length3;
                                                                if (k7Var2.charAt(i10) != charSequence.charAt(i10)) {
                                                                    break;
                                                                    break;
                                                                } else {
                                                                    i10++;
                                                                    jArr3 = jArr3;
                                                                    length3 = length3;
                                                                }
                                                            }
                                                            i11 = 0;
                                                            while (i11 < i9 - i10) {
                                                                i12 = i9;
                                                                if (k7Var2.charAt((length - 1) - i11) != charSequence.charAt((length2 - 1) - i11)) {
                                                                    break;
                                                                    break;
                                                                } else {
                                                                    i11++;
                                                                    i9 = i12;
                                                                }
                                                            }
                                                            int i111 = (length - i11) - i10;
                                                            int i24 = (length2 - i11) - i10;
                                                            i21 i21Var9 = f21.z;
                                                            boolean zContainsKey6 = linkedHashMap.containsKey(i21Var9);
                                                            boolean zContainsKey7 = linkedHashMap2.containsKey(i21Var9);
                                                            zContainsKey = linkedHashMap.containsKey(f21.v);
                                                            if (zContainsKey) {
                                                                z3 = false;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            if (zContainsKey) {
                                                            }
                                                            if (z3) {
                                                                int iZ10 = z(i17);
                                                                Integer numValueOf4 = Integer.valueOf(length2);
                                                                c = '\b';
                                                                accessibilityEventK = k(iZ10, 0, 0, numValueOf4, charSequenceL);
                                                            } else {
                                                                int iZ11 = z(i17);
                                                                Integer numValueOf5 = Integer.valueOf(length2);
                                                                c = '\b';
                                                                accessibilityEventK = k(iZ11, 0, 0, numValueOf5, charSequenceL);
                                                            }
                                                            accessibilityEventK.setClassName("android.widget.EditText");
                                                            B(accessibilityEventK);
                                                            if (z3) {
                                                                long j9 = ((ob1) x11Var.b(f21.w)).a;
                                                                accessibilityEventK.setFromIndex((int) (j9 >> 32));
                                                                accessibilityEventK.setToIndex((int) (j9 & 4294967295L));
                                                                B(accessibilityEventK);
                                                            } else {
                                                                long j10 = ((ob1) x11Var.b(f21.w)).a;
                                                                accessibilityEventK.setFromIndex((int) (j10 >> 32));
                                                                accessibilityEventK.setToIndex((int) (j10 & 4294967295L));
                                                                B(accessibilityEventK);
                                                            }
                                                        } else {
                                                            arrayList4 = arrayList4;
                                                            iArr3 = iArr3;
                                                            jArr3 = jArr3;
                                                            length3 = length3;
                                                            b21Var3 = b21Var3;
                                                            i16 = i16;
                                                            c = '\b';
                                                            i17 = i17;
                                                            i6 = i15;
                                                            D(this, z(i17), 2048, 2, 8);
                                                        }
                                                        b21Var = b21Var3;
                                                        i15 = i6;
                                                        i17 = i17;
                                                    }
                                                }
                                                b21Var3 = b21Var3;
                                                i16 = i16;
                                                i17 = i17;
                                                i6 = i15;
                                                b21Var = b21Var3;
                                                i15 = i6;
                                                i17 = i17;
                                            }
                                        }
                                        b21Var3 = b21Var3;
                                        i17 = i17;
                                        i6 = i15;
                                        b21Var = b21Var3;
                                        i15 = i6;
                                        i17 = i17;
                                    }
                                } else {
                                    i21Var = (i21) entry.getKey();
                                    i21Var2 = f21.d;
                                    if (g60.p(i21Var, i21Var2)) {
                                        Object value12 = entry.getValue();
                                        g60.t(value12, "null cannot be cast to non-null type kotlin.String");
                                        str3 = (String) value12;
                                        if (linkedHashMap.containsKey(i21Var2)) {
                                            E(str3, i17, 8);
                                            c = '\b';
                                        }
                                        i16 = i16;
                                        c = '\b';
                                        i17 = i17;
                                        i6 = i15;
                                        b21Var = b21Var3;
                                        i15 = i6;
                                        i17 = i17;
                                    } else {
                                        if (g60.p(i21Var, f21.b)) {
                                            zP = true;
                                        } else {
                                            zP = g60.p(i21Var, f21.y);
                                        }
                                        if (zP) {
                                            D(this, z(i17), 2048, 64, 8);
                                            D(this, z(i17), 2048, 0, 8);
                                            c = '\b';
                                        } else {
                                            i16 = i16;
                                            if (g60.p(i21Var, f21.c)) {
                                                D(this, z(i17), 2048, 64, 8);
                                                D(this, z(i17), 2048, 0, 8);
                                                c = '\b';
                                            } else {
                                                zP2 = g60.p(i21Var, f21.x);
                                                linkedHashMap2 = x11Var.d;
                                                if (zP2) {
                                                    obj8 = linkedHashMap2.get(f21.q);
                                                    if (obj8 == null) {
                                                        obj8 = null;
                                                    }
                                                    D(this, z(i17), 2048, 64, 8);
                                                    D(this, z(i17), 2048, 0, 8);
                                                    c = '\b';
                                                } else if (g60.p(i21Var, f21.a)) {
                                                    int iZ12 = z(i17);
                                                    Object value13 = entry.getValue();
                                                    g60.t(value13, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                    C(iZ12, 2048, 4, (List) value13);
                                                    i16 = i16;
                                                    c = '\b';
                                                    i17 = i17;
                                                    i6 = i15;
                                                    b21Var = b21Var3;
                                                    i15 = i6;
                                                    i17 = i17;
                                                } else {
                                                    i21Var3 = f21.v;
                                                    str = "";
                                                    if (g60.p(i21Var, i21Var3)) {
                                                        arrayList4 = arrayList4;
                                                        iArr3 = iArr3;
                                                        jArr3 = jArr3;
                                                        length3 = length3;
                                                        b21Var3 = b21Var3;
                                                        i16 = i16;
                                                        c = '\b';
                                                        i17 = i17;
                                                        i6 = i15;
                                                        i21Var4 = f21.w;
                                                        zP3 = g60.p(i21Var, i21Var4);
                                                        i7 = b21Var3.g;
                                                        if (zP3) {
                                                            obj5 = linkedHashMap2.get(i21Var3);
                                                            if (obj5 == null) {
                                                                obj5 = null;
                                                            }
                                                            k7Var = (k7) obj5;
                                                            if (k7Var != null) {
                                                                str = str2;
                                                            }
                                                            ob1 ob1Var4 = (ob1) x11Var.b(i21Var4);
                                                            int iZ13 = z(i17);
                                                            long j11 = ob1Var4.a;
                                                            B(k(iZ13, Integer.valueOf((int) (j11 >> 32)), Integer.valueOf((int) (j11 & 4294967295L)), Integer.valueOf(str.length()), L(str)));
                                                            F(i7);
                                                        } else {
                                                            if (g60.p(i21Var, i21Var6)) {
                                                                zP4 = true;
                                                            } else {
                                                                zP4 = g60.p(i21Var, f21.p);
                                                            }
                                                            if (zP4) {
                                                                v(b21Var3.c);
                                                                size = arrayList3.size();
                                                                i8 = 0;
                                                                while (true) {
                                                                    if (i8 < size) {
                                                                        l01Var2 = null;
                                                                        break;
                                                                    } else {
                                                                        if (((l01) arrayList3.get(i8)).d == i17) {
                                                                            l01Var2 = (l01) arrayList3.get(i8);
                                                                            break;
                                                                        }
                                                                        i8++;
                                                                    }
                                                                }
                                                                g60.s(l01Var2);
                                                                obj3 = linkedHashMap2.get(i21Var6);
                                                                if (obj3 == null) {
                                                                    obj3 = null;
                                                                }
                                                                l01Var2.h = (g01) obj3;
                                                                obj4 = linkedHashMap2.get(f21.p);
                                                                if (obj4 == null) {
                                                                    obj4 = null;
                                                                }
                                                                l01Var2.i = (g01) obj4;
                                                                if (l01Var2.e.contains(l01Var2)) {
                                                                    this.d.getSnapshotObserver().a(l01Var2, this.M, new z2(2, l01Var2, this));
                                                                }
                                                            } else if (g60.p(i21Var, f21.k)) {
                                                                value = entry.getValue();
                                                                g60.t(value, "null cannot be cast to non-null type kotlin.Boolean");
                                                                if (((Boolean) value).booleanValue()) {
                                                                    B(j(z(i7), 8));
                                                                }
                                                                D(this, z(i7), 2048, 0, 8);
                                                            } else {
                                                                i21Var5 = w11.u;
                                                                if (g60.p(i21Var, i21Var5)) {
                                                                    list = (List) x11Var.b(i21Var5);
                                                                    obj2 = linkedHashMap.get(i21Var5);
                                                                    if (obj2 == null) {
                                                                        obj2 = null;
                                                                    }
                                                                    list2 = (List) obj2;
                                                                    if (list2 != null) {
                                                                        linkedHashSet = new LinkedHashSet();
                                                                        if (list.size() <= 0) {
                                                                            list.get(0).getClass();
                                                                            throw new ClassCastException();
                                                                        }
                                                                        linkedHashSet2 = new LinkedHashSet();
                                                                        if (list2.size() <= 0) {
                                                                            list2.get(0).getClass();
                                                                            throw new ClassCastException();
                                                                        }
                                                                        if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                        }
                                                                        z4 = true;
                                                                    } else if (!list.isEmpty()) {
                                                                        b21Var = b21Var3;
                                                                        i15 = i6;
                                                                        i17 = i17;
                                                                        z4 = true;
                                                                    }
                                                                } else {
                                                                    if (entry.getValue() instanceof k0) {
                                                                        Object value14 = entry.getValue();
                                                                        g60.t(value14, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                        k0Var = (k0) value14;
                                                                        obj = linkedHashMap.get((i21) entry.getKey());
                                                                        if (obj == null) {
                                                                            obj = null;
                                                                        }
                                                                        if (k0Var != obj) {
                                                                            if (obj instanceof k0) {
                                                                                k0Var2 = (k0) obj;
                                                                                if (g60.p(k0Var.a, k0Var2.a)) {
                                                                                    kx kxVar7 = k0Var2.b;
                                                                                    kx kxVar8 = k0Var.b;
                                                                                    if (kxVar8 == null) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        if (!z2) {
                                                                            z4 = false;
                                                                        }
                                                                    }
                                                                    z4 = true;
                                                                }
                                                            }
                                                        }
                                                    } else if (linkedHashMap2.containsKey(w11.i)) {
                                                        obj6 = linkedHashMap.get(i21Var3);
                                                        if (obj6 == null) {
                                                            obj6 = null;
                                                        }
                                                        k7Var2 = (k7) obj6;
                                                        if (k7Var2 == null) {
                                                            k7Var2 = "";
                                                        }
                                                        obj7 = linkedHashMap2.get(i21Var3);
                                                        if (obj7 == null) {
                                                            obj7 = null;
                                                        }
                                                        charSequence = (k7) obj7;
                                                        if (charSequence == null) {
                                                            charSequence = "";
                                                        }
                                                        charSequenceL = L(charSequence);
                                                        i6 = i15;
                                                        length = k7Var2.length();
                                                        length2 = charSequence.length();
                                                        arrayList4 = arrayList4;
                                                        if (length > length2) {
                                                            i9 = length2;
                                                        } else {
                                                            i9 = length;
                                                        }
                                                        iArr3 = iArr3;
                                                        i10 = 0;
                                                        while (true) {
                                                            jArr3 = jArr3;
                                                            if (i10 < i9) {
                                                                length3 = length3;
                                                                break;
                                                            }
                                                            length3 = length3;
                                                            if (k7Var2.charAt(i10) != charSequence.charAt(i10)) {
                                                                break;
                                                                break;
                                                            } else {
                                                                i10++;
                                                                jArr3 = jArr3;
                                                                length3 = length3;
                                                            }
                                                        }
                                                        i11 = 0;
                                                        while (i11 < i9 - i10) {
                                                            i12 = i9;
                                                            if (k7Var2.charAt((length - 1) - i11) != charSequence.charAt((length2 - 1) - i11)) {
                                                                break;
                                                                break;
                                                            } else {
                                                                i11++;
                                                                i9 = i12;
                                                            }
                                                        }
                                                        int i112 = (length - i11) - i10;
                                                        int i25 = (length2 - i11) - i10;
                                                        i21 i21Var10 = f21.z;
                                                        boolean zContainsKey8 = linkedHashMap.containsKey(i21Var10);
                                                        boolean zContainsKey9 = linkedHashMap2.containsKey(i21Var10);
                                                        zContainsKey = linkedHashMap.containsKey(f21.v);
                                                        if (zContainsKey) {
                                                            z3 = false;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                        if (zContainsKey) {
                                                        }
                                                        if (z3) {
                                                            int iZ14 = z(i17);
                                                            Integer numValueOf6 = Integer.valueOf(length2);
                                                            c = '\b';
                                                            accessibilityEventK = k(iZ14, 0, 0, numValueOf6, charSequenceL);
                                                        } else {
                                                            int iZ15 = z(i17);
                                                            Integer numValueOf7 = Integer.valueOf(length2);
                                                            c = '\b';
                                                            accessibilityEventK = k(iZ15, 0, 0, numValueOf7, charSequenceL);
                                                        }
                                                        accessibilityEventK.setClassName("android.widget.EditText");
                                                        B(accessibilityEventK);
                                                        if (z3) {
                                                            long j12 = ((ob1) x11Var.b(f21.w)).a;
                                                            accessibilityEventK.setFromIndex((int) (j12 >> 32));
                                                            accessibilityEventK.setToIndex((int) (j12 & 4294967295L));
                                                            B(accessibilityEventK);
                                                        } else {
                                                            long j13 = ((ob1) x11Var.b(f21.w)).a;
                                                            accessibilityEventK.setFromIndex((int) (j13 >> 32));
                                                            accessibilityEventK.setToIndex((int) (j13 & 4294967295L));
                                                            B(accessibilityEventK);
                                                        }
                                                    } else {
                                                        arrayList4 = arrayList4;
                                                        iArr3 = iArr3;
                                                        jArr3 = jArr3;
                                                        length3 = length3;
                                                        b21Var3 = b21Var3;
                                                        i16 = i16;
                                                        c = '\b';
                                                        i17 = i17;
                                                        i6 = i15;
                                                        D(this, z(i17), 2048, 2, 8);
                                                    }
                                                    b21Var = b21Var3;
                                                    i15 = i6;
                                                    i17 = i17;
                                                }
                                            }
                                            b21Var3 = b21Var3;
                                            i16 = i16;
                                            i17 = i17;
                                            i6 = i15;
                                            b21Var = b21Var3;
                                            i15 = i6;
                                            i17 = i17;
                                        }
                                    }
                                    b21Var3 = b21Var3;
                                    i17 = i17;
                                    i6 = i15;
                                    b21Var = b21Var3;
                                    i15 = i6;
                                    i17 = i17;
                                }
                                i16 = i16;
                                c21Var2 = c21Var;
                                arrayList4 = arrayList4;
                                iArr3 = iArr3;
                                jArr3 = jArr3;
                                length3 = length3;
                            }
                        }
                    } else {
                        i2 = i16;
                        i3 = i14;
                        arrayList2 = arrayList4;
                        iArr2 = iArr3;
                        jArr2 = jArr3;
                        i4 = length3;
                        i5 = i15;
                    }
                    j2 >>= i3;
                    i16 = i2 + 1;
                    i14 = i3;
                    i15 = i5;
                    arrayList4 = arrayList2;
                    iArr3 = iArr2;
                    jArr3 = jArr2;
                    length3 = i4;
                    ml0Var2 = ml0Var;
                }
                arrayList = arrayList4;
                iArr = iArr3;
                jArr = jArr3;
                int i26 = length3;
                if (i15 != i14) {
                    return;
                } else {
                    i = i26;
                }
            } else {
                arrayList = arrayList4;
                iArr = iArr3;
                jArr = jArr3;
                i = length3;
            }
            if (i13 == i) {
                return;
            }
            i13++;
            ml0Var2 = ml0Var;
            length3 = i;
            arrayList4 = arrayList;
            iArr3 = iArr;
            jArr3 = jArr;
        }
    }

    public final void H(l80 l80Var, nl0 nl0Var) {
        x11 x11VarO;
        if (l80Var.D() && !this.d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(l80Var)) {
            l80 l80Var2 = null;
            if (!l80Var.B.f(8)) {
                l80Var = l80Var.s();
                while (true) {
                    if (l80Var == null) {
                        l80Var = null;
                        break;
                    } else if (l80Var.B.f(8)) {
                        break;
                    } else {
                        l80Var = l80Var.s();
                    }
                }
            }
            if (l80Var == null || (x11VarO = l80Var.o()) == null) {
                return;
            }
            if (!x11VarO.e) {
                for (l80 l80VarS = l80Var.s(); l80VarS != null; l80VarS = l80VarS.s()) {
                    x11 x11VarO2 = l80VarS.o();
                    if (x11VarO2 != null && x11VarO2.e) {
                        l80Var2 = l80VarS;
                        break;
                    }
                }
                if (l80Var2 != null) {
                    l80Var = l80Var2;
                }
            }
            int i = l80Var.e;
            if (nl0Var.a(i)) {
                D(this, z(i), 2048, 1, 8);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [cx, s70] */
    /* JADX WARN: Type inference failed for: r0v18, types: [cx, s70] */
    /* JADX WARN: Type inference failed for: r0v8, types: [cx, s70] */
    /* JADX WARN: Type inference failed for: r2v1, types: [cx, s70] */
    public final void I(l80 l80Var) {
        if (l80Var.D() && !this.d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(l80Var)) {
            int i = l80Var.e;
            g01 g01Var = (g01) this.q.e(i);
            g01 g01Var2 = (g01) this.r.e(i);
            if (g01Var == null && g01Var2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventJ = j(i, 4096);
            if (g01Var != null) {
                accessibilityEventJ.setScrollX((int) ((Number) g01Var.a.a()).floatValue());
                accessibilityEventJ.setMaxScrollX((int) ((Number) g01Var.b.a()).floatValue());
            }
            if (g01Var2 != null) {
                accessibilityEventJ.setScrollY((int) ((Number) g01Var2.a.a()).floatValue());
                accessibilityEventJ.setMaxScrollY((int) ((Number) g01Var2.b.a()).floatValue());
            }
            B(accessibilityEventJ);
        }
    }

    public final boolean J(b21 b21Var, int i, int i2, boolean z) {
        String strS;
        x11 x11Var = b21Var.d;
        i21 i21Var = w11.h;
        if (x11Var.d.containsKey(i21Var) && g60.k(b21Var)) {
            hx hxVar = (hx) ((k0) b21Var.d.b(i21Var)).b;
            if (hxVar != null) {
                return ((Boolean) hxVar.e(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
            }
            return false;
        }
        if ((i == i2 && i2 == this.u) || (strS = s(b21Var)) == null) {
            return false;
        }
        if (i < 0 || i != i2 || i2 > strS.length()) {
            i = -1;
        }
        this.u = i;
        boolean z2 = strS.length() > 0;
        int i3 = b21Var.g;
        B(k(z(i3), z2 ? Integer.valueOf(this.u) : null, z2 ? Integer.valueOf(this.u) : null, z2 ? Integer.valueOf(strS.length()) : null, strS));
        F(i3);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b8 A[EDGE_INSN: B:28:0x00b8->B:29:0x00cc BREAK  A[LOOP:2: B:17:0x0051->B:27:0x00b6]] */
    public final ArrayList K(boolean z, ArrayList arrayList) {
        ml0 ml0Var = r50.a;
        ml0 ml0Var2 = new ml0();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            l((b21) arrayList.get(i), arrayList2, ml0Var2);
        }
        ArrayList arrayList3 = new ArrayList();
        int iZ = mg.Z(arrayList2);
        if (iZ >= 0) {
            int i2 = 0;
            while (true) {
                b21 b21Var = (b21) arrayList2.get(i2);
                if (i2 == 0) {
                    arrayList3.add(new er0(b21Var.f(), mg.b0(b21Var)));
                    break;
                }
                vv0 vv0VarF = b21Var.f();
                vv0 vv0VarF2 = b21Var.f();
                float f = vv0VarF.b;
                float f2 = vv0VarF2.d;
                boolean z2 = f >= f2;
                int iZ2 = mg.Z(arrayList3);
                if (iZ2 < 0) {
                    arrayList3.add(new er0(b21Var.f(), mg.b0(b21Var)));
                    break;
                }
                int i3 = 0;
                while (true) {
                    vv0 vv0Var = (vv0) ((er0) arrayList3.get(i3)).d;
                    float f3 = vv0Var.b;
                    float f4 = vv0Var.d;
                    boolean z3 = f3 >= f4;
                    if (!z2 && !z3 && Math.max(f, f3) < Math.min(f2, f4)) {
                        arrayList3.set(i3, new er0(new vv0(Math.max(vv0Var.a, 0.0f), Math.max(vv0Var.b, f), Math.min(vv0Var.c, Float.POSITIVE_INFINITY), Math.min(f4, f2)), ((er0) arrayList3.get(i3)).e));
                        ((List) ((er0) arrayList3.get(i3)).e).add(b21Var);
                        break;
                    }
                    if (i3 == iZ2) {
                        arrayList3.add(new er0(b21Var.f(), mg.b0(b21Var)));
                        break;
                    }
                    i3++;
                }
                if (i2 == iZ) {
                    break;
                }
                i2++;
            }
        }
        qg.f0(arrayList3, p3.d);
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        for (int i4 = 0; i4 < size2; i4++) {
            er0 er0Var = (er0) arrayList3.get(i4);
            qg.f0((List) er0Var.e, new t3(new t3(z ? p3.c : p3.b)));
            arrayList4.addAll((Collection) er0Var.e);
        }
        int size3 = 0;
        qg.f0(arrayList4, new i3(size3));
        while (size3 <= mg.Z(arrayList4)) {
            List list = (List) ml0Var2.e(((b21) arrayList4.get(size3)).g);
            if (list != null) {
                if (u((b21) arrayList4.get(size3))) {
                    size3++;
                } else {
                    arrayList4.remove(size3);
                }
                arrayList4.addAll(size3, list);
                size3 += list.size();
            } else {
                size3++;
            }
        }
        return arrayList4;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0062  */
    /* JADX WARN: Code duplicated, block: B:20:0x006d  */
    /* JADX WARN: Code duplicated, block: B:23:0x007a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0093 A[LOOP:0: B:5:0x001d->B:29:0x0093, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x009c A[EDGE_INSN: B:91:0x009c->B:30:0x009c BREAK  A[LOOP:0: B:5:0x001d->B:29:0x0093], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [v3] */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r29v0, types: [v3] */
    public final void M() {
        ?? r13;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int i;
        int i2;
        int[] iArr2;
        int iNumberOfTrailingZeros;
        c21 c21Var;
        nl0 nl0Var = new nl0();
        nl0 nl0Var2 = this.B;
        int[] iArr3 = nl0Var2.b;
        long[] jArr3 = nl0Var2.a;
        int length = jArr3.length - 2;
        ml0 ml0Var = this.H;
        char c = 7;
        long j = -9187201950435737472L;
        int i3 = 8;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j2 = jArr3[i4];
                if ((((~j2) << c) & j2 & j) != j) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((j2 & 255) < 128) {
                            int i7 = iArr3[(i4 << 3) + i6];
                            d21 d21Var = (d21) o().e(i7);
                            Object obj = null;
                            b21 b21Var = d21Var != null ? d21Var.a : null;
                            if (b21Var == null) {
                                nl0Var.a(i7);
                                c21Var = (c21) ml0Var.e(i7);
                                if (c21Var != null) {
                                    Object obj2 = c21Var.a.d.get(f21.d);
                                    obj = (String) (obj2 != null ? obj2 : null);
                                }
                                E(obj, i7, 32);
                            } else if (!b21Var.d.d.containsKey(f21.d)) {
                                nl0Var.a(i7);
                                c21Var = (c21) ml0Var.e(i7);
                                if (c21Var != null) {
                                    Object obj3 = c21Var.a.d.get(f21.d);
                                    obj = (String) (obj3 != null ? obj3 : null);
                                }
                                E(obj, i7, 32);
                            }
                        }
                        j2 >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    }
                    if (i4 != length) {
                        break;
                    }
                    i4++;
                    c = 7;
                    j = -9187201950435737472L;
                } else if (i4 != length) {
                    break;
                    break;
                } else {
                    i4++;
                    c = 7;
                    j = -9187201950435737472L;
                }
            }
        }
        int[] iArr4 = nl0Var.b;
        long[] jArr4 = nl0Var.a;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i8 = 0;
            while (true) {
                long j3 = jArr4[i8];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i9 = 8 - ((~(i8 - length2)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j3 & 255) < 128) {
                            int i11 = iArr4[(i8 << 3) + i10];
                            int iHashCode = Integer.hashCode(i11) * (-862048943);
                            int i12 = iHashCode ^ (iHashCode << 16);
                            int i13 = i12 & 127;
                            int i14 = nl0Var2.c;
                            int i15 = (i12 >>> 7) & i14;
                            int i16 = 0;
                            while (true) {
                                long[] jArr5 = nl0Var2.a;
                                int i17 = i15 >> 3;
                                jArr2 = jArr4;
                                int i18 = (i15 & 7) << 3;
                                long j4 = (jArr5[i17] >>> i18) | ((jArr5[i17 + 1] << (64 - i18)) & ((-i18) >> 63));
                                iArr2 = iArr4;
                                i = length2;
                                long j5 = (((long) i13) * 72340172838076673L) ^ j4;
                                long j6 = (j5 - 72340172838076673L) & (~j5) & (-9187201950435737472L);
                                while (j6 != 0) {
                                    iNumberOfTrailingZeros = (i15 + (Long.numberOfTrailingZeros(j6) >> 3)) & i14;
                                    int i19 = i13;
                                    if (nl0Var2.b[iNumberOfTrailingZeros] == i11) {
                                        break;
                                    }
                                    j6 &= j6 - 1;
                                    i13 = i19;
                                }
                                int i20 = i13;
                                if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                                    iNumberOfTrailingZeros = -1;
                                    break;
                                }
                                i16 += 8;
                                i15 = (i15 + i16) & i14;
                                iArr4 = iArr2;
                                length2 = i;
                                jArr4 = jArr2;
                                i13 = i20;
                            }
                            int i21 = iNumberOfTrailingZeros;
                            if (i21 >= 0) {
                                nl0Var2.f(i21);
                            }
                            i2 = 8;
                        } else {
                            jArr2 = jArr4;
                            i = length2;
                            i2 = i3;
                            iArr2 = iArr4;
                        }
                        j3 >>= i2;
                        i10++;
                        iArr4 = iArr2;
                        length2 = i;
                        jArr4 = jArr2;
                        i3 = i2;
                    }
                    jArr = jArr4;
                    int i22 = length2;
                    int i23 = i3;
                    iArr = iArr4;
                    if (i9 != i23) {
                        break;
                    } else {
                        length2 = i22;
                    }
                } else {
                    jArr = jArr4;
                    iArr = iArr4;
                }
                if (i8 == length2) {
                    break;
                }
                i8++;
                iArr4 = iArr;
                jArr4 = jArr;
                i3 = 8;
            }
        }
        ml0Var.a();
        ml0 ml0VarO = o();
        int[] iArr5 = ml0VarO.b;
        Object[] objArr = ml0VarO.c;
        long[] jArr6 = ml0VarO.a;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i24 = 0;
            while (true) {
                long j7 = jArr6[i24];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i25 = 8 - ((~(i24 - length3)) >>> 31);
                    for (int i26 = 0; i26 < i25; i26++) {
                        if ((j7 & 255) < 128) {
                            int i27 = (i24 << 3) + i26;
                            int i28 = iArr5[i27];
                            d21 d21Var2 = (d21) objArr[i27];
                            x11 x11Var = d21Var2.a.d;
                            i21 i21Var = f21.d;
                            boolean zContainsKey = x11Var.d.containsKey(i21Var);
                            b21 b21Var2 = d21Var2.a;
                            if (zContainsKey && nl0Var2.a(i28)) {
                                E((String) b21Var2.d.b(i21Var), i28, 16);
                            }
                            ml0Var.h(i28, new c21(b21Var2, o()));
                        }
                        j7 >>= 8;
                    }
                    r13 = this;
                    r13 = r13;
                    if (i25 != 8) {
                        break;
                    }
                } else {
                    r13 = this;
                }
                if (i24 == length3) {
                    break;
                } else {
                    i24++;
                }
            }
        } else {
            r13 = this;
        }
        r13.I = new c21(r13.d.getSemanticsOwner().a(), o());
    }

    @Override // defpackage.n0
    public final d1 a(View view) {
        return this.m;
    }

    /* JADX WARN: Code duplicated, block: B:80:0x01b0  */
    public final void e(int i, e1 e1Var, String str, Bundle bundle) {
        b21 b21Var;
        float fH;
        float fH2;
        float fG;
        float fG2;
        vv0 vv0Var;
        RectF rectF;
        d21 d21Var = (d21) o().e(i);
        if (d21Var == null || (b21Var = d21Var.a) == null) {
            return;
        }
        String strS = s(b21Var);
        boolean zP = g60.p(str, this.E);
        AccessibilityNodeInfo accessibilityNodeInfo = e1Var.a;
        if (zP) {
            int iE = this.C.e(i);
            if (iE != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iE);
                return;
            }
            return;
        }
        if (g60.p(str, this.F)) {
            int iE2 = this.D.e(i);
            if (iE2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iE2);
                return;
            }
            return;
        }
        i21 i21Var = w11.a;
        x11 x11Var = b21Var.d;
        LinkedHashMap linkedHashMap = x11Var.d;
        boolean z = false;
        if (!linkedHashMap.containsKey(i21Var) || bundle == null || !g60.p(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            i21 i21Var2 = f21.r;
            if (!linkedHashMap.containsKey(i21Var2) || bundle == null || !g60.p(str, "androidx.compose.ui.semantics.testTag")) {
                if (g60.p(str, "androidx.compose.ui.semantics.id")) {
                    accessibilityNodeInfo.getExtras().putInt(str, b21Var.g);
                    return;
                }
                return;
            } else {
                Object obj = linkedHashMap.get(i21Var2);
                String str2 = (String) (obj == null ? null : obj);
                if (str2 != null) {
                    accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                    return;
                }
                return;
            }
        }
        int i2 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int i3 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (i3 > 0 && i2 >= 0) {
            if (i2 < (strS != null ? strS.length() : Integer.MAX_VALUE)) {
                kb1 kb1VarH = wi0.H(x11Var);
                if (kb1VarH == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                int i4 = 0;
                while (i4 < i3) {
                    int i5 = i2 + i4;
                    if (i5 >= kb1VarH.a.a.a.length()) {
                        arrayList.add(z);
                        i3 = i3;
                    } else {
                        fl0 fl0Var = kb1VarH.b;
                        k7 k7Var = (k7) fl0Var.a.b;
                        if (i5 < 0 || i5 >= k7Var.a.length()) {
                            throw new IllegalArgumentException(("offset(" + i5 + ") is out of bounds [0, " + k7Var.a.length() + ')').toString());
                        }
                        ArrayList arrayList2 = fl0Var.h;
                        hr0 hr0Var = (hr0) arrayList2.get(hl0.d(i5, arrayList2));
                        c5 c5Var = hr0Var.a;
                        int iA = hr0Var.a(i5);
                        CharSequence charSequence = c5Var.e;
                        if (iA < 0 || iA >= charSequence.length()) {
                            throw new IllegalArgumentException(("offset(" + iA + ") is out of bounds [0," + charSequence.length() + ')').toString());
                        }
                        ib1 ib1Var = c5Var.d;
                        Layout layout = ib1Var.e;
                        int lineForOffset = layout.getLineForOffset(iA);
                        float f = ib1Var.f(lineForOffset);
                        float fD = ib1Var.d(lineForOffset);
                        boolean z2 = layout.getParagraphDirection(lineForOffset) == 1;
                        boolean zIsRtlCharAt = layout.isRtlCharAt(iA);
                        if (!z2 || zIsRtlCharAt) {
                            if (z2 && zIsRtlCharAt) {
                                fG = ib1Var.h(iA, false);
                                fG2 = ib1Var.h(iA + 1, true);
                            } else if (zIsRtlCharAt) {
                                fG = ib1Var.g(iA, false);
                                fG2 = ib1Var.g(iA + 1, true);
                            } else {
                                fH = ib1Var.h(iA, false);
                                fH2 = ib1Var.h(iA + 1, true);
                            }
                            float f2 = fG;
                            fH = fG2;
                            fH2 = f2;
                        } else {
                            fH = ib1Var.g(iA, false);
                            fH2 = ib1Var.g(iA + 1, true);
                        }
                        RectF rectF2 = new RectF(fH, f, fH2, fD);
                        float f3 = rectF2.left;
                        float f4 = rectF2.top;
                        float f5 = rectF2.right;
                        float f6 = rectF2.bottom;
                        long jA = wk0.a(0.0f, hr0Var.f);
                        float fD2 = io0.d(jA) + f3;
                        float fE = io0.e(jA) + f4;
                        float fD3 = io0.d(jA) + f5;
                        float fE2 = io0.e(jA) + f6;
                        un0 un0VarC = b21Var.c();
                        long jW = 0;
                        if (un0VarC != null) {
                            if (!un0VarC.B0().p) {
                                un0VarC = null;
                            }
                            if (un0VarC != null) {
                                jW = un0VarC.w(0L);
                            }
                        }
                        float fD4 = io0.d(jW) + fD2;
                        float fE3 = io0.e(jW) + fE;
                        float fD5 = io0.d(jW) + fD3;
                        float fE4 = io0.e(jW) + fE2;
                        vv0 vv0VarE = b21Var.e();
                        float f7 = vv0VarE.a;
                        if (fD5 > f7) {
                            float f8 = vv0VarE.c;
                            if (f8 > fD4) {
                                float f9 = vv0VarE.b;
                                if (fE4 > f9) {
                                    float f10 = vv0VarE.d;
                                    vv0Var = f10 <= fE3 ? null : new vv0(Math.max(fD4, f7), Math.max(fE3, f9), Math.min(fD5, f8), Math.min(fE4, f10));
                                }
                            }
                        }
                        if (vv0Var != null) {
                            long jA2 = wk0.a(vv0Var.a, vv0Var.b);
                            AndroidComposeView androidComposeView = this.d;
                            long jR = androidComposeView.r(jA2);
                            long jR2 = androidComposeView.r(wk0.a(vv0Var.c, vv0Var.d));
                            rectF = new RectF(io0.d(jR), io0.e(jR), io0.d(jR2), io0.e(jR2));
                        } else {
                            rectF = null;
                        }
                        arrayList.add(rectF);
                    }
                    i4++;
                    i2 = i2;
                    i3 = i3;
                    z = false;
                }
                accessibilityNodeInfo.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                return;
            }
        }
        Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
    }

    public final Rect f(d21 d21Var) {
        Rect rect = d21Var.b;
        long jA = wk0.a(rect.left, rect.top);
        AndroidComposeView androidComposeView = this.d;
        long jR = androidComposeView.r(jA);
        long jR2 = androidComposeView.r(wk0.a(rect.right, rect.bottom));
        return new Rect((int) Math.floor(io0.d(jR)), (int) Math.floor(io0.e(jR)), (int) Math.ceil(io0.d(jR2)), (int) Math.ceil(io0.e(jR2)));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0067 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0068  */
    /* JADX WARN: Code duplicated, block: B:31:0x0074 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002c, B:25:0x0059, B:29:0x006c, B:31:0x0074, B:34:0x007f, B:36:0x0084, B:37:0x0093, B:39:0x009a, B:40:0x00a3, B:20:0x0042), top: B:51:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x007f A[Catch: all -> 0x0031, TRY_ENTER, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002c, B:25:0x0059, B:29:0x006c, B:31:0x0074, B:34:0x007f, B:36:0x0084, B:37:0x0093, B:39:0x009a, B:40:0x00a3, B:20:0x0042), top: B:51:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0084 A[Catch: all -> 0x0031, LOOP:0: B:35:0x0082->B:36:0x0084, LOOP_END, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002c, B:25:0x0059, B:29:0x006c, B:31:0x0074, B:34:0x007f, B:36:0x0084, B:37:0x0093, B:39:0x009a, B:40:0x00a3, B:20:0x0042), top: B:51:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x009a A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002c, B:25:0x0059, B:29:0x006c, B:31:0x0074, B:34:0x007f, B:36:0x0084, B:37:0x0093, B:39:0x009a, B:40:0x00a3, B:20:0x0042), top: B:51:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x007d -> B:43:0x00c1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00be -> B:43:0x00c1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object g(defpackage.il r12) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v3.g(il):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r2v24, types: [cx, s70] */
    /* JADX WARN: Type inference failed for: r3v10, types: [cx, s70] */
    public final boolean h(int i, long j, boolean z) {
        i21 i21Var;
        long[] jArr;
        Object[] objArr;
        int i2;
        int i3 = 0;
        if (!g60.p(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return false;
        }
        ml0 ml0VarO = o();
        if (!io0.b(j, 9205357640488583168L) && io0.f(j)) {
            if (z) {
                i21Var = f21.p;
            } else {
                if (z) {
                    throw new ei();
                }
                i21Var = f21.o;
            }
            Object[] objArr2 = ml0VarO.c;
            long[] jArr2 = ml0VarO.a;
            int length = jArr2.length - 2;
            if (length >= 0) {
                int i4 = 0;
                boolean z2 = false;
                while (true) {
                    long j2 = jArr2[i4];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = i3;
                        while (i7 < i6) {
                            if ((j2 & 255) < 128) {
                                d21 d21Var = (d21) objArr2[(i4 << 3) + i7];
                                Rect rect = d21Var.b;
                                float f = rect.left;
                                float f2 = rect.top;
                                float f3 = rect.right;
                                float f4 = rect.bottom;
                                if (io0.d(j) >= f && io0.d(j) < f3 && io0.e(j) >= f2 && io0.e(j) < f4) {
                                    Object obj = d21Var.a.d.d.get(i21Var);
                                    if (obj == null) {
                                        obj = null;
                                    }
                                    g01 g01Var = (g01) obj;
                                    if (g01Var != null) {
                                        boolean z3 = g01Var.c;
                                        int i8 = z3 ? -i : i;
                                        if (i == 0 && z3) {
                                            i8 = -1;
                                        }
                                        ?? r3 = g01Var.a;
                                        if (i8 >= 0 ? ((Number) r3.a()).floatValue() < ((Number) g01Var.b.a()).floatValue() : ((Number) r3.a()).floatValue() > 0.0f) {
                                            z2 = true;
                                        }
                                    }
                                }
                                i2 = 8;
                            } else {
                                i2 = i5;
                            }
                            j2 >>= i2;
                            i7++;
                            i5 = i2;
                            jArr2 = jArr2;
                            objArr2 = objArr2;
                        }
                        jArr = jArr2;
                        objArr = objArr2;
                        if (i6 != i5) {
                            break;
                        }
                    } else {
                        jArr = jArr2;
                        objArr = objArr2;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    jArr2 = jArr;
                    objArr2 = objArr;
                    i3 = 0;
                }
                return z2;
            }
        }
        return false;
    }

    public final void i() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (t()) {
                A(this.d.getSemanticsOwner().a(), this.I);
            }
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                G(o());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    M();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final AccessibilityEvent j(int i, int i2) {
        d21 d21Var;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        AndroidComposeView androidComposeView = this.d;
        accessibilityEventObtain.setPackageName(androidComposeView.getContext().getPackageName());
        accessibilityEventObtain.setSource(androidComposeView, i);
        if (t() && (d21Var = (d21) o().e(i)) != null) {
            accessibilityEventObtain.setPassword(d21Var.a.d.d.containsKey(f21.z));
        }
        return accessibilityEventObtain;
    }

    public final AccessibilityEvent k(int i, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventJ = j(i, 8192);
        if (num != null) {
            accessibilityEventJ.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventJ.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventJ.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventJ.getText().add(charSequence);
        }
        return accessibilityEventJ;
    }

    public final void l(b21 b21Var, ArrayList arrayList, ml0 ml0Var) {
        boolean zM = g60.m(b21Var);
        Object obj = b21Var.d.d.get(f21.l);
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i = b21Var.g;
        if ((zBooleanValue || u(b21Var)) && o().c(i)) {
            arrayList.add(b21Var);
        }
        if (zBooleanValue) {
            ml0Var.h(i, K(zM, lg.r0(b21.h(b21Var, false, 7))));
            return;
        }
        List listH = b21.h(b21Var, false, 7);
        int size = listH.size();
        for (int i2 = 0; i2 < size; i2++) {
            l((b21) listH.get(i2), arrayList, ml0Var);
        }
    }

    public final int m(b21 b21Var) {
        x11 x11Var = b21Var.d;
        if (!x11Var.d.containsKey(f21.a)) {
            i21 i21Var = f21.w;
            x11 x11Var2 = b21Var.d;
            if (x11Var2.d.containsKey(i21Var)) {
                return (int) (4294967295L & ((ob1) x11Var2.b(i21Var)).a);
            }
        }
        return this.u;
    }

    public final int n(b21 b21Var) {
        x11 x11Var = b21Var.d;
        if (!x11Var.d.containsKey(f21.a)) {
            i21 i21Var = f21.w;
            x11 x11Var2 = b21Var.d;
            if (x11Var2.d.containsKey(i21Var)) {
                return (int) (((ob1) x11Var2.b(i21Var)).a >> 32);
            }
        }
        return this.u;
    }

    public final ml0 o() {
        if (this.y) {
            this.y = false;
            this.A = wi0.E(this.d.getSemanticsOwner());
            if (t()) {
                kl0 kl0Var = this.C;
                kl0Var.a();
                kl0 kl0Var2 = this.D;
                kl0Var2.a();
                d21 d21Var = (d21) o().e(-1);
                b21 b21Var = d21Var != null ? d21Var.a : null;
                g60.s(b21Var);
                ArrayList arrayListK = K(g60.m(b21Var), mg.b0(b21Var));
                int iZ = mg.Z(arrayListK);
                int i = 1;
                if (1 <= iZ) {
                    while (true) {
                        int i2 = ((b21) arrayListK.get(i - 1)).g;
                        int i3 = ((b21) arrayListK.get(i)).g;
                        kl0Var.g(i2, i3);
                        kl0Var2.g(i3, i2);
                        if (i == iZ) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return this.A;
    }

    public final String q(b21 b21Var) {
        Object string = b21Var.d.d.get(f21.b);
        String string2 = null;
        if (string == null) {
            string = null;
        }
        i21 i21Var = f21.y;
        x11 x11Var = b21Var.d;
        LinkedHashMap linkedHashMap = x11Var.d;
        Object obj = linkedHashMap.get(i21Var);
        if (obj == null) {
            obj = null;
        }
        ToggleableState toggleableState = (ToggleableState) obj;
        Object obj2 = linkedHashMap.get(f21.q);
        if (obj2 == null) {
            obj2 = null;
        }
        hy0 hy0Var = (hy0) obj2;
        int iN = 0;
        AndroidComposeView androidComposeView = this.d;
        if (toggleableState != null) {
            int iOrdinal = toggleableState.ordinal();
            if (iOrdinal == 0) {
                if ((hy0Var == null ? false : hy0.a(2)) && string == null) {
                    string = androidComposeView.getContext().getResources().getString(2131296948);
                }
            } else if (iOrdinal == 1) {
                if ((hy0Var == null ? false : hy0.a(2)) && string == null) {
                    string = androidComposeView.getContext().getResources().getString(2131296947);
                }
            } else if (iOrdinal == 2 && string == null) {
                string = androidComposeView.getContext().getResources().getString(2131296437);
            }
        }
        Object obj3 = linkedHashMap.get(f21.x);
        if (obj3 == null) {
            obj3 = null;
        }
        Boolean bool = (Boolean) obj3;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (string == null) {
                string = zBooleanValue ? androidComposeView.getContext().getResources().getString(2131296945) : androidComposeView.getContext().getResources().getString(2131296496);
            }
        }
        Object obj4 = linkedHashMap.get(f21.c);
        if (obj4 == null) {
            obj4 = null;
        }
        yu0 yu0Var = (yu0) obj4;
        if (yu0Var != null) {
            if (yu0Var != yu0.d) {
                if (string == null) {
                    hg hgVar = yu0Var.b;
                    float f = hgVar.b;
                    float f2 = hgVar.a;
                    float f3 = ((f - f2) > 0.0f ? 1 : ((f - f2) == 0.0f ? 0 : -1)) == 0 ? 0.0f : (yu0Var.a - f2) / (f - f2);
                    if (f3 < 0.0f) {
                        f3 = 0.0f;
                    }
                    if (f3 > 1.0f) {
                        f3 = 1.0f;
                    }
                    if (!(f3 == 0.0f)) {
                        iN = (f3 == 1.0f ? 1 : 0) != 0 ? 100 : vn0.n(Math.round(f3 * 100), 1, 99);
                    }
                    string = androidComposeView.getContext().getResources().getString(2131296952, Integer.valueOf(iN));
                }
            } else if (string == null) {
                string = androidComposeView.getContext().getResources().getString(2131296436);
            }
        }
        i21 i21Var2 = f21.v;
        if (linkedHashMap.containsKey(i21Var2)) {
            x11 x11VarI = new b21(b21Var.a, true, b21Var.c, x11Var).i();
            i21 i21Var3 = f21.a;
            LinkedHashMap linkedHashMap2 = x11VarI.d;
            Object obj5 = linkedHashMap2.get(i21Var3);
            if (obj5 == null) {
                obj5 = null;
            }
            Collection collection = (Collection) obj5;
            if (collection == null || collection.isEmpty()) {
                Object obj6 = linkedHashMap2.get(f21.s);
                if (obj6 == null) {
                    obj6 = null;
                }
                Collection collection2 = (Collection) obj6;
                if (collection2 == null || collection2.isEmpty()) {
                    Object obj7 = linkedHashMap2.get(i21Var2);
                    if (obj7 == null) {
                        obj7 = null;
                    }
                    CharSequence charSequence = (CharSequence) obj7;
                    if (charSequence == null || charSequence.length() == 0) {
                        string2 = androidComposeView.getContext().getResources().getString(2131296946);
                    }
                }
            }
            string = string2;
        }
        return (String) string;
    }

    public final boolean t() {
        return this.g.isEnabled() && !this.k.isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    public final boolean u(b21 b21Var) {
        boolean z;
        Object obj = b21Var.d.d.get(f21.a);
        if (obj == null) {
            obj = null;
        }
        List list = (List) obj;
        boolean z2 = ((list != null ? (String) lg.j0(list) : null) == null && r(b21Var) == null && q(b21Var) == null && !p(b21Var)) ? false : true;
        if (wi0.M(b21Var)) {
            if (b21Var.d.e) {
                return true;
            }
            if (!b21Var.e) {
                if (b21.h(b21Var, true, 4).isEmpty()) {
                    l80 l80VarS = b21Var.c.s();
                    while (true) {
                        if (l80VarS != null) {
                            x11 x11VarO = l80VarS.o();
                            if (x11VarO != null && x11VarO.e) {
                                break;
                            }
                            l80VarS = l80VarS.s();
                        } else {
                            l80VarS = null;
                            break;
                        }
                    }
                    z = l80VarS == null;
                }
            }
            if (z && z2) {
                return true;
            }
        }
        return false;
    }

    public final void v(l80 l80Var) {
        if (this.w.add(l80Var)) {
            this.x.n(ie1.a);
        }
    }

    public final int z(int i) {
        if (i == this.d.getSemanticsOwner().a().g) {
            return -1;
        }
        return i;
    }
}
