package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.os.ParcelFileDescriptor;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidPreloadedFont.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPreloadedFont.android.kt\nandroidx/compose/ui/text/font/TypefaceBuilderCompat\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,234:1\n151#2,3:235\n33#2,4:238\n154#2,2:242\n38#2:244\n156#2:245\n37#3,2:246\n*S KotlinDebug\n*F\n+ 1 AndroidPreloadedFont.android.kt\nandroidx/compose/ui/text/font/TypefaceBuilderCompat\n*L\n229#1:235,3\n229#1:238,4\n229#1:242,2\n229#1:244\n229#1:245\n231#1:246,2\n*E\n"})
@smd(api = 26)
public final class uvg {

    @dza
    public static final uvg a = new uvg();

    private uvg() {
    }

    @smd(26)
    @n65
    private final FontVariationAxis[] toVariationSettings(qd6.e eVar, Context context) {
        cz3 cz3VarDensity;
        if (context != null) {
            cz3VarDensity = yr.Density(context);
        } else {
            if (eVar.getNeedsDensity$ui_text_release()) {
                throw new IllegalStateException("Required density, but not provided");
            }
            cz3VarDensity = ez3.Density(1.0f, 1.0f);
        }
        List<qd6.a> settings = eVar.getSettings();
        ArrayList arrayList = new ArrayList(settings.size());
        int size = settings.size();
        for (int i = 0; i < size; i++) {
            qd6.a aVar = settings.get(i);
            arrayList.add(new FontVariationAxis(aVar.getAxisName(), aVar.toVariationValue(cz3VarDensity)));
        }
        return (FontVariationAxis[]) arrayList.toArray(new FontVariationAxis[0]);
    }

    @la4
    @k1b
    @n65
    public final Typeface createFromAssets(@dza AssetManager assetManager, @dza String str, @k1b Context context, @dza qd6.e eVar) {
        if (context == null) {
            return null;
        }
        return new Typeface.Builder(assetManager, str).setFontVariationSettings(toVariationSettings(eVar, context)).build();
    }

    @la4
    @k1b
    @n65
    public final Typeface createFromFile(@dza File file, @k1b Context context, @dza qd6.e eVar) {
        if (context == null) {
            return null;
        }
        return new Typeface.Builder(file).setFontVariationSettings(toVariationSettings(eVar, context)).build();
    }

    @la4
    @k1b
    @n65
    public final Typeface createFromFileDescriptor(@dza ParcelFileDescriptor parcelFileDescriptor, @k1b Context context, @dza qd6.e eVar) {
        if (context == null) {
            return null;
        }
        return new Typeface.Builder(parcelFileDescriptor.getFileDescriptor()).setFontVariationSettings(toVariationSettings(eVar, context)).build();
    }
}
