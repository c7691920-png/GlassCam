package defpackage;

import android.net.Uri;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class h00 {
    public final Uri a;
    public final String b;
    public final String c;
    public final boolean d;
    public long e;
    public final long f;
    public final long g;
    public final int h;
    public final int i;
    public volatile boolean j = false;
    public volatile long k = 0;

    public h00(Uri uri, String str, String str2, boolean z, long j, long j2, long j3, int i, int i2) {
        this.a = uri;
        this.b = str == null ? "" : str;
        this.c = str2 == null ? z ? "video/mp4" : "image/jpeg" : str2;
        this.d = z;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = i2;
    }

    public final boolean a() {
        return !this.d && (this.k > 0 || this.b.startsWith("MVIMG_"));
    }

    public final boolean b() {
        String lowerCase = this.b.toLowerCase(Locale.US);
        if (!this.d) {
            if (!lowerCase.endsWith(".dng")) {
                String str = this.c;
                if (str.contains("dng") || str.contains("raw")) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean c() {
        return this.d && this.b.startsWith("SLO_");
    }
}
