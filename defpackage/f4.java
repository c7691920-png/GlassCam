package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.Choreographer;
import android.view.SurfaceView;
import android.view.View;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.Recomposer$State;
import androidx.lifecycle.Lifecycle$State;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes.dex */
public final class f4 extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f4(int i, Object obj, Object obj2) {
        super(1);
        this.e = i;
        this.f = obj;
        this.g = obj2;
    }

    private final Object b(Object obj) {
        xd1 xd1Var = (xd1) obj;
        q7 q7Var = (q7) this.f;
        it0 it0Var = (it0) q7Var.e;
        wd1 wd1Var = (wd1) this.g;
        synchronized (it0Var) {
            try {
                if (xd1Var.e) {
                    ((kr) q7Var.f).b(wd1Var, xd1Var);
                } else {
                    ((kr) q7Var.f).c(wd1Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ie1.a;
    }

    /* JADX WARN: Code duplicated, block: B:98:0x01ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:99:0x01ee  */
    @Override // defpackage.ex
    public final Object g(Object obj) {
        Typeface typefaceH;
        int i = 2;
        int i2 = 0;
        xd1 xd1Var = null;
        int i3 = 1;
        switch (this.e) {
            case 0:
                Context context = (Context) this.f;
                Context applicationContext = context.getApplicationContext();
                g4 g4Var = (g4) this.g;
                applicationContext.registerComponentCallbacks(g4Var);
                return new e4(i2, context, g4Var);
            case 1:
                Context context2 = (Context) this.f;
                Context applicationContext2 = context2.getApplicationContext();
                h4 h4Var = (h4) this.g;
                applicationContext2.registerComponentCallbacks(h4Var);
                return new e4(i3, context2, h4Var);
            case 2:
                SurfaceView surfaceView = new SurfaceView((Context) obj);
                ex exVar = (ex) this.f;
                q4 q4Var = (q4) this.g;
                exVar.g(q4Var);
                surfaceView.getHolder().addCallback(q4Var);
                return surfaceView;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                s5 s5Var = (s5) this.f;
                t5 t5Var = (t5) this.g;
                synchronized (s5Var.h) {
                    s5Var.j.remove(t5Var);
                }
                return ie1.a;
            case 4:
                ((Choreographer) ((u5) this.f).e).removeFrameCallback((t5) this.g);
                return ie1.a;
            case 5:
                ((l80) this.f).X(((pk0) obj).h((pk0) this.g));
                return ie1.a;
            case 6:
                us0.h((us0) obj, (vs0) this.f, ((m9) this.g).q);
                return ie1.a;
            case 7:
                n80 n80Var = (n80) obj;
                n80Var.a();
                nq.l(n80Var, ((lq0) this.f).a, (ta) this.g, null, 60);
                return ie1.a;
            case 8:
                n80 n80Var2 = (n80) obj;
                n80Var2.a();
                nq.l(n80Var2, (h5) this.f, (ta) this.g, null, 60);
                return ie1.a;
            case 9:
                ((fa) this.f).a.m((al) this.g);
                return ie1.a;
            case 10:
                sa saVar = (sa) this.f;
                Object obj2 = saVar.e;
                ra raVar = (ra) this.g;
                synchronized (obj2) {
                    saVar.g.remove(raVar);
                    if (saVar.g.isEmpty()) {
                        saVar.i.set(0);
                    }
                    break;
                }
                return ie1.a;
            case 11:
                df1 df1Var = (df1) this.f;
                en0.c(df1Var, (ot0) obj);
                d81 d81Var = dk.q;
                zp zpVar = (zp) this.g;
                float fB = ((ag1) od1.B(zpVar, d81Var)).b();
                long jB = k2.b(fB, fB);
                if (cf1.b(jB) <= 0.0f || cf1.c(jB) <= 0.0f) {
                    g60.Z("maximumVelocity should be a positive value. You specified=" + ((Object) cf1.g(jB)));
                    throw null;
                }
                float fB2 = cf1.b(jB);
                me0 me0Var = df1Var.a;
                float fB3 = me0Var.b(fB2);
                float fC = cf1.c(jB);
                me0 me0Var2 = df1Var.b;
                long jB2 = k2.b(fB3, me0Var2.b(fC));
                fm[] fmVarArr = (fm[]) me0Var.e;
                j8.c0(fmVarArr, 0, fmVarArr.length);
                me0Var.c = 0;
                fm[] fmVarArr2 = (fm[]) me0Var2.e;
                j8.c0(fmVarArr2, 0, fmVarArr2.length);
                me0Var2.c = 0;
                df1Var.c = 0L;
                ab abVar = zpVar.w;
                if (abVar != null) {
                    dq dqVar = eq.a;
                    abVar.n(new lp(k2.b(Float.isNaN(cf1.b(jB2)) ? 0.0f : cf1.b(jB2), Float.isNaN(cf1.c(jB2)) ? 0.0f : cf1.c(jB2))));
                }
                return ie1.a;
            case 12:
                long j = ((jp) obj).a;
                iq iqVar = (iq) this.g;
                long jI = io0.i(iqVar.F ? -1.0f : 1.0f, j);
                Orientation orientation = iqVar.B;
                dq dqVar2 = eq.a;
                ((b51) this.f).a.a(orientation == Orientation.d ? io0.e(jI) : io0.d(jI));
                return ie1.a;
            case 13:
                ((ol0) this.f).b((b60) this.g);
                return ie1.a;
            case 14:
                hw hwVar = (hw) this.f;
                hwVar.d.getClass();
                wd1 wd1Var = (wd1) this.g;
                d1 d1Var = hwVar.e;
                d1Var.getClass();
                gw gwVar = wd1Var.a;
                boolean z = gwVar == null ? true : gwVar instanceof vm;
                ht0 ht0Var = (ht0) d1Var.e;
                int i4 = wd1Var.c;
                vw vwVar = wd1Var.b;
                if (z) {
                    typefaceH = ht0Var.e(vwVar, i4);
                } else {
                    if (!(gwVar instanceof s20)) {
                        if (gwVar instanceof ud0) {
                            typefaceH = (Typeface) ((ud0) gwVar).c.e;
                        }
                        if (xd1Var != null) {
                            return xd1Var;
                        }
                        throw new IllegalStateException("Could not load font");
                    }
                    typefaceH = ht0Var.h((s20) gwVar, vwVar, i4);
                }
                xd1Var = new xd1(typefaceH, true);
                if (xd1Var != null) {
                    return xd1Var;
                }
                throw new IllegalStateException("Could not load font");
            case 15:
                t70 t70Var = (t70) this.f;
                Object obj3 = t70Var.b;
                pd pdVar = (pd) this.g;
                synchronized (obj3) {
                    ((ArrayList) t70Var.c).remove(pdVar);
                }
                return ie1.a;
            case 16:
                eb0 eb0Var = (eb0) this.f;
                LinkedHashSet linkedHashSet = eb0Var.c;
                Object obj4 = this.g;
                linkedHashSet.remove(obj4);
                return new e4(i, eb0Var, obj4);
            case 17:
                Throwable th = (Throwable) obj;
                ov0 ov0Var = (ov0) this.f;
                Object obj5 = ov0Var.b;
                Throwable th2 = (Throwable) this.g;
                synchronized (obj5) {
                    if (th2 == null) {
                        th2 = null;
                    } else if (th != null) {
                        try {
                            if (th instanceof CancellationException) {
                                th = null;
                            }
                            if (th != null) {
                                hm.m(th2, th);
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    ov0Var.d = th2;
                    p71 p71Var = ov0Var.r;
                    Recomposer$State recomposer$State = Recomposer$State.d;
                    p71Var.getClass();
                    p71Var.j(null, recomposer$State);
                }
                return ie1.a;
            case 18:
                ((yj) this.f).x(obj);
                em0 em0Var = (em0) this.g;
                if (em0Var != null) {
                    em0Var.a(obj);
                }
                return ie1.a;
            case 19:
                long j2 = ((jp) obj).a;
                long jA = ((p11) this.g).d == Orientation.e ? io0.a(j2, 1) : io0.a(j2, 2);
                p11 p11Var = ((m11) this.f).a;
                p11Var.g = 1;
                tq0 tq0Var = p11Var.b;
                if (tq0Var == null || !(p11Var.a.b() || p11Var.a.d())) {
                    p11.a(p11Var, p11Var.h, jA, 1);
                } else {
                    tq0Var.h(jA, p11Var.g, p11Var.j);
                }
                return ie1.a;
            case 20:
                us0.h((us0) obj, (vs0) this.f, ((f41) this.g).H);
                return ie1.a;
            case 21:
                yi0.y((gl) this.f, null, CoroutineStart.g, new yc1((ad1) this.g, null), 1);
                return new zc1();
            case 22:
                ad1 ad1Var = (ad1) this.f;
                n61 n61Var = ad1Var.j;
                ad1 ad1Var2 = (ad1) this.g;
                n61Var.add(ad1Var2);
                return new e4(3, ad1Var, ad1Var2);
            case 23:
                return new e4(4, (ad1) this.f, (uc1) this.g);
            case 24:
                return b(obj);
            case 25:
                ((Number) obj).longValue();
                se1 se1Var = (se1) this.f;
                float f = se1Var.e;
                se1Var.e = 0.0f;
                ((ex) this.g).g(Float.valueOf(f));
                return ie1.a;
            case 26:
                xh1 xh1Var = (xh1) this.f;
                int i5 = xh1Var.s;
                View view = (View) this.g;
                if (i5 == 0) {
                    Field field = vf1.a;
                    l50 l50Var = xh1Var.t;
                    nf1.u(view, l50Var);
                    if (view.isAttachedToWindow()) {
                        view.requestApplyInsets();
                    }
                    view.addOnAttachStateChangeListener(l50Var);
                    vf1.b(view, l50Var);
                }
                xh1Var.s++;
                return new e4(5, xh1Var, view);
            default:
                w2 w2Var = (w2) obj;
                qi1 qi1Var = (qi1) this.f;
                if (!qi1Var.f) {
                    tb0 tb0VarA = w2Var.a.a();
                    ri riVar = (ri) this.g;
                    qi1Var.h = riVar;
                    if (qi1Var.g == null) {
                        qi1Var.g = tb0VarA;
                        tb0VarA.a(qi1Var);
                    } else if (tb0VarA.c.compareTo(Lifecycle$State.f) >= 0) {
                        qi1Var.e.j(new ri(-2000640158, new pi1(qi1Var, riVar, i3), true));
                    }
                }
                return ie1.a;
        }
    }
}
