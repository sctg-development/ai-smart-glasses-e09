package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class o43 implements Thread.UncaughtExceptionHandler {
    public final a a;
    public final poe b;
    public final Thread.UncaughtExceptionHandler c;
    public final l33 d;
    public final AtomicBoolean e = new AtomicBoolean(false);

    public interface a {
        void onUncaughtException(poe poeVar, Thread thread, Throwable th);
    }

    public o43(a aVar, poe poeVar, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, l33 l33Var) {
        this.a = aVar;
        this.b = poeVar;
        this.c = uncaughtExceptionHandler;
        this.d = l33Var;
    }

    private boolean shouldRecordUncaughtException(Thread thread, Throwable th) {
        if (thread == null) {
            w59.getLogger().e("Crashlytics will not record uncaught exception; null thread");
            return false;
        }
        if (th == null) {
            w59.getLogger().e("Crashlytics will not record uncaught exception; null throwable");
            return false;
        }
        if (!this.d.hasCrashDataForCurrentSession()) {
            return true;
        }
        w59.getLogger().d("Crashlytics will not record uncaught exception; native crash exists for session.");
        return false;
    }

    public boolean a() {
        return this.e.get();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
    	at jadx.core.utils.Pair.hashCode(Pair.java:35)
    	at java.base/java.util.HashMap.hash(HashMap.java:338)
    	at java.base/java.util.HashMap.getNode(HashMap.java:577)
    	at java.base/java.util.HashMap.containsKey(HashMap.java:603)
    	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
     */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        this.e.set(true);
        try {
            try {
                if (shouldRecordUncaughtException(thread, th)) {
                    this.a.onUncaughtException(this.b, thread, th);
                } else {
                    w59.getLogger().d("Uncaught exception will not be recorded by Crashlytics.");
                }
                if (this.c != null) {
                    w59.getLogger().d("Completed exception processing. Invoking default exception handler.");
                    this.c.uncaughtException(thread, th);
                } else {
                    w59.getLogger().d("Completed exception processing, but no default exception handler.");
                    System.exit(1);
                }
            } catch (Exception e) {
                w59.getLogger().e("An error occurred in the uncaught exception handler", e);
                if (this.c == null) {
                    w59.getLogger().d("Completed exception processing, but no default exception handler.");
                    System.exit(1);
                }
            }
            this.e.set(false);
        } catch (Throwable th2) {
            if (this.c != null) {
                w59.getLogger().d("Completed exception processing. Invoking default exception handler.");
                this.c.uncaughtException(thread, th);
            } else {
                w59.getLogger().d("Completed exception processing, but no default exception handler.");
                System.exit(1);
            }
            this.e.set(false);
            throw th2;
        }
    }
}
