package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nVectorResources.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorResources.android.kt\nandroidx/compose/ui/res/VectorResources_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n77#2:154\n1223#3,6:155\n1#4:161\n*S KotlinDebug\n*F\n+ 1 VectorResources.android.kt\nandroidx/compose/ui/res/VectorResources_androidKt\n*L\n49#1:154\n53#1:155,6\n*E\n"})
public final class tbh {
    @dza
    public static final kj7.a loadVectorResourceInner(@k1b Resources.Theme theme, @dza Resources resources, @dza XmlResourceParser xmlResourceParser, int i) throws XmlPullParserException, IOException {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        zv zvVar = new zv(xmlResourceParser, 0, 2, null);
        jj7.a aVarCreateVectorImageBuilder = c0i.createVectorImageBuilder(zvVar, resources, theme, attributeSetAsAttributeSet);
        int currentVectorNode = 0;
        while (!c0i.isAtEnd(xmlResourceParser)) {
            currentVectorNode = c0i.parseCurrentVectorNode(zvVar, resources, attributeSetAsAttributeSet, theme, aVarCreateVectorImageBuilder, currentVectorNode);
            xmlResourceParser.next();
        }
        return new kj7.a(aVarCreateVectorImageBuilder.build(), i);
    }

    public static /* synthetic */ kj7.a loadVectorResourceInner$default(Resources.Theme theme, Resources resources, XmlResourceParser xmlResourceParser, int i, int i2, Object obj) throws XmlPullParserException {
        if ((i2 & 1) != 0) {
            theme = null;
        }
        return loadVectorResourceInner(theme, resources, xmlResourceParser, i);
    }

    @dza
    @rk2
    public static final jj7 vectorResource(@dza jj7.b bVar, @ui4 int i, @k1b jm2 jm2Var, int i2) throws XmlPullParserException, IOException {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(44534090, i2, -1, "androidx.compose.ui.res.vectorResource (VectorResources.android.kt:47)");
        }
        Context context = (Context) jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalContext());
        Resources resources = dpd.resources(jm2Var, 0);
        Resources.Theme theme = context.getTheme();
        boolean zChanged = jm2Var.changed(resources) | ((((i2 & 112) ^ 48) > 32 && jm2Var.changed(i)) || (i2 & 48) == 32) | jm2Var.changed(theme) | jm2Var.changed(resources.getConfiguration());
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = vectorResource(bVar, theme, resources, i);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        jj7 jj7Var = (jj7) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return jj7Var;
    }

    public static /* synthetic */ jj7 vectorResource$default(jj7.b bVar, Resources.Theme theme, Resources resources, int i, int i2, Object obj) throws XmlPullParserException {
        if ((i2 & 1) != 0) {
            theme = null;
        }
        return vectorResource(bVar, theme, resources, i);
    }

    @dza
    public static final jj7 vectorResource(@dza jj7.b bVar, @k1b Resources.Theme theme, @dza Resources resources, int i) throws XmlPullParserException, IOException {
        TypedValue typedValue = new TypedValue();
        resources.getValue(i, typedValue, true);
        XmlResourceParser xml = resources.getXml(i);
        c0i.seekToStartTag(xml);
        u1h u1hVar = u1h.a;
        return loadVectorResourceInner(theme, resources, xml, typedValue.changingConfigurations).getImageVector();
    }
}
