package defpackage;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.SigningInfo;
import android.credentials.CredentialOption;
import android.os.Bundle;
import android.service.credentials.BeginGetCredentialRequest;
import android.service.credentials.CreateCredentialRequest;
import android.service.credentials.GetCredentialRequest;
import android.util.Log;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes3.dex */
@smd(34)
public final class o6c {

    @dza
    public static final a a = new a(null);

    @dza
    public static final String b = "PendingIntentHandler";

    @p9f({"SMAP\nPendingIntentHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PendingIntentHandler.kt\nandroidx/credentials/provider/PendingIntentHandler$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,335:1\n1#2:336\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: o6c$a$a, reason: collision with other inner class name */
        public static final class C0572a extends ah8 implements gm6<CredentialOption, n63> {
            public static final C0572a a = new C0572a();

            public C0572a() {
                super(1);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ n63 invoke(CredentialOption credentialOption) {
                return invoke2(n6c.a(credentialOption));
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final n63 invoke2(CredentialOption credentialOption) {
                n63.a aVar = n63.g;
                String type = credentialOption.getType();
                t08.checkNotNullExpressionValue(type, "option.type");
                Bundle credentialRetrievalData = credentialOption.getCredentialRetrievalData();
                t08.checkNotNullExpressionValue(credentialRetrievalData, "option.credentialRetrievalData");
                Bundle candidateQueryData = credentialOption.getCandidateQueryData();
                t08.checkNotNullExpressionValue(candidateQueryData, "option.candidateQueryData");
                boolean zIsSystemProviderRequired = credentialOption.isSystemProviderRequired();
                Set<ComponentName> allowedProviders = credentialOption.getAllowedProviders();
                t08.checkNotNullExpressionValue(allowedProviders, "option.allowedProviders");
                return aVar.createFrom(type, credentialRetrievalData, candidateQueryData, zIsSystemProviderRequired, allowedProviders);
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final n63 retrieveProviderGetCredentialRequest$lambda$1(gm6 gm6Var, Object obj) {
            t08.checkNotNullParameter(gm6Var, "$tmp0");
            return (n63) gm6Var.invoke(obj);
        }

        @lb8
        @k1b
        public final nw0 retrieveBeginGetCredentialRequest(@dza Intent intent) {
            t08.checkNotNullParameter(intent, "intent");
            BeginGetCredentialRequest beginGetCredentialRequestA = f6c.a(intent.getParcelableExtra("android.service.credentials.extra.BEGIN_GET_CREDENTIAL_REQUEST", e6c.a()));
            if (beginGetCredentialRequestA != null) {
                return zx0.a.convertToJetpackRequest$credentials_release(beginGetCredentialRequestA);
            }
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @lb8
        @k1b
        public final e0d retrieveProviderCreateCredentialRequest(@dza Intent intent) {
            t08.checkNotNullParameter(intent, "intent");
            CreateCredentialRequest createCredentialRequestA = p5c.a(intent.getParcelableExtra("android.service.credentials.extra.CREATE_CREDENTIAL_REQUEST", g6c.a()));
            if (createCredentialRequestA == 0) {
                Log.i(o6c.b, "Request not found in pendingIntent");
                return (e0d) createCredentialRequestA;
            }
            j53.a aVar = j53.i;
            String type = createCredentialRequestA.getType();
            t08.checkNotNullExpressionValue(type, "frameworkReq.type");
            Bundle data = createCredentialRequestA.getData();
            t08.checkNotNullExpressionValue(data, "frameworkReq.data");
            Bundle data2 = createCredentialRequestA.getData();
            t08.checkNotNullExpressionValue(data2, "frameworkReq.data");
            j53 j53VarCreateFrom = aVar.createFrom(type, data, data2, false, createCredentialRequestA.getCallingAppInfo().getOrigin());
            if (j53VarCreateFrom == null) {
                return null;
            }
            String packageName = createCredentialRequestA.getCallingAppInfo().getPackageName();
            t08.checkNotNullExpressionValue(packageName, "frameworkReq.callingAppInfo.packageName");
            SigningInfo signingInfo = createCredentialRequestA.getCallingAppInfo().getSigningInfo();
            t08.checkNotNullExpressionValue(signingInfo, "frameworkReq.callingAppInfo.signingInfo");
            return new e0d(j53VarCreateFrom, new bn1(packageName, signingInfo, createCredentialRequestA.getCallingAppInfo().getOrigin()));
        }

        @lb8
        @k1b
        public final f0d retrieveProviderGetCredentialRequest(@dza Intent intent) {
            t08.checkNotNullParameter(intent, "intent");
            GetCredentialRequest getCredentialRequestA = z5c.a(intent.getParcelableExtra("android.service.credentials.extra.GET_CREDENTIAL_REQUEST", n5c.a()));
            if (getCredentialRequestA == null) {
                Log.i(o6c.b, "Get request from framework is null");
                return null;
            }
            f0d.a aVar = f0d.c;
            Stream stream = getCredentialRequestA.getCredentialOptions().stream();
            final C0572a c0572a = C0572a.a;
            Object objCollect = stream.map(new Function() { // from class: h6c
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return o6c.a.retrieveProviderGetCredentialRequest$lambda$1(c0572a, obj);
                }
            }).collect(Collectors.toList());
            t08.checkNotNullExpressionValue(objCollect, "frameworkReq.credentialO…lect(Collectors.toList())");
            String packageName = getCredentialRequestA.getCallingAppInfo().getPackageName();
            t08.checkNotNullExpressionValue(packageName, "frameworkReq.callingAppInfo.packageName");
            SigningInfo signingInfo = getCredentialRequestA.getCallingAppInfo().getSigningInfo();
            t08.checkNotNullExpressionValue(signingInfo, "frameworkReq.callingAppInfo.signingInfo");
            return aVar.createFrom$credentials_release((List) objCollect, new bn1(packageName, signingInfo, getCredentialRequestA.getCallingAppInfo().getOrigin()));
        }

        @lb8
        public final void setBeginGetCredentialResponse(@dza Intent intent, @dza ow0 ow0Var) {
            t08.checkNotNullParameter(intent, "intent");
            t08.checkNotNullParameter(ow0Var, "response");
            intent.putExtra("android.service.credentials.extra.BEGIN_GET_CREDENTIAL_RESPONSE", zx0.a.convertToFrameworkResponse(ow0Var));
        }

        @lb8
        public final void setCreateCredentialException(@dza Intent intent, @dza f53 f53Var) {
            t08.checkNotNullParameter(intent, "intent");
            t08.checkNotNullParameter(f53Var, "exception");
            h83.a();
            intent.putExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION", g83.a(f53Var.getType(), f53Var.getMessage()));
        }

        @lb8
        public final void setCreateCredentialResponse(@dza Intent intent, @dza k53 k53Var) {
            t08.checkNotNullParameter(intent, "intent");
            t08.checkNotNullParameter(k53Var, "response");
            x5c.a();
            intent.putExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE", w5c.a(k53Var.getData()));
        }

        @lb8
        public final void setGetCredentialException(@dza Intent intent, @dza or6 or6Var) {
            t08.checkNotNullParameter(intent, "intent");
            t08.checkNotNullParameter(or6Var, "exception");
            j83.a();
            intent.putExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION", i83.a(or6Var.getType(), or6Var.getMessage()));
        }

        @lb8
        public final void setGetCredentialResponse(@dza Intent intent, @dza sr6 sr6Var) {
            t08.checkNotNullParameter(intent, "intent");
            t08.checkNotNullParameter(sr6Var, "response");
            u5c.a();
            v5c.a();
            intent.putExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE", t5c.a(s5c.a(sr6Var.getCredential().getType(), sr6Var.getCredential().getData())));
        }

        private a() {
        }
    }

    @lb8
    @k1b
    public static final nw0 retrieveBeginGetCredentialRequest(@dza Intent intent) {
        return a.retrieveBeginGetCredentialRequest(intent);
    }

    @lb8
    @k1b
    public static final e0d retrieveProviderCreateCredentialRequest(@dza Intent intent) {
        return a.retrieveProviderCreateCredentialRequest(intent);
    }

    @lb8
    @k1b
    public static final f0d retrieveProviderGetCredentialRequest(@dza Intent intent) {
        return a.retrieveProviderGetCredentialRequest(intent);
    }

    @lb8
    public static final void setBeginGetCredentialResponse(@dza Intent intent, @dza ow0 ow0Var) {
        a.setBeginGetCredentialResponse(intent, ow0Var);
    }

    @lb8
    public static final void setCreateCredentialException(@dza Intent intent, @dza f53 f53Var) {
        a.setCreateCredentialException(intent, f53Var);
    }

    @lb8
    public static final void setCreateCredentialResponse(@dza Intent intent, @dza k53 k53Var) {
        a.setCreateCredentialResponse(intent, k53Var);
    }

    @lb8
    public static final void setGetCredentialException(@dza Intent intent, @dza or6 or6Var) {
        a.setGetCredentialException(intent, or6Var);
    }

    @lb8
    public static final void setGetCredentialResponse(@dza Intent intent, @dza sr6 sr6Var) {
        a.setGetCredentialResponse(intent, sr6Var);
    }
}
