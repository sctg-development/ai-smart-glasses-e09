package defpackage;

import android.content.Context;
import androidx.work.b;
import androidx.work.impl.WorkDatabase;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class kxh implements uwc {
    public static final String c = u59.tagWithPrefix("WorkProgressUpdater");
    public final WorkDatabase a;
    public final pyf b;

    public class a implements Runnable {
        public final /* synthetic */ UUID a;
        public final /* synthetic */ b b;
        public final /* synthetic */ yne c;

        public a(final UUID val$id, final b val$data, final yne val$future) {
            this.a = val$id;
            this.b = val$data;
            this.c = val$future;
        }

        @Override // java.lang.Runnable
        public void run() {
            String string = this.a.toString();
            u59 u59Var = u59.get();
            String str = kxh.c;
            u59Var.debug(str, String.format("Updating progress for %s (%s)", this.a, this.b), new Throwable[0]);
            kxh.this.a.beginTransaction();
            try {
                rxh workSpec = kxh.this.a.workSpecDao().getWorkSpec(string);
                if (workSpec == null) {
                    throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                }
                if (workSpec.b == wwh.a.RUNNING) {
                    kxh.this.a.workProgressDao().insert(new hxh(string, this.b));
                } else {
                    u59.get().warning(str, String.format("Ignoring setProgressAsync(...). WorkSpec (%s) is not in a RUNNING state.", string), new Throwable[0]);
                }
                this.c.set(null);
                kxh.this.a.setTransactionSuccessful();
            } catch (Throwable th) {
                try {
                    u59.get().error(kxh.c, "Error updating Worker progress", th);
                    this.c.setException(th);
                } finally {
                    kxh.this.a.endTransaction();
                }
            }
        }
    }

    public kxh(@kya WorkDatabase workDatabase, @kya pyf taskExecutor) {
        this.a = workDatabase;
        this.b = taskExecutor;
    }

    @Override // defpackage.uwc
    @kya
    public lx8<Void> updateProgress(@kya final Context context, @kya final UUID id, @kya final b data) {
        yne yneVarCreate = yne.create();
        this.b.executeOnBackgroundThread(new a(id, data, yneVarCreate));
        return yneVarCreate;
    }
}
