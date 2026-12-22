package defpackage;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class rv0 {
    public int a = 0;
    public long b = 0;
    public long c = Long.MIN_VALUE;
    public long d = Long.MIN_VALUE;
    public long e = Long.MIN_VALUE;

    /* JADX WARN: Code duplicated, block: B:59:0x011b A[PHI: r5
  0x011b: PHI (r5v9 long) = (r5v7 long), (r5v8 long) binds: [B:58:0x0119, B:61:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
    public final long a(long j, long j2, long j3) {
        long jMax = j2;
        long jNanoTime = System.nanoTime();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        long jMax2 = Math.max(8000000L, Math.min(66666666L, j3));
        long jMax3 = Math.max(2000000L, jMax2 / 4);
        long jMax4 = Math.max(120000000L, jMax2 * 4);
        if (j <= 0) {
            long j4 = this.d;
            long jMax5 = j4 == Long.MIN_VALUE ? jMax : Math.max(jMax3 + j4, Math.min(jMax, j4 + jMax4));
            this.d = jMax5;
            return jMax5;
        }
        if (this.a == 0) {
            if (Math.abs(j - jNanoTime) < 2000000000) {
                this.a = 1;
            } else if (Math.abs(j - jElapsedRealtimeNanos) < 2000000000) {
                this.a = 2;
                this.b = jElapsedRealtimeNanos - jNanoTime;
            }
        }
        long j5 = this.d;
        if (j5 == Long.MIN_VALUE) {
            long j6 = this.e;
            if (j6 != Long.MIN_VALUE) {
                jMax = Math.max(j6, jMax);
            }
            if (this.a == 1 && Math.abs(j - jMax) < 80000000) {
                long j7 = this.e;
                if (j7 == Long.MIN_VALUE) {
                    j7 = j;
                }
                jMax = Math.max(j7, j);
            } else if (this.a == 2) {
                long j8 = j - this.b;
                if (Math.abs(j8 - jMax) < 80000000) {
                    long j9 = this.e;
                    if (j9 == Long.MIN_VALUE) {
                        j9 = j8;
                    }
                    jMax = Math.max(j9, j8);
                }
            }
            this.c = j;
            this.d = jMax;
            return jMax;
        }
        long jMin = j - this.c;
        this.c = j;
        if (jMin < jMax3 || jMin > jMax4) {
            jMin = jMin < jMax3 ? jMax3 : Math.min(jMax4, Math.max(jMax2, jMax - j5));
        } else {
            long j10 = 3 * jMax2;
            if (jMin >= j10 / 4 && jMin <= (jMax2 * 5) / 4) {
                jMin = (jMin + j10) / 4;
            }
        }
        long jMin2 = this.d + jMin;
        long j11 = jMax - jMin2;
        if (Math.abs(j11) < 250000000) {
            long j12 = j11 / 96;
            long j13 = 1200000;
            if (j12 > 1200000) {
                j12 = j13;
            } else {
                j13 = -1200000;
                if (j12 < -1200000) {
                    j12 = j13;
                }
            }
            jMin2 += j12;
        } else if (j11 > 250000000) {
            jMin2 = this.d + Math.min(j11, jMax4);
        }
        long j14 = this.d + jMax3;
        if (jMin2 < j14) {
            jMin2 = j14;
        }
        this.d = jMin2;
        return jMin2;
    }

    public final void b(long j) {
        this.a = 0;
        this.b = SystemClock.elapsedRealtimeNanos() - j;
        this.c = Long.MIN_VALUE;
        this.d = Long.MIN_VALUE;
        this.e = j;
    }
}
