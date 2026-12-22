package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.compose.ui.graphics.layer.ViewLayer;

/* JADX INFO: loaded from: classes.dex */
public final class fd0 extends ViewOutlineProvider {
    public final /* synthetic */ int a;

    public /* synthetic */ fd0(int i) {
        this.a = i;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Outline outline2;
        switch (this.a) {
            case 0:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), Math.min(view.getWidth(), view.getHeight()) * 0.5f);
                break;
            case 1:
                if ((view instanceof ViewLayer) && (outline2 = ((ViewLayer) view).h) != null) {
                    outline.set(outline2);
                    break;
                }
                break;
            default:
                g60.t(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
                Outline outlineB = ((androidx.compose.ui.platform.ViewLayer) view).h.b();
                g60.s(outlineB);
                outline.set(outlineB);
                break;
        }
    }
}
