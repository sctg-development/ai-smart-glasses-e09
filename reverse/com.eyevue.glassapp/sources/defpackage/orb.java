package defpackage;

import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes6.dex */
public class orb extends kjb<orb> {
    public RequestBody f;
    public String g;
    public String h;

    public orb(String str) {
        this.g = str;
    }

    @Override // defpackage.kjb
    public nld build() {
        return new nrb(this.f, this.h, this.g, this.a, this.b, this.d, this.c, this.e).build();
    }

    public orb requestBody(RequestBody requestBody) {
        this.f = requestBody;
        return this;
    }

    public orb requestBody(String str) {
        this.h = str;
        return this;
    }
}
