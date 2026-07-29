package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.provider.MediaStore;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class v11 {
    public final Bitmap a;
    public int b;
    public Rect c;

    public v11(@kya Context context, @kya Uri uri) throws IOException {
        this(MediaStore.Images.Media.getBitmap(context.getContentResolver(), uri));
    }

    @kya
    public dga build() {
        return new dga(new adi(this.a), this.b, this.c, 0L, this.a.getWidth(), this.a.getHeight());
    }

    @kya
    public v11 setRotation(int i) {
        dga.c(i);
        this.b = i;
        return this;
    }

    public v11(@kya Bitmap bitmap) {
        this.a = bitmap;
        this.b = 0;
        this.c = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
    }
}
