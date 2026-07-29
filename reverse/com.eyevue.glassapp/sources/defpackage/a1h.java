package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class a1h<T> {

    @dza
    public static final a d = new a(null);
    public static final int e = 8;
    public final int a;

    @dza
    public p7f<T> b;

    @dza
    public p7f<T> c;

    public static final class a {

        /* JADX INFO: renamed from: a1h$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nUndoManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UndoManager.kt\nandroidx/compose/foundation/text/input/internal/undo/UndoManager$Companion$createSaver$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,174:1\n33#2,6:175\n33#2,6:181\n*S KotlinDebug\n*F\n+ 1 UndoManager.kt\nandroidx/compose/foundation/text/input/internal/undo/UndoManager$Companion$createSaver$1\n*L\n140#1:175,6\n145#1:181,6\n*E\n"})
        public static final class C0000a implements o3e<a1h<T>, Object> {
            public final /* synthetic */ o3e<T, Object> a;

            public C0000a(o3e<T, Object> o3eVar) {
                this.a = o3eVar;
            }

            @Override // defpackage.o3e
            @dza
            public a1h<T> restore(@dza Object obj) {
                t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                int iIntValue = ((Number) list.get(0)).intValue();
                int iIntValue2 = ((Number) list.get(1)).intValue();
                int iIntValue3 = ((Number) list.get(2)).intValue();
                o3e<T, Object> o3eVar = this.a;
                List listCreateListBuilder = s82.createListBuilder();
                int i = 3;
                while (i < iIntValue2 + 3) {
                    T tRestore = o3eVar.restore(list.get(i));
                    t08.checkNotNull(tRestore);
                    listCreateListBuilder.add(tRestore);
                    i++;
                }
                List listBuild = s82.build(listCreateListBuilder);
                o3e<T, Object> o3eVar2 = this.a;
                List listCreateListBuilder2 = s82.createListBuilder();
                while (i < iIntValue2 + iIntValue3 + 3) {
                    T tRestore2 = o3eVar2.restore(list.get(i));
                    t08.checkNotNull(tRestore2);
                    listCreateListBuilder2.add(tRestore2);
                    i++;
                }
                return new a1h<>(listBuild, s82.build(listCreateListBuilder2), iIntValue);
            }

            @Override // defpackage.o3e
            @dza
            public Object save(@dza q3e q3eVar, @dza a1h<T> a1hVar) {
                o3e<T, Object> o3eVar = this.a;
                List listCreateListBuilder = s82.createListBuilder();
                listCreateListBuilder.add(Integer.valueOf(a1hVar.a));
                listCreateListBuilder.add(Integer.valueOf(a1hVar.b.size()));
                listCreateListBuilder.add(Integer.valueOf(a1hVar.c.size()));
                p7f p7fVar = a1hVar.b;
                int size = p7fVar.size();
                for (int i = 0; i < size; i++) {
                    listCreateListBuilder.add(o3eVar.save(q3eVar, p7fVar.get(i)));
                }
                p7f p7fVar2 = a1hVar.c;
                int size2 = p7fVar2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    listCreateListBuilder.add(o3eVar.save(q3eVar, p7fVar2.get(i2)));
                }
                return s82.build(listCreateListBuilder);
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        public final /* synthetic */ <T> o3e<a1h<T>, Object> createSaver(o3e<T, Object> o3eVar) {
            t08.needClassReification();
            return new C0000a(o3eVar);
        }

        private a() {
        }
    }

    public a1h() {
        this(null, null, 0, 7, null);
    }

    public final void clearHistory() {
        this.b.clear();
        this.c.clear();
    }

    public final boolean getCanRedo$foundation_release() {
        return !this.c.isEmpty();
    }

    public final boolean getCanUndo$foundation_release() {
        return !this.b.isEmpty();
    }

    public final int getSize() {
        return this.b.size() + this.c.size();
    }

    public final void record(T t) {
        this.c.clear();
        while (getSize() > this.a - 1) {
            y82.removeFirst(this.b);
        }
        this.b.add(t);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final T redo() {
        if (!getCanRedo$foundation_release()) {
            throw new IllegalStateException("It's an error to call redo while there is nothing to redo. Please first check `canRedo` value before calling the `redo` function.");
        }
        T t = (T) y82.removeLast(this.c);
        this.b.add(t);
        return t;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final T undo() {
        if (!getCanUndo$foundation_release()) {
            throw new IllegalStateException("It's an error to call undo while there is nothing to undo. Please first check `canUndo` value before calling the `undo` function.");
        }
        T t = (T) y82.removeLast(this.b);
        this.c.add(t);
        return t;
    }

    public a1h(@dza List<? extends T> list, @dza List<? extends T> list2, int i) {
        this.a = i;
        p7f<T> p7fVar = new p7f<>();
        p7fVar.addAll(list);
        this.b = p7fVar;
        p7f<T> p7fVar2 = new p7f<>();
        p7fVar2.addAll(list2);
        this.c = p7fVar2;
        if (i < 0) {
            throw new IllegalArgumentException("Capacity must be a positive integer");
        }
        if (getSize() <= i) {
            return;
        }
        throw new IllegalArgumentException(("Initial list of undo and redo operations have a size=(" + getSize() + ") greater than the given capacity=(" + i + ").").toString());
    }

    public /* synthetic */ a1h(List list, List list2, int i, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? t82.emptyList() : list, (i2 & 2) != 0 ? t82.emptyList() : list2, (i2 & 4) != 0 ? 100 : i);
    }
}
