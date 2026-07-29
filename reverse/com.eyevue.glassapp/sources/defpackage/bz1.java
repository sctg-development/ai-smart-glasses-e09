package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@d17
@ma4("Use ImmutableClassToInstanceMap or MutableClassToInstanceMap")
@np4
public interface bz1<B> extends Map<Class<? extends B>, B> {
    @tv1
    <T extends B> T getInstance(Class<T> type);

    @vn1
    @tv1
    <T extends B> T putInstance(Class<T> type, @kzb T value);
}
