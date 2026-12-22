package defpackage;

import android.view.View;
import android.view.translation.ViewTranslationCallback;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: loaded from: classes.dex */
public final class y3 implements ViewTranslationCallback {
    public static final y3 a = new y3();

    public final boolean onClearTranslation(View view) {
        g60.t(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        ((AndroidComposeView) view).getContentCaptureManager$ui_release().i();
        return true;
    }

    public final boolean onHideTranslation(View view) {
        g60.t(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        ((AndroidComposeView) view).getContentCaptureManager$ui_release().j();
        return true;
    }

    public final boolean onShowTranslation(View view) {
        g60.t(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        ((AndroidComposeView) view).getContentCaptureManager$ui_release().k();
        return true;
    }
}
