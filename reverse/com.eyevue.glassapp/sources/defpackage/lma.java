package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
@fb8(name = "MultiProcessCoordinatorKt")
public final class lma {
    @dza
    public static final sw7 createMultiProcessCoordinator(@dza y03 y03Var, @dza File file) {
        t08.checkNotNullParameter(y03Var, "context");
        t08.checkNotNullParameter(file, "file");
        return new kma(y03Var, file);
    }
}
