package defpackage;

import android.os.Trace;
import androidx.compose.runtime.InvalidationResult;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class yj implements uj {
    public final vj d;
    public final p7 e;
    public final AtomicReference f = new AtomicReference(null);
    public final Object g = new Object();
    public final dm0 h;
    public final f51 i;
    public final d1 j;
    public final em0 k;
    public final em0 l;
    public final d1 m;
    public final je n;
    public final je o;
    public final d1 p;
    public d1 q;
    public boolean r;
    public final ek s;
    public final sj t;
    public boolean u;

    public yj(vj vjVar, p7 p7Var) {
        this.d = vjVar;
        this.e = p7Var;
        dm0 dm0Var = new dm0(new em0());
        this.h = dm0Var;
        f51 f51Var = new f51();
        if (vjVar.c()) {
            f51Var.m = new ml0();
        }
        if (vjVar.e()) {
            f51Var.b();
        }
        this.i = f51Var;
        this.j = new d1(24);
        this.k = new em0();
        this.l = new em0();
        this.m = new d1(24);
        je jeVar = new je();
        this.n = jeVar;
        je jeVar2 = new je();
        this.o = jeVar2;
        this.p = new d1(24);
        this.q = new d1(24);
        ek ekVar = new ek();
        ekVar.a = false;
        this.s = ekVar;
        sj sjVar = new sj(p7Var, vjVar, f51Var, dm0Var, jeVar, jeVar2, this);
        vjVar.k(sjVar);
        this.t = sjVar;
        boolean z = vjVar instanceof ov0;
        ri riVar = ui.a;
    }

    public final void a() {
        this.f.set(null);
        this.n.a.p();
        this.o.a.p();
        dm0 dm0Var = this.h;
        if (dm0Var.d.g()) {
            return;
        }
        new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
        if (dm0Var.d.g()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = dm0Var.iterator();
            while (((r21) ((r20) it).f).hasNext()) {
                fw0 fw0Var = (fw0) ((r21) ((r20) it).f).next();
                ((r20) it).remove();
                fw0Var.d();
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final void b(Object obj, boolean z) {
        int i;
        Object objE = ((am0) this.j.e).e(obj);
        if (objE == null) {
            return;
        }
        boolean z2 = objE instanceof em0;
        InvalidationResult invalidationResult = InvalidationResult.d;
        em0 em0Var = this.k;
        em0 em0Var2 = this.l;
        d1 d1Var = this.p;
        if (!z2) {
            iv0 iv0Var = (iv0) objE;
            if (d1Var.z(obj, iv0Var) || iv0Var.c(obj) == invalidationResult) {
                return;
            }
            if (iv0Var.g == null || z) {
                em0Var.a(iv0Var);
                return;
            } else {
                em0Var2.a(iv0Var);
                return;
            }
        }
        em0 em0Var3 = (em0) objE;
        Object[] objArr = em0Var3.b;
        long[] jArr = em0Var3.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j = jArr[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8;
                int i4 = 8 - ((~(i2 - length)) >>> 31);
                int i5 = 0;
                while (i5 < i4) {
                    if ((j & 255) < 128) {
                        iv0 iv0Var2 = (iv0) objArr[(i2 << 3) + i5];
                        if (!d1Var.z(obj, iv0Var2) && iv0Var2.c(obj) != invalidationResult) {
                            if (iv0Var2.g == null || z) {
                                em0Var.a(iv0Var2);
                            } else {
                                em0Var2.a(iv0Var2);
                            }
                        }
                        i = 8;
                    } else {
                        i = i3;
                    }
                    j >>= i;
                    i5++;
                    i3 = i;
                }
                if (i4 != i3) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:194:0x00d4 A[EDGE_INSN: B:194:0x00d4->B:37:0x00d4 BREAK  A[LOOP:2: B:24:0x007b->B:35:0x00bf], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0194 A[EDGE_INSN: B:216:0x0194->B:72:0x0194 BREAK  A[LOOP:13: B:59:0x0150->B:70:0x018c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00bf A[LOOP:2: B:24:0x007b->B:35:0x00bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x018a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x018c A[LOOP:13: B:59:0x0150->B:70:0x018c, LOOP_END] */
    public final void c(Set set, boolean z) {
        d1 d1Var;
        long[] jArr;
        String str;
        int i;
        String str2;
        boolean zC;
        Object[] objArr;
        String str3;
        Object[] objArr2;
        String str4;
        long[] jArr2;
        int i2;
        String str5;
        long[] jArr3;
        int i3;
        int i4;
        long j;
        boolean zG;
        long[] jArr4;
        Object[] objArr3;
        long[] jArr5;
        Object[] objArr4;
        Object[] objArr5;
        d1 d1Var2;
        Object[] objArr6;
        d1 d1Var3;
        int i5;
        int i6;
        int i7;
        boolean z2 = set instanceof d01;
        d1 d1Var4 = this.m;
        char c = 7;
        long j2 = -9187201950435737472L;
        int i8 = 8;
        if (z2) {
            em0 em0Var = ((d01) set).d;
            Object[] objArr7 = em0Var.b;
            long[] jArr6 = em0Var.a;
            int length = jArr6.length - 2;
            if (length >= 0) {
                int i9 = 0;
                while (true) {
                    long j3 = jArr6[i9];
                    if ((((~j3) << c) & j3 & j2) != j2) {
                        int i10 = 8 - ((~(i9 - length)) >>> 31);
                        int i11 = 0;
                        while (i11 < i10) {
                            if ((j3 & 255) < 128) {
                                Object obj = objArr7[(i9 << 3) + i11];
                                if (obj instanceof iv0) {
                                    ((iv0) obj).c(null);
                                } else {
                                    b(obj, z);
                                    Object objE = ((am0) d1Var4.e).e(obj);
                                    if (objE != null) {
                                        if (objE instanceof em0) {
                                            em0 em0Var2 = (em0) objE;
                                            Object[] objArr8 = em0Var2.b;
                                            long[] jArr7 = em0Var2.a;
                                            int length2 = jArr7.length - 2;
                                            if (length2 >= 0) {
                                                objArr6 = objArr7;
                                                d1Var3 = d1Var4;
                                                int i12 = 0;
                                                while (true) {
                                                    long j4 = jArr7[i12];
                                                    i5 = i10;
                                                    i6 = i11;
                                                    if ((((~j4) << c) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                        if (i12 != length2) {
                                                            break;
                                                            break;
                                                        }
                                                        i12++;
                                                        i10 = i5;
                                                        i11 = i6;
                                                        c = 7;
                                                    } else {
                                                        int i13 = 8 - ((~(i12 - length2)) >>> 31);
                                                        for (int i14 = 0; i14 < i13; i14++) {
                                                            if ((j4 & 255) < 128) {
                                                                b((xn) objArr8[(i12 << 3) + i14], z);
                                                            }
                                                            j4 >>= 8;
                                                        }
                                                        if (i13 != 8) {
                                                            break;
                                                        }
                                                        if (i12 != length2) {
                                                            break;
                                                        }
                                                        i12++;
                                                        i10 = i5;
                                                        i11 = i6;
                                                        c = 7;
                                                    }
                                                }
                                            }
                                        } else {
                                            objArr6 = objArr7;
                                            d1Var3 = d1Var4;
                                            i5 = i10;
                                            i6 = i11;
                                            b((xn) objE, z);
                                        }
                                    }
                                    i7 = 8;
                                }
                                objArr6 = objArr7;
                                d1Var3 = d1Var4;
                                i5 = i10;
                                i6 = i11;
                                i7 = 8;
                            } else {
                                objArr6 = objArr7;
                                d1Var3 = d1Var4;
                                i5 = i10;
                                i6 = i11;
                                i7 = i8;
                            }
                            j3 >>= i7;
                            i11 = i6 + 1;
                            i8 = i7;
                            d1Var4 = d1Var3;
                            i10 = i5;
                            c = 7;
                            objArr7 = objArr6;
                        }
                        objArr5 = objArr7;
                        d1Var2 = d1Var4;
                        if (i10 != i8) {
                            break;
                        }
                    } else {
                        objArr5 = objArr7;
                        d1Var2 = d1Var4;
                    }
                    if (i9 == length) {
                        break;
                    }
                    i9++;
                    objArr7 = objArr5;
                    d1Var4 = d1Var2;
                    c = 7;
                    j2 = -9187201950435737472L;
                    i8 = 8;
                }
            }
        } else {
            d1 d1Var5 = d1Var4;
            for (Object obj2 : set) {
                if (obj2 instanceof iv0) {
                    ((iv0) obj2).c(null);
                    d1Var = d1Var5;
                } else {
                    b(obj2, z);
                    d1Var = d1Var5;
                    Object objE2 = ((am0) d1Var.e).e(obj2);
                    if (objE2 != null) {
                        if (objE2 instanceof em0) {
                            em0 em0Var3 = (em0) objE2;
                            Object[] objArr9 = em0Var3.b;
                            long[] jArr8 = em0Var3.a;
                            int length3 = jArr8.length - 2;
                            if (length3 >= 0) {
                                int i15 = 0;
                                while (true) {
                                    long j5 = jArr8[i15];
                                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i15 != length3) {
                                            break;
                                            break;
                                        }
                                        i15++;
                                    } else {
                                        int i16 = 8 - ((~(i15 - length3)) >>> 31);
                                        for (int i17 = 0; i17 < i16; i17++) {
                                            if ((j5 & 255) < 128) {
                                                b((xn) objArr9[(i15 << 3) + i17], z);
                                            }
                                            j5 >>= 8;
                                        }
                                        if (i16 != 8) {
                                            break;
                                        } else if (i15 != length3) {
                                            break;
                                        } else {
                                            i15++;
                                        }
                                    }
                                }
                            }
                        } else {
                            b((xn) objE2, z);
                        }
                    }
                }
                d1Var5 = d1Var;
            }
        }
        String str6 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>";
        d1 d1Var6 = this.j;
        em0 em0Var4 = this.k;
        if (z) {
            em0 em0Var5 = this.l;
            if (em0Var5.h()) {
                am0 am0Var = (am0) d1Var6.e;
                long[] jArr9 = am0Var.a;
                int length4 = jArr9.length - 2;
                if (length4 >= 0) {
                    int i18 = 0;
                    while (true) {
                        long j6 = jArr9[i18];
                        if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i19 = 8 - ((~(i18 - length4)) >>> 31);
                            int i20 = 0;
                            while (i20 < i19) {
                                if ((j6 & 255) < 128) {
                                    int i21 = (i18 << 3) + i20;
                                    Object obj3 = am0Var.b[i21];
                                    Object obj4 = am0Var.c[i21];
                                    if (obj4 instanceof em0) {
                                        g60.t(obj4, str6);
                                        em0 em0Var6 = (em0) obj4;
                                        Object[] objArr10 = em0Var6.b;
                                        long[] jArr10 = em0Var6.a;
                                        jArr3 = jArr9;
                                        int length5 = jArr10.length - 2;
                                        str5 = str6;
                                        i3 = length4;
                                        i4 = i18;
                                        if (length5 >= 0) {
                                            int i22 = 0;
                                            while (true) {
                                                long j7 = jArr10[i22];
                                                j = j6;
                                                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i23 = 8 - ((~(i22 - length5)) >>> 31);
                                                    int i24 = 0;
                                                    while (i24 < i23) {
                                                        if ((j7 & 255) < 128) {
                                                            jArr5 = jArr10;
                                                            int i25 = (i22 << 3) + i24;
                                                            objArr4 = objArr10;
                                                            iv0 iv0Var = (iv0) objArr10[i25];
                                                            if (em0Var5.c(iv0Var) || em0Var4.c(iv0Var)) {
                                                                em0Var6.k(i25);
                                                            }
                                                        } else {
                                                            jArr5 = jArr10;
                                                            objArr4 = objArr10;
                                                        }
                                                        j7 >>= 8;
                                                        i24++;
                                                        jArr10 = jArr5;
                                                        objArr10 = objArr4;
                                                    }
                                                    jArr4 = jArr10;
                                                    objArr3 = objArr10;
                                                    if (i23 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr4 = jArr10;
                                                    objArr3 = objArr10;
                                                }
                                                if (i22 == length5) {
                                                    break;
                                                }
                                                i22++;
                                                j6 = j;
                                                jArr10 = jArr4;
                                                objArr10 = objArr3;
                                            }
                                        } else {
                                            j = j6;
                                        }
                                        zG = em0Var6.g();
                                    } else {
                                        str5 = str6;
                                        jArr3 = jArr9;
                                        i3 = length4;
                                        i4 = i18;
                                        j = j6;
                                        g60.t(obj4, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                        iv0 iv0Var2 = (iv0) obj4;
                                        zG = em0Var5.c(iv0Var2) || em0Var4.c(iv0Var2);
                                    }
                                    if (zG) {
                                        am0Var.h(i21);
                                    }
                                } else {
                                    str5 = str6;
                                    jArr3 = jArr9;
                                    i3 = length4;
                                    i4 = i18;
                                    j = j6;
                                }
                                j6 = j >> 8;
                                i20++;
                                length4 = i3;
                                jArr9 = jArr3;
                                str6 = str5;
                                i18 = i4;
                            }
                            str4 = str6;
                            jArr2 = jArr9;
                            int i26 = length4;
                            int i27 = i18;
                            if (i19 != 8) {
                                break;
                            }
                            length4 = i26;
                            i2 = i27;
                        } else {
                            str4 = str6;
                            jArr2 = jArr9;
                            i2 = i18;
                        }
                        if (i2 == length4) {
                            break;
                        }
                        i18 = i2 + 1;
                        jArr9 = jArr2;
                        str6 = str4;
                    }
                }
                em0Var5.b();
                h();
                return;
            }
        }
        String str7 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>";
        if (em0Var4.h()) {
            am0 am0Var2 = (am0) d1Var6.e;
            long[] jArr11 = am0Var2.a;
            int length6 = jArr11.length - 2;
            if (length6 >= 0) {
                int i28 = 0;
                while (true) {
                    long j8 = jArr11[i28];
                    if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i29 = 8 - ((~(i28 - length6)) >>> 31);
                        int i30 = 0;
                        while (i30 < i29) {
                            if ((j8 & 255) < 128) {
                                int i31 = (i28 << 3) + i30;
                                Object obj5 = am0Var2.b[i31];
                                Object obj6 = am0Var2.c[i31];
                                if (obj6 instanceof em0) {
                                    String str8 = str7;
                                    g60.t(obj6, str8);
                                    em0 em0Var7 = (em0) obj6;
                                    Object[] objArr11 = em0Var7.b;
                                    long[] jArr12 = em0Var7.a;
                                    int length7 = jArr12.length - 2;
                                    if (length7 >= 0) {
                                        int i32 = 0;
                                        while (true) {
                                            long j9 = jArr12[i32];
                                            long[] jArr13 = jArr12;
                                            i = i29;
                                            if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i33 = 8 - ((~(i32 - length7)) >>> 31);
                                                int i34 = 0;
                                                while (i34 < i33) {
                                                    if ((j9 & 255) < 128) {
                                                        str3 = str8;
                                                        int i35 = (i32 << 3) + i34;
                                                        objArr2 = objArr11;
                                                        if (em0Var4.c((iv0) objArr11[i35])) {
                                                            em0Var7.k(i35);
                                                        }
                                                    } else {
                                                        str3 = str8;
                                                        objArr2 = objArr11;
                                                    }
                                                    j9 >>= 8;
                                                    i34++;
                                                    str8 = str3;
                                                    objArr11 = objArr2;
                                                }
                                                str2 = str8;
                                                objArr = objArr11;
                                                if (i33 != 8) {
                                                    break;
                                                }
                                            } else {
                                                str2 = str8;
                                                objArr = objArr11;
                                            }
                                            if (i32 == length7) {
                                                break;
                                            }
                                            i32++;
                                            i29 = i;
                                            jArr12 = jArr13;
                                            str8 = str2;
                                            objArr11 = objArr;
                                        }
                                    } else {
                                        str2 = str8;
                                        i = i29;
                                    }
                                    zC = em0Var7.g();
                                } else {
                                    i = i29;
                                    str2 = str7;
                                    g60.t(obj6, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                    zC = em0Var4.c((iv0) obj6);
                                }
                                if (zC) {
                                    am0Var2.h(i31);
                                }
                            } else {
                                jArr11 = jArr11;
                                i28 = i28;
                                i = i29;
                                str2 = str7;
                                i30 = i30;
                            }
                            j8 >>= 8;
                            i30++;
                            i28 = i28;
                            jArr11 = jArr11;
                            i29 = i;
                            str7 = str2;
                        }
                        jArr = jArr11;
                        int i36 = i28;
                        str = str7;
                        if (i29 != 8) {
                            break;
                        } else {
                            i28 = i36;
                        }
                    } else {
                        jArr = jArr11;
                        str = str7;
                    }
                    if (i28 == length6) {
                        break;
                    }
                    i28++;
                    jArr11 = jArr;
                    str7 = str;
                }
            }
            h();
            em0Var4.b();
        }
    }

    public final void d() {
        synchronized (this.g) {
            try {
                e(this.n);
                n();
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.h.d.g()) {
                            dm0 dm0Var = this.h;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!dm0Var.d.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = dm0Var.iterator();
                                    while (((r21) ((r20) it).f).hasNext()) {
                                        fw0 fw0Var = (fw0) ((r21) ((r20) it).f).next();
                                        ((r20) it).remove();
                                        fw0Var.d();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e) {
                        a();
                        throw e;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01f1  */
    public final void e(je jeVar) throws Throwable {
        xj xjVar;
        long[] jArr;
        int i;
        xj xjVar2;
        long[] jArr2;
        int i2;
        int i3;
        char c;
        long j;
        int i4;
        boolean zG;
        long[] jArr3;
        long[] jArr4;
        p7 p7Var = this.e;
        je jeVar2 = this.o;
        xj xjVar3 = new xj(this.h);
        try {
            if (jeVar.a.r()) {
                if (jeVar2.a.r()) {
                    xjVar3.d();
                    return;
                }
                return;
            }
            try {
                Trace.beginSection("Compose:applyChanges");
                try {
                    h51 h51VarD = this.i.d();
                    int i5 = 0;
                    try {
                        jeVar.a.q(p7Var, h51VarD, xjVar3);
                        h51VarD.e(true);
                        p7Var.q();
                        Trace.endSection();
                        xjVar3.e();
                        ArrayList arrayList = (ArrayList) xjVar3.e;
                        if (!arrayList.isEmpty()) {
                            Trace.beginSection("Compose:sideeffects");
                            try {
                                int size = arrayList.size();
                                for (int i6 = 0; i6 < size; i6++) {
                                    ((cx) arrayList.get(i6)).a();
                                }
                                arrayList.clear();
                                Trace.endSection();
                            } catch (Throwable th) {
                                Trace.endSection();
                                throw th;
                            }
                        }
                        if (this.r) {
                            Trace.beginSection("Compose:unobserve");
                            try {
                                this.r = false;
                                am0 am0Var = (am0) this.j.e;
                                long[] jArr5 = am0Var.a;
                                int length = jArr5.length - 2;
                                if (length >= 0) {
                                    int i7 = 0;
                                    while (true) {
                                        long j2 = jArr5[i7];
                                        char c2 = 7;
                                        long j3 = -9187201950435737472L;
                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i8 = 8;
                                            int i9 = 8 - ((~(i7 - length)) >>> 31);
                                            int i10 = i5;
                                            while (i10 < i9) {
                                                if ((j2 & 255) < 128) {
                                                    int i11 = (i7 << 3) + i10;
                                                    Object obj = am0Var.b[i11];
                                                    Object obj2 = am0Var.c[i11];
                                                    if (obj2 instanceof em0) {
                                                        g60.t(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                                        em0 em0Var = (em0) obj2;
                                                        Object[] objArr = em0Var.b;
                                                        long[] jArr6 = em0Var.a;
                                                        int length2 = jArr6.length - 2;
                                                        xjVar2 = xjVar3;
                                                        jArr2 = jArr5;
                                                        if (length2 >= 0) {
                                                            int i12 = 0;
                                                            while (true) {
                                                                try {
                                                                    long j4 = jArr6[i12];
                                                                    i2 = length;
                                                                    i3 = i7;
                                                                    c = 7;
                                                                    j = -9187201950435737472L;
                                                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                        int i13 = 8 - ((~(i12 - length2)) >>> 31);
                                                                        int i14 = 0;
                                                                        while (i14 < i13) {
                                                                            if ((j4 & 255) < 128) {
                                                                                jArr4 = jArr6;
                                                                                int i15 = (i12 << 3) + i14;
                                                                                if (!((iv0) objArr[i15]).b()) {
                                                                                    em0Var.k(i15);
                                                                                }
                                                                            } else {
                                                                                jArr4 = jArr6;
                                                                            }
                                                                            j4 >>= 8;
                                                                            i14++;
                                                                            jArr6 = jArr4;
                                                                        }
                                                                        jArr3 = jArr6;
                                                                        if (i13 != 8) {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        jArr3 = jArr6;
                                                                    }
                                                                    if (i12 == length2) {
                                                                        break;
                                                                    }
                                                                    i12++;
                                                                    length = i2;
                                                                    i7 = i3;
                                                                    jArr6 = jArr3;
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    Trace.endSection();
                                                                    throw th;
                                                                }
                                                            }
                                                        } else {
                                                            i2 = length;
                                                            i3 = i7;
                                                            j = -9187201950435737472L;
                                                            c = 7;
                                                        }
                                                        zG = em0Var.g();
                                                    } else {
                                                        xjVar2 = xjVar3;
                                                        jArr2 = jArr5;
                                                        i2 = length;
                                                        i3 = i7;
                                                        c = c2;
                                                        j = -9187201950435737472L;
                                                        g60.t(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                                        zG = !((iv0) obj2).b();
                                                    }
                                                    if (zG) {
                                                        am0Var.h(i11);
                                                    }
                                                    i4 = 8;
                                                } else {
                                                    xjVar2 = xjVar3;
                                                    jArr2 = jArr5;
                                                    i2 = length;
                                                    i3 = i7;
                                                    c = c2;
                                                    j = j3;
                                                    i4 = i8;
                                                }
                                                j2 >>= i4;
                                                i10++;
                                                i8 = i4;
                                                j3 = j;
                                                c2 = c;
                                                xjVar3 = xjVar2;
                                                jArr5 = jArr2;
                                                length = i2;
                                                i7 = i3;
                                            }
                                            xjVar = xjVar3;
                                            jArr = jArr5;
                                            int i16 = length;
                                            int i17 = i7;
                                            if (i9 != i8) {
                                                break;
                                            }
                                            length = i16;
                                            i = i17;
                                        } else {
                                            xjVar = xjVar3;
                                            jArr = jArr5;
                                            i = i7;
                                        }
                                        if (i == length) {
                                            break;
                                        }
                                        i7 = i + 1;
                                        xjVar3 = xjVar;
                                        jArr5 = jArr;
                                        i5 = 0;
                                    }
                                } else {
                                    xjVar = xjVar3;
                                }
                                h();
                                Trace.endSection();
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            xjVar = xjVar3;
                        }
                        if (jeVar2.a.r()) {
                            xjVar.d();
                        }
                    } catch (Throwable th4) {
                        try {
                            h51VarD.e(false);
                            throw th4;
                        } catch (Throwable th5) {
                            th = th5;
                            Trace.endSection();
                            throw th;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                if (jeVar2.a.r()) {
                    xjVar3.d();
                }
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            if (jeVar2.a.r()) {
                xjVar3.d();
            }
            throw th;
        }
    }

    public final void f() {
        synchronized (this.g) {
            try {
                if (this.o.a.s()) {
                    e(this.o);
                }
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.h.d.g()) {
                            dm0 dm0Var = this.h;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!dm0Var.d.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = dm0Var.iterator();
                                    while (((r21) ((r20) it).f).hasNext()) {
                                        fw0 fw0Var = (fw0) ((r21) ((r20) it).f).next();
                                        ((r20) it).remove();
                                        fw0Var.d();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e) {
                        a();
                        throw e;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public final void g() {
        synchronized (this.g) {
            try {
                this.t.u = null;
                if (!this.h.d.g()) {
                    dm0 dm0Var = this.h;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!dm0Var.d.g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = dm0Var.iterator();
                            while (((r21) ((r20) it).f).hasNext()) {
                                fw0 fw0Var = (fw0) ((r21) ((r20) it).f).next();
                                ((r20) it).remove();
                                fw0Var.d();
                            }
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                try {
                    try {
                        if (!this.h.d.g()) {
                            dm0 dm0Var2 = this.h;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!dm0Var2.d.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it2 = dm0Var2.iterator();
                                    while (((r21) ((r20) it2).f).hasNext()) {
                                        fw0 fw0Var2 = (fw0) ((r21) ((r20) it2).f).next();
                                        ((r20) it2).remove();
                                        fw0Var2.d();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th3) {
                                    Trace.endSection();
                                    throw th3;
                                }
                            }
                        }
                        throw th2;
                    } catch (Exception e) {
                        a();
                        throw e;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    public final void h() {
        long[] jArr;
        long[] jArr2;
        int i;
        int i2;
        int i3;
        int i4;
        boolean zG;
        Object[] objArr;
        long[] jArr3;
        Object[] objArr2;
        long[] jArr4;
        yj yjVar = this;
        am0 am0Var = (am0) yjVar.m.e;
        long[] jArr5 = am0Var.a;
        int length = jArr5.length - 2;
        long j = 255;
        char c = 7;
        long j2 = -9187201950435737472L;
        int i5 = 8;
        if (length >= 0) {
            int i6 = 0;
            while (true) {
                long j3 = jArr5[i6];
                if ((((~j3) << c) & j3 & j2) != j2) {
                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                    int i8 = 0;
                    while (i8 < i7) {
                        if ((j3 & j) < 128) {
                            int i9 = (i6 << 3) + i8;
                            Object obj = am0Var.b[i9];
                            Object obj2 = am0Var.c[i9];
                            boolean z = obj2 instanceof em0;
                            d1 d1Var = yjVar.j;
                            if (z) {
                                g60.t(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                em0 em0Var = (em0) obj2;
                                Object[] objArr3 = em0Var.b;
                                long[] jArr6 = em0Var.a;
                                int length2 = jArr6.length - 2;
                                jArr2 = jArr5;
                                i = length;
                                if (length2 >= 0) {
                                    int i10 = 0;
                                    while (true) {
                                        long j4 = jArr6[i10];
                                        i2 = i7;
                                        i3 = i8;
                                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                            int i12 = 0;
                                            while (i12 < i11) {
                                                if ((j4 & 255) < 128) {
                                                    jArr4 = jArr6;
                                                    int i13 = (i10 << 3) + i12;
                                                    objArr2 = objArr3;
                                                    if (!((am0) d1Var.e).b((xn) objArr3[i13])) {
                                                        em0Var.k(i13);
                                                    }
                                                } else {
                                                    objArr2 = objArr3;
                                                    jArr4 = jArr6;
                                                }
                                                j4 >>= 8;
                                                i12++;
                                                jArr6 = jArr4;
                                                objArr3 = objArr2;
                                            }
                                            objArr = objArr3;
                                            jArr3 = jArr6;
                                            if (i11 != 8) {
                                                break;
                                            }
                                        } else {
                                            objArr = objArr3;
                                            jArr3 = jArr6;
                                        }
                                        if (i10 == length2) {
                                            break;
                                        }
                                        i10++;
                                        i7 = i2;
                                        i8 = i3;
                                        jArr6 = jArr3;
                                        objArr3 = objArr;
                                    }
                                } else {
                                    i2 = i7;
                                    i3 = i8;
                                }
                                zG = em0Var.g();
                            } else {
                                jArr2 = jArr5;
                                i = length;
                                i2 = i7;
                                i3 = i8;
                                g60.t(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                zG = !((am0) d1Var.e).b((xn) obj2);
                            }
                            if (zG) {
                                am0Var.h(i9);
                            }
                            i4 = 8;
                        } else {
                            jArr2 = jArr5;
                            i = length;
                            i2 = i7;
                            i3 = i8;
                            i4 = i5;
                        }
                        j3 >>= i4;
                        i8 = i3 + 1;
                        i5 = i4;
                        jArr5 = jArr2;
                        length = i;
                        i7 = i2;
                        j = 255;
                        yjVar = this;
                    }
                    jArr = jArr5;
                    int i14 = length;
                    if (i7 != i5) {
                        break;
                    } else {
                        length = i14;
                    }
                } else {
                    jArr = jArr5;
                }
                if (i6 == length) {
                    break;
                }
                i6++;
                yjVar = this;
                jArr5 = jArr;
                j = 255;
                c = 7;
                j2 = -9187201950435737472L;
                i5 = 8;
            }
        }
        em0 em0Var2 = this.l;
        if (!em0Var2.h()) {
            return;
        }
        Object[] objArr4 = em0Var2.b;
        long[] jArr7 = em0Var2.a;
        int length3 = jArr7.length - 2;
        if (length3 < 0) {
            return;
        }
        int i15 = 0;
        while (true) {
            long j5 = jArr7[i15];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i16 = 8 - ((~(i15 - length3)) >>> 31);
                for (int i17 = 0; i17 < i16; i17++) {
                    if ((j5 & 255) < 128) {
                        int i18 = (i15 << 3) + i17;
                        if (!(((iv0) objArr4[i18]).g != null)) {
                            em0Var2.k(i18);
                        }
                    }
                    j5 >>= 8;
                }
                if (i16 != 8) {
                    return;
                }
            }
            if (i15 == length3) {
                return;
            } else {
                i15++;
            }
        }
    }

    public final void i(ri riVar) throws Exception {
        try {
            synchronized (this.g) {
                m();
                d1 d1Var = this.q;
                this.q = new d1(24);
                try {
                    s();
                    sj sjVar = this.t;
                    if (!sjVar.e.a.r()) {
                        hm.v("Expected applyChanges() to have been called");
                        throw null;
                    }
                    sjVar.n(d1Var, riVar);
                } catch (Exception e) {
                    this.q = d1Var;
                    throw e;
                }
            }
        } catch (Throwable th) {
            try {
                if (!this.h.d.g()) {
                    dm0 dm0Var = this.h;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!dm0Var.d.g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = dm0Var.iterator();
                            while (((r21) ((r20) it).f).hasNext()) {
                                fw0 fw0Var = (fw0) ((r21) ((r20) it).f).next();
                                ((r20) it).remove();
                                fw0Var.d();
                            }
                            Trace.endSection();
                        } catch (Throwable th2) {
                            Trace.endSection();
                            throw th2;
                        }
                    }
                }
                throw th;
            } catch (Exception e2) {
                a();
                throw e2;
            }
        }
    }

    public final void j(ri riVar) {
        if (this.u) {
            k2.A("The composition is disposed");
            throw null;
        }
        this.d.a(this, riVar);
    }

    public final void k() {
        synchronized (this.g) {
            try {
                boolean z = this.i.e > 0;
                if (z || !this.h.d.g()) {
                    Trace.beginSection("Compose:deactivate");
                    try {
                        xj xjVar = new xj(this.h);
                        if (z) {
                            h51 h51VarD = this.i.d();
                            try {
                                hm.D(h51VarD, xjVar);
                                h51VarD.e(true);
                                this.e.q();
                                xjVar.e();
                            } catch (Throwable th) {
                                h51VarD.e(false);
                                throw th;
                            }
                        }
                        xjVar.d();
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                ((am0) this.j.e).a();
                ((am0) this.m.e).a();
                ((am0) this.q.e).a();
                this.n.a.p();
                this.o.a.p();
                sj sjVar = this.t;
                sjVar.D.d.clear();
                sjVar.r.clear();
                sjVar.e.a.p();
                sjVar.u = null;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void l() {
        synchronized (this.g) {
            try {
                sj sjVar = this.t;
                if (sjVar.E) {
                    k2.A("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                    throw null;
                }
                if (!this.u) {
                    this.u = true;
                    ri riVar = ui.b;
                    je jeVar = sjVar.K;
                    if (jeVar != null) {
                        e(jeVar);
                    }
                    boolean z = this.i.e > 0;
                    if (z || !this.h.d.g()) {
                        xj xjVar = new xj(this.h);
                        if (z) {
                            h51 h51VarD = this.i.d();
                            try {
                                hm.a0(h51VarD, xjVar);
                                h51VarD.e(true);
                                this.e.b();
                                this.e.q();
                                xjVar.e();
                            } catch (Throwable th) {
                                h51VarD.e(false);
                                throw th;
                            }
                        }
                        xjVar.d();
                    }
                    sj sjVar2 = this.t;
                    sjVar2.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        sjVar2.b.n(sjVar2);
                        sjVar2.D.d.clear();
                        sjVar2.r.clear();
                        sjVar2.e.a.p();
                        sjVar2.u = null;
                        sjVar2.a.b();
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        this.d.o(this);
    }

    public final void m() {
        AtomicReference atomicReference = this.f;
        Object obj = f60.i;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                hm.w("pending composition has not been applied");
                throw null;
            }
            if (andSet instanceof Set) {
                c((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                hm.w("corrupt pendingModifications drain: " + atomicReference);
                throw null;
            }
            for (Set set : (Set[]) andSet) {
                c(set, true);
            }
        }
    }

    public final void n() {
        AtomicReference atomicReference = this.f;
        Object andSet = atomicReference.getAndSet(null);
        if (g60.p(andSet, f60.i)) {
            return;
        }
        if (andSet instanceof Set) {
            c((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                c(set, false);
            }
            return;
        }
        if (andSet == null) {
            hm.w("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw null;
        }
        hm.w("corrupt pendingModifications drain: " + atomicReference);
        throw null;
    }

    public final void o(ArrayList arrayList) throws Exception {
        if (arrayList.size() > 0) {
            ((el0) ((er0) arrayList.get(0)).d).getClass();
            throw null;
        }
        hm.c0(true);
        try {
            sj sjVar = this.t;
            sjVar.getClass();
            try {
                sjVar.C(arrayList);
                sjVar.i();
            } catch (Throwable th) {
                sjVar.a();
                throw th;
            }
        } catch (Throwable th2) {
            dm0 dm0Var = this.h;
            try {
                if (!dm0Var.d.g()) {
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!dm0Var.d.g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = dm0Var.iterator();
                            while (((r21) ((r20) it).f).hasNext()) {
                                fw0 fw0Var = (fw0) ((r21) ((r20) it).f).next();
                                ((r20) it).remove();
                                fw0Var.d();
                            }
                            Trace.endSection();
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    }
                }
                throw th2;
            } catch (Exception e) {
                a();
                throw e;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00e1 A[Catch: all -> 0x0069, LOOP:0: B:53:0x00aa->B:65:0x00e1, LOOP_END, TryCatch #0 {, blocks: (B:28:0x0052, B:30:0x0059, B:35:0x0064, B:40:0x006c, B:42:0x0071, B:43:0x007e, B:45:0x0082, B:46:0x008e, B:48:0x009a, B:50:0x009e, B:53:0x00aa, B:55:0x00ba, B:57:0x00c6, B:59:0x00cf, B:62:0x00d9, B:65:0x00e1, B:66:0x00e4, B:69:0x00e9), top: B:82:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x00e9 A[Catch: all -> 0x0069, EDGE_INSN: B:69:0x00e9->B:70:0x00ee BREAK  A[LOOP:0: B:53:0x00aa->B:65:0x00e1], TRY_LEAVE, TryCatch #0 {, blocks: (B:28:0x0052, B:30:0x0059, B:35:0x0064, B:40:0x006c, B:42:0x0071, B:43:0x007e, B:45:0x0082, B:46:0x008e, B:48:0x009a, B:50:0x009e, B:53:0x00aa, B:55:0x00ba, B:57:0x00c6, B:59:0x00cf, B:62:0x00d9, B:65:0x00e1, B:66:0x00e4, B:69:0x00e9), top: B:82:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x00e9 A[SYNTHETIC] */
    public final InvalidationResult p(iv0 iv0Var, Object obj) {
        int iG;
        int i = iv0Var.a;
        if ((i & 2) != 0) {
            iv0Var.a = i | 4;
        }
        j2 j2Var = iv0Var.c;
        if (j2Var == null || !j2Var.a()) {
            return InvalidationResult.d;
        }
        f51 f51Var = this.i;
        f51Var.getClass();
        if (!(j2Var.a() && (iG = wk0.G(f51Var.k, j2Var.a, f51Var.e)) >= 0 && g60.p(f51Var.k.get(iG), j2Var))) {
            synchronized (this.g) {
            }
            return InvalidationResult.d;
        }
        if (iv0Var.d == null) {
            return InvalidationResult.d;
        }
        synchronized (this.g) {
            sj sjVar = this.t;
            if (sjVar.E && sjVar.Z(iv0Var, obj)) {
                return InvalidationResult.g;
            }
            s();
            if (obj == null) {
                ((am0) this.q.e).i(iv0Var, d2.L);
            } else if (obj instanceof xn) {
                Object objE = ((am0) this.q.e).e(iv0Var);
                if (objE == null) {
                    this.q.r(iv0Var, obj);
                    break;
                }
                if (objE instanceof em0) {
                    em0 em0Var = (em0) objE;
                    Object[] objArr = em0Var.b;
                    long[] jArr = em0Var.a;
                    int length = jArr.length - 2;
                    if (length < 0) {
                        this.q.r(iv0Var, obj);
                        break;
                    }
                    int i2 = 0;
                    loop0: while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((255 & j) < 128 && objArr[(i2 << 3) + i4] == d2.L) {
                                    break loop0;
                                }
                                j >>= 8;
                            }
                            if (i3 == 8) {
                                if (i2 == length) {
                                    i2++;
                                }
                            }
                            this.q.r(iv0Var, obj);
                            break;
                        }
                        if (i2 == length) {
                            this.q.r(iv0Var, obj);
                            break;
                        }
                        i2++;
                    }
                } else {
                    if (objE != d2.L) {
                        this.q.r(iv0Var, obj);
                        break;
                    }
                }
            } else {
                ((am0) this.q.e).i(iv0Var, d2.L);
            }
            this.d.i(this);
            return this.t.E ? InvalidationResult.f : InvalidationResult.e;
        }
    }

    public final void q() {
        yj yjVar;
        synchronized (this.g) {
            try {
                for (Object obj : this.i.f) {
                    iv0 iv0Var = obj instanceof iv0 ? (iv0) obj : null;
                    if (iv0Var != null && (yjVar = iv0Var.b) != null) {
                        yjVar.p(iv0Var, null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r(Object obj) {
        Object objE = ((am0) this.j.e).e(obj);
        if (objE == null) {
            return;
        }
        boolean z = objE instanceof em0;
        d1 d1Var = this.p;
        InvalidationResult invalidationResult = InvalidationResult.g;
        if (!z) {
            iv0 iv0Var = (iv0) objE;
            if (iv0Var.c(obj) == invalidationResult) {
                d1Var.r(obj, iv0Var);
                return;
            }
            return;
        }
        em0 em0Var = (em0) objE;
        Object[] objArr = em0Var.b;
        long[] jArr = em0Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        iv0 iv0Var2 = (iv0) objArr[(i << 3) + i3];
                        if (iv0Var2.c(obj) == invalidationResult) {
                            d1Var.r(obj, iv0Var2);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void s() {
        if (this.s.a) {
            return;
        }
        this.d.getClass();
        g60.p(null, null);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0063 A[LOOP:0: B:7:0x001c->B:21:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x008b A[SYNTHETIC] */
    public final boolean t(Set set) {
        boolean z = set instanceof d01;
        d1 d1Var = this.m;
        d1 d1Var2 = this.j;
        if (z) {
            em0 em0Var = ((d01) set).d;
            Object[] objArr = em0Var.b;
            long[] jArr = em0Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                loop0: while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                Object obj = objArr[(i << 3) + i3];
                                if (((am0) d1Var2.e).b(obj) || ((am0) d1Var.e).b(obj)) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 == 8) {
                            if (i != length) {
                                i++;
                            }
                        }
                    } else if (i != length) {
                        i++;
                    }
                }
                return true;
            }
        } else {
            for (Object obj2 : set) {
                if (((am0) d1Var2.e).b(obj2) || ((am0) d1Var.e).b(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean u() {
        boolean zF;
        synchronized (this.g) {
            try {
                m();
                try {
                    d1 d1Var = this.q;
                    this.q = new d1(24);
                    try {
                        s();
                        zF = this.t.F(d1Var);
                        if (!zF) {
                            n();
                        }
                    } catch (Exception e) {
                        this.q = d1Var;
                        throw e;
                    }
                } catch (Throwable th) {
                    try {
                        if (!this.h.d.g()) {
                            dm0 dm0Var = this.h;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!dm0Var.d.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = dm0Var.iterator();
                                    while (((r21) ((r20) it).f).hasNext()) {
                                        fw0 fw0Var = (fw0) ((r21) ((r20) it).f).next();
                                        ((r20) it).remove();
                                        fw0Var.d();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e2) {
                        a();
                        throw e2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return zF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v(d01 d01Var) {
        Object obj;
        while (true) {
            Object obj2 = this.f.get();
            if (obj2 == null ? true : obj2.equals(f60.i)) {
                obj = d01Var;
            } else if (obj2 instanceof Set) {
                obj = new Set[]{obj2, d01Var};
            } else {
                if (!(obj2 instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.f).toString());
                }
                g60.t(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.collections.Set<kotlin.Any>>");
                Set[] setArr = (Set[]) obj2;
                g60.v(setArr, "<this>");
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = d01Var;
                obj = objArrCopyOf;
            }
            AtomicReference atomicReference = this.f;
            do {
                if (atomicReference.compareAndSet(obj2, obj)) {
                    if (obj2 == null) {
                        synchronized (this.g) {
                            n();
                        }
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == obj2);
        }
    }

    public final void w(Object obj) {
        iv0 iv0VarY;
        boolean z;
        boolean z2;
        int i;
        int i2;
        sj sjVar = this.t;
        if (sjVar.z <= 0 && (iv0VarY = sjVar.y()) != null) {
            boolean z3 = true;
            int i3 = iv0VarY.a | 1;
            iv0VarY.a = i3;
            if ((i3 & 32) == 0) {
                ul0 ul0Var = iv0VarY.f;
                if (ul0Var == null) {
                    ul0Var = new ul0();
                    iv0VarY.f = ul0Var;
                }
                int i4 = iv0VarY.e;
                int iB = ul0Var.b(obj);
                if (iB < 0) {
                    iB = ~iB;
                    i2 = -1;
                } else {
                    i2 = ul0Var.c[iB];
                }
                ul0Var.b[iB] = obj;
                ul0Var.c[iB] = i4;
                if (i2 == iv0VarY.e) {
                    return;
                }
            }
            if (obj instanceof v71) {
                ((v71) obj).f(1);
            }
            this.j.r(obj, iv0VarY);
            if (obj instanceof xn) {
                xn xnVar = (xn) obj;
                vn vnVarH = xnVar.h();
                d1 d1Var = this.m;
                d1Var.A(obj);
                ul0 ul0Var2 = vnVarH.e;
                Object[] objArr = ul0Var2.b;
                long[] jArr = ul0Var2.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j = jArr[i5];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i6 = 8;
                            int i7 = 8 - ((~(i5 - length)) >>> 31);
                            int i8 = 0;
                            while (i8 < i7) {
                                if ((j & 255) < 128) {
                                    u71 u71Var = (u71) objArr[(i5 << 3) + i8];
                                    if (u71Var instanceof v71) {
                                        z2 = true;
                                        ((v71) u71Var).f(1);
                                    } else {
                                        z2 = true;
                                    }
                                    d1Var.r(u71Var, obj);
                                    i = 8;
                                } else {
                                    z2 = z3;
                                    i = i6;
                                }
                                j >>= i;
                                i8++;
                                i6 = i;
                                z3 = z2;
                            }
                            z = z3;
                            if (i7 != i6) {
                                break;
                            }
                        } else {
                            z = z3;
                        }
                        if (i5 == length) {
                            break;
                        }
                        i5++;
                        z3 = z;
                    }
                }
                Object obj2 = vnVarH.f;
                am0 am0Var = iv0VarY.g;
                if (am0Var == null) {
                    am0Var = new am0();
                    iv0VarY.g = am0Var;
                }
                am0Var.i(xnVar, obj2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x005d A[Catch: all -> 0x0053, LOOP:0: B:11:0x0023->B:23:0x005d, LOOP_END, TryCatch #0 {all -> 0x0053, blocks: (B:4:0x0003, B:6:0x0012, B:8:0x0016, B:11:0x0023, B:13:0x0033, B:15:0x003f, B:17:0x0048, B:20:0x0055, B:23:0x005d, B:24:0x0060), top: B:29:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0065 A[EDGE_INSN: B:31:0x0065->B:25:0x0065 BREAK  A[LOOP:0: B:11:0x0023->B:23:0x005d], SYNTHETIC] */
    public final void x(Object obj) {
        synchronized (this.g) {
            try {
                r(obj);
                Object objE = ((am0) this.m.e).e(obj);
                if (objE != null) {
                    if (objE instanceof em0) {
                        em0 em0Var = (em0) objE;
                        Object[] objArr = em0Var.b;
                        long[] jArr = em0Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                long j = jArr[i];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i != length) {
                                        break;
                                        break;
                                    }
                                    i++;
                                } else {
                                    int i2 = 8 - ((~(i - length)) >>> 31);
                                    for (int i3 = 0; i3 < i2; i3++) {
                                        if ((255 & j) < 128) {
                                            r((xn) objArr[(i << 3) + i3]);
                                        }
                                        j >>= 8;
                                    }
                                    if (i2 != 8) {
                                        break;
                                    } else if (i != length) {
                                        break;
                                    } else {
                                        i++;
                                    }
                                }
                            }
                        }
                    } else {
                        r((xn) objE);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
