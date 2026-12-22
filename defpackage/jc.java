package defpackage;

import android.graphics.BitmapRegionDecoder;
import android.widget.LinearLayout;
import com.ellioxf.smoothcam.MainActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jc implements xc, fh, ck0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jc(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.xc
    public void b(boolean z) {
        switch (this.a) {
            case 0:
                yh.m((LinearLayout) this.b, 0);
                xc xcVar = (xc) this.c;
                if (xcVar != null) {
                    xcVar.b(z);
                }
                break;
            default:
                ad adVar = (ad) this.b;
                adVar.getClass();
                ((wc) this.c).s = z;
                mh0 mh0Var = adVar.d;
                if (mh0Var != null) {
                    MainActivity mainActivity = mh0Var.a;
                    mainActivity.y0 = z;
                    mainActivity.q3();
                }
                adVar.post(new dc(adVar, 12));
                break;
        }
    }

    @Override // defpackage.ck0
    public void c(int i, int i2) {
        BitmapRegionDecoder[] bitmapRegionDecoderArr = (BitmapRegionDecoder[]) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        while (i < i2) {
            try {
                bitmapRegionDecoderArr[i] = BitmapRegionDecoder.newInstance((byte[]) arrayList.get(i), 0, ((byte[]) arrayList.get(i)).length, false);
            } catch (Throwable unused) {
            }
            i++;
        }
    }
}
