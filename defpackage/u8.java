package defpackage;

import androidx.compose.ui.node.LayoutNode$UsageByParent;
import androidx.compose.ui.platform.AbstractComposeView;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class u8 extends s70 implements cx {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public u8(ka kaVar, un0 un0Var, cx cxVar) {
        super(0);
        this.e = 1;
        this.f = kaVar;
        this.g = un0Var;
        this.h = (s70) cxVar;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0296  */
    /* JADX WARN: Code duplicated, block: B:103:0x0299  */
    /* JADX WARN: Code duplicated, block: B:22:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:96:0x0286  */
    /* JADX WARN: Code duplicated, block: B:98:0x028c  */
    /* JADX WARN: Instruction removed from duplicated block: B:98:0x028c, please report this as an issue */
    /* JADX WARN: Type inference failed for: r3v2, types: [cx, s70] */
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
    @Override // defpackage.cx
    public final Object a() {
        vv0 vv0VarZ0;
        boolean z;
        lm0 lm0Var;
        int i;
        Object anVar;
        ie1 ie1Var = ie1.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        int i2 = 1;
        switch (this.e) {
            case 0:
                n80 n80Var = (n80) obj;
                ((aw0) obj3).d = ((v8) obj2).t.g(n80Var.d.f(), n80Var.getLayoutDirection(), n80Var);
                return ie1Var;
            case 1:
                ka kaVar = (ka) obj3;
                vv0 vv0VarY0 = ka.y0(kaVar, (un0) obj2, (s70) obj);
                if (vv0VarY0 == null) {
                    return null;
                }
                dl dlVar = kaVar.q;
                if (z50.a(dlVar.y, 0L)) {
                    throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.");
                }
                return vv0VarY0.e(dlVar.C0(vv0VarY0, dlVar.y) ^ (-9223372034707292160L));
            case 2:
                dl dlVar2 = (dl) obj3;
                fa faVar = dlVar2.u;
                while (faVar.a.l()) {
                    lm0 lm0Var2 = faVar.a;
                    if (lm0Var2.k()) {
                        throw new NoSuchElementException("MutableVector is empty.");
                    }
                    vv0 vv0Var = (vv0) ((al) lm0Var2.d[lm0Var2.f - 1]).a.a();
                    if (!(vv0Var == null ? true : dlVar2.A0(vv0Var, dlVar2.y))) {
                        if (dlVar2.x) {
                            vv0VarZ0 = dlVar2.z0();
                            if (vv0VarZ0 != null) {
                                z = dlVar2.A0(vv0VarZ0, dlVar2.y);
                            }
                            if (z) {
                                dlVar2.x = false;
                            }
                        }
                        ((se1) obj2).e = dl.y0(dlVar2, (oa) obj);
                        return ie1Var;
                    }
                    ((al) lm0Var2.n(lm0Var2.f - 1)).b.o(ie1Var);
                }
                if (dlVar2.x) {
                    vv0VarZ0 = dlVar2.z0();
                    if (vv0VarZ0 != null) {
                        if (dlVar2.A0(vv0VarZ0, dlVar2.y)) {
                        }
                    }
                    if (z) {
                        dlVar2.x = false;
                    }
                }
                ((se1) obj2).e = dl.y0(dlVar2, (oa) obj);
                return ie1Var;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                q80 q80Var = (q80) obj3;
                s80 s80Var = q80Var.z;
                s80Var.j = 0;
                lm0 lm0VarV = s80Var.a.v();
                int i3 = lm0VarV.f;
                if (i3 > 0) {
                    Object[] objArr = lm0VarV.d;
                    int i4 = 0;
                    do {
                        q80 q80Var2 = ((l80) objArr[i4]).C.s;
                        g60.s(q80Var2);
                        q80Var2.j = q80Var2.k;
                        q80Var2.k = Integer.MAX_VALUE;
                        if (q80Var2.l == LayoutNode$UsageByParent.e) {
                            q80Var2.l = LayoutNode$UsageByParent.f;
                        }
                        i4++;
                    } while (i4 < i3);
                }
                s80 s80Var2 = q80Var.z;
                lm0 lm0VarV2 = s80Var2.a.v();
                int i5 = lm0VarV2.f;
                if (i5 > 0) {
                    Object[] objArr2 = lm0VarV2.d;
                    int i6 = 0;
                    do {
                        q80 q80Var3 = ((l80) objArr2[i6]).C.s;
                        g60.s(q80Var3);
                        q80Var3.s.getClass();
                        i6++;
                    } while (i6 < i5);
                }
                d50 d50Var = q80Var.B().M;
                s80 s80Var3 = (s80) obj;
                if (d50Var != null) {
                    boolean z2 = d50Var.k;
                    im0 im0Var = (im0) s80Var3.a.n();
                    int i7 = im0Var.d.f;
                    for (int i8 = 0; i8 < i7; i8++) {
                        je0 je0VarZ0 = ((un0) ((l80) im0Var.get(i8)).B.d).z0();
                        if (je0VarZ0 != null) {
                            je0VarZ0.k = z2;
                        }
                    }
                }
                ((d50) obj2).h0().b();
                if (q80Var.B().M != null) {
                    im0 im0Var2 = (im0) s80Var3.a.n();
                    int i9 = im0Var2.d.f;
                    for (int i10 = 0; i10 < i9; i10++) {
                        je0 je0VarZ1 = ((un0) ((l80) im0Var2.get(i10)).B.d).z0();
                        if (je0VarZ1 != null) {
                            je0VarZ1.k = false;
                        }
                    }
                }
                l80 l80Var = s80Var2.a;
                lm0 lm0VarV3 = l80Var.v();
                int i11 = lm0VarV3.f;
                if (i11 > 0) {
                    Object[] objArr3 = lm0VarV3.d;
                    int i12 = 0;
                    do {
                        q80 q80Var4 = ((l80) objArr3[i12]).C.s;
                        g60.s(q80Var4);
                        int i13 = q80Var4.j;
                        int i14 = q80Var4.k;
                        if (i13 != i14 && i14 == Integer.MAX_VALUE) {
                            q80Var4.W();
                        }
                        i12++;
                    } while (i12 < i11);
                }
                lm0 lm0VarV4 = l80Var.v();
                int i15 = lm0VarV4.f;
                if (i15 > 0) {
                    Object[] objArr4 = lm0VarV4.d;
                    int i16 = 0;
                    do {
                        q80 q80Var5 = ((l80) objArr4[i16]).C.s;
                        g60.s(q80Var5);
                        m80 m80Var = q80Var5.s;
                        m80Var.getClass();
                        m80Var.c = false;
                        i16++;
                    } while (i16 < i15);
                }
                return ie1Var;
            case 4:
                ka0 ka0Var = (ka0) ((xn) obj3).getValue();
                za0 za0Var = (za0) obj2;
                v50 v50Var = (v50) ((v90) za0Var.d.e).getValue();
                pl0 pl0Var = new pl0();
                pl0 pl0VarB = ka0Var.b();
                int i17 = v50Var.d;
                if (i17 < 0) {
                    throw new IllegalStateException("negative nearestRange.first");
                }
                int iMin = Math.min(v50Var.e, pl0VarB.d - 1);
                if (iMin < i17) {
                    ul0 ul0Var = co0.a;
                    g60.t(ul0Var, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
                    pl0Var.e = ul0Var;
                    pl0Var.f = new Object[0];
                    pl0Var.d = 0;
                } else {
                    int i18 = (iMin - i17) + 1;
                    pl0Var.f = new Object[i18];
                    pl0Var.d = i17;
                    ul0 ul0Var2 = new ul0(i18);
                    pl0VarB.a(i17);
                    pl0VarB.a(iMin);
                    if (iMin < i17) {
                        throw new IllegalArgumentException(("toIndex (" + iMin + ") should be not smaller than fromIndex (" + i17 + ')').toString());
                    }
                    lm0 lm0Var3 = (lm0) pl0VarB.e;
                    int iF = hm.f(i17, lm0Var3);
                    int i19 = ((d60) lm0Var3.d[iF]).a;
                    while (i19 <= iMin) {
                        d60 d60Var = (d60) lm0Var3.d[iF];
                        ex exVarA = d60Var.c.a();
                        int i20 = d60Var.a;
                        int iMax = Math.max(i17, i20);
                        int iMin2 = Math.min(iMin, (d60Var.b + i20) - i2);
                        if (iMax <= iMin2) {
                            while (true) {
                                if (exVarA == null) {
                                    anVar = new an(iMax);
                                } else {
                                    anVar = exVarA.g(Integer.valueOf(iMax - i20));
                                    if (anVar == null) {
                                        anVar = new an(iMax);
                                    }
                                }
                                ul0Var2.f(iMax, anVar);
                                lm0Var = lm0Var3;
                                ex exVar = exVarA;
                                ((Object[]) pl0Var.f)[iMax - pl0Var.d] = anVar;
                                i = 1;
                                if (iMax != iMin2) {
                                    iMax++;
                                    lm0Var3 = lm0Var;
                                    exVarA = exVar;
                                }
                            }
                        } else {
                            lm0Var = lm0Var3;
                            i = i2;
                        }
                        i19 += d60Var.b;
                        iF += i;
                        i2 = i;
                        lm0Var3 = lm0Var;
                    }
                    pl0Var.e = ul0Var2;
                }
                return new ma0(za0Var, ka0Var, (f90) obj, pl0Var);
            case 5:
                gx0 gx0Var = un0.H;
                ((un0) obj3).v0((rd) obj2, (d30) obj);
                return ie1Var;
            default:
                AbstractComposeView abstractComposeView = (AbstractComposeView) obj3;
                abstractComposeView.removeOnAttachStateChangeListener((l3) obj2);
                ot otVar = (ot) obj;
                g60.v(otVar, "listener");
                wk0.z(abstractComposeView).a.remove(otVar);
                return ie1Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u8(Object obj, Object obj2, Object obj3, int i) {
        super(0);
        this.e = i;
        this.f = obj;
        this.g = obj2;
        this.h = obj3;
    }
}
