package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class doa implements sa4 {
    public final fb4 b;
    public b c;
    public v7f d;
    public v7f e;
    public t3b f;
    public a g;

    public enum a {
        HAS_LOCAL_MUTATIONS,
        HAS_COMMITTED_MUTATIONS,
        SYNCED
    }

    public enum b {
        INVALID,
        FOUND_DOCUMENT,
        NO_DOCUMENT,
        UNKNOWN_DOCUMENT
    }

    private doa(fb4 fb4Var) {
        this.b = fb4Var;
        this.e = v7f.b;
    }

    public static doa newFoundDocument(fb4 fb4Var, v7f v7fVar, t3b t3bVar) {
        return new doa(fb4Var).convertToFoundDocument(v7fVar, t3bVar);
    }

    public static doa newInvalidDocument(fb4 fb4Var) {
        b bVar = b.INVALID;
        v7f v7fVar = v7f.b;
        return new doa(fb4Var, bVar, v7fVar, v7fVar, new t3b(), a.SYNCED);
    }

    public static doa newNoDocument(fb4 fb4Var, v7f v7fVar) {
        return new doa(fb4Var).convertToNoDocument(v7fVar);
    }

    public static doa newUnknownDocument(fb4 fb4Var, v7f v7fVar) {
        return new doa(fb4Var).convertToUnknownDocument(v7fVar);
    }

    public doa convertToFoundDocument(v7f v7fVar, t3b t3bVar) {
        this.d = v7fVar;
        this.c = b.FOUND_DOCUMENT;
        this.f = t3bVar;
        this.g = a.SYNCED;
        return this;
    }

    public doa convertToNoDocument(v7f v7fVar) {
        this.d = v7fVar;
        this.c = b.NO_DOCUMENT;
        this.f = new t3b();
        this.g = a.SYNCED;
        return this;
    }

    public doa convertToUnknownDocument(v7f v7fVar) {
        this.d = v7fVar;
        this.c = b.UNKNOWN_DOCUMENT;
        this.f = new t3b();
        this.g = a.HAS_COMMITTED_MUTATIONS;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || doa.class != obj.getClass()) {
            return false;
        }
        doa doaVar = (doa) obj;
        if (this.b.equals(doaVar.b) && this.d.equals(doaVar.d) && this.c.equals(doaVar.c) && this.g.equals(doaVar.g)) {
            return this.f.equals(doaVar.f);
        }
        return false;
    }

    @Override // defpackage.sa4
    public t3b getData() {
        return this.f;
    }

    @Override // defpackage.sa4
    public fah getField(yg5 yg5Var) {
        return getData().get(yg5Var);
    }

    @Override // defpackage.sa4
    public fb4 getKey() {
        return this.b;
    }

    @Override // defpackage.sa4
    public v7f getReadTime() {
        return this.e;
    }

    @Override // defpackage.sa4
    public v7f getVersion() {
        return this.d;
    }

    @Override // defpackage.sa4
    public boolean hasCommittedMutations() {
        return this.g.equals(a.HAS_COMMITTED_MUTATIONS);
    }

    @Override // defpackage.sa4
    public boolean hasLocalMutations() {
        return this.g.equals(a.HAS_LOCAL_MUTATIONS);
    }

    @Override // defpackage.sa4
    public boolean hasPendingWrites() {
        return hasLocalMutations() || hasCommittedMutations();
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.sa4
    public boolean isFoundDocument() {
        return this.c.equals(b.FOUND_DOCUMENT);
    }

    @Override // defpackage.sa4
    public boolean isNoDocument() {
        return this.c.equals(b.NO_DOCUMENT);
    }

    @Override // defpackage.sa4
    public boolean isUnknownDocument() {
        return this.c.equals(b.UNKNOWN_DOCUMENT);
    }

    @Override // defpackage.sa4
    public boolean isValidDocument() {
        return !this.c.equals(b.INVALID);
    }

    @Override // defpackage.sa4
    @kya
    public doa mutableCopy() {
        return new doa(this.b, this.c, this.d, this.e, this.f.clone(), this.g);
    }

    public doa setHasCommittedMutations() {
        this.g = a.HAS_COMMITTED_MUTATIONS;
        return this;
    }

    public doa setHasLocalMutations() {
        this.g = a.HAS_LOCAL_MUTATIONS;
        this.d = v7f.b;
        return this;
    }

    public doa setReadTime(v7f v7fVar) {
        this.e = v7fVar;
        return this;
    }

    public String toString() {
        return "Document{key=" + this.b + ", version=" + this.d + ", readTime=" + this.e + ", type=" + this.c + ", documentState=" + this.g + ", value=" + this.f + '}';
    }

    private doa(fb4 fb4Var, b bVar, v7f v7fVar, v7f v7fVar2, t3b t3bVar, a aVar) {
        this.b = fb4Var;
        this.d = v7fVar;
        this.e = v7fVar2;
        this.c = bVar;
        this.g = aVar;
        this.f = t3bVar;
    }
}
