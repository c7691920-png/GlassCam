package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qy0 {
    public float a;
    public boolean b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qy0)) {
            return false;
        }
        qy0 qy0Var = (qy0) obj;
        return Float.compare(this.a, qy0Var.a) == 0 && this.b == qy0Var.b && g60.p(null, null) && g60.p(null, null);
    }

    public final int hashCode() {
        return r71.b(Float.hashCode(this.a) * 31, 961, this.b);
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.a + ", fill=" + this.b + ", crossAxisAlignment=null, flowLayoutData=null)";
    }
}
