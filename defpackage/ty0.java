package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class ty0 extends il implements tu {
    public final tu g;
    public final pl h;
    public final int i;
    public pl j;
    public hl k;

    public ty0(tu tuVar, pl plVar) {
        super(ci.f, or.d);
        this.g = tuVar;
        this.h = plVar;
        this.i = ((Number) plVar.s(0, new dd(6))).intValue();
    }

    @Override // defpackage.tu
    public final Object b(Object obj, hl hlVar) {
        try {
            Object objN = n(hlVar, obj);
            return objN == CoroutineSingletons.d ? objN : ie1.a;
        } catch (Throwable th) {
            this.j = new bp(hlVar.m(), th);
            throw th;
        }
    }

    @Override // defpackage.b9, defpackage.xl
    public final xl i() {
        hl hlVar = this.k;
        if (hlVar instanceof xl) {
            return (xl) hlVar;
        }
        return null;
    }

    @Override // defpackage.b9
    public final StackTraceElement j() {
        return null;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        Throwable thA = fx0.a(obj);
        if (thA != null) {
            this.j = new bp(m(), thA);
        }
        hl hlVar = this.k;
        if (hlVar != null) {
            hlVar.o(obj);
        }
        return CoroutineSingletons.d;
    }

    @Override // defpackage.il, defpackage.hl
    public final pl m() {
        pl plVar = this.j;
        return plVar == null ? or.d : plVar;
    }

    public final Object n(hl hlVar, Object obj) {
        List listL;
        Comparable comparable;
        String strSubstring;
        pl plVarM = hlVar.m();
        yi0.k(plVarM);
        pl plVar = this.j;
        if (plVar != plVarM) {
            int i = 0;
            if (plVar instanceof bp) {
                String str = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((bp) plVar).e + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                g60.v(str, "<this>");
                bc0 bc0Var = new bc0(str);
                if (bc0Var.hasNext()) {
                    Object next = bc0Var.next();
                    if (bc0Var.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (bc0Var.hasNext()) {
                            arrayList.add(bc0Var.next());
                        }
                        listL = arrayList;
                    } else {
                        listL = od1.L(next);
                    }
                } else {
                    listL = qr.d;
                }
                ArrayList<String> arrayList2 = new ArrayList();
                for (Object obj2 : listL) {
                    if (!k81.t((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(ng.e0(arrayList2));
                for (String str2 : arrayList2) {
                    int length = str2.length();
                    int length2 = 0;
                    while (true) {
                        if (length2 >= length) {
                            length2 = -1;
                            break;
                        }
                        if (!wi0.N(str2.charAt(length2))) {
                            break;
                        }
                        length2++;
                    }
                    if (length2 == -1) {
                        length2 = str2.length();
                    }
                    arrayList3.add(Integer.valueOf(length2));
                }
                Iterator it = arrayList3.iterator();
                if (it.hasNext()) {
                    comparable = (Comparable) it.next();
                    while (it.hasNext()) {
                        Comparable comparable2 = (Comparable) it.next();
                        if (comparable.compareTo(comparable2) > 0) {
                            comparable = comparable2;
                        }
                    }
                } else {
                    comparable = null;
                }
                Integer num = (Integer) comparable;
                int iIntValue = num != null ? num.intValue() : 0;
                int length3 = str.length();
                listL.size();
                int iZ = mg.Z(listL);
                ArrayList arrayList4 = new ArrayList();
                for (Object obj3 : listL) {
                    int i2 = i + 1;
                    if (i < 0) {
                        mg.d0();
                        throw null;
                    }
                    String str3 = (String) obj3;
                    if ((i == 0 || i == iZ) && k81.t(str3)) {
                        strSubstring = null;
                    } else {
                        g60.v(str3, "<this>");
                        if (iIntValue < 0) {
                            throw new IllegalArgumentException(z1.m("Requested character count ", iIntValue, " is less than zero.").toString());
                        }
                        int length4 = str3.length();
                        if (iIntValue <= length4) {
                            length4 = iIntValue;
                        }
                        strSubstring = str3.substring(length4);
                        g60.u(strSubstring, "substring(...)");
                    }
                    if (strSubstring != null) {
                        arrayList4.add(strSubstring);
                    }
                    i = i2;
                }
                StringBuilder sb = new StringBuilder(length3);
                lg.k0(arrayList4, sb, "\n", "", "", -1, "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) plVarM.s(0, new wy0(0, this))).intValue() != this.i) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.h + ",\n\t\tbut emission happened in " + plVarM + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.j = plVarM;
        }
        this.k = hlVar;
        uy0 uy0Var = vy0.a;
        tu tuVar = this.g;
        g60.t(tuVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        uy0Var.getClass();
        Object objB = tuVar.b(obj, this);
        if (!g60.p(objB, CoroutineSingletons.d)) {
            this.k = null;
        }
        return objB;
    }
}
