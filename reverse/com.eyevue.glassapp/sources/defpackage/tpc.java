package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class tpc {
    public static final tpc c = new tpc(null, null);

    @l1b
    public final v7f a;

    @l1b
    public final Boolean b;

    private tpc(@l1b v7f v7fVar, @l1b Boolean bool) {
        n80.hardAssert(v7fVar == null || bool == null, "Precondition can specify \"exists\" or \"updateTime\" but not both", new Object[0]);
        this.a = v7fVar;
        this.b = bool;
    }

    public static tpc exists(boolean z) {
        return new tpc(null, Boolean.valueOf(z));
    }

    public static tpc updateTime(v7f v7fVar) {
        return new tpc(v7fVar, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tpc.class != obj.getClass()) {
            return false;
        }
        tpc tpcVar = (tpc) obj;
        v7f v7fVar = this.a;
        if (v7fVar == null ? tpcVar.a != null : !v7fVar.equals(tpcVar.a)) {
            return false;
        }
        Boolean bool = this.b;
        Boolean bool2 = tpcVar.b;
        if (bool != null) {
            return bool.equals(bool2);
        }
        return bool2 == null;
    }

    @l1b
    public Boolean getExists() {
        return this.b;
    }

    @l1b
    public v7f getUpdateTime() {
        return this.a;
    }

    public int hashCode() {
        v7f v7fVar = this.a;
        int iHashCode = (v7fVar != null ? v7fVar.hashCode() : 0) * 31;
        Boolean bool = this.b;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public boolean isNone() {
        return this.a == null && this.b == null;
    }

    public boolean isValidFor(doa doaVar) {
        if (this.a != null) {
            return doaVar.isFoundDocument() && doaVar.getVersion().equals(this.a);
        }
        Boolean bool = this.b;
        if (bool != null) {
            return bool.booleanValue() == doaVar.isFoundDocument();
        }
        n80.hardAssert(isNone(), "Precondition should be empty", new Object[0]);
        return true;
    }

    public String toString() {
        if (isNone()) {
            return "Precondition{<none>}";
        }
        if (this.a != null) {
            return "Precondition{updateTime=" + this.a + qqh.e;
        }
        if (this.b == null) {
            throw n80.fail("Invalid Precondition", new Object[0]);
        }
        return "Precondition{exists=" + this.b + qqh.e;
    }
}
