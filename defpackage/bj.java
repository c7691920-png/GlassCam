package defpackage;

import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class bj extends ClickableSpan {
    public final ec0 a;

    public bj(ec0 ec0Var) {
        this.a = ec0Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.a.getClass();
    }
}
