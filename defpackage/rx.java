package defpackage;

import android.app.AlertDialog;
import android.content.DialogInterface;
import com.ellioxf.smoothcam.GalleryActivity;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rx implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ GalleryActivity b;
    public final /* synthetic */ h00 c;

    public /* synthetic */ rx(GalleryActivity galleryActivity, h00 h00Var, int i) {
        this.a = i;
        this.b = galleryActivity;
        this.c = h00Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        h00 h00Var = this.c;
        GalleryActivity galleryActivity = this.b;
        switch (this.a) {
            case 0:
                int[] iArr = GalleryActivity.f4;
                galleryActivity.getClass();
                galleryActivity.H(Collections.singletonList(h00Var));
                break;
            case 1:
                int[] iArr2 = GalleryActivity.f4;
                galleryActivity.getClass();
                new AlertDialog.Builder(galleryActivity).setTitle(m20.e("Delete Permanently?")).setMessage(h00Var.b).setNegativeButton(m20.e("Batal"), (DialogInterface.OnClickListener) null).setPositiveButton(m20.e("Hapus"), new rx(galleryActivity, h00Var, 3)).show();
                break;
            case 2:
                int[] iArr3 = GalleryActivity.f4;
                galleryActivity.getClass();
                galleryActivity.e0(Collections.singletonList(h00Var));
                break;
            default:
                int[] iArr4 = GalleryActivity.f4;
                galleryActivity.getClass();
                galleryActivity.N(Collections.singletonList(h00Var));
                break;
        }
    }
}
