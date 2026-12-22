package defpackage;

import android.view.autofill.AutofillManager;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: loaded from: classes.dex */
public final class m2 implements l8 {
    public final AndroidComposeView a;
    public final q8 b;
    public final AutofillManager c;

    public m2(AndroidComposeView androidComposeView, q8 q8Var) {
        this.a = androidComposeView;
        this.b = q8Var;
        AutofillManager autofillManager = (AutofillManager) androidComposeView.getContext().getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw new IllegalStateException("Autofill service could not be located.");
        }
        this.c = autofillManager;
        androidComposeView.setImportantForAutofill(1);
    }
}
