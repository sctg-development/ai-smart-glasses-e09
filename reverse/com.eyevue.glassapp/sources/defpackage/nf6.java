package defpackage;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/2861")
public abstract class nf6 extends f22 {
    public abstract f22 a();

    @Override // defpackage.f22
    public void createPendingStream() {
        a().createPendingStream();
    }

    @Override // defpackage.f22
    public void inboundHeaders() {
        a().inboundHeaders();
    }

    @Override // defpackage.vif
    public void inboundMessage(int i) {
        a().inboundMessage(i);
    }

    @Override // defpackage.vif
    public void inboundMessageRead(int i, long j, long j2) {
        a().inboundMessageRead(i, j, j2);
    }

    @Override // defpackage.f22
    public void inboundTrailers(bda bdaVar) {
        a().inboundTrailers(bdaVar);
    }

    @Override // defpackage.vif
    public void inboundUncompressedSize(long j) {
        a().inboundUncompressedSize(j);
    }

    @Override // defpackage.vif
    public void inboundWireSize(long j) {
        a().inboundWireSize(j);
    }

    @Override // defpackage.f22
    public void outboundHeaders() {
        a().outboundHeaders();
    }

    @Override // defpackage.vif
    public void outboundMessage(int i) {
        a().outboundMessage(i);
    }

    @Override // defpackage.vif
    public void outboundMessageSent(int i, long j, long j2) {
        a().outboundMessageSent(i, j, j2);
    }

    @Override // defpackage.vif
    public void outboundUncompressedSize(long j) {
        a().outboundUncompressedSize(j);
    }

    @Override // defpackage.vif
    public void outboundWireSize(long j) {
        a().outboundWireSize(j);
    }

    @Override // defpackage.vif
    public void streamClosed(fhf fhfVar) {
        a().streamClosed(fhfVar);
    }

    @Override // defpackage.f22
    public void streamCreated(cc0 cc0Var, bda bdaVar) {
        a().streamCreated(cc0Var, bdaVar);
    }

    public String toString() {
        return tia.toStringHelper(this).add("delegate", a()).toString();
    }
}
