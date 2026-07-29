package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class y5g {

    @dza
    public static final y5g a = new y5g();
    public static final int b = 0;

    private y5g() {
    }

    public final void paint(@dza cp1 cp1Var, @dza d5g d5gVar) {
        boolean z = d5gVar.getHasVisualOverflow() && !w5g.m5003equalsimpl0(d5gVar.getLayoutInput().m998getOverflowgIe3tQ8(), w5g.b.m5012getVisiblegIe3tQ8());
        if (z) {
            ocd ocdVarM4651Recttz77jQw = ucd.m4651Recttz77jQw(kib.b.m2915getZeroF1C5BW0(), c4f.Size(xu7.m5248getWidthimpl(d5gVar.m1244getSizeYbymL2g()), xu7.m5247getHeightimpl(d5gVar.m1244getSizeYbymL2g())));
            cp1Var.save();
            cp1.m1066clipRectmtrdDE$default(cp1Var, ocdVarM4651Recttz77jQw, 0, 2, null);
        }
        eaf spanStyle$ui_text_release = d5gVar.getLayoutInput().getStyle().getSpanStyle$ui_text_release();
        o1g textDecoration = spanStyle$ui_text_release.getTextDecoration();
        if (textDecoration == null) {
            textDecoration = o1g.b.getNone();
        }
        o1g o1gVar = textDecoration;
        dpe shadow = spanStyle$ui_text_release.getShadow();
        if (shadow == null) {
            shadow = dpe.d.getNone();
        }
        dpe dpeVar = shadow;
        fi4 drawStyle = spanStyle$ui_text_release.getDrawStyle();
        if (drawStyle == null) {
            drawStyle = oj5.a;
        }
        fi4 fi4Var = drawStyle;
        try {
            qc1 brush = spanStyle$ui_text_release.getBrush();
            if (brush != null) {
                d5gVar.getMultiParagraph().m1714painthn5TExg(cp1Var, brush, (64 & 4) != 0 ? Float.NaN : spanStyle$ui_text_release.getTextForegroundStyle$ui_text_release() != x3g.b.b ? spanStyle$ui_text_release.getTextForegroundStyle$ui_text_release().getAlpha() : 1.0f, (64 & 8) != 0 ? null : dpeVar, (64 & 16) != 0 ? null : o1gVar, (64 & 32) != 0 ? null : fi4Var, (64 & 64) != 0 ? wh4.v.m5075getDefaultBlendMode0nO6VwU() : 0);
            } else {
                d5gVar.getMultiParagraph().m1712paintLG529CI(cp1Var, (32 & 2) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : spanStyle$ui_text_release.getTextForegroundStyle$ui_text_release() != x3g.b.b ? spanStyle$ui_text_release.getTextForegroundStyle$ui_text_release().mo4488getColor0d7_KjU() : e92.b.m1610getBlack0d7_KjU(), (32 & 4) != 0 ? null : dpeVar, (32 & 8) != 0 ? null : o1gVar, (32 & 16) == 0 ? fi4Var : null, (32 & 32) != 0 ? wh4.v.m5075getDefaultBlendMode0nO6VwU() : 0);
            }
        } finally {
            if (z) {
                cp1Var.restore();
            }
        }
    }
}
