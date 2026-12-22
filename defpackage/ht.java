package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Handler;
import android.provider.MediaStore;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ht implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ vt e;

    public /* synthetic */ ht(vt vtVar, int i) {
        this.d = i;
        this.e = vtVar;
    }

    /* JADX WARN: Code duplicated, block: B:180:0x0484 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:181:0x0486 A[Catch: all -> 0x0489, TRY_LEAVE, TryCatch #3 {all -> 0x0489, blocks: (B:124:0x03a2, B:172:0x0475, B:181:0x0486, B:179:0x0483, B:178:0x0480, B:174:0x047a, B:126:0x03b9, B:128:0x03bf, B:143:0x03f4, B:144:0x03f7, B:147:0x03ff, B:148:0x0404, B:150:0x040e, B:153:0x0414, B:167:0x0434, B:169:0x0439, B:171:0x0472, B:164:0x0430, B:163:0x042d, B:139:0x03ed, B:138:0x03ea), top: B:198:0x03a2, inners: #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x010b  */
    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmapDecodeStream;
        Bitmap bitmap;
        vt vtVar;
        int i;
        int i2;
        int i3;
        switch (this.d) {
            case 0:
                vt vtVar2 = this.e;
                rs.k(vtVar2.getContext());
                mh0 mh0Var = vtVar2.d;
                if (mh0Var != null) {
                    mh0Var.c();
                    return;
                }
                return;
            case 1:
                vt vtVar3 = this.e;
                Context context = vtVar3.getContext();
                Bitmap bitmap2 = null;
                try {
                    Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_id"}, null, null, "date_added DESC");
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                Uri uriWithAppendedPath = Uri.withAppendedPath(uri, String.valueOf(cursorQuery.getLong(0)));
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                int i4 = 1;
                                options.inJustDecodeBounds = true;
                                InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uriWithAppendedPath);
                                if (inputStreamOpenInputStream != null) {
                                    try {
                                        BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                                        break;
                                    } catch (Throwable th) {
                                        try {
                                            inputStreamOpenInputStream.close();
                                            throw th;
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                            throw th;
                                        }
                                    }
                                }
                                if (inputStreamOpenInputStream != null) {
                                    inputStreamOpenInputStream.close();
                                }
                                int i5 = options.outWidth;
                                int i6 = options.outHeight;
                                if (i5 > 0 && i6 > 0) {
                                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                                    while (true) {
                                        int i7 = i4 * 2;
                                        if (i5 / i7 >= 320 && i6 / i7 >= 200) {
                                            i4 = i7;
                                        }
                                    }
                                    options2.inSampleSize = i4;
                                    InputStream inputStreamOpenInputStream2 = context.getContentResolver().openInputStream(uriWithAppendedPath);
                                    if (inputStreamOpenInputStream2 != null) {
                                        try {
                                            bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options2);
                                            break;
                                        } catch (Throwable th3) {
                                            try {
                                                inputStreamOpenInputStream2.close();
                                                throw th3;
                                            } catch (Throwable th4) {
                                                th3.addSuppressed(th4);
                                                throw th3;
                                            }
                                        }
                                    } else {
                                        bitmapDecodeStream = null;
                                    }
                                    if (inputStreamOpenInputStream2 != null) {
                                        inputStreamOpenInputStream2.close();
                                    }
                                    if (bitmapDecodeStream != null) {
                                        float f = 320;
                                        float width = bitmapDecodeStream.getWidth();
                                        float f2 = 200;
                                        float height = bitmapDecodeStream.getHeight();
                                        float fMax = Math.max(f / width, f2 / height);
                                        float f3 = width * fMax;
                                        float f4 = height * fMax;
                                        float f5 = (f - f3) * 0.5f;
                                        float f6 = (f2 - f4) * 0.5f;
                                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(320, 200, Bitmap.Config.ARGB_8888);
                                        new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeStream, (Rect) null, new RectF(f5, f6, f3 + f5, f4 + f6), new Paint(2));
                                        if (bitmapCreateBitmap != bitmapDecodeStream) {
                                            bitmapDecodeStream.recycle();
                                        }
                                        cursorQuery.close();
                                        bitmap2 = bitmapCreateBitmap;
                                    } else if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                } else if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                            } else if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                        } catch (Throwable th5) {
                            try {
                                cursorQuery.close();
                                throw th5;
                            } catch (Throwable th6) {
                                th5.addSuppressed(th6);
                                throw th5;
                            }
                        }
                    } else if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (Throwable unused) {
                }
                Handler handler = vtVar3.e;
                if (bitmap2 != null) {
                    handler.post(new w1(8, vtVar3, bitmap2));
                    return;
                } else {
                    handler.post(new ht(vtVar3, 20));
                    return;
                }
            case 2:
                rs.k(this.e.getContext());
                return;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                rs.k(this.e.getContext());
                return;
            case 4:
                rs.k(this.e.getContext());
                return;
            case 5:
                this.e.l();
                return;
            case 6:
                rs.k(this.e.getContext());
                return;
            case 7:
                rs.k(this.e.getContext());
                return;
            case 8:
                rs.k(this.e.getContext());
                return;
            case 9:
                rs.k(this.e.getContext());
                return;
            case 10:
                rs.k(this.e.getContext());
                return;
            case 11:
                vt vtVar4 = this.e;
                rs.k(vtVar4.getContext());
                mh0 mh0Var2 = vtVar4.d;
                if (mh0Var2 != null) {
                    mh0Var2.c();
                    return;
                }
                return;
            case 12:
                rs.k(this.e.getContext());
                return;
            case 13:
                rs.k(this.e.getContext());
                return;
            case 14:
                rs.k(this.e.getContext());
                return;
            case 15:
                rs.k(this.e.getContext());
                return;
            case 16:
                rs.k(this.e.getContext());
                return;
            case 17:
                rs.k(this.e.getContext());
                return;
            case 18:
                rs.k(this.e.getContext());
                return;
            case 19:
                vt vtVar5 = this.e;
                vtVar5.v = false;
                if (!vtVar5.q || (bitmap = vtVar5.o) == null) {
                    bitmap = vtVar5.n;
                }
                Bitmap bitmap3 = bitmap;
                int i8 = vtVar5.s;
                Bitmap bitmap4 = vtVar5.p;
                if (i8 == 0) {
                    ps psVar = rs.e;
                    float f7 = psVar.a ? psVar.b : 1.0f;
                    if (bitmap3 != null && bitmap4 != null) {
                        int width2 = bitmap3.getWidth();
                        int height2 = bitmap3.getHeight();
                        if (width2 == bitmap4.getWidth() && height2 == bitmap4.getHeight()) {
                            int i9 = width2 * height2;
                            int[] iArr = new int[i9];
                            int[] iArr2 = new int[i9];
                            bitmap3.getPixels(iArr, 0, width2, 0, 0, width2, height2);
                            os osVar = new os();
                            float[] fArr = new float[3];
                            for (int i10 = 0; i10 < i9; i10++) {
                                int i11 = iArr[i10];
                                osVar.a(((i11 >> 16) & 255) * 0.003921569f, ((i11 >> 8) & 255) * 0.003921569f, (i11 & 255) * 0.003921569f, fArr);
                                iArr2[i10] = (rs.f(fArr[0] * 255.0f) << 16) | (-16777216) | (rs.f(fArr[1] * 255.0f) << 8) | rs.f(fArr[2] * 255.0f);
                            }
                            float f8 = f7 - 1.0f;
                            if (Math.abs(f8) > 0.05f) {
                                i3 = height2;
                                if (width2 > 4 && i3 > 4) {
                                    rs.b(iArr2, width2, i3, f8 * 0.55f);
                                }
                            } else {
                                i3 = height2;
                            }
                            bitmap4.setPixels(iArr2, 0, width2, 0, 0, width2, i3);
                        }
                    }
                } else {
                    ps psVar2 = rs.e;
                    if (bitmap3 == null || bitmap4 == null) {
                        vtVar = vtVar5;
                        vtVar5 = vtVar;
                    } else {
                        int width3 = bitmap3.getWidth();
                        int height3 = bitmap3.getHeight();
                        if (width3 == bitmap4.getWidth() && height3 == bitmap4.getHeight()) {
                            int i12 = width3 * height3;
                            int[] iArr3 = new int[i12];
                            int[] iArr4 = new int[i12];
                            bitmap3.getPixels(iArr3, 0, width3, 0, 0, width3, height3);
                            if (psVar2.a) {
                                float[] fArrD = rs.d(psVar2);
                                float fMax2 = 1.0f / Math.max(1, width3 - 1);
                                float fMax3 = 1.0f / Math.max(1, height3 - 1);
                                float f9 = psVar2.k;
                                float f10 = (0.65f * f9) + 1.0f;
                                float f11 = (psVar2.l * 0.45f) + 1.0f;
                                float f12 = 1.0f - (f9 * 0.7f);
                                int i13 = 0;
                                while (i13 < height3) {
                                    float f13 = ((i13 * fMax3) - 0.5f) * 1.42f;
                                    float f14 = f13 * f13;
                                    int i14 = i13 * width3;
                                    int i15 = 0;
                                    while (i15 < width3) {
                                        int i16 = i14 + i15;
                                        float f15 = fMax3;
                                        int i17 = iArr3[i16];
                                        float f16 = (i17 >> 16) & 255;
                                        vt vtVar6 = vtVar5;
                                        float f17 = (i17 >> 8) & 255;
                                        float f18 = i17 & 255;
                                        Bitmap bitmap5 = bitmap4;
                                        float f19 = (0.114f * f18) + (0.587f * f17) + (0.299f * f16);
                                        int i18 = height3;
                                        float f20 = f19 * 0.003921569f;
                                        float fJ = rs.j(fArrD, f20);
                                        float fE = f20 > 0.008f ? rs.e(fJ / f20, 0.78f, 1.85f) : 1.0f;
                                        float fA = fE > 1.0f ? z1.a(fE, 1.0f, 0.56f, 1.0f) : (fE * 0.1f) + 0.9f;
                                        float f21 = fJ * 255.0f;
                                        float fA2 = z1.a(f16, f19, fA, f21);
                                        float fA3 = z1.a(f17, f19, fA, f21);
                                        float fA4 = z1.a(f18, f19, fA, f21);
                                        float fMax4 = Math.max(fA2, Math.max(fA3, fA4));
                                        float fMax5 = ((Math.max(0.12f, 1.0f - ((fMax4 > 1.0f ? (fMax4 - Math.min(fA2, Math.min(fA3, fA4))) / fMax4 : 0.0f) * 0.82f)) * psVar2.f * 0.15f) + 1.0f) * psVar2.e;
                                        float fA5 = z1.a(fA2, f21, fMax5, f21) * f10;
                                        float fA6 = z1.a(fA3, f21, fMax5, f21) * f11;
                                        float fA7 = z1.a(fA4, f21, fMax5, f21) * f12;
                                        float f22 = psVar2.m;
                                        if (f22 > 0.005f) {
                                            float f23 = ((i15 * fMax2) - 0.5f) * 1.42f;
                                            float fE2 = 1.0f - rs.e(((((f23 * f23) + f14) - 0.14f) * f22) * 1.35f, 0.0f, 0.55f);
                                            fA5 *= fE2;
                                            fA6 *= fE2;
                                            fA7 *= fE2;
                                        }
                                        iArr4[i16] = (rs.f(fA6) << 8) | (rs.f(fA5) << 16) | (-16777216) | rs.f(fA7);
                                        i15++;
                                        fMax3 = f15;
                                        vtVar5 = vtVar6;
                                        height3 = i18;
                                        bitmap4 = bitmap5;
                                        fArrD = fArrD;
                                        width3 = width3;
                                    }
                                    i13++;
                                    fMax3 = fMax3;
                                }
                                vtVar = vtVar5;
                                Bitmap bitmap6 = bitmap4;
                                int i19 = width3;
                                int i20 = height3;
                                float fA8 = z1.a(psVar2.c, 1.0f, 0.3f, (psVar2.b - 1.0f) * 0.5f);
                                if (Math.abs(fA8) > 0.04f) {
                                    i2 = i19;
                                    i = i20;
                                    if (i2 > 4 && i > 4) {
                                        rs.b(iArr4, i2, i, fA8);
                                    }
                                } else {
                                    i = i20;
                                    i2 = i19;
                                }
                                bitmap6.setPixels(iArr4, 0, i2, 0, 0, i2, i);
                            } else {
                                bitmap4.setPixels(iArr3, 0, width3, 0, 0, width3, height3);
                            }
                        } else {
                            vtVar = vtVar5;
                        }
                        vtVar5 = vtVar;
                    }
                    tt ttVar = vtVar5.w;
                    if (ttVar != null) {
                        ttVar.invalidate();
                    }
                }
                vtVar5.k();
                return;
            default:
                vt vtVar7 = this.e;
                vtVar7.q = false;
                vtVar7.o();
                return;
        }
    }
}
