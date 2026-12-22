package defpackage;

import android.graphics.ColorSpace;
import java.util.function.DoubleUnaryOperator;

/* JADX INFO: loaded from: classes.dex */
public abstract class bh {
    public static final ColorSpace a(yg ygVar) {
        ColorSpace.Rgb.TransferParameters transferParameters;
        ColorSpace.Rgb rgb;
        if (g60.p(ygVar, dh.c)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        if (g60.p(ygVar, dh.o)) {
            return ColorSpace.get(ColorSpace.Named.ACES);
        }
        if (g60.p(ygVar, dh.p)) {
            return ColorSpace.get(ColorSpace.Named.ACESCG);
        }
        if (g60.p(ygVar, dh.m)) {
            return ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        }
        if (g60.p(ygVar, dh.h)) {
            return ColorSpace.get(ColorSpace.Named.BT2020);
        }
        if (g60.p(ygVar, dh.g)) {
            return ColorSpace.get(ColorSpace.Named.BT709);
        }
        if (g60.p(ygVar, dh.r)) {
            return ColorSpace.get(ColorSpace.Named.CIE_LAB);
        }
        if (g60.p(ygVar, dh.q)) {
            return ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        }
        if (g60.p(ygVar, dh.i)) {
            return ColorSpace.get(ColorSpace.Named.DCI_P3);
        }
        if (g60.p(ygVar, dh.j)) {
            return ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        }
        if (g60.p(ygVar, dh.e)) {
            return ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        }
        if (g60.p(ygVar, dh.f)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        }
        if (g60.p(ygVar, dh.d)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        }
        if (g60.p(ygVar, dh.k)) {
            return ColorSpace.get(ColorSpace.Named.NTSC_1953);
        }
        if (g60.p(ygVar, dh.n)) {
            return ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        }
        if (g60.p(ygVar, dh.l)) {
            return ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        if (!(ygVar instanceof lx0)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        lx0 lx0Var = (lx0) ygVar;
        float[] fArrA = lx0Var.d.a();
        qc1 qc1Var = lx0Var.g;
        if (qc1Var != null) {
            transferParameters = new ColorSpace.Rgb.TransferParameters(qc1Var.b, qc1Var.c, qc1Var.d, qc1Var.e, qc1Var.f, qc1Var.g, qc1Var.a);
        } else {
            transferParameters = null;
        }
        if (transferParameters != null) {
            rgb = new ColorSpace.Rgb(ygVar.a, lx0Var.h, fArrA, transferParameters);
        } else {
            String str = ygVar.a;
            final kx0 kx0Var = lx0Var.l;
            final int i = 0;
            DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: zg
                @Override // java.util.function.DoubleUnaryOperator
                public final double applyAsDouble(double d) {
                    switch (i) {
                        case 0:
                            return ((Number) ((kx0) kx0Var).g(Double.valueOf(d))).doubleValue();
                        default:
                            return ((Number) ((kx0) kx0Var).g(Double.valueOf(d))).doubleValue();
                    }
                }
            };
            final kx0 kx0Var2 = lx0Var.o;
            final int i2 = 1;
            lx0 lx0Var2 = (lx0) ygVar;
            rgb = new ColorSpace.Rgb(str, lx0Var.h, fArrA, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: zg
                @Override // java.util.function.DoubleUnaryOperator
                public final double applyAsDouble(double d) {
                    switch (i2) {
                        case 0:
                            return ((Number) ((kx0) kx0Var2).g(Double.valueOf(d))).doubleValue();
                        default:
                            return ((Number) ((kx0) kx0Var2).g(Double.valueOf(d))).doubleValue();
                    }
                }
            }, lx0Var2.e, lx0Var2.f);
        }
        return rgb;
    }

    public static final yg b(final ColorSpace colorSpace) {
        yg1 yg1Var;
        int id = colorSpace.getId();
        if (id == ColorSpace.Named.SRGB.ordinal()) {
            return dh.c;
        }
        if (id == ColorSpace.Named.ACES.ordinal()) {
            return dh.o;
        }
        if (id == ColorSpace.Named.ACESCG.ordinal()) {
            return dh.p;
        }
        if (id == ColorSpace.Named.ADOBE_RGB.ordinal()) {
            return dh.m;
        }
        if (id == ColorSpace.Named.BT2020.ordinal()) {
            return dh.h;
        }
        if (id == ColorSpace.Named.BT709.ordinal()) {
            return dh.g;
        }
        if (id == ColorSpace.Named.CIE_LAB.ordinal()) {
            return dh.r;
        }
        if (id == ColorSpace.Named.CIE_XYZ.ordinal()) {
            return dh.q;
        }
        if (id == ColorSpace.Named.DCI_P3.ordinal()) {
            return dh.i;
        }
        if (id == ColorSpace.Named.DISPLAY_P3.ordinal()) {
            return dh.j;
        }
        if (id == ColorSpace.Named.EXTENDED_SRGB.ordinal()) {
            return dh.e;
        }
        if (id == ColorSpace.Named.LINEAR_EXTENDED_SRGB.ordinal()) {
            return dh.f;
        }
        if (id == ColorSpace.Named.LINEAR_SRGB.ordinal()) {
            return dh.d;
        }
        if (id == ColorSpace.Named.NTSC_1953.ordinal()) {
            return dh.k;
        }
        if (id == ColorSpace.Named.PRO_PHOTO_RGB.ordinal()) {
            return dh.n;
        }
        if (id == ColorSpace.Named.SMPTE_C.ordinal()) {
            return dh.l;
        }
        if (!(colorSpace instanceof ColorSpace.Rgb)) {
            return dh.c;
        }
        ColorSpace.Rgb rgb = (ColorSpace.Rgb) colorSpace;
        ColorSpace.Rgb.TransferParameters transferParameters = rgb.getTransferParameters();
        if (rgb.getWhitePoint().length == 3) {
            float f = rgb.getWhitePoint()[0];
            float f2 = rgb.getWhitePoint()[1];
            float f3 = f + f2 + rgb.getWhitePoint()[2];
            yg1Var = new yg1(f / f3, f2 / f3);
        } else {
            yg1Var = new yg1(rgb.getWhitePoint()[0], rgb.getWhitePoint()[1]);
        }
        yg1 yg1Var2 = yg1Var;
        qc1 qc1Var = transferParameters != null ? new qc1(transferParameters.g, transferParameters.a, transferParameters.b, transferParameters.c, transferParameters.d, transferParameters.e, transferParameters.f) : null;
        String name = rgb.getName();
        float[] primaries = rgb.getPrimaries();
        float[] transform = rgb.getTransform();
        final int i = 0;
        ap apVar = new ap() { // from class: ah
            @Override // defpackage.ap
            public final double b(double d) {
                switch (i) {
                    case 0:
                        return ((ColorSpace.Rgb) colorSpace).getOetf().applyAsDouble(d);
                    default:
                        return ((ColorSpace.Rgb) colorSpace).getEotf().applyAsDouble(d);
                }
            }
        };
        final int i2 = 1;
        return new lx0(name, primaries, yg1Var2, transform, apVar, new ap() { // from class: ah
            @Override // defpackage.ap
            public final double b(double d) {
                switch (i2) {
                    case 0:
                        return ((ColorSpace.Rgb) colorSpace).getOetf().applyAsDouble(d);
                    default:
                        return ((ColorSpace.Rgb) colorSpace).getEotf().applyAsDouble(d);
                }
            }
        }, colorSpace.getMinValue(0), colorSpace.getMaxValue(0), qc1Var, rgb.getId());
    }
}
