package defpackage;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.Queue;

/* JADX INFO: loaded from: classes5.dex */
@d17
@sy0
@Deprecated
@np4
public abstract class srg<T> {

    public class a extends srg<T> {
        public final /* synthetic */ bn6 a;

        public a(final bn6 val$nodeToChildrenFunction) {
            this.a = val$nodeToChildrenFunction;
        }

        @Override // defpackage.srg
        public Iterable<T> children(T root) {
            return (Iterable) this.a.apply(root);
        }
    }

    public class b extends oa6<T> {
        public final /* synthetic */ Object b;
        public final /* synthetic */ srg c;

        public b(final srg this$0, final Object val$root) {
            this.b = val$root;
            this.c = this$0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Iterable
        public i3h<T> iterator() {
            return this.c.b(this.b);
        }
    }

    public class c extends oa6<T> {
        public final /* synthetic */ Object b;
        public final /* synthetic */ srg c;

        public c(final srg this$0, final Object val$root) {
            this.b = val$root;
            this.c = this$0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Iterable
        public i3h<T> iterator() {
            return this.c.a(this.b);
        }
    }

    public class d extends oa6<T> {
        public final /* synthetic */ Object b;
        public final /* synthetic */ srg c;

        public d(final srg this$0, final Object val$root) {
            this.b = val$root;
            this.c = this$0;
        }

        @Override // java.lang.Iterable
        public i3h<T> iterator() {
            return new e(this.b);
        }
    }

    public final class e extends i3h<T> implements k5c<T> {
        public final Queue<T> a;

        public e(T root) {
            ArrayDeque arrayDeque = new ArrayDeque();
            this.a = arrayDeque;
            arrayDeque.add(root);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.a.isEmpty();
        }

        @Override // java.util.Iterator, defpackage.k5c
        public T next() {
            T tRemove = this.a.remove();
            e48.addAll(this.a, srg.this.children(tRemove));
            return tRemove;
        }

        @Override // defpackage.k5c
        public T peek() {
            return this.a.element();
        }
    }

    public final class f extends d2<T> {
        public final ArrayDeque<g<T>> c;

        public f(T root) {
            ArrayDeque<g<T>> arrayDeque = new ArrayDeque<>();
            this.c = arrayDeque;
            arrayDeque.addLast(expand(root));
        }

        private g<T> expand(T t) {
            return new g<>(t, srg.this.children(t).iterator());
        }

        @Override // defpackage.d2
        @tv1
        public T computeNext() {
            while (!this.c.isEmpty()) {
                g<T> last = this.c.getLast();
                if (!last.b.hasNext()) {
                    this.c.removeLast();
                    return last.a;
                }
                this.c.addLast(expand(last.b.next()));
            }
            return a();
        }
    }

    public static final class g<T> {
        public final T a;
        public final Iterator<T> b;

        public g(T t, Iterator<T> it) {
            this.a = (T) bqc.checkNotNull(t);
            this.b = (Iterator) bqc.checkNotNull(it);
        }
    }

    public final class h extends i3h<T> {
        public final Deque<Iterator<T>> a;

        public h(T root) {
            ArrayDeque arrayDeque = new ArrayDeque();
            this.a = arrayDeque;
            arrayDeque.addLast(f48.singletonIterator(bqc.checkNotNull(root)));
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.a.isEmpty();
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
        @Override // java.util.Iterator
        public T next() {
            Iterator<T> last = this.a.getLast();
            T t = (T) bqc.checkNotNull(last.next());
            if (!last.hasNext()) {
                this.a.removeLast();
            }
            Iterator<T> it = srg.this.children(t).iterator();
            if (it.hasNext()) {
                this.a.addLast(it);
            }
            return t;
        }
    }

    @Deprecated
    public static <T> srg<T> using(final bn6<T, ? extends Iterable<T>> nodeToChildrenFunction) {
        bqc.checkNotNull(nodeToChildrenFunction);
        return new a(nodeToChildrenFunction);
    }

    public i3h<T> a(T root) {
        return new f(root);
    }

    public i3h<T> b(T root) {
        return new h(root);
    }

    @Deprecated
    public final oa6<T> breadthFirstTraversal(final T root) {
        bqc.checkNotNull(root);
        return new d(this, root);
    }

    public abstract Iterable<T> children(T root);

    @Deprecated
    public final oa6<T> postOrderTraversal(final T root) {
        bqc.checkNotNull(root);
        return new c(this, root);
    }

    @Deprecated
    public final oa6<T> preOrderTraversal(final T root) {
        bqc.checkNotNull(root);
        return new b(this, root);
    }
}
