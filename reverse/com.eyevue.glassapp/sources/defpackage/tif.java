package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/4694")
@Deprecated
public final class tif {

    public final class a implements Runnable {
        public boolean a;
        public final /* synthetic */ dm1 b;
        public final /* synthetic */ Iterator c;

        public a(dm1 dm1Var, Iterator it) {
            this.b = dm1Var;
            this.c = it;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a) {
                return;
            }
            while (this.b.isReady() && this.c.hasNext()) {
                this.b.onNext(this.c.next());
            }
            if (this.c.hasNext()) {
                return;
            }
            this.a = true;
            this.b.onCompleted();
        }
    }

    public static <V> void copyWithFlowControl(Iterator<V> it, dm1<V> dm1Var) {
        bqc.checkNotNull(it, "source");
        bqc.checkNotNull(dm1Var, "target");
        dm1Var.setOnReadyHandler(new a(dm1Var, it));
    }

    public static <V> void copyWithFlowControl(Iterable<V> iterable, dm1<V> dm1Var) {
        bqc.checkNotNull(iterable, "source");
        copyWithFlowControl(iterable.iterator(), dm1Var);
    }
}
