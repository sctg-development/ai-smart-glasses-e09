package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
public class yp4 {
    public static final float f = 4.5f;
    public static final float g = 2.0f;
    public static final int h = (int) Math.round(5.1000000000000005d);
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public yp4(@kya Context context) {
        this(xi9.resolveBoolean(context, R.attr.elevationOverlayEnabled, false), ej9.getColor(context, R.attr.elevationOverlayColor, 0), ej9.getColor(context, R.attr.elevationOverlayAccentColor, 0), ej9.getColor(context, R.attr.colorSurface, 0), context.getResources().getDisplayMetrics().density);
    }

    private boolean isThemeSurfaceColor(@m92 int i) {
        return za2.setAlphaComponent(i, 255) == this.d;
    }

    public int calculateOverlayAlpha(float f2) {
        return Math.round(calculateOverlayAlphaFraction(f2) * 255.0f);
    }

    public float calculateOverlayAlphaFraction(float f2) {
        float f3 = this.e;
        if (f3 <= 0.0f || f2 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f2 / f3)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    @m92
    public int compositeOverlay(@m92 int i, float f2, @kya View view) {
        return compositeOverlay(i, f2 + getParentAbsoluteElevation(view));
    }

    @m92
    public int compositeOverlayIfNeeded(@m92 int i, float f2, @kya View view) {
        return compositeOverlayIfNeeded(i, f2 + getParentAbsoluteElevation(view));
    }

    @m92
    public int compositeOverlayWithThemeSurfaceColorIfNeeded(float f2, @kya View view) {
        return compositeOverlayWithThemeSurfaceColorIfNeeded(f2 + getParentAbsoluteElevation(view));
    }

    public float getParentAbsoluteElevation(@kya View view) {
        return jjh.getParentAbsoluteElevation(view);
    }

    @m92
    public int getThemeElevationOverlayColor() {
        return this.b;
    }

    @m92
    public int getThemeSurfaceColor() {
        return this.d;
    }

    public boolean isThemeElevationOverlayEnabled() {
        return this.a;
    }

    @m92
    public int compositeOverlay(@m92 int i, float f2) {
        int i2;
        float fCalculateOverlayAlphaFraction = calculateOverlayAlphaFraction(f2);
        int iAlpha = Color.alpha(i);
        int iLayer = ej9.layer(za2.setAlphaComponent(i, 255), this.b, fCalculateOverlayAlphaFraction);
        if (fCalculateOverlayAlphaFraction > 0.0f && (i2 = this.c) != 0) {
            iLayer = ej9.layer(iLayer, za2.setAlphaComponent(i2, h));
        }
        return za2.setAlphaComponent(iLayer, iAlpha);
    }

    @m92
    public int compositeOverlayIfNeeded(@m92 int i, float f2) {
        return (this.a && isThemeSurfaceColor(i)) ? compositeOverlay(i, f2) : i;
    }

    @m92
    public int compositeOverlayWithThemeSurfaceColorIfNeeded(float f2) {
        return compositeOverlayIfNeeded(this.d, f2);
    }

    public yp4(boolean z, @m92 int i, @m92 int i2, @m92 int i3, float f2) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = f2;
    }
}
