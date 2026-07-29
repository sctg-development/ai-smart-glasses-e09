package defpackage;

import java.nio.file.FileVisitOption;
import java.nio.file.LinkOption;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final class fu8 {

    @dza
    public static final fu8 a = new fu8();

    @dza
    public static final LinkOption[] b = {LinkOption.NOFOLLOW_LINKS};

    @dza
    public static final LinkOption[] c = new LinkOption[0];

    @dza
    public static final Set<FileVisitOption> d = vne.emptySet();

    @dza
    public static final Set<FileVisitOption> e = une.setOf(FileVisitOption.FOLLOW_LINKS);

    private fu8() {
    }

    @dza
    public final LinkOption[] toLinkOptions(boolean z) {
        return z ? c : b;
    }

    @dza
    public final Set<FileVisitOption> toVisitOptions(boolean z) {
        return z ? e : d;
    }
}
