package defpackage;

import java.util.Enumeration;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class v82 extends u82 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements Iterator<T>, cc8 {
        public final /* synthetic */ Enumeration<T> a;

        public a(Enumeration<T> enumeration) {
            this.a = enumeration;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasMoreElements();
        }

        @Override // java.util.Iterator
        public T next() {
            return this.a.nextElement();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @dza
    public static <T> Iterator<T> iterator(@dza Enumeration<T> enumeration) {
        t08.checkNotNullParameter(enumeration, "<this>");
        return new a(enumeration);
    }
}
