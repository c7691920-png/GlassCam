package defpackage;

import android.graphics.Bitmap;
import android.media.ExifInterface;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import com.ellioxf.smoothcam.GalleryActivity;
import java.io.InputStream;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z00 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ c20 e;
    public final /* synthetic */ Uri f;
    public final /* synthetic */ int g;

    public /* synthetic */ z00(c20 c20Var, int i, Uri uri) {
        this.d = 2;
        this.e = c20Var;
        this.g = i;
        this.f = uri;
    }

    /* JADX WARN: Code duplicated, block: B:158:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:162:0x02f1 A[Catch: all -> 0x0319, Exception -> 0x0389, TryCatch #26 {Exception -> 0x0389, all -> 0x0319, blocks: (B:159:0x02e9, B:162:0x02f1, B:164:0x02f5, B:166:0x02f9, B:169:0x02ff, B:171:0x0313, B:182:0x036a, B:174:0x031c, B:176:0x0322, B:178:0x0362), top: B:248:0x02e9 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x0313 A[Catch: all -> 0x0319, Exception -> 0x0389, TryCatch #26 {Exception -> 0x0389, all -> 0x0319, blocks: (B:159:0x02e9, B:162:0x02f1, B:164:0x02f5, B:166:0x02f9, B:169:0x02ff, B:171:0x0313, B:182:0x036a, B:174:0x031c, B:176:0x0322, B:178:0x0362), top: B:248:0x02e9 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x031c A[Catch: all -> 0x0319, Exception -> 0x0389, TryCatch #26 {Exception -> 0x0389, all -> 0x0319, blocks: (B:159:0x02e9, B:162:0x02f1, B:164:0x02f5, B:166:0x02f9, B:169:0x02ff, B:171:0x0313, B:182:0x036a, B:174:0x031c, B:176:0x0322, B:178:0x0362), top: B:248:0x02e9 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x0322 A[Catch: all -> 0x0319, Exception -> 0x0389, TryCatch #26 {Exception -> 0x0389, all -> 0x0319, blocks: (B:159:0x02e9, B:162:0x02f1, B:164:0x02f5, B:166:0x02f9, B:169:0x02ff, B:171:0x0313, B:182:0x036a, B:174:0x031c, B:176:0x0322, B:178:0x0362), top: B:248:0x02e9 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x0362 A[Catch: all -> 0x0319, Exception -> 0x0389, TryCatch #26 {Exception -> 0x0389, all -> 0x0319, blocks: (B:159:0x02e9, B:162:0x02f1, B:164:0x02f5, B:166:0x02f9, B:169:0x02ff, B:171:0x0313, B:182:0x036a, B:174:0x031c, B:176:0x0322, B:178:0x0362), top: B:248:0x02e9 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x0367  */
    /* JADX WARN: Code duplicated, block: B:182:0x036a A[Catch: all -> 0x0319, Exception -> 0x0389, TRY_LEAVE, TryCatch #26 {Exception -> 0x0389, all -> 0x0319, blocks: (B:159:0x02e9, B:162:0x02f1, B:164:0x02f5, B:166:0x02f9, B:169:0x02ff, B:171:0x0313, B:182:0x036a, B:174:0x031c, B:176:0x0322, B:178:0x0362), top: B:248:0x02e9 }] */
    /* JADX WARN: Code duplicated, block: B:184:0x037f  */
    /* JADX WARN: Code duplicated, block: B:190:0x0391 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f4 A[Catch: all -> 0x00b9, TRY_ENTER, TryCatch #12 {all -> 0x00b9, blocks: (B:37:0x00b2, B:44:0x00d3, B:53:0x00f4, B:55:0x00fa, B:57:0x0100, B:58:0x0103, B:60:0x010d, B:62:0x0113, B:64:0x011d, B:66:0x014d, B:68:0x0153, B:69:0x0156, B:65:0x012e, B:72:0x0160, B:74:0x0166, B:76:0x016c, B:77:0x016f, B:79:0x017d, B:80:0x0180, B:81:0x0188, B:83:0x0190, B:85:0x0198, B:43:0x00cb), top: B:224:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0100 A[Catch: all -> 0x00b9, TryCatch #12 {all -> 0x00b9, blocks: (B:37:0x00b2, B:44:0x00d3, B:53:0x00f4, B:55:0x00fa, B:57:0x0100, B:58:0x0103, B:60:0x010d, B:62:0x0113, B:64:0x011d, B:66:0x014d, B:68:0x0153, B:69:0x0156, B:65:0x012e, B:72:0x0160, B:74:0x0166, B:76:0x016c, B:77:0x016f, B:79:0x017d, B:80:0x0180, B:81:0x0188, B:83:0x0190, B:85:0x0198, B:43:0x00cb), top: B:224:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:60:0x010d A[Catch: all -> 0x00b9, TRY_LEAVE, TryCatch #12 {all -> 0x00b9, blocks: (B:37:0x00b2, B:44:0x00d3, B:53:0x00f4, B:55:0x00fa, B:57:0x0100, B:58:0x0103, B:60:0x010d, B:62:0x0113, B:64:0x011d, B:66:0x014d, B:68:0x0153, B:69:0x0156, B:65:0x012e, B:72:0x0160, B:74:0x0166, B:76:0x016c, B:77:0x016f, B:79:0x017d, B:80:0x0180, B:81:0x0188, B:83:0x0190, B:85:0x0198, B:43:0x00cb), top: B:224:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:64:0x011d A[Catch: all -> 0x00b9, Exception -> 0x015c, TryCatch #8 {Exception -> 0x015c, blocks: (B:62:0x0113, B:64:0x011d, B:66:0x014d, B:68:0x0153, B:69:0x0156, B:65:0x012e), top: B:217:0x0113 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x012e A[Catch: all -> 0x00b9, Exception -> 0x015c, TryCatch #8 {Exception -> 0x015c, blocks: (B:62:0x0113, B:64:0x011d, B:66:0x014d, B:68:0x0153, B:69:0x0156, B:65:0x012e), top: B:217:0x0113 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0153 A[Catch: all -> 0x00b9, Exception -> 0x015c, TryCatch #8 {Exception -> 0x015c, blocks: (B:62:0x0113, B:64:0x011d, B:66:0x014d, B:68:0x0153, B:69:0x0156, B:65:0x012e), top: B:217:0x0113 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0160 A[Catch: all -> 0x00b9, TRY_ENTER, TryCatch #12 {all -> 0x00b9, blocks: (B:37:0x00b2, B:44:0x00d3, B:53:0x00f4, B:55:0x00fa, B:57:0x0100, B:58:0x0103, B:60:0x010d, B:62:0x0113, B:64:0x011d, B:66:0x014d, B:68:0x0153, B:69:0x0156, B:65:0x012e, B:72:0x0160, B:74:0x0166, B:76:0x016c, B:77:0x016f, B:79:0x017d, B:80:0x0180, B:81:0x0188, B:83:0x0190, B:85:0x0198, B:43:0x00cb), top: B:224:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:76:0x016c A[Catch: all -> 0x00b9, TryCatch #12 {all -> 0x00b9, blocks: (B:37:0x00b2, B:44:0x00d3, B:53:0x00f4, B:55:0x00fa, B:57:0x0100, B:58:0x0103, B:60:0x010d, B:62:0x0113, B:64:0x011d, B:66:0x014d, B:68:0x0153, B:69:0x0156, B:65:0x012e, B:72:0x0160, B:74:0x0166, B:76:0x016c, B:77:0x016f, B:79:0x017d, B:80:0x0180, B:81:0x0188, B:83:0x0190, B:85:0x0198, B:43:0x00cb), top: B:224:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:79:0x017d A[Catch: all -> 0x00b9, TryCatch #12 {all -> 0x00b9, blocks: (B:37:0x00b2, B:44:0x00d3, B:53:0x00f4, B:55:0x00fa, B:57:0x0100, B:58:0x0103, B:60:0x010d, B:62:0x0113, B:64:0x011d, B:66:0x014d, B:68:0x0153, B:69:0x0156, B:65:0x012e, B:72:0x0160, B:74:0x0166, B:76:0x016c, B:77:0x016f, B:79:0x017d, B:80:0x0180, B:81:0x0188, B:83:0x0190, B:85:0x0198, B:43:0x00cb), top: B:224:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0190 A[Catch: all -> 0x00b9, TryCatch #12 {all -> 0x00b9, blocks: (B:37:0x00b2, B:44:0x00d3, B:53:0x00f4, B:55:0x00fa, B:57:0x0100, B:58:0x0103, B:60:0x010d, B:62:0x0113, B:64:0x011d, B:66:0x014d, B:68:0x0153, B:69:0x0156, B:65:0x012e, B:72:0x0160, B:74:0x0166, B:76:0x016c, B:77:0x016f, B:79:0x017d, B:80:0x0180, B:81:0x0188, B:83:0x0190, B:85:0x0198, B:43:0x00cb), top: B:224:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01ed  */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x012e, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() {
        long j;
        int height;
        int width;
        int i;
        Bitmap scaledFrameAtTime;
        final long jMax;
        Handler handler;
        final int i2;
        MediaMetadataRetriever mediaMetadataRetriever;
        int i3;
        long jRound;
        Bitmap frameAtTime;
        Bitmap scaledFrameAtTime2;
        Bitmap bitmapCreateScaledBitmap;
        Handler handler2;
        Throwable th;
        String attribute;
        String attribute2;
        String attribute3;
        String attribute4;
        String str;
        String attribute5;
        double d;
        String str2;
        double d2;
        switch (this.d) {
            case 0:
                final Uri uri = this.f;
                final c20 c20Var = this.e;
                GalleryActivity galleryActivity = c20Var.d;
                MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
                try {
                    try {
                        mediaMetadataRetriever2.setDataSource(galleryActivity, uri);
                        String strExtractMetadata = mediaMetadataRetriever2.extractMetadata(9);
                        String strExtractMetadata2 = mediaMetadataRetriever2.extractMetadata(18);
                        String strExtractMetadata3 = mediaMetadataRetriever2.extractMetadata(19);
                        String strExtractMetadata4 = mediaMetadataRetriever2.extractMetadata(24);
                        j = strExtractMetadata != null ? Long.parseLong(strExtractMetadata) : 0L;
                        if (strExtractMetadata2 != null) {
                            try {
                                height = Integer.parseInt(strExtractMetadata2);
                            } catch (Exception unused) {
                                height = 0;
                                width = 0;
                                i = 0;
                                scaledFrameAtTime = null;
                                mediaMetadataRetriever2.release();
                                final int i4 = height;
                                final int i5 = width;
                                final int i6 = i;
                                final Bitmap bitmap = scaledFrameAtTime;
                                jMax = Math.max(0L, j);
                                handler = c20Var.g;
                                i2 = this.g;
                                handler.post(new Runnable() { // from class: j10
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        w10 w10Var;
                                        c20 c20Var2 = c20Var;
                                        boolean z = c20Var2.z;
                                        Bitmap bitmap2 = bitmap;
                                        if (z && c20Var2.A) {
                                            int i7 = c20Var2.b0;
                                            int i8 = i2;
                                            if (i8 == i7) {
                                                long j2 = jMax;
                                                c20Var2.R = j2;
                                                int i9 = i4;
                                                c20Var2.V = i9;
                                                int i10 = i5;
                                                c20Var2.W = i10;
                                                int i11 = i6;
                                                c20Var2.a0 = i11;
                                                c20Var2.S = i9;
                                                c20Var2.T = i10;
                                                c20Var2.U = i11;
                                                v10 v10Var = c20Var2.p;
                                                v10Var.s = 0L;
                                                v10Var.t = j2;
                                                if (bitmap2 != null && (w10Var = c20Var2.m0) != null) {
                                                    w10Var.b(bitmap2, true);
                                                }
                                                b20 b20Var = c20Var2.e1;
                                                if (b20Var != null) {
                                                    b20Var.b(j2);
                                                }
                                                c20Var2.c0(0L);
                                                c20Var2.i();
                                                c20Var2.b0();
                                                c20Var2.P(uri, i8);
                                                c20Var2.D();
                                                return;
                                            }
                                        }
                                        if (bitmap2 == null || bitmap2.isRecycled()) {
                                            return;
                                        }
                                        bitmap2.recycle();
                                    }
                                });
                                if (jMax > 0) {
                                    mediaMetadataRetriever = new MediaMetadataRetriever();
                                    try {
                                        mediaMetadataRetriever.setDataSource(galleryActivity, uri);
                                        i3 = 0;
                                        while (i3 < 10) {
                                            jRound = Math.round(((((double) i3) + 0.5d) / 10.0d) * jMax) * 1000;
                                            if (Build.VERSION.SDK_INT >= 27) {
                                                scaledFrameAtTime2 = mediaMetadataRetriever.getScaledFrameAtTime(jRound, 2, 140, 140);
                                            } else {
                                                frameAtTime = mediaMetadataRetriever.getFrameAtTime(jRound, 2);
                                                if (frameAtTime != null) {
                                                    float fMin = Math.min(140.0f / Math.max(1, frameAtTime.getWidth()), 140.0f / Math.max(1, frameAtTime.getHeight()));
                                                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(frameAtTime, Math.max(16, Math.round(frameAtTime.getWidth() * fMin)), Math.max(16, Math.round(frameAtTime.getHeight() * fMin)), true);
                                                    if (bitmapCreateScaledBitmap != frameAtTime) {
                                                        frameAtTime.recycle();
                                                    }
                                                    scaledFrameAtTime2 = bitmapCreateScaledBitmap;
                                                } else {
                                                    scaledFrameAtTime2 = null;
                                                }
                                            }
                                            if (scaledFrameAtTime2 != null) {
                                                Bitmap bitmap2 = scaledFrameAtTime2;
                                                handler2 = handler;
                                                handler2.post(new i10(c20Var, i2, i3, bitmap2, 1));
                                            } else {
                                                handler2 = handler;
                                            }
                                            i3++;
                                            handler = handler2;
                                            i2 = i2;
                                        }
                                    } catch (Exception unused2) {
                                    } catch (Throwable th2) {
                                        try {
                                            mediaMetadataRetriever.release();
                                            break;
                                        } catch (Exception unused3) {
                                        }
                                        throw th2;
                                    }
                                    try {
                                        mediaMetadataRetriever.release();
                                        return;
                                    } catch (Exception unused4) {
                                        return;
                                    }
                                }
                                return;
                            }
                        } else {
                            height = 0;
                        }
                        if (strExtractMetadata3 != null) {
                            try {
                                width = Integer.parseInt(strExtractMetadata3);
                            } catch (Exception unused5) {
                                width = 0;
                                i = 0;
                                scaledFrameAtTime = null;
                                mediaMetadataRetriever2.release();
                                final int i7 = height;
                                final int i8 = width;
                                final int i9 = i;
                                final Bitmap bitmap3 = scaledFrameAtTime;
                                jMax = Math.max(0L, j);
                                handler = c20Var.g;
                                i2 = this.g;
                                handler.post(new Runnable() { // from class: j10
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        w10 w10Var;
                                        c20 c20Var2 = c20Var;
                                        boolean z = c20Var2.z;
                                        Bitmap bitmap4 = bitmap3;
                                        if (z && c20Var2.A) {
                                            int i10 = c20Var2.b0;
                                            int i11 = i2;
                                            if (i11 == i10) {
                                                long j2 = jMax;
                                                c20Var2.R = j2;
                                                int i12 = i7;
                                                c20Var2.V = i12;
                                                int i13 = i8;
                                                c20Var2.W = i13;
                                                int i14 = i9;
                                                c20Var2.a0 = i14;
                                                c20Var2.S = i12;
                                                c20Var2.T = i13;
                                                c20Var2.U = i14;
                                                v10 v10Var = c20Var2.p;
                                                v10Var.s = 0L;
                                                v10Var.t = j2;
                                                if (bitmap4 != null && (w10Var = c20Var2.m0) != null) {
                                                    w10Var.b(bitmap4, true);
                                                }
                                                b20 b20Var = c20Var2.e1;
                                                if (b20Var != null) {
                                                    b20Var.b(j2);
                                                }
                                                c20Var2.c0(0L);
                                                c20Var2.i();
                                                c20Var2.b0();
                                                c20Var2.P(uri, i11);
                                                c20Var2.D();
                                                return;
                                            }
                                        }
                                        if (bitmap4 == null || bitmap4.isRecycled()) {
                                            return;
                                        }
                                        bitmap4.recycle();
                                    }
                                });
                                if (jMax > 0) {
                                    mediaMetadataRetriever = new MediaMetadataRetriever();
                                    mediaMetadataRetriever.setDataSource(galleryActivity, uri);
                                    i3 = 0;
                                    while (i3 < 10) {
                                        jRound = Math.round(((((double) i3) + 0.5d) / 10.0d) * jMax) * 1000;
                                        if (Build.VERSION.SDK_INT >= 27) {
                                            scaledFrameAtTime2 = mediaMetadataRetriever.getScaledFrameAtTime(jRound, 2, 140, 140);
                                        } else {
                                            frameAtTime = mediaMetadataRetriever.getFrameAtTime(jRound, 2);
                                            if (frameAtTime != null) {
                                                float fMin2 = Math.min(140.0f / Math.max(1, frameAtTime.getWidth()), 140.0f / Math.max(1, frameAtTime.getHeight()));
                                                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(frameAtTime, Math.max(16, Math.round(frameAtTime.getWidth() * fMin2)), Math.max(16, Math.round(frameAtTime.getHeight() * fMin2)), true);
                                                if (bitmapCreateScaledBitmap != frameAtTime) {
                                                    frameAtTime.recycle();
                                                }
                                                scaledFrameAtTime2 = bitmapCreateScaledBitmap;
                                            } else {
                                                scaledFrameAtTime2 = null;
                                            }
                                        }
                                        if (scaledFrameAtTime2 != null) {
                                            Bitmap bitmap4 = scaledFrameAtTime2;
                                            handler2 = handler;
                                            handler2.post(new i10(c20Var, i2, i3, bitmap4, 1));
                                        } else {
                                            handler2 = handler;
                                        }
                                        i3++;
                                        handler = handler2;
                                        i2 = i2;
                                    }
                                    mediaMetadataRetriever.release();
                                    return;
                                }
                                return;
                            }
                        } else {
                            width = 0;
                        }
                        if (strExtractMetadata4 != null) {
                            try {
                                i = Integer.parseInt(strExtractMetadata4);
                            } catch (Exception unused6) {
                                i = 0;
                                scaledFrameAtTime = null;
                                mediaMetadataRetriever2.release();
                                final int i10 = height;
                                final int i11 = width;
                                final int i12 = i;
                                final Bitmap bitmap5 = scaledFrameAtTime;
                                jMax = Math.max(0L, j);
                                handler = c20Var.g;
                                i2 = this.g;
                                handler.post(new Runnable() { // from class: j10
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        w10 w10Var;
                                        c20 c20Var2 = c20Var;
                                        boolean z = c20Var2.z;
                                        Bitmap bitmap6 = bitmap5;
                                        if (z && c20Var2.A) {
                                            int i13 = c20Var2.b0;
                                            int i14 = i2;
                                            if (i14 == i13) {
                                                long j2 = jMax;
                                                c20Var2.R = j2;
                                                int i15 = i10;
                                                c20Var2.V = i15;
                                                int i16 = i11;
                                                c20Var2.W = i16;
                                                int i17 = i12;
                                                c20Var2.a0 = i17;
                                                c20Var2.S = i15;
                                                c20Var2.T = i16;
                                                c20Var2.U = i17;
                                                v10 v10Var = c20Var2.p;
                                                v10Var.s = 0L;
                                                v10Var.t = j2;
                                                if (bitmap6 != null && (w10Var = c20Var2.m0) != null) {
                                                    w10Var.b(bitmap6, true);
                                                }
                                                b20 b20Var = c20Var2.e1;
                                                if (b20Var != null) {
                                                    b20Var.b(j2);
                                                }
                                                c20Var2.c0(0L);
                                                c20Var2.i();
                                                c20Var2.b0();
                                                c20Var2.P(uri, i14);
                                                c20Var2.D();
                                                return;
                                            }
                                        }
                                        if (bitmap6 == null || bitmap6.isRecycled()) {
                                            return;
                                        }
                                        bitmap6.recycle();
                                    }
                                });
                                if (jMax > 0) {
                                    mediaMetadataRetriever = new MediaMetadataRetriever();
                                    mediaMetadataRetriever.setDataSource(galleryActivity, uri);
                                    i3 = 0;
                                    while (i3 < 10) {
                                        jRound = Math.round(((((double) i3) + 0.5d) / 10.0d) * jMax) * 1000;
                                        if (Build.VERSION.SDK_INT >= 27) {
                                            scaledFrameAtTime2 = mediaMetadataRetriever.getScaledFrameAtTime(jRound, 2, 140, 140);
                                        } else {
                                            frameAtTime = mediaMetadataRetriever.getFrameAtTime(jRound, 2);
                                            if (frameAtTime != null) {
                                                float fMin3 = Math.min(140.0f / Math.max(1, frameAtTime.getWidth()), 140.0f / Math.max(1, frameAtTime.getHeight()));
                                                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(frameAtTime, Math.max(16, Math.round(frameAtTime.getWidth() * fMin3)), Math.max(16, Math.round(frameAtTime.getHeight() * fMin3)), true);
                                                if (bitmapCreateScaledBitmap != frameAtTime) {
                                                    frameAtTime.recycle();
                                                }
                                                scaledFrameAtTime2 = bitmapCreateScaledBitmap;
                                            } else {
                                                scaledFrameAtTime2 = null;
                                            }
                                        }
                                        if (scaledFrameAtTime2 != null) {
                                            Bitmap bitmap6 = scaledFrameAtTime2;
                                            handler2 = handler;
                                            handler2.post(new i10(c20Var, i2, i3, bitmap6, 1));
                                        } else {
                                            handler2 = handler;
                                        }
                                        i3++;
                                        handler = handler2;
                                        i2 = i2;
                                    }
                                    mediaMetadataRetriever.release();
                                    return;
                                }
                                return;
                            }
                        } else {
                            i = 0;
                        }
                        try {
                            scaledFrameAtTime = Build.VERSION.SDK_INT >= 27 ? mediaMetadataRetriever2.getScaledFrameAtTime(0L, 2, 1080, 1080) : mediaMetadataRetriever2.getFrameAtTime(0L, 2);
                            if (scaledFrameAtTime != null && (height <= 0 || width <= 0)) {
                                try {
                                    height = (i == 90 || i == 270) ? scaledFrameAtTime.getHeight() : scaledFrameAtTime.getWidth();
                                    width = (i == 90 || i == 270) ? scaledFrameAtTime.getWidth() : scaledFrameAtTime.getHeight();
                                } catch (Exception unused7) {
                                }
                            }
                        } catch (Exception unused8) {
                            scaledFrameAtTime = null;
                        }
                        break;
                    } catch (Exception unused9) {
                        j = 0;
                    }
                    try {
                        mediaMetadataRetriever2.release();
                        break;
                    } catch (Exception unused10) {
                    }
                    final int i13 = height;
                    final int i14 = width;
                    final int i15 = i;
                    final Bitmap bitmap7 = scaledFrameAtTime;
                    jMax = Math.max(0L, j);
                    handler = c20Var.g;
                    i2 = this.g;
                    handler.post(new Runnable() { // from class: j10
                        @Override // java.lang.Runnable
                        public final void run() {
                            w10 w10Var;
                            c20 c20Var2 = c20Var;
                            boolean z = c20Var2.z;
                            Bitmap bitmap8 = bitmap7;
                            if (z && c20Var2.A) {
                                int i16 = c20Var2.b0;
                                int i17 = i2;
                                if (i17 == i16) {
                                    long j2 = jMax;
                                    c20Var2.R = j2;
                                    int i18 = i13;
                                    c20Var2.V = i18;
                                    int i19 = i14;
                                    c20Var2.W = i19;
                                    int i110 = i15;
                                    c20Var2.a0 = i110;
                                    c20Var2.S = i18;
                                    c20Var2.T = i19;
                                    c20Var2.U = i110;
                                    v10 v10Var = c20Var2.p;
                                    v10Var.s = 0L;
                                    v10Var.t = j2;
                                    if (bitmap8 != null && (w10Var = c20Var2.m0) != null) {
                                        w10Var.b(bitmap8, true);
                                    }
                                    b20 b20Var = c20Var2.e1;
                                    if (b20Var != null) {
                                        b20Var.b(j2);
                                    }
                                    c20Var2.c0(0L);
                                    c20Var2.i();
                                    c20Var2.b0();
                                    c20Var2.P(uri, i17);
                                    c20Var2.D();
                                    return;
                                }
                            }
                            if (bitmap8 == null || bitmap8.isRecycled()) {
                                return;
                            }
                            bitmap8.recycle();
                        }
                    });
                    if (jMax > 0) {
                        mediaMetadataRetriever = new MediaMetadataRetriever();
                        mediaMetadataRetriever.setDataSource(galleryActivity, uri);
                        i3 = 0;
                        while (i3 < 10 && c20Var.z && c20Var.A && i2 == c20Var.b0) {
                            jRound = Math.round(((((double) i3) + 0.5d) / 10.0d) * jMax) * 1000;
                            if (Build.VERSION.SDK_INT >= 27) {
                                scaledFrameAtTime2 = mediaMetadataRetriever.getScaledFrameAtTime(jRound, 2, 140, 140);
                            } else {
                                frameAtTime = mediaMetadataRetriever.getFrameAtTime(jRound, 2);
                                if (frameAtTime != null) {
                                    float fMin4 = Math.min(140.0f / Math.max(1, frameAtTime.getWidth()), 140.0f / Math.max(1, frameAtTime.getHeight()));
                                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(frameAtTime, Math.max(16, Math.round(frameAtTime.getWidth() * fMin4)), Math.max(16, Math.round(frameAtTime.getHeight() * fMin4)), true);
                                    if (bitmapCreateScaledBitmap != frameAtTime) {
                                        frameAtTime.recycle();
                                    }
                                    scaledFrameAtTime2 = bitmapCreateScaledBitmap;
                                } else {
                                    scaledFrameAtTime2 = null;
                                }
                            }
                            if (scaledFrameAtTime2 != null) {
                                Bitmap bitmap8 = scaledFrameAtTime2;
                                handler2 = handler;
                                handler2.post(new i10(c20Var, i2, i3, bitmap8, 1));
                            } else {
                                handler2 = handler;
                            }
                            i3++;
                            handler = handler2;
                            i2 = i2;
                        }
                        mediaMetadataRetriever.release();
                        return;
                    }
                    return;
                } catch (Throwable th3) {
                    try {
                        mediaMetadataRetriever2.release();
                        break;
                    } catch (Exception unused11) {
                    }
                    throw th3;
                }
            case 1:
                Uri uri2 = this.f;
                final c20 c20Var2 = this.e;
                c20Var2.getClass();
                String strP = wg1.p();
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                String strN = wg1.n();
                String strM = wg1.m();
                try {
                    InputStream inputStreamOpenInputStream = c20Var2.d.getContentResolver().openInputStream(uri2);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            ExifInterface exifInterface = new ExifInterface(inputStreamOpenInputStream);
                            String attribute6 = exifInterface.getAttribute("Model");
                            if (attribute6 == null) {
                                attribute = exifInterface.getAttribute("FocalLength");
                                attribute2 = exifInterface.getAttribute("FNumber");
                                attribute3 = exifInterface.getAttribute("ExposureTime");
                                attribute4 = exifInterface.getAttribute("ISOSpeedRatings");
                                if (attribute == null) {
                                    str = strP;
                                    strN = strN;
                                    strM = strM;
                                    if (attribute2 != null) {
                                        if (sb.length() > 0) {
                                            sb.append("  ");
                                        }
                                        sb.append("f/");
                                        sb.append(attribute2);
                                    }
                                    if (attribute3 != null) {
                                        d = Double.parseDouble(attribute3);
                                        if (d >= 0.5d) {
                                            str2 = String.format(Locale.US, "%.1fs", Double.valueOf(d));
                                        } else {
                                            str2 = "1/" + Math.max(1L, Math.round(1.0d / d)) + "s";
                                        }
                                        if (sb.length() > 0) {
                                            sb.append("  ");
                                        }
                                        sb.append(str2);
                                        sb2.append(str2);
                                    }
                                    if (attribute4 != null) {
                                        if (sb.length() > 0) {
                                            sb.append("  ");
                                        }
                                        sb.append("ISO");
                                        sb.append(attribute4);
                                        if (sb2.length() > 0) {
                                            sb2.append(" · ");
                                        }
                                        sb2.append("ISO ");
                                        sb2.append(attribute4);
                                    }
                                    attribute5 = exifInterface.getAttribute("DateTimeOriginal");
                                    if (attribute5 != null) {
                                        strP = str;
                                        strN = strN;
                                        strM = strM;
                                    } else {
                                        strP = str;
                                        strN = strN;
                                        strM = strM;
                                    }
                                } else {
                                    str = strP;
                                    strN = strN;
                                    strM = strM;
                                    if (attribute2 != null) {
                                        if (sb.length() > 0) {
                                            sb.append("  ");
                                        }
                                        sb.append("f/");
                                        sb.append(attribute2);
                                    }
                                    if (attribute3 != null) {
                                        d = Double.parseDouble(attribute3);
                                        if (d >= 0.5d) {
                                            str2 = String.format(Locale.US, "%.1fs", Double.valueOf(d));
                                        } else {
                                            str2 = "1/" + Math.max(1L, Math.round(1.0d / d)) + "s";
                                        }
                                        if (sb.length() > 0) {
                                            sb.append("  ");
                                        }
                                        sb.append(str2);
                                        sb2.append(str2);
                                    }
                                    if (attribute4 != null) {
                                        if (sb.length() > 0) {
                                            sb.append("  ");
                                        }
                                        sb.append("ISO");
                                        sb.append(attribute4);
                                        if (sb2.length() > 0) {
                                            sb2.append(" · ");
                                        }
                                        sb2.append("ISO ");
                                        sb2.append(attribute4);
                                    }
                                    attribute5 = exifInterface.getAttribute("DateTimeOriginal");
                                    if (attribute5 != null) {
                                        strP = str;
                                        strN = strN;
                                        strM = strM;
                                    } else {
                                        strP = str;
                                        strN = strN;
                                        strM = strM;
                                    }
                                }
                                break;
                            } else {
                                try {
                                    if (!attribute6.trim().isEmpty()) {
                                        strP = attribute6.trim();
                                    }
                                    try {
                                        attribute = exifInterface.getAttribute("FocalLength");
                                        attribute2 = exifInterface.getAttribute("FNumber");
                                        attribute3 = exifInterface.getAttribute("ExposureTime");
                                        attribute4 = exifInterface.getAttribute("ISOSpeedRatings");
                                        try {
                                            if (attribute == null && !attribute.isEmpty()) {
                                                try {
                                                    String[] strArrSplit = attribute.split("/");
                                                    str = strP;
                                                    try {
                                                        if (strArrSplit.length == 2) {
                                                            try {
                                                                d2 = Double.parseDouble(strArrSplit[0]) / Math.max(1.0d, Double.parseDouble(strArrSplit[1]));
                                                            } catch (Exception unused12) {
                                                                strN = strN;
                                                                strM = strM;
                                                            } catch (Throwable th4) {
                                                                strN = strN;
                                                                th = th4;
                                                                strP = str;
                                                                inputStreamOpenInputStream.close();
                                                                throw th;
                                                            }
                                                        } else {
                                                            d2 = Double.parseDouble(attribute);
                                                        }
                                                        sb.append(Math.round(d2));
                                                        sb.append("mm");
                                                        break;
                                                    } catch (Exception unused13) {
                                                    }
                                                } catch (Exception unused14) {
                                                    str = strP;
                                                }
                                                if (attribute2 != null) {
                                                    if (sb.length() > 0) {
                                                        sb.append("  ");
                                                    }
                                                    sb.append("f/");
                                                    sb.append(attribute2);
                                                }
                                                if (attribute3 != null) {
                                                    d = Double.parseDouble(attribute3);
                                                    if (d >= 0.5d) {
                                                        str2 = String.format(Locale.US, "%.1fs", Double.valueOf(d));
                                                    } else {
                                                        str2 = "1/" + Math.max(1L, Math.round(1.0d / d)) + "s";
                                                    }
                                                    if (sb.length() > 0) {
                                                        sb.append("  ");
                                                    }
                                                    sb.append(str2);
                                                    sb2.append(str2);
                                                }
                                                if (attribute4 != null) {
                                                    if (sb.length() > 0) {
                                                        sb.append("  ");
                                                    }
                                                    sb.append("ISO");
                                                    sb.append(attribute4);
                                                    if (sb2.length() > 0) {
                                                        sb2.append(" · ");
                                                    }
                                                    sb2.append("ISO ");
                                                    sb2.append(attribute4);
                                                }
                                                attribute5 = exifInterface.getAttribute("DateTimeOriginal");
                                                if (attribute5 != null) {
                                                    strP = str;
                                                    strN = strN;
                                                    strM = strM;
                                                } else {
                                                    strP = str;
                                                    strN = strN;
                                                    strM = strM;
                                                }
                                                break;
                                            } else {
                                                str = strP;
                                                strN = strN;
                                                strM = strM;
                                                if (attribute2 != null && !attribute2.isEmpty()) {
                                                    if (sb.length() > 0) {
                                                        sb.append("  ");
                                                    }
                                                    sb.append("f/");
                                                    sb.append(attribute2);
                                                }
                                                if (attribute3 != null && !attribute3.isEmpty()) {
                                                    try {
                                                        d = Double.parseDouble(attribute3);
                                                        if (d >= 0.5d) {
                                                            str2 = String.format(Locale.US, "%.1fs", Double.valueOf(d));
                                                        } else {
                                                            str2 = "1/" + Math.max(1L, Math.round(1.0d / d)) + "s";
                                                        }
                                                        if (sb.length() > 0) {
                                                            sb.append("  ");
                                                        }
                                                        sb.append(str2);
                                                        sb2.append(str2);
                                                        break;
                                                    } catch (Exception unused15) {
                                                    }
                                                }
                                                if (attribute4 != null && !attribute4.isEmpty()) {
                                                    if (sb.length() > 0) {
                                                        sb.append("  ");
                                                    }
                                                    sb.append("ISO");
                                                    sb.append(attribute4);
                                                    if (sb2.length() > 0) {
                                                        sb2.append(" · ");
                                                    }
                                                    sb2.append("ISO ");
                                                    sb2.append(attribute4);
                                                }
                                                attribute5 = exifInterface.getAttribute("DateTimeOriginal");
                                                if (attribute5 != null || attribute5.length() < 19) {
                                                    strP = str;
                                                    strN = strN;
                                                    strM = strM;
                                                } else {
                                                    String str3 = attribute5.substring(0, 10).replace(':', '.') + " " + attribute5.substring(11, 19);
                                                    try {
                                                        strN = attribute5.substring(0, 10).replace(':', '-') + " · " + attribute5.substring(11, 16);
                                                        strM = str3;
                                                        strP = str;
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        strM = str3;
                                                        strP = str;
                                                        try {
                                                            try {
                                                                inputStreamOpenInputStream.close();
                                                                throw th;
                                                            } catch (Throwable unused16) {
                                                                strN = strN;
                                                            }
                                                        } catch (Throwable th6) {
                                                            th.addSuppressed(th6);
                                                            throw th;
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            strP = str;
                                            strM = strM;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        strN = strN;
                                        th = th;
                                        inputStreamOpenInputStream.close();
                                        throw th;
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    strN = strN;
                                    inputStreamOpenInputStream.close();
                                    throw th;
                                }
                                break;
                            }
                            final String str4 = strP;
                            final String str5 = strM;
                            final String str6 = strN;
                            final String string = sb.toString();
                            final String string2 = sb2.toString();
                            Handler handler3 = c20Var2.g;
                            final int i16 = this.g;
                            handler3.post(new Runnable() { // from class: l10
                                @Override // java.lang.Runnable
                                public final void run() {
                                    c20 c20Var3 = c20Var2;
                                    if (c20Var3.z) {
                                        if (i16 != c20Var3.b0) {
                                            return;
                                        }
                                        c20Var3.M = str4;
                                        c20Var3.N = string;
                                        c20Var3.O = string2;
                                        c20Var3.P = str6;
                                        c20Var3.Q = str5;
                                        if (c20Var3.p.w) {
                                            c20Var3.J();
                                        }
                                    }
                                }
                            });
                            return;
                        } catch (Throwable th10) {
                            th = th10;
                        }
                    }
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                            break;
                        } catch (Throwable unused17) {
                        }
                    }
                } catch (Throwable unused18) {
                }
                final String str7 = strP;
                final String str8 = strM;
                final String str9 = strN;
                final String string3 = sb.toString();
                final String string4 = sb2.toString();
                Handler handler4 = c20Var2.g;
                final int i17 = this.g;
                handler4.post(new Runnable() { // from class: l10
                    @Override // java.lang.Runnable
                    public final void run() {
                        c20 c20Var3 = c20Var2;
                        if (c20Var3.z) {
                            if (i17 != c20Var3.b0) {
                                return;
                            }
                            c20Var3.M = str7;
                            c20Var3.N = string3;
                            c20Var3.O = string4;
                            c20Var3.P = str9;
                            c20Var3.Q = str8;
                            if (c20Var3.p.w) {
                                c20Var3.J();
                            }
                        }
                    }
                });
                return;
            default:
                c20 c20Var3 = this.e;
                int i18 = c20Var3.b0;
                int i19 = this.g;
                if (i19 == i18 && c20Var3.A && c20Var3.z && c20Var3.f0 == null && c20Var3.e0 == null) {
                    c20Var3.O(this.f, i19);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ z00(c20 c20Var, Uri uri, int i, int i2) {
        this.d = i2;
        this.e = c20Var;
        this.f = uri;
        this.g = i;
    }
}
