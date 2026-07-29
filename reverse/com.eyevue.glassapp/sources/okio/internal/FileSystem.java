package okio.internal;

import defpackage.a60;
import defpackage.age;
import defpackage.dge;
import defpackage.dza;
import defpackage.fb8;
import defpackage.jpd;
import defpackage.k1b;
import defpackage.opd;
import defpackage.p9f;
import defpackage.rz4;
import defpackage.si3;
import defpackage.t08;
import defpackage.t82;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import defpackage.xy2;
import defpackage.yfe;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import okio.BufferedSink;
import okio.FileMetadata;
import okio.Okio;
import okio.Path;
import okio.Source;

/* JADX INFO: renamed from: okio.internal.-FileSystem, reason: invalid class name */
/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileSystem.kt\nokio/internal/-FileSystem\n+ 2 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,155:1\n52#2,5:156\n52#2,21:161\n60#2,10:182\n57#2,2:192\n71#2,2:194\n*S KotlinDebug\n*F\n+ 1 FileSystem.kt\nokio/internal/-FileSystem\n*L\n65#1:156,5\n66#1:161,21\n65#1:182,10\n65#1:192,2\n65#1:194,2\n*E\n"})
@fb8(name = "-FileSystem")
public final class FileSystem {

    /* JADX INFO: renamed from: okio.internal.-FileSystem$collectRecursively$1, reason: invalid class name */
    @si3(c = "okio.internal.-FileSystem", f = "FileSystem.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {116, 135, 145}, m = "collectRecursively", n = {"$this$collectRecursively", "fileSystem", "stack", "path", "followSymlinks", "postorder", "$this$collectRecursively", "fileSystem", "stack", "path", "followSymlinks", "postorder"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1"})
    public static final class AnonymousClass1 extends xy2 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(uy2<? super AnonymousClass1> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileSystem.collectRecursively(null, null, null, null, false, false, this);
        }
    }

    /* JADX INFO: renamed from: okio.internal.-FileSystem$commonListRecursively$1, reason: invalid class name and case insensitive filesystem */
    @si3(c = "okio.internal.-FileSystem$commonListRecursively$1", f = "FileSystem.kt", i = {0, 0}, l = {96}, m = "invokeSuspend", n = {"$this$sequence", "stack"}, s = {"L$0", "L$1"})
    public static final class C08481 extends jpd implements wm6<age<? super Path>, uy2<? super u1h>, Object> {
        final /* synthetic */ Path $dir;
        final /* synthetic */ boolean $followSymlinks;
        final /* synthetic */ okio.FileSystem $this_commonListRecursively;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08481(Path path, okio.FileSystem fileSystem, boolean z, uy2<? super C08481> uy2Var) {
            super(2, uy2Var);
            this.$dir = path;
            this.$this_commonListRecursively = fileSystem;
            this.$followSymlinks = z;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            C08481 c08481 = new C08481(this.$dir, this.$this_commonListRecursively, this.$followSymlinks, uy2Var);
            c08481.L$0 = obj;
            return c08481;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza age<? super Path> ageVar, @k1b uy2<? super u1h> uy2Var) {
            return ((C08481) create(ageVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            age ageVar;
            a60 a60Var;
            Iterator<Path> it;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                opd.throwOnFailure(obj);
                age ageVar2 = (age) this.L$0;
                a60 a60Var2 = new a60();
                a60Var2.addLast(this.$dir);
                ageVar = ageVar2;
                a60Var = a60Var2;
                it = this.$this_commonListRecursively.list(this.$dir).iterator();
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.L$2;
                a60 a60Var3 = (a60) this.L$1;
                age ageVar3 = (age) this.L$0;
                opd.throwOnFailure(obj);
                a60Var = a60Var3;
                ageVar = ageVar3;
            }
            while (it.hasNext()) {
                Path next = it.next();
                okio.FileSystem fileSystem = this.$this_commonListRecursively;
                boolean z = this.$followSymlinks;
                this.L$0 = ageVar;
                this.L$1 = a60Var;
                this.L$2 = it;
                this.label = 1;
                if (FileSystem.collectRecursively(ageVar, fileSystem, a60Var, next, z, false, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return u1h.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f6 A[Catch: all -> 0x005d, TRY_LEAVE, TryCatch #1 {all -> 0x005d, blocks: (B:17:0x0058, B:48:0x00f0, B:50:0x00f6), top: B:69:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0132  */
    /* JADX WARN: Code duplicated, block: B:62:0x0145 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0149  */
    /* JADX WARN: Code duplicated, block: B:72:0x011f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:? A[LOOP:0: B:48:0x00f0->B:74:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [age] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v0, types: [age, age<? super okio.Path>, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v1, types: [age] */
    @k1b
    public static final Object collectRecursively(@dza age<? super Path> ageVar, @dza okio.FileSystem fileSystem, @dza a60<Path> a60Var, @dza Path path, boolean z, boolean z2, @dza uy2<? super u1h> uy2Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        okio.FileSystem fileSystem2;
        a60<Path> a60Var2;
        boolean z3;
        okio.FileSystem fileSystem3;
        ?? r11;
        boolean z4;
        a60<Path> a60Var3;
        Path path2;
        boolean z5;
        boolean z6;
        Iterator<Path> it;
        Path next;
        Path path3 = path;
        boolean z7 = z2;
        if (uy2Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) uy2Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(uy2Var);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(uy2Var);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        int i3 = 0;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            if (z7) {
                fileSystem2 = fileSystem;
                a60Var2 = a60Var;
                z3 = z;
            } else {
                anonymousClass1.L$0 = ageVar;
                fileSystem2 = fileSystem;
                anonymousClass1.L$1 = fileSystem2;
                a60Var2 = a60Var;
                anonymousClass1.L$2 = a60Var2;
                anonymousClass1.L$3 = path3;
                z3 = z;
                anonymousClass1.Z$0 = z3;
                anonymousClass1.Z$1 = z7;
                anonymousClass1.label = 1;
                if (ageVar.yield(path3, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            fileSystem3 = fileSystem2;
            boolean z8 = z3;
            r11 = ageVar;
            z4 = z8;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    z6 = anonymousClass1.Z$1;
                    z5 = anonymousClass1.Z$0;
                    it = (Iterator) anonymousClass1.L$4;
                    path2 = (Path) anonymousClass1.L$3;
                    a60Var3 = (a60) anonymousClass1.L$2;
                    fileSystem3 = (okio.FileSystem) anonymousClass1.L$1;
                    age ageVar2 = (age) anonymousClass1.L$0;
                    try {
                        opd.throwOnFailure(obj);
                        r11 = ageVar2;
                        while (it.hasNext()) {
                            next = it.next();
                            anonymousClass1.L$0 = r11;
                            anonymousClass1.L$1 = fileSystem3;
                            anonymousClass1.L$2 = a60Var3;
                            anonymousClass1.L$3 = path2;
                            anonymousClass1.L$4 = it;
                            anonymousClass1.Z$0 = z5;
                            anonymousClass1.Z$1 = z6;
                            anonymousClass1.label = 2;
                            if (collectRecursively(r11, fileSystem3, a60Var3, next, z5, z6, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        a60Var3.removeLast();
                        z7 = z6;
                        path3 = path2;
                        if (z7) {
                            return u1h.a;
                        }
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.L$4 = null;
                        anonymousClass1.label = 3;
                        if (r11.yield(path3, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Throwable th) {
                        th = th;
                        a60Var3.removeLast();
                        throw th;
                    }
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
            boolean z9 = anonymousClass1.Z$1;
            boolean z10 = anonymousClass1.Z$0;
            Path path4 = (Path) anonymousClass1.L$3;
            a60Var2 = (a60) anonymousClass1.L$2;
            fileSystem3 = (okio.FileSystem) anonymousClass1.L$1;
            age ageVar3 = (age) anonymousClass1.L$0;
            opd.throwOnFailure(obj);
            z7 = z9;
            z4 = z10;
            path3 = path4;
            r11 = ageVar3;
        }
        List<Path> listListOrNull = fileSystem3.listOrNull(path3);
        if (listListOrNull == null) {
            listListOrNull = t82.emptyList();
        }
        if (!listListOrNull.isEmpty()) {
            Path path5 = path3;
            while (true) {
                if (z4 && a60Var2.contains(path5)) {
                    throw new IOException("symlink cycle at " + path3);
                }
                Path pathSymlinkTarget = symlinkTarget(fileSystem3, path5);
                if (pathSymlinkTarget != null) {
                    i3++;
                    path5 = pathSymlinkTarget;
                } else if (z4 || i3 == 0) {
                    a60Var2.addLast(path5);
                    try {
                        a60Var3 = a60Var2;
                        path2 = path3;
                        z5 = z4;
                        z6 = z7;
                        it = listListOrNull.iterator();
                        r11 = r11;
                        while (it.hasNext()) {
                            next = it.next();
                            anonymousClass1.L$0 = r11;
                            anonymousClass1.L$1 = fileSystem3;
                            anonymousClass1.L$2 = a60Var3;
                            anonymousClass1.L$3 = path2;
                            anonymousClass1.L$4 = it;
                            anonymousClass1.Z$0 = z5;
                            anonymousClass1.Z$1 = z6;
                            anonymousClass1.label = 2;
                            if (collectRecursively(r11, fileSystem3, a60Var3, next, z5, z6, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        a60Var3.removeLast();
                        z7 = z6;
                        path3 = path2;
                    } catch (Throwable th2) {
                        th = th2;
                        a60Var3 = a60Var2;
                        a60Var3.removeLast();
                        throw th;
                    }
                }
            }
        }
        if (z7) {
            return u1h.a;
        }
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.L$2 = null;
        anonymousClass1.L$3 = null;
        anonymousClass1.L$4 = null;
        anonymousClass1.label = 3;
        if (r11.yield(path3, anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return u1h.a;
    }

    public static final void commonCopy(@dza okio.FileSystem fileSystem, @dza Path path, @dza Path path2) throws IOException {
        Long lValueOf;
        Throwable th;
        Long lValueOf2;
        t08.checkNotNullParameter(fileSystem, "<this>");
        t08.checkNotNullParameter(path, "source");
        t08.checkNotNullParameter(path2, "target");
        Source source = fileSystem.source(path);
        Throwable th2 = null;
        try {
            BufferedSink bufferedSinkBuffer = Okio.buffer(fileSystem.sink(path2));
            try {
                lValueOf2 = Long.valueOf(bufferedSinkBuffer.writeAll(source));
                if (bufferedSinkBuffer != null) {
                    try {
                        bufferedSinkBuffer.close();
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                th = null;
            } catch (Throwable th4) {
                if (bufferedSinkBuffer != null) {
                    try {
                        bufferedSinkBuffer.close();
                    } catch (Throwable th5) {
                        rz4.addSuppressed(th4, th5);
                    }
                }
                th = th4;
                lValueOf2 = null;
            }
            if (th != null) {
                throw th;
            }
            t08.checkNotNull(lValueOf2);
            lValueOf = Long.valueOf(lValueOf2.longValue());
            if (source != null) {
                try {
                    source.close();
                } catch (Throwable th6) {
                    th2 = th6;
                }
            }
            if (th2 != null) {
                throw th2;
            }
            t08.checkNotNull(lValueOf);
        } catch (Throwable th7) {
            if (source != null) {
                try {
                    source.close();
                } catch (Throwable th8) {
                    rz4.addSuppressed(th7, th8);
                }
            }
            th2 = th7;
            lValueOf = null;
        }
    }

    public static final void commonCreateDirectories(@dza okio.FileSystem fileSystem, @dza Path path, boolean z) throws IOException {
        t08.checkNotNullParameter(fileSystem, "<this>");
        t08.checkNotNullParameter(path, "dir");
        a60 a60Var = new a60();
        for (Path pathParent = path; pathParent != null && !fileSystem.exists(pathParent); pathParent = pathParent.parent()) {
            a60Var.addFirst(pathParent);
        }
        if (z && a60Var.isEmpty()) {
            throw new IOException(path + " already exist.");
        }
        Iterator<E> it = a60Var.iterator();
        while (it.hasNext()) {
            fileSystem.createDirectory((Path) it.next());
        }
    }

    public static final void commonDeleteRecursively(@dza okio.FileSystem fileSystem, @dza Path path, boolean z) throws IOException {
        t08.checkNotNullParameter(fileSystem, "<this>");
        t08.checkNotNullParameter(path, "fileOrDirectory");
        Iterator it = dge.sequence(new FileSystem$commonDeleteRecursively$sequence$1(fileSystem, path, null)).iterator();
        while (it.hasNext()) {
            fileSystem.delete((Path) it.next(), z && !it.hasNext());
        }
    }

    public static final boolean commonExists(@dza okio.FileSystem fileSystem, @dza Path path) throws IOException {
        t08.checkNotNullParameter(fileSystem, "<this>");
        t08.checkNotNullParameter(path, "path");
        return fileSystem.metadataOrNull(path) != null;
    }

    @dza
    public static final yfe<Path> commonListRecursively(@dza okio.FileSystem fileSystem, @dza Path path, boolean z) throws IOException {
        t08.checkNotNullParameter(fileSystem, "<this>");
        t08.checkNotNullParameter(path, "dir");
        return dge.sequence(new C08481(path, fileSystem, z, null));
    }

    @dza
    public static final FileMetadata commonMetadata(@dza okio.FileSystem fileSystem, @dza Path path) throws IOException {
        t08.checkNotNullParameter(fileSystem, "<this>");
        t08.checkNotNullParameter(path, "path");
        FileMetadata fileMetadataMetadataOrNull = fileSystem.metadataOrNull(path);
        if (fileMetadataMetadataOrNull != null) {
            return fileMetadataMetadataOrNull;
        }
        throw new FileNotFoundException("no such file: " + path);
    }

    @k1b
    public static final Path symlinkTarget(@dza okio.FileSystem fileSystem, @dza Path path) throws IOException {
        t08.checkNotNullParameter(fileSystem, "<this>");
        t08.checkNotNullParameter(path, "path");
        Path symlinkTarget = fileSystem.metadata(path).getSymlinkTarget();
        if (symlinkTarget == null) {
            return null;
        }
        Path pathParent = path.parent();
        t08.checkNotNull(pathParent);
        return pathParent.resolve(symlinkTarget);
    }
}
