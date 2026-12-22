package defpackage;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.hardware.camera2.CaptureResult;
import android.widget.Toast;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.MainActivity;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ey implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ey(Activity activity, Object obj, Object obj2, int i) {
        this.a = i;
        this.b = activity;
        this.c = obj;
        this.d = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = 1;
        Object obj = this.c;
        Activity activity = this.b;
        Object obj2 = this.d;
        switch (this.a) {
            case 0:
                int[] iArr = GalleryActivity.f4;
                GalleryActivity galleryActivity = (GalleryActivity) activity;
                galleryActivity.getClass();
                int iIntValue = ((Integer) ((ArrayList) obj).get(i)).intValue();
                if (iIntValue == 1) {
                    galleryActivity.E0();
                    break;
                } else {
                    h00 h00Var = (h00) obj2;
                    if (iIntValue != 2 || h00Var == null) {
                        if (iIntValue == 3 && h00Var != null) {
                            try {
                                Intent intent = new Intent("android.intent.action.VIEW");
                                intent.setDataAndType(h00Var.a, h00Var.c);
                                intent.addFlags(1);
                                galleryActivity.startActivity(intent);
                            } catch (Exception unused) {
                                return;
                            }
                        } else if (iIntValue == 4) {
                            galleryActivity.v.clear();
                            galleryActivity.getSharedPreferences("smoothcam_gallery", 0).edit().putStringSet("hidden_uris", new HashSet()).apply();
                            galleryActivity.A(h00Var != null ? h00Var.a.toString() : null, h00Var != null ? h00Var.c : null);
                            Toast.makeText(galleryActivity, m20.e("Media tersembunyi dipulihkan"), 0).show();
                        } else if (iIntValue == 5) {
                            galleryActivity.n0();
                        }
                        break;
                    } else if (!h00Var.d) {
                        galleryActivity.f.execute(new cy(galleryActivity, h00Var, 2));
                        break;
                    }
                }
                break;
            case 1:
                int[] iArr2 = GalleryActivity.f4;
                final GalleryActivity galleryActivity2 = (GalleryActivity) activity;
                galleryActivity2.getClass();
                final int i3 = Integer.parseInt(((String[]) obj)[i]);
                new AlertDialog.Builder(galleryActivity2).setTitle(m20.a("Select Month (%s)", String.valueOf(i3))).setItems((String[]) obj2, new DialogInterface.OnClickListener() { // from class: uy
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface2, int i4) {
                        GalleryActivity galleryActivity3 = galleryActivity2;
                        galleryActivity3.h2.set(1, i3);
                        galleryActivity3.h2.set(2, i4);
                        galleryActivity3.h2.set(5, 1);
                        galleryActivity3.V();
                    }
                }).show();
                break;
            default:
                Bitmap bitmap = (Bitmap) obj2;
                CaptureResult.Key key = MainActivity.Gb;
                MainActivity mainActivity = (MainActivity) activity;
                mainActivity.getClass();
                ((boolean[]) obj)[0] = true;
                try {
                    try {
                        mainActivity.l.execute(new tg0(mainActivity, bitmap, i2));
                    } catch (RejectedExecutionException unused2) {
                        if (bitmap.isRecycled()) {
                            return;
                        }
                        bitmap.recycle();
                    }
                } catch (Exception unused3) {
                    return;
                }
                break;
        }
    }
}
