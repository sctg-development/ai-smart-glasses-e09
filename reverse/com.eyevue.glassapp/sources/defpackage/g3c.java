package defpackage;

import java.nio.file.FileSystemLoopException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class g3c implements yfe<Path> {

    @dza
    public final Path a;

    @dza
    public final k3c[] b;

    @p9f({"SMAP\nPathTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$bfsIterator$1\n+ 2 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk\n*L\n1#1,180:1\n44#2,19:181\n*S KotlinDebug\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$bfsIterator$1\n*L\n101#1:181,19\n*E\n"})
    @si3(c = "kotlin.io.path.PathTreeWalk$bfsIterator$1", f = "PathTreeWalk.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1}, l = {191, 197}, m = "invokeSuspend", n = {"$this$iterator", "queue", "entriesReader", "pathNode", "this_$iv", "path$iv", "$this$iterator", "queue", "entriesReader"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2"})
    public static final class a extends jpd implements wm6<age<? super Path>, uy2<? super u1h>, Object> {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public int f;
        public /* synthetic */ Object m;

        public a(uy2<? super a> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            a aVar = g3c.this.new a(uy2Var);
            aVar.m = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(age<? super Path> ageVar, uy2<? super u1h> uy2Var) {
            return ((a) create(ageVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0083  */
        /* JADX WARN: Code duplicated, block: B:15:0x0095  */
        /* JADX WARN: Code duplicated, block: B:20:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:22:0x00bc  */
        /* JADX WARN: Code duplicated, block: B:24:0x00d0 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:25:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:27:0x00df A[PHI: r1 r5 r6 r7 r8 r13
          0x00df: PHI (r1v3 w64) = (r1v5 w64), (r1v6 w64) binds: [B:26:0x00d8, B:21:0x00ba] A[DONT_GENERATE, DONT_INLINE]
          0x00df: PHI (r5v2 a60) = (r5v4 a60), (r5v5 a60) binds: [B:26:0x00d8, B:21:0x00ba] A[DONT_GENERATE, DONT_INLINE]
          0x00df: PHI (r6v4 age) = (r6v6 age), (r6v7 age) binds: [B:26:0x00d8, B:21:0x00ba] A[DONT_GENERATE, DONT_INLINE]
          0x00df: PHI (r7v2 g3c) = (r7v10 g3c), (r7v11 g3c) binds: [B:26:0x00d8, B:21:0x00ba] A[DONT_GENERATE, DONT_INLINE]
          0x00df: PHI (r8v3 java.nio.file.Path) = (r8v5 java.nio.file.Path), (r8v6 java.nio.file.Path) binds: [B:26:0x00d8, B:21:0x00ba] A[DONT_GENERATE, DONT_INLINE]
          0x00df: PHI (r13v3 s2c) = (r13v6 s2c), (r13v10 s2c) binds: [B:26:0x00d8, B:21:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:29:0x00f7  */
        /* JADX WARN: Code duplicated, block: B:30:0x0102  */
        /* JADX WARN: Code duplicated, block: B:32:0x010c  */
        /* JADX WARN: Code duplicated, block: B:39:0x011e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:40:0x00b0 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:42:0x0132 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:44:0x007d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:45:0x007d A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00f5 -> B:11:0x007d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00f7 -> B:11:0x007d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:32:0x010c
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 310
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: g3c.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @p9f({"SMAP\nPathTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$dfsIterator$1\n+ 2 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk\n*L\n1#1,180:1\n44#2,19:181\n44#2,19:200\n*S KotlinDebug\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$dfsIterator$1\n*L\n70#1:181,19\n81#1:200,19\n*E\n"})
    @si3(c = "kotlin.io.path.PathTreeWalk$dfsIterator$1", f = "PathTreeWalk.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3}, l = {191, 197, 210, 216}, m = "invokeSuspend", n = {"$this$iterator", "stack", "entriesReader", "startNode", "this_$iv", "path$iv", "$this$iterator", "stack", "entriesReader", "$this$iterator", "stack", "entriesReader", "pathNode", "this_$iv", "path$iv", "$this$iterator", "stack", "entriesReader"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2"})
    public static final class b extends jpd implements wm6<age<? super Path>, uy2<? super u1h>, Object> {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public int f;
        public /* synthetic */ Object m;

        public b(uy2<? super b> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            b bVar = g3c.this.new b(uy2Var);
            bVar.m = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(age<? super Path> ageVar, uy2<? super u1h> uy2Var) {
            return ((b) create(ageVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:41:0x014b  */
        /* JADX WARN: Code duplicated, block: B:45:0x0170  */
        /* JADX WARN: Code duplicated, block: B:50:0x0191  */
        /* JADX WARN: Code duplicated, block: B:52:0x0197  */
        /* JADX WARN: Code duplicated, block: B:54:0x01ab A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:55:0x01ac  */
        /* JADX WARN: Code duplicated, block: B:57:0x01ba A[PHI: r1 r4 r7 r8 r9 r15
          0x01ba: PHI (r1v9 w64) = (r1v7 w64), (r1v11 w64) binds: [B:51:0x0195, B:56:0x01b3] A[DONT_GENERATE, DONT_INLINE]
          0x01ba: PHI (r4v18 a60) = (r4v16 a60), (r4v20 a60) binds: [B:51:0x0195, B:56:0x01b3] A[DONT_GENERATE, DONT_INLINE]
          0x01ba: PHI (r7v9 age) = (r7v7 age), (r7v11 age) binds: [B:51:0x0195, B:56:0x01b3] A[DONT_GENERATE, DONT_INLINE]
          0x01ba: PHI (r8v15 g3c) = (r8v13 g3c), (r8v25 g3c) binds: [B:51:0x0195, B:56:0x01b3] A[DONT_GENERATE, DONT_INLINE]
          0x01ba: PHI (r9v11 java.nio.file.Path) = (r9v9 java.nio.file.Path), (r9v13 java.nio.file.Path) binds: [B:51:0x0195, B:56:0x01b3] A[DONT_GENERATE, DONT_INLINE]
          0x01ba: PHI (r15v21 s2c) = (r15v13 s2c), (r15v22 s2c) binds: [B:51:0x0195, B:56:0x01b3] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:59:0x01d2  */
        /* JADX WARN: Code duplicated, block: B:60:0x01e2  */
        /* JADX WARN: Code duplicated, block: B:73:0x018b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:75:0x015e A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x01d0 -> B:39:0x0145). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x01d2 -> B:39:0x0145). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 539
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: g3c.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public g3c(@dza Path path, @dza k3c[] k3cVarArr) {
        t08.checkNotNullParameter(path, "start");
        t08.checkNotNullParameter(k3cVarArr, "options");
        this.a = path;
        this.b = k3cVarArr;
    }

    private final Iterator<Path> bfsIterator() {
        return dge.iterator(new a(null));
    }

    private final Iterator<Path> dfsIterator() {
        return dge.iterator(new b(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getFollowLinks() {
        return a80.contains(this.b, k3c.FOLLOW_LINKS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getIncludeDirectories() {
        return a80.contains(this.b, k3c.INCLUDE_DIRECTORIES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinkOption[] getLinkOptions() {
        return fu8.a.toLinkOptions(getFollowLinks());
    }

    private final boolean isBFS() {
        return a80.contains(this.b, k3c.BREADTH_FIRST);
    }

    private final Object yieldIfNeeded(age<? super Path> ageVar, s2c s2cVar, w64 w64Var, gm6<? super List<s2c>, u1h> gm6Var, uy2<? super u1h> uy2Var) throws FileSystemLoopException {
        Path path = s2cVar.getPath();
        if (s2cVar.getParent() != null) {
            s3c.checkFileName(path);
        }
        LinkOption[] linkOptions = getLinkOptions();
        LinkOption[] linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptions, linkOptions.length);
        if (Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))) {
            if (h3c.createsCycle(s2cVar)) {
                throw new FileSystemLoopException(path.toString());
            }
            if (getIncludeDirectories()) {
                wp7.mark(0);
                ageVar.yield(path, uy2Var);
                wp7.mark(1);
            }
            LinkOption[] linkOptions2 = getLinkOptions();
            LinkOption[] linkOptionArr2 = (LinkOption[]) Arrays.copyOf(linkOptions2, linkOptions2.length);
            if (Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(linkOptionArr2, linkOptionArr2.length))) {
                gm6Var.invoke(w64Var.readEntries(s2cVar));
            }
        } else if (Files.exists(path, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
            wp7.mark(0);
            ageVar.yield(path, uy2Var);
            wp7.mark(1);
            return u1h.a;
        }
        return u1h.a;
    }

    @Override // defpackage.yfe
    @dza
    public Iterator<Path> iterator() {
        return isBFS() ? bfsIterator() : dfsIterator();
    }
}
