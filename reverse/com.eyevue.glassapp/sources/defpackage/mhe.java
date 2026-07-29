package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class mhe {

    public static final class a implements Iterator<hhe>, cc8 {
        public int a;
        public final /* synthetic */ hhe b;

        public a(hhe hheVar) {
            this.b = hheVar;
            this.a = hheVar.getElementsCount();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public hhe next() {
            hhe hheVar = this.b;
            int elementsCount = hheVar.getElementsCount();
            int i = this.a;
            this.a = i - 1;
            return hheVar.getElementDescriptor(elementsCount - i);
        }
    }

    public static final class b implements Iterator<String>, cc8 {
        public int a;
        public final /* synthetic */ hhe b;

        public b(hhe hheVar) {
            this.b = hheVar;
            this.a = hheVar.getElementsCount();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Iterator
        public String next() {
            hhe hheVar = this.b;
            int elementsCount = hheVar.getElementsCount();
            int i = this.a;
            this.a = i - 1;
            return hheVar.getElementName(elementsCount - i);
        }
    }

    @p9f({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 SerialDescriptor.kt\nkotlinx/serialization/descriptors/SerialDescriptorKt\n*L\n1#1,17:1\n293#2,8:18\n*E\n"})
    public static final class c implements Iterable<hhe>, cc8 {
        public final /* synthetic */ hhe a;

        public c(hhe hheVar) {
            this.a = hheVar;
        }

        @Override // java.lang.Iterable
        public Iterator<hhe> iterator() {
            return new a(this.a);
        }
    }

    @p9f({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 SerialDescriptor.kt\nkotlinx/serialization/descriptors/SerialDescriptorKt\n*L\n1#1,17:1\n309#2,8:18\n*E\n"})
    public static final class d implements Iterable<String>, cc8 {
        public final /* synthetic */ hhe a;

        public d(hhe hheVar) {
            this.a = hheVar;
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return new b(this.a);
        }
    }

    @dza
    public static final Iterable<hhe> getElementDescriptors(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "<this>");
        return new c(hheVar);
    }

    @j65
    public static /* synthetic */ void getElementDescriptors$annotations(hhe hheVar) {
    }

    @dza
    public static final Iterable<String> getElementNames(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "<this>");
        return new d(hheVar);
    }

    @j65
    public static /* synthetic */ void getElementNames$annotations(hhe hheVar) {
    }
}
