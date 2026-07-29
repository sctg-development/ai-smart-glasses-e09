package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@d17
@ma4("Use Maps.difference")
@np4
public interface cf9<K, V> {

    @ma4("Use Maps.difference")
    public interface a<V> {
        boolean equals(@tv1 Object other);

        int hashCode();

        @kzb
        V leftValue();

        @kzb
        V rightValue();
    }

    boolean areEqual();

    Map<K, a<V>> entriesDiffering();

    Map<K, V> entriesInCommon();

    Map<K, V> entriesOnlyOnLeft();

    Map<K, V> entriesOnlyOnRight();

    boolean equals(@tv1 Object object);

    int hashCode();
}
