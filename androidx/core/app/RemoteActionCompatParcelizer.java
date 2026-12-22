package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.if1;
import defpackage.jf1;
import defpackage.kf1;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(if1 if1Var) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        kf1 kf1Var = remoteActionCompat.a;
        if (if1Var.e(1)) {
            if1Var.getClass();
            String string = ((jf1) if1Var).e.readString();
            if (string == null) {
                kf1Var = null;
            } else {
                try {
                    kf1Var = (kf1) if1Var.c(string).invoke(null, if1Var.a());
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
                } catch (IllegalAccessException e2) {
                    throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
                } catch (NoSuchMethodException e3) {
                    throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
                } catch (InvocationTargetException e4) {
                    if (e4.getCause() instanceof RuntimeException) {
                        throw ((RuntimeException) e4.getCause());
                    }
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
                }
            }
        }
        remoteActionCompat.a = (IconCompat) kf1Var;
        CharSequence charSequence = remoteActionCompat.b;
        if (if1Var.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((jf1) if1Var).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (if1Var.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((jf1) if1Var).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) if1Var.f(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        if (if1Var.e(5)) {
            z = ((jf1) if1Var).e.readInt() != 0;
        }
        remoteActionCompat.e = z;
        boolean z2 = remoteActionCompat.f;
        if (if1Var.e(6)) {
            z2 = ((jf1) if1Var).e.readInt() != 0;
        }
        remoteActionCompat.f = z2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, if1 if1Var) {
        if1Var.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        if1Var.g(1);
        if1Var.h(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        if1Var.g(2);
        Parcel parcel = ((jf1) if1Var).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        if1Var.g(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.d;
        if1Var.g(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z = remoteActionCompat.e;
        if1Var.g(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        if1Var.g(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
