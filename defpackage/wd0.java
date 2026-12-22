package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class wd0 {
    public final Locale a;

    public wd0(Locale locale) {
        this.a = locale;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof wd0)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return g60.p(this.a.toLanguageTag(), ((wd0) obj).a.toLanguageTag());
    }

    public final int hashCode() {
        return this.a.toLanguageTag().hashCode();
    }

    public final String toString() {
        return this.a.toLanguageTag();
    }
}
