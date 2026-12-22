package defpackage;

import android.graphics.Outline;

/* JADX INFO: loaded from: classes.dex */
public final class qq0 {
    public static final qq0 a = new qq0();

    public final void a(Outline outline, tr0 tr0Var) {
        if (!(tr0Var instanceof h5)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        outline.setPath(((h5) tr0Var).a);
    }
}
