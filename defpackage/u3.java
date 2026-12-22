package defpackage;

import android.graphics.Matrix;
import androidx.compose.animation.EnterExitState;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.viewinterop.ViewFactoryHolder;
import androidx.compose.ui.viewinterop.a;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class u3 extends s70 implements gx {
    public final /* synthetic */ int e;
    public static final u3 f = new u3(2, 0);
    public static final u3 g = new u3(2, 1);
    public static final u3 h = new u3(2, 2);
    public static final u3 i = new u3(2, 3);
    public static final u3 j = new u3(2, 4);
    public static final u3 k = new u3(2, 5);
    public static final u3 l = new u3(2, 6);
    public static final u3 m = new u3(2, 7);
    public static final u3 n = new u3(2, 8);
    public static final u3 o = new u3(2, 9);
    public static final u3 p = new u3(2, 10);
    public static final u3 q = new u3(2, 11);
    public static final u3 r = new u3(2, 12);
    public static final u3 s = new u3(2, 13);
    public static final u3 t = new u3(2, 14);
    public static final u3 u = new u3(2, 15);
    public static final u3 v = new u3(2, 16);
    public static final u3 w = new u3(2, 17);
    public static final u3 x = new u3(2, 18);
    public static final u3 y = new u3(2, 19);
    public static final u3 z = new u3(2, 20);
    public static final u3 A = new u3(2, 21);
    public static final u3 B = new u3(2, 22);
    public static final u3 C = new u3(2, 23);
    public static final u3 D = new u3(2, 24);
    public static final u3 E = new u3(2, 25);
    public static final u3 F = new u3(2, 26);
    public static final u3 G = new u3(2, 27);
    public static final u3 H = new u3(2, 28);
    public static final u3 I = new u3(2, 29);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u3(int i2, int i3) {
        super(i2);
        this.e = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v57 */
    /* JADX WARN: Type inference failed for: r13v58, types: [ok0] */
    /* JADX WARN: Type inference failed for: r13v62 */
    /* JADX WARN: Type inference failed for: r13v63, types: [ok0] */
    /* JADX WARN: Type inference failed for: r13v64, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v65 */
    /* JADX WARN: Type inference failed for: r13v66 */
    /* JADX WARN: Type inference failed for: r13v67 */
    /* JADX WARN: Type inference failed for: r13v68 */
    /* JADX WARN: Type inference failed for: r13v92 */
    /* JADX WARN: Type inference failed for: r13v93 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22, types: [ok0] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25, types: [ok0] */
    /* JADX WARN: Type inference failed for: r1v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [lm0] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [lm0] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25, types: [ok0] */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29, types: [ok0] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v5, types: [lm0] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [lm0] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22, types: [lm0] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25, types: [lm0] */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r8v13 */
    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        int i2 = 0;
        z = false;
        boolean z2 = false;
        ie1 ie1Var = ie1.a;
        switch (this.e) {
            case 0:
                b21 b21Var = (b21) obj2;
                x11 x11Var = ((b21) obj).d;
                i21 i21Var = f21.n;
                Object obj3 = x11Var.d.get(i21Var);
                Object objValueOf = obj3;
                if (obj3 == null) {
                    objValueOf = Float.valueOf(0.0f);
                }
                float fFloatValue = ((Number) objValueOf).floatValue();
                Object obj4 = b21Var.d.d.get(i21Var);
                Object objValueOf2 = obj4;
                if (obj4 == null) {
                    objValueOf2 = Float.valueOf(0.0f);
                }
                return Integer.valueOf(Float.compare(fFloatValue, ((Number) objValueOf2).floatValue()));
            case 1:
                a.b((l80) obj).setResetBlock((ex) obj2);
                return ie1Var;
            case 2:
                a.b((l80) obj).setUpdateBlock((ex) obj2);
                return ie1Var;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                a.b((l80) obj).setReleaseBlock((ex) obj2);
                return ie1Var;
            case 4:
                a.b((l80) obj).setUpdateBlock((ex) obj2);
                return ie1Var;
            case 5:
                a.b((l80) obj).setReleaseBlock((ex) obj2);
                return ie1Var;
            case 6:
                a.b((l80) obj).setModifier((pk0) obj2);
                return ie1Var;
            case 7:
                a.b((l80) obj).setDensity((rn) obj2);
                return ie1Var;
            case 8:
                a.b((l80) obj).setLifecycleOwner((rb0) obj2);
                return ie1Var;
            case 9:
                a.b((l80) obj).setSavedStateRegistryOwner((sz0) obj2);
                return ie1Var;
            case 10:
                ViewFactoryHolder viewFactoryHolderB = a.b((l80) obj);
                int iOrdinal = ((LayoutDirection) obj2).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        throw new ei();
                    }
                    i2 = 1;
                }
                viewFactoryHolderB.setLayoutDirection(i2);
                return ie1Var;
            case 11:
                EnterExitState enterExitState = (EnterExitState) obj2;
                if (((EnterExitState) obj) == enterExitState && enterExitState == EnterExitState.f) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 12:
                return Integer.valueOf(Math.round((1 + (((LayoutDirection) obj2) != LayoutDirection.d ? (-1.0f) * (-1) : -1.0f)) * (((Number) obj).intValue() / 2.0f)));
            case 13:
                String str = (String) obj;
                nk0 nk0Var = (nk0) obj2;
                if (str.length() == 0) {
                    return nk0Var.toString();
                }
                return str + ", " + nk0Var;
            case 14:
                sj sjVar = (sj) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && sjVar.B()) {
                    sjVar.P();
                }
                return ie1Var;
            case 15:
                sj sjVar2 = (sj) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && sjVar2.B()) {
                    sjVar2.P();
                }
                return ie1Var;
            case 16:
                sj sjVar3 = (sj) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && sjVar3.B()) {
                    sjVar3.P();
                }
                return ie1Var;
            case 17:
                sj sjVar4 = (sj) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && sjVar4.B()) {
                    sjVar4.P();
                }
                return ie1Var;
            case 18:
                ((Number) obj2).intValue();
                ((lj) obj).getClass();
                return ie1Var;
            case 19:
                ((l80) ((lj) obj)).W((cj0) obj2);
                return ie1Var;
            case 20:
                ((l80) ((lj) obj)).X((pk0) obj2);
                return ie1Var;
            case 21:
                bk bkVar = (bk) obj2;
                l80 l80Var = (l80) ((lj) obj);
                l80Var.x = bkVar;
                d81 d81Var = dk.f;
                yr0 yr0Var = (yr0) bkVar;
                yr0Var.getClass();
                l80Var.U((rn) wi0.S(yr0Var, d81Var));
                LayoutDirection layoutDirection = (LayoutDirection) wi0.S(yr0Var, dk.l);
                if (l80Var.v != layoutDirection) {
                    l80Var.v = layoutDirection;
                    l80Var.A();
                    l80 l80VarS = l80Var.s();
                    if (l80VarS != null) {
                        l80VarS.y();
                    }
                    l80Var.z();
                    ok0 ok0Var = (ok0) l80Var.B.f;
                    if ((ok0Var.g & 4) != 0) {
                        while (ok0Var != null) {
                            if ((ok0Var.f & 4) != 0) {
                                ?? N = ok0Var;
                                ?? lm0Var = 0;
                                while (N != 0) {
                                    if (N instanceof mq) {
                                        mq mqVar = (mq) N;
                                        if (mqVar instanceof eb) {
                                            ((eb) mqVar).y0();
                                        }
                                    } else if ((N.f & 4) != 0 && (N instanceof nn)) {
                                        ok0 ok0Var2 = ((nn) N).r;
                                        int i3 = 0;
                                        N = N;
                                        lm0Var = lm0Var;
                                        while (ok0Var2 != null) {
                                            if ((ok0Var2.f & 4) != 0) {
                                                i3++;
                                                lm0Var = lm0Var;
                                                if (i3 == 1) {
                                                    N = ok0Var2;
                                                } else {
                                                    if (lm0Var == 0) {
                                                        lm0Var = new lm0(new ok0[16]);
                                                    }
                                                    if (N != 0) {
                                                        lm0Var.b(N);
                                                        N = 0;
                                                    }
                                                    lm0Var.b(ok0Var2);
                                                }
                                            }
                                            ok0Var2 = ok0Var2.i;
                                            N = N;
                                            lm0Var = lm0Var;
                                        }
                                        if (i3 == 1) {
                                        }
                                    }
                                    N = g60.n(lm0Var);
                                }
                            }
                            if ((ok0Var.g & 4) != 0) {
                                ok0Var = ok0Var.i;
                            }
                        }
                    }
                }
                ag1 ag1Var = (ag1) wi0.S(yr0Var, dk.q);
                if (!g60.p(l80Var.w, ag1Var)) {
                    l80Var.w = ag1Var;
                    ok0 ok0Var3 = (ok0) l80Var.B.f;
                    if ((ok0Var3.g & 16) != 0) {
                        while (ok0Var3 != null) {
                            if ((ok0Var3.f & 16) != 0) {
                                ?? N2 = ok0Var3;
                                ?? lm0Var2 = 0;
                                while (N2 != 0) {
                                    if (N2 instanceof rt0) {
                                        ((rt0) N2).H();
                                    } else if ((N2.f & 16) != 0 && (N2 instanceof nn)) {
                                        ok0 ok0Var4 = ((nn) N2).r;
                                        int i4 = 0;
                                        N2 = N2;
                                        lm0Var2 = lm0Var2;
                                        while (ok0Var4 != null) {
                                            if ((ok0Var4.f & 16) != 0) {
                                                i4++;
                                                lm0Var2 = lm0Var2;
                                                if (i4 == 1) {
                                                    N2 = ok0Var4;
                                                } else {
                                                    if (lm0Var2 == 0) {
                                                        lm0Var2 = new lm0(new ok0[16]);
                                                    }
                                                    if (N2 != 0) {
                                                        lm0Var2.b(N2);
                                                        N2 = 0;
                                                    }
                                                    lm0Var2.b(ok0Var4);
                                                }
                                            }
                                            ok0Var4 = ok0Var4.i;
                                            N2 = N2;
                                            lm0Var2 = lm0Var2;
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    N2 = g60.n(lm0Var2);
                                }
                            }
                            if ((ok0Var3.g & 16) != 0) {
                                ok0Var3 = ok0Var3.i;
                            }
                        }
                    }
                }
                ok0 ok0Var5 = (ok0) l80Var.B.f;
                if ((ok0Var5.g & 32768) != 0) {
                    while (ok0Var5 != null) {
                        if ((ok0Var5.f & 32768) != 0) {
                            ?? N3 = ok0Var5;
                            ?? lm0Var3 = 0;
                            while (N3 != 0) {
                                if (N3 instanceof zj) {
                                    ok0 ok0Var6 = ((ok0) ((zj) N3)).d;
                                    if (ok0Var6.p) {
                                        wn0.d(ok0Var6);
                                    } else {
                                        ok0Var6.m = true;
                                    }
                                } else if ((N3.f & 32768) != 0 && (N3 instanceof nn)) {
                                    ok0 ok0Var7 = ((nn) N3).r;
                                    int i5 = 0;
                                    lm0Var3 = lm0Var3;
                                    N3 = N3;
                                    while (ok0Var7 != null) {
                                        if ((ok0Var7.f & 32768) != 0) {
                                            i5++;
                                            lm0Var3 = lm0Var3;
                                            if (i5 == 1) {
                                                N3 = ok0Var7;
                                            } else {
                                                if (lm0Var3 == 0) {
                                                    lm0Var3 = new lm0(new ok0[16]);
                                                }
                                                if (N3 != 0) {
                                                    lm0Var3.b(N3);
                                                    N3 = 0;
                                                }
                                                lm0Var3.b(ok0Var7);
                                            }
                                        }
                                        ok0Var7 = ok0Var7.i;
                                        lm0Var3 = lm0Var3;
                                        N3 = N3;
                                    }
                                    if (i5 == 1) {
                                    }
                                }
                                N3 = g60.n(lm0Var3);
                            }
                        }
                        if ((ok0Var5.g & 32768) != 0) {
                            ok0Var5 = ok0Var5.i;
                        }
                    }
                }
                return ie1Var;
            case 22:
                za0 za0Var = (za0) obj2;
                return mg.a0(Integer.valueOf(((or0) za0Var.d.b).g()), Integer.valueOf(((or0) za0Var.d.c).g()));
            case 23:
                eb0 eb0Var = (eb0) obj2;
                ez0 ez0Var = (ez0) eb0Var.b.getValue();
                if (ez0Var != null) {
                    Iterator it = eb0Var.c.iterator();
                    while (it.hasNext()) {
                        ez0Var.c(it.next());
                    }
                }
                Map mapB = eb0Var.a.b();
                if (mapB.isEmpty()) {
                    return null;
                }
                return mapB;
            case 24:
                ((co) obj).J((Matrix) obj2);
                return ie1Var;
            case 25:
                hz0 hz0Var = (hz0) obj2;
                Map map = hz0Var.a;
                g60.v(map, "<this>");
                LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                for (fz0 fz0Var : hz0Var.b.values()) {
                    if (fz0Var.b) {
                        Map mapB2 = fz0Var.c.b();
                        boolean zIsEmpty = mapB2.isEmpty();
                        Object obj5 = fz0Var.a;
                        if (zIsEmpty) {
                            linkedHashMap.remove(obj5);
                        } else {
                            linkedHashMap.put(obj5, mapB2);
                        }
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return null;
                }
                return linkedHashMap;
            case 26:
                return obj2;
            case 27:
                dz0 dz0Var = (dz0) obj;
                k7 k7Var = (k7) obj2;
                String str2 = k7Var.a;
                q7 q7Var = zz0.a;
                List list = qr.d;
                List list2 = k7Var.b;
                if (list2 == null) {
                    list2 = list;
                }
                q7 q7Var2 = zz0.a;
                Object objA = zz0.a(list2, q7Var2, dz0Var);
                List list3 = k7Var.c;
                if (list3 != null) {
                    list = list3;
                }
                return mg.Y(str2, objA, zz0.a(list, q7Var2, dz0Var), zz0.a(k7Var.d, q7Var2, dz0Var));
            case 28:
                dz0 dz0Var2 = (dz0) obj;
                List list4 = (List) obj2;
                ArrayList arrayList = new ArrayList(list4.size());
                int size = list4.size();
                for (int i6 = 0; i6 < size; i6++) {
                    arrayList.add(zz0.a((j7) list4.get(i6), zz0.b, dz0Var2));
                }
                return arrayList;
            default:
                return Float.valueOf(((c9) obj2).a);
        }
    }
}
