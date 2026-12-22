package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class eh implements cb1 {
    public final long d;

    public eh(long j) {
        this.d = j;
        if (j == 16) {
            throw new IllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
        }
    }

    @Override // defpackage.cb1
    public final float a() {
        return sg.d(this.d);
    }

    @Override // defpackage.cb1
    public final long c() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof eh) && sg.c(this.d, ((eh) obj).d);
    }

    @Override // defpackage.cb1
    public final ta g() {
        return null;
    }

    public final int hashCode() {
        int i = sg.h;
        return Long.hashCode(this.d);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) sg.i(this.d)) + ')';
    }
}
