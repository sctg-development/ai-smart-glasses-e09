package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class waf {

    public static final class a extends ut7 {
        public int a;
        public final /* synthetic */ taf<T> b;

        public a(taf<T> tafVar) {
            this.b = tafVar;
        }

        public final int getIndex() {
            return this.a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < this.b.size();
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // defpackage.ut7
        public int nextInt() {
            taf<T> tafVar = this.b;
            int i = this.a;
            this.a = i + 1;
            return tafVar.keyAt(i);
        }

        public final void setIndex(int i) {
            this.a = i;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class b<T> implements Iterator<T>, cc8 {
        public int a;
        public final /* synthetic */ taf<T> b;

        public b(taf<T> tafVar) {
            this.b = tafVar;
        }

        public final int getIndex() {
            return this.a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < this.b.size();
        }

        @Override // java.util.Iterator
        public T next() {
            taf<T> tafVar = this.b;
            int i = this.a;
            this.a = i + 1;
            return tafVar.valueAt(i);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setIndex(int i) {
            this.a = i;
        }
    }

    public static final <T> boolean contains(@dza taf<T> tafVar, int i) {
        t08.checkNotNullParameter(tafVar, "<this>");
        return tafVar.containsKey(i);
    }

    public static final <T> void forEach(@dza taf<T> tafVar, @dza wm6<? super Integer, ? super T, u1h> wm6Var) {
        t08.checkNotNullParameter(tafVar, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int size = tafVar.size();
        for (int i = 0; i < size; i++) {
            wm6Var.invoke(Integer.valueOf(tafVar.keyAt(i)), tafVar.valueAt(i));
        }
    }

    public static final <T> T getOrDefault(@dza taf<T> tafVar, int i, T t) {
        t08.checkNotNullParameter(tafVar, "<this>");
        return tafVar.get(i, t);
    }

    public static final <T> T getOrElse(@dza taf<T> tafVar, int i, @dza dm6<? extends T> dm6Var) {
        t08.checkNotNullParameter(tafVar, "<this>");
        t08.checkNotNullParameter(dm6Var, "defaultValue");
        T t = tafVar.get(i);
        return t == null ? dm6Var.invoke() : t;
    }

    public static final <T> int getSize(@dza taf<T> tafVar) {
        t08.checkNotNullParameter(tafVar, "<this>");
        return tafVar.size();
    }

    public static final <T> boolean isNotEmpty(@dza taf<T> tafVar) {
        t08.checkNotNullParameter(tafVar, "<this>");
        return !tafVar.isEmpty();
    }

    @dza
    public static final <T> ut7 keyIterator(@dza taf<T> tafVar) {
        t08.checkNotNullParameter(tafVar, "<this>");
        return new a(tafVar);
    }

    @dza
    public static final <T> taf<T> plus(@dza taf<T> tafVar, @dza taf<T> tafVar2) {
        t08.checkNotNullParameter(tafVar, "<this>");
        t08.checkNotNullParameter(tafVar2, "other");
        taf<T> tafVar3 = new taf<>(tafVar.size() + tafVar2.size());
        tafVar3.putAll(tafVar);
        tafVar3.putAll(tafVar2);
        return tafVar3;
    }

    @qz3(level = uz3.HIDDEN, message = "Replaced with member function. Remove extension import!")
    public static final /* synthetic */ boolean remove(taf tafVar, int i, Object obj) {
        t08.checkNotNullParameter(tafVar, "<this>");
        return tafVar.remove(i, obj);
    }

    public static final <T> void set(@dza taf<T> tafVar, int i, T t) {
        t08.checkNotNullParameter(tafVar, "<this>");
        tafVar.put(i, t);
    }

    @dza
    public static final <T> Iterator<T> valueIterator(@dza taf<T> tafVar) {
        t08.checkNotNullParameter(tafVar, "<this>");
        return new b(tafVar);
    }
}
