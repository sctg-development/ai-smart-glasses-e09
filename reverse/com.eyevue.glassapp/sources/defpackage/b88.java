package defpackage;

import androidx.lifecycle.x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nJsonElementBuilders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,231:1\n29#1,3:232\n52#1,3:235\n29#1,3:238\n52#1,3:241\n1557#2:244\n1628#2,3:245\n1557#2:248\n1628#2,3:249\n1557#2:252\n1628#2,3:253\n*S KotlinDebug\n*F\n+ 1 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n82#1:232,3\n90#1:235,3\n189#1:238,3\n197#1:241,3\n207#1:244\n207#1:245,3\n217#1:248\n217#1:249,3\n227#1:252\n227#1:253,3\n*E\n"})
public final class b88 {
    public static final boolean add(@dza l78 l78Var, @k1b Boolean bool) {
        t08.checkNotNullParameter(l78Var, "<this>");
        return l78Var.add(c88.JsonPrimitive(bool));
    }

    @fb8(name = "addAllBooleans")
    @j65
    public static final boolean addAllBooleans(@dza l78 l78Var, @dza Collection<Boolean> collection) {
        t08.checkNotNullParameter(l78Var, "<this>");
        t08.checkNotNullParameter(collection, x.g);
        Collection<Boolean> collection2 = collection;
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(collection2, 10));
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(c88.JsonPrimitive((Boolean) it.next()));
        }
        return l78Var.addAll(arrayList);
    }

    @fb8(name = "addAllNumbers")
    @j65
    public static final boolean addAllNumbers(@dza l78 l78Var, @dza Collection<? extends Number> collection) {
        t08.checkNotNullParameter(l78Var, "<this>");
        t08.checkNotNullParameter(collection, x.g);
        Collection<? extends Number> collection2 = collection;
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(collection2, 10));
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(c88.JsonPrimitive((Number) it.next()));
        }
        return l78Var.addAll(arrayList);
    }

    @fb8(name = "addAllStrings")
    @j65
    public static final boolean addAllStrings(@dza l78 l78Var, @dza Collection<String> collection) {
        t08.checkNotNullParameter(l78Var, "<this>");
        t08.checkNotNullParameter(collection, x.g);
        Collection<String> collection2 = collection;
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(collection2, 10));
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(c88.JsonPrimitive((String) it.next()));
        }
        return l78Var.addAll(arrayList);
    }

    public static final boolean addJsonArray(@dza l78 l78Var, @dza gm6<? super l78, u1h> gm6Var) {
        t08.checkNotNullParameter(l78Var, "<this>");
        t08.checkNotNullParameter(gm6Var, "builderAction");
        l78 l78Var2 = new l78();
        gm6Var.invoke(l78Var2);
        return l78Var.add(l78Var2.build());
    }

    public static final boolean addJsonObject(@dza l78 l78Var, @dza gm6<? super j98, u1h> gm6Var) {
        t08.checkNotNullParameter(l78Var, "<this>");
        t08.checkNotNullParameter(gm6Var, "builderAction");
        j98 j98Var = new j98();
        gm6Var.invoke(j98Var);
        return l78Var.add(j98Var.build());
    }

    @dza
    public static final k78 buildJsonArray(@dza gm6<? super l78, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "builderAction");
        l78 l78Var = new l78();
        gm6Var.invoke(l78Var);
        return l78Var.build();
    }

    @dza
    public static final i98 buildJsonObject(@dza gm6<? super j98, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "builderAction");
        j98 j98Var = new j98();
        gm6Var.invoke(j98Var);
        return j98Var.build();
    }

    @k1b
    public static final a88 put(@dza j98 j98Var, @dza String str, @k1b Boolean bool) {
        t08.checkNotNullParameter(j98Var, "<this>");
        t08.checkNotNullParameter(str, "key");
        return j98Var.put(str, c88.JsonPrimitive(bool));
    }

    @k1b
    public static final a88 putJsonArray(@dza j98 j98Var, @dza String str, @dza gm6<? super l78, u1h> gm6Var) {
        t08.checkNotNullParameter(j98Var, "<this>");
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(gm6Var, "builderAction");
        l78 l78Var = new l78();
        gm6Var.invoke(l78Var);
        return j98Var.put(str, l78Var.build());
    }

    @k1b
    public static final a88 putJsonObject(@dza j98 j98Var, @dza String str, @dza gm6<? super j98, u1h> gm6Var) {
        t08.checkNotNullParameter(j98Var, "<this>");
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(gm6Var, "builderAction");
        j98 j98Var2 = new j98();
        gm6Var.invoke(j98Var2);
        return j98Var.put(str, j98Var2.build());
    }

    public static final boolean add(@dza l78 l78Var, @k1b Number number) {
        t08.checkNotNullParameter(l78Var, "<this>");
        return l78Var.add(c88.JsonPrimitive(number));
    }

    @k1b
    public static final a88 put(@dza j98 j98Var, @dza String str, @k1b Number number) {
        t08.checkNotNullParameter(j98Var, "<this>");
        t08.checkNotNullParameter(str, "key");
        return j98Var.put(str, c88.JsonPrimitive(number));
    }

    public static final boolean add(@dza l78 l78Var, @k1b String str) {
        t08.checkNotNullParameter(l78Var, "<this>");
        return l78Var.add(c88.JsonPrimitive(str));
    }

    @k1b
    public static final a88 put(@dza j98 j98Var, @dza String str, @k1b String str2) {
        t08.checkNotNullParameter(j98Var, "<this>");
        t08.checkNotNullParameter(str, "key");
        return j98Var.put(str, c88.JsonPrimitive(str2));
    }

    @j65
    public static final boolean add(@dza l78 l78Var, @k1b Void r1) {
        t08.checkNotNullParameter(l78Var, "<this>");
        return l78Var.add(f98.INSTANCE);
    }

    @j65
    @k1b
    public static final a88 put(@dza j98 j98Var, @dza String str, @k1b Void r2) {
        t08.checkNotNullParameter(j98Var, "<this>");
        t08.checkNotNullParameter(str, "key");
        return j98Var.put(str, f98.INSTANCE);
    }
}
