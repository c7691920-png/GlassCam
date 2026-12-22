package defpackage;

import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qb implements cx {
    public final /* synthetic */ int d;
    public final /* synthetic */ gm0 e;

    public /* synthetic */ qb(gm0 gm0Var, int i) {
        this.d = i;
        this.e = gm0Var;
    }

    @Override // defpackage.cx
    public final Object a() {
        switch (this.d) {
            case 0:
                gm0 gm0Var = this.e;
                gm0Var.setValue(Boolean.valueOf(!((Boolean) gm0Var.getValue()).booleanValue()));
                break;
            case 1:
                gm0 gm0Var2 = this.e;
                gm0Var2.setValue(Boolean.valueOf(!od1.k(gm0Var2)));
                break;
            case 2:
                gm0 gm0Var3 = this.e;
                gm0Var3.setValue(Boolean.valueOf(!((Boolean) gm0Var3.getValue()).booleanValue()));
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                gm0 gm0Var4 = this.e;
                gm0Var4.setValue(Boolean.valueOf(!((Boolean) gm0Var4.getValue()).booleanValue()));
                break;
            case 4:
                this.e.setValue(Boolean.FALSE);
                break;
            case 5:
                gm0 gm0Var5 = this.e;
                gm0Var5.setValue(Boolean.valueOf(!((Boolean) gm0Var5.getValue()).booleanValue()));
                break;
            default:
                wq.f = (xq) this.e.getValue();
                break;
        }
        return ie1.a;
    }
}
