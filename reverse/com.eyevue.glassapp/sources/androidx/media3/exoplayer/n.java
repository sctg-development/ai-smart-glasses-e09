package androidx.media3.exoplayer;

import android.util.Pair;
import defpackage.a9a;
import defpackage.fz8;
import defpackage.gcg;
import defpackage.gi9;
import defpackage.gn;
import defpackage.h1a;
import defpackage.h27;
import defpackage.hi9;
import defpackage.ijc;
import defpackage.l1b;
import defpackage.o4a;
import defpackage.p1a;
import defpackage.pn;
import defpackage.q49;
import defpackage.q8a;
import defpackage.r80;
import defpackage.uic;
import defpackage.use;
import defpackage.v0;
import defpackage.vj4;
import defpackage.x8h;
import defpackage.y8a;
import defpackage.zmg;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class n {
    public static final String m = "MediaSourceList";
    public final uic a;
    public final d e;
    public final pn h;
    public final h27 i;
    public boolean k;

    @l1b
    public zmg l;
    public use j = new use.a(0);
    public final IdentityHashMap<o4a, c> c = new IdentityHashMap<>();
    public final Map<Object, c> d = new HashMap();
    public final List<c> b = new ArrayList();
    public final HashMap<c, b> f = new HashMap<>();
    public final Set<c> g = new HashSet();

    public final class a implements y8a, vj4 {
        public final c a;

        public a(c cVar) {
            this.a = cVar;
        }

        @l1b
        private Pair<Integer, q8a.b> getEventParameters(int i, @l1b q8a.b bVar) {
            q8a.b bVar2 = null;
            if (bVar != null) {
                q8a.b mediaPeriodIdForChildMediaPeriodId = n.getMediaPeriodIdForChildMediaPeriodId(this.a, bVar);
                if (mediaPeriodIdForChildMediaPeriodId == null) {
                    return null;
                }
                bVar2 = mediaPeriodIdForChildMediaPeriodId;
            }
            return Pair.create(Integer.valueOf(n.getWindowIndexForChildWindowIndex(this.a, i)), bVar2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDownstreamFormatChanged$5(Pair pair, p1a p1aVar) {
            n.this.h.onDownstreamFormatChanged(((Integer) pair.first).intValue(), (q8a.b) pair.second, p1aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDrmKeysLoaded$7(Pair pair) {
            n.this.h.onDrmKeysLoaded(((Integer) pair.first).intValue(), (q8a.b) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDrmKeysRemoved$10(Pair pair) {
            n.this.h.onDrmKeysRemoved(((Integer) pair.first).intValue(), (q8a.b) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDrmKeysRestored$9(Pair pair) {
            n.this.h.onDrmKeysRestored(((Integer) pair.first).intValue(), (q8a.b) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDrmSessionAcquired$6(Pair pair, int i) {
            n.this.h.onDrmSessionAcquired(((Integer) pair.first).intValue(), (q8a.b) pair.second, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDrmSessionManagerError$8(Pair pair, Exception exc) {
            n.this.h.onDrmSessionManagerError(((Integer) pair.first).intValue(), (q8a.b) pair.second, exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDrmSessionReleased$11(Pair pair) {
            n.this.h.onDrmSessionReleased(((Integer) pair.first).intValue(), (q8a.b) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onLoadCanceled$2(Pair pair, fz8 fz8Var, p1a p1aVar) {
            n.this.h.onLoadCanceled(((Integer) pair.first).intValue(), (q8a.b) pair.second, fz8Var, p1aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onLoadCompleted$1(Pair pair, fz8 fz8Var, p1a p1aVar) {
            n.this.h.onLoadCompleted(((Integer) pair.first).intValue(), (q8a.b) pair.second, fz8Var, p1aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onLoadError$3(Pair pair, fz8 fz8Var, p1a p1aVar, IOException iOException, boolean z) {
            n.this.h.onLoadError(((Integer) pair.first).intValue(), (q8a.b) pair.second, fz8Var, p1aVar, iOException, z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onLoadStarted$0(Pair pair, fz8 fz8Var, p1a p1aVar, int i) {
            n.this.h.onLoadStarted(((Integer) pair.first).intValue(), (q8a.b) pair.second, fz8Var, p1aVar, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onUpstreamDiscarded$4(Pair pair, p1a p1aVar) {
            n.this.h.onUpstreamDiscarded(((Integer) pair.first).intValue(), (q8a.b) r80.checkNotNull((q8a.b) pair.second), p1aVar);
        }

        @Override // defpackage.y8a
        public void onDownstreamFormatChanged(int i, @l1b q8a.b bVar, final p1a p1aVar) {
            final Pair<Integer, q8a.b> eventParameters = getEventParameters(i, bVar);
            if (eventParameters != null) {
                n.this.i.post(new Runnable() { // from class: i9a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onDownstreamFormatChanged$5(eventParameters, p1aVar);
                    }
                });
            }
        }

        @Override // defpackage.vj4
        public void onDrmKeysLoaded(int i, @l1b q8a.b bVar) {
            final Pair<Integer, q8a.b> eventParameters = getEventParameters(i, bVar);
            if (eventParameters != null) {
                n.this.i.post(new Runnable() { // from class: n9a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onDrmKeysLoaded$7(eventParameters);
                    }
                });
            }
        }

        @Override // defpackage.vj4
        public void onDrmKeysRemoved(int i, @l1b q8a.b bVar) {
            final Pair<Integer, q8a.b> eventParameters = getEventParameters(i, bVar);
            if (eventParameters != null) {
                n.this.i.post(new Runnable() { // from class: g9a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onDrmKeysRemoved$10(eventParameters);
                    }
                });
            }
        }

        @Override // defpackage.vj4
        public void onDrmKeysRestored(int i, @l1b q8a.b bVar) {
            final Pair<Integer, q8a.b> eventParameters = getEventParameters(i, bVar);
            if (eventParameters != null) {
                n.this.i.post(new Runnable() { // from class: j9a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onDrmKeysRestored$9(eventParameters);
                    }
                });
            }
        }

        @Override // defpackage.vj4
        public void onDrmSessionAcquired(int i, @l1b q8a.b bVar, final int i2) {
            final Pair<Integer, q8a.b> eventParameters = getEventParameters(i, bVar);
            if (eventParameters != null) {
                n.this.i.post(new Runnable() { // from class: m9a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onDrmSessionAcquired$6(eventParameters, i2);
                    }
                });
            }
        }

        @Override // defpackage.vj4
        public void onDrmSessionManagerError(int i, @l1b q8a.b bVar, final Exception exc) {
            final Pair<Integer, q8a.b> eventParameters = getEventParameters(i, bVar);
            if (eventParameters != null) {
                n.this.i.post(new Runnable() { // from class: h9a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onDrmSessionManagerError$8(eventParameters, exc);
                    }
                });
            }
        }

        @Override // defpackage.vj4
        public void onDrmSessionReleased(int i, @l1b q8a.b bVar) {
            final Pair<Integer, q8a.b> eventParameters = getEventParameters(i, bVar);
            if (eventParameters != null) {
                n.this.i.post(new Runnable() { // from class: k9a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onDrmSessionReleased$11(eventParameters);
                    }
                });
            }
        }

        @Override // defpackage.y8a
        public void onLoadCanceled(int i, @l1b q8a.b bVar, final fz8 fz8Var, final p1a p1aVar) {
            final Pair<Integer, q8a.b> eventParameters = getEventParameters(i, bVar);
            if (eventParameters != null) {
                n.this.i.post(new Runnable() { // from class: f9a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onLoadCanceled$2(eventParameters, fz8Var, p1aVar);
                    }
                });
            }
        }

        @Override // defpackage.y8a
        public void onLoadCompleted(int i, @l1b q8a.b bVar, final fz8 fz8Var, final p1a p1aVar) {
            final Pair<Integer, q8a.b> eventParameters = getEventParameters(i, bVar);
            if (eventParameters != null) {
                n.this.i.post(new Runnable() { // from class: l9a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onLoadCompleted$1(eventParameters, fz8Var, p1aVar);
                    }
                });
            }
        }

        @Override // defpackage.y8a
        public void onLoadError(int i, @l1b q8a.b bVar, final fz8 fz8Var, final p1a p1aVar, final IOException iOException, final boolean z) {
            final Pair<Integer, q8a.b> eventParameters = getEventParameters(i, bVar);
            if (eventParameters != null) {
                n.this.i.post(new Runnable() { // from class: e9a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onLoadError$3(eventParameters, fz8Var, p1aVar, iOException, z);
                    }
                });
            }
        }

        @Override // defpackage.y8a
        public void onLoadStarted(int i, @l1b q8a.b bVar, final fz8 fz8Var, final p1a p1aVar, final int i2) {
            final Pair<Integer, q8a.b> eventParameters = getEventParameters(i, bVar);
            if (eventParameters != null) {
                n.this.i.post(new Runnable() { // from class: d9a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onLoadStarted$0(eventParameters, fz8Var, p1aVar, i2);
                    }
                });
            }
        }

        @Override // defpackage.y8a
        public void onUpstreamDiscarded(int i, @l1b q8a.b bVar, final p1a p1aVar) {
            final Pair<Integer, q8a.b> eventParameters = getEventParameters(i, bVar);
            if (eventParameters != null) {
                n.this.i.post(new Runnable() { // from class: c9a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onUpstreamDiscarded$4(eventParameters, p1aVar);
                    }
                });
            }
        }
    }

    public static final class b {
        public final q8a a;
        public final q8a.c b;
        public final a c;

        public b(q8a q8aVar, q8a.c cVar, a aVar) {
            this.a = q8aVar;
            this.b = cVar;
            this.c = aVar;
        }
    }

    public static final class c implements a9a {
        public final hi9 a;
        public int d;
        public boolean e;
        public final List<q8a.b> c = new ArrayList();
        public final Object b = new Object();

        public c(q8a q8aVar, boolean z) {
            this.a = new hi9(q8aVar, z);
        }

        @Override // defpackage.a9a
        public gcg getTimeline() {
            return this.a.getTimeline();
        }

        @Override // defpackage.a9a
        public Object getUid() {
            return this.b;
        }

        public void reset(int i) {
            this.d = i;
            this.e = false;
            this.c.clear();
        }
    }

    public interface d {
        void onPlaylistUpdateRequested();
    }

    public n(d dVar, pn pnVar, h27 h27Var, uic uicVar) {
        this.a = uicVar;
        this.e = dVar;
        this.h = pnVar;
        this.i = h27Var;
    }

    private void correctOffsets(int i, int i2) {
        while (i < this.b.size()) {
            this.b.get(i).d += i2;
            i++;
        }
    }

    private void disableChildSource(c cVar) {
        b bVar = this.f.get(cVar);
        if (bVar != null) {
            bVar.a.disable(bVar.b);
        }
    }

    private void disableUnusedMediaSources() {
        Iterator<c> it = this.g.iterator();
        while (it.hasNext()) {
            c next = it.next();
            if (next.c.isEmpty()) {
                disableChildSource(next);
                it.remove();
            }
        }
    }

    private void enableMediaSource(c cVar) {
        this.g.add(cVar);
        b bVar = this.f.get(cVar);
        if (bVar != null) {
            bVar.a.enable(bVar.b);
        }
    }

    private static Object getChildPeriodUid(Object obj) {
        return v0.getChildPeriodUidFromConcatenatedUid(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @l1b
    public static q8a.b getMediaPeriodIdForChildMediaPeriodId(c cVar, q8a.b bVar) {
        for (int i = 0; i < cVar.c.size(); i++) {
            if (cVar.c.get(i).d == bVar.d) {
                return bVar.copyWithPeriodUid(getPeriodUid(cVar, bVar.a));
            }
        }
        return null;
    }

    private static Object getMediaSourceHolderUid(Object obj) {
        return v0.getChildTimelineUidFromConcatenatedUid(obj);
    }

    private static Object getPeriodUid(c cVar, Object obj) {
        return v0.getConcatenatedUid(cVar.b, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getWindowIndexForChildWindowIndex(c cVar, int i) {
        return i + cVar.d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareChildSource$0(q8a q8aVar, gcg gcgVar) {
        this.e.onPlaylistUpdateRequested();
    }

    private void maybeReleaseChildSource(c cVar) {
        if (cVar.e && cVar.c.isEmpty()) {
            b bVar = (b) r80.checkNotNull(this.f.remove(cVar));
            bVar.a.releaseSource(bVar.b);
            bVar.a.removeEventListener(bVar.c);
            bVar.a.removeDrmEventListener(bVar.c);
            this.g.remove(cVar);
        }
    }

    private void prepareChildSource(c cVar) {
        hi9 hi9Var = cVar.a;
        q8a.c cVar2 = new q8a.c() { // from class: b9a
            @Override // q8a.c
            public final void onSourceInfoRefreshed(q8a q8aVar, gcg gcgVar) {
                this.a.lambda$prepareChildSource$0(q8aVar, gcgVar);
            }
        };
        a aVar = new a(cVar);
        this.f.put(cVar, new b(hi9Var, cVar2, aVar));
        hi9Var.addEventListener(x8h.createHandlerForCurrentOrMainLooper(), aVar);
        hi9Var.addDrmEventListener(x8h.createHandlerForCurrentOrMainLooper(), aVar);
        hi9Var.prepareSource(cVar2, this.l, this.a);
    }

    private void removeMediaSourcesInternal(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            c cVarRemove = this.b.remove(i3);
            this.d.remove(cVarRemove.b);
            correctOffsets(i3, -cVarRemove.a.getTimeline().getWindowCount());
            cVarRemove.e = true;
            if (this.k) {
                maybeReleaseChildSource(cVarRemove);
            }
        }
    }

    public gcg addMediaSources(int i, List<c> list, use useVar) {
        if (!list.isEmpty()) {
            this.j = useVar;
            for (int i2 = i; i2 < list.size() + i; i2++) {
                c cVar = list.get(i2 - i);
                if (i2 > 0) {
                    c cVar2 = this.b.get(i2 - 1);
                    cVar.reset(cVar2.d + cVar2.a.getTimeline().getWindowCount());
                } else {
                    cVar.reset(0);
                }
                correctOffsets(i2, cVar.a.getTimeline().getWindowCount());
                this.b.add(i2, cVar);
                this.d.put(cVar.b, cVar);
                if (this.k) {
                    prepareChildSource(cVar);
                    if (this.c.isEmpty()) {
                        this.g.add(cVar);
                    } else {
                        disableChildSource(cVar);
                    }
                }
            }
        }
        return createTimeline();
    }

    public gcg clear(@l1b use useVar) {
        if (useVar == null) {
            useVar = this.j.cloneAndClear();
        }
        this.j = useVar;
        removeMediaSourcesInternal(0, getSize());
        return createTimeline();
    }

    public o4a createPeriod(q8a.b bVar, gn gnVar, long j) {
        Object mediaSourceHolderUid = getMediaSourceHolderUid(bVar.a);
        q8a.b bVarCopyWithPeriodUid = bVar.copyWithPeriodUid(getChildPeriodUid(bVar.a));
        c cVar = (c) r80.checkNotNull(this.d.get(mediaSourceHolderUid));
        enableMediaSource(cVar);
        cVar.c.add(bVarCopyWithPeriodUid);
        gi9 gi9VarCreatePeriod = cVar.a.createPeriod(bVarCopyWithPeriodUid, gnVar, j);
        this.c.put(gi9VarCreatePeriod, cVar);
        disableUnusedMediaSources();
        return gi9VarCreatePeriod;
    }

    public gcg createTimeline() {
        if (this.b.isEmpty()) {
            return gcg.a;
        }
        int windowCount = 0;
        for (int i = 0; i < this.b.size(); i++) {
            c cVar = this.b.get(i);
            cVar.d = windowCount;
            windowCount += cVar.a.getTimeline().getWindowCount();
        }
        return new ijc(this.b, this.j);
    }

    public use getShuffleOrder() {
        return this.j;
    }

    public int getSize() {
        return this.b.size();
    }

    public boolean isPrepared() {
        return this.k;
    }

    public gcg moveMediaSource(int i, int i2, use useVar) {
        return moveMediaSourceRange(i, i + 1, i2, useVar);
    }

    public gcg moveMediaSourceRange(int i, int i2, int i3, use useVar) {
        r80.checkArgument(i >= 0 && i <= i2 && i2 <= getSize() && i3 >= 0);
        this.j = useVar;
        if (i == i2 || i == i3) {
            return createTimeline();
        }
        int iMin = Math.min(i, i3);
        int iMax = Math.max(((i2 - i) + i3) - 1, i2 - 1);
        int windowCount = this.b.get(iMin).d;
        x8h.moveItems(this.b, i, i2, i3);
        while (iMin <= iMax) {
            c cVar = this.b.get(iMin);
            cVar.d = windowCount;
            windowCount += cVar.a.getTimeline().getWindowCount();
            iMin++;
        }
        return createTimeline();
    }

    public void prepare(@l1b zmg zmgVar) {
        r80.checkState(!this.k);
        this.l = zmgVar;
        for (int i = 0; i < this.b.size(); i++) {
            c cVar = this.b.get(i);
            prepareChildSource(cVar);
            this.g.add(cVar);
        }
        this.k = true;
    }

    public void release() {
        for (b bVar : this.f.values()) {
            try {
                bVar.a.releaseSource(bVar.b);
            } catch (RuntimeException e) {
                q49.e(m, "Failed to release child source.", e);
            }
            bVar.a.removeEventListener(bVar.c);
            bVar.a.removeDrmEventListener(bVar.c);
        }
        this.f.clear();
        this.g.clear();
        this.k = false;
    }

    public void releasePeriod(o4a o4aVar) {
        c cVar = (c) r80.checkNotNull(this.c.remove(o4aVar));
        cVar.a.releasePeriod(o4aVar);
        cVar.c.remove(((gi9) o4aVar).a);
        if (!this.c.isEmpty()) {
            disableUnusedMediaSources();
        }
        maybeReleaseChildSource(cVar);
    }

    public gcg removeMediaSourceRange(int i, int i2, use useVar) {
        r80.checkArgument(i >= 0 && i <= i2 && i2 <= getSize());
        this.j = useVar;
        removeMediaSourcesInternal(i, i2);
        return createTimeline();
    }

    public gcg setMediaSources(List<c> list, use useVar) {
        removeMediaSourcesInternal(0, this.b.size());
        return addMediaSources(this.b.size(), list, useVar);
    }

    public gcg setShuffleOrder(use useVar) {
        int size = getSize();
        if (useVar.getLength() != size) {
            useVar = useVar.cloneAndClear().cloneAndInsert(0, size);
        }
        this.j = useVar;
        return createTimeline();
    }

    public gcg updateMediaSourcesWithMediaItems(int i, int i2, List<h1a> list) {
        r80.checkArgument(i >= 0 && i <= i2 && i2 <= getSize());
        r80.checkArgument(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            this.b.get(i3).a.updateMediaItem(list.get(i3 - i));
        }
        return createTimeline();
    }
}
