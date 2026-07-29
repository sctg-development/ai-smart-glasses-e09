package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@fb8(name = "AndroidParagraph_androidKt")
public final class yt {
    @qz3(message = "Font.ResourceLoader is deprecated, instead pass FontFamily.Resolver", replaceWith = @bkd(expression = "ActualParagraph(text, style, spanStyles, placeholders, maxLines, ellipsis, width, density, fontFamilyResolver)", imports = {}))
    @dza
    public static final iwb ActualParagraph(@dza String str, @dza s6g s6gVar, @dza List<iz.c<eaf>> list, @dza List<iz.c<efc>> list2, int i, boolean z, float f, @dza cz3 cz3Var, @dza fc6.b bVar) {
        return new ut(new wt(str, s6gVar, list, list2, dx3.createFontFamilyResolver(bVar), cz3Var), i, z, nu2.Constraints$default(0, owb.ceilToInt(f), 0, 0, 13, null), null);
    }

    @dza
    /* JADX INFO: renamed from: ActualParagraph--hBUhpc, reason: not valid java name */
    public static final iwb m5548ActualParagraphhBUhpc(@dza mwb mwbVar, int i, boolean z, long j) {
        t08.checkNotNull(mwbVar, "null cannot be cast to non-null type androidx.compose.ui.text.platform.AndroidParagraphIntrinsics");
        return new ut((wt) mwbVar, i, z, j, null);
    }

    @dza
    /* JADX INFO: renamed from: ActualParagraph-O3s9Psw, reason: not valid java name */
    public static final iwb m5549ActualParagraphO3s9Psw(@dza String str, @dza s6g s6gVar, @dza List<iz.c<eaf>> list, @dza List<iz.c<efc>> list2, int i, boolean z, long j, @dza cz3 cz3Var, @dza lc6.b bVar) {
        return new ut(new wt(str, s6gVar, list, list2, bVar, cz3Var), i, z, j, null);
    }
}
