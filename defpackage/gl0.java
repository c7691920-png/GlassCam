package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class gl0 extends s70 implements cx {
    public final /* synthetic */ int e;
    public final /* synthetic */ c80 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gl0(c80 c80Var, int i) {
        super(0);
        this.e = i;
        this.f = c80Var;
    }

    @Override // defpackage.cx
    public final Object a() {
        Object obj;
        Object obj2;
        switch (this.e) {
            case 0:
                ArrayList arrayList = this.f.a;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    Object obj3 = arrayList.get(0);
                    float fB = ((ir0) obj3).a.i.b();
                    int iZ = mg.Z(arrayList);
                    int i = 1;
                    if (1 <= iZ) {
                        while (true) {
                            Object obj4 = arrayList.get(i);
                            float fB2 = ((ir0) obj4).a.i.b();
                            if (Float.compare(fB, fB2) < 0) {
                                obj3 = obj4;
                                fB = fB2;
                            }
                            if (i != iZ) {
                                i++;
                            }
                        }
                    }
                    obj = obj3;
                }
                ir0 ir0Var = (ir0) obj;
                return Float.valueOf(ir0Var != null ? ir0Var.a.i.b() : 0.0f);
            default:
                ArrayList arrayList2 = this.f.a;
                if (arrayList2.isEmpty()) {
                    obj2 = null;
                } else {
                    Object obj5 = arrayList2.get(0);
                    float fA = ((ir0) obj5).a.a();
                    int iZ2 = mg.Z(arrayList2);
                    int i2 = 1;
                    if (1 <= iZ2) {
                        while (true) {
                            Object obj6 = arrayList2.get(i2);
                            float fA2 = ((ir0) obj6).a.a();
                            if (Float.compare(fA, fA2) < 0) {
                                obj5 = obj6;
                                fA = fA2;
                            }
                            if (i2 != iZ2) {
                                i2++;
                            }
                        }
                    }
                    obj2 = obj5;
                }
                ir0 ir0Var2 = (ir0) obj2;
                return Float.valueOf(ir0Var2 != null ? ir0Var2.a.a() : 0.0f);
        }
    }
}
