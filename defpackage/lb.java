package defpackage;

import android.os.Handler;
import android.os.Looper;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.LinkedHashMap;
import kotlin.text.CharDirectionality;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lb implements cx {
    public final /* synthetic */ int d;

    public /* synthetic */ lb(int i) {
        this.d = i;
    }

    @Override // defpackage.cx
    public final Object a() {
        switch (this.d) {
            case 0:
                return ie1.a;
            case 1:
                es esVar = CharDirectionality.f;
                int iP = wi0.P(ng.e0(esVar));
                if (iP < 16) {
                    iP = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iP);
                for (Object obj : esVar) {
                    linkedHashMap.put(Integer.valueOf(((CharDirectionality) obj).d), obj);
                }
                return linkedHashMap;
            case 2:
                return new Handler(Looper.getMainLooper());
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                return new l51(vi1.O(0.72f, 420.0f, null, 4), vi1.O(0.62f, 360.0f, null, 4), vi1.O(0.78f, 560.0f, null, 4), 0.96f);
            default:
                return new ld0();
        }
    }
}
