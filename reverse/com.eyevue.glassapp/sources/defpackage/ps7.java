package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes5.dex */
public final class ps7 {

    @dza
    public static final a c = new a(null);

    @dza
    public final String a;

    @dza
    public final String b;

    public static final class a {

        /* JADX INFO: renamed from: ps7$a$a, reason: collision with other inner class name */
        @si3(c = "com.google.firebase.sessions.InstallationId$Companion", f = "InstallationId.kt", i = {0, 1}, l = {31, 39}, m = "create", n = {"firebaseInstallations", "authToken"}, s = {"L$0", "L$0"})
        public static final class C0605a extends xy2 {
            public Object a;
            public /* synthetic */ Object b;
            public int d;

            public C0605a(uy2<? super C0605a> uy2Var) {
                super(uy2Var);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                this.b = obj;
                this.d |= Integer.MIN_VALUE;
                return a.this.create(null, this);
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:37:0x008a  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v17 */
        /* JADX WARN: Type inference failed for: r10v4 */
        /* JADX WARN: Type inference failed for: r10v5, types: [sn5] */
        /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, sn5] */
        /* JADX WARN: Type inference failed for: r9v1 */
        /* JADX WARN: Type inference failed for: r9v14 */
        /* JADX WARN: Type inference failed for: r9v15 */
        /* JADX WARN: Type inference failed for: r9v16 */
        /* JADX WARN: Type inference failed for: r9v17 */
        /* JADX WARN: Type inference failed for: r9v18 */
        /* JADX WARN: Type inference failed for: r9v19 */
        /* JADX WARN: Type inference failed for: r9v2 */
        /* JADX WARN: Type inference failed for: r9v20 */
        /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r9v6 */
        /* JADX WARN: Type inference failed for: r9v7 */
        @k1b
        public final Object create(@dza sn5 sn5Var, @dza uy2<? super ps7> uy2Var) {
            C0605a c0605a;
            ?? r10;
            String str;
            ?? r9;
            String str2;
            if (uy2Var instanceof C0605a) {
                c0605a = (C0605a) uy2Var;
                int i = c0605a.d;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0605a.d = i - Integer.MIN_VALUE;
                } else {
                    c0605a = new C0605a(uy2Var);
                }
            } else {
                c0605a = new C0605a(uy2Var);
            }
            Object objAwait = c0605a.b;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = c0605a.d;
            String str3 = "";
            try {
                try {
                    if (i2 != 0) {
                        if (i2 == 1) {
                            sn5 sn5Var2 = (sn5) c0605a.a;
                            opd.throwOnFailure(objAwait);
                            sn5Var = sn5Var2;
                        } else {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            String str4 = (String) c0605a.a;
                            opd.throwOnFailure(objAwait);
                            sn5Var = str4;
                        }
                        str2 = (String) objAwait;
                        r9 = sn5Var;
                        if (str2 != null) {
                            str3 = str2;
                            r9 = sn5Var;
                        }
                        return new ps7(str3, r9, null);
                    }
                    opd.throwOnFailure(objAwait);
                    Task<rs7> token = sn5Var.getToken(false);
                    t08.checkNotNullExpressionValue(token, "getToken(...)");
                    c0605a.a = sn5Var;
                    c0605a.d = 1;
                    objAwait = vyf.await(token, c0605a);
                    sn5Var = sn5Var;
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    String token2 = ((rs7) objAwait).getToken();
                    r10 = sn5Var;
                    str = token2;
                } catch (Exception e) {
                    Log.w(bo5.d, "Error getting authentication token.", e);
                    r10 = sn5Var;
                    str = "";
                }
                Task<String> id = r10.getId();
                t08.checkNotNullExpressionValue(id, "getId(...)");
                c0605a.a = str;
                c0605a.d = 2;
                objAwait = vyf.await(id, c0605a);
                sn5Var = str;
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = (String) objAwait;
                r9 = sn5Var;
                if (str2 != null) {
                    str3 = str2;
                    r9 = sn5Var;
                }
            } catch (Exception e2) {
                Log.w(bo5.d, "Error getting Firebase installation id .", e2);
                r9 = sn5Var;
            }
            return new ps7(str3, r9, null);
        }

        private a() {
        }
    }

    public /* synthetic */ ps7(String str, String str2, oo3 oo3Var) {
        this(str, str2);
    }

    @dza
    public final String getAuthToken() {
        return this.b;
    }

    @dza
    public final String getFid() {
        return this.a;
    }

    private ps7(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
