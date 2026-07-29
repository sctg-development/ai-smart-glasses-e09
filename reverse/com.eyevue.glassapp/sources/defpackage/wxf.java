package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class wxf {
    public final lxf a;
    public final int b;
    public final long c;
    public final f4d d;
    public final v7f e;
    public final v7f f;
    public final ui1 g;

    @l1b
    public final Integer h;

    public wxf(lxf lxfVar, int i, long j, f4d f4dVar, v7f v7fVar, v7f v7fVar2, ui1 ui1Var, @l1b Integer num) {
        this.a = (lxf) dqc.checkNotNull(lxfVar);
        this.b = i;
        this.c = j;
        this.f = v7fVar2;
        this.d = f4dVar;
        this.e = (v7f) dqc.checkNotNull(v7fVar);
        this.g = (ui1) dqc.checkNotNull(ui1Var);
        this.h = num;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wxf.class != obj.getClass()) {
            return false;
        }
        wxf wxfVar = (wxf) obj;
        return this.a.equals(wxfVar.a) && this.b == wxfVar.b && this.c == wxfVar.c && this.d.equals(wxfVar.d) && this.e.equals(wxfVar.e) && this.f.equals(wxfVar.f) && this.g.equals(wxfVar.g) && Objects.equals(this.h, wxfVar.h);
    }

    @l1b
    public Integer getExpectedCount() {
        return this.h;
    }

    public v7f getLastLimboFreeSnapshotVersion() {
        return this.f;
    }

    public f4d getPurpose() {
        return this.d;
    }

    public ui1 getResumeToken() {
        return this.g;
    }

    public long getSequenceNumber() {
        return this.c;
    }

    public v7f getSnapshotVersion() {
        return this.e;
    }

    public lxf getTarget() {
        return this.a;
    }

    public int getTargetId() {
        return this.b;
    }

    public int hashCode() {
        return (((((((((((((this.a.hashCode() * 31) + this.b) * 31) + ((int) this.c)) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + Objects.hashCode(this.h);
    }

    public String toString() {
        return "TargetData{target=" + this.a + ", targetId=" + this.b + ", sequenceNumber=" + this.c + ", purpose=" + this.d + ", snapshotVersion=" + this.e + ", lastLimboFreeSnapshotVersion=" + this.f + ", resumeToken=" + this.g + ", expectedCount=" + this.h + '}';
    }

    public wxf withExpectedCount(@l1b Integer num) {
        return new wxf(this.a, this.b, this.c, this.d, this.e, this.f, this.g, num);
    }

    public wxf withLastLimboFreeSnapshotVersion(v7f v7fVar) {
        return new wxf(this.a, this.b, this.c, this.d, this.e, v7fVar, this.g, this.h);
    }

    public wxf withResumeToken(ui1 ui1Var, v7f v7fVar) {
        return new wxf(this.a, this.b, this.c, this.d, v7fVar, this.f, ui1Var, null);
    }

    public wxf withSequenceNumber(long j) {
        return new wxf(this.a, this.b, j, this.d, this.e, this.f, this.g, this.h);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public wxf(lxf lxfVar, int i, long j, f4d f4dVar) {
        v7f v7fVar = v7f.b;
        this(lxfVar, i, j, f4dVar, v7fVar, v7fVar, qoh.u, null);
    }
}
