package androidx.compose.ui.viewinterop;

import androidx.compose.ui.focus.FocusTargetNode$FocusTargetElement;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.cx;
import defpackage.dk;
import defpackage.e6;
import defpackage.ex;
import defpackage.f60;
import defpackage.g60;
import defpackage.i1;
import defpackage.i4;
import defpackage.iv0;
import defpackage.kj;
import defpackage.l80;
import defpackage.lj;
import defpackage.ok0;
import defpackage.pk0;
import defpackage.rb0;
import defpackage.rn;
import defpackage.sj;
import defpackage.sv;
import defpackage.sz0;
import defpackage.u3;
import defpackage.uk0;
import defpackage.vd0;
import defpackage.wk0;
import defpackage.z1;
import defpackage.zr0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final void a(ex exVar, pk0 pk0Var, ex exVar2, ex exVar3, ex exVar4, sj sjVar, int i) {
        int i2;
        ex exVar5;
        sjVar.V(-180024211);
        if ((i & 6) == 0) {
            i2 = (sjVar.h(exVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= sjVar.f(pk0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= sjVar.h(exVar2) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if ((i & 24576) == 0) {
            i3 |= sjVar.h(exVar4) ? 16384 : 8192;
        }
        if ((i3 & 9363) == 9362 && sjVar.B()) {
            sjVar.P();
            exVar5 = exVar3;
        } else {
            i1 i1Var = i1.o;
            int i4 = sjVar.P;
            pk0 pk0VarH = pk0Var.h(FocusGroupPropertiesElement.a);
            FocusTargetNode$FocusTargetElement focusTargetNode$FocusTargetElement = new uk0() { // from class: androidx.compose.ui.focus.FocusTargetNode$FocusTargetElement
                public final boolean equals(Object obj) {
                    return obj == this;
                }

                public final int hashCode() {
                    return 1739042953;
                }

                @Override // defpackage.uk0
                public final ok0 i() {
                    return new sv();
                }

                @Override // defpackage.uk0
                public final /* bridge */ /* synthetic */ void j(ok0 ok0Var) {
                }
            };
            pk0 pk0VarZ = f60.z(sjVar, pk0VarH.h(focusTargetNode$FocusTargetElement).h(FocusTargetPropertiesElement.a).h(focusTargetNode$FocusTargetElement));
            rn rnVar = (rn) sjVar.k(dk.f);
            LayoutDirection layoutDirection = (LayoutDirection) sjVar.k(dk.l);
            zr0 zr0VarM = sjVar.m();
            rb0 rb0Var = (rb0) sjVar.k(vd0.a);
            sz0 sz0Var = (sz0) sjVar.k(i4.e);
            if (exVar2 != null) {
                sjVar.U(607871394);
                cx cxVarC = c(exVar, sjVar, i3 & 14);
                sjVar.X();
                if (sjVar.O) {
                    sjVar.l(cxVarC);
                } else {
                    sjVar.g0();
                }
                d(sjVar, pk0VarZ, i4, rnVar, rb0Var, sz0Var, layoutDirection, zr0VarM);
                wk0.H(sjVar, u3.g, exVar2);
                wk0.H(sjVar, u3.h, exVar4);
                wk0.H(sjVar, u3.i, i1Var);
                sjVar.p(true);
                sjVar.p(false);
            } else {
                sjVar.U(608726777);
                cx cxVarC2 = c(exVar, sjVar, i3 & 14);
                sjVar.Q(null, 125, null, 1);
                sjVar.q = true;
                if (sjVar.O) {
                    sjVar.l(cxVarC2);
                } else {
                    sjVar.g0();
                }
                d(sjVar, pk0VarZ, i4, rnVar, rb0Var, sz0Var, layoutDirection, zr0VarM);
                wk0.H(sjVar, u3.j, exVar4);
                wk0.H(sjVar, u3.k, i1Var);
                sjVar.p(true);
                sjVar.p(false);
            }
            exVar5 = i1Var;
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new e6(exVar, pk0Var, exVar2, exVar5, exVar4, i);
        }
    }

    public static final ViewFactoryHolder b(l80 l80Var) {
        ViewFactoryHolder viewFactoryHolder = l80Var.m;
        if (viewFactoryHolder != null) {
            return viewFactoryHolder;
        }
        g60.a0("Required value was null.");
        throw null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v9 ??, still in use, count: 1, list:
          (r10v9 ?? I:java.lang.Object) from 0x005f: INVOKE (r9v0 ?? I:sj), (r10v9 ?? I:java.lang.Object) VIRTUAL call: sj.d0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static final defpackage.cx c(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v9 ??, still in use, count: 1, list:
          (r10v9 ?? I:java.lang.Object) from 0x005f: INVOKE (r9v0 ?? I:sj), (r10v9 ?? I:java.lang.Object) VIRTUAL call: sj.d0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r8v0 ??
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

    public static final void d(sj sjVar, pk0 pk0Var, int i, rn rnVar, rb0 rb0Var, sz0 sz0Var, LayoutDirection layoutDirection, zr0 zr0Var) {
        lj.b.getClass();
        wk0.H(sjVar, kj.d, zr0Var);
        wk0.H(sjVar, u3.l, pk0Var);
        wk0.H(sjVar, u3.m, rnVar);
        wk0.H(sjVar, u3.n, rb0Var);
        wk0.H(sjVar, u3.o, sz0Var);
        wk0.H(sjVar, u3.p, layoutDirection);
        u3 u3Var = kj.f;
        if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i))) {
            z1.s(i, sjVar, i, u3Var);
        }
    }
}
