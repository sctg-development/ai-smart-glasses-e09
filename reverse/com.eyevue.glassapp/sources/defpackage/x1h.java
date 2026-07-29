package defpackage;

import com.bumptech.glide.Priority;

/* JADX INFO: loaded from: classes4.dex */
public class x1h<Model> implements jga<Model, Model> {
    public static final x1h<?> a = new x1h<>();

    public static class a<Model> implements kga<Model, Model> {
        public static final a<?> a = new a<>();

        @Deprecated
        public a() {
        }

        public static <T> a<T> getInstance() {
            return (a<T>) a;
        }

        @Override // defpackage.kga
        @kya
        public jga<Model, Model> build(dma dmaVar) {
            return x1h.getInstance();
        }

        @Override // defpackage.kga
        public void teardown() {
        }
    }

    public static class b<Model> implements lf3<Model> {
        public final Model a;

        public b(Model model) {
            this.a = model;
        }

        @Override // defpackage.lf3
        public void cancel() {
        }

        @Override // defpackage.lf3
        public void cleanup() {
        }

        @Override // defpackage.lf3
        @kya
        public Class<Model> getDataClass() {
            return (Class<Model>) this.a.getClass();
        }

        @Override // defpackage.lf3
        @kya
        public ig3 getDataSource() {
            return ig3.LOCAL;
        }

        @Override // defpackage.lf3
        public void loadData(@kya Priority priority, @kya lf3.a<? super Model> aVar) {
            aVar.onDataReady(this.a);
        }
    }

    @Deprecated
    public x1h() {
    }

    public static <T> x1h<T> getInstance() {
        return (x1h<T>) a;
    }

    @Override // defpackage.jga
    public jga.a<Model> buildLoadData(@kya Model model, int i, int i2, @kya oqb oqbVar) {
        return new jga.a<>(new h3b(model), new b(model));
    }

    @Override // defpackage.jga
    public boolean handles(@kya Model model) {
        return true;
    }
}
