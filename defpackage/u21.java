package defpackage;

import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u21 implements cx {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ u21(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    @Override // defpackage.cx
    public final Object a() {
        switch (this.d) {
            case 0:
                return this.e;
            default:
                NativeBridge nativeBridge = (NativeBridge) this.e;
                if (nativeBridge != null) {
                    nativeBridge.attachSurface(false, null);
                }
                return ie1.a;
        }
    }
}
