package defpackage;

import com.bumptech.glide.Priority;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class cma<Model, Data> implements jga<Model, Data> {
    public final List<jga<Model, Data>> a;
    public final wmc.a<List<Throwable>> b;

    public static class a<Data> implements lf3<Data>, lf3.a<Data> {
        public final List<lf3<Data>> a;
        public final wmc.a<List<Throwable>> b;
        public int c;
        public Priority d;
        public lf3.a<? super Data> e;

        @l1b
        public List<Throwable> f;
        public boolean m;

        public a(@kya List<lf3<Data>> list, @kya wmc.a<List<Throwable>> aVar) {
            this.b = aVar;
            zpc.checkNotEmpty(list);
            this.a = list;
            this.c = 0;
        }

        private void startNextOrFail() {
            if (this.m) {
                return;
            }
            if (this.c < this.a.size() - 1) {
                this.c++;
                loadData(this.d, this.e);
            } else {
                zpc.checkNotNull(this.f);
                this.e.onLoadFailed(new ou6("Fetch failed", new ArrayList(this.f)));
            }
        }

        @Override // defpackage.lf3
        public void cancel() {
            this.m = true;
            Iterator<lf3<Data>> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // defpackage.lf3
        public void cleanup() {
            List<Throwable> list = this.f;
            if (list != null) {
                this.b.release(list);
            }
            this.f = null;
            Iterator<lf3<Data>> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().cleanup();
            }
        }

        @Override // defpackage.lf3
        @kya
        public Class<Data> getDataClass() {
            return this.a.get(0).getDataClass();
        }

        @Override // defpackage.lf3
        @kya
        public ig3 getDataSource() {
            return this.a.get(0).getDataSource();
        }

        @Override // defpackage.lf3
        public void loadData(@kya Priority priority, @kya lf3.a<? super Data> aVar) {
            this.d = priority;
            this.e = aVar;
            this.f = this.b.acquire();
            this.a.get(this.c).loadData(priority, this);
            if (this.m) {
                cancel();
            }
        }

        @Override // lf3.a
        public void onDataReady(@l1b Data data) {
            if (data != null) {
                this.e.onDataReady(data);
            } else {
                startNextOrFail();
            }
        }

        @Override // lf3.a
        public void onLoadFailed(@kya Exception exc) {
            ((List) zpc.checkNotNull(this.f)).add(exc);
            startNextOrFail();
        }
    }

    public cma(@kya List<jga<Model, Data>> list, @kya wmc.a<List<Throwable>> aVar) {
        this.a = list;
        this.b = aVar;
    }

    @Override // defpackage.jga
    public jga.a<Data> buildLoadData(@kya Model model, int i, int i2, @kya oqb oqbVar) {
        jga.a<Data> aVarBuildLoadData;
        int size = this.a.size();
        ArrayList arrayList = new ArrayList(size);
        md8 md8Var = null;
        for (int i3 = 0; i3 < size; i3++) {
            jga<Model, Data> jgaVar = this.a.get(i3);
            if (jgaVar.handles(model) && (aVarBuildLoadData = jgaVar.buildLoadData(model, i, i2, oqbVar)) != null) {
                md8Var = aVarBuildLoadData.a;
                arrayList.add(aVarBuildLoadData.c);
            }
        }
        if (arrayList.isEmpty() || md8Var == null) {
            return null;
        }
        return new jga.a<>(md8Var, new a(arrayList, this.b));
    }

    @Override // defpackage.jga
    public boolean handles(@kya Model model) {
        Iterator<jga<Model, Data>> it = this.a.iterator();
        while (it.hasNext()) {
            if (it.next().handles(model)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.a.toArray()) + '}';
    }
}
