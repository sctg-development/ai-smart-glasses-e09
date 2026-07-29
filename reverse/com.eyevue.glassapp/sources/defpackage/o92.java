package defpackage;

import android.graphics.Color;
import android.graphics.ColorSpace;

/* JADX INFO: loaded from: classes.dex */
public final class o92 {
    @smd(26)
    @nrf({"ClassVerificationFailure"})
    public static final float component1(@dza Color color) {
        return color.getComponent(0);
    }

    @smd(26)
    @nrf({"ClassVerificationFailure"})
    public static final float component2(@dza Color color) {
        return color.getComponent(1);
    }

    @smd(26)
    @nrf({"ClassVerificationFailure"})
    public static final float component3(@dza Color color) {
        return color.getComponent(2);
    }

    @smd(26)
    @nrf({"ClassVerificationFailure"})
    public static final float component4(@dza Color color) {
        return color.getComponent(3);
    }

    @smd(26)
    @nrf({"ClassVerificationFailure"})
    public static final long convertTo(@m92 int i, @dza ColorSpace.Named named) {
        return Color.convert(i, ColorSpace.get(named));
    }

    public static final int getAlpha(@m92 int i) {
        return (i >> 24) & 255;
    }

    public static final int getBlue(@m92 int i) {
        return i & 255;
    }

    @smd(26)
    @dza
    @nrf({"ClassVerificationFailure"})
    public static final ColorSpace getColorSpace(long j) {
        return Color.colorSpace(j);
    }

    public static final int getGreen(@m92 int i) {
        return (i >> 8) & 255;
    }

    @smd(26)
    @nrf({"ClassVerificationFailure"})
    public static final float getLuminance(@m92 int i) {
        return Color.luminance(i);
    }

    public static final int getRed(@m92 int i) {
        return (i >> 16) & 255;
    }

    @smd(26)
    @nrf({"ClassVerificationFailure"})
    public static final boolean isSrgb(long j) {
        return Color.isSrgb(j);
    }

    @smd(26)
    @nrf({"ClassVerificationFailure"})
    public static final boolean isWideGamut(long j) {
        return Color.isWideGamut(j);
    }

    @smd(26)
    @dza
    @nrf({"ClassVerificationFailure"})
    public static final Color plus(@dza Color color, @dza Color color2) {
        return za2.compositeColors(color2, color);
    }

    @smd(26)
    @dza
    @nrf({"ClassVerificationFailure"})
    public static final Color toColor(@m92 int i) {
        return Color.valueOf(i);
    }

    @m92
    @smd(26)
    @nrf({"ClassVerificationFailure"})
    public static final int toColorInt(long j) {
        return Color.toArgb(j);
    }

    @smd(26)
    @nrf({"ClassVerificationFailure"})
    public static final long toColorLong(@m92 int i) {
        return Color.pack(i);
    }

    public static final int component1(@m92 int i) {
        return (i >> 24) & 255;
    }

    public static final int component2(@m92 int i) {
        return (i >> 16) & 255;
    }

    public static final int component3(@m92 int i) {
        return (i >> 8) & 255;
    }

    public static final int component4(@m92 int i) {
        return i & 255;
    }

    @smd(26)
    @nrf({"ClassVerificationFailure"})
    public static final long convertTo(@m92 int i, @dza ColorSpace colorSpace) {
        return Color.convert(i, colorSpace);
    }

    @smd(26)
    @nrf({"ClassVerificationFailure"})
    public static final float getAlpha(long j) {
        return Color.alpha(j);
    }

    @smd(26)
    @nrf({"ClassVerificationFailure"})
    public static final float getBlue(long j) {
        return Color.blue(j);
    }

    @smd(26)
    @nrf({"ClassVerificationFailure"})
    public static final float getGreen(long j) {
        return Color.green(j);
    }

    @smd(26)
    @nrf({"ClassVerificationFailure"})
    public static final float getLuminance(long j) {
        return Color.luminance(j);
    }

    @smd(26)
    @nrf({"ClassVerificationFailure"})
    public static final float getRed(long j) {
        return Color.red(j);
    }

    @smd(26)
    @dza
    @nrf({"ClassVerificationFailure"})
    public static final Color toColor(long j) {
        return Color.valueOf(j);
    }

    @m92
    public static final int toColorInt(@dza String str) {
        return Color.parseColor(str);
    }

    @smd(26)
    @nrf({"ClassVerificationFailure"})
    public static final float component1(long j) {
        return Color.red(j);
    }

    @smd(26)
    @nrf({"ClassVerificationFailure"})
    public static final float component2(long j) {
        return Color.green(j);
    }

    @smd(26)
    @nrf({"ClassVerificationFailure"})
    public static final float component3(long j) {
        return Color.blue(j);
    }

    @smd(26)
    @nrf({"ClassVerificationFailure"})
    public static final float component4(long j) {
        return Color.alpha(j);
    }

    @smd(26)
    @nrf({"ClassVerificationFailure"})
    public static final long convertTo(long j, @dza ColorSpace.Named named) {
        return Color.convert(j, ColorSpace.get(named));
    }

    @smd(26)
    @nrf({"ClassVerificationFailure"})
    public static final long convertTo(long j, @dza ColorSpace colorSpace) {
        return Color.convert(j, colorSpace);
    }

    @smd(26)
    @dza
    @nrf({"ClassVerificationFailure"})
    public static final Color convertTo(@dza Color color, @dza ColorSpace.Named named) {
        return color.convert(ColorSpace.get(named));
    }

    @smd(26)
    @dza
    @nrf({"ClassVerificationFailure"})
    public static final Color convertTo(@dza Color color, @dza ColorSpace colorSpace) {
        return color.convert(colorSpace);
    }
}
