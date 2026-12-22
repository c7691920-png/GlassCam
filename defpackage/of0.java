package defpackage;

import android.view.View;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class of0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;
    public final /* synthetic */ qi0 c;

    public /* synthetic */ of0(MainActivity mainActivity, qi0 qi0Var, int i) {
        this.a = i;
        this.b = mainActivity;
        this.c = qi0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                MainActivity mainActivity = this.b;
                qi0 qi0Var = mainActivity.V3;
                qi0 qi0Var2 = this.c;
                if (qi0Var != qi0Var2) {
                    mainActivity.V3 = qi0Var2;
                    mainActivity.T();
                    mainActivity.e3();
                    mainActivity.Y4();
                    mainActivity.m4();
                }
                break;
            default:
                MainActivity mainActivity2 = this.b;
                qi0 qi0Var3 = mainActivity2.V3;
                qi0 qi0Var4 = this.c;
                if (qi0Var3 != qi0Var4) {
                    mainActivity2.V3 = qi0Var4;
                    mainActivity2.T();
                    mainActivity2.e3();
                    mainActivity2.Y4();
                    if (mainActivity2.o6) {
                        mainActivity2.c3();
                    }
                    if (!mainActivity2.w4()) {
                        mainActivity2.m4();
                    }
                }
                mainActivity2.X2(false);
                break;
        }
    }
}
