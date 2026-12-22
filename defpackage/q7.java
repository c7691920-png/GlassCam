package defpackage;

import android.graphics.Matrix;
import android.os.Handler;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.View;
import androidx.compose.ui.node.LayoutNode$LayoutState;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.LinkedHashMap;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class q7 implements gb, qv0, ir, su, uz0 {
    public final /* synthetic */ int d;
    public Object e;
    public Object f;

    public /* synthetic */ q7(int i, Object obj, Object obj2) {
        this.d = i;
        this.e = obj;
        this.f = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [ok0] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [ok0] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [lm0] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [lm0] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v5 */
    public static void j(l80 l80Var) {
        s80 s80Var = l80Var.C;
        int i = 0;
        if (s80Var.c == LayoutNode$LayoutState.h && !s80Var.e && !s80Var.d && !l80Var.L && l80Var.E()) {
            ok0 ok0Var = (ok0) l80Var.B.f;
            if ((ok0Var.g & 256) != 0) {
                while (ok0Var != null) {
                    if ((ok0Var.f & 256) != 0) {
                        ?? N = ok0Var;
                        ?? lm0Var = 0;
                        while (N != 0) {
                            if (N instanceof t20) {
                                t20 t20Var = (t20) N;
                                t20Var.B(g60.S(t20Var, 256));
                            } else if ((N.f & 256) != 0 && (N instanceof nn)) {
                                ok0 ok0Var2 = ((nn) N).r;
                                int i2 = 0;
                                N = N;
                                lm0Var = lm0Var;
                                while (ok0Var2 != null) {
                                    if ((ok0Var2.f & 256) != 0) {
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
                    if ((ok0Var.g & 256) == 0) {
                        break;
                    } else {
                        ok0Var = ok0Var.i;
                    }
                }
            }
        }
        l80Var.K = false;
        lm0 lm0VarV = l80Var.v();
        int i3 = lm0VarV.f;
        if (i3 > 0) {
            Object[] objArr = lm0VarV.d;
            do {
                j((l80) objArr[i]);
                i++;
            } while (i < i3);
        }
    }

    @Override // defpackage.ir
    public Object a() {
        return (me1) this.e;
    }

    @Override // defpackage.ir
    public boolean b(CharSequence charSequence, int i, int i2, ud1 ud1Var) {
        if ((ud1Var.c & 4) > 0) {
            return true;
        }
        if (((me1) this.e) == null) {
            this.e = new me1(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((w4) this.f).getClass();
        ((me1) this.e).setSpan(new vd1(ud1Var), i, i2, 33);
        return true;
    }

    @Override // defpackage.su
    public Object c(tu tuVar, hl hlVar) {
        Object objC = ((ve) this.e).c(new r6(new wv0(), tuVar, (k71) this.f, 2), hlVar);
        return objC == CoroutineSingletons.d ? objC : ie1.a;
    }

    @Override // defpackage.gb
    public void d(View view, float[] fArr) {
        f60.J(fArr);
        o(view, fArr);
    }

    @Override // defpackage.uz0
    public Object f(dz0 dz0Var, Object obj) {
        return ((gx) this.e).f(dz0Var, obj);
    }

    public void g(l80 l80Var) {
        if (l80Var.D()) {
            ((hd1) this.f).add(l80Var);
        } else {
            g60.Z("DepthSortedSet.add called on an unattached node");
            throw null;
        }
    }

    public void h(l80 l80Var, boolean z) {
        q7 q7Var = (q7) this.f;
        q7 q7Var2 = (q7) this.e;
        if (z) {
            q7Var2.g(l80Var);
            q7Var.g(l80Var);
        } else {
            if (((hd1) q7Var2.f).contains(l80Var)) {
                return;
            }
            q7Var.g(l80Var);
        }
    }

    public boolean i(l80 l80Var, boolean z) {
        boolean zContains = ((hd1) ((q7) this.e).f).contains(l80Var);
        if (z) {
            return zContains;
        }
        return zContains || ((hd1) ((q7) this.f).f).contains(l80Var);
    }

    public cj0 k() {
        return (cj0) ((qr0) this.f).getValue();
    }

    public boolean l() {
        return !(((hd1) ((q7) this.f).f).isEmpty() && ((hd1) ((q7) this.e).f).isEmpty());
    }

    @Override // defpackage.qv0
    public boolean m(int i, int i2, int[] iArr) {
        Cif cif = (Cif) this.f;
        sv0 sv0Var = (sv0) this.e;
        if (cif.P || !cif.k || cif.h == null || sv0Var == null || iArr == null || !cif.j.compareAndSet(false, true)) {
            return false;
        }
        Handler handler = cif.h;
        if (handler == null) {
            cif.j.set(false);
            return false;
        }
        int i3 = cif.f0;
        cif.f0 = i3 ^ 1;
        int i4 = i * i2;
        int[][] iArr2 = cif.d0;
        int[] iArr3 = iArr2[i3];
        if (iArr3 == null || iArr3.length != i4) {
            iArr3 = new int[i4];
            iArr2[i3] = iArr3;
        }
        System.arraycopy(iArr, 0, iArr3, 0, i4);
        handler.post(new hf(cif, sv0Var, i, i2, iArr3, i3));
        return true;
    }

    public boolean n(l80 l80Var) {
        if (l80Var.D()) {
            return ((hd1) this.f).remove(l80Var);
        }
        g60.Z("DepthSortedSet.remove called on an unattached node");
        throw null;
    }

    public void o(View view, float[] fArr) {
        Object parent = view.getParent();
        boolean z = parent instanceof View;
        float[] fArr2 = (float[]) this.e;
        if (z) {
            o((View) parent, fArr);
            float f = -view.getScrollX();
            float f2 = -view.getScrollY();
            f60.J(fArr2);
            f60.S(fArr2, f, f2);
            wi0.R(fArr, fArr2);
            float left = view.getLeft();
            float top = view.getTop();
            f60.J(fArr2);
            f60.S(fArr2, left, top);
            wi0.R(fArr, fArr2);
        } else {
            int[] iArr = (int[]) this.f;
            view.getLocationInWindow(iArr);
            float f3 = -view.getScrollX();
            float f4 = -view.getScrollY();
            f60.J(fArr2);
            f60.S(fArr2, f3, f4);
            wi0.R(fArr, fArr2);
            float f5 = iArr[0];
            float f6 = iArr[1];
            f60.J(fArr2);
            f60.S(fArr2, f5, f6);
            wi0.R(fArr, fArr2);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        hm.d0(fArr2, matrix);
        wi0.R(fArr, fArr2);
    }

    @Override // defpackage.qv0
    public boolean p() {
        return ((Cif) this.f).j.get();
    }

    public String toString() {
        switch (this.d) {
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                return ((hd1) this.f).toString();
            case 22:
                return "Bounds{lower=" + ((k50) this.e) + " upper=" + ((k50) this.f) + "}";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ q7(int i, Object obj, Object obj2, boolean z) {
        this.d = i;
        this.f = obj;
        this.e = obj2;
    }

    public q7(l80 l80Var, cj0 cj0Var) {
        this.d = 8;
        this.e = l80Var;
        this.f = wk0.E(cj0Var, d2.M);
    }

    public q7(int i) {
        this.d = i;
        switch (i) {
            case 4:
                this.e = new q7(3);
                this.f = new q7(3);
                break;
            case 11:
                this.e = wk0.E(Boolean.FALSE, d2.M);
                break;
            case 13:
                this.e = new lm0(new l80[16]);
                break;
            case 15:
                this.e = new LinkedHashMap();
                this.f = new LinkedHashMap();
                break;
            case 19:
                this.e = new it0(18);
                this.f = new kr();
                break;
            case 21:
                this.e = new lm0(new Reference[16]);
                this.f = new ReferenceQueue();
                break;
            default:
                this.e = vi1.G(ck.l);
                this.f = new hd1(new p3(6));
                break;
        }
    }

    public q7(p90 p90Var) {
        this.d = 10;
        this.e = p90Var;
        this.f = new LinkedHashMap();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q7(Object obj) {
        this(11);
        this.d = 11;
        this.f = wk0.E(obj, d2.M);
        wk0.E(obj, d2.M);
    }

    public q7(float[] fArr) {
        this.d = 1;
        this.e = fArr;
        this.f = new int[2];
    }
}
