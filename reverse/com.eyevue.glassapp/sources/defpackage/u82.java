package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class u82 extends t82 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements Iterable<T>, cc8 {
        public final /* synthetic */ dm6<Iterator<T>> a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(dm6<? extends Iterator<? extends T>> dm6Var) {
            this.a = dm6Var;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this.a.invoke();
        }
    }

    @bq7
    private static final <T> Iterable<T> Iterable(dm6<? extends Iterator<? extends T>> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "iterator");
        return new a(dm6Var);
    }

    @o1d
    public static <T> int collectionSizeOrDefault(@dza Iterable<? extends T> iterable, int i) {
        t08.checkNotNullParameter(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i;
    }

    @k1b
    @o1d
    public static final <T> Integer collectionSizeOrNull(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof Collection) {
            return Integer.valueOf(((Collection) iterable).size());
        }
        return null;
    }

    @dza
    public static <T> List<T> flatten(@dza Iterable<? extends Iterable<? extends T>> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<? extends Iterable<? extends T>> it = iterable.iterator();
        while (it.hasNext()) {
            y82.addAll(arrayList, it.next());
        }
        return arrayList;
    }

    @dza
    public static final <T, R> zvb<List<T>, List<R>> unzip(@dza Iterable<? extends zvb<? extends T, ? extends R>> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        int iCollectionSizeOrDefault = collectionSizeOrDefault(iterable, 10);
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        ArrayList arrayList2 = new ArrayList(iCollectionSizeOrDefault);
        for (zvb<? extends T, ? extends R> zvbVar : iterable) {
            arrayList.add(zvbVar.getFirst());
            arrayList2.add(zvbVar.getSecond());
        }
        return rtg.to(arrayList, arrayList2);
    }
}
