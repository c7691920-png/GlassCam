package defpackage;

import android.view.KeyEvent;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.AndroidViewsHandler;
import androidx.compose.ui.viewinterop.ViewFactoryHolder;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final class z2 extends s70 implements cx {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z2(int i, Object obj, Object obj2) {
        super(0);
        this.e = i;
        this.f = obj;
        this.g = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:138:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0073 A[LOOP:0: B:17:0x003a->B:27:0x0073, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [cx, s70] */
    /* JADX WARN: Type inference failed for: r1v7, types: [cx, s70] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [ok0] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [ok0] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [lm0] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18, types: [lm0] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v6, types: [cx, s70] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r6v7, types: [cx, s70] */
    @Override // defpackage.cx
    public final Object a() {
        b21 b21Var;
        l80 l80Var;
        us0 placementScope;
        switch (this.e) {
            case 0:
                return Boolean.valueOf(super/*android.view.ViewGroup*/.dispatchKeyEvent((KeyEvent) this.g));
            case 1:
                AndroidComposeView androidComposeView = (AndroidComposeView) this.f;
                AndroidViewsHandler androidViewsHandler$ui_release = androidComposeView.getAndroidViewsHandler$ui_release();
                ViewFactoryHolder viewFactoryHolder = (ViewFactoryHolder) this.g;
                androidViewsHandler$ui_release.removeViewInLayout(viewFactoryHolder);
                od1.t(androidComposeView.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder()).remove(androidComposeView.getAndroidViewsHandler$ui_release().getHolderToLayoutNode().remove(viewFactoryHolder));
                viewFactoryHolder.setImportantForAccessibility(0);
                return ie1.a;
            case 2:
                l01 l01Var = (l01) this.f;
                g01 g01Var = l01Var.h;
                g01 g01Var2 = l01Var.i;
                Float f = l01Var.f;
                Float f2 = l01Var.g;
                float fFloatValue = (g01Var == null || f == null) ? 0.0f : ((Number) g01Var.a.a()).floatValue() - f.floatValue();
                float fFloatValue2 = (g01Var2 == null || f2 == null) ? 0.0f : ((Number) g01Var2.a.a()).floatValue() - f2.floatValue();
                if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
                    int i = l01Var.d;
                    v3 v3Var = (v3) this.g;
                    int iZ = v3Var.z(i);
                    d21 d21Var = (d21) v3Var.o().e(v3Var.n);
                    if (d21Var != null) {
                        try {
                            e1 e1Var = v3Var.o;
                            if (e1Var != null) {
                                e1Var.a.setBoundsInScreen(v3Var.f(d21Var));
                            }
                            break;
                        } catch (IllegalStateException unused) {
                        }
                    }
                    v3Var.d.invalidate();
                    d21 d21Var2 = (d21) v3Var.o().e(iZ);
                    if (d21Var2 != null && (b21Var = d21Var2.a) != null && (l80Var = b21Var.c) != null) {
                        if (g01Var != null) {
                            v3Var.q.h(iZ, g01Var);
                        }
                        if (g01Var2 != null) {
                            v3Var.r.h(iZ, g01Var2);
                        }
                        v3Var.v(l80Var);
                    }
                }
                if (g01Var != null) {
                    l01Var.f = (Float) g01Var.a.a();
                }
                if (g01Var2 != null) {
                    l01Var.g = (Float) g01Var2.a.a();
                }
                return ie1.a;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                ((le) this.f).n((Float) this.g);
                return ie1.a;
            case 4:
                ((eb) this.f).s.g((fb) this.g);
                return ie1.a;
            case 5:
                ((aw0) this.f).d = ((sv) this.g).y0();
                return ie1.a;
            case 6:
                ((aw0) this.f).d = od1.B((bw) this.g, ts0.a);
                return ie1.a;
            case 7:
                xj xjVar = ((l80) this.f).B;
                if ((((ok0) xjVar.f).g & 8) != 0) {
                    for (ok0 ok0Var = (o91) xjVar.e; ok0Var != null; ok0Var = ok0Var.h) {
                        if ((ok0Var.f & 8) != 0) {
                            ?? N = ok0Var;
                            ?? lm0Var = 0;
                            while (N != 0) {
                                if (N instanceof z11) {
                                    z11 z11Var = (z11) N;
                                    boolean zS = z11Var.S();
                                    aw0 aw0Var = (aw0) this.g;
                                    if (zS) {
                                        x11 x11Var = new x11();
                                        aw0Var.d = x11Var;
                                        x11Var.f = true;
                                    }
                                    if (z11Var.U()) {
                                        ((x11) aw0Var.d).e = true;
                                    }
                                    z11Var.g0((x11) aw0Var.d);
                                } else if ((N.f & 8) != 0 && (N instanceof nn)) {
                                    ok0 ok0Var2 = ((nn) N).r;
                                    int i2 = 0;
                                    N = N;
                                    lm0Var = lm0Var;
                                    while (ok0Var2 != null) {
                                        if ((ok0Var2.f & 8) != 0) {
                                            i2++;
                                            lm0Var = lm0Var;
                                            if (i2 == 1) {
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
                                    if (i2 == 1) {
                                    }
                                }
                                N = g60.n(lm0Var);
                            }
                        }
                    }
                }
                return ie1.a;
            case 8:
                s80 s80Var = (s80) this.f;
                un0 un0Var = s80Var.a().q;
                if (un0Var == null || (placementScope = un0Var.l) == null) {
                    placementScope = o80.a(s80Var.a).getPlacementScope();
                }
                r80 r80Var = (r80) this.g;
                ex exVar = r80Var.C;
                if (exVar == null) {
                    un0 un0VarA = s80Var.a();
                    long j = r80Var.D;
                    float f3 = r80Var.E;
                    placementScope.getClass();
                    us0.a(placementScope, un0VarA);
                    un0VarA.R(s50.c(j, un0VarA.h), f3, null);
                } else {
                    un0 un0VarA2 = s80Var.a();
                    long j2 = r80Var.D;
                    float f4 = r80Var.E;
                    placementScope.getClass();
                    us0.a(placementScope, un0VarA2);
                    un0VarA2.R(s50.c(j2, un0VarA2.h), f4, exVar);
                }
                return ie1.a;
            case 9:
                ex exVarC = ((xs0) this.f).d.c();
                if (exVarC != null) {
                    he0 he0Var = (he0) this.g;
                    he0Var.getClass();
                    exVarC.g(new ge0(he0Var));
                }
                return ie1.a;
            case 10:
                em0 em0Var = (em0) this.f;
                Object[] objArr = em0Var.b;
                long[] jArr = em0Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j3 = jArr[i3];
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((255 & j3) < 128) {
                                    ((yj) this.g).x(objArr[(i3 << 3) + i5]);
                                }
                                j3 >>= 8;
                            }
                            if (i4 == 8) {
                                if (i3 != length) {
                                    i3++;
                                }
                            }
                        } else if (i3 != length) {
                            i3++;
                        }
                    }
                }
                return ie1.a;
            default:
                vv0 vv0Var = (vv0) this.f;
                if (vv0Var != null) {
                    return vv0Var;
                }
                un0 un0Var2 = (un0) this.g;
                if (!un0Var2.B0().p) {
                    un0Var2 = null;
                }
                if (un0Var2 != null) {
                    return wk0.b(0L, wi0.i0(un0Var2.f));
                }
                return null;
        }
    }
}
