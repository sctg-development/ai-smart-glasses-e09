package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes7.dex */
public class e9f implements Comparator<j04> {
    public static final e9f b = new e9f(new a());
    public final Comparator<j04> a;

    public static class a implements Comparator<j04> {
        @Override // java.util.Comparator
        public int compare(j04 j04Var, j04 j04Var2) {
            return 0;
        }
    }

    public e9f(Comparator<j04> comparator) {
        this.a = comparator;
    }

    public void apply(Object obj) {
        if (obj instanceof v8f) {
            ((v8f) obj).sort(this);
        }
    }

    @Override // java.util.Comparator
    public int compare(j04 j04Var, j04 j04Var2) {
        return this.a.compare(j04Var, j04Var2);
    }
}
