package defpackage;

import androidx.lifecycle.q;

/* JADX INFO: loaded from: classes3.dex */
@fb8(name = "Transformations")
public final class ong {

    /* JADX INFO: Add missing generic type declarations: [X] */
    public static final class a<X> extends ah8 implements gm6<X, u1h> {
        public final /* synthetic */ x9a<X> a;
        public final /* synthetic */ gdd.a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(x9a<X> x9aVar, gdd.a aVar) {
            super(1);
            this.a = x9aVar;
            this.b = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Object obj) {
            invoke2(obj);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(X x) {
            X value = this.a.getValue();
            if (this.b.a || ((value == null && x != null) || !(value == null || t08.areEqual(value, x)))) {
                this.b.a = false;
                this.a.setValue(x);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [X] */
    public static final class b<X> extends ah8 implements gm6<X, u1h> {
        public final /* synthetic */ x9a<Y> a;
        public final /* synthetic */ gm6<X, Y> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(x9a<Y> x9aVar, gm6<X, Y> gm6Var) {
            super(1);
            this.a = x9aVar;
            this.b = gm6Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Object obj) {
            invoke2(obj);
            return u1h.a;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(X x) {
            this.a.setValue((Y) this.b.invoke(x));
        }
    }

    public static final class c extends ah8 implements gm6<Object, u1h> {
        public final /* synthetic */ x9a<Object> a;
        public final /* synthetic */ vn6<Object, Object> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(x9a<Object> x9aVar, vn6<Object, Object> vn6Var) {
            super(1);
            this.a = x9aVar;
            this.b = vn6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Object obj) {
            invoke2(obj);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object obj) {
            this.a.setValue(this.b.apply(obj));
        }
    }

    public static final class d implements xgb, wn6 {
        public final /* synthetic */ gm6 a;

        public d(gm6 gm6Var) {
            t08.checkNotNullParameter(gm6Var, "function");
            this.a = gm6Var;
        }

        public final boolean equals(@k1b Object obj) {
            if ((obj instanceof xgb) && (obj instanceof wn6)) {
                return t08.areEqual(getFunctionDelegate(), ((wn6) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // defpackage.wn6
        @dza
        public final km6<?> getFunctionDelegate() {
            return this.a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // defpackage.xgb
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [X] */
    public static final class e<X> extends ah8 implements gm6<X, u1h> {
        public final /* synthetic */ gm6<X, q<Y>> a;
        public final /* synthetic */ gdd.h<q<Y>> b;
        public final /* synthetic */ x9a<Y> c;

        /* JADX INFO: Add missing generic type declarations: [Y] */
        public static final class a<Y> extends ah8 implements gm6<Y, u1h> {
            public final /* synthetic */ x9a<Y> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(x9a<Y> x9aVar) {
                super(1);
                this.a = x9aVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(Object obj) {
                invoke2(obj);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Y y) {
                this.a.setValue(y);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(gm6<X, q<Y>> gm6Var, gdd.h<q<Y>> hVar, x9a<Y> x9aVar) {
            super(1);
            this.a = gm6Var;
            this.b = hVar;
            this.c = x9aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Object obj) {
            invoke2(obj);
            return u1h.a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v2, types: [T, androidx.lifecycle.q, java.lang.Object] */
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
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(X x) {
            ?? r4 = (q) this.a.invoke(x);
            T t = this.b.a;
            if (t != r4) {
                if (t != 0) {
                    x9a<Y> x9aVar = this.c;
                    t08.checkNotNull(t);
                    x9aVar.removeSource((q) t);
                }
                this.b.a = r4;
                if (r4 != 0) {
                    x9a<Y> x9aVar2 = this.c;
                    t08.checkNotNull(r4);
                    x9aVar2.addSource(r4, new d(new a(this.c)));
                }
            }
        }
    }

    public static final class f implements xgb<Object> {

        @k1b
        public q<Object> a;
        public final /* synthetic */ vn6<Object, q<Object>> b;
        public final /* synthetic */ x9a<Object> c;

        public static final class a extends ah8 implements gm6<Object, u1h> {
            public final /* synthetic */ x9a<Object> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(x9a<Object> x9aVar) {
                super(1);
                this.a = x9aVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(Object obj) {
                invoke2(obj);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object obj) {
                this.a.setValue(obj);
            }
        }

        public f(vn6<Object, q<Object>> vn6Var, x9a<Object> x9aVar) {
            this.b = vn6Var;
            this.c = x9aVar;
        }

        @k1b
        public final q<Object> getLiveData() {
            return this.a;
        }

        @Override // defpackage.xgb
        public void onChanged(Object obj) {
            q<Object> qVarApply = this.b.apply(obj);
            q<Object> qVar = this.a;
            if (qVar == qVarApply) {
                return;
            }
            if (qVar != null) {
                x9a<Object> x9aVar = this.c;
                t08.checkNotNull(qVar);
                x9aVar.removeSource(qVar);
            }
            this.a = qVarApply;
            if (qVarApply != null) {
                x9a<Object> x9aVar2 = this.c;
                t08.checkNotNull(qVarApply);
                x9aVar2.addSource(qVarApply, new d(new a(this.c)));
            }
        }

        public final void setLiveData(@k1b q<Object> qVar) {
            this.a = qVar;
        }
    }

    @vv1
    @dza
    @be9
    @fb8(name = "distinctUntilChanged")
    public static final <X> q<X> distinctUntilChanged(@dza q<X> qVar) {
        x9a x9aVar;
        t08.checkNotNullParameter(qVar, "<this>");
        gdd.a aVar = new gdd.a();
        aVar.a = true;
        if (qVar.isInitialized()) {
            aVar.a = false;
            x9aVar = new x9a(qVar.getValue());
        } else {
            x9aVar = new x9a();
        }
        x9aVar.addSource(qVar, new d(new a(x9aVar, aVar)));
        return x9aVar;
    }

    @vv1
    @dza
    @be9
    @fb8(name = "map")
    public static final <X, Y> q<Y> map(@dza q<X> qVar, @dza gm6<X, Y> gm6Var) {
        t08.checkNotNullParameter(qVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        x9a x9aVar = qVar.isInitialized() ? new x9a(gm6Var.invoke(qVar.getValue())) : new x9a();
        x9aVar.addSource(qVar, new d(new b(x9aVar, gm6Var)));
        return x9aVar;
    }

    @vv1
    @dza
    @be9
    @fb8(name = "switchMap")
    public static final <X, Y> q<Y> switchMap(@dza q<X> qVar, @dza gm6<X, q<Y>> gm6Var) {
        q<Y> qVarInvoke;
        t08.checkNotNullParameter(qVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        gdd.h hVar = new gdd.h();
        x9a x9aVar = (qVar.isInitialized() && (qVarInvoke = gm6Var.invoke(qVar.getValue())) != null && qVarInvoke.isInitialized()) ? new x9a(qVarInvoke.getValue()) : new x9a();
        x9aVar.addSource(qVar, new d(new e(gm6Var, hVar, x9aVar)));
        return x9aVar;
    }

    @vv1
    @qz3(level = uz3.HIDDEN, message = "Use kotlin functions, instead of outdated arch core Functions")
    @be9
    @fb8(name = "map")
    public static final /* synthetic */ q map(q qVar, vn6 vn6Var) {
        t08.checkNotNullParameter(qVar, "<this>");
        t08.checkNotNullParameter(vn6Var, "mapFunction");
        x9a x9aVar = new x9a();
        x9aVar.addSource(qVar, new d(new c(x9aVar, vn6Var)));
        return x9aVar;
    }

    @vv1
    @qz3(level = uz3.HIDDEN, message = "Use kotlin functions, instead of outdated arch core Functions")
    @be9
    @fb8(name = "switchMap")
    public static final /* synthetic */ q switchMap(q qVar, vn6 vn6Var) {
        t08.checkNotNullParameter(qVar, "<this>");
        t08.checkNotNullParameter(vn6Var, "switchMapFunction");
        x9a x9aVar = new x9a();
        x9aVar.addSource(qVar, new f(vn6Var, x9aVar));
        return x9aVar;
    }
}
