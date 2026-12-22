package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sn implements rn {
    public final float d;
    public final float e;

    public sn(float f, float f2) {
        this.d = f;
        this.e = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sn)) {
            return false;
        }
        sn snVar = (sn) obj;
        return Float.compare(this.d, snVar.d) == 0 && Float.compare(this.e, snVar.e) == 0;
    }

    @Override // defpackage.rn
    public final float getDensity() {
        return this.d;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + (Float.hashCode(this.d) * 31);
    }

    @Override // defpackage.rn
    public final float p() {
        return this.e;
    }

    public final String toString() {
        return "DensityImpl(density=" + this.d + ", fontScale=" + this.e + ')';
    }
}
