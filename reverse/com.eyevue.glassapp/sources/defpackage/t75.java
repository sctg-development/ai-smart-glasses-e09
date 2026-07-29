package defpackage;

import ch5.c;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@xv1
public abstract class t75<T extends ch5.c<T>> {
    public abstract int a(Map.Entry<?, ?> extension);

    public abstract Object b(r75 extensionRegistry, mca defaultInstance, int number);

    public abstract ch5<T> c(Object message);

    public abstract ch5<T> d(Object message);

    public abstract boolean e(mca prototype);

    public abstract void f(Object message);

    public abstract <UT, UB> UB g(Object containerMessage, b9d reader, Object extension, r75 extensionRegistry, ch5<T> extensions, UB unknownFields, k2h<UT, UB> unknownFieldSchema) throws IOException;

    public abstract void h(b9d reader, Object extension, r75 extensionRegistry, ch5<T> extensions) throws IOException;

    public abstract void i(ui1 data, Object extension, r75 extensionRegistry, ch5<T> extensions) throws IOException;

    public abstract void j(szh writer, Map.Entry<?, ?> extension) throws IOException;

    public abstract void k(Object message, ch5<T> extensions);
}
