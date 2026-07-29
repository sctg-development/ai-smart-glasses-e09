package defpackage;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@ma4("Call forGraph or forTree, passing a lambda or a Graph with the desired edges (built with GraphBuilder)")
@qp4
public abstract class frg<N> {
    public final gqf<N> a;

    public class a extends frg<N> {
        public final /* synthetic */ gqf b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(gqf successorFunction, final gqf val$graph) {
            super(successorFunction, null);
            this.b = val$graph;
        }

        @Override // defpackage.frg
        public g<N> a() {
            return g.b(this.b);
        }
    }

    public class b extends frg<N> {
        public final /* synthetic */ gqf b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(gqf successorFunction, final gqf val$tree) {
            super(successorFunction, null);
            this.b = val$tree;
        }

        @Override // defpackage.frg
        public g<N> a() {
            return g.c(this.b);
        }
    }

    public class c implements Iterable<N> {
        public final /* synthetic */ ml7 a;
        public final /* synthetic */ frg b;

        public c(final frg this$0, final ml7 val$validated) {
            this.a = val$validated;
            this.b = this$0;
        }

        @Override // java.lang.Iterable
        public Iterator<N> iterator() {
            return this.b.a().a(this.a.iterator());
        }
    }

    public class d implements Iterable<N> {
        public final /* synthetic */ ml7 a;
        public final /* synthetic */ frg b;

        public d(final frg this$0, final ml7 val$validated) {
            this.a = val$validated;
            this.b = this$0;
        }

        @Override // java.lang.Iterable
        public Iterator<N> iterator() {
            return this.b.a().e(this.a.iterator());
        }
    }

    public class e implements Iterable<N> {
        public final /* synthetic */ ml7 a;
        public final /* synthetic */ frg b;

        public e(final frg this$0, final ml7 val$validated) {
            this.a = val$validated;
            this.b = this$0;
        }

        @Override // java.lang.Iterable
        public Iterator<N> iterator() {
            return this.b.a().d(this.a.iterator());
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class f {
        public static final f a = new a("FRONT", 0);
        public static final f b = new b("BACK", 1);
        public static final /* synthetic */ f[] c = $values();

        public final enum a extends f {
            public a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // frg.f
            public <T> void a(Deque<T> deque, T value) {
                deque.addFirst(value);
            }
        }

        public final enum b extends f {
            public b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // frg.f
            public <T> void a(Deque<T> deque, T value) {
                deque.addLast(value);
            }
        }

        private static /* synthetic */ f[] $values() {
            return new f[]{a, b};
        }

        private f(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal);
        }

        public static f valueOf(String name) {
            return (f) Enum.valueOf(f.class, name);
        }

        public static f[] values() {
            return (f[]) c.clone();
        }

        public abstract <T> void a(Deque<T> deque, T value);

        public /* synthetic */ f(String str, int i, a aVar) {
            this(str, i);
        }
    }

    public static abstract class g<N> {
        public final gqf<N> a;

        public class a extends g<N> {
            public final /* synthetic */ Set b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(gqf successorFunction, final Set val$visited) {
                super(successorFunction);
                this.b = val$visited;
            }

            @Override // frg.g
            @tv1
            public N f(Deque<Iterator<? extends N>> horizon) {
                Iterator<? extends N> first = horizon.getFirst();
                while (first.hasNext()) {
                    N next = first.next();
                    Objects.requireNonNull(next);
                    if (this.b.add(next)) {
                        return next;
                    }
                }
                horizon.removeFirst();
                return null;
            }
        }

        public class b extends g<N> {
            public b(gqf successorFunction) {
                super(successorFunction);
            }

            @Override // frg.g
            @tv1
            public N f(Deque<Iterator<? extends N>> deque) {
                Iterator<? extends N> first = deque.getFirst();
                if (first.hasNext()) {
                    return (N) bqc.checkNotNull(first.next());
                }
                deque.removeFirst();
                return null;
            }
        }

        public class c extends d2<N> {
            public final /* synthetic */ Deque c;
            public final /* synthetic */ f d;
            public final /* synthetic */ g e;

            public c(final g this$0, final Deque val$horizon, final f val$order) {
                this.c = val$horizon;
                this.d = val$order;
                this.e = this$0;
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
            @Override // defpackage.d2
            @tv1
            public N computeNext() {
                do {
                    N n = (N) this.e.f(this.c);
                    if (n != null) {
                        Iterator<? extends N> it = this.e.a.successors(n).iterator();
                        if (it.hasNext()) {
                            this.d.a(this.c, it);
                        }
                        return n;
                    }
                } while (!this.c.isEmpty());
                return a();
            }
        }

        public class d extends d2<N> {
            public final /* synthetic */ Deque c;
            public final /* synthetic */ Deque d;
            public final /* synthetic */ g e;

            public d(final g this$0, final Deque val$horizon, final Deque val$ancestorStack) {
                this.c = val$horizon;
                this.d = val$ancestorStack;
                this.e = this$0;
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
            @Override // defpackage.d2
            @tv1
            public N computeNext() {
                while (true) {
                    N n = (N) this.e.f(this.c);
                    if (n == null) {
                        return !this.d.isEmpty() ? (N) this.d.pop() : a();
                    }
                    Iterator<? extends N> it = this.e.a.successors(n).iterator();
                    if (!it.hasNext()) {
                        return n;
                    }
                    this.c.addFirst(it);
                    this.d.push(n);
                }
            }
        }

        public g(gqf<N> successorFunction) {
            this.a = successorFunction;
        }

        public static <N> g<N> b(gqf<N> graph) {
            return new a(graph, new HashSet());
        }

        public static <N> g<N> c(gqf<N> tree) {
            return new b(tree);
        }

        private Iterator<N> topDown(Iterator<? extends N> startNodes, f order) {
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(startNodes);
            return new c(this, arrayDeque, order);
        }

        public final Iterator<N> a(Iterator<? extends N> startNodes) {
            return topDown(startNodes, f.b);
        }

        public final Iterator<N> d(Iterator<? extends N> startNodes) {
            ArrayDeque arrayDeque = new ArrayDeque();
            ArrayDeque arrayDeque2 = new ArrayDeque();
            arrayDeque2.add(startNodes);
            return new d(this, arrayDeque2, arrayDeque);
        }

        public final Iterator<N> e(Iterator<? extends N> startNodes) {
            return topDown(startNodes, f.a);
        }

        @tv1
        public abstract N f(Deque<Iterator<? extends N>> horizon);
    }

    public /* synthetic */ frg(gqf gqfVar, a aVar) {
        this(gqfVar);
    }

    public static <N> frg<N> forGraph(gqf<N> graph) {
        return new a(graph, graph);
    }

    public static <N> frg<N> forTree(gqf<N> tree) {
        if (tree instanceof ip0) {
            bqc.checkArgument(((ip0) tree).isDirected(), "Undirected graphs can never be trees.");
        }
        if (tree instanceof jua) {
            bqc.checkArgument(((jua) tree).isDirected(), "Undirected networks can never be trees.");
        }
        return new b(tree, tree);
    }

    private ml7<N> validate(Iterable<? extends N> startNodes) {
        ml7<N> ml7VarCopyOf = ml7.copyOf(startNodes);
        i3h<N> it = ml7VarCopyOf.iterator();
        while (it.hasNext()) {
            this.a.successors(it.next());
        }
        return ml7VarCopyOf;
    }

    public abstract g<N> a();

    public final Iterable<N> breadthFirst(N startNode) {
        return breadthFirst((Iterable) ml7.of(startNode));
    }

    public final Iterable<N> depthFirstPostOrder(N startNode) {
        return depthFirstPostOrder((Iterable) ml7.of(startNode));
    }

    public final Iterable<N> depthFirstPreOrder(N startNode) {
        return depthFirstPreOrder((Iterable) ml7.of(startNode));
    }

    private frg(gqf<N> successorFunction) {
        this.a = (gqf) bqc.checkNotNull(successorFunction);
    }

    public final Iterable<N> breadthFirst(Iterable<? extends N> startNodes) {
        return new c(this, validate(startNodes));
    }

    public final Iterable<N> depthFirstPostOrder(Iterable<? extends N> startNodes) {
        return new e(this, validate(startNodes));
    }

    public final Iterable<N> depthFirstPreOrder(Iterable<? extends N> startNodes) {
        return new d(this, validate(startNodes));
    }
}
