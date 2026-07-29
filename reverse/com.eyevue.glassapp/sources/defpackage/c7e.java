package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public interface c7e<T> {
    boolean equals(T message, T other);

    int getSerializedSize(T message);

    int hashCode(T message);

    boolean isInitialized(T message);

    void makeImmutable(T message);

    void mergeFrom(T message, c9d reader, q75 extensionRegistry) throws IOException;

    void mergeFrom(T message, T other);

    void mergeFrom(T message, byte[] data, int position, int limit, y50.b registers) throws IOException;

    T newInstance();

    void writeTo(T message, rzh writer) throws IOException;
}
