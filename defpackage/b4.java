package defpackage;

import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final class b4 implements ro {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.ro
    public final void a() {
        switch (this.a) {
            case 0:
                ((uo) this.b).a.a();
                break;
            case 1:
                ((o90) this.b).d = null;
                break;
            case 2:
                ((aa0) this.b).c = null;
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                w90 w90Var = (w90) this.b;
                int iG = w90Var.d.g();
                for (int i = 0; i < iG; i++) {
                    w90Var.b();
                }
                break;
            default:
                ((ad1) this.b).i();
                break;
        }
    }
}
