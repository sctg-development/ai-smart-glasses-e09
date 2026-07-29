package defpackage;

import androidx.lifecycle.q;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class x9a<T> extends yoa<T> {
    public g2e<q<?>, a<?>> m;

    public static class a<V> implements xgb<V> {
        public final q<V> a;
        public final xgb<? super V> b;
        public int c = -1;

        public a(q<V> qVar, xgb<? super V> xgbVar) {
            this.a = qVar;
            this.b = xgbVar;
        }

        public void a() {
            this.a.observeForever(this);
        }

        public void b() {
            this.a.removeObserver(this);
        }

        @Override // defpackage.xgb
        public void onChanged(@l1b V v) {
            if (this.c != this.a.getVersion()) {
                this.c = this.a.getVersion();
                this.b.onChanged(v);
            }
        }
    }

    public x9a() {
        this.m = new g2e<>();
    }

    @be9
    public <S> void addSource(@kya q<S> qVar, @kya xgb<? super S> xgbVar) {
        if (qVar == null) {
            throw new NullPointerException("source cannot be null");
        }
        a<?> aVar = new a<>(qVar, xgbVar);
        a<?> aVarPutIfAbsent = this.m.putIfAbsent(qVar, aVar);
        if (aVarPutIfAbsent != null && aVarPutIfAbsent.b != xgbVar) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (aVarPutIfAbsent == null && hasActiveObservers()) {
            aVar.a();
        }
    }

    @Override // androidx.lifecycle.q
    @em1
    public void d() {
        Iterator<Map.Entry<q<?>, a<?>>> it = this.m.iterator();
        while (it.hasNext()) {
            it.next().getValue().a();
        }
    }

    @Override // androidx.lifecycle.q
    @em1
    public void e() {
        Iterator<Map.Entry<q<?>, a<?>>> it = this.m.iterator();
        while (it.hasNext()) {
            it.next().getValue().b();
        }
    }

    @be9
    public <S> void removeSource(@kya q<S> qVar) {
        a<?> aVarRemove = this.m.remove(qVar);
        if (aVarRemove != null) {
            aVarRemove.b();
        }
    }

    public x9a(T t) {
        super(t);
        this.m = new g2e<>();
    }
}
