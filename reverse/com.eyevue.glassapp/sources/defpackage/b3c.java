package defpackage;

import java.nio.file.Path;
import java.nio.file.Paths;

/* JADX INFO: loaded from: classes7.dex */
public final class b3c {

    @dza
    public static final b3c a = new b3c();
    public static final Path b = Paths.get("", new String[0]);
    public static final Path c = Paths.get("..", new String[0]);

    private b3c() {
    }

    @dza
    public final Path tryRelativeTo(@dza Path path, @dza Path path2) {
        t08.checkNotNullParameter(path, "path");
        t08.checkNotNullParameter(path2, "base");
        Path pathNormalize = path2.normalize();
        Path pathNormalize2 = path.normalize();
        Path pathRelativize = pathNormalize.relativize(pathNormalize2);
        int iMin = Math.min(pathNormalize.getNameCount(), pathNormalize2.getNameCount());
        for (int i = 0; i < iMin; i++) {
            Path name = pathNormalize.getName(i);
            Path path3 = c;
            if (!t08.areEqual(name, path3)) {
                break;
            }
            if (!t08.areEqual(pathNormalize2.getName(i), path3)) {
                throw new IllegalArgumentException("Unable to compute relative path");
            }
        }
        if (t08.areEqual(pathNormalize2, pathNormalize) || !t08.areEqual(pathNormalize, b)) {
            String string = pathRelativize.toString();
            String separator = pathRelativize.getFileSystem().getSeparator();
            t08.checkNotNullExpressionValue(separator, "getSeparator(...)");
            pathNormalize2 = ulf.endsWith$default(string, separator, false, 2, null) ? pathRelativize.getFileSystem().getPath(gmf.dropLast(string, pathRelativize.getFileSystem().getSeparator().length()), new String[0]) : pathRelativize;
        }
        t08.checkNotNull(pathNormalize2);
        return pathNormalize2;
    }
}
