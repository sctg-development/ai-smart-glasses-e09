package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@xv1
public interface nf9 {
    Map<?, ?> forMapData(Object mapField);

    hf9.b<?, ?> forMapMetadata(Object mapDefaultEntry);

    Map<?, ?> forMutableMapData(Object mapField);

    int getSerializedSize(int fieldNumber, Object mapField, Object mapDefaultEntry);

    boolean isImmutable(Object mapField);

    @wn1
    Object mergeFrom(Object destMapField, Object srcMapField);

    Object newMapField(Object mapDefaultEntry);

    Object toImmutable(Object mapField);
}
