package defpackage;

import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
public final class i47 {
    public static final int[] c = {R.attr.colorError, R.attr.colorOnError, R.attr.colorErrorContainer, R.attr.colorOnErrorContainer};
    public final int[] a;

    @qnf
    public final int b;

    private i47(@kya @qb0 int[] iArr, @qnf int i) {
        if (i != 0 && iArr.length == 0) {
            throw new IllegalArgumentException("Theme overlay should be used with the accompanying int[] attributes.");
        }
        this.a = iArr;
        this.b = i;
    }

    @kya
    public static i47 create(@kya @qb0 int[] iArr) {
        return new i47(iArr, 0);
    }

    @kya
    public static i47 createMaterialDefaults() {
        return create(c, R.style.ThemeOverlay_Material3_HarmonizedColors);
    }

    @kya
    public int[] getAttributes() {
        return this.a;
    }

    @qnf
    public int getThemeOverlay() {
        return this.b;
    }

    @kya
    public static i47 create(@kya @qb0 int[] iArr, @qnf int i) {
        return new i47(iArr, i);
    }
}
