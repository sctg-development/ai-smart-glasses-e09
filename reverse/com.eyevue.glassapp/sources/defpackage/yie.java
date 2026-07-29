package defpackage;

import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public interface yie<T> {
    T getDefaultValue();

    @k1b
    Object readFrom(@dza InputStream inputStream, @dza uy2<? super T> uy2Var);

    @k1b
    Object writeTo(T t, @dza OutputStream outputStream, @dza uy2<? super u1h> uy2Var);
}
