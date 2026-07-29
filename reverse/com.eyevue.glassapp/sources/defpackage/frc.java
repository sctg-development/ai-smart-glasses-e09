package defpackage;

import java.io.File;
import java.util.List;
import okio.Path;

/* JADX INFO: loaded from: classes3.dex */
public final class frc {

    @dza
    public static final frc a = new frc();

    public static final class a extends ah8 implements dm6<File> {
        public final /* synthetic */ dm6<File> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(dm6<? extends File> dm6Var) {
            super(0);
            this.a = dm6Var;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final File invoke() {
            File fileInvoke = this.a.invoke();
            if (t08.areEqual(nj5.getExtension(fileInvoke), "preferences_pb")) {
                File absoluteFile = fileInvoke.getAbsoluteFile();
                t08.checkNotNullExpressionValue(absoluteFile, "file.absoluteFile");
                return absoluteFile;
            }
            throw new IllegalStateException(("File extension for file: " + fileInvoke + " does not match required extension for Preferences file: preferences_pb").toString());
        }
    }

    public static final class b extends ah8 implements dm6<File> {
        public final /* synthetic */ dm6<Path> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(dm6<Path> dm6Var) {
            super(0);
            this.a = dm6Var;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final File invoke() {
            return this.a.invoke().toFile();
        }
    }

    private frc() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ sg3 create$default(frc frcVar, xhf xhfVar, akd akdVar, List list, r13 r13Var, int i, Object obj) {
        if ((i & 2) != 0) {
            akdVar = null;
        }
        if ((i & 4) != 0) {
            list = t82.emptyList();
        }
        if ((i & 8) != 0) {
            r13Var = s13.CoroutineScope(je.ioDispatcher().plus(pqf.m3872SupervisorJob$default((s68) null, 1, (Object) null)));
        }
        return frcVar.create((xhf<jrc>) xhfVar, (akd<jrc>) akdVar, (List<? extends yf3<jrc>>) list, r13Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ sg3 createWithPath$default(frc frcVar, akd akdVar, List list, r13 r13Var, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            akdVar = null;
        }
        if ((i & 2) != 0) {
            list = t82.emptyList();
        }
        if ((i & 4) != 0) {
            r13Var = s13.CoroutineScope(je.ioDispatcher().plus(pqf.m3872SupervisorJob$default((s68) null, 1, (Object) null)));
        }
        return frcVar.createWithPath(akdVar, list, r13Var, dm6Var);
    }

    @gb8
    @dza
    public final sg3<jrc> create(@dza dm6<? extends File> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "produceFile");
        return create$default(this, (akd) null, (List) null, (r13) null, dm6Var, 7, (Object) null);
    }

    @gb8
    @dza
    public final sg3<jrc> createWithPath(@dza dm6<Path> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "produceFile");
        return createWithPath$default(this, null, null, null, dm6Var, 7, null);
    }

    @gb8
    @dza
    public final sg3<jrc> create(@k1b akd<jrc> akdVar, @dza dm6<? extends File> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "produceFile");
        return create$default(this, akdVar, (List) null, (r13) null, dm6Var, 6, (Object) null);
    }

    @gb8
    @dza
    public final sg3<jrc> createWithPath(@k1b akd<jrc> akdVar, @dza dm6<Path> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "produceFile");
        return createWithPath$default(this, akdVar, null, null, dm6Var, 6, null);
    }

    @gb8
    @dza
    public final sg3<jrc> create(@k1b akd<jrc> akdVar, @dza List<? extends yf3<jrc>> list, @dza dm6<? extends File> dm6Var) {
        t08.checkNotNullParameter(list, "migrations");
        t08.checkNotNullParameter(dm6Var, "produceFile");
        return create$default(this, akdVar, list, (r13) null, dm6Var, 4, (Object) null);
    }

    @gb8
    @dza
    public final sg3<jrc> createWithPath(@k1b akd<jrc> akdVar, @dza List<? extends yf3<jrc>> list, @dza dm6<Path> dm6Var) {
        t08.checkNotNullParameter(list, "migrations");
        t08.checkNotNullParameter(dm6Var, "produceFile");
        return createWithPath$default(this, akdVar, list, null, dm6Var, 4, null);
    }

    @gb8
    @dza
    public final sg3<jrc> create(@dza xhf<jrc> xhfVar) {
        t08.checkNotNullParameter(xhfVar, "storage");
        return create$default(this, xhfVar, (akd) null, (List) null, (r13) null, 14, (Object) null);
    }

    @gb8
    @dza
    public final sg3<jrc> createWithPath(@k1b akd<jrc> akdVar, @dza List<? extends yf3<jrc>> list, @dza r13 r13Var, @dza dm6<Path> dm6Var) {
        t08.checkNotNullParameter(list, "migrations");
        t08.checkNotNullParameter(r13Var, "scope");
        t08.checkNotNullParameter(dm6Var, "produceFile");
        return create(akdVar, list, r13Var, new b(dm6Var));
    }

    @gb8
    @dza
    public final sg3<jrc> create(@dza xhf<jrc> xhfVar, @k1b akd<jrc> akdVar) {
        t08.checkNotNullParameter(xhfVar, "storage");
        return create$default(this, xhfVar, akdVar, (List) null, (r13) null, 12, (Object) null);
    }

    @gb8
    @dza
    public final sg3<jrc> create(@dza xhf<jrc> xhfVar, @k1b akd<jrc> akdVar, @dza List<? extends yf3<jrc>> list) {
        t08.checkNotNullParameter(xhfVar, "storage");
        t08.checkNotNullParameter(list, "migrations");
        return create$default(this, xhfVar, akdVar, list, (r13) null, 8, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ sg3 create$default(frc frcVar, akd akdVar, List list, r13 r13Var, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            akdVar = null;
        }
        if ((i & 2) != 0) {
            list = t82.emptyList();
        }
        if ((i & 4) != 0) {
            r13Var = s13.CoroutineScope(g84.getIO().plus(pqf.m3872SupervisorJob$default((s68) null, 1, (Object) null)));
        }
        return frcVar.create((akd<jrc>) akdVar, (List<? extends yf3<jrc>>) list, r13Var, (dm6<? extends File>) dm6Var);
    }

    @gb8
    @dza
    public final sg3<jrc> create(@k1b akd<jrc> akdVar, @dza List<? extends yf3<jrc>> list, @dza r13 r13Var, @dza dm6<? extends File> dm6Var) {
        t08.checkNotNullParameter(list, "migrations");
        t08.checkNotNullParameter(r13Var, "scope");
        t08.checkNotNullParameter(dm6Var, "produceFile");
        return new drc(create(new ji5(mrc.a, null, new a(dm6Var), 2, null), akdVar, list, r13Var));
    }

    @gb8
    @dza
    public final sg3<jrc> create(@dza xhf<jrc> xhfVar, @k1b akd<jrc> akdVar, @dza List<? extends yf3<jrc>> list, @dza r13 r13Var) {
        t08.checkNotNullParameter(xhfVar, "storage");
        t08.checkNotNullParameter(list, "migrations");
        t08.checkNotNullParameter(r13Var, "scope");
        return new drc(vg3.a.create(xhfVar, akdVar, list, r13Var));
    }
}
