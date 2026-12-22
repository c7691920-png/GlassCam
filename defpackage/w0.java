package defpackage;

import android.graphics.RuntimeShader;
import android.graphics.text.LineBreakConfig;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class w0 {
    public static /* synthetic */ RuntimeShader b() {
        return new RuntimeShader("uniform shader content;\nuniform float2 uCenter;\nuniform float2 uHalfSize;\nuniform float uRadius;\nuniform float uLift;\nfloat sdRoundRect(float2 p, float2 b, float r) {\n    float2 q = abs(p) - b + float2(r);\n    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;\n}\nhalf4 main(float2 fragCoord) {\n    if (uLift <= 0.005) return content.eval(fragCoord);\n    float2 p = fragCoord - uCenter;\n    float minHalf = min(uHalfSize.x, uHalfSize.y);\n    float r = min(uRadius, minHalf);\n    float d = sdRoundRect(p, uHalfSize, r);\n    if (d > 2.0) return content.eval(fragCoord);\n    float edgeDist = max(0.0, -d);\n    float bezel = clamp(minHalf * 0.90, 8.0, 24.0);\n    float t = clamp(edgeDist / bezel, 0.006, 0.994);\n    // Water-drop height profile (millkivey optics.js 'drop'): steep rim + gentle dome\n    float om = 1.0 - t;\n    float sq = sqrt(max(0.0004, 1.0 - om * om));\n    float h = 0.55 * sq + 0.45 * sin(t * 1.5707963);\n    float dh = min(14.0, 0.55 * (om / sq) + 0.706858 * cos(t * 1.5707963));\n    float depth = 16.0 * uLift;\n    float gap = 5.5 * uLift;\n    float a = atan(min(14.0, dh * (depth / bezel)));\n    float b = asin(clamp(sin(a) / 1.50, -0.99, 0.99));\n    float bend = min((h * depth + gap) * tan(a - b), minHalf * 0.85);\n    float r2 = min(max(r, bezel), minHalf);\n    float eps = 1.2;\n    float gx = sdRoundRect(p + float2(eps, 0.0), uHalfSize, r2) - sdRoundRect(p - float2(eps, 0.0), uHalfSize, r2);\n    float gy = sdRoundRect(p + float2(0.0, eps), uHalfSize, r2) - sdRoundRect(p - float2(0.0, eps), uHalfSize, r2);\n    float2 grad = float2(gx, gy);\n    float glen = length(grad);\n    float2 n = glen > 0.0001 ? (grad / glen) : float2(0.0, 0.0);\n    float mag = 1.0 - 0.13 * uLift;\n    float2 uv = uCenter + p * mag - n * bend;\n    float2 tangent = float2(n.y, -n.x);\n    float ft = clamp((t - 0.55) / 0.45, 0.0, 1.0);\n    float dispFade = 1.0 - ft * ft * (3.0 - 2.0 * ft);\n    float chroma = dispFade * (1.2 + min(3.0, bend * 0.24)) * uLift;\n    float2 dispVec = tangent * chroma + n * (chroma * 0.45);\n    half4 cR = content.eval(uv - dispVec);\n    half4 cG = content.eval(uv);\n    half4 cB = content.eval(uv + dispVec);\n    half alpha = max(max(cR.a, cG.a), cB.a);\n    return half4(cR.r, cG.g, cB.b, alpha);\n}\n");
    }

    public static /* synthetic */ RuntimeShader c(String str) {
        return new RuntimeShader(str);
    }

    public static /* synthetic */ LineBreakConfig.Builder d() {
        return new LineBreakConfig.Builder();
    }

    public static /* bridge */ /* synthetic */ DynamicRangeProfiles h(Object obj) {
        return (DynamicRangeProfiles) obj;
    }

    public static /* synthetic */ BoringLayout k(CharSequence charSequence, TextPaint textPaint, int i, Layout.Alignment alignment, float f, float f2, BoringLayout.Metrics metrics, boolean z, boolean z2, TextUtils.TruncateAt truncateAt, int i2) {
        return new BoringLayout(charSequence, textPaint, i, alignment, f, f2, metrics, z, truncateAt, i2, z2);
    }

    public static /* synthetic */ void n() {
    }
}
