package defpackage;

import android.content.Context;
import java.lang.annotation.Annotation;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final class vn5 {

    public static final class a<T> implements dk2 {
        public static final a<T> a = new a<>();

        @Override // defpackage.dk2
        public final g13 create(wj2 wj2Var) {
            t08.reifiedOperationMarker(4, "T");
            Object obj = wj2Var.get(f2d.qualified(Annotation.class, Executor.class));
            t08.checkNotNullExpressionValue(obj, "get(...)");
            return r05.from((Executor) obj);
        }
    }

    @dza
    public static final jl5 app(@dza fl5 fl5Var, @dza String str) {
        t08.checkNotNullParameter(fl5Var, "<this>");
        t08.checkNotNullParameter(str, "name");
        jl5 jl5Var = jl5.getInstance(str);
        t08.checkNotNullExpressionValue(jl5Var, "getInstance(...)");
        return jl5Var;
    }

    private static final /* synthetic */ <T extends Annotation> oj2<g13> coroutineDispatcher() {
        t08.reifiedOperationMarker(4, "T");
        oj2.b bVarBuilder = oj2.builder(f2d.qualified(Annotation.class, g13.class));
        t08.reifiedOperationMarker(4, "T");
        oj2.b bVarAdd = bVarBuilder.add(iz3.required((f2d<?>) f2d.qualified(Annotation.class, Executor.class)));
        t08.needClassReification();
        oj2<g13> oj2VarBuild = bVarAdd.factory(a.a).build();
        t08.checkNotNullExpressionValue(oj2VarBuild, "build(...)");
        return oj2VarBuild;
    }

    @dza
    public static final jl5 getApp(@dza fl5 fl5Var) {
        t08.checkNotNullParameter(fl5Var, "<this>");
        jl5 jl5Var = jl5.getInstance();
        t08.checkNotNullExpressionValue(jl5Var, "getInstance(...)");
        return jl5Var;
    }

    @dza
    public static final yn5 getOptions(@dza fl5 fl5Var) {
        t08.checkNotNullParameter(fl5Var, "<this>");
        yn5 options = getApp(fl5.a).getOptions();
        t08.checkNotNullExpressionValue(options, "getOptions(...)");
        return options;
    }

    @k1b
    public static final jl5 initialize(@dza fl5 fl5Var, @dza Context context) {
        t08.checkNotNullParameter(fl5Var, "<this>");
        t08.checkNotNullParameter(context, "context");
        return jl5.initializeApp(context);
    }

    @dza
    public static final jl5 initialize(@dza fl5 fl5Var, @dza Context context, @dza yn5 yn5Var) {
        t08.checkNotNullParameter(fl5Var, "<this>");
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(yn5Var, "options");
        jl5 jl5VarInitializeApp = jl5.initializeApp(context, yn5Var);
        t08.checkNotNullExpressionValue(jl5VarInitializeApp, "initializeApp(...)");
        return jl5VarInitializeApp;
    }

    @dza
    public static final jl5 initialize(@dza fl5 fl5Var, @dza Context context, @dza yn5 yn5Var, @dza String str) {
        t08.checkNotNullParameter(fl5Var, "<this>");
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(yn5Var, "options");
        t08.checkNotNullParameter(str, "name");
        jl5 jl5VarInitializeApp = jl5.initializeApp(context, yn5Var, str);
        t08.checkNotNullExpressionValue(jl5VarInitializeApp, "initializeApp(...)");
        return jl5VarInitializeApp;
    }
}
