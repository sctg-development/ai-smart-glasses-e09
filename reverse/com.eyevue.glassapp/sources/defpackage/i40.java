package defpackage;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class i40 implements nw3 {
    public final cca.b a;
    public final j40 b;
    public final cca c;

    public class a implements Runnable {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (i40.this.c.isClosed()) {
                return;
            }
            try {
                i40.this.c.request(this.a);
            } catch (Throwable th) {
                i40.this.b.deframeFailed(th);
                i40.this.c.close();
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ z8d a;

        public b(z8d z8dVar) {
            this.a = z8dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                i40.this.c.deframe(this.a);
            } catch (Throwable th) {
                i40.this.b.deframeFailed(th);
                i40.this.c.close();
            }
        }
    }

    public class c implements Closeable {
        public final /* synthetic */ z8d a;

        public c(z8d z8dVar) {
            this.a = z8dVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.a.close();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i40.this.c.closeWhenComplete();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i40.this.c.close();
        }
    }

    public class f extends g implements Closeable {
        public final Closeable d;

        public f(Runnable runnable, Closeable closeable) {
            super(i40.this, runnable, null);
            this.d = closeable;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.d.close();
        }
    }

    public class g implements pif.a {
        public final Runnable a;
        public boolean b;

        public /* synthetic */ g(i40 i40Var, Runnable runnable, a aVar) {
            this(runnable);
        }

        private void initialize() {
            if (this.b) {
                return;
            }
            this.a.run();
            this.b = true;
        }

        @Override // pif.a
        @i1b
        public InputStream next() {
            initialize();
            return i40.this.b.messageReadQueuePoll();
        }

        private g(Runnable runnable) {
            this.b = false;
            this.a = runnable;
        }
    }

    public interface h extends j40.d {
    }

    public i40(cca.b bVar, h hVar, cca ccaVar) {
        vcf vcfVar = new vcf((cca.b) bqc.checkNotNull(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER));
        this.a = vcfVar;
        j40 j40Var = new j40(vcfVar, hVar);
        this.b = j40Var;
        ccaVar.b(j40Var);
        this.c = ccaVar;
    }

    @nkh
    public cca.b c() {
        return this.b;
    }

    @Override // defpackage.nw3, java.lang.AutoCloseable
    public void close() {
        this.c.c();
        this.a.messagesAvailable(new g(this, new e(), null));
    }

    @Override // defpackage.nw3
    public void closeWhenComplete() {
        this.a.messagesAvailable(new g(this, new d(), null));
    }

    @Override // defpackage.nw3
    public void deframe(z8d z8dVar) {
        this.a.messagesAvailable(new f(new b(z8dVar), new c(z8dVar)));
    }

    @Override // defpackage.nw3
    public void request(int i) {
        this.a.messagesAvailable(new g(this, new a(i), null));
    }

    @Override // defpackage.nw3
    public void setDecompressor(fk3 fk3Var) {
        this.c.setDecompressor(fk3Var);
    }

    @Override // defpackage.nw3
    public void setFullStreamDecompressor(j17 j17Var) {
        this.c.setFullStreamDecompressor(j17Var);
    }

    @Override // defpackage.nw3
    public void setMaxInboundMessageSize(int i) {
        this.c.setMaxInboundMessageSize(i);
    }
}
