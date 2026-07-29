package androidx.media3.exoplayer;

import defpackage.f4h;
import defpackage.ij1;
import defpackage.l1b;
import defpackage.r80;
import defpackage.vn1;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class k {
    public final long a;
    public final float b;
    public final long c;

    public static final class b {
        public long a;
        public float b;
        public long c;

        public k build() {
            return new k(this);
        }

        @vn1
        public b setLastRebufferRealtimeMs(long j) {
            r80.checkArgument(j >= 0 || j == ij1.b);
            this.c = j;
            return this;
        }

        @vn1
        public b setPlaybackPositionUs(long j) {
            this.a = j;
            return this;
        }

        @vn1
        public b setPlaybackSpeed(float f) {
            r80.checkArgument(f > 0.0f || f == -3.4028235E38f);
            this.b = f;
            return this;
        }

        public b() {
            this.a = ij1.b;
            this.b = -3.4028235E38f;
            this.c = ij1.b;
        }

        private b(k kVar) {
            this.a = kVar.a;
            this.b = kVar.b;
            this.c = kVar.c;
        }
    }

    public b buildUpon() {
        return new b();
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.a == kVar.a && this.b == kVar.b && this.c == kVar.c;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }

    public boolean rebufferedSince(long j) {
        long j2 = this.c;
        return (j2 == ij1.b || j == ij1.b || j2 < j) ? false : true;
    }

    private k(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
    }
}
