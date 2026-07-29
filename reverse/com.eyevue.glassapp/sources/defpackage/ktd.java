package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.util.Log;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class ktd {
    public static final String a = "RoundedBitmapDrawableFa";

    public static class a extends jtd {
        public a(Resources resources, Bitmap bitmap) {
            super(resources, bitmap);
        }

        @Override // defpackage.jtd
        public void a(int i, int i2, int i3, Rect rect, Rect rect2) {
            py6.apply(i, i2, i3, rect, rect2, 0);
        }

        @Override // defpackage.jtd
        public boolean hasMipMap() {
            Bitmap bitmap = this.a;
            return bitmap != null && f11.hasMipMap(bitmap);
        }

        @Override // defpackage.jtd
        public void setMipMap(boolean z) {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                f11.setHasMipMap(bitmap, z);
                invalidateSelf();
            }
        }
    }

    private ktd() {
    }

    @kya
    public static jtd create(@kya Resources resources, @l1b Bitmap bitmap) {
        return new itd(resources, bitmap);
    }

    @kya
    public static jtd create(@kya Resources resources, @kya String str) {
        jtd jtdVarCreate = create(resources, BitmapFactory.decodeFile(str));
        if (jtdVarCreate.getBitmap() == null) {
            Log.w(a, "RoundedBitmapDrawable cannot decode " + str);
        }
        return jtdVarCreate;
    }

    @kya
    public static jtd create(@kya Resources resources, @kya InputStream inputStream) {
        jtd jtdVarCreate = create(resources, BitmapFactory.decodeStream(inputStream));
        if (jtdVarCreate.getBitmap() == null) {
            Log.w(a, "RoundedBitmapDrawable cannot decode " + inputStream);
        }
        return jtdVarCreate;
    }
}
