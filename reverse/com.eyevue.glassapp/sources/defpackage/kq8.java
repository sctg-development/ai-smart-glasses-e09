package defpackage;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface kq8 extends pzc {
    void add(ui1 element);

    void add(byte[] element);

    boolean addAllByteArray(Collection<byte[]> c);

    boolean addAllByteString(Collection<? extends ui1> c);

    List<byte[]> asByteArrayList();

    byte[] getByteArray(int index);

    ui1 getByteString(int index);

    Object getRaw(int index);

    List<?> getUnderlyingElements();

    kq8 getUnmodifiableView();

    void mergeFrom(kq8 other);

    void set(int index, ui1 element);

    void set(int index, byte[] element);
}
