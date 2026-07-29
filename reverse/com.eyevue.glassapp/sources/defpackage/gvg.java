package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@jp4
@ma4("Use ImmutableTypeToInstanceMap or MutableTypeToInstanceMap")
public interface gvg<B> extends Map<hvg<? extends B>, B> {
    @tv1
    <T extends B> T getInstance(hvg<T> type);

    @tv1
    <T extends B> T getInstance(Class<T> type);

    @vn1
    @tv1
    <T extends B> T putInstance(hvg<T> type, @gzb T value);

    @vn1
    @tv1
    <T extends B> T putInstance(Class<T> type, @gzb T value);
}
