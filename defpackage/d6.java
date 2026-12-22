package defpackage;

import android.os.Parcelable;
import android.util.SparseArray;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import androidx.compose.ui.viewinterop.ViewFactoryHolder;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final class d6 extends s70 implements cx {
    public final /* synthetic */ int e;
    public final /* synthetic */ ViewFactoryHolder f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d6(ViewFactoryHolder viewFactoryHolder, int i) {
        super(0);
        this.e = i;
        this.f = viewFactoryHolder;
    }

    @Override // defpackage.cx
    public final Object a() {
        ie1 ie1Var = ie1.a;
        ViewFactoryHolder viewFactoryHolder = this.f;
        switch (this.e) {
            case 0:
                viewFactoryHolder.getLayoutNode().y();
                return ie1Var;
            case 1:
                if (viewFactoryHolder.h && viewFactoryHolder.isAttachedToWindow() && viewFactoryHolder.getView().getParent() == viewFactoryHolder) {
                    if (!viewFactoryHolder.isAttachedToWindow()) {
                        g60.Z("Expected AndroidViewHolder to be attached when observing reads.");
                        throw null;
                    }
                    xq0 snapshotObserver = viewFactoryHolder.f.getSnapshotObserver();
                    int i = AndroidViewHolder.z;
                    snapshotObserver.a(viewFactoryHolder, i1.l, viewFactoryHolder.getUpdate());
                }
                return ie1Var;
            case 2:
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                viewFactoryHolder.A.saveHierarchyState(sparseArray);
                return sparseArray;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                viewFactoryHolder.getReleaseBlock().g(viewFactoryHolder.A);
                p7 p7Var = viewFactoryHolder.C;
                if (p7Var != null) {
                    p7Var.y();
                }
                viewFactoryHolder.C = null;
                return ie1Var;
            case 4:
                viewFactoryHolder.getResetBlock().g(viewFactoryHolder.A);
                return ie1Var;
            default:
                viewFactoryHolder.getUpdateBlock().g(viewFactoryHolder.A);
                return ie1Var;
        }
    }
}
