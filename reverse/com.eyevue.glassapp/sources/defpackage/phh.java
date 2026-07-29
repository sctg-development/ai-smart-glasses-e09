package defpackage;

import androidx.lifecycle.f0;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nViewModelProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelProviderImpl.kt\nandroidx/lifecycle/viewmodel/ViewModelProviderImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,87:1\n1#2:88\n*E\n"})
public final class phh {

    @dza
    public final thh a;

    @dza
    public final f0.c b;

    @dza
    public final e63 c;

    public phh(@dza thh thhVar, @dza f0.c cVar, @dza e63 e63Var) {
        t08.checkNotNullParameter(thhVar, "store");
        t08.checkNotNullParameter(cVar, "factory");
        t08.checkNotNullParameter(e63Var, "extras");
        this.a = thhVar;
        this.b = cVar;
        this.c = e63Var;
    }

    public static /* synthetic */ jhh getViewModel$lifecycle_viewmodel_release$default(phh phhVar, wb8 wb8Var, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = rhh.a.getDefaultKey$lifecycle_viewmodel_release(wb8Var);
        }
        return phhVar.getViewModel$lifecycle_viewmodel_release(wb8Var, str);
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
    @dza
    public final <T extends jhh> T getViewModel$lifecycle_viewmodel_release(@dza wb8<T> wb8Var, @dza String str) {
        t08.checkNotNullParameter(wb8Var, "modelClass");
        t08.checkNotNullParameter(str, "key");
        T t = (T) this.a.get(str);
        if (!wb8Var.isInstance(t)) {
            coa coaVar = new coa(this.c);
            coaVar.set(rhh.a.a, str);
            T t2 = (T) qhh.createViewModel(this.b, wb8Var, coaVar);
            this.a.put(str, t2);
            return t2;
        }
        Object obj = this.b;
        if (obj instanceof f0.e) {
            t08.checkNotNull(t);
            ((f0.e) obj).onRequery(t);
        }
        t08.checkNotNull(t, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
        return t;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public phh(@dza uhh uhhVar, @dza f0.c cVar, @dza e63 e63Var) {
        this(uhhVar.getViewModelStore(), cVar, e63Var);
        t08.checkNotNullParameter(uhhVar, "owner");
        t08.checkNotNullParameter(cVar, "factory");
        t08.checkNotNullParameter(e63Var, "extras");
    }
}
