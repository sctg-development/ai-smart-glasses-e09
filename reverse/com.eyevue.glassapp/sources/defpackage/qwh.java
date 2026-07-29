package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class qwh implements du2.a {
    public static final String d = u59.tagWithPrefix("WorkConstraintsTracker");

    @l1b
    public final pwh a;
    public final du2<?>[] b;
    public final Object c;

    public qwh(@kya Context context, @kya pyf taskExecutor, @l1b pwh callback) {
        Context applicationContext = context.getApplicationContext();
        this.a = callback;
        this.b = new du2[]{new yu0(applicationContext, taskExecutor), new av0(applicationContext, taskExecutor), new bif(applicationContext, taskExecutor), new mua(applicationContext, taskExecutor), new ova(applicationContext, taskExecutor), new xua(applicationContext, taskExecutor), new tua(applicationContext, taskExecutor)};
        this.c = new Object();
    }

    public boolean areAllConstraintsMet(@kya String workSpecId) {
        synchronized (this.c) {
            try {
                for (du2<?> du2Var : this.b) {
                    if (du2Var.isWorkSpecConstrained(workSpecId)) {
                        u59.get().debug(d, String.format("Work %s constrained by %s", workSpecId, du2Var.getClass().getSimpleName()), new Throwable[0]);
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // du2.a
    public void onConstraintMet(@kya List<String> workSpecIds) {
        synchronized (this.c) {
            try {
                ArrayList arrayList = new ArrayList();
                for (String str : workSpecIds) {
                    if (areAllConstraintsMet(str)) {
                        u59.get().debug(d, String.format("Constraints met for %s", str), new Throwable[0]);
                        arrayList.add(str);
                    }
                }
                pwh pwhVar = this.a;
                if (pwhVar != null) {
                    pwhVar.onAllConstraintsMet(arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // du2.a
    public void onConstraintNotMet(@kya List<String> workSpecIds) {
        synchronized (this.c) {
            try {
                pwh pwhVar = this.a;
                if (pwhVar != null) {
                    pwhVar.onAllConstraintsNotMet(workSpecIds);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void replace(@kya Iterable<rxh> workSpecs) {
        synchronized (this.c) {
            try {
                for (du2<?> du2Var : this.b) {
                    du2Var.setCallback(null);
                }
                for (du2<?> du2Var2 : this.b) {
                    du2Var2.replace(workSpecs);
                }
                for (du2<?> du2Var3 : this.b) {
                    du2Var3.setCallback(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void reset() {
        synchronized (this.c) {
            try {
                for (du2<?> du2Var : this.b) {
                    du2Var.reset();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @mkh
    public qwh(@l1b pwh callback, du2<?>[] controllers) {
        this.a = callback;
        this.b = controllers;
        this.c = new Object();
    }
}
