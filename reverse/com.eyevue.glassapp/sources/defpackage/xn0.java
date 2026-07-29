package defpackage;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface xn0 {

    public interface a {

        /* JADX INFO: renamed from: xn0$a$a, reason: collision with other inner class name */
        public static final class C0776a {
            public final CopyOnWriteArrayList<C0777a> a = new CopyOnWriteArrayList<>();

            /* JADX INFO: renamed from: xn0$a$a$a, reason: collision with other inner class name */
            public static final class C0777a {
                public final Handler a;
                public final a b;
                public boolean c;

                public C0777a(Handler handler, a aVar) {
                    this.a = handler;
                    this.b = aVar;
                }

                public void release() {
                    this.c = true;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$bandwidthSample$0(C0777a c0777a, int i, long j, long j2) {
                c0777a.b.onBandwidthSample(i, j, j2);
            }

            public void addListener(Handler handler, a aVar) {
                r80.checkNotNull(handler);
                r80.checkNotNull(aVar);
                removeListener(aVar);
                this.a.add(new C0777a(handler, aVar));
            }

            public void bandwidthSample(final int i, final long j, final long j2) {
                for (final C0777a c0777a : this.a) {
                    if (!c0777a.c) {
                        c0777a.a.post(new Runnable() { // from class: wn0
                            @Override // java.lang.Runnable
                            public final void run() {
                                xn0.a.C0776a.lambda$bandwidthSample$0(c0777a, i, j, j2);
                            }
                        });
                    }
                }
            }

            public void removeListener(a aVar) {
                for (C0777a c0777a : this.a) {
                    if (c0777a.b == aVar) {
                        c0777a.release();
                        this.a.remove(c0777a);
                    }
                }
            }
        }

        void onBandwidthSample(int i, long j, long j2);
    }

    void addEventListener(Handler handler, a aVar);

    long getBitrateEstimate();

    default long getTimeToFirstByteEstimateUs() {
        return ij1.b;
    }

    @l1b
    zmg getTransferListener();

    void removeEventListener(a aVar);
}
