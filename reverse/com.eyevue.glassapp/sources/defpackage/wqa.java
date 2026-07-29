package defpackage;

import com.google.firebase.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class wqa {
    public final fb4 a;
    public final tpc b;
    public final List<dh5> c;

    public wqa(fb4 fb4Var, tpc tpcVar) {
        this(fb4Var, tpcVar, new ArrayList());
    }

    @l1b
    public static wqa calculateOverlayMutation(doa doaVar, @l1b qg5 qg5Var) {
        if (!doaVar.hasLocalMutations()) {
            return null;
        }
        if (qg5Var != null && qg5Var.getMask().isEmpty()) {
            return null;
        }
        if (qg5Var == null) {
            return doaVar.isNoDocument() ? new dy3(doaVar.getKey(), tpc.c) : new pne(doaVar.getKey(), doaVar.getData(), tpc.c);
        }
        t3b data = doaVar.getData();
        t3b t3bVar = new t3b();
        HashSet hashSet = new HashSet();
        for (yg5 yg5VarPopLast : qg5Var.getMask()) {
            if (!hashSet.contains(yg5VarPopLast)) {
                if (data.get(yg5VarPopLast) == null && yg5VarPopLast.length() > 1) {
                    yg5VarPopLast = yg5VarPopLast.popLast();
                }
                t3bVar.set(yg5VarPopLast, data.get(yg5VarPopLast));
                hashSet.add(yg5VarPopLast);
            }
        }
        return new v1c(doaVar.getKey(), t3bVar, qg5.fromSet(hashSet), tpc.c);
    }

    public boolean a(wqa wqaVar) {
        return this.a.equals(wqaVar.a) && this.b.equals(wqaVar.b);
    }

    @l1b
    public abstract qg5 applyToLocalView(doa doaVar, @l1b qg5 qg5Var, Timestamp timestamp);

    public abstract void applyToRemoteDocument(doa doaVar, era eraVar);

    public int b() {
        return (getKey().hashCode() * 31) + this.b.hashCode();
    }

    public String c() {
        return "key=" + this.a + ", precondition=" + this.b;
    }

    public Map<yg5, fah> d(Timestamp timestamp, doa doaVar) {
        HashMap map = new HashMap(this.c.size());
        for (dh5 dh5Var : this.c) {
            map.put(dh5Var.getFieldPath(), dh5Var.getOperation().applyToLocalView(doaVar.getField(dh5Var.getFieldPath()), timestamp));
        }
        return map;
    }

    public Map<yg5, fah> e(doa doaVar, List<fah> list) {
        HashMap map = new HashMap(this.c.size());
        n80.hardAssert(this.c.size() == list.size(), "server transform count (%d) should match field transform count (%d)", Integer.valueOf(list.size()), Integer.valueOf(this.c.size()));
        for (int i = 0; i < list.size(); i++) {
            dh5 dh5Var = this.c.get(i);
            map.put(dh5Var.getFieldPath(), dh5Var.getOperation().applyToRemoteDocument(doaVar.getField(dh5Var.getFieldPath()), list.get(i)));
        }
        return map;
    }

    public t3b extractTransformBaseValue(sa4 sa4Var) {
        t3b t3bVar = null;
        for (dh5 dh5Var : this.c) {
            fah fahVarComputeBaseValue = dh5Var.getOperation().computeBaseValue(sa4Var.getField(dh5Var.getFieldPath()));
            if (fahVarComputeBaseValue != null) {
                if (t3bVar == null) {
                    t3bVar = new t3b();
                }
                t3bVar.set(dh5Var.getFieldPath(), fahVarComputeBaseValue);
            }
        }
        return t3bVar;
    }

    public void f(doa doaVar) {
        n80.hardAssert(doaVar.getKey().equals(getKey()), "Can only apply a mutation to a document with the same key", new Object[0]);
    }

    @l1b
    public abstract qg5 getFieldMask();

    public List<dh5> getFieldTransforms() {
        return this.c;
    }

    public fb4 getKey() {
        return this.a;
    }

    public tpc getPrecondition() {
        return this.b;
    }

    public wqa(fb4 fb4Var, tpc tpcVar, List<dh5> list) {
        this.a = fb4Var;
        this.b = tpcVar;
        this.c = list;
    }
}
