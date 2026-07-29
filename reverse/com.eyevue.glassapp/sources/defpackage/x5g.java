package defpackage;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class x5g {
    @k1b
    public static final eaf applySpanStyle(@dza kv kvVar, @dza eaf eafVar, @dza en6<? super lc6, ? super rd6, ? super nd6, ? super od6, ? extends Typeface> en6Var, @dza cz3 cz3Var, boolean z) {
        long jM1255getTypeUIouoOA = d7g.m1255getTypeUIouoOA(eafVar.m1649getFontSizeXSAIIZE());
        f7g.a aVar = f7g.b;
        if (f7g.m1773equalsimpl0(jM1255getTypeUIouoOA, aVar.m1778getSpUIouoOA())) {
            kvVar.setTextSize(cz3Var.mo647toPxR2X_6o(eafVar.m1649getFontSizeXSAIIZE()));
        } else if (f7g.m1773equalsimpl0(jM1255getTypeUIouoOA, aVar.m1777getEmUIouoOA())) {
            kvVar.setTextSize(kvVar.getTextSize() * d7g.m1256getValueimpl(eafVar.m1649getFontSizeXSAIIZE()));
        }
        if (hasFontAttributes(eafVar)) {
            lc6 fontFamily = eafVar.getFontFamily();
            rd6 fontWeight = eafVar.getFontWeight();
            if (fontWeight == null) {
                fontWeight = rd6.b.getNormal();
            }
            nd6 nd6VarM1650getFontStyle4Lr2A7w = eafVar.m1650getFontStyle4Lr2A7w();
            nd6 nd6VarM3387boximpl = nd6.m3387boximpl(nd6VarM1650getFontStyle4Lr2A7w != null ? nd6VarM1650getFontStyle4Lr2A7w.m3393unboximpl() : nd6.b.m3397getNormal_LCdwA());
            od6 od6VarM1651getFontSynthesisZQGJjVo = eafVar.m1651getFontSynthesisZQGJjVo();
            kvVar.setTypeface(en6Var.invoke(fontFamily, fontWeight, nd6VarM3387boximpl, od6.m3570boximpl(od6VarM1651getFontSynthesisZQGJjVo != null ? od6VarM1651getFontSynthesisZQGJjVo.m3578unboximpl() : od6.b.m3579getAllGVVA2EU())));
        }
        if (eafVar.getLocaleList() != null && !t08.areEqual(eafVar.getLocaleList(), r19.c.getCurrent())) {
            w19.a.setTextLocales(kvVar, eafVar.getLocaleList());
        }
        if (eafVar.getFontFeatureSettings() != null && !t08.areEqual(eafVar.getFontFeatureSettings(), "")) {
            kvVar.setFontFeatureSettings(eafVar.getFontFeatureSettings());
        }
        if (eafVar.getTextGeometricTransform() != null && !t08.areEqual(eafVar.getTextGeometricTransform(), b4g.c.getNone$ui_text_release())) {
            kvVar.setTextScaleX(kvVar.getTextScaleX() * eafVar.getTextGeometricTransform().getScaleX());
            kvVar.setTextSkewX(kvVar.getTextSkewX() + eafVar.getTextGeometricTransform().getSkewX());
        }
        kvVar.m2984setColor8_81llA(eafVar.m1648getColor0d7_KjU());
        kvVar.m2982setBrush12SF9DM(eafVar.getBrush(), v3f.b.m4826getUnspecifiedNHjbRc(), eafVar.getAlpha());
        kvVar.setShadow(eafVar.getShadow());
        kvVar.setTextDecoration(eafVar.getTextDecoration());
        kvVar.setDrawStyle(eafVar.getDrawStyle());
        if (f7g.m1773equalsimpl0(d7g.m1255getTypeUIouoOA(eafVar.m1652getLetterSpacingXSAIIZE()), aVar.m1778getSpUIouoOA()) && d7g.m1256getValueimpl(eafVar.m1652getLetterSpacingXSAIIZE()) != 0.0f) {
            float textSize = kvVar.getTextSize() * kvVar.getTextScaleX();
            float fMo647toPxR2X_6o = cz3Var.mo647toPxR2X_6o(eafVar.m1652getLetterSpacingXSAIIZE());
            if (textSize != 0.0f) {
                kvVar.setLetterSpacing(fMo647toPxR2X_6o / textSize);
            }
        } else if (f7g.m1773equalsimpl0(d7g.m1255getTypeUIouoOA(eafVar.m1652getLetterSpacingXSAIIZE()), aVar.m1777getEmUIouoOA())) {
            kvVar.setLetterSpacing(d7g.m1256getValueimpl(eafVar.m1652getLetterSpacingXSAIIZE()));
        }
        return m5170generateFallbackSpanStyle62GTOB8(eafVar.m1652getLetterSpacingXSAIIZE(), z, eafVar.m1646getBackground0d7_KjU(), eafVar.m1647getBaselineShift5SSeXJ0());
    }

    public static /* synthetic */ eaf applySpanStyle$default(kv kvVar, eaf eafVar, en6 en6Var, cz3 cz3Var, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return applySpanStyle(kvVar, eafVar, en6Var, cz3Var, z);
    }

    public static final float correctBlurRadius(float f) {
        if (f == 0.0f) {
            return Float.MIN_VALUE;
        }
        return f;
    }

    /* JADX INFO: renamed from: generateFallbackSpanStyle-62GTOB8, reason: not valid java name */
    private static final eaf m5170generateFallbackSpanStyle62GTOB8(long j, boolean z, long j2, et0 et0Var) {
        long jM1620getUnspecified0d7_KjU = j2;
        boolean z2 = false;
        boolean z3 = z && f7g.m1773equalsimpl0(d7g.m1255getTypeUIouoOA(j), f7g.b.m1778getSpUIouoOA()) && d7g.m1256getValueimpl(j) != 0.0f;
        e92.a aVar = e92.b;
        boolean z4 = (e92.m1585equalsimpl0(jM1620getUnspecified0d7_KjU, aVar.m1620getUnspecified0d7_KjU()) || e92.m1585equalsimpl0(jM1620getUnspecified0d7_KjU, aVar.m1619getTransparent0d7_KjU())) ? false : true;
        if (et0Var != null) {
            if (!et0.m1730equalsimpl0(et0Var.m1733unboximpl(), et0.b.m1737getNoney9eOQZs())) {
                z2 = true;
            }
        }
        if (!z3 && !z4 && !z2) {
            return null;
        }
        long jM1267getUnspecifiedXSAIIZE = z3 ? j : d7g.b.m1267getUnspecifiedXSAIIZE();
        if (!z4) {
            jM1620getUnspecified0d7_KjU = aVar.m1620getUnspecified0d7_KjU();
        }
        return new eaf(0L, 0L, (rd6) null, (nd6) null, (od6) null, (lc6) null, (String) null, jM1267getUnspecifiedXSAIIZE, z2 ? et0Var : null, (b4g) null, (r19) null, jM1620getUnspecified0d7_KjU, (o1g) null, (dpe) null, (ogc) null, (fi4) null, 63103, (oo3) null);
    }

    public static final boolean hasFontAttributes(@dza eaf eafVar) {
        return (eafVar.getFontFamily() == null && eafVar.m1650getFontStyle4Lr2A7w() == null && eafVar.getFontWeight() == null) ? false : true;
    }

    public static final void setTextMotion(@dza kv kvVar, @k1b t5g t5gVar) {
        if (t5gVar == null) {
            t5gVar = t5g.c.getStatic();
        }
        kvVar.setFlags(t5gVar.getSubpixelTextPositioning$ui_text_release() ? kvVar.getFlags() | 128 : kvVar.getFlags() & (-129));
        int iM4470getLinearity4e0Vf04$ui_text_release = t5gVar.m4470getLinearity4e0Vf04$ui_text_release();
        t5g.b.a aVar = t5g.b.b;
        if (t5g.b.m4474equalsimpl0(iM4470getLinearity4e0Vf04$ui_text_release, aVar.m4479getLinear4e0Vf04())) {
            kvVar.setFlags(kvVar.getFlags() | 64);
            kvVar.setHinting(0);
        } else if (t5g.b.m4474equalsimpl0(iM4470getLinearity4e0Vf04$ui_text_release, aVar.m4478getFontHinting4e0Vf04())) {
            kvVar.getFlags();
            kvVar.setHinting(1);
        } else if (!t5g.b.m4474equalsimpl0(iM4470getLinearity4e0Vf04$ui_text_release, aVar.m4480getNone4e0Vf04())) {
            kvVar.getFlags();
        } else {
            kvVar.getFlags();
            kvVar.setHinting(0);
        }
    }
}
