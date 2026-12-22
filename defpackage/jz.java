package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final class jz implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ GalleryActivity b;

    public /* synthetic */ jz(GalleryActivity galleryActivity, int i) {
        this.a = i;
        this.b = galleryActivity;
    }

    private final void a(Editable editable) {
    }

    private final void b(CharSequence charSequence, int i, int i2, int i3) {
    }

    private final void c(CharSequence charSequence, int i, int i2, int i3) {
    }

    private final void d(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        h00 h00VarO;
        switch (this.a) {
            case 0:
                GalleryActivity galleryActivity = this.b;
                if (!galleryActivity.w && (h00VarO = galleryActivity.o()) != null) {
                    galleryActivity.getSharedPreferences("smoothcam_gallery", 0).edit().putString("cap_" + h00VarO.a.toString(), editable != null ? editable.toString() : "").apply();
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4 = this.a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                break;
            default:
                int[] iArr = GalleryActivity.f4;
                GalleryActivity galleryActivity = this.b;
                galleryActivity.a0();
                c00 c00Var = galleryActivity.q3;
                if (c00Var != null) {
                    c00Var.setVisibility((charSequence == null || charSequence.length() <= 0) ? 8 : 0);
                }
                break;
        }
    }
}
