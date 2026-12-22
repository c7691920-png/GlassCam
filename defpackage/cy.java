package defpackage;

import android.graphics.Bitmap;
import android.media.ExifInterface;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.ellioxf.smoothcam.GalleryActivity;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cy implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ GalleryActivity e;
    public final /* synthetic */ h00 f;

    public /* synthetic */ cy(GalleryActivity galleryActivity, h00 h00Var, int i) {
        this.d = i;
        this.e = galleryActivity;
        this.f = h00Var;
    }

    /* JADX WARN: Code duplicated, block: B:163:0x02b2 A[Catch: all -> 0x030d, TryCatch #17 {all -> 0x030d, blocks: (B:159:0x02a4, B:161:0x02ac, B:163:0x02b2, B:165:0x02be, B:167:0x02c6, B:169:0x02ce, B:172:0x02d7, B:176:0x02e4, B:178:0x02ea), top: B:286:0x02a4 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0082 A[PHI: r2
  0x0082: PHI (r2v36 java.io.File) = (r2v34 java.io.File), (r2v40 java.io.File), (r2v40 java.io.File), (r2v40 java.io.File), (r2v40 java.io.File) binds: [B:12:0x0040, B:17:0x0052, B:252:0x0082, B:19:0x0058, B:21:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:261:0x019e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:0x0308 A[EXC_TOP_SPLITTER, PHI: r6 r8 r9
  0x0308: PHI (r6v8 android.os.ParcelFileDescriptor) = (r6v9 android.os.ParcelFileDescriptor), (r6v11 android.os.ParcelFileDescriptor) binds: [B:187:0x0310, B:182:0x0306] A[DONT_GENERATE, DONT_INLINE]
  0x0308: PHI (r8v16 java.lang.String) = (r8v4 java.lang.String), (r8v19 java.lang.String) binds: [B:187:0x0310, B:182:0x0306] A[DONT_GENERATE, DONT_INLINE]
  0x0308: PHI (r9v7 java.lang.String) = (r9v8 java.lang.String), (r9v10 java.lang.String) binds: [B:187:0x0310, B:182:0x0306] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:? A[Catch: all -> 0x01a8, SYNTHETIC, TRY_LEAVE, TryCatch #5 {all -> 0x01a8, blocks: (B:76:0x0130, B:96:0x0170, B:97:0x0173, B:99:0x0179, B:101:0x0181, B:109:0x01a7, B:108:0x01a4, B:104:0x019e, B:77:0x0149, B:94:0x016b, B:91:0x0167, B:90:0x0164, B:86:0x015e, B:79:0x0150, B:80:0x0152, B:82:0x0158), top: B:268:0x0130, inners: #1, #4 }] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        String str;
        Throwable th;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        int i;
        String string;
        String str2;
        h00 h00Var;
        Uri uriW;
        File fileS;
        File file;
        Uri uriW2;
        switch (this.d) {
            case 0:
                int[] iArr = GalleryActivity.f4;
                final GalleryActivity galleryActivity = this.e;
                galleryActivity.getClass();
                String str3 = Build.MANUFACTURER + " " + Build.MODEL;
                h00 h00Var2 = this.f;
                String str4 = h00Var2.d ? "H.264" : h00Var2.b() ? "DNG" : "JPEG";
                boolean z = h00Var2.d;
                String string2 = z ? "Wide Camera • Smooth Camera Cinema" : "Wide Camera";
                long j = h00Var2.f;
                float f = j > 0 ? j / 1048576.0f : 0.0f;
                int i2 = h00Var2.i;
                int i3 = h00Var2.h;
                if (z) {
                    int iMin = Math.min(i3, i2);
                    if (iMin >= 2100) {
                        str2 = "4K";
                    } else if (iMin >= 1400) {
                        str2 = "1440p";
                    } else {
                        str2 = iMin >= 1000 ? "1080p" : "720p";
                    }
                    str = String.format(Locale.US, "%s • %d × %d • %.1f MB", str2, Integer.valueOf(i3), Integer.valueOf(i2), Float.valueOf(f));
                } else {
                    str = String.format(Locale.US, "%.0fMP • %d × %d • %.1f MB", Float.valueOf(Math.max(1.0f, (i3 * i2) / 1000000.0f)), Integer.valueOf(i3), Integer.valueOf(i2), Float.valueOf(f));
                }
                final String str5 = str;
                String strV = z ? GalleryActivity.v(h00Var2.g) : h00Var2.a() ? "LIVE" : "STILL";
                String strE = z ? "Movies / SmoothCam" : "DCIM / SmoothCam";
                Uri uri = h00Var2.a;
                String strConcat = "--";
                String str6 = "Smooth Camera Local Library";
                if (z) {
                    MediaExtractor mediaExtractor = new MediaExtractor();
                    try {
                        parcelFileDescriptorOpenFileDescriptor = galleryActivity.getContentResolver().openFileDescriptor(uri, "r");
                        if (parcelFileDescriptorOpenFileDescriptor == null) {
                            for (i = 0; i < mediaExtractor.getTrackCount(); i++) {
                                MediaFormat trackFormat = mediaExtractor.getTrackFormat(i);
                                string = trackFormat.getString("mime");
                                if (string == null) {
                                }
                            }
                            mediaExtractor.release();
                            if (parcelFileDescriptorOpenFileDescriptor != null) {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            }
                            break;
                        } else {
                            try {
                                mediaExtractor.setDataSource(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                                while (i < mediaExtractor.getTrackCount()) {
                                    MediaFormat trackFormat2 = mediaExtractor.getTrackFormat(i);
                                    string = trackFormat2.getString("mime");
                                    if (string == null && string.startsWith("video/")) {
                                        if (string.contains("hevc") || string.contains("h265")) {
                                            str4 = "HEVC";
                                        } else if (string.contains("av01")) {
                                            str4 = "AV1";
                                        }
                                        if (trackFormat2.containsKey("frame-rate")) {
                                            strConcat = trackFormat2.getInteger("frame-rate") + " FPS";
                                        }
                                    }
                                    break;
                                }
                                try {
                                    mediaExtractor.release();
                                    break;
                                } catch (Exception unused) {
                                }
                                if (parcelFileDescriptorOpenFileDescriptor != null) {
                                    try {
                                        parcelFileDescriptorOpenFileDescriptor.close();
                                        break;
                                    } catch (Throwable unused2) {
                                    }
                                }
                            } catch (Throwable unused3) {
                                try {
                                    mediaExtractor.release();
                                    break;
                                } catch (Exception unused4) {
                                }
                                if (parcelFileDescriptorOpenFileDescriptor != null) {
                                    parcelFileDescriptorOpenFileDescriptor.close();
                                }
                                break;
                            }
                        }
                    } catch (Throwable unused5) {
                        parcelFileDescriptorOpenFileDescriptor = null;
                    }
                } else {
                    try {
                        InputStream inputStreamOpenInputStream = galleryActivity.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream != null) {
                            try {
                                ExifInterface exifInterface = new ExifInterface(inputStreamOpenInputStream);
                                String attribute = exifInterface.getAttribute("Model");
                                String attribute2 = exifInterface.getAttribute("ISOSpeedRatings");
                                try {
                                    String attribute3 = exifInterface.getAttribute("ExposureTime");
                                    String strTrim = str3;
                                    try {
                                        String attribute4 = exifInterface.getAttribute("FNumber");
                                        try {
                                            String attribute5 = exifInterface.getAttribute("FocalLength");
                                            if (attribute != null && !attribute.trim().isEmpty()) {
                                                strTrim = attribute.trim();
                                            }
                                            StringBuilder sb = new StringBuilder("Wide Camera");
                                            if (attribute5 != null) {
                                                sb.append(" — ");
                                                sb.append(attribute5);
                                                sb.append(" mm");
                                            }
                                            if (attribute4 != null) {
                                                sb.append(" ƒ/");
                                                sb.append(attribute4);
                                            }
                                            string2 = sb.toString();
                                            strConcat = attribute2 != null ? "ISO ".concat(attribute2) : "--";
                                            if (attribute3 != null) {
                                                try {
                                                    double d = Double.parseDouble(attribute3);
                                                    strV = (d <= 0.0d || d >= 0.5d) ? String.format(Locale.US, "%.2fs", Double.valueOf(d)) : "1/" + Math.round(1.0d / d) + "s";
                                                    break;
                                                } catch (Exception unused6) {
                                                    strV = strV;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    th = th;
                                                    try {
                                                        inputStreamOpenInputStream.close();
                                                        throw th;
                                                    } catch (Throwable th3) {
                                                        th.addSuppressed(th3);
                                                        throw th;
                                                    }
                                                }
                                            } else {
                                                strV = strV;
                                            }
                                            try {
                                                float[] fArr = new float[2];
                                                if (exifInterface.getLatLong(fArr)) {
                                                    strE = m20.e("Captured Location");
                                                    str6 = String.format(Locale.US, "%.5f°, %.5f°", Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
                                                }
                                                str3 = strTrim;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                inputStreamOpenInputStream.close();
                                                throw th;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            inputStreamOpenInputStream.close();
                                            throw th;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                            }
                            break;
                        }
                        if (inputStreamOpenInputStream != null) {
                            inputStreamOpenInputStream.close();
                        }
                    } catch (Throwable unused7) {
                    }
                }
                final String str7 = strV;
                final String str8 = str3;
                final String str9 = strConcat;
                final String str10 = str4;
                final String str11 = string2;
                final String str12 = strE;
                final String str13 = str6;
                galleryActivity.e.post(new Runnable() { // from class: my
                    @Override // java.lang.Runnable
                    public final void run() {
                        int[] iArr2 = GalleryActivity.f4;
                        GalleryActivity galleryActivity2 = galleryActivity;
                        if (galleryActivity2.isFinishing() || galleryActivity2.isDestroyed()) {
                            return;
                        }
                        galleryActivity2.v1.setText(str8);
                        galleryActivity2.w1.setText(str10);
                        galleryActivity2.y1.setText(str11);
                        galleryActivity2.z1.setText(str5);
                        galleryActivity2.A1.setText(str9);
                        galleryActivity2.B1.setText(str7);
                        galleryActivity2.G1.setText(str12);
                        galleryActivity2.H1.setText(str13);
                    }
                });
                return;
            case 1:
                h00 h00Var3 = this.f;
                int[] iArr2 = GalleryActivity.f4;
                GalleryActivity galleryActivity2 = this.e;
                galleryActivity2.getClass();
                try {
                    boolean z2 = h00Var3.d;
                    Uri uri2 = h00Var3.a;
                    if (z2) {
                        File cacheDir = galleryActivity2.getCacheDir();
                        StringBuilder sb2 = new StringBuilder("dup_");
                        h00Var = h00Var3;
                        try {
                            sb2.append(System.currentTimeMillis());
                            sb2.append(".mp4");
                            File file2 = new File(cacheDir, sb2.toString());
                            InputStream inputStreamOpenInputStream2 = galleryActivity2.getContentResolver().openInputStream(uri2);
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                if (inputStreamOpenInputStream2 != null) {
                                    try {
                                        byte[] bArr = new byte[65536];
                                        while (true) {
                                            int i4 = inputStreamOpenInputStream2.read(bArr);
                                            if (i4 > 0) {
                                                fileOutputStream.write(bArr, 0, i4);
                                            }
                                            if (inputStreamOpenInputStream2 != null) {
                                                throw th;
                                            }
                                            try {
                                                inputStreamOpenInputStream2.close();
                                                throw th;
                                            } catch (Throwable th9) {
                                                th.addSuppressed(th9);
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th10) {
                                        try {
                                            fileOutputStream.close();
                                            throw th10;
                                        } catch (Throwable th11) {
                                            th10.addSuppressed(th11);
                                            throw th10;
                                        }
                                    }
                                }
                                fileOutputStream.close();
                                if (inputStreamOpenInputStream2 != null) {
                                    inputStreamOpenInputStream2.close();
                                }
                                uriW = (!file2.exists() || file2.length() <= 1024) ? null : yh.w(galleryActivity2, file2, "DUP_" + System.currentTimeMillis() + ".mp4");
                            } catch (Throwable th12) {
                                if (inputStreamOpenInputStream2 != null) {
                                    throw th12;
                                }
                                inputStreamOpenInputStream2.close();
                                throw th12;
                            }
                        } catch (Throwable unused8) {
                        }
                    } else {
                        InputStream inputStreamOpenInputStream3 = galleryActivity2.getContentResolver().openInputStream(uri2);
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            if (inputStreamOpenInputStream3 != null) {
                                try {
                                    byte[] bArr2 = new byte[65536];
                                    while (true) {
                                        int i5 = inputStreamOpenInputStream3.read(bArr2);
                                        if (i5 > 0) {
                                            byteArrayOutputStream.write(bArr2, 0, i5);
                                        }
                                    }
                                } catch (Throwable th13) {
                                    try {
                                        byteArrayOutputStream.close();
                                        throw th13;
                                    } catch (Throwable th14) {
                                        th13.addSuppressed(th14);
                                        throw th13;
                                    }
                                }
                            }
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                            if (inputStreamOpenInputStream3 != null) {
                                inputStreamOpenInputStream3.close();
                            }
                            if (byteArray.length > 0) {
                                uriW = yh.y(galleryActivity2, (h00Var3.a() ? "MVIMG_DUP_" : "DUP_") + System.currentTimeMillis() + ".jpg", byteArray);
                            } else {
                                uriW = null;
                            }
                            h00Var = h00Var3;
                        } catch (Throwable th15) {
                            if (inputStreamOpenInputStream3 == null) {
                                throw th15;
                            }
                            try {
                                inputStreamOpenInputStream3.close();
                                throw th15;
                            } catch (Throwable th16) {
                                th15.addSuppressed(th16);
                                throw th15;
                            }
                            galleryActivity2.e.post(new y1(galleryActivity2, uriW, h00Var, 5));
                            return;
                        }
                    }
                } catch (Throwable unused9) {
                    h00Var = h00Var3;
                }
                galleryActivity2.e.post(new y1(galleryActivity2, uriW, h00Var, 5));
                return;
            case 2:
                GalleryActivity galleryActivity3 = this.e;
                h00 h00Var4 = this.f;
                int[] iArr3 = GalleryActivity.f4;
                galleryActivity3.getClass();
                try {
                    long jR = h00Var4.k > 1024 ? h00Var4.k : galleryActivity3.R(h00Var4.a);
                    if (jR > 1024) {
                        fileS = galleryActivity3.s(h00Var4.a, jR);
                        if (fileS != null) {
                            try {
                                if (!fileS.exists() || fileS.length() <= 1024) {
                                    file = fileS;
                                    uriW2 = null;
                                } else {
                                    file = fileS;
                                    uriW2 = yh.w(galleryActivity3, fileS, "LIVE_" + System.currentTimeMillis() + ".mp4");
                                }
                            } catch (Throwable unused10) {
                            }
                        } else {
                            file = fileS;
                            uriW2 = null;
                        }
                    } else {
                        uriW2 = null;
                        file = null;
                    }
                } catch (Throwable unused11) {
                    fileS = null;
                }
                if (file != null && file.exists()) {
                    try {
                        file.delete();
                        break;
                    } catch (Throwable unused12) {
                    }
                }
                galleryActivity3.e.post(new w1(10, galleryActivity3, uriW2));
                return;
            default:
                int[] iArr4 = GalleryActivity.f4;
                GalleryActivity galleryActivity4 = this.e;
                galleryActivity4.getClass();
                Bitmap bitmapP = galleryActivity4.p(this.f.a, 2048);
                if (bitmapP != null) {
                    galleryActivity4.e.post(new w1(9, galleryActivity4, bitmapP));
                    return;
                }
                return;
        }
    }
}
