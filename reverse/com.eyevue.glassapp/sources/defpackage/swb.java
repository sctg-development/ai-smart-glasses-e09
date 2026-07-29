package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nParagraphStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParagraphStyle.kt\nandroidx/compose/ui/text/ParagraphStyleKt\n+ 2 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n*L\n1#1,538:1\n251#2:539\n*S KotlinDebug\n*F\n+ 1 ParagraphStyle.kt\nandroidx/compose/ui/text/ParagraphStyleKt\n*L\n500#1:539\n*E\n"})
public final class swb {
    public static final long a = d7g.b.m1267getUnspecifiedXSAIIZE();

    @dza
    /* JADX INFO: renamed from: fastMerge-j5T8yCg, reason: not valid java name */
    public static final rwb m4441fastMergej5T8yCg(@dza rwb rwbVar, int i, int i2, long j, @k1b j4g j4gVar, @k1b kgc kgcVar, @k1b kt8 kt8Var, int i3, int i4, @k1b t5g t5gVar) {
        long j2;
        int iM4232getTextAligne0LSkKk = i;
        j4g textIndent = j4gVar;
        a1g.a aVar = a1g.b;
        if (a1g.m3equalsimpl0(iM4232getTextAligne0LSkKk, aVar.m13getUnspecifiede0LSkKk()) || a1g.m3equalsimpl0(iM4232getTextAligne0LSkKk, rwbVar.m4232getTextAligne0LSkKk())) {
            if (e7g.m1565isUnspecifiedR2X_6o(j)) {
                j2 = j;
            } else {
                j2 = j;
                if (d7g.m1253equalsimpl0(j2, rwbVar.m4230getLineHeightXSAIIZE())) {
                }
            }
            if ((textIndent == null || t08.areEqual(textIndent, rwbVar.getTextIndent())) && ((u1g.m4566equalsimpl0(i2, u1g.b.m4575getUnspecifieds_7Xco()) || u1g.m4566equalsimpl0(i2, rwbVar.m4234getTextDirections_7Xco())) && ((kgcVar == null || t08.areEqual(kgcVar, rwbVar.getPlatformStyle())) && ((kt8Var == null || t08.areEqual(kt8Var, rwbVar.getLineHeightStyle())) && ((gt8.m2017equalsimpl0(i3, gt8.b.m2031getUnspecifiedrAG3T2k()) || gt8.m2017equalsimpl0(i3, rwbVar.m4229getLineBreakrAG3T2k())) && ((gc7.m1932equalsimpl0(i4, gc7.b.m1938getUnspecifiedvmbZdU8()) || gc7.m1932equalsimpl0(i4, rwbVar.m4227getHyphensvmbZdU8())) && (t5gVar == null || t08.areEqual(t5gVar, rwbVar.getTextMotion())))))))) {
                return rwbVar;
            }
        } else {
            j2 = j;
        }
        long jM4230getLineHeightXSAIIZE = e7g.m1565isUnspecifiedR2X_6o(j) ? rwbVar.m4230getLineHeightXSAIIZE() : j2;
        if (textIndent == null) {
            textIndent = rwbVar.getTextIndent();
        }
        j4g j4gVar2 = textIndent;
        if (a1g.m3equalsimpl0(iM4232getTextAligne0LSkKk, aVar.m13getUnspecifiede0LSkKk())) {
            iM4232getTextAligne0LSkKk = rwbVar.m4232getTextAligne0LSkKk();
        }
        return new rwb(iM4232getTextAligne0LSkKk, !u1g.m4566equalsimpl0(i2, u1g.b.m4575getUnspecifieds_7Xco()) ? i2 : rwbVar.m4234getTextDirections_7Xco(), jM4230getLineHeightXSAIIZE, j4gVar2, mergePlatformStyle(rwbVar, kgcVar), kt8Var == null ? rwbVar.getLineHeightStyle() : kt8Var, !gt8.m2017equalsimpl0(i3, gt8.b.m2031getUnspecifiedrAG3T2k()) ? i3 : rwbVar.m4229getLineBreakrAG3T2k(), !gc7.m1932equalsimpl0(i4, gc7.b.m1938getUnspecifiedvmbZdU8()) ? i4 : rwbVar.m4227getHyphensvmbZdU8(), t5gVar == null ? rwbVar.getTextMotion() : t5gVar, (oo3) null);
    }

    @dza
    @edf
    public static final rwb lerp(@dza rwb rwbVar, @dza rwb rwbVar2, float f) {
        int iM6unboximpl = ((a1g) faf.lerpDiscrete(a1g.m0boximpl(rwbVar.m4232getTextAligne0LSkKk()), a1g.m0boximpl(rwbVar2.m4232getTextAligne0LSkKk()), f)).m6unboximpl();
        int iM4569unboximpl = ((u1g) faf.lerpDiscrete(u1g.m4563boximpl(rwbVar.m4234getTextDirections_7Xco()), u1g.m4563boximpl(rwbVar2.m4234getTextDirections_7Xco()), f)).m4569unboximpl();
        long jM1788lerpTextUnitInheritableC3pnCVY = faf.m1788lerpTextUnitInheritableC3pnCVY(rwbVar.m4230getLineHeightXSAIIZE(), rwbVar2.m4230getLineHeightXSAIIZE(), f);
        j4g textIndent = rwbVar.getTextIndent();
        if (textIndent == null) {
            textIndent = j4g.c.getNone();
        }
        j4g textIndent2 = rwbVar2.getTextIndent();
        if (textIndent2 == null) {
            textIndent2 = j4g.c.getNone();
        }
        return new rwb(iM6unboximpl, iM4569unboximpl, jM1788lerpTextUnitInheritableC3pnCVY, k4g.lerp(textIndent, textIndent2, f), lerpPlatformStyle(rwbVar.getPlatformStyle(), rwbVar2.getPlatformStyle(), f), (kt8) faf.lerpDiscrete(rwbVar.getLineHeightStyle(), rwbVar2.getLineHeightStyle(), f), ((gt8) faf.lerpDiscrete(gt8.m2011boximpl(rwbVar.m4229getLineBreakrAG3T2k()), gt8.m2011boximpl(rwbVar2.m4229getLineBreakrAG3T2k()), f)).m2023unboximpl(), ((gc7) faf.lerpDiscrete(gc7.m1929boximpl(rwbVar.m4227getHyphensvmbZdU8()), gc7.m1929boximpl(rwbVar2.m4227getHyphensvmbZdU8()), f)).m1935unboximpl(), (t5g) faf.lerpDiscrete(rwbVar.getTextMotion(), rwbVar2.getTextMotion(), f), (oo3) null);
    }

    private static final kgc lerpPlatformStyle(kgc kgcVar, kgc kgcVar2, float f) {
        if (kgcVar == null && kgcVar2 == null) {
            return null;
        }
        if (kgcVar == null) {
            kgcVar = kgc.c.getDefault();
        }
        if (kgcVar2 == null) {
            kgcVar2 = kgc.c.getDefault();
        }
        return mv.lerp(kgcVar, kgcVar2, f);
    }

    private static final kgc mergePlatformStyle(rwb rwbVar, kgc kgcVar) {
        if (rwbVar.getPlatformStyle() == null) {
            return kgcVar;
        }
        return kgcVar == null ? rwbVar.getPlatformStyle() : rwbVar.getPlatformStyle().merge(kgcVar);
    }

    @dza
    public static final rwb resolveParagraphStyleDefaults(@dza rwb rwbVar, @dza ti8 ti8Var) {
        int iM4232getTextAligne0LSkKk = rwbVar.m4232getTextAligne0LSkKk();
        a1g.a aVar = a1g.b;
        int iM12getStarte0LSkKk = a1g.m3equalsimpl0(iM4232getTextAligne0LSkKk, aVar.m13getUnspecifiede0LSkKk()) ? aVar.m12getStarte0LSkKk() : rwbVar.m4232getTextAligne0LSkKk();
        int iM4481resolveTextDirectionIhaHGbI = t6g.m4481resolveTextDirectionIhaHGbI(ti8Var, rwbVar.m4234getTextDirections_7Xco());
        long jM4230getLineHeightXSAIIZE = e7g.m1565isUnspecifiedR2X_6o(rwbVar.m4230getLineHeightXSAIIZE()) ? a : rwbVar.m4230getLineHeightXSAIIZE();
        j4g textIndent = rwbVar.getTextIndent();
        if (textIndent == null) {
            textIndent = j4g.c.getNone();
        }
        j4g j4gVar = textIndent;
        kgc platformStyle = rwbVar.getPlatformStyle();
        kt8 lineHeightStyle = rwbVar.getLineHeightStyle();
        int iM4229getLineBreakrAG3T2k = rwbVar.m4229getLineBreakrAG3T2k();
        gt8.a aVar2 = gt8.b;
        int iM2030getSimplerAG3T2k = gt8.m2017equalsimpl0(iM4229getLineBreakrAG3T2k, aVar2.m2031getUnspecifiedrAG3T2k()) ? aVar2.m2030getSimplerAG3T2k() : rwbVar.m4229getLineBreakrAG3T2k();
        int iM4227getHyphensvmbZdU8 = rwbVar.m4227getHyphensvmbZdU8();
        gc7.a aVar3 = gc7.b;
        int iM1937getNonevmbZdU8 = gc7.m1932equalsimpl0(iM4227getHyphensvmbZdU8, aVar3.m1938getUnspecifiedvmbZdU8()) ? aVar3.m1937getNonevmbZdU8() : rwbVar.m4227getHyphensvmbZdU8();
        t5g textMotion = rwbVar.getTextMotion();
        if (textMotion == null) {
            textMotion = t5g.c.getStatic();
        }
        return new rwb(iM12getStarte0LSkKk, iM4481resolveTextDirectionIhaHGbI, jM4230getLineHeightXSAIIZE, j4gVar, platformStyle, lineHeightStyle, iM2030getSimplerAG3T2k, iM1937getNonevmbZdU8, textMotion, (oo3) null);
    }
}
