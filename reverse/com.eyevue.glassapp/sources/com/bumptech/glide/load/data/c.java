package com.bumptech.glide.load.data;

import defpackage.bdd;
import defpackage.kya;
import defpackage.v60;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements com.bumptech.glide.load.data.a<InputStream> {
    public static final int b = 5242880;
    public final bdd a;

    public static final class a implements com.bumptech.glide.load.data.a.InterfaceC0232a<InputStream> {
        public final v60 a;

        public a(v60 v60Var) {
            this.a = v60Var;
        }

        @Override // com.bumptech.glide.load.data.a.InterfaceC0232a
        @kya
        public Class<InputStream> getDataClass() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.a.InterfaceC0232a
        @kya
        public com.bumptech.glide.load.data.a<InputStream> build(InputStream inputStream) {
            return new c(inputStream, this.a);
        }
    }

    public c(InputStream inputStream, v60 v60Var) {
        bdd bddVar = new bdd(inputStream, v60Var);
        this.a = bddVar;
        bddVar.mark(5242880);
    }

    @Override // com.bumptech.glide.load.data.a
    public void cleanup() {
        this.a.release();
    }

    public void fixMarkLimits() {
        this.a.fixMarkLimit();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bumptech.glide.load.data.a
    @kya
    public InputStream rewindAndGet() throws IOException {
        this.a.reset();
        return this.a;
    }
}
