package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class owb {
    public static final int a = Integer.MAX_VALUE;

    @qz3(message = "Font.ResourceLoader is deprecated, instead pass FontFamily.Resolver", replaceWith = @bkd(expression = "Paragraph(text, style, spanStyles, placeholders, maxLines, ellipsis, width, density, fontFamilyResolver)", imports = {}))
    @dza
    public static final iwb Paragraph(@dza String str, @dza s6g s6gVar, @dza List<iz.c<eaf>> list, @dza List<iz.c<efc>> list2, int i, boolean z, float f, @dza cz3 cz3Var, @dza fc6.b bVar) {
        return yt.ActualParagraph(str, s6gVar, list, list2, i, z, f, cz3Var, bVar);
    }

    @dza
    /* JADX INFO: renamed from: Paragraph-UdtVg6A, reason: not valid java name */
    public static final iwb m3813ParagraphUdtVg6A(@dza String str, @dza s6g s6gVar, long j, @dza cz3 cz3Var, @dza lc6.b bVar, @dza List<iz.c<eaf>> list, @dza List<iz.c<efc>> list2, int i, boolean z) {
        return yt.m5549ActualParagraphO3s9Psw(str, s6gVar, list, list2, i, z, j, cz3Var, bVar);
    }

    @dza
    /* JADX INFO: renamed from: Paragraph-_EkL_-Y, reason: not valid java name */
    public static final iwb m3815Paragraph_EkL_Y(@dza mwb mwbVar, long j, int i, boolean z) {
        return yt.m5548ActualParagraphhBUhpc(mwbVar, i, z, j);
    }

    /* JADX INFO: renamed from: Paragraph-_EkL_-Y$default, reason: not valid java name */
    public static /* synthetic */ iwb m3816Paragraph_EkL_Y$default(mwb mwbVar, long j, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = Integer.MAX_VALUE;
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        return m3815Paragraph_EkL_Y(mwbVar, j, i, z);
    }

    public static final int ceilToInt(float f) {
        return (int) Math.ceil(f);
    }

    @qz3(message = "Paragraph that takes maximum allowed width is deprecated, pass constraints instead.", replaceWith = @bkd(expression = "Paragraph(text, style, Constraints(maxWidth = ceil(width).toInt()), density, fontFamilyResolver, spanStyles, placeholders, maxLines, ellipsis)", imports = {"kotlin.math.ceil", "androidx.compose.ui.unit.Constraints"}))
    @dza
    public static final iwb Paragraph(@dza String str, @dza s6g s6gVar, float f, @dza cz3 cz3Var, @dza lc6.b bVar, @dza List<iz.c<eaf>> list, @dza List<iz.c<efc>> list2, int i, boolean z) {
        return yt.m5549ActualParagraphO3s9Psw(str, s6gVar, list, list2, i, z, nu2.Constraints$default(0, ceilToInt(f), 0, 0, 13, null), cz3Var, bVar);
    }

    @qz3(message = "Paragraph that takes maximum allowed width is deprecated, pass constraints instead.", replaceWith = @bkd(expression = "Paragraph(paragraphIntrinsics, Constraints(maxWidth = ceil(width).toInt()), maxLines, ellipsis)", imports = {"kotlin.math.ceil", "androidx.compose.ui.unit.Constraints"}))
    @dza
    public static final iwb Paragraph(@dza mwb mwbVar, int i, boolean z, float f) {
        return yt.m5548ActualParagraphhBUhpc(mwbVar, i, z, nu2.Constraints$default(0, ceilToInt(f), 0, 0, 13, null));
    }

    public static /* synthetic */ iwb Paragraph$default(mwb mwbVar, int i, boolean z, float f, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return Paragraph(mwbVar, i, z, f);
    }
}
