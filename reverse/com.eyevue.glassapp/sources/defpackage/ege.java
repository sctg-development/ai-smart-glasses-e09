package defpackage;

import java.util.Enumeration;

/* JADX INFO: loaded from: classes7.dex */
public class ege extends dge {
    @bq7
    private static final <T> yfe<T> asSequence(Enumeration<T> enumeration) {
        t08.checkNotNullParameter(enumeration, "<this>");
        return kge.asSequence(v82.iterator(enumeration));
    }
}
