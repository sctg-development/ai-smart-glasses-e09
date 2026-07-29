package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public final class uw7 {
    @dza
    public static final sw7 createSingleProcessCoordinator(@dza File file) {
        t08.checkNotNullParameter(file, "file");
        String absolutePath = file.getCanonicalFile().getAbsolutePath();
        t08.checkNotNullExpressionValue(absolutePath, "file.canonicalFile.absolutePath");
        return tw7.createSingleProcessCoordinator(absolutePath);
    }
}
