package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class pr0 extends v71 implements Parcelable, b61, gm0, m71 {
    public a61 e;

    public pr0(long j) {
        a61 a61Var = new a61(j);
        if (x51.a.g() != null) {
            a61 a61Var2 = new a61(j);
            a61Var2.a = 1;
            a61Var.b = a61Var2;
        }
        this.e = a61Var;
    }

    @Override // defpackage.u71
    public final w71 a() {
        return this.e;
    }

    @Override // defpackage.u71
    public final void b(w71 w71Var) {
        g60.t(w71Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.e = (a61) w71Var;
    }

    @Override // defpackage.u71
    public final w71 c(w71 w71Var, w71 w71Var2, w71 w71Var3) {
        if (((a61) w71Var2).c == ((a61) w71Var3).c) {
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

    public final void g(long j) {
        r51 r51VarK;
        a61 a61Var = (a61) x51.i(this.e);
        if (a61Var.c != j) {
            a61 a61Var2 = this.e;
            synchronized (x51.b) {
                r51VarK = x51.k();
                ((a61) x51.o(a61Var2, this, r51VarK, a61Var)).c = j;
            }
            x51.n(r51VarK, this);
        }
    }

    @Override // defpackage.m71
    public Object getValue() {
        return Long.valueOf(((a61) x51.t(this.e, this)).c);
    }

    @Override // defpackage.gm0
    public void setValue(Object obj) {
        g(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((a61) x51.i(this.e)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(((a61) x51.t(this.e, this)).c);
    }
}
