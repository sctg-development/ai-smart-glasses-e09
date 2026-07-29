package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class tf7 {
    public static final Object e = new Object();
    public final Context a;
    public final String b;

    @l1b
    public sf7 c;
    public final Map<String, ab9> d;

    public tf7(Drawable.Callback callback, String str, sf7 sf7Var, Map<String, ab9> map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.b = str;
        } else {
            this.b = str + tqh.j;
        }
        if (callback instanceof View) {
            this.a = ((View) callback).getContext();
            this.d = map;
            setDelegate(sf7Var);
        } else {
            v59.warning("LottieDrawable must be inside of a view for images to work.");
            this.d = new HashMap();
            this.a = null;
        }
    }

    private Bitmap putBitmap(String str, @l1b Bitmap bitmap) {
        synchronized (e) {
            this.d.get(str).setBitmap(bitmap);
        }
        return bitmap;
    }

    @l1b
    public Bitmap bitmapForId(String str) {
        ab9 ab9Var = this.d.get(str);
        if (ab9Var == null) {
            return null;
        }
        Bitmap bitmap = ab9Var.getBitmap();
        if (bitmap != null) {
            return bitmap;
        }
        sf7 sf7Var = this.c;
        if (sf7Var != null) {
            Bitmap bitmapFetchBitmap = sf7Var.fetchBitmap(ab9Var);
            if (bitmapFetchBitmap != null) {
                putBitmap(str, bitmapFetchBitmap);
            }
            return bitmapFetchBitmap;
        }
        String fileName = ab9Var.getFileName();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (fileName.startsWith("data:") && fileName.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(fileName.substring(fileName.indexOf(44) + 1), 0);
                return putBitmap(str, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
            } catch (IllegalArgumentException e2) {
                v59.warning("data URL did not have correct base64 format.", e2);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.b)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                return putBitmap(str, h9h.resizeBitmapIfNeeded(BitmapFactory.decodeStream(this.a.getAssets().open(this.b + fileName), null, options), ab9Var.getWidth(), ab9Var.getHeight()));
            } catch (IllegalArgumentException e3) {
                v59.warning("Unable to decode image.", e3);
                return null;
            }
        } catch (IOException e4) {
            v59.warning("Unable to open asset.", e4);
            return null;
        }
    }

    @l1b
    public ab9 getImageAssetById(String str) {
        return this.d.get(str);
    }

    public boolean hasSameContext(Context context) {
        return (context == null && this.a == null) || this.a.equals(context);
    }

    public void setDelegate(@l1b sf7 sf7Var) {
        this.c = sf7Var;
    }

    @l1b
    public Bitmap updateBitmap(String str, @l1b Bitmap bitmap) {
        if (bitmap != null) {
            Bitmap bitmap2 = this.d.get(str).getBitmap();
            putBitmap(str, bitmap);
            return bitmap2;
        }
        ab9 ab9Var = this.d.get(str);
        Bitmap bitmap3 = ab9Var.getBitmap();
        ab9Var.setBitmap(null);
        return bitmap3;
    }
}
