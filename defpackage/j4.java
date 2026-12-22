package defpackage;

import android.os.Build;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import androidx.compose.ui.contentcapture.a;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final class j4 {
    public static final j4 a = new j4();

    public static void a(a aVar, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        d21 d21Var;
        b21 b21Var;
        ex exVar;
        int i = 0;
        while (i < longSparseArray.size()) {
            int i2 = i + 1;
            long jKeyAt = longSparseArray.keyAt(i);
            ViewTranslationResponse viewTranslationResponseO = s2.o(longSparseArray.get(jKeyAt));
            if (viewTranslationResponseO != null && (value = viewTranslationResponseO.getValue("android:text")) != null && (text = value.getText()) != null && (d21Var = (d21) aVar.f().e((int) jKeyAt)) != null && (b21Var = d21Var.a) != null) {
                Object obj = b21Var.d.d.get(w11.j);
                if (obj == null) {
                    obj = null;
                }
                k0 k0Var = (k0) obj;
                if (k0Var != null && (exVar = (ex) k0Var.b) != null) {
                }
            }
            i = i2;
        }
    }

    public final void b(a aVar, long[] jArr, int[] iArr, Consumer<ViewTranslationRequest> consumer) {
        b21 b21Var;
        String strO;
        for (long j : jArr) {
            d21 d21Var = (d21) aVar.f().e((int) j);
            if (d21Var != null && (b21Var = d21Var.a) != null) {
                s2.r();
                ViewTranslationRequest.Builder builderM = s2.m(aVar.d.getAutofillId(), b21Var.g);
                Object obj = b21Var.d.d.get(f21.s);
                if (obj == null) {
                    obj = null;
                }
                List list = (List) obj;
                if (list != null && (strO = yi0.o(list, "\n")) != null) {
                    builderM.setValue("android:text", TranslationRequestValue.forText(new k7(strO, null, null, null)));
                    consumer.accept(builderM.build());
                }
            }
        }
    }

    public final void c(a aVar, LongSparseArray<ViewTranslationResponse> longSparseArray) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (g60.p(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            a(aVar, longSparseArray);
        } else {
            aVar.d.post(new w1(1, aVar, longSparseArray));
        }
    }
}
