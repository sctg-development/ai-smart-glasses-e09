package defpackage;

import okio.BufferedSink;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes3.dex */
public interface hkb<T> {
    T getDefaultValue();

    @k1b
    Object readFrom(@dza BufferedSource bufferedSource, @dza uy2<? super T> uy2Var);

    @k1b
    Object writeTo(T t, @dza BufferedSink bufferedSink, @dza uy2<? super u1h> uy2Var);
}
