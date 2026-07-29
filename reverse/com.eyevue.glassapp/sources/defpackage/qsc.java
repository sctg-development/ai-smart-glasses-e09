package defpackage;

import android.credentials.PrepareGetCredentialResponse;
import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
@smd(34)
@nrf({"MissingGetterMatchingBuilder"})
public final class qsc {

    @k1b
    public final b a;

    @k1b
    public final dm6<Boolean> b;

    @k1b
    public final dm6<Boolean> c;

    @k1b
    public final gm6<String, Boolean> d;
    public final boolean e;

    @fpd({fpd.a.LIBRARY})
    public static final class a {

        @k1b
        public b a;

        @k1b
        public dm6<Boolean> b;

        @k1b
        public dm6<Boolean> c;

        @k1b
        public gm6<? super String, Boolean> d;

        @k1b
        public PrepareGetCredentialResponse e;

        /* JADX INFO: renamed from: qsc$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0619a extends eo6 implements gm6<String, Boolean> {
            public C0619a(Object obj) {
                super(1, obj, a.class, "hasCredentialType", "hasCredentialType(Ljava/lang/String;)Z", 0);
            }

            @Override // defpackage.gm6
            @dza
            public final Boolean invoke(@dza String str) {
                t08.checkNotNullParameter(str, "p0");
                return Boolean.valueOf(((a) this.receiver).hasCredentialType(str));
            }
        }

        public /* synthetic */ class b extends eo6 implements dm6<Boolean> {
            public b(Object obj) {
                super(0, obj, a.class, "hasAuthenticationResults", "hasAuthenticationResults()Z", 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.dm6
            @dza
            public final Boolean invoke() {
                return Boolean.valueOf(((a) this.receiver).hasAuthenticationResults());
            }
        }

        public /* synthetic */ class c extends eo6 implements dm6<Boolean> {
            public c(Object obj) {
                super(0, obj, a.class, "hasRemoteResults", "hasRemoteResults()Z", 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.dm6
            @dza
            public final Boolean invoke() {
                return Boolean.valueOf(((a) this.receiver).hasRemoteResults());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @zmd("android.permission.CREDENTIAL_MANAGER_QUERY_CANDIDATE_CREDENTIALS")
        public final boolean hasAuthenticationResults() {
            PrepareGetCredentialResponse prepareGetCredentialResponse = this.e;
            t08.checkNotNull(prepareGetCredentialResponse);
            return prepareGetCredentialResponse.hasAuthenticationResults();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @zmd("android.permission.CREDENTIAL_MANAGER_QUERY_CANDIDATE_CREDENTIALS")
        public final boolean hasCredentialType(String str) {
            PrepareGetCredentialResponse prepareGetCredentialResponse = this.e;
            t08.checkNotNull(prepareGetCredentialResponse);
            return prepareGetCredentialResponse.hasCredentialResults(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @zmd("android.permission.CREDENTIAL_MANAGER_QUERY_CANDIDATE_CREDENTIALS")
        public final boolean hasRemoteResults() {
            PrepareGetCredentialResponse prepareGetCredentialResponse = this.e;
            t08.checkNotNull(prepareGetCredentialResponse);
            return prepareGetCredentialResponse.hasRemoteResults();
        }

        @dza
        public final qsc build() {
            return new qsc(this.a, this.b, this.c, this.d, false, null);
        }

        @dza
        public final a setFrameworkResponse(@k1b PrepareGetCredentialResponse prepareGetCredentialResponse) {
            this.e = prepareGetCredentialResponse;
            if (prepareGetCredentialResponse != null) {
                this.d = new C0619a(this);
                this.c = new b(this);
                this.b = new c(this);
            }
            return this;
        }

        @dza
        public final a setPendingGetCredentialHandle(@dza b bVar) {
            t08.checkNotNullParameter(bVar, "handle");
            this.a = bVar;
            return this;
        }
    }

    @smd(34)
    public static final class b {

        @k1b
        public final PrepareGetCredentialResponse.PendingGetCredentialHandle a;

        public b(@k1b PrepareGetCredentialResponse.PendingGetCredentialHandle pendingGetCredentialHandle) {
            this.a = pendingGetCredentialHandle;
            if (Build.VERSION.SDK_INT >= 34) {
                t08.checkNotNull(pendingGetCredentialHandle);
            }
        }

        @fpd({fpd.a.LIBRARY_GROUP})
        @k1b
        public final PrepareGetCredentialResponse.PendingGetCredentialHandle getFrameworkHandle() {
            return this.a;
        }
    }

    @mkh
    public static final class c {

        @k1b
        public dm6<Boolean> a;

        @k1b
        public dm6<Boolean> b;

        @k1b
        public gm6<? super String, Boolean> c;

        @dza
        public final qsc build() {
            return new qsc(null, this.a, this.b, this.c, true, null);
        }

        @dza
        @mkh
        public final c setCredentialTypeDelegate(@dza gm6<? super String, Boolean> gm6Var) {
            t08.checkNotNullParameter(gm6Var, "handler");
            this.c = gm6Var;
            return this;
        }

        @dza
        @mkh
        public final c setHasAuthResultsDelegate(@dza dm6<Boolean> dm6Var) {
            t08.checkNotNullParameter(dm6Var, "handler");
            this.b = dm6Var;
            return this;
        }

        @dza
        @mkh
        public final c setHasRemoteResultsDelegate(@dza dm6<Boolean> dm6Var) {
            t08.checkNotNullParameter(dm6Var, "handler");
            this.a = dm6Var;
            return this;
        }
    }

    public /* synthetic */ qsc(b bVar, dm6 dm6Var, dm6 dm6Var2, gm6 gm6Var, boolean z, oo3 oo3Var) {
        this(bVar, dm6Var, dm6Var2, gm6Var, z);
    }

    @k1b
    public final gm6<String, Boolean> getCredentialTypeDelegate() {
        return this.d;
    }

    @k1b
    public final dm6<Boolean> getHasAuthResultsDelegate() {
        return this.c;
    }

    @k1b
    public final dm6<Boolean> getHasRemoteResultsDelegate() {
        return this.b;
    }

    @k1b
    public final b getPendingGetCredentialHandle() {
        return this.a;
    }

    @zmd("android.permission.CREDENTIAL_MANAGER_QUERY_CANDIDATE_CREDENTIALS")
    public final boolean hasAuthenticationResults() {
        dm6<Boolean> dm6Var = this.c;
        if (dm6Var != null) {
            return dm6Var.invoke().booleanValue();
        }
        return false;
    }

    @zmd("android.permission.CREDENTIAL_MANAGER_QUERY_CANDIDATE_CREDENTIALS")
    public final boolean hasCredentialResults(@dza String str) {
        t08.checkNotNullParameter(str, "credentialType");
        gm6<String, Boolean> gm6Var = this.d;
        if (gm6Var != null) {
            return gm6Var.invoke(str).booleanValue();
        }
        return false;
    }

    @zmd("android.permission.CREDENTIAL_MANAGER_QUERY_CANDIDATE_CREDENTIALS")
    public final boolean hasRemoteResults() {
        dm6<Boolean> dm6Var = this.b;
        if (dm6Var != null) {
            return dm6Var.invoke().booleanValue();
        }
        return false;
    }

    public final boolean isNullHandlesForTest() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private qsc(b bVar, dm6<Boolean> dm6Var, dm6<Boolean> dm6Var2, gm6<? super String, Boolean> gm6Var, boolean z) {
        this.a = bVar;
        this.b = dm6Var;
        this.c = dm6Var2;
        this.d = gm6Var;
        this.e = z;
        if (Build.VERSION.SDK_INT < 34 || z) {
            return;
        }
        t08.checkNotNull(bVar);
    }
}
