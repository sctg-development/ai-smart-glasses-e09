package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCaching.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ConcurrentHashMapParametrizedCache\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Caching.kt\nkotlinx/serialization/internal/ParametrizedCacheEntry\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,219:1\n72#2,2:220\n72#2,2:229\n1#3:222\n1#3:232\n212#4:223\n213#4:228\n214#4:231\n1557#5:224\n1628#5,3:225\n*S KotlinDebug\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ConcurrentHashMapParametrizedCache\n*L\n158#1:220,2\n159#1:229,2\n158#1:222\n159#1:232\n159#1:223\n159#1:228\n159#1:231\n159#1:224\n159#1:225,3\n*E\n"})
public final class np2<T> implements uzb<T> {

    @dza
    public final wm6<wb8<Object>, List<? extends uc8>, tc8<T>> a;

    @dza
    public final ConcurrentHashMap<Class<?>, tzb<T>> b;

    /* JADX WARN: Multi-variable type inference failed */
    public np2(@dza wm6<? super wb8<Object>, ? super List<? extends uc8>, ? extends tc8<T>> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "compute");
        this.a = wm6Var;
        this.b = new ConcurrentHashMap<>();
    }

    @Override // defpackage.uzb
    @dza
    /* JADX INFO: renamed from: get-gIAlu-s */
    public Object mo2401getgIAlus(@dza wb8<Object> wb8Var, @dza List<? extends uc8> list) {
        Object objM3125constructorimpl;
        tzb<T> tzbVarPutIfAbsent;
        t08.checkNotNullParameter(wb8Var, "key");
        t08.checkNotNullParameter(list, "types");
        ConcurrentHashMap<Class<?>, tzb<T>> concurrentHashMap = this.b;
        Class<?> javaClass = pa8.getJavaClass((wb8) wb8Var);
        tzb<T> tzbVar = concurrentHashMap.get(javaClass);
        if (tzbVar == null && (tzbVarPutIfAbsent = concurrentHashMap.putIfAbsent(javaClass, (tzbVar = new tzb<>()))) != null) {
            tzbVar = tzbVarPutIfAbsent;
        }
        tzb<T> tzbVar2 = tzbVar;
        List<? extends uc8> list2 = list;
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new yc8((uc8) it.next()));
        }
        ConcurrentHashMap concurrentHashMap2 = tzbVar2.a;
        Object obj = concurrentHashMap2.get(arrayList);
        if (obj == null) {
            try {
                lpd.a aVar = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(this.a.invoke(wb8Var, list));
            } catch (Throwable th) {
                lpd.a aVar2 = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th));
            }
            lpd lpdVarM3124boximpl = lpd.m3124boximpl(objM3125constructorimpl);
            Object objPutIfAbsent = concurrentHashMap2.putIfAbsent(arrayList, lpdVarM3124boximpl);
            obj = objPutIfAbsent == null ? lpdVarM3124boximpl : objPutIfAbsent;
        }
        t08.checkNotNullExpressionValue(obj, "getOrPut(...)");
        return ((lpd) obj).m3134unboximpl();
    }
}
