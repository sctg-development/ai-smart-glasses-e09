package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCaching.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ClassValueParametrizedCache\n+ 2 Caching.kt\nkotlinx/serialization/internal/ClassValueReferences\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Caching.kt\nkotlinx/serialization/internal/ParametrizedCacheEntry\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n*L\n1#1,219:1\n84#2,3:220\n89#2:224\n1#3:223\n1#3:234\n212#4:225\n213#4:230\n214#4:233\n1557#5:226\n1628#5,3:227\n72#6,2:231\n*S KotlinDebug\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ClassValueParametrizedCache\n*L\n128#1:220,3\n128#1:224\n128#1:223\n129#1:234\n129#1:225\n129#1:230\n129#1:233\n129#1:226\n129#1:227,3\n129#1:231,2\n*E\n"})
public final class iz1<T> implements uzb<T> {

    @dza
    public final wm6<wb8<Object>, List<? extends uc8>, tc8<T>> a;

    @dza
    public final jz1<tzb<T>> b;

    @p9f({"SMAP\nCaching.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ClassValueReferences$getOrSet$2\n+ 2 Caching.kt\nkotlinx/serialization/internal/ClassValueParametrizedCache\n*L\n1#1,89:1\n128#2:90\n*E\n"})
    public static final class a implements dm6<T> {
        @Override // defpackage.dm6
        public final T invoke() {
            return (T) new tzb();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public iz1(@dza wm6<? super wb8<Object>, ? super List<? extends uc8>, ? extends tc8<T>> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "compute");
        this.a = wm6Var;
        this.b = new jz1<>();
    }

    @Override // defpackage.uzb
    @dza
    /* JADX INFO: renamed from: get-gIAlu-s, reason: not valid java name */
    public Object mo2401getgIAlus(@dza wb8<Object> wb8Var, @dza List<? extends uc8> list) {
        Object objM3125constructorimpl;
        t08.checkNotNullParameter(wb8Var, "key");
        t08.checkNotNullParameter(list, "types");
        Object obj = this.b.get(pa8.getJavaClass((wb8) wb8Var));
        t08.checkNotNullExpressionValue(obj, "get(...)");
        hqa hqaVar = (hqa) obj;
        T t = hqaVar.a.get();
        if (t == null) {
            t = (T) hqaVar.getOrSetWithLock(new a());
        }
        tzb tzbVar = t;
        List<? extends uc8> list2 = list;
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new yc8((uc8) it.next()));
        }
        ConcurrentHashMap concurrentHashMap = tzbVar.a;
        Object obj2 = concurrentHashMap.get(arrayList);
        if (obj2 == null) {
            try {
                lpd.a aVar = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(this.a.invoke(wb8Var, list));
            } catch (Throwable th) {
                lpd.a aVar2 = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th));
            }
            lpd lpdVarM3124boximpl = lpd.m3124boximpl(objM3125constructorimpl);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(arrayList, lpdVarM3124boximpl);
            obj2 = objPutIfAbsent == null ? lpdVarM3124boximpl : objPutIfAbsent;
        }
        t08.checkNotNullExpressionValue(obj2, "getOrPut(...)");
        return ((lpd) obj2).m3134unboximpl();
    }
}
