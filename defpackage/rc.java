package defpackage;

import android.widget.TextView;
import com.ellioxf.smoothcam.MainActivity;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rc implements vc0 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rc(TextView textView, IntFunction intFunction, IntConsumer intConsumer) {
        this.b = textView;
        this.c = intFunction;
        this.d = intConsumer;
    }

    @Override // defpackage.vc0
    public final void a(int i) {
        switch (this.a) {
            case 0:
                this.b.setText((CharSequence) ((IntFunction) this.c).apply(i));
                ((IntConsumer) this.d).accept(i);
                break;
            default:
                MainActivity mainActivity = (MainActivity) this.c;
                mainActivity.U2 = (i * 10) + 150;
                this.b.setText(((String) this.d) + r7.b("flash_dur_fmt", Integer.valueOf(mainActivity.U2), Float.valueOf(mainActivity.U2 / 1000.0f)));
                mainActivity.q3();
                break;
        }
    }

    public /* synthetic */ rc(MainActivity mainActivity, TextView textView, String str) {
        this.c = mainActivity;
        this.b = textView;
        this.d = str;
    }
}
