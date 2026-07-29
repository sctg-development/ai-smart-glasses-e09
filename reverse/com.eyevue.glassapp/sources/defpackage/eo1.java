package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public abstract class eo1 implements Runnable {
    public final fpb a = new fpb();

    public class a extends eo1 {
        public final /* synthetic */ cxh b;
        public final /* synthetic */ UUID c;

        public a(final cxh val$workManagerImpl, final UUID val$id) {
            this.b = val$workManagerImpl;
            this.c = val$id;
        }

        @Override // defpackage.eo1
        @ayh
        public void c() {
            WorkDatabase workDatabase = this.b.getWorkDatabase();
            workDatabase.beginTransaction();
            try {
                a(this.b, this.c.toString());
                workDatabase.setTransactionSuccessful();
                workDatabase.endTransaction();
                b(this.b);
            } catch (Throwable th) {
                workDatabase.endTransaction();
                throw th;
            }
        }
    }

    public class b extends eo1 {
        public final /* synthetic */ cxh b;
        public final /* synthetic */ String c;

        public b(final cxh val$workManagerImpl, final String val$tag) {
            this.b = val$workManagerImpl;
            this.c = val$tag;
        }

        @Override // defpackage.eo1
        @ayh
        public void c() {
            WorkDatabase workDatabase = this.b.getWorkDatabase();
            workDatabase.beginTransaction();
            try {
                Iterator<String> it = workDatabase.workSpecDao().getUnfinishedWorkWithTag(this.c).iterator();
                while (it.hasNext()) {
                    a(this.b, it.next());
                }
                workDatabase.setTransactionSuccessful();
                workDatabase.endTransaction();
                b(this.b);
            } catch (Throwable th) {
                workDatabase.endTransaction();
                throw th;
            }
        }
    }

    public class c extends eo1 {
        public final /* synthetic */ cxh b;
        public final /* synthetic */ String c;
        public final /* synthetic */ boolean d;

        public c(final cxh val$workManagerImpl, final String val$name, final boolean val$allowReschedule) {
            this.b = val$workManagerImpl;
            this.c = val$name;
            this.d = val$allowReschedule;
        }

        @Override // defpackage.eo1
        @ayh
        public void c() {
            WorkDatabase workDatabase = this.b.getWorkDatabase();
            workDatabase.beginTransaction();
            try {
                Iterator<String> it = workDatabase.workSpecDao().getUnfinishedWorkWithName(this.c).iterator();
                while (it.hasNext()) {
                    a(this.b, it.next());
                }
                workDatabase.setTransactionSuccessful();
                workDatabase.endTransaction();
                if (this.d) {
                    b(this.b);
                }
            } catch (Throwable th) {
                workDatabase.endTransaction();
                throw th;
            }
        }
    }

    public class d extends eo1 {
        public final /* synthetic */ cxh b;

        public d(final cxh val$workManagerImpl) {
            this.b = val$workManagerImpl;
        }

        @Override // defpackage.eo1
        @ayh
        public void c() {
            WorkDatabase workDatabase = this.b.getWorkDatabase();
            workDatabase.beginTransaction();
            try {
                Iterator<String> it = workDatabase.workSpecDao().getAllUnfinishedWork().iterator();
                while (it.hasNext()) {
                    a(this.b, it.next());
                }
                new irc(this.b.getWorkDatabase()).setLastCancelAllTimeMillis(System.currentTimeMillis());
                workDatabase.setTransactionSuccessful();
            } finally {
                workDatabase.endTransaction();
            }
        }
    }

    public static eo1 forAll(@kya final cxh workManagerImpl) {
        return new d(workManagerImpl);
    }

    public static eo1 forId(@kya final UUID id, @kya final cxh workManagerImpl) {
        return new a(workManagerImpl, id);
    }

    public static eo1 forName(@kya final String name, @kya final cxh workManagerImpl, final boolean allowReschedule) {
        return new c(workManagerImpl, name, allowReschedule);
    }

    public static eo1 forTag(@kya final String tag, @kya final cxh workManagerImpl) {
        return new b(workManagerImpl, tag);
    }

    private void iterativelyCancelWorkAndDependents(WorkDatabase workDatabase, String workSpecId) {
        sxh sxhVarWorkSpecDao = workDatabase.workSpecDao();
        lz3 lz3VarDependencyDao = workDatabase.dependencyDao();
        LinkedList linkedList = new LinkedList();
        linkedList.add(workSpecId);
        while (!linkedList.isEmpty()) {
            String str = (String) linkedList.remove();
            wwh.a state = sxhVarWorkSpecDao.getState(str);
            if (state != wwh.a.SUCCEEDED && state != wwh.a.FAILED) {
                sxhVarWorkSpecDao.setState(wwh.a.CANCELLED, str);
            }
            linkedList.addAll(lz3VarDependencyDao.getDependentWorkIds(str));
        }
    }

    public void a(cxh workManagerImpl, String workSpecId) {
        iterativelyCancelWorkAndDependents(workManagerImpl.getWorkDatabase(), workSpecId);
        workManagerImpl.getProcessor().stopAndCancelWork(workSpecId);
        Iterator<a6e> it = workManagerImpl.getSchedulers().iterator();
        while (it.hasNext()) {
            it.next().cancel(workSpecId);
        }
    }

    public void b(cxh workManagerImpl) {
        w6e.schedule(workManagerImpl.getConfiguration(), workManagerImpl.getWorkDatabase(), workManagerImpl.getSchedulers());
    }

    public abstract void c();

    public zob getOperation() {
        return this.a;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            c();
            this.a.setState(zob.a);
        } catch (Throwable th) {
            this.a.setState(new zob.b.a(th));
        }
    }
}
