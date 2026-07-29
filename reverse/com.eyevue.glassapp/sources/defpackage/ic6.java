package defpackage;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ic6 {
    public final AssetManager d;

    @l1b
    public hc6 e;
    public final rpa<String> a = new rpa<>();
    public final Map<rpa<String>, Typeface> b = new HashMap();
    public final Map<String, Typeface> c = new HashMap();
    public String f = ".ttf";

    public ic6(Drawable.Callback callback, @l1b hc6 hc6Var) {
        this.e = hc6Var;
        if (callback instanceof View) {
            this.d = ((View) callback).getContext().getAssets();
        } else {
            v59.warning("LottieDrawable must be inside of a view for images to work.");
            this.d = null;
        }
    }

    private Typeface getFontFamily(String str) {
        String fontPath;
        Typeface typeface = this.c.get(str);
        if (typeface != null) {
            return typeface;
        }
        hc6 hc6Var = this.e;
        Typeface typefaceFetchFont = hc6Var != null ? hc6Var.fetchFont(str) : null;
        hc6 hc6Var2 = this.e;
        if (hc6Var2 != null && typefaceFetchFont == null && (fontPath = hc6Var2.getFontPath(str)) != null) {
            typefaceFetchFont = Typeface.createFromAsset(this.d, fontPath);
        }
        if (typefaceFetchFont == null) {
            typefaceFetchFont = Typeface.createFromAsset(this.d, "fonts/" + str + this.f);
        }
        this.c.put(str, typefaceFetchFont);
        return typefaceFetchFont;
    }

    private Typeface typefaceForStyle(Typeface typeface, String str) {
        int i;
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        if (zContains && zContains2) {
            i = 3;
        } else if (zContains) {
            i = 2;
        } else {
            i = zContains2 ? 1 : 0;
        }
        return typeface.getStyle() == i ? typeface : Typeface.create(typeface, i);
    }

    public Typeface getTypeface(String str, String str2) {
        this.a.set(str, str2);
        Typeface typeface = this.b.get(this.a);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceTypefaceForStyle = typefaceForStyle(getFontFamily(str), str2);
        this.b.put(this.a, typefaceTypefaceForStyle);
        return typefaceTypefaceForStyle;
    }

    public void setDefaultFontFileExtension(String str) {
        this.f = str;
    }

    public void setDelegate(@l1b hc6 hc6Var) {
        this.e = hc6Var;
    }
}
