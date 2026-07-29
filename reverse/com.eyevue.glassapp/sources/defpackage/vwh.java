package defpackage;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class vwh implements me6 {
    public static final String d = u59.tagWithPrefix("WMFgUpdater");
    public final pyf a;
    public final le6 b;
    public final sxh c;

    public class a implements Runnable {
        public final /* synthetic */ yne a;
        public final /* synthetic */ UUID b;
        public final /* synthetic */ ke6 c;
        public final /* synthetic */ Context d;

        public a(final yne val$future, final UUID val$id, final ke6 val$foregroundInfo, final Context val$context) {
            this.a = val$future;
            this.b = val$id;
            this.c = val$foregroundInfo;
            this.d = val$context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!this.a.isCancelled()) {
                    String string = this.b.toString();
                    wwh.a state = vwh.this.c.getState(string);
                    if (state == null || state.isFinished()) {
                        throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    vwh.this.b.startForeground(string, this.c);
                    this.d.startService(androidx.work.impl.foreground.a.createNotifyIntent(this.d, string, this.c));
                }
                this.a.set(null);
            } catch (Throwable th) {
                this.a.setException(th);
            }
        }
    }

    public vwh(@kya WorkDatabase workDatabase, @kya le6 foregroundProcessor, @kya pyf taskExecutor) {
        this.b = foregroundProcessor;
        this.a = taskExecutor;
        this.c = workDatabase.workSpecDao();
    }

    @Override // defpackage.me6
    @kya
    public lx8<Void> setForegroundAsync(@kya final Context context, @kya final UUID id, @kya final ke6 foregroundInfo) {
        yne yneVarCreate = yne.create();
        this.a.executeOnBackgroundThread(new a(yneVarCreate, id, foregroundInfo, context));
        return yneVarCreate;
    }
}
