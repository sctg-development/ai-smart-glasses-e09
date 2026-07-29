package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public abstract class god<T> implements wgb<T>, o84 {
    public final AtomicReference<o84> a = new AtomicReference<>();
    public final uv8 b = new uv8();

    public void a() {
    }

    public final void add(@iya o84 resource) {
        Objects.requireNonNull(resource, "resource is null");
        this.b.add(resource);
    }

    @Override // defpackage.o84
    public final void dispose() {
        if (c94.dispose(this.a)) {
            this.b.dispose();
        }
    }

    @Override // defpackage.o84
    public final boolean isDisposed() {
        return c94.isDisposed(this.a.get());
    }

    @Override // defpackage.wgb, defpackage.yv9
    public final void onSubscribe(o84 d) {
        if (qt4.setOnce(this.a, d, getClass())) {
            a();
        }
    }
}
