package defpackage;

import android.graphics.ColorSpace;
import java.util.function.DoubleUnaryOperator;

/* JADX INFO: loaded from: classes.dex */
@smd(26)
public final class ta2 {

    @dza
    public static final ta2 a = new ta2();

    private ta2() {
    }

    @la4
    @smd(26)
    @dza
    @lb8
    public static final ColorSpace androidColorSpace(@dza na2 na2Var) {
        ColorSpace.Rgb rgb;
        wa2 wa2Var = wa2.a;
        if (t08.areEqual(na2Var, wa2Var.getSrgb())) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        if (t08.areEqual(na2Var, wa2Var.getAces())) {
            return ColorSpace.get(ColorSpace.Named.ACES);
        }
        if (t08.areEqual(na2Var, wa2Var.getAcescg())) {
            return ColorSpace.get(ColorSpace.Named.ACESCG);
        }
        if (t08.areEqual(na2Var, wa2Var.getAdobeRgb())) {
            return ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        }
        if (t08.areEqual(na2Var, wa2Var.getBt2020())) {
            return ColorSpace.get(ColorSpace.Named.BT2020);
        }
        if (t08.areEqual(na2Var, wa2Var.getBt709())) {
            return ColorSpace.get(ColorSpace.Named.BT709);
        }
        if (t08.areEqual(na2Var, wa2Var.getCieLab())) {
            return ColorSpace.get(ColorSpace.Named.CIE_LAB);
        }
        if (t08.areEqual(na2Var, wa2Var.getCieXyz())) {
            return ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        }
        if (t08.areEqual(na2Var, wa2Var.getDciP3())) {
            return ColorSpace.get(ColorSpace.Named.DCI_P3);
        }
        if (t08.areEqual(na2Var, wa2Var.getDisplayP3())) {
            return ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        }
        if (t08.areEqual(na2Var, wa2Var.getExtendedSrgb())) {
            return ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        }
        if (t08.areEqual(na2Var, wa2Var.getLinearExtendedSrgb())) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        }
        if (t08.areEqual(na2Var, wa2Var.getLinearSrgb())) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        }
        if (t08.areEqual(na2Var, wa2Var.getNtsc1953())) {
            return ColorSpace.get(ColorSpace.Named.NTSC_1953);
        }
        if (t08.areEqual(na2Var, wa2Var.getProPhotoRgb())) {
            return ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        }
        if (t08.areEqual(na2Var, wa2Var.getSmpteC())) {
            return ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        if (!(na2Var instanceof vrd)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        vrd vrdVar = (vrd) na2Var;
        float[] xyz$ui_graphics_release = vrdVar.getWhitePoint().toXyz$ui_graphics_release();
        ang transferParameters = vrdVar.getTransferParameters();
        ColorSpace.Rgb.TransferParameters transferParameters2 = transferParameters != null ? new ColorSpace.Rgb.TransferParameters(transferParameters.getA(), transferParameters.getB(), transferParameters.getC(), transferParameters.getD(), transferParameters.getE(), transferParameters.getF(), transferParameters.getGamma()) : null;
        if (transferParameters2 != null) {
            rgb = new ColorSpace.Rgb(na2Var.getName(), vrdVar.getPrimaries$ui_graphics_release(), xyz$ui_graphics_release, transferParameters2);
        } else {
            String name = na2Var.getName();
            float[] primaries$ui_graphics_release = vrdVar.getPrimaries$ui_graphics_release();
            final gm6<Double, Double> oetf = vrdVar.getOetf();
            DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: pa2
                @Override // java.util.function.DoubleUnaryOperator
                public final double applyAsDouble(double d) {
                    return ta2.androidColorSpace$lambda$0(oetf, d);
                }
            };
            final gm6<Double, Double> eotf = vrdVar.getEotf();
            rgb = new ColorSpace.Rgb(name, primaries$ui_graphics_release, xyz$ui_graphics_release, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: qa2
                @Override // java.util.function.DoubleUnaryOperator
                public final double applyAsDouble(double d) {
                    return ta2.androidColorSpace$lambda$1(eotf, d);
                }
            }, na2Var.getMinValue(0), na2Var.getMaxValue(0));
        }
        return rgb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double androidColorSpace$lambda$0(gm6 gm6Var, double d) {
        return ((Number) gm6Var.invoke(Double.valueOf(d))).doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double androidColorSpace$lambda$1(gm6 gm6Var, double d) {
        return ((Number) gm6Var.invoke(Double.valueOf(d))).doubleValue();
    }

    @la4
    @smd(26)
    @dza
    @lb8
    public static final na2 composeColorSpace(@dza final ColorSpace colorSpace) {
        int id = colorSpace.getId();
        if (id == ColorSpace.Named.SRGB.ordinal()) {
            return wa2.a.getSrgb();
        }
        if (id == ColorSpace.Named.ACES.ordinal()) {
            return wa2.a.getAces();
        }
        if (id == ColorSpace.Named.ACESCG.ordinal()) {
            return wa2.a.getAcescg();
        }
        if (id == ColorSpace.Named.ADOBE_RGB.ordinal()) {
            return wa2.a.getAdobeRgb();
        }
        if (id == ColorSpace.Named.BT2020.ordinal()) {
            return wa2.a.getBt2020();
        }
        if (id == ColorSpace.Named.BT709.ordinal()) {
            return wa2.a.getBt709();
        }
        if (id == ColorSpace.Named.CIE_LAB.ordinal()) {
            return wa2.a.getCieLab();
        }
        if (id == ColorSpace.Named.CIE_XYZ.ordinal()) {
            return wa2.a.getCieXyz();
        }
        if (id == ColorSpace.Named.DCI_P3.ordinal()) {
            return wa2.a.getDciP3();
        }
        if (id == ColorSpace.Named.DISPLAY_P3.ordinal()) {
            return wa2.a.getDisplayP3();
        }
        if (id == ColorSpace.Named.EXTENDED_SRGB.ordinal()) {
            return wa2.a.getExtendedSrgb();
        }
        if (id == ColorSpace.Named.LINEAR_EXTENDED_SRGB.ordinal()) {
            return wa2.a.getLinearExtendedSrgb();
        }
        if (id == ColorSpace.Named.LINEAR_SRGB.ordinal()) {
            return wa2.a.getLinearSrgb();
        }
        if (id == ColorSpace.Named.NTSC_1953.ordinal()) {
            return wa2.a.getNtsc1953();
        }
        if (id == ColorSpace.Named.PRO_PHOTO_RGB.ordinal()) {
            return wa2.a.getProPhotoRgb();
        }
        if (id == ColorSpace.Named.SMPTE_C.ordinal()) {
            return wa2.a.getSmpteC();
        }
        if (!(colorSpace instanceof ColorSpace.Rgb)) {
            return wa2.a.getSrgb();
        }
        ColorSpace.Rgb rgb = (ColorSpace.Rgb) colorSpace;
        ColorSpace.Rgb.TransferParameters transferParameters = rgb.getTransferParameters();
        return new vrd(rgb.getName(), rgb.getPrimaries(), rgb.getWhitePoint().length == 3 ? new irh(rgb.getWhitePoint()[0], rgb.getWhitePoint()[1], rgb.getWhitePoint()[2]) : new irh(rgb.getWhitePoint()[0], rgb.getWhitePoint()[1]), rgb.getTransform(), new jd4() { // from class: ra2
            @Override // defpackage.jd4
            public final double invoke(double d) {
                return ta2.composeColorSpace$lambda$2(colorSpace, d);
            }
        }, new jd4() { // from class: sa2
            @Override // defpackage.jd4
            public final double invoke(double d) {
                return ta2.composeColorSpace$lambda$3(colorSpace, d);
            }
        }, colorSpace.getMinValue(0), colorSpace.getMaxValue(0), transferParameters != null ? new ang(transferParameters.g, transferParameters.a, transferParameters.b, transferParameters.c, transferParameters.d, transferParameters.e, transferParameters.f) : null, rgb.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double composeColorSpace$lambda$2(ColorSpace colorSpace, double d) {
        return ((ColorSpace.Rgb) colorSpace).getOetf().applyAsDouble(d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double composeColorSpace$lambda$3(ColorSpace colorSpace, double d) {
        return ((ColorSpace.Rgb) colorSpace).getEotf().applyAsDouble(d);
    }
}
