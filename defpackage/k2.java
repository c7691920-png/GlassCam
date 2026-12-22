package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import androidx.compose.ui.focus.FocusStateImpl;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class k2 {
    public static final void A(String str) {
        throw new IllegalStateException(str);
    }

    public static final void B(Object obj) {
        if (obj instanceof ex0) {
            throw ((ex0) obj).d;
        }
    }

    public static final o50 C(k50 k50Var) {
        return new o50(k50Var.a, k50Var.b, k50Var.c, k50Var.d);
    }

    public static final Boolean D(int i, a6 a6Var, sv svVar, vv0 vv0Var) {
        int iOrdinal = svVar.z0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                sv svVarK = g60.K(svVar);
                if (svVarK == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild");
                }
                int iOrdinal2 = svVarK.z0().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        Boolean boolD = D(i, a6Var, svVarK, vv0Var);
                        if (!g60.p(boolD, Boolean.FALSE)) {
                            return boolD;
                        }
                        if (vv0Var == null) {
                            if (svVarK.z0() != FocusStateImpl.e) {
                                throw new IllegalStateException("Searching for active node in inactive hierarchy");
                            }
                            sv svVarF = g60.F(svVarK);
                            if (svVarF == null) {
                                throw new IllegalStateException("ActiveParent must have a focusedChild");
                            }
                            vv0Var = g60.I(svVarF);
                        }
                        return Boolean.valueOf(q(i, a6Var, svVar, vv0Var));
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            throw new ei();
                        }
                        throw new IllegalStateException("ActiveParent must have a focusedChild");
                    }
                }
                if (vv0Var == null) {
                    vv0Var = g60.I(svVarK);
                }
                return Boolean.valueOf(q(i, a6Var, svVar, vv0Var));
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new ei();
                }
                if (svVar.y0().a) {
                    return (Boolean) a6Var.g(svVar);
                }
                return vv0Var == null ? Boolean.valueOf(p(svVar, i, a6Var)) : Boolean.valueOf(y(i, a6Var, svVar, vv0Var));
            }
        }
        return Boolean.valueOf(p(svVar, i, a6Var));
    }

    public static final void E(a7 a7Var, c7 c7Var) {
        c7Var.e.setValue(a7Var.e.getValue());
        h7 h7Var = c7Var.f;
        h7 h7Var2 = a7Var.f;
        int iB = h7Var.b();
        for (int i = 0; i < iB; i++) {
            h7Var.e(h7Var2.a(i), i);
        }
        c7Var.h = a7Var.h;
        c7Var.g = a7Var.g;
        c7Var.i = ((Boolean) a7Var.i.getValue()).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [cx, s70] */
    public static final void F(b21 b21Var, int i, h01 h01Var) {
        lm0 lm0Var = new lm0(new b21[16]);
        List listG = b21Var.g(false, false, false);
        while (true) {
            lm0Var.d(lm0Var.f, listG);
            while (lm0Var.l()) {
                b21 b21Var2 = (b21) lm0Var.n(lm0Var.f - 1);
                if (wi0.M(b21Var2)) {
                    i21 i21Var = f21.i;
                    x11 x11Var = b21Var2.d;
                    LinkedHashMap linkedHashMap = x11Var.d;
                    if (linkedHashMap.containsKey(i21Var)) {
                        continue;
                    } else {
                        un0 un0VarC = b21Var2.c();
                        if (un0VarC == null) {
                            g60.a0("Expected semantics node to have a coordinator.");
                            throw null;
                        }
                        vv0 vv0VarQ = wi0.q(un0VarC);
                        int iRound = Math.round(vv0VarQ.a);
                        int iRound2 = Math.round(vv0VarQ.b);
                        int iRound3 = Math.round(vv0VarQ.c);
                        int iRound4 = Math.round(vv0VarQ.d);
                        w50 w50Var = new w50(iRound, iRound2, iRound3, iRound4);
                        if (iRound < iRound3 && iRound2 < iRound4) {
                            Object obj = x11Var.d.get(w11.e);
                            if (obj == null) {
                                obj = null;
                            }
                            gx gxVar = (gx) obj;
                            Object obj2 = linkedHashMap.get(f21.p);
                            g01 g01Var = (g01) (obj2 != null ? obj2 : null);
                            if (gxVar == null || g01Var == null || ((Number) g01Var.b.a()).floatValue() <= 0.0f) {
                                listG = b21Var2.g(false, false, false);
                            } else {
                                int i2 = i + 1;
                                h01Var.g(new j01(b21Var2, i2, w50Var, un0VarC));
                                F(b21Var2, i2, h01Var);
                            }
                        }
                    }
                }
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0063 A[LOOP:0: B:4:0x000d->B:35:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0066 A[EDGE_INSN: B:40:0x0066->B:36:0x0066 BREAK  A[LOOP:0: B:4:0x000d->B:35:0x0063], SYNTHETIC] */
    public static final b21 a(l80 l80Var, boolean z) {
        ok0 ok0Var = (ok0) l80Var.B.f;
        mn mnVar = null;
        if ((ok0Var.g & 8) != 0) {
            loop0: while (ok0Var != null) {
                if ((ok0Var.f & 8) == 0) {
                    if ((ok0Var.g & 8) != 0) {
                        break;
                        break;
                    }
                    ok0Var = ok0Var.i;
                } else {
                    ok0 ok0VarN = ok0Var;
                    lm0 lm0Var = null;
                    while (ok0VarN != null) {
                        if (ok0VarN instanceof z11) {
                            mnVar = ok0VarN;
                            break loop0;
                        }
                        if ((ok0VarN.f & 8) != 0 && (ok0VarN instanceof nn)) {
                            int i = 0;
                            for (ok0 ok0Var2 = ((nn) ok0VarN).r; ok0Var2 != null; ok0Var2 = ok0Var2.i) {
                                if ((ok0Var2.f & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        ok0VarN = ok0Var2;
                                    } else {
                                        if (lm0Var == null) {
                                            lm0Var = new lm0(new ok0[16]);
                                        }
                                        if (ok0VarN != null) {
                                            lm0Var.b(ok0VarN);
                                            ok0VarN = null;
                                        }
                                        lm0Var.b(ok0Var2);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        ok0VarN = g60.n(lm0Var);
                    }
                    if ((ok0Var.g & 8) != 0) {
                        break;
                    }
                    ok0Var = ok0Var.i;
                }
            }
        }
        g60.s(mnVar);
        ok0 ok0Var3 = ((ok0) ((z11) mnVar)).d;
        x11 x11VarO = l80Var.o();
        g60.s(x11VarO);
        return new b21(ok0Var3, z, l80Var, x11VarO);
    }

    public static final long b(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final void c(int i, List list) {
        int size = list.size();
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException("Index " + i + " is out of bounds. The list has " + size + " elements.");
        }
    }

    public static final void d(List list, int i, int i2) {
        int size = list.size();
        if (i > i2) {
            throw new IllegalArgumentException("Indices are out of order. fromIndex (" + i + ") is greater than toIndex (" + i2 + ").");
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException(z1.m("fromIndex (", i, ") is less than 0."));
        }
        if (i2 <= size) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i2 + ") is more than than the list size (" + size + ')');
    }

    /* JADX WARN: Code duplicated, block: B:48:0x011f  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public static final Object e(c7 c7Var, x6 x6Var, long j, ex exVar, hl hlVar) {
        v81 v81Var;
        aw0 aw0Var;
        ex exVar2;
        c7 c7Var2;
        a7 a7Var;
        a7 a7Var2;
        y81 y81Var;
        c7 c7Var3 = c7Var;
        x6 x6Var2 = x6Var;
        if (hlVar instanceof v81) {
            v81Var = (v81) hlVar;
            int i = v81Var.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                v81Var.l = i - Integer.MIN_VALUE;
            } else {
                v81Var = new v81(hlVar);
            }
        } else {
            v81Var = new v81(hlVar);
        }
        v81 v81Var2 = v81Var;
        Object obj = v81Var2.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i2 = v81Var2.l;
        if (i2 == 0) {
            B(obj);
            Object objB = x6Var2.b(0L);
            h7 h7VarG = x6Var2.g(0L);
            aw0 aw0Var2 = new aw0();
            pl plVar = v81Var2.e;
            try {
                if (j == Long.MIN_VALUE) {
                    g60.s(plVar);
                    x81 x81Var = new x81(aw0Var2, objB, x6Var, h7VarG, c7Var, t(plVar), exVar);
                    v81Var2.g = c7Var3;
                    v81Var2.h = x6Var2;
                    exVar2 = exVar;
                    v81Var2.i = exVar2;
                    v81Var2.j = aw0Var2;
                    v81Var2.l = 1;
                    if (k(x6Var2, x81Var, v81Var2) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    exVar2 = exVar;
                    try {
                        a7 a7Var3 = new a7(objB, x6Var.d(), h7VarG, j, x6Var.e(), j, new w81(c7Var3, 1));
                        g60.s(plVar);
                        aw0Var2 = aw0Var2;
                        n(a7Var3, j, t(plVar), x6Var, c7Var, exVar);
                        aw0Var2.d = a7Var3;
                    } catch (CancellationException e) {
                        e = e;
                        aw0Var2 = aw0Var2;
                        aw0Var = aw0Var2;
                        a7Var = (a7) aw0Var.d;
                        if (a7Var != null) {
                            a7Var.i.setValue(Boolean.FALSE);
                        }
                        a7Var2 = (a7) aw0Var.d;
                        if (a7Var2 != null) {
                            c7Var3.i = false;
                        }
                        throw e;
                    }
                }
                c7Var2 = c7Var3;
                aw0Var = aw0Var2;
            } catch (CancellationException e2) {
                e = e2;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aw0Var = v81Var2.j;
            ex exVar3 = v81Var2.i;
            x6 x6Var3 = v81Var2.h;
            c7Var2 = v81Var2.g;
            try {
                B(obj);
                exVar2 = exVar3;
                x6Var2 = x6Var3;
            } catch (CancellationException e3) {
                e = e3;
                c7Var3 = c7Var2;
                a7Var = (a7) aw0Var.d;
                if (a7Var != null) {
                    a7Var.i.setValue(Boolean.FALSE);
                }
                a7Var2 = (a7) aw0Var.d;
                if (a7Var2 != null && a7Var2.g == c7Var3.g) {
                    c7Var3.i = false;
                }
                throw e;
            }
        }
        do {
            Object obj2 = aw0Var.d;
            g60.s(obj2);
            if (!((Boolean) ((a7) obj2).i.getValue()).booleanValue()) {
                return ie1.a;
            }
            pl plVar2 = v81Var2.e;
            g60.s(plVar2);
            y81Var = new y81(aw0Var, t(plVar2), x6Var2, c7Var2, exVar2);
            v81Var2.g = c7Var2;
            v81Var2.h = x6Var2;
            v81Var2.i = exVar2;
            v81Var2.j = aw0Var;
            v81Var2.l = 2;
        } while (k(x6Var2, y81Var, v81Var2) != coroutineSingletons);
        return coroutineSingletons;
    }

    public static Object f(c7 c7Var, Float f, c71 c71Var, z81 z81Var) {
        Object objE = e(c7Var, new oa1(c71Var, c7Var.d, c7Var.e.getValue(), f, c7Var.f), c7Var.g, yz0.w, z81Var);
        return objE == CoroutineSingletons.d ? objE : ie1.a;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    /* JADX WARN: Code duplicated, block: B:37:0x0079  */
    /* JADX WARN: Code duplicated, block: B:39:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:42:0x008a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0098  */
    /* JADX WARN: Code duplicated, block: B:46:0x009a  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c8  */
    public static final boolean g(vv0 vv0Var, vv0 vv0Var2, vv0 vv0Var3, int i) {
        float f;
        float fMax;
        float f2;
        if (!h(i, vv0Var3, vv0Var) && h(i, vv0Var2, vv0Var)) {
            boolean zA = ev.a(i, 3);
            float f3 = vv0Var3.b;
            float f4 = vv0Var3.d;
            float f5 = vv0Var3.a;
            float f6 = vv0Var3.c;
            float f7 = vv0Var.d;
            float f8 = vv0Var.b;
            float f9 = vv0Var.c;
            float f10 = vv0Var.a;
            if (zA) {
                if (f10 >= f6) {
                    if (!ev.a(i, 3) && !ev.a(i, 4)) {
                        if (ev.a(i, 3)) {
                            f = f10 - vv0Var2.c;
                        } else if (ev.a(i, 4)) {
                            f = vv0Var2.a - f9;
                        } else if (ev.a(i, 5)) {
                            f = f8 - vv0Var2.d;
                        } else {
                            if (ev.a(i, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search");
                            }
                            f = vv0Var2.b - f7;
                        }
                        fMax = Math.max(0.0f, f);
                        if (ev.a(i, 3)) {
                            f2 = f10 - f5;
                        } else if (ev.a(i, 4)) {
                            f2 = f6 - f9;
                        } else if (ev.a(i, 5)) {
                            f2 = f8 - f3;
                        } else {
                            if (ev.a(i, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search");
                            }
                            f2 = f4 - f7;
                        }
                        if (fMax < Math.max(1.0f, f2)) {
                        }
                    }
                }
            } else if (ev.a(i, 4)) {
                if (f9 <= f5) {
                    if (!ev.a(i, 3)) {
                        if (ev.a(i, 3)) {
                            f = f10 - vv0Var2.c;
                        } else if (ev.a(i, 4)) {
                            f = vv0Var2.a - f9;
                        } else if (ev.a(i, 5)) {
                            f = f8 - vv0Var2.d;
                        } else {
                            if (ev.a(i, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search");
                            }
                            f = vv0Var2.b - f7;
                        }
                        fMax = Math.max(0.0f, f);
                        if (ev.a(i, 3)) {
                            f2 = f10 - f5;
                        } else if (ev.a(i, 4)) {
                            f2 = f6 - f9;
                        } else if (ev.a(i, 5)) {
                            f2 = f8 - f3;
                        } else {
                            if (ev.a(i, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search");
                            }
                            f2 = f4 - f7;
                        }
                        if (fMax < Math.max(1.0f, f2)) {
                        }
                    }
                }
            } else if (ev.a(i, 5)) {
                if (f8 >= f4) {
                    if (!ev.a(i, 3)) {
                        if (ev.a(i, 3)) {
                            f = f10 - vv0Var2.c;
                        } else if (ev.a(i, 4)) {
                            f = vv0Var2.a - f9;
                        } else if (ev.a(i, 5)) {
                            f = f8 - vv0Var2.d;
                        } else {
                            if (ev.a(i, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search");
                            }
                            f = vv0Var2.b - f7;
                        }
                        fMax = Math.max(0.0f, f);
                        if (ev.a(i, 3)) {
                            f2 = f10 - f5;
                        } else if (ev.a(i, 4)) {
                            f2 = f6 - f9;
                        } else if (ev.a(i, 5)) {
                            f2 = f8 - f3;
                        } else {
                            if (ev.a(i, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search");
                            }
                            f2 = f4 - f7;
                        }
                        if (fMax < Math.max(1.0f, f2)) {
                        }
                    }
                }
            } else {
                if (!ev.a(i, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                if (f7 <= f3) {
                    if (!ev.a(i, 3)) {
                        if (ev.a(i, 3)) {
                            f = f10 - vv0Var2.c;
                        } else if (ev.a(i, 4)) {
                            f = vv0Var2.a - f9;
                        } else if (ev.a(i, 5)) {
                            f = f8 - vv0Var2.d;
                        } else {
                            if (ev.a(i, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search");
                            }
                            f = vv0Var2.b - f7;
                        }
                        fMax = Math.max(0.0f, f);
                        if (ev.a(i, 3)) {
                            f2 = f10 - f5;
                        } else if (ev.a(i, 4)) {
                            f2 = f6 - f9;
                        } else if (ev.a(i, 5)) {
                            f2 = f8 - f3;
                        } else {
                            if (ev.a(i, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search");
                            }
                            f2 = f4 - f7;
                        }
                        if (fMax < Math.max(1.0f, f2)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean h(int i, vv0 vv0Var, vv0 vv0Var2) {
        if (ev.a(i, 3) ? true : ev.a(i, 4)) {
            if (vv0Var.d > vv0Var2.b && vv0Var.b < vv0Var2.d) {
                return true;
            }
        } else {
            if (!(ev.a(i, 5) ? true : ev.a(i, 6))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            if (vv0Var.c > vv0Var2.a && vv0Var.a < vv0Var2.c) {
                return true;
            }
        }
        return false;
    }

    public static final void i(ex exVar, Object obj, pl plVar) {
        ei eiVarJ = j(exVar, obj, null);
        if (eiVarJ != null) {
            vi1.A(plVar, eiVarJ);
        }
    }

    public static final ei j(ex exVar, Object obj, ei eiVar) {
        try {
            exVar.g(obj);
        } catch (Throwable th) {
            if (eiVar == null || eiVar.getCause() == th) {
                return new ei("Exception in undelivered element handler for " + obj, th);
            }
            hm.m(eiVar, th);
        }
        return eiVar;
    }

    public static final Object k(x6 x6Var, ex exVar, v81 v81Var) {
        boolean zA = x6Var.a();
        pl plVar = v81Var.e;
        if (!zA) {
            w51 w51Var = new w51(1, exVar);
            g60.s(plVar);
            return wk0.x(plVar).l(w51Var, v81Var);
        }
        g60.s(plVar);
        if (plVar.c(d2.A) != null) {
            throw new ClassCastException();
        }
        g60.s(plVar);
        return wk0.x(plVar).l(exVar, v81Var);
    }

    public static final void l(sv svVar, lm0 lm0Var) {
        ok0 ok0Var = svVar.d;
        if (!ok0Var.p) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        lm0 lm0Var2 = new lm0(new ok0[16]);
        ok0 ok0Var2 = ok0Var.i;
        if (ok0Var2 == null) {
            g60.i(lm0Var2, ok0Var);
        } else {
            lm0Var2.b(ok0Var2);
        }
        while (lm0Var2.l()) {
            ok0 ok0VarN = (ok0) lm0Var2.n(lm0Var2.f - 1);
            if ((ok0VarN.g & 1024) == 0) {
                g60.i(lm0Var2, ok0VarN);
            } else {
                while (ok0VarN != null) {
                    if ((ok0VarN.f & 1024) != 0) {
                        lm0 lm0Var3 = null;
                        while (ok0VarN != null) {
                            if (ok0VarN instanceof sv) {
                                sv svVar2 = (sv) ok0VarN;
                                if (svVar2.p && !g60.U(svVar2).L) {
                                    if (svVar2.y0().a) {
                                        lm0Var.b(svVar2);
                                    } else {
                                        l(svVar2, lm0Var);
                                    }
                                }
                            } else if ((ok0VarN.f & 1024) != 0 && (ok0VarN instanceof nn)) {
                                int i = 0;
                                for (ok0 ok0Var3 = ((nn) ok0VarN).r; ok0Var3 != null; ok0Var3 = ok0Var3.i) {
                                    if ((ok0Var3.f & 1024) != 0) {
                                        i++;
                                        if (i == 1) {
                                            ok0VarN = ok0Var3;
                                        } else {
                                            if (lm0Var3 == null) {
                                                lm0Var3 = new lm0(new ok0[16]);
                                            }
                                            if (ok0VarN != null) {
                                                lm0Var3.b(ok0VarN);
                                                ok0VarN = null;
                                            }
                                            lm0Var3.b(ok0Var3);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            ok0VarN = g60.n(lm0Var3);
                        }
                        break;
                    }
                    ok0VarN = ok0VarN.i;
                }
            }
        }
    }

    public static final ex0 m(Throwable th) {
        g60.v(th, "exception");
        return new ex0(th);
    }

    public static final void n(a7 a7Var, long j, float f, x6 x6Var, c7 c7Var, ex exVar) {
        long jC = f == 0.0f ? x6Var.c() : (long) ((j - a7Var.c) / f);
        a7Var.g = j;
        a7Var.e.setValue(x6Var.b(jC));
        a7Var.f = x6Var.g(jC);
        if (x6Var.f(jC)) {
            a7Var.h = a7Var.g;
            a7Var.i.setValue(Boolean.FALSE);
        }
        E(a7Var, c7Var);
        exVar.g(a7Var);
    }

    public static final sv o(lm0 lm0Var, vv0 vv0Var, int i) {
        vv0 vv0VarD;
        if (ev.a(i, 3)) {
            vv0VarD = vv0Var.d(vv0Var.c() + 1, 0.0f);
        } else if (ev.a(i, 4)) {
            vv0VarD = vv0Var.d(-(vv0Var.c() + 1), 0.0f);
        } else if (ev.a(i, 5)) {
            vv0VarD = vv0Var.d(0.0f, vv0Var.b() + 1);
        } else {
            if (!ev.a(i, 6)) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            vv0VarD = vv0Var.d(0.0f, -(vv0Var.b() + 1));
        }
        int i2 = lm0Var.f;
        sv svVar = null;
        if (i2 > 0) {
            Object[] objArr = lm0Var.d;
            int i3 = 0;
            do {
                sv svVar2 = (sv) objArr[i3];
                if (g60.N(svVar2)) {
                    vv0 vv0VarI = g60.I(svVar2);
                    if (v(i, vv0VarI, vv0Var) && (!v(i, vv0VarD, vv0Var) || g(vv0Var, vv0VarI, vv0VarD, i) || (!g(vv0Var, vv0VarD, vv0VarI, i) && w(i, vv0Var, vv0VarI) < w(i, vv0Var, vv0VarD)))) {
                        svVar = svVar2;
                        vv0VarD = vv0VarI;
                    }
                }
                i3++;
            } while (i3 < i2);
        }
        return svVar;
    }

    public static final boolean p(sv svVar, int i, ex exVar) {
        vv0 vv0Var;
        lm0 lm0Var = new lm0(new sv[16]);
        l(svVar, lm0Var);
        if (lm0Var.f <= 1) {
            sv svVar2 = (sv) (lm0Var.k() ? null : lm0Var.d[0]);
            if (svVar2 != null) {
                return ((Boolean) exVar.g(svVar2)).booleanValue();
            }
            return false;
        }
        if (ev.a(i, 7)) {
            i = 4;
        }
        if (ev.a(i, 4) ? true : ev.a(i, 6)) {
            vv0 vv0VarI = g60.I(svVar);
            float f = vv0VarI.b;
            float f2 = vv0VarI.a;
            vv0Var = new vv0(f2, f, f2, f);
        } else {
            if (!(ev.a(i, 3) ? true : ev.a(i, 5))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            vv0 vv0VarI2 = g60.I(svVar);
            float f3 = vv0VarI2.d;
            float f4 = vv0VarI2.c;
            vv0Var = new vv0(f4, f3, f4, f3);
        }
        sv svVarO = o(lm0Var, vv0Var, i);
        if (svVarO != null) {
            return ((Boolean) exVar.g(svVarO)).booleanValue();
        }
        return false;
    }

    public static final boolean q(int i, a6 a6Var, sv svVar, vv0 vv0Var) {
        if (y(i, a6Var, svVar, vv0Var)) {
            return true;
        }
        Boolean bool = (Boolean) vi1.N(svVar, i, new wn(svVar, vv0Var, i, a6Var, 3));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final Rect r(TextPaint textPaint, CharSequence charSequence, int i, int i2) {
        int i3 = i;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (spanned.nextSpanTransition(i3 - 1, i2, MetricAffectingSpan.class) != i2) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                TextPaint textPaint2 = new TextPaint();
                while (i3 < i2) {
                    int iNextSpanTransition = spanned.nextSpanTransition(i3, i2, MetricAffectingSpan.class);
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i3, iNextSpanTransition, MetricAffectingSpan.class);
                    textPaint2.set(textPaint);
                    for (MetricAffectingSpan metricAffectingSpan : metricAffectingSpanArr) {
                        if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                            metricAffectingSpan.updateMeasureState(textPaint2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        br0.a(textPaint2, charSequence, i3, iNextSpanTransition, rect2);
                    } else {
                        textPaint2.getTextBounds(charSequence.toString(), i3, iNextSpanTransition, rect2);
                    }
                    rect.right = rect2.width() + rect.right;
                    rect.top = Math.min(rect.top, rect2.top);
                    rect.bottom = Math.max(rect.bottom, rect2.bottom);
                    i3 = iNextSpanTransition;
                }
                return rect;
            }
        }
        Rect rect3 = new Rect();
        if (Build.VERSION.SDK_INT >= 29) {
            br0.a(textPaint, charSequence, i3, i2, rect3);
        } else {
            textPaint.getTextBounds(charSequence.toString(), i3, i2, rect3);
        }
        return rect3;
    }

    public static final int s(int[] iArr) {
        return Math.min(iArr[2] - iArr[0], iArr[3] - iArr[1]);
    }

    public static final float t(pl plVar) {
        xk0 xk0Var = (xk0) plVar.c(d2.E);
        float fR = xk0Var != null ? xk0Var.r() : 1.0f;
        if (fR >= 0.0f) {
            return fR;
        }
        throw new IllegalStateException("negative scale factor");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006c A[LOOP:0: B:4:0x000d->B:37:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x006f A[EDGE_INSN: B:42:0x006f->B:38:0x006f BREAK  A[LOOP:0: B:4:0x000d->B:37:0x006c], SYNTHETIC] */
    public static final z11 u(l80 l80Var) {
        ok0 ok0Var = (ok0) l80Var.B.f;
        Object obj = null;
        if ((ok0Var.g & 8) != 0) {
            loop0: while (ok0Var != null) {
                if ((ok0Var.f & 8) == 0) {
                    if ((ok0Var.g & 8) != 0) {
                        break;
                        break;
                    }
                    ok0Var = ok0Var.i;
                } else {
                    ok0 ok0VarN = ok0Var;
                    lm0 lm0Var = null;
                    while (ok0VarN != null) {
                        if (ok0VarN instanceof z11) {
                            if (((z11) ok0VarN).U()) {
                                obj = ok0VarN;
                                break loop0;
                            }
                        } else if ((ok0VarN.f & 8) != 0 && (ok0VarN instanceof nn)) {
                            int i = 0;
                            for (ok0 ok0Var2 = ((nn) ok0VarN).r; ok0Var2 != null; ok0Var2 = ok0Var2.i) {
                                if ((ok0Var2.f & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        ok0VarN = ok0Var2;
                                    } else {
                                        if (lm0Var == null) {
                                            lm0Var = new lm0(new ok0[16]);
                                        }
                                        if (ok0VarN != null) {
                                            lm0Var.b(ok0VarN);
                                            ok0VarN = null;
                                        }
                                        lm0Var.b(ok0Var2);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        ok0VarN = g60.n(lm0Var);
                    }
                    if ((ok0Var.g & 8) != 0) {
                        break;
                    }
                    ok0Var = ok0Var.i;
                }
            }
        }
        return (z11) obj;
    }

    public static final boolean v(int i, vv0 vv0Var, vv0 vv0Var2) {
        boolean zA = ev.a(i, 3);
        float f = vv0Var.a;
        float f2 = vv0Var.c;
        if (zA) {
            float f3 = vv0Var2.c;
            float f4 = vv0Var2.a;
            if ((f3 <= f2 && f4 < f2) || f4 <= f) {
                return false;
            }
        } else if (ev.a(i, 4)) {
            float f5 = vv0Var2.a;
            float f6 = vv0Var2.c;
            if ((f5 >= f && f6 > f) || f6 >= f2) {
                return false;
            }
        } else {
            boolean zA2 = ev.a(i, 5);
            float f7 = vv0Var.b;
            float f8 = vv0Var.d;
            if (zA2) {
                float f9 = vv0Var2.d;
                float f10 = vv0Var2.b;
                if ((f9 <= f8 && f10 < f8) || f10 <= f7) {
                    return false;
                }
            } else {
                if (!ev.a(i, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                float f11 = vv0Var2.b;
                float f12 = vv0Var2.d;
                if ((f11 >= f7 && f12 > f7) || f12 >= f8) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:31:0x008b  */
    public static final long w(int i, vv0 vv0Var, vv0 vv0Var2) {
        float f;
        float f2;
        float f3;
        boolean zA;
        float fC;
        float fC2;
        boolean zA2 = ev.a(i, 3);
        float f4 = vv0Var2.b;
        float f5 = vv0Var2.a;
        if (!zA2) {
            if (ev.a(i, 4)) {
                f = f5 - vv0Var.c;
            } else if (ev.a(i, 5)) {
                f2 = vv0Var.b;
                f3 = vv0Var2.d;
            } else {
                if (!ev.a(i, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                f = f4 - vv0Var.d;
            }
            long jAbs = (long) Math.abs(Math.max(0.0f, f));
            if (ev.a(i, 3)) {
                zA = true;
            } else {
                zA = ev.a(i, 4);
            }
            if (zA) {
                float f6 = 2;
                fC = (vv0Var.b() / f6) + vv0Var.b;
                fC2 = (vv0Var2.b() / f6) + f4;
            } else {
                if (ev.a(i, 5) ? true : ev.a(i, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                float f7 = 2;
                fC = (vv0Var.c() / f7) + vv0Var.a;
                fC2 = (vv0Var2.c() / f7) + f5;
            }
            long jAbs2 = (long) Math.abs(fC - fC2);
            return (jAbs2 * jAbs2) + (((long) 13) * jAbs * jAbs);
        }
        f2 = vv0Var.a;
        f3 = vv0Var2.c;
        f = f2 - f3;
        long jAbs3 = (long) Math.abs(Math.max(0.0f, f));
        if (ev.a(i, 3)) {
            zA = true;
        } else {
            zA = ev.a(i, 4);
        }
        if (zA) {
            float f8 = 2;
            fC = (vv0Var.b() / f8) + vv0Var.b;
            fC2 = (vv0Var2.b() / f8) + f4;
        } else {
            if (ev.a(i, 5) ? true : ev.a(i, 6)) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            float f9 = 2;
            fC = (vv0Var.c() / f9) + vv0Var.a;
            fC2 = (vv0Var2.c() / f9) + f5;
        }
        long jAbs4 = (long) Math.abs(fC - fC2);
        return (jAbs4 * jAbs4) + (((long) 13) * jAbs3 * jAbs3);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v0 vb1, still in use, count: 2, list:
          (r2v0 vb1) from 0x00d0: MOVE (r24v0 vb1) = (r2v0 vb1)
          (r2v0 vb1) from 0x007f: MOVE (r24v2 vb1) = (r2v0 vb1)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:59)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    public static final defpackage.vb1 x(defpackage.vb1 r26, androidx.compose.ui.unit.LayoutDirection r27) {
        /*
            Method dump skipped, instruction units count: 413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k2.x(vb1, androidx.compose.ui.unit.LayoutDirection):vb1");
    }

    public static final boolean y(int i, a6 a6Var, sv svVar, vv0 vv0Var) {
        sv svVarO;
        lm0 lm0Var = new lm0(new sv[16]);
        ok0 ok0Var = svVar.d;
        if (!ok0Var.p) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        lm0 lm0Var2 = new lm0(new ok0[16]);
        ok0 ok0Var2 = ok0Var.i;
        if (ok0Var2 == null) {
            g60.i(lm0Var2, ok0Var);
        } else {
            lm0Var2.b(ok0Var2);
        }
        while (lm0Var2.l()) {
            ok0 ok0VarN = (ok0) lm0Var2.n(lm0Var2.f - 1);
            if ((ok0VarN.g & 1024) == 0) {
                g60.i(lm0Var2, ok0VarN);
            } else {
                while (ok0VarN != null) {
                    if ((ok0VarN.f & 1024) != 0) {
                        lm0 lm0Var3 = null;
                        while (ok0VarN != null) {
                            if (ok0VarN instanceof sv) {
                                sv svVar2 = (sv) ok0VarN;
                                if (svVar2.p) {
                                    lm0Var.b(svVar2);
                                }
                            } else if ((ok0VarN.f & 1024) != 0 && (ok0VarN instanceof nn)) {
                                int i2 = 0;
                                for (ok0 ok0Var3 = ((nn) ok0VarN).r; ok0Var3 != null; ok0Var3 = ok0Var3.i) {
                                    if ((ok0Var3.f & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            ok0VarN = ok0Var3;
                                        } else {
                                            if (lm0Var3 == null) {
                                                lm0Var3 = new lm0(new ok0[16]);
                                            }
                                            if (ok0VarN != null) {
                                                lm0Var3.b(ok0VarN);
                                                ok0VarN = null;
                                            }
                                            lm0Var3.b(ok0Var3);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            ok0VarN = g60.n(lm0Var3);
                        }
                        break;
                    }
                    ok0VarN = ok0VarN.i;
                }
            }
        }
        while (lm0Var.l() && (svVarO = o(lm0Var, vv0Var, i)) != null) {
            if (svVarO.y0().a) {
                return ((Boolean) a6Var.g(svVarO)).booleanValue();
            }
            if (q(i, a6Var, svVarO, vv0Var)) {
                return true;
            }
            lm0Var.m(svVarO);
        }
        return false;
    }

    public static final void z(String str) {
        throw new IllegalArgumentException(str);
    }
}
