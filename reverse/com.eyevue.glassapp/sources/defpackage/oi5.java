package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class oi5 implements yfe<File> {

    @dza
    public final File a;

    @dza
    public final dj5 b;

    @k1b
    public final gm6<File, Boolean> c;

    @k1b
    public final gm6<File, u1h> d;

    @k1b
    public final wm6<File, IOException, u1h> e;
    public final int f;

    @p9f({"SMAP\nFileTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileTreeWalk.kt\nkotlin/io/FileTreeWalk$DirectoryState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n1#2:274\n*E\n"})
    public static abstract class a extends c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@dza File file) {
            super(file);
            t08.checkNotNullParameter(file, "rootDir");
        }
    }

    public final class b extends e2<File> {

        @dza
        public final ArrayDeque<c> c;

        public final class a extends a {
            public boolean b;

            @k1b
            public File[] c;
            public int d;
            public boolean e;
            public final /* synthetic */ b f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@dza b bVar, File file) {
                super(file);
                t08.checkNotNullParameter(file, "rootDir");
                this.f = bVar;
            }

            @Override // oi5.c
            @k1b
            public File step() {
                if (!this.e && this.c == null) {
                    gm6 gm6Var = oi5.this.c;
                    if (gm6Var != null && !((Boolean) gm6Var.invoke(getRoot())).booleanValue()) {
                        return null;
                    }
                    File[] fileArrListFiles = getRoot().listFiles();
                    this.c = fileArrListFiles;
                    if (fileArrListFiles == null) {
                        wm6 wm6Var = oi5.this.e;
                        if (wm6Var != null) {
                            wm6Var.invoke(getRoot(), new d6(getRoot(), null, "Cannot list files in a directory", 2, null));
                        }
                        this.e = true;
                    }
                }
                File[] fileArr = this.c;
                if (fileArr != null) {
                    int i = this.d;
                    t08.checkNotNull(fileArr);
                    if (i < fileArr.length) {
                        File[] fileArr2 = this.c;
                        t08.checkNotNull(fileArr2);
                        int i2 = this.d;
                        this.d = i2 + 1;
                        return fileArr2[i2];
                    }
                }
                if (!this.b) {
                    this.b = true;
                    return getRoot();
                }
                gm6 gm6Var2 = oi5.this.d;
                if (gm6Var2 != null) {
                    gm6Var2.invoke(getRoot());
                }
                return null;
            }
        }

        /* JADX INFO: renamed from: oi5$b$b, reason: collision with other inner class name */
        @p9f({"SMAP\nFileTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileTreeWalk.kt\nkotlin/io/FileTreeWalk$FileTreeWalkIterator$SingleFileState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n1#2:274\n*E\n"})
        public final class C0580b extends c {
            public boolean b;
            public final /* synthetic */ b c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0580b(@dza b bVar, File file) {
                super(file);
                t08.checkNotNullParameter(file, "rootFile");
                this.c = bVar;
            }

            @Override // oi5.c
            @k1b
            public File step() {
                if (this.b) {
                    return null;
                }
                this.b = true;
                return getRoot();
            }
        }

        public final class c extends a {
            public boolean b;

            @k1b
            public File[] c;
            public int d;
            public final /* synthetic */ b e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@dza b bVar, File file) {
                super(file);
                t08.checkNotNullParameter(file, "rootDir");
                this.e = bVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
            
                if (r0.length == 0) goto L31;
             */
            @Override // oi5.c
            @defpackage.k1b
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public java.io.File step() {
                /*
                    r10 = this;
                    boolean r0 = r10.b
                    r1 = 0
                    if (r0 != 0) goto L28
                    oi5$b r0 = r10.e
                    oi5 r0 = defpackage.oi5.this
                    gm6 r0 = defpackage.oi5.access$getOnEnter$p(r0)
                    if (r0 == 0) goto L20
                    java.io.File r2 = r10.getRoot()
                    java.lang.Object r0 = r0.invoke(r2)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 != 0) goto L20
                    return r1
                L20:
                    r0 = 1
                    r10.b = r0
                    java.io.File r0 = r10.getRoot()
                    return r0
                L28:
                    java.io.File[] r0 = r10.c
                    if (r0 == 0) goto L47
                    int r2 = r10.d
                    defpackage.t08.checkNotNull(r0)
                    int r0 = r0.length
                    if (r2 >= r0) goto L35
                    goto L47
                L35:
                    oi5$b r0 = r10.e
                    oi5 r0 = defpackage.oi5.this
                    gm6 r0 = defpackage.oi5.access$getOnLeave$p(r0)
                    if (r0 == 0) goto L46
                    java.io.File r2 = r10.getRoot()
                    r0.invoke(r2)
                L46:
                    return r1
                L47:
                    java.io.File[] r0 = r10.c
                    if (r0 != 0) goto L93
                    java.io.File r0 = r10.getRoot()
                    java.io.File[] r0 = r0.listFiles()
                    r10.c = r0
                    if (r0 != 0) goto L77
                    oi5$b r0 = r10.e
                    oi5 r0 = defpackage.oi5.this
                    wm6 r0 = defpackage.oi5.access$getOnFail$p(r0)
                    if (r0 == 0) goto L77
                    java.io.File r2 = r10.getRoot()
                    d6 r9 = new d6
                    java.io.File r4 = r10.getRoot()
                    r7 = 2
                    r8 = 0
                    r5 = 0
                    java.lang.String r6 = "Cannot list files in a directory"
                    r3 = r9
                    r3.<init>(r4, r5, r6, r7, r8)
                    r0.invoke(r2, r9)
                L77:
                    java.io.File[] r0 = r10.c
                    if (r0 == 0) goto L81
                    defpackage.t08.checkNotNull(r0)
                    int r0 = r0.length
                    if (r0 != 0) goto L93
                L81:
                    oi5$b r0 = r10.e
                    oi5 r0 = defpackage.oi5.this
                    gm6 r0 = defpackage.oi5.access$getOnLeave$p(r0)
                    if (r0 == 0) goto L92
                    java.io.File r2 = r10.getRoot()
                    r0.invoke(r2)
                L92:
                    return r1
                L93:
                    java.io.File[] r0 = r10.c
                    defpackage.t08.checkNotNull(r0)
                    int r1 = r10.d
                    int r2 = r1 + 1
                    r10.d = r2
                    r0 = r0[r1]
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: oi5.b.c.step():java.io.File");
            }
        }

        public /* synthetic */ class d {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[dj5.values().length];
                try {
                    iArr[dj5.TOP_DOWN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[dj5.BOTTOM_UP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        public b() {
            ArrayDeque<c> arrayDeque = new ArrayDeque<>();
            this.c = arrayDeque;
            if (oi5.this.a.isDirectory()) {
                arrayDeque.push(directoryState(oi5.this.a));
            } else if (oi5.this.a.isFile()) {
                arrayDeque.push(new C0580b(this, oi5.this.a));
            } else {
                b();
            }
        }

        private final a directoryState(File file) {
            int i = d.a[oi5.this.b.ordinal()];
            if (i == 1) {
                return new c(this, file);
            }
            if (i == 2) {
                return new a(this, file);
            }
            throw new ixa();
        }

        private final File gotoNext() {
            while (true) {
                c cVarPeek = this.c.peek();
                if (cVarPeek == null) {
                    return null;
                }
                File fileStep = cVarPeek.step();
                if (fileStep == null) {
                    this.c.pop();
                } else {
                    if (t08.areEqual(fileStep, cVarPeek.getRoot()) || !fileStep.isDirectory() || this.c.size() >= oi5.this.f) {
                        return fileStep;
                    }
                    this.c.push(directoryState(fileStep));
                }
            }
        }

        @Override // defpackage.e2
        public void a() {
            File fileGotoNext = gotoNext();
            if (fileGotoNext != null) {
                c(fileGotoNext);
            } else {
                b();
            }
        }
    }

    public static abstract class c {

        @dza
        public final File a;

        public c(@dza File file) {
            t08.checkNotNullParameter(file, "root");
            this.a = file;
        }

        @dza
        public final File getRoot() {
            return this.a;
        }

        @k1b
        public abstract File step();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private oi5(File file, dj5 dj5Var, gm6<? super File, Boolean> gm6Var, gm6<? super File, u1h> gm6Var2, wm6<? super File, ? super IOException, u1h> wm6Var, int i) {
        this.a = file;
        this.b = dj5Var;
        this.c = gm6Var;
        this.d = gm6Var2;
        this.e = wm6Var;
        this.f = i;
    }

    @Override // defpackage.yfe
    @dza
    public Iterator<File> iterator() {
        return new b();
    }

    @dza
    public final oi5 maxDepth(int i) {
        if (i > 0) {
            return new oi5(this.a, this.b, this.c, this.d, this.e, i);
        }
        throw new IllegalArgumentException("depth must be positive, but was " + i + jo7.c);
    }

    @dza
    public final oi5 onEnter(@dza gm6<? super File, Boolean> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "function");
        return new oi5(this.a, this.b, gm6Var, this.d, this.e, this.f);
    }

    @dza
    public final oi5 onFail(@dza wm6<? super File, ? super IOException, u1h> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "function");
        return new oi5(this.a, this.b, this.c, this.d, wm6Var, this.f);
    }

    @dza
    public final oi5 onLeave(@dza gm6<? super File, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "function");
        return new oi5(this.a, this.b, this.c, gm6Var, this.e, this.f);
    }

    public /* synthetic */ oi5(File file, dj5 dj5Var, gm6 gm6Var, gm6 gm6Var2, wm6 wm6Var, int i, int i2, oo3 oo3Var) {
        this(file, (i2 & 2) != 0 ? dj5.TOP_DOWN : dj5Var, gm6Var, gm6Var2, wm6Var, (i2 & 32) != 0 ? Integer.MAX_VALUE : i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public oi5(@dza File file, @dza dj5 dj5Var) {
        this(file, dj5Var, null, null, null, 0, 32, null);
        t08.checkNotNullParameter(file, "start");
        t08.checkNotNullParameter(dj5Var, "direction");
    }

    public /* synthetic */ oi5(File file, dj5 dj5Var, int i, oo3 oo3Var) {
        this(file, (i & 2) != 0 ? dj5.TOP_DOWN : dj5Var);
    }
}
