package com.google.firebase;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.a51;
import defpackage.dk2;
import defpackage.dza;
import defpackage.f2d;
import defpackage.fm0;
import defpackage.g13;
import defpackage.iz3;
import defpackage.oj2;
import defpackage.p9f;
import defpackage.r05;
import defpackage.t08;
import defpackage.t82;
import defpackage.us8;
import defpackage.wj2;
import defpackage.wzg;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
@p9f({"SMAP\nFirebase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Firebase.kt\ncom/google/firebase/FirebaseCommonKtxRegistrar\n+ 2 Firebase.kt\ncom/google/firebase/FirebaseKt\n*L\n1#1,82:1\n76#2,6:83\n76#2,6:89\n76#2,6:95\n76#2,6:101\n*S KotlinDebug\n*F\n+ 1 Firebase.kt\ncom/google/firebase/FirebaseCommonKtxRegistrar\n*L\n67#1:83,6\n68#1:89,6\n69#1:95,6\n70#1:101,6\n*E\n"})
@Keep
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {

    public static final class a<T> implements dk2 {
        public static final a<T> a = new a<>();

        @Override // defpackage.dk2
        public final g13 create(wj2 wj2Var) {
            Object obj = wj2Var.get(f2d.qualified(fm0.class, Executor.class));
            t08.checkNotNullExpressionValue(obj, "get(...)");
            return r05.from((Executor) obj);
        }
    }

    public static final class b<T> implements dk2 {
        public static final b<T> a = new b<>();

        @Override // defpackage.dk2
        public final g13 create(wj2 wj2Var) {
            Object obj = wj2Var.get(f2d.qualified(us8.class, Executor.class));
            t08.checkNotNullExpressionValue(obj, "get(...)");
            return r05.from((Executor) obj);
        }
    }

    public static final class c<T> implements dk2 {
        public static final c<T> a = new c<>();

        @Override // defpackage.dk2
        public final g13 create(wj2 wj2Var) {
            Object obj = wj2Var.get(f2d.qualified(a51.class, Executor.class));
            t08.checkNotNullExpressionValue(obj, "get(...)");
            return r05.from((Executor) obj);
        }
    }

    public static final class d<T> implements dk2 {
        public static final d<T> a = new d<>();

        @Override // defpackage.dk2
        public final g13 create(wj2 wj2Var) {
            Object obj = wj2Var.get(f2d.qualified(wzg.class, Executor.class));
            t08.checkNotNullExpressionValue(obj, "get(...)");
            return r05.from((Executor) obj);
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @dza
    public List<oj2<?>> getComponents() {
        oj2 oj2VarBuild = oj2.builder(f2d.qualified(fm0.class, g13.class)).add(iz3.required((f2d<?>) f2d.qualified(fm0.class, Executor.class))).factory(a.a).build();
        t08.checkNotNullExpressionValue(oj2VarBuild, "build(...)");
        oj2 oj2VarBuild2 = oj2.builder(f2d.qualified(us8.class, g13.class)).add(iz3.required((f2d<?>) f2d.qualified(us8.class, Executor.class))).factory(b.a).build();
        t08.checkNotNullExpressionValue(oj2VarBuild2, "build(...)");
        oj2 oj2VarBuild3 = oj2.builder(f2d.qualified(a51.class, g13.class)).add(iz3.required((f2d<?>) f2d.qualified(a51.class, Executor.class))).factory(c.a).build();
        t08.checkNotNullExpressionValue(oj2VarBuild3, "build(...)");
        oj2 oj2VarBuild4 = oj2.builder(f2d.qualified(wzg.class, g13.class)).add(iz3.required((f2d<?>) f2d.qualified(wzg.class, Executor.class))).factory(d.a).build();
        t08.checkNotNullExpressionValue(oj2VarBuild4, "build(...)");
        return t82.listOf((Object[]) new oj2[]{oj2VarBuild, oj2VarBuild2, oj2VarBuild3, oj2VarBuild4});
    }
}
