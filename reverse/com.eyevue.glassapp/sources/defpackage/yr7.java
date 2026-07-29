package defpackage;

import android.graphics.Insets;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public final class yr7 {

    @kya
    public static final yr7 e = new yr7(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    @smd(29)
    public static class a {
        private a() {
        }

        @la4
        public static Insets a(int i, int i2, int i3, int i4) {
            return Insets.of(i, i2, i3, i4);
        }
    }

    private yr7(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @kya
    public static yr7 add(@kya yr7 yr7Var, @kya yr7 yr7Var2) {
        return of(yr7Var.a + yr7Var2.a, yr7Var.b + yr7Var2.b, yr7Var.c + yr7Var2.c, yr7Var.d + yr7Var2.d);
    }

    @kya
    public static yr7 max(@kya yr7 yr7Var, @kya yr7 yr7Var2) {
        return of(Math.max(yr7Var.a, yr7Var2.a), Math.max(yr7Var.b, yr7Var2.b), Math.max(yr7Var.c, yr7Var2.c), Math.max(yr7Var.d, yr7Var2.d));
    }

    @kya
    public static yr7 min(@kya yr7 yr7Var, @kya yr7 yr7Var2) {
        return of(Math.min(yr7Var.a, yr7Var2.a), Math.min(yr7Var.b, yr7Var2.b), Math.min(yr7Var.c, yr7Var2.c), Math.min(yr7Var.d, yr7Var2.d));
    }

    @kya
    public static yr7 of(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new yr7(i, i2, i3, i4);
    }

    @kya
    public static yr7 subtract(@kya yr7 yr7Var, @kya yr7 yr7Var2) {
        return of(yr7Var.a - yr7Var2.a, yr7Var.b - yr7Var2.b, yr7Var.c - yr7Var2.c, yr7Var.d - yr7Var2.d);
    }

    @kya
    @smd(api = 29)
    public static yr7 toCompatInsets(@kya Insets insets) {
        return of(insets.left, insets.top, insets.right, insets.bottom);
    }

    @smd(api = 29)
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Deprecated
    @kya
    public static yr7 wrap(@kya Insets insets) {
        return toCompatInsets(insets);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yr7.class != obj.getClass()) {
            return false;
        }
        yr7 yr7Var = (yr7) obj;
        return this.d == yr7Var.d && this.a == yr7Var.a && this.c == yr7Var.c && this.b == yr7Var.b;
    }

    public int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    @kya
    @smd(29)
    public Insets toPlatformInsets() {
        return a.a(this.a, this.b, this.c, this.d);
    }

    @kya
    public String toString() {
        return "Insets{left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }

    @kya
    public static yr7 of(@kya Rect rect) {
        return of(rect.left, rect.top, rect.right, rect.bottom);
    }
}
