package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.ColorSpaceTransform;
import android.hardware.camera2.params.Face;
import android.hardware.camera2.params.RggbChannelVector;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class ci0 extends CameraCaptureSession.CaptureCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ ci0(MainActivity mainActivity, int i) {
        this.a = i;
        this.b = mainActivity;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        Integer num;
        Integer numValueOf;
        int i;
        Integer num2;
        Float f;
        RectF[] rectFArr;
        Rect rect;
        Cif cif;
        Integer num3;
        int i2 = 15;
        switch (this.a) {
            case 0:
                this.b.ub.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
                if (this.b.c3) {
                    try {
                        Integer num4 = (Integer) totalCaptureResult.get(CaptureResult.SENSOR_SENSITIVITY);
                        Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME);
                        if (num4 != null && num4.intValue() > 0 && l != null && l.longValue() > 0) {
                            this.b.a3 = num4.intValue();
                            this.b.b3 = l.longValue();
                            break;
                        }
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                MainActivity mainActivity = this.b;
                mainActivity.u1++;
                if (mainActivity.q2) {
                    mainActivity.k1 = SystemClock.uptimeMillis();
                }
                try {
                    Long l2 = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
                    if (l2 != null && l2.longValue() > 0) {
                        if (mainActivity.k4 == 0 || l2.longValue() < mainActivity.k4) {
                            mainActivity.k4 = l2.longValue();
                            mainActivity.l4 = 0;
                        } else {
                            int i3 = mainActivity.l4 + 1;
                            mainActivity.l4 = i3;
                            if (i3 >= 16) {
                                long jLongValue = l2.longValue() - mainActivity.k4;
                                if (jLongValue > 50000000) {
                                    mainActivity.m4 = (float) ((((double) i3) * 1.0E9d) / jLongValue);
                                }
                                mainActivity.k4 = l2.longValue();
                                mainActivity.l4 = 0;
                                if (mainActivity.Z6) {
                                    mainActivity.k.post(new qg0(mainActivity, i2));
                                }
                            }
                        }
                    }
                } catch (Exception unused2) {
                }
                sv0 sv0Var = mainActivity.E3;
                if (sv0Var != null) {
                    try {
                        Long l3 = (Long) totalCaptureResult.get(CaptureResult.SENSOR_ROLLING_SHUTTER_SKEW);
                        if (l3 != null && l3.longValue() > 0) {
                            long jLongValue2 = l3.longValue();
                            if (jLongValue2 > 0 && jLongValue2 <= 35000000) {
                                sv0Var.P = jLongValue2;
                            }
                        }
                        Long l4 = (Long) totalCaptureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME);
                        if (l4 != null && l4.longValue() > 0) {
                            long jLongValue3 = l4.longValue();
                            if (jLongValue3 > 0 && jLongValue3 <= 66000000) {
                                long j = sv0Var.Q;
                                if (j > 0) {
                                    jLongValue3 = ((jLongValue3 - j) / 4) + j;
                                }
                                sv0Var.Q = jLongValue3;
                            }
                        }
                        break;
                    } catch (Exception unused3) {
                    }
                }
                r61 r61Var = mainActivity.F3;
                if (r61Var != null) {
                    try {
                        Integer num5 = (Integer) totalCaptureResult.get(CaptureResult.LENS_OPTICAL_STABILIZATION_MODE);
                        if (num5 != null) {
                            r61Var.A(num5.intValue() == 1);
                        }
                        break;
                    } catch (Exception unused4) {
                    }
                }
                CaptureResult.Key key = MainActivity.Gb;
                if (mainActivity.F6 == null) {
                    try {
                        ColorSpaceTransform colorSpaceTransform = (ColorSpaceTransform) totalCaptureResult.get(CaptureResult.COLOR_CORRECTION_TRANSFORM);
                        if (colorSpaceTransform != null) {
                            mainActivity.G6 = colorSpaceTransform;
                        }
                        RggbChannelVector rggbChannelVector = (RggbChannelVector) totalCaptureResult.get(CaptureResult.COLOR_CORRECTION_GAINS);
                        if (rggbChannelVector != null) {
                            mainActivity.H6 = rggbChannelVector;
                        }
                        break;
                    } catch (Exception unused5) {
                    }
                }
                if (mainActivity.i3) {
                    try {
                        Integer num6 = (Integer) totalCaptureResult.get(CaptureResult.SENSOR_SENSITIVITY);
                        Long l5 = (Long) totalCaptureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME);
                        if (num6 != null && num6.intValue() > 0 && l5 != null && l5.longValue() > 0) {
                            mainActivity.a3 = num6.intValue();
                            mainActivity.b3 = l5.longValue();
                        }
                        break;
                    } catch (Exception unused6) {
                    }
                }
                if (!mainActivity.q2 && mainActivity.S2 == 1) {
                    Integer num7 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE);
                    mainActivity.o3 = num7 != null && num7.intValue() == 4;
                }
                if (mainActivity.E && (num3 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE)) != null && (num3.intValue() == 4 || num3.intValue() == 5)) {
                    mainActivity.E = false;
                    mainActivity.j.removeCallbacks(mainActivity.G);
                    if (!mainActivity.F4) {
                        mainActivity.s3();
                    }
                }
                if (!mainActivity.q2) {
                    Integer num8 = (Integer) totalCaptureResult.get(CaptureResult.SENSOR_SENSITIVITY);
                    Long l6 = (Long) totalCaptureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME);
                    if (num8 != null && num8.intValue() > 0) {
                        mainActivity.c5 = num8.intValue();
                    }
                    if (l6 != null && l6.longValue() > 0) {
                        mainActivity.d5 = l6.longValue();
                    }
                    if (mainActivity.U4) {
                        Float f2 = (Float) totalCaptureResult.get(CaptureResult.LENS_FOCUS_DISTANCE);
                        if (f2 != null && f2.floatValue() >= 0.0f) {
                            mainActivity.e5 = f2.floatValue();
                        }
                        Float f3 = (Float) totalCaptureResult.get(CaptureResult.LENS_FOCAL_LENGTH);
                        Float f4 = (Float) totalCaptureResult.get(CaptureResult.LENS_APERTURE);
                        if (f3 != null && f3.floatValue() > 0.0f) {
                            mainActivity.f5 = f3.floatValue();
                        }
                        if (f4 != null && f4.floatValue() > 0.0f) {
                            mainActivity.g5 = f4.floatValue();
                        }
                    }
                }
                if (mainActivity.o1() && mainActivity.v2 >= 1 && mainActivity.z2 && mainActivity.E3 != null) {
                    try {
                        Face[] faceArr = (Face[]) totalCaptureResult.get(CaptureResult.STATISTICS_FACES);
                        CameraCharacteristics cameraCharacteristics = mainActivity.q;
                        pi0 pi0Var = mainActivity.e0;
                        if (faceArr != null && faceArr.length > 0 && cameraCharacteristics != null && pi0Var != null && (rect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE)) != null && rect.width() > 0 && rect.height() > 0) {
                            Face face = faceArr[0];
                            int iWidth = face.getBounds().width() * face.getBounds().height();
                            for (int i4 = 1; i4 < faceArr.length; i4++) {
                                Rect bounds = faceArr[i4].getBounds();
                                int iHeight = bounds.height() * bounds.width();
                                if (iHeight > iWidth) {
                                    face = faceArr[i4];
                                    iWidth = iHeight;
                                }
                            }
                            Rect bounds2 = face.getBounds();
                            float fExactCenterX = bounds2.exactCenterX() / rect.width();
                            float fExactCenterY = bounds2.exactCenterY() / rect.height();
                            int i5 = pi0Var.b;
                            if (i5 != 0) {
                                fExactCenterY = 1.0f - fExactCenterY;
                            }
                            if (i5 == 0) {
                                fExactCenterX = 1.0f - fExactCenterX;
                            }
                            float fHeight = bounds2.height() / rect.height();
                            float fWidth = bounds2.width() / rect.width();
                            mainActivity.E2.o(fExactCenterY, fExactCenterX, fHeight, fWidth);
                            if (SystemClock.uptimeMillis() > mainActivity.B2) {
                                int i6 = mainActivity.E2.J.a;
                                if (!(i6 == 2 || i6 == 3)) {
                                    int i7 = mainActivity.v2;
                                    if (i7 == 1) {
                                        mainActivity.D2.c(fExactCenterY, fExactCenterX, fHeight, fWidth);
                                    } else if (i7 == 2 && (cif = mainActivity.I2) != null) {
                                        cif.k(fExactCenterY, fExactCenterX);
                                    }
                                }
                            }
                        }
                    } catch (Exception unused7) {
                    }
                }
                if (mainActivity.Qa && mainActivity.Xa != null && !mainActivity.q2) {
                    try {
                        Face[] faceArr2 = (Face[]) totalCaptureResult.get(CaptureResult.STATISTICS_FACES);
                        CameraCharacteristics cameraCharacteristics2 = mainActivity.q;
                        pi0 pi0Var2 = mainActivity.e0;
                        Rect rect2 = cameraCharacteristics2 != null ? (Rect) cameraCharacteristics2.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE) : null;
                        if (faceArr2 == null || faceArr2.length <= 0 || rect2 == null || rect2.width() <= 0 || rect2.height() <= 0 || pi0Var2 == null) {
                            rectFArr = null;
                        } else {
                            rectFArr = new RectF[faceArr2.length];
                            for (int i8 = 0; i8 < faceArr2.length; i8++) {
                                Rect bounds3 = faceArr2[i8].getBounds();
                                float fWidth2 = bounds3.left / rect2.width();
                                float fHeight2 = bounds3.top / rect2.height();
                                float fWidth3 = bounds3.right / rect2.width();
                                float fHeight3 = bounds3.bottom / rect2.height();
                                if (pi0Var2.b == 0) {
                                    float f5 = 1.0f - fWidth2;
                                    fWidth2 = 1.0f - fWidth3;
                                    fWidth3 = f5;
                                } else {
                                    float f6 = 1.0f - fHeight3;
                                    fHeight3 = 1.0f - fHeight2;
                                    fHeight2 = f6;
                                }
                                rectFArr[i8] = new RectF(Math.max(0.0f, Math.min(1.0f, fHeight2)), Math.max(0.0f, Math.min(1.0f, fWidth2)), Math.max(0.0f, Math.min(1.0f, fHeight3)), Math.max(0.0f, Math.min(1.0f, fWidth3)));
                            }
                        }
                        b2 b2Var = mainActivity.Xa;
                        float f7 = mainActivity.l5;
                        float f8 = mainActivity.k2;
                        b2Var.u0 = rectFArr;
                        b2Var.v0 = f7;
                        if (f8 > 0.2f) {
                            b2Var.j0 = f8;
                        }
                        break;
                    } catch (Exception unused8) {
                    }
                }
                pi0 pi0Var3 = mainActivity.e0;
                if (Build.VERSION.SDK_INT < 30 || !mainActivity.N2 || mainActivity.h2 || pi0Var3 == null || pi0Var3 != mainActivity.W || pi0Var3.e >= 0.96f || mainActivity.E1.contains(pi0Var3.a) || mainActivity.Z != null || mainActivity.i0 || mainActivity.k2 >= 0.88f) {
                    mainActivity.G1 = 0;
                } else {
                    try {
                        f = (Float) totalCaptureResult.get(CaptureResult.CONTROL_ZOOM_RATIO);
                    } catch (Exception unused9) {
                        f = null;
                    }
                    if (f == null || f.floatValue() < 0.97f) {
                        mainActivity.G1 = 0;
                    } else {
                        int i9 = mainActivity.G1 + 1;
                        mainActivity.G1 = i9;
                        if (i9 >= 10) {
                            mainActivity.G1 = 0;
                            mainActivity.k.post(new w1(29, this, pi0Var3));
                        }
                    }
                }
                if (mainActivity.q2 || mainActivity.Z6) {
                    Integer num9 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_VIDEO_STABILIZATION_MODE);
                    Integer num10 = (Integer) totalCaptureResult.get(CaptureResult.LENS_OPTICAL_STABILIZATION_MODE);
                    r61 r61Var2 = mainActivity.F3;
                    if (r61Var2 != null && num10 != null) {
                        r61Var2.A(num10.intValue() == 1);
                    }
                    CameraCharacteristics cameraCharacteristics3 = mainActivity.q;
                    if (!mainActivity.q2 || mainActivity.W3 || (!((i = mainActivity.t2) == 0 || i == 1) || mainActivity.r3 || cameraCharacteristics3 == null || mainActivity.h5(cameraCharacteristics3) || mainActivity.B5 > 2 || mainActivity.c7 == null)) {
                        mainActivity.v3 = 0;
                    } else {
                        try {
                            num2 = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE);
                        } catch (Exception unused10) {
                            num2 = null;
                        }
                        if (num2 == null || num2.intValue() < 1 || num9 == null || num9.intValue() != 0) {
                            mainActivity.v3 = 0;
                        } else {
                            int i10 = mainActivity.v3 + 1;
                            mainActivity.v3 = i10;
                            if (i10 >= 15) {
                                mainActivity.v3 = 0;
                                mainActivity.r3 = true;
                                Log.w("SmoothCam", "HAL silently dropped VIDEO_STABILIZATION_MODE=1 -> engaging Gyro SoftEis");
                                mainActivity.m4();
                            }
                        }
                    }
                    String str = "n/a";
                    try {
                        Integer num11 = (Integer) totalCaptureResult.get(MainActivity.Gb);
                        if (num11 != null) {
                            str = "qcomEIS=" + num11;
                        } else {
                            int[] iArr = (int[]) totalCaptureResult.get(MainActivity.Hb);
                            if (iArr != null) {
                                str = "anti=" + MainActivity.E1(iArr);
                            } else {
                                try {
                                    numValueOf = (Integer) totalCaptureResult.get(MainActivity.Ib);
                                } catch (Exception unused11) {
                                    numValueOf = null;
                                }
                                if (numValueOf == null) {
                                    try {
                                        int[] iArr2 = (int[]) totalCaptureResult.get(MainActivity.Jb);
                                        if (iArr2 != null && iArr2.length > 0) {
                                            numValueOf = Integer.valueOf(iArr2[0]);
                                        }
                                        break;
                                    } catch (Exception unused12) {
                                    }
                                }
                                if (numValueOf != null) {
                                    str = "mtkRec=" + numValueOf;
                                }
                            }
                        }
                        break;
                    } catch (Exception unused13) {
                    }
                    Integer num12 = mainActivity.T6;
                    if ((num9 == num12 || (num9 != null && num9.equals(num12))) && (num10 == (num = mainActivity.U6) || (num10 != null && num10.equals(num)))) {
                        String str2 = mainActivity.V6;
                        if (str != str2) {
                            if (str != null && str.equals(str2)) {
                            }
                        }
                    }
                    mainActivity.T6 = num9;
                    mainActivity.U6 = num10;
                    mainActivity.V6 = str;
                    if (mainActivity.Z6) {
                        mainActivity.k.post(new qg0(mainActivity, 16));
                    }
                }
                break;
        }
    }
}
