package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface pk7<E> extends List<E>, hk7<E>, cc8 {

    public static final class a<E> extends l2<E> implements pk7<E> {

        @dza
        public final pk7<E> a;
        public final int b;
        public final int c;
        public int d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@dza pk7<? extends E> pk7Var, int i, int i2) {
            this.a = pk7Var;
            this.b = i;
            this.c = i2;
            gw8.checkRangeIndexes$runtime_release(i, i2, pk7Var.size());
            this.d = i2 - i;
        }

        @Override // defpackage.l2, java.util.List
        public E get(int i) {
            gw8.checkElementIndex$runtime_release(i, this.d);
            return this.a.get(this.b + i);
        }

        @Override // defpackage.l2, defpackage.s0
        public int getSize() {
            return this.d;
        }

        @Override // defpackage.l2, java.util.List, defpackage.pk7
        @dza
        public pk7<E> subList(int i, int i2) {
            gw8.checkRangeIndexes$runtime_release(i, i2, this.d);
            pk7<E> pk7Var = this.a;
            int i3 = this.b;
            return new a(pk7Var, i + i3, i3 + i2);
        }
    }

    @Override // defpackage.pk7
    @dza
    default pk7<E> subList(int i, int i2) {
        return new a(this, i, i2);
    }
}
