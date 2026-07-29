package defpackage;

import okhttp3.MediaType;

/* JADX INFO: loaded from: classes6.dex */
public class vnc extends kjb<vnc> {
    public String f;
    public MediaType g;

    @Override // defpackage.kjb
    public nld build() {
        return new wnc(this.a, this.b, this.d, this.c, this.f, this.g, this.e).build();
    }

    public vnc content(String str) {
        this.f = str;
        return this;
    }

    public vnc mediaType(MediaType mediaType) {
        this.g = mediaType;
        return this;
    }
}
