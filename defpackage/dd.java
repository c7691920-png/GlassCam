package defpackage;

import com.ellioxf.smoothcam.camera.CameraUiStateHolder$HorizonLockMode;
import com.ellioxf.smoothcam.camera.CameraUiStateHolder$StabilizationMode;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dd implements gx {
    public final /* synthetic */ int d;

    public /* synthetic */ dd(int i) {
        this.d = i;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        kh khVar;
        switch (this.d) {
            case 0:
                ((Float) obj).getClass();
                ((Float) obj2).getClass();
                return ie1.a;
            case 1:
                String str = (String) obj;
                nl nlVar = (nl) obj2;
                g60.v(str, "acc");
                g60.v(nlVar, "element");
                if (str.length() == 0) {
                    return nlVar.toString();
                }
                return str + ", " + nlVar;
            case 2:
                pl plVar = (pl) obj;
                nl nlVar2 = (nl) obj2;
                g60.v(plVar, "acc");
                g60.v(nlVar2, "element");
                pl plVarQ = plVar.q(nlVar2.getKey());
                or orVar = or.d;
                if (plVarQ == orVar) {
                    return nlVar2;
                }
                d2 d2Var = d2.s;
                jl jlVar = (jl) plVarQ.c(d2Var);
                if (jlVar == null) {
                    khVar = new kh(nlVar2, plVarQ);
                } else {
                    pl plVarQ2 = plVarQ.q(d2Var);
                    if (plVarQ2 == orVar) {
                        return new kh(jlVar, nlVar2);
                    }
                    khVar = new kh(jlVar, new kh(nlVar2, plVarQ2));
                }
                return khVar;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                return ((pl) obj).u((nl) obj2);
            case 4:
                return ((pl) obj).u((nl) obj2);
            case 5:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 6:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 7:
                g60.v((CameraUiStateHolder$StabilizationMode) obj, "<unused var>");
                g60.v((CameraUiStateHolder$HorizonLockMode) obj2, "<unused var>");
                return ie1.a;
            case 8:
                ((Boolean) obj2).booleanValue();
                g60.v((String) obj, "<unused var>");
                return ie1.a;
            case 9:
                nl nlVar3 = (nl) obj2;
                if (!(nlVar3 instanceof zb1)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? nlVar3 : Integer.valueOf(iIntValue + 1);
            case 10:
                zb1 zb1Var = (zb1) obj;
                nl nlVar4 = (nl) obj2;
                if (zb1Var != null) {
                    return zb1Var;
                }
                if (nlVar4 instanceof zb1) {
                    return (zb1) nlVar4;
                }
                return null;
            default:
                return (dc1) obj;
        }
    }
}
