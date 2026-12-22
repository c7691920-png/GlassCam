package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class te0 {
    public final int a;
    public final float[] b;
    public final boolean c;
    public ByteBuffer d;

    public te0(int i, float[] fArr, boolean z) {
        this.a = i;
        this.b = fArr;
        this.c = z;
    }

    public static byte b(float f) {
        if (Float.isNaN(f) || Float.isInfinite(f)) {
            return (byte) 0;
        }
        return (byte) Math.round(Math.max(0.0f, Math.min(1.0f, f)) * 255.0f);
    }

    public final synchronized ByteBuffer a() {
        try {
            if (this.d == null) {
                int iMin = Math.min(this.a, 33);
                int i = iMin * iMin;
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i * iMin * 4).order(ByteOrder.nativeOrder());
                int i2 = this.a;
                if (iMin == i2) {
                    for (int i3 = 0; i3 < i2; i3++) {
                        for (int i4 = 0; i4 < i2; i4++) {
                            for (int i5 = 0; i5 < i2; i5++) {
                                int i6 = i4 * i2;
                                int i7 = (((i6 + i3) * i2) + i5) * 3;
                                int i8 = (i6 + i5 + (i3 * i)) * 4;
                                byteBufferOrder.put(i8, b(this.b[i7]));
                                byteBufferOrder.put(i8 + 1, b(this.b[i7 + 1]));
                                byteBufferOrder.put(i8 + 2, b(this.b[i7 + 2]));
                                byteBufferOrder.put(i8 + 3, (byte) -1);
                            }
                        }
                    }
                } else {
                    float[] fArr = new float[3];
                    float fMax = (i2 - 1.0f) / Math.max(1.0f, iMin - 1.0f);
                    for (int i9 = 0; i9 < iMin; i9++) {
                        float f = i9 * fMax;
                        int i10 = 0;
                        while (i10 < iMin) {
                            float f2 = i10 * fMax;
                            int i11 = 0;
                            while (i11 < iMin) {
                                int i12 = i11;
                                int i13 = i10;
                                ue0.v(this.b, this.a, i11 * fMax, f, f2, fArr, 0);
                                int i14 = ((i13 * iMin) + i12 + (i9 * i)) * 4;
                                byteBufferOrder.put(i14, b(fArr[0]));
                                byteBufferOrder.put(i14 + 1, b(fArr[1]));
                                byteBufferOrder.put(i14 + 2, b(fArr[2]));
                                byteBufferOrder.put(i14 + 3, (byte) -1);
                                i11 = i12 + 1;
                                i10 = i13;
                            }
                            i10++;
                        }
                    }
                }
                byteBufferOrder.position(0);
                this.d = byteBufferOrder;
            }
            this.d.position(0);
        } catch (Throwable th) {
            throw th;
        }
        return this.d;
    }
}
