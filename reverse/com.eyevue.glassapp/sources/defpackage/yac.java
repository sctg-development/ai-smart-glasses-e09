package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public class yac<K, V> implements Iterator<av8<V>>, fc8 {
    public static final int m = 8;

    @k1b
    public Object a;

    @dza
    public final tac<K, V> b;

    @k1b
    public Object c = tt4.a;
    public boolean d;
    public int e;
    public int f;

    public yac(@k1b Object obj, @dza tac<K, V> tacVar) {
        this.a = obj;
        this.b = tacVar;
        this.e = tacVar.getHashMapBuilder$runtime_release().getModCount$runtime_release();
    }

    private final void checkForComodification() {
        if (this.b.getHashMapBuilder$runtime_release().getModCount$runtime_release() != this.e) {
            throw new ConcurrentModificationException();
        }
    }

    private final void checkHasNext() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
    }

    private final void checkNextWasInvoked() {
        if (!this.d) {
            throw new IllegalStateException();
        }
    }

    @dza
    public final tac<K, V> getBuilder$runtime_release() {
        return this.b;
    }

    public final int getIndex$runtime_release() {
        return this.f;
    }

    @k1b
    public final Object getLastIteratedKey$runtime_release() {
        return this.c;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f < this.b.size();
    }

    @Override // java.util.Iterator
    public void remove() {
        checkNextWasInvoked();
        kug.asMutableMap(this.b).remove(this.c);
        this.c = null;
        this.d = false;
        this.e = this.b.getHashMapBuilder$runtime_release().getModCount$runtime_release();
        this.f--;
    }

    public final void setIndex$runtime_release(int i) {
        this.f = i;
    }

    public final void setLastIteratedKey$runtime_release(@k1b Object obj) {
        this.c = obj;
    }

    @Override // java.util.Iterator
    @dza
    public av8<V> next() {
        checkForComodification();
        checkHasNext();
        this.c = this.a;
        this.d = true;
        this.f++;
        av8<V> av8Var = this.b.getHashMapBuilder$runtime_release().get(this.a);
        if (av8Var != null) {
            av8<V> av8Var2 = av8Var;
            this.a = av8Var2.getNext();
            return av8Var2;
        }
        throw new ConcurrentModificationException("Hash code of a key (" + this.a + ") has changed after it was added to the persistent map.");
    }
}
