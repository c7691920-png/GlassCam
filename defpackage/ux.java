package defpackage;

import android.app.AlertDialog;
import android.app.TimePickerDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Parcelable;
import android.widget.FrameLayout;
import android.widget.TimePicker;
import android.widget.Toast;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ux implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ GalleryActivity e;

    public /* synthetic */ ux(GalleryActivity galleryActivity, int i) {
        this.d = i;
        this.e = galleryActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        GalleryActivity galleryActivity = this.e;
        switch (this.d) {
            case 0:
                int[] iArr = GalleryActivity.f4;
                h00 h00VarO = galleryActivity.o();
                if (h00VarO == null) {
                    galleryActivity.j0(false);
                } else {
                    long timeInMillis = galleryActivity.g2.getTimeInMillis();
                    h00VarO.e = timeInMillis;
                    SharedPreferences.Editor editorEdit = galleryActivity.getSharedPreferences("smoothcam_gallery", 0).edit();
                    StringBuilder sb = new StringBuilder("adj_date_");
                    Uri uri = h00VarO.a;
                    sb.append(uri.toString());
                    editorEdit.putLong(sb.toString(), timeInMillis).putString("adj_tz_" + uri.toString(), galleryActivity.i2.getID()).apply();
                    Date date = new Date(timeInMillis);
                    galleryActivity.B0.setText(galleryActivity.w(timeInMillis));
                    galleryActivity.C0.setText(galleryActivity.Q3.format(date));
                    if (galleryActivity.I1) {
                        galleryActivity.P(h00VarO);
                    }
                    if (!h00VarO.d && !h00VarO.b()) {
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
                        simpleDateFormat.setTimeZone(galleryActivity.i2);
                        galleryActivity.f.execute(new y1(galleryActivity, h00VarO, simpleDateFormat.format(date), 4));
                    }
                    yh.m(galleryActivity.Q1, 1);
                    Toast.makeText(galleryActivity, m20.e("Tanggal & waktu diperbarui"), 0).show();
                    galleryActivity.j0(false);
                }
                break;
            case 1:
                int[] iArr2 = GalleryActivity.f4;
                galleryActivity.getClass();
                String[] strArr = (String[]) Arrays.copyOf(new DateFormatSymbols(m20.b()).getMonths(), 12);
                int i = Calendar.getInstance().get(1);
                String[] strArr2 = {String.valueOf(i - 2), String.valueOf(i - 1), String.valueOf(i), String.valueOf(i + 1), String.valueOf(i + 2)};
                new AlertDialog.Builder(galleryActivity).setTitle(m20.e("Pilih Tahun")).setItems(strArr2, new ey(galleryActivity, strArr2, strArr, 1)).show();
                break;
            case 2:
                galleryActivity.h2.add(2, -1);
                galleryActivity.V();
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                galleryActivity.u3.setVisibility(8);
                galleryActivity.u3.setScaleX(1.0f);
                galleryActivity.u3.setScaleY(1.0f);
                galleryActivity.u3.setAlpha(1.0f);
                galleryActivity.g0(true);
                break;
            case 4:
                galleryActivity.h2.add(2, 1);
                galleryActivity.V();
                break;
            case 5:
                final GalleryActivity galleryActivity2 = this.e;
                new TimePickerDialog(galleryActivity2, new TimePickerDialog.OnTimeSetListener() { // from class: gy
                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                    public final void onTimeSet(TimePicker timePicker, int i2, int i3) {
                        GalleryActivity galleryActivity3 = galleryActivity2;
                        galleryActivity3.g2.set(11, i2);
                        galleryActivity3.g2.set(12, i3);
                        galleryActivity3.H0();
                    }
                }, galleryActivity2.g2.get(11), galleryActivity2.g2.get(12), true).show();
                break;
            case 6:
                int[] iArr3 = GalleryActivity.f4;
                galleryActivity.getClass();
                new AlertDialog.Builder(galleryActivity).setTitle(m20.e("Time Zone")).setItems(new String[]{"Jakarta (WIB, UTC+7)", "Makassar (WITA, UTC+8)", "Jayapura (WIT, UTC+9)", "Singapore (UTC+8)", "Tokyo (UTC+9)", "Seoul (UTC+9)", "London (UTC+0/+1)", "New York (EST/EDT)", "Los Angeles (PST/PDT)", "UTC"}, new dy(galleryActivity, new String[]{"Asia/Jakarta", "Asia/Makassar", "Asia/Jayapura", "Asia/Singapore", "Asia/Tokyo", "Asia/Seoul", "Europe/London", "America/New_York", "America/Los_Angeles", "UTC"}, 0)).show();
                break;
            case 7:
                int[] iArr4 = GalleryActivity.f4;
                galleryActivity.c0(true);
                break;
            case 8:
                int[] iArr5 = GalleryActivity.f4;
                galleryActivity.c0(true);
                break;
            case 9:
                int[] iArr6 = GalleryActivity.f4;
                galleryActivity.o0(2, false);
                galleryActivity.h0(true);
                galleryActivity.l0(false);
                break;
            case 10:
                int[] iArr7 = GalleryActivity.f4;
                galleryActivity.r0(true);
                break;
            case 11:
                HashSet hashSet = galleryActivity.Z2;
                if (!hashSet.isEmpty()) {
                    ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                    for (h00 h00Var : galleryActivity.q) {
                        if (hashSet.contains(h00Var.a.toString())) {
                            arrayList.add(h00Var.a);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        try {
                            Intent intent = new Intent(arrayList.size() == 1 ? "android.intent.action.SEND" : "android.intent.action.SEND_MULTIPLE");
                            intent.setType("*/*");
                            if (arrayList.size() == 1) {
                                intent.putExtra("android.intent.extra.STREAM", arrayList.get(0));
                            } else {
                                intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                            }
                            intent.addFlags(1);
                            galleryActivity.startActivity(Intent.createChooser(intent, m20.e("Share")));
                        } catch (Exception unused) {
                            Toast.makeText(galleryActivity, m20.e("Gagal membagikan file"), 0).show();
                            return;
                        }
                        break;
                    }
                }
                break;
            case 12:
                HashSet hashSet2 = galleryActivity.Z2;
                if (!hashSet2.isEmpty()) {
                    boolean z = galleryActivity.H3 && galleryActivity.J3 == -3;
                    ArrayList<h00> arrayList2 = z ? galleryActivity.r : galleryActivity.q;
                    ArrayList arrayList3 = new ArrayList();
                    for (h00 h00Var2 : arrayList2) {
                        if (hashSet2.contains(h00Var2.a.toString())) {
                            arrayList3.add(h00Var2);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        if (z) {
                            new AlertDialog.Builder(galleryActivity).setTitle(m20.a("Permanently delete %d items?", Integer.valueOf(arrayList3.size()))).setNegativeButton(m20.e("Batal"), (DialogInterface.OnClickListener) null).setPositiveButton(m20.e("Hapus"), new oy(galleryActivity, arrayList3, 0)).show();
                        } else {
                            new AlertDialog.Builder(galleryActivity).setTitle(m20.a("Move %d items to Trash?", Integer.valueOf(arrayList3.size()))).setMessage(m20.e("Items in Recently Deleted are permanently deleted after 7 days.")).setNegativeButton(m20.e("Batal"), (DialogInterface.OnClickListener) null).setPositiveButton(m20.e("Hapus"), new oy(galleryActivity, arrayList3, 1)).show();
                        }
                        break;
                    }
                }
                break;
            case 13:
                int[] iArr8 = GalleryActivity.f4;
                galleryActivity.g0(true);
                break;
            case 14:
                int[] iArr9 = GalleryActivity.f4;
                galleryActivity.g0(true);
                break;
            case 15:
                galleryActivity.finish();
                break;
            case 16:
                int[] iArr10 = GalleryActivity.f4;
                galleryActivity.t0();
                break;
            case 17:
                galleryActivity.s0(!galleryActivity.Y2);
                break;
            case 18:
                if (galleryActivity.H3 && (frameLayout = galleryActivity.E2) != null) {
                    frameLayout.setVisibility(8);
                    break;
                }
                break;
            case 19:
                int[] iArr11 = GalleryActivity.f4;
                galleryActivity.g0(true);
                break;
            case 20:
                int[] iArr12 = GalleryActivity.f4;
                h00 h00VarO2 = galleryActivity.o();
                if (h00VarO2 != null) {
                    if (h00VarO2.a()) {
                        if (galleryActivity.b0) {
                            galleryActivity.z0();
                        } else {
                            galleryActivity.w0(h00VarO2);
                        }
                    } else if (h00VarO2.d) {
                        galleryActivity.F0();
                    } else {
                        galleryActivity.p0(true);
                    }
                    break;
                }
                break;
            case 21:
                int[] iArr13 = GalleryActivity.f4;
                galleryActivity.j0(true);
                break;
            case 22:
                if (galleryActivity.I1) {
                    galleryActivity.p0(false);
                }
                if (galleryActivity.t0) {
                    galleryActivity.f0();
                } else {
                    galleryActivity.n0();
                }
                break;
            case 23:
                int[] iArr14 = GalleryActivity.f4;
                galleryActivity.g0(true);
                break;
            case 24:
                galleryActivity.p0(!galleryActivity.I1);
                break;
            case 25:
                int[] iArr15 = GalleryActivity.f4;
                galleryActivity.g0(true);
                break;
            case 26:
                galleryActivity.K3 = !galleryActivity.K3;
                galleryActivity.W();
                galleryActivity.g0(true);
                break;
            case 27:
                ArrayList arrayListX = galleryActivity.x("", galleryActivity.J3, -1);
                if (!arrayListX.isEmpty()) {
                    galleryActivity.L(((Integer) (galleryActivity.J3 == -2 ? arrayListX.get(0) : r71.c(1, arrayListX))).intValue(), galleryActivity.w3);
                }
                break;
            case 28:
                int[] iArr16 = GalleryActivity.f4;
                galleryActivity.n(true);
                break;
            default:
                galleryActivity.K3 = !galleryActivity.K3;
                galleryActivity.W();
                break;
        }
    }
}
