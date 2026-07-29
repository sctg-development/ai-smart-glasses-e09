package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class jyf {
    public int a = 0;
    public final Map<fb4, fc4.a> b = new HashMap();
    public boolean c = true;
    public ui1 d = ui1.e;
    public boolean e = false;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[fc4.a.values().length];
            a = iArr;
            try {
                iArr[fc4.a.ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[fc4.a.MODIFIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[fc4.a.REMOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public void a(fb4 fb4Var, fc4.a aVar) {
        this.c = true;
        this.b.put(fb4Var, aVar);
    }

    public void b() {
        this.c = false;
        this.b.clear();
    }

    public boolean c() {
        return this.c;
    }

    public boolean d() {
        return this.e;
    }

    public boolean e() {
        return this.a != 0;
    }

    public void f() {
        this.c = true;
        this.e = true;
    }

    public void g() {
        this.a++;
    }

    public void h() {
        this.a--;
    }

    public void i(fb4 fb4Var) {
        this.c = true;
        this.b.remove(fb4Var);
    }

    public uxf j() {
        cm7<fb4> cm7VarEmptyKeySet = fb4.emptyKeySet();
        cm7<fb4> cm7VarEmptyKeySet2 = fb4.emptyKeySet();
        cm7<fb4> cm7VarEmptyKeySet3 = fb4.emptyKeySet();
        cm7<fb4> cm7VarInsert = cm7VarEmptyKeySet;
        cm7<fb4> cm7VarInsert2 = cm7VarEmptyKeySet2;
        cm7<fb4> cm7VarInsert3 = cm7VarEmptyKeySet3;
        for (Map.Entry<fb4, fc4.a> entry : this.b.entrySet()) {
            fb4 key = entry.getKey();
            fc4.a value = entry.getValue();
            int i = a.a[value.ordinal()];
            if (i == 1) {
                cm7VarInsert = cm7VarInsert.insert(key);
            } else if (i == 2) {
                cm7VarInsert2 = cm7VarInsert2.insert(key);
            } else {
                if (i != 3) {
                    throw n80.fail("Encountered invalid change type: %s", value);
                }
                cm7VarInsert3 = cm7VarInsert3.insert(key);
            }
        }
        return new uxf(this.d, this.e, cm7VarInsert, cm7VarInsert2, cm7VarInsert3);
    }

    public void k(ui1 ui1Var) {
        if (ui1Var.isEmpty()) {
            return;
        }
        this.c = true;
        this.d = ui1Var;
    }
}
