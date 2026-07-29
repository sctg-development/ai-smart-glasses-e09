package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class u88<T> implements Iterator<T>, cc8 {

    @dza
    public final j78 a;

    @dza
    public final e9d b;

    @dza
    public final t04<T> c;
    public boolean d;
    public boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public u88(@dza j78 j78Var, @dza e9d e9dVar, @dza t04<? extends T> t04Var) {
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(e9dVar, "lexer");
        t08.checkNotNullParameter(t04Var, "deserializer");
        this.a = j78Var;
        this.b = e9dVar;
        this.c = t04Var;
        this.d = true;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.e) {
            return false;
        }
        if (this.b.peekNextToken() != 9) {
            if (this.b.isNotEof() || this.e) {
                return true;
            }
            f2.fail$kotlinx_serialization_json$default(this.b, (byte) 9, false, 2, null);
            throw new bg8();
        }
        this.e = true;
        this.b.consumeNextToken((byte) 9);
        if (this.b.isNotEof()) {
            if (this.b.peekNextToken() == 8) {
                f2.fail$default(this.b, "There is a start of the new array after the one parsed to sequence. ARRAY_WRAPPED mode doesn't merge consecutive arrays.\nIf you need to parse a stream of arrays, please use WHITESPACE_SEPARATED mode instead.", 0, null, 6, null);
                throw new bg8();
            }
            this.b.expectEof();
        }
        return false;
    }

    @Override // java.util.Iterator
    public T next() {
        if (this.d) {
            this.d = false;
        } else {
            this.b.consumeNextToken(g2.g);
        }
        return (T) new ljf(this.a, dzh.OBJ, this.b, this.c.getDescriptor(), null).decodeSerializableValue(this.c);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
