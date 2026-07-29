package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nApplier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Applier.kt\nandroidx/compose/runtime/AbstractApplier\n+ 2 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n*L\n1#1,289:1\n50#2,7:290\n*S KotlinDebug\n*F\n+ 1 Applier.kt\nandroidx/compose/runtime/AbstractApplier\n*L\n206#1:290,7\n*E\n"})
public abstract class x<T> implements l40<T> {
    public static final int d = 8;
    public final T a;

    @dza
    public final List<T> b = new ArrayList();
    public T c;

    public x(T t) {
        this.a = t;
        this.c = t;
    }

    public final void a(@dza List<T> list, int i, int i2, int i3) {
        int i4 = i > i2 ? i2 : i2 - i3;
        if (i3 != 1) {
            List<T> listSubList = list.subList(i, i3 + i);
            List mutableList = d92.toMutableList((Collection) listSubList);
            listSubList.clear();
            list.addAll(i4, mutableList);
            return;
        }
        if (i == i2 + 1 || i == i2 - 1) {
            list.set(i, list.set(i2, list.get(i)));
        } else {
            list.add(i4, list.remove(i));
        }
    }

    public abstract void b();

    public final void c(@dza List<T> list, int i, int i2) {
        if (i2 == 1) {
            list.remove(i);
        } else {
            list.subList(i, i2 + i).clear();
        }
    }

    @Override // defpackage.l40
    public final void clear() {
        this.b.clear();
        d(this.a);
        b();
    }

    public void d(T t) {
        this.c = t;
    }

    @Override // defpackage.l40
    public void down(T t) {
        this.b.add(getCurrent());
        d(t);
    }

    @Override // defpackage.l40
    public T getCurrent() {
        return this.c;
    }

    public final T getRoot() {
        return this.a;
    }

    @Override // defpackage.l40
    public void up() {
        if (this.b.isEmpty()) {
            gqc.throwIllegalStateException("empty stack");
        }
        List<T> list = this.b;
        d(list.remove(list.size() - 1));
    }
}
