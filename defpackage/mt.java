package defpackage;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.hardware.camera2.CaptureResult;
import android.view.View;
import android.widget.TextView;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.LiquidGlass$GlassButton;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mt implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ mt(Activity activity, Object obj, int i, int i2) {
        this.a = i2;
        this.c = activity;
        this.d = obj;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.d;
        Object obj2 = this.c;
        int i = this.b;
        switch (this.a) {
            case 0:
                yh.m(view, 0);
                ((int[]) obj2)[0] = i;
                ((lt) obj).run();
                break;
            case 1:
                int[] iArr = GalleryActivity.f4;
                ((GalleryActivity) obj2).K(null, (String) obj, i);
                break;
            case 2:
                GalleryActivity galleryActivity = (GalleryActivity) obj2;
                h00 h00Var = (h00) obj;
                if (!galleryActivity.Y2) {
                    new AlertDialog.Builder(galleryActivity).setTitle(h00Var.b).setMessage(m20.a("%dd left", Integer.valueOf(i))).setNeutralButton(m20.e("Batal"), (DialogInterface.OnClickListener) null).setNegativeButton(m20.e("Delete Permanently"), new rx(galleryActivity, h00Var, 1)).setPositiveButton(m20.e("Restore"), new rx(galleryActivity, h00Var, 2)).show();
                } else {
                    String string = h00Var.a.toString();
                    HashSet hashSet = galleryActivity.Z2;
                    if (!hashSet.add(string)) {
                        hashSet.remove(string);
                    }
                    yh.m(view, 0);
                    TextView textView = galleryActivity.X2;
                    if (textView != null) {
                        textView.setText(hashSet.isEmpty() ? m20.e("Select Items") : m20.a("%d Selected", Integer.valueOf(hashSet.size())));
                    }
                    galleryActivity.W();
                }
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                CaptureResult.Key key = MainActivity.Gb;
                MainActivity mainActivity = (MainActivity) obj2;
                mainActivity.getClass();
                float[] fArr = ((float[][]) obj)[i];
                float f = fArr[0];
                float[] fArr2 = mainActivity.o2;
                fArr2[0] = f;
                fArr2[1] = fArr[1];
                fArr2[2] = fArr[2];
                fArr2[3] = fArr[3];
                mainActivity.p2.e(fArr[0], fArr[1], fArr[2], fArr[3]);
                mainActivity.y8.setText(String.format(Locale.US, "%.2f, %.2f, %.2f, %.2f", Float.valueOf(fArr[0]), Float.valueOf(fArr[1]), Float.valueOf(fArr[2]), Float.valueOf(fArr[3])));
                mainActivity.q3();
                mainActivity.p2.d(Math.max(450L, mainActivity.n2));
                break;
            case 4:
                CaptureResult.Key key2 = MainActivity.Gb;
                MainActivity mainActivity2 = (MainActivity) obj2;
                mainActivity2.getClass();
                mainActivity2.b4(i, ((LiquidGlass$GlassButton) obj).G, null);
                break;
            case 5:
                MainActivity mainActivity3 = (MainActivity) obj2;
                mainActivity3.x2 = i;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (i2 >= arrayList.size()) {
                        mainActivity3.r();
                        mainActivity3.q3();
                    } else {
                        ((LiquidGlass$GlassButton) arrayList.get(i2)).setActiveStyle(i2 == i, mainActivity3.d);
                        i2++;
                    }
                    break;
                }
                break;
            default:
                yh.m(view, 1);
                hp0 hp0Var = (hp0) obj2;
                hp0Var.l = ((i % 3) + 3) % 3;
                hp0Var.a();
                ((Runnable[]) obj)[0].run();
                view.animate().scaleX(0.93f).scaleY(0.93f).setDuration(70L).withEndAction(new gc0(view, 1)).start();
                break;
        }
    }

    public /* synthetic */ mt(Object obj, int i, Object obj2, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
