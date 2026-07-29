package defpackage;

import android.app.slice.Slice;
import android.content.pm.SigningInfo;
import android.os.Bundle;
import android.service.credentials.Action;
import android.service.credentials.BeginGetCredentialOption;
import android.service.credentials.BeginGetCredentialRequest;
import android.service.credentials.BeginGetCredentialResponse;
import android.service.credentials.CallingAppInfo;
import android.service.credentials.CredentialEntry;
import android.service.credentials.RemoteEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes3.dex */
@smd(34)
@fpd({fpd.a.LIBRARY_GROUP})
public final class zx0 {

    @dza
    public static final a a = new a(null);

    @p9f({"SMAP\nBeginGetCredentialUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BeginGetCredentialUtil.kt\nandroidx/credentials/provider/utils/BeginGetCredentialUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1855#2,2:179\n1855#2,2:181\n1855#2,2:183\n1855#2,2:185\n1#3:187\n*S KotlinDebug\n*F\n+ 1 BeginGetCredentialUtil.kt\nandroidx/credentials/provider/utils/BeginGetCredentialUtil$Companion\n*L\n43#1:179,2\n86#1:181,2\n99#1:183,2\n112#1:185,2\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: zx0$a$a, reason: collision with other inner class name */
        public static final class C0827a extends ah8 implements gm6<mw0, BeginGetCredentialOption> {
            public static final C0827a a = new C0827a();

            public C0827a() {
                super(1);
            }

            @Override // defpackage.gm6
            public final BeginGetCredentialOption invoke(mw0 mw0Var) {
                a aVar = zx0.a;
                t08.checkNotNullExpressionValue(mw0Var, "option");
                return aVar.convertToJetpackBeginOption(mw0Var);
            }
        }

        public static final class b extends ah8 implements gm6<CredentialEntry, i63> {
            public static final b a = new b();

            public b() {
                super(1);
            }

            @k1b
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final i63 invoke2(CredentialEntry credentialEntry) {
                i63.a aVar = i63.c;
                Slice slice = credentialEntry.getSlice();
                t08.checkNotNullExpressionValue(slice, "entry.slice");
                return aVar.createFrom$credentials_release(slice);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ i63 invoke(CredentialEntry credentialEntry) {
                return invoke2(ay0.a(credentialEntry));
            }
        }

        public static final class c extends ah8 implements gm6<i63, Boolean> {
            public static final c a = new c();

            public c() {
                super(1);
            }

            @Override // defpackage.gm6
            @dza
            public final Boolean invoke(@k1b i63 i63Var) {
                return Boolean.valueOf(i63Var != null);
            }
        }

        public static final class d extends ah8 implements gm6<i63, i63> {
            public static final d a = new d();

            public d() {
                super(1);
            }

            @Override // defpackage.gm6
            public final i63 invoke(@k1b i63 i63Var) {
                t08.checkNotNull(i63Var);
                return i63Var;
            }
        }

        public static final class e extends ah8 implements gm6<Action, u7> {
            public static final e a = new e();

            public e() {
                super(1);
            }

            @k1b
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final u7 invoke2(Action action) {
                u7.b bVar = u7.d;
                Slice slice = action.getSlice();
                t08.checkNotNullExpressionValue(slice, "entry.slice");
                return bVar.fromSlice(slice);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u7 invoke(Action action) {
                return invoke2(dy0.a(action));
            }
        }

        public static final class f extends ah8 implements gm6<u7, Boolean> {
            public static final f a = new f();

            public f() {
                super(1);
            }

            @Override // defpackage.gm6
            @dza
            public final Boolean invoke(@k1b u7 u7Var) {
                return Boolean.valueOf(u7Var != null);
            }
        }

        public static final class g extends ah8 implements gm6<u7, u7> {
            public static final g a = new g();

            public g() {
                super(1);
            }

            @Override // defpackage.gm6
            public final u7 invoke(@k1b u7 u7Var) {
                t08.checkNotNull(u7Var);
                return u7Var;
            }
        }

        public static final class h extends ah8 implements gm6<Action, lg0> {
            public static final h a = new h();

            public h() {
                super(1);
            }

            @k1b
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final lg0 invoke2(Action action) {
                lg0.b bVar = lg0.c;
                Slice slice = action.getSlice();
                t08.checkNotNullExpressionValue(slice, "entry.slice");
                return bVar.fromSlice(slice);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ lg0 invoke(Action action) {
                return invoke2(dy0.a(action));
            }
        }

        public static final class i extends ah8 implements gm6<lg0, Boolean> {
            public static final i a = new i();

            public i() {
                super(1);
            }

            @Override // defpackage.gm6
            @dza
            public final Boolean invoke(@k1b lg0 lg0Var) {
                return Boolean.valueOf(lg0Var != null);
            }
        }

        public static final class j extends ah8 implements gm6<lg0, lg0> {
            public static final j a = new j();

            public j() {
                super(1);
            }

            @Override // defpackage.gm6
            public final lg0 invoke(@k1b lg0 lg0Var) {
                t08.checkNotNull(lg0Var);
                return lg0Var;
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final BeginGetCredentialOption convertToFrameworkRequest$lambda$5(gm6 gm6Var, Object obj) {
            t08.checkNotNullParameter(gm6Var, "$tmp0");
            return jx0.a(gm6Var.invoke(obj));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final BeginGetCredentialOption convertToJetpackBeginOption(mw0 mw0Var) {
            ex0.a();
            return bx0.a(mw0Var.getId(), mw0Var.getType(), mw0Var.getCandidateQueryData());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean convertToJetpackResponse$lambda$10(gm6 gm6Var, Object obj) {
            t08.checkNotNullParameter(gm6Var, "$tmp0");
            return ((Boolean) gm6Var.invoke(obj)).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final u7 convertToJetpackResponse$lambda$11(gm6 gm6Var, Object obj) {
            t08.checkNotNullParameter(gm6Var, "$tmp0");
            return (u7) gm6Var.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final lg0 convertToJetpackResponse$lambda$12(gm6 gm6Var, Object obj) {
            t08.checkNotNullParameter(gm6Var, "$tmp0");
            return (lg0) gm6Var.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean convertToJetpackResponse$lambda$13(gm6 gm6Var, Object obj) {
            t08.checkNotNullParameter(gm6Var, "$tmp0");
            return ((Boolean) gm6Var.invoke(obj)).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final lg0 convertToJetpackResponse$lambda$14(gm6 gm6Var, Object obj) {
            t08.checkNotNullParameter(gm6Var, "$tmp0");
            return (lg0) gm6Var.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final i63 convertToJetpackResponse$lambda$6(gm6 gm6Var, Object obj) {
            t08.checkNotNullParameter(gm6Var, "$tmp0");
            return (i63) gm6Var.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean convertToJetpackResponse$lambda$7(gm6 gm6Var, Object obj) {
            t08.checkNotNullParameter(gm6Var, "$tmp0");
            return ((Boolean) gm6Var.invoke(obj)).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final i63 convertToJetpackResponse$lambda$8(gm6 gm6Var, Object obj) {
            t08.checkNotNullParameter(gm6Var, "$tmp0");
            return (i63) gm6Var.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final u7 convertToJetpackResponse$lambda$9(gm6 gm6Var, Object obj) {
            t08.checkNotNullParameter(gm6Var, "$tmp0");
            return (u7) gm6Var.invoke(obj);
        }

        private final void populateActionEntries(BeginGetCredentialResponse.Builder builder, List<u7> list) {
            for (u7 u7Var : list) {
                zw0.a();
                builder.addAction(yw0.a(u7.d.toSlice(u7Var)));
            }
        }

        private final void populateAuthenticationEntries(BeginGetCredentialResponse.Builder builder, List<lg0> list) {
            for (lg0 lg0Var : list) {
                zw0.a();
                builder.addAuthenticationAction(yw0.a(lg0.c.toSlice(lg0Var)));
            }
        }

        private final void populateCredentialEntries(BeginGetCredentialResponse.Builder builder, List<? extends i63> list) {
            for (i63 i63Var : list) {
                Slice slice$credentials_release = i63.c.toSlice$credentials_release(i63Var);
                if (slice$credentials_release != null) {
                    dx0.a();
                    ex0.a();
                    builder.addCredentialEntry(cx0.a(bx0.a(i63Var.getBeginGetCredentialOption().getId(), i63Var.getType(), Bundle.EMPTY), slice$credentials_release));
                }
            }
        }

        @nrf({"MissingPermission"})
        private final void populateRemoteEntry(BeginGetCredentialResponse.Builder builder, jgd jgdVar) {
            if (jgdVar == null) {
                return;
            }
            nv0.a();
            builder.setRemoteCredentialEntry(cw0.a(jgd.b.toSlice(jgdVar)));
        }

        @dza
        public final BeginGetCredentialRequest convertToFrameworkRequest(@dza nw0 nw0Var) {
            t08.checkNotNullParameter(nw0Var, "request");
            BeginGetCredentialRequest.Builder builderA = gx0.a();
            if (nw0Var.getCallingAppInfo() != null) {
                qv0.a();
                builderA.setCallingAppInfo(ov0.a(nw0Var.getCallingAppInfo().getPackageName(), nw0Var.getCallingAppInfo().getSigningInfo(), nw0Var.getCallingAppInfo().getOrigin()));
            }
            Stream<mw0> stream = nw0Var.getBeginGetCredentialOptions().stream();
            final C0827a c0827a = C0827a.a;
            BeginGetCredentialRequest beginGetCredentialRequestBuild = builderA.setBeginGetCredentialOptions((List) stream.map(new Function() { // from class: yx0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return zx0.a.convertToFrameworkRequest$lambda$5(c0827a, obj);
                }
            }).collect(Collectors.toList())).build();
            t08.checkNotNullExpressionValue(beginGetCredentialRequestBuild, "builder.setBeginGetCrede…\n                .build()");
            return beginGetCredentialRequestBuild;
        }

        @dza
        public final BeginGetCredentialResponse convertToFrameworkResponse(@dza ow0 ow0Var) {
            t08.checkNotNullParameter(ow0Var, "response");
            BeginGetCredentialResponse.Builder builderA = fx0.a();
            populateCredentialEntries(builderA, ow0Var.getCredentialEntries());
            populateActionEntries(builderA, ow0Var.getActions());
            populateAuthenticationEntries(builderA, ow0Var.getAuthenticationActions());
            populateRemoteEntry(builderA, ow0Var.getRemoteEntry());
            BeginGetCredentialResponse beginGetCredentialResponseBuild = builderA.build();
            t08.checkNotNullExpressionValue(beginGetCredentialResponseBuild, "frameworkBuilder.build()");
            return beginGetCredentialResponseBuild;
        }

        @lb8
        @dza
        public final nw0 convertToJetpackRequest$credentials_release(@dza BeginGetCredentialRequest beginGetCredentialRequest) {
            bn1 bn1Var;
            t08.checkNotNullParameter(beginGetCredentialRequest, "request");
            ArrayList arrayList = new ArrayList();
            List beginGetCredentialOptions = beginGetCredentialRequest.getBeginGetCredentialOptions();
            t08.checkNotNullExpressionValue(beginGetCredentialOptions, "request.beginGetCredentialOptions");
            Iterator it = beginGetCredentialOptions.iterator();
            while (it.hasNext()) {
                BeginGetCredentialOption beginGetCredentialOptionA = jx0.a(it.next());
                mw0.a aVar = mw0.d;
                String id = beginGetCredentialOptionA.getId();
                t08.checkNotNullExpressionValue(id, "it.id");
                String type = beginGetCredentialOptionA.getType();
                t08.checkNotNullExpressionValue(type, "it.type");
                Bundle candidateQueryData = beginGetCredentialOptionA.getCandidateQueryData();
                t08.checkNotNullExpressionValue(candidateQueryData, "it.candidateQueryData");
                arrayList.add(aVar.createFrom$credentials_release(id, type, candidateQueryData));
            }
            CallingAppInfo callingAppInfo = beginGetCredentialRequest.getCallingAppInfo();
            if (callingAppInfo != null) {
                String packageName = callingAppInfo.getPackageName();
                t08.checkNotNullExpressionValue(packageName, "it.packageName");
                SigningInfo signingInfo = callingAppInfo.getSigningInfo();
                t08.checkNotNullExpressionValue(signingInfo, "it.signingInfo");
                bn1Var = new bn1(packageName, signingInfo, callingAppInfo.getOrigin());
            } else {
                bn1Var = null;
            }
            return new nw0(arrayList, bn1Var);
        }

        @dza
        public final ow0 convertToJetpackResponse(@dza BeginGetCredentialResponse beginGetCredentialResponse) {
            jgd jgdVarFromSlice;
            t08.checkNotNullParameter(beginGetCredentialResponse, "response");
            Stream stream = beginGetCredentialResponse.getCredentialEntries().stream();
            final b bVar = b.a;
            Stream map = stream.map(new Function() { // from class: rx0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return zx0.a.convertToJetpackResponse$lambda$6(bVar, obj);
                }
            });
            final c cVar = c.a;
            Stream streamFilter = map.filter(new Predicate() { // from class: sx0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return zx0.a.convertToJetpackResponse$lambda$7(cVar, obj);
                }
            });
            final d dVar = d.a;
            Object objCollect = streamFilter.map(new Function() { // from class: tx0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return zx0.a.convertToJetpackResponse$lambda$8(dVar, obj);
                }
            }).collect(Collectors.toList());
            t08.checkNotNullExpressionValue(objCollect, "response.credentialEntri…lect(Collectors.toList())");
            List list = (List) objCollect;
            Stream stream2 = beginGetCredentialResponse.getActions().stream();
            final e eVar = e.a;
            Stream map2 = stream2.map(new Function() { // from class: ux0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return zx0.a.convertToJetpackResponse$lambda$9(eVar, obj);
                }
            });
            final f fVar = f.a;
            Stream streamFilter2 = map2.filter(new Predicate() { // from class: vx0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return zx0.a.convertToJetpackResponse$lambda$10(fVar, obj);
                }
            });
            final g gVar = g.a;
            Object objCollect2 = streamFilter2.map(new Function() { // from class: wx0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return zx0.a.convertToJetpackResponse$lambda$11(gVar, obj);
                }
            }).collect(Collectors.toList());
            t08.checkNotNullExpressionValue(objCollect2, "response.actions.stream(…lect(Collectors.toList())");
            List list2 = (List) objCollect2;
            Stream stream3 = beginGetCredentialResponse.getAuthenticationActions().stream();
            final h hVar = h.a;
            Stream map3 = stream3.map(new Function() { // from class: xx0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return zx0.a.convertToJetpackResponse$lambda$12(hVar, obj);
                }
            });
            final i iVar = i.a;
            Stream streamFilter3 = map3.filter(new Predicate() { // from class: px0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return zx0.a.convertToJetpackResponse$lambda$13(iVar, obj);
                }
            });
            final j jVar = j.a;
            Object objCollect3 = streamFilter3.map(new Function() { // from class: qx0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return zx0.a.convertToJetpackResponse$lambda$14(jVar, obj);
                }
            }).collect(Collectors.toList());
            t08.checkNotNullExpressionValue(objCollect3, "response.authenticationA…lect(Collectors.toList())");
            List list3 = (List) objCollect3;
            RemoteEntry remoteCredentialEntry = beginGetCredentialResponse.getRemoteCredentialEntry();
            if (remoteCredentialEntry != null) {
                jgd.b bVar2 = jgd.b;
                Slice slice = remoteCredentialEntry.getSlice();
                t08.checkNotNullExpressionValue(slice, "it.slice");
                jgdVarFromSlice = bVar2.fromSlice(slice);
            } else {
                jgdVarFromSlice = null;
            }
            return new ow0(list, list2, list3, jgdVarFromSlice);
        }

        private a() {
        }
    }
}
