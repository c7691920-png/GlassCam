package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import android.hardware.camera2.CaptureResult;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qh implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qh(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Object obj = this.b;
        switch (this.a) {
            case 0:
                ((Activity) obj).finishAffinity();
                break;
            case 1:
                GalleryActivity galleryActivity = (GalleryActivity) obj;
                galleryActivity.D = i;
                galleryActivity.e3 = -1;
                galleryActivity.m0(0, true);
                galleryActivity.Y(true);
                break;
            default:
                mh0 mh0Var = (mh0) obj;
                mh0Var.getClass();
                CaptureResult.Key key = MainActivity.Gb;
                MainActivity mainActivity = mh0Var.a;
                mainActivity.T2();
                if (mainActivity.n1 != null && mainActivity.t1()) {
                    mainActivity.n1.s(mainActivity.J());
                    break;
                }
                break;
        }
    }
}
