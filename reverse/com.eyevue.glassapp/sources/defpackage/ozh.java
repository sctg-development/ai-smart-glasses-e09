package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ozh extends b5<hzh, jzh, a> {
    public static final ui1 w = ui1.e;
    public final lgd t;
    public boolean u;
    public ui1 v;

    public interface a extends eif.b {
        void onHandshakeComplete();

        void onWriteResponse(v7f v7fVar, List<era> list);
    }

    public ozh(ro5 ro5Var, ba0 ba0Var, lgd lgdVar, a aVar) {
        super(ro5Var, vp5.getWriteMethod(), ba0Var, ba0.d.WRITE_STREAM_CONNECTION_BACKOFF, ba0.d.WRITE_STREAM_IDLE, ba0.d.HEALTH_CHECK_TIMEOUT, aVar);
        this.u = false;
        this.v = w;
        this.t = lgdVar;
    }

    @Override // defpackage.b5
    public void i() {
        if (this.u) {
            o(Collections.emptyList());
        }
    }

    @Override // defpackage.b5, defpackage.eif
    public /* bridge */ /* synthetic */ void inhibitBackoff() {
        super.inhibitBackoff();
    }

    @Override // defpackage.b5, defpackage.eif
    public /* bridge */ /* synthetic */ boolean isOpen() {
        return super.isOpen();
    }

    @Override // defpackage.b5, defpackage.eif
    public /* bridge */ /* synthetic */ boolean isStarted() {
        return super.isStarted();
    }

    public ui1 k() {
        return this.v;
    }

    public boolean l() {
        return this.u;
    }

    public void m(ui1 ui1Var) {
        this.v = (ui1) dqc.checkNotNull(ui1Var);
    }

    public void n() {
        n80.hardAssert(isOpen(), "Writing handshake requires an opened stream", new Object[0]);
        n80.hardAssert(!this.u, "Handshake already completed", new Object[0]);
        j(hzh.newBuilder().setDatabase(this.t.databaseName()).build());
    }

    public void o(List<wqa> list) {
        n80.hardAssert(isOpen(), "Writing mutations requires an opened stream", new Object[0]);
        n80.hardAssert(this.u, "Handshake must be complete before writing mutations", new Object[0]);
        hzh.b bVarNewBuilder = hzh.newBuilder();
        Iterator<wqa> it = list.iterator();
        while (it.hasNext()) {
            bVarNewBuilder.addWrites(this.t.encodeMutation(it.next()));
        }
        bVarNewBuilder.setStreamToken(this.v);
        j(bVarNewBuilder.build());
    }

    @Override // defpackage.b5, defpackage.eif
    public void start() {
        this.u = false;
        super.start();
    }

    @Override // defpackage.b5, defpackage.eif
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    @Override // defpackage.b5
    public void onFirst(jzh jzhVar) {
        this.v = jzhVar.getStreamToken();
        this.u = true;
        ((a) this.m).onHandshakeComplete();
    }

    @Override // defpackage.b5
    public void onNext(jzh jzhVar) {
        this.v = jzhVar.getStreamToken();
        this.l.reset();
        v7f v7fVarDecodeVersion = this.t.decodeVersion(jzhVar.getCommitTime());
        int writeResultsCount = jzhVar.getWriteResultsCount();
        ArrayList arrayList = new ArrayList(writeResultsCount);
        for (int i = 0; i < writeResultsCount; i++) {
            arrayList.add(this.t.decodeMutationResult(jzhVar.getWriteResults(i), v7fVarDecodeVersion));
        }
        ((a) this.m).onWriteResponse(v7fVarDecodeVersion, arrayList);
    }
}
