package defpackage;

import android.graphics.Matrix;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.ui.platform.AndroidComposeView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class f50 {
    public final View a;
    public final Object b;

    public f50(View view) {
        this.a = view;
        vi1.G(new b(4, this));
    }

    public f50(View view, AndroidComposeView androidComposeView) {
        new f50(view);
        Choreographer.getInstance();
        this.a = view;
        new bb1(new k7("", null, null, null), ob1.b, null);
        int i = o40.g;
        new ArrayList();
        vi1.G(new b(23, this));
        new CursorAnchorInfo.Builder();
        f60.n();
        new Matrix();
    }
}
