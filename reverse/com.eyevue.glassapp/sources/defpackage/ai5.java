package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public final class ai5 {
    public static final boolean atomicMoveTo(@dza File file, @dza File file2) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(file2, "toFile");
        return j00.a.move(file, file2);
    }
}
