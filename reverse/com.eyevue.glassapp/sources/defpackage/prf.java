package defpackage;

import android.content.Context;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
public enum prf {
    SURFACE_0(R.dimen.m3_sys_elevation_level0),
    SURFACE_1(R.dimen.m3_sys_elevation_level1),
    SURFACE_2(R.dimen.m3_sys_elevation_level2),
    SURFACE_3(R.dimen.m3_sys_elevation_level3),
    SURFACE_4(R.dimen.m3_sys_elevation_level4),
    SURFACE_5(R.dimen.m3_sys_elevation_level5);

    public final int a;

    prf(int i) {
        this.a = i;
    }

    @m92
    public static int getColorForElevation(@kya Context context, @a64 float f) {
        return new yp4(context).compositeOverlay(ej9.getColor(context, R.attr.colorSurface, 0), f);
    }

    @m92
    public int getColor(@kya Context context) {
        return getColorForElevation(context, context.getResources().getDimension(this.a));
    }
}
