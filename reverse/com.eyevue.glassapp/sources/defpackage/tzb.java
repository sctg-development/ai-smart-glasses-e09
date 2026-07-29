package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCaching.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ParametrizedCacheEntry\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n1557#2:220\n1628#2,3:221\n72#3,2:224\n1#4:226\n1#4:227\n*S KotlinDebug\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ParametrizedCacheEntry\n*L\n212#1:220\n212#1:221,3\n213#1:224,2\n213#1:227\n*E\n"})
public final class tzb<T> {

    @dza
    public final ConcurrentHashMap<List<yc8>, lpd<tc8<T>>> a = new ConcurrentHashMap<>();

    @dza
    /* JADX INFO: renamed from: computeIfAbsent-gIAlu-s, reason: not valid java name */
    public final Object m4559computeIfAbsentgIAlus(@dza List<? extends uc8> list, @dza dm6<? extends tc8<T>> dm6Var) {
        Object objM3125constructorimpl;
        t08.checkNotNullParameter(list, "types");
        t08.checkNotNullParameter(dm6Var, "producer");
        List<? extends uc8> list2 = list;
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new yc8((uc8) it.next()));
        }
        ConcurrentHashMap concurrentHashMap = this.a;
        Object obj = concurrentHashMap.get(arrayList);
        if (obj == null) {
            try {
                lpd.a aVar = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(dm6Var.invoke());
            } catch (Throwable th) {
                lpd.a aVar2 = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th));
            }
            lpd lpdVarM3124boximpl = lpd.m3124boximpl(objM3125constructorimpl);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(arrayList, lpdVarM3124boximpl);
            obj = objPutIfAbsent == null ? lpdVarM3124boximpl : objPutIfAbsent;
        }
        t08.checkNotNullExpressionValue(obj, "getOrPut(...)");
        return ((lpd) obj).m3134unboximpl();
    }
}
