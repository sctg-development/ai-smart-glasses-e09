package com.bumptech.glide.load.data;

import defpackage.kya;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public interface a<T> {

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.a$a, reason: collision with other inner class name */
    public interface InterfaceC0232a<T> {
        @kya
        a<T> build(@kya T t);

        @kya
        Class<T> getDataClass();
    }

    void cleanup();

    @kya
    T rewindAndGet() throws IOException;
}
