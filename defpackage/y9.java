package defpackage;

import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.window.PopupLayout;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final class y9 extends s70 implements gx {
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y9(int i, int i2, Object obj) {
        super(2);
        this.e = i2;
        this.g = obj;
        this.f = i;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        switch (this.e) {
            case 0:
                ((Number) obj2).intValue();
                int iO = eo0.o(this.f | 1);
                aa.a((pk0) this.g, (sj) obj, iO);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iO2 = eo0.o(this.f | 1);
                ((ComposeView) this.g).a((sj) obj, iO2);
                break;
            case 2:
                sj sjVar = (sj) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && sjVar.B()) {
                    sjVar.P();
                } else {
                    ma0 ma0Var = (ma0) this.g;
                    pl0 pl0Var = ma0Var.b.a;
                    int i = this.f;
                    d60 d60VarB = pl0Var.b(i);
                    int i2 = i - d60VarB.a;
                    d60VarB.c.b.d(ma0Var.c, Integer.valueOf(i2), sjVar, 0);
                }
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                ((Number) obj2).intValue();
                int iO3 = eo0.o(this.f | 1);
                hm.d((ri) this.g, (sj) obj, iO3);
                break;
            default:
                ((Number) obj2).intValue();
                int iO4 = eo0.o(this.f | 1);
                ((PopupLayout) this.g).a((sj) obj, iO4);
                break;
        }
        return ie1.a;
    }
}
