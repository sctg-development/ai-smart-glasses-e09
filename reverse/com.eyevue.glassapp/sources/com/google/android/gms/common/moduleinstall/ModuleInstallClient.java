package com.google.android.gms.common.moduleinstall;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.common.api.OptionalModuleApi;
import com.google.android.gms.tasks.Task;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public interface ModuleInstallClient extends HasApiKey<Api.ApiOptions.NoOptions> {
    @kya
    Task<ModuleAvailabilityResponse> areModulesAvailable(@kya OptionalModuleApi... optionalModuleApiArr);

    @kya
    Task<Void> deferredInstall(@kya OptionalModuleApi... optionalModuleApiArr);

    @kya
    Task<ModuleInstallIntentResponse> getInstallModulesIntent(@kya OptionalModuleApi... optionalModuleApiArr);

    @ResultIgnorabilityUnspecified
    @kya
    Task<ModuleInstallResponse> installModules(@kya ModuleInstallRequest moduleInstallRequest);

    @kya
    Task<Void> releaseModules(@kya OptionalModuleApi... optionalModuleApiArr);

    @ResultIgnorabilityUnspecified
    @kya
    Task<Boolean> unregisterListener(@kya InstallStatusListener installStatusListener);
}
