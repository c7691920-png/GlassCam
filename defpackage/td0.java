package defpackage;

import android.media.AudioRecord;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.media.MediaMuxer;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import android.view.Surface;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class td0 {
    public static volatile MediaCodecInfo.VideoCapabilities[] z;
    public final int c;
    public final int d;
    public final int f;
    public final boolean g;
    public MediaFormat k;
    public MediaFormat l;
    public volatile MediaCodec t;
    public volatile MediaCodec u;
    public Surface v;
    public AudioRecord w;
    public Thread x;
    public Thread y;
    public int a = 48000;
    public int b = 1;
    public final Object h = new Object();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public long m = 0;
    public int n = 0;
    public boolean o = false;
    public long p = 0;
    public long q = 0;
    public volatile boolean r = false;
    public volatile boolean s = false;
    public final int e = Math.max(15, 30);

    public td0(int i, int i2, int i3, boolean z2) {
        this.c = Math.max(16, i & (-2));
        this.d = Math.max(16, i2 & (-2));
        this.f = Math.max(2000000, i3);
        this.g = z2;
    }

    public static boolean f(int i, int i2) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        try {
            MediaCodecInfo.VideoCapabilities[] videoCapabilitiesArr = z;
            if (videoCapabilitiesArr == null) {
                MediaCodecList mediaCodecList = new MediaCodecList(0);
                ArrayList arrayList = new ArrayList();
                for (MediaCodecInfo mediaCodecInfo : mediaCodecList.getCodecInfos()) {
                    if (mediaCodecInfo.isEncoder()) {
                        for (String str : mediaCodecInfo.getSupportedTypes()) {
                            if ("video/avc".equalsIgnoreCase(str) && (videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities()) != null) {
                                arrayList.add(videoCapabilities);
                            }
                        }
                    }
                }
                videoCapabilitiesArr = (MediaCodecInfo.VideoCapabilities[]) arrayList.toArray(new MediaCodecInfo.VideoCapabilities[0]);
                z = videoCapabilitiesArr;
            }
            for (MediaCodecInfo.VideoCapabilities videoCapabilities2 : videoCapabilitiesArr) {
                if (videoCapabilities2.isSizeSupported(i, i2)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
            return true;
        }
    }

    public static void l(MediaCodec mediaCodec) {
        if (mediaCodec == null) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("request-sync", 0);
            mediaCodec.setParameters(bundle);
        } catch (Throwable unused) {
        }
    }

    public static int[] m(ArrayList arrayList, long j, long j2, long j3, boolean z2) {
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            sd0 sd0Var = (sd0) arrayList.get(i2);
            if ((z2 ? sd0Var.c : sd0Var.b + j3) > j) {
                break;
            }
            if (sd0Var.a()) {
                i = i2;
            }
        }
        while (i < arrayList.size() && !((sd0) arrayList.get(i)).a()) {
            i++;
        }
        if (i >= arrayList.size()) {
            return null;
        }
        int i3 = i;
        while (i3 < arrayList.size()) {
            sd0 sd0Var2 = (sd0) arrayList.get(i3);
            if ((z2 ? sd0Var2.c : sd0Var2.b + j3) > j2) {
                break;
            }
            i3++;
        }
        if (i3 - i < 2) {
            return null;
        }
        return new int[]{i, i3};
    }

    public static boolean p(File file) {
        boolean z2 = false;
        if (!file.exists() || file.length() < 2048) {
            Log.w("LivePreRoll", "verify: file missing/too small");
            return false;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(17);
                String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(9);
                long j = strExtractMetadata2 != null ? Long.parseLong(strExtractMetadata2) : 0L;
                if ("yes".equals(strExtractMetadata) && j >= 120) {
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Exception unused) {
                    }
                    return true;
                }
                Log.w("LivePreRoll", "verify: hasVideo=" + strExtractMetadata + " durMs=" + j);
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception unused2) {
                }
                return false;
            } catch (Exception e) {
                Log.w("LivePreRoll", "verify retriever busy, checking MP4 header", e);
                if (file.length() >= 8192) {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            byte[] bArr = new byte[12];
                            boolean z3 = fileInputStream.read(bArr) >= 8 && bArr[4] == 102 && bArr[5] == 116 && bArr[6] == 121 && bArr[7] == 112;
                            fileInputStream.close();
                            z2 = z3;
                        } catch (Throwable th) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Exception unused3) {
                    }
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception unused4) {
                }
                return z2;
            }
        } catch (Throwable th3) {
            try {
                mediaMetadataRetriever.release();
            } catch (Exception unused5) {
            }
            throw th3;
        }
    }

    public final MediaFormat a(int i) {
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", this.c, this.d);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger("bitrate", this.f);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", this.e);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
        try {
            if (i != 0) {
                if (i == 1) {
                    mediaFormatCreateVideoFormat.setInteger("max-bframes", 0);
                }
                return mediaFormatCreateVideoFormat;
            }
            mediaFormatCreateVideoFormat.setInteger("profile", 1);
            mediaFormatCreateVideoFormat.setInteger("level", 4096);
            mediaFormatCreateVideoFormat.setInteger("max-bframes", 0);
        } catch (Throwable unused) {
        }
        return mediaFormatCreateVideoFormat;
    }

    public final void b(MediaCodec mediaCodec, MediaCodec.BufferInfo bufferInfo, long j) {
        int i;
        while (true) {
            int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -2) {
                synchronized (this.h) {
                    this.l = mediaCodec.getOutputFormat();
                }
            } else {
                if (iDequeueOutputBuffer < 0) {
                    return;
                }
                try {
                    ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(iDequeueOutputBuffer);
                    if (outputBuffer != null && (i = bufferInfo.size) > 0 && (bufferInfo.flags & 2) == 0) {
                        byte[] bArr = new byte[i];
                        outputBuffer.position(bufferInfo.offset);
                        outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                        outputBuffer.get(bArr);
                        long jNanoTime = System.nanoTime() / 1000;
                        synchronized (this.h) {
                            try {
                                this.j.add(new sd0(bArr, bufferInfo.presentationTimeUs, jNanoTime, bufferInfo.flags));
                                if (this.o && j - this.p >= 14000000) {
                                    this.o = false;
                                }
                                if (!this.o) {
                                    long j2 = j - 5800000;
                                    int i2 = 0;
                                    while (i2 < this.j.size() && ((sd0) this.j.get(i2)).c < j2) {
                                        i2++;
                                    }
                                    if (i2 > 0) {
                                        this.j.subList(0, i2).clear();
                                    }
                                }
                                if (this.j.size() > 900) {
                                    ArrayList arrayList = this.j;
                                    arrayList.subList(0, arrayList.size() - 900).clear();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    try {
                        mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    } catch (Exception unused) {
                    }
                } catch (Throwable th2) {
                    try {
                        mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    } catch (Exception unused2) {
                    }
                    throw th2;
                }
            }
        }
    }

    public final long c(File file, long j, long j2, int i, ao aoVar) {
        MediaFormat outputFormat;
        boolean z2;
        boolean z3;
        int iMax = Math.max(8000, this.a);
        synchronized (this.h) {
            try {
                if (this.s) {
                    try {
                        aoVar.run();
                    } catch (Throwable unused) {
                    }
                    return -1L;
                }
                ArrayList arrayList = new ArrayList(this.i);
                ArrayList arrayList2 = new ArrayList(this.j);
                MediaFormat mediaFormat = this.k;
                MediaFormat mediaFormat2 = this.l;
                MediaCodec mediaCodec = this.t;
                long j3 = this.m;
                long j4 = this.q;
                this.o = false;
                try {
                    aoVar.run();
                } catch (Throwable unused2) {
                }
                if (mediaFormat != null || mediaCodec == null) {
                    outputFormat = mediaFormat;
                } else {
                    try {
                        outputFormat = mediaCodec.getOutputFormat();
                    } catch (Exception unused3) {
                        outputFormat = mediaFormat;
                    }
                }
                if (arrayList.isEmpty() || outputFormat == null) {
                    StringBuilder sb = new StringBuilder("finish: no video yet (samples=");
                    sb.append(arrayList.size());
                    sb.append(", format=");
                    sb.append(outputFormat != null);
                    sb.append(")");
                    Log.w("LivePreRoll", sb.toString());
                    return -1L;
                }
                long j5 = j4 - (j * 1000);
                long j6 = (1000 * j2) + j4;
                int[] iArrM = m(arrayList, j5, j6, j3, false);
                if (iArrM == null) {
                    iArrM = m(arrayList, j5, j6, 0L, true);
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (iArrM == null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            i2 = -1;
                            break;
                        }
                        if (((sd0) arrayList.get(i2)).a()) {
                            break;
                        }
                        i2++;
                    }
                    if (i2 < 0 || arrayList.size() - i2 < 2) {
                        Log.w("LivePreRoll", "finish: no usable key-frame window (samples=" + arrayList.size() + ")");
                        return -1L;
                    }
                    z3 = true;
                    iArrM = new int[]{i2, arrayList.size()};
                } else {
                    z3 = z2;
                }
                int i3 = iArrM[0];
                int i4 = iArrM[1];
                sd0 sd0Var = (sd0) arrayList.get(i3);
                long j7 = z3 ? sd0Var.c : sd0Var.b + j3;
                sd0 sd0Var2 = (sd0) arrayList.get(i4 - 1);
                long j8 = z3 ? sd0Var2.c : sd0Var2.b + j3;
                long jMax = Math.max(j6, j8);
                long jMax2 = Math.max(0L, Math.min(Math.max(0L, j8 - j7), j4 - j7));
                if (mediaFormat2 != null && arrayList2.size() >= 2) {
                    if (g(file, arrayList, arrayList2, outputFormat, mediaFormat2, i3, i4, j7, j3, jMax, z3, iMax, i) && p(file)) {
                        return jMax2;
                    }
                    Log.w("LivePreRoll", "finish: clip with audio failed validation, retrying video-only");
                }
                if (g(file, arrayList, null, outputFormat, null, i3, i4, j7, j3, jMax, z3, iMax, i) && p(file)) {
                    return jMax2;
                }
                Log.w("LivePreRoll", "finish: clip failed validation");
                file.delete();
                return -1L;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int d() {
        return this.d;
    }

    public final int e() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01e0 A[Catch: all -> 0x01c0, Exception -> 0x01c6, TryCatch #22 {Exception -> 0x01c6, all -> 0x01c0, blocks: (B:99:0x01ae, B:114:0x01e0, B:118:0x01ff, B:117:0x01f9), top: B:188:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:116:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:117:0x01f9 A[Catch: all -> 0x01c0, Exception -> 0x01c6, TryCatch #22 {Exception -> 0x01c6, all -> 0x01c0, blocks: (B:99:0x01ae, B:114:0x01e0, B:118:0x01ff, B:117:0x01f9), top: B:188:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0255  */
    /* JADX WARN: Code duplicated, block: B:144:0x0258  */
    /* JADX WARN: Code duplicated, block: B:147:0x026a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:155:0x0278 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x026c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x027a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x0126 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:67:0x011b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x011d A[Catch: all -> 0x00dc, Exception -> 0x00e1, TRY_ENTER, TRY_LEAVE, TryCatch #23 {Exception -> 0x00e1, all -> 0x00dc, blocks: (B:42:0x00cb, B:45:0x00d3, B:59:0x010a, B:62:0x0111, B:68:0x011d, B:52:0x00e6), top: B:186:0x00cb }] */
    /* JADX WARN: Code duplicated, block: B:82:0x014b  */
    /* JADX WARN: Code duplicated, block: B:87:0x015f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0168  */
    /* JADX WARN: Code duplicated, block: B:93:0x0176  */
    /* JADX WARN: Code duplicated, block: B:94:0x017d A[Catch: all -> 0x01d4, Exception -> 0x01da, TryCatch #26 {Exception -> 0x01da, all -> 0x01d4, blocks: (B:91:0x016a, B:95:0x0192, B:94:0x017d), top: B:180:0x016a }] */
    public final boolean g(File file, ArrayList arrayList, ArrayList arrayList2, MediaFormat mediaFormat, MediaFormat mediaFormat2, int i, int i2, long j, long j2, long j3, boolean z2, int i3, int i4) throws Throwable {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        long j4;
        long jMax;
        int i5;
        long j5;
        long j6;
        int i6;
        MediaMuxer mediaMuxer;
        long jMax2;
        long jMax3;
        MediaCodec.BufferInfo bufferInfo;
        int i7;
        MediaMuxer mediaMuxer2;
        long jMax4;
        long j7;
        MediaMuxer mediaMuxer3 = null;
        boolean z7 = false;
        try {
            file.delete();
            MediaMuxer mediaMuxer4 = new MediaMuxer(file.getAbsolutePath(), 0);
            try {
                mediaMuxer4.setOrientationHint(((i4 % 360) + 360) % 360);
                int iAddTrack = mediaMuxer4.addTrack(mediaFormat);
                ArrayList arrayList3 = new ArrayList();
                int iAddTrack2 = -1;
                if (arrayList2 == null || mediaFormat2 == null) {
                    z6 = false;
                } else {
                    try {
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            sd0 sd0Var = (sd0) it.next();
                            long j8 = sd0Var.b;
                            if (j8 >= j - 25000 && j8 <= j3 + 25000) {
                                arrayList3.add(sd0Var);
                            }
                        }
                        if (arrayList3.size() < 2) {
                            arrayList3.clear();
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                sd0 sd0Var2 = (sd0) it2.next();
                                long j9 = sd0Var2.c;
                                if (j9 >= j - 25000 && j9 <= j3 + 25000) {
                                    arrayList3.add(sd0Var2);
                                }
                            }
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (arrayList3.size() >= 2) {
                            iAddTrack2 = mediaMuxer4.addTrack(mediaFormat2);
                        }
                    } catch (Exception e) {
                        e = e;
                        mediaMuxer3 = mediaMuxer4;
                        z4 = true;
                        try {
                            StringBuilder sb = new StringBuilder();
                            sb.append("mux failed (audio=");
                            if (mediaFormat2 != null) {
                                z5 = z4;
                            } else {
                                z5 = false;
                            }
                            sb.append(z5);
                            sb.append(")");
                            Log.w("LivePreRoll", sb.toString(), e);
                            if (mediaMuxer3 == null) {
                                return false;
                            }
                            if (z7) {
                                try {
                                    mediaMuxer3.stop();
                                } catch (Exception unused) {
                                }
                            }
                            try {
                                mediaMuxer3.release();
                                return false;
                            } catch (Exception unused2) {
                                return false;
                            }
                        } catch (Throwable th) {
                            th = th;
                            z3 = z7;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z3 = false;
                        mediaMuxer3 = mediaMuxer4;
                    }
                }
                mediaMuxer4.start();
                try {
                    MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                    long jMax5 = 1000000 / ((long) Math.max(15, this.e));
                    long jMax6 = 1024000000 / ((long) Math.max(8000, i3));
                    int i8 = iAddTrack;
                    long jMax7 = Math.max(0L, j3 - j);
                    if (iAddTrack2 < 0) {
                        j4 = 0;
                        jMax = Math.max(0L, Math.min(jMax7, j4));
                        i5 = 0;
                        j5 = -1;
                        j6 = -1;
                        i6 = i;
                        while (true) {
                            if (i6 >= i2) {
                                break;
                            }
                            if (i6 < i2) {
                                if (z2) {
                                    j7 = ((sd0) arrayList.get(i6)).c;
                                } else {
                                    j7 = ((sd0) arrayList.get(i6)).b + j2;
                                }
                                mediaMuxer = mediaMuxer4;
                                jMax2 = Math.max(0L, j7 - j);
                            } else {
                                mediaMuxer = mediaMuxer4;
                                jMax2 = Long.MAX_VALUE;
                            }
                            if (iAddTrack2 >= 0) {
                                jMax3 = Long.MAX_VALUE;
                            } else {
                                jMax3 = Long.MAX_VALUE;
                            }
                            if (jMax2 <= jMax3) {
                                int i9 = i6 + 1;
                                sd0 sd0Var3 = (sd0) arrayList.get(i6);
                                if (j5 < 0) {
                                    jMax4 = 0;
                                } else {
                                    jMax4 = Math.max(jMax2, j5 + Math.min(4000L, jMax5 / 2));
                                }
                                z4 = true;
                                int i10 = i5;
                                MediaCodec.BufferInfo bufferInfo3 = bufferInfo2;
                                bufferInfo2.set(0, sd0Var3.a.length, jMax4, sd0Var3.d & 1);
                                int i11 = i8;
                                mediaMuxer2 = mediaMuxer;
                                mediaMuxer2.writeSampleData(i11, ByteBuffer.wrap(sd0Var3.a), bufferInfo3);
                                j5 = jMax4;
                                i5 = i10;
                                bufferInfo = bufferInfo3;
                                mediaMuxer3 = mediaMuxer2;
                                jMax3 = j6;
                                i6 = i9;
                                i7 = i11;
                                bufferInfo2 = bufferInfo;
                                i8 = i7;
                                j6 = jMax3;
                                mediaMuxer4 = mediaMuxer3;
                                jMax = jMax;
                            } else {
                                int i12 = i8;
                                jMax = jMax;
                                int i13 = i5;
                                bufferInfo = bufferInfo2;
                                MediaMuxer mediaMuxer5 = mediaMuxer;
                                z4 = true;
                                int i14 = i13 + 1;
                                sd0 sd0Var4 = (sd0) arrayList3.get(i13);
                                if (j6 < 0) {
                                    jMax3 = Math.max(jMax3, j6 + jMax6);
                                }
                                i7 = i12;
                                mediaMuxer3 = mediaMuxer5;
                                bufferInfo.set(0, sd0Var4.a.length, jMax3, 0);
                                mediaMuxer3.writeSampleData(iAddTrack2, ByteBuffer.wrap(sd0Var4.a), bufferInfo);
                                i5 = i14;
                                bufferInfo2 = bufferInfo;
                                i8 = i7;
                                j6 = jMax3;
                                mediaMuxer4 = mediaMuxer3;
                                jMax = jMax;
                            }
                        }
                        mediaMuxer4.stop();
                        mediaMuxer4.release();
                        return true;
                    }
                    try {
                        if (arrayList3.isEmpty()) {
                            j4 = 0;
                        } else {
                            j4 = (z6 ? ((sd0) arrayList3.get(0)).c : ((sd0) arrayList3.get(0)).b) - j;
                        }
                        jMax = Math.max(0L, Math.min(jMax7, j4));
                        i5 = 0;
                        j5 = -1;
                        j6 = -1;
                        i6 = i;
                        while (true) {
                            if (i6 >= i2 && (iAddTrack2 < 0 || i5 >= arrayList3.size())) {
                                break;
                            }
                            if (i6 < i2) {
                                if (z2) {
                                    j7 = ((sd0) arrayList.get(i6)).c;
                                } else {
                                    try {
                                        j7 = ((sd0) arrayList.get(i6)).b + j2;
                                    } catch (Exception e2) {
                                        e = e2;
                                        mediaMuxer = mediaMuxer4;
                                        mediaMuxer3 = mediaMuxer;
                                        z7 = true;
                                        z4 = true;
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append("mux failed (audio=");
                                        if (mediaFormat2 != null) {
                                            z5 = z4;
                                        } else {
                                            z5 = false;
                                        }
                                        sb2.append(z5);
                                        sb2.append(")");
                                        Log.w("LivePreRoll", sb2.toString(), e);
                                        if (mediaMuxer3 == null) {
                                            return false;
                                        }
                                        if (z7) {
                                            mediaMuxer3.stop();
                                        }
                                        mediaMuxer3.release();
                                        return false;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        mediaMuxer = mediaMuxer4;
                                        mediaMuxer3 = mediaMuxer;
                                        z3 = true;
                                        if (mediaMuxer3 != null) {
                                            if (z3) {
                                                try {
                                                    mediaMuxer3.stop();
                                                } catch (Exception unused3) {
                                                }
                                            }
                                            try {
                                                mediaMuxer3.release();
                                            } catch (Exception unused4) {
                                            }
                                        }
                                        throw th;
                                    }
                                }
                                mediaMuxer = mediaMuxer4;
                                try {
                                    jMax2 = Math.max(0L, j7 - j);
                                } catch (Exception e3) {
                                    e = e3;
                                    mediaMuxer3 = mediaMuxer;
                                    z7 = true;
                                    z4 = true;
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append("mux failed (audio=");
                                    if (mediaFormat2 != null) {
                                        z5 = z4;
                                    } else {
                                        z5 = false;
                                    }
                                    sb3.append(z5);
                                    sb3.append(")");
                                    Log.w("LivePreRoll", sb3.toString(), e);
                                    if (mediaMuxer3 == null) {
                                        return false;
                                    }
                                    if (z7) {
                                        mediaMuxer3.stop();
                                    }
                                    mediaMuxer3.release();
                                    return false;
                                } catch (Throwable th4) {
                                    th = th4;
                                    mediaMuxer3 = mediaMuxer;
                                    z3 = true;
                                    if (mediaMuxer3 != null) {
                                        if (z3) {
                                            mediaMuxer3.stop();
                                        }
                                        mediaMuxer3.release();
                                    }
                                    throw th;
                                }
                            } else {
                                mediaMuxer = mediaMuxer4;
                                jMax2 = Long.MAX_VALUE;
                            }
                            if (iAddTrack2 >= 0 || i5 >= arrayList3.size()) {
                                jMax3 = Long.MAX_VALUE;
                            } else {
                                jMax3 = (((long) i5) * jMax6) + jMax;
                            }
                            if (jMax2 <= jMax3) {
                                int i15 = i6 + 1;
                                try {
                                    sd0 sd0Var5 = (sd0) arrayList.get(i6);
                                    if (j5 < 0) {
                                        jMax4 = 0;
                                    } else {
                                        jMax4 = Math.max(jMax2, j5 + Math.min(4000L, jMax5 / 2));
                                    }
                                    z4 = true;
                                    int i16 = i5;
                                    MediaCodec.BufferInfo bufferInfo4 = bufferInfo2;
                                    try {
                                        bufferInfo2.set(0, sd0Var5.a.length, jMax4, sd0Var5.d & 1);
                                        int i17 = i8;
                                        mediaMuxer2 = mediaMuxer;
                                        try {
                                            mediaMuxer2.writeSampleData(i17, ByteBuffer.wrap(sd0Var5.a), bufferInfo4);
                                            j5 = jMax4;
                                            i5 = i16;
                                            bufferInfo = bufferInfo4;
                                            mediaMuxer3 = mediaMuxer2;
                                            jMax3 = j6;
                                            i6 = i15;
                                            i7 = i17;
                                            bufferInfo2 = bufferInfo;
                                            i8 = i7;
                                            j6 = jMax3;
                                            mediaMuxer4 = mediaMuxer3;
                                            jMax = jMax;
                                        } catch (Exception e4) {
                                            e = e4;
                                            mediaMuxer3 = mediaMuxer2;
                                            z7 = z4;
                                            StringBuilder sb4 = new StringBuilder();
                                            sb4.append("mux failed (audio=");
                                            if (mediaFormat2 != null) {
                                                z5 = z4;
                                            } else {
                                                z5 = false;
                                            }
                                            sb4.append(z5);
                                            sb4.append(")");
                                            Log.w("LivePreRoll", sb4.toString(), e);
                                            if (mediaMuxer3 == null) {
                                                return false;
                                            }
                                            if (z7) {
                                                mediaMuxer3.stop();
                                            }
                                            mediaMuxer3.release();
                                            return false;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            mediaMuxer3 = mediaMuxer2;
                                            z3 = z4;
                                            if (mediaMuxer3 != null) {
                                                if (z3) {
                                                    mediaMuxer3.stop();
                                                }
                                                mediaMuxer3.release();
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e5) {
                                        e = e5;
                                        mediaMuxer2 = mediaMuxer;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        mediaMuxer2 = mediaMuxer;
                                    }
                                } catch (Exception e6) {
                                    e = e6;
                                    mediaMuxer2 = mediaMuxer;
                                    z4 = true;
                                } catch (Throwable th7) {
                                    th = th7;
                                    mediaMuxer2 = mediaMuxer;
                                    z4 = true;
                                }
                            } else {
                                int i18 = i8;
                                jMax = jMax;
                                int i19 = i5;
                                bufferInfo = bufferInfo2;
                                MediaMuxer mediaMuxer6 = mediaMuxer;
                                z4 = true;
                                int i110 = i19 + 1;
                                sd0 sd0Var6 = (sd0) arrayList3.get(i19);
                                if (j6 < 0) {
                                    jMax3 = Math.max(jMax3, j6 + jMax6);
                                }
                                i7 = i18;
                                mediaMuxer3 = mediaMuxer6;
                                try {
                                    bufferInfo.set(0, sd0Var6.a.length, jMax3, 0);
                                    mediaMuxer3.writeSampleData(iAddTrack2, ByteBuffer.wrap(sd0Var6.a), bufferInfo);
                                    i5 = i110;
                                    bufferInfo2 = bufferInfo;
                                    i8 = i7;
                                    j6 = jMax3;
                                    mediaMuxer4 = mediaMuxer3;
                                    jMax = jMax;
                                } catch (Exception e7) {
                                    e = e7;
                                    z7 = z4;
                                    StringBuilder sb5 = new StringBuilder();
                                    sb5.append("mux failed (audio=");
                                    if (mediaFormat2 != null) {
                                        z5 = z4;
                                    } else {
                                        z5 = false;
                                    }
                                    sb5.append(z5);
                                    sb5.append(")");
                                    Log.w("LivePreRoll", sb5.toString(), e);
                                    if (mediaMuxer3 == null) {
                                        return false;
                                    }
                                    if (z7) {
                                        mediaMuxer3.stop();
                                    }
                                    mediaMuxer3.release();
                                    return false;
                                } catch (Throwable th8) {
                                    th = th8;
                                    z3 = z4;
                                    if (mediaMuxer3 != null) {
                                        if (z3) {
                                            mediaMuxer3.stop();
                                        }
                                        mediaMuxer3.release();
                                    }
                                    throw th;
                                }
                            }
                        }
                        mediaMuxer4.stop();
                        try {
                            mediaMuxer4.release();
                            return true;
                        } catch (Exception unused5) {
                            return true;
                        }
                    } catch (Exception e8) {
                        e = e8;
                        mediaMuxer3 = mediaMuxer4;
                        z7 = true;
                        z4 = true;
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append("mux failed (audio=");
                        if (mediaFormat2 != null) {
                            z5 = z4;
                        } else {
                            z5 = false;
                        }
                        sb6.append(z5);
                        sb6.append(")");
                        Log.w("LivePreRoll", sb6.toString(), e);
                        if (mediaMuxer3 == null) {
                            return false;
                        }
                        if (z7) {
                            mediaMuxer3.stop();
                        }
                        mediaMuxer3.release();
                        return false;
                    } catch (Throwable th9) {
                        th = th9;
                        mediaMuxer3 = mediaMuxer4;
                        z3 = true;
                        if (mediaMuxer3 != null) {
                            if (z3) {
                                mediaMuxer3.stop();
                            }
                            mediaMuxer3.release();
                        }
                        throw th;
                    }
                } catch (Exception e9) {
                    e = e9;
                    mediaMuxer3 = mediaMuxer4;
                    z4 = true;
                } catch (Throwable th10) {
                    th = th10;
                    mediaMuxer3 = mediaMuxer4;
                    z4 = true;
                }
            } catch (Exception e10) {
                e = e10;
                mediaMuxer3 = mediaMuxer4;
                z4 = true;
                z7 = false;
                StringBuilder sb7 = new StringBuilder();
                sb7.append("mux failed (audio=");
                if (mediaFormat2 != null) {
                    z5 = z4;
                } else {
                    z5 = false;
                }
                sb7.append(z5);
                sb7.append(")");
                Log.w("LivePreRoll", sb7.toString(), e);
                if (mediaMuxer3 == null) {
                    return false;
                }
                if (z7) {
                    mediaMuxer3.stop();
                }
                mediaMuxer3.release();
                return false;
            } catch (Throwable th11) {
                th = th11;
                mediaMuxer3 = mediaMuxer4;
                z3 = false;
            }
        } catch (Exception e11) {
            e = e11;
        } catch (Throwable th12) {
            th = th12;
        }
        if (mediaMuxer3 != null) {
            if (z3) {
                mediaMuxer3.stop();
            }
            mediaMuxer3.release();
        }
        throw th;
    }

    public final void h(sd0 sd0Var) {
        synchronized (this.h) {
            try {
                long j = sd0Var.c;
                long j2 = sd0Var.b;
                long jMin = j - j2;
                int i = this.n;
                if (i < 20) {
                    if (i != 0) {
                        jMin = Math.min(this.m, jMin);
                    }
                    this.m = jMin;
                    this.n++;
                } else {
                    long j3 = j - (j2 + this.m);
                    if (Math.abs(j3) > 400000) {
                        this.m = jMin;
                    } else if (j3 < 0) {
                        this.m = Math.min(this.m, jMin);
                    }
                }
                this.i.add(sd0Var);
                if (sd0Var.a()) {
                    o(sd0Var.b, sd0Var.c);
                }
                if (!this.o && this.i.size() > 360) {
                    o(sd0Var.b, sd0Var.c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i() {
        MediaCodec mediaCodecCreateEncoderByType;
        Exception e = null;
        for (int i = 0; i < 3 && this.t == null; i++) {
            try {
                mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("video/avc");
                try {
                    mediaCodecCreateEncoderByType.configure(a(i), (Surface) null, (MediaCrypto) null, 1);
                    this.v = mediaCodecCreateEncoderByType.createInputSurface();
                    mediaCodecCreateEncoderByType.start();
                    this.t = mediaCodecCreateEncoderByType;
                } catch (Exception e2) {
                    e = e2;
                    Log.w("LivePreRoll", "video encoder config failed (tier " + i + ", " + this.c + "x" + this.d + ")", e);
                    Surface surface = this.v;
                    if (surface != null) {
                        try {
                            surface.release();
                        } catch (Exception unused) {
                        }
                        this.v = null;
                    }
                    if (mediaCodecCreateEncoderByType != null) {
                        try {
                            mediaCodecCreateEncoderByType.release();
                        } catch (Exception unused2) {
                        }
                    }
                }
            } catch (Exception e3) {
                e = e3;
                mediaCodecCreateEncoderByType = null;
            }
        }
        if (this.t == null) {
            if (e == null) {
                throw new IllegalStateException("no H.264 encoder");
            }
            throw e;
        }
        if (this.g) {
            try {
                n();
            } catch (Exception e4) {
                Log.w("LivePreRoll", "audio encoder unavailable, Live Photo will be silent", e4);
                k();
            }
        }
        this.r = true;
        final int i2 = 0;
        Thread thread = new Thread(new Runnable(this) { // from class: rd0
            public final /* synthetic */ td0 e;

            {
                this.e = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i3;
                int i4;
                long j;
                MediaCodec mediaCodec;
                long j2;
                long j3;
                MediaCodec mediaCodec2;
                switch (i2) {
                    case 0:
                        td0 td0Var = this.e;
                        td0Var.getClass();
                        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                        MediaCodec mediaCodec3 = td0Var.t;
                        try {
                            td0.l(mediaCodec3);
                            long jNanoTime = System.nanoTime() / 1000;
                            while (td0Var.r) {
                                long jNanoTime2 = System.nanoTime() / 1000;
                                if (jNanoTime2 - jNanoTime >= 500000) {
                                    td0.l(mediaCodec3);
                                    jNanoTime = jNanoTime2;
                                }
                                int iDequeueOutputBuffer = mediaCodec3.dequeueOutputBuffer(bufferInfo, 20000L);
                                if (iDequeueOutputBuffer == -2) {
                                    synchronized (td0Var.h) {
                                        td0Var.k = mediaCodec3.getOutputFormat();
                                    }
                                } else if (iDequeueOutputBuffer >= 0) {
                                    try {
                                        ByteBuffer outputBuffer = mediaCodec3.getOutputBuffer(iDequeueOutputBuffer);
                                        if (outputBuffer != null && (i3 = bufferInfo.size) > 0 && (bufferInfo.flags & 2) == 0) {
                                            byte[] bArr = new byte[i3];
                                            outputBuffer.position(bufferInfo.offset);
                                            outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                                            outputBuffer.get(bArr);
                                            td0Var.h(new sd0(bArr, bufferInfo.presentationTimeUs, System.nanoTime() / 1000, bufferInfo.flags));
                                        }
                                        try {
                                            mediaCodec3.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                            break;
                                        } catch (Exception unused3) {
                                        }
                                        if ((bufferInfo.flags & 4) != 0) {
                                            return;
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            mediaCodec3.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                            break;
                                        } catch (Exception unused4) {
                                        }
                                        throw th;
                                    }
                                } else {
                                    continue;
                                }
                                break;
                            }
                            return;
                        } catch (Exception unused5) {
                            return;
                        }
                    default:
                        td0 td0Var2 = this.e;
                        td0Var2.getClass();
                        try {
                            Process.setThreadPriority(-19);
                            break;
                        } catch (Exception unused6) {
                        }
                        AudioRecord audioRecord = td0Var2.w;
                        MediaCodec mediaCodec4 = td0Var2.u;
                        int iMax = Math.max(2, td0Var2.b * 2);
                        int iMax2 = Math.max(8000, td0Var2.a);
                        int i5 = iMax * 1024;
                        byte[] bArr2 = new byte[i5];
                        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                        long j4 = 0;
                        long j5 = Long.MIN_VALUE;
                        long j6 = Long.MIN_VALUE;
                        while (td0Var2.r && (i4 = audioRecord.read(bArr2, 0, i5)) >= 0) {
                            try {
                                if (i4 == 0) {
                                    j = j6;
                                } else {
                                    j = j6;
                                    long jNanoTime3 = System.nanoTime() / 1000;
                                    int i6 = i4 / iMax;
                                    if (i6 > 0) {
                                        int i7 = i5;
                                        byte[] bArr3 = bArr2;
                                        long j7 = ((long) i6) + j4;
                                        if (j5 == Long.MIN_VALUE) {
                                            mediaCodec = mediaCodec4;
                                            j5 = jNanoTime3 - ((j7 * 1000000) / ((long) iMax2));
                                            j2 = j7;
                                        } else {
                                            mediaCodec = mediaCodec4;
                                            j2 = j7;
                                            long j8 = jNanoTime3 - (((j7 * 1000000) / ((long) iMax2)) + j5);
                                            if (Math.abs(j8) > 250000) {
                                                j5 += j8;
                                            }
                                        }
                                        long j9 = j5;
                                        long j10 = iMax2;
                                        long j11 = j9 + ((j4 * 1000000) / j10);
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 >= i4 || !td0Var2.r) {
                                                j3 = jNanoTime3;
                                                mediaCodec2 = mediaCodec;
                                            } else {
                                                MediaCodec mediaCodec5 = mediaCodec;
                                                int iDequeueInputBuffer = mediaCodec5.dequeueInputBuffer(15000L);
                                                if (iDequeueInputBuffer < 0) {
                                                    td0Var2.b(mediaCodec5, bufferInfo2, jNanoTime3);
                                                    mediaCodec = mediaCodec5;
                                                } else {
                                                    ByteBuffer inputBuffer = mediaCodec5.getInputBuffer(iDequeueInputBuffer);
                                                    if (inputBuffer == null) {
                                                        mediaCodec5.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 0);
                                                        mediaCodec2 = mediaCodec5;
                                                        j3 = jNanoTime3;
                                                    } else {
                                                        mediaCodec = mediaCodec5;
                                                        long j12 = jNanoTime3;
                                                        inputBuffer.clear();
                                                        int iMin = Math.min(inputBuffer.remaining(), i4 - i8);
                                                        byte[] bArr4 = bArr3;
                                                        inputBuffer.put(bArr4, i8, iMin);
                                                        int i9 = i4;
                                                        AudioRecord audioRecord2 = audioRecord;
                                                        long j13 = j11 + ((((long) (i8 / iMax)) * 1000000) / j10);
                                                        j = (j == Long.MIN_VALUE || j13 > j) ? j13 : j + 1000;
                                                        mediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, iMin, j, 0);
                                                        i8 += iMin;
                                                        audioRecord = audioRecord2;
                                                        i4 = i9;
                                                        jNanoTime3 = j12;
                                                        bArr3 = bArr4;
                                                        j10 = j10;
                                                    }
                                                }
                                            }
                                        }
                                        td0Var2.b(mediaCodec2, bufferInfo2, j3);
                                        mediaCodec4 = mediaCodec2;
                                        j5 = j9;
                                        audioRecord = audioRecord;
                                        i5 = i7;
                                        j6 = j;
                                        j4 = j2;
                                        bArr2 = bArr3;
                                    }
                                }
                                j6 = j;
                            } catch (Exception unused7) {
                                return;
                            }
                        }
                        return;
                }
            }
        }, "live-pre-video");
        this.x = thread;
        thread.start();
        if (this.w == null || this.u == null) {
            return;
        }
        final int i3 = 1;
        Thread thread2 = new Thread(new Runnable(this) { // from class: rd0
            public final /* synthetic */ td0 e;

            {
                this.e = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i4;
                int i5;
                long j;
                MediaCodec mediaCodec;
                long j2;
                long j3;
                MediaCodec mediaCodec2;
                switch (i3) {
                    case 0:
                        td0 td0Var = this.e;
                        td0Var.getClass();
                        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                        MediaCodec mediaCodec3 = td0Var.t;
                        try {
                            td0.l(mediaCodec3);
                            long jNanoTime = System.nanoTime() / 1000;
                            while (td0Var.r) {
                                long jNanoTime2 = System.nanoTime() / 1000;
                                if (jNanoTime2 - jNanoTime >= 500000) {
                                    td0.l(mediaCodec3);
                                    jNanoTime = jNanoTime2;
                                }
                                int iDequeueOutputBuffer = mediaCodec3.dequeueOutputBuffer(bufferInfo, 20000L);
                                if (iDequeueOutputBuffer == -2) {
                                    synchronized (td0Var.h) {
                                        td0Var.k = mediaCodec3.getOutputFormat();
                                    }
                                } else if (iDequeueOutputBuffer >= 0) {
                                    try {
                                        ByteBuffer outputBuffer = mediaCodec3.getOutputBuffer(iDequeueOutputBuffer);
                                        if (outputBuffer != null && (i4 = bufferInfo.size) > 0 && (bufferInfo.flags & 2) == 0) {
                                            byte[] bArr = new byte[i4];
                                            outputBuffer.position(bufferInfo.offset);
                                            outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                                            outputBuffer.get(bArr);
                                            td0Var.h(new sd0(bArr, bufferInfo.presentationTimeUs, System.nanoTime() / 1000, bufferInfo.flags));
                                        }
                                        try {
                                            mediaCodec3.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                            break;
                                        } catch (Exception unused3) {
                                        }
                                        if ((bufferInfo.flags & 4) != 0) {
                                            return;
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            mediaCodec3.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                            break;
                                        } catch (Exception unused4) {
                                        }
                                        throw th;
                                    }
                                } else {
                                    continue;
                                }
                                break;
                            }
                            return;
                        } catch (Exception unused5) {
                            return;
                        }
                    default:
                        td0 td0Var2 = this.e;
                        td0Var2.getClass();
                        try {
                            Process.setThreadPriority(-19);
                            break;
                        } catch (Exception unused6) {
                        }
                        AudioRecord audioRecord = td0Var2.w;
                        MediaCodec mediaCodec4 = td0Var2.u;
                        int iMax = Math.max(2, td0Var2.b * 2);
                        int iMax2 = Math.max(8000, td0Var2.a);
                        int i6 = iMax * 1024;
                        byte[] bArr2 = new byte[i6];
                        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                        long j4 = 0;
                        long j5 = Long.MIN_VALUE;
                        long j6 = Long.MIN_VALUE;
                        while (td0Var2.r && (i5 = audioRecord.read(bArr2, 0, i6)) >= 0) {
                            try {
                                if (i5 == 0) {
                                    j = j6;
                                } else {
                                    j = j6;
                                    long jNanoTime3 = System.nanoTime() / 1000;
                                    int i7 = i5 / iMax;
                                    if (i7 > 0) {
                                        int i8 = i6;
                                        byte[] bArr3 = bArr2;
                                        long j7 = ((long) i7) + j4;
                                        if (j5 == Long.MIN_VALUE) {
                                            mediaCodec = mediaCodec4;
                                            j5 = jNanoTime3 - ((j7 * 1000000) / ((long) iMax2));
                                            j2 = j7;
                                        } else {
                                            mediaCodec = mediaCodec4;
                                            j2 = j7;
                                            long j8 = jNanoTime3 - (((j7 * 1000000) / ((long) iMax2)) + j5);
                                            if (Math.abs(j8) > 250000) {
                                                j5 += j8;
                                            }
                                        }
                                        long j9 = j5;
                                        long j10 = iMax2;
                                        long j11 = j9 + ((j4 * 1000000) / j10);
                                        int i9 = 0;
                                        while (true) {
                                            if (i9 >= i5 || !td0Var2.r) {
                                                j3 = jNanoTime3;
                                                mediaCodec2 = mediaCodec;
                                            } else {
                                                MediaCodec mediaCodec5 = mediaCodec;
                                                int iDequeueInputBuffer = mediaCodec5.dequeueInputBuffer(15000L);
                                                if (iDequeueInputBuffer < 0) {
                                                    td0Var2.b(mediaCodec5, bufferInfo2, jNanoTime3);
                                                    mediaCodec = mediaCodec5;
                                                } else {
                                                    ByteBuffer inputBuffer = mediaCodec5.getInputBuffer(iDequeueInputBuffer);
                                                    if (inputBuffer == null) {
                                                        mediaCodec5.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 0);
                                                        mediaCodec2 = mediaCodec5;
                                                        j3 = jNanoTime3;
                                                    } else {
                                                        mediaCodec = mediaCodec5;
                                                        long j12 = jNanoTime3;
                                                        inputBuffer.clear();
                                                        int iMin = Math.min(inputBuffer.remaining(), i5 - i9);
                                                        byte[] bArr4 = bArr3;
                                                        inputBuffer.put(bArr4, i9, iMin);
                                                        int i10 = i5;
                                                        AudioRecord audioRecord2 = audioRecord;
                                                        long j13 = j11 + ((((long) (i9 / iMax)) * 1000000) / j10);
                                                        j = (j == Long.MIN_VALUE || j13 > j) ? j13 : j + 1000;
                                                        mediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, iMin, j, 0);
                                                        i9 += iMin;
                                                        audioRecord = audioRecord2;
                                                        i5 = i10;
                                                        jNanoTime3 = j12;
                                                        bArr3 = bArr4;
                                                        j10 = j10;
                                                    }
                                                }
                                            }
                                        }
                                        td0Var2.b(mediaCodec2, bufferInfo2, j3);
                                        mediaCodec4 = mediaCodec2;
                                        j5 = j9;
                                        audioRecord = audioRecord;
                                        i6 = i8;
                                        j6 = j;
                                        j4 = j2;
                                        bArr2 = bArr3;
                                    }
                                }
                                j6 = j;
                            } catch (Exception unused7) {
                                return;
                            }
                        }
                        return;
                }
            }
        }, "live-pre-audio");
        this.y = thread2;
        thread2.start();
    }

    public final void j() {
        synchronized (this.h) {
            try {
                if (this.s) {
                    return;
                }
                this.s = true;
                MediaCodec mediaCodec = this.t;
                this.t = null;
                this.r = false;
                AudioRecord audioRecord = this.w;
                if (audioRecord != null) {
                    try {
                        audioRecord.stop();
                    } catch (Exception unused) {
                    }
                }
                Thread thread = this.x;
                if (thread != null) {
                    try {
                        thread.join(1000L);
                    } catch (InterruptedException unused2) {
                        Thread.currentThread().interrupt();
                    }
                }
                Thread thread2 = this.y;
                if (thread2 != null) {
                    try {
                        thread2.join(1000L);
                    } catch (InterruptedException unused3) {
                        Thread.currentThread().interrupt();
                    }
                }
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Exception unused4) {
                    }
                    try {
                        mediaCodec.release();
                    } catch (Exception unused5) {
                    }
                }
                k();
                Surface surface = this.v;
                if (surface != null) {
                    try {
                        surface.release();
                    } catch (Exception unused6) {
                    }
                    this.v = null;
                }
                synchronized (this.h) {
                    this.i.clear();
                    this.j.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k() {
        AudioRecord audioRecord = this.w;
        if (audioRecord != null) {
            try {
                audioRecord.stop();
            } catch (Exception unused) {
            }
            try {
                this.w.release();
            } catch (Exception unused2) {
            }
            this.w = null;
        }
        if (this.u != null) {
            try {
                this.u.stop();
            } catch (Exception unused3) {
            }
            try {
                this.u.release();
            } catch (Exception unused4) {
            }
            this.u = null;
        }
    }

    public final void n() {
        int i = 128000;
        int[][] iArr = {new int[]{5, 48000, 12, 2, 160000}, new int[]{5, 48000, 16, 1, 128000}, new int[]{5, 44100, 16, 1, 128000}, new int[]{1, 44100, 16, 1, 128000}};
        AudioRecord audioRecord = null;
        for (int i2 = 0; i2 < 4; i2++) {
            int[] iArr2 = iArr[i2];
            try {
                int minBufferSize = AudioRecord.getMinBufferSize(iArr2[1], iArr2[2], 2);
                if (minBufferSize > 0) {
                    AudioRecord audioRecord2 = new AudioRecord(iArr2[0], iArr2[1], iArr2[2], 2, Math.max(minBufferSize * 4, 32768));
                    if (audioRecord2.getState() == 1) {
                        try {
                            this.a = iArr2[1];
                            this.b = iArr2[3];
                            i = iArr2[4];
                            audioRecord = audioRecord2;
                            break;
                        } catch (Throwable unused) {
                            audioRecord = audioRecord2;
                        }
                    } else {
                        audioRecord2.release();
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        if (audioRecord == null) {
            throw new IllegalStateException("audio init");
        }
        this.w = audioRecord;
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", this.a, this.b);
        mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
        mediaFormatCreateAudioFormat.setInteger("bitrate", i);
        mediaFormatCreateAudioFormat.setInteger("max-input-size", 16384);
        this.u = MediaCodec.createEncoderByType("audio/mp4a-latm");
        this.u.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
        this.u.start();
        this.w.startRecording();
    }

    public final void o(long j, long j2) {
        ArrayList arrayList;
        if (this.o) {
            if (j2 - this.p < 14000000) {
                return;
            } else {
                this.o = false;
            }
        }
        long j3 = j - 2800000;
        long j4 = j2 - 3200000;
        int i = -1;
        int i2 = 0;
        while (true) {
            arrayList = this.i;
            if (i2 >= arrayList.size()) {
                break;
            }
            sd0 sd0Var = (sd0) arrayList.get(i2);
            if (sd0Var.b > j3 && sd0Var.c > j4) {
                break;
            }
            if (sd0Var.a()) {
                i = i2;
            }
            i2++;
        }
        if (i > 0) {
            arrayList.subList(0, i).clear();
            return;
        }
        if (arrayList.size() > 420) {
            int size = arrayList.size() - 360;
            for (int i3 = size; i3 < arrayList.size(); i3++) {
                if (((sd0) arrayList.get(i3)).a()) {
                    size = i3;
                    break;
                }
            }
            arrayList.subList(0, size).clear();
        }
    }
}
