package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.file.CopyOption;
import java.nio.file.DirectoryStream;
import java.nio.file.FileSystemException;
import java.nio.file.FileSystemLoopException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.SecureDirectoryStream;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nPathRecursiveFunctions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathRecursiveFunctions.kt\nkotlin/io/path/PathsKt__PathRecursiveFunctionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,530:1\n376#1,2:534\n384#1:536\n384#1:537\n378#1,4:538\n376#1,2:542\n384#1:544\n378#1,4:545\n384#1:549\n376#1,6:550\n376#1,2:556\n384#1:558\n378#1,4:559\n1#2:531\n1863#3,2:532\n*S KotlinDebug\n*F\n+ 1 PathRecursiveFunctions.kt\nkotlin/io/path/PathsKt__PathRecursiveFunctionsKt\n*L\n392#1:534,2\n407#1:536\n410#1:537\n392#1:538,4\n418#1:542,2\n419#1:544\n418#1:545,4\n430#1:549\n438#1:550,6\n461#1:556,2\n462#1:558\n461#1:559,4\n314#1:532,2\n*E\n"})
public class s3c extends m3c {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[yz2.values().length];
            try {
                iArr[yz2.CONTINUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[yz2.TERMINATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[yz2.SKIP_SUBTREE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
            int[] iArr2 = new int[tlb.values().length];
            try {
                iArr2[tlb.TERMINATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[tlb.SKIP_SUBTREE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            b = iArr2;
        }
    }

    public static final class b implements an6 {
        public static final b a = new b();

        @Override // defpackage.an6
        public final Void invoke(Path path, Path path2, Exception exc) throws Exception {
            t08.checkNotNullParameter(path, "<unused var>");
            t08.checkNotNullParameter(path2, "<unused var>");
            t08.checkNotNullParameter(exc, "exception");
            throw exc;
        }
    }

    public static final class c implements an6 {
        public static final c a = new c();

        @Override // defpackage.an6
        public final Void invoke(Path path, Path path2, Exception exc) throws Exception {
            t08.checkNotNullParameter(path, "<unused var>");
            t08.checkNotNullParameter(path2, "<unused var>");
            t08.checkNotNullParameter(exc, "exception");
            throw exc;
        }
    }

    public /* synthetic */ class d extends eo6 implements wm6<Path, BasicFileAttributes, FileVisitResult> {
        public final /* synthetic */ ArrayList<Path> a;
        public final /* synthetic */ an6<xz2, Path, Path, yz2> b;
        public final /* synthetic */ Path c;
        public final /* synthetic */ Path d;
        public final /* synthetic */ Path e;
        public final /* synthetic */ an6<Path, Path, Exception, tlb> f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(ArrayList<Path> arrayList, an6<? super xz2, ? super Path, ? super Path, ? extends yz2> an6Var, Path path, Path path2, Path path3, an6<? super Path, ? super Path, ? super Exception, ? extends tlb> an6Var2) {
            super(2, t08.a.class, "copy", "copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(Ljava/util/ArrayList;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/attribute/BasicFileAttributes;)Ljava/nio/file/FileVisitResult;", 0);
            this.a = arrayList;
            this.b = an6Var;
            this.c = path;
            this.d = path2;
            this.e = path3;
            this.f = an6Var2;
        }

        @Override // defpackage.wm6
        public final FileVisitResult invoke(Path path, BasicFileAttributes basicFileAttributes) {
            t08.checkNotNullParameter(path, "p0");
            t08.checkNotNullParameter(basicFileAttributes, "p1");
            return s3c.copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(this.a, this.b, this.c, this.d, this.e, this.f, path, basicFileAttributes);
        }
    }

    public /* synthetic */ class e extends eo6 implements wm6<Path, Exception, FileVisitResult> {
        public final /* synthetic */ an6<Path, Path, Exception, tlb> a;
        public final /* synthetic */ Path b;
        public final /* synthetic */ Path c;
        public final /* synthetic */ Path d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(an6<? super Path, ? super Path, ? super Exception, ? extends tlb> an6Var, Path path, Path path2, Path path3) {
            super(2, t08.a.class, "error", "copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/lang/Exception;)Ljava/nio/file/FileVisitResult;", 0);
            this.a = an6Var;
            this.b = path;
            this.c = path2;
            this.d = path3;
        }

        @Override // defpackage.wm6
        public final FileVisitResult invoke(Path path, Exception exc) {
            t08.checkNotNullParameter(path, "p0");
            t08.checkNotNullParameter(exc, "p1");
            return s3c.copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(this.a, this.b, this.c, this.d, path, exc);
        }
    }

    public static final void checkFileName(@dza Path path) {
        t08.checkNotNullParameter(path, "<this>");
        String name = t3c.getName(path);
        int iHashCode = name.hashCode();
        if (iHashCode != 46) {
            if (iHashCode != 1518) {
                if (iHashCode != 45679) {
                    if (iHashCode != 45724) {
                        if (iHashCode != 1472) {
                            if (iHashCode != 1473 || !name.equals("./")) {
                                return;
                            }
                        } else if (!name.equals("..")) {
                            return;
                        }
                    } else if (!name.equals("..\\")) {
                        return;
                    }
                } else if (!name.equals("../")) {
                    return;
                }
            } else if (!name.equals(".\\")) {
                return;
            }
        } else if (!name.equals(".")) {
            return;
        }
        throw new jf7(path);
    }

    private static final void checkNotSameAs$PathsKt__PathRecursiveFunctionsKt(Path path, Path path2) throws FileSystemLoopException {
        if (!Files.isSymbolicLink(path) && Files.isSameFile(path, path2)) {
            throw new FileSystemLoopException(path.toString());
        }
    }

    private static final void collectIfThrows$PathsKt__PathRecursiveFunctionsKt(hz4 hz4Var, dm6<u1h> dm6Var) {
        try {
            dm6Var.invoke();
        } catch (Exception e2) {
            hz4Var.collect(e2);
        }
    }

    @dza
    @nxe(version = "1.8")
    @g65
    public static final Path copyToRecursively(@dza Path path, @dza Path path2, @dza an6<? super Path, ? super Path, ? super Exception, ? extends tlb> an6Var, final boolean z, boolean z2) {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(path2, "target");
        t08.checkNotNullParameter(an6Var, "onError");
        return z2 ? copyToRecursively(path, path2, an6Var, z, (an6<? super xz2, ? super Path, ? super Path, ? extends yz2>) new an6() { // from class: o3c
            @Override // defpackage.an6
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return s3c.copyToRecursively$lambda$0$PathsKt__PathRecursiveFunctionsKt(z, (xz2) obj, (Path) obj2, (Path) obj3);
            }
        }) : copyToRecursively$default(path, path2, an6Var, z, (an6) null, 8, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileVisitResult copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(ArrayList<Path> arrayList, an6<? super xz2, ? super Path, ? super Path, ? extends yz2> an6Var, Path path, Path path2, Path path3, an6<? super Path, ? super Path, ? super Exception, ? extends tlb> an6Var2, Path path4, BasicFileAttributes basicFileAttributes) {
        try {
            if (!arrayList.isEmpty()) {
                checkFileName(path4);
                Object objLast = d92.last((List<? extends Object>) arrayList);
                t08.checkNotNullExpressionValue(objLast, "last(...)");
                checkNotSameAs$PathsKt__PathRecursiveFunctionsKt(path4, (Path) objLast);
            }
            return toFileVisitResult$PathsKt__PathRecursiveFunctionsKt(an6Var.invoke(qo3.a, path4, copyToRecursively$destination$PathsKt__PathRecursiveFunctionsKt(path, path2, path3, path4)));
        } catch (Exception e2) {
            return copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(an6Var2, path, path2, path3, path4, e2);
        }
    }

    public static /* synthetic */ Path copyToRecursively$default(Path path, Path path2, an6 an6Var, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            an6Var = b.a;
        }
        return copyToRecursively(path, path2, (an6<? super Path, ? super Path, ? super Exception, ? extends tlb>) an6Var, z, z2);
    }

    private static final Path copyToRecursively$destination$PathsKt__PathRecursiveFunctionsKt(Path path, Path path2, Path path3, Path path4) throws jf7 {
        Path pathResolve = path2.resolve(t3c.relativeTo(path4, path).toString());
        if (!pathResolve.normalize().startsWith(path3)) {
            throw new jf7(path4, pathResolve, "Copying files to outside the specified target directory is prohibited. The directory being recursively copied might contain an entry with an illegal name.");
        }
        t08.checkNotNull(pathResolve);
        return pathResolve;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileVisitResult copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(an6<? super Path, ? super Path, ? super Exception, ? extends tlb> an6Var, Path path, Path path2, Path path3, Path path4, Exception exc) {
        return toFileVisitResult$PathsKt__PathRecursiveFunctionsKt(an6Var.invoke(path4, copyToRecursively$destination$PathsKt__PathRecursiveFunctionsKt(path, path2, path3, path4), exc));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final yz2 copyToRecursively$lambda$0$PathsKt__PathRecursiveFunctionsKt(boolean z, xz2 xz2Var, Path path, Path path2) throws IllegalAccessException, FileSystemException, InvocationTargetException {
        t08.checkNotNullParameter(xz2Var, "$this$copyToRecursively");
        t08.checkNotNullParameter(path, "src");
        t08.checkNotNullParameter(path2, "dst");
        LinkOption[] linkOptions = fu8.a.toLinkOptions(z);
        boolean zIsDirectory = Files.isDirectory(path2, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1));
        LinkOption[] linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptions, linkOptions.length);
        if (!Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length)) || !zIsDirectory) {
            if (zIsDirectory) {
                deleteRecursively(path2);
            }
            icf icfVar = new icf(2);
            icfVar.addSpread(linkOptions);
            icfVar.add(StandardCopyOption.REPLACE_EXISTING);
            CopyOption[] copyOptionArr = (CopyOption[]) icfVar.toArray(new CopyOption[icfVar.size()]);
            t08.checkNotNullExpressionValue(Files.copy(path, path2, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length)), "copy(...)");
        }
        return yz2.CONTINUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final yz2 copyToRecursively$lambda$1$PathsKt__PathRecursiveFunctionsKt(boolean z, xz2 xz2Var, Path path, Path path2) {
        t08.checkNotNullParameter(xz2Var, "<this>");
        t08.checkNotNullParameter(path, "src");
        t08.checkNotNullParameter(path2, "dst");
        return xz2Var.copyToIgnoringExistingDirectory(path, path2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h copyToRecursively$lambda$6$PathsKt__PathRecursiveFunctionsKt(final ArrayList arrayList, final an6 an6Var, final Path path, final Path path2, final Path path3, final an6 an6Var2, aj5 aj5Var) {
        t08.checkNotNullParameter(aj5Var, "$this$visitFileTree");
        aj5Var.onPreVisitDirectory(new wm6() { // from class: q3c
            @Override // defpackage.wm6
            public final Object invoke(Object obj, Object obj2) {
                return s3c.copyToRecursively$lambda$6$lambda$4$PathsKt__PathRecursiveFunctionsKt(arrayList, an6Var, path, path2, path3, an6Var2, (Path) obj, (BasicFileAttributes) obj2);
            }
        });
        aj5Var.onVisitFile(new d(arrayList, an6Var, path, path2, path3, an6Var2));
        aj5Var.onVisitFileFailed(new e(an6Var2, path, path2, path3));
        aj5Var.onPostVisitDirectory(new wm6() { // from class: r3c
            @Override // defpackage.wm6
            public final Object invoke(Object obj, Object obj2) {
                return s3c.copyToRecursively$lambda$6$lambda$5$PathsKt__PathRecursiveFunctionsKt(arrayList, an6Var2, path, path2, path3, (Path) obj, (IOException) obj2);
            }
        });
        return u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileVisitResult copyToRecursively$lambda$6$lambda$4$PathsKt__PathRecursiveFunctionsKt(ArrayList arrayList, an6 an6Var, Path path, Path path2, Path path3, an6 an6Var2, Path path4, BasicFileAttributes basicFileAttributes) {
        t08.checkNotNullParameter(path4, "directory");
        t08.checkNotNullParameter(basicFileAttributes, "attributes");
        FileVisitResult fileVisitResultCopyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt = copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(arrayList, an6Var, path, path2, path3, an6Var2, path4, basicFileAttributes);
        if (fileVisitResultCopyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt == FileVisitResult.CONTINUE) {
            arrayList.add(path4);
        }
        return fileVisitResultCopyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileVisitResult copyToRecursively$lambda$6$lambda$5$PathsKt__PathRecursiveFunctionsKt(ArrayList arrayList, an6 an6Var, Path path, Path path2, Path path3, Path path4, IOException iOException) {
        t08.checkNotNullParameter(path4, "directory");
        y82.removeLast(arrayList);
        return iOException == null ? FileVisitResult.CONTINUE : copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(an6Var, path, path2, path3, path4, iOException);
    }

    @nxe(version = "1.8")
    @g65
    public static final void deleteRecursively(@dza Path path) throws IllegalAccessException, FileSystemException, InvocationTargetException {
        t08.checkNotNullParameter(path, "<this>");
        List<Exception> listDeleteRecursivelyImpl$PathsKt__PathRecursiveFunctionsKt = deleteRecursivelyImpl$PathsKt__PathRecursiveFunctionsKt(path);
        if (listDeleteRecursivelyImpl$PathsKt__PathRecursiveFunctionsKt.isEmpty()) {
            return;
        }
        FileSystemException fileSystemException = new FileSystemException("Failed to delete one or more files. See suppressed exceptions for details.");
        Iterator<T> it = listDeleteRecursivelyImpl$PathsKt__PathRecursiveFunctionsKt.iterator();
        while (it.hasNext()) {
            rz4.addSuppressed(fileSystemException, (Exception) it.next());
        }
        throw fileSystemException;
    }

    private static final List<Exception> deleteRecursivelyImpl$PathsKt__PathRecursiveFunctionsKt(Path path) {
        DirectoryStream<Path> directoryStreamNewDirectoryStream;
        boolean z = false;
        boolean z2 = true;
        hz4 hz4Var = new hz4(0, 1, null);
        Path parent = path.getParent();
        if (parent != null) {
            try {
                directoryStreamNewDirectoryStream = Files.newDirectoryStream(parent);
            } catch (Throwable unused) {
                directoryStreamNewDirectoryStream = null;
            }
            if (directoryStreamNewDirectoryStream != null) {
                try {
                    if (directoryStreamNewDirectoryStream instanceof SecureDirectoryStream) {
                        hz4Var.setPath(parent);
                        Path fileName = path.getFileName();
                        t08.checkNotNullExpressionValue(fileName, "getFileName(...)");
                        handleEntry$PathsKt__PathRecursiveFunctionsKt((SecureDirectoryStream) directoryStreamNewDirectoryStream, fileName, null, hz4Var);
                    } else {
                        z = true;
                    }
                    u1h u1hVar = u1h.a;
                    g32.closeFinally(directoryStreamNewDirectoryStream, null);
                    z2 = z;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        g32.closeFinally(directoryStreamNewDirectoryStream, th);
                        throw th2;
                    }
                }
            }
        }
        if (z2) {
            insecureHandleEntry$PathsKt__PathRecursiveFunctionsKt(path, null, hz4Var);
        }
        return hz4Var.getCollectedExceptions();
    }

    private static final void enterDirectory$PathsKt__PathRecursiveFunctionsKt(SecureDirectoryStream<Path> secureDirectoryStream, Path path, hz4 hz4Var) {
        SecureDirectoryStream<Path> secureDirectoryStreamNewDirectoryStream;
        try {
            try {
                secureDirectoryStreamNewDirectoryStream = secureDirectoryStream.newDirectoryStream(path, LinkOption.NOFOLLOW_LINKS);
            } catch (Exception e2) {
                hz4Var.collect(e2);
                return;
            }
        } catch (NoSuchFileException unused) {
            secureDirectoryStreamNewDirectoryStream = null;
        }
        if (secureDirectoryStreamNewDirectoryStream != null) {
            try {
                Iterator<Path> it = secureDirectoryStreamNewDirectoryStream.iterator();
                t08.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Path fileName = it.next().getFileName();
                    t08.checkNotNullExpressionValue(fileName, "getFileName(...)");
                    handleEntry$PathsKt__PathRecursiveFunctionsKt(secureDirectoryStreamNewDirectoryStream, fileName, hz4Var.getPath(), hz4Var);
                }
                u1h u1hVar = u1h.a;
                g32.closeFinally(secureDirectoryStreamNewDirectoryStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    g32.closeFinally(secureDirectoryStreamNewDirectoryStream, th);
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002e A[Catch: Exception -> 0x0013, NoSuchFileException -> 0x003d, TRY_ENTER, TryCatch #0 {NoSuchFileException -> 0x003d, blocks: (B:11:0x002e, B:12:0x0034), top: B:19:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:12:0x0034 A[Catch: Exception -> 0x0013, NoSuchFileException -> 0x003d, TRY_LEAVE, TryCatch #0 {NoSuchFileException -> 0x003d, blocks: (B:11:0x002e, B:12:0x0034), top: B:19:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0021 A[Catch: Exception -> 0x0013, TRY_LEAVE, TryCatch #1 {Exception -> 0x0013, blocks: (B:4:0x0005, B:7:0x0015, B:9:0x0021, B:11:0x002e, B:12:0x0034), top: B:21:0x0005 }] */
    private static final void handleEntry$PathsKt__PathRecursiveFunctionsKt(SecureDirectoryStream<Path> secureDirectoryStream, Path path, Path path2, hz4 hz4Var) {
        int totalExceptions;
        hz4Var.enterEntry(path);
        if (path2 != null) {
            try {
                Path path3 = hz4Var.getPath();
                t08.checkNotNull(path3);
                checkFileName(path3);
                checkNotSameAs$PathsKt__PathRecursiveFunctionsKt(path3, path2);
                try {
                    if (isDirectory$PathsKt__PathRecursiveFunctionsKt(secureDirectoryStream, path, LinkOption.NOFOLLOW_LINKS)) {
                        totalExceptions = hz4Var.getTotalExceptions();
                        enterDirectory$PathsKt__PathRecursiveFunctionsKt(secureDirectoryStream, path, hz4Var);
                        if (totalExceptions == hz4Var.getTotalExceptions()) {
                            secureDirectoryStream.deleteDirectory(path);
                            u1h u1hVar = u1h.a;
                        }
                    } else {
                        secureDirectoryStream.deleteFile(path);
                        u1h u1hVar2 = u1h.a;
                    }
                } catch (NoSuchFileException unused) {
                }
            } catch (Exception e2) {
                hz4Var.collect(e2);
            }
        } else if (isDirectory$PathsKt__PathRecursiveFunctionsKt(secureDirectoryStream, path, LinkOption.NOFOLLOW_LINKS)) {
            totalExceptions = hz4Var.getTotalExceptions();
            enterDirectory$PathsKt__PathRecursiveFunctionsKt(secureDirectoryStream, path, hz4Var);
            if (totalExceptions == hz4Var.getTotalExceptions()) {
                secureDirectoryStream.deleteDirectory(path);
                u1h u1hVar3 = u1h.a;
            }
        } else {
            secureDirectoryStream.deleteFile(path);
            u1h u1hVar4 = u1h.a;
        }
        hz4Var.exitEntry(path);
    }

    private static final void insecureEnterDirectory$PathsKt__PathRecursiveFunctionsKt(Path path, hz4 hz4Var) {
        DirectoryStream<Path> directoryStreamNewDirectoryStream;
        try {
            try {
                directoryStreamNewDirectoryStream = Files.newDirectoryStream(path);
            } catch (Exception e2) {
                hz4Var.collect(e2);
                return;
            }
        } catch (NoSuchFileException unused) {
            directoryStreamNewDirectoryStream = null;
        }
        if (directoryStreamNewDirectoryStream != null) {
            try {
                Iterator<Path> it = directoryStreamNewDirectoryStream.iterator();
                t08.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Path next = it.next();
                    t08.checkNotNull(next);
                    insecureHandleEntry$PathsKt__PathRecursiveFunctionsKt(next, path, hz4Var);
                }
                u1h u1hVar = u1h.a;
                g32.closeFinally(directoryStreamNewDirectoryStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    g32.closeFinally(directoryStreamNewDirectoryStream, th);
                    throw th2;
                }
            }
        }
    }

    private static final void insecureHandleEntry$PathsKt__PathRecursiveFunctionsKt(Path path, Path path2, hz4 hz4Var) {
        if (path2 != null) {
            try {
                checkFileName(path);
                checkNotSameAs$PathsKt__PathRecursiveFunctionsKt(path, path2);
            } catch (Exception e2) {
                hz4Var.collect(e2);
                return;
            }
        }
        if (!Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
            Files.deleteIfExists(path);
            return;
        }
        int totalExceptions = hz4Var.getTotalExceptions();
        insecureEnterDirectory$PathsKt__PathRecursiveFunctionsKt(path, hz4Var);
        if (totalExceptions == hz4Var.getTotalExceptions()) {
            Files.deleteIfExists(path);
        }
    }

    private static final boolean isDirectory$PathsKt__PathRecursiveFunctionsKt(SecureDirectoryStream<Path> secureDirectoryStream, Path path, LinkOption... linkOptionArr) {
        Boolean boolValueOf;
        try {
            boolValueOf = Boolean.valueOf(((BasicFileAttributeView) secureDirectoryStream.getFileAttributeView(path, BasicFileAttributeView.class, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))).readAttributes().isDirectory());
        } catch (NoSuchFileException unused) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @g65
    private static final FileVisitResult toFileVisitResult$PathsKt__PathRecursiveFunctionsKt(yz2 yz2Var) {
        int i = a.a[yz2Var.ordinal()];
        if (i == 1) {
            return FileVisitResult.CONTINUE;
        }
        if (i == 2) {
            return FileVisitResult.TERMINATE;
        }
        if (i == 3) {
            return FileVisitResult.SKIP_SUBTREE;
        }
        throw new ixa();
    }

    private static final <R> R tryIgnoreNoSuchFileException$PathsKt__PathRecursiveFunctionsKt(dm6<? extends R> dm6Var) {
        try {
            return dm6Var.invoke();
        } catch (NoSuchFileException unused) {
            return null;
        }
    }

    @dza
    @nxe(version = "1.8")
    @g65
    public static final Path copyToRecursively(@dza final Path path, @dza final Path path2, @dza final an6<? super Path, ? super Path, ? super Exception, ? extends tlb> an6Var, boolean z, @dza final an6<? super xz2, ? super Path, ? super Path, ? extends yz2> an6Var2) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(path2, "target");
        t08.checkNotNullParameter(an6Var, "onError");
        t08.checkNotNullParameter(an6Var2, "copyAction");
        LinkOption[] linkOptions = fu8.a.toLinkOptions(z);
        LinkOption[] linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptions, linkOptions.length);
        if (Files.exists(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))) {
            boolean zStartsWith = false;
            if (Files.exists(path, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0)) && (z || !Files.isSymbolicLink(path))) {
                boolean z2 = Files.exists(path2, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0)) && !Files.isSymbolicLink(path2);
                if (!z2 || !Files.isSameFile(path, path2)) {
                    if (t08.areEqual(path.getFileSystem(), path2.getFileSystem())) {
                        if (z2) {
                            zStartsWith = path2.toRealPath(new LinkOption[0]).startsWith(path.toRealPath(new LinkOption[0]));
                        } else {
                            Path parent = path2.getParent();
                            if (parent != null && Files.exists(parent, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0)) && parent.toRealPath(new LinkOption[0]).startsWith(path.toRealPath(new LinkOption[0]))) {
                                zStartsWith = true;
                            }
                        }
                    }
                    if (zStartsWith) {
                        throw new FileSystemException(path.toString(), path2.toString(), "Recursively copying a directory into its subdirectory is prohibited.");
                    }
                }
            }
            final Path pathNormalize = path2.normalize();
            final ArrayList arrayList = new ArrayList();
            t3c.visitFileTree$default(path, 0, z, new gm6() { // from class: p3c
                @Override // defpackage.gm6
                public final Object invoke(Object obj) {
                    return s3c.copyToRecursively$lambda$6$PathsKt__PathRecursiveFunctionsKt(arrayList, an6Var2, path, path2, pathNormalize, an6Var, (aj5) obj);
                }
            }, 1, (Object) null);
            return path2;
        }
        throw new NoSuchFileException(path.toString(), path2.toString(), "The source file doesn't exist.");
    }

    public static /* synthetic */ Path copyToRecursively$default(Path path, Path path2, an6 an6Var, final boolean z, an6 an6Var2, int i, Object obj) {
        if ((i & 2) != 0) {
            an6Var = c.a;
        }
        if ((i & 8) != 0) {
            an6Var2 = new an6() { // from class: n3c
                @Override // defpackage.an6
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return s3c.copyToRecursively$lambda$1$PathsKt__PathRecursiveFunctionsKt(z, (xz2) obj2, (Path) obj3, (Path) obj4);
                }
            };
        }
        return copyToRecursively(path, path2, (an6<? super Path, ? super Path, ? super Exception, ? extends tlb>) an6Var, z, (an6<? super xz2, ? super Path, ? super Path, ? extends yz2>) an6Var2);
    }

    @g65
    private static final FileVisitResult toFileVisitResult$PathsKt__PathRecursiveFunctionsKt(tlb tlbVar) {
        int i = a.b[tlbVar.ordinal()];
        if (i == 1) {
            return FileVisitResult.TERMINATE;
        }
        if (i == 2) {
            return FileVisitResult.SKIP_SUBTREE;
        }
        throw new ixa();
    }
}
