package defpackage;

import java.io.File;
import okhttp3.MediaType;

/* JADX INFO: loaded from: classes6.dex */
public class onc extends kjb<onc> {
    public File f;
    public MediaType g;

    @Override // defpackage.kjb
    public nld build() {
        return new pnc(this.a, this.b, this.d, this.c, this.f, this.g, this.e).build();
    }

    public kjb file(File file) {
        this.f = file;
        return this;
    }

    public kjb mediaType(MediaType mediaType) {
        this.g = mediaType;
        return this;
    }
}
