package defpackage;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tx implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ GalleryActivity b;

    public /* synthetic */ tx(GalleryActivity galleryActivity, int i) {
        this.a = i;
        this.b = galleryActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                int[] iArr = GalleryActivity.f4;
                this.b.j0(false);
                break;
            case 1:
                int[] iArr2 = GalleryActivity.f4;
                this.b.j0(false);
                break;
            case 2:
                GalleryActivity galleryActivity = this.b;
                if (galleryActivity.D == 0 && galleryActivity.a3.isEmpty() && galleryActivity.e3 < 0) {
                    galleryActivity.t0();
                } else {
                    galleryActivity.D = 0;
                    galleryActivity.a3 = "";
                    galleryActivity.e3 = -1;
                    galleryActivity.Y(true);
                }
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                GalleryActivity galleryActivity2 = this.b;
                galleryActivity2.q0(!galleryActivity2.m2);
                break;
            case 4:
                int[] iArr3 = GalleryActivity.f4;
                this.b.p0(false);
                break;
            case 5:
                int[] iArr4 = GalleryActivity.f4;
                GalleryActivity galleryActivity3 = this.b;
                h00 h00VarO = galleryActivity3.o();
                if (h00VarO != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType(h00VarO.c);
                        intent.putExtra("android.intent.extra.STREAM", h00VarO.a);
                        intent.addFlags(1);
                        galleryActivity3.startActivity(Intent.createChooser(intent, "Bagikan"));
                    } catch (Exception unused) {
                        Toast.makeText(galleryActivity3, m20.e("Gagal membuka menu bagikan"), 0).show();
                        return;
                    }
                    break;
                }
                break;
            case 6:
                int[] iArr5 = GalleryActivity.f4;
                this.b.E0();
                break;
            case 7:
                GalleryActivity galleryActivity4 = this.b;
                galleryActivity4.p0(!galleryActivity4.I1);
                break;
            case 8:
                GalleryActivity galleryActivity5 = this.b;
                int[] iArr6 = GalleryActivity.f4;
                h00 h00VarO2 = galleryActivity5.o();
                if (h00VarO2 != null && galleryActivity5.n2 != null) {
                    if (galleryActivity5.I1) {
                        galleryActivity5.p0(false);
                    }
                    if (galleryActivity5.m2) {
                        galleryActivity5.q0(false);
                    }
                    galleryActivity5.n2.setElevation(galleryActivity5.r(60.0f));
                    galleryActivity5.n2.bringToFront();
                    Bitmap bitmapD = galleryActivity5.D(h00VarO2.a.toString());
                    if (!h00VarO2.d) {
                        long jR = h00VarO2.k > 1024 ? h00VarO2.k : galleryActivity5.R(h00VarO2.a);
                        final c20 c20Var = galleryActivity5.n2;
                        final Uri uri = h00VarO2.a;
                        String str = h00VarO2.c;
                        boolean z = galleryActivity5.z;
                        int i2 = galleryActivity5.k;
                        int i3 = galleryActivity5.F;
                        int i4 = galleryActivity5.G;
                        c20Var.F();
                        c20Var.n();
                        final int i5 = c20Var.b0 + 1;
                        c20Var.b0 = i5;
                        c20Var.A = false;
                        c20Var.R = 0L;
                        c20Var.C = jR;
                        c20Var.B = jR > 1024;
                        c20Var.D = 0L;
                        c20Var.E = 0L;
                        c20Var.F = 0L;
                        c20Var.m = uri;
                        c20Var.n = str;
                        c20Var.o = bitmapD;
                        c20Var.H = bitmapD;
                        c20Var.p = new v10();
                        wq wqVar = c20Var.q;
                        wqVar.b.clear();
                        wqVar.c.clear();
                        wqVar.a();
                        c20Var.r.clear();
                        c20Var.s = c20Var.B ? 4 : 2;
                        c20Var.t = 0;
                        c20Var.u = 0;
                        c20Var.w = false;
                        c20Var.v = false;
                        c20Var.y = false;
                        FrameLayout frameLayout = c20Var.o1;
                        if (frameLayout != null) {
                            frameLayout.setVisibility(8);
                        }
                        FrameLayout frameLayout2 = c20Var.a1;
                        if (frameLayout2 != null) {
                            frameLayout2.setVisibility(8);
                        }
                        y10 y10Var = c20Var.f1;
                        if (y10Var != null) {
                            y10Var.c(0L);
                        }
                        TextureView textureView = c20Var.c0;
                        if (textureView != null) {
                            if (Build.VERSION.SDK_INT >= 31) {
                                textureView.setRenderEffect(null);
                            }
                            c20Var.c0.setClipBounds(null);
                            c20Var.c0.setVisibility(8);
                        }
                        w10 w10Var = c20Var.m0;
                        if (w10Var != null) {
                            w10Var.h = 0;
                            w10Var.i = 0;
                            w10Var.invalidate();
                            c20Var.m0.a(bitmapD);
                        }
                        c20Var.T();
                        c20Var.M(i3, i4);
                        c20Var.f(i2, z);
                        c20Var.z = true;
                        c20Var.setVisibility(0);
                        c20Var.setAlpha(0.0f);
                        c20Var.setScaleX(0.95f);
                        c20Var.setScaleY(0.95f);
                        c20Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(ad0.a(340L)).setInterpolator(ad0.g).withEndAction(new k10(c20Var, 0)).start();
                        c20Var.B();
                        c20Var.E();
                        c20Var.R();
                        c20Var.W();
                        boolean z2 = c20Var.B;
                        ExecutorService executorService = c20Var.f;
                        if (z2) {
                            final long j = jR;
                            executorService.execute(new Runnable() { // from class: e10
                                /* JADX WARN: Code duplicated, block: B:106:0x0195  */
                                /* JADX WARN: Code duplicated, block: B:110:0x019e A[Catch: all -> 0x019c, TryCatch #14 {all -> 0x019c, blocks: (B:107:0x0197, B:112:0x01a7, B:110:0x019e), top: B:150:0x0197 }] */
                                /* JADX WARN: Code duplicated, block: B:112:0x01a7 A[Catch: all -> 0x019c, TRY_LEAVE, TryCatch #14 {all -> 0x019c, blocks: (B:107:0x0197, B:112:0x01a7, B:110:0x019e), top: B:150:0x0197 }] */
                                /* JADX WARN: Code duplicated, block: B:114:0x01bc  */
                                /* JADX WARN: Code duplicated, block: B:20:0x0051  */
                                /* JADX WARN: Code duplicated, block: B:73:0x0102 A[Catch: all -> 0x01cf, TryCatch #8 {all -> 0x01cf, blocks: (B:23:0x0058, B:73:0x0102, B:75:0x0107, B:77:0x010d, B:80:0x0117, B:119:0x01cb, B:120:0x01ce, B:69:0x00fc, B:68:0x00f9, B:64:0x00f3, B:26:0x0066, B:31:0x0074, B:45:0x00d2, B:62:0x00f0, B:61:0x00ed), top: B:141:0x0058, inners: #10, #11 }] */
                                /* JADX WARN: Code duplicated, block: B:83:0x012b A[Catch: all -> 0x0130, TryCatch #9 {all -> 0x0130, blocks: (B:81:0x011c, B:83:0x012b, B:87:0x0136, B:89:0x0144, B:91:0x014a, B:93:0x0156, B:90:0x0146), top: B:142:0x011c }] */
                                /* JADX WARN: Code duplicated, block: B:86:0x0134  */
                                /* JADX WARN: Code duplicated, block: B:89:0x0144 A[Catch: all -> 0x0130, TryCatch #9 {all -> 0x0130, blocks: (B:81:0x011c, B:83:0x012b, B:87:0x0136, B:89:0x0144, B:91:0x014a, B:93:0x0156, B:90:0x0146), top: B:142:0x011c }] */
                                /* JADX WARN: Code duplicated, block: B:90:0x0146 A[Catch: all -> 0x0130, TryCatch #9 {all -> 0x0130, blocks: (B:81:0x011c, B:83:0x012b, B:87:0x0136, B:89:0x0144, B:91:0x014a, B:93:0x0156, B:90:0x0146), top: B:142:0x011c }] */
                                @Override // java.lang.Runnable
                                public final void run() throws IOException {
                                    long j2;
                                    int i6;
                                    File file;
                                    final File file2;
                                    MediaMetadataRetriever mediaMetadataRetriever;
                                    MediaMetadataRetriever mediaMetadataRetriever2;
                                    String strExtractMetadata;
                                    long j3;
                                    final long jMax;
                                    long j4;
                                    Handler handler;
                                    MediaMetadataRetriever mediaMetadataRetriever3;
                                    int i7;
                                    long jMax2;
                                    Bitmap frameAtTime;
                                    Uri uri2 = uri;
                                    final int i8 = i5;
                                    final c20 c20Var2 = c20Var;
                                    GalleryActivity galleryActivity6 = c20Var2.d;
                                    int i9 = 65536;
                                    try {
                                        InputStream inputStreamOpenInputStream = galleryActivity6.getContentResolver().openInputStream(uri2);
                                        if (inputStreamOpenInputStream != null) {
                                            try {
                                                byte[] bArr = new byte[65536];
                                                int i10 = inputStreamOpenInputStream.read(bArr);
                                                if (i10 > 0) {
                                                    Matcher matcher = Pattern.compile("PresentationTimestampUs=\"(\\d+)\"").matcher(new String(bArr, 0, i10, StandardCharsets.ISO_8859_1));
                                                    if (matcher.find()) {
                                                        j2 = Long.parseLong(matcher.group(1));
                                                    } else {
                                                        j2 = 0;
                                                    }
                                                } else {
                                                    j2 = 0;
                                                }
                                            } catch (Throwable th) {
                                                try {
                                                    inputStreamOpenInputStream.close();
                                                    throw th;
                                                } catch (Throwable th2) {
                                                    th.addSuppressed(th2);
                                                    throw th;
                                                }
                                            }
                                        } else {
                                            j2 = 0;
                                        }
                                        if (inputStreamOpenInputStream != null) {
                                            try {
                                                inputStreamOpenInputStream.close();
                                            } catch (Throwable unused2) {
                                            }
                                        }
                                    } catch (Throwable unused3) {
                                        j2 = 0;
                                    }
                                    try {
                                        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = galleryActivity6.getContentResolver().openFileDescriptor(uri2, "r");
                                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                                            try {
                                                long statSize = parcelFileDescriptorOpenFileDescriptor.getStatSize();
                                                long j5 = j;
                                                if (statSize <= j5 || j5 <= 1024) {
                                                    i6 = 0;
                                                } else {
                                                    file = new File(galleryActivity6.getCacheDir(), "live_edit_" + System.currentTimeMillis() + ".mp4");
                                                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                                                    try {
                                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                        try {
                                                            fileInputStream.getChannel().position(statSize - j5);
                                                            byte[] bArr2 = new byte[65536];
                                                            while (true) {
                                                                if (j5 <= 0) {
                                                                    i6 = 0;
                                                                    break;
                                                                }
                                                                i6 = 0;
                                                                int i11 = fileInputStream.read(bArr2, 0, (int) Math.min(i9, j5));
                                                                if (i11 <= 0) {
                                                                    break;
                                                                }
                                                                fileOutputStream.write(bArr2, 0, i11);
                                                                j5 -= (long) i11;
                                                                bArr2 = bArr2;
                                                                i9 = 65536;
                                                                try {
                                                                    fileInputStream.close();
                                                                    throw th;
                                                                } catch (Throwable th3) {
                                                                    th.addSuppressed(th3);
                                                                    throw th;
                                                                }
                                                            }
                                                            fileOutputStream.close();
                                                            fileInputStream.close();
                                                        } catch (Throwable th4) {
                                                            try {
                                                                fileOutputStream.close();
                                                                throw th4;
                                                            } catch (Throwable th5) {
                                                                th4.addSuppressed(th5);
                                                                throw th4;
                                                            }
                                                        }
                                                    } catch (Throwable th6) {
                                                        fileInputStream.close();
                                                        throw th6;
                                                    }
                                                }
                                                file2 = file;
                                                if (parcelFileDescriptorOpenFileDescriptor != null) {
                                                    parcelFileDescriptorOpenFileDescriptor.close();
                                                }
                                                if (file2 == null && file2.exists() && file2.length() >= 1024) {
                                                    mediaMetadataRetriever = new MediaMetadataRetriever();
                                                    try {
                                                        mediaMetadataRetriever.setDataSource(file2.getAbsolutePath());
                                                        strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                                                        if (strExtractMetadata != null) {
                                                            j3 = Long.parseLong(strExtractMetadata);
                                                        } else {
                                                            j3 = 0;
                                                        }
                                                        jMax = Math.max(400L, j3);
                                                        if (j2 > 0) {
                                                            j4 = j2 / 1000;
                                                        } else {
                                                            j4 = jMax / 2;
                                                        }
                                                        final long jMax3 = Math.max(0L, Math.min(jMax, j4));
                                                        handler = c20Var2.g;
                                                        mediaMetadataRetriever3 = mediaMetadataRetriever;
                                                        int i12 = i6;
                                                        try {
                                                            handler.post(new Runnable() { // from class: m10
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    c20 c20Var3 = c20Var2;
                                                                    boolean z3 = c20Var3.z;
                                                                    File file3 = file2;
                                                                    if (z3 && c20Var3.B) {
                                                                        if (i8 == c20Var3.b0) {
                                                                            c20Var3.G = file3;
                                                                            long j6 = jMax;
                                                                            c20Var3.D = j6;
                                                                            long j7 = jMax3;
                                                                            c20Var3.E = j7;
                                                                            c20Var3.F = j7;
                                                                            v10 v10Var = c20Var3.p;
                                                                            v10Var.s = 0L;
                                                                            v10Var.t = j6;
                                                                            v10Var.v = j7;
                                                                            y10 y10Var2 = c20Var3.f1;
                                                                            if (y10Var2 != null) {
                                                                                y10Var2.c(j6);
                                                                                c20Var3.f1.e(0L, j6);
                                                                                c20Var3.f1.d(j7);
                                                                            }
                                                                            c20Var3.R();
                                                                            return;
                                                                        }
                                                                    }
                                                                    try {
                                                                        if (file3.exists()) {
                                                                            file3.delete();
                                                                        }
                                                                    } catch (Exception unused4) {
                                                                    }
                                                                }
                                                            });
                                                            i7 = i12;
                                                            while (i7 < 12 && c20Var2.z && i8 == c20Var2.b0) {
                                                                jMax2 = Math.max(0L, ((jMax * 1000) * ((long) i7)) / ((long) Math.max(1, 11)));
                                                                if (Build.VERSION.SDK_INT >= 27) {
                                                                    mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                                    try {
                                                                        frameAtTime = mediaMetadataRetriever2.getScaledFrameAtTime(jMax2, 2, 140, 140);
                                                                    } catch (Throwable th7) {
                                                                        th = th7;
                                                                        try {
                                                                            mediaMetadataRetriever2.release();
                                                                        } catch (Exception unused4) {
                                                                        }
                                                                        throw th;
                                                                    }
                                                                } else {
                                                                    mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                                    frameAtTime = mediaMetadataRetriever2.getFrameAtTime(jMax2, 2);
                                                                }
                                                                if (frameAtTime != null) {
                                                                    handler.post(new i10(c20Var2, i8, i7, frameAtTime, 2));
                                                                }
                                                                i7++;
                                                                mediaMetadataRetriever3 = mediaMetadataRetriever2;
                                                            }
                                                            mediaMetadataRetriever3.release();
                                                        } catch (Throwable th8) {
                                                            th = th8;
                                                            mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                        }
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                        mediaMetadataRetriever2 = mediaMetadataRetriever;
                                                    }
                                                }
                                                return;
                                            } catch (Throwable th10) {
                                                try {
                                                    parcelFileDescriptorOpenFileDescriptor.close();
                                                    throw th10;
                                                } catch (Throwable th11) {
                                                    th10.addSuppressed(th11);
                                                    throw th10;
                                                }
                                            }
                                        }
                                        i6 = 0;
                                        file = null;
                                        file2 = file;
                                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                                            parcelFileDescriptorOpenFileDescriptor.close();
                                        }
                                        if (file2 == null) {
                                            return;
                                        }
                                        mediaMetadataRetriever = new MediaMetadataRetriever();
                                        mediaMetadataRetriever.setDataSource(file2.getAbsolutePath());
                                        strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                                        if (strExtractMetadata != null) {
                                            j3 = Long.parseLong(strExtractMetadata);
                                        } else {
                                            j3 = 0;
                                        }
                                        jMax = Math.max(400L, j3);
                                        if (j2 > 0) {
                                            j4 = j2 / 1000;
                                        } else {
                                            j4 = jMax / 2;
                                        }
                                        final long jMax4 = Math.max(0L, Math.min(jMax, j4));
                                        handler = c20Var2.g;
                                        mediaMetadataRetriever3 = mediaMetadataRetriever;
                                        int i13 = i6;
                                        handler.post(new Runnable() { // from class: m10
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                c20 c20Var3 = c20Var2;
                                                boolean z3 = c20Var3.z;
                                                File file3 = file2;
                                                if (z3 && c20Var3.B) {
                                                    if (i8 == c20Var3.b0) {
                                                        c20Var3.G = file3;
                                                        long j6 = jMax;
                                                        c20Var3.D = j6;
                                                        long j7 = jMax4;
                                                        c20Var3.E = j7;
                                                        c20Var3.F = j7;
                                                        v10 v10Var = c20Var3.p;
                                                        v10Var.s = 0L;
                                                        v10Var.t = j6;
                                                        v10Var.v = j7;
                                                        y10 y10Var2 = c20Var3.f1;
                                                        if (y10Var2 != null) {
                                                            y10Var2.c(j6);
                                                            c20Var3.f1.e(0L, j6);
                                                            c20Var3.f1.d(j7);
                                                        }
                                                        c20Var3.R();
                                                        return;
                                                    }
                                                }
                                                try {
                                                    if (file3.exists()) {
                                                        file3.delete();
                                                    }
                                                } catch (Exception unused5) {
                                                }
                                            }
                                        });
                                        i7 = i13;
                                        while (i7 < 12) {
                                            jMax2 = Math.max(0L, ((jMax * 1000) * ((long) i7)) / ((long) Math.max(1, 11)));
                                            if (Build.VERSION.SDK_INT >= 27) {
                                                mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                frameAtTime = mediaMetadataRetriever2.getScaledFrameAtTime(jMax2, 2, 140, 140);
                                            } else {
                                                mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                frameAtTime = mediaMetadataRetriever2.getFrameAtTime(jMax2, 2);
                                            }
                                            if (frameAtTime != null) {
                                                handler.post(new i10(c20Var2, i8, i7, frameAtTime, 2));
                                            }
                                            i7++;
                                            mediaMetadataRetriever3 = mediaMetadataRetriever2;
                                        }
                                        mediaMetadataRetriever3.release();
                                    } catch (Throwable unused5) {
                                    }
                                }
                            });
                        }
                        c20Var.M = wg1.p();
                        c20Var.N = "";
                        c20Var.O = "";
                        c20Var.P = wg1.n();
                        c20Var.Q = wg1.m();
                        if (uri != null) {
                            executorService.execute(new z00(c20Var, uri, i5, 1));
                        }
                        c20Var.g.postDelayed(new k10(c20Var, 0), 80L);
                        if (bitmapD == null || bitmapD.getWidth() < 1200) {
                            galleryActivity5.f.execute(new cy(galleryActivity5, h00VarO2, 3));
                        }
                    } else {
                        galleryActivity5.d0();
                        c20 c20Var2 = galleryActivity5.n2;
                        Uri uri2 = h00VarO2.a;
                        String str2 = h00VarO2.c;
                        boolean z3 = galleryActivity5.z;
                        int i6 = galleryActivity5.k;
                        int i7 = galleryActivity5.F;
                        int i8 = galleryActivity5.G;
                        c20Var2.F();
                        c20Var2.n();
                        int i9 = c20Var2.b0 + 1;
                        c20Var2.b0 = i9;
                        c20Var2.A = true;
                        c20Var2.B = false;
                        c20Var2.C = 0L;
                        c20Var2.R = 0L;
                        int width = (bitmapD == null || bitmapD.isRecycled()) ? 0 : bitmapD.getWidth();
                        int height = (bitmapD == null || bitmapD.isRecycled()) ? 0 : bitmapD.getHeight();
                        c20Var2.S = width;
                        c20Var2.T = height;
                        c20Var2.U = 0;
                        c20Var2.V = width;
                        c20Var2.W = height;
                        c20Var2.a0 = 0;
                        c20Var2.j0 = false;
                        c20Var2.m = uri2;
                        c20Var2.n = str2;
                        c20Var2.o = null;
                        c20Var2.p = new v10();
                        wq wqVar2 = c20Var2.q;
                        wqVar2.b.clear();
                        wqVar2.c.clear();
                        wqVar2.a();
                        c20Var2.r.clear();
                        c20Var2.s = 3;
                        c20Var2.t = 0;
                        c20Var2.u = 0;
                        c20Var2.w = false;
                        c20Var2.v = false;
                        c20Var2.y = false;
                        FrameLayout frameLayout3 = c20Var2.o1;
                        if (frameLayout3 != null) {
                            frameLayout3.setVisibility(8);
                        }
                        w10 w10Var2 = c20Var2.m0;
                        if (w10Var2 != null) {
                            w10Var2.a(null);
                            c20Var2.m0.b(bitmapD, false);
                            w10 w10Var3 = c20Var2.m0;
                            w10Var3.h = width;
                            w10Var3.i = height;
                            w10Var3.invalidate();
                        }
                        TextView textView = c20Var2.g1;
                        Handler handler = c20Var2.g;
                        if (textView != null) {
                            handler.removeCallbacks(c20Var2.s1);
                            c20Var2.g1.setVisibility(8);
                        }
                        TextureView textureView2 = c20Var2.c0;
                        if (textureView2 != null) {
                            if (Build.VERSION.SDK_INT >= 31) {
                                textureView2.setRenderEffect(null);
                            }
                            c20Var2.c0.setClipBounds(null);
                            c20Var2.c0.setVisibility(0);
                        }
                        b20 b20Var = c20Var2.e1;
                        if (b20Var != null) {
                            b20Var.b(0L);
                        }
                        c20Var2.T();
                        c20Var2.M(i7, i8);
                        c20Var2.f(i6, z3);
                        c20Var2.z = true;
                        c20Var2.setVisibility(0);
                        c20Var2.setAlpha(0.0f);
                        c20Var2.setScaleX(0.95f);
                        c20Var2.setScaleY(0.95f);
                        c20Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(ad0.a(340L)).setInterpolator(ad0.g).withEndAction(new k10(c20Var2, 0)).start();
                        c20Var2.R();
                        c20Var2.f.execute(new z00(c20Var2, uri2, i9, i));
                        handler.postDelayed(new k10(c20Var2, 0), 80L);
                    }
                    break;
                }
                break;
            case 9:
                int[] iArr7 = GalleryActivity.f4;
                GalleryActivity galleryActivity6 = this.b;
                h00 h00VarO3 = galleryActivity6.o();
                if (h00VarO3 != null) {
                    new AlertDialog.Builder(galleryActivity6).setTitle(m20.e("Move to Trash?")).setMessage(h00VarO3.b + "\n" + m20.e("Items in Recently Deleted are permanently deleted after 7 days.")).setNegativeButton(m20.e("Batal"), (DialogInterface.OnClickListener) null).setPositiveButton(m20.e("Hapus"), new rx(galleryActivity6, h00VarO3, 0)).show();
                    break;
                }
                break;
            case 10:
                int[] iArr8 = GalleryActivity.f4;
                this.b.F0();
                break;
            case 11:
                int[] iArr9 = GalleryActivity.f4;
                this.b.F0();
                break;
            case 12:
                GalleryActivity galleryActivity7 = this.b;
                boolean z4 = galleryActivity7.a0;
                galleryActivity7.a0 = !z4;
                galleryActivity7.Y0.d.b(!z4 ? 15 : 14);
                vz vzVar = galleryActivity7.P;
                if (vzVar != null) {
                    vzVar.l = galleryActivity7.a0;
                }
                MediaPlayer mediaPlayer = galleryActivity7.O;
                if (mediaPlayer != null) {
                    try {
                        boolean z5 = galleryActivity7.a0;
                        mediaPlayer.setVolume(z5 ? 0.0f : 1.0f, z5 ? 0.0f : 1.0f);
                    } catch (Exception unused2) {
                        return;
                    }
                }
                break;
            case 13:
                GalleryActivity galleryActivity8 = this.b;
                if (galleryActivity8.I1) {
                    galleryActivity8.p0(false);
                } else if (galleryActivity8.t0) {
                    galleryActivity8.f0();
                } else if (!galleryActivity8.q.isEmpty()) {
                    galleryActivity8.n0();
                } else {
                    galleryActivity8.finish();
                }
                break;
            case 14:
                GalleryActivity galleryActivity9 = this.b;
                if (galleryActivity9.I1) {
                    galleryActivity9.p0(false);
                }
                if (!galleryActivity9.t0) {
                    galleryActivity9.n0();
                } else {
                    galleryActivity9.f0();
                }
                break;
            default:
                int[] iArr10 = GalleryActivity.f4;
                this.b.q0(false);
                break;
        }
    }
}
