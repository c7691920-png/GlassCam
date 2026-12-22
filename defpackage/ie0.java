package defpackage;

import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class ie0 extends us0 {
    public final /* synthetic */ int b;
    public final Object c;

    public /* synthetic */ ie0(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // defpackage.us0
    public final LayoutDirection b() {
        switch (this.b) {
            case 0:
                return ((he0) this.c).getLayoutDirection();
            default:
                return ((AndroidComposeView) this.c).getLayoutDirection();
        }
    }

    @Override // defpackage.us0
    public final int c() {
        switch (this.b) {
            case 0:
                return ((he0) this.c).N();
            default:
                return ((AndroidComposeView) this.c).getRoot().C.r.d;
        }
    }
}
