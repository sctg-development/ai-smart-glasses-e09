package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class vng<T, R> implements yfe<R> {

    @dza
    public final yfe<T> a;

    @dza
    public final wm6<Integer, T, R> b;

    public static final class a implements Iterator<R>, cc8 {
        public final Iterator<T> a;
        public int b;
        public final /* synthetic */ vng<T, R> c;

        public a(vng<T, R> vngVar) {
            this.c = vngVar;
            this.a = vngVar.a.iterator();
        }

        public final int getIndex() {
            return this.b;
        }

        public final Iterator<T> getIterator() {
            return this.a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            wm6 wm6Var = this.c.b;
            int i = this.b;
            this.b = i + 1;
            if (i < 0) {
                t82.throwIndexOverflow();
            }
            return (R) wm6Var.invoke(Integer.valueOf(i), this.a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setIndex(int i) {
            this.b = i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public vng(@dza yfe<? extends T> yfeVar, @dza wm6<? super Integer, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(yfeVar, "sequence");
        t08.checkNotNullParameter(wm6Var, "transformer");
        this.a = yfeVar;
        this.b = wm6Var;
    }

    @Override // defpackage.yfe
    @dza
    public Iterator<R> iterator() {
        return new a(this);
    }
}
