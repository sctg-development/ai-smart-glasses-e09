package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class hdf<T> {
    public static final int b = 8;

    @dza
    public final ArrayList<T> a = new ArrayList<>();

    public final void clear() {
        this.a.clear();
    }

    public final int getSize() {
        return this.a.size();
    }

    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    public final boolean isNotEmpty() {
        return !isEmpty();
    }

    public final T peek() {
        return this.a.get(getSize() - 1);
    }

    public final T pop() {
        return this.a.remove(getSize() - 1);
    }

    public final boolean push(T t) {
        return this.a.add(t);
    }

    @dza
    public final T[] toArray() {
        int size = this.a.size();
        T[] tArr = (T[]) new Object[size];
        for (int i = 0; i < size; i++) {
            tArr[i] = this.a.get(i);
        }
        return tArr;
    }

    public final T peek(int i) {
        return this.a.get(i);
    }
}
