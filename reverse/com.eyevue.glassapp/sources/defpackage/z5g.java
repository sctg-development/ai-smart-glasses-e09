package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTextPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPainter.kt\nandroidx/compose/ui/text/TextPainterKt\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,399:1\n272#2,14:400\n272#2,14:414\n272#2,9:428\n282#2,4:440\n272#2,14:444\n702#3:437\n708#3:438\n696#3:439\n205#4:458\n205#4:461\n26#5:459\n26#5:460\n26#5:462\n26#5:463\n*S KotlinDebug\n*F\n+ 1 TextPainter.kt\nandroidx/compose/ui/text/TextPainterKt\n*L\n167#1:400,14\n233#1:414,14\n277#1:428,9\n277#1:440,4\n337#1:444,14\n284#1:437\n297#1:438\n297#1:439\n375#1:458\n387#1:461\n378#1:459\n380#1:460\n390#1:462\n392#1:463\n*E\n"})
public final class z5g {
    private static final void clip(hi4 hi4Var, d5g d5gVar) {
        if (!d5gVar.getHasVisualOverflow() || w5g.m5003equalsimpl0(d5gVar.getLayoutInput().m998getOverflowgIe3tQ8(), w5g.b.m5012getVisiblegIe3tQ8())) {
            return;
        }
        hi4.m2185clipRectN_I0leg$default(hi4Var, 0.0f, 0.0f, xu7.m5248getWidthimpl(d5gVar.m1244getSizeYbymL2g()), xu7.m5247getHeightimpl(d5gVar.m1244getSizeYbymL2g()), 0, 16, null);
    }

    /* JADX INFO: renamed from: drawText-JFhB2K4, reason: not valid java name */
    public static final void m5597drawTextJFhB2K4(@dza wh4 wh4Var, @dza q5g q5gVar, @dza iz izVar, long j, @dza s6g s6gVar, int i, boolean z, int i2, @dza List<iz.c<efc>> list, long j2, int i3) {
        d5g d5gVarM3913measurexDpz5zY$default = q5g.m3913measurexDpz5zY$default(q5gVar, izVar, s6gVar, i, z, i2, list, m5605textLayoutConstraintsv_w8tDc(wh4Var, j2, j), wh4Var.getLayoutDirection(), wh4Var, null, false, x5.g, null);
        ph4 drawContext = wh4Var.getDrawContext();
        long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            hi4 transform = drawContext.getTransform();
            transform.translate(kib.m2899getXimpl(j), kib.m2900getYimpl(j));
            clip(transform, d5gVarM3913measurexDpz5zY$default);
            d5gVarM3913measurexDpz5zY$default.getMultiParagraph().m1712paintLG529CI(wh4Var.getDrawContext().getCanvas(), (32 & 2) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : 0L, (32 & 4) != 0 ? null : null, (32 & 8) != 0 ? null : null, (32 & 16) == 0 ? null : null, (32 & 32) != 0 ? wh4.v.m5075getDefaultBlendMode0nO6VwU() : i3);
        } finally {
            drawContext.getCanvas().restore();
            drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
        }
    }

    /* JADX INFO: renamed from: drawText-LVfH_YU, reason: not valid java name */
    public static final void m5599drawTextLVfH_YU(@dza wh4 wh4Var, @dza d5g d5gVar, @dza qc1 qc1Var, long j, float f, @k1b dpe dpeVar, @k1b o1g o1gVar, @k1b fi4 fi4Var, int i) {
        dpe shadow = dpeVar == null ? d5gVar.getLayoutInput().getStyle().getShadow() : dpeVar;
        o1g textDecoration = o1gVar == null ? d5gVar.getLayoutInput().getStyle().getTextDecoration() : o1gVar;
        fi4 drawStyle = fi4Var == null ? d5gVar.getLayoutInput().getStyle().getDrawStyle() : fi4Var;
        ph4 drawContext = wh4Var.getDrawContext();
        long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            hi4 transform = drawContext.getTransform();
            transform.translate(kib.m2899getXimpl(j), kib.m2900getYimpl(j));
            clip(transform, d5gVar);
            d5gVar.getMultiParagraph().m1714painthn5TExg(wh4Var.getDrawContext().getCanvas(), qc1Var, !Float.isNaN(f) ? f : d5gVar.getLayoutInput().getStyle().getAlpha(), shadow, textDecoration, drawStyle, i);
        } finally {
            drawContext.getCanvas().restore();
            drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
        }
    }

    /* JADX INFO: renamed from: drawText-TPWCCtM, reason: not valid java name */
    public static final void m5601drawTextTPWCCtM(@dza wh4 wh4Var, @dza q5g q5gVar, @dza String str, long j, @dza s6g s6gVar, int i, boolean z, int i2, long j2, int i3) {
        d5g d5gVarM3913measurexDpz5zY$default = q5g.m3913measurexDpz5zY$default(q5gVar, new iz(str, null, null, 6, null), s6gVar, i, z, i2, null, m5605textLayoutConstraintsv_w8tDc(wh4Var, j2, j), wh4Var.getLayoutDirection(), wh4Var, null, false, 1568, null);
        ph4 drawContext = wh4Var.getDrawContext();
        long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            hi4 transform = drawContext.getTransform();
            transform.translate(kib.m2899getXimpl(j), kib.m2900getYimpl(j));
            clip(transform, d5gVarM3913measurexDpz5zY$default);
            d5gVarM3913measurexDpz5zY$default.getMultiParagraph().m1712paintLG529CI(wh4Var.getDrawContext().getCanvas(), (32 & 2) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : 0L, (32 & 4) != 0 ? null : null, (32 & 8) != 0 ? null : null, (32 & 16) == 0 ? null : null, (32 & 32) != 0 ? wh4.v.m5075getDefaultBlendMode0nO6VwU() : i3);
        } finally {
            drawContext.getCanvas().restore();
            drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
        }
    }

    /* JADX INFO: renamed from: drawText-d8-rzKo, reason: not valid java name */
    public static final void m5603drawTextd8rzKo(@dza wh4 wh4Var, @dza d5g d5gVar, long j, long j2, float f, @k1b dpe dpeVar, @k1b o1g o1gVar, @k1b fi4 fi4Var, int i) {
        dpe shadow = dpeVar == null ? d5gVar.getLayoutInput().getStyle().getShadow() : dpeVar;
        o1g textDecoration = o1gVar == null ? d5gVar.getLayoutInput().getStyle().getTextDecoration() : o1gVar;
        fi4 drawStyle = fi4Var == null ? d5gVar.getLayoutInput().getStyle().getDrawStyle() : fi4Var;
        ph4 drawContext = wh4Var.getDrawContext();
        long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            hi4 transform = drawContext.getTransform();
            transform.translate(kib.m2899getXimpl(j2), kib.m2900getYimpl(j2));
            clip(transform, d5gVar);
            qc1 brush = d5gVar.getLayoutInput().getStyle().getBrush();
            if (brush == null || j != 16) {
                d5gVar.getMultiParagraph().m1712paintLG529CI(wh4Var.getDrawContext().getCanvas(), y1g.m5355modulateDxMtmZc(j != 16 ? j : d5gVar.getLayoutInput().getStyle().m4291getColor0d7_KjU(), f), shadow, textDecoration, drawStyle, i);
            } else {
                d5gVar.getMultiParagraph().m1714painthn5TExg(wh4Var.getDrawContext().getCanvas(), brush, !Float.isNaN(f) ? f : d5gVar.getLayoutInput().getStyle().getAlpha(), shadow, textDecoration, drawStyle, i);
            }
        } finally {
            drawContext.getCanvas().restore();
            drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
        }
    }

    /* JADX INFO: renamed from: textLayoutConstraints-v_w8tDc, reason: not valid java name */
    private static final long m5605textLayoutConstraintsv_w8tDc(wh4 wh4Var, long j, long j2) {
        int iRound;
        int iRound2;
        int iRound3;
        int iRound4 = 0;
        if (j == rp7.d || Float.isNaN(v3f.m4818getWidthimpl(j))) {
            iRound = Math.round((float) Math.ceil(v3f.m4818getWidthimpl(wh4Var.mo4389getSizeNHjbRc()) - kib.m2899getXimpl(j2)));
            iRound2 = 0;
        } else {
            iRound2 = Math.round((float) Math.ceil(v3f.m4818getWidthimpl(j)));
            iRound = iRound2;
        }
        if (j == rp7.d || Float.isNaN(v3f.m4815getHeightimpl(j))) {
            iRound3 = Math.round((float) Math.ceil(v3f.m4815getHeightimpl(wh4Var.mo4389getSizeNHjbRc()) - kib.m2900getYimpl(j2)));
        } else {
            iRound4 = Math.round((float) Math.ceil(v3f.m4815getHeightimpl(j)));
            iRound3 = iRound4;
        }
        return nu2.Constraints(iRound2, iRound, iRound4, iRound3);
    }
}
