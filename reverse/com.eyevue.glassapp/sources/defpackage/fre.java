package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public abstract class fre {

    @dza
    private final lsd database;

    @dza
    private final AtomicBoolean lock;

    @dza
    private final kk8 stmt$delegate;

    public static final class a extends ah8 implements dm6<grf> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final grf invoke() {
            return fre.this.createNewStatement();
        }
    }

    public fre(@dza lsd lsdVar) {
        t08.checkNotNullParameter(lsdVar, "database");
        this.database = lsdVar;
        this.lock = new AtomicBoolean(false);
        this.stmt$delegate = mm8.lazy(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final grf createNewStatement() {
        return this.database.compileStatement(createQuery());
    }

    private final grf getStmt() {
        return (grf) this.stmt$delegate.getValue();
    }

    @dza
    public grf acquire() {
        assertNotMainThread();
        return getStmt(this.lock.compareAndSet(false, true));
    }

    public void assertNotMainThread() {
        this.database.assertNotMainThread();
    }

    @dza
    public abstract String createQuery();

    public void release(@dza grf grfVar) {
        t08.checkNotNullParameter(grfVar, "statement");
        if (grfVar == getStmt()) {
            this.lock.set(false);
        }
    }

    private final grf getStmt(boolean z) {
        return z ? getStmt() : createNewStatement();
    }
}
