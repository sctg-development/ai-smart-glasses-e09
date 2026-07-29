package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class nb1 {
    public boolean a;
    public boolean b;
    public spd c;
    public long d;

    @kya
    public final rf4 e;

    @kya
    public final kb1 f;

    public nb1(@kya rf4 rf4Var, @kya kb1 kb1Var) {
        this.e = rf4Var;
        this.f = kb1Var;
    }

    public nr2 a() {
        return new nr2(this.e, this.f);
    }

    public boolean b(int i, long j, boolean z) {
        return i == 416 && j >= 0 && z;
    }

    public void check() throws IOException {
        qf4 qf4VarDownloadStrategy = ajb.with().downloadStrategy();
        nr2 nr2VarA = a();
        nr2VarA.executeTrial();
        boolean zIsAcceptRange = nr2VarA.isAcceptRange();
        boolean zIsChunked = nr2VarA.isChunked();
        long instanceLength = nr2VarA.getInstanceLength();
        String responseEtag = nr2VarA.getResponseEtag();
        String responseFilename = nr2VarA.getResponseFilename();
        int responseCode = nr2VarA.getResponseCode();
        qf4VarDownloadStrategy.validFilenameFromResponse(responseFilename, this.e, this.f);
        this.f.setChunked(zIsChunked);
        this.f.setEtag(responseEtag);
        if (ajb.with().downloadDispatcher().isFileConflictAfterRun(this.e)) {
            throw nh5.a;
        }
        spd preconditionFailedCause = qf4VarDownloadStrategy.getPreconditionFailedCause(responseCode, this.f.getTotalOffset() != 0, this.f, responseEtag);
        boolean z = preconditionFailedCause == null;
        this.b = z;
        this.c = preconditionFailedCause;
        this.d = instanceLength;
        this.a = zIsAcceptRange;
        if (b(responseCode, instanceLength, z)) {
            return;
        }
        if (qf4VarDownloadStrategy.isServerCanceled(responseCode, this.f.getTotalOffset() != 0)) {
            throw new fke(responseCode, this.f.getTotalOffset());
        }
    }

    @l1b
    public spd getCause() {
        return this.c;
    }

    @kya
    public spd getCauseOrThrow() {
        spd spdVar = this.c;
        if (spdVar != null) {
            return spdVar;
        }
        throw new IllegalStateException("No cause find with resumable: " + this.b);
    }

    public long getInstanceLength() {
        return this.d;
    }

    public boolean isAcceptRange() {
        return this.a;
    }

    public boolean isResumable() {
        return this.b;
    }

    public String toString() {
        return "acceptRange[" + this.a + "] resumable[" + this.b + "] failedCause[" + this.c + "] instanceLength[" + this.d + "] " + super.toString();
    }
}
