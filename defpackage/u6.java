package defpackage;

import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final class u6 extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ vs0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u6(vs0 vs0Var, int i) {
        super(1);
        this.e = i;
        this.f = vs0Var;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        switch (this.e) {
            case 0:
                us0.d((us0) obj, this.f, 0, 0);
                break;
            case 1:
                us0.d((us0) obj, this.f, 0, 0);
                break;
            case 2:
                us0.d((us0) obj, this.f, 0, 0);
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                us0.f((us0) obj, this.f, 0, 0);
                break;
            case 4:
                us0.g((us0) obj, this.f, 0, 0);
                break;
            case 5:
                us0.f((us0) obj, this.f, 0, 0);
                break;
            case 6:
                us0.d((us0) obj, this.f, 0, 0);
                break;
            default:
                us0.d((us0) obj, this.f, 0, 0);
                break;
        }
        return ie1.a;
    }
}
