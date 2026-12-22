package defpackage;

import android.view.View;
import com.ellioxf.smoothcam.b;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vo0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ b e;

    public /* synthetic */ vo0(b bVar, int i) {
        this.d = i;
        this.e = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.d) {
            case 0:
                this.e.m();
                break;
            case 1:
                b bVar = this.e;
                bVar.d(bVar.u, 60L, 650L);
                bVar.d(bVar.v, 220L, 700L);
                View[] viewArr = bVar.x;
                bVar.d(viewArr[0], 450L, 650L);
                bVar.d(viewArr[1], 600L, 650L);
                bVar.d(viewArr[2], 750L, 650L);
                bVar.d(bVar.w, 920L, 700L);
                break;
            case 2:
                this.e.k.setVisibility(8);
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                b bVar2 = this.e;
                bVar2.getClass();
                try {
                    bVar2.b.removeView(bVar2.h);
                    break;
                } catch (Exception unused) {
                }
                bVar2.c.d(true);
                break;
            default:
                b bVar3 = this.e;
                bVar3.getClass();
                try {
                    bVar3.b.removeView(bVar3.h);
                    break;
                } catch (Exception unused2) {
                }
                bVar3.c.d(false);
                break;
        }
    }
}
