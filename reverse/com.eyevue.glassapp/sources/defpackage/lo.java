package defpackage;

import android.graphics.Typeface;
import android.os.Build;
import android.text.SpannableString;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidAccessibilitySpannableString.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAccessibilitySpannableString.android.kt\nandroidx/compose/ui/text/platform/AndroidAccessibilitySpannableString_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,205:1\n33#2,6:206\n33#2,6:212\n33#2,6:218\n33#2,6:224\n*S KotlinDebug\n*F\n+ 1 AndroidAccessibilitySpannableString.android.kt\nandroidx/compose/ui/text/platform/AndroidAccessibilitySpannableString_androidKt\n*L\n60#1:206,6\n67#1:212,6\n77#1:218,6\n86#1:224,6\n*E\n"})
public final class lo {
    private static final void setSpanStyle(SpannableString spannableString, eaf eafVar, int i, int i2, cz3 cz3Var, lc6.b bVar) {
        kaf.m2565setColorRPmYEkk(spannableString, eafVar.m1648getColor0d7_KjU(), i, i2);
        kaf.m2566setFontSizeKmRG4DE(spannableString, eafVar.m1649getFontSizeXSAIIZE(), cz3Var, i, i2);
        if (eafVar.getFontWeight() != null || eafVar.m1650getFontStyle4Lr2A7w() != null) {
            rd6 fontWeight = eafVar.getFontWeight();
            if (fontWeight == null) {
                fontWeight = rd6.b.getNormal();
            }
            nd6 nd6VarM1650getFontStyle4Lr2A7w = eafVar.m1650getFontStyle4Lr2A7w();
            spannableString.setSpan(new StyleSpan(vs.m4922getAndroidTypefaceStyleFO1MlWM(fontWeight, nd6VarM1650getFontStyle4Lr2A7w != null ? nd6VarM1650getFontStyle4Lr2A7w.m3393unboximpl() : nd6.b.m3397getNormal_LCdwA())), i, i2, 33);
        }
        if (eafVar.getFontFamily() != null) {
            if (eafVar.getFontFamily() instanceof rq6) {
                spannableString.setSpan(new TypefaceSpan(((rq6) eafVar.getFontFamily()).getName()), i, i2, 33);
            } else if (Build.VERSION.SDK_INT >= 28) {
                lc6 fontFamily = eafVar.getFontFamily();
                od6 od6VarM1651getFontSynthesisZQGJjVo = eafVar.m1651getFontSynthesisZQGJjVo();
                Object value = lc6.b.m3054resolveDPcqOEQ$default(bVar, fontFamily, null, 0, od6VarM1651getFontSynthesisZQGJjVo != null ? od6VarM1651getFontSynthesisZQGJjVo.m3578unboximpl() : od6.b.m3579getAllGVVA2EU(), 6, null).getValue();
                t08.checkNotNull(value, "null cannot be cast to non-null type android.graphics.Typeface");
                spannableString.setSpan(o00.a.createTypefaceSpan((Typeface) value), i, i2, 33);
            }
        }
        if (eafVar.getTextDecoration() != null) {
            o1g textDecoration = eafVar.getTextDecoration();
            o1g.a aVar = o1g.b;
            if (textDecoration.contains(aVar.getUnderline())) {
                spannableString.setSpan(new UnderlineSpan(), i, i2, 33);
            }
            if (eafVar.getTextDecoration().contains(aVar.getLineThrough())) {
                spannableString.setSpan(new StrikethroughSpan(), i, i2, 33);
            }
        }
        if (eafVar.getTextGeometricTransform() != null) {
            spannableString.setSpan(new ScaleXSpan(eafVar.getTextGeometricTransform().getScaleX()), i, i2, 33);
        }
        kaf.setLocaleList(spannableString, eafVar.getLocaleList(), i, i2);
        kaf.m2563setBackgroundRPmYEkk(spannableString, eafVar.m1646getBackground0d7_KjU(), i, i2);
    }

    @cz7
    @dza
    @fpd({fpd.a.LIBRARY_GROUP})
    public static final SpannableString toAccessibilitySpannableString(@dza iz izVar, @dza cz3 cz3Var, @dza lc6.b bVar, @dza wyg wygVar) {
        SpannableString spannableString = new SpannableString(izVar.getText());
        List<iz.c<eaf>> spanStylesOrNull$ui_text_release = izVar.getSpanStylesOrNull$ui_text_release();
        if (spanStylesOrNull$ui_text_release != null) {
            int size = spanStylesOrNull$ui_text_release.size();
            for (int i = 0; i < size; i++) {
                iz.c<eaf> cVar = spanStylesOrNull$ui_text_release.get(i);
                eaf eafVarComponent1 = cVar.component1();
                setSpanStyle(spannableString, eafVarComponent1.m1643copyGSF8kmg((65503 & 1) != 0 ? eafVarComponent1.m1648getColor0d7_KjU() : 0L, (65503 & 2) != 0 ? eafVarComponent1.b : 0L, (65503 & 4) != 0 ? eafVarComponent1.c : null, (65503 & 8) != 0 ? eafVarComponent1.d : null, (65503 & 16) != 0 ? eafVarComponent1.e : null, (65503 & 32) != 0 ? eafVarComponent1.f : null, (65503 & 64) != 0 ? eafVarComponent1.g : null, (65503 & 128) != 0 ? eafVarComponent1.h : 0L, (65503 & 256) != 0 ? eafVarComponent1.i : null, (65503 & 512) != 0 ? eafVarComponent1.j : null, (65503 & 1024) != 0 ? eafVarComponent1.k : null, (65503 & 2048) != 0 ? eafVarComponent1.l : 0L, (65503 & 4096) != 0 ? eafVarComponent1.m : null, (65503 & 8192) != 0 ? eafVarComponent1.n : null, (65503 & 16384) != 0 ? eafVarComponent1.o : null, (65503 & 32768) != 0 ? eafVarComponent1.p : null), cVar.component2(), cVar.component3(), cz3Var, bVar);
            }
        }
        List<iz.c<otg>> ttsAnnotations = izVar.getTtsAnnotations(0, izVar.length());
        int size2 = ttsAnnotations.size();
        for (int i2 = 0; i2 < size2; i2++) {
            iz.c<otg> cVar2 = ttsAnnotations.get(i2);
            spannableString.setSpan(ptg.toSpan(cVar2.component1()), cVar2.component2(), cVar2.component3(), 33);
        }
        List<iz.c<m6h>> urlAnnotations = izVar.getUrlAnnotations(0, izVar.length());
        int size3 = urlAnnotations.size();
        for (int i3 = 0; i3 < size3; i3++) {
            iz.c<m6h> cVar3 = urlAnnotations.get(i3);
            spannableString.setSpan(wygVar.toURLSpan(cVar3.component1()), cVar3.component2(), cVar3.component3(), 33);
        }
        List<iz.c<eu8>> linkAnnotations = izVar.getLinkAnnotations(0, izVar.length());
        int size4 = linkAnnotations.size();
        for (int i4 = 0; i4 < size4; i4++) {
            iz.c<eu8> cVar4 = linkAnnotations.get(i4);
            eu8 item = cVar4.getItem();
            if ((item instanceof eu8.b) && item.getLinkInteractionListener() == null) {
                spannableString.setSpan(wygVar.toURLSpan(toUrlLink(cVar4)), cVar4.getStart(), cVar4.getEnd(), 33);
            } else {
                spannableString.setSpan(wygVar.toClickableSpan(cVar4), cVar4.getStart(), cVar4.getEnd(), 33);
            }
        }
        return spannableString;
    }

    private static final iz.c<eu8.b> toUrlLink(iz.c<eu8> cVar) {
        eu8 item = cVar.getItem();
        t08.checkNotNull(item, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
        return new iz.c<>((eu8.b) item, cVar.getStart(), cVar.getEnd());
    }
}
