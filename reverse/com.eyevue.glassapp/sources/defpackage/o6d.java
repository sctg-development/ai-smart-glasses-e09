package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@p9f({"SMAP\nRandomUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RandomUtil.kt\ncom/google/firebase/util/RandomUtilKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,42:1\n1#2:43\n1557#3:44\n1628#3,3:45\n*S KotlinDebug\n*F\n+ 1 RandomUtil.kt\ncom/google/firebase/util/RandomUtilKt\n*L\n34#1:44\n34#1:45,3\n*E\n"})
public final class o6d {

    @dza
    public static final String a = "23456789abcdefghjkmnpqrstvwxyz";

    private static /* synthetic */ void getALPHANUMERIC_ALPHABET$annotations() {
    }

    @dza
    public static final String nextAlphanumericString(@dza j6d j6dVar, int i) {
        t08.checkNotNullParameter(j6dVar, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("invalid length: " + i).toString());
        }
        lu7 lu7VarUntil = y6d.until(0, i);
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(lu7VarUntil, 10));
        Iterator<Integer> it = lu7VarUntil.iterator();
        while (it.hasNext()) {
            ((ut7) it).nextInt();
            arrayList.add(Character.valueOf(gmf.random(a, j6dVar)));
        }
        return d92.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
    }
}
