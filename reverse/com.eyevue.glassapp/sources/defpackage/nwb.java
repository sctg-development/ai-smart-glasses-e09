package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class nwb {
    @qz3(message = "Font.ResourceLoader is deprecated, instead use FontFamily.Resolver", replaceWith = @bkd(expression = "ParagraphIntrinsics(text, style, spanStyles, placeholders, density, fontFamilyResolver", imports = {}))
    @dza
    public static final mwb ParagraphIntrinsics(@dza String str, @dza s6g s6gVar, @dza List<iz.c<eaf>> list, @dza List<iz.c<efc>> list2, @dza cz3 cz3Var, @dza fc6.b bVar) {
        return xt.ActualParagraphIntrinsics(str, s6gVar, list, list2, cz3Var, dx3.createFontFamilyResolver(bVar));
    }

    public static /* synthetic */ mwb ParagraphIntrinsics$default(String str, s6g s6gVar, List list, List list2, cz3 cz3Var, fc6.b bVar, int i, Object obj) {
        if ((i & 4) != 0) {
            list = t82.emptyList();
        }
        List list3 = list;
        if ((i & 8) != 0) {
            list2 = t82.emptyList();
        }
        return ParagraphIntrinsics(str, s6gVar, (List<iz.c<eaf>>) list3, (List<iz.c<efc>>) list2, cz3Var, bVar);
    }

    @dza
    public static final mwb ParagraphIntrinsics(@dza String str, @dza s6g s6gVar, @dza List<iz.c<eaf>> list, @dza List<iz.c<efc>> list2, @dza cz3 cz3Var, @dza lc6.b bVar) {
        return xt.ActualParagraphIntrinsics(str, s6gVar, list, list2, cz3Var, bVar);
    }

    public static /* synthetic */ mwb ParagraphIntrinsics$default(String str, s6g s6gVar, List list, List list2, cz3 cz3Var, lc6.b bVar, int i, Object obj) {
        if ((i & 4) != 0) {
            list = t82.emptyList();
        }
        List list3 = list;
        if ((i & 8) != 0) {
            list2 = t82.emptyList();
        }
        return ParagraphIntrinsics(str, s6gVar, (List<iz.c<eaf>>) list3, (List<iz.c<efc>>) list2, cz3Var, bVar);
    }
}
