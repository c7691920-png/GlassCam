package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import defpackage.if1;
import defpackage.jf1;
import java.nio.charset.Charset;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(if1 if1Var) {
        IconCompat iconCompat = new IconCompat();
        int i = iconCompat.a;
        if (if1Var.e(1)) {
            i = ((jf1) if1Var).e.readInt();
        }
        iconCompat.a = i;
        byte[] bArr = iconCompat.c;
        if (if1Var.e(2)) {
            Parcel parcel = ((jf1) if1Var).e;
            int i2 = parcel.readInt();
            if (i2 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i2];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.c = bArr;
        iconCompat.d = if1Var.f(iconCompat.d, 3);
        int i3 = iconCompat.e;
        if (if1Var.e(4)) {
            i3 = ((jf1) if1Var).e.readInt();
        }
        iconCompat.e = i3;
        int i4 = iconCompat.f;
        if (if1Var.e(5)) {
            i4 = ((jf1) if1Var).e.readInt();
        }
        iconCompat.f = i4;
        iconCompat.g = (ColorStateList) if1Var.f(iconCompat.g, 6);
        String string = iconCompat.i;
        if (if1Var.e(7)) {
            string = ((jf1) if1Var).e.readString();
        }
        iconCompat.i = string;
        String string2 = iconCompat.j;
        if (if1Var.e(8)) {
            string2 = ((jf1) if1Var).e.readString();
        }
        iconCompat.j = string2;
        iconCompat.h = PorterDuff.Mode.valueOf(iconCompat.i);
        switch (iconCompat.a) {
            case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                Parcelable parcelable = iconCompat.d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.d;
                if (parcelable2 != null) {
                    iconCompat.b = parcelable2;
                } else {
                    byte[] bArr3 = iconCompat.c;
                    iconCompat.b = bArr3;
                    iconCompat.a = 3;
                    iconCompat.e = 0;
                    iconCompat.f = bArr3.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.c, Charset.forName("UTF-16"));
                iconCompat.b = str;
                if (iconCompat.a == 2 && iconCompat.j == null) {
                    iconCompat.j = str.split(":", -1)[0];
                }
                return iconCompat;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                iconCompat.b = iconCompat.c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, if1 if1Var) {
        if1Var.getClass();
        iconCompat.i = iconCompat.h.name();
        switch (iconCompat.a) {
            case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 1:
            case 5:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 2:
                iconCompat.c = ((String) iconCompat.b).getBytes(Charset.forName("UTF-16"));
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                iconCompat.c = (byte[]) iconCompat.b;
                break;
            case 4:
            case 6:
                iconCompat.c = iconCompat.b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.a;
        if (-1 != i) {
            if1Var.g(1);
            ((jf1) if1Var).e.writeInt(i);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            if1Var.g(2);
            int length = bArr.length;
            Parcel parcel = ((jf1) if1Var).e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            if1Var.g(3);
            ((jf1) if1Var).e.writeParcelable(parcelable, 0);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            if1Var.g(4);
            ((jf1) if1Var).e.writeInt(i2);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            if1Var.g(5);
            ((jf1) if1Var).e.writeInt(i3);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            if1Var.g(6);
            ((jf1) if1Var).e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.i;
        if (str != null) {
            if1Var.g(7);
            ((jf1) if1Var).e.writeString(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            if1Var.g(8);
            ((jf1) if1Var).e.writeString(str2);
        }
    }
}
