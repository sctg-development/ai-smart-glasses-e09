package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ooh {

    public static final class b extends ooh {
        public final List<Integer> a;
        public final List<Integer> b;
        public final fb4 c;

        @l1b
        public final doa d;

        public b(List<Integer> list, List<Integer> list2, fb4 fb4Var, @l1b doa doaVar) {
            super();
            this.a = list;
            this.b = list2;
            this.c = fb4Var;
            this.d = doaVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (!this.a.equals(bVar.a) || !this.b.equals(bVar.b) || !this.c.equals(bVar.c)) {
                return false;
            }
            doa doaVar = this.d;
            doa doaVar2 = bVar.d;
            if (doaVar != null) {
                return doaVar.equals(doaVar2);
            }
            return doaVar2 == null;
        }

        public fb4 getDocumentKey() {
            return this.c;
        }

        @l1b
        public doa getNewDocument() {
            return this.d;
        }

        public List<Integer> getRemovedTargetIds() {
            return this.b;
        }

        public List<Integer> getUpdatedTargetIds() {
            return this.a;
        }

        public int hashCode() {
            int iHashCode = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
            doa doaVar = this.d;
            return iHashCode + (doaVar != null ? doaVar.hashCode() : 0);
        }

        public String toString() {
            return "DocumentChange{updatedTargetIds=" + this.a + ", removedTargetIds=" + this.b + ", key=" + this.c + ", newDocument=" + this.d + '}';
        }
    }

    public static final class c extends ooh {
        public final int a;
        public final g15 b;

        public c(int i, g15 g15Var) {
            super();
            this.a = i;
            this.b = g15Var;
        }

        public g15 getExistenceFilter() {
            return this.b;
        }

        public int getTargetId() {
            return this.a;
        }

        public String toString() {
            return "ExistenceFilterWatchChange{targetId=" + this.a + ", existenceFilter=" + this.b + '}';
        }
    }

    public static final class d extends ooh {
        public final e a;
        public final List<Integer> b;
        public final ui1 c;

        @l1b
        public final fhf d;

        public d(e eVar, List<Integer> list) {
            this(eVar, list, qoh.u, null);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            if (this.a != dVar.a || !this.b.equals(dVar.b) || !this.c.equals(dVar.c)) {
                return false;
            }
            fhf fhfVar = this.d;
            if (fhfVar != null) {
                return dVar.d != null && fhfVar.getCode().equals(dVar.d.getCode());
            }
            return dVar.d == null;
        }

        @l1b
        public fhf getCause() {
            return this.d;
        }

        public e getChangeType() {
            return this.a;
        }

        public ui1 getResumeToken() {
            return this.c;
        }

        public List<Integer> getTargetIds() {
            return this.b;
        }

        public int hashCode() {
            int iHashCode = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
            fhf fhfVar = this.d;
            return iHashCode + (fhfVar != null ? fhfVar.getCode().hashCode() : 0);
        }

        public String toString() {
            return "WatchTargetChange{changeType=" + this.a + ", targetIds=" + this.b + '}';
        }

        public d(e eVar, List<Integer> list, ui1 ui1Var) {
            this(eVar, list, ui1Var, null);
        }

        public d(e eVar, List<Integer> list, ui1 ui1Var, @l1b fhf fhfVar) {
            super();
            n80.hardAssert(fhfVar == null || eVar == e.Removed, "Got cause for a target change that was not a removal", new Object[0]);
            this.a = eVar;
            this.b = list;
            this.c = ui1Var;
            if (fhfVar != null && !fhfVar.isOk()) {
                this.d = fhfVar;
            } else {
                this.d = null;
            }
        }
    }

    public enum e {
        NoChange,
        Added,
        Removed,
        Current,
        Reset
    }

    private ooh() {
    }
}
