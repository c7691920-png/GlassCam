package defpackage;

import com.ellioxf.smoothcam.camera.CameraUiStateHolder$CameraMode;
import com.ellioxf.smoothcam.camera.CameraUiStateHolder$HorizonLockMode;
import com.ellioxf.smoothcam.camera.CameraUiStateHolder$StabilizationMode;
import com.ellioxf.smoothcam.gallery.GalleryStateHolder$Filter;

/* JADX INFO: loaded from: classes.dex */
public final class cd {
    public final p71 a;
    public final fv0 b;

    public cd(int i) {
        switch (i) {
            case 1:
                p71 p71VarN = od1.n(new l20(0, 0, 0, false, 1, GalleryStateHolder$Filter.ALL, true, false, false));
                this.a = p71VarN;
                this.b = new fv0(p71VarN);
                break;
            default:
                p71 p71VarN2 = od1.n(new bd(CameraUiStateHolder$CameraMode.h, "0", false, 1.0f, 1.0f, 10.0f, 0, false, false, 0L, 1, CameraUiStateHolder$StabilizationMode.d, CameraUiStateHolder$HorizonLockMode.d, "", 1.0f, 2.8f, 1, false, false, false, 1.0f, true, 65, 14, true, true, true));
                this.a = p71VarN2;
                this.b = new fv0(p71VarN2);
                break;
        }
    }

    public void a(String str, float f) {
        p71 p71Var;
        Object value;
        do {
            p71Var = this.a;
            value = p71Var.getValue();
        } while (!p71Var.i(value, bd.a((bd) value, null, null, false, 0.0f, 0.0f, 0.0f, false, 0L, 0, null, null, str, vn0.m(f, 0.0f, 1.0f), 0.0f, false, 0, 0, false, false, false, 134193151)));
    }

    public void b(float f, boolean z, int i, int i2, boolean z2, boolean z3, boolean z4) {
        p71 p71Var;
        Object value;
        do {
            p71Var = this.a;
            value = p71Var.getValue();
        } while (!p71Var.i(value, bd.a((bd) value, null, null, false, 0.0f, 0.0f, 0.0f, false, 0L, 0, null, null, null, 0.0f, vn0.m(f, 0.78f, 1.15f), z, vn0.n(i, 0, 100), vn0.n(i2, 4, 60), z2, z3, z4, 1048575)));
    }

    public void c(CameraUiStateHolder$StabilizationMode cameraUiStateHolder$StabilizationMode, CameraUiStateHolder$HorizonLockMode cameraUiStateHolder$HorizonLockMode) {
        p71 p71Var;
        Object value;
        g60.v(cameraUiStateHolder$StabilizationMode, "stab");
        g60.v(cameraUiStateHolder$HorizonLockMode, "horizon");
        do {
            p71Var = this.a;
            value = p71Var.getValue();
        } while (!p71Var.i(value, bd.a((bd) value, null, null, false, 0.0f, 0.0f, 0.0f, false, 0L, 0, cameraUiStateHolder$StabilizationMode, cameraUiStateHolder$HorizonLockMode, null, 0.0f, 0.0f, false, 0, 0, false, false, false, 134211583)));
    }
}
