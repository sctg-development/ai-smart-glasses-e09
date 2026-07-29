package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nEncoding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,507:1\n488#1,2:508\n490#1,2:513\n1872#2,3:510\n*S KotlinDebug\n*F\n+ 1 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n*L\n501#1:508,2\n501#1:513,2\n502#1:510,3\n*E\n"})
public final class mt4 {
    public static final void encodeCollection(@dza et4 et4Var, @dza hhe hheVar, int i, @dza gm6<? super ym2, u1h> gm6Var) {
        t08.checkNotNullParameter(et4Var, "<this>");
        t08.checkNotNullParameter(hheVar, "descriptor");
        t08.checkNotNullParameter(gm6Var, "block");
        ym2 ym2VarBeginCollection = et4Var.beginCollection(hheVar, i);
        gm6Var.invoke(ym2VarBeginCollection);
        ym2VarBeginCollection.endStructure(hheVar);
    }

    public static final void encodeStructure(@dza et4 et4Var, @dza hhe hheVar, @dza gm6<? super ym2, u1h> gm6Var) {
        t08.checkNotNullParameter(et4Var, "<this>");
        t08.checkNotNullParameter(hheVar, "descriptor");
        t08.checkNotNullParameter(gm6Var, "block");
        ym2 ym2VarBeginStructure = et4Var.beginStructure(hheVar);
        gm6Var.invoke(ym2VarBeginStructure);
        ym2VarBeginStructure.endStructure(hheVar);
    }

    public static final <E> void encodeCollection(@dza et4 et4Var, @dza hhe hheVar, @dza Collection<? extends E> collection, @dza an6<? super ym2, ? super Integer, ? super E, u1h> an6Var) {
        t08.checkNotNullParameter(et4Var, "<this>");
        t08.checkNotNullParameter(hheVar, "descriptor");
        t08.checkNotNullParameter(collection, "collection");
        t08.checkNotNullParameter(an6Var, "block");
        ym2 ym2VarBeginCollection = et4Var.beginCollection(hheVar, collection.size());
        Iterator<T> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            a06 a06Var = (Object) it.next();
            int i2 = i + 1;
            if (i < 0) {
                t82.throwIndexOverflow();
            }
            an6Var.invoke(ym2VarBeginCollection, Integer.valueOf(i), a06Var);
            i = i2;
        }
        ym2VarBeginCollection.endStructure(hheVar);
    }
}
