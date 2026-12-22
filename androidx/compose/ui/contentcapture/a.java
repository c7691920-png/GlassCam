package androidx.compose.ui.contentcapture;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import androidx.compose.ui.platform.AndroidComposeView;
import defpackage.ab;
import defpackage.b21;
import defpackage.c21;
import defpackage.cn;
import defpackage.cx;
import defpackage.d21;
import defpackage.ex;
import defpackage.f21;
import defpackage.g60;
import defpackage.i21;
import defpackage.i8;
import defpackage.ie1;
import defpackage.jb1;
import defpackage.k0;
import defpackage.k7;
import defpackage.kb1;
import defpackage.l80;
import defpackage.lg1;
import defpackage.mg1;
import defpackage.ml0;
import defpackage.nl0;
import defpackage.ph;
import defpackage.r50;
import defpackage.rb0;
import defpackage.rn;
import defpackage.uk;
import defpackage.un0;
import defpackage.vi1;
import defpackage.vk;
import defpackage.vv0;
import defpackage.w11;
import defpackage.wf1;
import defpackage.wi0;
import defpackage.wk;
import defpackage.x1;
import defpackage.x11;
import defpackage.xb1;
import defpackage.y2;
import defpackage.yi0;
import defpackage.yk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a implements cn, View.OnAttachStateChangeListener {
    public final AndroidComposeView d;
    public final y2 e;
    public yk f;
    public final ml0 g = new ml0();
    public final nl0 h = new nl0();
    public final long i = 100;
    public AndroidContentCaptureManager$TranslateStatus j = AndroidContentCaptureManager$TranslateStatus.d;
    public boolean k = true;
    public final i8 l = new i8();
    public final ab m = vi1.a(1, 6, null);
    public final Handler n = new Handler(Looper.getMainLooper());
    public ml0 o;
    public long p;
    public final ml0 q;
    public c21 r;
    public boolean s;
    public final x1 t;

    public a(AndroidComposeView androidComposeView, y2 y2Var) {
        this.d = androidComposeView;
        this.e = y2Var;
        ml0 ml0Var = r50.a;
        g60.t(ml0Var, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.o = ml0Var;
        this.q = new ml0();
        b21 b21VarA = androidComposeView.getSemanticsOwner().a();
        g60.t(ml0Var, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.r = new c21(b21VarA, ml0Var);
        this.t = new x1(4, this);
    }

    @Override // defpackage.cn
    public final void b(rb0 rb0Var) {
        p(this.d.getSemanticsOwner().a());
        h();
        this.f = null;
    }

    @Override // defpackage.cn
    public final void c(rb0 rb0Var) {
        this.f = (yk) this.e.a();
        o(this.d.getSemanticsOwner().a());
        h();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0063 A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:25:0x004e, B:28:0x005b, B:30:0x0063, B:32:0x006c, B:33:0x006f, B:35:0x0073, B:36:0x007c, B:20:0x003c), top: B:48:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x006c A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:25:0x004e, B:28:0x005b, B:30:0x0063, B:32:0x006c, B:33:0x006f, B:35:0x0073, B:36:0x007c, B:20:0x003c), top: B:48:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0073 A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:25:0x004e, B:28:0x005b, B:30:0x0063, B:32:0x006c, B:33:0x006f, B:35:0x0073, B:36:0x007c, B:20:0x003c), top: B:48:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x008f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x008d -> B:25:0x004e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(defpackage.il r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.k4
            if (r0 == 0) goto L13
            r0 = r9
            k4 r0 = (defpackage.k4) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            k4 r0 = new k4
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.i
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.d
            int r2 = r0.k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            ya r2 = r0.h
            androidx.compose.ui.contentcapture.a r5 = r0.g
            defpackage.k2.B(r9)     // Catch: java.lang.Throwable -> L2e
            goto L4e
        L2e:
            r9 = move-exception
            goto L9c
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L38:
            ya r2 = r0.h
            androidx.compose.ui.contentcapture.a r5 = r0.g
            defpackage.k2.B(r9)     // Catch: java.lang.Throwable -> L2e
            goto L5b
        L40:
            defpackage.k2.B(r9)
            ab r9 = r8.m     // Catch: java.lang.Throwable -> L9a
            r9.getClass()     // Catch: java.lang.Throwable -> L9a
            ya r2 = new ya     // Catch: java.lang.Throwable -> L9a
            r2.<init>(r9)     // Catch: java.lang.Throwable -> L9a
            r5 = r8
        L4e:
            r0.g = r5     // Catch: java.lang.Throwable -> L2e
            r0.h = r2     // Catch: java.lang.Throwable -> L2e
            r0.k = r4     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r9 = r2.b(r0)     // Catch: java.lang.Throwable -> L2e
            if (r9 != r1) goto L5b
            return r1
        L5b:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L2e
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L2e
            if (r9 == 0) goto L90
            r2.c()     // Catch: java.lang.Throwable -> L2e
            boolean r9 = r5.g()     // Catch: java.lang.Throwable -> L2e
            if (r9 == 0) goto L6f
            r5.h()     // Catch: java.lang.Throwable -> L2e
        L6f:
            boolean r9 = r5.s     // Catch: java.lang.Throwable -> L2e
            if (r9 != 0) goto L7c
            r5.s = r4     // Catch: java.lang.Throwable -> L2e
            android.os.Handler r9 = r5.n     // Catch: java.lang.Throwable -> L2e
            x1 r6 = r5.t     // Catch: java.lang.Throwable -> L2e
            r9.post(r6)     // Catch: java.lang.Throwable -> L2e
        L7c:
            i8 r9 = r5.l     // Catch: java.lang.Throwable -> L2e
            r9.clear()     // Catch: java.lang.Throwable -> L2e
            long r6 = r5.i     // Catch: java.lang.Throwable -> L2e
            r0.g = r5     // Catch: java.lang.Throwable -> L2e
            r0.h = r2     // Catch: java.lang.Throwable -> L2e
            r0.k = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r9 = defpackage.f60.p(r6, r0)     // Catch: java.lang.Throwable -> L2e
            if (r9 != r1) goto L4e
            return r1
        L90:
            i8 r9 = r5.l
            r9.clear()
            ie1 r9 = defpackage.ie1.a
            return r9
        L98:
            r5 = r8
            goto L9c
        L9a:
            r9 = move-exception
            goto L98
        L9c:
            i8 r0 = r5.l
            r0.clear()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.contentcapture.a.e(il):java.lang.Object");
    }

    public final ml0 f() {
        if (this.k) {
            this.k = false;
            this.o = wi0.E(this.d.getSemanticsOwner());
            this.p = System.currentTimeMillis();
        }
        return this.o;
    }

    public final boolean g() {
        return this.f != null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0075 A[LOOP:0: B:13:0x0034->B:24:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x0081 A[EDGE_INSN: B:77:0x0081->B:26:0x0081 BREAK  A[LOOP:0: B:13:0x0034->B:24:0x0075], SYNTHETIC] */
    public final void h() {
        String str;
        String str2;
        yk ykVar = this.f;
        if (ykVar != null && Build.VERSION.SDK_INT >= 29) {
            ml0 ml0Var = this.g;
            int i = ml0Var.e;
            Object obj = ykVar.a;
            String str3 = "TREAT_AS_VIEW_TREE_APPEARED";
            char c = 7;
            long j = -9187201950435737472L;
            int i2 = 0;
            View view = ykVar.b;
            if (i != 0) {
                ArrayList arrayList = new ArrayList();
                Object[] objArr = ml0Var.c;
                long[] jArr = ml0Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j2 = jArr[i3];
                        str2 = str3;
                        if ((((~j2) << 7) & j2 & j) != j) {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((j2 & 255) < 128) {
                                    arrayList.add((mg1) objArr[(i3 << 3) + i5]);
                                }
                                j2 >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            }
                            if (i3 != length) {
                                break;
                            }
                            i3++;
                            str3 = str2;
                            j = -9187201950435737472L;
                        } else if (i3 != length) {
                            break;
                            break;
                        } else {
                            i3++;
                            str3 = str2;
                            j = -9187201950435737472L;
                        }
                    }
                } else {
                    str2 = "TREAT_AS_VIEW_TREE_APPEARED";
                }
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    arrayList2.add(((mg1) arrayList.get(i6)).a);
                }
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 34) {
                    wk.a(ph.c(obj), arrayList2);
                } else {
                    if (i7 >= 29) {
                        ViewStructure viewStructureB = vk.b(ph.c(obj), view);
                        uk.a(viewStructureB).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                        vk.d(ph.c(obj), viewStructureB);
                        for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                            vk.d(ph.c(obj), (ViewStructure) arrayList2.get(i8));
                        }
                        ViewStructure viewStructureB2 = vk.b(ph.c(obj), view);
                        str3 = str2;
                        uk.a(viewStructureB2).putBoolean(str3, true);
                        vk.d(ph.c(obj), viewStructureB2);
                    }
                    ml0Var.a();
                }
                str3 = str2;
                ml0Var.a();
            }
            nl0 nl0Var = this.h;
            if (nl0Var.d != 0) {
                ArrayList arrayList3 = new ArrayList();
                int[] iArr = nl0Var.b;
                long[] jArr2 = nl0Var.a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i9 = 0;
                    while (true) {
                        long j3 = jArr2[i9];
                        long[] jArr3 = jArr2;
                        str = str3;
                        if ((((~j3) << c) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i10 = 8 - ((~(i9 - length2)) >>> 31);
                            for (int i11 = 0; i11 < i10; i11++) {
                                if ((j3 & 255) < 128) {
                                    arrayList3.add(Integer.valueOf(iArr[(i9 << 3) + i11]));
                                }
                                j3 >>= 8;
                            }
                            if (i10 != 8) {
                                break;
                            }
                        }
                        if (i9 == length2) {
                            break;
                        }
                        i9++;
                        jArr2 = jArr3;
                        str3 = str;
                        c = 7;
                    }
                } else {
                    str = str3;
                }
                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                int size2 = arrayList3.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    arrayList4.add(Long.valueOf(((Number) arrayList3.get(i12)).intValue()));
                }
                long[] jArr4 = new long[arrayList4.size()];
                Iterator it = arrayList4.iterator();
                while (it.hasNext()) {
                    jArr4[i2] = ((Number) it.next()).longValue();
                    i2++;
                }
                int i13 = Build.VERSION.SDK_INT;
                if (i13 >= 34) {
                    vk.f(ph.c(obj), wf1.a(view), jArr4);
                } else if (i13 >= 29) {
                    ViewStructure viewStructureB3 = vk.b(ph.c(obj), view);
                    uk.a(viewStructureB3).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                    vk.d(ph.c(obj), viewStructureB3);
                    vk.f(ph.c(obj), wf1.a(view), jArr4);
                    ViewStructure viewStructureB4 = vk.b(ph.c(obj), view);
                    uk.a(viewStructureB4).putBoolean(str, true);
                    vk.d(ph.c(obj), viewStructureB4);
                }
                nl0Var.b();
            }
        }
    }

    public final void i() {
        cx cxVar;
        this.j = AndroidContentCaptureManager$TranslateStatus.d;
        ml0 ml0VarF = f();
        Object[] objArr = ml0VarF.c;
        long[] jArr = ml0VarF.a;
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
                        x11 x11Var = ((d21) objArr[(i << 3) + i3]).a.d;
                        i21 i21Var = f21.u;
                        LinkedHashMap linkedHashMap = x11Var.d;
                        Object obj = linkedHashMap.get(i21Var);
                        if (obj == null) {
                            obj = null;
                        }
                        if (obj != null) {
                            Object obj2 = linkedHashMap.get(w11.l);
                            k0 k0Var = (k0) (obj2 != null ? obj2 : null);
                            if (k0Var != null && (cxVar = (cx) k0Var.b) != null) {
                            }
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

    public final void j() {
        ex exVar;
        this.j = AndroidContentCaptureManager$TranslateStatus.d;
        ml0 ml0VarF = f();
        Object[] objArr = ml0VarF.c;
        long[] jArr = ml0VarF.a;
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
                        x11 x11Var = ((d21) objArr[(i << 3) + i3]).a.d;
                        i21 i21Var = f21.u;
                        LinkedHashMap linkedHashMap = x11Var.d;
                        Object obj = linkedHashMap.get(i21Var);
                        if (obj == null) {
                            obj = null;
                        }
                        if (g60.p(obj, Boolean.TRUE)) {
                            Object obj2 = linkedHashMap.get(w11.k);
                            k0 k0Var = (k0) (obj2 != null ? obj2 : null);
                            if (k0Var != null && (exVar = (ex) k0Var.b) != null) {
                            }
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

    public final void k() {
        ex exVar;
        this.j = AndroidContentCaptureManager$TranslateStatus.e;
        ml0 ml0VarF = f();
        Object[] objArr = ml0VarF.c;
        long[] jArr = ml0VarF.a;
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
                        x11 x11Var = ((d21) objArr[(i << 3) + i3]).a.d;
                        i21 i21Var = f21.u;
                        LinkedHashMap linkedHashMap = x11Var.d;
                        Object obj = linkedHashMap.get(i21Var);
                        if (obj == null) {
                            obj = null;
                        }
                        if (g60.p(obj, Boolean.FALSE)) {
                            Object obj2 = linkedHashMap.get(w11.k);
                            k0 k0Var = (k0) (obj2 != null ? obj2 : null);
                            if (k0Var != null && (exVar = (ex) k0Var.b) != null) {
                            }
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

    /* JADX WARN: Code duplicated, block: B:28:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0091 A[LOOP:1: B:14:0x0044->B:29:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x0094 A[EDGE_INSN: B:48:0x0094->B:30:0x0094 BREAK  A[LOOP:1: B:14:0x0044->B:29:0x0091], SYNTHETIC] */
    public final void l(b21 b21Var, c21 c21Var) {
        List listH = b21.h(b21Var, true, 4);
        int size = listH.size();
        for (int i = 0; i < size; i++) {
            b21 b21Var2 = (b21) listH.get(i);
            if (f().b(b21Var2.g) && !c21Var.b.c(b21Var2.g)) {
                o(b21Var2);
            }
        }
        ml0 ml0Var = this.q;
        int[] iArr = ml0Var.b;
        long[] jArr = ml0Var.a;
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
                        if ((255 & j) < 128) {
                            int i5 = iArr[(i2 << 3) + i4];
                            if (!f().b(i5)) {
                                ml0 ml0Var2 = this.g;
                                if (ml0Var2.c(i5)) {
                                    ml0Var2.g(i5);
                                } else {
                                    this.h.a(i5);
                                }
                            }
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
        for (int i6 = 0; i6 < size2; i6++) {
            b21 b21Var3 = (b21) listH2.get(i6);
            if (f().b(b21Var3.g)) {
                int i7 = b21Var3.g;
                if (ml0Var.b(i7)) {
                    Object objE = ml0Var.e(i7);
                    if (objE == null) {
                        g60.a0("node not present in pruned tree before this change");
                        throw null;
                    }
                    l(b21Var3, (c21) objE);
                } else {
                    continue;
                }
            }
        }
    }

    public final void m(String str, int i) {
        yk ykVar;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29 && (ykVar = this.f) != null) {
            long j = i;
            Object obj = ykVar.a;
            AutofillId autofillIdA = i2 >= 29 ? vk.a(ph.c(obj), wf1.a(ykVar.b), j) : null;
            if (autofillIdA == null) {
                g60.a0("Invalid content capture ID");
                throw null;
            }
            if (i2 >= 29) {
                vk.e(ph.c(obj), autofillIdA, str);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a5 A[LOOP:1: B:18:0x0058->B:36:0x00a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a0 A[EDGE_INSN: B:53:0x00a0->B:34:0x00a0 BREAK  A[LOOP:1: B:18:0x0058->B:36:0x00a5], SYNTHETIC] */
    public final void n(b21 b21Var, c21 c21Var) {
        nl0 nl0Var = new nl0();
        List listH = b21.h(b21Var, true, 4);
        int size = listH.size();
        int i = 0;
        while (true) {
            ab abVar = this.m;
            ie1 ie1Var = ie1.a;
            i8 i8Var = this.l;
            l80 l80Var = b21Var.c;
            if (i >= size) {
                nl0 nl0Var2 = c21Var.b;
                int[] iArr = nl0Var2.b;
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
                            int i3 = 8;
                            int i4 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((j & 255) < 128) {
                                    if (!nl0Var.c(iArr[(i2 << 3) + i5])) {
                                        if (i8Var.add(l80Var)) {
                                            abVar.n(ie1Var);
                                            return;
                                        }
                                        return;
                                    }
                                    i3 = 8;
                                }
                                j >>= i3;
                            }
                            if (i4 != i3) {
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
                for (int i6 = 0; i6 < size2; i6++) {
                    b21 b21Var2 = (b21) listH2.get(i6);
                    if (f().b(b21Var2.g)) {
                        Object objE = this.q.e(b21Var2.g);
                        if (objE == null) {
                            g60.a0("node not present in pruned tree before this change");
                            throw null;
                        }
                        n(b21Var2, (c21) objE);
                    }
                }
                return;
            }
            b21 b21Var3 = (b21) listH.get(i);
            if (f().b(b21Var3.g)) {
                nl0 nl0Var3 = c21Var.b;
                int i7 = b21Var3.g;
                if (!nl0Var3.c(i7)) {
                    if (i8Var.add(l80Var)) {
                        abVar.n(ie1Var);
                        return;
                    }
                    return;
                }
                nl0Var.a(i7);
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00aa A[PHI: r10
  0x00aa: PHI (r10v5 android.view.autofill.AutofillId) = (r10v4 android.view.autofill.AutofillId), (r10v13 android.view.autofill.AutofillId) binds: [B:39:0x008e, B:44:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:72:0x0112  */
    /* JADX WARN: Code duplicated, block: B:75:0x0117  */
    /* JADX WARN: Code duplicated, block: B:78:0x0127  */
    /* JADX WARN: Code duplicated, block: B:81:0x012c  */
    /* JADX WARN: Code duplicated, block: B:84:0x013b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0144  */
    /* JADX WARN: Code duplicated, block: B:95:0x0176  */
    /* JADX WARN: Code duplicated, block: B:97:0x0179  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void o(b21 b21Var) {
        ex exVar;
        int iNumberOfTrailingZeros;
        int i;
        long j;
        mg1 mg1Var;
        i21 i21Var;
        x11 x11Var;
        LinkedHashMap linkedHashMap;
        ViewStructure viewStructure;
        Bundle bundleA;
        Object obj;
        String str;
        Object obj2;
        List list;
        ViewStructure viewStructure2;
        Object obj3;
        k7 k7Var;
        Object obj4;
        List list2;
        Object obj5;
        kb1 kb1VarH;
        b21 b21VarJ;
        vv0 vv0VarQ;
        un0 un0VarC;
        un0 un0Var;
        ex exVar2;
        if (g()) {
            x11 x11Var2 = b21Var.d;
            i21 i21Var2 = f21.u;
            LinkedHashMap linkedHashMap2 = x11Var2.d;
            Object obj6 = linkedHashMap2.get(i21Var2);
            Object obj7 = null;
            obj7 = null;
            obj7 = null;
            obj7 = null;
            obj7 = null;
            if (obj6 == null) {
                obj6 = null;
            }
            Boolean bool = (Boolean) obj6;
            if (this.j == AndroidContentCaptureManager$TranslateStatus.d && g60.p(bool, Boolean.TRUE)) {
                Object obj8 = linkedHashMap2.get(w11.k);
                if (obj8 == null) {
                    obj8 = null;
                }
                k0 k0Var = (k0) obj8;
                if (k0Var != null && (exVar2 = (ex) k0Var.b) != null) {
                }
            } else if (this.j == AndroidContentCaptureManager$TranslateStatus.e && g60.p(bool, Boolean.FALSE)) {
                Object obj9 = linkedHashMap2.get(w11.k);
                if (obj9 == null) {
                    obj9 = null;
                }
                k0 k0Var2 = (k0) obj9;
                if (k0Var2 != null && (exVar = (ex) k0Var2.b) != null) {
                }
            }
            yk ykVar = this.f;
            int i2 = 1;
            int i3 = b21Var.g;
            if (ykVar != null && (i = Build.VERSION.SDK_INT) >= 29) {
                AutofillId autofillIdA = wf1.a(this.d);
                b21 b21VarJ2 = b21Var.j();
                Object obj10 = ykVar.a;
                if (b21VarJ2 != null) {
                    autofillIdA = i >= 29 ? vk.a(ph.c(obj10), wf1.a(ykVar.b), b21VarJ2.g) : null;
                    if (autofillIdA != null) {
                        j = i3;
                        if (i >= 29) {
                            mg1Var = new mg1(vk.c(ph.c(obj10), autofillIdA, j));
                        } else {
                            mg1Var = null;
                        }
                        if (mg1Var != null) {
                            i21Var = f21.z;
                            x11Var = b21Var.d;
                            linkedHashMap = x11Var.d;
                            if (!linkedHashMap.containsKey(i21Var)) {
                                viewStructure = mg1Var.a;
                                bundleA = lg1.a(viewStructure);
                                if (bundleA != null) {
                                    bundleA.putLong("android.view.contentcapture.EventTimestamp", this.p);
                                }
                                obj = linkedHashMap.get(f21.r);
                                if (obj == null) {
                                    obj = null;
                                }
                                str = (String) obj;
                                if (str != null) {
                                    viewStructure.setId(i3, null, null, str);
                                }
                                obj2 = linkedHashMap.get(f21.s);
                                if (obj2 == null) {
                                    obj2 = null;
                                }
                                list = (List) obj2;
                                viewStructure2 = mg1Var.a;
                                if (list != null) {
                                    lg1.b(viewStructure2, "android.widget.TextView");
                                    lg1.e(viewStructure2, yi0.o(list, "\n"));
                                }
                                obj3 = linkedHashMap.get(f21.v);
                                if (obj3 == null) {
                                    obj3 = null;
                                }
                                k7Var = (k7) obj3;
                                if (k7Var != null) {
                                    lg1.b(viewStructure2, "android.widget.EditText");
                                    lg1.e(viewStructure2, k7Var);
                                }
                                obj4 = linkedHashMap.get(f21.a);
                                if (obj4 == null) {
                                    obj4 = null;
                                }
                                list2 = (List) obj4;
                                if (list2 != null) {
                                    lg1.c(viewStructure, yi0.o(list2, "\n"));
                                }
                                obj5 = linkedHashMap.get(f21.q);
                                if (obj5 == null) {
                                    obj5 = null;
                                }
                                kb1VarH = wi0.H(x11Var);
                                if (kb1VarH != null) {
                                    jb1 jb1Var = kb1VarH.a;
                                    float fC = xb1.c(jb1Var.b.a.b);
                                    rn rnVar = jb1Var.g;
                                    lg1.f(viewStructure, rnVar.p() * rnVar.getDensity() * fC, 0, 0, 0);
                                }
                                b21VarJ = b21Var.j();
                                vv0VarQ = vv0.e;
                                if (b21VarJ != null && (un0VarC = b21Var.c()) != null) {
                                    un0Var = un0VarC.B0().p ? un0VarC : null;
                                    if (un0Var != null) {
                                        vv0VarQ = g60.S(b21VarJ.a, 8).q(un0Var, true);
                                    }
                                }
                                lg1.d(viewStructure, (int) vv0VarQ.a, (int) vv0VarQ.b, 0, 0, (int) vv0VarQ.c(), (int) vv0VarQ.b());
                                obj7 = mg1Var;
                            }
                        }
                    }
                } else {
                    j = i3;
                    if (i >= 29) {
                        mg1Var = new mg1(vk.c(ph.c(obj10), autofillIdA, j));
                    } else {
                        mg1Var = null;
                    }
                    if (mg1Var != null) {
                        i21Var = f21.z;
                        x11Var = b21Var.d;
                        linkedHashMap = x11Var.d;
                        if (!linkedHashMap.containsKey(i21Var)) {
                            viewStructure = mg1Var.a;
                            bundleA = lg1.a(viewStructure);
                            if (bundleA != null) {
                                bundleA.putLong("android.view.contentcapture.EventTimestamp", this.p);
                            }
                            obj = linkedHashMap.get(f21.r);
                            if (obj == null) {
                                obj = null;
                            }
                            str = (String) obj;
                            if (str != null) {
                                viewStructure.setId(i3, null, null, str);
                            }
                            obj2 = linkedHashMap.get(f21.s);
                            if (obj2 == null) {
                                obj2 = null;
                            }
                            list = (List) obj2;
                            viewStructure2 = mg1Var.a;
                            if (list != null) {
                                lg1.b(viewStructure2, "android.widget.TextView");
                                lg1.e(viewStructure2, yi0.o(list, "\n"));
                            }
                            obj3 = linkedHashMap.get(f21.v);
                            if (obj3 == null) {
                                obj3 = null;
                            }
                            k7Var = (k7) obj3;
                            if (k7Var != null) {
                                lg1.b(viewStructure2, "android.widget.EditText");
                                lg1.e(viewStructure2, k7Var);
                            }
                            obj4 = linkedHashMap.get(f21.a);
                            if (obj4 == null) {
                                obj4 = null;
                            }
                            list2 = (List) obj4;
                            if (list2 != null) {
                                lg1.c(viewStructure, yi0.o(list2, "\n"));
                            }
                            obj5 = linkedHashMap.get(f21.q);
                            if (obj5 == null) {
                                obj5 = null;
                            }
                            kb1VarH = wi0.H(x11Var);
                            if (kb1VarH != null) {
                                jb1 jb1Var2 = kb1VarH.a;
                                float fC2 = xb1.c(jb1Var2.b.a.b);
                                rn rnVar2 = jb1Var2.g;
                                lg1.f(viewStructure, rnVar2.p() * rnVar2.getDensity() * fC2, 0, 0, 0);
                            }
                            b21VarJ = b21Var.j();
                            vv0VarQ = vv0.e;
                            if (b21VarJ != null) {
                                if (un0VarC.B0().p) {
                                }
                                if (un0Var != null) {
                                    vv0VarQ = g60.S(b21VarJ.a, 8).q(un0Var, true);
                                }
                            }
                            lg1.d(viewStructure, (int) vv0VarQ.a, (int) vv0VarQ.b, 0, 0, (int) vv0VarQ.c(), (int) vv0VarQ.b());
                            obj7 = mg1Var;
                        }
                    }
                }
            }
            if (obj7 != null) {
                nl0 nl0Var = this.h;
                if (nl0Var.c(i3)) {
                    int iHashCode = Integer.hashCode(i3) * (-862048943);
                    int i4 = iHashCode ^ (iHashCode << 16);
                    int i5 = i4 & 127;
                    int i6 = nl0Var.c;
                    int i7 = (i4 >>> 7) & i6;
                    int i8 = 0;
                    loop0: while (true) {
                        long[] jArr = nl0Var.a;
                        int i9 = i7 >> 3;
                        int i10 = (i7 & 7) << 3;
                        long j2 = (((-i10) >> 63) & (jArr[i9 + i2] << (64 - i10))) | (jArr[i9] >>> i10);
                        long j3 = (((long) i5) * 72340172838076673L) ^ j2;
                        for (long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                            iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i7) & i6;
                            if (nl0Var.b[iNumberOfTrailingZeros] == i3) {
                                break loop0;
                            }
                        }
                        if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                            iNumberOfTrailingZeros = -1;
                            break;
                        } else {
                            i8 += 8;
                            i7 = (i7 + i8) & i6;
                            i2 = 1;
                        }
                    }
                    if (iNumberOfTrailingZeros >= 0) {
                        nl0Var.f(iNumberOfTrailingZeros);
                    }
                } else {
                    this.g.h(i3, obj7);
                }
            }
            List listH = b21.h(b21Var, true, 4);
            int size = listH.size();
            for (int i11 = 0; i11 < size; i11++) {
                o((b21) listH.get(i11));
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.n.removeCallbacks(this.t);
        this.f = null;
    }

    public final void p(b21 b21Var) {
        if (g()) {
            int i = b21Var.g;
            ml0 ml0Var = this.g;
            if (ml0Var.c(i)) {
                ml0Var.g(i);
            } else {
                this.h.a(i);
            }
            List listH = b21.h(b21Var, true, 4);
            int size = listH.size();
            for (int i2 = 0; i2 < size; i2++) {
                p((b21) listH.get(i2));
            }
        }
    }
}
