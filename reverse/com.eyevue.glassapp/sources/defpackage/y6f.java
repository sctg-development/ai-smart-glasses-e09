package defpackage;

import android.app.Activity;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final class y6f {
    public final qda a;
    public final kx8 b;
    public final Executor c;
    public final Activity d;

    public static class b {
        public qda a = qda.EXCLUDE;
        public kx8 b = kx8.DEFAULT;
        public Executor c = q05.b;
        public Activity d = null;

        @kya
        public y6f build() {
            return new y6f(this);
        }

        @kya
        public b setActivity(@kya Activity activity) {
            dqc.checkNotNull(activity, "activity must not be null.");
            this.d = activity;
            return this;
        }

        @kya
        public b setExecutor(@kya Executor executor) {
            dqc.checkNotNull(executor, "executor must not be null.");
            this.c = executor;
            return this;
        }

        @kya
        public b setMetadataChanges(@kya qda qdaVar) {
            dqc.checkNotNull(qdaVar, "metadataChanges must not be null.");
            this.a = qdaVar;
            return this;
        }

        @kya
        public b setSource(@kya kx8 kx8Var) {
            dqc.checkNotNull(kx8Var, "listen source must not be null.");
            this.b = kx8Var;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y6f.class != obj.getClass()) {
            return false;
        }
        y6f y6fVar = (y6f) obj;
        return this.a == y6fVar.a && this.b == y6fVar.b && this.c.equals(y6fVar.c) && this.d.equals(y6fVar.d);
    }

    @l1b
    public Activity getActivity() {
        return this.d;
    }

    @kya
    public Executor getExecutor() {
        return this.c;
    }

    @kya
    public qda getMetadataChanges() {
        return this.a;
    }

    @kya
    public kx8 getSource() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
        Activity activity = this.d;
        return iHashCode + (activity != null ? activity.hashCode() : 0);
    }

    public String toString() {
        return "SnapshotListenOptions{metadataChanges=" + this.a + ", source=" + this.b + ", executor=" + this.c + ", activity=" + this.d + '}';
    }

    private y6f(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
    }
}
