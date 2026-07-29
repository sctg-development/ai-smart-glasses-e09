package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nMutableVectorWithMutationTracking.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutableVectorWithMutationTracking.kt\nandroidx/compose/ui/node/MutableVectorWithMutationTracking\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,54:1\n460#2,11:55\n523#2:66\n*S KotlinDebug\n*F\n+ 1 MutableVectorWithMutationTracking.kt\nandroidx/compose/ui/node/MutableVectorWithMutationTracking\n*L\n48#1:55,11\n52#1:66\n*E\n"})
public final class rqa<T> {
    public static final int c = pqa.d;

    @dza
    public final pqa<T> a;

    @dza
    public final dm6<u1h> b;

    public rqa(@dza pqa<T> pqaVar, @dza dm6<u1h> dm6Var) {
        this.a = pqaVar;
        this.b = dm6Var;
    }

    public final void add(int i, T t) {
        this.a.add(i, t);
        this.b.invoke();
    }

    @dza
    public final List<T> asList() {
        return this.a.asMutableList();
    }

    public final void clear() {
        this.a.clear();
        this.b.invoke();
    }

    public final void forEach(@dza gm6<? super T, u1h> gm6Var) {
        pqa<T> vector = getVector();
        int size = vector.getSize();
        if (size > 0) {
            T[] content = vector.getContent();
            int i = 0;
            do {
                gm6Var.invoke(content[i]);
                i++;
            } while (i < size);
        }
    }

    public final T get(int i) {
        return this.a.getContent()[i];
    }

    @dza
    public final dm6<u1h> getOnVectorMutated() {
        return this.b;
    }

    public final int getSize() {
        return this.a.getSize();
    }

    @dza
    public final pqa<T> getVector() {
        return this.a;
    }

    public final T removeAt(int i) {
        T tRemoveAt = this.a.removeAt(i);
        this.b.invoke();
        return tRemoveAt;
    }
}
