package defpackage;

import android.os.Trace;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class sj {
    public int A;
    public boolean B;
    public final rj C;
    public final d71 D;
    public boolean E;
    public e51 F;
    public f51 G;
    public h51 H;
    public boolean I;
    public zr0 J;
    public je K;
    public final oj L;
    public j2 M;
    public ju N;
    public boolean O;
    public int P;
    public final p7 a;
    public final vj b;
    public final f51 c;
    public final dm0 d;
    public final je e;
    public final je f;
    public final yj g;
    public vr0 i;
    public int j;
    public int k;
    public int l;
    public int[] n;
    public kl0 o;
    public boolean p;
    public boolean q;
    public d1 u;
    public boolean v;
    public boolean x;
    public int z;
    public final d71 h = new d71();
    public final a60 m = new a60();
    public final ArrayList r = new ArrayList();
    public final a60 s = new a60();
    public zr0 t = yr0.g;
    public final a60 w = new a60();
    public int y = -1;

    public sj(p7 p7Var, vj vjVar, f51 f51Var, dm0 dm0Var, je jeVar, je jeVar2, yj yjVar) {
        this.a = p7Var;
        this.b = vjVar;
        this.c = f51Var;
        this.d = dm0Var;
        this.e = jeVar;
        this.f = jeVar2;
        this.g = yjVar;
        this.B = vjVar.e() || vjVar.c();
        this.C = new rj(0, this);
        this.D = new d71();
        e51 e51VarC = f51Var.c();
        e51VarC.c();
        this.F = e51VarC;
        f51 f51Var2 = new f51();
        if (vjVar.e()) {
            f51Var2.b();
        }
        if (vjVar.c()) {
            f51Var2.m = new ml0();
        }
        this.G = f51Var2;
        h51 h51VarD = f51Var2.d();
        h51VarD.e(true);
        this.H = h51VarD;
        this.L = new oj(this, jeVar);
        e51 e51VarC2 = this.G.c();
        try {
            j2 j2VarA = e51VarC2.a(0);
            e51VarC2.c();
            this.M = j2VarA;
            this.N = new ju();
        } catch (Throwable th) {
            e51VarC2.c();
            throw th;
        }
    }

    public static final int M(sj sjVar, int i, boolean z, int i2) {
        e51 e51Var = sjVar.F;
        int[] iArr = e51Var.b;
        int i3 = i * 5;
        if (!((iArr[i3 + 1] & 134217728) != 0)) {
            if (!wk0.c(i, iArr)) {
                if (wk0.i(i, iArr)) {
                    return 1;
                }
                return wk0.k(i, iArr);
            }
            int i4 = iArr[i3 + 3] + i;
            int iM = 0;
            for (int i5 = i + 1; i5 < i4; i5 += iArr[(i5 * 5) + 3]) {
                boolean zI = wk0.i(i5, iArr);
                oj ojVar = sjVar.L;
                if (zI) {
                    ojVar.c();
                    Object objI = e51Var.i(i5);
                    ojVar.c();
                    ojVar.h.d.add(objI);
                }
                iM += M(sjVar, i5, zI || z, zI ? 0 : i2 + iM);
                if (zI) {
                    ojVar.c();
                    ojVar.a();
                }
            }
            if (wk0.i(i, iArr)) {
                return 1;
            }
            return iM;
        }
        int i6 = iArr[i3];
        Object objJ = e51Var.j(i, iArr);
        if (i6 != 206 || !g60.p(objJ, hm.f)) {
            if (wk0.i(i, iArr)) {
                return 1;
            }
            return wk0.k(i, iArr);
        }
        Object objG = e51Var.g(i, 0);
        pj pjVar = objG instanceof pj ? (pj) objG : null;
        if (pjVar != null) {
            for (sj sjVar2 : pjVar.d.e) {
                oj ojVar2 = sjVar2.L;
                f51 f51Var = sjVar2.c;
                if (f51Var.e > 0 && wk0.c(0, f51Var.d)) {
                    je jeVar = new je();
                    sjVar2.K = jeVar;
                    e51 e51VarC = f51Var.c();
                    try {
                        sjVar2.F = e51VarC;
                        je jeVar2 = ojVar2.b;
                        try {
                            ojVar2.b = jeVar;
                            sjVar2.L(0);
                            ojVar2.b();
                            if (ojVar2.c) {
                                je jeVar3 = ojVar2.b;
                                jeVar3.getClass();
                                jeVar3.a.u(dq0.c);
                                if (ojVar2.c) {
                                    ojVar2.d(false);
                                    ojVar2.d(false);
                                    je jeVar4 = ojVar2.b;
                                    jeVar4.getClass();
                                    jeVar4.a.u(pp0.c);
                                    ojVar2.c = false;
                                }
                            }
                            ojVar2.b = jeVar2;
                            e51VarC.c();
                        } catch (Throwable th) {
                            ojVar2.b = jeVar2;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        e51VarC.c();
                        throw th2;
                    }
                }
                sjVar.b.l(sjVar2.g);
            }
        }
        return wk0.k(i, iArr);
    }

    public final boolean A() {
        return this.O;
    }

    public final boolean B() {
        iv0 iv0VarY;
        return (this.O || this.x || this.v || (iv0VarY = y()) == null || (iv0VarY.a & 8) != 0) ? false : true;
    }

    public final void C(ArrayList arrayList) {
        je jeVar = this.f;
        oj ojVar = this.L;
        je jeVar2 = ojVar.b;
        try {
            ojVar.b = jeVar;
            jeVar.a.u(bq0.c);
            if (arrayList.size() > 0) {
                er0 er0Var = (er0) arrayList.get(0);
                el0 el0Var = (el0) er0Var.d;
                el0Var.getClass();
                throw null;
            }
            je jeVar3 = ojVar.b;
            jeVar3.getClass();
            jeVar3.a.u(qp0.c);
            ojVar.f = 0;
            ojVar.b = jeVar2;
        } catch (Throwable th) {
            ojVar.b = jeVar2;
            throw th;
        }
    }

    public final Object D() {
        boolean z = this.O;
        w4 w4Var = nj.a;
        if (!z) {
            Object objH = this.F.h();
            return (!this.x || (objH instanceof pj)) ? objH : w4Var;
        }
        if (!this.q) {
            return w4Var;
        }
        hm.v("A call to createNode(), emitNode() or useNode() expected");
        throw null;
    }

    public final int E(int i) {
        int iL = wk0.l(i, this.F.b) + 1;
        int i2 = 0;
        while (iL < i) {
            if (!wk0.g(iL, this.F.b)) {
                i2++;
            }
            iL += wk0.e(iL, this.F.b);
        }
        return i2;
    }

    public final boolean F(d1 d1Var) {
        kq0 kq0Var = this.e.a;
        if (!kq0Var.r()) {
            hm.v("Expected applyChanges() to have been called");
            throw null;
        }
        if (((am0) d1Var.e).e <= 0 && this.r.isEmpty()) {
            return false;
        }
        n(d1Var, null);
        return kq0Var.s();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003a  */
    /* JADX WARN: Code duplicated, block: B:59:0x012c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0163  */
    /* JADX WARN: Code duplicated, block: B:67:0x0165  */
    /* JADX WARN: Code duplicated, block: B:70:0x016a  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:71:0x0178
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void G() {
        /*
            Method dump skipped, instruction units count: 775
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sj.G():void");
    }

    public final void H() {
        L(this.F.g);
        oj ojVar = this.L;
        ojVar.d(false);
        sj sjVar = ojVar.a;
        e51 e51Var = sjVar.F;
        if (e51Var.c > 0) {
            int i = e51Var.i;
            a60 a60Var = ojVar.d;
            int i2 = a60Var.b;
            if ((i2 > 0 ? a60Var.a[i2 - 1] : -2) != i) {
                if (!ojVar.c && ojVar.e) {
                    ojVar.d(false);
                    je jeVar = ojVar.b;
                    jeVar.getClass();
                    jeVar.a.u(sp0.c);
                    ojVar.c = true;
                }
                if (i > 0) {
                    j2 j2VarA = e51Var.a(i);
                    a60Var.b(i);
                    ojVar.d(false);
                    je jeVar2 = ojVar.b;
                    jeVar2.getClass();
                    rp0 rp0Var = rp0.c;
                    kq0 kq0Var = jeVar2.a;
                    kq0Var.v(rp0Var);
                    wk0.J(kq0Var, 0, j2VarA);
                    int i3 = kq0Var.g;
                    int i4 = rp0Var.a;
                    int iO = kq0.o(kq0Var, i4);
                    int i5 = rp0Var.b;
                    if (i3 != iO || kq0Var.h != kq0.o(kq0Var, i5)) {
                        StringBuilder sb = new StringBuilder();
                        int i6 = 0;
                        for (int i7 = 0; i7 < i4; i7++) {
                            if (((1 << i7) & kq0Var.g) != 0) {
                                if (i6 > 0) {
                                    sb.append(", ");
                                }
                                sb.append(rp0Var.b(i7));
                                i6++;
                            }
                        }
                        String string = sb.toString();
                        StringBuilder sbQ = z1.q(string, "StringBuilder().apply(builderAction).toString()");
                        int i8 = 0;
                        for (int i9 = 0; i9 < i5; i9++) {
                            if (((1 << i9) & kq0Var.h) != 0) {
                                if (i6 > 0) {
                                    sbQ.append(", ");
                                }
                                sbQ.append(rp0Var.c(i9));
                                i8++;
                            }
                        }
                        String string2 = sbQ.toString();
                        g60.u(string2, "StringBuilder().apply(builderAction).toString()");
                        StringBuilder sb2 = new StringBuilder("Error while pushing ");
                        sb2.append(rp0Var);
                        sb2.append(". Not all arguments were provided. Missing ");
                        z1.w(sb2, i6, " int arguments (", string, ") and ");
                        z1.y(sb2, i8, " object arguments (", string2, ").");
                        throw null;
                    }
                    ojVar.c = true;
                }
            }
        }
        je jeVar3 = ojVar.b;
        jeVar3.getClass();
        jeVar3.a.u(zp0.c);
        int i10 = ojVar.f;
        e51 e51Var2 = sjVar.F;
        ojVar.f = e51Var2.b[(e51Var2.g * 5) + 3] + i10;
    }

    public final void I(zr0 zr0Var) {
        d1 d1Var = this.u;
        if (d1Var == null) {
            d1Var = new d1(11);
            this.u = d1Var;
        }
        ((SparseArray) d1Var.e).put(this.F.g, zr0Var);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0004  */
    public final void J(int i, int i2, int i3) {
        int[] iArr;
        e51 e51Var = this.F;
        if (i == i2) {
            i3 = i;
        } else if (i != i3 && i2 != i3) {
            int[] iArr2 = e51Var.b;
            int i4 = iArr2[(i * 5) + 2];
            if (i4 == i2) {
                i3 = i2;
            } else {
                int i5 = iArr2[(i2 * 5) + 2];
                if (i5 == i) {
                    i3 = i;
                } else if (i4 == i5) {
                    i3 = i4;
                } else {
                    int iL = i;
                    int i6 = 0;
                    while (true) {
                        iArr = e51Var.b;
                        if (iL <= 0 || iL == i3) {
                            break;
                        }
                        iL = wk0.l(iL, iArr);
                        i6++;
                    }
                    int iL2 = i2;
                    int i7 = 0;
                    while (iL2 > 0 && iL2 != i3) {
                        iL2 = wk0.l(iL2, iArr);
                        i7++;
                    }
                    int i8 = i6 - i7;
                    int i9 = i;
                    for (int i10 = 0; i10 < i8; i10++) {
                        i9 = iArr2[(i9 * 5) + 2];
                    }
                    int i11 = i7 - i6;
                    int i12 = i2;
                    for (int i13 = 0; i13 < i11; i13++) {
                        i12 = iArr2[(i12 * 5) + 2];
                    }
                    i3 = i9;
                    for (int i14 = i12; i3 != i14; i14 = iArr2[(i14 * 5) + 2]) {
                        i3 = iArr2[(i3 * 5) + 2];
                    }
                }
            }
        }
        while (i > 0 && i != i3) {
            if (wk0.i(i, e51Var.b)) {
                this.L.a();
            }
            i = e51Var.b[(i * 5) + 2];
        }
        o(i2, i3);
    }

    public final Object K() {
        boolean z = this.O;
        w4 w4Var = nj.a;
        if (z) {
            if (!this.q) {
                return w4Var;
            }
            hm.v("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        Object objH = this.F.h();
        if (!this.x || (objH instanceof pj)) {
            return objH instanceof gw0 ? ((gw0) objH).a : objH;
        }
        return w4Var;
    }

    public final void L(int i) {
        M(this, i, false, 0);
        this.L.c();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0090  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00da  */
    public final void N() {
        int iRotateLeft;
        int iHashCode;
        int iHashCode2;
        if (this.r.isEmpty()) {
            this.k = this.F.l() + this.k;
            return;
        }
        e51 e51Var = this.F;
        int iF = e51Var.f();
        int i = e51Var.g;
        int i2 = e51Var.h;
        int[] iArr = e51Var.b;
        Object objJ = i < i2 ? e51Var.j(i, iArr) : null;
        Object objE = e51Var.e();
        int i3 = this.l;
        w4 w4Var = nj.a;
        if (objJ == null) {
            if (objE == null || iF != 207 || objE.equals(w4Var)) {
                iRotateLeft = Integer.rotateLeft(Integer.rotateLeft(this.P, 3) ^ iF, 3) ^ i3;
            } else {
                this.P = Integer.rotateLeft(objE.hashCode() ^ Integer.rotateLeft(this.P, 3), 3) ^ i3;
            }
            T(null, wk0.i(e51Var.g, iArr));
            G();
            e51Var.d();
            if (objJ != null) {
                if (objJ instanceof Enum) {
                    iHashCode = ((Enum) objJ).ordinal();
                } else {
                    iHashCode = objJ.hashCode();
                }
                iHashCode2 = Integer.hashCode(iHashCode) ^ Integer.rotateRight(this.P, 3);
            } else {
                if (objE == null && iF == 207 && !objE.equals(w4Var)) {
                    this.P = Integer.rotateRight(Integer.hashCode(objE.hashCode()) ^ Integer.rotateRight(this.P ^ i3, 3), 3);
                    return;
                }
                iHashCode2 = Integer.rotateRight(this.P ^ i3, 3) ^ Integer.hashCode(iF);
            }
            this.P = Integer.rotateRight(iHashCode2, 3);
        }
        iRotateLeft = Integer.rotateLeft((objJ instanceof Enum ? ((Enum) objJ).ordinal() : objJ.hashCode()) ^ Integer.rotateLeft(this.P, 3), 3);
        this.P = iRotateLeft;
        T(null, wk0.i(e51Var.g, iArr));
        G();
        e51Var.d();
        if (objJ != null) {
            if (objE == null) {
            }
            iHashCode2 = Integer.rotateRight(this.P ^ i3, 3) ^ Integer.hashCode(iF);
        } else {
            if (objJ instanceof Enum) {
                iHashCode = ((Enum) objJ).ordinal();
            } else {
                iHashCode = objJ.hashCode();
            }
            iHashCode2 = Integer.hashCode(iHashCode) ^ Integer.rotateRight(this.P, 3);
        }
        this.P = Integer.rotateRight(iHashCode2, 3);
    }

    public final void O() {
        e51 e51Var = this.F;
        int i = e51Var.i;
        this.k = i >= 0 ? wk0.k(i, e51Var.b) : 0;
        this.F.m();
    }

    public final void P() {
        if (this.k != 0) {
            hm.v("No nodes can be emitted before calling skipAndEndGroup");
            throw null;
        }
        iv0 iv0VarY = y();
        if (iv0VarY != null) {
            iv0VarY.a |= 16;
        }
        if (this.r.isEmpty()) {
            O();
        } else {
            G();
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0204 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x0206 A[LOOP:1: B:108:0x01c1->B:123:0x0206, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:216:0x0421  */
    /* JADX WARN: Code duplicated, block: B:219:0x043d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    /* JADX WARN: Code duplicated, block: B:220:0x0442 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:221:0x0444 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:222:0x0446  */
    /* JADX WARN: Code duplicated, block: B:224:0x044c  */
    /* JADX WARN: Code duplicated, block: B:226:0x044f  */
    /* JADX WARN: Code duplicated, block: B:230:0x0480  */
    /* JADX WARN: Code duplicated, block: B:231:0x0482  */
    /* JADX WARN: Code duplicated, block: B:233:0x0488 A[PHI: r0
  0x0488: PHI (r0v1 sj) = (r0v0 sj), (r0v3 sj) binds: [B:74:0x0136, B:213:0x0409] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:242:0x027a A[EDGE_INSN: B:242:0x027a->B:152:0x027a BREAK  A[LOOP:1: B:108:0x01c1->B:123:0x0206], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:25:0x006d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0074  */
    /* JADX WARN: Code duplicated, block: B:30:0x0081  */
    /* JADX WARN: Code duplicated, block: B:31:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    /* JADX WARN: Code duplicated, block: B:35:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0090  */
    /* JADX WARN: Code duplicated, block: B:40:0x0098  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:67:0x0103  */
    /* JADX WARN: Code duplicated, block: B:69:0x0115  */
    /* JADX WARN: Code duplicated, block: B:70:0x0117  */
    /* JADX WARN: Code duplicated, block: B:75:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x013a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0144  */
    /* JADX WARN: Code duplicated, block: B:80:0x0158  */
    /* JADX WARN: Code duplicated, block: B:89:0x0177  */
    /* JADX WARN: Code duplicated, block: B:91:0x0181  */
    public final void Q(Object obj, int i, Object obj2, int i2) {
        int iRotateLeft;
        boolean z;
        boolean z2;
        vr0 vr0Var;
        vr0 vr0Var2;
        Object objValueOf;
        am0 am0Var;
        Object objE;
        Object objRemove;
        ArrayList arrayList;
        ml0 ml0Var;
        int i3;
        h51 h51Var;
        int i4;
        int i5;
        int i6;
        int i7;
        e51 e51Var;
        ArrayList arrayList2;
        int i8;
        int[] iArr;
        int iK;
        h51 h51Var2;
        int i9;
        vr0 vr0Var3;
        sj sjVar = this;
        Object obj3 = obj;
        if (sjVar.q) {
            hm.v("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        int i10 = sjVar.l;
        w4 w4Var = nj.a;
        if (obj3 == null) {
            if (obj2 == null || i != 207 || obj2.equals(w4Var)) {
                iRotateLeft = i10 ^ Integer.rotateLeft(Integer.rotateLeft(sjVar.P, 3) ^ i, 3);
            } else {
                sjVar.P = i10 ^ Integer.rotateLeft(obj2.hashCode() ^ Integer.rotateLeft(sjVar.P, 3), 3);
            }
            if (obj3 == null) {
                sjVar.l++;
            }
            if (i2 != 0) {
                z = true;
            } else {
                z = false;
            }
            if (sjVar.O) {
                sjVar.F.k++;
                h51Var2 = sjVar.H;
                i9 = h51Var2.t;
                if (z) {
                    h51Var2.I(i, w4Var, w4Var, true);
                } else if (obj2 != null) {
                    if (obj3 == null) {
                        obj3 = w4Var;
                    }
                    h51Var2.I(i, obj3, obj2, false);
                } else {
                    if (obj3 == null) {
                        obj3 = w4Var;
                    }
                    h51Var2.I(i, obj3, w4Var, false);
                }
                vr0Var3 = sjVar.i;
                if (vr0Var3 != null) {
                    int i11 = (-2) - i9;
                    o70 o70Var = new o70(-1, i, i11, -1);
                    vr0Var3.e.h(i11, new m30(-1, sjVar.j - vr0Var3.b, 0));
                    vr0Var3.d.add(o70Var);
                }
                sjVar.v(z, null);
                return;
            }
            if (i2 != 1 && sjVar.x) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (sjVar.i == null) {
                int iF = sjVar.F.f();
                if (z2 && iF == i) {
                    e51 e51Var2 = sjVar.F;
                    int i12 = e51Var2.g;
                    if (g60.p(obj3, i12 < e51Var2.h ? e51Var2.j(i12, e51Var2.b) : null)) {
                        sjVar.T(obj2, z);
                    } else {
                        e51Var = sjVar.F;
                        e51Var.getClass();
                        arrayList2 = new ArrayList();
                        if (e51Var.k <= 0) {
                            i8 = e51Var.g;
                            while (i8 < e51Var.h) {
                                int i13 = i8 * 5;
                                iArr = e51Var.b;
                                int i14 = iArr[i13];
                                Object objJ = e51Var.j(i8, iArr);
                                if (wk0.i(i8, iArr)) {
                                    iK = 1;
                                } else {
                                    iK = wk0.k(i8, iArr);
                                }
                                arrayList2.add(new o70(objJ, i14, i8, iK));
                                i8 += iArr[i13 + 3];
                            }
                        }
                        sjVar.i = new vr0(sjVar.j, arrayList2);
                    }
                } else {
                    e51Var = sjVar.F;
                    e51Var.getClass();
                    arrayList2 = new ArrayList();
                    if (e51Var.k <= 0) {
                        i8 = e51Var.g;
                        while (i8 < e51Var.h) {
                            int i15 = i8 * 5;
                            iArr = e51Var.b;
                            int i16 = iArr[i15];
                            Object objJ2 = e51Var.j(i8, iArr);
                            if (wk0.i(i8, iArr)) {
                                iK = 1;
                            } else {
                                iK = wk0.k(i8, iArr);
                            }
                            arrayList2.add(new o70(objJ2, i16, i8, iK));
                            i8 += iArr[i15 + 3];
                        }
                    }
                    sjVar.i = new vr0(sjVar.j, arrayList2);
                }
            }
            vr0Var = sjVar.i;
            if (vr0Var == null) {
                vr0Var2 = null;
            } else {
                if (obj3 != null) {
                    objValueOf = new b70(Integer.valueOf(i), obj3);
                } else {
                    objValueOf = Integer.valueOf(i);
                }
                am0Var = ((bm0) vr0Var.f.getValue()).a;
                objE = am0Var.e(objValueOf);
                if (objE != null) {
                    if ((objE instanceof List) || ((objE instanceof e70) && !(objE instanceof g70))) {
                        am0Var.g(objValueOf);
                        objRemove = objE;
                    } else {
                        List listS = od1.s(objE);
                        objRemove = listS.remove(0);
                        if (listS.isEmpty()) {
                            am0Var.g(objValueOf);
                        }
                    }
                    g60.t(objRemove, "null cannot be cast to non-null type V of androidx.compose.runtime.MutableScatterMultiMap.pop_impl$lambda$1");
                } else {
                    objRemove = null;
                }
                o70 o70Var2 = (o70) objRemove;
                arrayList = vr0Var.d;
                ml0Var = vr0Var.e;
                i3 = vr0Var.b;
                if (!z2 || o70Var2 == null) {
                    sjVar.F.k++;
                    sjVar.O = true;
                    sjVar.J = null;
                    if (sjVar.H.w) {
                        h51 h51VarD = sjVar.G.d();
                        sjVar.H = h51VarD;
                        h51VarD.D();
                        sjVar.I = false;
                        sjVar.J = null;
                    }
                    sjVar.H.d();
                    h51Var = sjVar.H;
                    int i17 = h51Var.t;
                    if (z) {
                        h51Var.I(i, w4Var, w4Var, true);
                    } else if (obj2 != null) {
                        if (obj3 == null) {
                            obj3 = w4Var;
                        }
                        h51Var.I(i, obj3, obj2, false);
                    } else {
                        if (obj3 == null) {
                            obj3 = w4Var;
                        }
                        h51Var.I(i, obj3, w4Var, false);
                    }
                    sjVar.M = sjVar.H.b(i17);
                    int i18 = (-2) - i17;
                    o70 o70Var3 = new o70(-1, i, i18, -1);
                    ml0Var.h(i18, new m30(-1, sjVar.j - i3, 0));
                    arrayList.add(o70Var3);
                    ArrayList arrayList3 = new ArrayList();
                    if (z) {
                        i4 = 0;
                    } else {
                        i4 = sjVar.j;
                    }
                    vr0Var2 = new vr0(i4, arrayList3);
                } else {
                    arrayList.add(o70Var2);
                    int i19 = o70Var2.c;
                    m30 m30Var = (m30) ml0Var.e(i19);
                    sjVar.j = (m30Var != null ? m30Var.b : -1) + i3;
                    m30 m30Var2 = (m30) ml0Var.e(i19);
                    int i20 = m30Var2 != null ? m30Var2.a : -1;
                    int i21 = vr0Var.c;
                    int i22 = i20 - i21;
                    char c = 7;
                    int i23 = 8;
                    if (i20 <= i21) {
                        i5 = i22;
                        if (i21 > i20) {
                            Object[] objArr = ml0Var.c;
                            long[] jArr = ml0Var.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i24 = 0;
                                while (true) {
                                    long j = jArr[i24];
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i25 = 8 - ((~(i24 - length)) >>> 31);
                                        int i26 = 0;
                                        while (i26 < i25) {
                                            if ((j & 255) < 128) {
                                                m30 m30Var3 = (m30) objArr[(i24 << 3) + i26];
                                                int i27 = m30Var3.a;
                                                if (i27 == i20) {
                                                    m30Var3.a = i21;
                                                } else if (i20 + 1 <= i27 && i27 < i21) {
                                                    m30Var3.a = i27 - 1;
                                                }
                                                i7 = 8;
                                            } else {
                                                i7 = i23;
                                            }
                                            j >>= i7;
                                            i26++;
                                            i23 = i7;
                                        }
                                        i6 = i23;
                                        if (i25 != i6) {
                                            break;
                                        }
                                    } else {
                                        i6 = i23;
                                    }
                                    if (i24 == length) {
                                        break;
                                    }
                                    i24++;
                                    i23 = i6;
                                }
                            }
                        }
                    } else {
                        Object[] objArr2 = ml0Var.c;
                        long[] jArr2 = ml0Var.a;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i28 = 0;
                            while (true) {
                                long j2 = jArr2[i28];
                                i5 = i22;
                                if ((((~j2) << c) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i29 = 8 - ((~(i28 - length2)) >>> 31);
                                    for (int i30 = 0; i30 < i29; i30++) {
                                        if ((j2 & 255) < 128) {
                                            m30 m30Var4 = (m30) objArr2[(i28 << 3) + i30];
                                            int i31 = m30Var4.a;
                                            if (i31 == i20) {
                                                m30Var4.a = i21;
                                            } else if (i21 <= i31 && i31 < i20) {
                                                m30Var4.a = i31 + 1;
                                            }
                                        }
                                        j2 >>= 8;
                                    }
                                    if (i29 != 8) {
                                        break;
                                    }
                                    if (i28 != length2) {
                                        break;
                                    }
                                    i28++;
                                    i22 = i5;
                                    c = 7;
                                } else if (i28 != length2) {
                                    break;
                                    break;
                                } else {
                                    i28++;
                                    i22 = i5;
                                    c = 7;
                                }
                            }
                        } else {
                            i5 = i22;
                        }
                    }
                    oj ojVar = sjVar.L;
                    int i32 = ojVar.f;
                    sj sjVar2 = ojVar.a;
                    ojVar.f = (i19 - sjVar2.F.g) + i32;
                    sjVar.F.k(i19);
                    if (i5 > 0) {
                        ojVar.d(false);
                        e51 e51Var3 = sjVar2.F;
                        if (e51Var3.c > 0) {
                            int i33 = e51Var3.i;
                            a60 a60Var = ojVar.d;
                            int i34 = a60Var.b;
                            if ((i34 > 0 ? a60Var.a[i34 - 1] : -2) != i33) {
                                if (!ojVar.c && ojVar.e) {
                                    ojVar.d(false);
                                    je jeVar = ojVar.b;
                                    jeVar.getClass();
                                    jeVar.a.u(sp0.c);
                                    ojVar.c = true;
                                }
                                if (i33 > 0) {
                                    j2 j2VarA = e51Var3.a(i33);
                                    a60Var.b(i33);
                                    ojVar.d(false);
                                    je jeVar2 = ojVar.b;
                                    jeVar2.getClass();
                                    rp0 rp0Var = rp0.c;
                                    kq0 kq0Var = jeVar2.a;
                                    kq0Var.v(rp0Var);
                                    wk0.J(kq0Var, 0, j2VarA);
                                    int i35 = kq0Var.g;
                                    int i36 = rp0Var.a;
                                    int iO = kq0.o(kq0Var, i36);
                                    int i37 = rp0Var.b;
                                    if (i35 != iO || kq0Var.h != kq0.o(kq0Var, i37)) {
                                        int i38 = 1;
                                        StringBuilder sb = new StringBuilder();
                                        int i39 = 0;
                                        int i40 = 0;
                                        while (i39 < i36) {
                                            if (((i38 << i39) & kq0Var.g) != 0) {
                                                if (i40 > 0) {
                                                    sb.append(", ");
                                                }
                                                sb.append(rp0Var.b(i39));
                                                i40++;
                                            }
                                            i39++;
                                            i38 = 1;
                                        }
                                        String string = sb.toString();
                                        StringBuilder sbQ = z1.q(string, "StringBuilder().apply(builderAction).toString()");
                                        int i41 = 0;
                                        int i42 = 0;
                                        while (i41 < i37) {
                                            int i43 = i37;
                                            if (((1 << i41) & kq0Var.h) != 0) {
                                                if (i40 > 0) {
                                                    sbQ.append(", ");
                                                }
                                                sbQ.append(rp0Var.c(i41));
                                                i42++;
                                            }
                                            i41++;
                                            i37 = i43;
                                        }
                                        String string2 = sbQ.toString();
                                        g60.u(string2, "StringBuilder().apply(builderAction).toString()");
                                        StringBuilder sb2 = new StringBuilder("Error while pushing ");
                                        sb2.append(rp0Var);
                                        sb2.append(". Not all arguments were provided. Missing ");
                                        z1.w(sb2, i40, " int arguments (", string, ") and ");
                                        z1.y(sb2, i42, " object arguments (", string2, ").");
                                        throw null;
                                    }
                                    ojVar.c = true;
                                }
                            }
                        }
                        je jeVar3 = ojVar.b;
                        jeVar3.getClass();
                        wp0 wp0Var = wp0.c;
                        kq0 kq0Var2 = jeVar3.a;
                        kq0Var2.v(wp0Var);
                        wk0.I(kq0Var2, 0, i5);
                        int i44 = kq0Var2.g;
                        int i45 = wp0Var.a;
                        int iO2 = kq0.o(kq0Var2, i45);
                        int i46 = wp0Var.b;
                        if (i44 != iO2 || kq0Var2.h != kq0.o(kq0Var2, i46)) {
                            StringBuilder sb3 = new StringBuilder();
                            int i47 = 0;
                            for (int i48 = 0; i48 < i45; i48++) {
                                if (((1 << i48) & kq0Var2.g) != 0) {
                                    if (i47 > 0) {
                                        sb3.append(", ");
                                    }
                                    sb3.append(wp0Var.b(i48));
                                    i47++;
                                }
                            }
                            String string3 = sb3.toString();
                            StringBuilder sbQ2 = z1.q(string3, "StringBuilder().apply(builderAction).toString()");
                            int i49 = 0;
                            int i50 = 0;
                            while (i49 < i46) {
                                int i51 = i46;
                                if (((1 << i49) & kq0Var2.h) != 0) {
                                    if (i47 > 0) {
                                        sbQ2.append(", ");
                                    }
                                    sbQ2.append(wp0Var.c(i49));
                                    i50++;
                                }
                                i49++;
                                i46 = i51;
                            }
                            String string4 = sbQ2.toString();
                            g60.u(string4, "StringBuilder().apply(builderAction).toString()");
                            StringBuilder sb4 = new StringBuilder("Error while pushing ");
                            sb4.append(wp0Var);
                            sb4.append(". Not all arguments were provided. Missing ");
                            z1.w(sb4, i47, " int arguments (", string3, ") and ");
                            z1.y(sb4, i50, " object arguments (", string4, ").");
                            throw null;
                        }
                    }
                    sjVar = this;
                    sjVar.T(obj2, z);
                    vr0Var2 = null;
                }
            }
            sjVar.v(z, vr0Var2);
        }
        iRotateLeft = Integer.rotateLeft((obj3 instanceof Enum ? ((Enum) obj3).ordinal() : obj.hashCode()) ^ Integer.rotateLeft(sjVar.P, 3), 3);
        sjVar.P = iRotateLeft;
        if (obj3 == null) {
            sjVar.l++;
        }
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (sjVar.O) {
            sjVar.F.k++;
            h51Var2 = sjVar.H;
            i9 = h51Var2.t;
            if (z) {
                h51Var2.I(i, w4Var, w4Var, true);
            } else if (obj2 != null) {
                if (obj3 == null) {
                    obj3 = w4Var;
                }
                h51Var2.I(i, obj3, obj2, false);
            } else {
                if (obj3 == null) {
                    obj3 = w4Var;
                }
                h51Var2.I(i, obj3, w4Var, false);
            }
            vr0Var3 = sjVar.i;
            if (vr0Var3 != null) {
                int i110 = (-2) - i9;
                o70 o70Var4 = new o70(-1, i, i110, -1);
                vr0Var3.e.h(i110, new m30(-1, sjVar.j - vr0Var3.b, 0));
                vr0Var3.d.add(o70Var4);
            }
            sjVar.v(z, null);
            return;
        }
        if (i2 != 1) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (sjVar.i == null) {
            int iF2 = sjVar.F.f();
            if (z2) {
                e51Var = sjVar.F;
                e51Var.getClass();
                arrayList2 = new ArrayList();
                if (e51Var.k <= 0) {
                    i8 = e51Var.g;
                    while (i8 < e51Var.h) {
                        int i111 = i8 * 5;
                        iArr = e51Var.b;
                        int i112 = iArr[i111];
                        Object objJ3 = e51Var.j(i8, iArr);
                        if (wk0.i(i8, iArr)) {
                            iK = 1;
                        } else {
                            iK = wk0.k(i8, iArr);
                        }
                        arrayList2.add(new o70(objJ3, i112, i8, iK));
                        i8 += iArr[i111 + 3];
                    }
                }
                sjVar.i = new vr0(sjVar.j, arrayList2);
            } else {
                e51Var = sjVar.F;
                e51Var.getClass();
                arrayList2 = new ArrayList();
                if (e51Var.k <= 0) {
                    i8 = e51Var.g;
                    while (i8 < e51Var.h) {
                        int i113 = i8 * 5;
                        iArr = e51Var.b;
                        int i114 = iArr[i113];
                        Object objJ4 = e51Var.j(i8, iArr);
                        if (wk0.i(i8, iArr)) {
                            iK = 1;
                        } else {
                            iK = wk0.k(i8, iArr);
                        }
                        arrayList2.add(new o70(objJ4, i114, i8, iK));
                        i8 += iArr[i113 + 3];
                    }
                }
                sjVar.i = new vr0(sjVar.j, arrayList2);
            }
        }
        vr0Var = sjVar.i;
        if (vr0Var == null) {
            vr0Var2 = null;
        } else {
            if (obj3 != null) {
                objValueOf = new b70(Integer.valueOf(i), obj3);
            } else {
                objValueOf = Integer.valueOf(i);
            }
            am0Var = ((bm0) vr0Var.f.getValue()).a;
            objE = am0Var.e(objValueOf);
            if (objE != null) {
                if (objE instanceof List) {
                    am0Var.g(objValueOf);
                    objRemove = objE;
                } else {
                    am0Var.g(objValueOf);
                    objRemove = objE;
                }
                g60.t(objRemove, "null cannot be cast to non-null type V of androidx.compose.runtime.MutableScatterMultiMap.pop_impl$lambda$1");
            } else {
                objRemove = null;
            }
            o70 o70Var5 = (o70) objRemove;
            arrayList = vr0Var.d;
            ml0Var = vr0Var.e;
            i3 = vr0Var.b;
            if (z2) {
            }
            sjVar.F.k++;
            sjVar.O = true;
            sjVar.J = null;
            if (sjVar.H.w) {
                h51 h51VarD2 = sjVar.G.d();
                sjVar.H = h51VarD2;
                h51VarD2.D();
                sjVar.I = false;
                sjVar.J = null;
            }
            sjVar.H.d();
            h51Var = sjVar.H;
            int i115 = h51Var.t;
            if (z) {
                h51Var.I(i, w4Var, w4Var, true);
            } else if (obj2 != null) {
                if (obj3 == null) {
                    obj3 = w4Var;
                }
                h51Var.I(i, obj3, obj2, false);
            } else {
                if (obj3 == null) {
                    obj3 = w4Var;
                }
                h51Var.I(i, obj3, w4Var, false);
            }
            sjVar.M = sjVar.H.b(i115);
            int i116 = (-2) - i115;
            o70 o70Var6 = new o70(-1, i, i116, -1);
            ml0Var.h(i116, new m30(-1, sjVar.j - i3, 0));
            arrayList.add(o70Var6);
            ArrayList arrayList4 = new ArrayList();
            if (z) {
                i4 = 0;
            } else {
                i4 = sjVar.j;
            }
            vr0Var2 = new vr0(i4, arrayList4);
        }
        sjVar.v(z, vr0Var2);
    }

    public final void R() {
        Q(null, -127, null, 0);
    }

    public final void S(int i, jp0 jp0Var) {
        Q(jp0Var, i, null, 0);
    }

    public final void T(Object obj, boolean z) {
        if (z) {
            e51 e51Var = this.F;
            if (e51Var.k <= 0) {
                if (wk0.i(e51Var.g, e51Var.b)) {
                    e51Var.n();
                    return;
                } else {
                    k2.z("Expected a node group");
                    throw null;
                }
            }
            return;
        }
        if (obj != null && this.F.e() != obj) {
            oj ojVar = this.L;
            ojVar.getClass();
            ojVar.d(false);
            je jeVar = ojVar.b;
            jeVar.getClass();
            fq0 fq0Var = fq0.c;
            kq0 kq0Var = jeVar.a;
            kq0Var.v(fq0Var);
            wk0.J(kq0Var, 0, obj);
            int i = kq0Var.g;
            int i2 = fq0Var.a;
            int iO = kq0.o(kq0Var, i2);
            int i3 = fq0Var.b;
            if (i != iO || kq0Var.h != kq0.o(kq0Var, i3)) {
                StringBuilder sb = new StringBuilder();
                int i4 = 0;
                for (int i5 = 0; i5 < i2; i5++) {
                    if (((1 << i5) & kq0Var.g) != 0) {
                        if (i4 > 0) {
                            sb.append(", ");
                        }
                        sb.append(fq0Var.b(i5));
                        i4++;
                    }
                }
                String string = sb.toString();
                StringBuilder sbQ = z1.q(string, "StringBuilder().apply(builderAction).toString()");
                int i6 = 0;
                for (int i7 = 0; i7 < i3; i7++) {
                    if (((1 << i7) & kq0Var.h) != 0) {
                        if (i4 > 0) {
                            sbQ.append(", ");
                        }
                        sbQ.append(fq0Var.c(i7));
                        i6++;
                    }
                }
                String string2 = sbQ.toString();
                g60.u(string2, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb2 = new StringBuilder("Error while pushing ");
                sb2.append(fq0Var);
                sb2.append(". Not all arguments were provided. Missing ");
                z1.w(sb2, i4, " int arguments (", string, ") and ");
                z1.y(sb2, i6, " object arguments (", string2, ").");
                throw null;
            }
        }
        this.F.n();
    }

    public final void U(int i) {
        int i2;
        int i3;
        if (this.i != null) {
            Q(null, i, null, 0);
            return;
        }
        if (this.q) {
            hm.v("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        this.P = this.l ^ Integer.rotateLeft(Integer.rotateLeft(this.P, 3) ^ i, 3);
        this.l++;
        e51 e51Var = this.F;
        boolean z = this.O;
        w4 w4Var = nj.a;
        if (z) {
            e51Var.k++;
            this.H.I(i, w4Var, w4Var, false);
            v(false, null);
            return;
        }
        if (e51Var.f() == i && ((i3 = e51Var.g) >= e51Var.h || !wk0.g(i3, e51Var.b))) {
            e51Var.n();
            v(false, null);
            return;
        }
        if (e51Var.k <= 0 && (i2 = e51Var.g) != e51Var.h) {
            int i4 = this.j;
            H();
            this.L.e(i4, e51Var.l());
            hm.k(this.r, i2, e51Var.g);
        }
        e51Var.k++;
        this.O = true;
        this.J = null;
        if (this.H.w) {
            h51 h51VarD = this.G.d();
            this.H = h51VarD;
            h51VarD.D();
            this.I = false;
            this.J = null;
        }
        h51 h51Var = this.H;
        h51Var.d();
        int i5 = h51Var.t;
        h51Var.I(i, w4Var, w4Var, false);
        this.M = h51Var.b(i5);
        v(false, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0070  */
    public final sj V(int i) {
        iv0 iv0Var;
        U(i);
        boolean z = this.O;
        yj yjVar = this.g;
        d71 d71Var = this.D;
        if (z) {
            iv0 iv0Var2 = new iv0(yjVar);
            d71Var.d.add(iv0Var2);
            e0(iv0Var2);
            iv0Var2.e = this.A;
            iv0Var2.a &= -17;
        } else {
            ArrayList arrayList = this.r;
            int iH = hm.H(this.F.i, arrayList);
            n60 n60Var = iH >= 0 ? (n60) arrayList.remove(iH) : null;
            Object objH = this.F.h();
            if (g60.p(objH, nj.a)) {
                iv0Var = new iv0(yjVar);
                e0(iv0Var);
            } else {
                g60.t(objH, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                iv0Var = (iv0) objH;
            }
            if (n60Var == null) {
                int i2 = iv0Var.a;
                boolean z2 = (i2 & 64) != 0;
                if (z2) {
                    iv0Var.a = i2 & (-65);
                }
                if (z2) {
                    iv0Var.a |= 8;
                } else {
                    iv0Var.a &= -9;
                }
            } else {
                iv0Var.a |= 8;
            }
            d71Var.d.add(iv0Var);
            iv0Var.e = this.A;
            iv0Var.a &= -17;
        }
        return this;
    }

    public final void W(Object obj) {
        if (!this.O && this.F.f() == 207 && !g60.p(this.F.e(), obj) && this.y < 0) {
            this.y = this.F.g;
            this.x = true;
        }
        Q(null, 207, obj, 0);
    }

    public final void X() {
        Q(null, 125, null, 2);
        this.q = true;
    }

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
    public final void Y() {
        this.l = 0;
        f51 f51Var = this.c;
        this.F = f51Var.c();
        Q(null, 100, null, 0);
        vj vjVar = this.b;
        vjVar.m();
        this.t = vjVar.f();
        this.w.b(this.v ? 1 : 0);
        this.v = f(this.t);
        this.J = null;
        if (!this.p) {
            this.p = vjVar.d();
        }
        if (!this.B) {
            this.B = vjVar.e();
        }
        Set set = (Set) wi0.S(this.t, p50.a);
        if (set != null) {
            set.add(f51Var);
            vjVar.j(set);
        }
        Q(null, vjVar.g(), null, 0);
    }

    public final boolean Z(iv0 iv0Var, Object obj) {
        j2 j2Var = iv0Var.c;
        if (j2Var == null) {
            return false;
        }
        int iA = this.F.a.a(j2Var);
        if (!this.E || iA < this.F.g) {
            return false;
        }
        ArrayList arrayList = this.r;
        int iH = hm.H(iA, arrayList);
        if (iH < 0) {
            int i = -(iH + 1);
            if (!(obj instanceof xn)) {
                obj = null;
            }
            arrayList.add(i, new n60(iv0Var, iA, obj));
        } else {
            n60 n60Var = (n60) arrayList.get(iH);
            if (obj instanceof xn) {
                Object obj2 = n60Var.c;
                if (obj2 == null) {
                    n60Var.c = obj;
                } else if (obj2 instanceof em0) {
                    ((em0) obj2).a(obj);
                } else {
                    int i2 = b01.a;
                    em0 em0Var = new em0(2);
                    em0Var.b[em0Var.d(obj2)] = obj2;
                    em0Var.b[em0Var.d(obj)] = obj;
                    n60Var.c = em0Var;
                }
            } else {
                n60Var.c = null;
            }
        }
        return true;
    }

    public final void a() {
        i();
        this.h.d.clear();
        this.m.b = 0;
        this.s.b = 0;
        this.w.b = 0;
        this.u = null;
        ju juVar = this.N;
        juVar.b.p();
        juVar.a.p();
        this.P = 0;
        this.z = 0;
        this.q = false;
        this.O = false;
        this.x = false;
        this.E = false;
        this.y = -1;
        e51 e51Var = this.F;
        if (!e51Var.f) {
            e51Var.c();
        }
        if (this.H.w) {
            return;
        }
        w();
    }

    public final void a0(int i, int i2) {
        if (f0(i) != i2) {
            if (i < 0) {
                kl0 kl0Var = this.o;
                if (kl0Var == null) {
                    kl0Var = new kl0();
                    this.o = kl0Var;
                }
                kl0Var.g(i, i2);
                return;
            }
            int[] iArr = this.n;
            if (iArr == null) {
                int i3 = this.F.c;
                int[] iArr2 = new int[i3];
                Arrays.fill(iArr2, 0, i3, -1);
                this.n = iArr2;
                iArr = iArr2;
            }
            iArr[i] = i2;
        }
    }

    public final void b(Object obj, gx gxVar) {
        int i = 0;
        if (this.O) {
            ju juVar = this.N;
            juVar.getClass();
            gq0 gq0Var = gq0.c;
            kq0 kq0Var = juVar.a;
            kq0Var.v(gq0Var);
            wk0.J(kq0Var, 0, obj);
            g60.t(gxVar, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
            od1.u(2, gxVar);
            wk0.J(kq0Var, 1, gxVar);
            int i2 = kq0Var.g;
            int i3 = gq0Var.a;
            int iO = kq0.o(kq0Var, i3);
            int i4 = gq0Var.b;
            if (i2 == iO && kq0Var.h == kq0.o(kq0Var, i4)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i5 = 0;
            while (i5 < i3) {
                int i6 = i3;
                if (((1 << i5) & kq0Var.g) != 0) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(gq0Var.b(i5));
                    i++;
                }
                i5++;
                i3 = i6;
            }
            String string = sb.toString();
            StringBuilder sbQ = z1.q(string, "StringBuilder().apply(builderAction).toString()");
            int i7 = 0;
            int i8 = 0;
            while (i8 < i4) {
                int i9 = i4;
                if (((1 << i8) & kq0Var.h) != 0) {
                    if (i > 0) {
                        sbQ.append(", ");
                    }
                    sbQ.append(gq0Var.c(i8));
                    i7++;
                }
                i8++;
                i4 = i9;
            }
            String string2 = sbQ.toString();
            g60.u(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(gq0Var);
            sb2.append(". Not all arguments were provided. Missing ");
            z1.w(sb2, i, " int arguments (", string, ") and ");
            z1.y(sb2, i7, " object arguments (", string2, ").");
            throw null;
        }
        oj ojVar = this.L;
        ojVar.b();
        je jeVar = ojVar.b;
        jeVar.getClass();
        gq0 gq0Var2 = gq0.c;
        kq0 kq0Var2 = jeVar.a;
        kq0Var2.v(gq0Var2);
        int i10 = 0;
        wk0.J(kq0Var2, 0, obj);
        g60.t(gxVar, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        od1.u(2, gxVar);
        wk0.J(kq0Var2, 1, gxVar);
        int i11 = kq0Var2.g;
        int i12 = gq0Var2.a;
        int iO2 = kq0.o(kq0Var2, i12);
        int i13 = gq0Var2.b;
        if (i11 == iO2 && kq0Var2.h == kq0.o(kq0Var2, i13)) {
            return;
        }
        StringBuilder sb3 = new StringBuilder();
        for (int i14 = 0; i14 < i12; i14++) {
            if (((1 << i14) & kq0Var2.g) != 0) {
                if (i10 > 0) {
                    sb3.append(", ");
                }
                sb3.append(gq0Var2.b(i14));
                i10++;
            }
        }
        String string3 = sb3.toString();
        StringBuilder sbQ2 = z1.q(string3, "StringBuilder().apply(builderAction).toString()");
        int i15 = 0;
        int i16 = 0;
        while (i15 < i13) {
            int i17 = i13;
            if (((1 << i15) & kq0Var2.h) != 0) {
                if (i10 > 0) {
                    sbQ2.append(", ");
                }
                sbQ2.append(gq0Var2.c(i15));
                i16++;
            }
            i15++;
            i13 = i17;
        }
        String string4 = sbQ2.toString();
        g60.u(string4, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb4 = new StringBuilder("Error while pushing ");
        sb4.append(gq0Var2);
        sb4.append(". Not all arguments were provided. Missing ");
        z1.w(sb4, i10, " int arguments (", string3, ") and ");
        z1.y(sb4, i16, " object arguments (", string4, ").");
        throw null;
    }

    public final void b0(int i, int i2) {
        int iF0 = f0(i);
        if (iF0 != i2) {
            int i3 = i2 - iF0;
            d71 d71Var = this.h;
            int size = d71Var.d.size() - 1;
            while (i != -1) {
                int iF1 = f0(i) + i3;
                a0(i, iF1);
                for (int i4 = size; -1 < i4; i4--) {
                    vr0 vr0Var = (vr0) d71Var.d.get(i4);
                    if (vr0Var != null && vr0Var.a(i, iF1)) {
                        size = i4 - 1;
                        break;
                    }
                }
                if (i < 0) {
                    i = this.F.i;
                } else if (wk0.i(i, this.F.b)) {
                    return;
                } else {
                    i = wk0.l(i, this.F.b);
                }
            }
        }
    }

    public final boolean c(float f) {
        Object objD = D();
        if ((objD instanceof Float) && f == ((Number) objD).floatValue()) {
            return false;
        }
        e0(Float.valueOf(f));
        return true;
    }

    public final yr0 c0(zr0 zr0Var, yr0 yr0Var) {
        yr0 yr0Var2 = (yr0) zr0Var;
        yr0Var2.getClass();
        xr0 xr0Var = new xr0(yr0Var2);
        xr0Var.putAll(yr0Var);
        yr0 yr0VarA = xr0Var.a();
        S(204, hm.e);
        D();
        e0(yr0VarA);
        D();
        e0(yr0Var);
        p(false);
        return yr0VarA;
    }

    public final boolean d(int i) {
        Object objD = D();
        if ((objD instanceof Integer) && i == ((Number) objD).intValue()) {
            return false;
        }
        e0(Integer.valueOf(i));
        return true;
    }

    public final void d0(Object obj) {
        int i;
        e51 e51Var;
        int i2;
        h51 h51Var;
        if (obj instanceof fw0) {
            j2 j2VarA = null;
            if (this.O) {
                je jeVar = this.L.b;
                jeVar.getClass();
                yp0 yp0Var = yp0.c;
                kq0 kq0Var = jeVar.a;
                kq0Var.v(yp0Var);
                wk0.J(kq0Var, 0, (fw0) obj);
                int i3 = kq0Var.g;
                int i4 = yp0Var.a;
                int iO = kq0.o(kq0Var, i4);
                int i5 = yp0Var.b;
                if (i3 != iO || kq0Var.h != kq0.o(kq0Var, i5)) {
                    StringBuilder sb = new StringBuilder();
                    int i6 = 0;
                    for (int i7 = 0; i7 < i4; i7++) {
                        if (((1 << i7) & kq0Var.g) != 0) {
                            if (i6 > 0) {
                                sb.append(", ");
                            }
                            sb.append(yp0Var.b(i7));
                            i6++;
                        }
                    }
                    String string = sb.toString();
                    StringBuilder sbQ = z1.q(string, "StringBuilder().apply(builderAction).toString()");
                    int i8 = 0;
                    for (int i9 = 0; i9 < i5; i9++) {
                        if (((1 << i9) & kq0Var.h) != 0) {
                            if (i6 > 0) {
                                sbQ.append(", ");
                            }
                            sbQ.append(yp0Var.c(i9));
                            i8++;
                        }
                    }
                    String string2 = sbQ.toString();
                    g60.u(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb2 = new StringBuilder("Error while pushing ");
                    sb2.append(yp0Var);
                    sb2.append(". Not all arguments were provided. Missing ");
                    z1.w(sb2, i6, " int arguments (", string, ") and ");
                    z1.y(sb2, i8, " object arguments (", string2, ").");
                    throw null;
                }
            }
            this.d.add(obj);
            fw0 fw0Var = (fw0) obj;
            if (this.O) {
                h51 h51Var2 = this.H;
                int i10 = h51Var2.t;
                if (i10 > h51Var2.v + 1) {
                    int i11 = i10 - 1;
                    int iX = h51Var2.x(i11, h51Var2.b);
                    while (true) {
                        i2 = i11;
                        i11 = iX;
                        h51Var = this.H;
                        if (i11 == h51Var.v || i11 < 0) {
                            break;
                        } else {
                            iX = h51Var.x(i11, h51Var.b);
                        }
                    }
                    j2VarA = h51Var.b(i2);
                }
            } else {
                e51 e51Var2 = this.F;
                int i12 = e51Var2.g;
                if (i12 > e51Var2.i + 1) {
                    int i13 = i12 - 1;
                    int i14 = e51Var2.b[(i13 * 5) + 2];
                    while (true) {
                        i = i13;
                        i13 = i14;
                        e51Var = this.F;
                        if (i13 == e51Var.i || i13 < 0) {
                            break;
                        } else {
                            i14 = e51Var.b[(i13 * 5) + 2];
                        }
                    }
                    j2VarA = e51Var.a(i);
                }
            }
            gw0 gw0Var = new gw0();
            gw0Var.a = fw0Var;
            gw0Var.b = j2VarA;
            obj = gw0Var;
        }
        e0(obj);
    }

    public final boolean e(long j) {
        Object objD = D();
        if ((objD instanceof Long) && j == ((Number) objD).longValue()) {
            return false;
        }
        e0(Long.valueOf(j));
        return true;
    }

    public final void e0(Object obj) {
        int i;
        int i2;
        if (this.O) {
            h51 h51Var = this.H;
            if (h51Var.n <= 0 || h51Var.i == h51Var.k) {
                h51Var.y(obj);
                return;
            }
            ml0 ml0Var = h51Var.s;
            if (ml0Var == null) {
                ml0Var = new ml0();
            }
            h51Var.s = ml0Var;
            int i3 = h51Var.v;
            Object objE = ml0Var.e(i3);
            if (objE == null) {
                objE = new vl0();
                ml0Var.h(i3, objE);
            }
            ((vl0) objE).a(obj);
            return;
        }
        e51 e51Var = this.F;
        boolean z = e51Var.n;
        int i4 = 1;
        oj ojVar = this.L;
        if (!z) {
            j2 j2VarA = e51Var.a(e51Var.i);
            je jeVar = ojVar.b;
            jeVar.getClass();
            lp0 lp0Var = lp0.c;
            kq0 kq0Var = jeVar.a;
            kq0Var.v(lp0Var);
            int i5 = 0;
            wk0.J(kq0Var, 0, j2VarA);
            wk0.J(kq0Var, 1, obj);
            int i6 = kq0Var.g;
            int i7 = lp0Var.a;
            int iO = kq0.o(kq0Var, i7);
            int i8 = lp0Var.b;
            if (i6 == iO && kq0Var.h == kq0.o(kq0Var, i8)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i9 = 0;
            while (i9 < i7) {
                if (((i4 << i9) & kq0Var.g) != 0) {
                    if (i5 > 0) {
                        sb.append(", ");
                    }
                    sb.append(lp0Var.b(i9));
                    i5++;
                }
                i9++;
                i4 = 1;
            }
            String string = sb.toString();
            StringBuilder sbQ = z1.q(string, "StringBuilder().apply(builderAction).toString()");
            int i10 = 0;
            int i11 = 0;
            while (i10 < i8) {
                int i12 = i8;
                if (((1 << i10) & kq0Var.h) != 0) {
                    if (i5 > 0) {
                        sbQ.append(", ");
                    }
                    sbQ.append(lp0Var.c(i10));
                    i11++;
                }
                i10++;
                i8 = i12;
            }
            String string2 = sbQ.toString();
            g60.u(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(lp0Var);
            sb2.append(". Not all arguments were provided. Missing ");
            z1.w(sb2, i5, " int arguments (", string, ") and ");
            z1.y(sb2, i11, " object arguments (", string2, ").");
            throw null;
        }
        int iO2 = (e51Var.l - wk0.o(e51Var.i, e51Var.b)) - 1;
        if (ojVar.a.F.i - ojVar.f >= 0) {
            ojVar.d(true);
            je jeVar2 = ojVar.b;
            tp0 tp0Var = tp0.g;
            kq0 kq0Var2 = jeVar2.a;
            kq0Var2.v(tp0Var);
            wk0.J(kq0Var2, 0, obj);
            wk0.I(kq0Var2, 0, iO2);
            if (kq0Var2.g == kq0.o(kq0Var2, 1) && kq0Var2.h == kq0.o(kq0Var2, 1)) {
                return;
            }
            StringBuilder sb3 = new StringBuilder();
            if ((kq0Var2.g & 1) != 0) {
                sb3.append(tp0Var.b(0));
                i = 1;
            } else {
                i = 0;
            }
            String string3 = sb3.toString();
            StringBuilder sbQ2 = z1.q(string3, "StringBuilder().apply(builderAction).toString()");
            if ((kq0Var2.h & 1) != 0) {
                if (i > 0) {
                    sbQ2.append(", ");
                }
                sbQ2.append(tp0Var.c(0));
            } else {
                i4 = 0;
            }
            String string4 = sbQ2.toString();
            g60.u(string4, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(tp0Var);
            sb4.append(". Not all arguments were provided. Missing ");
            z1.w(sb4, i, " int arguments (", string3, ") and ");
            z1.y(sb4, i4, " object arguments (", string4, ").");
            throw null;
        }
        e51 e51Var2 = this.F;
        j2 j2VarA2 = e51Var2.a(e51Var2.i);
        je jeVar3 = ojVar.b;
        tp0 tp0Var2 = tp0.f;
        kq0 kq0Var3 = jeVar3.a;
        kq0Var3.v(tp0Var2);
        wk0.J(kq0Var3, 0, obj);
        wk0.J(kq0Var3, 1, j2VarA2);
        wk0.I(kq0Var3, 0, iO2);
        if (kq0Var3.g == kq0.o(kq0Var3, 1) && kq0Var3.h == kq0.o(kq0Var3, 2)) {
            return;
        }
        StringBuilder sb5 = new StringBuilder();
        if ((kq0Var3.g & 1) != 0) {
            sb5.append(tp0Var2.b(0));
            i2 = 1;
        } else {
            i2 = 0;
        }
        String string5 = sb5.toString();
        StringBuilder sbQ3 = z1.q(string5, "StringBuilder().apply(builderAction).toString()");
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 2; i13 < i15; i15 = 2) {
            if (((1 << i13) & kq0Var3.h) != 0) {
                if (i2 > 0) {
                    sbQ3.append(", ");
                }
                sbQ3.append(tp0Var2.c(i13));
                i14++;
            }
            i13++;
        }
        String string6 = sbQ3.toString();
        g60.u(string6, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb6 = new StringBuilder("Error while pushing ");
        sb6.append(tp0Var2);
        sb6.append(". Not all arguments were provided. Missing ");
        z1.w(sb6, i2, " int arguments (", string5, ") and ");
        z1.y(sb6, i14, " object arguments (", string6, ").");
        throw null;
    }

    public final boolean f(Object obj) {
        if (g60.p(D(), obj)) {
            return false;
        }
        e0(obj);
        return true;
    }

    public final int f0(int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = this.n;
            return (iArr == null || (i2 = iArr[i]) < 0) ? wk0.k(i, this.F.b) : i2;
        }
        kl0 kl0Var = this.o;
        if (kl0Var == null || kl0Var.c(i) < 0) {
            return 0;
        }
        return kl0Var.d(i);
    }

    public final boolean g(boolean z) {
        Object objD = D();
        if ((objD instanceof Boolean) && z == ((Boolean) objD).booleanValue()) {
            return false;
        }
        e0(Boolean.valueOf(z));
        return true;
    }

    public final void g0() {
        if (!this.q) {
            hm.v("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.q = false;
        if (this.O) {
            hm.v("useNode() called while inserting");
            throw null;
        }
        e51 e51Var = this.F;
        Object objI = e51Var.i(e51Var.i);
        oj ojVar = this.L;
        ojVar.c();
        ojVar.h.d.add(objI);
        if (this.x && (objI instanceof cj)) {
            ojVar.b();
            je jeVar = ojVar.b;
            jeVar.getClass();
            if (objI instanceof cj) {
                jeVar.a.u(iq0.c);
            }
        }
    }

    public final boolean h(Object obj) {
        if (D() == obj) {
            return false;
        }
        e0(obj);
        return true;
    }

    public final void i() {
        this.i = null;
        this.j = 0;
        this.k = 0;
        this.P = 0;
        this.q = false;
        oj ojVar = this.L;
        ojVar.c = false;
        ojVar.d.b = 0;
        ojVar.f = 0;
        this.D.d.clear();
        this.n = null;
        this.o = null;
    }

    public final int j(int i, int i2, int i3, int i4) {
        int iOrdinal;
        Object objB;
        if (i == i3) {
            return i4;
        }
        e51 e51Var = this.F;
        boolean zG = wk0.g(i, e51Var.b);
        int[] iArr = e51Var.b;
        if (zG) {
            Object objJ = e51Var.j(i, iArr);
            if (objJ != null) {
                iOrdinal = objJ instanceof Enum ? ((Enum) objJ).ordinal() : objJ.hashCode();
            } else {
                iOrdinal = 0;
            }
        } else {
            int iHashCode = iArr[i * 5];
            if (iHashCode == 207 && (objB = e51Var.b(i, iArr)) != null && !objB.equals(nj.a)) {
                iHashCode = objB.hashCode();
            }
            iOrdinal = iHashCode;
        }
        if (iOrdinal == 126665345) {
            return iOrdinal;
        }
        int i5 = this.F.b[(i * 5) + 2];
        if (i5 != i3) {
            i4 = j(i5, E(i5), i3, i4);
        }
        if (wk0.g(i, this.F.b)) {
            i2 = 0;
        }
        return Integer.rotateLeft(Integer.rotateLeft(i4, 3) ^ iOrdinal, 3) ^ i2;
    }

    public final Object k(bv0 bv0Var) {
        return wi0.S(m(), bv0Var);
    }

    public final void l(cx cxVar) {
        int i;
        int i2;
        int i3;
        if (!this.q) {
            hm.v("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.q = false;
        if (!this.O) {
            hm.v("createNode() can only be called when inserting");
            throw null;
        }
        a60 a60Var = this.m;
        int i4 = a60Var.a[a60Var.b - 1];
        h51 h51Var = this.H;
        j2 j2VarB = h51Var.b(h51Var.v);
        this.k++;
        ju juVar = this.N;
        tp0 tp0Var = tp0.d;
        kq0 kq0Var = juVar.a;
        kq0Var.v(tp0Var);
        wk0.J(kq0Var, 0, cxVar);
        wk0.I(kq0Var, 0, i4);
        wk0.J(kq0Var, 1, j2VarB);
        if (!(kq0Var.g == kq0.o(kq0Var, 1) && kq0Var.h == kq0.o(kq0Var, 2))) {
            StringBuilder sb = new StringBuilder();
            if ((kq0Var.g & 1) != 0) {
                sb.append(tp0Var.b(0));
                i3 = 1;
            } else {
                i3 = 0;
            }
            String string = sb.toString();
            StringBuilder sbQ = z1.q(string, "StringBuilder().apply(builderAction).toString()");
            int i5 = 0;
            for (int i6 = 0; i6 < 2; i6++) {
                if (((1 << i6) & kq0Var.h) != 0) {
                    if (i3 > 0) {
                        sbQ.append(", ");
                    }
                    sbQ.append(tp0Var.c(i6));
                    i5++;
                }
            }
            String string2 = sbQ.toString();
            g60.u(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(tp0Var);
            sb2.append(". Not all arguments were provided. Missing ");
            z1.w(sb2, i3, " int arguments (", string, ") and ");
            z1.y(sb2, i5, " object arguments (", string2, ").");
            throw null;
        }
        tp0 tp0Var2 = tp0.e;
        kq0 kq0Var2 = juVar.b;
        kq0Var2.v(tp0Var2);
        wk0.I(kq0Var2, 0, i4);
        wk0.J(kq0Var2, 0, j2VarB);
        if (kq0Var2.g == kq0.o(kq0Var2, 1) && kq0Var2.h == kq0.o(kq0Var2, 1)) {
            return;
        }
        StringBuilder sb3 = new StringBuilder();
        if ((kq0Var2.g & 1) != 0) {
            sb3.append(tp0Var2.b(0));
            i = 1;
        } else {
            i = 0;
        }
        String string3 = sb3.toString();
        StringBuilder sbQ2 = z1.q(string3, "StringBuilder().apply(builderAction).toString()");
        if ((kq0Var2.h & 1) != 0) {
            if (i > 0) {
                sbQ2.append(", ");
            }
            sbQ2.append(tp0Var2.c(0));
            i2 = 1;
        } else {
            i2 = 0;
        }
        String string4 = sbQ2.toString();
        g60.u(string4, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb4 = new StringBuilder("Error while pushing ");
        sb4.append(tp0Var2);
        sb4.append(". Not all arguments were provided. Missing ");
        z1.w(sb4, i, " int arguments (", string3, ") and ");
        z1.y(sb4, i2, " object arguments (", string4, ").");
        throw null;
    }

    public final zr0 m() {
        zr0 zr0Var;
        zr0 zr0Var2;
        Object obj;
        Object obj2;
        zr0 zr0Var3 = this.J;
        if (zr0Var3 != null) {
            return zr0Var3;
        }
        int i = this.F.i;
        boolean z = this.O;
        jp0 jp0Var = hm.d;
        if (z && this.I) {
            int iX = this.H.v;
            while (iX > 0) {
                h51 h51Var = this.H;
                if (h51Var.b[h51Var.p(iX) * 5] == 202) {
                    h51 h51Var2 = this.H;
                    int iP = h51Var2.p(iX);
                    if (wk0.g(iP, h51Var2.b)) {
                        Object[] objArr = h51Var2.c;
                        int[] iArr = h51Var2.b;
                        int i2 = iP * 5;
                        obj = objArr[wk0.s(iArr[i2 + 1] >> 30) + iArr[i2 + 4]];
                    } else {
                        obj = null;
                    }
                    if (g60.p(obj, jp0Var)) {
                        h51 h51Var3 = this.H;
                        int iP2 = h51Var3.p(iX);
                        if (wk0.f(iP2, h51Var3.b)) {
                            Object[] objArr2 = h51Var3.c;
                            int[] iArr2 = h51Var3.b;
                            obj2 = objArr2[wk0.s(iArr2[(iP2 * 5) + 1] >> 29) + h51Var3.f(iP2, iArr2)];
                        } else {
                            obj2 = nj.a;
                        }
                        g60.t(obj2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        zr0 zr0Var4 = (zr0) obj2;
                        this.J = zr0Var4;
                        return zr0Var4;
                    }
                }
                h51 h51Var4 = this.H;
                iX = h51Var4.x(iX, h51Var4.b);
            }
        }
        if (this.F.c > 0) {
            while (i > 0) {
                e51 e51Var = this.F;
                int i3 = i * 5;
                int[] iArr3 = e51Var.b;
                if (iArr3[i3] == 202 && g60.p(e51Var.j(i, iArr3), jp0Var)) {
                    d1 d1Var = this.u;
                    if (d1Var == null || (zr0Var2 = (zr0) ((SparseArray) d1Var.e).get(i)) == null) {
                        e51 e51Var2 = this.F;
                        Object objB = e51Var2.b(i, e51Var2.b);
                        g60.t(objB, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        zr0Var = (zr0) objB;
                    } else {
                        zr0Var = zr0Var2;
                    }
                    this.J = zr0Var;
                    return zr0Var;
                }
                i = this.F.b[i3 + 2];
            }
        }
        zr0 zr0Var5 = this.t;
        this.J = zr0Var5;
        return zr0Var5;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0090 A[Catch: all -> 0x007d, LOOP:0: B:9:0x002e->B:29:0x0090, LOOP_END, TryCatch #1 {all -> 0x007d, blocks: (B:5:0x000e, B:9:0x002e, B:11:0x003e, B:13:0x004a, B:15:0x0054, B:17:0x006b, B:20:0x0074, B:25:0x0084, B:29:0x0090, B:30:0x0095, B:53:0x00fa, B:58:0x0114, B:59:0x0126, B:31:0x00a0, B:34:0x00ab, B:37:0x00b2, B:51:0x00f0, B:56:0x010d, B:57:0x0113), top: B:65:0x000e, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0095 A[EDGE_INSN: B:68:0x0095->B:30:0x0095 BREAK  A[LOOP:0: B:9:0x002e->B:29:0x0090], SYNTHETIC] */
    public final void n(d1 d1Var, ri riVar) {
        int i;
        if (this.E) {
            hm.v("Reentrant composition is not supported");
            throw null;
        }
        Trace.beginSection("Compose:recompose");
        try {
            this.A = x51.k().d();
            this.u = null;
            am0 am0Var = (am0) d1Var.e;
            Object[] objArr = am0Var.b;
            Object[] objArr2 = am0Var.c;
            long[] jArr = am0Var.a;
            int length = jArr.length - 2;
            ArrayList arrayList = this.r;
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
                        int i5 = 0;
                        while (i5 < i4) {
                            if ((j & 255) < 128) {
                                int i6 = (i2 << 3) + i5;
                                Object obj = objArr[i6];
                                Object obj2 = objArr2[i6];
                                g60.t(obj, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                                j2 j2Var = ((iv0) obj).c;
                                if (j2Var != null) {
                                    int i7 = j2Var.a;
                                    iv0 iv0Var = (iv0) obj;
                                    if (obj2 == d2.L) {
                                        obj2 = null;
                                    }
                                    arrayList.add(new n60(iv0Var, i7, obj2));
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
                            break;
                        } else if (i2 != length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
            qg.f0(arrayList, hm.g);
            this.j = 0;
            this.E = true;
            try {
                Y();
                Object objD = D();
                if (objD != riVar && riVar != null) {
                    e0(riVar);
                }
                rj rjVar = this.C;
                lm0 lm0VarT = wk0.t();
                try {
                    lm0VarT.b(rjVar);
                    jp0 jp0Var = hm.b;
                    if (riVar != null) {
                        S(200, jp0Var);
                        wi0.J(this, riVar);
                        p(false);
                    } else if (!this.v || objD == null || objD.equals(nj.a)) {
                        N();
                    } else {
                        S(200, jp0Var);
                        od1.u(2, objD);
                        wi0.J(this, (gx) objD);
                        p(false);
                    }
                    lm0VarT.n(lm0VarT.f - 1);
                    u();
                    this.E = false;
                    arrayList.clear();
                    hm.c0(this.H.w);
                    w();
                    Trace.endSection();
                } catch (Throwable th) {
                    lm0VarT.n(lm0VarT.f - 1);
                    throw th;
                }
            } catch (Throwable th2) {
                this.E = false;
                arrayList.clear();
                a();
                hm.c0(this.H.w);
                w();
                throw th2;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    public final void o(int i, int i2) {
        if (i <= 0 || i == i2) {
            return;
        }
        o(this.F.b[(i * 5) + 2], i2);
        if (wk0.i(i, this.F.b)) {
            Object objI = this.F.i(i);
            oj ojVar = this.L;
            ojVar.c();
            ojVar.h.d.add(objI);
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x0408  */
    /* JADX WARN: Code duplicated, block: B:241:0x0624  */
    /* JADX WARN: Code duplicated, block: B:243:0x0630 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:244:0x0632  */
    /* JADX WARN: Code duplicated, block: B:249:0x064f  */
    /* JADX WARN: Code duplicated, block: B:251:0x065b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x065d  */
    /* JADX WARN: Code duplicated, block: B:293:0x0774  */
    /* JADX WARN: Code duplicated, block: B:437:0x063e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:440:0x0669 A[SYNTHETIC] */
    public final void p(boolean z) {
        int iHashCode;
        a60 a60Var;
        int i;
        ArrayList arrayList;
        oj ojVar;
        sj sjVar;
        int i2;
        String str;
        int i3;
        int i4;
        ju juVar;
        sj sjVar2;
        up0 up0Var;
        kq0 kq0Var;
        int i5;
        int i6;
        int iO;
        int i7;
        StringBuilder sb;
        int i8;
        int i9;
        StringBuilder sbQ;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        char c;
        a60 a60Var2;
        int i16;
        ArrayList arrayList2;
        int i17;
        ml0 ml0Var;
        oj ojVar2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i18;
        vr0 vr0Var;
        int i19;
        ml0 ml0Var2;
        Object[] objArr;
        long[] jArr;
        int i20;
        Object[] objArr2;
        long[] jArr2;
        Object[] objArr3;
        long[] jArr3;
        Object[] objArr4;
        long[] jArr4;
        Object obj;
        Object obj2;
        int iHashCode2;
        sj sjVar3 = this;
        a60 a60Var3 = sjVar3.m;
        int i21 = a60Var3.a[a60Var3.b - 2] - 1;
        boolean z2 = sjVar3.O;
        w4 w4Var = nj.a;
        if (z2) {
            h51 h51Var = sjVar3.H;
            int i22 = h51Var.v;
            int i23 = h51Var.b[h51Var.p(i22) * 5];
            h51 h51Var2 = sjVar3.H;
            int iP = h51Var2.p(i22);
            if (wk0.g(iP, h51Var2.b)) {
                Object[] objArr5 = h51Var2.c;
                int[] iArr = h51Var2.b;
                int i24 = iP * 5;
                obj = objArr5[wk0.s(iArr[i24 + 1] >> 30) + iArr[i24 + 4]];
            } else {
                obj = null;
            }
            h51 h51Var3 = sjVar3.H;
            int iP2 = h51Var3.p(i22);
            if (wk0.f(iP2, h51Var3.b)) {
                Object[] objArr6 = h51Var3.c;
                int[] iArr2 = h51Var3.b;
                obj2 = objArr6[wk0.s(iArr2[(iP2 * 5) + 1] >> 29) + h51Var3.f(iP2, iArr2)];
            } else {
                obj2 = w4Var;
            }
            if (obj != null) {
                iHashCode2 = Integer.hashCode(obj instanceof Enum ? ((Enum) obj).ordinal() : obj.hashCode()) ^ Integer.rotateRight(sjVar3.P, 3);
            } else if (obj2 == null || i23 != 207 || obj2.equals(w4Var)) {
                iHashCode2 = Integer.rotateRight(i21 ^ sjVar3.P, 3) ^ Integer.hashCode(i23);
            } else {
                sjVar3.P = Integer.rotateRight(Integer.rotateRight(i21 ^ sjVar3.P, 3) ^ Integer.hashCode(obj2.hashCode()), 3);
            }
            sjVar3.P = Integer.rotateRight(iHashCode2, 3);
        } else {
            e51 e51Var = sjVar3.F;
            int i25 = e51Var.i;
            int[] iArr3 = e51Var.b;
            int i26 = iArr3[i25 * 5];
            Object objJ = e51Var.j(i25, iArr3);
            e51 e51Var2 = sjVar3.F;
            Object objB = e51Var2.b(i25, e51Var2.b);
            if (objJ != null) {
                iHashCode = Integer.hashCode(objJ instanceof Enum ? ((Enum) objJ).ordinal() : objJ.hashCode()) ^ Integer.rotateRight(sjVar3.P, 3);
            } else if (objB == null || i26 != 207 || objB.equals(w4Var)) {
                iHashCode = Integer.rotateRight(i21 ^ sjVar3.P, 3) ^ Integer.hashCode(i26);
            } else {
                sjVar3.P = Integer.rotateRight(Integer.rotateRight(i21 ^ sjVar3.P, 3) ^ Integer.hashCode(objB.hashCode()), 3);
            }
            sjVar3.P = Integer.rotateRight(iHashCode, 3);
        }
        int i27 = sjVar3.k;
        vr0 vr0Var2 = sjVar3.i;
        ArrayList arrayList5 = sjVar3.r;
        oj ojVar3 = sjVar3.L;
        if (vr0Var2 != null) {
            ArrayList arrayList6 = vr0Var2.a;
            if (arrayList6.size() > 0) {
                ArrayList arrayList7 = vr0Var2.d;
                HashSet hashSet = new HashSet(arrayList7.size());
                int size = arrayList7.size();
                for (int i28 = 0; i28 < size; i28++) {
                    hashSet.add(arrayList7.get(i28));
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int size2 = arrayList7.size();
                int size3 = arrayList6.size();
                int i29 = 0;
                int i30 = 0;
                int i31 = 0;
                while (i30 < size3) {
                    o70 o70Var = (o70) arrayList6.get(i30);
                    boolean zContains = hashSet.contains(o70Var);
                    ml0 ml0Var3 = vr0Var2.e;
                    hashSet = hashSet;
                    int i32 = vr0Var2.b;
                    if (zContains) {
                        i15 = size3;
                        c = 3;
                        if (!linkedHashSet.contains(o70Var)) {
                            if (i29 < size2) {
                                o70 o70Var2 = (o70) arrayList7.get(i29);
                                if (o70Var2 != o70Var) {
                                    m30 m30Var = (m30) ml0Var3.e(o70Var2.c);
                                    int i33 = m30Var != null ? m30Var.b : -1;
                                    linkedHashSet.add(o70Var2);
                                    i18 = i31;
                                    if (i33 != i18) {
                                        vr0Var = vr0Var2;
                                        m30 m30Var2 = (m30) ml0Var3.e(o70Var2.c);
                                        int i34 = m30Var2 != null ? m30Var2.c : o70Var2.d;
                                        i17 = size2;
                                        int i35 = i33 + i32;
                                        int i36 = i32 + i18;
                                        if (i34 > 0) {
                                            arrayList4 = arrayList7;
                                            int i37 = ojVar3.l;
                                            if (i37 > 0) {
                                                arrayList2 = arrayList5;
                                                a60Var2 = a60Var3;
                                                if (ojVar3.j == i35 - i37 && ojVar3.k == i36 - i37) {
                                                    ojVar3.l = i37 + i34;
                                                }
                                            } else {
                                                a60Var2 = a60Var3;
                                                arrayList2 = arrayList5;
                                            }
                                            ojVar3.c();
                                            ojVar3.j = i35;
                                            ojVar3.k = i36;
                                            ojVar3.l = i34;
                                        } else {
                                            a60Var2 = a60Var3;
                                            arrayList2 = arrayList5;
                                            arrayList4 = arrayList7;
                                            ojVar3.getClass();
                                        }
                                        char c2 = 7;
                                        if (i33 > i18) {
                                            Object[] objArr7 = ml0Var3.c;
                                            long[] jArr5 = ml0Var3.a;
                                            int length = jArr5.length - 2;
                                            if (length >= 0) {
                                                ojVar2 = ojVar3;
                                                arrayList3 = arrayList6;
                                                int i38 = 0;
                                                while (true) {
                                                    long j = jArr5[i38];
                                                    i19 = i30;
                                                    ml0Var2 = ml0Var3;
                                                    if ((((~j) << c2) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i39 = 8 - ((~(i38 - length)) >>> 31);
                                                        int i40 = 0;
                                                        while (i40 < i39) {
                                                            if ((j & 255) < 128) {
                                                                m30 m30Var3 = (m30) objArr7[(i38 << 3) + i40];
                                                                objArr4 = objArr7;
                                                                int i41 = m30Var3.b;
                                                                jArr4 = jArr5;
                                                                if (i33 <= i41 && i41 < i33 + i34) {
                                                                    m30Var3.b = (i41 - i33) + i18;
                                                                } else if (i18 <= i41 && i41 < i33) {
                                                                    m30Var3.b = i41 + i34;
                                                                }
                                                            } else {
                                                                objArr4 = objArr7;
                                                                jArr4 = jArr5;
                                                            }
                                                            j >>= 8;
                                                            i40++;
                                                            objArr7 = objArr4;
                                                            jArr5 = jArr4;
                                                        }
                                                        objArr3 = objArr7;
                                                        jArr3 = jArr5;
                                                        if (i39 != 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        objArr3 = objArr7;
                                                        jArr3 = jArr5;
                                                    }
                                                    if (i38 == length) {
                                                        break;
                                                    }
                                                    i38++;
                                                    ml0Var3 = ml0Var2;
                                                    i30 = i19;
                                                    objArr7 = objArr3;
                                                    jArr5 = jArr3;
                                                    c2 = 7;
                                                }
                                            } else {
                                                i19 = i30;
                                                ml0Var2 = ml0Var3;
                                                ojVar2 = ojVar3;
                                                arrayList3 = arrayList6;
                                            }
                                        } else {
                                            i19 = i30;
                                            ml0Var2 = ml0Var3;
                                            ojVar2 = ojVar3;
                                            arrayList3 = arrayList6;
                                            if (i18 > i33) {
                                                ml0Var = ml0Var2;
                                                Object[] objArr8 = ml0Var.c;
                                                long[] jArr6 = ml0Var.a;
                                                int length2 = jArr6.length - 2;
                                                if (length2 >= 0) {
                                                    int i42 = 0;
                                                    while (true) {
                                                        long j2 = jArr6[i42];
                                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i43 = 8 - ((~(i42 - length2)) >>> 31);
                                                            int i44 = 0;
                                                            while (i44 < i43) {
                                                                if ((j2 & 255) < 128) {
                                                                    objArr2 = objArr8;
                                                                    m30 m30Var4 = (m30) objArr8[(i42 << 3) + i44];
                                                                    jArr2 = jArr6;
                                                                    int i45 = m30Var4.b;
                                                                    i20 = i27;
                                                                    if (i33 <= i45 && i45 < i33 + i34) {
                                                                        m30Var4.b = (i45 - i33) + i18;
                                                                    } else if (i33 + 1 <= i45 && i45 < i18) {
                                                                        m30Var4.b = i45 - i34;
                                                                    }
                                                                } else {
                                                                    i20 = i27;
                                                                    objArr2 = objArr8;
                                                                    jArr2 = jArr6;
                                                                }
                                                                j2 >>= 8;
                                                                i44++;
                                                                jArr6 = jArr2;
                                                                objArr8 = objArr2;
                                                                i27 = i20;
                                                            }
                                                            i16 = i27;
                                                            objArr = objArr8;
                                                            jArr = jArr6;
                                                            if (i43 != 8) {
                                                                break;
                                                            }
                                                        } else {
                                                            i16 = i27;
                                                            objArr = objArr8;
                                                            jArr = jArr6;
                                                        }
                                                        if (i42 == length2) {
                                                            break;
                                                        }
                                                        i42++;
                                                        jArr6 = jArr;
                                                        objArr8 = objArr;
                                                        i27 = i16;
                                                    }
                                                } else {
                                                    i16 = i27;
                                                }
                                            }
                                        }
                                        i16 = i27;
                                        ml0Var = ml0Var2;
                                    } else {
                                        a60Var2 = a60Var3;
                                        i16 = i27;
                                        vr0Var = vr0Var2;
                                        arrayList2 = arrayList5;
                                        i17 = size2;
                                        i19 = i30;
                                        ml0Var = ml0Var3;
                                        ojVar2 = ojVar3;
                                        arrayList3 = arrayList6;
                                        arrayList4 = arrayList7;
                                    }
                                    i30 = i19;
                                } else {
                                    a60Var2 = a60Var3;
                                    i16 = i27;
                                    arrayList2 = arrayList5;
                                    i17 = size2;
                                    ml0Var = ml0Var3;
                                    ojVar2 = ojVar3;
                                    arrayList3 = arrayList6;
                                    arrayList4 = arrayList7;
                                    i18 = i31;
                                    vr0Var = vr0Var2;
                                    i30++;
                                }
                                i29++;
                                m30 m30Var5 = (m30) ml0Var.e(o70Var2.c);
                                int i46 = (m30Var5 != null ? m30Var5.c : o70Var2.d) + i18;
                                vr0Var2 = vr0Var;
                                size3 = i15;
                                linkedHashSet = linkedHashSet;
                                size2 = i17;
                                arrayList7 = arrayList4;
                                arrayList5 = arrayList2;
                                ojVar3 = ojVar2;
                                arrayList6 = arrayList3;
                                i27 = i16;
                                i31 = i46;
                                a60Var3 = a60Var2;
                            } else {
                                size3 = i15;
                                linkedHashSet = linkedHashSet;
                            }
                        }
                    } else {
                        i15 = size3;
                        m30 m30Var6 = (m30) ml0Var3.e(o70Var.c);
                        ojVar3.e((m30Var6 != null ? m30Var6.b : -1) + i32, o70Var.d);
                        int i47 = o70Var.c;
                        vr0Var2.a(i47, 0);
                        ojVar3.f = (i47 - ojVar3.a.F.g) + ojVar3.f;
                        sjVar3.F.k(i47);
                        H();
                        sjVar3.F.l();
                        c = 3;
                        hm.k(arrayList5, i47, sjVar3.F.b[(i47 * 5) + 3] + i47);
                    }
                    i30++;
                    size3 = i15;
                }
                a60Var = a60Var3;
                i = i27;
                arrayList = arrayList5;
                oj ojVar4 = ojVar3;
                ojVar4.c();
                if (arrayList6.size() > 0) {
                    e51 e51Var3 = sjVar3.F;
                    ojVar = ojVar4;
                    ojVar.f = (e51Var3.h - ojVar.a.F.g) + ojVar.f;
                    e51Var3.m();
                } else {
                    ojVar = ojVar4;
                }
            } else {
                a60Var = a60Var3;
                i = i27;
                arrayList = arrayList5;
                ojVar = ojVar3;
            }
        } else {
            a60Var = a60Var3;
            i = i27;
            arrayList = arrayList5;
            ojVar = ojVar3;
        }
        int i48 = sjVar3.j;
        while (true) {
            e51 e51Var4 = sjVar3.F;
            if (e51Var4.k > 0 || (i14 = e51Var4.g) == e51Var4.h) {
                break;
            }
            sj sjVar4 = sjVar3;
            H();
            ojVar.e(i48, sjVar4.F.l());
            ArrayList arrayList8 = arrayList;
            hm.k(arrayList8, i14, sjVar4.F.g);
            sjVar3 = sjVar4;
            i = i;
            arrayList = arrayList8;
        }
        boolean z3 = sjVar3.O;
        String str2 = " object arguments (";
        if (z3) {
            if (z) {
                ju juVar2 = sjVar3.N;
                kq0 kq0Var2 = juVar2.b;
                if (!kq0Var2.s()) {
                    hm.v("Cannot end node insertion, there are no pending operations that can be realized.");
                    throw null;
                }
                if (kq0Var2.r()) {
                    throw new NoSuchElementException("Cannot pop(), because the stack is empty.");
                }
                jq0[] jq0VarArr = kq0Var2.a;
                int i49 = kq0Var2.b - 1;
                kq0Var2.b = i49;
                jq0 jq0Var = jq0VarArr[i49];
                g60.s(jq0Var);
                kq0Var2.a[kq0Var2.b] = null;
                kq0 kq0Var3 = juVar2.a;
                kq0Var3.v(jq0Var);
                int i50 = kq0Var2.f;
                int i51 = kq0Var3.f;
                int i52 = 0;
                while (true) {
                    i12 = jq0Var.b;
                    if (i52 >= i12) {
                        break;
                    }
                    i51--;
                    i50--;
                    Object[] objArr9 = kq0Var3.e;
                    String str3 = str2;
                    Object[] objArr10 = kq0Var2.e;
                    objArr9[i51] = objArr10[i50];
                    objArr10[i50] = null;
                    i52++;
                    str2 = str3;
                }
                str = str2;
                int i53 = kq0Var2.d;
                int i54 = kq0Var3.d;
                int i55 = 0;
                while (true) {
                    i13 = jq0Var.a;
                    if (i55 >= i13) {
                        break;
                    }
                    i54--;
                    i53--;
                    int[] iArr4 = kq0Var3.c;
                    kq0 kq0Var4 = kq0Var3;
                    int[] iArr5 = kq0Var2.c;
                    iArr4[i54] = iArr5[i53];
                    iArr5[i53] = 0;
                    i55++;
                    kq0Var3 = kq0Var4;
                }
                kq0Var2.f -= i12;
                kq0Var2.d -= i13;
                i3 = 1;
            } else {
                str = " object arguments (";
                i3 = i;
            }
            e51 e51Var5 = sjVar3.F;
            int i56 = e51Var5.k;
            if (i56 <= 0) {
                k2.z("Unbalanced begin/end empty");
                throw null;
            }
            e51Var5.k = i56 - 1;
            h51 h51Var4 = sjVar3.H;
            int i57 = h51Var4.v;
            h51Var4.i();
            if (sjVar3.F.k > 0) {
                sjVar2 = sjVar3;
                i2 = i3;
            } else {
                int i58 = (-2) - i57;
                sjVar3.H.j();
                sjVar3.H.e(true);
                j2 j2Var = sjVar3.M;
                if (sjVar3.N.a.r()) {
                    f51 f51Var = sjVar3.G;
                    ojVar.b();
                    ojVar.d(false);
                    e51 e51Var6 = ojVar.a.F;
                    if (e51Var6.c > 0) {
                        int i59 = e51Var6.i;
                        a60 a60Var4 = ojVar.d;
                        int i60 = a60Var4.b;
                        i4 = i3;
                        if ((i60 > 0 ? a60Var4.a[i60 - 1] : -2) != i59) {
                            if (!ojVar.c && ojVar.e) {
                                ojVar.d(false);
                                je jeVar = ojVar.b;
                                jeVar.getClass();
                                jeVar.a.u(sp0.c);
                                ojVar.c = true;
                            }
                            if (i59 > 0) {
                                j2 j2VarA = e51Var6.a(i59);
                                a60Var4.b(i59);
                                ojVar.d(false);
                                je jeVar2 = ojVar.b;
                                jeVar2.getClass();
                                rp0 rp0Var = rp0.c;
                                kq0 kq0Var5 = jeVar2.a;
                                kq0Var5.v(rp0Var);
                                wk0.J(kq0Var5, 0, j2VarA);
                                int i61 = kq0Var5.g;
                                int i62 = rp0Var.a;
                                int iO2 = kq0.o(kq0Var5, i62);
                                int i63 = rp0Var.b;
                                if (i61 != iO2 || kq0Var5.h != kq0.o(kq0Var5, i63)) {
                                    int i64 = 1;
                                    StringBuilder sb2 = new StringBuilder();
                                    int i65 = 0;
                                    int i66 = 0;
                                    while (i65 < i62) {
                                        if ((kq0Var5.g & (i64 << i65)) != 0) {
                                            if (i66 > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(rp0Var.b(i65));
                                            i66++;
                                        }
                                        i65++;
                                        i64 = 1;
                                    }
                                    String string = sb2.toString();
                                    StringBuilder sbQ2 = z1.q(string, "StringBuilder().apply(builderAction).toString()");
                                    int i67 = 0;
                                    for (int i68 = 0; i68 < i63; i68++) {
                                        if (((1 << i68) & kq0Var5.h) != 0) {
                                            if (i66 > 0) {
                                                sbQ2.append(", ");
                                            }
                                            sbQ2.append(rp0Var.c(i68));
                                            i67++;
                                        }
                                    }
                                    String string2 = sbQ2.toString();
                                    g60.u(string2, "StringBuilder().apply(builderAction).toString()");
                                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                                    sb3.append(rp0Var);
                                    sb3.append(". Not all arguments were provided. Missing ");
                                    z1.w(sb3, i66, " int arguments (", string, ") and ");
                                    z1.y(sb3, i67, str, string2, ").");
                                    throw null;
                                }
                                ojVar.c = true;
                            }
                        }
                        String str4 = str;
                        ojVar.c();
                        je jeVar3 = ojVar.b;
                        jeVar3.getClass();
                        up0Var = up0.c;
                        kq0Var = jeVar3.a;
                        kq0Var.v(up0Var);
                        wk0.J(kq0Var, 0, j2Var);
                        wk0.J(kq0Var, 1, f51Var);
                        i5 = kq0Var.g;
                        i6 = up0Var.a;
                        iO = kq0.o(kq0Var, i6);
                        i7 = up0Var.b;
                        if (i5 == iO || kq0Var.h != kq0.o(kq0Var, i7)) {
                            sb = new StringBuilder();
                            i8 = 0;
                            i9 = 0;
                            while (i8 < i6) {
                                int i69 = i6;
                                if (((1 << i8) & kq0Var.g) == 0) {
                                    if (i9 > 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(up0Var.b(i8));
                                    i9++;
                                }
                                i8++;
                                i6 = i69;
                            }
                            String string3 = sb.toString();
                            sbQ = z1.q(string3, "StringBuilder().apply(builderAction).toString()");
                            i10 = 0;
                            i11 = 0;
                            while (i11 < i7) {
                                int i70 = i7;
                                if (((1 << i11) & kq0Var.h) == 0) {
                                    if (i9 > 0) {
                                        sbQ.append(", ");
                                    }
                                    sbQ.append(up0Var.c(i11));
                                    i10++;
                                }
                                i11++;
                                i7 = i70;
                            }
                            String string4 = sbQ.toString();
                            g60.u(string4, "StringBuilder().apply(builderAction).toString()");
                            StringBuilder sb4 = new StringBuilder("Error while pushing ");
                            sb4.append(up0Var);
                            sb4.append(". Not all arguments were provided. Missing ");
                            z1.w(sb4, i9, " int arguments (", string3, ") and ");
                            z1.y(sb4, i10, str4, string4, ").");
                            throw null;
                        }
                        sjVar2 = sjVar3;
                    } else {
                        i4 = i3;
                    }
                    String str5 = str;
                    ojVar.c();
                    je jeVar4 = ojVar.b;
                    jeVar4.getClass();
                    up0Var = up0.c;
                    kq0Var = jeVar4.a;
                    kq0Var.v(up0Var);
                    wk0.J(kq0Var, 0, j2Var);
                    wk0.J(kq0Var, 1, f51Var);
                    i5 = kq0Var.g;
                    i6 = up0Var.a;
                    iO = kq0.o(kq0Var, i6);
                    i7 = up0Var.b;
                    if (i5 == iO) {
                    }
                    sb = new StringBuilder();
                    i8 = 0;
                    i9 = 0;
                    while (i8 < i6) {
                        int i610 = i6;
                        if (((1 << i8) & kq0Var.g) == 0) {
                            if (i9 > 0) {
                                sb.append(", ");
                            }
                            sb.append(up0Var.b(i8));
                            i9++;
                        }
                        i8++;
                        i6 = i610;
                    }
                    String string5 = sb.toString();
                    sbQ = z1.q(string5, "StringBuilder().apply(builderAction).toString()");
                    i10 = 0;
                    i11 = 0;
                    while (i11 < i7) {
                        int i71 = i7;
                        if (((1 << i11) & kq0Var.h) == 0) {
                            if (i9 > 0) {
                                sbQ.append(", ");
                            }
                            sbQ.append(up0Var.c(i11));
                            i10++;
                        }
                        i11++;
                        i7 = i71;
                    }
                    String string6 = sbQ.toString();
                    g60.u(string6, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb5 = new StringBuilder("Error while pushing ");
                    sb5.append(up0Var);
                    sb5.append(". Not all arguments were provided. Missing ");
                    z1.w(sb5, i9, " int arguments (", string5, ") and ");
                    z1.y(sb5, i10, str5, string6, ").");
                    throw null;
                }
                i4 = i3;
                i58 = i58;
                String str6 = str;
                f51 f51Var2 = sjVar3.G;
                ju juVar3 = sjVar3.N;
                ojVar.b();
                ojVar.d(false);
                e51 e51Var7 = ojVar.a.F;
                if (e51Var7.c > 0) {
                    int i72 = e51Var7.i;
                    a60 a60Var5 = ojVar.d;
                    int i73 = a60Var5.b;
                    juVar = juVar3;
                    if ((i73 > 0 ? a60Var5.a[i73 - 1] : -2) != i72) {
                        if (!ojVar.c && ojVar.e) {
                            ojVar.d(false);
                            je jeVar5 = ojVar.b;
                            jeVar5.getClass();
                            jeVar5.a.u(sp0.c);
                            ojVar.c = true;
                        }
                        if (i72 > 0) {
                            j2 j2VarA2 = e51Var7.a(i72);
                            a60Var5.b(i72);
                            ojVar.d(false);
                            je jeVar6 = ojVar.b;
                            jeVar6.getClass();
                            rp0 rp0Var2 = rp0.c;
                            kq0 kq0Var6 = jeVar6.a;
                            kq0Var6.v(rp0Var2);
                            wk0.J(kq0Var6, 0, j2VarA2);
                            int i74 = kq0Var6.g;
                            int i75 = rp0Var2.a;
                            int iO3 = kq0.o(kq0Var6, i75);
                            int i76 = rp0Var2.b;
                            if (i74 != iO3 || kq0Var6.h != kq0.o(kq0Var6, i76)) {
                                int i77 = 1;
                                StringBuilder sb6 = new StringBuilder();
                                int i78 = 0;
                                int i79 = 0;
                                while (i78 < i75) {
                                    if (((i77 << i78) & kq0Var6.g) != 0) {
                                        if (i79 > 0) {
                                            sb6.append(", ");
                                        }
                                        sb6.append(rp0Var2.b(i78));
                                        i79++;
                                    }
                                    i78++;
                                    i77 = 1;
                                }
                                String string7 = sb6.toString();
                                StringBuilder sbQ3 = z1.q(string7, "StringBuilder().apply(builderAction).toString()");
                                int i80 = 0;
                                int i81 = 0;
                                while (i80 < i76) {
                                    int i82 = i76;
                                    if (((1 << i80) & kq0Var6.h) != 0) {
                                        if (i79 > 0) {
                                            sbQ3.append(", ");
                                        }
                                        sbQ3.append(rp0Var2.c(i80));
                                        i81++;
                                    }
                                    i80++;
                                    i76 = i82;
                                }
                                String string8 = sbQ3.toString();
                                g60.u(string8, "StringBuilder().apply(builderAction).toString()");
                                StringBuilder sb7 = new StringBuilder("Error while pushing ");
                                sb7.append(rp0Var2);
                                sb7.append(". Not all arguments were provided. Missing ");
                                z1.w(sb7, i79, " int arguments (", string7, ") and ");
                                z1.y(sb7, i81, str6, string8, ").");
                                throw null;
                            }
                            ojVar.c = true;
                        }
                    }
                } else {
                    juVar = juVar3;
                }
                ojVar.c();
                je jeVar7 = ojVar.b;
                jeVar7.getClass();
                vp0 vp0Var = vp0.c;
                kq0 kq0Var7 = jeVar7.a;
                kq0Var7.v(vp0Var);
                wk0.J(kq0Var7, 0, j2Var);
                wk0.J(kq0Var7, 1, f51Var2);
                wk0.J(kq0Var7, 2, juVar);
                int i83 = kq0Var7.g;
                int i84 = vp0Var.a;
                int iO4 = kq0.o(kq0Var7, i84);
                int i85 = vp0Var.b;
                if (i83 != iO4 || kq0Var7.h != kq0.o(kq0Var7, i85)) {
                    StringBuilder sb8 = new StringBuilder();
                    int i86 = 0;
                    int i87 = 0;
                    while (i86 < i84) {
                        int i88 = i84;
                        if (((1 << i86) & kq0Var7.g) != 0) {
                            if (i87 > 0) {
                                sb8.append(", ");
                            }
                            sb8.append(vp0Var.b(i86));
                            i87++;
                        }
                        i86++;
                        i84 = i88;
                    }
                    String string9 = sb8.toString();
                    StringBuilder sbQ4 = z1.q(string9, "StringBuilder().apply(builderAction).toString()");
                    int i89 = 0;
                    int i90 = 0;
                    while (i90 < i85) {
                        int i91 = i85;
                        if (((1 << i90) & kq0Var7.h) != 0) {
                            if (i87 > 0) {
                                sbQ4.append(", ");
                            }
                            sbQ4.append(vp0Var.c(i90));
                            i89++;
                        }
                        i90++;
                        i85 = i91;
                    }
                    String string10 = sbQ4.toString();
                    g60.u(string10, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb9 = new StringBuilder("Error while pushing ");
                    sb9.append(vp0Var);
                    sb9.append(". Not all arguments were provided. Missing ");
                    z1.w(sb9, i87, " int arguments (", string9, ") and ");
                    z1.y(sb9, i89, str6, string10, ").");
                    throw null;
                }
                sjVar2 = this;
                sjVar2.N = new ju();
                sjVar2.O = false;
                if (sjVar2.c.e == 0) {
                    i2 = i4;
                } else {
                    int i92 = i58;
                    sjVar2.a0(i92, 0);
                    i2 = i4;
                    sjVar2.b0(i92, i2);
                }
            }
            sjVar = sjVar2;
        } else {
            z3 = z3;
            if (z) {
                ojVar.a();
            }
            e51 e51Var8 = this.F;
            int i93 = e51Var8.m - e51Var8.l;
            if (i93 > 0) {
                if (i93 > 0) {
                    ojVar.d(false);
                    e51 e51Var9 = ojVar.a.F;
                    if (e51Var9.c > 0) {
                        int i94 = e51Var9.i;
                        a60 a60Var6 = ojVar.d;
                        int i95 = a60Var6.b;
                        if ((i95 > 0 ? a60Var6.a[i95 - 1] : -2) != i94) {
                            if (!ojVar.c && ojVar.e) {
                                ojVar.d(false);
                                je jeVar8 = ojVar.b;
                                jeVar8.getClass();
                                jeVar8.a.u(sp0.c);
                                ojVar.c = true;
                            }
                            if (i94 > 0) {
                                j2 j2VarA3 = e51Var9.a(i94);
                                a60Var6.b(i94);
                                ojVar.d(false);
                                je jeVar9 = ojVar.b;
                                jeVar9.getClass();
                                rp0 rp0Var3 = rp0.c;
                                kq0 kq0Var8 = jeVar9.a;
                                kq0Var8.v(rp0Var3);
                                wk0.J(kq0Var8, 0, j2VarA3);
                                int i96 = kq0Var8.g;
                                int i97 = rp0Var3.a;
                                int iO5 = kq0.o(kq0Var8, i97);
                                int i98 = rp0Var3.b;
                                if (i96 != iO5 || kq0Var8.h != kq0.o(kq0Var8, i98)) {
                                    int i99 = 1;
                                    StringBuilder sb10 = new StringBuilder();
                                    int i100 = 0;
                                    int i101 = 0;
                                    while (i100 < i97) {
                                        if (((i99 << i100) & kq0Var8.g) != 0) {
                                            if (i101 > 0) {
                                                sb10.append(", ");
                                            }
                                            sb10.append(rp0Var3.b(i100));
                                            i101++;
                                        }
                                        i100++;
                                        i99 = 1;
                                    }
                                    String string11 = sb10.toString();
                                    StringBuilder sbQ5 = z1.q(string11, "StringBuilder().apply(builderAction).toString()");
                                    int i102 = 0;
                                    int i103 = 0;
                                    while (i102 < i98) {
                                        int i104 = i98;
                                        if (((1 << i102) & kq0Var8.h) != 0) {
                                            if (i101 > 0) {
                                                sbQ5.append(", ");
                                            }
                                            sbQ5.append(rp0Var3.c(i102));
                                            i103++;
                                        }
                                        i102++;
                                        i98 = i104;
                                    }
                                    String string12 = sbQ5.toString();
                                    g60.u(string12, "StringBuilder().apply(builderAction).toString()");
                                    StringBuilder sb11 = new StringBuilder("Error while pushing ");
                                    sb11.append(rp0Var3);
                                    sb11.append(". Not all arguments were provided. Missing ");
                                    z1.w(sb11, i101, " int arguments (", string11, ") and ");
                                    z1.y(sb11, i103, " object arguments (", string12, ").");
                                    throw null;
                                }
                                ojVar.c = true;
                            }
                        }
                    }
                    je jeVar10 = ojVar.b;
                    jeVar10.getClass();
                    eq0 eq0Var = eq0.c;
                    kq0 kq0Var9 = jeVar10.a;
                    kq0Var9.v(eq0Var);
                    wk0.I(kq0Var9, 0, i93);
                    int i105 = kq0Var9.g;
                    int i106 = eq0Var.a;
                    int iO6 = kq0.o(kq0Var9, i106);
                    int i107 = eq0Var.b;
                    if (i105 != iO6 || kq0Var9.h != kq0.o(kq0Var9, i107)) {
                        StringBuilder sb12 = new StringBuilder();
                        int i108 = 0;
                        for (int i109 = 0; i109 < i106; i109++) {
                            if (((1 << i109) & kq0Var9.g) != 0) {
                                if (i108 > 0) {
                                    sb12.append(", ");
                                }
                                sb12.append(eq0Var.b(i109));
                                i108++;
                            }
                        }
                        String string13 = sb12.toString();
                        StringBuilder sbQ6 = z1.q(string13, "StringBuilder().apply(builderAction).toString()");
                        int i110 = 0;
                        int i111 = 0;
                        while (i110 < i107) {
                            int i112 = i107;
                            if (((1 << i110) & kq0Var9.h) != 0) {
                                if (i108 > 0) {
                                    sbQ6.append(", ");
                                }
                                sbQ6.append(eq0Var.c(i110));
                                i111++;
                            }
                            i110++;
                            i107 = i112;
                        }
                        String string14 = sbQ6.toString();
                        g60.u(string14, "StringBuilder().apply(builderAction).toString()");
                        StringBuilder sb13 = new StringBuilder("Error while pushing ");
                        sb13.append(eq0Var);
                        sb13.append(". Not all arguments were provided. Missing ");
                        z1.w(sb13, i108, " int arguments (", string13, ") and ");
                        z1.y(sb13, i111, " object arguments (", string14, ").");
                        throw null;
                    }
                } else {
                    ojVar.getClass();
                }
            }
            int i113 = ojVar.a.F.i;
            a60 a60Var7 = ojVar.d;
            int i114 = a60Var7.b;
            if ((i114 > 0 ? a60Var7.a[i114 - 1] : -1) > i113) {
                hm.v("Missed recording an endGroup");
                throw null;
            }
            if ((i114 > 0 ? a60Var7.a[i114 - 1] : -1) == i113) {
                ojVar.d(false);
                a60Var7.a();
                je jeVar11 = ojVar.b;
                jeVar11.getClass();
                jeVar11.a.u(pp0.c);
            }
            sjVar = this;
            int i115 = sjVar.F.i;
            int i116 = i;
            if (i116 != sjVar.f0(i115)) {
                sjVar.b0(i115, i116);
            }
            if (z) {
                i116 = 1;
            }
            sjVar.F.d();
            ojVar.c();
            i2 = i116;
        }
        ArrayList arrayList9 = sjVar.h.d;
        vr0 vr0Var3 = (vr0) arrayList9.remove(arrayList9.size() - 1);
        if (vr0Var3 != null && !z3) {
            vr0Var3.c++;
        }
        sjVar.i = vr0Var3;
        sjVar.j = a60Var.a() + i2;
        sjVar.l = a60Var.a();
        sjVar.k = a60Var.a() + i2;
    }

    public final void q() {
        p(false);
        iv0 iv0VarY = y();
        if (iv0VarY != null) {
            int i = iv0VarY.a;
            if ((i & 1) != 0) {
                iv0VarY.a = i | 2;
            }
        }
    }

    public final void r() {
        p(true);
    }

    public final void s() {
        p(false);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0084 A[LOOP:0: B:19:0x0041->B:31:0x0084, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0088 A[EDGE_INSN: B:32:0x0088->B:33:0x0089 BREAK  A[LOOP:0: B:19:0x0041->B:31:0x0084]] */
    /* JADX WARN: Code duplicated, block: B:79:0x0088 A[SYNTHETIC] */
    public final iv0 t() {
        iv0 iv0Var;
        j2 j2VarA;
        hv0 hv0Var;
        d71 d71Var = this.D;
        if (d71Var.d.isEmpty()) {
            iv0Var = null;
        } else {
            ArrayList arrayList = d71Var.d;
            iv0Var = (iv0) arrayList.remove(arrayList.size() - 1);
        }
        if (iv0Var != null) {
            iv0Var.a &= -9;
        }
        if (iv0Var != null) {
            int i = this.A;
            ul0 ul0Var = iv0Var.f;
            if (ul0Var == null || (iv0Var.a & 16) != 0) {
                hv0Var = null;
                break;
            }
            Object[] objArr = ul0Var.b;
            int[] iArr = ul0Var.c;
            long[] jArr = ul0Var.a;
            int length = jArr.length - 2;
            if (length < 0) {
                hv0Var = null;
                break;
            }
            int i2 = 0;
            loop0: while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((j & 255) < 128) {
                            int i5 = (i2 << 3) + i4;
                            Object obj = objArr[i5];
                            if (iArr[i5] != i) {
                                hv0Var = new hv0(iv0Var, i, ul0Var, 0);
                                break loop0;
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 == 8) {
                        if (i2 == length) {
                            i2++;
                        }
                    }
                    hv0Var = null;
                    break;
                }
                if (i2 == length) {
                    hv0Var = null;
                    break;
                }
                i2++;
            }
            if (hv0Var != null) {
                je jeVar = this.L.b;
                jeVar.getClass();
                op0 op0Var = op0.c;
                kq0 kq0Var = jeVar.a;
                kq0Var.v(op0Var);
                wk0.J(kq0Var, 0, hv0Var);
                wk0.J(kq0Var, 1, this.g);
                int i6 = kq0Var.g;
                int i7 = op0Var.a;
                int iO = kq0.o(kq0Var, i7);
                int i8 = op0Var.b;
                if (i6 != iO || kq0Var.h != kq0.o(kq0Var, i8)) {
                    StringBuilder sb = new StringBuilder();
                    int i9 = 0;
                    for (int i10 = 0; i10 < i7; i10++) {
                        if ((kq0Var.g & (1 << i10)) != 0) {
                            if (i9 > 0) {
                                sb.append(", ");
                            }
                            sb.append(op0Var.b(i10));
                            i9++;
                        }
                    }
                    String string = sb.toString();
                    StringBuilder sbQ = z1.q(string, "StringBuilder().apply(builderAction).toString()");
                    int i11 = 0;
                    for (int i12 = 0; i12 < i8; i12++) {
                        if ((kq0Var.h & (1 << i12)) != 0) {
                            if (i9 > 0) {
                                sbQ.append(", ");
                            }
                            sbQ.append(op0Var.c(i12));
                            i11++;
                        }
                    }
                    String string2 = sbQ.toString();
                    g60.u(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb2 = new StringBuilder("Error while pushing ");
                    sb2.append(op0Var);
                    sb2.append(". Not all arguments were provided. Missing ");
                    z1.w(sb2, i9, " int arguments (", string, ") and ");
                    z1.y(sb2, i11, " object arguments (", string2, ").");
                    throw null;
                }
            }
        }
        iv0 iv0Var2 = null;
        if (iv0Var != null) {
            int i13 = iv0Var.a;
            if ((i13 & 16) == 0 && ((i13 & 1) != 0 || this.p)) {
                if (iv0Var.c == null) {
                    if (this.O) {
                        h51 h51Var = this.H;
                        j2VarA = h51Var.b(h51Var.v);
                    } else {
                        e51 e51Var = this.F;
                        j2VarA = e51Var.a(e51Var.i);
                    }
                    iv0Var.c = j2VarA;
                }
                iv0Var.a &= -5;
                iv0Var2 = iv0Var;
            }
        }
        p(false);
        return iv0Var2;
    }

    public final void u() {
        p(false);
        this.b.b();
        p(false);
        oj ojVar = this.L;
        if (ojVar.c) {
            ojVar.d(false);
            ojVar.d(false);
            je jeVar = ojVar.b;
            jeVar.getClass();
            jeVar.a.u(pp0.c);
            ojVar.c = false;
        }
        ojVar.b();
        if (!(ojVar.d.b == 0)) {
            hm.v("Missed recording an endGroup()");
            throw null;
        }
        if (!this.h.d.isEmpty()) {
            hm.v("Start/end imbalance");
            throw null;
        }
        i();
        this.F.c();
        this.v = this.w.a() != 0;
    }

    public final void v(boolean z, vr0 vr0Var) {
        this.h.d.add(this.i);
        this.i = vr0Var;
        int i = this.k;
        a60 a60Var = this.m;
        a60Var.b(i);
        a60Var.b(this.l);
        a60Var.b(this.j);
        if (z) {
            this.j = 0;
        }
        this.k = 0;
        this.l = 0;
    }

    public final void w() {
        f51 f51Var = new f51();
        if (this.B) {
            f51Var.b();
        }
        if (this.b.c()) {
            f51Var.m = new ml0();
        }
        this.G = f51Var;
        h51 h51VarD = f51Var.d();
        h51VarD.e(true);
        this.H = h51VarD;
    }

    public final zr0 x() {
        return m();
    }

    public final iv0 y() {
        if (this.z == 0) {
            d71 d71Var = this.D;
            if (!d71Var.d.isEmpty()) {
                return (iv0) r71.c(1, d71Var.d);
            }
        }
        return null;
    }

    public final boolean z() {
        iv0 iv0VarY;
        return (B() && !this.v && ((iv0VarY = y()) == null || (iv0VarY.a & 4) == 0)) ? false : true;
    }
}
