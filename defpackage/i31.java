package defpackage;

import com.ellioxf.smoothcam.camera.CameraUiStateHolder$HorizonLockMode;
import com.ellioxf.smoothcam.camera.CameraUiStateHolder$StabilizationMode;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i31 implements cx {
    public final /* synthetic */ int d = 1;
    public final /* synthetic */ z21 e;
    public final /* synthetic */ bd f;
    public final /* synthetic */ Enum g;

    public /* synthetic */ i31(z21 z21Var, bd bdVar, CameraUiStateHolder$HorizonLockMode cameraUiStateHolder$HorizonLockMode) {
        this.e = z21Var;
        this.f = bdVar;
        this.g = cameraUiStateHolder$HorizonLockMode;
    }

    @Override // defpackage.cx
    public final Object a() {
        switch (this.d) {
            case 0:
                this.e.e.f((CameraUiStateHolder$StabilizationMode) this.g, this.f.m);
                break;
            default:
                this.e.e.f(this.f.l, (CameraUiStateHolder$HorizonLockMode) this.g);
                break;
        }
        return ie1.a;
    }

    public /* synthetic */ i31(z21 z21Var, CameraUiStateHolder$StabilizationMode cameraUiStateHolder$StabilizationMode, bd bdVar) {
        this.e = z21Var;
        this.g = cameraUiStateHolder$StabilizationMode;
        this.f = bdVar;
    }
}
