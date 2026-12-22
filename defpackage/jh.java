package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;

/* JADX INFO: loaded from: classes.dex */
public interface jh {
    static pk0 a() {
        if (1.0f > 0.0d) {
            return new LayoutWeightElement(vn0.k(1.0f, Float.MAX_VALUE), true);
        }
        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
    }
}
