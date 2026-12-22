package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.SharingCommand;

/* JADX INFO: loaded from: classes.dex */
public final class j71 extends z81 implements hx {
    public int h;
    public /* synthetic */ tu i;
    public /* synthetic */ int j;
    public final /* synthetic */ l71 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j71(l71 l71Var, hl hlVar) {
        super(3, hlVar);
        this.k = l71Var;
    }

    @Override // defpackage.hx
    public final Object e(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        j71 j71Var = new j71(this.k, (hl) obj3);
        j71Var.i = (tu) obj;
        j71Var.j = iIntValue;
        return j71Var.k(ie1.a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005f  */
    /* JADX WARN: Code duplicated, block: B:28:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086 A[RETURN] */
    @Override // defpackage.b9
    public final Object k(Object obj) {
        tu tuVar;
        SharingCommand sharingCommand;
        long j;
        SharingCommand sharingCommand2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        l71 l71Var = this.k;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    tuVar = this.i;
                    k2.B(obj);
                    if (l71Var.b > 0) {
                        sharingCommand = SharingCommand.e;
                        this.i = tuVar;
                        this.h = 3;
                        if (tuVar.b(sharingCommand, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        j = l71Var.b;
                        this.i = tuVar;
                        this.h = 4;
                        if (f60.p(j, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else if (i == 3) {
                    tuVar = this.i;
                    k2.B(obj);
                    j = l71Var.b;
                    this.i = tuVar;
                    this.h = 4;
                    if (f60.p(j, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (i == 4) {
                    tuVar = this.i;
                    k2.B(obj);
                } else if (i != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sharingCommand2 = SharingCommand.f;
                this.i = null;
                this.h = 5;
                if (tuVar.b(sharingCommand2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            k2.B(obj);
        } else {
            k2.B(obj);
            tuVar = this.i;
            if (this.j > 0) {
                SharingCommand sharingCommand3 = SharingCommand.d;
                this.h = 1;
                if (tuVar.b(sharingCommand3, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                long j2 = l71Var.a;
                this.i = tuVar;
                this.h = 2;
                if (f60.p(j2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                if (l71Var.b > 0) {
                    sharingCommand = SharingCommand.e;
                    this.i = tuVar;
                    this.h = 3;
                    if (tuVar.b(sharingCommand, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    j = l71Var.b;
                    this.i = tuVar;
                    this.h = 4;
                    if (f60.p(j, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                sharingCommand2 = SharingCommand.f;
                this.i = null;
                this.h = 5;
                if (tuVar.b(sharingCommand2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        }
        return ie1.a;
    }
}
