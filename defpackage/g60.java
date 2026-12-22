package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Size;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.TextStringSimpleElement;
import androidx.compose.ui.graphics.a;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes.dex */
public abstract class g60 {
    public static final w4 a = new w4(6, false);
    public static final jr b = new jr("CLOSED", 1);
    public static final so c = new so();
    public static final Object d = new Object();
    public static final byte[] e = {48, 49, 53, 0};
    public static final byte[] f = {48, 49, 48, 0};
    public static final byte[] g = {48, 48, 57, 0};
    public static final byte[] h = {48, 48, 53, 0};
    public static final byte[] i = {48, 48, 49, 0};
    public static final byte[] j = {48, 48, 49, 0};
    public static final byte[] k = {48, 48, 50, 0};
    public static final Object l = new Object();
    public static final bc1 m = new bc1(0, new long[0], new Object[0]);
    public static Method n;
    public static Method o;
    public static boolean p;

    public static int A(int i2, int i3) {
        if (i2 < i3) {
            return -1;
        }
        return i2 == i3 ? 0 : 1;
    }

    public static final gl B(sj sjVar) {
        or orVar = or.d;
        d2 d2Var = d2.B;
        pl plVarH = sjVar.b.h();
        return wi0.g(plVarH.u(new t60((r60) plVarH.c(d2Var))).u(orVar));
    }

    public static final su C(su suVar) {
        if (suVar instanceof n71) {
            return suVar;
        }
        if (!(suVar instanceof xo)) {
            return new xo(suVar);
        }
        ((xo) suVar).getClass();
        return suVar;
    }

    public static void D(Canvas canvas, boolean z) {
        Method method;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            ae.a.a(canvas, z);
            return;
        }
        if (!p) {
            try {
                if (i2 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    n = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    o = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    n = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    o = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = n;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = o;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            p = true;
        }
        if (z) {
            try {
                Method method4 = n;
                if (method4 != null) {
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z || (method = o) == null) {
            return;
        }
        method.invoke(canvas, null);
    }

    public static final boolean E(int i2, int i3) {
        return i2 == i3;
    }

    public static final sv F(sv svVar) {
        int iOrdinal = svVar.z0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                ok0 ok0Var = svVar.d;
                if (!ok0Var.p) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                lm0 lm0Var = new lm0(new ok0[16]);
                ok0 ok0Var2 = ok0Var.i;
                if (ok0Var2 == null) {
                    i(lm0Var, ok0Var);
                } else {
                    lm0Var.b(ok0Var2);
                }
                while (lm0Var.l()) {
                    ok0 ok0VarN = (ok0) lm0Var.n(lm0Var.f - 1);
                    if ((ok0VarN.g & 1024) == 0) {
                        i(lm0Var, ok0VarN);
                    } else {
                        while (ok0VarN != null) {
                            if ((ok0VarN.f & 1024) != 0) {
                                lm0 lm0Var2 = null;
                                while (ok0VarN != null) {
                                    if (ok0VarN instanceof sv) {
                                        sv svVarF = F((sv) ok0VarN);
                                        if (svVarF != null) {
                                            return svVarF;
                                        }
                                    } else if ((ok0VarN.f & 1024) != 0 && (ok0VarN instanceof nn)) {
                                        int i2 = 0;
                                        for (ok0 ok0Var3 = ((nn) ok0VarN).r; ok0Var3 != null; ok0Var3 = ok0Var3.i) {
                                            if ((ok0Var3.f & 1024) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    ok0VarN = ok0Var3;
                                                } else {
                                                    if (lm0Var2 == null) {
                                                        lm0Var2 = new lm0(new ok0[16]);
                                                    }
                                                    if (ok0VarN != null) {
                                                        lm0Var2.b(ok0VarN);
                                                        ok0VarN = null;
                                                    }
                                                    lm0Var2.b(ok0Var3);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    ok0VarN = n(lm0Var2);
                                }
                                break;
                            }
                            ok0VarN = ok0VarN.i;
                        }
                    }
                }
                return null;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return null;
                }
                throw new ei();
            }
        }
        return svVar;
    }

    public static final Object G(s11 s11Var, long j2, gx gxVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            if (s11Var.c >= j2 && !s11Var.c()) {
                return s11Var;
            }
            Object obj = kk.a.get(s11Var);
            jr jrVar = b;
            if (obj == jrVar) {
                return jrVar;
            }
            s11 s11Var2 = (s11) ((kk) obj);
            if (s11Var2 == null) {
                s11Var2 = (s11) gxVar.f(Long.valueOf(s11Var.c + 1), s11Var);
                do {
                    atomicReferenceFieldUpdater = kk.a;
                    if (atomicReferenceFieldUpdater.compareAndSet(s11Var, null, s11Var2)) {
                        if (s11Var.c()) {
                            s11Var.d();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(s11Var) == null);
            }
            s11Var = s11Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x0068, please report this as an issue */
    public static final Object H(su suVar, gx gxVar, il ilVar) {
        av avVar;
        gx gxVar2;
        aw0 aw0Var;
        a e2;
        zu zuVar;
        if (ilVar instanceof av) {
            avVar = (av) ilVar;
            int i2 = avVar.k;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                avVar.k = i2 - Integer.MIN_VALUE;
            } else {
                avVar = new av(ilVar);
            }
        } else {
            avVar = new av(ilVar);
        }
        Object obj = avVar.j;
        Object obj2 = CoroutineSingletons.d;
        int i3 = avVar.k;
        Object obj3 = wi0.f;
        if (i3 == 0) {
            k2.B(obj);
            aw0 aw0Var2 = new aw0();
            aw0Var2.d = obj3;
            zu zuVar2 = new zu(gxVar, aw0Var2);
            try {
                avVar.g = gxVar;
                avVar.h = aw0Var2;
                avVar.i = zuVar2;
                avVar.k = 1;
                if (suVar.c(zuVar2, avVar) != obj2) {
                    gxVar2 = gxVar;
                    aw0Var = aw0Var2;
                    obj2 = aw0Var.d;
                    if (obj2 == obj3) {
                        throw new NoSuchElementException("Expected at least one element matching the predicate " + gxVar2);
                    }
                }
            } catch (a e3) {
                gxVar2 = gxVar;
                aw0Var = aw0Var2;
                e2 = e3;
                zuVar = zuVar2;
                if (e2.d != zuVar) {
                    throw e2;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zuVar = avVar.i;
            aw0Var = avVar.h;
            gxVar2 = avVar.g;
            try {
                k2.B(obj);
            } catch (a e4) {
                e2 = e4;
                if (e2.d != zuVar) {
                    throw e2;
                }
            }
            obj2 = aw0Var.d;
            if (obj2 == obj3) {
                throw new NoSuchElementException("Expected at least one element matching the predicate " + gxVar2);
            }
        }
        return obj2;
    }

    public static final vv0 I(sv svVar) {
        un0 un0Var = svVar.k;
        return un0Var != null ? wi0.D(un0Var).q(un0Var, false) : vv0.e;
    }

    public static nl J(nl nlVar, ol olVar) {
        v(olVar, "key");
        if (p(nlVar.getKey(), olVar)) {
            return nlVar;
        }
        return null;
    }

    public static final sv K(sv svVar) {
        int iOrdinal;
        ok0 ok0Var = svVar.d;
        boolean z = ok0Var.p;
        if (!z) {
            return null;
        }
        if (!z) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        lm0 lm0Var = new lm0(new ok0[16]);
        ok0 ok0Var2 = ok0Var.i;
        if (ok0Var2 == null) {
            i(lm0Var, ok0Var);
        } else {
            lm0Var.b(ok0Var2);
        }
        while (lm0Var.l()) {
            ok0 ok0VarN = (ok0) lm0Var.n(lm0Var.f - 1);
            if ((ok0VarN.g & 1024) == 0) {
                i(lm0Var, ok0VarN);
            } else {
                while (ok0VarN != null) {
                    if ((ok0VarN.f & 1024) != 0) {
                        lm0 lm0Var2 = null;
                        while (ok0VarN != null) {
                            if (ok0VarN instanceof sv) {
                                sv svVar2 = (sv) ok0VarN;
                                if (svVar2.d.p && ((iOrdinal = svVar2.z0().ordinal()) == 0 || iOrdinal == 1 || iOrdinal == 2)) {
                                    return svVar2;
                                }
                            } else if ((ok0VarN.f & 1024) != 0 && (ok0VarN instanceof nn)) {
                                int i2 = 0;
                                for (ok0 ok0Var3 = ((nn) ok0VarN).r; ok0Var3 != null; ok0Var3 = ok0Var3.i) {
                                    if ((ok0Var3.f & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            ok0VarN = ok0Var3;
                                        } else {
                                            if (lm0Var2 == null) {
                                                lm0Var2 = new lm0(new ok0[16]);
                                            }
                                            if (ok0VarN != null) {
                                                lm0Var2.b(ok0VarN);
                                                ok0VarN = null;
                                            }
                                            lm0Var2.b(ok0Var3);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            ok0VarN = n(lm0Var2);
                        }
                        break;
                    }
                    ok0VarN = ok0VarN.i;
                }
            }
        }
        return null;
    }

    public static Size[] L(CameraCharacteristics cameraCharacteristics) {
        StreamConfigurationMap streamConfigurationMap;
        if (!P(cameraCharacteristics) || (streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION)) == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Size[] outputSizes = streamConfigurationMap.getOutputSizes(256);
        if (outputSizes != null) {
            for (Size size : outputSizes) {
                if (size != null) {
                    linkedHashMap.put(size.getWidth() + "x" + size.getHeight(), size);
                }
            }
        }
        try {
            Size[] highResolutionOutputSizes = streamConfigurationMap.getHighResolutionOutputSizes(256);
            if (highResolutionOutputSizes != null) {
                for (Size size2 : highResolutionOutputSizes) {
                    if (size2 != null) {
                        linkedHashMap.put(size2.getWidth() + "x" + size2.getHeight(), size2);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        return (Size[]) linkedHashMap.values().toArray(new Size[0]);
    }

    public static final boolean M(float[] fArr, float[] fArr2) {
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float f8 = fArr[6];
        float f9 = fArr[7];
        float f10 = fArr[8];
        float f11 = fArr[9];
        float f12 = fArr[10];
        float f13 = fArr[11];
        float f14 = fArr[12];
        float f15 = fArr[13];
        float f16 = fArr[14];
        float f17 = fArr[15];
        float f18 = (f2 * f7) - (f3 * f6);
        float f19 = (f2 * f8) - (f4 * f6);
        float f20 = (f2 * f9) - (f5 * f6);
        float f21 = (f3 * f8) - (f4 * f7);
        float f22 = (f3 * f9) - (f5 * f7);
        float f23 = (f4 * f9) - (f5 * f8);
        float f24 = (f10 * f15) - (f11 * f14);
        float f25 = (f10 * f16) - (f12 * f14);
        float f26 = (f10 * f17) - (f13 * f14);
        float f27 = (f11 * f16) - (f12 * f15);
        float f28 = (f11 * f17) - (f13 * f15);
        float f29 = (f12 * f17) - (f13 * f16);
        float f30 = (f23 * f24) + (((f21 * f26) + ((f20 * f27) + ((f18 * f29) - (f19 * f28)))) - (f22 * f25));
        if (f30 == 0.0f) {
            return false;
        }
        float f31 = 1.0f / f30;
        fArr2[0] = z1.x(f9, f27, (f7 * f29) - (f8 * f28), f31);
        fArr2[1] = z1.C(f5, f27, (f4 * f28) + ((-f3) * f29), f31);
        fArr2[2] = z1.x(f17, f21, (f15 * f23) - (f16 * f22), f31);
        fArr2[3] = z1.C(f13, f21, (f12 * f22) + ((-f11) * f23), f31);
        float f32 = -f6;
        fArr2[4] = z1.C(f9, f25, (f8 * f26) + (f32 * f29), f31);
        fArr2[5] = z1.x(f5, f25, (f2 * f29) - (f4 * f26), f31);
        float f33 = -f14;
        fArr2[6] = z1.C(f17, f19, (f16 * f20) + (f33 * f23), f31);
        fArr2[7] = z1.x(f13, f19, (f10 * f23) - (f12 * f20), f31);
        fArr2[8] = z1.x(f9, f24, (f6 * f28) - (f7 * f26), f31);
        fArr2[9] = z1.C(f5, f24, (f3 * f26) + ((-f2) * f28), f31);
        fArr2[10] = z1.x(f17, f18, (f14 * f22) - (f15 * f20), f31);
        fArr2[11] = z1.C(f13, f18, (f20 * f11) + ((-f10) * f22), f31);
        fArr2[12] = z1.C(f8, f24, (f7 * f25) + (f32 * f27), f31);
        fArr2[13] = z1.x(f4, f24, (f2 * f27) - (f3 * f25), f31);
        fArr2[14] = z1.C(f16, f18, (f15 * f19) + (f33 * f21), f31);
        fArr2[15] = z1.x(f12, f18, (f10 * f21) - (f11 * f19), f31);
        return true;
    }

    public static final boolean N(sv svVar) {
        l80 l80Var;
        un0 un0Var;
        l80 l80Var2;
        un0 un0Var2 = svVar.k;
        return (un0Var2 == null || (l80Var = un0Var2.o) == null || !l80Var.E() || (un0Var = svVar.k) == null || (l80Var2 = un0Var.o) == null || !l80Var2.D()) ? false : true;
    }

    public static final boolean O(l80 l80Var) {
        if (l80Var.f != null) {
            l80 l80VarS = l80Var.s();
            if ((l80VarS != null ? l80VarS.f : null) == null || l80Var.C.b) {
                return true;
            }
        }
        return false;
    }

    public static boolean P(CameraCharacteristics cameraCharacteristics) {
        int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr == null) {
            return false;
        }
        for (int i2 : iArr) {
            if (i2 == 16) {
                return true;
            }
        }
        return false;
    }

    public static pl Q(nl nlVar, ol olVar) {
        v(olVar, "key");
        return p(nlVar.getKey(), olVar) ? or.d : nlVar;
    }

    public static pl R(nl nlVar, pl plVar) {
        v(plVar, "context");
        return plVar == or.d ? nlVar : (pl) plVar.s(nlVar, new dd(2));
    }

    public static final un0 S(mn mnVar, int i2) {
        un0 un0Var = ((ok0) mnVar).d.k;
        s(un0Var);
        if (un0Var.B0() != mnVar || !wn0.h(i2)) {
            return un0Var;
        }
        un0 un0Var2 = un0Var.p;
        s(un0Var2);
        return un0Var2;
    }

    public static final un0 T(mn mnVar) {
        if (!((ok0) mnVar).d.p) {
            Z("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
            throw null;
        }
        un0 un0VarS = S(mnVar, 2);
        if (un0VarS.B0().p) {
            return un0VarS;
        }
        Z("LayoutCoordinates is not attached.");
        throw null;
    }

    public static final l80 U(mn mnVar) {
        un0 un0Var = ((ok0) mnVar).d.k;
        if (un0Var != null) {
            return un0Var.o;
        }
        a0("Cannot obtain node coordinator. Is the Modifier.Node attached?");
        throw null;
    }

    public static final vq0 V(mn mnVar) {
        AndroidComposeView androidComposeView = U(mnVar).l;
        if (androidComposeView != null) {
            return androidComposeView;
        }
        a0("This node does not have an owner.");
        throw null;
    }

    public static void W(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            if (str.equals(stackTrace[i3].getClassName())) {
                i2 = i3;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i2 + 1, length));
    }

    public static final fv0 X(d1 d1Var, gl glVar, l71 l71Var, Float f2) {
        le.a.getClass();
        ke keVar = ke.a;
        q7 q7Var = new q7(17, d1Var, or.d);
        p71 p71VarN = od1.n(f2);
        CoroutineStart coroutineStart = l71Var.equals(c41.a) ? CoroutineStart.d : CoroutineStart.g;
        dv dvVar = new dv(l71Var, (su) q7Var.e, p71VarN, f2, null);
        pl plVarR = yi0.r(glVar.getCoroutineContext(), (pl) q7Var.f, true);
        fn fnVar = mo.a;
        if (plVarR != fnVar && plVarR.c(d2.s) == null) {
            plVarR = plVarR.u(fnVar);
        }
        o fb0Var = coroutineStart == CoroutineStart.e ? new fb0(plVarR, dvVar) : new g71(plVarR, true);
        fb0Var.h0(coroutineStart, fb0Var, dvVar);
        return new fv0(p71VarN);
    }

    public static final void Y(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void Z(String str) {
        throw new IllegalStateException(str);
    }

    public static final void a(String str, pk0 pk0Var, vb1 vb1Var, ex exVar, int i2, boolean z, int i3, int i4, d1 d1Var, sj sjVar, int i5) {
        int i6;
        d1 d1Var2;
        sj sjVar2;
        pk0 pk0VarH;
        sjVar.V(-1186827822);
        if ((i5 & 6) == 0) {
            i6 = (sjVar.f(str) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= sjVar.f(pk0Var) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= sjVar.f(vb1Var) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= sjVar.h(exVar) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= sjVar.d(i2) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i6 |= sjVar.g(z) ? 131072 : 65536;
        }
        if ((1572864 & i5) == 0) {
            i6 |= sjVar.d(i3) ? 1048576 : 524288;
        }
        if ((12582912 & i5) == 0) {
            i6 |= sjVar.d(i4) ? 8388608 : 4194304;
        }
        if (((i6 | 100663296) & 38347923) == 38347922 && sjVar.B()) {
            sjVar.P();
            d1Var2 = d1Var;
        } else {
            if (i4 <= 0 || i3 <= 0) {
                throw new IllegalArgumentException(("both minLines " + i4 + " and maxLines " + i3 + " must be greater than zero").toString());
            }
            if (i4 > i3) {
                throw new IllegalArgumentException(z1.n("minLines ", i4, " must be less than or equal to maxLines ", i3).toString());
            }
            if (sjVar.k(v11.a) != null) {
                throw new ClassCastException();
            }
            sjVar.U(-1588686502);
            sjVar.p(false);
            d1Var2 = null;
            if (exVar != null) {
                sjVar.U(-1588564052);
                pk0VarH = a.b(pk0Var, 0.0f, 0.0f, 0.0f, null, false, 131071).h(mk0.a).h(new TextAnnotatedStringElement(new k7(str, null, null, null), vb1Var, (fw) sjVar.k(dk.i), exVar, i2, z, i3, i4, null));
                sjVar.p(false);
                sjVar2 = sjVar;
            } else {
                sjVar.U(-1587866335);
                sjVar2 = sjVar;
                pk0VarH = a.b(pk0Var, 0.0f, 0.0f, 0.0f, null, false, 131071).h(new TextStringSimpleElement(str, vb1Var, (fw) sjVar.k(dk.i), i2, z, i3, i4, null));
                sjVar2.p(false);
            }
            z9 z9Var = z9.c;
            int i7 = sjVar2.P;
            pk0 pk0VarZ = f60.z(sjVar2, pk0VarH);
            zr0 zr0VarM = sjVar.m();
            lj.b.getClass();
            ck ckVar = kj.b;
            sjVar.X();
            if (sjVar2.O) {
                sjVar2.l(ckVar);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar2, kj.e, z9Var);
            wk0.H(sjVar2, kj.d, zr0VarM);
            wk0.H(sjVar2, kj.c, pk0VarZ);
            u3 u3Var = kj.f;
            if (sjVar2.O || !p(sjVar.K(), Integer.valueOf(i7))) {
                z1.s(i7, sjVar2, i7, u3Var);
            }
            sjVar2.p(true);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new e9(str, pk0Var, vb1Var, exVar, i2, z, i3, i4, d1Var2, i5);
        }
    }

    public static final void a0(String str) {
        throw new IllegalStateException(str);
    }

    public static final void b(Object obj, ex exVar, sj sjVar) {
        boolean zF = sjVar.f(obj);
        Object objK = sjVar.K();
        if (zF || objK == nj.a) {
            objK = new qo(exVar);
            sjVar.d0(objK);
        }
    }

    public static void b0(String str) {
        ei eiVar = new ei("lateinit property " + str + " has not been initialized");
        W(eiVar, g60.class.getName());
        throw eiVar;
    }

    public static final long c(int i2) {
        long j2 = (((long) i2) << 32) | (((long) 0) & 4294967295L);
        int i3 = m70.n;
        return j2;
    }

    public static final String c0(float f2) {
        if (Float.isNaN(f2)) {
            return "NaN";
        }
        if (Float.isInfinite(f2)) {
            return f2 < 0.0f ? "-Infinity" : "Infinity";
        }
        int iMax = Math.max(1, 0);
        float fPow = (float) Math.pow(10.0f, iMax);
        float f3 = f2 * fPow;
        int i2 = (int) f3;
        if (f3 - i2 >= 0.5f) {
            i2++;
        }
        float f4 = i2 / fPow;
        return iMax > 0 ? String.valueOf(f4) : String.valueOf((int) f4);
    }

    public static final void d(sj sjVar, gx gxVar, Object obj) {
        pl plVarH = sjVar.b.h();
        boolean zF = sjVar.f(obj);
        Object objK = sjVar.K();
        if (zF || objK == nj.a) {
            objK = new u70(plVarH, gxVar);
            sjVar.d0(objK);
        }
    }

    public static final void e(Object obj, Object obj2, gx gxVar, sj sjVar) {
        pl plVarH = sjVar.b.h();
        boolean zF = sjVar.f(obj) | sjVar.f(obj2);
        Object objK = sjVar.K();
        if (zF || objK == nj.a) {
            objK = new u70(plVarH, gxVar);
            sjVar.d0(objK);
        }
    }

    public static final a5 f() {
        return new a5(new Paint(7));
    }

    public static final void g(cx cxVar, sj sjVar) {
        je jeVar = sjVar.L.b;
        jeVar.getClass();
        cq0 cq0Var = cq0.c;
        kq0 kq0Var = jeVar.a;
        kq0Var.v(cq0Var);
        wk0.J(kq0Var, 0, cxVar);
        int i2 = kq0Var.g;
        int i3 = cq0Var.a;
        int iO = kq0.o(kq0Var, i3);
        int i4 = cq0Var.b;
        if (i2 == iO && kq0Var.h == kq0.o(kq0Var, i4)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            if (((1 << i6) & kq0Var.g) != 0) {
                if (i5 > 0) {
                    sb.append(", ");
                }
                sb.append(cq0Var.b(i6));
                i5++;
            }
        }
        String string = sb.toString();
        StringBuilder sbQ = z1.q(string, "StringBuilder().apply(builderAction).toString()");
        int i7 = 0;
        for (int i8 = 0; i8 < i4; i8++) {
            if (((1 << i8) & kq0Var.h) != 0) {
                if (i5 > 0) {
                    sbQ.append(", ");
                }
                sbQ.append(cq0Var.c(i8));
                i7++;
            }
        }
        String string2 = sbQ.toString();
        u(string2, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder("Error while pushing ");
        sb2.append(cq0Var);
        sb2.append(". Not all arguments were provided. Missing ");
        z1.w(sb2, i5, " int arguments (", string, ") and ");
        z1.y(sb2, i7, " object arguments (", string2, ").");
        throw null;
    }

    public static final void h(ma0 ma0Var, Object obj, int i2, Object obj2, sj sjVar, int i3) {
        int i4;
        sjVar.V(1439843069);
        if ((i3 & 6) == 0) {
            i4 = (sjVar.f(ma0Var) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= sjVar.f(obj) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= sjVar.d(i2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= sjVar.f(obj2) ? 2048 : 1024;
        }
        if ((i4 & 1171) == 1170 && sjVar.B()) {
            sjVar.P();
        } else {
            ((ez0) obj).b(obj2, wi0.W(980966366, new d4(i2, ma0Var, obj2), sjVar), sjVar, 48);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new q90(ma0Var, obj, i2, obj2, i3);
        }
    }

    public static final void i(lm0 lm0Var, ok0 ok0Var) {
        lm0 lm0VarV = U(ok0Var).v();
        int i2 = lm0VarV.f;
        if (i2 > 0) {
            int i3 = i2 - 1;
            Object[] objArr = lm0VarV.d;
            do {
                lm0Var.b((ok0) ((l80) objArr[i3]).B.f);
                i3--;
            } while (i3 >= 0);
        }
    }

    public static final float j(float[] fArr, float[] fArr2, int i2, int i3) {
        int i4 = i2 * 4;
        return (fArr[i4 + 3] * fArr2[12 + i3]) + (fArr[i4 + 2] * fArr2[8 + i3]) + (fArr[i4 + 1] * fArr2[4 + i3]) + (fArr[i4] * fArr2[i3]);
    }

    public static final boolean k(b21 b21Var) {
        return !b21Var.i().d.containsKey(f21.i);
    }

    public static final boolean l(y8 y8Var) {
        o91 o91Var = (o91) U(y8Var).B.e;
        t(o91Var, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
        return o91Var.q;
    }

    public static final boolean m(b21 b21Var) {
        return b21Var.c.v == LayoutDirection.e;
    }

    public static final ok0 n(lm0 lm0Var) {
        if (lm0Var == null || lm0Var.k()) {
            return null;
        }
        return (ok0) lm0Var.n(lm0Var.f - 1);
    }

    public static final void o(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException("index (" + i2 + ") is out of bound of [0, " + i3 + ')');
        }
    }

    public static boolean p(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final androidx.compose.ui.node.a q(ok0 ok0Var) {
        if ((ok0Var.f & 2) != 0) {
            if (ok0Var instanceof androidx.compose.ui.node.a) {
                return (androidx.compose.ui.node.a) ok0Var;
            }
            if (ok0Var instanceof nn) {
                ok0 ok0Var2 = ((nn) ok0Var).r;
                while (ok0Var2 != 0) {
                    if (ok0Var2 instanceof androidx.compose.ui.node.a) {
                        return (androidx.compose.ui.node.a) ok0Var2;
                    }
                    ok0Var2 = (!(ok0Var2 instanceof nn) || (ok0Var2.f & 2) == 0) ? ok0Var2.i : ((nn) ok0Var2).r;
                }
            }
        }
        return null;
    }

    public static final void r(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(z1.n("index: ", i2, ", size: ", i3));
        }
    }

    public static void s(Object obj) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException();
        W(nullPointerException, g60.class.getName());
        throw nullPointerException;
    }

    public static void t(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str);
        W(nullPointerException, g60.class.getName());
        throw nullPointerException;
    }

    public static void u(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str.concat(" must not be null"));
        W(nullPointerException, g60.class.getName());
        throw nullPointerException;
    }

    public static void v(Object obj, String str) {
        if (obj == null) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = g60.class.getName();
            int i2 = 0;
            while (!stackTrace[i2].getClassName().equals(name)) {
                i2++;
            }
            while (stackTrace[i2].getClassName().equals(name)) {
                i2++;
            }
            StackTraceElement stackTraceElement = stackTrace[i2];
            NullPointerException nullPointerException = new NullPointerException("Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str);
            W(nullPointerException, g60.class.getName());
            throw nullPointerException;
        }
    }

    public static final void w(int i2) {
        if (i2 < 1) {
            throw new IllegalArgumentException(z1.l("Expected positive parallelism level, but got ", i2).toString());
        }
    }

    public static final void x(int i2, int i3) {
        if (i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException(z1.n("index: ", i2, ", size: ", i3));
        }
    }

    public static final void y(int i2, int i3, int i4) {
        if (i2 >= 0 && i3 <= i4) {
            if (i2 > i3) {
                throw new IllegalArgumentException(z1.n("fromIndex: ", i2, " > toIndex: ", i3));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i2 + ", toIndex: " + i3 + ", size: " + i4);
    }

    public static final pk0 z(pk0 pk0Var, t31 t31Var) {
        return a.b(pk0Var, 0.0f, 0.0f, 0.0f, t31Var, true, 124927);
    }
}
