package defpackage;

import android.util.SparseBooleanArray;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class sr5 {
    public final SparseBooleanArray a;

    public boolean contains(int i) {
        return this.a.get(i);
    }

    public boolean containsAny(int... iArr) {
        for (int i : iArr) {
            if (contains(i)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof sr5) {
            return this.a.equals(((sr5) obj).a);
        }
        return false;
    }

    public int get(int i) {
        r80.checkIndex(i, 0, size());
        return this.a.keyAt(i);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public int size() {
        return this.a.size();
    }

    public static final class b {
        public final SparseBooleanArray a = new SparseBooleanArray();
        public boolean b;

        @vn1
        public b add(int i) {
            r80.checkState(!this.b);
            this.a.append(i, true);
            return this;
        }

        @vn1
        public b addAll(int... iArr) {
            for (int i : iArr) {
                add(i);
            }
            return this;
        }

        @vn1
        public b addIf(int i, boolean z) {
            return z ? add(i) : this;
        }

        public sr5 build() {
            r80.checkState(!this.b);
            this.b = true;
            return new sr5(this.a);
        }

        @vn1
        public b remove(int i) {
            r80.checkState(!this.b);
            this.a.delete(i);
            return this;
        }

        @vn1
        public b removeAll(int... iArr) {
            for (int i : iArr) {
                remove(i);
            }
            return this;
        }

        @vn1
        public b removeIf(int i, boolean z) {
            return z ? remove(i) : this;
        }

        @vn1
        public b addAll(sr5 sr5Var) {
            for (int i = 0; i < sr5Var.size(); i++) {
                add(sr5Var.get(i));
            }
            return this;
        }
    }

    private sr5(SparseBooleanArray sparseBooleanArray) {
        this.a = sparseBooleanArray;
    }
}
