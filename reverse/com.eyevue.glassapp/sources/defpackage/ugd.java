package defpackage;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.f;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class ugd implements poh.c {
    public static final int m = 10;
    public static final String n = "RemoteStore";
    public final hh3 a;
    public final c b;
    public final j19 c;
    public final ph3 d;
    public final ws2 e;
    public final lob g;
    public final qoh i;
    public final ozh j;

    @l1b
    public poh k;
    public boolean h = false;
    public final Map<Integer, wxf> f = new HashMap();
    public final Deque<xqa> l = new ArrayDeque();

    public class a implements qoh.a {
        public a() {
        }

        @Override // eif.b
        public void onClose(fhf fhfVar) {
            ugd.this.handleWatchStreamClose(fhfVar);
        }

        @Override // eif.b
        public void onOpen() {
            ugd.this.handleWatchStreamOpen();
        }

        @Override // qoh.a
        public void onWatchChange(v7f v7fVar, ooh oohVar) {
            ugd.this.handleWatchChange(v7fVar, oohVar);
        }
    }

    public class b implements ozh.a {
        public b() {
        }

        @Override // eif.b
        public void onClose(fhf fhfVar) {
            ugd.this.handleWriteStreamClose(fhfVar);
        }

        @Override // ozh.a
        public void onHandshakeComplete() {
            ugd.this.handleWriteStreamHandshakeComplete();
        }

        @Override // eif.b
        public void onOpen() {
            ugd.this.j.n();
        }

        @Override // ozh.a
        public void onWriteResponse(v7f v7fVar, List<era> list) {
            ugd.this.handleWriteStreamMutationResults(v7fVar, list);
        }
    }

    public interface c {
        cm7<fb4> getRemoteKeysForTarget(int i);

        void handleOnlineStateChange(job jobVar);

        void handleRejectedListen(int i, fhf fhfVar);

        void handleRejectedWrite(int i, fhf fhfVar);

        void handleRemoteEvent(kgd kgdVar);

        void handleSuccessfulWrite(yqa yqaVar);
    }

    public ugd(hh3 hh3Var, final c cVar, j19 j19Var, ph3 ph3Var, final ba0 ba0Var, ws2 ws2Var) {
        this.a = hh3Var;
        this.b = cVar;
        this.c = j19Var;
        this.d = ph3Var;
        this.e = ws2Var;
        Objects.requireNonNull(cVar);
        this.g = new lob(ba0Var, new lob.a() { // from class: sgd
            @Override // lob.a
            public final void handleOnlineStateChange(job jobVar) {
                cVar.handleOnlineStateChange(jobVar);
            }
        });
        this.i = ph3Var.d(new a());
        this.j = ph3Var.e(new b());
        ws2Var.addCallback(new ru2() { // from class: tgd
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                this.a.lambda$new$1(ba0Var, (ws2.a) obj);
            }
        });
    }

    private void addToWritePipeline(xqa xqaVar) {
        n80.hardAssert(canAddToWritePipeline(), "addToWritePipeline called when pipeline is full", new Object[0]);
        this.l.add(xqaVar);
        if (this.j.isOpen() && this.j.l()) {
            this.j.o(xqaVar.getMutations());
        }
    }

    private boolean canAddToWritePipeline() {
        return canUseNetwork() && this.l.size() < 10;
    }

    private void cleanUpWatchStreamState() {
        this.k = null;
    }

    private void disableNetworkInternal() {
        this.i.stop();
        this.j.stop();
        if (!this.l.isEmpty()) {
            x59.debug(n, "Stopping write stream with %d pending writes", Integer.valueOf(this.l.size()));
            this.l.clear();
        }
        cleanUpWatchStreamState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleWatchChange(v7f v7fVar, ooh oohVar) {
        this.g.e(job.ONLINE);
        n80.hardAssert((this.i == null || this.k == null) ? false : true, "WatchStream and WatchStreamAggregator should both be non-null", new Object[0]);
        boolean z = oohVar instanceof ooh.d;
        ooh.d dVar = z ? (ooh.d) oohVar : null;
        if (dVar != null && dVar.getChangeType().equals(ooh.e.Removed) && dVar.getCause() != null) {
            processTargetError(dVar);
            return;
        }
        if (oohVar instanceof ooh.b) {
            this.k.handleDocumentChange((ooh.b) oohVar);
        } else if (oohVar instanceof ooh.c) {
            this.k.handleExistenceFilter((ooh.c) oohVar);
        } else {
            n80.hardAssert(z, "Expected watchChange to be an instance of WatchTargetChange", new Object[0]);
            this.k.handleTargetChange((ooh.d) oohVar);
        }
        if (v7fVar.equals(v7f.b) || v7fVar.compareTo(this.c.getLastRemoteSnapshotVersion()) < 0) {
            return;
        }
        raiseWatchSnapshot(v7fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleWatchStreamClose(fhf fhfVar) {
        if (fhfVar.isOk()) {
            n80.hardAssert(!shouldStartWatchStream(), "Watch stream was stopped gracefully while still needed.", new Object[0]);
        }
        cleanUpWatchStreamState();
        if (!shouldStartWatchStream()) {
            this.g.e(job.UNKNOWN);
        } else {
            this.g.c(fhfVar);
            startWatchStream();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleWatchStreamOpen() {
        Iterator<wxf> it = this.f.values().iterator();
        while (it.hasNext()) {
            sendWatchRequest(it.next());
        }
    }

    private void handleWriteError(fhf fhfVar) {
        n80.hardAssert(!fhfVar.isOk(), "Handling write error with status OK.", new Object[0]);
        if (ph3.isPermanentWriteError(fhfVar)) {
            xqa xqaVarPoll = this.l.poll();
            this.j.inhibitBackoff();
            this.b.handleRejectedWrite(xqaVarPoll.getBatchId(), fhfVar);
            fillWritePipeline();
        }
    }

    private void handleWriteHandshakeError(fhf fhfVar) {
        n80.hardAssert(!fhfVar.isOk(), "Handling write error with status OK.", new Object[0]);
        if (ph3.isPermanentError(fhfVar)) {
            x59.debug(n, "RemoteStore error before completed handshake; resetting stream token %s: %s", v8h.toDebugString(this.j.k()), fhfVar);
            ozh ozhVar = this.j;
            ui1 ui1Var = ozh.w;
            ozhVar.m(ui1Var);
            this.c.setLastStreamToken(ui1Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleWriteStreamClose(fhf fhfVar) {
        if (fhfVar.isOk()) {
            n80.hardAssert(!shouldStartWriteStream(), "Write stream was stopped gracefully while still needed.", new Object[0]);
        }
        if (!fhfVar.isOk() && !this.l.isEmpty()) {
            if (this.j.l()) {
                handleWriteError(fhfVar);
            } else {
                handleWriteHandshakeError(fhfVar);
            }
        }
        if (shouldStartWriteStream()) {
            startWriteStream();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleWriteStreamHandshakeComplete() {
        this.c.setLastStreamToken(this.j.k());
        Iterator<xqa> it = this.l.iterator();
        while (it.hasNext()) {
            this.j.o(it.next().getMutations());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleWriteStreamMutationResults(v7f v7fVar, List<era> list) {
        this.b.handleSuccessfulWrite(yqa.create(this.l.poll(), v7fVar, list, this.j.k()));
        fillWritePipeline();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(ws2.a aVar) {
        if (aVar.equals(ws2.a.REACHABLE) && this.g.b().equals(job.ONLINE)) {
            return;
        }
        if (!(aVar.equals(ws2.a.UNREACHABLE) && this.g.b().equals(job.OFFLINE)) && canUseNetwork()) {
            x59.debug(n, "Restarting streams for network reachability change.", new Object[0]);
            restartNetwork();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(ba0 ba0Var, final ws2.a aVar) {
        ba0Var.enqueueAndForget(new Runnable() { // from class: rgd
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$new$0(aVar);
            }
        });
    }

    private void processTargetError(ooh.d dVar) {
        n80.hardAssert(dVar.getCause() != null, "Processing target error without a cause", new Object[0]);
        for (Integer num : dVar.getTargetIds()) {
            if (this.f.containsKey(num)) {
                this.f.remove(num);
                this.k.b(num.intValue());
                this.b.handleRejectedListen(num.intValue(), dVar.getCause());
            }
        }
    }

    private void raiseWatchSnapshot(v7f v7fVar) {
        n80.hardAssert(!v7fVar.equals(v7f.b), "Can't raise event for unknown SnapshotVersion", new Object[0]);
        kgd kgdVarCreateRemoteEvent = this.k.createRemoteEvent(v7fVar);
        for (Map.Entry<Integer, uxf> entry : kgdVarCreateRemoteEvent.getTargetChanges().entrySet()) {
            uxf value = entry.getValue();
            if (!value.getResumeToken().isEmpty()) {
                Integer key = entry.getKey();
                key.intValue();
                wxf wxfVar = this.f.get(key);
                if (wxfVar != null) {
                    this.f.put(key, wxfVar.withResumeToken(value.getResumeToken(), v7fVar));
                }
            }
        }
        for (Map.Entry<Integer, f4d> entry2 : kgdVarCreateRemoteEvent.getTargetMismatches().entrySet()) {
            Integer key2 = entry2.getKey();
            int iIntValue = key2.intValue();
            wxf wxfVar2 = this.f.get(key2);
            if (wxfVar2 != null) {
                this.f.put(key2, wxfVar2.withResumeToken(ui1.e, wxfVar2.getSnapshotVersion()));
                sendUnwatchRequest(iIntValue);
                sendWatchRequest(new wxf(wxfVar2.getTarget(), iIntValue, wxfVar2.getSequenceNumber(), entry2.getValue()));
            }
        }
        this.b.handleRemoteEvent(kgdVarCreateRemoteEvent);
    }

    private void restartNetwork() {
        this.h = false;
        disableNetworkInternal();
        this.g.e(job.UNKNOWN);
        this.j.inhibitBackoff();
        this.i.inhibitBackoff();
        enableNetwork();
    }

    private void sendUnwatchRequest(int i) {
        this.k.a(i);
        this.i.unwatchTarget(i);
    }

    private void sendWatchRequest(wxf wxfVar) {
        this.k.a(wxfVar.getTargetId());
        if (!wxfVar.getResumeToken().isEmpty() || wxfVar.getSnapshotVersion().compareTo(v7f.b) > 0) {
            wxfVar = wxfVar.withExpectedCount(Integer.valueOf(getRemoteKeysForTarget(wxfVar.getTargetId()).size()));
        }
        this.i.watchQuery(wxfVar);
    }

    private boolean shouldStartWatchStream() {
        return (!canUseNetwork() || this.i.isStarted() || this.f.isEmpty()) ? false : true;
    }

    private boolean shouldStartWriteStream() {
        return (!canUseNetwork() || this.j.isStarted() || this.l.isEmpty()) ? false : true;
    }

    private void startWatchStream() {
        n80.hardAssert(shouldStartWatchStream(), "startWatchStream() called when shouldStartWatchStream() is false.", new Object[0]);
        this.k = new poh(this.a, this);
        this.i.start();
        this.g.d();
    }

    private void startWriteStream() {
        n80.hardAssert(shouldStartWriteStream(), "startWriteStream() called when shouldStartWriteStream() is false.", new Object[0]);
        this.j.start();
    }

    public boolean canUseNetwork() {
        return this.h;
    }

    public mmg createTransaction() {
        return new mmg(this.d);
    }

    public void disableNetwork() {
        this.h = false;
        disableNetworkInternal();
        this.g.e(job.OFFLINE);
    }

    public void enableNetwork() {
        this.h = true;
        if (canUseNetwork()) {
            this.j.m(this.c.getLastStreamToken());
            if (shouldStartWatchStream()) {
                startWatchStream();
            } else {
                this.g.e(job.UNKNOWN);
            }
            fillWritePipeline();
        }
    }

    public void fillWritePipeline() {
        int batchId = this.l.isEmpty() ? -1 : this.l.getLast().getBatchId();
        while (canAddToWritePipeline()) {
            xqa nextMutationBatch = this.c.getNextMutationBatch(batchId);
            if (nextMutationBatch == null) {
                if (this.l.size() != 0) {
                    break;
                }
                this.j.h();
                break;
            }
            addToWritePipeline(nextMutationBatch);
            batchId = nextMutationBatch.getBatchId();
        }
        if (shouldStartWriteStream()) {
            startWriteStream();
        }
    }

    @Override // poh.c
    public cm7<fb4> getRemoteKeysForTarget(int i) {
        return this.b.getRemoteKeysForTarget(i);
    }

    @Override // poh.c
    @l1b
    public wxf getTargetDataForTarget(int i) {
        return this.f.get(Integer.valueOf(i));
    }

    public void handleCredentialChange() {
        if (canUseNetwork()) {
            x59.debug(n, "Restarting streams for new credential.", new Object[0]);
            restartNetwork();
        }
    }

    @mkh
    public void j() {
        enableNetwork();
        this.g.e(job.ONLINE);
    }

    public void listen(wxf wxfVar) {
        Integer numValueOf = Integer.valueOf(wxfVar.getTargetId());
        if (this.f.containsKey(numValueOf)) {
            return;
        }
        this.f.put(numValueOf, wxfVar);
        if (shouldStartWatchStream()) {
            startWatchStream();
        } else if (this.i.isOpen()) {
            sendWatchRequest(wxfVar);
        }
    }

    public Task<Map<String, fah>> runAggregateQuery(d3d d3dVar, List<com.google.firebase.firestore.a> list) {
        return canUseNetwork() ? this.d.runAggregateQuery(d3dVar, list) : Tasks.forException(new f("Failed to get result from server.", f.a.UNAVAILABLE));
    }

    public void shutdown() {
        x59.debug(n, "Shutting down", new Object[0]);
        this.e.shutdown();
        this.h = false;
        disableNetworkInternal();
        this.d.g();
        this.g.e(job.UNKNOWN);
    }

    public void start() {
        enableNetwork();
    }

    public void stopListening(int i) {
        n80.hardAssert(this.f.remove(Integer.valueOf(i)) != null, "stopListening called on target no currently watched: %d", Integer.valueOf(i));
        if (this.i.isOpen()) {
            sendUnwatchRequest(i);
        }
        if (this.f.isEmpty()) {
            if (this.i.isOpen()) {
                this.i.h();
            } else if (canUseNetwork()) {
                this.g.e(job.UNKNOWN);
            }
        }
    }
}
