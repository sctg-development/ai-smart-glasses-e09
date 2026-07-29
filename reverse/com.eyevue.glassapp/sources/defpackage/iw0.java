package defpackage;

import android.app.slice.Slice;
import android.content.pm.SigningInfo;
import android.os.Bundle;
import android.service.credentials.BeginCreateCredentialRequest;
import android.service.credentials.BeginCreateCredentialResponse;
import android.service.credentials.CallingAppInfo;
import android.service.credentials.CreateEntry;
import android.service.credentials.RemoteEntry;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes3.dex */
@smd(34)
public final class iw0 {

    @dza
    public static final a a = new a(null);

    @p9f({"SMAP\nBeginCreateCredentialUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BeginCreateCredentialUtil.kt\nandroidx/credentials/provider/utils/BeginCreateCredentialUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,165:1\n1855#2,2:166\n1#3:168\n*S KotlinDebug\n*F\n+ 1 BeginCreateCredentialUtil.kt\nandroidx/credentials/provider/utils/BeginCreateCredentialUtil$Companion\n*L\n123#1:166,2\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: iw0$a$a, reason: collision with other inner class name */
        public static final class C0432a extends ah8 implements gm6<CreateEntry, r53> {
            public static final C0432a a = new C0432a();

            public C0432a() {
                super(1);
            }

            @k1b
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final r53 invoke2(CreateEntry createEntry) {
                r53.c cVar = r53.h;
                Slice slice = createEntry.getSlice();
                t08.checkNotNullExpressionValue(slice, "entry.slice");
                return cVar.fromSlice(slice);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ r53 invoke(CreateEntry createEntry) {
                return invoke2(hw0.a(createEntry));
            }
        }

        public static final class b extends ah8 implements gm6<r53, Boolean> {
            public static final b a = new b();

            public b() {
                super(1);
            }

            @Override // defpackage.gm6
            @dza
            public final Boolean invoke(@k1b r53 r53Var) {
                return Boolean.valueOf(r53Var != null);
            }
        }

        public static final class c extends ah8 implements gm6<r53, r53> {
            public static final c a = new c();

            public c() {
                super(1);
            }

            @Override // defpackage.gm6
            public final r53 invoke(@k1b r53 r53Var) {
                t08.checkNotNull(r53Var);
                return r53Var;
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final r53 convertToJetpackResponse$lambda$5(gm6 gm6Var, Object obj) {
            t08.checkNotNullParameter(gm6Var, "$tmp0");
            return (r53) gm6Var.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean convertToJetpackResponse$lambda$6(gm6 gm6Var, Object obj) {
            t08.checkNotNullParameter(gm6Var, "$tmp0");
            return ((Boolean) gm6Var.invoke(obj)).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final r53 convertToJetpackResponse$lambda$7(gm6 gm6Var, Object obj) {
            t08.checkNotNullParameter(gm6Var, "$tmp0");
            return (r53) gm6Var.invoke(obj);
        }

        private final void populateCreateEntries(BeginCreateCredentialResponse.Builder builder, List<r53> list) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Slice slice = r53.h.toSlice((r53) it.next());
                if (slice != null) {
                    builder.addCreateEntry(sv0.a(slice));
                }
            }
        }

        @nrf({"MissingPermission"})
        private final void populateRemoteEntry(BeginCreateCredentialResponse.Builder builder, jgd jgdVar) {
            if (jgdVar == null) {
                return;
            }
            nv0.a();
            builder.setRemoteCreateEntry(cw0.a(jgd.b.toSlice(jgdVar)));
        }

        @dza
        public final BeginCreateCredentialRequest convertToFrameworkRequest(@dza kv0 kv0Var) {
            CallingAppInfo callingAppInfoA;
            t08.checkNotNullParameter(kv0Var, "request");
            if (kv0Var.getCallingAppInfo() != null) {
                qv0.a();
                callingAppInfoA = ov0.a(kv0Var.getCallingAppInfo().getPackageName(), kv0Var.getCallingAppInfo().getSigningInfo(), kv0Var.getCallingAppInfo().getOrigin());
            } else {
                callingAppInfoA = null;
            }
            rv0.a();
            return pv0.a(kv0Var.getType(), kv0Var.getCandidateQueryData(), callingAppInfoA);
        }

        @dza
        public final BeginCreateCredentialResponse convertToFrameworkResponse(@dza lv0 lv0Var) {
            t08.checkNotNullParameter(lv0Var, "response");
            BeginCreateCredentialResponse.Builder builderA = tv0.a();
            populateCreateEntries(builderA, lv0Var.getCreateEntries());
            populateRemoteEntry(builderA, lv0Var.getRemoteEntry());
            BeginCreateCredentialResponse beginCreateCredentialResponseBuild = builderA.build();
            t08.checkNotNullExpressionValue(beginCreateCredentialResponseBuild, "frameworkBuilder.build()");
            return beginCreateCredentialResponseBuild;
        }

        @lb8
        @dza
        public final kv0 convertToJetpackRequest$credentials_release(@dza BeginCreateCredentialRequest beginCreateCredentialRequest) {
            bn1 bn1Var;
            bn1 bn1Var2;
            bn1 bn1Var3;
            t08.checkNotNullParameter(beginCreateCredentialRequest, "request");
            bn1 bn1Var4 = null;
            try {
                String type = beginCreateCredentialRequest.getType();
                int iHashCode = type.hashCode();
                if (iHashCode != -543568185) {
                    if (iHashCode == -95037569 && type.equals(z0d.f)) {
                        lw0.a aVar = lw0.g;
                        Bundle data = beginCreateCredentialRequest.getData();
                        t08.checkNotNullExpressionValue(data, "request.data");
                        CallingAppInfo callingAppInfo = beginCreateCredentialRequest.getCallingAppInfo();
                        if (callingAppInfo != null) {
                            String packageName = callingAppInfo.getPackageName();
                            t08.checkNotNullExpressionValue(packageName, "it.packageName");
                            SigningInfo signingInfo = callingAppInfo.getSigningInfo();
                            t08.checkNotNullExpressionValue(signingInfo, "it.signingInfo");
                            bn1Var3 = new bn1(packageName, signingInfo, callingAppInfo.getOrigin());
                        } else {
                            bn1Var3 = null;
                        }
                        return aVar.createFrom$credentials_release(data, bn1Var3);
                    }
                } else if (type.equals(p1c.g)) {
                    kw0.a aVar2 = kw0.e;
                    Bundle data2 = beginCreateCredentialRequest.getData();
                    t08.checkNotNullExpressionValue(data2, "request.data");
                    CallingAppInfo callingAppInfo2 = beginCreateCredentialRequest.getCallingAppInfo();
                    if (callingAppInfo2 != null) {
                        String packageName2 = callingAppInfo2.getPackageName();
                        t08.checkNotNullExpressionValue(packageName2, "it.packageName");
                        SigningInfo signingInfo2 = callingAppInfo2.getSigningInfo();
                        t08.checkNotNullExpressionValue(signingInfo2, "it.signingInfo");
                        bn1Var = new bn1(packageName2, signingInfo2, callingAppInfo2.getOrigin());
                    } else {
                        bn1Var = null;
                    }
                    return aVar2.createFrom$credentials_release(data2, bn1Var);
                }
                String type2 = beginCreateCredentialRequest.getType();
                t08.checkNotNullExpressionValue(type2, "request.type");
                Bundle data3 = beginCreateCredentialRequest.getData();
                t08.checkNotNullExpressionValue(data3, "request.data");
                CallingAppInfo callingAppInfo3 = beginCreateCredentialRequest.getCallingAppInfo();
                if (callingAppInfo3 != null) {
                    String packageName3 = callingAppInfo3.getPackageName();
                    t08.checkNotNullExpressionValue(packageName3, "it.packageName");
                    SigningInfo signingInfo3 = callingAppInfo3.getSigningInfo();
                    t08.checkNotNullExpressionValue(signingInfo3, "it.signingInfo");
                    bn1Var2 = new bn1(packageName3, signingInfo3, callingAppInfo3.getOrigin());
                } else {
                    bn1Var2 = null;
                }
                return new jw0(type2, data3, bn1Var2);
            } catch (mj6 unused) {
                String type3 = beginCreateCredentialRequest.getType();
                t08.checkNotNullExpressionValue(type3, "request.type");
                Bundle data4 = beginCreateCredentialRequest.getData();
                t08.checkNotNullExpressionValue(data4, "request.data");
                CallingAppInfo callingAppInfo4 = beginCreateCredentialRequest.getCallingAppInfo();
                if (callingAppInfo4 != null) {
                    String packageName4 = callingAppInfo4.getPackageName();
                    t08.checkNotNullExpressionValue(packageName4, "it.packageName");
                    SigningInfo signingInfo4 = callingAppInfo4.getSigningInfo();
                    t08.checkNotNullExpressionValue(signingInfo4, "it.signingInfo");
                    bn1Var4 = new bn1(packageName4, signingInfo4, callingAppInfo4.getOrigin());
                }
                return new jw0(type3, data4, bn1Var4);
            }
        }

        @dza
        public final lv0 convertToJetpackResponse(@dza BeginCreateCredentialResponse beginCreateCredentialResponse) {
            jgd jgdVarFromSlice;
            t08.checkNotNullParameter(beginCreateCredentialResponse, "frameworkResponse");
            Stream stream = beginCreateCredentialResponse.getCreateEntries().stream();
            final C0432a c0432a = C0432a.a;
            Stream map = stream.map(new Function() { // from class: dw0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return iw0.a.convertToJetpackResponse$lambda$5(c0432a, obj);
                }
            });
            final b bVar = b.a;
            Stream streamFilter = map.filter(new Predicate() { // from class: ew0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return iw0.a.convertToJetpackResponse$lambda$6(bVar, obj);
                }
            });
            final c cVar = c.a;
            Object objCollect = streamFilter.map(new Function() { // from class: fw0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return iw0.a.convertToJetpackResponse$lambda$7(cVar, obj);
                }
            }).collect(Collectors.toList());
            t08.checkNotNullExpressionValue(objCollect, "frameworkResponse.create…lect(Collectors.toList())");
            List list = (List) objCollect;
            RemoteEntry remoteCreateEntry = beginCreateCredentialResponse.getRemoteCreateEntry();
            if (remoteCreateEntry != null) {
                jgd.b bVar2 = jgd.b;
                Slice slice = remoteCreateEntry.getSlice();
                t08.checkNotNullExpressionValue(slice, "it.slice");
                jgdVarFromSlice = bVar2.fromSlice(slice);
            } else {
                jgdVarFromSlice = null;
            }
            return new lv0(list, jgdVarFromSlice);
        }

        private a() {
        }
    }
}
