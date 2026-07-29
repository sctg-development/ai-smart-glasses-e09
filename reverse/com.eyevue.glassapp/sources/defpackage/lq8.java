package defpackage;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface lq8 extends qzc {
    void add(vi1 element);

    void add(byte[] element);

    boolean addAllByteArray(Collection<byte[]> c);

    boolean addAllByteString(Collection<? extends vi1> c);

    List<byte[]> asByteArrayList();

    byte[] getByteArray(int index);

    vi1 getByteString(int index);

    Object getRaw(int index);

    List<?> getUnderlyingElements();

    lq8 getUnmodifiableView();

    void mergeFrom(lq8 other);

    void set(int index, vi1 element);

    void set(int index, byte[] element);
}
