package defpackage;

import android.media.AudioRecord;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.view.Surface;
import androidx.compose.material.ripple.RippleHostView;
import androidx.lifecycle.Lifecycle$Event;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x1 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ x1(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    /* JADX WARN: Code duplicated, block: B:208:0x0338 A[Catch: all -> 0x0344, TryCatch #22 {all -> 0x0344, blocks: (B:206:0x0334, B:208:0x0338, B:210:0x033c), top: B:312:0x0334 }] */
    /* JADX WARN: Code duplicated, block: B:216:0x034d A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:239:0x0391  */
    /* JADX WARN: Code duplicated, block: B:284:0x039d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:0x0359 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x03a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x0361 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:? A[RETURN, SYNTHETIC] */
    private final void a() {
        MediaCodec mediaCodecB;
        MediaExtractor mediaExtractor;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        boolean z;
        MediaExtractor mediaExtractor2;
        tz tzVar;
        Thread thread;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor2;
        long j;
        long j2;
        Runnable runnable;
        vz vzVar = (vz) this.e;
        vzVar.getClass();
        try {
            Process.setThreadPriority(-4);
        } catch (Throwable unused) {
        }
        MediaCodec mediaCodec = null;
        try {
            parcelFileDescriptorOpenFileDescriptor = vzVar.a.getContentResolver().openFileDescriptor(vzVar.b, "r");
            try {
                mediaExtractor2 = new MediaExtractor();
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        mediaExtractor2.setDataSource(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    } catch (InterruptedException unused2) {
                        z = true;
                        vzVar.i = z;
                        thread = vzVar.x;
                        if (thread != null) {
                            thread.interrupt();
                            try {
                                vzVar.x.join(150L);
                            } catch (InterruptedException unused3) {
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
                        if (mediaExtractor2 != null) {
                            try {
                                mediaExtractor2.release();
                            } catch (Exception unused6) {
                            }
                        }
                        if (parcelFileDescriptorOpenFileDescriptor == null) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        mediaCodecB = null;
                        mediaExtractor = mediaExtractor2;
                        try {
                            if (!vzVar.i) {
                                th.getMessage();
                                tzVar.b();
                            }
                        } finally {
                            vzVar.i = true;
                            Thread thread2 = vzVar.x;
                            if (thread2 != null) {
                                thread2.interrupt();
                                try {
                                    vzVar.x.join(150L);
                                } catch (InterruptedException unused7) {
                                }
                            }
                            if (mediaCodecB != null) {
                                try {
                                    mediaCodecB.stop();
                                } catch (Exception unused8) {
                                }
                                try {
                                    mediaCodecB.release();
                                } catch (Exception unused9) {
                                }
                            }
                            if (mediaExtractor != null) {
                                try {
                                    mediaExtractor.release();
                                } catch (Exception unused10) {
                                }
                            }
                            if (parcelFileDescriptorOpenFileDescriptor != null) {
                                try {
                                    parcelFileDescriptorOpenFileDescriptor.close();
                                } catch (Exception unused11) {
                                }
                            }
                        }
                    }
                } else {
                    try {
                        mediaExtractor2.setDataSource(vzVar.a, vzVar.b, (Map<String, String>) null);
                    } catch (InterruptedException unused12) {
                        z = true;
                        mediaCodec = null;
                        vzVar.i = z;
                        thread = vzVar.x;
                        if (thread != null) {
                            thread.interrupt();
                            vzVar.x.join(150L);
                        }
                        if (mediaCodec != null) {
                            mediaCodec.stop();
                            mediaCodec.release();
                        }
                        if (mediaExtractor2 != null) {
                            mediaExtractor2.release();
                        }
                        if (parcelFileDescriptorOpenFileDescriptor == null) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        mediaExtractor = mediaExtractor2;
                        mediaCodecB = null;
                        if (!vzVar.i) {
                            th.getMessage();
                            tzVar.b();
                        }
                    }
                }
                MediaFormat mediaFormat = null;
                int i = -1;
                boolean z2 = false;
                for (int i2 = 0; i2 < mediaExtractor2.getTrackCount(); i2++) {
                    MediaFormat trackFormat = mediaExtractor2.getTrackFormat(i2);
                    String string = trackFormat.getString("mime");
                    if (string != null && string.startsWith("video/") && i < 0) {
                        mediaFormat = trackFormat;
                        i = i2;
                    } else if (string != null && string.startsWith("audio/")) {
                        z2 = true;
                    }
                }
                if (i < 0 || mediaFormat == null) {
                    tz tzVar2 = vzVar.h;
                    if (tzVar2 != null) {
                        tzVar2.b();
                    }
                    vzVar.i = true;
                    Thread thread3 = vzVar.x;
                    if (thread3 != null) {
                        thread3.interrupt();
                        try {
                            vzVar.x.join(150L);
                        } catch (InterruptedException unused13) {
                        }
                    }
                    try {
                        mediaExtractor2.release();
                    } catch (Exception unused14) {
                    }
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                    }
                } else {
                    mediaExtractor2.selectTrack(i);
                    String string2 = mediaFormat.getString("mime");
                    int integer = mediaFormat.containsKey("width") ? mediaFormat.getInteger("width") : 1920;
                    int integer2 = mediaFormat.containsKey("height") ? mediaFormat.getInteger("height") : 1080;
                    int integer3 = mediaFormat.containsKey("rotation-degrees") ? mediaFormat.getInteger("rotation-degrees") : 0;
                    vzVar.q = Math.max(1L, (mediaFormat.containsKey("durationUs") ? mediaFormat.getLong("durationUs") : 1000L) / 1000);
                    Surface surface = vzVar.c;
                    if (surface == null || !surface.isValid()) {
                        tz tzVar3 = vzVar.h;
                        if (tzVar3 != null) {
                            tzVar3.b();
                        }
                        vzVar.i = true;
                        Thread thread4 = vzVar.x;
                        if (thread4 != null) {
                            thread4.interrupt();
                            try {
                                vzVar.x.join(150L);
                            } catch (InterruptedException unused15) {
                            }
                        }
                        try {
                            mediaExtractor2.release();
                        } catch (Exception unused16) {
                        }
                        if (parcelFileDescriptorOpenFileDescriptor == null) {
                        }
                    } else {
                        mediaCodecB = vz.b(string2, mediaFormat, surface);
                        try {
                            try {
                                if (mediaCodecB == null) {
                                    tz tzVar4 = vzVar.h;
                                    if (tzVar4 != null) {
                                        tzVar4.b();
                                    }
                                    vzVar.i = true;
                                    Thread thread5 = vzVar.x;
                                    if (thread5 != null) {
                                        thread5.interrupt();
                                        try {
                                            vzVar.x.join(150L);
                                        } catch (InterruptedException unused17) {
                                        }
                                    }
                                    if (mediaCodecB != null) {
                                        try {
                                            mediaCodecB.stop();
                                        } catch (Exception unused18) {
                                        }
                                        try {
                                            mediaCodecB.release();
                                        } catch (Exception unused19) {
                                        }
                                    }
                                    try {
                                        mediaExtractor2.release();
                                    } catch (Exception unused20) {
                                    }
                                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                                    }
                                } else {
                                    vzVar.m = z2;
                                    if (z2) {
                                        try {
                                            parcelFileDescriptorOpenFileDescriptor2 = vzVar.a.getContentResolver().openFileDescriptor(vzVar.b, "r");
                                        } catch (Throwable unused21) {
                                            parcelFileDescriptorOpenFileDescriptor2 = null;
                                        }
                                        Thread thread6 = new Thread(new w1(13, vzVar, parcelFileDescriptorOpenFileDescriptor2), "SmoothCamCodecAudio");
                                        vzVar.x = thread6;
                                        thread6.start();
                                    }
                                    long j3 = vzVar.e;
                                    long j4 = 0;
                                    if (j3 > 0) {
                                        mediaExtractor2.seekTo(j3 * 1000, 2);
                                        mediaCodecB.flush();
                                        vzVar.p = vzVar.e;
                                    }
                                    uz uzVar = vzVar.f;
                                    if (uzVar != null) {
                                        uzVar.a(integer, integer2, ((integer3 % 360) + 360) % 360, vzVar.q);
                                    }
                                    MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                                    long jNanoTime = 0;
                                    boolean z3 = false;
                                    boolean z4 = false;
                                    boolean z5 = false;
                                    long j5 = -1;
                                    while (!vzVar.i) {
                                        long j6 = vzVar.n;
                                        if (j6 >= j4) {
                                            j = -1;
                                            vzVar.n = -1L;
                                            mediaExtractor2.seekTo(j6, 2);
                                            mediaCodecB.flush();
                                            vzVar.k = false;
                                            z4 = vzVar.j;
                                            j5 = -1;
                                            z3 = false;
                                            z5 = false;
                                        } else {
                                            j = -1;
                                        }
                                        if ((!vzVar.j || z4) && (!z3 || vzVar.n >= 0)) {
                                            while (!z5) {
                                                int iDequeueInputBuffer = mediaCodecB.dequeueInputBuffer(0L);
                                                if (iDequeueInputBuffer < 0) {
                                                    break;
                                                }
                                                ByteBuffer inputBuffer = mediaCodecB.getInputBuffer(iDequeueInputBuffer);
                                                int sampleData = inputBuffer != null ? mediaExtractor2.readSampleData(inputBuffer, 0) : -1;
                                                if (sampleData < 0) {
                                                    mediaCodecB.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                                                    z5 = true;
                                                } else {
                                                    mediaCodecB.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, mediaExtractor2.getSampleTime(), 0);
                                                    mediaExtractor2.advance();
                                                }
                                            }
                                            int iDequeueOutputBuffer = mediaCodecB.dequeueOutputBuffer(bufferInfo, 4000L);
                                            if (iDequeueOutputBuffer >= 0) {
                                                if ((bufferInfo.flags & 4) != 0) {
                                                    z3 = true;
                                                }
                                                if (bufferInfo.size > 0) {
                                                    long j7 = bufferInfo.presentationTimeUs;
                                                    boolean z6 = z4;
                                                    vzVar.p = Math.max(0L, j7 / 1000);
                                                    boolean z7 = vzVar.c != null && vzVar.c.isValid();
                                                    if (z6) {
                                                        mediaCodecB.releaseOutputBuffer(iDequeueOutputBuffer, z7);
                                                        z6 = false;
                                                    } else {
                                                        if (j5 < 0) {
                                                            jNanoTime = System.nanoTime();
                                                            j5 = j7;
                                                        }
                                                        long jC = j7 - vzVar.c(((System.nanoTime() - jNanoTime) / 1000) + j5);
                                                        if (jC > 45000 && jC < 450000) {
                                                            Thread.sleep((jC - 30000) / 1000);
                                                            jC = j7 - vzVar.c(((System.nanoTime() - jNanoTime) / 1000) + j5);
                                                        }
                                                        if (!z7) {
                                                            mediaCodecB.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                                        } else if (jC <= 1500 || jC >= 450000) {
                                                            mediaCodecB.releaseOutputBuffer(iDequeueOutputBuffer, true);
                                                        } else {
                                                            mediaCodecB.releaseOutputBuffer(iDequeueOutputBuffer, (jC * 1000) + System.nanoTime());
                                                        }
                                                    }
                                                    z4 = z6;
                                                } else {
                                                    mediaCodecB.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                                    z4 = z4;
                                                }
                                                if (z3) {
                                                    j2 = 0;
                                                    if (vzVar.n < 0) {
                                                        z = true;
                                                        try {
                                                            vzVar.k = true;
                                                            if (!vzVar.i && (runnable = vzVar.g) != null) {
                                                                runnable.run();
                                                            }
                                                        } catch (InterruptedException unused22) {
                                                            mediaCodec = mediaCodecB;
                                                            vzVar.i = z;
                                                            thread = vzVar.x;
                                                            if (thread != null) {
                                                                thread.interrupt();
                                                                vzVar.x.join(150L);
                                                            }
                                                            if (mediaCodec != null) {
                                                                mediaCodec.stop();
                                                                mediaCodec.release();
                                                            }
                                                            if (mediaExtractor2 != null) {
                                                                mediaExtractor2.release();
                                                            }
                                                            if (parcelFileDescriptorOpenFileDescriptor == null) {
                                                            }
                                                        }
                                                    }
                                                }
                                                j4 = j2;
                                                bufferInfo = bufferInfo;
                                            } else {
                                                bufferInfo = bufferInfo;
                                            }
                                            j2 = 0;
                                            j4 = j2;
                                            bufferInfo = bufferInfo;
                                        } else {
                                            Thread.sleep(20L);
                                            j5 = j;
                                            j4 = 0;
                                        }
                                    }
                                    vzVar.i = true;
                                    Thread thread7 = vzVar.x;
                                    if (thread7 != null) {
                                        thread7.interrupt();
                                        try {
                                            vzVar.x.join(150L);
                                        } catch (InterruptedException unused23) {
                                        }
                                    }
                                    try {
                                        mediaCodecB.stop();
                                    } catch (Exception unused24) {
                                    }
                                    try {
                                        mediaCodecB.release();
                                    } catch (Exception unused25) {
                                    }
                                    try {
                                        mediaExtractor2.release();
                                    } catch (Exception unused26) {
                                    }
                                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                                    }
                                }
                            } catch (InterruptedException unused27) {
                                mediaCodec = mediaCodecB;
                                z = true;
                                vzVar.i = z;
                                thread = vzVar.x;
                                if (thread != null) {
                                    thread.interrupt();
                                    vzVar.x.join(150L);
                                }
                                if (mediaCodec != null) {
                                    mediaCodec.stop();
                                    mediaCodec.release();
                                }
                                if (mediaExtractor2 != null) {
                                    mediaExtractor2.release();
                                }
                                if (parcelFileDescriptorOpenFileDescriptor == null) {
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            mediaExtractor = mediaExtractor2;
                            if (!vzVar.i && (tzVar = vzVar.h) != null) {
                                th.getMessage();
                                tzVar.b();
                            }
                        }
                    }
                }
            } catch (InterruptedException unused28) {
                z = true;
                mediaCodec = null;
                mediaExtractor2 = null;
                vzVar.i = z;
                thread = vzVar.x;
                if (thread != null) {
                    thread.interrupt();
                    vzVar.x.join(150L);
                }
                if (mediaCodec != null) {
                    mediaCodec.stop();
                    mediaCodec.release();
                }
                if (mediaExtractor2 != null) {
                    mediaExtractor2.release();
                }
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                }
            } catch (Throwable th4) {
                th = th4;
                mediaCodecB = null;
                mediaExtractor = null;
            }
        } catch (InterruptedException unused29) {
            z = true;
            mediaCodec = null;
            parcelFileDescriptorOpenFileDescriptor = null;
        } catch (Throwable th5) {
            th = th5;
            mediaCodecB = null;
            mediaExtractor = null;
            parcelFileDescriptorOpenFileDescriptor = null;
        }
    }

    private final void b() {
        ((Runnable[]) this.e)[0].run();
    }

    private final void c() {
        int i;
        int i2;
        int[][] iArr;
        AudioRecord audioRecord;
        int i3;
        int i4;
        mu0 mu0Var = (mu0) this.e;
        mu0Var.getClass();
        try {
            Process.setThreadPriority(-16);
            while (true) {
                i4 = 2;
                if (i3 >= i) {
                    break;
                }
                int[] iArr2 = iArr[i3];
                if (!mu0Var.n) {
                    return;
                }
                try {
                    int minBufferSize = AudioRecord.getMinBufferSize(iArr2[1], iArr2[2], 2);
                    if (minBufferSize > 0) {
                        AudioRecord audioRecord2 = new AudioRecord(iArr2[0], iArr2[1], iArr2[2], 2, Math.max(minBufferSize, 4096));
                        if (audioRecord2.getState() == 1) {
                            try {
                                i2 = iArr2[1];
                                i4 = iArr2[2] == 12 ? 2 : 1;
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
                i3++;
            }
        } catch (Throwable unused3) {
        }
        i = 5;
        i2 = 44100;
        iArr = new int[][]{new int[]{5, 48000, 12}, new int[]{5, 44100, 12}, new int[]{1, 44100, 12}, new int[]{5, 44100, 16}, new int[]{1, 44100, 16}};
        audioRecord = null;
        i3 = 0;
        if (audioRecord == null) {
            return;
        }
        if (mu0Var.m != i2) {
            mu0Var.m = i2;
            for (int i5 = 0; i5 < 14; i5++) {
                mu0Var.l[i5] = Math.cos((mu0.s[i5] * 6.283185307179586d) / ((double) i2)) * 2.0d;
            }
        }
        short[] sArr = new short[1024];
        try {
            audioRecord.startRecording();
            while (mu0Var.n) {
                int i6 = audioRecord.read(sArr, 0, 1024);
                if (i6 > 0) {
                    mu0Var.b(sArr, i6, i4);
                } else if (!mu0Var.n) {
                    break;
                } else {
                    try {
                        Thread.sleep(15L);
                    } catch (InterruptedException unused4) {
                    }
                }
            }
        } catch (Throwable unused5) {
            break;
        }
        try {
            audioRecord.stop();
        } catch (Throwable unused6) {
        }
        try {
            audioRecord.release();
        } catch (Throwable unused7) {
        }
    }

    private final void d() {
        pu0 pu0Var = (pu0) this.e;
        g60.v(pu0Var, "this$0");
        int i = pu0Var.e;
        tb0 tb0Var = pu0Var.i;
        if (i == 0) {
            pu0Var.f = true;
            tb0Var.d(Lifecycle$Event.ON_PAUSE);
        }
        if (pu0Var.d == 0 && pu0Var.f) {
            tb0Var.d(Lifecycle$Event.ON_STOP);
            pu0Var.g = true;
        }
    }

    private final void e() {
        sv0 sv0Var = (sv0) this.e;
        sv0Var.U3 = 0L;
        sv0Var.V3 = Long.MIN_VALUE;
        sv0Var.W3 = Long.MIN_VALUE;
    }

    private final void f() {
        RippleHostView rippleHostView = (RippleHostView) this.e;
        oe1 oe1Var = rippleHostView.d;
        if (oe1Var != null) {
            oe1Var.setState(RippleHostView.j);
        }
        rippleHostView.g = null;
    }

    private final void g() {
        String str = (String) this.e;
        synchronized (hm.o) {
            try {
                if (hm.w) {
                    hm.j0(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x06f3 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 2022
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x1.run():void");
    }
}
