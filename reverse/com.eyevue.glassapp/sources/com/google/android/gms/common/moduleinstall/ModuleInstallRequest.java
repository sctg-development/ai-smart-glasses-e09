package com.google.android.gms.common.moduleinstall;

import com.google.android.gms.common.api.OptionalModuleApi;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.kya;
import defpackage.l1b;
import defpackage.vn1;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class ModuleInstallRequest {
    private final List zaa;

    @l1b
    private final InstallStatusListener zab;

    @l1b
    private final Executor zac;

    public static class Builder {
        private final List zaa = new ArrayList();

        @l1b
        private InstallStatusListener zab;

        @l1b
        private Executor zac;

        @vn1
        @kya
        public Builder addApi(@kya OptionalModuleApi optionalModuleApi) {
            this.zaa.add(optionalModuleApi);
            return this;
        }

        @kya
        public ModuleInstallRequest build() {
            return new ModuleInstallRequest(this.zaa, this.zab, this.zac, true, null);
        }

        @vn1
        @kya
        public Builder setListener(@kya InstallStatusListener installStatusListener, @l1b Executor executor) {
            this.zab = installStatusListener;
            this.zac = executor;
            return this;
        }

        @vn1
        @kya
        public Builder setListener(@kya InstallStatusListener installStatusListener) {
            return setListener(installStatusListener, null);
        }
    }

    public /* synthetic */ ModuleInstallRequest(List list, InstallStatusListener installStatusListener, Executor executor, boolean z, zac zacVar) {
        Preconditions.checkNotNull(list, "APIs must not be null.");
        Preconditions.checkArgument(!list.isEmpty(), "APIs must not be empty.");
        if (executor != null) {
            Preconditions.checkNotNull(installStatusListener, "Listener must not be null when listener executor is set.");
        }
        this.zaa = list;
        this.zab = installStatusListener;
        this.zac = executor;
    }

    @kya
    public static Builder newBuilder() {
        return new Builder();
    }

    @kya
    public List<OptionalModuleApi> getApis() {
        return this.zaa;
    }

    @l1b
    public InstallStatusListener getListener() {
        return this.zab;
    }

    @l1b
    public Executor getListenerExecutor() {
        return this.zac;
    }
}
