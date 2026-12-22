package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RenderEffect;
import android.media.EncoderProfiles;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureTarget;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class n00 {
    public static /* bridge */ /* synthetic */ RenderEffect d(Object obj) {
        return (RenderEffect) obj;
    }

    public static /* bridge */ /* synthetic */ EncoderProfiles.VideoProfile f(Object obj) {
        return (EncoderProfiles.VideoProfile) obj;
    }

    public static /* synthetic */ ScrollCaptureTarget h(View view, Rect rect, Point point, ScrollCaptureCallback scrollCaptureCallback) {
        return new ScrollCaptureTarget(view, rect, point, scrollCaptureCallback);
    }
}
