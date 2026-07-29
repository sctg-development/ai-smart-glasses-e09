package defpackage;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;

/* JADX INFO: loaded from: classes7.dex */
@noh(markerClass = {g65.class})
@nxe(version = "2.1")
public interface aj5 {
    void onPostVisitDirectory(@dza wm6<? super Path, ? super IOException, ? extends FileVisitResult> wm6Var);

    void onPreVisitDirectory(@dza wm6<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> wm6Var);

    void onVisitFile(@dza wm6<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> wm6Var);

    void onVisitFileFailed(@dza wm6<? super Path, ? super IOException, ? extends FileVisitResult> wm6Var);
}
