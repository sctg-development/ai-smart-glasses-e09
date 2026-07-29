package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import androidx.appcompat.widget.a;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.mediarouter.media.j;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPainterResources.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PainterResources.android.kt\nandroidx/compose/ui/res/PainterResources_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,130:1\n77#2:131\n77#2:132\n77#2:133\n77#2:140\n1223#3,6:134\n*S KotlinDebug\n*F\n+ 1 PainterResources.android.kt\nandroidx/compose/ui/res/PainterResources_androidKt\n*L\n59#1:131\n62#1:132\n64#1:133\n93#1:140\n74#1:134,6\n*E\n"})
public final class xvb {

    @dza
    public static final String a = "Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP";

    private static final uf7 loadImageBitmapResource(CharSequence charSequence, Resources resources, int i) {
        try {
            return xi7.imageResource(uf7.a, resources, i);
        } catch (Exception e) {
            throw new nod("Error attempting to load resource: " + ((Object) charSequence), e);
        }
    }

    @rk2
    private static final jj7 loadVectorResource(Resources.Theme theme, Resources resources, int i, int i2, jm2 jm2Var, int i3) throws XmlPullParserException, IOException {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(21855625, i3, -1, "androidx.compose.ui.res.loadVectorResource (PainterResources.android.kt:91)");
        }
        kj7 kj7Var = (kj7) jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalImageVectorCache());
        kj7.b bVar = new kj7.b(theme, i);
        kj7.a aVarLoadVectorResourceInner = kj7Var.get(bVar);
        if (aVarLoadVectorResourceInner == null) {
            XmlResourceParser xml = resources.getXml(i);
            if (!t08.areEqual(c0i.seekToStartTag(xml).getName(), kbh.Y)) {
                throw new IllegalArgumentException(a);
            }
            aVarLoadVectorResourceInner = tbh.loadVectorResourceInner(theme, resources, xml, i2);
            kj7Var.set(bVar, aVarLoadVectorResourceInner);
        }
        jj7 imageVector = aVarLoadVectorResourceInner.getImageVector();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return imageVector;
    }

    @dza
    @rk2
    public static final vvb painterResource(@ui4 int i, @k1b jm2 jm2Var, int i2) {
        vvb w11Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(473971343, i2, -1, "androidx.compose.ui.res.painterResource (PainterResources.android.kt:57)");
        }
        Context context = (Context) jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalContext());
        jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration());
        Resources resources = context.getResources();
        TypedValue typedValueResolveResourcePath = ((znd) jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalResourceIdCache())).resolveResourcePath(resources, i);
        CharSequence charSequence = typedValueResolveResourcePath.string;
        boolean z = true;
        if (charSequence == null || !zlf.endsWith$default(charSequence, (CharSequence) a.y, false, 2, (Object) null)) {
            jm2Var.startReplaceGroup(-802884675);
            Object theme = context.getTheme();
            boolean zChanged = jm2Var.changed(charSequence);
            if ((((i2 & 14) ^ 6) <= 4 || !jm2Var.changed(i)) && (i2 & 6) != 4) {
                z = false;
            }
            boolean zChanged2 = zChanged | z | jm2Var.changed(theme);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChanged2 || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = loadImageBitmapResource(charSequence, resources, i);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            w11Var = new w11((uf7) objRememberedValue, 0L, 0L, 6, null);
            jm2Var.endReplaceGroup();
        } else {
            jm2Var.startReplaceGroup(-803040357);
            w11Var = qbh.rememberVectorPainter(loadVectorResource(context.getTheme(), resources, i, typedValueResolveResourcePath.changingConfigurations, jm2Var, (i2 << 6) & j.b), jm2Var, 0);
            jm2Var.endReplaceGroup();
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return w11Var;
    }
}
