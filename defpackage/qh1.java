package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class qh1 extends ph1 {
    public qh1(wh1 wh1Var, WindowInsets windowInsets) {
        super(wh1Var, windowInsets);
    }

    @Override // defpackage.uh1
    public wh1 a() {
        return wh1.b(null, this.c.consumeDisplayCutout());
    }

    @Override // defpackage.uh1
    public po e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new po(displayCutout);
    }

    @Override // defpackage.oh1, defpackage.uh1
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qh1)) {
            return false;
        }
        qh1 qh1Var = (qh1) obj;
        return Objects.equals(this.c, qh1Var.c) && Objects.equals(this.g, qh1Var.g);
    }

    @Override // defpackage.uh1
    public int hashCode() {
        return this.c.hashCode();
    }
}
