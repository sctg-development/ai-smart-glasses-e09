package defpackage;

import android.text.TextUtils;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class rqh {
    public static final int A = 1;
    public static final int r = -1;
    public static final int s = 0;
    public static final int t = 1;
    public static final int u = 2;
    public static final int v = 3;
    public static final int w = 1;
    public static final int x = 2;
    public static final int y = 3;
    public static final int z = 0;

    @m92
    public int f;
    public int h;
    public float o;
    public String a = "";
    public String b = "";
    public Set<String> c = Collections.emptySet();
    public String d = "";

    @l1b
    public String e = null;
    public boolean g = false;
    public boolean i = false;
    public int j = -1;
    public int k = -1;
    public int l = -1;
    public int m = -1;
    public int n = -1;
    public int p = -1;
    public boolean q = false;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    private static int updateScoreForMatch(int i, String str, @l1b String str2, int i2) {
        if (str.isEmpty() || i == -1) {
            return i;
        }
        if (str.equals(str2)) {
            return i + i2;
        }
        return -1;
    }

    public int getBackgroundColor() {
        if (this.i) {
            return this.h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    public boolean getCombineUpright() {
        return this.q;
    }

    public int getFontColor() {
        if (this.g) {
            return this.f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    @l1b
    public String getFontFamily() {
        return this.e;
    }

    public float getFontSize() {
        return this.o;
    }

    public int getFontSizeUnit() {
        return this.n;
    }

    public int getRubyPosition() {
        return this.p;
    }

    public int getSpecificityScore(@l1b String str, @l1b String str2, Set<String> set, @l1b String str3) {
        if (this.a.isEmpty() && this.b.isEmpty() && this.c.isEmpty() && this.d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iUpdateScoreForMatch = updateScoreForMatch(updateScoreForMatch(updateScoreForMatch(0, this.a, str, 1073741824), this.b, str2, 2), this.d, str3, 4);
        if (iUpdateScoreForMatch == -1 || !set.containsAll(this.c)) {
            return 0;
        }
        return iUpdateScoreForMatch + (this.c.size() * 4);
    }

    public int getStyle() {
        int i = this.l;
        if (i == -1 && this.m == -1) {
            return -1;
        }
        return (i == 1 ? 1 : 0) | (this.m == 1 ? 2 : 0);
    }

    public boolean hasBackgroundColor() {
        return this.i;
    }

    public boolean hasFontColor() {
        return this.g;
    }

    public boolean isLinethrough() {
        return this.j == 1;
    }

    public boolean isUnderline() {
        return this.k == 1;
    }

    @vn1
    public rqh setBackgroundColor(int i) {
        this.h = i;
        this.i = true;
        return this;
    }

    @vn1
    public rqh setBold(boolean z2) {
        this.l = z2 ? 1 : 0;
        return this;
    }

    @vn1
    public rqh setCombineUpright(boolean z2) {
        this.q = z2;
        return this;
    }

    @vn1
    public rqh setFontColor(int i) {
        this.f = i;
        this.g = true;
        return this;
    }

    @vn1
    public rqh setFontFamily(@l1b String str) {
        this.e = str == null ? null : e80.toLowerCase(str);
        return this;
    }

    @vn1
    public rqh setFontSize(float f) {
        this.o = f;
        return this;
    }

    @vn1
    public rqh setFontSizeUnit(int i) {
        this.n = i;
        return this;
    }

    @vn1
    public rqh setItalic(boolean z2) {
        this.m = z2 ? 1 : 0;
        return this;
    }

    @vn1
    public rqh setLinethrough(boolean z2) {
        this.j = z2 ? 1 : 0;
        return this;
    }

    @vn1
    public rqh setRubyPosition(int i) {
        this.p = i;
        return this;
    }

    public void setTargetClasses(String[] strArr) {
        this.c = new HashSet(Arrays.asList(strArr));
    }

    public void setTargetId(String str) {
        this.a = str;
    }

    public void setTargetTagName(String str) {
        this.b = str;
    }

    public void setTargetVoice(String str) {
        this.d = str;
    }

    @vn1
    public rqh setUnderline(boolean z2) {
        this.k = z2 ? 1 : 0;
        return this;
    }
}
