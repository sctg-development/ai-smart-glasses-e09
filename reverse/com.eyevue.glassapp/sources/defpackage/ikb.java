package defpackage;

import okio.BufferedSink;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes3.dex */
public final class ikb<T> implements hkb<T> {

    @dza
    public final yie<T> a;

    public ikb(@dza yie<T> yieVar) {
        t08.checkNotNullParameter(yieVar, "delegate");
        this.a = yieVar;
    }

    @Override // defpackage.hkb
    public T getDefaultValue() {
        return this.a.getDefaultValue();
    }

    @Override // defpackage.hkb
    @k1b
    public Object readFrom(@dza BufferedSource bufferedSource, @dza uy2<? super T> uy2Var) {
        return this.a.readFrom(bufferedSource.inputStream(), uy2Var);
    }

    @Override // defpackage.hkb
    @k1b
    public Object writeTo(T t, @dza BufferedSink bufferedSink, @dza uy2<? super u1h> uy2Var) {
        Object objWriteTo = this.a.writeTo(t, bufferedSink.outputStream(), uy2Var);
        return objWriteTo == w08.getCOROUTINE_SUSPENDED() ? objWriteTo : u1h.a;
    }
}
