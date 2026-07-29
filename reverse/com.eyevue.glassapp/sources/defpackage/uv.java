package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class uv {
    @dza
    public static final lc6 FontFamily(@dza Typeface typeface) {
        return mc6.FontFamily(Typeface(typeface));
    }

    @qz3(level = uz3.WARNING, message = "This API is deprecated with the introduction of async fonts which cannot resolve in this context. To preload fonts, use FontFamily.Resolver.", replaceWith = @bkd(expression = "FontFamily.Resolver.preload(fontFamily, Font.AndroidResourceLoader(context))", imports = {}))
    @dza
    public static final tvg Typeface(@dza Context context, @dza lc6 lc6Var, @k1b List<zvb<rd6, nd6>> list) {
        if (lc6Var instanceof tc6) {
            return new os((tc6) lc6Var, context, list, null, 8, null);
        }
        if (lc6Var instanceof rq6) {
            return new ws((rq6) lc6Var);
        }
        if (lc6Var instanceof tp3) {
            return new xr();
        }
        if (lc6Var instanceof mz8) {
            return ((mz8) lc6Var).getTypeface();
        }
        throw new ixa();
    }

    public static /* synthetic */ tvg Typeface$default(Context context, lc6 lc6Var, List list, int i, Object obj) {
        if ((i & 4) != 0) {
            list = null;
        }
        return Typeface(context, lc6Var, list);
    }

    @dza
    public static final tvg Typeface(@dza Typeface typeface) {
        return new tv(typeface);
    }
}
