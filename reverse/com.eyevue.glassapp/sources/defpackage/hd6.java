package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nFontResources.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontResources.android.kt\nandroidx/compose/ui/res/FontResources_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,77:1\n77#2:78\n361#3,7:79\n*S KotlinDebug\n*F\n+ 1 FontResources.android.kt\nandroidx/compose/ui/res/FontResources_androidKt\n*L\n55#1:78\n69#1:79,7\n*E\n"})
public final class hd6 {

    @dza
    public static final Object a = new Object();

    @k07("cacheLock")
    @dza
    public static final Map<lc6, tvg> b = new LinkedHashMap();

    @q8d
    @qz3(level = uz3.WARNING, message = "Prefer to preload fonts using FontFamily.Resolver.", replaceWith = @bkd(expression = "FontFamily.Resolver.preload(fontFamily, Font.AndroidResourceLoader(context))", imports = {}))
    @dza
    @rk2
    public static final tvg fontResource(@dza lc6 lc6Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-190831095, i, -1, "androidx.compose.ui.res.fontResource (FontResources.android.kt:53)");
        }
        tvg tvgVarFontResourceFromContext = fontResourceFromContext((Context) jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalContext()), lc6Var);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return tvgVarFontResourceFromContext;
    }

    @qz3(level = uz3.WARNING, message = "Prefer to preload fonts using FontFamily.Resolver.", replaceWith = @bkd(expression = "FontFamily.Resolver.preload(fontFamily, Font.AndroidResourceLoader(context))", imports = {}))
    private static final tvg fontResourceFromContext(Context context, lc6 lc6Var) {
        tvg tvgVar;
        if (!(lc6Var instanceof euf) && !(lc6Var instanceof mz8)) {
            return uv.Typeface$default(context, lc6Var, null, 4, null);
        }
        synchronized (a) {
            try {
                Map<lc6, tvg> map = b;
                tvg tvgVarTypeface$default = map.get(lc6Var);
                if (tvgVarTypeface$default == null) {
                    tvgVarTypeface$default = uv.Typeface$default(context, lc6Var, null, 4, null);
                    map.put(lc6Var, tvgVarTypeface$default);
                }
                tvgVar = tvgVarTypeface$default;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tvgVar;
    }
}
