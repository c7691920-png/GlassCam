package defpackage;

import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Handler;
import android.widget.Toast;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dz implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ GalleryActivity e;

    public /* synthetic */ dz(GalleryActivity galleryActivity, int i) {
        this.d = i;
        this.e = galleryActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GalleryActivity galleryActivity = this.e;
        switch (this.d) {
            case 0:
                int[] iArr = GalleryActivity.f4;
                galleryActivity.c0(true);
                break;
            case 1:
                galleryActivity.o1.setVisibility(8);
                galleryActivity.c0(true);
                break;
            case 2:
                int[] iArr2 = GalleryActivity.f4;
                galleryActivity.g0(true);
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                int[] iArr3 = GalleryActivity.f4;
                galleryActivity.g0(false);
                break;
            case 4:
                int[] iArr4 = GalleryActivity.f4;
                galleryActivity.g0(true);
                break;
            case 5:
                galleryActivity.p3.setText("");
                break;
            case 6:
                int[] iArr5 = GalleryActivity.f4;
                galleryActivity.r0(false);
                break;
            case 7:
                int[] iArr6 = GalleryActivity.f4;
                h00 h00VarO = galleryActivity.o();
                if (h00VarO != null) {
                    try {
                        ClipboardManager clipboardManager = (ClipboardManager) galleryActivity.getSystemService("clipboard");
                        if (clipboardManager != null) {
                            clipboardManager.setPrimaryClip(ClipData.newUri(galleryActivity.getContentResolver(), "SmoothCam", h00VarO.a));
                            Toast.makeText(galleryActivity, m20.e("Disalin ke clipboard"), 0).show();
                        }
                    } catch (Exception unused) {
                        return;
                    }
                    break;
                }
                break;
            case 8:
                int[] iArr7 = GalleryActivity.f4;
                h00 h00VarO2 = galleryActivity.o();
                if (h00VarO2 != null) {
                    Toast.makeText(galleryActivity, m20.e("Menduplikasi..."), 0).show();
                    galleryActivity.f.execute(new cy(galleryActivity, h00VarO2, 1));
                    break;
                }
                break;
            case 9:
                int[] iArr8 = GalleryActivity.f4;
                h00 h00VarO3 = galleryActivity.o();
                if (h00VarO3 != null) {
                    String string = h00VarO3.a.toString();
                    Set set = galleryActivity.v;
                    set.add(string);
                    galleryActivity.getSharedPreferences("smoothcam_gallery", 0).edit().putStringSet("hidden_uris", new HashSet(set)).apply();
                    ArrayList arrayList = galleryActivity.q;
                    int iIndexOf = arrayList.indexOf(h00VarO3);
                    if (iIndexOf >= 0) {
                        arrayList.remove(iIndexOf);
                    }
                    Toast.makeText(galleryActivity, m20.e("Disembunyikan (bisa dipulihkan di menu Add To)"), 0).show();
                    if (!arrayList.isEmpty()) {
                        galleryActivity.i();
                        galleryActivity.u0(Math.min(iIndexOf, arrayList.size() - 1), false);
                    } else {
                        galleryActivity.n0();
                    }
                    break;
                }
                break;
            case 10:
                int[] iArr9 = GalleryActivity.f4;
                galleryActivity.q0(false);
                if (galleryActivity.B) {
                    galleryActivity.A0();
                } else if (galleryActivity.q.size() >= 2) {
                    galleryActivity.B = true;
                    galleryActivity.k0(true);
                    Handler handler = galleryActivity.e;
                    lz lzVar = galleryActivity.C;
                    handler.removeCallbacks(lzVar);
                    handler.postDelayed(lzVar, 2400L);
                    Toast.makeText(galleryActivity, m20.e("Slideshow dimulai (ketuk layar untuk berhenti)"), 0).show();
                } else {
                    Toast.makeText(galleryActivity, m20.e("Butuh minimal 2 media untuk Slideshow"), 0).show();
                }
                break;
            case 11:
                int[] iArr10 = GalleryActivity.f4;
                galleryActivity.q0(false);
                h00 h00VarO4 = galleryActivity.o();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                if (h00VarO4 != null) {
                    arrayList2.add(m20.e(galleryActivity.u.contains(h00VarO4.a.toString()) ? "Remove from Favourites" : "Add to Favourites"));
                    arrayList3.add(1);
                    if (h00VarO4.a()) {
                        arrayList2.add(m20.e("Save Live Photo Clip as MP4"));
                        arrayList3.add(2);
                    }
                    arrayList2.add(m20.e("Open in External App"));
                    arrayList3.add(3);
                }
                Set set2 = galleryActivity.v;
                if (!set2.isEmpty()) {
                    arrayList2.add(m20.a("Show All Hidden Media (%d)", Integer.valueOf(set2.size())));
                    arrayList3.add(4);
                }
                arrayList2.add(m20.e("View All in Library Grid"));
                arrayList3.add(5);
                new AlertDialog.Builder(galleryActivity).setTitle("Smooth Camera").setItems((CharSequence[]) arrayList2.toArray(new String[0]), new ey(galleryActivity, arrayList3, h00VarO4, 0)).show();
                break;
            default:
                int[] iArr11 = GalleryActivity.f4;
                galleryActivity.q0(false);
                galleryActivity.p0(true);
                break;
        }
    }
}
