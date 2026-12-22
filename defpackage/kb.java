package defpackage;

import com.ellioxf.smoothcam.camera.CameraUiStateHolder$CameraMode;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import com.ellioxf.smoothcam.ui.glass.LiquidGlassThemeEngine$OpticalMode;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kb implements ex {
    public final /* synthetic */ int d;

    public /* synthetic */ kb(int i) {
        this.d = i;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        switch (this.d) {
            case 0:
                g60.v((CameraUiStateHolder$CameraMode) obj, "it");
                return ie1.a;
            case 1:
                ((Float) obj).getClass();
                return ie1.a;
            case 2:
                ((Integer) obj).getClass();
                return ie1.a;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                nl nlVar = (nl) obj;
                if (nlVar instanceof rl) {
                    return (rl) nlVar;
                }
                return null;
            case 4:
                g60.v((at) obj, "it");
                return ie1.a;
            case 5:
                if (obj != null) {
                    throw new ClassCastException();
                }
                g60.v(null, "it");
                return ie1.a;
            case 6:
                return Boolean.valueOf(obj == null);
            case 7:
                g60.v((LiquidGlassThemeEngine$OpticalMode) obj, "it");
                return ie1.a;
            default:
                g60.v((String) obj, "it");
                return ie1.a;
        }
    }
}
