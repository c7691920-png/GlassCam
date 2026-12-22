package defpackage;

import android.view.DragEvent;
import android.view.View;
import androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction;
import androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import defpackage.ok0;

/* JADX INFO: loaded from: classes.dex */
public final class gp implements View.OnDragListener, fp {
    public final hp a = new hp();
    public final i8 b = new i8();
    public final DragAndDropModifierOnDragListener$modifier$1 c = new uk0() { // from class: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1
        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return this.a.a.hashCode();
        }

        @Override // defpackage.uk0
        public final ok0 i() {
            return this.a.a;
        }

        @Override // defpackage.uk0
        public final /* bridge */ /* synthetic */ void j(ok0 ok0Var) {
        }
    };

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        d1 d1Var = new d1(7, dragEvent);
        int action = dragEvent.getAction();
        hp hpVar = this.a;
        TraversableNode$Companion$TraverseDescendantsAction traversableNode$Companion$TraverseDescendantsAction = TraversableNode$Companion$TraverseDescendantsAction.d;
        switch (action) {
            case 1:
                wv0 wv0Var = new wv0();
                h2 h2Var = new h2(d1Var, hpVar, wv0Var);
                if (h2Var.g(hpVar) == traversableNode$Companion$TraverseDescendantsAction) {
                    go0.o(hpVar, h2Var);
                }
                boolean z = wv0Var.d;
                i8 i8Var = this.b;
                i8Var.getClass();
                d8 d8Var = new d8(i8Var);
                while (d8Var.hasNext()) {
                    ((hp) d8Var.next()).C0(d1Var);
                }
                return z;
            case 2:
                hpVar.B0(d1Var);
                return false;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                return hpVar.y0(d1Var);
            case 4:
                we1 we1Var = new we1(15, d1Var);
                if (we1Var.g(hpVar) != traversableNode$Companion$TraverseDescendantsAction) {
                    return false;
                }
                go0.o(hpVar, we1Var);
                return false;
            case 5:
                hpVar.z0(d1Var);
                return false;
            case 6:
                hpVar.A0(d1Var);
                return false;
            default:
                return false;
        }
    }
}
