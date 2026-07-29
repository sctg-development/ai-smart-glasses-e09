package defpackage;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

/* JADX INFO: loaded from: classes3.dex */
@smd(26)
public final class j00 {

    @dza
    public static final j00 a = new j00();

    private j00() {
    }

    public final boolean move(@dza File file, @dza File file2) {
        t08.checkNotNullParameter(file, "srcFile");
        t08.checkNotNullParameter(file2, "dstFile");
        try {
            Files.move(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }
}
