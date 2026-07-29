package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class j85 extends dq0 {
    public final b85 C;
    public final long F;

    @k07("this")
    public h1a H;

    public static final class b implements q8a.a {
        public final long c;
        public final b85 d;

        public b(long j, b85 b85Var) {
            this.c = j;
            this.d = b85Var;
        }

        @Override // q8a.a
        public int[] getSupportedTypes() {
            return new int[]{4};
        }

        @Override // q8a.a
        public q8a.a setDrmSessionManagerProvider(yj4 yj4Var) {
            return this;
        }

        @Override // q8a.a
        public q8a.a setLoadErrorHandlingPolicy(ez8 ez8Var) {
            return this;
        }

        @Override // q8a.a
        public j85 createMediaSource(h1a h1aVar) {
            return new j85(h1aVar, this.c, this.d);
        }
    }

    @Override // defpackage.q8a
    public boolean canUpdateMediaItem(h1a h1aVar) {
        h1a.h hVar = h1aVar.b;
        h1a.h hVar2 = (h1a.h) r80.checkNotNull(getMediaItem().b);
        if (hVar != null && hVar.a.equals(hVar2.a) && Objects.equals(hVar.b, hVar2.b)) {
            long j = hVar.j;
            if (j == ij1.b || x8h.msToUs(j) == this.F) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.q8a
    public o4a createPeriod(q8a.b bVar, gn gnVar, long j) {
        h1a mediaItem = getMediaItem();
        r80.checkNotNull(mediaItem.b);
        r80.checkNotNull(mediaItem.b.b, "Externally loaded mediaItems require a MIME type.");
        h1a.h hVar = mediaItem.b;
        return new i85(hVar.a, hVar.b, this.C);
    }

    @Override // defpackage.q8a
    public synchronized h1a getMediaItem() {
        return this.H;
    }

    @Override // defpackage.dq0
    public void l(@l1b zmg zmgVar) {
        m(new v1f(this.F, true, false, false, (Object) null, getMediaItem()));
    }

    @Override // defpackage.q8a
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override // defpackage.q8a
    public void releasePeriod(o4a o4aVar) {
        ((i85) o4aVar).releasePeriod();
    }

    @Override // defpackage.dq0
    public void releaseSourceInternal() {
    }

    @Override // defpackage.q8a
    public synchronized void updateMediaItem(h1a h1aVar) {
        this.H = h1aVar;
    }

    private j85(h1a h1aVar, long j, b85 b85Var) {
        this.H = h1aVar;
        this.F = j;
        this.C = b85Var;
    }
}
