package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class tac<K, V> extends j3<K, V> implements rac.a<K, V> {
    public static final int e = 8;

    @dza
    public sac<K, V> a;

    @k1b
    public Object b;

    @k1b
    public Object c;

    @dza
    public final x9c<K, av8<V>> d;

    public tac(@dza sac<K, V> sacVar) {
        this.a = sacVar;
        this.b = sacVar.getFirstKey$runtime_release();
        this.c = this.a.getLastKey$runtime_release();
        this.d = this.a.getHashMap$runtime_release().builder();
    }

    @Override // rac.a, r9c.a
    @dza
    public rac<K, V> build() {
        sac<K, V> sacVar;
        v9c<K, av8<V>> v9cVarBuild = this.d.build();
        if (v9cVarBuild == this.a.getHashMap$runtime_release()) {
            ic2.m2282assert(this.b == this.a.getFirstKey$runtime_release());
            ic2.m2282assert(this.c == this.a.getLastKey$runtime_release());
            sacVar = this.a;
        } else {
            sacVar = new sac<>(this.b, this.c, v9cVarBuild);
        }
        this.a = sacVar;
        return sacVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.d.clear();
        tt4 tt4Var = tt4.a;
        this.b = tt4Var;
        this.c = tt4Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.d.containsKey(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    @k1b
    public V get(Object obj) {
        av8<V> av8Var = this.d.get(obj);
        if (av8Var != null) {
            return av8Var.getValue();
        }
        return null;
    }

    @Override // defpackage.j3
    @dza
    public Set<Map.Entry<K, V>> getEntries() {
        return new uac(this);
    }

    @k1b
    public final Object getFirstKey$runtime_release() {
        return this.b;
    }

    @dza
    public final x9c<K, av8<V>> getHashMapBuilder$runtime_release() {
        return this.d;
    }

    @Override // defpackage.j3
    @dza
    public Set<K> getKeys() {
        return new wac(this);
    }

    @Override // defpackage.j3
    public int getSize() {
        return this.d.size();
    }

    @Override // defpackage.j3
    @dza
    public Collection<V> getValues() {
        return new zac(this);
    }

    @Override // defpackage.j3, java.util.AbstractMap, java.util.Map
    @k1b
    public V put(K k, V v) {
        av8<V> av8Var = this.d.get(k);
        if (av8Var != null) {
            if (av8Var.getValue() == v) {
                return v;
            }
            this.d.put(k, av8Var.withValue(v));
            return av8Var.getValue();
        }
        if (isEmpty()) {
            this.b = k;
            this.c = k;
            this.d.put(k, new av8<>(v));
            return null;
        }
        Object obj = this.c;
        av8<V> av8Var2 = this.d.get((K) obj);
        t08.checkNotNull(av8Var2);
        av8<V> av8Var3 = av8Var2;
        ic2.m2282assert(!av8Var3.getHasNext());
        this.d.put((K) obj, av8Var3.withNext(k));
        this.d.put(k, new av8<>(v, obj));
        this.c = k;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @k1b
    public V remove(Object obj) {
        av8<V> av8VarRemove = this.d.remove(obj);
        if (av8VarRemove == null) {
            return null;
        }
        if (av8VarRemove.getHasPrevious()) {
            av8<V> av8Var = this.d.get(av8VarRemove.getPrevious());
            t08.checkNotNull(av8Var);
            this.d.put((K) av8VarRemove.getPrevious(), av8Var.withNext(av8VarRemove.getNext()));
        } else {
            this.b = av8VarRemove.getNext();
        }
        if (av8VarRemove.getHasNext()) {
            av8<V> av8Var2 = this.d.get(av8VarRemove.getNext());
            t08.checkNotNull(av8Var2);
            this.d.put((K) av8VarRemove.getNext(), av8Var2.withPrevious(av8VarRemove.getPrevious()));
        } else {
            this.c = av8VarRemove.getPrevious();
        }
        return av8VarRemove.getValue();
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        av8<V> av8Var = this.d.get(obj);
        if (av8Var == null || !t08.areEqual(av8Var.getValue(), obj2)) {
            return false;
        }
        remove(obj);
        return true;
    }
}
