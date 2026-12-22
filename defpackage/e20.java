package defpackage;

import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import com.ellioxf.smoothcam.ui.compose.d;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e20 implements gx {
    public final /* synthetic */ int d = 1;
    public final /* synthetic */ wq e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ e20(cd cdVar, cd cdVar2, wq wqVar, NativeBridge nativeBridge, int i) {
        this.g = cdVar;
        this.h = cdVar2;
        this.e = wqVar;
        this.i = nativeBridge;
        this.f = i;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        switch (this.d) {
            case 0:
                ((Integer) obj2).getClass();
                int iO = eo0.o(this.f | 1);
                ex exVar = (ex) this.h;
                cx cxVar = (cx) this.i;
                wi0.i(this.e, (xq) this.g, exVar, cxVar, (sj) obj, iO);
                break;
            default:
                ((Integer) obj2).intValue();
                d.a((cd) this.g, (cd) this.h, this.e, (NativeBridge) this.i, (sj) obj, eo0.o(this.f | 1));
                break;
        }
        return ie1.a;
    }

    public /* synthetic */ e20(wq wqVar, xq xqVar, ex exVar, cx cxVar, int i) {
        this.e = wqVar;
        this.g = xqVar;
        this.h = exVar;
        this.i = cxVar;
        this.f = i;
    }
}
