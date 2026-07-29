package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final class ojf {

    @dza
    public static final Set<hhe> a = vne.setOf((Object[]) new hhe[]{qf1.serializer(qxg.b).getDescriptor(), qf1.serializer(iyg.b).getDescriptor(), qf1.serializer(axg.b).getDescriptor(), qf1.serializer(czg.b).getDescriptor()});

    public static final boolean isUnquotedLiteral(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "<this>");
        return hheVar.isInline() && t08.areEqual(hheVar, c88.getJsonUnquotedLiteralDescriptor());
    }

    public static final boolean isUnsignedNumber(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "<this>");
        return hheVar.isInline() && a.contains(hheVar);
    }
}
