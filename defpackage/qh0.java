package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class qh0 implements SensorEventListener {
    public final /* synthetic */ int d;
    public final /* synthetic */ MainActivity e;

    public /* synthetic */ qh0(MainActivity mainActivity, int i) {
        this.d = i;
        this.e = mainActivity;
    }

    private final void a(Sensor sensor, int i) {
    }

    private final void b(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
        int i2 = this.d;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        b2 b2Var;
        switch (this.d) {
            case 0:
                MainActivity mainActivity = this.e;
                if (mainActivity.Qa && (b2Var = mainActivity.Xa) != null) {
                    long j = mainActivity.k5;
                    if (j != 0) {
                        float f = (sensorEvent.timestamp - j) * 1.0E-9f;
                        float[] fArr = sensorEvent.values;
                        float f2 = fArr[0];
                        float f3 = fArr[1];
                        if (b2Var.g && b2Var.i0 && f > 0.0f && f <= 0.2f) {
                            float fMax = Math.max(0.5f, b2Var.j0);
                            b2Var.o0 = ((f3 * f) / (1.05f / fMax)) + b2Var.o0;
                            b2Var.p0 = ((f2 * f) / (1.4f / fMax)) + b2Var.p0;
                        }
                    }
                    this.e.k5 = sensorEvent.timestamp;
                } else {
                    mainActivity.k5 = 0L;
                }
                break;
            default:
                MainActivity mainActivity2 = this.e;
                if ((mainActivity2.A4 || mainActivity2.Qa) && mainActivity2.h7 != null) {
                    float[] fArr2 = sensorEvent.values;
                    double degrees = Math.toDegrees(Math.atan2(fArr2[0], fArr2[1]));
                    float fRound = (float) (degrees - (Math.round(degrees / 90.0d) * 90.0d));
                    this.e.l5 = fRound;
                    MainActivity mainActivity3 = this.e;
                    if (mainActivity3.A4) {
                        mainActivity3.h7.setTiltDegrees(fRound);
                    }
                }
                break;
        }
    }
}
