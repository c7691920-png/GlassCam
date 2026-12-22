package androidx.compose.foundation;

import defpackage.mk0;
import defpackage.ok0;
import defpackage.ol0;
import defpackage.pk0;
import defpackage.uk0;
import defpackage.wv;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    static {
        new uk0() { // from class: androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1
            public final boolean equals(Object obj) {
                return this == obj;
            }

            public final int hashCode() {
                return System.identityHashCode(this);
            }

            @Override // defpackage.uk0
            public final ok0 i() {
                return new wv();
            }

            @Override // defpackage.uk0
            public final /* bridge */ /* synthetic */ void j(ok0 ok0Var) {
            }
        };
    }

    public static final pk0 a(pk0 pk0Var, boolean z, ol0 ol0Var) {
        return pk0Var.h(z ? new FocusableElement(ol0Var) : mk0.a);
    }
}
