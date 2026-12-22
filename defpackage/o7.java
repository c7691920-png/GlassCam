package defpackage;

import android.window.BackEvent;

/* JADX INFO: loaded from: classes.dex */
public abstract class o7 {
    public static float a(BackEvent backEvent) {
        g60.v(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    public static int b(BackEvent backEvent) {
        g60.v(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    public static float c(BackEvent backEvent) {
        g60.v(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    public static float d(BackEvent backEvent) {
        g60.v(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
