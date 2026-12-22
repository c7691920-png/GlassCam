package defpackage;

import android.content.DialogInterface;
import com.ellioxf.smoothcam.GalleryActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oy implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ GalleryActivity b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ oy(GalleryActivity galleryActivity, ArrayList arrayList, int i) {
        this.a = i;
        this.b = galleryActivity;
        this.c = arrayList;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        GalleryActivity galleryActivity = this.b;
        ArrayList arrayList = this.c;
        switch (this.a) {
            case 0:
                int[] iArr = GalleryActivity.f4;
                galleryActivity.N(arrayList);
                break;
            case 1:
                int[] iArr2 = GalleryActivity.f4;
                galleryActivity.H(arrayList);
                galleryActivity.s0(false);
                break;
            default:
                int[] iArr3 = GalleryActivity.f4;
                galleryActivity.N(arrayList);
                break;
        }
    }
}
