package defpackage;

import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class gnd extends gg5 {
    public final int c;
    public final List d;
    public final rq3 e;
    public final Object f;
    public final Map g;
    public final Collection h;

    public gnd(rq3 rq3Var, List list, int i) {
        super(null, null, 0);
        this.e = rq3Var;
        this.c = i;
        this.d = list;
        this.f = null;
        this.g = null;
        this.h = null;
    }

    @Override // defpackage.gg5
    public void parseField(rq3 rq3Var, Object obj, Type type, Map<String, Object> map) {
    }

    @Override // defpackage.gg5
    public void setValue(Object obj, Object obj2) {
        q48 q48Var;
        Object relatedArray;
        Map map = this.g;
        if (map != null) {
            map.put(this.f, obj2);
            return;
        }
        Collection collection = this.h;
        if (collection != null) {
            collection.add(obj2);
            return;
        }
        this.d.set(this.c, obj2);
        List list = this.d;
        if (!(list instanceof q48) || (relatedArray = (q48Var = (q48) list).getRelatedArray()) == null || Array.getLength(relatedArray) <= this.c) {
            return;
        }
        if (q48Var.getComponentType() != null) {
            obj2 = kvg.cast(obj2, q48Var.getComponentType(), this.e.b);
        }
        Array.set(relatedArray, this.c, obj2);
    }

    public gnd(Map map, Object obj) {
        super(null, null, 0);
        this.e = null;
        this.c = -1;
        this.d = null;
        this.f = obj;
        this.g = map;
        this.h = null;
    }

    public gnd(Collection collection) {
        super(null, null, 0);
        this.e = null;
        this.c = -1;
        this.d = null;
        this.f = null;
        this.g = null;
        this.h = collection;
    }
}
