package defpackage;

import java.time.Duration;

/* JADX INFO: loaded from: classes3.dex */
@smd(26)
public final class k00 {

    @dza
    public static final k00 a = new k00();

    private k00() {
    }

    public final long toMillis(@dza Duration duration) {
        t08.checkNotNullParameter(duration, p02.g.b);
        return duration.toMillis();
    }
}
