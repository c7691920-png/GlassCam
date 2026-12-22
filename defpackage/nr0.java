package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class nr0 extends v71 implements Parcelable, b61, gm0, m71 {
    public y51 e;

    @Override // defpackage.u71
    public final w71 a() {
        return this.e;
    }

    @Override // defpackage.u71
    public final void b(w71 w71Var) {
        g60.t(w71Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.e = (y51) w71Var;
    }

    @Override // defpackage.u71
    public final w71 c(w71 w71Var, w71 w71Var2, w71 w71Var3) {
        if (((y51) w71Var2).c == ((y51) w71Var3).c) {
            return w71Var2;
        }
        return null;
    }

    @Override // defpackage.b61
    public final d61 d() {
        return d2.M;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final float g() {
        return ((y51) x51.t(this.e, this)).c;
    }

    @Override // defpackage.m71
    public Object getValue() {
        return Float.valueOf(g());
    }

    public final void h(float f) {
        r51 r51VarK;
        y51 y51Var = (y51) x51.i(this.e);
        if (y51Var.c == f) {
            return;
        }
        y51 y51Var2 = this.e;
        synchronized (x51.b) {
            r51VarK = x51.k();
            ((y51) x51.o(y51Var2, this, r51VarK, y51Var)).c = f;
        }
        x51.n(r51VarK, this);
    }

    @Override // defpackage.gm0
    public void setValue(Object obj) {
        h(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((y51) x51.i(this.e)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(g());
    }
}
