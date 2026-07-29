package defpackage;

import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public abstract class mhf<T> implements Runnable {
    public final yne<T> a = yne.create();

    public class a extends mhf<List<wwh>> {
        public final /* synthetic */ cxh b;
        public final /* synthetic */ List c;

        public a(final cxh val$workManager, final List val$ids) {
            this.b = val$workManager;
            this.c = val$ids;
        }

        @Override // defpackage.mhf
        public List<wwh> runInternal() {
            return rxh.u.apply(this.b.getWorkDatabase().workSpecDao().getWorkStatusPojoForIds(this.c));
        }
    }

    public class b extends mhf<wwh> {
        public final /* synthetic */ cxh b;
        public final /* synthetic */ UUID c;

        public b(final cxh val$workManager, final UUID val$id) {
            this.b = val$workManager;
            this.c = val$id;
        }

        @Override // defpackage.mhf
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public wwh runInternal() {
            rxh.c workStatusPojoForId = this.b.getWorkDatabase().workSpecDao().getWorkStatusPojoForId(this.c.toString());
            if (workStatusPojoForId != null) {
                return workStatusPojoForId.toWorkInfo();
            }
            return null;
        }
    }

    public class c extends mhf<List<wwh>> {
        public final /* synthetic */ cxh b;
        public final /* synthetic */ String c;

        public c(final cxh val$workManager, final String val$tag) {
            this.b = val$workManager;
            this.c = val$tag;
        }

        @Override // defpackage.mhf
        public List<wwh> runInternal() {
            return rxh.u.apply(this.b.getWorkDatabase().workSpecDao().getWorkStatusPojoForTag(this.c));
        }
    }

    public class d extends mhf<List<wwh>> {
        public final /* synthetic */ cxh b;
        public final /* synthetic */ String c;

        public d(final cxh val$workManager, final String val$name) {
            this.b = val$workManager;
            this.c = val$name;
        }

        @Override // defpackage.mhf
        public List<wwh> runInternal() {
            return rxh.u.apply(this.b.getWorkDatabase().workSpecDao().getWorkStatusPojoForName(this.c));
        }
    }

    public class e extends mhf<List<wwh>> {
        public final /* synthetic */ cxh b;
        public final /* synthetic */ lxh c;

        public e(final cxh val$workManager, final lxh val$querySpec) {
            this.b = val$workManager;
            this.c = val$querySpec;
        }

        @Override // defpackage.mhf
        public List<wwh> runInternal() {
            return rxh.u.apply(this.b.getWorkDatabase().rawWorkInfoDao().getWorkInfoPojos(g7d.workQueryToRawQuery(this.c)));
        }
    }

    @kya
    public static mhf<List<wwh>> forStringIds(@kya final cxh workManager, @kya final List<String> ids) {
        return new a(workManager, ids);
    }

    @kya
    public static mhf<List<wwh>> forTag(@kya final cxh workManager, @kya final String tag) {
        return new c(workManager, tag);
    }

    @kya
    public static mhf<wwh> forUUID(@kya final cxh workManager, @kya final UUID id) {
        return new b(workManager, id);
    }

    @kya
    public static mhf<List<wwh>> forUniqueWork(@kya final cxh workManager, @kya final String name) {
        return new d(workManager, name);
    }

    @kya
    public static mhf<List<wwh>> forWorkQuerySpec(@kya final cxh workManager, @kya final lxh querySpec) {
        return new e(workManager, querySpec);
    }

    @kya
    public lx8<T> getFuture() {
        return this.a;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.a.set(runInternal());
        } catch (Throwable th) {
            this.a.setException(th);
        }
    }

    @ayh
    public abstract T runInternal();
}
