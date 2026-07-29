package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final class nqb {
    @dza
    @noh(markerClass = {l65.class})
    @nxe(version = "1.8")
    public static final <T> yfe<T> asSequence(@dza Optional<? extends T> optional) {
        t08.checkNotNullParameter(optional, "<this>");
        return optional.isPresent() ? kge.sequenceOf(optional.get()) : kge.emptySequence();
    }

    @noh(markerClass = {l65.class})
    @nxe(version = "1.8")
    public static final <T> T getOrDefault(@dza Optional<? extends T> optional, T t) {
        t08.checkNotNullParameter(optional, "<this>");
        return optional.isPresent() ? optional.get() : t;
    }

    @noh(markerClass = {l65.class})
    @nxe(version = "1.8")
    public static final <T> T getOrElse(@dza Optional<? extends T> optional, @dza dm6<? extends T> dm6Var) {
        t08.checkNotNullParameter(optional, "<this>");
        t08.checkNotNullParameter(dm6Var, "defaultValue");
        return optional.isPresent() ? optional.get() : dm6Var.invoke();
    }

    @noh(markerClass = {l65.class})
    @nxe(version = "1.8")
    @k1b
    public static final <T> T getOrNull(@dza Optional<T> optional) {
        t08.checkNotNullParameter(optional, "<this>");
        return optional.orElse(null);
    }

    @dza
    @noh(markerClass = {l65.class})
    @nxe(version = "1.8")
    public static final <T, C extends Collection<? super T>> C toCollection(@dza Optional<T> optional, @dza C c) {
        t08.checkNotNullParameter(optional, "<this>");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        if (optional.isPresent()) {
            T t = optional.get();
            t08.checkNotNullExpressionValue(t, "get(...)");
            c.add(t);
        }
        return c;
    }

    @dza
    @noh(markerClass = {l65.class})
    @nxe(version = "1.8")
    public static final <T> List<T> toList(@dza Optional<? extends T> optional) {
        t08.checkNotNullParameter(optional, "<this>");
        return optional.isPresent() ? s82.listOf(optional.get()) : t82.emptyList();
    }

    @dza
    @noh(markerClass = {l65.class})
    @nxe(version = "1.8")
    public static final <T> Set<T> toSet(@dza Optional<? extends T> optional) {
        t08.checkNotNullParameter(optional, "<this>");
        return optional.isPresent() ? une.setOf(optional.get()) : vne.emptySet();
    }
}
