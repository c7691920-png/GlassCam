package defpackage;

import android.os.LocaleList;
import android.text.style.LocaleSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class yd0 {
    public static final yd0 a = new yd0();

    public final Object a(xd0 xd0Var) {
        ArrayList arrayList = new ArrayList(ng.e0(xd0Var));
        Iterator it = xd0Var.d.iterator();
        while (it.hasNext()) {
            arrayList.add(((wd0) it.next()).a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }

    public final void b(o5 o5Var, xd0 xd0Var) {
        ArrayList arrayList = new ArrayList(ng.e0(xd0Var));
        Iterator it = xd0Var.d.iterator();
        while (it.hasNext()) {
            arrayList.add(((wd0) it.next()).a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        o5Var.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }
}
