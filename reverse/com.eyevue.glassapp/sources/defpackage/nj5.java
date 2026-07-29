package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Utils.kt\nkotlin/io/FilesKt__UtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,473:1\n1#2:474\n1288#3,3:475\n*S KotlinDebug\n*F\n+ 1 Utils.kt\nkotlin/io/FilesKt__UtilsKt\n*L\n347#1:475,3\n*E\n"})
public class nj5 extends lj5 {

    public static final class a implements wm6 {
        public static final a a = new a();

        @Override // defpackage.wm6
        public final Void invoke(File file, IOException iOException) throws IOException {
            t08.checkNotNullParameter(file, "<unused var>");
            t08.checkNotNullParameter(iOException, "exception");
            throw iOException;
        }
    }

    public static final boolean copyRecursively(@dza File file, @dza File file2, boolean z, @dza final wm6<? super File, ? super IOException, ? extends qlb> wm6Var) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(file2, "target");
        t08.checkNotNullParameter(wm6Var, "onError");
        if (!file.exists()) {
            return wm6Var.invoke(file, new fxa(file, null, "The source file doesn't exist.", 2, null)) != qlb.TERMINATE;
        }
        try {
            for (File file3 : lj5.walkTopDown(file).onFail(new wm6() { // from class: mj5
                @Override // defpackage.wm6
                public final Object invoke(Object obj, Object obj2) {
                    return nj5.copyRecursively$lambda$4$FilesKt__UtilsKt(wm6Var, (File) obj, (IOException) obj2);
                }
            })) {
                if (file3.exists()) {
                    File file4 = new File(file2, toRelativeString(file3, file));
                    if (file4.exists() && (!file3.isDirectory() || !file4.isDirectory())) {
                        if (z) {
                            if (file4.isDirectory()) {
                                if (!deleteRecursively(file4)) {
                                }
                            } else if (!file4.delete()) {
                            }
                        }
                        if (wm6Var.invoke(file4, new jh5(file3, file4, "The destination file already exists.")) == qlb.TERMINATE) {
                            return false;
                        }
                    }
                    if (file3.isDirectory()) {
                        file4.mkdirs();
                    } else if (copyTo$default(file3, file4, z, 0, 4, null).length() != file3.length() && wm6Var.invoke(file3, new IOException("Source file wasn't copied completely, length of destination file differs.")) == qlb.TERMINATE) {
                        return false;
                    }
                } else if (wm6Var.invoke(file3, new fxa(file3, null, "The source file doesn't exist.", 2, null)) == qlb.TERMINATE) {
                    return false;
                }
            }
            return true;
        } catch (lzf unused) {
            return false;
        }
    }

    public static /* synthetic */ boolean copyRecursively$default(File file, File file2, boolean z, wm6 wm6Var, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            wm6Var = a.a;
        }
        return copyRecursively(file, file2, z, wm6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h copyRecursively$lambda$4$FilesKt__UtilsKt(wm6 wm6Var, File file, IOException iOException) throws lzf {
        t08.checkNotNullParameter(file, "f");
        t08.checkNotNullParameter(iOException, "e");
        if (wm6Var.invoke(file, iOException) != qlb.TERMINATE) {
            return u1h.a;
        }
        throw new lzf(file);
    }

    @dza
    public static final File copyTo(@dza File file, @dza File file2, boolean z, int i) throws ni5 {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(file2, "target");
        if (!file.exists()) {
            throw new fxa(file, null, "The source file doesn't exist.", 2, null);
        }
        if (file2.exists()) {
            if (!z) {
                throw new jh5(file, file2, "The destination file already exists.");
            }
            if (!file2.delete()) {
                throw new jh5(file, file2, "Tried to overwrite the destination, but failed to delete it.");
            }
        }
        if (!file.isDirectory()) {
            File parentFile = file2.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    ti1.copyTo(fileInputStream, fileOutputStream, i);
                    g32.closeFinally(fileOutputStream, null);
                    g32.closeFinally(fileInputStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        g32.closeFinally(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    g32.closeFinally(fileInputStream, th3);
                    throw th4;
                }
            }
        } else if (!file2.mkdirs()) {
            throw new ni5(file, file2, "Failed to create target directory.");
        }
        return file2;
    }

    public static /* synthetic */ File copyTo$default(File file, File file2, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 8192;
        }
        return copyTo(file, file2, z, i);
    }

    @qz3(message = "Avoid creating temporary directories in the default temp location with this function due to too wide permissions on the newly created directory. Use kotlin.io.path.createTempDirectory instead.")
    @dza
    public static final File createTempDir(@dza String str, @k1b String str2, @k1b File file) throws IOException {
        t08.checkNotNullParameter(str, "prefix");
        File fileCreateTempFile = File.createTempFile(str, str2, file);
        fileCreateTempFile.delete();
        if (fileCreateTempFile.mkdir()) {
            t08.checkNotNull(fileCreateTempFile);
            return fileCreateTempFile;
        }
        throw new IOException("Unable to create temporary directory " + fileCreateTempFile + jo7.c);
    }

    public static /* synthetic */ File createTempDir$default(String str, String str2, File file, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "tmp";
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            file = null;
        }
        return createTempDir(str, str2, file);
    }

    @qz3(message = "Avoid creating temporary files in the default temp location with this function due to too wide permissions on the newly created file. Use kotlin.io.path.createTempFile instead or resort to java.io.File.createTempFile.")
    @dza
    public static final File createTempFile(@dza String str, @k1b String str2, @k1b File file) throws IOException {
        t08.checkNotNullParameter(str, "prefix");
        File fileCreateTempFile = File.createTempFile(str, str2, file);
        t08.checkNotNullExpressionValue(fileCreateTempFile, "createTempFile(...)");
        return fileCreateTempFile;
    }

    public static /* synthetic */ File createTempFile$default(String str, String str2, File file, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "tmp";
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            file = null;
        }
        return createTempFile(str, str2, file);
    }

    public static final boolean deleteRecursively(@dza File file) {
        t08.checkNotNullParameter(file, "<this>");
        while (true) {
            boolean z = true;
            for (File file2 : lj5.walkBottomUp(file)) {
                if (file2.delete() || !file2.exists()) {
                    if (z) {
                    }
                }
                z = false;
            }
            return z;
        }
    }

    public static final boolean endsWith(@dza File file, @dza File file2) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(file2, "other");
        di5 components = ij5.toComponents(file);
        di5 components2 = ij5.toComponents(file2);
        if (components2.isRooted()) {
            return t08.areEqual(file, file2);
        }
        int size = components.getSize() - components2.getSize();
        if (size < 0) {
            return false;
        }
        return components.getSegments().subList(size, components.getSize()).equals(components2.getSegments());
    }

    @dza
    public static String getExtension(@dza File file) {
        t08.checkNotNullParameter(file, "<this>");
        String name = file.getName();
        t08.checkNotNullExpressionValue(name, "getName(...)");
        return zlf.substringAfterLast(name, jo7.c, "");
    }

    @dza
    public static final String getInvariantSeparatorsPath(@dza File file) {
        t08.checkNotNullParameter(file, "<this>");
        char c = File.separatorChar;
        String path = file.getPath();
        t08.checkNotNullExpressionValue(path, "getPath(...)");
        return c != '/' ? ulf.replace$default(path, c, tqh.j, false, 4, (Object) null) : path;
    }

    @dza
    public static String getNameWithoutExtension(@dza File file) {
        t08.checkNotNullParameter(file, "<this>");
        String name = file.getName();
        t08.checkNotNullExpressionValue(name, "getName(...)");
        return zlf.substringBeforeLast$default(name, ".", (String) null, 2, (Object) null);
    }

    @dza
    public static final File normalize(@dza File file) {
        t08.checkNotNullParameter(file, "<this>");
        di5 components = ij5.toComponents(file);
        File root = components.getRoot();
        List<File> listNormalize$FilesKt__UtilsKt = normalize$FilesKt__UtilsKt(components.getSegments());
        String str = File.separator;
        t08.checkNotNullExpressionValue(str, "separator");
        return resolve(root, d92.joinToString$default(listNormalize$FilesKt__UtilsKt, str, null, null, 0, null, null, 62, null));
    }

    private static final di5 normalize$FilesKt__UtilsKt(di5 di5Var) {
        return new di5(di5Var.getRoot(), normalize$FilesKt__UtilsKt(di5Var.getSegments()));
    }

    @dza
    public static final File relativeTo(@dza File file, @dza File file2) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(file2, "base");
        return new File(toRelativeString(file, file2));
    }

    @k1b
    public static final File relativeToOrNull(@dza File file, @dza File file2) throws IOException {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(file2, "base");
        String relativeStringOrNull$FilesKt__UtilsKt = toRelativeStringOrNull$FilesKt__UtilsKt(file, file2);
        if (relativeStringOrNull$FilesKt__UtilsKt != null) {
            return new File(relativeStringOrNull$FilesKt__UtilsKt);
        }
        return null;
    }

    @dza
    public static final File relativeToOrSelf(@dza File file, @dza File file2) throws IOException {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(file2, "base");
        String relativeStringOrNull$FilesKt__UtilsKt = toRelativeStringOrNull$FilesKt__UtilsKt(file, file2);
        return relativeStringOrNull$FilesKt__UtilsKt != null ? new File(relativeStringOrNull$FilesKt__UtilsKt) : file;
    }

    @dza
    public static final File resolve(@dza File file, @dza File file2) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(file2, "relative");
        if (ij5.isRooted(file2)) {
            return file2;
        }
        String string = file.toString();
        t08.checkNotNullExpressionValue(string, "toString(...)");
        if (string.length() != 0) {
            char c = File.separatorChar;
            if (!zlf.endsWith$default((CharSequence) string, c, false, 2, (Object) null)) {
                return new File(string + c + file2);
            }
        }
        return new File(string + file2);
    }

    @dza
    public static final File resolveSibling(@dza File file, @dza File file2) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(file2, "relative");
        di5 components = ij5.toComponents(file);
        return resolve(resolve(components.getRoot(), components.getSize() == 0 ? new File("..") : components.subPath(0, components.getSize() - 1)), file2);
    }

    public static final boolean startsWith(@dza File file, @dza File file2) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(file2, "other");
        di5 components = ij5.toComponents(file);
        di5 components2 = ij5.toComponents(file2);
        if (t08.areEqual(components.getRoot(), components2.getRoot()) && components.getSize() >= components2.getSize()) {
            return components.getSegments().subList(0, components2.getSize()).equals(components2.getSegments());
        }
        return false;
    }

    @dza
    public static final String toRelativeString(@dza File file, @dza File file2) throws IOException {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(file2, "base");
        String relativeStringOrNull$FilesKt__UtilsKt = toRelativeStringOrNull$FilesKt__UtilsKt(file, file2);
        if (relativeStringOrNull$FilesKt__UtilsKt != null) {
            return relativeStringOrNull$FilesKt__UtilsKt;
        }
        throw new IllegalArgumentException("this and base files have different roots: " + file + " and " + file2 + jo7.c);
    }

    private static final String toRelativeStringOrNull$FilesKt__UtilsKt(File file, File file2) throws IOException {
        di5 di5VarNormalize$FilesKt__UtilsKt = normalize$FilesKt__UtilsKt(ij5.toComponents(file));
        di5 di5VarNormalize$FilesKt__UtilsKt2 = normalize$FilesKt__UtilsKt(ij5.toComponents(file2));
        if (!t08.areEqual(di5VarNormalize$FilesKt__UtilsKt.getRoot(), di5VarNormalize$FilesKt__UtilsKt2.getRoot())) {
            return null;
        }
        int size = di5VarNormalize$FilesKt__UtilsKt2.getSize();
        int size2 = di5VarNormalize$FilesKt__UtilsKt.getSize();
        int iMin = Math.min(size2, size);
        int i = 0;
        while (i < iMin && t08.areEqual(di5VarNormalize$FilesKt__UtilsKt.getSegments().get(i), di5VarNormalize$FilesKt__UtilsKt2.getSegments().get(i))) {
            i++;
        }
        StringBuilder sb = new StringBuilder();
        int i2 = size - 1;
        if (i <= i2) {
            while (!t08.areEqual(di5VarNormalize$FilesKt__UtilsKt2.getSegments().get(i2).getName(), "..")) {
                sb.append("..");
                if (i2 != i) {
                    sb.append(File.separatorChar);
                }
                if (i2 != i) {
                    i2--;
                }
            }
            return null;
        }
        if (i < size2) {
            if (i < size) {
                sb.append(File.separatorChar);
            }
            List listDrop = d92.drop(di5VarNormalize$FilesKt__UtilsKt.getSegments(), i);
            String str = File.separator;
            t08.checkNotNullExpressionValue(str, "separator");
            d92.joinTo(listDrop, sb, (124 & 2) != 0 ? ", " : str, (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
        }
        return sb.toString();
    }

    private static final List<File> normalize$FilesKt__UtilsKt(List<? extends File> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (File file : list) {
            String name = file.getName();
            if (!t08.areEqual(name, ".")) {
                if (!t08.areEqual(name, "..")) {
                    arrayList.add(file);
                } else if (arrayList.isEmpty() || t08.areEqual(((File) d92.last((List) arrayList)).getName(), "..")) {
                    arrayList.add(file);
                } else {
                    arrayList.remove(arrayList.size() - 1);
                }
            }
        }
        return arrayList;
    }

    @dza
    public static final File resolve(@dza File file, @dza String str) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(str, "relative");
        return resolve(file, new File(str));
    }

    @dza
    public static final File resolveSibling(@dza File file, @dza String str) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(str, "relative");
        return resolveSibling(file, new File(str));
    }

    public static final boolean startsWith(@dza File file, @dza String str) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(str, "other");
        return startsWith(file, new File(str));
    }

    public static final boolean endsWith(@dza File file, @dza String str) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(str, "other");
        return endsWith(file, new File(str));
    }
}
