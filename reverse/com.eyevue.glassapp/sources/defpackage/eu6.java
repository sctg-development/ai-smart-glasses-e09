package defpackage;

import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes7.dex */
public class eu6 {
    public char a;
    public boolean b;

    public eu6() {
        reset();
    }

    private void reset() {
        this.a = (char) 1;
        this.b = false;
    }

    public void a(@l1b eu6 eu6Var) {
        if (eu6Var == null) {
            reset();
        } else {
            this.b = eu6Var.b;
            this.a = eu6Var.a;
        }
    }

    public void setInIsOpaque(boolean z) {
        this.b = z;
    }

    public void setInSampleSize(@nu7(from = 1, to = WebSocketProtocol.PAYLOAD_SHORT_MAX) int i) {
        if (i < 1 || i > 65535) {
            this.a = (char) 1;
        } else {
            this.a = (char) i;
        }
    }
}
