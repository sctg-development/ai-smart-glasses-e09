package defpackage;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.ClosedByInterruptException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
public abstract class pph extends s5 implements Runnable {
    public static final int Y = Runtime.getRuntime().availableProcessors();
    public final AtomicBoolean C;
    public List<a> F;
    public List<nph> H;
    public BlockingQueue<ByteBuffer> L;
    public int M;
    public final AtomicInteger N;
    public qph Q;
    public int X;
    public final b69 a;
    public final Collection<jph> b;
    public final InetSocketAddress c;
    public ServerSocketChannel d;
    public Selector e;
    public List<eg4> f;
    public Thread m;

    public class a extends Thread {
        public static final /* synthetic */ boolean c = false;
        public BlockingQueue<nph> a = new LinkedBlockingQueue();

        /* JADX INFO: renamed from: pph$a$a, reason: collision with other inner class name */
        public class C0601a implements Thread.UncaughtExceptionHandler {
            public final /* synthetic */ pph a;

            public C0601a(pph pphVar) {
                this.a = pphVar;
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                pph.this.a.error("Uncaught exception in thread {}: {}", thread.getName(), th);
            }
        }

        public a() {
            setName("WebSocketWorker-" + getId());
            setUncaughtExceptionHandler(new C0601a(pph.this));
        }

        private void doDecode(nph nphVar, ByteBuffer byteBuffer) throws InterruptedException {
            try {
                try {
                    nphVar.decode(byteBuffer);
                } catch (Exception e) {
                    pph.this.a.error("Error while reading from remote connection", (Throwable) e);
                }
            } finally {
                pph.this.pushBuffer(byteBuffer);
            }
        }

        public void put(nph nphVar) throws InterruptedException {
            this.a.put(nphVar);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            nph nphVarTake;
            RuntimeException e;
            while (true) {
                try {
                    try {
                        nphVarTake = this.a.take();
                        try {
                            doDecode(nphVarTake, nphVarTake.c.poll());
                        } catch (RuntimeException e2) {
                            e = e2;
                            pph.this.handleFatal(nphVarTake, e);
                            return;
                        }
                    } catch (RuntimeException e3) {
                        nphVarTake = null;
                        e = e3;
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }

    public pph() {
        this(new InetSocketAddress(80), Y, null);
    }

    private void doAccept(SelectionKey selectionKey, Iterator<SelectionKey> it) throws InterruptedException, IOException {
        if (!f(selectionKey)) {
            selectionKey.cancel();
            return;
        }
        SocketChannel socketChannelAccept = this.d.accept();
        if (socketChannelAccept == null) {
            return;
        }
        socketChannelAccept.configureBlocking(false);
        Socket socket = socketChannelAccept.socket();
        socket.setTcpNoDelay(isTcpNoDelay());
        socket.setKeepAlive(true);
        nph nphVarCreateWebSocket = this.Q.createWebSocket((kph) this, this.f);
        nphVarCreateWebSocket.setSelectionKey(socketChannelAccept.register(this.e, 1, nphVarCreateWebSocket));
        try {
            nphVarCreateWebSocket.setChannel(this.Q.wrapChannel(socketChannelAccept, nphVarCreateWebSocket.getSelectionKey()));
            it.remove();
            e(nphVarCreateWebSocket);
        } catch (IOException e) {
            if (nphVarCreateWebSocket.getSelectionKey() != null) {
                nphVarCreateWebSocket.getSelectionKey().cancel();
            }
            handleIOException(nphVarCreateWebSocket.getSelectionKey(), null, e);
        }
    }

    private void doAdditionalRead() throws InterruptedException, IOException {
        while (!this.H.isEmpty()) {
            nph nphVarRemove = this.H.remove(0);
            eyh eyhVar = (eyh) nphVarRemove.getChannel();
            ByteBuffer byteBufferTakeBuffer = takeBuffer();
            try {
                if (c8f.readMore(byteBufferTakeBuffer, nphVarRemove, eyhVar)) {
                    this.H.add(nphVarRemove);
                }
                if (byteBufferTakeBuffer.hasRemaining()) {
                    nphVarRemove.c.put(byteBufferTakeBuffer);
                    g(nphVarRemove);
                } else {
                    pushBuffer(byteBufferTakeBuffer);
                }
            } catch (IOException e) {
                pushBuffer(byteBufferTakeBuffer);
                throw e;
            }
        }
    }

    private void doBroadcast(Object obj, Collection<jph> collection) {
        ArrayList<jph> arrayList;
        String str = obj instanceof String ? (String) obj : null;
        ByteBuffer byteBuffer = obj instanceof ByteBuffer ? (ByteBuffer) obj : null;
        if (str == null && byteBuffer == null) {
            return;
        }
        HashMap map = new HashMap();
        synchronized (collection) {
            arrayList = new ArrayList(collection);
        }
        for (jph jphVar : arrayList) {
            if (jphVar != null) {
                eg4 draft = jphVar.getDraft();
                fillFrames(draft, map, str, byteBuffer);
                try {
                    jphVar.sendFrame(map.get(draft));
                } catch (pqh unused) {
                }
            }
        }
    }

    private boolean doEnsureSingleThread() {
        synchronized (this) {
            try {
                if (this.m == null) {
                    this.m = Thread.currentThread();
                    return !this.C.get();
                }
                throw new IllegalStateException(getClass().getName() + " can only be started once.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean doRead(SelectionKey selectionKey, Iterator<SelectionKey> it) throws InterruptedException, jyh {
        nph nphVar = (nph) selectionKey.attachment();
        ByteBuffer byteBufferTakeBuffer = takeBuffer();
        if (nphVar.getChannel() == null) {
            selectionKey.cancel();
            handleIOException(selectionKey, nphVar, new IOException());
            return false;
        }
        try {
            if (!c8f.read(byteBufferTakeBuffer, nphVar, nphVar.getChannel())) {
                pushBuffer(byteBufferTakeBuffer);
                return true;
            }
            if (!byteBufferTakeBuffer.hasRemaining()) {
                pushBuffer(byteBufferTakeBuffer);
                return true;
            }
            nphVar.c.put(byteBufferTakeBuffer);
            g(nphVar);
            it.remove();
            if (!(nphVar.getChannel() instanceof eyh) || !((eyh) nphVar.getChannel()).isNeedRead()) {
                return true;
            }
            this.H.add(nphVar);
            return true;
        } catch (IOException e) {
            pushBuffer(byteBufferTakeBuffer);
            throw new jyh(nphVar, e);
        }
    }

    private void doServerShutdown() {
        stopConnectionLostTimer();
        List<a> list = this.F;
        if (list != null) {
            Iterator<a> it = list.iterator();
            while (it.hasNext()) {
                it.next().interrupt();
            }
        }
        Selector selector = this.e;
        if (selector != null) {
            try {
                selector.close();
            } catch (IOException e) {
                this.a.error("IOException during selector.close", (Throwable) e);
                onError(null, e);
            }
        }
        ServerSocketChannel serverSocketChannel = this.d;
        if (serverSocketChannel != null) {
            try {
                serverSocketChannel.close();
            } catch (IOException e2) {
                this.a.error("IOException during server.close", (Throwable) e2);
                onError(null, e2);
            }
        }
    }

    private boolean doSetupSelectorAndServerThread() {
        this.m.setName("WebSocketSelector-" + this.m.getId());
        try {
            ServerSocketChannel serverSocketChannelOpen = ServerSocketChannel.open();
            this.d = serverSocketChannelOpen;
            serverSocketChannelOpen.configureBlocking(false);
            ServerSocket serverSocketSocket = this.d.socket();
            serverSocketSocket.setReceiveBufferSize(16384);
            serverSocketSocket.setReuseAddress(isReuseAddr());
            serverSocketSocket.bind(this.c, getMaxPendingConnections());
            Selector selectorOpen = Selector.open();
            this.e = selectorOpen;
            ServerSocketChannel serverSocketChannel = this.d;
            serverSocketChannel.register(selectorOpen, serverSocketChannel.validOps());
            startConnectionLostTimer();
            Iterator<a> it = this.F.iterator();
            while (it.hasNext()) {
                it.next().start();
            }
            onStart();
            return true;
        } catch (IOException e) {
            handleFatal(null, e);
            return false;
        }
    }

    private void doWrite(SelectionKey selectionKey) throws jyh {
        nph nphVar = (nph) selectionKey.attachment();
        try {
            if (c8f.batch(nphVar, nphVar.getChannel()) && selectionKey.isValid()) {
                selectionKey.interestOps(1);
            }
        } catch (IOException e) {
            throw new jyh(nphVar, e);
        }
    }

    private void fillFrames(eg4 eg4Var, Map<eg4, List<jj6>> map, String str, ByteBuffer byteBuffer) {
        if (map.containsKey(eg4Var)) {
            return;
        }
        List<jj6> listCreateFrames = str != null ? eg4Var.createFrames(str, false) : null;
        if (byteBuffer != null) {
            listCreateFrames = eg4Var.createFrames(byteBuffer, false);
        }
        if (listCreateFrames != null) {
            map.put(eg4Var, listCreateFrames);
        }
    }

    private Socket getSocket(jph jphVar) {
        return ((SocketChannel) ((nph) jphVar).getSelectionKey().channel()).socket();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleFatal(jph jphVar, Exception exc) {
        this.a.error("Shutdown due to fatal error", (Throwable) exc);
        onError(jphVar, exc);
        List<a> list = this.F;
        if (list != null) {
            Iterator<a> it = list.iterator();
            while (it.hasNext()) {
                it.next().interrupt();
            }
        }
        Thread thread = this.m;
        if (thread != null) {
            thread.interrupt();
        }
        try {
            stop();
        } catch (IOException e) {
            this.a.error("Error during shutdown", (Throwable) e);
            onError(null, e);
        } catch (InterruptedException e2) {
            Thread.currentThread().interrupt();
            this.a.error("Interrupt during stop", (Throwable) exc);
            onError(null, e2);
        }
    }

    private void handleIOException(SelectionKey selectionKey, jph jphVar, IOException iOException) {
        SelectableChannel selectableChannelChannel;
        if (selectionKey != null) {
            selectionKey.cancel();
        }
        if (jphVar != null) {
            jphVar.closeConnection(1006, iOException.getMessage());
        } else {
            if (selectionKey == null || (selectableChannelChannel = selectionKey.channel()) == null || !selectableChannelChannel.isOpen()) {
                return;
            }
            try {
                selectableChannelChannel.close();
            } catch (IOException unused) {
            }
            this.a.trace("Connection closed because of exception", (Throwable) iOException);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pushBuffer(ByteBuffer byteBuffer) throws InterruptedException {
        if (this.L.size() > this.N.intValue()) {
            return;
        }
        this.L.put(byteBuffer);
    }

    private ByteBuffer takeBuffer() throws InterruptedException {
        return this.L.take();
    }

    public void broadcast(String str) {
        broadcast(str, this.b);
    }

    public ByteBuffer createBuffer() {
        return ByteBuffer.allocate(16384);
    }

    public boolean d(jph jphVar) {
        boolean zAdd;
        if (this.C.get()) {
            jphVar.close(1001);
            return true;
        }
        synchronized (this.b) {
            zAdd = this.b.add(jphVar);
        }
        return zAdd;
    }

    public void e(jph jphVar) throws InterruptedException {
        if (this.N.get() >= (this.F.size() * 2) + 1) {
            return;
        }
        this.N.incrementAndGet();
        this.L.put(createBuffer());
    }

    public boolean f(SelectionKey selectionKey) {
        return true;
    }

    public void g(nph nphVar) throws InterruptedException {
        if (nphVar.getWorkerThread() == null) {
            List<a> list = this.F;
            nphVar.setWorkerThread(list.get(this.M % list.size()));
            this.M++;
        }
        nphVar.getWorkerThread().put(nphVar);
    }

    public InetSocketAddress getAddress() {
        return this.c;
    }

    @Override // defpackage.s5
    public Collection<jph> getConnections() {
        Collection<jph> collectionUnmodifiableCollection;
        synchronized (this.b) {
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(new ArrayList(this.b));
        }
        return collectionUnmodifiableCollection;
    }

    public List<eg4> getDraft() {
        return Collections.unmodifiableList(this.f);
    }

    @Override // defpackage.oph
    public InetSocketAddress getLocalSocketAddress(jph jphVar) {
        return (InetSocketAddress) getSocket(jphVar).getLocalSocketAddress();
    }

    public int getMaxPendingConnections() {
        return this.X;
    }

    public int getPort() {
        ServerSocketChannel serverSocketChannel;
        int port = getAddress().getPort();
        return (port != 0 || (serverSocketChannel = this.d) == null) ? port : serverSocketChannel.socket().getLocalPort();
    }

    @Override // defpackage.oph
    public InetSocketAddress getRemoteSocketAddress(jph jphVar) {
        return (InetSocketAddress) getSocket(jphVar).getRemoteSocketAddress();
    }

    public final mph getWebSocketFactory() {
        return this.Q;
    }

    public void h(jph jphVar) throws InterruptedException {
    }

    public boolean i(jph jphVar) {
        boolean zRemove;
        synchronized (this.b) {
            try {
                if (this.b.contains(jphVar)) {
                    zRemove = this.b.remove(jphVar);
                } else {
                    this.a.trace("Removing connection which is not in the connections collection! Possible no handshake recieved! {}", jphVar);
                    zRemove = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.C.get() && this.b.isEmpty()) {
            this.m.interrupt();
        }
        return zRemove;
    }

    public abstract void onClose(jph jphVar, int i, String str, boolean z);

    public void onCloseInitiated(jph jphVar, int i, String str) {
    }

    public void onClosing(jph jphVar, int i, String str, boolean z) {
    }

    public abstract void onError(jph jphVar, Exception exc);

    public abstract void onMessage(jph jphVar, String str);

    public void onMessage(jph jphVar, ByteBuffer byteBuffer) {
    }

    public abstract void onOpen(jph jphVar, o12 o12Var);

    public abstract void onStart();

    @Override // defpackage.oph
    public final void onWebsocketClose(jph jphVar, int i, String str, boolean z) {
        this.e.wakeup();
        try {
            if (i(jphVar)) {
                onClose(jphVar, i, str, z);
            }
        } finally {
            try {
                h(jphVar);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    @Override // defpackage.oph
    public void onWebsocketCloseInitiated(jph jphVar, int i, String str) {
        onCloseInitiated(jphVar, i, str);
    }

    @Override // defpackage.oph
    public void onWebsocketClosing(jph jphVar, int i, String str, boolean z) {
        onClosing(jphVar, i, str, z);
    }

    @Override // defpackage.oph
    public final void onWebsocketError(jph jphVar, Exception exc) {
        onError(jphVar, exc);
    }

    @Override // defpackage.oph
    public final void onWebsocketMessage(jph jphVar, String str) {
        onMessage(jphVar, str);
    }

    @Override // defpackage.oph
    public final void onWebsocketOpen(jph jphVar, m27 m27Var) {
        if (d(jphVar)) {
            onOpen(jphVar, (o12) m27Var);
        }
    }

    @Override // defpackage.oph
    public final void onWriteDemand(jph jphVar) {
        nph nphVar = (nph) jphVar;
        try {
            nphVar.getSelectionKey().interestOps(5);
        } catch (CancelledKeyException unused) {
            nphVar.b.clear();
        }
        this.e.wakeup();
    }

    @Override // java.lang.Runnable
    public void run() {
        SelectionKey selectionKey;
        if (doEnsureSingleThread() && doSetupSelectorAndServerThread()) {
            int i = 0;
            int i2 = 5;
            while (!this.m.isInterrupted() && i2 != 0) {
                try {
                    try {
                        try {
                            try {
                                if (this.C.get()) {
                                    i = 5;
                                }
                                if (this.e.select(i) == 0 && this.C.get()) {
                                    i2--;
                                }
                                Iterator<SelectionKey> it = this.e.selectedKeys().iterator();
                                selectionKey = null;
                                while (it.hasNext()) {
                                    try {
                                        SelectionKey next = it.next();
                                        try {
                                            if (next.isValid()) {
                                                if (next.isAcceptable()) {
                                                    doAccept(next, it);
                                                } else if ((!next.isReadable() || doRead(next, it)) && next.isWritable()) {
                                                    doWrite(next);
                                                }
                                            }
                                            selectionKey = next;
                                        } catch (IOException e) {
                                            e = e;
                                            selectionKey = next;
                                            handleIOException(selectionKey, null, e);
                                        } catch (jyh e2) {
                                            e = e2;
                                            selectionKey = next;
                                            handleIOException(selectionKey, e.getConnection(), e.getIOException());
                                        }
                                    } catch (IOException e3) {
                                        e = e3;
                                    } catch (jyh e4) {
                                        e = e4;
                                    }
                                }
                                doAdditionalRead();
                            } catch (IOException e5) {
                                e = e5;
                                selectionKey = null;
                            } catch (jyh e6) {
                                e = e6;
                                selectionKey = null;
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        } catch (CancelledKeyException unused2) {
                        } catch (ClosedByInterruptException unused3) {
                            doServerShutdown();
                            return;
                        }
                    } catch (RuntimeException e7) {
                        handleFatal(null, e7);
                    }
                } catch (Throwable th) {
                    doServerShutdown();
                    throw th;
                }
            }
            doServerShutdown();
        }
    }

    public void setMaxPendingConnections(int i) {
        this.X = i;
    }

    public final void setWebSocketFactory(qph qphVar) {
        qph qphVar2 = this.Q;
        if (qphVar2 != null) {
            qphVar2.close();
        }
        this.Q = qphVar;
    }

    public void start() {
        if (this.m == null) {
            new Thread(this).start();
            return;
        }
        throw new IllegalStateException(getClass().getName() + " can only be started once.");
    }

    public void stop(int i) throws InterruptedException {
        ArrayList arrayList;
        Selector selector;
        if (this.C.compareAndSet(false, true)) {
            synchronized (this.b) {
                arrayList = new ArrayList(this.b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((jph) it.next()).close(1001);
            }
            this.Q.close();
            synchronized (this) {
                try {
                    if (this.m != null && (selector = this.e) != null) {
                        selector.wakeup();
                        this.m.join(i);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public pph(InetSocketAddress inetSocketAddress) {
        this(inetSocketAddress, Y, null);
    }

    public void broadcast(byte[] bArr) {
        broadcast(bArr, this.b);
    }

    @Override // defpackage.oph
    public final void onWebsocketMessage(jph jphVar, ByteBuffer byteBuffer) {
        onMessage(jphVar, byteBuffer);
    }

    public pph(InetSocketAddress inetSocketAddress, int i) {
        this(inetSocketAddress, i, null);
    }

    public void broadcast(ByteBuffer byteBuffer) {
        broadcast(byteBuffer, this.b);
    }

    public pph(InetSocketAddress inetSocketAddress, List<eg4> list) {
        this(inetSocketAddress, Y, list);
    }

    public void broadcast(byte[] bArr, Collection<jph> collection) {
        if (bArr != null && collection != null) {
            broadcast(ByteBuffer.wrap(bArr), collection);
            return;
        }
        throw new IllegalArgumentException();
    }

    public pph(InetSocketAddress inetSocketAddress, int i, List<eg4> list) {
        this(inetSocketAddress, i, list, new HashSet());
    }

    public pph(InetSocketAddress inetSocketAddress, int i, List<eg4> list, Collection<jph> collection) {
        this.a = c69.getLogger((Class<?>) pph.class);
        this.C = new AtomicBoolean(false);
        this.M = 0;
        this.N = new AtomicInteger(0);
        this.Q = new yv3();
        this.X = -1;
        if (inetSocketAddress != null && i >= 1 && collection != null) {
            if (list == null) {
                this.f = Collections.emptyList();
            } else {
                this.f = list;
            }
            this.c = inetSocketAddress;
            this.b = collection;
            setTcpNoDelay(false);
            setReuseAddr(false);
            this.H = new LinkedList();
            this.F = new ArrayList(i);
            this.L = new LinkedBlockingQueue();
            for (int i2 = 0; i2 < i; i2++) {
                this.F.add(new a());
            }
            return;
        }
        throw new IllegalArgumentException("address and connectionscontainer must not be null and you need at least 1 decoder");
    }

    public void broadcast(ByteBuffer byteBuffer, Collection<jph> collection) {
        if (byteBuffer != null && collection != null) {
            doBroadcast(byteBuffer, collection);
            return;
        }
        throw new IllegalArgumentException();
    }

    public void broadcast(String str, Collection<jph> collection) {
        if (str != null && collection != null) {
            doBroadcast(str, collection);
            return;
        }
        throw new IllegalArgumentException();
    }

    public void stop() throws InterruptedException, IOException {
        stop(0);
    }
}
