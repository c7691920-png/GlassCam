package defpackage;

import android.content.ClipboardManager;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class r2 implements gg {
    public final ClipboardManager a;

    public r2(Context context) {
        Object systemService = context.getSystemService("clipboard");
        g60.t(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        this.a = (ClipboardManager) systemService;
    }
}
