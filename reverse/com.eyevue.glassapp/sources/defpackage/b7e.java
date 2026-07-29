package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
@xv1
public interface b7e<T> {
    boolean equals(T message, T other);

    int getSerializedSize(T message);

    int hashCode(T message);

    boolean isInitialized(T message);

    void makeImmutable(T message);

    void mergeFrom(T message, b9d reader, r75 extensionRegistry) throws IOException;

    void mergeFrom(T message, T other);

    void mergeFrom(T message, byte[] data, int position, int limit, z50.b registers) throws IOException;

    T newInstance();

    void writeTo(T message, szh writer) throws IOException;
}
