package defpackage;

import android.graphics.Outline;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.ellioxf.smoothcam.LiquidGlass$LiquidGlassPanel;
import com.ellioxf.smoothcam.LiquidGlassPreviewCard;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class mc0 extends ViewOutlineProvider {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ mc0(KeyEvent.Callback callback, int i) {
        this.a = i;
        this.b = callback;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.a) {
            case 0:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((LiquidGlass$LiquidGlassPanel) this.b).c(view.getWidth(), view.getHeight()));
                break;
            default:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), LiquidGlassPreviewCard.b((MainActivity) this.b, 22.0f));
                break;
        }
    }
}
