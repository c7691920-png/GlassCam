package defpackage;

import android.os.Build;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class yq extends od1 {
    public final /* synthetic */ zq l;

    public yq(zq zqVar) {
        this.l = zqVar;
    }

    @Override // defpackage.od1
    public final void M(Throwable th) {
        this.l.a.d(th);
    }

    @Override // defpackage.od1
    public final void N(mw mwVar) {
        zq zqVar = this.l;
        zqVar.c = mwVar;
        mw mwVar2 = zqVar.c;
        cr crVar = zqVar.a;
        w4 w4Var = crVar.g;
        wm wmVar = crVar.i;
        Set<int[]> setA = Build.VERSION.SDK_INT >= 34 ? hr.a() : vi1.v();
        p7 p7Var = new p7();
        p7Var.a = w4Var;
        p7Var.b = mwVar2;
        p7Var.c = wmVar;
        if (!setA.isEmpty()) {
            for (int[] iArr : setA) {
                String str = new String(iArr, 0, iArr.length);
                p7Var.r(str, 0, str.length(), 1, true, new jr(str, 0));
            }
        }
        zqVar.b = p7Var;
        cr crVar2 = zqVar.a;
        crVar2.getClass();
        ArrayList arrayList = new ArrayList();
        crVar2.a.writeLock().lock();
        try {
            crVar2.c = 1;
            arrayList.addAll(crVar2.b);
            crVar2.b.clear();
            crVar2.a.writeLock().unlock();
            crVar2.d.post(new ar(arrayList, crVar2.c, null));
        } catch (Throwable th) {
            crVar2.a.writeLock().unlock();
            throw th;
        }
    }
}
