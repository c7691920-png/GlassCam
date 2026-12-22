package defpackage;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.a;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class qa0 extends s70 implements gx {
    public final /* synthetic */ za0 e;
    public final /* synthetic */ ar0 f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ j70 h;
    public final /* synthetic */ y7 i;
    public final /* synthetic */ int j;
    public final /* synthetic */ gl k;
    public final /* synthetic */ h9 l;
    public final /* synthetic */ i9 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa0(za0 za0Var, ar0 ar0Var, boolean z, j70 j70Var, y7 y7Var, u7 u7Var, boolean z2, int i, gl glVar, c30 c30Var, h9 h9Var, i9 i9Var) {
        super(2);
        this.e = za0Var;
        this.f = ar0Var;
        this.g = z;
        this.h = j70Var;
        this.i = y7Var;
        this.j = i;
        this.k = glVar;
        this.l = h9Var;
        this.m = i9Var;
    }

    /* JADX WARN: Code duplicated, block: B:293:0x0661  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v19, types: [java.lang.Object, java.util.Collection, java.util.List] */
    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        v50 v50Var;
        List list;
        long j;
        int i;
        int i2;
        int i3;
        int i4;
        ta0 ta0Var;
        int i5;
        float f;
        List arrayList;
        List list2;
        int i6;
        int i7;
        ArrayList arrayList2;
        int i8;
        boolean z;
        ArrayList arrayList3;
        float f2;
        ta0 ta0Var2;
        int i9;
        za0 za0Var;
        ArrayList arrayList4;
        r81 r81Var;
        sa0 sa0Var;
        ta0 ta0Var3;
        float f3;
        ta0 ta0Var4;
        Object obj3;
        int i10;
        Object obj4;
        int iMin;
        int i11;
        ta0 ta0Var5;
        Object obj5;
        int i12;
        u90 u90Var = (u90) obj;
        long j2 = ((rk) obj2).a;
        za0 za0Var2 = this.e;
        za0Var2.r.getValue();
        boolean z2 = za0Var2.b || u90Var.e.z();
        Orientation orientation = Orientation.d;
        hm.s(j2, orientation);
        LayoutDirection layoutDirection = u90Var.e.getLayoutDirection();
        ar0 ar0Var = this.f;
        int iH = u90Var.e.h(ar0Var.a(layoutDirection));
        int iH2 = u90Var.e.h(ar0Var.b(u90Var.e.getLayoutDirection()));
        int iH3 = u90Var.e.h(ar0Var.b);
        r81 r81Var2 = u90Var.e;
        int iH4 = r81Var2.h(ar0Var.d);
        int i13 = iH3 + iH4;
        int i14 = iH + iH2;
        boolean z3 = this.g;
        int i15 = z3 ? z3 ? iH4 : iH2 : iH3;
        int i16 = i13 - i15;
        long jW = hm.W(j2, -i14, -i13);
        ma0 ma0Var = (ma0) this.h.a();
        int i17 = i15;
        f90 f90Var = ma0Var.c;
        int iH5 = rk.h(jW);
        int iG = rk.g(jW);
        f90Var.a.h(iH5);
        f90Var.b.h(iG);
        y7 y7Var = this.i;
        if (y7Var == null) {
            throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
        }
        int iH6 = r81Var2.h(y7Var.a());
        int i18 = ma0Var.b.b().d;
        int iG2 = rk.g(j2) - i13;
        u90 u90Var2 = u90Var;
        pa0 pa0Var = new pa0(jW, ma0Var, u90Var, i18, iH6, this.l, this.m, this.g, i17, i16, (!z3 || iG2 > 0) ? vi1.d(iH, iH3) : vi1.d(iH, iH3 + iG2), this.e);
        r51 r51VarM = en0.m();
        ex exVarF = r51VarM != null ? r51VarM.f() : null;
        r51 r51VarS = en0.s(r51VarM);
        try {
            ef efVar = za0Var2.d;
            int iG3 = ((or0) efVar.b).g();
            int iQ = yi0.q(iG3, ma0Var, efVar.d);
            if (iG3 != iQ) {
                ((or0) efVar.b).h(iQ);
                ((v90) efVar.e).a(iG3);
            }
            int iG4 = ((or0) efVar.c).g();
            en0.A(r51VarM, r51VarS, exVarF);
            x90 x90Var = za0Var2.q;
            fa faVar = za0Var2.n;
            if (faVar.a.l() || !x90Var.d.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                lm0 lm0Var = faVar.a;
                if (!lm0Var.l()) {
                    v50Var = v50.g;
                } else {
                    if (lm0Var.k()) {
                        throw new NoSuchElementException("MutableVector is empty.");
                    }
                    Object[] objArr = lm0Var.d;
                    int i19 = ((g90) objArr[0]).a;
                    int i20 = lm0Var.f;
                    if (i20 > 0) {
                        int i21 = 0;
                        do {
                            int i22 = ((g90) objArr[i21]).a;
                            if (i22 < i19) {
                                i19 = i22;
                            }
                            i21++;
                        } while (i21 < i20);
                    }
                    if (i19 < 0) {
                        throw new IllegalArgumentException("negative minIndex");
                    }
                    if (lm0Var.k()) {
                        throw new NoSuchElementException("MutableVector is empty.");
                    }
                    Object[] objArr2 = lm0Var.d;
                    int i23 = ((g90) objArr2[0]).b;
                    int i24 = lm0Var.f;
                    if (i24 > 0) {
                        int i25 = 0;
                        do {
                            int i26 = ((g90) objArr2[i25]).b;
                            if (i26 > i23) {
                                i23 = i26;
                            }
                            i25++;
                        } while (i25 < i24);
                    }
                    v50Var = new v50(i19, Math.min(i23, ma0Var.d() - 1), 1);
                }
                int size = x90Var.d.size();
                for (int i27 = 0; i27 < size; i27++) {
                    w90 w90Var = (w90) x90Var.get(i27);
                    int iQ2 = yi0.q(w90Var.c.g(), ma0Var, w90Var.a);
                    int i28 = v50Var.d;
                    if ((iQ2 > v50Var.e || i28 > iQ2) && iQ2 >= 0 && iQ2 < ma0Var.d()) {
                        arrayList5.add(Integer.valueOf(iQ2));
                    }
                }
                int i29 = v50Var.d;
                int i30 = v50Var.e;
                if (i29 <= i30) {
                    while (true) {
                        arrayList5.add(Integer.valueOf(i29));
                        if (i29 == i30) {
                            break;
                        }
                        i29++;
                    }
                }
                list = arrayList5;
            } else {
                list = qr.d;
            }
            float fFloatValue = (r81Var2.z() || !z2) ? za0Var2.g : ((Number) za0Var2.v.e.getValue()).floatValue();
            boolean z4 = r81Var2.z();
            sa0 sa0Var2 = za0Var2.c;
            if (i17 < 0) {
                throw new IllegalArgumentException("invalid beforeContentPadding");
            }
            if (i16 < 0) {
                throw new IllegalArgumentException("invalid afterContentPadding");
            }
            qr qrVar = qr.d;
            rr rrVar = rr.d;
            gl glVar = this.k;
            float f4 = fFloatValue;
            a aVar = za0Var2.m;
            if (i18 <= 0) {
                int iJ = rk.j(jW);
                int i31 = rk.i(jW);
                aVar.c(iJ, i31, new ArrayList(), ma0Var.d, pa0Var, z4, 1, z2, 0, 0);
                if (!z4) {
                    aVar.b();
                    if (!z50.a(0L, 0L)) {
                        int iZ = hm.z(jW, (int) 0);
                        i31 = hm.y(jW, (int) 0);
                        iJ = iZ;
                    }
                }
                r81Var = r81Var2;
                sa0Var = new sa0(null, 0, false, 0.0f, r81Var2.D(hm.z(j2, iJ + i14), hm.y(j2, i31 + i13), rrVar, ra0.f), 0.0f, false, glVar, u90Var2, pa0Var.c, qrVar, -i17, iG2 + i16, 0, orientation, i16, iH6);
                za0Var = za0Var2;
            } else {
                int i32 = iG4;
                int i33 = iG2;
                if (iQ >= i18) {
                    iQ = i18 - 1;
                    i32 = 0;
                }
                int iRound = Math.round(f4);
                int i34 = i32 - iRound;
                if (iQ == 0 && i34 < 0) {
                    iRound += i34;
                    i34 = 0;
                }
                b8 b8Var = new b8();
                int i35 = -i17;
                int i36 = i35 + (iH6 < 0 ? iH6 : 0);
                int i37 = i34 + i36;
                int iMax = 0;
                while (true) {
                    j = pa0Var.c;
                    if (i37 >= 0 || iQ <= 0) {
                        break;
                    }
                    a aVar2 = aVar;
                    int i38 = iQ - 1;
                    ta0 ta0VarA = pa0Var.a(j, i38);
                    b8Var.add(0, ta0VarA);
                    iMax = Math.max(iMax, ta0VarA.n);
                    i37 += ta0VarA.m;
                    iQ = i38;
                    aVar = aVar2;
                }
                a aVar3 = aVar;
                if (i37 < i36) {
                    iRound += i37;
                    i37 = i36;
                }
                int i39 = iRound;
                int i40 = i37 - i36;
                int i41 = i33 + i16;
                int i42 = iMax;
                int i43 = i41 >= 0 ? i41 : 0;
                int i44 = i40;
                int i45 = -i40;
                int i46 = iQ;
                int i47 = 0;
                boolean z5 = false;
                while (i47 < b8Var.f) {
                    if (i45 >= i43) {
                        b8Var.b(i47);
                        z5 = true;
                    } else {
                        i46++;
                        i45 += ((ta0) b8Var.get(i47)).m;
                        i47++;
                    }
                }
                int iMax2 = i42;
                boolean z6 = z5;
                int i48 = i46;
                while (i48 < i18 && (i45 < i43 || i45 <= 0 || b8Var.isEmpty())) {
                    int i49 = i43;
                    ta0 ta0VarA2 = pa0Var.a(j, i48);
                    List list3 = list;
                    int i50 = ta0VarA2.m;
                    int i51 = i45 + i50;
                    if (i51 <= i36) {
                        i12 = i51;
                        if (i48 != i18 - 1) {
                            i44 -= i50;
                            iQ = i48 + 1;
                            z6 = true;
                        }
                        i48++;
                        i43 = i49;
                        list = list3;
                        i45 = i12;
                    } else {
                        i12 = i51;
                    }
                    int iMax3 = Math.max(iMax2, ta0VarA2.n);
                    b8Var.addLast(ta0VarA2);
                    iMax2 = iMax3;
                    i48++;
                    i43 = i49;
                    list = list3;
                    i45 = i12;
                }
                List list4 = list;
                if (i45 < i33) {
                    int i52 = i33 - i45;
                    i45 += i52;
                    i4 = i44 - i52;
                    while (i4 < i17 && iQ > 0) {
                        int i53 = iQ - 1;
                        int i54 = i48;
                        ta0 ta0VarA3 = pa0Var.a(j, i53);
                        b8Var.add(0, ta0VarA3);
                        iMax2 = Math.max(iMax2, ta0VarA3.n);
                        i4 += ta0VarA3.m;
                        iQ = i53;
                        i48 = i54;
                    }
                    i = i48;
                    i2 = i39;
                    int i55 = i2 + i52;
                    if (i4 < 0) {
                        i45 += i4;
                        i3 = i55 + i4;
                        i4 = 0;
                    } else {
                        i3 = i55;
                    }
                } else {
                    i = i48;
                    i2 = i39;
                    i3 = i2;
                    i4 = i44;
                }
                int i56 = iMax2;
                float f5 = (Integer.signum(Math.round(f4)) != Integer.signum(i3) || Math.abs(Math.round(f4)) < Math.abs(i3)) ? f4 : i3;
                float f6 = f4 - f5;
                float f7 = (!z4 || i3 <= i2 || f6 > 0.0f) ? 0.0f : (i3 - i2) + f6;
                if (i4 < 0) {
                    throw new IllegalArgumentException("negative currentFirstItemScrollOffset");
                }
                int i57 = -i4;
                ta0 ta0Var6 = (ta0) b8Var.first();
                if (i17 > 0 || iH6 < 0) {
                    int i58 = b8Var.f;
                    ta0 ta0Var7 = ta0Var6;
                    int i59 = 0;
                    while (i59 < i58) {
                        int i60 = ((ta0) b8Var.get(i59)).m;
                        if (i4 == 0 || i60 > i4) {
                            break;
                        }
                        int i61 = i58;
                        if (i59 == mg.Z(b8Var)) {
                            break;
                        }
                        i4 -= i60;
                        i59++;
                        ta0Var7 = (ta0) b8Var.get(i59);
                        i58 = i61;
                    }
                    ta0Var = ta0Var7;
                } else {
                    ta0Var = ta0Var6;
                }
                int i62 = this.j;
                int iMax4 = Math.max(0, iQ - i62);
                int i63 = iQ - 1;
                if (iMax4 <= i63) {
                    List arrayList6 = null;
                    while (true) {
                        if (arrayList6 == null) {
                            arrayList6 = new ArrayList();
                        }
                        i5 = i4;
                        f = f7;
                        arrayList = arrayList6;
                        arrayList.add(pa0Var.a(j, i63));
                        if (i63 == iMax4) {
                            break;
                        }
                        i63--;
                        arrayList6 = arrayList;
                        f7 = f;
                        i4 = i5;
                    }
                } else {
                    i5 = i4;
                    f = f7;
                    arrayList = null;
                }
                int size2 = list4.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i64 = size2 - 1;
                        list2 = list4;
                        int iIntValue = ((Number) list2.get(size2)).intValue();
                        if (iIntValue < iMax4) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(pa0Var.a(j, iIntValue));
                        }
                        if (i64 < 0) {
                            break;
                        }
                        list4 = list2;
                        size2 = i64;
                    }
                } else {
                    list2 = list4;
                }
                if (arrayList == null) {
                    arrayList = qrVar;
                }
                int iMax5 = i56;
                int i65 = 0;
                for (int size3 = arrayList.size(); i65 < size3; size3 = size3) {
                    iMax5 = Math.max(iMax5, ((ta0) arrayList.get(i65)).n);
                    i65++;
                }
                int i66 = i18 - 1;
                int iMin2 = Math.min(((ta0) lg.m0(b8Var)).a + i62, i66);
                int i67 = ((ta0) lg.m0(b8Var)).a + 1;
                if (i67 <= iMin2) {
                    ArrayList arrayList7 = null;
                    while (true) {
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                        }
                        i6 = i33;
                        i7 = iMax5;
                        arrayList2 = arrayList7;
                        arrayList2.add(pa0Var.a(j, i67));
                        if (i67 == iMin2) {
                            break;
                        }
                        i67++;
                        arrayList7 = arrayList2;
                        iMax5 = i7;
                        i33 = i6;
                    }
                } else {
                    i6 = i33;
                    i7 = iMax5;
                    arrayList2 = null;
                }
                if (!z4 || sa0Var2 == null) {
                    i8 = i45;
                    z = z4;
                    arrayList = arrayList;
                    arrayList3 = arrayList2;
                } else {
                    ?? r13 = sa0Var2.j;
                    if (r13.isEmpty()) {
                        i8 = i45;
                        z = z4;
                        arrayList = arrayList;
                        arrayList3 = arrayList2;
                    } else {
                        z = z4;
                        ArrayList arrayList8 = arrayList2;
                        int size4 = r13.size() - 1;
                        while (true) {
                            if (-1 >= size4) {
                                ta0Var3 = null;
                                break;
                            }
                            if (((ta0) r13.get(size4)).a > iMin2 && (size4 == 0 || ((ta0) r13.get(size4 - 1)).a <= iMin2)) {
                                ta0Var3 = (ta0) r13.get(size4);
                                break;
                            }
                            size4--;
                        }
                        ta0 ta0Var8 = (ta0) lg.m0(r13);
                        if (ta0Var3 != null && (i11 = ta0Var3.a) <= (iMin = Math.min(ta0Var8.a, i66))) {
                            arrayList3 = arrayList8;
                            while (true) {
                                i8 = i45;
                                if (arrayList3 != null) {
                                    int size5 = arrayList3.size();
                                    int i68 = 0;
                                    while (true) {
                                        if (i68 >= size5) {
                                            obj5 = null;
                                            break;
                                        }
                                        obj5 = arrayList3.get(i68);
                                        int i69 = size5;
                                        if (((ta0) obj5).a == i11) {
                                            break;
                                        }
                                        i68++;
                                        size5 = i69;
                                    }
                                    ta0Var5 = (ta0) obj5;
                                } else {
                                    ta0Var5 = null;
                                }
                                if (ta0Var5 == null) {
                                    if (arrayList3 == null) {
                                        arrayList3 = new ArrayList();
                                    }
                                    arrayList3.add(pa0Var.a(j, i11));
                                }
                                if (i11 == iMin) {
                                    break;
                                }
                                i11++;
                                arrayList = arrayList;
                                i45 = i8;
                            }
                        } else {
                            i8 = i45;
                            arrayList = arrayList;
                            arrayList3 = arrayList8;
                        }
                        float f8 = ((sa0Var2.l - ta0Var8.k) - ta0Var8.l) - f5;
                        if (f8 > 0.0f) {
                            int i70 = ta0Var8.a + 1;
                            int i71 = 0;
                            while (i70 < i18 && i71 < f8) {
                                if (i70 <= iMin2) {
                                    int iA = b8Var.a();
                                    int i72 = 0;
                                    while (true) {
                                        if (i72 >= iA) {
                                            f3 = f8;
                                            obj4 = null;
                                            break;
                                        }
                                        obj4 = b8Var.get(i72);
                                        f3 = f8;
                                        if (((ta0) obj4).a == i70) {
                                            break;
                                        }
                                        i72++;
                                        f8 = f3;
                                    }
                                    ta0Var4 = (ta0) obj4;
                                } else {
                                    f3 = f8;
                                    if (arrayList3 != null) {
                                        int size6 = arrayList3.size();
                                        int i73 = 0;
                                        while (true) {
                                            if (i73 >= size6) {
                                                obj3 = null;
                                                break;
                                            }
                                            obj3 = arrayList3.get(i73);
                                            if (((ta0) obj3).a == i70) {
                                                break;
                                            }
                                            i73++;
                                        }
                                        ta0Var4 = (ta0) obj3;
                                    } else {
                                        ta0Var4 = null;
                                    }
                                }
                                if (ta0Var4 != null) {
                                    i70++;
                                    i10 = ta0Var4.m;
                                } else {
                                    if (arrayList3 == null) {
                                        arrayList3 = new ArrayList();
                                    }
                                    arrayList3.add(pa0Var.a(j, i70));
                                    i70++;
                                    i10 = ((ta0) lg.m0(arrayList3)).m;
                                }
                                i71 += i10;
                                f8 = f3;
                            }
                        }
                    }
                }
                if (arrayList3 != null && ((ta0) lg.m0(arrayList3)).a > iMin2) {
                    iMin2 = ((ta0) lg.m0(arrayList3)).a;
                }
                int size7 = list2.size();
                for (int i74 = 0; i74 < size7; i74++) {
                    int iIntValue2 = ((Number) list2.get(i74)).intValue();
                    if (iIntValue2 > iMin2) {
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        arrayList3.add(pa0Var.a(j, iIntValue2));
                    }
                }
                List list5 = arrayList3 == null ? qrVar : arrayList3;
                int size8 = list5.size();
                int iMax6 = i7;
                for (int i75 = 0; i75 < size8; i75++) {
                    iMax6 = Math.max(iMax6, ((ta0) list5.get(i75)).n);
                }
                boolean z7 = g60.p(ta0Var, b8Var.first()) && arrayList.isEmpty() && list5.isEmpty();
                int iZ2 = hm.z(
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x06df: INVOKE (r4v24 'iZ2' int) = (r34v1 ?? I:??[long, double]), (r15v28 'iMax6' int) STATIC call: hm.z(long, int):int A[DECLARE_VAR, MD:(long, int):int (m)] in method: qa0.f(java.lang.Object, java.lang.Object):java.lang.Object, file: classes.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                    	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                    	at java.base/java.util.ArrayList.forEach(Unknown Source)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                    	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                    	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                    	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                    	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                    	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r34v1 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 2394
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.qa0.f(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }
