package okhttp3.internal.io;

import defpackage.cb8;
import defpackage.dza;
import defpackage.svg;
import defpackage.t08;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import okio.Okio;
import okio.Okio__JvmOkioKt;
import okio.Sink;
import okio.Source;

/* JADX INFO: loaded from: classes7.dex */
public interface FileSystem {

    @dza
    public static final Companion Companion = Companion.$$INSTANCE;

    @dza
    @cb8
    public static final FileSystem SYSTEM = new Companion.SystemFileSystem();

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public static final class SystemFileSystem implements FileSystem {
            @Override // okhttp3.internal.io.FileSystem
            @dza
            public Sink appendingSink(@dza File file) throws FileNotFoundException {
                t08.checkNotNullParameter(file, "file");
                try {
                    return Okio.appendingSink(file);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return Okio.appendingSink(file);
                }
            }

            @Override // okhttp3.internal.io.FileSystem
            public void delete(@dza File file) throws IOException {
                t08.checkNotNullParameter(file, "file");
                if (!file.delete() && file.exists()) {
                    throw new IOException(t08.stringPlus("failed to delete ", file));
                }
            }

            @Override // okhttp3.internal.io.FileSystem
            public void deleteContents(@dza File file) throws IOException {
                t08.checkNotNullParameter(file, "directory");
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles == null) {
                    throw new IOException(t08.stringPlus("not a readable directory: ", file));
                }
                int length = fileArrListFiles.length;
                int i = 0;
                while (i < length) {
                    File file2 = fileArrListFiles[i];
                    i++;
                    if (file2.isDirectory()) {
                        t08.checkNotNullExpressionValue(file2, "file");
                        deleteContents(file2);
                    }
                    if (!file2.delete()) {
                        throw new IOException(t08.stringPlus("failed to delete ", file2));
                    }
                }
            }

            @Override // okhttp3.internal.io.FileSystem
            public boolean exists(@dza File file) {
                t08.checkNotNullParameter(file, "file");
                return file.exists();
            }

            @Override // okhttp3.internal.io.FileSystem
            public void rename(@dza File file, @dza File file2) throws IOException {
                t08.checkNotNullParameter(file, svg.h.c);
                t08.checkNotNullParameter(file2, "to");
                delete(file2);
                if (file.renameTo(file2)) {
                    return;
                }
                throw new IOException("failed to rename " + file + " to " + file2);
            }

            @Override // okhttp3.internal.io.FileSystem
            @dza
            public Sink sink(@dza File file) throws FileNotFoundException {
                t08.checkNotNullParameter(file, "file");
                try {
                    return Okio__JvmOkioKt.sink$default(file, false, 1, null);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return Okio__JvmOkioKt.sink$default(file, false, 1, null);
                }
            }

            @Override // okhttp3.internal.io.FileSystem
            public long size(@dza File file) {
                t08.checkNotNullParameter(file, "file");
                return file.length();
            }

            @Override // okhttp3.internal.io.FileSystem
            @dza
            public Source source(@dza File file) throws FileNotFoundException {
                t08.checkNotNullParameter(file, "file");
                return Okio.source(file);
            }

            @dza
            public String toString() {
                return "FileSystem.SYSTEM";
            }
        }

        private Companion() {
        }
    }

    @dza
    Sink appendingSink(@dza File file) throws FileNotFoundException;

    void delete(@dza File file) throws IOException;

    void deleteContents(@dza File file) throws IOException;

    boolean exists(@dza File file);

    void rename(@dza File file, @dza File file2) throws IOException;

    @dza
    Sink sink(@dza File file) throws FileNotFoundException;

    long size(@dza File file);

    @dza
    Source source(@dza File file) throws FileNotFoundException;
}
