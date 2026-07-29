package defpackage;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public class gc6 {
    public final String a;
    public final String b;
    public final String c;
    public final float d;

    @l1b
    public Typeface e;

    public gc6(String str, String str2, String str3, float f) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = f;
    }

    public float a() {
        return this.d;
    }

    public String getFamily() {
        return this.a;
    }

    public String getName() {
        return this.b;
    }

    public String getStyle() {
        return this.c;
    }

    @l1b
    public Typeface getTypeface() {
        return this.e;
    }

    public void setTypeface(@l1b Typeface typeface) {
        this.e = typeface;
    }
}
