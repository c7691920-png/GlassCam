package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class go0 {
    public static final long a(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final boolean b(int i, int i2) {
        return i == i2;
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
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [lm0] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [lm0] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    public static final fd1 c(mn mnVar, Object obj) {
        xj xjVar;
        ok0 ok0Var = ((ok0) mnVar).d;
        if (!ok0Var.p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        ok0 ok0Var2 = ok0Var.h;
        l80 l80VarU = g60.U(mnVar);
        while (l80VarU != null) {
            if ((((ok0) l80VarU.B.f).g & 262144) != 0) {
                while (ok0Var2 != null) {
                    if ((ok0Var2.f & 262144) != 0) {
                        ?? N = ok0Var2;
                        ?? lm0Var = 0;
                        while (N != 0) {
                            if (N instanceof fd1) {
                                fd1 fd1Var = (fd1) N;
                                if (obj.equals(fd1Var.s())) {
                                    return fd1Var;
                                }
                            } else if ((N.f & 262144) != 0 && (N instanceof nn)) {
                                ok0 ok0Var3 = ((nn) N).r;
                                int i = 0;
                                N = N;
                                lm0Var = lm0Var;
                                while (ok0Var3 != null) {
                                    if ((ok0Var3.f & 262144) != 0) {
                                        i++;
                                        lm0Var = lm0Var;
                                        if (i == 1) {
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
                                if (i == 1) {
                                }
                            }
                            N = g60.n(lm0Var);
                        }
                    }
                    ok0Var2 = ok0Var2.h;
                }
            }
            l80VarU = l80VarU.s();
            ok0Var2 = (l80VarU == null || (xjVar = l80VarU.B) == null) ? null : (o91) xjVar.e;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [fd1, java.lang.Object, mn] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [ok0] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [ok0] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [lm0] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [lm0] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public static final fd1 d(fd1 fd1Var) {
        xj xjVar;
        ok0 ok0Var = ((ok0) fd1Var).d;
        if (!ok0Var.p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        ok0 ok0Var2 = ok0Var.h;
        l80 l80VarU = g60.U(fd1Var);
        while (l80VarU != null) {
            if ((((ok0) l80VarU.B.f).g & 262144) != 0) {
                while (ok0Var2 != null) {
                    if ((ok0Var2.f & 262144) != 0) {
                        ?? N = ok0Var2;
                        ?? lm0Var = 0;
                        while (N != 0) {
                            if (N instanceof fd1) {
                                fd1 fd1Var2 = (fd1) N;
                                if (g60.p(fd1Var.s(), fd1Var2.s()) && hm.o(fd1Var, fd1Var2)) {
                                    return fd1Var2;
                                }
                            } else if ((N.f & 262144) != 0 && (N instanceof nn)) {
                                ok0 ok0Var3 = ((nn) N).r;
                                int i = 0;
                                N = N;
                                lm0Var = lm0Var;
                                while (ok0Var3 != null) {
                                    if ((ok0Var3.f & 262144) != 0) {
                                        i++;
                                        lm0Var = lm0Var;
                                        if (i == 1) {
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
                                if (i == 1) {
                                }
                            }
                            N = g60.n(lm0Var);
                        }
                    }
                    ok0Var2 = ok0Var2.h;
                }
            }
            l80VarU = l80VarU.s();
            ok0Var2 = (l80VarU == null || (xjVar = l80VarU.B) == null) ? null : (o91) xjVar.e;
        }
        return null;
    }

    public static final rb0 e(View view) {
        g60.v(view, "<this>");
        return (rb0) s21.E(s21.G(s21.F(view, we1.o), we1.p));
    }

    public static final long f(long j) {
        if (j != 9205357640488583168L) {
            return wk0.a(Float.intBitsToFloat((int) (j >> 32)) / 2.0f, Float.intBitsToFloat((int) (j & 4294967295L)) / 2.0f);
        }
        throw new IllegalStateException("Size is unspecified");
    }

    public static final s11 g(Object obj) {
        if (obj != g60.b) {
            return (s11) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    public static final boolean h(Object obj) {
        return obj == g60.b;
    }

    public static dj0 i(py0 py0Var, int i, int i2, int i3, int i4, int i5, ej0 ej0Var, List list, vs0[] vs0VarArr, int i6) throws Throwable {
        int i7;
        int[] iArr;
        String str;
        float f;
        String str2;
        String str3;
        String str4;
        long j;
        int i8;
        int i9;
        py0 py0Var2;
        int i10;
        int i11;
        int iN;
        int i12;
        long j2;
        boolean z;
        int i13 = i6;
        long j3 = i5;
        int[] iArr2 = new int[i13];
        float f2 = 0.0f;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int iMin = 0;
        int i17 = 0;
        while (i14 < i13) {
            zi0 zi0Var = (zi0) list.get(i14);
            float fG = eo0.g(eo0.f(zi0Var));
            if (fG > 0.0f) {
                f2 += fG;
                i15++;
                j3 = j3;
            } else {
                int i18 = i3 - i16;
                vs0 vs0VarB = vs0VarArr[i14];
                if (vs0VarB == null) {
                    vs0VarB = zi0Var.b(py0Var.i(0, i3 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i18 < 0 ? 0 : i18, i4, false));
                } else {
                    j3 = j3;
                }
                vs0 vs0Var = vs0VarB;
                int iE = py0Var.e(vs0Var);
                int iJ = py0Var.j(vs0Var);
                iArr2[i14] = iE;
                int i19 = i18 - iE;
                if (i19 < 0) {
                    i19 = 0;
                }
                iMin = Math.min(i5, i19);
                i16 += iE + iMin;
                int iMax = Math.max(i17, iJ);
                vs0VarArr[i14] = vs0Var;
                i17 = iMax;
            }
            i14++;
            i13 = i6;
            j3 = j3;
        }
        long j4 = j3;
        int i20 = i17;
        if (i15 == 0) {
            i11 = i16 - iMin;
            i8 = i;
            py0Var2 = py0Var;
            i9 = i20;
            iArr = iArr2;
            i10 = 0;
            iN = 0;
        } else {
            int i21 = i3 != Integer.MAX_VALUE ? i3 : i;
            long j5 = j4 * ((long) (i15 - 1));
            long j6 = ((long) (i21 - i16)) - j5;
            if (j6 < 0) {
                j6 = 0;
            }
            float f3 = j6 / f2;
            long jRound = j6;
            int i22 = 0;
            while (true) {
                i7 = i20;
                iArr = iArr2;
                str = "weightedSize ";
                f = f2;
                str2 = "weightChildrenCount ";
                str3 = "totalWeight ";
                str4 = "arrangementSpacingPx ";
                j = j6;
                if (i22 >= i6) {
                    break;
                }
                float fG2 = eo0.g(eo0.f((zi0) list.get(i22)));
                long j7 = j5;
                float f4 = f3 * fG2;
                try {
                    jRound -= (long) Math.round(f4);
                    i22++;
                    i20 = i7;
                    iArr2 = iArr;
                    f2 = f;
                    j6 = j;
                    j5 = j7;
                } catch (IllegalArgumentException e) {
                    throw new IllegalArgumentException("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/297974033 mainAxisMax " + i3 + "mainAxisMin " + i + "targetSpace " + i21 + "arrangementSpacingPx " + j4 + "weightChildrenCount " + i15 + "fixedSpace " + i16 + "arrangementSpacingTotal " + j7 + "remainingToTarget " + j + str3 + f + "weightUnitSpace " + f3 + "itemWeight " + fG2 + str + f4).initCause(e);
                }
            }
            i8 = i;
            long j8 = j5;
            long j9 = j4;
            String str5 = "weightUnitSpace ";
            long j10 = j;
            String str6 = "remainingToTarget ";
            String str7 = "fixedSpace ";
            int i23 = i16;
            int i24 = 0;
            int i25 = 0;
            String str8 = "arrangementSpacingTotal ";
            i9 = i7;
            while (i24 < i6) {
                if (vs0VarArr[i24] == null) {
                    zi0 zi0Var2 = (zi0) list.get(i24);
                    qy0 qy0VarF = eo0.f(zi0Var2);
                    int i26 = i15;
                    float fG3 = eo0.g(qy0VarF);
                    if (fG3 <= 0.0f) {
                        throw new IllegalStateException("All weights <= 0 should have placeables");
                    }
                    String str9 = str2;
                    int iSignum = Long.signum(jRound);
                    long j11 = j9;
                    jRound -= (long) iSignum;
                    float f5 = f3 * fG3;
                    int iMax2 = Math.max(0, Math.round(f5) + iSignum);
                    if (qy0VarF != null) {
                        try {
                            z = qy0VarF.b;
                        } catch (IllegalArgumentException e2) {
                            e = e2;
                            f3 = f3;
                            str4 = str4;
                            fG3 = fG3;
                            str6 = str6;
                            throw new IllegalArgumentException("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax " + i3 + "mainAxisMin " + i8 + "targetSpace " + i21 + str4 + j11 + str9 + i26 + str7 + i23 + str8 + j8 + str6 + j10 + str3 + f + str5 + f3 + "weight " + fG3 + str + f5 + "crossAxisDesiredSize nullremainderUnit " + iSignum + "childMainAxisSize " + iMax2).initCause(e);
                        }
                    } else {
                        z = true;
                    }
                    try {
                        vs0 vs0VarB2 = zi0Var2.b(py0Var.i((!z || iMax2 == Integer.MAX_VALUE) ? 0 : iMax2, iMax2, i4, true));
                        int iE2 = py0Var.e(vs0VarB2);
                        int iJ2 = py0Var.j(vs0VarB2);
                        iArr[i24] = iE2;
                        i25 += iE2;
                        int iMax3 = Math.max(i9, iJ2);
                        vs0VarArr[i24] = vs0VarB2;
                        i9 = iMax3;
                        i12 = i26;
                        str2 = str9;
                        j2 = j11;
                        str4 = str4;
                    } catch (IllegalArgumentException e3) {
                        e = e3;
                        throw new IllegalArgumentException("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax " + i3 + "mainAxisMin " + i8 + "targetSpace " + i21 + str4 + j11 + str9 + i26 + str7 + i23 + str8 + j8 + str6 + j10 + str3 + f + str5 + f3 + "weight " + fG3 + str + f5 + "crossAxisDesiredSize nullremainderUnit " + iSignum + "childMainAxisSize " + iMax2).initCause(e);
                    }
                } else {
                    i12 = i15;
                    str6 = str6;
                    j2 = j9;
                }
                i24++;
                i15 = i12;
                j8 = j8;
                j10 = j10;
                str = str;
                str5 = str5;
                str3 = str3;
                str7 = str7;
                f = f;
                j9 = j2;
                str6 = str6;
                i23 = i23;
                f3 = f3;
                str8 = str8;
            }
            py0Var2 = py0Var;
            int i27 = i23;
            i10 = 0;
            i11 = i27;
            iN = vn0.n((int) (((long) i25) + j8), 0, i3 - i27);
        }
        int i28 = iN + i11;
        if (i28 < 0) {
            i28 = i10;
        }
        int iMax4 = Math.max(i28, i8);
        int iMax5 = Math.max(i9, Math.max(i2, i10));
        int[] iArr3 = new int[i6];
        for (int i29 = i10; i29 < i6; i29++) {
            iArr3[i29] = i10;
        }
        py0Var2.f(iMax4, ej0Var, iArr, iArr3);
        return py0Var.a(vs0VarArr, ej0Var, iArr3, iMax4, iMax5);
    }

    public static final long j(float f, long j) {
        return (Float.isNaN(f) || f >= 1.0f) ? j : sg.b(sg.d(j) * f, j);
    }

    public static final or0 k(int i) {
        int i2 = u1.b;
        or0 or0Var = new or0();
        z51 z51Var = new z51(i);
        if (x51.a.g() != null) {
            z51 z51Var2 = new z51(i);
            z51Var2.a = 1;
            z51Var.b = z51Var2;
        }
        or0Var.e = z51Var;
        return or0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void l(ok0 ok0Var, cx cxVar) {
        ho0 ho0Var = ok0Var.j;
        if (ho0Var == null) {
            ho0Var = new ho0((fo0) ok0Var);
            ok0Var.j = ho0Var;
        }
        g60.V(ok0Var).getSnapshotObserver().a(ho0Var, ra0.k, cxVar);
    }

    public static final Rect m(w50 w50Var) {
        return new Rect(w50Var.a, w50Var.b, w50Var.c, w50Var.d);
    }

    public static final Rect n(vv0 vv0Var) {
        return new Rect((int) vv0Var.a, (int) vv0Var.b, (int) vv0Var.c, (int) vv0Var.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [fd1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0, types: [ex] */
    /* JADX WARN: Type inference failed for: r7v10, types: [ok0] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [ok0] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [lm0] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [lm0] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final void o(fd1 fd1Var, ex exVar) {
        ok0 ok0Var = ((ok0) fd1Var).d;
        if (!ok0Var.p) {
            g60.Z("visitSubtreeIf called on an unattached node");
            throw null;
        }
        lm0 lm0Var = new lm0(new ok0[16]);
        ok0 ok0Var2 = ok0Var.i;
        if (ok0Var2 == null) {
            g60.i(lm0Var, ok0Var);
        } else {
            lm0Var.b(ok0Var2);
        }
        while (lm0Var.l()) {
            ok0 ok0Var3 = (ok0) lm0Var.n(lm0Var.f - 1);
            if ((ok0Var3.g & 262144) != 0) {
                ok0 ok0Var4 = ok0Var3;
                while (true) {
                    if (ok0Var4 != null) {
                        if ((ok0Var4.f & 262144) != 0) {
                            ?? lm0Var2 = 0;
                            ?? N = ok0Var4;
                            while (N != 0) {
                                if (N instanceof fd1) {
                                    fd1 fd1Var2 = (fd1) N;
                                    TraversableNode$Companion$TraverseDescendantsAction traversableNode$Companion$TraverseDescendantsAction = (g60.p(fd1Var.s(), fd1Var2.s()) && hm.o(fd1Var, fd1Var2)) ? (TraversableNode$Companion$TraverseDescendantsAction) exVar.g(fd1Var2) : TraversableNode$Companion$TraverseDescendantsAction.d;
                                    if (traversableNode$Companion$TraverseDescendantsAction != TraversableNode$Companion$TraverseDescendantsAction.f) {
                                        if (traversableNode$Companion$TraverseDescendantsAction == TraversableNode$Companion$TraverseDescendantsAction.e) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((N.f & 262144) != 0 && (N instanceof nn)) {
                                    ok0 ok0Var5 = ((nn) N).r;
                                    int i = 0;
                                    N = N;
                                    lm0Var2 = lm0Var2;
                                    while (ok0Var5 != null) {
                                        if ((ok0Var5.f & 262144) != 0) {
                                            i++;
                                            lm0Var2 = lm0Var2;
                                            if (i == 1) {
                                                N = ok0Var5;
                                            } else {
                                                if (lm0Var2 == 0) {
                                                    lm0Var2 = new lm0(new ok0[16]);
                                                }
                                                if (N != 0) {
                                                    lm0Var2.b(N);
                                                    N = 0;
                                                }
                                                lm0Var2.b(ok0Var5);
                                            }
                                        }
                                        ok0Var5 = ok0Var5.i;
                                        N = N;
                                        lm0Var2 = lm0Var2;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                N = g60.n(lm0Var2);
                            }
                        }
                        ok0Var4 = ok0Var4.i;
                    }
                }
            }
            g60.i(lm0Var, ok0Var3);
        }
    }

    public static final double p(long j) {
        return ((j >>> 11) * ((double) 2048)) + (j & 2047);
    }
}
