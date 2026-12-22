package defpackage;

import com.ellioxf.smoothcam.camera.CameraUiStateHolder$CameraMode;
import com.ellioxf.smoothcam.camera.CameraUiStateHolder$StabilizationMode;
import com.ellioxf.smoothcam.gallery.GalleryStateHolder$Filter;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import com.ellioxf.smoothcam.ui.glass.LiquidGlassThemeEngine$OpticalMode;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rb implements cx {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ rb(int i, Object obj, Object obj2) {
        this.d = i;
        this.e = obj;
        this.f = obj2;
    }

    @Override // defpackage.cx
    public final Object a() {
        switch (this.d) {
            case 0:
                ((nb) this.e).a.g((CameraUiStateHolder$CameraMode) this.f);
                break;
            case 1:
                ((ex) this.e).g((at) this.f);
                break;
            case 2:
                ((ex) this.e).g((xq) ((gm0) this.f).getValue());
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                ((ex) this.e).g(Integer.valueOf(((GalleryStateHolder$Filter) this.f).d));
                break;
            case 4:
                ((z21) this.e).c.g((LiquidGlassThemeEngine$OpticalMode) this.f);
                break;
            case 5:
                ((z21) this.e).g.g(((n51) this.f).a);
                break;
            default:
                gm0 gm0Var = (gm0) this.f;
                CameraUiStateHolder$StabilizationMode cameraUiStateHolder$StabilizationMode = ((bd) gm0Var.getValue()).l;
                CameraUiStateHolder$StabilizationMode cameraUiStateHolder$StabilizationMode2 = CameraUiStateHolder$StabilizationMode.d;
                if (cameraUiStateHolder$StabilizationMode == cameraUiStateHolder$StabilizationMode2) {
                    cameraUiStateHolder$StabilizationMode2 = CameraUiStateHolder$StabilizationMode.e;
                }
                ((cd) this.e).c(cameraUiStateHolder$StabilizationMode2, ((bd) gm0Var.getValue()).m);
                break;
        }
        return ie1.a;
    }
}
