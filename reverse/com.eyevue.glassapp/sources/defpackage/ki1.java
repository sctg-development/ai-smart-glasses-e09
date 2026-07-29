package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ki1 implements Iterator<Byte>, cc8 {
    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Byte next() {
        return Byte.valueOf(nextByte());
    }

    public abstract byte nextByte();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    @dza
    public final Byte next() {
        return Byte.valueOf(nextByte());
    }
}
