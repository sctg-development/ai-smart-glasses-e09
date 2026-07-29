package defpackage;

import bh5.c;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public abstract class u75<T extends bh5.c<T>> {
    public abstract int a(Map.Entry<?, ?> extension);

    public abstract Object b(q75 extensionRegistry, lca defaultInstance, int number);

    public abstract bh5<T> c(Object message);

    public abstract bh5<T> d(Object message);

    public abstract boolean e(lca prototype);

    public abstract void f(Object message);

    public abstract <UT, UB> UB g(Object containerMessage, c9d reader, Object extension, q75 extensionRegistry, bh5<T> extensions, UB unknownFields, l2h<UT, UB> unknownFieldSchema) throws IOException;

    public abstract void h(c9d reader, Object extension, q75 extensionRegistry, bh5<T> extensions) throws IOException;

    public abstract void i(vi1 data, Object extension, q75 extensionRegistry, bh5<T> extensions) throws IOException;

    public abstract void j(rzh writer, Map.Entry<?, ?> extension) throws IOException;

    public abstract void k(Object message, bh5<T> extensions);
}
