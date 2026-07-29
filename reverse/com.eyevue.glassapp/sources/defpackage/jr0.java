package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class jr0<T, PreloadStatusT> {
    public final Object a = new Object();
    public final Comparator<T> b;
    public final iyf<T, PreloadStatusT> c;
    public final q8a.a d;
    public final yx8<csc> e;
    public final Map<h1a, jr0<T, PreloadStatusT>.b> f;
    public final Handler g;

    @k07("lock")
    public final PriorityQueue<jr0<T, PreloadStatusT>.b> h;

    @k07("lock")
    @l1b
    public PreloadStatusT i;

    public static abstract class a<T, PreloadStatusT> {
        public final Comparator<T> a;
        public final iyf<T, PreloadStatusT> b;
        public qqf<q8a.a> c;

        public a(Comparator<T> comparator, iyf<T, PreloadStatusT> iyfVar, qqf<q8a.a> qqfVar) {
            this.a = comparator;
            this.b = iyfVar;
            this.c = qqfVar;
        }

        public abstract jr0<T, PreloadStatusT> build();
    }

    public final class b implements Comparable<jr0<T, PreloadStatusT>.b> {
        public final q8a a;
        public final T b;

        public b(q8a q8aVar, T t) {
            this.a = q8aVar;
            this.b = t;
        }

        @Override // java.lang.Comparable
        public int compareTo(jr0<T, PreloadStatusT>.b bVar) {
            return jr0.this.b.compare(this.b, bVar.b);
        }
    }

    public jr0(Comparator<T> comparator, iyf<T, PreloadStatusT> iyfVar, q8a.a aVar) {
        Handler handlerCreateHandlerForCurrentOrMainLooper = x8h.createHandlerForCurrentOrMainLooper();
        this.g = handlerCreateHandlerForCurrentOrMainLooper;
        this.b = comparator;
        this.c = iyfVar;
        this.d = aVar;
        this.e = new yx8<>(handlerCreateHandlerForCurrentOrMainLooper.getLooper(), v22.a, new yx8.b() { // from class: ir0
            @Override // yx8.b
            public final void invoke(Object obj, sr5 sr5Var) {
                jr0.lambda$new$0((csc) obj, sr5Var);
            }
        });
        this.f = new HashMap();
        this.h = new PriorityQueue<>();
    }

    @k07("lock")
    private boolean isPreloading(q8a q8aVar) {
        return !this.h.isEmpty() && ((b) r80.checkNotNull(this.h.peek())).a == q8aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$0(csc cscVar, sr5 sr5Var) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onPreloadCompleted$1(q8a q8aVar, csc cscVar) {
        cscVar.onCompleted(q8aVar.getMediaItem());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPreloadCompleted$2(final q8a q8aVar) {
        this.e.sendEvent(-1, new yx8.a() { // from class: dr0
            @Override // yx8.a
            public final void invoke(Object obj) {
                jr0.lambda$onPreloadCompleted$1(q8aVar, (csc) obj);
            }
        });
        lambda$onPreloadSkipped$5(q8aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPreloadError$4(final bsc bscVar, q8a q8aVar) {
        this.e.sendEvent(-1, new yx8.a() { // from class: er0
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((csc) obj).onError(bscVar);
            }
        });
        lambda$onPreloadSkipped$5(q8aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: maybeAdvanceToNextSource, reason: merged with bridge method [inline-methods] */
    public void lambda$onPreloadSkipped$5(q8a q8aVar) {
        synchronized (this.a) {
            try {
                if (isPreloading(q8aVar)) {
                    do {
                        this.h.poll();
                        if (this.h.isEmpty()) {
                            break;
                        }
                    } while (!maybeStartPreloadNextSource());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @k07("lock")
    private boolean maybeStartPreloadNextSource() {
        if (!o()) {
            return false;
        }
        b bVar = (b) r80.checkNotNull(this.h.peek());
        PreloadStatusT targetPreloadStatus = this.c.getTargetPreloadStatus(bVar.b);
        this.i = targetPreloadStatus;
        l(bVar.a, targetPreloadStatus);
        return true;
    }

    private void verifyApplicationThread() {
        if (Looper.myLooper() != this.g.getLooper()) {
            throw new IllegalStateException("Preload manager is accessed on the wrong thread.");
        }
    }

    public final void add(h1a h1aVar, T t) {
        add(this.d.createMediaSource(h1aVar), t);
    }

    public void addListener(csc cscVar) {
        this.e.add(cscVar);
    }

    public void clearListeners() {
        verifyApplicationThread();
        this.e.clear();
    }

    public q8a createMediaSourceForPreloading(q8a q8aVar) {
        return q8aVar;
    }

    public abstract void g(q8a q8aVar);

    @l1b
    public final q8a getMediaSource(h1a h1aVar) {
        if (this.f.containsKey(h1aVar)) {
            return this.f.get(h1aVar).a;
        }
        return null;
    }

    public final int getSourceCount() {
        return this.f.size();
    }

    @l1b
    public final PreloadStatusT h(q8a q8aVar) {
        synchronized (this.a) {
            try {
                if (!isPreloading(q8aVar)) {
                    return null;
                }
                return this.i;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(final q8a q8aVar) {
        synchronized (this.a) {
            try {
                if (isPreloading(q8aVar)) {
                    this.g.post(new Runnable() { // from class: fr0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.lambda$onPreloadCompleted$2(q8aVar);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void invalidate() {
        synchronized (this.a) {
            try {
                this.h.clear();
                this.h.addAll(this.f.values());
                while (!this.h.isEmpty() && !maybeStartPreloadNextSource()) {
                    this.h.poll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(final bsc bscVar, final q8a q8aVar) {
        synchronized (this.a) {
            try {
                if (isPreloading(q8aVar)) {
                    this.g.post(new Runnable() { // from class: hr0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.lambda$onPreloadError$4(bscVar, q8aVar);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k(final q8a q8aVar) {
        synchronized (this.a) {
            try {
                if (isPreloading(q8aVar)) {
                    x8h.postOrRun(this.g, new Runnable() { // from class: gr0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.lambda$onPreloadSkipped$5(q8aVar);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void l(q8a q8aVar, @l1b PreloadStatusT preloadstatust);

    public void m() {
    }

    public abstract void n(q8a q8aVar);

    public boolean o() {
        return true;
    }

    public final void release() {
        reset();
        m();
        clearListeners();
    }

    public final boolean remove(h1a h1aVar) {
        if (!this.f.containsKey(h1aVar)) {
            return false;
        }
        q8a q8aVar = this.f.get(h1aVar).a;
        this.f.remove(h1aVar);
        n(q8aVar);
        return true;
    }

    public void removeListener(csc cscVar) {
        verifyApplicationThread();
        this.e.remove(cscVar);
    }

    public final void reset() {
        Iterator<jr0<T, PreloadStatusT>.b> it = this.f.values().iterator();
        while (it.hasNext()) {
            n(it.next().a);
        }
        this.f.clear();
        synchronized (this.a) {
            this.h.clear();
            this.i = null;
        }
    }

    public final void add(q8a q8aVar, T t) {
        q8a q8aVarCreateMediaSourceForPreloading = createMediaSourceForPreloading(q8aVar);
        this.f.put(q8aVarCreateMediaSourceForPreloading.getMediaItem(), new b(q8aVarCreateMediaSourceForPreloading, t));
    }

    public final boolean remove(q8a q8aVar) {
        h1a mediaItem = q8aVar.getMediaItem();
        if (!this.f.containsKey(mediaItem) || q8aVar != this.f.get(mediaItem).a) {
            return false;
        }
        this.f.remove(mediaItem);
        n(q8aVar);
        return true;
    }
}
