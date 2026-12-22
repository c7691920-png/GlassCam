package defpackage;

import android.text.StaticLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class a81 {
    public static final boolean a(StaticLayout staticLayout) {
        return staticLayout.isFallbackLineSpacingEnabled();
    }

    public static final void b(StaticLayout.Builder builder, int i, int i2) {
        builder.setLineBreakConfig(w0.d().setLineBreakStyle(i).setLineBreakWordStyle(i2).build());
    }
}
