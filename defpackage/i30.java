package defpackage;

import android.graphics.RenderNode;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class i30 {
    public static /* synthetic */ CaptureRequest.Key C(String str) {
        return new CaptureRequest.Key(str, Byte.class);
    }

    public static /* synthetic */ CaptureResult.Key D() {
        return new CaptureResult.Key("com.mediatek.streamingfeature.recordState", int[].class);
    }

    public static /* synthetic */ RenderNode e() {
        return new RenderNode("Compose");
    }

    public static /* synthetic */ CaptureRequest.Key f(String str) {
        return new CaptureRequest.Key(str, byte[].class);
    }

    public static /* synthetic */ CaptureResult.Key g() {
        return new CaptureResult.Key("org.codeaurora.qcamera3.sessionParameters.EISMode", Integer.class);
    }

    public static /* synthetic */ void h() {
        new CaptureRequest.Key("org.codeaurora.qcamera3.sessionParameters.EISMode", Integer.class);
    }

    public static /* synthetic */ CaptureRequest.Key r(String str) {
        return new CaptureRequest.Key(str, int[].class);
    }

    public static /* synthetic */ CaptureResult.Key s() {
        return new CaptureResult.Key("com.transsion.antivideoMode", int[].class);
    }

    public static /* synthetic */ void t() {
        new CaptureRequest.Key("org.codeaurora.qcamera3.sessionParameters.EISMode", int[].class);
    }

    public static /* synthetic */ CaptureRequest.Key x(String str) {
        return new CaptureRequest.Key(str, Integer.class);
    }

    public static /* synthetic */ CaptureResult.Key y() {
        return new CaptureResult.Key("com.mediatek.streamingfeature.recordState", Integer.class);
    }
}
