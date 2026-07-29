package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nHexFormat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HexFormat.kt\nkotlin/text/HexFormatKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,844:1\n1088#2,2:845\n*S KotlinDebug\n*F\n+ 1 HexFormat.kt\nkotlin/text/HexFormatKt\n*L\n843#1:845,2\n*E\n"})
public final class k77 {
    @l65
    @bq7
    @nxe(version = "1.9")
    private static final j77 HexFormat(gm6<? super j77.a, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "builderAction");
        j77.a aVar = new j77.a();
        gm6Var.invoke(aVar);
        return aVar.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isCaseSensitive(String str) {
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (t08.compare((int) cCharAt, 128) >= 0 || Character.isLetter(cCharAt)) {
                return true;
            }
        }
        return false;
    }
}
