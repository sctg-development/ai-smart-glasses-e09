package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSpanStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpanStyle.kt\nandroidx/compose/ui/text/SpanStyleKt\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n*L\n1#1,950:1\n708#2:951\n696#2:952\n696#2:954\n696#2:956\n708#2:957\n696#2:958\n251#3:953\n251#3:955\n*S KotlinDebug\n*F\n+ 1 SpanStyle.kt\nandroidx/compose/ui/text/SpanStyleKt\n*L\n848#1:951\n848#1:952\n890#1:954\n905#1:956\n937#1:957\n937#1:958\n889#1:953\n895#1:955\n*E\n"})
public final class faf {
    public static final long a = e7g.getSp(14);
    public static final long b = e7g.getSp(0);
    public static final long c;
    public static final long d;

    @dza
    public static final x3g e;

    public static final class a extends ah8 implements dm6<x3g> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final x3g invoke() {
            return faf.e;
        }
    }

    static {
        e92.a aVar = e92.b;
        c = aVar.m1619getTransparent0d7_KjU();
        long jM1610getBlack0d7_KjU = aVar.m1610getBlack0d7_KjU();
        d = jM1610getBlack0d7_KjU;
        e = x3g.a.m5169from8_81llA(jM1610getBlack0d7_KjU);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0033  */
    @dza
    /* JADX INFO: renamed from: fastMerge-dSHsh3o, reason: not valid java name */
    public static final eaf m1787fastMergedSHsh3o(@dza eaf eafVar, long j, @k1b qc1 qc1Var, float f, long j2, @k1b rd6 rd6Var, @k1b nd6 nd6Var, @k1b od6 od6Var, @k1b lc6 lc6Var, @k1b String str, long j3, @k1b et0 et0Var, @k1b b4g b4gVar, @k1b r19 r19Var, long j4, @k1b o1g o1gVar, @k1b dpe dpeVar, @k1b ogc ogcVar, @k1b fi4 fi4Var) {
        b4g textGeometricTransform;
        long jM1646getBackground0d7_KjU;
        ogc ogcVar2;
        fi4 drawStyle;
        rd6 fontWeight = rd6Var;
        nd6 nd6VarM1650getFontStyle4Lr2A7w = nd6Var;
        od6 od6VarM1651getFontSynthesisZQGJjVo = od6Var;
        String fontFeatureSettings = str;
        et0 et0VarM1647getBaselineShift5SSeXJ0 = et0Var;
        if (!e7g.m1565isUnspecifiedR2X_6o(j2) && !d7g.m1253equalsimpl0(j2, eafVar.m1649getFontSizeXSAIIZE())) {
            textGeometricTransform = b4gVar;
            jM1646getBackground0d7_KjU = j4;
            ogcVar2 = ogcVar;
            drawStyle = fi4Var;
        } else if ((qc1Var != null || j == 16 || e92.m1585equalsimpl0(j, eafVar.getTextForegroundStyle$ui_text_release().mo4488getColor0d7_KjU())) && ((nd6VarM1650getFontStyle4Lr2A7w == null || t08.areEqual(nd6VarM1650getFontStyle4Lr2A7w, eafVar.m1650getFontStyle4Lr2A7w())) && ((fontWeight == null || t08.areEqual(fontWeight, eafVar.getFontWeight())) && ((lc6Var == null || lc6Var == eafVar.getFontFamily()) && (e7g.m1565isUnspecifiedR2X_6o(j3) || d7g.m1253equalsimpl0(j3, eafVar.m1652getLetterSpacingXSAIIZE())))))) {
            if ((o1gVar == null || t08.areEqual(o1gVar, eafVar.getTextDecoration())) && t08.areEqual(qc1Var, eafVar.getTextForegroundStyle$ui_text_release().getBrush()) && ((qc1Var == null || f == eafVar.getTextForegroundStyle$ui_text_release().getAlpha()) && ((od6VarM1651getFontSynthesisZQGJjVo == null || t08.areEqual(od6VarM1651getFontSynthesisZQGJjVo, eafVar.m1651getFontSynthesisZQGJjVo())) && ((fontFeatureSettings == null || t08.areEqual(fontFeatureSettings, eafVar.getFontFeatureSettings())) && (et0VarM1647getBaselineShift5SSeXJ0 == null || t08.areEqual(et0VarM1647getBaselineShift5SSeXJ0, eafVar.m1647getBaselineShift5SSeXJ0())))))) {
                textGeometricTransform = b4gVar;
                if ((textGeometricTransform == null || t08.areEqual(textGeometricTransform, eafVar.getTextGeometricTransform())) && (r19Var == null || t08.areEqual(r19Var, eafVar.getLocaleList()))) {
                    jM1646getBackground0d7_KjU = j4;
                    if ((jM1646getBackground0d7_KjU == 16 || e92.m1585equalsimpl0(jM1646getBackground0d7_KjU, eafVar.m1646getBackground0d7_KjU())) && (dpeVar == null || t08.areEqual(dpeVar, eafVar.getShadow()))) {
                        ogcVar2 = ogcVar;
                        if (ogcVar2 == null || t08.areEqual(ogcVar2, eafVar.getPlatformStyle())) {
                            drawStyle = fi4Var;
                            if (drawStyle == null || t08.areEqual(drawStyle, eafVar.getDrawStyle())) {
                                return eafVar;
                            }
                            eafVar = eafVar;
                        } else {
                            eafVar = eafVar;
                            drawStyle = fi4Var;
                        }
                    } else {
                        eafVar = eafVar;
                        ogcVar2 = ogcVar;
                        drawStyle = fi4Var;
                    }
                }
            } else {
                textGeometricTransform = b4gVar;
            }
            jM1646getBackground0d7_KjU = j4;
            ogcVar2 = ogcVar;
            drawStyle = fi4Var;
        } else {
            textGeometricTransform = b4gVar;
            jM1646getBackground0d7_KjU = j4;
            ogcVar2 = ogcVar;
            drawStyle = fi4Var;
        }
        x3g x3gVarMerge = eafVar.getTextForegroundStyle$ui_text_release().merge(qc1Var != null ? x3g.a.from(qc1Var, f) : x3g.a.m5169from8_81llA(j));
        lc6 fontFamily = lc6Var == null ? eafVar.getFontFamily() : lc6Var;
        long jM1649getFontSizeXSAIIZE = !e7g.m1565isUnspecifiedR2X_6o(j2) ? j2 : eafVar.m1649getFontSizeXSAIIZE();
        if (fontWeight == null) {
            fontWeight = eafVar.getFontWeight();
        }
        if (nd6VarM1650getFontStyle4Lr2A7w == null) {
            nd6VarM1650getFontStyle4Lr2A7w = eafVar.m1650getFontStyle4Lr2A7w();
        }
        if (od6VarM1651getFontSynthesisZQGJjVo == null) {
            od6VarM1651getFontSynthesisZQGJjVo = eafVar.m1651getFontSynthesisZQGJjVo();
        }
        if (fontFeatureSettings == null) {
            fontFeatureSettings = eafVar.getFontFeatureSettings();
        }
        long jM1652getLetterSpacingXSAIIZE = !e7g.m1565isUnspecifiedR2X_6o(j3) ? j3 : eafVar.m1652getLetterSpacingXSAIIZE();
        if (et0VarM1647getBaselineShift5SSeXJ0 == null) {
            et0VarM1647getBaselineShift5SSeXJ0 = eafVar.m1647getBaselineShift5SSeXJ0();
        }
        if (textGeometricTransform == null) {
            textGeometricTransform = eafVar.getTextGeometricTransform();
        }
        r19 localeList = r19Var == null ? eafVar.getLocaleList() : r19Var;
        if (jM1646getBackground0d7_KjU == 16) {
            jM1646getBackground0d7_KjU = eafVar.m1646getBackground0d7_KjU();
        }
        o1g textDecoration = o1gVar == null ? eafVar.getTextDecoration() : o1gVar;
        dpe shadow = dpeVar == null ? eafVar.getShadow() : dpeVar;
        ogc ogcVarMergePlatformStyle = mergePlatformStyle(eafVar, ogcVar2);
        if (drawStyle == null) {
            drawStyle = eafVar.getDrawStyle();
        }
        return new eaf(x3gVarMerge, jM1649getFontSizeXSAIIZE, fontWeight, nd6VarM1650getFontStyle4Lr2A7w, od6VarM1651getFontSynthesisZQGJjVo, fontFamily, fontFeatureSettings, jM1652getLetterSpacingXSAIIZE, et0VarM1647getBaselineShift5SSeXJ0, textGeometricTransform, localeList, jM1646getBackground0d7_KjU, textDecoration, shadow, ogcVarMergePlatformStyle, drawStyle, (oo3) null);
    }

    @dza
    public static final eaf lerp(@dza eaf eafVar, @dza eaf eafVar2, float f) {
        x3g x3gVarLerp = y1g.lerp(eafVar.getTextForegroundStyle$ui_text_release(), eafVar2.getTextForegroundStyle$ui_text_release(), f);
        lc6 lc6Var = (lc6) lerpDiscrete(eafVar.getFontFamily(), eafVar2.getFontFamily(), f);
        long jM1788lerpTextUnitInheritableC3pnCVY = m1788lerpTextUnitInheritableC3pnCVY(eafVar.m1649getFontSizeXSAIIZE(), eafVar2.m1649getFontSizeXSAIIZE(), f);
        rd6 fontWeight = eafVar.getFontWeight();
        if (fontWeight == null) {
            fontWeight = rd6.b.getNormal();
        }
        rd6 fontWeight2 = eafVar2.getFontWeight();
        if (fontWeight2 == null) {
            fontWeight2 = rd6.b.getNormal();
        }
        rd6 rd6VarLerp = ud6.lerp(fontWeight, fontWeight2, f);
        nd6 nd6Var = (nd6) lerpDiscrete(eafVar.m1650getFontStyle4Lr2A7w(), eafVar2.m1650getFontStyle4Lr2A7w(), f);
        od6 od6Var = (od6) lerpDiscrete(eafVar.m1651getFontSynthesisZQGJjVo(), eafVar2.m1651getFontSynthesisZQGJjVo(), f);
        String str = (String) lerpDiscrete(eafVar.getFontFeatureSettings(), eafVar2.getFontFeatureSettings(), f);
        long jM1788lerpTextUnitInheritableC3pnCVY2 = m1788lerpTextUnitInheritableC3pnCVY(eafVar.m1652getLetterSpacingXSAIIZE(), eafVar2.m1652getLetterSpacingXSAIIZE(), f);
        et0 et0VarM1647getBaselineShift5SSeXJ0 = eafVar.m1647getBaselineShift5SSeXJ0();
        float fM1733unboximpl = et0VarM1647getBaselineShift5SSeXJ0 != null ? et0VarM1647getBaselineShift5SSeXJ0.m1733unboximpl() : et0.m1728constructorimpl(0.0f);
        et0 et0VarM1647getBaselineShift5SSeXJ1 = eafVar2.m1647getBaselineShift5SSeXJ0();
        float fM1893lerpjWV1Mfo = ft0.m1893lerpjWV1Mfo(fM1733unboximpl, et0VarM1647getBaselineShift5SSeXJ1 != null ? et0VarM1647getBaselineShift5SSeXJ1.m1733unboximpl() : et0.m1728constructorimpl(0.0f), f);
        b4g textGeometricTransform = eafVar.getTextGeometricTransform();
        if (textGeometricTransform == null) {
            textGeometricTransform = b4g.c.getNone$ui_text_release();
        }
        b4g textGeometricTransform2 = eafVar2.getTextGeometricTransform();
        if (textGeometricTransform2 == null) {
            textGeometricTransform2 = b4g.c.getNone$ui_text_release();
        }
        b4g b4gVarLerp = c4g.lerp(textGeometricTransform, textGeometricTransform2, f);
        r19 r19Var = (r19) lerpDiscrete(eafVar.getLocaleList(), eafVar2.getLocaleList(), f);
        long jM3836lerpjxsXWHM = p92.m3836lerpjxsXWHM(eafVar.m1646getBackground0d7_KjU(), eafVar2.m1646getBackground0d7_KjU(), f);
        o1g o1gVar = (o1g) lerpDiscrete(eafVar.getTextDecoration(), eafVar2.getTextDecoration(), f);
        dpe shadow = eafVar.getShadow();
        if (shadow == null) {
            shadow = new dpe(0L, 0L, 0.0f, 7, null);
        }
        dpe shadow2 = eafVar2.getShadow();
        if (shadow2 == null) {
            shadow2 = new dpe(0L, 0L, 0.0f, 7, null);
        }
        return new eaf(x3gVarLerp, jM1788lerpTextUnitInheritableC3pnCVY, rd6VarLerp, nd6Var, od6Var, lc6Var, str, jM1788lerpTextUnitInheritableC3pnCVY2, et0.m1727boximpl(fM1893lerpjWV1Mfo), b4gVarLerp, r19Var, jM3836lerpjxsXWHM, o1gVar, fpe.lerp(shadow, shadow2, f), lerpPlatformStyle(eafVar.getPlatformStyle(), eafVar2.getPlatformStyle(), f), (fi4) lerpDiscrete(eafVar.getDrawStyle(), eafVar2.getDrawStyle(), f), (oo3) null);
    }

    public static final <T> T lerpDiscrete(T t, T t2, float f) {
        return ((double) f) < 0.5d ? t : t2;
    }

    private static final ogc lerpPlatformStyle(ogc ogcVar, ogc ogcVar2, float f) {
        if (ogcVar == null && ogcVar2 == null) {
            return null;
        }
        if (ogcVar == null) {
            ogcVar = ogc.a.getDefault();
        }
        if (ogcVar2 == null) {
            ogcVar2 = ogc.a.getDefault();
        }
        return mv.lerp(ogcVar, ogcVar2, f);
    }

    /* JADX INFO: renamed from: lerpTextUnitInheritable-C3pnCVY, reason: not valid java name */
    public static final long m1788lerpTextUnitInheritableC3pnCVY(long j, long j2, float f) {
        return (e7g.m1565isUnspecifiedR2X_6o(j) || e7g.m1565isUnspecifiedR2X_6o(j2)) ? ((d7g) lerpDiscrete(d7g.m1246boximpl(j), d7g.m1246boximpl(j2), f)).m1265unboximpl() : e7g.m1567lerpC3pnCVY(j, j2, f);
    }

    private static final ogc mergePlatformStyle(eaf eafVar, ogc ogcVar) {
        if (eafVar.getPlatformStyle() == null) {
            return ogcVar;
        }
        return ogcVar == null ? eafVar.getPlatformStyle() : eafVar.getPlatformStyle().merge(ogcVar);
    }

    @dza
    public static final eaf resolveSpanStyleDefaults(@dza eaf eafVar) {
        x3g x3gVarTakeOrElse = eafVar.getTextForegroundStyle$ui_text_release().takeOrElse(a.a);
        long jM1649getFontSizeXSAIIZE = e7g.m1565isUnspecifiedR2X_6o(eafVar.m1649getFontSizeXSAIIZE()) ? a : eafVar.m1649getFontSizeXSAIIZE();
        rd6 fontWeight = eafVar.getFontWeight();
        if (fontWeight == null) {
            fontWeight = rd6.b.getNormal();
        }
        rd6 rd6Var = fontWeight;
        nd6 nd6VarM1650getFontStyle4Lr2A7w = eafVar.m1650getFontStyle4Lr2A7w();
        nd6 nd6VarM3387boximpl = nd6.m3387boximpl(nd6VarM1650getFontStyle4Lr2A7w != null ? nd6VarM1650getFontStyle4Lr2A7w.m3393unboximpl() : nd6.b.m3397getNormal_LCdwA());
        od6 od6VarM1651getFontSynthesisZQGJjVo = eafVar.m1651getFontSynthesisZQGJjVo();
        od6 od6VarM3570boximpl = od6.m3570boximpl(od6VarM1651getFontSynthesisZQGJjVo != null ? od6VarM1651getFontSynthesisZQGJjVo.m3578unboximpl() : od6.b.m3579getAllGVVA2EU());
        lc6 fontFamily = eafVar.getFontFamily();
        if (fontFamily == null) {
            fontFamily = lc6.b.getDefault();
        }
        lc6 lc6Var = fontFamily;
        String fontFeatureSettings = eafVar.getFontFeatureSettings();
        if (fontFeatureSettings == null) {
            fontFeatureSettings = "";
        }
        String str = fontFeatureSettings;
        long jM1652getLetterSpacingXSAIIZE = e7g.m1565isUnspecifiedR2X_6o(eafVar.m1652getLetterSpacingXSAIIZE()) ? b : eafVar.m1652getLetterSpacingXSAIIZE();
        et0 et0VarM1647getBaselineShift5SSeXJ0 = eafVar.m1647getBaselineShift5SSeXJ0();
        et0 et0VarM1727boximpl = et0.m1727boximpl(et0VarM1647getBaselineShift5SSeXJ0 != null ? et0VarM1647getBaselineShift5SSeXJ0.m1733unboximpl() : et0.b.m1737getNoney9eOQZs());
        b4g textGeometricTransform = eafVar.getTextGeometricTransform();
        if (textGeometricTransform == null) {
            textGeometricTransform = b4g.c.getNone$ui_text_release();
        }
        b4g b4gVar = textGeometricTransform;
        r19 localeList = eafVar.getLocaleList();
        if (localeList == null) {
            localeList = r19.c.getCurrent();
        }
        r19 r19Var = localeList;
        long jM1646getBackground0d7_KjU = eafVar.m1646getBackground0d7_KjU();
        if (jM1646getBackground0d7_KjU == 16) {
            jM1646getBackground0d7_KjU = c;
        }
        long j = jM1646getBackground0d7_KjU;
        o1g textDecoration = eafVar.getTextDecoration();
        if (textDecoration == null) {
            textDecoration = o1g.b.getNone();
        }
        o1g o1gVar = textDecoration;
        dpe shadow = eafVar.getShadow();
        if (shadow == null) {
            shadow = dpe.d.getNone();
        }
        dpe dpeVar = shadow;
        ogc platformStyle = eafVar.getPlatformStyle();
        fi4 drawStyle = eafVar.getDrawStyle();
        if (drawStyle == null) {
            drawStyle = oj5.a;
        }
        return new eaf(x3gVarTakeOrElse, jM1649getFontSizeXSAIIZE, rd6Var, nd6VarM3387boximpl, od6VarM3570boximpl, lc6Var, str, jM1652getLetterSpacingXSAIIZE, et0VarM1727boximpl, b4gVar, r19Var, j, o1gVar, dpeVar, platformStyle, drawStyle, (oo3) null);
    }
}
