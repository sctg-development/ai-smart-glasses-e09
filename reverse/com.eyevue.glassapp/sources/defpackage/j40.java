package defpackage;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes6.dex */
public final class j40 implements cca.b {
    public final d a;
    public final cca.b b;
    public final Queue<InputStream> c = new ArrayDeque();

    public class a implements Runnable {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            j40.this.b.bytesRead(this.a);
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ boolean a;

        public b(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            j40.this.b.deframerClosed(this.a);
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ Throwable a;

        public c(Throwable th) {
            this.a = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            j40.this.b.deframeFailed(this.a);
        }
    }

    public interface d {
        void runOnTransportThread(Runnable runnable);
    }

    public j40(cca.b bVar, d dVar) {
        this.b = (cca.b) bqc.checkNotNull(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.a = (d) bqc.checkNotNull(dVar, "transportExecutor");
    }

    @Override // cca.b
    public void bytesRead(int i) {
        this.a.runOnTransportThread(new a(i));
    }

    @Override // cca.b
    public void deframeFailed(Throwable th) {
        this.a.runOnTransportThread(new c(th));
    }

    @Override // cca.b
    public void deframerClosed(boolean z) {
        this.a.runOnTransportThread(new b(z));
    }

    public InputStream messageReadQueuePoll() {
        return this.c.poll();
    }

    @Override // cca.b
    public void messagesAvailable(pif.a aVar) {
        while (true) {
            InputStream next = aVar.next();
            if (next == null) {
                return;
            } else {
                this.c.add(next);
            }
        }
    }
}
