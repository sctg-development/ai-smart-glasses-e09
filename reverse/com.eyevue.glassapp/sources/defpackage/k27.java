package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class k27 extends n27 implements ike {
    public short c;
    public String d;

    @Override // defpackage.hke
    public short getHttpStatus() {
        return this.c;
    }

    @Override // defpackage.hke
    public String getHttpStatusMessage() {
        return this.d;
    }

    @Override // defpackage.ike
    public void setHttpStatus(short s) {
        this.c = s;
    }

    @Override // defpackage.ike
    public void setHttpStatusMessage(String str) {
        this.d = str;
    }
}
