package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class plf extends olf {
    @bq7
    private static final med toRegex(String str) {
        t08.checkNotNullParameter(str, "<this>");
        return new med(str);
    }

    @bq7
    private static final med toRegex(String str, sed sedVar) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(sedVar, "option");
        return new med(str, sedVar);
    }

    @bq7
    private static final med toRegex(String str, Set<? extends sed> set) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(set, "options");
        return new med(str, set);
    }
}
