package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCoroutineContextImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineContextImpl.kt\nkotlin/coroutines/CombinedContext\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n1#2:197\n*E\n"})
@nxe(version = "1.3")
public final class ob2 implements y03, Serializable {

    @dza
    public final y03 a;

    @dza
    public final y03.b b;

    @p9f({"SMAP\nCoroutineContextImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineContextImpl.kt\nkotlin/coroutines/CombinedContext$Serialized\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,196:1\n12813#2,3:197\n*S KotlinDebug\n*F\n+ 1 CoroutineContextImpl.kt\nkotlin/coroutines/CombinedContext$Serialized\n*L\n193#1:197,3\n*E\n"})
    public static final class a implements Serializable {

        @dza
        public static final C0574a b = new C0574a(null);
        private static final long serialVersionUID = 0;

        @dza
        public final y03[] a;

        /* JADX INFO: renamed from: ob2$a$a, reason: collision with other inner class name */
        public static final class C0574a {
            public /* synthetic */ C0574a(oo3 oo3Var) {
                this();
            }

            private C0574a() {
            }
        }

        public a(@dza y03[] y03VarArr) {
            t08.checkNotNullParameter(y03VarArr, "elements");
            this.a = y03VarArr;
        }

        private final Object readResolve() {
            y03[] y03VarArr = this.a;
            y03 y03VarPlus = tr4.a;
            for (y03 y03Var : y03VarArr) {
                y03VarPlus = y03VarPlus.plus(y03Var);
            }
            return y03VarPlus;
        }

        @dza
        public final y03[] getElements() {
            return this.a;
        }
    }

    public ob2(@dza y03 y03Var, @dza y03.b bVar) {
        t08.checkNotNullParameter(y03Var, itg.m0);
        t08.checkNotNullParameter(bVar, "element");
        this.a = y03Var;
        this.b = bVar;
    }

    private final boolean contains(y03.b bVar) {
        return t08.areEqual(get(bVar.getKey()), bVar);
    }

    private final boolean containsAll(ob2 ob2Var) {
        while (contains(ob2Var.b)) {
            y03 y03Var = ob2Var.a;
            if (!(y03Var instanceof ob2)) {
                t08.checkNotNull(y03Var, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return contains((y03.b) y03Var);
            }
            ob2Var = (ob2) y03Var;
        }
        return false;
    }

    private final int size() {
        int i = 2;
        ob2 ob2Var = this;
        while (true) {
            y03 y03Var = ob2Var.a;
            ob2Var = y03Var instanceof ob2 ? (ob2) y03Var : null;
            if (ob2Var == null) {
                return i;
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String toString$lambda$2(String str, y03.b bVar) {
        t08.checkNotNullParameter(str, "acc");
        t08.checkNotNullParameter(bVar, "element");
        if (str.length() == 0) {
            return bVar.toString();
        }
        return str + ", " + bVar;
    }

    private final Object writeReplace() {
        int size = size();
        final y03[] y03VarArr = new y03[size];
        final gdd.f fVar = new gdd.f();
        fold(u1h.a, new wm6() { // from class: mb2
            @Override // defpackage.wm6
            public final Object invoke(Object obj, Object obj2) {
                return ob2.writeReplace$lambda$3(y03VarArr, fVar, (u1h) obj, (y03.b) obj2);
            }
        });
        if (fVar.a == size) {
            return new a(y03VarArr);
        }
        throw new IllegalStateException("Check failed.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h writeReplace$lambda$3(y03[] y03VarArr, gdd.f fVar, u1h u1hVar, y03.b bVar) {
        t08.checkNotNullParameter(u1hVar, "<unused var>");
        t08.checkNotNullParameter(bVar, "element");
        int i = fVar.a;
        fVar.a = i + 1;
        y03VarArr[i] = bVar;
        return u1h.a;
    }

    public boolean equals(@k1b Object obj) {
        if (this != obj) {
            if (obj instanceof ob2) {
                ob2 ob2Var = (ob2) obj;
                if (ob2Var.size() != size() || !ob2Var.containsAll(this)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.y03
    public <R> R fold(R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "operation");
        return wm6Var.invoke((Object) this.a.fold(r, wm6Var), this.b);
    }

    @Override // defpackage.y03
    @k1b
    public <E extends y03.b> E get(@dza y03.c<E> cVar) {
        t08.checkNotNullParameter(cVar, "key");
        ob2 ob2Var = this;
        while (true) {
            E e = (E) ob2Var.b.get(cVar);
            if (e != null) {
                return e;
            }
            y03 y03Var = ob2Var.a;
            if (!(y03Var instanceof ob2)) {
                return (E) y03Var.get(cVar);
            }
            ob2Var = (ob2) y03Var;
        }
    }

    public int hashCode() {
        return this.a.hashCode() + this.b.hashCode();
    }

    @Override // defpackage.y03
    @dza
    public y03 minusKey(@dza y03.c<?> cVar) {
        t08.checkNotNullParameter(cVar, "key");
        if (this.b.get(cVar) != null) {
            return this.a;
        }
        y03 y03VarMinusKey = this.a.minusKey(cVar);
        if (y03VarMinusKey == this.a) {
            return this;
        }
        return y03VarMinusKey == tr4.a ? this.b : new ob2(y03VarMinusKey, this.b);
    }

    @Override // defpackage.y03
    @dza
    public y03 plus(@dza y03 y03Var) {
        return y03.a.plus(this, y03Var);
    }

    @dza
    public String toString() {
        return g2.k + ((String) fold("", new wm6() { // from class: nb2
            @Override // defpackage.wm6
            public final Object invoke(Object obj, Object obj2) {
                return ob2.toString$lambda$2((String) obj, (y03.b) obj2);
            }
        })) + g2.l;
    }
}
