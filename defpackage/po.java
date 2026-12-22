package defpackage;

import android.view.DisplayCutout;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class po {
    public final DisplayCutout a;

    public po(DisplayCutout displayCutout) {
        this.a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || po.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.a, ((po) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.a + "}";
    }
}
