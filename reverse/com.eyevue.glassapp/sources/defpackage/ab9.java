package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes3.dex */
public class ab9 {
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final String e;

    @l1b
    public Bitmap f;

    @fpd({fpd.a.LIBRARY})
    public ab9(int i, int i2, String str, String str2, String str3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @l1b
    public Bitmap getBitmap() {
        return this.f;
    }

    public String getDirName() {
        return this.e;
    }

    public String getFileName() {
        return this.d;
    }

    public int getHeight() {
        return this.b;
    }

    public String getId() {
        return this.c;
    }

    public int getWidth() {
        return this.a;
    }

    public boolean hasBitmap() {
        return this.f != null || (this.d.startsWith("data:") && this.d.indexOf("base64,") > 0);
    }

    public void setBitmap(@l1b Bitmap bitmap) {
        this.f = bitmap;
    }
}
