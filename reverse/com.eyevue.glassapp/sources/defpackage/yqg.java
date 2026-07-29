package defpackage;

import android.content.Context;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
@p3f
@nj2(modules = {am0.class, my4.class, e05.class, z6e.class, x6e.class, yag.class})
public abstract class yqg implements Closeable {

    @nj2.a
    public interface a {
        yqg build();

        @w01
        a setApplicationContext(Context context);
    }

    public abstract ky4 a();

    public abstract xqg b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        a().close();
    }
}
