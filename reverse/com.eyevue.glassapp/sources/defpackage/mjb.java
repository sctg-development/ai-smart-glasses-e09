package defpackage;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.SocketAddress;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ServerSocketFactory;

/* JADX INFO: loaded from: classes6.dex */
public final class mjb implements vy7 {
    public static final Logger n = Logger.getLogger(mjb.class.getName());
    public final SocketAddress a;
    public final ServerSocketFactory b;
    public final m3b<Executor> c;
    public final m3b<ScheduledExecutorService> d;
    public final yjb.b e;
    public final kx7 f;
    public ServerSocket g;
    public SocketAddress h;
    public ey7<kx7.l> i;
    public Executor j;
    public ScheduledExecutorService k;
    public nke l;
    public boolean m;

    public static final class a implements ey7<kx7.l> {
        public final jy7 a;
        public final ServerSocket b;

        public a(ServerSocket serverSocket) {
            this.b = serverSocket;
            this.a = jy7.allocate((Class<?>) a.class, String.valueOf(serverSocket.getLocalSocketAddress()));
        }

        @Override // defpackage.hz7
        public jy7 getLogId() {
            return this.a;
        }

        @Override // defpackage.ey7
        public lx8<kx7.l> getStats() {
            return np6.immediateFuture(new kx7.l(null, this.b.getLocalSocketAddress(), null, new kx7.k.a().build(), null));
        }

        public String toString() {
            return tia.toStringHelper(this).add("logId", this.a.getId()).add("socket", this.b).toString();
        }
    }

    public mjb(ojb ojbVar, List<? extends xke.a> list, kx7 kx7Var) {
        this.a = (SocketAddress) bqc.checkNotNull(ojbVar.b, "listenAddress");
        this.b = (ServerSocketFactory) bqc.checkNotNull(ojbVar.g, "socketFactory");
        this.c = (m3b) bqc.checkNotNull(ojbVar.e, "transportExecutorPool");
        this.d = (m3b) bqc.checkNotNull(ojbVar.f, "scheduledExecutorServicePool");
        this.e = new yjb.b(ojbVar, list);
        this.f = (kx7) bqc.checkNotNull(kx7Var, "channelz");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void acceptConnections() {
        while (true) {
            try {
                try {
                    yjb yjbVar = new yjb(this.e, this.g.accept());
                    yjbVar.start(this.l.transportCreated(yjbVar));
                } catch (IOException e) {
                    if (!this.m) {
                        throw e;
                    }
                    this.l.serverShutdown();
                    return;
                }
            } catch (Throwable th) {
                n.log(Level.SEVERE, "Accept loop failed", th);
                this.l.serverShutdown();
                return;
            }
        }
    }

    @Override // defpackage.vy7
    public SocketAddress getListenSocketAddress() {
        return this.h;
    }

    @Override // defpackage.vy7
    public List<? extends SocketAddress> getListenSocketAddresses() {
        return Collections.singletonList(getListenSocketAddress());
    }

    @Override // defpackage.vy7
    public ey7<kx7.l> getListenSocketStats() {
        return this.i;
    }

    @Override // defpackage.vy7
    public List<ey7<kx7.l>> getListenSocketStatsList() {
        return Collections.singletonList(getListenSocketStats());
    }

    @Override // defpackage.vy7
    public void shutdown() {
        if (this.m) {
            return;
        }
        this.m = true;
        if (this.g == null) {
            return;
        }
        this.f.removeListenSocket(this.i);
        try {
            this.g.close();
        } catch (IOException unused) {
            n.log(Level.WARNING, "Failed closing server socket", this.g);
        }
        this.j = this.c.returnObject(this.j);
        this.k = this.d.returnObject(this.k);
    }

    @Override // defpackage.vy7
    public void start(nke nkeVar) throws IOException {
        this.l = (nke) bqc.checkNotNull(nkeVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        ServerSocket serverSocketCreateServerSocket = this.b.createServerSocket();
        try {
            serverSocketCreateServerSocket.bind(this.a);
            this.g = serverSocketCreateServerSocket;
            this.h = serverSocketCreateServerSocket.getLocalSocketAddress();
            this.i = new a(serverSocketCreateServerSocket);
            this.j = this.c.getObject();
            this.k = this.d.getObject();
            this.f.addListenSocket(this.i);
            this.j.execute(new Runnable() { // from class: ljb
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.acceptConnections();
                }
            });
        } catch (IOException e) {
            serverSocketCreateServerSocket.close();
            throw e;
        }
    }
}
