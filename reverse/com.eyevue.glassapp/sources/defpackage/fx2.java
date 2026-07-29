package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nContextAware.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextAware.kt\nkotlinx/serialization/descriptors/ContextAwareKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,111:1\n1#2:112\n1557#3:113\n1628#3,3:114\n*S KotlinDebug\n*F\n+ 1 ContextAware.kt\nkotlinx/serialization/descriptors/ContextAwareKt\n*L\n76#1:113\n76#1:114,3\n*E\n"})
public final class fx2 {
    @k1b
    public static final wb8<?> getCapturedKClass(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "<this>");
        if (hheVar instanceof hx2) {
            return ((hx2) hheVar).b;
        }
        if (hheVar instanceof ihe) {
            return getCapturedKClass(((ihe) hheVar).getOriginal$kotlinx_serialization_core());
        }
        return null;
    }

    @j65
    public static /* synthetic */ void getCapturedKClass$annotations(hhe hheVar) {
    }

    @j65
    @k1b
    public static final hhe getContextualDescriptor(@dza pje pjeVar, @dza hhe hheVar) {
        tc8 contextual$default;
        t08.checkNotNullParameter(pjeVar, "<this>");
        t08.checkNotNullParameter(hheVar, "descriptor");
        wb8<?> capturedKClass = getCapturedKClass(hheVar);
        if (capturedKClass == null || (contextual$default = pje.getContextual$default(pjeVar, capturedKClass, null, 2, null)) == null) {
            return null;
        }
        return contextual$default.getDescriptor();
    }

    @j65
    @dza
    public static final List<hhe> getPolymorphicDescriptors(@dza pje pjeVar, @dza hhe hheVar) {
        t08.checkNotNullParameter(pjeVar, "<this>");
        t08.checkNotNullParameter(hheVar, "descriptor");
        wb8<?> capturedKClass = getCapturedKClass(hheVar);
        if (capturedKClass == null) {
            return t82.emptyList();
        }
        Map<wb8<?>, tc8<?>> map = ((xhe) pjeVar).b.get(capturedKClass);
        List listValues = map != null ? map.values() : null;
        if (listValues == null) {
            listValues = t82.emptyList();
        }
        Collection<tc8<?>> collection = listValues;
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((tc8) it.next()).getDescriptor());
        }
        return arrayList;
    }

    @dza
    public static final hhe withContext(@dza hhe hheVar, @dza wb8<?> wb8Var) {
        t08.checkNotNullParameter(hheVar, "<this>");
        t08.checkNotNullParameter(wb8Var, "context");
        return new hx2(hheVar, wb8Var);
    }
}
