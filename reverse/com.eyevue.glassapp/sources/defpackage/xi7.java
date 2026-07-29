package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nImageResources.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageResources.android.kt\nandroidx/compose/ui/res/ImageResources_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,60:1\n77#2:61\n1223#3,6:62\n1223#3,6:68\n*S KotlinDebug\n*F\n+ 1 ImageResources.android.kt\nandroidx/compose/ui/res/ImageResources_androidKt\n*L\n54#1:61\n55#1:62,6\n58#1:68,6\n*E\n"})
public final class xi7 {
    @dza
    public static final uf7 imageResource(@dza uf7.a aVar, @dza Resources resources, @ui4 int i) {
        Drawable drawable = resources.getDrawable(i, null);
        t08.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
        return bt.asImageBitmap(((BitmapDrawable) drawable).getBitmap());
    }

    @dza
    @rk2
    public static final uf7 imageResource(@dza uf7.a aVar, @ui4 int i, @k1b jm2 jm2Var, int i2) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-304919470, i2, -1, "androidx.compose.ui.res.imageResource (ImageResources.android.kt:52)");
        }
        Context context = (Context) jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalContext());
        Object objRememberedValue = jm2Var.rememberedValue();
        jm2.a aVar2 = jm2.a;
        if (objRememberedValue == aVar2.getEmpty()) {
            objRememberedValue = new TypedValue();
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        TypedValue typedValue = (TypedValue) objRememberedValue;
        context.getResources().getValue(i, typedValue, true);
        CharSequence charSequence = typedValue.string;
        t08.checkNotNull(charSequence);
        boolean zChanged = jm2Var.changed(charSequence.toString());
        Object objRememberedValue2 = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue2 == aVar2.getEmpty()) {
            objRememberedValue2 = imageResource(aVar, context.getResources(), i);
            jm2Var.updateRememberedValue(objRememberedValue2);
        }
        uf7 uf7Var = (uf7) objRememberedValue2;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return uf7Var;
    }
}
