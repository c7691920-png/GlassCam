package defpackage;

import android.content.Context;
import android.media.AudioTrack;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.net.Uri;
import android.view.Surface;
import com.ellioxf.smoothcam.GalleryActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class vz {
    public final Context a;
    public final Uri b;
    public volatile Surface c;
    public final boolean d;
    public final long e;
    public final uz f;
    public final Runnable g;
    public final tz h;
    public volatile boolean l;
    public Thread w;
    public Thread x;
    public volatile boolean i = false;
    public volatile boolean j = false;
    public volatile boolean k = false;
    public volatile boolean m = false;
    public volatile long n = -1;
    public volatile long o = -1;
    public volatile long p = 0;
    public volatile long q = 1;
    public volatile long r = -1;
    public volatile long s = 0;
    public volatile int t = 48000;
    public volatile boolean u = false;
    public volatile AudioTrack v = null;

    public vz(GalleryActivity galleryActivity, Uri uri, Surface surface, boolean z, long j, uz uzVar, Runnable runnable, tz tzVar) {
        this.a = galleryActivity.getApplicationContext();
        this.b = uri;
        this.c = surface;
        this.d = z;
        this.l = z;
        this.e = Math.max(0L, j);
        this.f = uzVar;
        this.g = runnable;
        this.h = tzVar;
    }

    public static MediaCodec b(String str, MediaFormat mediaFormat, Surface surface) {
        MediaCodec mediaCodecCreateByCodecName;
        ArrayList<String> arrayList = new ArrayList();
        try {
            for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
                if (!mediaCodecInfo.isEncoder()) {
                    for (String str2 : mediaCodecInfo.getSupportedTypes()) {
                        if (str.equalsIgnoreCase(str2)) {
                            arrayList.add(mediaCodecInfo.getName());
                            break;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        int i = 0;
        while (i < 2) {
            boolean z = i == 1;
            for (String str3 : arrayList) {
                if ((str3.contains("google") || str3.contains("c2.android")) == z) {
                    try {
                        mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str3);
                        try {
                            mediaCodecCreateByCodecName.configure(mediaFormat, surface, (MediaCrypto) null, 0);
                            mediaCodecCreateByCodecName.start();
                            return mediaCodecCreateByCodecName;
                        } catch (Throwable unused2) {
                            if (mediaCodecCreateByCodecName != null) {
                                try {
                                    mediaCodecCreateByCodecName.release();
                                } catch (Throwable unused3) {
                                }
                            }
                        }
                    } catch (Throwable unused4) {
                        mediaCodecCreateByCodecName = null;
                    }
                }
            }
            i++;
        }
        return null;
    }

    public final boolean a() {
        Thread thread;
        return (this.i || (thread = this.w) == null || !thread.isAlive()) ? false : true;
    }

    public final long c(long j) {
        AudioTrack audioTrack = this.v;
        if (this.m && this.u && audioTrack != null && this.t > 0 && this.r >= 0) {
            try {
                return this.r + ((Math.max(0L, (((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L) - this.s) * 1000000) / ((long) this.t));
            } catch (Throwable unused) {
            }
        }
        return j;
    }

    public final void d() {
        this.i = true;
        AudioTrack audioTrack = this.v;
        if (audioTrack != null) {
            try {
                audioTrack.pause();
            } catch (Throwable unused) {
            }
            try {
                audioTrack.flush();
            } catch (Throwable unused2) {
            }
            try {
                audioTrack.stop();
            } catch (Throwable unused3) {
            }
        }
        Thread thread = this.w;
        if (thread != null) {
            thread.interrupt();
        }
        Thread thread2 = this.x;
        if (thread2 != null) {
            thread2.interrupt();
        }
    }

    public final void e(long j) {
        long jMax = Math.max(0L, j) * 1000;
        this.k = false;
        this.p = Math.max(0L, j);
        this.u = false;
        this.n = jMax;
        if (this.m) {
            this.o = jMax;
        }
    }

    public final void f() {
        if (this.k) {
            this.k = false;
            e(0L);
        }
        this.j = false;
    }
}
