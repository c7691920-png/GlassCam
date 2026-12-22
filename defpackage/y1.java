package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.hardware.camera2.CaptureResult;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.b;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y1 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ y1(vt vtVar, TextView textView, LinearLayout linearLayout) {
        this.d = 3;
        float[] fArr = rs.a;
        this.e = vtVar;
        this.f = textView;
        this.g = linearLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if0 if0Var;
        boolean z;
        int iIndexOf;
        switch (this.d) {
            case 0:
                b2 b2Var = (b2) this.e;
                Bitmap bitmap = (Bitmap) this.f;
                Bitmap bitmap2 = (Bitmap) this.g;
                b2Var.getClass();
                try {
                    if (b2Var.g) {
                        a2 a2VarA = b2Var.a(bitmap, bitmap2);
                        if (b2Var.g && (if0Var = b2Var.d) != null) {
                            MainActivity mainActivity = if0Var.b;
                            mainActivity.k.post(new w1(21, mainActivity, a2VarA));
                        }
                        if (!bitmap.isRecycled()) {
                            bitmap.recycle();
                        }
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            bitmap2.recycle();
                        }
                    } else {
                        if (!bitmap.isRecycled()) {
                            bitmap.recycle();
                        }
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            bitmap2.recycle();
                        }
                    }
                    break;
                } catch (Throwable th) {
                    try {
                        Log.w("AiCompose", "analyze failed: " + th.getMessage());
                    } finally {
                        if (!bitmap.isRecycled()) {
                            bitmap.recycle();
                        }
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            bitmap2.recycle();
                        }
                        b2Var.h = false;
                    }
                }
                return;
            case 1:
                d1 d1Var = (d1) this.e;
                od1 od1Var = (od1) this.f;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.g;
                d1Var.getClass();
                try {
                    ow owVarA = hm.A((Context) d1Var.e);
                    if (owVarA == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    nw nwVar = (nw) owVarA.a;
                    synchronized (nwVar.g) {
                        nwVar.i = threadPoolExecutor;
                        break;
                    }
                    owVarA.a.k(new er(od1Var, threadPoolExecutor));
                    return;
                } catch (Throwable th2) {
                    od1Var.M(th2);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 2:
                vt vtVar = (vt) this.e;
                vtVar.getClass();
                TextView textView = (TextView) this.f;
                textView.setEnabled(true);
                textView.setText(r7.c("exp_save_apply_lut"));
                Toast.makeText(vtVar.getContext(), r7.b("exp_failed_fmt", String.valueOf(((Throwable) this.g).getMessage())), 0).show();
                return;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                vt vtVar2 = (vt) this.e;
                vtVar2.getClass();
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(vtVar2.e(16.0f));
                ps psVar = rs.e;
                gradientDrawable.setColor(psVar.a ? -13318311 : -13027011);
                TextView textView2 = (TextView) this.f;
                textView2.setBackground(gradientDrawable);
                textView2.setText(r7.c(psVar.a ? "on" : "off").toUpperCase(Locale.getDefault()));
                textView2.setTextColor(-1);
                ((LinearLayout) this.g).setAlpha(psVar.a ? 1.0f : 0.48f);
                return;
            case 4:
                h00 h00Var = (h00) this.f;
                String str = (String) this.g;
                int[] iArr = GalleryActivity.f4;
                GalleryActivity galleryActivity = (GalleryActivity) this.e;
                galleryActivity.getClass();
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = galleryActivity.getContentResolver().openFileDescriptor(h00Var.a, "rw");
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            ExifInterface exifInterface = new ExifInterface(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                            exifInterface.setAttribute("DateTimeOriginal", str);
                            exifInterface.setAttribute("DateTime", str);
                            exifInterface.saveAttributes();
                            break;
                        } catch (Throwable th3) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 5:
                int[] iArr2 = GalleryActivity.f4;
                GalleryActivity galleryActivity2 = (GalleryActivity) this.e;
                galleryActivity2.getClass();
                Uri uri = (Uri) this.f;
                if (uri == null) {
                    Toast.makeText(galleryActivity2, m20.e("Gagal menduplikasi file"), 0).show();
                    return;
                } else {
                    Toast.makeText(galleryActivity2, m20.e("Duplikat disimpan"), 0).show();
                    galleryActivity2.A(uri.toString(), ((h00) this.g).c);
                    return;
                }
            case 6:
                GalleryActivity galleryActivity3 = (GalleryActivity) this.e;
                String str2 = (String) this.f;
                String str3 = (String) this.g;
                int[] iArr3 = GalleryActivity.f4;
                galleryActivity3.getClass();
                ArrayList<h00> arrayList = new ArrayList();
                HashSet hashSet = new HashSet();
                galleryActivity3.S(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, arrayList, hashSet);
                galleryActivity3.S(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, arrayList, hashSet);
                if (str2 != null && !str2.isEmpty() && !hashSet.contains(str2)) {
                    try {
                        arrayList.add(0, galleryActivity3.T(Uri.parse(str2), str3 != null && str3.startsWith("video/"), str3));
                        hashSet.add(str2);
                        break;
                    } catch (Exception unused2) {
                    }
                }
                Collections.sort(arrayList, new i3(3));
                long jCurrentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                synchronized (galleryActivity3.t) {
                    try {
                        Iterator it = galleryActivity3.s.entrySet().iterator();
                        z = false;
                        while (it.hasNext()) {
                            if (!hashSet.contains(((Map.Entry) it.next()).getKey())) {
                                it.remove();
                                z = true;
                            }
                        }
                        for (h00 h00Var2 : arrayList) {
                            String string = h00Var2.a.toString();
                            Long l = (Long) galleryActivity3.s.get(string);
                            if (l == null) {
                                arrayList2.add(h00Var2);
                            } else if (jCurrentTimeMillis - l.longValue() >= 604800000) {
                                try {
                                    if (galleryActivity3.getContentResolver().delete(h00Var2.a, null, null) > 0) {
                                        galleryActivity3.s.remove(string);
                                        galleryActivity3.u.remove(string);
                                        z = true;
                                    } else {
                                        arrayList3.add(h00Var2);
                                    }
                                } catch (Exception unused3) {
                                }
                            } else {
                                arrayList3.add(h00Var2);
                            }
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                    break;
                }
                if (z) {
                    galleryActivity3.O();
                }
                ArrayList arrayList4 = new ArrayList(arrayList2.size());
                for (int i = 0; i < arrayList2.size(); i++) {
                    arrayList4.add(((h00) arrayList2.get(i)).a.toString());
                }
                galleryActivity3.e.post(new ay(galleryActivity3, arrayList2, arrayList3, arrayList4.isEmpty() ? 0 : (str2 == null || str2.length() == 0 || (iIndexOf = arrayList4.indexOf(str2)) < 0) ? arrayList4.size() - 1 : iIndexOf, 0));
                return;
            case 7:
                c20 c20Var = (c20) this.e;
                c20Var.getClass();
                EditText editText = (EditText) this.f;
                String strTrim = editText.getText() != null ? editText.getText().toString().trim() : "";
                InputMethodManager inputMethodManager = (InputMethodManager) c20Var.d.getSystemService("input_method");
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
                }
                ((Consumer) this.g).accept(strTrim);
                return;
            case 8:
                MainActivity mainActivity2 = (MainActivity) this.e;
                mainActivity2.a7.D = false;
                mainActivity2.V();
                StringBuilder sb = new StringBuilder("Camera ");
                sb.append(((pi0) this.f).a);
                sb.append(" is restricted; switching to ");
                pi0 pi0Var = (pi0) this.g;
                sb.append(pi0Var.a);
                Toast.makeText(mainActivity2, sb.toString(), 0).show();
                mainActivity2.I();
                mainActivity2.r3(pi0Var, 550L);
                return;
            case 9:
                CaptureResult.Key key = MainActivity.Gb;
                MainActivity mainActivity3 = (MainActivity) this.e;
                mainActivity3.T();
                mainActivity3.e3();
                Toast.makeText(mainActivity3, r7.b("vid_fallback_hw_fmt", (String) this.f, mainActivity3.s4, (String) this.g), 1).show();
                return;
            case 10:
                b bVar = (b) this.e;
                bVar.getClass();
                dp0 dp0Var = (dp0) this.f;
                dp0Var.c.setVisibility(8);
                StringBuilder sb2 = new StringBuilder();
                yn ynVar = (yn) this.g;
                sb2.append(ynVar.b);
                sb2.append(" · ");
                sb2.append(ynVar.k);
                dp0Var.e.setText(sb2.toString());
                dp0Var.d.setVisibility(0);
                bVar.d(dp0Var.d, 80L, 650L);
                return;
            case 11:
                b bVar2 = (b) this.e;
                bVar2.getClass();
                LinearLayout linearLayout = (LinearLayout) this.f;
                int height = linearLayout.getHeight();
                MainActivity mainActivity4 = bVar2.a;
                linearLayout.setTranslationY(height > 0 ? ad0.f(mainActivity4, 32.0f) + linearLayout.getHeight() : ad0.f(mainActivity4, 720.0f));
                linearLayout.setVisibility(0);
                ((View) this.g).animate().alpha(1.0f).setDuration(320L).start();
                linearLayout.animate().translationY(0.0f).setDuration(440L).setInterpolator(new PathInterpolator(0.22f, 1.0f, 0.36f, 1.0f)).start();
                return;
            case 12:
                ((yn[]) this.e)[0] = (yn) this.f;
                ((ob) this.g).run();
                return;
            case 13:
                sv0 sv0Var = (sv0) this.e;
                sv0Var.getClass();
                try {
                    sv0Var.p();
                    break;
                } catch (Exception e) {
                    ((Exception[]) this.f)[0] = e;
                }
                ((CountDownLatch) this.g).countDown();
                return;
            default:
                Context context = (Context) this.e;
                Object obj = this.f;
                boolean[] zArr = (boolean[]) this.g;
                hm.r(false);
                synchronized (hm.o) {
                    try {
                        hm.I();
                        File file = hm.s;
                        if (file != null) {
                            hm.f0(context, file);
                            hm.Y(context);
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                    break;
                }
                synchronized (obj) {
                    zArr[0] = true;
                    obj.notifyAll();
                    break;
                }
                return;
        }
    }

    public /* synthetic */ y1(Object obj, Object obj2, Object obj3, int i) {
        this.d = i;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
    }
}
