package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
@d17
@kp4
public abstract class lg6<V> extends bg6<V> implements lx8<V> {

    public static abstract class a<V> extends lg6<V> {
        public final lx8<V> a;

        public a(lx8<V> delegate) {
            this.a = (lx8) bqc.checkNotNull(delegate);
        }

        @Override // defpackage.lg6, defpackage.bg6, defpackage.ch6
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final lx8<V> m() {
            return this.a;
        }
    }

    @Override // defpackage.lx8
    public void addListener(Runnable listener, Executor exec) {
        m().addListener(listener, exec);
    }

    @Override // defpackage.bg6, defpackage.ch6
    /* JADX INFO: renamed from: b */
    public abstract lx8<? extends V> m();
}
