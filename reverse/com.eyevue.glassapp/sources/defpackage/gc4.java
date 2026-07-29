package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class gc4 {
    public final HashMap<fb4, fc4> a = new HashMap<>();

    public List<fc4> a() {
        return new ArrayList(this.a.values());
    }

    public void addChange(fc4 fc4Var) {
        fb4 key = fc4Var.getDocument().getKey();
        fc4 fc4Var2 = this.a.get(key);
        if (fc4Var2 == null) {
            this.a.put(key, fc4Var);
            return;
        }
        fc4.a type = fc4Var2.getType();
        fc4.a type2 = fc4Var.getType();
        fc4.a aVar = fc4.a.ADDED;
        if (type2 != aVar && type == fc4.a.METADATA) {
            this.a.put(key, fc4Var);
            return;
        }
        if (type2 == fc4.a.METADATA && type != fc4.a.REMOVED) {
            this.a.put(key, fc4.create(type, fc4Var.getDocument()));
            return;
        }
        fc4.a aVar2 = fc4.a.MODIFIED;
        if (type2 == aVar2 && type == aVar2) {
            this.a.put(key, fc4.create(aVar2, fc4Var.getDocument()));
            return;
        }
        if (type2 == aVar2 && type == aVar) {
            this.a.put(key, fc4.create(aVar, fc4Var.getDocument()));
            return;
        }
        fc4.a aVar3 = fc4.a.REMOVED;
        if (type2 == aVar3 && type == aVar) {
            this.a.remove(key);
            return;
        }
        if (type2 == aVar3 && type == aVar2) {
            this.a.put(key, fc4.create(aVar3, fc4Var2.getDocument()));
        } else {
            if (type2 != aVar || type != aVar3) {
                throw n80.fail("Unsupported combination of changes %s after %s", type2, type);
            }
            this.a.put(key, fc4.create(aVar2, fc4Var.getDocument()));
        }
    }
}
