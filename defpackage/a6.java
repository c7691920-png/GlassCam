package defpackage;

import android.graphics.Canvas;
import android.view.DragEvent;
import androidx.compose.ui.focus.a;
import androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.viewinterop.ViewFactoryHolder;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class a6 extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a6(sv svVar, a aVar, ex exVar) {
        super(1);
        this.e = 4;
        this.f = svVar;
        this.g = aVar;
        this.h = (s70) exVar;
    }

    /* JADX WARN: Type inference failed for: r0v34, types: [ex, s70] */
    @Override // defpackage.ex
    public final Object g(Object obj) {
        long j;
        boolean zBooleanValue;
        switch (this.e) {
            case 0:
                rd rdVarH = ((nq) obj).V().h();
                ViewFactoryHolder viewFactoryHolder = (ViewFactoryHolder) this.f;
                if (viewFactoryHolder.getView().getVisibility() != 8) {
                    viewFactoryHolder.x = true;
                    AndroidComposeView androidComposeView = ((l80) this.h).l;
                    if (androidComposeView == null) {
                        androidComposeView = null;
                    }
                    if (androidComposeView != null) {
                        Canvas canvasA = q2.a(rdVarH);
                        androidComposeView.getAndroidViewsHandler$ui_release().getClass();
                        ((ViewFactoryHolder) this.g).draw(canvasA);
                    }
                    viewFactoryHolder.x = false;
                }
                return ie1.a;
            case 1:
                float fFloatValue = ((Number) obj).floatValue();
                dl dlVar = (dl) this.f;
                float f = dlVar.s ? 1.0f : -1.0f;
                p11 p11Var = dlVar.r;
                long jD = p11Var.d(p11Var.g(f * fFloatValue));
                p11 p11Var2 = ((m11) this.h).a;
                float f2 = p11Var.f(p11Var.d(p11.a(p11Var2, p11Var2.h, jD, 1))) * f;
                if (Math.abs(f2) < Math.abs(fFloatValue)) {
                    String str = "Scroll animation cancelled because scroll was not consumed (" + f2 + " < " + fFloatValue + ')';
                    r60 r60Var = (r60) this.g;
                    CancellationException cancellationException = new CancellationException(str);
                    cancellationException.initCause(null);
                    r60Var.a(cancellationException);
                }
                return ie1.a;
            case 2:
                fd1 fd1Var = (fd1) obj;
                hp hpVar = (hp) fd1Var;
                if (((gp) g60.V((hp) this.g).getDragAndDropManager()).b.contains(hpVar)) {
                    DragEvent dragEvent = (DragEvent) ((d1) this.h).e;
                    if (hm.h(hpVar, wk0.a(dragEvent.getX(), dragEvent.getY()))) {
                        ((aw0) this.f).d = fd1Var;
                        return TraversableNode$Companion$TraverseDescendantsAction.f;
                    }
                }
                return TraversableNode$Companion$TraverseDescendantsAction.d;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                gx0 gx0Var = (gx0) obj;
                tc1 tc1Var = (tc1) this.f;
                gx0Var.a(tc1Var != null ? ((Number) tc1Var.getValue()).floatValue() : 1.0f);
                tc1 tc1Var2 = (tc1) this.g;
                gx0Var.c(tc1Var2 != null ? ((Number) tc1Var2.getValue()).floatValue() : 1.0f);
                gx0Var.d(tc1Var2 != null ? ((Number) tc1Var2.getValue()).floatValue() : 1.0f);
                tc1 tc1Var3 = (tc1) this.h;
                if (tc1Var3 != null) {
                    j = 0;
                    ((rc1) tc1Var3.getValue()).getClass();
                } else {
                    j = rc1.a;
                }
                gx0Var.e(j);
                return ie1.a;
            case 4:
                sv svVar = (sv) obj;
                if (g60.p(svVar, (sv) this.f)) {
                    zBooleanValue = false;
                } else {
                    if (g60.p(svVar, ((a) this.g).d)) {
                        throw new IllegalStateException("Focus search landed at the root.");
                    }
                    zBooleanValue = ((Boolean) ((s70) this.h).g(svVar)).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            case 5:
                us0 us0Var = (us0) obj;
                ArrayList arrayList = (ArrayList) this.f;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    ta0 ta0Var = (ta0) this.g;
                    if (i >= size) {
                        if (ta0Var != null) {
                            ta0Var.f(us0Var);
                        }
                        ((gm0) this.h).getValue();
                        return ie1.a;
                    }
                    ta0 ta0Var2 = (ta0) arrayList.get(i);
                    if (ta0Var2 != ta0Var) {
                        ta0Var2.f(us0Var);
                    }
                    i++;
                }
                break;
            case 6:
                us0 us0Var2 = (us0) obj;
                zq0 zq0Var = (zq0) this.f;
                boolean z = zq0Var.u;
                ej0 ej0Var = (ej0) this.h;
                vs0 vs0Var = (vs0) this.g;
                if (z) {
                    us0.f(us0Var2, vs0Var, ej0Var.h(zq0Var.q), ej0Var.h(zq0Var.r));
                } else {
                    us0.d(us0Var2, vs0Var, ej0Var.h(zq0Var.q), ej0Var.h(zq0Var.r));
                }
                return ie1.a;
            default:
                hz0 hz0Var = (hz0) this.f;
                LinkedHashMap linkedHashMap = hz0Var.b;
                Object obj2 = this.g;
                if (linkedHashMap.containsKey(obj2)) {
                    throw new IllegalArgumentException(("Key " + obj2 + " was used multiple times ").toString());
                }
                hz0Var.a.remove(obj2);
                LinkedHashMap linkedHashMap2 = hz0Var.b;
                fz0 fz0Var = (fz0) this.h;
                linkedHashMap2.put(obj2, fz0Var);
                return new gz0(fz0Var, hz0Var, obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(ViewFactoryHolder viewFactoryHolder, l80 l80Var, ViewFactoryHolder viewFactoryHolder2) {
        super(1);
        this.e = 0;
        this.f = viewFactoryHolder;
        this.h = l80Var;
        this.g = viewFactoryHolder2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a6(Object obj, Object obj2, Object obj3, int i) {
        super(1);
        this.e = i;
        this.f = obj;
        this.g = obj2;
        this.h = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(ArrayList arrayList, ta0 ta0Var, boolean z, gm0 gm0Var) {
        super(1);
        this.e = 5;
        this.f = arrayList;
        this.g = ta0Var;
        this.h = gm0Var;
    }
}
