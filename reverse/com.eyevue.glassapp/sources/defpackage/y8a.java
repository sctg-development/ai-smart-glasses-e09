package defpackage;

import android.os.Handler;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface y8a {

    public static class a {
        public final int a;

        @l1b
        public final q8a.b b;
        public final CopyOnWriteArrayList<C0792a> c;

        /* JADX INFO: renamed from: y8a$a$a, reason: collision with other inner class name */
        public static final class C0792a {
            public Handler a;
            public y8a b;

            public C0792a(Handler handler, y8a y8aVar) {
                this.a = handler;
                this.b = y8aVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$downstreamFormatChanged$5(p1a p1aVar, y8a y8aVar) {
            y8aVar.onDownstreamFormatChanged(this.a, this.b, p1aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$loadCanceled$2(fz8 fz8Var, p1a p1aVar, y8a y8aVar) {
            y8aVar.onLoadCanceled(this.a, this.b, fz8Var, p1aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$loadCompleted$1(fz8 fz8Var, p1a p1aVar, y8a y8aVar) {
            y8aVar.onLoadCompleted(this.a, this.b, fz8Var, p1aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$loadError$3(fz8 fz8Var, p1a p1aVar, IOException iOException, boolean z, y8a y8aVar) {
            y8aVar.onLoadError(this.a, this.b, fz8Var, p1aVar, iOException, z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$loadStarted$0(fz8 fz8Var, p1a p1aVar, int i, y8a y8aVar) {
            y8aVar.onLoadStarted(this.a, this.b, fz8Var, p1aVar, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$upstreamDiscarded$4(q8a.b bVar, p1a p1aVar, y8a y8aVar) {
            y8aVar.onUpstreamDiscarded(this.a, bVar, p1aVar);
        }

        public void addEventListener(Handler handler, y8a y8aVar) {
            r80.checkNotNull(handler);
            r80.checkNotNull(y8aVar);
            this.c.add(new C0792a(handler, y8aVar));
        }

        public void dispatchEvent(final qu2<y8a> qu2Var) {
            for (C0792a c0792a : this.c) {
                final y8a y8aVar = c0792a.b;
                x8h.postOrRun(c0792a.a, new Runnable() { // from class: x8a
                    @Override // java.lang.Runnable
                    public final void run() {
                        qu2Var.accept(y8aVar);
                    }
                });
            }
        }

        public void downstreamFormatChanged(int i, @l1b androidx.media3.common.a aVar, int i2, @l1b Object obj, long j) {
            downstreamFormatChanged(new p1a(1, i, aVar, i2, obj, x8h.usToMs(j), ij1.b));
        }

        public void loadCanceled(fz8 fz8Var, int i) {
            loadCanceled(fz8Var, i, -1, null, 0, null, ij1.b, ij1.b);
        }

        public void loadCompleted(fz8 fz8Var, int i) {
            loadCompleted(fz8Var, i, -1, null, 0, null, ij1.b, ij1.b);
        }

        public void loadError(fz8 fz8Var, int i, IOException iOException, boolean z) {
            loadError(fz8Var, i, -1, null, 0, null, ij1.b, ij1.b, iOException, z);
        }

        @Deprecated
        public void loadStarted(fz8 fz8Var, int i) {
            loadStarted(fz8Var, i, 0);
        }

        public void removeEventListener(y8a y8aVar) {
            for (C0792a c0792a : this.c) {
                if (c0792a.b == y8aVar) {
                    this.c.remove(c0792a);
                }
            }
        }

        public void upstreamDiscarded(int i, long j, long j2) {
            upstreamDiscarded(new p1a(1, i, null, 3, null, x8h.usToMs(j), x8h.usToMs(j2)));
        }

        @vv1
        public a withParameters(int i, @l1b q8a.b bVar) {
            return new a(this.c, i, bVar);
        }

        private a(CopyOnWriteArrayList<C0792a> copyOnWriteArrayList, int i, @l1b q8a.b bVar) {
            this.c = copyOnWriteArrayList;
            this.a = i;
            this.b = bVar;
        }

        public void loadCanceled(fz8 fz8Var, int i, int i2, @l1b androidx.media3.common.a aVar, int i3, @l1b Object obj, long j, long j2) {
            loadCanceled(fz8Var, new p1a(i, i2, aVar, i3, obj, x8h.usToMs(j), x8h.usToMs(j2)));
        }

        public void loadCompleted(fz8 fz8Var, int i, int i2, @l1b androidx.media3.common.a aVar, int i3, @l1b Object obj, long j, long j2) {
            loadCompleted(fz8Var, new p1a(i, i2, aVar, i3, obj, x8h.usToMs(j), x8h.usToMs(j2)));
        }

        public void loadError(fz8 fz8Var, int i, int i2, @l1b androidx.media3.common.a aVar, int i3, @l1b Object obj, long j, long j2, IOException iOException, boolean z) {
            loadError(fz8Var, new p1a(i, i2, aVar, i3, obj, x8h.usToMs(j), x8h.usToMs(j2)), iOException, z);
        }

        public void loadStarted(fz8 fz8Var, int i, int i2) {
            loadStarted(fz8Var, i, -1, null, 0, null, ij1.b, ij1.b, i2);
        }

        @vv1
        @Deprecated
        public a withParameters(int i, @l1b q8a.b bVar, long j) {
            return new a(this.c, i, bVar);
        }

        @Deprecated
        public void loadStarted(fz8 fz8Var, int i, int i2, @l1b androidx.media3.common.a aVar, int i3, @l1b Object obj, long j, long j2) {
            loadStarted(fz8Var, new p1a(i, i2, aVar, i3, obj, x8h.usToMs(j), x8h.usToMs(j2)));
        }

        public void downstreamFormatChanged(final p1a p1aVar) {
            dispatchEvent(new qu2() { // from class: r8a
                @Override // defpackage.qu2
                public final void accept(Object obj) {
                    this.a.lambda$downstreamFormatChanged$5(p1aVar, (y8a) obj);
                }
            });
        }

        public void upstreamDiscarded(final p1a p1aVar) {
            final q8a.b bVar = (q8a.b) r80.checkNotNull(this.b);
            dispatchEvent(new qu2() { // from class: w8a
                @Override // defpackage.qu2
                public final void accept(Object obj) {
                    this.a.lambda$upstreamDiscarded$4(bVar, p1aVar, (y8a) obj);
                }
            });
        }

        public void loadCanceled(final fz8 fz8Var, final p1a p1aVar) {
            dispatchEvent(new qu2() { // from class: v8a
                @Override // defpackage.qu2
                public final void accept(Object obj) {
                    this.a.lambda$loadCanceled$2(fz8Var, p1aVar, (y8a) obj);
                }
            });
        }

        public void loadCompleted(final fz8 fz8Var, final p1a p1aVar) {
            dispatchEvent(new qu2() { // from class: t8a
                @Override // defpackage.qu2
                public final void accept(Object obj) {
                    this.a.lambda$loadCompleted$1(fz8Var, p1aVar, (y8a) obj);
                }
            });
        }

        public void loadError(final fz8 fz8Var, final p1a p1aVar, final IOException iOException, final boolean z) {
            dispatchEvent(new qu2() { // from class: u8a
                @Override // defpackage.qu2
                public final void accept(Object obj) {
                    this.a.lambda$loadError$3(fz8Var, p1aVar, iOException, z, (y8a) obj);
                }
            });
        }

        public void loadStarted(fz8 fz8Var, int i, int i2, @l1b androidx.media3.common.a aVar, int i3, @l1b Object obj, long j, long j2, int i4) {
            loadStarted(fz8Var, new p1a(i, i2, aVar, i3, obj, x8h.usToMs(j), x8h.usToMs(j2)), i4);
        }

        @Deprecated
        public void loadStarted(fz8 fz8Var, p1a p1aVar) {
            loadStarted(fz8Var, p1aVar, 0);
        }

        public void loadStarted(final fz8 fz8Var, final p1a p1aVar, final int i) {
            dispatchEvent(new qu2() { // from class: s8a
                @Override // defpackage.qu2
                public final void accept(Object obj) {
                    this.a.lambda$loadStarted$0(fz8Var, p1aVar, i, (y8a) obj);
                }
            });
        }
    }

    default void onDownstreamFormatChanged(int i, @l1b q8a.b bVar, p1a p1aVar) {
    }

    default void onLoadCanceled(int i, @l1b q8a.b bVar, fz8 fz8Var, p1a p1aVar) {
    }

    default void onLoadCompleted(int i, @l1b q8a.b bVar, fz8 fz8Var, p1a p1aVar) {
    }

    default void onLoadError(int i, @l1b q8a.b bVar, fz8 fz8Var, p1a p1aVar, IOException iOException, boolean z) {
    }

    default void onLoadStarted(int i, @l1b q8a.b bVar, fz8 fz8Var, p1a p1aVar, int i2) {
    }

    default void onUpstreamDiscarded(int i, q8a.b bVar, p1a p1aVar) {
    }
}
