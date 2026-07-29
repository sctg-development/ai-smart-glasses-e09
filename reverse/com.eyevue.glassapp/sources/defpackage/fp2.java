package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@f4h
@Deprecated
public final class fp2 extends dn2<e> {
    public static final int l1 = 1;
    public static final int m1 = 2;
    public static final int n1 = 3;
    public static final int o1 = 4;
    public static final int p1 = 5;
    public static final int q1 = 6;
    public static final h1a r1 = new h1a.c().setUri(Uri.EMPTY).build();

    @k07("this")
    public final List<e> L;

    @k07("this")
    public final Set<d> M;

    @k07("this")
    @l1b
    public Handler N;
    public final List<e> Q;
    public final IdentityHashMap<o4a, e> X;
    public final Map<Object, e> Y;
    public final Set<e> Z;
    public final boolean g1;
    public final boolean h1;
    public boolean i1;
    public Set<d> j1;
    public use k1;

    public static final class b extends v0 {
        public final int h;
        public final int i;
        public final int[] j;
        public final int[] k;
        public final gcg[] l;
        public final Object[] m;
        public final HashMap<Object, Integer> n;

        public b(Collection<e> collection, use useVar, boolean z) {
            super(z, useVar);
            int size = collection.size();
            this.j = new int[size];
            this.k = new int[size];
            this.l = new gcg[size];
            this.m = new Object[size];
            this.n = new HashMap<>();
            int windowCount = 0;
            int periodCount = 0;
            int i = 0;
            for (e eVar : collection) {
                this.l[i] = eVar.a.getTimeline();
                this.k[i] = windowCount;
                this.j[i] = periodCount;
                windowCount += this.l[i].getWindowCount();
                periodCount += this.l[i].getPeriodCount();
                Object[] objArr = this.m;
                Object obj = eVar.b;
                objArr[i] = obj;
                this.n.put(obj, Integer.valueOf(i));
                i++;
            }
            this.h = windowCount;
            this.i = periodCount;
        }

        @Override // defpackage.v0
        public int a(Object obj) {
            Integer num = this.n.get(obj);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        @Override // defpackage.v0
        public int b(int i) {
            return x8h.binarySearchFloor(this.k, i + 1, false, false);
        }

        @Override // defpackage.v0
        public Object c(int i) {
            return this.m[i];
        }

        @Override // defpackage.v0
        public int d(int i) {
            return this.j[i];
        }

        @Override // defpackage.v0
        public int e(int i) {
            return this.k[i];
        }

        @Override // defpackage.v0
        public gcg f(int i) {
            return this.l[i];
        }

        @Override // defpackage.v0
        public int getChildIndexByPeriodIndex(int i) {
            return x8h.binarySearchFloor(this.j, i + 1, false, false);
        }

        @Override // defpackage.gcg
        public int getPeriodCount() {
            return this.i;
        }

        @Override // defpackage.gcg
        public int getWindowCount() {
            return this.h;
        }
    }

    public static final class c extends dq0 {
        private c() {
        }

        @Override // defpackage.q8a
        public o4a createPeriod(q8a.b bVar, gn gnVar, long j) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.q8a
        public h1a getMediaItem() {
            return fp2.r1;
        }

        @Override // defpackage.dq0
        public void l(@l1b zmg zmgVar) {
        }

        @Override // defpackage.q8a
        public void maybeThrowSourceInfoRefreshError() {
        }

        @Override // defpackage.q8a
        public void releasePeriod(o4a o4aVar) {
        }

        @Override // defpackage.dq0
        public void releaseSourceInternal() {
        }
    }

    public static final class d {
        public final Handler a;
        public final Runnable b;

        public d(Handler handler, Runnable runnable) {
            this.a = handler;
            this.b = runnable;
        }

        public void dispatch() {
            this.a.post(this.b);
        }
    }

    public static final class e {
        public final hi9 a;
        public int d;
        public int e;
        public boolean f;
        public final List<q8a.b> c = new ArrayList();
        public final Object b = new Object();

        public e(q8a q8aVar, boolean z) {
            this.a = new hi9(q8aVar, z);
        }

        public void reset(int i, int i2) {
            this.d = i;
            this.e = i2;
            this.f = false;
            this.c.clear();
        }
    }

    public static final class f<T> {
        public final int a;
        public final T b;

        @l1b
        public final d c;

        public f(int i, T t, @l1b d dVar) {
            this.a = i;
            this.b = t;
            this.c = dVar;
        }
    }

    public fp2(q8a... q8aVarArr) {
        this(false, q8aVarArr);
    }

    private void addMediaSourceInternal(int i, e eVar) {
        if (i > 0) {
            e eVar2 = this.Q.get(i - 1);
            eVar.reset(i, eVar2.e + eVar2.a.getTimeline().getWindowCount());
        } else {
            eVar.reset(i, 0);
        }
        correctOffsets(i, 1, eVar.a.getTimeline().getWindowCount());
        this.Q.add(i, eVar);
        this.Y.put(eVar.b, eVar);
        v(eVar, eVar.a);
        if (j() && this.X.isEmpty()) {
            this.Z.add(eVar);
        } else {
            p(eVar);
        }
    }

    private void addMediaSourcesInternal(int i, Collection<e> collection) {
        Iterator<e> it = collection.iterator();
        while (it.hasNext()) {
            addMediaSourceInternal(i, it.next());
            i++;
        }
    }

    @k07("this")
    private void addPublicMediaSources(int i, Collection<q8a> collection, @l1b Handler handler, @l1b Runnable runnable) {
        r80.checkArgument((handler == null) == (runnable == null));
        Handler handler2 = this.N;
        Iterator<q8a> it = collection.iterator();
        while (it.hasNext()) {
            r80.checkNotNull(it.next());
        }
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<q8a> it2 = collection.iterator();
        while (it2.hasNext()) {
            arrayList.add(new e(it2.next(), this.h1));
        }
        this.L.addAll(i, arrayList);
        if (handler2 != null && !collection.isEmpty()) {
            handler2.obtainMessage(1, new f(i, arrayList, createOnCompletionAction(handler, runnable))).sendToTarget();
        } else {
            if (runnable == null || handler == null) {
                return;
            }
            handler.post(runnable);
        }
    }

    private void correctOffsets(int i, int i2, int i3) {
        while (i < this.Q.size()) {
            e eVar = this.Q.get(i);
            eVar.d += i2;
            eVar.e += i3;
            i++;
        }
    }

    @k07("this")
    @l1b
    private d createOnCompletionAction(@l1b Handler handler, @l1b Runnable runnable) {
        if (handler == null || runnable == null) {
            return null;
        }
        d dVar = new d(handler, runnable);
        this.M.add(dVar);
        return dVar;
    }

    private void disableUnusedMediaSources() {
        Iterator<e> it = this.Z.iterator();
        while (it.hasNext()) {
            e next = it.next();
            if (next.c.isEmpty()) {
                p(next);
                it.remove();
            }
        }
    }

    private synchronized void dispatchOnCompletionActions(Set<d> set) {
        try {
            Iterator<d> it = set.iterator();
            while (it.hasNext()) {
                it.next().dispatch();
            }
            this.M.removeAll(set);
        } catch (Throwable th) {
            throw th;
        }
    }

    private void enableMediaSource(e eVar) {
        this.Z.add(eVar);
        q(eVar);
    }

    private static Object getChildPeriodUid(Object obj) {
        return v0.getChildPeriodUidFromConcatenatedUid(obj);
    }

    private static Object getMediaSourceHolderUid(Object obj) {
        return v0.getChildTimelineUidFromConcatenatedUid(obj);
    }

    private static Object getPeriodUid(e eVar, Object obj) {
        return v0.getConcatenatedUid(eVar.b, obj);
    }

    private Handler getPlaybackThreadHandlerOnPlaybackThread() {
        return (Handler) r80.checkNotNull(this.N);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 1:
                f fVar = (f) x8h.castNonNull(message.obj);
                this.k1 = this.k1.cloneAndInsert(fVar.a, ((Collection) fVar.b).size());
                addMediaSourcesInternal(fVar.a, (Collection) fVar.b);
                scheduleTimelineUpdate(fVar.c);
                return true;
            case 2:
                f fVar2 = (f) x8h.castNonNull(message.obj);
                int i = fVar2.a;
                int iIntValue = ((Integer) fVar2.b).intValue();
                if (i == 0 && iIntValue == this.k1.getLength()) {
                    this.k1 = this.k1.cloneAndClear();
                } else {
                    this.k1 = this.k1.cloneAndRemove(i, iIntValue);
                }
                for (int i2 = iIntValue - 1; i2 >= i; i2--) {
                    removeMediaSourceInternal(i2);
                }
                scheduleTimelineUpdate(fVar2.c);
                return true;
            case 3:
                f fVar3 = (f) x8h.castNonNull(message.obj);
                use useVar = this.k1;
                int i3 = fVar3.a;
                use useVarCloneAndRemove = useVar.cloneAndRemove(i3, i3 + 1);
                this.k1 = useVarCloneAndRemove;
                this.k1 = useVarCloneAndRemove.cloneAndInsert(((Integer) fVar3.b).intValue(), 1);
                moveMediaSourceInternal(fVar3.a, ((Integer) fVar3.b).intValue());
                scheduleTimelineUpdate(fVar3.c);
                return true;
            case 4:
                f fVar4 = (f) x8h.castNonNull(message.obj);
                this.k1 = (use) fVar4.b;
                scheduleTimelineUpdate(fVar4.c);
                return true;
            case 5:
                updateTimelineAndScheduleOnCompletionActions();
                return true;
            case 6:
                dispatchOnCompletionActions((Set) x8h.castNonNull(message.obj));
                return true;
            default:
                throw new IllegalStateException();
        }
    }

    private void maybeReleaseChildSource(e eVar) {
        if (eVar.f && eVar.c.isEmpty()) {
            this.Z.remove(eVar);
            w(eVar);
        }
    }

    private void moveMediaSourceInternal(int i, int i2) {
        int iMin = Math.min(i, i2);
        int iMax = Math.max(i, i2);
        int windowCount = this.Q.get(iMin).e;
        List<e> list = this.Q;
        list.add(i2, list.remove(i));
        while (iMin <= iMax) {
            e eVar = this.Q.get(iMin);
            eVar.d = iMin;
            eVar.e = windowCount;
            windowCount += eVar.a.getTimeline().getWindowCount();
            iMin++;
        }
    }

    @k07("this")
    private void movePublicMediaSource(int i, int i2, @l1b Handler handler, @l1b Runnable runnable) {
        r80.checkArgument((handler == null) == (runnable == null));
        Handler handler2 = this.N;
        List<e> list = this.L;
        list.add(i2, list.remove(i));
        if (handler2 != null) {
            handler2.obtainMessage(3, new f(i, Integer.valueOf(i2), createOnCompletionAction(handler, runnable))).sendToTarget();
        } else {
            if (runnable == null || handler == null) {
                return;
            }
            handler.post(runnable);
        }
    }

    private void removeMediaSourceInternal(int i) {
        e eVarRemove = this.Q.remove(i);
        this.Y.remove(eVarRemove.b);
        correctOffsets(i, -1, -eVarRemove.a.getTimeline().getWindowCount());
        eVarRemove.f = true;
        maybeReleaseChildSource(eVarRemove);
    }

    @k07("this")
    private void removePublicMediaSources(int i, int i2, @l1b Handler handler, @l1b Runnable runnable) {
        r80.checkArgument((handler == null) == (runnable == null));
        Handler handler2 = this.N;
        x8h.removeRange(this.L, i, i2);
        if (handler2 != null) {
            handler2.obtainMessage(2, new f(i, Integer.valueOf(i2), createOnCompletionAction(handler, runnable))).sendToTarget();
        } else {
            if (runnable == null || handler == null) {
                return;
            }
            handler.post(runnable);
        }
    }

    private void scheduleTimelineUpdate() {
        scheduleTimelineUpdate(null);
    }

    @k07("this")
    private void setPublicShuffleOrder(use useVar, @l1b Handler handler, @l1b Runnable runnable) {
        r80.checkArgument((handler == null) == (runnable == null));
        Handler handler2 = this.N;
        if (handler2 != null) {
            int size = getSize();
            if (useVar.getLength() != size) {
                useVar = useVar.cloneAndClear().cloneAndInsert(0, size);
            }
            handler2.obtainMessage(4, new f(0, useVar, createOnCompletionAction(handler, runnable))).sendToTarget();
            return;
        }
        if (useVar.getLength() > 0) {
            useVar = useVar.cloneAndClear();
        }
        this.k1 = useVar;
        if (runnable == null || handler == null) {
            return;
        }
        handler.post(runnable);
    }

    private void updateMediaSourceInternal(e eVar, gcg gcgVar) {
        if (eVar.d + 1 < this.Q.size()) {
            int windowCount = gcgVar.getWindowCount() - (this.Q.get(eVar.d + 1).e - eVar.e);
            if (windowCount != 0) {
                correctOffsets(eVar.d + 1, 0, windowCount);
            }
        }
        scheduleTimelineUpdate();
    }

    private void updateTimelineAndScheduleOnCompletionActions() {
        this.i1 = false;
        Set<d> set = this.j1;
        this.j1 = new HashSet();
        m(new b(this.Q, this.k1, this.g1));
        getPlaybackThreadHandlerOnPlaybackThread().obtainMessage(6, set).sendToTarget();
    }

    @Override // defpackage.dn2
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public int t(e eVar, int i) {
        return i + eVar.e;
    }

    @Override // defpackage.dn2
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public void lambda$prepareChildSource$0(e eVar, q8a q8aVar, gcg gcgVar) {
        updateMediaSourceInternal(eVar, gcgVar);
    }

    public synchronized void addMediaSource(q8a q8aVar) {
        addMediaSource(this.L.size(), q8aVar);
    }

    public synchronized void addMediaSources(Collection<q8a> collection) {
        addPublicMediaSources(this.L.size(), collection, null, null);
    }

    public synchronized void clear() {
        removeMediaSourceRange(0, getSize());
    }

    @Override // defpackage.q8a
    public o4a createPeriod(q8a.b bVar, gn gnVar, long j) {
        Object mediaSourceHolderUid = getMediaSourceHolderUid(bVar.a);
        q8a.b bVarCopyWithPeriodUid = bVar.copyWithPeriodUid(getChildPeriodUid(bVar.a));
        e eVar = this.Y.get(mediaSourceHolderUid);
        if (eVar == null) {
            eVar = new e(new c(), this.h1);
            eVar.f = true;
            v(eVar, eVar.a);
        }
        enableMediaSource(eVar);
        eVar.c.add(bVarCopyWithPeriodUid);
        gi9 gi9VarCreatePeriod = eVar.a.createPeriod(bVarCopyWithPeriodUid, gnVar, j);
        this.X.put(gi9VarCreatePeriod, eVar);
        disableUnusedMediaSources();
        return gi9VarCreatePeriod;
    }

    @Override // defpackage.dn2, defpackage.dq0
    public void g() {
        super.g();
        this.Z.clear();
    }

    @Override // defpackage.q8a
    public synchronized gcg getInitialTimeline() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return new b(this.L, this.k1.getLength() != this.L.size() ? this.k1.cloneAndClear().cloneAndInsert(0, this.L.size()) : this.k1, this.g1);
    }

    @Override // defpackage.q8a
    public h1a getMediaItem() {
        return r1;
    }

    public synchronized q8a getMediaSource(int i) {
        return this.L.get(i).a;
    }

    public synchronized int getSize() {
        return this.L.size();
    }

    @Override // defpackage.dn2, defpackage.dq0
    public void h() {
    }

    @Override // defpackage.q8a
    public boolean isSingleWindow() {
        return false;
    }

    @Override // defpackage.dn2, defpackage.dq0
    public synchronized void l(@l1b zmg zmgVar) {
        try {
            super.l(zmgVar);
            this.N = new Handler(new Handler.Callback() { // from class: ep2
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    return this.a.handleMessage(message);
                }
            });
            if (this.L.isEmpty()) {
                updateTimelineAndScheduleOnCompletionActions();
            } else {
                this.k1 = this.k1.cloneAndInsert(0, this.L.size());
                addMediaSourcesInternal(0, this.L);
                scheduleTimelineUpdate();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void moveMediaSource(int i, int i2) {
        movePublicMediaSource(i, i2, null, null);
    }

    @Override // defpackage.q8a
    public void releasePeriod(o4a o4aVar) {
        e eVar = (e) r80.checkNotNull(this.X.remove(o4aVar));
        eVar.a.releasePeriod(o4aVar);
        eVar.c.remove(((gi9) o4aVar).a);
        if (!this.X.isEmpty()) {
            disableUnusedMediaSources();
        }
        maybeReleaseChildSource(eVar);
    }

    @Override // defpackage.dn2, defpackage.dq0
    public synchronized void releaseSourceInternal() {
        try {
            super.releaseSourceInternal();
            this.Q.clear();
            this.Z.clear();
            this.Y.clear();
            this.k1 = this.k1.cloneAndClear();
            Handler handler = this.N;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                this.N = null;
            }
            this.i1 = false;
            this.j1.clear();
            dispatchOnCompletionActions(this.M);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized q8a removeMediaSource(int i) {
        q8a mediaSource;
        mediaSource = getMediaSource(i);
        removePublicMediaSources(i, i + 1, null, null);
        return mediaSource;
    }

    public synchronized void removeMediaSourceRange(int i, int i2) {
        removePublicMediaSources(i, i2, null, null);
    }

    public synchronized void setShuffleOrder(use useVar) {
        setPublicShuffleOrder(useVar, null, null);
    }

    @Override // defpackage.dn2
    @l1b
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public q8a.b r(e eVar, q8a.b bVar) {
        for (int i = 0; i < eVar.c.size(); i++) {
            if (eVar.c.get(i).d == bVar.d) {
                return bVar.copyWithPeriodUid(getPeriodUid(eVar, bVar.a));
            }
        }
        return null;
    }

    public fp2(boolean z, q8a... q8aVarArr) {
        this(z, new use.a(0), q8aVarArr);
    }

    private void scheduleTimelineUpdate(@l1b d dVar) {
        if (!this.i1) {
            getPlaybackThreadHandlerOnPlaybackThread().obtainMessage(5).sendToTarget();
            this.i1 = true;
        }
        if (dVar != null) {
            this.j1.add(dVar);
        }
    }

    public fp2(boolean z, use useVar, q8a... q8aVarArr) {
        this(z, false, useVar, q8aVarArr);
    }

    public synchronized void addMediaSource(q8a q8aVar, Handler handler, Runnable runnable) {
        addMediaSource(this.L.size(), q8aVar, handler, runnable);
    }

    public synchronized void clear(Handler handler, Runnable runnable) {
        removeMediaSourceRange(0, getSize(), handler, runnable);
    }

    public synchronized void moveMediaSource(int i, int i2, Handler handler, Runnable runnable) {
        movePublicMediaSource(i, i2, handler, runnable);
    }

    public synchronized void removeMediaSourceRange(int i, int i2, Handler handler, Runnable runnable) {
        removePublicMediaSources(i, i2, handler, runnable);
    }

    public synchronized void setShuffleOrder(use useVar, Handler handler, Runnable runnable) {
        setPublicShuffleOrder(useVar, handler, runnable);
    }

    public fp2(boolean z, boolean z2, use useVar, q8a... q8aVarArr) {
        for (q8a q8aVar : q8aVarArr) {
            r80.checkNotNull(q8aVar);
        }
        this.k1 = useVar.getLength() > 0 ? useVar.cloneAndClear() : useVar;
        this.X = new IdentityHashMap<>();
        this.Y = new HashMap();
        this.L = new ArrayList();
        this.Q = new ArrayList();
        this.j1 = new HashSet();
        this.M = new HashSet();
        this.Z = new HashSet();
        this.g1 = z;
        this.h1 = z2;
        addMediaSources(Arrays.asList(q8aVarArr));
    }

    public synchronized q8a removeMediaSource(int i, Handler handler, Runnable runnable) {
        q8a mediaSource;
        mediaSource = getMediaSource(i);
        removePublicMediaSources(i, i + 1, handler, runnable);
        return mediaSource;
    }

    public synchronized void addMediaSource(int i, q8a q8aVar) {
        addPublicMediaSources(i, Collections.singletonList(q8aVar), null, null);
    }

    public synchronized void addMediaSources(Collection<q8a> collection, Handler handler, Runnable runnable) {
        addPublicMediaSources(this.L.size(), collection, handler, runnable);
    }

    public synchronized void addMediaSources(int i, Collection<q8a> collection) {
        addPublicMediaSources(i, collection, null, null);
    }

    public synchronized void addMediaSource(int i, q8a q8aVar, Handler handler, Runnable runnable) {
        addPublicMediaSources(i, Collections.singletonList(q8aVar), handler, runnable);
    }

    public synchronized void addMediaSources(int i, Collection<q8a> collection, Handler handler, Runnable runnable) {
        addPublicMediaSources(i, collection, handler, runnable);
    }
}
