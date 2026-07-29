package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class oh9 implements nh9 {
    public final Map<Class<? extends jxa>, caf> a;

    public static class a implements nh9.a {
        public final Map<Class<? extends jxa>, caf> a = new HashMap(3);

        @Override // nh9.a
        @kya
        @Deprecated
        public <N extends jxa> nh9.a addFactory(@kya Class<N> cls, @kya caf cafVar) {
            return prependFactory(cls, cafVar);
        }

        @Override // nh9.a
        @kya
        public <N extends jxa> nh9.a appendFactory(@kya Class<N> cls, @kya caf cafVar) {
            caf cafVar2 = this.a.get(cls);
            if (cafVar2 == null) {
                this.a.put(cls, cafVar);
            } else if (cafVar2 instanceof b) {
                ((b) cafVar2).a.add(0, cafVar);
            } else {
                this.a.put(cls, new b(cafVar, cafVar2));
            }
            return this;
        }

        @Override // nh9.a
        @kya
        public nh9 build() {
            return new oh9(Collections.unmodifiableMap(this.a));
        }

        @Override // nh9.a
        @l1b
        public <N extends jxa> caf getFactory(@kya Class<N> cls) {
            return this.a.get(cls);
        }

        @Override // nh9.a
        @kya
        public <N extends jxa> nh9.a prependFactory(@kya Class<N> cls, @kya caf cafVar) {
            caf cafVar2 = this.a.get(cls);
            if (cafVar2 == null) {
                this.a.put(cls, cafVar);
            } else if (cafVar2 instanceof b) {
                ((b) cafVar2).a.add(cafVar);
            } else {
                this.a.put(cls, new b(cafVar2, cafVar));
            }
            return this;
        }

        @Override // nh9.a
        @kya
        public <N extends jxa> caf requireFactory(@kya Class<N> cls) {
            caf factory = getFactory(cls);
            if (factory != null) {
                return factory;
            }
            throw new NullPointerException(cls.getName());
        }

        @Override // nh9.a
        @kya
        public <N extends jxa> nh9.a setFactory(@kya Class<N> cls, @l1b caf cafVar) {
            if (cafVar == null) {
                this.a.remove(cls);
            } else {
                this.a.put(cls, cafVar);
            }
            return this;
        }
    }

    public static class b implements caf {
        public final List<caf> a;

        public b(@kya caf cafVar, @kya caf cafVar2) {
            ArrayList arrayList = new ArrayList(3);
            this.a = arrayList;
            arrayList.add(cafVar);
            arrayList.add(cafVar2);
        }

        @Override // defpackage.caf
        @l1b
        public Object getSpans(@kya eh9 eh9Var, @kya jjd jjdVar) {
            int size = this.a.size();
            Object[] objArr = new Object[size];
            for (int i = 0; i < size; i++) {
                objArr[i] = this.a.get(i).getSpans(eh9Var, jjdVar);
            }
            return objArr;
        }
    }

    public oh9(@kya Map<Class<? extends jxa>, caf> map) {
        this.a = map;
    }

    @Override // defpackage.nh9
    @l1b
    public <N extends jxa> caf get(@kya Class<N> cls) {
        return this.a.get(cls);
    }

    @Override // defpackage.nh9
    @kya
    public <N extends jxa> caf require(@kya Class<N> cls) {
        caf cafVar = get(cls);
        if (cafVar != null) {
            return cafVar;
        }
        throw new NullPointerException(cls.getName());
    }
}
