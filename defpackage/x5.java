package defpackage;

import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import androidx.compose.ui.viewinterop.ViewFactoryHolder;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class x5 extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ ViewFactoryHolder f;
    public final /* synthetic */ l80 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x5(ViewFactoryHolder viewFactoryHolder, l80 l80Var, int i) {
        super(1);
        this.e = i;
        this.f = viewFactoryHolder;
        this.g = l80Var;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        switch (this.e) {
            case 0:
                vq0 vq0Var = (vq0) obj;
                AndroidComposeView androidComposeView = vq0Var instanceof AndroidComposeView ? (AndroidComposeView) vq0Var : null;
                ViewFactoryHolder viewFactoryHolder = this.f;
                if (androidComposeView != null) {
                    HashMap<AndroidViewHolder, l80> holderToLayoutNode = androidComposeView.getAndroidViewsHandler$ui_release().getHolderToLayoutNode();
                    l80 l80Var = this.g;
                    holderToLayoutNode.put(viewFactoryHolder, l80Var);
                    androidComposeView.getAndroidViewsHandler$ui_release().addView(viewFactoryHolder);
                    androidComposeView.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().put(l80Var, viewFactoryHolder);
                    viewFactoryHolder.setImportantForAccessibility(1);
                    vf1.a(viewFactoryHolder, new x2(androidComposeView, l80Var, androidComposeView));
                }
                if (viewFactoryHolder.getView().getParent() != viewFactoryHolder) {
                    viewFactoryHolder.addView(viewFactoryHolder.getView());
                }
                break;
            case 1:
                hm.i(this.f, this.g);
                break;
            default:
                ViewFactoryHolder viewFactoryHolder2 = this.f;
                hm.i(viewFactoryHolder2, this.g);
                ((AndroidComposeView) viewFactoryHolder2.f).x = true;
                break;
        }
        return ie1.a;
    }
}
