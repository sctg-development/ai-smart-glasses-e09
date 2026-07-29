package defpackage;

import okio.Path;

/* JADX INFO: loaded from: classes3.dex */
public final class lkb {
    @dza
    public static final sw7 createSingleProcessCoordinator(@dza Path path) {
        t08.checkNotNullParameter(path, "path");
        return tw7.createSingleProcessCoordinator(path.normalized().toString());
    }
}
