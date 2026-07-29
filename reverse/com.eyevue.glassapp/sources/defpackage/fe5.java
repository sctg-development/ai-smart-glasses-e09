package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class fe5 extends uya {
    public boolean b;
    public final fhf c;
    public final e22.a d;
    public final f22[] e;

    public fe5(fhf fhfVar, f22[] f22VarArr) {
        this(fhfVar, e22.a.PROCESSED, f22VarArr);
    }

    @nkh
    public fhf a() {
        return this.c;
    }

    @Override // defpackage.uya, defpackage.d22
    public void appendTimeoutInsight(fs7 fs7Var) {
        fs7Var.appendKeyValue("error", this.c).appendKeyValue("progress", this.d);
    }

    @Override // defpackage.uya, defpackage.d22
    public void start(e22 e22Var) {
        bqc.checkState(!this.b, "already started");
        this.b = true;
        for (f22 f22Var : this.e) {
            f22Var.streamClosed(this.c);
        }
        e22Var.closed(this.c, this.d, new bda());
    }

    public fe5(fhf fhfVar, e22.a aVar, f22[] f22VarArr) {
        bqc.checkArgument(!fhfVar.isOk(), "error must not be OK");
        this.c = fhfVar;
        this.d = aVar;
        this.e = f22VarArr;
    }
}
