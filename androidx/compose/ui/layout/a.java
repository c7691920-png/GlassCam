package androidx.compose.ui.layout;

import defpackage.ex;
import defpackage.hx;
import defpackage.pk0;
import defpackage.x5;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final pk0 a(pk0 pk0Var, hx hxVar) {
        return pk0Var.h(new LayoutElement(hxVar));
    }

    public static final pk0 b(Object obj) {
        return new LayoutIdElement(obj);
    }

    public static final pk0 c(pk0 pk0Var, x5 x5Var) {
        return pk0Var.h(new OnGloballyPositionedElement(x5Var));
    }

    public static final pk0 d(pk0 pk0Var, ex exVar) {
        return pk0Var.h(new OnSizeChangedModifier(exVar));
    }
}
