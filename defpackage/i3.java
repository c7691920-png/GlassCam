package defpackage;

import android.hardware.camera2.CaptureResult;
import android.util.Size;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.io.File;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i3 implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ i3(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return ((Number) u3.f.f(obj, obj2)).intValue();
            case 1:
                return g60.A(((n60) obj).b, ((n60) obj2).b);
            case 2:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i = 0; i < bArr.length; i++) {
                    byte b = bArr[i];
                    byte b2 = bArr2[i];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                int[] iArr = GalleryActivity.f4;
                return Long.compare(((h00) obj).e, ((h00) obj2).e);
            case 4:
                int[] iArr2 = GalleryActivity.f4;
                return Long.compare(((h00) obj).e, ((h00) obj2).e);
            case 5:
                return ((File) obj).getName().compareToIgnoreCase(((File) obj2).getName());
            case 6:
                er0 er0Var = (er0) obj;
                er0 er0Var2 = (er0) obj2;
                return (((Number) er0Var.e).intValue() - ((Number) er0Var.d).intValue()) - (((Number) er0Var2.e).intValue() - ((Number) er0Var2.d).intValue());
            case 7:
                l80 l80Var = (l80) obj;
                l80 l80Var2 = (l80) obj2;
                float f = l80Var.C.r.A;
                float f2 = l80Var2.C.r.A;
                return f == f2 ? g60.A(l80Var.t(), l80Var2.t()) : Float.compare(f, f2);
            case 8:
                return Float.compare(((float[]) obj)[0], ((float[]) obj2)[0]);
            case 9:
                Size size = (Size) obj;
                Size size2 = (Size) obj2;
                CaptureResult.Key key = MainActivity.Gb;
                return Long.compare(((long) size.getWidth()) * ((long) size.getHeight()), ((long) size2.getWidth()) * ((long) size2.getHeight()));
            case 10:
                si0 si0Var = (si0) obj;
                si0 si0Var2 = (si0) obj2;
                CaptureResult.Key key2 = MainActivity.Gb;
                return Long.compare(((long) si0Var.c.getWidth()) * ((long) si0Var.c.getHeight()), ((long) si0Var2.c.getWidth()) * ((long) si0Var2.c.getHeight()));
            case 11:
                return Long.compare(((File) obj).lastModified(), ((File) obj2).lastModified());
            case 12:
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
            case 13:
                return Long.compare(((File) obj).lastModified(), ((File) obj2).lastModified());
            case 14:
                return Long.compare(((File) obj).lastModified(), ((File) obj2).lastModified());
            default:
                return Integer.compare(((og1) obj2).d, ((og1) obj).d);
        }
    }
}
