package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class kph implements oph {
    private uec pingFrame;

    @Override // defpackage.oph
    public uec onPreparePing(jph jphVar) {
        if (this.pingFrame == null) {
            this.pingFrame = new uec();
        }
        return this.pingFrame;
    }

    @Override // defpackage.oph
    public void onWebsocketHandshakeReceivedAsClient(jph jphVar, o12 o12Var, hke hkeVar) throws b18 {
    }

    @Override // defpackage.oph
    public ike onWebsocketHandshakeReceivedAsServer(jph jphVar, eg4 eg4Var, o12 o12Var) throws b18 {
        return new k27();
    }

    @Override // defpackage.oph
    public void onWebsocketHandshakeSentAsClient(jph jphVar, o12 o12Var) throws b18 {
    }

    @Override // defpackage.oph
    public void onWebsocketPing(jph jphVar, jj6 jj6Var) {
        jphVar.sendFrame(new qmc((uec) jj6Var));
    }

    @Override // defpackage.oph
    public void onWebsocketPong(jph jphVar, jj6 jj6Var) {
    }
}
