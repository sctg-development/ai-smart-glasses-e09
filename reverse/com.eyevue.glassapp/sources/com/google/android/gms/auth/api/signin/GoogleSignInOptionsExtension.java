package com.google.android.gms.auth.api.signin;

import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import defpackage.kya;
import defpackage.l1b;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public interface GoogleSignInOptionsExtension {

    @KeepForSdk
    public static final int FITNESS = 3;

    @KeepForSdk
    public static final int GAMES = 1;

    @KeepForSdk
    int getExtensionType();

    @KeepForSdk
    @l1b
    List<Scope> getImpliedScopes();

    @kya
    @KeepForSdk
    Bundle toBundle();
}
