package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nPlatform.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,190:1\n1#2:191\n37#3,2:192\n1797#4,3:194\n*S KotlinDebug\n*F\n+ 1 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n*L\n74#1:192,2\n160#1:194,3\n*E\n"})
public final class fhc {

    @dza
    public static final hhe[] a = new hhe[0];

    @dza
    public static final Set<String> cachedSerialNames(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "<this>");
        if (hheVar instanceof il1) {
            return ((il1) hheVar).getSerialNames();
        }
        HashSet hashSet = new HashSet(hheVar.getElementsCount());
        int elementsCount = hheVar.getElementsCount();
        for (int i = 0; i < elementsCount; i++) {
            hashSet.add(hheVar.getElementName(i));
        }
        return hashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    @o1d
    public static final <T> t04<T> cast(@dza t04<?> t04Var) {
        t08.checkNotNullParameter(t04Var, "<this>");
        return t04Var;
    }

    @dza
    public static final hhe[] compactArray(@k1b List<? extends hhe> list) {
        hhe[] hheVarArr;
        List<? extends hhe> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = null;
        }
        return (list == null || (hheVarArr = (hhe[]) list.toArray(new hhe[0])) == null) ? a : hheVarArr;
    }

    public static final <T, K> int elementsHashCodeBy(@dza Iterable<? extends T> iterable, @dza gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        int iHashCode = 1;
        while (it.hasNext()) {
            int i = iHashCode * 31;
            K kInvoke = gm6Var.invoke(it.next());
            iHashCode = i + (kInvoke != null ? kInvoke.hashCode() : 0);
        }
        return iHashCode;
    }

    @dza
    public static final wb8<Object> kclass(@dza uc8 uc8Var) {
        t08.checkNotNullParameter(uc8Var, "<this>");
        zb8 classifier = uc8Var.getClassifier();
        if (classifier instanceof wb8) {
            return (wb8) classifier;
        }
        if (!(classifier instanceof wc8)) {
            throw new IllegalArgumentException("Only KClass supported as classifier, got " + classifier);
        }
        throw new IllegalArgumentException("Captured type parameter " + classifier + " from generic non-reified function. Such functionality cannot be supported because " + classifier + " is erased, either specify serializer explicitly or make calling function inline with reified " + classifier + jo7.c);
    }

    @dza
    public static final String notRegisteredMessage(@dza wb8<?> wb8Var) {
        t08.checkNotNullParameter(wb8Var, "<this>");
        String simpleName = wb8Var.getSimpleName();
        if (simpleName == null) {
            simpleName = "<local class name not available>";
        }
        return notRegisteredMessage(simpleName);
    }

    @dza
    public static final Void serializerNotRegistered(@dza wb8<?> wb8Var) {
        t08.checkNotNullParameter(wb8Var, "<this>");
        throw new fie(notRegisteredMessage(wb8Var));
    }

    @dza
    public static final uc8 typeOrThrow(@dza xc8 xc8Var) {
        t08.checkNotNullParameter(xc8Var, "<this>");
        uc8 type = xc8Var.getType();
        if (type != null) {
            return type;
        }
        throw new IllegalArgumentException(("Star projections in type arguments are not allowed, but had " + xc8Var.getType()).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    @o1d
    public static final <T> tc8<T> cast(@dza tc8<?> tc8Var) {
        t08.checkNotNullParameter(tc8Var, "<this>");
        return tc8Var;
    }

    @dza
    public static final String notRegisteredMessage(@dza String str) {
        t08.checkNotNullParameter(str, "className");
        return "Serializer for class '" + str + "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    @o1d
    public static final <T> gie<T> cast(@dza gie<?> gieVar) {
        t08.checkNotNullParameter(gieVar, "<this>");
        return gieVar;
    }
}
