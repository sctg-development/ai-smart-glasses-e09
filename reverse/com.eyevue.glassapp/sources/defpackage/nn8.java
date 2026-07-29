package defpackage;

import androidx.compose.foundation.lazy.layout.c;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@edf
@u55
public final class nn8 {
    public static final int e = 0;

    @k1b
    public final yrc a;

    @k1b
    public final gm6<mta, u1h> b;

    @dza
    public final vrc c;

    @k1b
    public urc d;

    public final class a implements mta {

        @dza
        public final List<wrc> a = new ArrayList();

        public a() {
        }

        @dza
        public final List<wrc> getRequests() {
            return this.a;
        }

        @Override // defpackage.mta
        public void schedulePrefetch(int i) {
            mo3303schedulePrefetch0kLqBqw(i, c.b);
        }

        @Override // defpackage.mta
        /* JADX INFO: renamed from: schedulePrefetch-0kLqBqw */
        public void mo3303schedulePrefetch0kLqBqw(int i, long j) {
            urc prefetchHandleProvider$foundation_release = nn8.this.getPrefetchHandleProvider$foundation_release();
            if (prefetchHandleProvider$foundation_release == null) {
                return;
            }
            this.a.add(prefetchHandleProvider$foundation_release.m4704createNestedPrefetchRequestVKLhPVY(i, j, nn8.this.c));
        }
    }

    public interface b {
        void cancel();

        void markAsUrgent();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public nn8() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @dza
    public final List<wrc> collectNestedPrefetchRequests$foundation_release() {
        gm6<mta, u1h> gm6Var = this.b;
        if (gm6Var == null) {
            return t82.emptyList();
        }
        a aVar = new a();
        gm6Var.invoke(aVar);
        return aVar.getRequests();
    }

    @k1b
    public final urc getPrefetchHandleProvider$foundation_release() {
        return this.d;
    }

    @k1b
    public final yrc getPrefetchScheduler$foundation_release() {
        return this.a;
    }

    @dza
    public final b schedulePrefetch(int i) {
        return m3434schedulePrefetch0kLqBqw(i, c.b);
    }

    @dza
    /* JADX INFO: renamed from: schedulePrefetch-0kLqBqw, reason: not valid java name */
    public final b m3434schedulePrefetch0kLqBqw(int i, long j) {
        b bVarM4705schedulePrefetchVKLhPVY;
        urc urcVar = this.d;
        return (urcVar == null || (bVarM4705schedulePrefetchVKLhPVY = urcVar.m4705schedulePrefetchVKLhPVY(i, j, this.c)) == null) ? vk4.a : bVarM4705schedulePrefetchVKLhPVY;
    }

    public final void setPrefetchHandleProvider$foundation_release(@k1b urc urcVar) {
        this.d = urcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public nn8(@k1b yrc yrcVar, @k1b gm6<? super mta, u1h> gm6Var) {
        this.a = yrcVar;
        this.b = gm6Var;
        this.c = new vrc();
    }

    public /* synthetic */ nn8(yrc yrcVar, gm6 gm6Var, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : yrcVar, (i & 2) != 0 ? null : gm6Var);
    }
}
