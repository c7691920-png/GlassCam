package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class be {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    public be(int i, int i2, int i3, int i4, String str) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = str;
    }

    public static be a(be beVar, int i, int i2, int i3, String str, int i4) {
        if ((i4 & 1) != 0) {
            i = beVar.a;
        }
        int i5 = i;
        if ((i4 & 2) != 0) {
            i2 = beVar.b;
        }
        int i6 = i2;
        if ((i4 & 4) != 0) {
            i3 = beVar.c;
        }
        int i7 = i3;
        int i8 = beVar.d;
        if ((i4 & 16) != 0) {
            str = beVar.e;
        }
        beVar.getClass();
        return new be(i5, i6, i7, i8, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof be)) {
            return false;
        }
        be beVar = (be) obj;
        return this.a == beVar.a && this.b == beVar.b && this.c == beVar.c && this.d == beVar.d && g60.p(this.e, beVar.e);
    }

    public final int hashCode() {
        int iA = r71.a(this.d, r71.a(this.c, r71.a(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
        String str = this.e;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PipelineState(activeJobs=");
        sb.append(this.a);
        sb.append(", activeStillJobs=");
        sb.append(this.b);
        sb.append(", activeDngJobs=");
        sb.append(this.c);
        sb.append(", postStabProgressPct=");
        sb.append(this.d);
        sb.append(", lastError=");
        return z1.p(sb, this.e, ")");
    }
}
