package defpackage;

import android.text.TextUtils;
import androidx.lifecycle.q;
import androidx.work.ArrayCreatingInputMerger;
import androidx.work.impl.workers.CombineContinuationsWorker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class swh extends rwh {
    public static final String j = u59.tagWithPrefix("WorkContinuationImpl");
    public final cxh a;
    public final String b;
    public final j15 c;
    public final List<? extends oxh> d;
    public final List<String> e;
    public final List<String> f;
    public final List<swh> g;
    public boolean h;
    public zob i;

    public swh(@kya cxh workManagerImpl, @kya List<? extends oxh> work) {
        this(workManagerImpl, null, j15.KEEP, work, null);
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public static Set<String> prerequisitesFor(swh continuation) {
        HashSet hashSet = new HashSet();
        List<swh> parents = continuation.getParents();
        if (parents != null && !parents.isEmpty()) {
            Iterator<swh> it = parents.iterator();
            while (it.hasNext()) {
                hashSet.addAll(it.next().getIds());
            }
        }
        return hashSet;
    }

    @Override // defpackage.rwh
    @kya
    public rwh a(@kya List<rwh> continuations) {
        gob gobVarBuild = new gob.a(CombineContinuationsWorker.class).setInputMerger(ArrayCreatingInputMerger.class).build();
        ArrayList arrayList = new ArrayList(continuations.size());
        Iterator<rwh> it = continuations.iterator();
        while (it.hasNext()) {
            arrayList.add((swh) it.next());
        }
        return new swh(this.a, null, j15.KEEP, Collections.singletonList(gobVarBuild), arrayList);
    }

    @Override // defpackage.rwh
    @kya
    public zob enqueue() {
        if (this.h) {
            u59.get().warning(j, String.format("Already enqueued work ids (%s)", TextUtils.join(", ", this.e)), new Throwable[0]);
        } else {
            fu4 fu4Var = new fu4(this);
            this.a.getWorkTaskExecutor().executeOnBackgroundThread(fu4Var);
            this.i = fu4Var.getOperation();
        }
        return this.i;
    }

    public List<String> getAllIds() {
        return this.f;
    }

    public j15 getExistingWorkPolicy() {
        return this.c;
    }

    @kya
    public List<String> getIds() {
        return this.e;
    }

    @l1b
    public String getName() {
        return this.b;
    }

    public List<swh> getParents() {
        return this.g;
    }

    @kya
    public List<? extends oxh> getWork() {
        return this.d;
    }

    @Override // defpackage.rwh
    @kya
    public lx8<List<wwh>> getWorkInfos() {
        mhf<List<wwh>> mhfVarForStringIds = mhf.forStringIds(this.a, this.f);
        this.a.getWorkTaskExecutor().executeOnBackgroundThread(mhfVarForStringIds);
        return mhfVarForStringIds.getFuture();
    }

    @Override // defpackage.rwh
    @kya
    public q<List<wwh>> getWorkInfosLiveData() {
        return this.a.a(this.f);
    }

    @kya
    public cxh getWorkManagerImpl() {
        return this.a;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public boolean hasCycles() {
        return hasCycles(this, new HashSet());
    }

    public boolean isEnqueued() {
        return this.h;
    }

    public void markEnqueued() {
        this.h = true;
    }

    @Override // defpackage.rwh
    @kya
    public rwh then(@kya List<gob> work) {
        return work.isEmpty() ? this : new swh(this.a, this.b, j15.KEEP, work, Collections.singletonList(this));
    }

    public swh(@kya cxh workManagerImpl, @l1b String name, @kya j15 existingWorkPolicy, @kya List<? extends oxh> work) {
        this(workManagerImpl, name, existingWorkPolicy, work, null);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    private static boolean hasCycles(@kya swh continuation, @kya Set<String> visited) {
        visited.addAll(continuation.getIds());
        Set<String> setPrerequisitesFor = prerequisitesFor(continuation);
        Iterator<String> it = visited.iterator();
        while (it.hasNext()) {
            if (setPrerequisitesFor.contains(it.next())) {
                return true;
            }
        }
        List<swh> parents = continuation.getParents();
        if (parents != null && !parents.isEmpty()) {
            Iterator<swh> it2 = parents.iterator();
            while (it2.hasNext()) {
                if (hasCycles(it2.next(), visited)) {
                    return true;
                }
            }
        }
        visited.removeAll(continuation.getIds());
        return false;
    }

    public swh(@kya cxh workManagerImpl, @l1b String name, @kya j15 existingWorkPolicy, @kya List<? extends oxh> work, @l1b List<swh> parents) {
        this.a = workManagerImpl;
        this.b = name;
        this.c = existingWorkPolicy;
        this.d = work;
        this.g = parents;
        this.e = new ArrayList(work.size());
        this.f = new ArrayList();
        if (parents != null) {
            Iterator<swh> it = parents.iterator();
            while (it.hasNext()) {
                this.f.addAll(it.next().f);
            }
        }
        for (int i = 0; i < work.size(); i++) {
            String stringId = work.get(i).getStringId();
            this.e.add(stringId);
            this.f.add(stringId);
        }
    }
}
