package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class nd0 {
    public static final p71 a;
    public static final fv0 b;
    public static final String c;

    static {
        p71 p71VarN = od1.n(new ld0());
        a = p71VarN;
        b = new fv0(p71VarN);
        c = "uniform shader content;\nuniform float2 uSize;\nuniform float uRadius;\nuniform float uRefract;\nfloat sdRoundRect(float2 p, float2 b, float r) {\n    float2 q = abs(p) - b + float2(r);\n    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;\n}\nhalf4 main(float2 fragCoord) {\n    float2 halfSize = uSize * 0.5;\n    float2 p = fragCoord - halfSize;\n    float minHalf = min(halfSize.x, halfSize.y);\n    float r = min(uRadius, minHalf);\n    float d = sdRoundRect(p, halfSize, r);\n    float edgeDist = max(0.0, -d);\n    float bezel = clamp(minHalf * 0.88, 9.0, 32.0);\n    if (edgeDist >= bezel || uRefract <= 0.1) {\n        half4 flatCol = content.eval(fragCoord);\n        half lumaF = dot(flatCol.rgb, half3(0.299, 0.587, 0.114));\n        flatCol.rgb = clamp(mix(half3(lumaF), flatCol.rgb, half(1.16)), half3(0.0), half3(1.0));\n        return flatCol;\n    }\n    // Normalized inward position t: 0 at outer rim -> 1 at flat glass top\n    float t = clamp(edgeDist / bezel, 0.004, 0.996);\n    float om = 1.0 - t;\n    float om2 = om * om;\n    float base = max(0.0004, 1.0 - om2 * om2);\n    float h = pow(base, 0.25);\n    float dh = min(16.0, (om2 * om) * pow(base, -0.75));\n    // Exact Snell's Law refraction calibrated to millkivey/liquid-glass (IOR = 1.50, bold optical bevel)\n    float depth = uRefract * 1.72;\n    float gap = uRefract * 0.74;\n    float slope = min(16.0, dh * (depth / bezel));\n    float a = atan(slope);\n    float b = asin(clamp(sin(a) / 1.50, -0.99, 0.99));\n    float bend = min((h * depth + gap) * tan(a - b), minHalf * 0.92);\n    // Smooth corner normal r2 prevents 45-degree diagonal miter creases when bezel > r\n    float r2 = min(max(r, bezel), minHalf);\n    float eps = 1.25;\n    float gx = sdRoundRect(p + float2(eps, 0.0), halfSize, r2) - sdRoundRect(p - float2(eps, 0.0), halfSize, r2);\n    float gy = sdRoundRect(p + float2(0.0, eps), halfSize, r2) - sdRoundRect(p - float2(0.0, eps), halfSize, r2);\n    float2 grad = float2(gx, gy);\n    float glen = length(grad);\n    float2 n = glen > 0.0001 ? (grad / glen) : float2(0.0, 0.0);\n    float2 uv = fragCoord - n * bend;\n    // Tangential chromatic dispersion along curved rim (millkivey turn-map optics)\n    float2 tangent = float2(n.y, -n.x);\n    float ft = clamp((t - 0.54) / 0.46, 0.0, 1.0);\n    float dispFade = 1.0 - ft * ft * (3.0 - 2.0 * ft);\n    float prism = dispFade * (0.42 + min(1.85, bend * 0.11));\n    float2 dispVec = tangent * prism + n * (prism * 0.30);\n    float2 uvR = clamp(uv - dispVec, float2(0.0), uSize);\n    float2 uvG = clamp(uv, float2(0.0), uSize);\n    float2 uvB = clamp(uv + dispVec, float2(0.0), uSize);\n    half rCh = content.eval(uvR).r;\n    half gCh = content.eval(uvG).g;\n    half bCh = content.eval(uvB).b;\n    half4 col = half4(rCh, gCh, bCh, 1.0);\n    half luma = dot(col.rgb, half3(0.299, 0.587, 0.114));\n    col.rgb = mix(half3(luma), col.rgb, half(1.16));\n    // Directional crystal rim catchlight + opposite exit bounce + subtle contact hairline (millkivey paint.js)\n    float f = dot(n, normalize(float2(-0.35, -0.94)));\n    float lit = (f > 0.0 ? 1.0 : 0.68) * pow(abs(f), 1.6);\n    float uLine = (edgeDist / 1.25 - 0.75) / 0.62;\n    float rimLine = 0.21 * exp(-(uLine * uLine)) * (0.24 + 0.76 * lit);\n    float uGlow = max(0.0, edgeDist - 0.85) / 3.0;\n    float rimGlow = 0.045 * exp(-(uGlow * uGlow)) * lit;\n    float uShade = (edgeDist + 0.2) / 0.55;\n    float contactShade = 0.075 * exp(-(uShade * uShade));\n    float hi = rimLine + rimGlow - rimLine * rimGlow;\n    col.rgb = clamp(col.rgb * (1.0 - contactShade) + half3(hi), half3(0.0), half3(1.0));\n    return col;\n}\n";
    }

    public static final void a() {
        p71 p71Var;
        Object value;
        do {
            p71Var = a;
            value = p71Var.getValue();
        } while (!p71Var.i(value, ld0.a((ld0) value, null, 0, 0, 0, 0.0f, 0, false, true, 255)));
    }

    public static final void b(float f) {
        p71 p71Var;
        Object value;
        float fM = vn0.m(f, 0.78f, 1.15f);
        do {
            p71Var = a;
            value = p71Var.getValue();
        } while (!p71Var.i(value, ld0.a((ld0) value, null, 0, 0, 0, fM, 0, false, false, 495)));
    }
}
