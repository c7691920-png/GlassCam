package defpackage;

import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: loaded from: classes.dex */
public abstract class o80 {
    public static final sn a = yi0.b();

    public static final vq0 a(l80 l80Var) {
        AndroidComposeView androidComposeView = l80Var.l;
        if (androidComposeView != null) {
            return androidComposeView;
        }
        g60.a0("LayoutNode should be attached to an owner");
        throw null;
    }
}
