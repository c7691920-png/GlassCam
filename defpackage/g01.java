package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class g01 {
    public final s70 a;
    public final s70 b;
    public final boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public g01(cx cxVar, cx cxVar2, boolean z) {
        this.a = (s70) cxVar;
        this.b = (s70) cxVar2;
        this.c = z;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [cx, s70] */
    public final cx a() {
        return this.b;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [cx, s70] */
    /* JADX WARN: Type inference failed for: r1v6, types: [cx, s70] */
    public final String toString() {
        return "ScrollAxisRange(value=" + ((Number) this.a.a()).floatValue() + ", maxValue=" + ((Number) this.b.a()).floatValue() + ", reverseScrolling=" + this.c + ')';
    }
}
