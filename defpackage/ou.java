package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface ou extends b7 {
    @Override // defpackage.b7
    default ye1 a(q7 q7Var) {
        return new mw(this);
    }

    float b(long j, float f, float f2, float f3);

    float c(long j, float f, float f2, float f3);

    long d(float f, float f2, float f3);

    default float e(float f, float f2, float f3) {
        return c(d(f, f2, f3), f, f2, f3);
    }
}
