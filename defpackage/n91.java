package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class n91 {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;

    public n91() {
        if (it0.e == null) {
            it0.e = new it0(20);
        }
    }

    public final int a(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }
}
