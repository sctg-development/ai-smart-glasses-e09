package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public abstract class l2h<T, B> {
    public static final int a = 100;
    public static volatile int b = 100;

    private final void mergeFrom(B unknownFields, c9d reader, int currentDepth) throws IOException {
        while (reader.getFieldNumber() != Integer.MAX_VALUE && l(unknownFields, reader, currentDepth)) {
        }
    }

    public abstract void a(B fields, int number, int value);

    public abstract void b(B fields, int number, long value);

    public abstract void c(B fields, int number, T subFieldSet);

    public abstract void d(B fields, int number, vi1 value);

    public abstract void e(B fields, int number, long value);

    public abstract B f(Object message);

    public abstract T g(Object message);

    public abstract int h(T unknowns);

    public abstract int i(T message);

    public abstract void j(Object message);

    public abstract T k(T destination, T source);

    public final boolean l(B unknownFields, c9d reader, int currentDepth) throws IOException {
        int tag = reader.getTag();
        int tagFieldNumber = jwh.getTagFieldNumber(tag);
        int tagWireType = jwh.getTagWireType(tag);
        if (tagWireType == 0) {
            e(unknownFields, tagFieldNumber, reader.readInt64());
            return true;
        }
        if (tagWireType == 1) {
            b(unknownFields, tagFieldNumber, reader.readFixed64());
            return true;
        }
        if (tagWireType == 2) {
            d(unknownFields, tagFieldNumber, reader.readBytes());
            return true;
        }
        if (tagWireType != 3) {
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw i18.e();
            }
            a(unknownFields, tagFieldNumber, reader.readFixed32());
            return true;
        }
        B bM = m();
        int iA = jwh.a(tagFieldNumber, 4);
        int i = currentDepth + 1;
        if (i >= b) {
            throw i18.i();
        }
        mergeFrom(bM, reader, i);
        if (iA != reader.getTag()) {
            throw i18.b();
        }
        c(unknownFields, tagFieldNumber, q(bM));
        return true;
    }

    public abstract B m();

    public abstract void n(Object message, B builder);

    public abstract void o(Object message, T fields);

    public abstract boolean p(c9d reader);

    public abstract T q(B fields);

    public abstract void r(T unknownFields, rzh writer) throws IOException;

    public abstract void s(T unknownFields, rzh writer) throws IOException;

    public void setRecursionLimit(int limit) {
        b = limit;
    }
}
