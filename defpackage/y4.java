package defpackage;

import android.os.Build;
import androidx.compose.ui.graphics.layer.view.ViewLayerContainer;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: loaded from: classes.dex */
public final class y4 implements c30 {
    public static boolean d = true;
    public final AndroidComposeView a;
    public final Object b = new Object();
    public ViewLayerContainer c;

    public y4(AndroidComposeView androidComposeView) {
        this.a = androidComposeView;
    }

    @Override // defpackage.c30
    public final d30 a() {
        e30 l30Var;
        d30 d30Var;
        synchronized (this.b) {
            try {
                AndroidComposeView androidComposeView = this.a;
                int i = Build.VERSION.SDK_INT;
                if (i >= 29) {
                    x4.a(androidComposeView);
                }
                if (i >= 29) {
                    l30Var = new j30();
                } else if (d) {
                    try {
                        l30Var = new h30(this.a, new zd(), new yd());
                    } catch (Throwable unused) {
                        d = false;
                        AndroidComposeView androidComposeView2 = this.a;
                        ViewLayerContainer viewLayerContainer = this.c;
                        if (viewLayerContainer == null) {
                            ViewLayerContainer viewLayerContainer2 = new ViewLayerContainer(androidComposeView2.getContext());
                            androidComposeView2.addView(viewLayerContainer2, -1);
                            this.c = viewLayerContainer2;
                            viewLayerContainer = viewLayerContainer2;
                        }
                        l30Var = new l30(viewLayerContainer);
                    }
                } else {
                    AndroidComposeView androidComposeView3 = this.a;
                    ViewLayerContainer viewLayerContainer3 = this.c;
                    if (viewLayerContainer3 == null) {
                        ViewLayerContainer viewLayerContainer4 = new ViewLayerContainer(androidComposeView3.getContext());
                        androidComposeView3.addView(viewLayerContainer4, -1);
                        this.c = viewLayerContainer4;
                        viewLayerContainer3 = viewLayerContainer4;
                    }
                    l30Var = new l30(viewLayerContainer3);
                }
                d30Var = new d30(l30Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        return d30Var;
    }

    @Override // defpackage.c30
    public final void b(d30 d30Var) {
        synchronized (this.b) {
            if (!d30Var.r) {
                d30Var.r = true;
                d30Var.b();
            }
        }
    }
}
