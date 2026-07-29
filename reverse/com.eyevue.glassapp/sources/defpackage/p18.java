package defpackage;

import androidx.lifecycle.q;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class p18 {

    @dza
    public final lsd a;

    @dza
    public final Set<q<?>> b;

    public p18(@dza lsd lsdVar) {
        t08.checkNotNullParameter(lsdVar, "database");
        this.a = lsdVar;
        Set<q<?>> setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        t08.checkNotNullExpressionValue(setNewSetFromMap, "newSetFromMap(IdentityHashMap())");
        this.b = setNewSetFromMap;
    }

    @dza
    public final <T> q<T> create(@dza String[] strArr, boolean z, @dza Callable<T> callable) {
        t08.checkNotNullParameter(strArr, "tableNames");
        t08.checkNotNullParameter(callable, "computeFunction");
        return new rsd(this.a, this, z, callable, strArr);
    }

    @dza
    public final Set<q<?>> getLiveDataSet$room_runtime_release() {
        return this.b;
    }

    public final void onActive(@dza q<?> qVar) {
        t08.checkNotNullParameter(qVar, "liveData");
        this.b.add(qVar);
    }

    public final void onInactive(@dza q<?> qVar) {
        t08.checkNotNullParameter(qVar, "liveData");
        this.b.remove(qVar);
    }
}
