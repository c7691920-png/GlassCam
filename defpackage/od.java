package defpackage;

import android.view.Surface;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class od implements hx {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ od(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    @Override // defpackage.hx
    public final Object e(Object obj, Object obj2, Object obj3) {
        switch (this.d) {
            case 0:
                ((ed) this.e).g((Throwable) obj);
                break;
            case 1:
                ((l21) this.e).b();
                break;
            default:
                Surface surface = (Surface) obj;
                ((Integer) obj2).intValue();
                ((Integer) obj3).intValue();
                g60.v(surface, "surface");
                NativeBridge nativeBridge = (NativeBridge) this.e;
                if (nativeBridge != null) {
                    nativeBridge.attachSurface(false, surface);
                }
                break;
        }
        return ie1.a;
    }
}
