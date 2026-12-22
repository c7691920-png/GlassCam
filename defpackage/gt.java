package defpackage;

import android.view.View;
import android.widget.Toast;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gt implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ vt b;

    public /* synthetic */ gt(vt vtVar, int i) {
        this.a = i;
        switch (i) {
            case 4:
                float[] fArr = rs.a;
                this.b = vtVar;
                break;
            default:
                float[] fArr2 = rs.a;
                this.b = vtVar;
                break;
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                ps psVar = rs.e;
                vt vtVar = this.b;
                vtVar.getClass();
                yh.m(view, 1);
                psVar.a();
                rs.k(vtVar.getContext());
                mh0 mh0Var = vtVar.d;
                if (mh0Var != null) {
                    mh0Var.c();
                }
                vtVar.j();
                vtVar.l();
                break;
            case 1:
                vt vtVar2 = this.b;
                vtVar2.getClass();
                yh.m(view, 0);
                if (vtVar2.o == null) {
                    vtVar2.q = false;
                    Toast.makeText(vtVar2.getContext(), r7.c("exp_no_recent_photo"), 0).show();
                } else {
                    vtVar2.q = !vtVar2.q;
                }
                vtVar2.o();
                vtVar2.l();
                break;
            case 2:
                vt vtVar3 = this.b;
                if (vtVar3.s != 0) {
                    yh.m(view, 1);
                    vtVar3.s = 0;
                    vtVar3.p();
                    vtVar3.j();
                    vtVar3.l();
                    break;
                }
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                vt vtVar4 = this.b;
                if (vtVar4.s != 1) {
                    yh.m(view, 1);
                    vtVar4.s = 1;
                    vtVar4.p();
                    vtVar4.j();
                    vtVar4.l();
                    break;
                }
                break;
            default:
                qs qsVar = rs.d;
                vt vtVar5 = this.b;
                vtVar5.getClass();
                yh.m(view, 1);
                qsVar.b();
                rs.k(vtVar5.getContext());
                vtVar5.j();
                vtVar5.l();
                break;
        }
    }

    public /* synthetic */ gt(vt vtVar, int i, boolean z) {
        this.a = i;
        this.b = vtVar;
    }
}
