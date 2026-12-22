package defpackage;

import com.ellioxf.smoothcam.camera.CameraUiStateHolder$HorizonLockMode;
import com.ellioxf.smoothcam.camera.CameraUiStateHolder$StabilizationMode;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wy0 implements gx {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wy0(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003c  */
    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        switch (this.d) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                nl nlVar = (nl) obj2;
                ol key = nlVar.getKey();
                nl nlVarC = ((ty0) this.e).h.c(key);
                if (key == d2.B) {
                    r60 r60Var = (r60) nlVarC;
                    r60 parent = (r60) nlVar;
                    while (true) {
                        if (parent == null) {
                            parent = null;
                        } else if (parent != r60Var && (parent instanceof f01)) {
                            cf cfVar = (cf) a70.e.get((f01) parent);
                            parent = cfVar != null ? cfVar.getParent() : null;
                        }
                    }
                    if (parent != r60Var) {
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + parent + ", expected child of " + r60Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                    if (r60Var != null) {
                        iIntValue++;
                    }
                } else if (nlVar != nlVarC) {
                    iIntValue = Integer.MIN_VALUE;
                } else {
                    iIntValue++;
                }
                return Integer.valueOf(iIntValue);
            default:
                CameraUiStateHolder$StabilizationMode cameraUiStateHolder$StabilizationMode = (CameraUiStateHolder$StabilizationMode) obj;
                CameraUiStateHolder$HorizonLockMode cameraUiStateHolder$HorizonLockMode = (CameraUiStateHolder$HorizonLockMode) obj2;
                g60.v(cameraUiStateHolder$StabilizationMode, "s");
                g60.v(cameraUiStateHolder$HorizonLockMode, "h");
                ((cd) this.e).c(cameraUiStateHolder$StabilizationMode, cameraUiStateHolder$HorizonLockMode);
                return ie1.a;
        }
    }
}
