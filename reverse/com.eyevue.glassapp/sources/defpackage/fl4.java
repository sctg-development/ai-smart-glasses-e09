package defpackage;

import java.time.Duration;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nDurationConversions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DurationConversions.kt\nkotlin/time/jdk8/DurationConversionsJDK8Kt\n+ 2 Duration.kt\nkotlin/time/Duration\n*L\n1#1,35:1\n549#2:36\n*S KotlinDebug\n*F\n+ 1 DurationConversions.kt\nkotlin/time/jdk8/DurationConversionsJDK8Kt\n*L\n35#1:36\n*E\n"})
@fb8(name = "DurationConversionsJDK8Kt")
public final class fl4 {
    @bq7
    @noh(markerClass = {o65.class})
    @nxe(version = "1.6")
    /* JADX INFO: renamed from: toJavaDuration-LRDsOJo, reason: not valid java name */
    private static final Duration m1843toJavaDurationLRDsOJo(long j) {
        Duration durationOfSeconds = Duration.ofSeconds(dl4.m1373getInWholeSecondsimpl(j), dl4.m1375getNanosecondsComponentimpl(j));
        t08.checkNotNullExpressionValue(durationOfSeconds, "toComponents-impl(...)");
        return durationOfSeconds;
    }

    @bq7
    @noh(markerClass = {o65.class})
    @nxe(version = "1.6")
    private static final long toKotlinDuration(Duration duration) {
        t08.checkNotNullParameter(duration, "<this>");
        return dl4.m1388plusLRDsOJo(hl4.toDuration(duration.getSeconds(), nl4.SECONDS), hl4.toDuration(duration.getNano(), nl4.NANOSECONDS));
    }
}
