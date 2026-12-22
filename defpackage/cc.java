package defpackage;

import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cc implements xc {
    public final /* synthetic */ int a;
    public final /* synthetic */ ad b;

    public /* synthetic */ cc(ad adVar, int i) {
        this.a = i;
        this.b = adVar;
    }

    @Override // defpackage.xc
    public void b(boolean z) {
        switch (this.a) {
            case 0:
                this.b.x(z, "comp_mirror_front");
                break;
            case 1:
                this.b.x(z, "full_resolution");
                break;
            case 2:
                this.b.x(z, "cap_smart_hdr");
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                this.b.x(z, "pixel_binning");
                break;
            case 4:
                this.b.x(z, "ois_enabled");
                break;
            case 5:
                this.b.x(z, "feat_post_video_stab");
                break;
            case 6:
                this.b.x(z, "feat_scan_qr");
                break;
            case 7:
                this.b.x(z, "rec_open_gate");
                break;
            case 8:
                this.b.x(z, "feat_detected_text");
                break;
            case 9:
                this.b.x(z, "feat_lens_correction");
                break;
            case 10:
                this.b.x(z, "feat_macro_control");
                break;
            case 11:
                this.b.x(z, "pres_camera_mode");
                break;
            case 12:
                this.b.x(z, "pres_creative_controls");
                break;
            case 13:
                this.b.x(z, "pres_depth_control");
                break;
            case 14:
                this.b.x(z, "pres_exposure_adjustment");
                break;
            case 15:
                this.b.x(z, "hevc_video");
                break;
            case 16:
                this.b.x(z, "hdr_video");
                break;
            case 17:
                this.b.x(z, "heif_image");
                break;
            case 18:
                this.b.x(z, "ten_bit_photo");
                break;
            case 19:
                this.b.x(z, "raw_image");
                break;
            case 20:
                this.b.x(z, "ultra_hdr_image");
                break;
            case 21:
                this.b.x(z, "comp_grid");
                break;
            case 22:
            case 23:
            case 24:
            default:
                this.b.x(z, "comp_level");
                break;
            case 25:
                ad adVar = this.b;
                adVar.x(z, "rec_open_gate");
                adVar.post(new dc(adVar, 13));
                break;
            case 26:
                ad adVar2 = this.b;
                adVar2.getClass();
                s61.e = z;
                s61.c(adVar2.getContext());
                break;
        }
    }
}
