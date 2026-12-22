package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.core.content.UnusedAppRestrictionsBackportService;

/* JADX INFO: loaded from: classes.dex */
public final class qe1 extends Binder implements j40 {
    public final /* synthetic */ UnusedAppRestrictionsBackportService c;

    public qe1(UnusedAppRestrictionsBackportService unusedAppRestrictionsBackportService) {
        this.c = unusedAppRestrictionsBackportService;
        attachInterface(this, j40.b);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        i40 i40Var;
        String str = j40.b;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            i40Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(i40.a);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof i40)) {
                h40 h40Var = new h40();
                h40Var.c = strongBinder;
                i40Var = h40Var;
            } else {
                i40Var = (i40) iInterfaceQueryLocalInterface;
            }
        }
        if (i40Var != null) {
            this.c.a();
        }
        return true;
    }
}
