package defpackage;

import android.graphics.RenderEffect;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class gg1 {
    public static final gg1 a = new gg1();

    public final void a(View view, jw0 jw0Var) {
        RenderEffect renderEffect;
        if (jw0Var != null) {
            renderEffect = jw0Var.a;
            if (renderEffect == null) {
                renderEffect = ((k5) jw0Var).b;
                jw0Var.a = renderEffect;
            }
        } else {
            renderEffect = null;
        }
        view.setRenderEffect(renderEffect);
    }
}
