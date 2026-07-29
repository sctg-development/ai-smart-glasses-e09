package defpackage;

import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes5.dex */
@g17
@np4
public class qrg<C extends Comparable<?>> extends g4<C> implements Serializable {

    @nkh
    public final NavigableMap<sd3<C>, p6d<C>> a;

    @tv1
    @jm8
    public transient Set<p6d<C>> b;

    @tv1
    @jm8
    public transient Set<p6d<C>> c;

    @tv1
    @jm8
    public transient u6d<C> d;

    public final class b extends pf6<p6d<C>> implements Set<p6d<C>> {
        public final Collection<p6d<C>> a;

        public b(Collection<p6d<C>> delegate) {
            this.a = delegate;
        }

        @Override // defpackage.pf6, defpackage.ch6
        /* JADX INFO: renamed from: a */
        public Collection<p6d<C>> m() {
            return this.a;
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(@tv1 Object o) {
            return sne.a(this, o);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return sne.b(this);
        }
    }

    public final class c extends qrg<C> {
        public c() {
            super(new d(qrg.this.a));
        }

        @Override // defpackage.qrg, defpackage.g4, defpackage.u6d
        public void add(p6d<C> rangeToAdd) {
            qrg.this.remove(rangeToAdd);
        }

        @Override // defpackage.qrg, defpackage.u6d
        public u6d<C> complement() {
            return qrg.this;
        }

        @Override // defpackage.qrg, defpackage.g4, defpackage.u6d
        public boolean contains(C value) {
            return !qrg.this.contains(value);
        }

        @Override // defpackage.qrg, defpackage.g4, defpackage.u6d
        public void remove(p6d<C> rangeToRemove) {
            qrg.this.add(rangeToRemove);
        }
    }

    public static final class d<C extends Comparable<?>> extends l3<sd3<C>, p6d<C>> {
        public final NavigableMap<sd3<C>, p6d<C>> a;
        public final NavigableMap<sd3<C>, p6d<C>> b;
        public final p6d<sd3<C>> c;

        public class a extends d2<Map.Entry<sd3<C>, p6d<C>>> {
            public sd3<C> c;
            public final /* synthetic */ sd3 d;
            public final /* synthetic */ k5c e;
            public final /* synthetic */ d f;

            public a(final d this$0, final sd3 val$firstComplementRangeLowerBound, final k5c val$positiveItr) {
                this.d = val$firstComplementRangeLowerBound;
                this.e = val$positiveItr;
                this.f = this$0;
                this.c = val$firstComplementRangeLowerBound;
            }

            @Override // defpackage.d2
            @tv1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<sd3<C>, p6d<C>> computeNext() {
                p6d p6dVarB;
                if (this.f.c.b.j(this.c) || this.c == sd3.a()) {
                    return (Map.Entry) a();
                }
                if (this.e.hasNext()) {
                    p6d p6dVar = (p6d) this.e.next();
                    p6dVarB = p6d.b(this.c, p6dVar.a);
                    this.c = p6dVar.b;
                } else {
                    p6dVarB = p6d.b(this.c, sd3.a());
                    this.c = sd3.a();
                }
                return lg9.immutableEntry(p6dVarB.a, p6dVarB);
            }
        }

        public class b extends d2<Map.Entry<sd3<C>, p6d<C>>> {
            public sd3<C> c;
            public final /* synthetic */ sd3 d;
            public final /* synthetic */ k5c e;
            public final /* synthetic */ d f;

            public b(final d this$0, final sd3 val$firstComplementRangeUpperBound, final k5c val$positiveItr) {
                this.d = val$firstComplementRangeUpperBound;
                this.e = val$positiveItr;
                this.f = this$0;
                this.c = val$firstComplementRangeUpperBound;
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
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<sd3<C>, p6d<C>> computeNext() {
                if (this.c == sd3.c()) {
                    return (Map.Entry) a();
                }
                if (this.e.hasNext()) {
                    p6d p6dVar = (p6d) this.e.next();
                    p6d p6dVarB = p6d.b(p6dVar.b, this.c);
                    this.c = p6dVar.a;
                    if (this.f.c.a.j(p6dVarB.a)) {
                        return lg9.immutableEntry(p6dVarB.a, p6dVarB);
                    }
                } else if (this.f.c.a.j(sd3.c())) {
                    p6d p6dVarB2 = p6d.b(sd3.c(), this.c);
                    this.c = sd3.c();
                    return lg9.immutableEntry(sd3.c(), p6dVarB2);
                }
                return (Map.Entry) a();
            }
        }

        public d(NavigableMap<sd3<C>, p6d<C>> positiveRangesByLowerBound) {
            this(positiveRangesByLowerBound, p6d.all());
        }

        @Override // lg9.a0
        public Iterator<Map.Entry<sd3<C>, p6d<C>>> a() {
            Collection<p6d<C>> collectionValues;
            sd3 sd3VarC;
            if (this.c.hasLowerBound()) {
                collectionValues = this.b.tailMap((sd3) this.c.lowerEndpoint(), this.c.lowerBoundType() == oa1.CLOSED).values();
            } else {
                collectionValues = this.b.values();
            }
            k5c k5cVarPeekingIterator = f48.peekingIterator(collectionValues.iterator());
            if (this.c.contains(sd3.c()) && (!k5cVarPeekingIterator.hasNext() || ((p6d) k5cVarPeekingIterator.peek()).a != sd3.c())) {
                sd3VarC = sd3.c();
            } else {
                if (!k5cVarPeekingIterator.hasNext()) {
                    return f48.d();
                }
                sd3VarC = ((p6d) k5cVarPeekingIterator.next()).b;
            }
            return new a(this, sd3VarC, k5cVarPeekingIterator);
        }

        @Override // defpackage.l3
        public Iterator<Map.Entry<sd3<C>, p6d<C>>> b() {
            sd3<C> sd3VarHigherKey;
            k5c k5cVarPeekingIterator = f48.peekingIterator(this.b.headMap(this.c.hasUpperBound() ? (sd3) this.c.upperEndpoint() : sd3.a(), this.c.hasUpperBound() && this.c.upperBoundType() == oa1.CLOSED).descendingMap().values().iterator());
            if (k5cVarPeekingIterator.hasNext()) {
                sd3VarHigherKey = ((p6d) k5cVarPeekingIterator.peek()).b == sd3.a() ? ((p6d) k5cVarPeekingIterator.next()).a : this.a.higherKey(((p6d) k5cVarPeekingIterator.peek()).b);
            } else {
                if (!this.c.contains(sd3.c()) || this.a.containsKey(sd3.c())) {
                    return f48.d();
                }
                sd3VarHigherKey = this.a.higherKey(sd3.c());
            }
            return new b(this, (sd3) tia.firstNonNull(sd3VarHigherKey, sd3.a()), k5cVarPeekingIterator);
        }

        @Override // java.util.SortedMap
        public Comparator<? super sd3<C>> comparator() {
            return wqb.natural();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tv1 Object key) {
            return get(key) != null;
        }

        @Override // lg9.a0, java.util.AbstractMap, java.util.Map
        public int size() {
            return f48.size(a());
        }

        private d(NavigableMap<sd3<C>, p6d<C>> positiveRangesByLowerBound, p6d<sd3<C>> window) {
            this.a = positiveRangesByLowerBound;
            this.b = new e(positiveRangesByLowerBound);
            this.c = window;
        }

        private NavigableMap<sd3<C>, p6d<C>> subMap(p6d<sd3<C>> subWindow) {
            if (!this.c.isConnected(subWindow)) {
                return rl7.of();
            }
            return new d(this.a, subWindow.intersection(this.c));
        }

        @Override // defpackage.l3, java.util.AbstractMap, java.util.Map
        @tv1
        public p6d<C> get(@tv1 Object key) {
            if (key instanceof sd3) {
                try {
                    sd3<C> sd3Var = (sd3) key;
                    Map.Entry<sd3<C>, p6d<C>> entryFirstEntry = tailMap((sd3) sd3Var, true).firstEntry();
                    if (entryFirstEntry != null && entryFirstEntry.getKey().equals(sd3Var)) {
                        return entryFirstEntry.getValue();
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<sd3<C>, p6d<C>> headMap(sd3<C> toKey, boolean inclusive) {
            return subMap(p6d.upTo(toKey, oa1.a(inclusive)));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<sd3<C>, p6d<C>> tailMap(sd3<C> fromKey, boolean inclusive) {
            return subMap(p6d.downTo(fromKey, oa1.a(inclusive)));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<sd3<C>, p6d<C>> subMap(sd3<C> fromKey, boolean fromInclusive, sd3<C> toKey, boolean toInclusive) {
            return subMap(p6d.range(fromKey, oa1.a(fromInclusive), toKey, oa1.a(toInclusive)));
        }
    }

    @nkh
    public static final class e<C extends Comparable<?>> extends l3<sd3<C>, p6d<C>> {
        public final NavigableMap<sd3<C>, p6d<C>> a;
        public final p6d<sd3<C>> b;

        public class a extends d2<Map.Entry<sd3<C>, p6d<C>>> {
            public final /* synthetic */ Iterator c;
            public final /* synthetic */ e d;

            public a(final e this$0, final Iterator val$backingItr) {
                this.c = val$backingItr;
                this.d = this$0;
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
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<sd3<C>, p6d<C>> computeNext() {
                if (!this.c.hasNext()) {
                    return (Map.Entry) a();
                }
                p6d p6dVar = (p6d) this.c.next();
                return this.d.b.b.j(p6dVar.b) ? (Map.Entry) a() : lg9.immutableEntry(p6dVar.b, p6dVar);
            }
        }

        public class b extends d2<Map.Entry<sd3<C>, p6d<C>>> {
            public final /* synthetic */ k5c c;
            public final /* synthetic */ e d;

            public b(final e this$0, final k5c val$backingItr) {
                this.c = val$backingItr;
                this.d = this$0;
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
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<sd3<C>, p6d<C>> computeNext() {
                if (!this.c.hasNext()) {
                    return (Map.Entry) a();
                }
                p6d p6dVar = (p6d) this.c.next();
                return this.d.b.a.j(p6dVar.b) ? lg9.immutableEntry(p6dVar.b, p6dVar) : (Map.Entry) a();
            }
        }

        public e(NavigableMap<sd3<C>, p6d<C>> rangesByLowerBound) {
            this.a = rangesByLowerBound;
            this.b = p6d.all();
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
        @Override // lg9.a0
        public Iterator<Map.Entry<sd3<C>, p6d<C>>> a() {
            Map.Entry<sd3<C>, p6d<C>> entryLowerEntry;
            Iterator<p6d<C>> it;
            if (this.b.hasLowerBound() && (entryLowerEntry = this.a.lowerEntry((sd3) this.b.lowerEndpoint())) != null) {
                it = this.b.a.j(entryLowerEntry.getValue().b) ? this.a.tailMap(entryLowerEntry.getKey(), true).values().iterator() : this.a.tailMap((sd3) this.b.lowerEndpoint(), true).values().iterator();
            } else {
                it = this.a.values().iterator();
            }
            return new a(this, it);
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
        @Override // defpackage.l3
        public Iterator<Map.Entry<sd3<C>, p6d<C>>> b() {
            k5c k5cVarPeekingIterator = f48.peekingIterator((this.b.hasUpperBound() ? this.a.headMap((sd3) this.b.upperEndpoint(), false).descendingMap().values() : this.a.descendingMap().values()).iterator());
            if (k5cVarPeekingIterator.hasNext() && this.b.b.j(((p6d) k5cVarPeekingIterator.peek()).b)) {
                k5cVarPeekingIterator.next();
            }
            return new b(this, k5cVarPeekingIterator);
        }

        @Override // java.util.SortedMap
        public Comparator<? super sd3<C>> comparator() {
            return wqb.natural();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tv1 Object key) {
            return get(key) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            if (this.b.equals(p6d.all())) {
                return this.a.isEmpty();
            }
            return !a().hasNext();
        }

        @Override // lg9.a0, java.util.AbstractMap, java.util.Map
        public int size() {
            return this.b.equals(p6d.all()) ? this.a.size() : f48.size(a());
        }

        private NavigableMap<sd3<C>, p6d<C>> subMap(p6d<sd3<C>> window) {
            return window.isConnected(this.b) ? new e(this.a, window.intersection(this.b)) : rl7.of();
        }

        @Override // defpackage.l3, java.util.AbstractMap, java.util.Map
        @tv1
        public p6d<C> get(@tv1 Object key) {
            Map.Entry<sd3<C>, p6d<C>> entryLowerEntry;
            if (key instanceof sd3) {
                try {
                    sd3<C> sd3Var = (sd3) key;
                    if (this.b.contains(sd3Var) && (entryLowerEntry = this.a.lowerEntry(sd3Var)) != null && entryLowerEntry.getValue().b.equals(sd3Var)) {
                        return entryLowerEntry.getValue();
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<sd3<C>, p6d<C>> headMap(sd3<C> toKey, boolean inclusive) {
            return subMap(p6d.upTo(toKey, oa1.a(inclusive)));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<sd3<C>, p6d<C>> tailMap(sd3<C> fromKey, boolean inclusive) {
            return subMap(p6d.downTo(fromKey, oa1.a(inclusive)));
        }

        private e(NavigableMap<sd3<C>, p6d<C>> rangesByLowerBound, p6d<sd3<C>> upperBoundWindow) {
            this.a = rangesByLowerBound;
            this.b = upperBoundWindow;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<sd3<C>, p6d<C>> subMap(sd3<C> fromKey, boolean fromInclusive, sd3<C> toKey, boolean toInclusive) {
            return subMap(p6d.range(fromKey, oa1.a(fromInclusive), toKey, oa1.a(toInclusive)));
        }
    }

    public final class f extends qrg<C> {
        public final p6d<C> e;

        /* JADX WARN: Illegal instructions before constructor call */
        public f(p6d<C> restriction) {
            super(new g(p6d.all(), restriction, qrg.this.a));
            this.e = restriction;
        }

        @Override // defpackage.qrg, defpackage.g4, defpackage.u6d
        public void add(p6d<C> rangeToAdd) {
            bqc.checkArgument(this.e.encloses(rangeToAdd), "Cannot add range %s to subRangeSet(%s)", rangeToAdd, this.e);
            qrg.this.add(rangeToAdd);
        }

        @Override // defpackage.qrg, defpackage.g4, defpackage.u6d
        public void clear() {
            qrg.this.remove(this.e);
        }

        @Override // defpackage.qrg, defpackage.g4, defpackage.u6d
        public boolean contains(C value) {
            return this.e.contains(value) && qrg.this.contains(value);
        }

        @Override // defpackage.qrg, defpackage.g4, defpackage.u6d
        public boolean encloses(p6d<C> range) {
            p6d p6dVarRangeEnclosing;
            return (this.e.isEmpty() || !this.e.encloses(range) || (p6dVarRangeEnclosing = qrg.this.rangeEnclosing(range)) == null || p6dVarRangeEnclosing.intersection(this.e).isEmpty()) ? false : true;
        }

        @Override // defpackage.qrg, defpackage.g4, defpackage.u6d
        @tv1
        public p6d<C> rangeContaining(C value) {
            p6d<C> p6dVarRangeContaining;
            if (this.e.contains(value) && (p6dVarRangeContaining = qrg.this.rangeContaining(value)) != null) {
                return p6dVarRangeContaining.intersection(this.e);
            }
            return null;
        }

        @Override // defpackage.qrg, defpackage.g4, defpackage.u6d
        public void remove(p6d<C> rangeToRemove) {
            if (rangeToRemove.isConnected(this.e)) {
                qrg.this.remove(rangeToRemove.intersection(this.e));
            }
        }

        @Override // defpackage.qrg, defpackage.u6d
        public u6d<C> subRangeSet(p6d<C> view) {
            if (view.encloses(this.e)) {
                return this;
            }
            return view.isConnected(this.e) ? new f(this.e.intersection(view)) : ll7.of();
        }
    }

    public static final class g<C extends Comparable<?>> extends l3<sd3<C>, p6d<C>> {
        public final p6d<sd3<C>> a;
        public final p6d<C> b;
        public final NavigableMap<sd3<C>, p6d<C>> c;
        public final NavigableMap<sd3<C>, p6d<C>> d;

        public class a extends d2<Map.Entry<sd3<C>, p6d<C>>> {
            public final /* synthetic */ Iterator c;
            public final /* synthetic */ sd3 d;
            public final /* synthetic */ g e;

            public a(final g this$0, final Iterator val$completeRangeItr, final sd3 val$upperBoundOnLowerBounds) {
                this.c = val$completeRangeItr;
                this.d = val$upperBoundOnLowerBounds;
                this.e = this$0;
            }

            @Override // defpackage.d2
            @tv1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<sd3<C>, p6d<C>> computeNext() {
                if (!this.c.hasNext()) {
                    return (Map.Entry) a();
                }
                p6d p6dVar = (p6d) this.c.next();
                if (this.d.j(p6dVar.a)) {
                    return (Map.Entry) a();
                }
                p6d p6dVarIntersection = p6dVar.intersection(this.e.b);
                return lg9.immutableEntry(p6dVarIntersection.a, p6dVarIntersection);
            }
        }

        public class b extends d2<Map.Entry<sd3<C>, p6d<C>>> {
            public final /* synthetic */ Iterator c;
            public final /* synthetic */ g d;

            public b(final g this$0, final Iterator val$completeRangeItr) {
                this.c = val$completeRangeItr;
                this.d = this$0;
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
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<sd3<C>, p6d<C>> computeNext() {
                if (!this.c.hasNext()) {
                    return (Map.Entry) a();
                }
                p6d p6dVar = (p6d) this.c.next();
                if (this.d.b.a.compareTo((sd3) p6dVar.b) >= 0) {
                    return (Map.Entry) a();
                }
                p6d p6dVarIntersection = p6dVar.intersection(this.d.b);
                return this.d.a.contains(p6dVarIntersection.a) ? lg9.immutableEntry(p6dVarIntersection.a, p6dVarIntersection) : (Map.Entry) a();
            }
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
        @Override // lg9.a0
        public Iterator<Map.Entry<sd3<C>, p6d<C>>> a() {
            Iterator<p6d<C>> it;
            if (!this.b.isEmpty() && !this.a.b.j(this.b.a)) {
                if (this.a.a.j(this.b.a)) {
                    it = this.d.tailMap(this.b.a, false).values().iterator();
                } else {
                    it = this.c.tailMap((sd3) this.a.a.h(), this.a.lowerBoundType() == oa1.CLOSED).values().iterator();
                }
                return new a(this, it, (sd3) wqb.natural().min(this.a.b, sd3.d(this.b.b)));
            }
            return f48.d();
        }

        @Override // defpackage.l3
        public Iterator<Map.Entry<sd3<C>, p6d<C>>> b() {
            if (this.b.isEmpty()) {
                return f48.d();
            }
            sd3 sd3Var = (sd3) wqb.natural().min(this.a.b, sd3.d(this.b.b));
            return new b(this, this.c.headMap((sd3) sd3Var.h(), sd3Var.m() == oa1.CLOSED).descendingMap().values().iterator());
        }

        @Override // java.util.SortedMap
        public Comparator<? super sd3<C>> comparator() {
            return wqb.natural();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tv1 Object key) {
            return get(key) != null;
        }

        @Override // lg9.a0, java.util.AbstractMap, java.util.Map
        public int size() {
            return f48.size(a());
        }

        private g(p6d<sd3<C>> lowerBoundWindow, p6d<C> restriction, NavigableMap<sd3<C>, p6d<C>> rangesByLowerBound) {
            this.a = (p6d) bqc.checkNotNull(lowerBoundWindow);
            this.b = (p6d) bqc.checkNotNull(restriction);
            this.c = (NavigableMap) bqc.checkNotNull(rangesByLowerBound);
            this.d = new e(rangesByLowerBound);
        }

        private NavigableMap<sd3<C>, p6d<C>> subMap(p6d<sd3<C>> window) {
            return !window.isConnected(this.a) ? rl7.of() : new g(this.a.intersection(window), this.b, this.c);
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
        @Override // defpackage.l3, java.util.AbstractMap, java.util.Map
        @tv1
        public p6d<C> get(@tv1 Object key) {
            if (key instanceof sd3) {
                try {
                    sd3<C> sd3Var = (sd3) key;
                    if (this.a.contains(sd3Var) && sd3Var.compareTo((sd3) this.b.a) >= 0 && sd3Var.compareTo((sd3) this.b.b) < 0) {
                        if (sd3Var.equals(this.b.a)) {
                            p6d p6dVar = (p6d) lg9.H(this.c.floorEntry(sd3Var));
                            if (p6dVar != null && p6dVar.b.compareTo((sd3) this.b.a) > 0) {
                                return p6dVar.intersection(this.b);
                            }
                        } else {
                            p6d<C> p6dVar2 = this.c.get(sd3Var);
                            if (p6dVar2 != null) {
                                return p6dVar2.intersection(this.b);
                            }
                        }
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<sd3<C>, p6d<C>> headMap(sd3<C> toKey, boolean inclusive) {
            return subMap(p6d.upTo(toKey, oa1.a(inclusive)));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<sd3<C>, p6d<C>> tailMap(sd3<C> fromKey, boolean inclusive) {
            return subMap(p6d.downTo(fromKey, oa1.a(inclusive)));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<sd3<C>, p6d<C>> subMap(sd3<C> fromKey, boolean fromInclusive, sd3<C> toKey, boolean toInclusive) {
            return subMap(p6d.range(fromKey, oa1.a(fromInclusive), toKey, oa1.a(toInclusive)));
        }
    }

    public static <C extends Comparable<?>> qrg<C> create() {
        return new qrg<>(new TreeMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @tv1
    public p6d<C> rangeEnclosing(p6d<C> range) {
        bqc.checkNotNull(range);
        Map.Entry<sd3<C>, p6d<C>> entryFloorEntry = this.a.floorEntry(range.a);
        if (entryFloorEntry == null || !entryFloorEntry.getValue().encloses(range)) {
            return null;
        }
        return entryFloorEntry.getValue();
    }

    private void replaceRangeWithSameLowerBound(p6d<C> range) {
        if (range.isEmpty()) {
            this.a.remove(range.a);
        } else {
            this.a.put(range.a, range);
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // defpackage.g4, defpackage.u6d
    public void add(p6d<C> p6dVar) {
        bqc.checkNotNull(p6dVar);
        if (p6dVar.isEmpty()) {
            return;
        }
        sd3<C> sd3Var = p6dVar.a;
        sd3<C> sd3Var2 = p6dVar.b;
        Map.Entry<sd3<C>, p6d<C>> entryLowerEntry = this.a.lowerEntry(sd3Var);
        if (entryLowerEntry != null) {
            p6d<C> value = entryLowerEntry.getValue();
            if (value.b.compareTo((sd3) sd3Var) >= 0) {
                if (value.b.compareTo((sd3) sd3Var2) >= 0) {
                    sd3Var2 = value.b;
                }
                sd3Var = value.a;
            }
        }
        Map.Entry<sd3<C>, p6d<C>> entryFloorEntry = this.a.floorEntry(sd3Var2);
        if (entryFloorEntry != null) {
            p6d<C> value2 = entryFloorEntry.getValue();
            if (value2.b.compareTo((sd3) sd3Var2) >= 0) {
                sd3Var2 = value2.b;
            }
        }
        this.a.subMap(sd3Var, sd3Var2).clear();
        replaceRangeWithSameLowerBound(p6d.b(sd3Var, sd3Var2));
    }

    @Override // defpackage.g4, defpackage.u6d
    public /* bridge */ /* synthetic */ void addAll(u6d other) {
        super.addAll(other);
    }

    @Override // defpackage.u6d
    public Set<p6d<C>> asDescendingSetOfRanges() {
        Set<p6d<C>> set = this.c;
        if (set != null) {
            return set;
        }
        b bVar = new b(this.a.descendingMap().values());
        this.c = bVar;
        return bVar;
    }

    @Override // defpackage.u6d
    public Set<p6d<C>> asRanges() {
        Set<p6d<C>> set = this.b;
        if (set != null) {
            return set;
        }
        b bVar = new b(this.a.values());
        this.b = bVar;
        return bVar;
    }

    @Override // defpackage.g4, defpackage.u6d
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // defpackage.u6d
    public u6d<C> complement() {
        u6d<C> u6dVar = this.d;
        if (u6dVar != null) {
            return u6dVar;
        }
        c cVar = new c();
        this.d = cVar;
        return cVar;
    }

    @Override // defpackage.g4, defpackage.u6d
    public /* bridge */ /* synthetic */ boolean contains(Comparable value) {
        return super.contains(value);
    }

    @Override // defpackage.g4, defpackage.u6d
    public boolean encloses(p6d<C> range) {
        bqc.checkNotNull(range);
        Map.Entry<sd3<C>, p6d<C>> entryFloorEntry = this.a.floorEntry(range.a);
        return entryFloorEntry != null && entryFloorEntry.getValue().encloses(range);
    }

    @Override // defpackage.g4, defpackage.u6d
    public /* bridge */ /* synthetic */ boolean enclosesAll(u6d other) {
        return super.enclosesAll(other);
    }

    @Override // defpackage.g4, defpackage.u6d
    public /* bridge */ /* synthetic */ boolean equals(@tv1 Object obj) {
        return super.equals(obj);
    }

    @Override // defpackage.g4, defpackage.u6d
    public boolean intersects(p6d<C> range) {
        bqc.checkNotNull(range);
        Map.Entry<sd3<C>, p6d<C>> entryCeilingEntry = this.a.ceilingEntry(range.a);
        if (entryCeilingEntry != null && entryCeilingEntry.getValue().isConnected(range) && !entryCeilingEntry.getValue().intersection(range).isEmpty()) {
            return true;
        }
        Map.Entry<sd3<C>, p6d<C>> entryLowerEntry = this.a.lowerEntry(range.a);
        return (entryLowerEntry == null || !entryLowerEntry.getValue().isConnected(range) || entryLowerEntry.getValue().intersection(range).isEmpty()) ? false : true;
    }

    @Override // defpackage.g4, defpackage.u6d
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // defpackage.g4, defpackage.u6d
    @tv1
    public p6d<C> rangeContaining(C value) {
        bqc.checkNotNull(value);
        Map.Entry<sd3<C>, p6d<C>> entryFloorEntry = this.a.floorEntry(sd3.d(value));
        if (entryFloorEntry == null || !entryFloorEntry.getValue().contains(value)) {
            return null;
        }
        return entryFloorEntry.getValue();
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
    @Override // defpackage.g4, defpackage.u6d
    public void remove(p6d<C> rangeToRemove) {
        bqc.checkNotNull(rangeToRemove);
        if (rangeToRemove.isEmpty()) {
            return;
        }
        Map.Entry<sd3<C>, p6d<C>> entryLowerEntry = this.a.lowerEntry(rangeToRemove.a);
        if (entryLowerEntry != null) {
            p6d<C> value = entryLowerEntry.getValue();
            if (value.b.compareTo((sd3) rangeToRemove.a) >= 0) {
                if (rangeToRemove.hasUpperBound() && value.b.compareTo((sd3) rangeToRemove.b) >= 0) {
                    replaceRangeWithSameLowerBound(p6d.b(rangeToRemove.b, value.b));
                }
                replaceRangeWithSameLowerBound(p6d.b(value.a, rangeToRemove.a));
            }
        }
        Map.Entry<sd3<C>, p6d<C>> entryFloorEntry = this.a.floorEntry(rangeToRemove.b);
        if (entryFloorEntry != null) {
            p6d<C> value2 = entryFloorEntry.getValue();
            if (rangeToRemove.hasUpperBound() && value2.b.compareTo((sd3) rangeToRemove.b) >= 0) {
                replaceRangeWithSameLowerBound(p6d.b(rangeToRemove.b, value2.b));
            }
        }
        this.a.subMap(rangeToRemove.a, rangeToRemove.b).clear();
    }

    @Override // defpackage.g4, defpackage.u6d
    public /* bridge */ /* synthetic */ void removeAll(u6d other) {
        super.removeAll(other);
    }

    @Override // defpackage.u6d
    public p6d<C> span() {
        Map.Entry<sd3<C>, p6d<C>> entryFirstEntry = this.a.firstEntry();
        Map.Entry<sd3<C>, p6d<C>> entryLastEntry = this.a.lastEntry();
        if (entryFirstEntry == null || entryLastEntry == null) {
            throw new NoSuchElementException();
        }
        return p6d.b(entryFirstEntry.getValue().a, entryLastEntry.getValue().b);
    }

    @Override // defpackage.u6d
    public u6d<C> subRangeSet(p6d<C> view) {
        return view.equals(p6d.all()) ? this : new f(view);
    }

    private qrg(NavigableMap<sd3<C>, p6d<C>> rangesByLowerCut) {
        this.a = rangesByLowerCut;
    }

    public static <C extends Comparable<?>> qrg<C> create(u6d<C> rangeSet) {
        qrg<C> qrgVarCreate = create();
        qrgVarCreate.addAll(rangeSet);
        return qrgVarCreate;
    }

    @Override // defpackage.g4, defpackage.u6d
    public /* bridge */ /* synthetic */ void addAll(Iterable ranges) {
        super.addAll(ranges);
    }

    @Override // defpackage.g4, defpackage.u6d
    public /* bridge */ /* synthetic */ boolean enclosesAll(Iterable ranges) {
        return super.enclosesAll(ranges);
    }

    @Override // defpackage.g4, defpackage.u6d
    public /* bridge */ /* synthetic */ void removeAll(Iterable ranges) {
        super.removeAll(ranges);
    }

    public static <C extends Comparable<?>> qrg<C> create(Iterable<p6d<C>> ranges) {
        qrg<C> qrgVarCreate = create();
        qrgVarCreate.addAll(ranges);
        return qrgVarCreate;
    }
}
