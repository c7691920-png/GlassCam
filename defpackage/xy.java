package defpackage;

import android.hardware.camera2.CaptureResult;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xy implements View.OnTouchListener {
    public final /* synthetic */ int a;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                int[] iArr = GalleryActivity.f4;
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                CaptureResult.Key key = MainActivity.Gb;
                if (motionEvent.getActionMasked() == 0) {
                    view.setAlpha(0.72f);
                } else if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                    view.setAlpha(1.0f);
                }
                break;
        }
        return false;
    }
}
