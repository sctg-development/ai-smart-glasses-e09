package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class ly2 implements Iterator<fy9>, cc8 {
    public static final int f = 8;
    public final int a;

    @dza
    public final wm6<Integer, kw5, List<fy9>> b;

    @dza
    public final List<fy9> c = new ArrayList();
    public int d;
    public int e;

    /* JADX WARN: Multi-variable type inference failed */
    public ly2(int i, @dza wm6<? super Integer, ? super kw5, ? extends List<? extends fy9>> wm6Var) {
        this.a = i;
        this.b = wm6Var;
    }

    public static /* synthetic */ fy9 getNext$foundation_layout_release$default(ly2 ly2Var, kw5 kw5Var, int i, Object obj) {
        if ((i & 1) != 0) {
            kw5Var = new kw5(0, 0, 0.0f, 0.0f, 15, null);
        }
        return ly2Var.getNext$foundation_layout_release(kw5Var);
    }

    @dza
    public final List<fy9> getList() {
        return this.c;
    }

    @dza
    public final fy9 getNext$foundation_layout_release(@dza kw5 kw5Var) {
        if (this.e < getList().size()) {
            fy9 fy9Var = getList().get(this.e);
            this.e++;
            return fy9Var;
        }
        int i = this.d;
        if (i >= this.a) {
            throw new ArrayIndexOutOfBoundsException("No item returned at index call. Index: " + this.d);
        }
        List<fy9> listInvoke = this.b.invoke(Integer.valueOf(i), kw5Var);
        this.d++;
        if (listInvoke.isEmpty()) {
            return next();
        }
        fy9 fy9Var2 = (fy9) d92.first((List) listInvoke);
        this.c.addAll(listInvoke);
        this.e++;
        return fy9Var2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.e < getList().size() || this.d < this.a;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    @dza
    public fy9 next() {
        return getNext$foundation_layout_release$default(this, null, 1, null);
    }
}
