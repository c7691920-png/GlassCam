package defpackage;

import java.util.ArrayList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes.dex */
public abstract class pe implements nx {
    public final pl d;
    public final int e;
    public final BufferOverflow f;
    public final su g;

    public pe(su suVar, pl plVar, int i, BufferOverflow bufferOverflow) {
        this.d = plVar;
        this.e = i;
        this.f = bufferOverflow;
        this.g = suVar;
    }

    public abstract pe a(pl plVar, int i, BufferOverflow bufferOverflow);

    public su b() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.su
    public final Object c(tu tuVar, hl hlVar) {
        Object objX;
        ie1 ie1Var = ie1.a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        if (this.e == -3) {
            pl plVarM = hlVar.m();
            Boolean bool = Boolean.FALSE;
            dd ddVar = new dd(5);
            pl plVar = this.d;
            pl plVarU = !((Boolean) plVar.s(bool, ddVar)).booleanValue() ? plVarM.u(plVar) : yi0.r(plVarM, plVar, false);
            if (g60.p(plVarU, plVarM)) {
                objX = d(tuVar, hlVar);
                if (objX != coroutineSingletons) {
                    return ie1Var;
                }
            } else {
                d2 d2Var = d2.s;
                if (g60.p(plVarU.c(d2Var), plVarM.c(d2Var))) {
                    pl plVarM2 = hlVar.m();
                    if (!(tuVar instanceof p21) && !(tuVar instanceof ao0)) {
                        tuVar = new r6(tuVar, plVarM2);
                    }
                    objX = od1.X(plVarU, tuVar, f60.N(plVarU), new oe(this, null), hlVar);
                    if (objX != coroutineSingletons) {
                        return ie1Var;
                    }
                } else {
                    objX = wi0.x(new me(tuVar, this, null), hlVar);
                    if (objX != coroutineSingletons) {
                        objX = ie1Var;
                    }
                    if (objX != coroutineSingletons) {
                        return ie1Var;
                    }
                }
            }
        } else {
            objX = wi0.x(new me(tuVar, this, null), hlVar);
            if (objX != coroutineSingletons) {
                objX = ie1Var;
            }
            if (objX != coroutineSingletons) {
                return ie1Var;
            }
        }
        return objX;
    }

    public abstract Object d(tu tuVar, hl hlVar);

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    @Override // defpackage.nx
    public final su e(pl plVar, int i, BufferOverflow bufferOverflow) {
        pl plVar2 = this.d;
        pl plVarU = plVar.u(plVar2);
        BufferOverflow bufferOverflow2 = BufferOverflow.d;
        BufferOverflow bufferOverflow3 = this.f;
        int i2 = this.e;
        if (bufferOverflow == bufferOverflow2) {
            if (i2 != -3) {
                if (i == -3) {
                    i = i2;
                } else if (i2 != -2) {
                    if (i == -2) {
                        i = i2;
                    } else {
                        i += i2;
                        if (i < 0) {
                            i = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            bufferOverflow = bufferOverflow3;
        }
        return (g60.p(plVarU, plVar2) && i == i2 && bufferOverflow == bufferOverflow3) ? this : a(plVarU, i, bufferOverflow);
    }

    public final String f() {
        ArrayList arrayList = new ArrayList(4);
        or orVar = or.d;
        pl plVar = this.d;
        if (plVar != orVar) {
            arrayList.add("context=" + plVar);
        }
        int i = this.e;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        BufferOverflow bufferOverflow = BufferOverflow.d;
        BufferOverflow bufferOverflow2 = this.f;
        if (bufferOverflow2 != bufferOverflow) {
            arrayList.add("onBufferOverflow=" + bufferOverflow2);
        }
        return getClass().getSimpleName() + '[' + lg.l0(arrayList, ", ", null, null, null, 62) + ']';
    }

    public final String toString() {
        return this.g + " -> " + f();
    }
}
