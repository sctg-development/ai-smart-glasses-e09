package com.google.firebase.auth;

import defpackage.dza;
import defpackage.fl5;
import defpackage.gm6;
import defpackage.jl5;
import defpackage.kya;
import defpackage.t08;
import defpackage.u1h;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    @dza
    public static final ActionCodeSettings actionCodeSettings(@kya gm6<? super ActionCodeSettings.a, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "init");
        ActionCodeSettings.a aVarNewBuilder = ActionCodeSettings.newBuilder();
        t08.checkNotNullExpressionValue(aVarNewBuilder, "newBuilder(...)");
        gm6Var.invoke(aVarNewBuilder);
        ActionCodeSettings actionCodeSettingsBuild = aVarNewBuilder.build();
        t08.checkNotNullExpressionValue(actionCodeSettingsBuild, "build(...)");
        return actionCodeSettingsBuild;
    }

    @dza
    public static final FirebaseAuth auth(@kya fl5 fl5Var, @kya jl5 jl5Var) {
        t08.checkNotNullParameter(fl5Var, "<this>");
        t08.checkNotNullParameter(jl5Var, "app");
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(jl5Var);
        t08.checkNotNullExpressionValue(firebaseAuth, "getInstance(...)");
        return firebaseAuth;
    }

    @dza
    public static final FirebaseAuth getAuth(@kya fl5 fl5Var) {
        t08.checkNotNullParameter(fl5Var, "<this>");
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        t08.checkNotNullExpressionValue(firebaseAuth, "getInstance(...)");
        return firebaseAuth;
    }

    @dza
    public static final AuthCredential oAuthCredential(@kya String str, @kya gm6<? super b.C0258b, u1h> gm6Var) {
        t08.checkNotNullParameter(str, "providerId");
        t08.checkNotNullParameter(gm6Var, "init");
        b.C0258b c0258bNewCredentialBuilder = b.newCredentialBuilder(str);
        t08.checkNotNullExpressionValue(c0258bNewCredentialBuilder, "newCredentialBuilder(...)");
        gm6Var.invoke(c0258bNewCredentialBuilder);
        AuthCredential authCredentialBuild = c0258bNewCredentialBuilder.build();
        t08.checkNotNullExpressionValue(authCredentialBuild, "build(...)");
        return authCredentialBuild;
    }

    @dza
    public static final b oAuthProvider(@kya String str, @kya gm6<? super b.a, u1h> gm6Var) {
        t08.checkNotNullParameter(str, "providerId");
        t08.checkNotNullParameter(gm6Var, "init");
        b.a aVarNewBuilder = b.newBuilder(str);
        t08.checkNotNullExpressionValue(aVarNewBuilder, "newBuilder(...)");
        gm6Var.invoke(aVarNewBuilder);
        b bVarBuild = aVarNewBuilder.build();
        t08.checkNotNullExpressionValue(bVarBuild, "build(...)");
        return bVarBuild;
    }

    @dza
    public static final UserProfileChangeRequest userProfileChangeRequest(@kya gm6<? super UserProfileChangeRequest.a, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "init");
        UserProfileChangeRequest.a aVar = new UserProfileChangeRequest.a();
        gm6Var.invoke(aVar);
        UserProfileChangeRequest userProfileChangeRequestBuild = aVar.build();
        t08.checkNotNullExpressionValue(userProfileChangeRequestBuild, "build(...)");
        return userProfileChangeRequestBuild;
    }

    @dza
    public static final b oAuthProvider(@kya String str, @kya FirebaseAuth firebaseAuth, @kya gm6<? super b.a, u1h> gm6Var) {
        t08.checkNotNullParameter(str, "providerId");
        t08.checkNotNullParameter(firebaseAuth, "firebaseAuth");
        t08.checkNotNullParameter(gm6Var, "init");
        b.a aVarNewBuilder = b.newBuilder(str, firebaseAuth);
        t08.checkNotNullExpressionValue(aVarNewBuilder, "newBuilder(...)");
        gm6Var.invoke(aVarNewBuilder);
        b bVarBuild = aVarNewBuilder.build();
        t08.checkNotNullExpressionValue(bVarBuild, "build(...)");
        return bVarBuild;
    }
}
