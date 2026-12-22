package defpackage;

import android.graphics.RenderEffect;
import android.graphics.RenderNode;

/* JADX INFO: loaded from: classes.dex */
public final class tw0 {
    public static final tw0 a = new tw0();

    public final void a(RenderNode renderNode, jw0 jw0Var) {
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
        renderNode.setRenderEffect(renderEffect);
    }
}
