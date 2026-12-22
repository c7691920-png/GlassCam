package defpackage;

import android.os.Trace;
import androidx.compose.ui.node.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class xj {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;
    public Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;

    public xj(l80 l80Var) {
        this.a = 1;
        this.b = l80Var;
        e50 e50Var = new e50(l80Var);
        this.c = e50Var;
        this.d = e50Var;
        o91 o91Var = e50Var.L;
        this.e = o91Var;
        this.f = o91Var;
    }

    public static final void a(xj xjVar, ok0 ok0Var, un0 un0Var) {
        xjVar.getClass();
        for (ok0 ok0Var2 = ok0Var.h; ok0Var2 != null; ok0Var2 = ok0Var2.h) {
            if (ok0Var2 == rn0.a) {
                l80 l80VarS = ((l80) xjVar.b).s();
                un0Var.q = l80VarS != null ? (e50) l80VarS.B.c : null;
                xjVar.d = un0Var;
                return;
            } else {
                if ((ok0Var2.f & 2) != 0) {
                    return;
                }
                ok0Var2.x0(un0Var);
            }
        }
    }

    public static ok0 b(nk0 nk0Var, ok0 ok0Var) {
        ok0 ok0VarI;
        if (nk0Var instanceof uk0) {
            ok0VarI = ((uk0) nk0Var).i();
            ok0VarI.f = wn0.g(ok0VarI);
        } else {
            y8 y8Var = new y8();
            y8Var.f = wn0.e(nk0Var);
            y8Var.q = nk0Var;
            y8Var.s = new HashSet();
            ok0VarI = y8Var;
        }
        if (ok0VarI.p) {
            g60.Z("A ModifierNodeElement cannot return an already attached node from create() ");
            throw null;
        }
        ok0VarI.l = true;
        ok0 ok0Var2 = ok0Var.i;
        if (ok0Var2 != null) {
            ok0Var2.h = ok0VarI;
            ok0VarI.i = ok0Var2;
        }
        ok0Var.i = ok0VarI;
        ok0VarI.h = ok0Var;
        return ok0VarI;
    }

    public static ok0 c(ok0 ok0Var) {
        boolean z = ok0Var.p;
        if (z) {
            ul0 ul0Var = wn0.a;
            if (!z) {
                g60.Z("autoInvalidateRemovedNode called on unattached node");
                throw null;
            }
            wn0.b(ok0Var, -1, 2);
            ok0Var.v0();
            ok0Var.p0();
        }
        ok0 ok0Var2 = ok0Var.i;
        ok0 ok0Var3 = ok0Var.h;
        if (ok0Var2 != null) {
            ok0Var2.h = ok0Var3;
            ok0Var.i = null;
        }
        if (ok0Var3 != null) {
            ok0Var3.i = ok0Var2;
            ok0Var.h = null;
        }
        g60.s(ok0Var3);
        return ok0Var3;
    }

    public static void l(nk0 nk0Var, nk0 nk0Var2, ok0 ok0Var) {
        if ((nk0Var instanceof uk0) && (nk0Var2 instanceof uk0)) {
            qn0 qn0Var = rn0.a;
            g60.t(ok0Var, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
            ((uk0) nk0Var2).j(ok0Var);
            if (ok0Var.p) {
                wn0.d(ok0Var);
                return;
            } else {
                ok0Var.m = true;
                return;
            }
        }
        if (!(ok0Var instanceof y8)) {
            throw new IllegalStateException("Unknown Modifier.Node type");
        }
        y8 y8Var = (y8) ok0Var;
        if (y8Var.p) {
            y8Var.z0();
        }
        y8Var.q = nk0Var2;
        y8Var.f = wn0.e(nk0Var2);
        if (y8Var.p) {
            y8Var.y0(false);
        }
        if (ok0Var.p) {
            wn0.d(ok0Var);
        } else {
            ok0Var.m = true;
        }
    }

    public void d() {
        dm0 dm0Var = (dm0) this.b;
        if (dm0Var.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = dm0Var.iterator();
            while (((r21) ((r20) it).f).hasNext()) {
                fw0 fw0Var = (fw0) ((r21) ((r20) it).f).next();
                ((r20) it).remove();
                fw0Var.d();
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public void e() {
        g(Integer.MIN_VALUE);
        ArrayList arrayList = (ArrayList) this.d;
        boolean zIsEmpty = arrayList.isEmpty();
        dm0 dm0Var = (dm0) this.b;
        if (!zIsEmpty) {
            Trace.beginSection("Compose:onForgotten");
            try {
                em0 em0Var = (em0) this.g;
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (-1 >= size) {
                        break;
                    }
                    Object obj = arrayList.get(size);
                    if (obj instanceof fw0) {
                        dm0Var.remove(obj);
                        ((fw0) obj).a();
                    }
                    if (obj instanceof cj) {
                        if (em0Var == null || !em0Var.c(obj)) {
                            ((cj) obj).c();
                        } else {
                            ((cj) obj).f();
                        }
                    }
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        ArrayList arrayList2 = (ArrayList) this.c;
        if (arrayList2.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:onRemembered");
        try {
            int size2 = arrayList2.size();
            for (int i = 0; i < size2; i++) {
                fw0 fw0Var = (fw0) arrayList2.get(i);
                dm0Var.remove(fw0Var);
                fw0Var.c();
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public boolean f(int i) {
        return (i & ((ok0) this.f).g) != 0;
    }

    public void g(int i) {
        ArrayList arrayList = (ArrayList) this.f;
        if (arrayList.isEmpty()) {
            return;
        }
        int i2 = 0;
        ArrayList arrayListB0 = null;
        int i3 = 0;
        ll0 ll0Var = null;
        ll0 ll0Var2 = null;
        while (true) {
            ll0 ll0Var3 = (ll0) this.i;
            if (i3 >= ll0Var3.b) {
                break;
            }
            if (i <= ll0Var3.b(i3)) {
                Object objRemove = arrayList.remove(i3);
                int iC = ll0Var3.c(i3);
                int iC2 = ((ll0) this.h).c(i3);
                if (arrayListB0 == null) {
                    arrayListB0 = mg.b0(objRemove);
                    ll0Var2 = new ll0();
                    ll0Var2.a(iC);
                    ll0Var = new ll0();
                    ll0Var.a(iC2);
                } else {
                    g60.t(ll0Var, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                    g60.t(ll0Var2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                    arrayListB0.add(objRemove);
                    ll0Var2.a(iC);
                    ll0Var.a(iC2);
                }
            } else {
                i3++;
            }
        }
        if (arrayListB0 != null) {
            g60.t(ll0Var, "null cannot be cast to non-null type androidx.collection.MutableIntList");
            g60.t(ll0Var2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
            int size = arrayListB0.size() - 1;
            while (i2 < size) {
                int i4 = i2 + 1;
                int size2 = arrayListB0.size();
                for (int i5 = i4; i5 < size2; i5++) {
                    int iB = ll0Var2.b(i2);
                    int iB2 = ll0Var2.b(i5);
                    if (iB < iB2 || (iB2 == iB && ll0Var.b(i2) < ll0Var.b(i5))) {
                        Object obj = arrayListB0.get(i2);
                        arrayListB0.set(i2, arrayListB0.get(i5));
                        arrayListB0.set(i5, obj);
                        int iB3 = ll0Var.b(i2);
                        ll0Var.d(i2, ll0Var.b(i5));
                        ll0Var.d(i5, iB3);
                        int iB4 = ll0Var2.b(i2);
                        ll0Var2.d(i2, ll0Var2.b(i5));
                        ll0Var2.d(i5, iB4);
                    }
                }
                i2 = i4;
            }
            ((ArrayList) this.d).addAll(arrayListB0);
        }
    }

    public void h(Object obj, int i, int i2, int i3) {
        g(i);
        if (i3 < 0 || i3 >= i) {
            ((ArrayList) this.d).add(obj);
            return;
        }
        ((ArrayList) this.f).add(obj);
        ((ll0) this.h).a(i2);
        ((ll0) this.i).a(i3);
    }

    public void i() {
        for (ok0 ok0Var = (ok0) this.f; ok0Var != null; ok0Var = ok0Var.i) {
            ok0Var.u0();
            if (ok0Var.l) {
                wn0.a(ok0Var);
            }
            if (ok0Var.m) {
                wn0.d(ok0Var);
            }
            ok0Var.l = false;
            ok0Var.m = false;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v13 ??, still in use, count: 1, list:
          (r11v13 ?? I:java.lang.Object) from 0x0020: IPUT (r11v13 ?? I:java.lang.Object), (r29v0 'this' ?? I:xj A[IMMUTABLE_TYPE, THIS]) xj.i java.lang.Object
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public void j(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v13 ??, still in use, count: 1, list:
          (r11v13 ?? I:java.lang.Object) from 0x0020: IPUT (r11v13 ?? I:java.lang.Object), (r29v0 'this' ?? I:xj A[IMMUTABLE_TYPE, THIS]) xj.i java.lang.Object
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r30v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
        	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
        */

    public void k() {
        l80 l80Var;
        h80 h80Var;
        uq0 uq0Var;
        ok0 ok0Var = ((o91) this.e).h;
        un0 un0Var = (e50) this.c;
        while (true) {
            l80Var = (l80) this.b;
            if (ok0Var == null) {
                break;
            }
            a aVarQ = g60.q(ok0Var);
            if (aVarQ != null) {
                un0 un0Var2 = ok0Var.k;
                if (un0Var2 != null) {
                    h80Var = (h80) un0Var2;
                    a aVar = h80Var.L;
                    h80Var.V0(aVarQ);
                    if (aVar != ok0Var && (uq0Var = h80Var.G) != null) {
                        uq0Var.invalidate();
                    }
                } else {
                    h80Var = new h80(l80Var, aVarQ);
                    ok0Var.x0(h80Var);
                }
                un0Var.q = h80Var;
                h80Var.p = un0Var;
                un0Var = h80Var;
            } else {
                ok0Var.x0(un0Var);
            }
            ok0Var = ok0Var.h;
        }
        l80 l80VarS = l80Var.s();
        un0Var.q = l80VarS != null ? (e50) l80VarS.B.c : null;
        this.d = un0Var;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder("[");
                ok0 ok0Var = (ok0) this.f;
                o91 o91Var = (o91) this.e;
                if (ok0Var == o91Var) {
                    sb.append("]");
                } else {
                    while (ok0Var != null && ok0Var != o91Var) {
                        sb.append(String.valueOf(ok0Var));
                        if (ok0Var.i == o91Var) {
                            sb.append("]");
                        } else {
                            sb.append(",");
                            ok0Var = ok0Var.i;
                        }
                    }
                }
                String string = sb.toString();
                g60.u(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            default:
                return super.toString();
        }
    }

    public xj(dm0 dm0Var) {
        this.a = 0;
        this.b = dm0Var;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ll0();
        this.i = new ll0();
    }
}
