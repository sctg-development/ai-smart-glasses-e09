package defpackage;

import java.io.IOException;
import java.net.URI;
import java.nio.file.CopyOption;
import java.nio.file.DirectoryStream;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.FileStore;
import java.nio.file.FileVisitOption;
import java.nio.file.FileVisitor;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.FileAttributeView;
import java.nio.file.attribute.FileTime;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.UserPrincipal;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nPathUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathUtils.kt\nkotlin/io/path/PathsKt__PathUtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1253:1\n1#2:1254\n1863#3,2:1255\n*S KotlinDebug\n*F\n+ 1 PathUtils.kt\nkotlin/io/path/PathsKt__PathUtilsKt\n*L\n440#1:1255,2\n*E\n"})
public class t3c extends s3c {
    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path Path(String str) {
        t08.checkNotNullParameter(str, "path");
        Path path = Paths.get(str, new String[0]);
        t08.checkNotNullExpressionValue(path, "get(...)");
        return path;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path absolute(Path path) {
        t08.checkNotNullParameter(path, "<this>");
        Path absolutePath = path.toAbsolutePath();
        t08.checkNotNullExpressionValue(absolutePath, "toAbsolutePath(...)");
        return absolutePath;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final String absolutePathString(Path path) {
        t08.checkNotNullParameter(path, "<this>");
        return path.toAbsolutePath().toString();
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path copyTo(Path path, Path path2, boolean z) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(path2, "target");
        CopyOption[] copyOptionArr = z ? new CopyOption[]{StandardCopyOption.REPLACE_EXISTING} : new CopyOption[0];
        Path pathCopy = Files.copy(path, path2, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        t08.checkNotNullExpressionValue(pathCopy, "copy(...)");
        return pathCopy;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path createDirectories(Path path, FileAttribute<?>... fileAttributeArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(fileAttributeArr, "attributes");
        Path pathCreateDirectories = Files.createDirectories(path, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        t08.checkNotNullExpressionValue(pathCreateDirectories, "createDirectories(...)");
        return pathCreateDirectories;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path createDirectory(Path path, FileAttribute<?>... fileAttributeArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(fileAttributeArr, "attributes");
        Path pathCreateDirectory = Files.createDirectory(path, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        t08.checkNotNullExpressionValue(pathCreateDirectory, "createDirectory(...)");
        return pathCreateDirectory;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path createFile(Path path, FileAttribute<?>... fileAttributeArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(fileAttributeArr, "attributes");
        Path pathCreateFile = Files.createFile(path, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        t08.checkNotNullExpressionValue(pathCreateFile, "createFile(...)");
        return pathCreateFile;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path createLinkPointingTo(Path path, Path path2) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(path2, "target");
        Path pathCreateLink = Files.createLink(path, path2);
        t08.checkNotNullExpressionValue(pathCreateLink, "createLink(...)");
        return pathCreateLink;
    }

    @dza
    @nxe(version = "1.9")
    public static final Path createParentDirectories(@dza Path path, @dza FileAttribute<?>... fileAttributeArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(fileAttributeArr, "attributes");
        Path parent = path.getParent();
        if (parent != null && !Files.isDirectory(parent, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0))) {
            try {
                FileAttribute[] fileAttributeArr2 = (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length);
                t08.checkNotNullExpressionValue(Files.createDirectories(parent, (FileAttribute[]) Arrays.copyOf(fileAttributeArr2, fileAttributeArr2.length)), "createDirectories(...)");
            } catch (FileAlreadyExistsException e) {
                if (!Files.isDirectory(parent, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0))) {
                    throw e;
                }
            }
        }
        return path;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path createSymbolicLinkPointingTo(Path path, Path path2, FileAttribute<?>... fileAttributeArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(path2, "target");
        t08.checkNotNullParameter(fileAttributeArr, "attributes");
        Path pathCreateSymbolicLink = Files.createSymbolicLink(path, path2, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        t08.checkNotNullExpressionValue(pathCreateSymbolicLink, "createSymbolicLink(...)");
        return pathCreateSymbolicLink;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path createTempDirectory(String str, FileAttribute<?>... fileAttributeArr) throws IOException {
        t08.checkNotNullParameter(fileAttributeArr, "attributes");
        Path pathCreateTempDirectory = Files.createTempDirectory(str, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        t08.checkNotNullExpressionValue(pathCreateTempDirectory, "createTempDirectory(...)");
        return pathCreateTempDirectory;
    }

    public static /* synthetic */ Path createTempDirectory$default(Path path, String str, FileAttribute[] fileAttributeArr, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            str = null;
        }
        return createTempDirectory(path, str, fileAttributeArr);
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path createTempFile(String str, String str2, FileAttribute<?>... fileAttributeArr) throws IOException {
        t08.checkNotNullParameter(fileAttributeArr, "attributes");
        Path pathCreateTempFile = Files.createTempFile(str, str2, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        t08.checkNotNullExpressionValue(pathCreateTempFile, "createTempFile(...)");
        return pathCreateTempFile;
    }

    public static /* synthetic */ Path createTempFile$default(Path path, String str, String str2, FileAttribute[] fileAttributeArr, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return createTempFile(path, str, str2, fileAttributeArr);
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final void deleteExisting(Path path) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        Files.delete(path);
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final boolean deleteIfExists(Path path) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        return Files.deleteIfExists(path);
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path div(Path path, Path path2) {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(path2, "other");
        Path pathResolve = path.resolve(path2);
        t08.checkNotNullExpressionValue(pathResolve, "resolve(...)");
        return pathResolve;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final boolean exists(Path path, LinkOption... linkOptionArr) {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(linkOptionArr, "options");
        return Files.exists(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
    }

    @dza
    @o1d
    public static final Void fileAttributeViewNotAvailable(@dza Path path, @dza Class<?> cls) {
        t08.checkNotNullParameter(path, "path");
        t08.checkNotNullParameter(cls, "attributeViewClass");
        throw new UnsupportedOperationException("The desired attribute view type " + cls + " is not available for the file " + path + jo7.c);
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final /* synthetic */ <V extends FileAttributeView> V fileAttributesView(Path path, LinkOption... linkOptionArr) {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(linkOptionArr, "options");
        t08.reifiedOperationMarker(4, b15.X4);
        V v = (V) Files.getFileAttributeView(path, FileAttributeView.class, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
        if (v != null) {
            return v;
        }
        t08.reifiedOperationMarker(4, b15.X4);
        fileAttributeViewNotAvailable(path, FileAttributeView.class);
        throw new bg8();
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final /* synthetic */ <V extends FileAttributeView> V fileAttributesViewOrNull(Path path, LinkOption... linkOptionArr) {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(linkOptionArr, "options");
        t08.reifiedOperationMarker(4, b15.X4);
        return (V) Files.getFileAttributeView(path, FileAttributeView.class, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final long fileSize(Path path) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        return Files.size(path);
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final FileStore fileStore(Path path) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        FileStore fileStore = Files.getFileStore(path);
        t08.checkNotNullExpressionValue(fileStore, "getFileStore(...)");
        return fileStore;
    }

    @dza
    @noh(markerClass = {g65.class})
    @nxe(version = "2.1")
    public static final FileVisitor<Path> fileVisitor(@dza gm6<? super aj5, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "builderAction");
        bj5 bj5Var = new bj5();
        gm6Var.invoke(bj5Var);
        return bj5Var.build();
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final void forEachDirectoryEntry(Path path, String str, gm6<? super Path, u1h> gm6Var) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(str, "glob");
        t08.checkNotNullParameter(gm6Var, "action");
        DirectoryStream<Path> directoryStreamNewDirectoryStream = Files.newDirectoryStream(path, str);
        try {
            t08.checkNotNull(directoryStreamNewDirectoryStream);
            Iterator<Path> it = directoryStreamNewDirectoryStream.iterator();
            while (it.hasNext()) {
                gm6Var.invoke(it.next());
            }
            u1h u1hVar = u1h.a;
            wp7.finallyStart(1);
            if (bgc.apiVersionIsAtLeast(1, 1, 0)) {
                g32.closeFinally(directoryStreamNewDirectoryStream, null);
            } else if (directoryStreamNewDirectoryStream != null) {
                directoryStreamNewDirectoryStream.close();
            }
            wp7.finallyEnd(1);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wp7.finallyStart(1);
                if (bgc.apiVersionIsAtLeast(1, 1, 0)) {
                    g32.closeFinally(directoryStreamNewDirectoryStream, th);
                } else if (directoryStreamNewDirectoryStream != null) {
                    try {
                        directoryStreamNewDirectoryStream.close();
                    } catch (Throwable unused) {
                    }
                }
                wp7.finallyEnd(1);
                throw th2;
            }
        }
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Object getAttribute(Path path, String str, LinkOption... linkOptionArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(str, "attribute");
        t08.checkNotNullParameter(linkOptionArr, "options");
        return Files.getAttribute(path, str, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
    }

    @dza
    public static final String getExtension(@dza Path path) {
        String string;
        String strSubstringAfterLast;
        t08.checkNotNullParameter(path, "<this>");
        Path fileName = path.getFileName();
        return (fileName == null || (string = fileName.toString()) == null || (strSubstringAfterLast = zlf.substringAfterLast(string, jo7.c, "")) == null) ? "" : strSubstringAfterLast;
    }

    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    public static /* synthetic */ void getExtension$annotations(Path path) {
    }

    private static final String getInvariantSeparatorsPath(Path path) {
        t08.checkNotNullParameter(path, "<this>");
        return getInvariantSeparatorsPathString(path);
    }

    @qz3(level = uz3.ERROR, message = "Use invariantSeparatorsPathString property instead.", replaceWith = @bkd(expression = "invariantSeparatorsPathString", imports = {}))
    @bq7
    @nxe(version = "1.4")
    @g65
    public static /* synthetic */ void getInvariantSeparatorsPath$annotations(Path path) {
    }

    @dza
    public static final String getInvariantSeparatorsPathString(@dza Path path) {
        t08.checkNotNullParameter(path, "<this>");
        String separator = path.getFileSystem().getSeparator();
        if (t08.areEqual(separator, rc4.b)) {
            return path.toString();
        }
        String string = path.toString();
        t08.checkNotNull(separator);
        return ulf.replace$default(string, separator, rc4.b, false, 4, (Object) null);
    }

    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    public static /* synthetic */ void getInvariantSeparatorsPathString$annotations(Path path) {
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final FileTime getLastModifiedTime(Path path, LinkOption... linkOptionArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(linkOptionArr, "options");
        FileTime lastModifiedTime = Files.getLastModifiedTime(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
        t08.checkNotNullExpressionValue(lastModifiedTime, "getLastModifiedTime(...)");
        return lastModifiedTime;
    }

    @dza
    public static final String getName(@dza Path path) {
        t08.checkNotNullParameter(path, "<this>");
        Path fileName = path.getFileName();
        String string = fileName != null ? fileName.toString() : null;
        return string == null ? "" : string;
    }

    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    public static /* synthetic */ void getName$annotations(Path path) {
    }

    @dza
    public static final String getNameWithoutExtension(@dza Path path) {
        String string;
        String strSubstringBeforeLast$default;
        t08.checkNotNullParameter(path, "<this>");
        Path fileName = path.getFileName();
        return (fileName == null || (string = fileName.toString()) == null || (strSubstringBeforeLast$default = zlf.substringBeforeLast$default(string, ".", (String) null, 2, (Object) null)) == null) ? "" : strSubstringBeforeLast$default;
    }

    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    public static /* synthetic */ void getNameWithoutExtension$annotations(Path path) {
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final UserPrincipal getOwner(Path path, LinkOption... linkOptionArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(linkOptionArr, "options");
        return Files.getOwner(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
    }

    private static final String getPathString(Path path) {
        t08.checkNotNullParameter(path, "<this>");
        return path.toString();
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    public static /* synthetic */ void getPathString$annotations(Path path) {
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Set<PosixFilePermission> getPosixFilePermissions(Path path, LinkOption... linkOptionArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(linkOptionArr, "options");
        Set<PosixFilePermission> posixFilePermissions = Files.getPosixFilePermissions(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
        t08.checkNotNullExpressionValue(posixFilePermissions, "getPosixFilePermissions(...)");
        return posixFilePermissions;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final boolean isDirectory(Path path, LinkOption... linkOptionArr) {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(linkOptionArr, "options");
        return Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final boolean isExecutable(Path path) {
        t08.checkNotNullParameter(path, "<this>");
        return Files.isExecutable(path);
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final boolean isHidden(Path path) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        return Files.isHidden(path);
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final boolean isReadable(Path path) {
        t08.checkNotNullParameter(path, "<this>");
        return Files.isReadable(path);
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final boolean isRegularFile(Path path, LinkOption... linkOptionArr) {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(linkOptionArr, "options");
        return Files.isRegularFile(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final boolean isSameFileAs(Path path, Path path2) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(path2, "other");
        return Files.isSameFile(path, path2);
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final boolean isSymbolicLink(Path path) {
        t08.checkNotNullParameter(path, "<this>");
        return Files.isSymbolicLink(path);
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final boolean isWritable(Path path) {
        t08.checkNotNullParameter(path, "<this>");
        return Files.isWritable(path);
    }

    @dza
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    public static final List<Path> listDirectoryEntries(@dza Path path, @dza String str) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(str, "glob");
        DirectoryStream<Path> directoryStreamNewDirectoryStream = Files.newDirectoryStream(path, str);
        try {
            t08.checkNotNull(directoryStreamNewDirectoryStream);
            List<Path> list = d92.toList(directoryStreamNewDirectoryStream);
            g32.closeFinally(directoryStreamNewDirectoryStream, null);
            return list;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(directoryStreamNewDirectoryStream, th);
                throw th2;
            }
        }
    }

    public static /* synthetic */ List listDirectoryEntries$default(Path path, String str, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            str = "*";
        }
        return listDirectoryEntries(path, str);
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path moveTo(Path path, Path path2, CopyOption... copyOptionArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(path2, "target");
        t08.checkNotNullParameter(copyOptionArr, "options");
        Path pathMove = Files.move(path, path2, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        t08.checkNotNullExpressionValue(pathMove, "move(...)");
        return pathMove;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final boolean notExists(Path path, LinkOption... linkOptionArr) {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(linkOptionArr, "options");
        return Files.notExists(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
    }

    public static /* synthetic */ Path q(Path path, Path path2, boolean z, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            z = false;
        }
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(path2, "target");
        CopyOption[] copyOptionArr = z ? new CopyOption[]{StandardCopyOption.REPLACE_EXISTING} : new CopyOption[0];
        Path pathCopy = Files.copy(path, path2, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        t08.checkNotNullExpressionValue(pathCopy, "copy(...)");
        return pathCopy;
    }

    public static /* synthetic */ Path r(String str, FileAttribute[] fileAttributeArr, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            str = null;
        }
        t08.checkNotNullParameter(fileAttributeArr, "attributes");
        Path pathCreateTempDirectory = Files.createTempDirectory(str, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        t08.checkNotNullExpressionValue(pathCreateTempDirectory, "createTempDirectory(...)");
        return pathCreateTempDirectory;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final /* synthetic */ <A extends BasicFileAttributes> A readAttributes(Path path, LinkOption... linkOptionArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(linkOptionArr, "options");
        t08.reifiedOperationMarker(4, b15.W4);
        A a = (A) Files.readAttributes(path, BasicFileAttributes.class, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
        t08.checkNotNullExpressionValue(a, "readAttributes(...)");
        return a;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path readSymbolicLink(Path path) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        Path symbolicLink = Files.readSymbolicLink(path);
        t08.checkNotNullExpressionValue(symbolicLink, "readSymbolicLink(...)");
        return symbolicLink;
    }

    @dza
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    public static final Path relativeTo(@dza Path path, @dza Path path2) {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(path2, "base");
        try {
            return b3c.a.tryRelativeTo(path, path2);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(e.getMessage() + "\nthis path: " + path + "\nbase path: " + path2, e);
        }
    }

    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    @k1b
    public static final Path relativeToOrNull(@dza Path path, @dza Path path2) {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(path2, "base");
        try {
            return b3c.a.tryRelativeTo(path, path2);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @dza
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    public static final Path relativeToOrSelf(@dza Path path, @dza Path path2) {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(path2, "base");
        Path pathRelativeToOrNull = relativeToOrNull(path, path2);
        return pathRelativeToOrNull == null ? path : pathRelativeToOrNull;
    }

    public static /* synthetic */ Path s(String str, String str2, FileAttribute[] fileAttributeArr, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        t08.checkNotNullParameter(fileAttributeArr, "attributes");
        Path pathCreateTempFile = Files.createTempFile(str, str2, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        t08.checkNotNullExpressionValue(pathCreateTempFile, "createTempFile(...)");
        return pathCreateTempFile;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path setAttribute(Path path, String str, Object obj, LinkOption... linkOptionArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(str, "attribute");
        t08.checkNotNullParameter(linkOptionArr, "options");
        Path attribute = Files.setAttribute(path, str, obj, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
        t08.checkNotNullExpressionValue(attribute, "setAttribute(...)");
        return attribute;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path setLastModifiedTime(Path path, FileTime fileTime) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(fileTime, "value");
        Path lastModifiedTime = Files.setLastModifiedTime(path, fileTime);
        t08.checkNotNullExpressionValue(lastModifiedTime, "setLastModifiedTime(...)");
        return lastModifiedTime;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path setOwner(Path path, UserPrincipal userPrincipal) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(userPrincipal, "value");
        Path owner = Files.setOwner(path, userPrincipal);
        t08.checkNotNullExpressionValue(owner, "setOwner(...)");
        return owner;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path setPosixFilePermissions(Path path, Set<? extends PosixFilePermission> set) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(set, "value");
        Path posixFilePermissions = Files.setPosixFilePermissions(path, set);
        t08.checkNotNullExpressionValue(posixFilePermissions, "setPosixFilePermissions(...)");
        return posixFilePermissions;
    }

    public static /* synthetic */ void t(Path path, String str, gm6 gm6Var, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            str = "*";
        }
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(str, "glob");
        t08.checkNotNullParameter(gm6Var, "action");
        DirectoryStream<Path> directoryStreamNewDirectoryStream = Files.newDirectoryStream(path, str);
        try {
            t08.checkNotNull(directoryStreamNewDirectoryStream);
            Iterator<Path> it = directoryStreamNewDirectoryStream.iterator();
            while (it.hasNext()) {
                gm6Var.invoke(it.next());
            }
            u1h u1hVar = u1h.a;
            wp7.finallyStart(1);
            if (bgc.apiVersionIsAtLeast(1, 1, 0)) {
                g32.closeFinally(directoryStreamNewDirectoryStream, null);
            } else if (directoryStreamNewDirectoryStream != null) {
                directoryStreamNewDirectoryStream.close();
            }
            wp7.finallyEnd(1);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wp7.finallyStart(1);
                if (bgc.apiVersionIsAtLeast(1, 1, 0)) {
                    g32.closeFinally(directoryStreamNewDirectoryStream, th);
                } else if (directoryStreamNewDirectoryStream != null) {
                    try {
                        directoryStreamNewDirectoryStream.close();
                    } catch (Throwable unused) {
                    }
                }
                wp7.finallyEnd(1);
                throw th2;
            }
        }
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path toPath(URI uri) {
        t08.checkNotNullParameter(uri, "<this>");
        Path path = Paths.get(uri);
        t08.checkNotNullExpressionValue(path, "get(...)");
        return path;
    }

    public static /* synthetic */ Path u(Path path, Path path2, boolean z, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            z = false;
        }
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(path2, "target");
        CopyOption[] copyOptionArr = z ? new CopyOption[]{StandardCopyOption.REPLACE_EXISTING} : new CopyOption[0];
        Path pathMove = Files.move(path, path2, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        t08.checkNotNullExpressionValue(pathMove, "move(...)");
        return pathMove;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final <T> T useDirectoryEntries(Path path, String str, gm6<? super yfe<? extends Path>, ? extends T> gm6Var) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(str, "glob");
        t08.checkNotNullParameter(gm6Var, "block");
        DirectoryStream<Path> directoryStreamNewDirectoryStream = Files.newDirectoryStream(path, str);
        try {
            t08.checkNotNull(directoryStreamNewDirectoryStream);
            T tInvoke = gm6Var.invoke(d92.asSequence(directoryStreamNewDirectoryStream));
            wp7.finallyStart(1);
            if (bgc.apiVersionIsAtLeast(1, 1, 0)) {
                g32.closeFinally(directoryStreamNewDirectoryStream, null);
            } else if (directoryStreamNewDirectoryStream != null) {
                directoryStreamNewDirectoryStream.close();
            }
            wp7.finallyEnd(1);
            return tInvoke;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wp7.finallyStart(1);
                if (bgc.apiVersionIsAtLeast(1, 1, 0)) {
                    g32.closeFinally(directoryStreamNewDirectoryStream, th);
                } else if (directoryStreamNewDirectoryStream != null) {
                    try {
                        directoryStreamNewDirectoryStream.close();
                    } catch (Throwable unused) {
                    }
                }
                wp7.finallyEnd(1);
                throw th2;
            }
        }
    }

    public static /* synthetic */ Object v(Path path, String str, gm6 gm6Var, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            str = "*";
        }
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(str, "glob");
        t08.checkNotNullParameter(gm6Var, "block");
        DirectoryStream<Path> directoryStreamNewDirectoryStream = Files.newDirectoryStream(path, str);
        try {
            t08.checkNotNull(directoryStreamNewDirectoryStream);
            Object objInvoke = gm6Var.invoke(d92.asSequence(directoryStreamNewDirectoryStream));
            wp7.finallyStart(1);
            if (bgc.apiVersionIsAtLeast(1, 1, 0)) {
                g32.closeFinally(directoryStreamNewDirectoryStream, null);
            } else if (directoryStreamNewDirectoryStream != null) {
                directoryStreamNewDirectoryStream.close();
            }
            wp7.finallyEnd(1);
            return objInvoke;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wp7.finallyStart(1);
                if (bgc.apiVersionIsAtLeast(1, 1, 0)) {
                    g32.closeFinally(directoryStreamNewDirectoryStream, th);
                } else if (directoryStreamNewDirectoryStream != null) {
                    try {
                        directoryStreamNewDirectoryStream.close();
                    } catch (Throwable unused) {
                    }
                }
                wp7.finallyEnd(1);
                throw th2;
            }
        }
    }

    @noh(markerClass = {g65.class})
    @nxe(version = "2.1")
    public static final void visitFileTree(@dza Path path, @dza FileVisitor<Path> fileVisitor, int i, boolean z) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(fileVisitor, "visitor");
        Files.walkFileTree(path, z ? une.setOf(FileVisitOption.FOLLOW_LINKS) : vne.emptySet(), i, fileVisitor);
    }

    public static /* synthetic */ void visitFileTree$default(Path path, FileVisitor fileVisitor, int i, boolean z, int i2, Object obj) throws IOException {
        if ((i2 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        visitFileTree(path, (FileVisitor<Path>) fileVisitor, i, z);
    }

    @dza
    @noh(markerClass = {g65.class})
    @nxe(version = "2.1")
    public static final yfe<Path> walk(@dza Path path, @dza k3c... k3cVarArr) {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(k3cVarArr, "options");
        return new g3c(path, k3cVarArr);
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path Path(String str, String... strArr) {
        t08.checkNotNullParameter(str, "base");
        t08.checkNotNullParameter(strArr, "subpaths");
        Path path = Paths.get(str, (String[]) Arrays.copyOf(strArr, strArr.length));
        t08.checkNotNullExpressionValue(path, "get(...)");
        return path;
    }

    @dza
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    public static final Path createTempDirectory(@k1b Path path, @k1b String str, @dza FileAttribute<?>... fileAttributeArr) throws IOException {
        t08.checkNotNullParameter(fileAttributeArr, "attributes");
        if (path != null) {
            Path pathCreateTempDirectory = Files.createTempDirectory(path, str, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
            t08.checkNotNullExpressionValue(pathCreateTempDirectory, "createTempDirectory(...)");
            return pathCreateTempDirectory;
        }
        Path pathCreateTempDirectory2 = Files.createTempDirectory(str, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        t08.checkNotNullExpressionValue(pathCreateTempDirectory2, "createTempDirectory(...)");
        return pathCreateTempDirectory2;
    }

    @dza
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    public static final Path createTempFile(@k1b Path path, @k1b String str, @k1b String str2, @dza FileAttribute<?>... fileAttributeArr) throws IOException {
        t08.checkNotNullParameter(fileAttributeArr, "attributes");
        if (path != null) {
            Path pathCreateTempFile = Files.createTempFile(path, str, str2, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
            t08.checkNotNullExpressionValue(pathCreateTempFile, "createTempFile(...)");
            return pathCreateTempFile;
        }
        Path pathCreateTempFile2 = Files.createTempFile(str, str2, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        t08.checkNotNullExpressionValue(pathCreateTempFile2, "createTempFile(...)");
        return pathCreateTempFile2;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path div(Path path, String str) {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(str, "other");
        Path pathResolve = path.resolve(str);
        t08.checkNotNullExpressionValue(pathResolve, "resolve(...)");
        return pathResolve;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path moveTo(Path path, Path path2, boolean z) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(path2, "target");
        CopyOption[] copyOptionArr = z ? new CopyOption[]{StandardCopyOption.REPLACE_EXISTING} : new CopyOption[0];
        Path pathMove = Files.move(path, path2, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        t08.checkNotNullExpressionValue(pathMove, "move(...)");
        return pathMove;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Map<String, Object> readAttributes(Path path, String str, LinkOption... linkOptionArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(str, "attributes");
        t08.checkNotNullParameter(linkOptionArr, "options");
        Map<String, Object> attributes = Files.readAttributes(path, str, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
        t08.checkNotNullExpressionValue(attributes, "readAttributes(...)");
        return attributes;
    }

    public static /* synthetic */ void visitFileTree$default(Path path, int i, boolean z, gm6 gm6Var, int i2, Object obj) throws IOException {
        if ((i2 & 1) != 0) {
            i = Integer.MAX_VALUE;
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        visitFileTree(path, i, z, (gm6<? super aj5, u1h>) gm6Var);
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path copyTo(Path path, Path path2, CopyOption... copyOptionArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(path2, "target");
        t08.checkNotNullParameter(copyOptionArr, "options");
        Path pathCopy = Files.copy(path, path2, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        t08.checkNotNullExpressionValue(pathCopy, "copy(...)");
        return pathCopy;
    }

    @noh(markerClass = {g65.class})
    @nxe(version = "2.1")
    public static final void visitFileTree(@dza Path path, int i, boolean z, @dza gm6<? super aj5, u1h> gm6Var) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(gm6Var, "builderAction");
        visitFileTree(path, fileVisitor(gm6Var), i, z);
    }
}
