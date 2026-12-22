package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class qr0 extends v71 implements Parcelable, b61 {
    public final d61 e;
    public c61 f;

    public qr0(Object obj, d61 d61Var) {
        this.e = d61Var;
        c61 c61Var = new c61(obj);
        if (x51.a.g() != null) {
            c61 c61Var2 = new c61(obj);
            c61Var2.a = 1;
            c61Var.b = c61Var2;
        }
        this.f = c61Var;
    }

    @Override // defpackage.u71
    public final w71 a() {
        return this.f;
    }

    @Override // defpackage.u71
    public final void b(w71 w71Var) {
        g60.t(w71Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.f = (c61) w71Var;
    }

    @Override // defpackage.u71
    public final w71 c(w71 w71Var, w71 w71Var2, w71 w71Var3) {
        if (this.e.b(((c61) w71Var2).c, ((c61) w71Var3).c)) {
            return w71Var2;
        }
        return null;
    }

    @Override // defpackage.b61
    public final d61 d() {
        return this.e;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.m71
    public final Object getValue() {
        return ((c61) x51.t(this.f, this)).c;
    }

    @Override // defpackage.gm0
    public final void setValue(Object obj) {
        r51 r51VarK;
        c61 c61Var = (c61) x51.i(this.f);
        if (this.e.b(c61Var.c, obj)) {
            return;
        }
        c61 c61Var2 = this.f;
        synchronized (x51.b) {
            r51VarK = x51.k();
            ((c61) x51.o(c61Var2, this, r51VarK, c61Var)).c = obj;
        }
        x51.n(r51VarK, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((c61) x51.i(this.f)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeValue(getValue());
        d2 d2Var = d2.G;
        d61 d61Var = this.e;
        if (g60.p(d61Var, d2Var)) {
            i2 = 0;
        } else if (g60.p(d61Var, d2.M)) {
            i2 = 1;
        } else {
            if (!g60.p(d61Var, d2.K)) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i2 = 2;
        }
        parcel.writeInt(i2);
    }
}
