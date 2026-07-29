package defpackage;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class fq1 {
    public static final int g = 0;
    public static final int h = 1;
    public static final int i = 2;
    public static final int j = 3;
    public static final int k = 4;
    public static final int l = 1;
    public static final fq1 m = new fq1(-1, -16777216, 0, 0, -1, null);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    @l1b
    public final Typeface f;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public fq1(int i2, int i3, int i4, int i5, int i6, @l1b Typeface typeface) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
        this.e = i6;
        this.f = typeface;
    }

    public static fq1 createFromCaptionStyle(CaptioningManager.CaptionStyle captionStyle) {
        return new fq1(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : m.a, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : m.b, captionStyle.hasWindowColor() ? captionStyle.windowColor : m.c, captionStyle.hasEdgeType() ? captionStyle.edgeType : m.d, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : m.e, captionStyle.getTypeface());
    }
}
