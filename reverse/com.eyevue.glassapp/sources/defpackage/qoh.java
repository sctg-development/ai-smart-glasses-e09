package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class qoh extends b5<fx8, hx8, a> {
    public static final ui1 u = ui1.e;
    public final lgd t;

    public interface a extends eif.b {
        void onWatchChange(v7f v7fVar, ooh oohVar);
    }

    public qoh(ro5 ro5Var, ba0 ba0Var, lgd lgdVar, a aVar) {
        super(ro5Var, vp5.getListenMethod(), ba0Var, ba0.d.LISTEN_STREAM_CONNECTION_BACKOFF, ba0.d.LISTEN_STREAM_IDLE, ba0.d.HEALTH_CHECK_TIMEOUT, aVar);
        this.t = lgdVar;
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

    @Override // defpackage.b5, defpackage.eif
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // defpackage.b5, defpackage.eif
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    public void unwatchTarget(int i) {
        n80.hardAssert(isOpen(), "Unwatching targets requires an open stream", new Object[0]);
        j(fx8.newBuilder().setDatabase(this.t.databaseName()).setRemoveTarget(i).build());
    }

    public void watchQuery(wxf wxfVar) {
        n80.hardAssert(isOpen(), "Watching queries requires an open stream", new Object[0]);
        fx8.b addTarget = fx8.newBuilder().setDatabase(this.t.databaseName()).setAddTarget(this.t.encodeTarget(wxfVar));
        Map<String, String> mapEncodeListenRequestLabels = this.t.encodeListenRequestLabels(wxfVar);
        if (mapEncodeListenRequestLabels != null) {
            addTarget.putAllLabels(mapEncodeListenRequestLabels);
        }
        j(addTarget.build());
    }

    @Override // defpackage.b5
    public void onFirst(hx8 hx8Var) {
        onNext(hx8Var);
    }

    @Override // defpackage.b5
    public void onNext(hx8 hx8Var) {
        this.l.reset();
        ooh oohVarDecodeWatchChange = this.t.decodeWatchChange(hx8Var);
        ((a) this.m).onWatchChange(this.t.decodeVersionFromListenResponse(hx8Var), oohVarDecodeWatchChange);
    }
}
