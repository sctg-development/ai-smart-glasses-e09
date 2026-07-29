package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public interface of9 {
    Map<?, ?> forMapData(Object mapField);

    gf9.b<?, ?> forMapMetadata(Object mapDefaultEntry);

    Map<?, ?> forMutableMapData(Object mapField);

    int getSerializedSize(int fieldNumber, Object mapField, Object mapDefaultEntry);

    boolean isImmutable(Object mapField);

    @xn1
    Object mergeFrom(Object destMapField, Object srcMapField);

    Object newMapField(Object mapDefaultEntry);

    Object toImmutable(Object mapField);
}
