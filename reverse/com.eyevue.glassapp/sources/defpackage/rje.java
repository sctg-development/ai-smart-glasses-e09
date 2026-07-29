package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSerializersModuleBuilders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerializersModuleBuilders.kt\nkotlinx/serialization/modules/SerializersModuleBuildersKt\n*L\n1#1,272:1\n31#1,3:273\n*S KotlinDebug\n*F\n+ 1 SerializersModuleBuilders.kt\nkotlinx/serialization/modules/SerializersModuleBuildersKt\n*L\n15#1:273,3\n*E\n"})
public final class rje {

    public static final class a implements gm6<fmc<Object>, u1h> {
        public static final a a = new a();

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(fmc<Object> fmcVar) {
            t08.checkNotNullParameter(fmcVar, "<this>");
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(fmc<Object> fmcVar) {
            invoke2(fmcVar);
            return u1h.a;
        }
    }

    @dza
    public static final pje EmptySerializersModule() {
        return uje.getEmptySerializersModule();
    }

    @dza
    public static final pje SerializersModule(@dza gm6<? super qje, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "builderAction");
        qje qjeVar = new qje();
        gm6Var.invoke(qjeVar);
        return qjeVar.build();
    }

    public static final /* synthetic */ <T> void contextual(qje qjeVar, tc8<T> tc8Var) {
        t08.checkNotNullParameter(qjeVar, "<this>");
        t08.checkNotNullParameter(tc8Var, "serializer");
        t08.reifiedOperationMarker(4, "T");
        qjeVar.contextual(sdd.getOrCreateKotlinClass(Object.class), tc8Var);
    }

    public static final <Base> void polymorphic(@dza qje qjeVar, @dza wb8<Base> wb8Var, @k1b tc8<Base> tc8Var, @dza gm6<? super fmc<? super Base>, u1h> gm6Var) {
        t08.checkNotNullParameter(qjeVar, "<this>");
        t08.checkNotNullParameter(wb8Var, "baseClass");
        t08.checkNotNullParameter(gm6Var, "builderAction");
        fmc fmcVar = new fmc(wb8Var, tc8Var);
        gm6Var.invoke(fmcVar);
        fmcVar.buildTo(qjeVar);
    }

    public static /* synthetic */ void polymorphic$default(qje qjeVar, wb8 wb8Var, tc8 tc8Var, gm6 gm6Var, int i, Object obj) {
        if ((i & 2) != 0) {
            tc8Var = null;
        }
        if ((i & 4) != 0) {
            gm6Var = a.a;
        }
        t08.checkNotNullParameter(qjeVar, "<this>");
        t08.checkNotNullParameter(wb8Var, "baseClass");
        t08.checkNotNullParameter(gm6Var, "builderAction");
        fmc fmcVar = new fmc(wb8Var, tc8Var);
        gm6Var.invoke(fmcVar);
        fmcVar.buildTo(qjeVar);
    }

    public static final /* synthetic */ <T> pje serializersModuleOf(tc8<T> tc8Var) {
        t08.checkNotNullParameter(tc8Var, "serializer");
        t08.reifiedOperationMarker(4, "T");
        return serializersModuleOf(sdd.getOrCreateKotlinClass(Object.class), tc8Var);
    }

    @dza
    public static final <T> pje serializersModuleOf(@dza wb8<T> wb8Var, @dza tc8<T> tc8Var) {
        t08.checkNotNullParameter(wb8Var, "kClass");
        t08.checkNotNullParameter(tc8Var, "serializer");
        qje qjeVar = new qje();
        qjeVar.contextual(wb8Var, tc8Var);
        return qjeVar.build();
    }
}
