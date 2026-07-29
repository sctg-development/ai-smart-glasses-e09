package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.PointerIcon;

/* JADX INFO: loaded from: classes3.dex */
public final class ikc {
    public static final int b = 0;
    public static final int c = 1000;
    public static final int d = 1001;
    public static final int e = 1002;
    public static final int f = 1003;
    public static final int g = 1004;
    public static final int h = 1006;
    public static final int i = 1007;
    public static final int j = 1008;
    public static final int k = 1009;
    public static final int l = 1010;
    public static final int m = 1011;
    public static final int n = 1012;
    public static final int o = 1013;
    public static final int p = 1014;
    public static final int q = 1015;
    public static final int r = 1016;
    public static final int s = 1017;
    public static final int t = 1018;
    public static final int u = 1019;
    public static final int v = 1020;
    public static final int w = 1021;
    public static final int x = 1000;
    public final PointerIcon a;

    @smd(24)
    public static class a {
        private a() {
        }

        @la4
        public static PointerIcon a(Bitmap bitmap, float f, float f2) {
            return PointerIcon.create(bitmap, f, f2);
        }

        @la4
        public static PointerIcon b(Context context, int i) {
            return PointerIcon.getSystemIcon(context, i);
        }

        @la4
        public static PointerIcon c(Resources resources, int i) {
            return PointerIcon.load(resources, i);
        }
    }

    private ikc(PointerIcon pointerIcon) {
        this.a = pointerIcon;
    }

    @kya
    public static ikc create(@kya Bitmap bitmap, float f2, float f3) {
        return new ikc(a.a(bitmap, f2, f3));
    }

    @kya
    public static ikc getSystemIcon(@kya Context context, int i2) {
        return new ikc(a.b(context, i2));
    }

    @kya
    public static ikc load(@kya Resources resources, int i2) {
        return new ikc(a.c(resources, i2));
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public Object getPointerIcon() {
        return this.a;
    }
}
