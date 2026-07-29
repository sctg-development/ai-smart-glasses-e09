package defpackage;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/1771")
@kza
public abstract class xy8 {

    @ex7
    public static final cc0.c<Map<String, ?>> b = cc0.c.create("internal:health-checking-config");

    @ex7
    public static final b.C0784b<l> c = b.C0784b.create("internal:health-check-consumer-listener");

    @ex7
    public static final cc0.c<Boolean> d = cc0.c.create("internal:has-health-check-producer-listener");
    public static final cc0.c<Boolean> e = cc0.c.create("io.grpc.IS_PETIOLE_POLICY");

    @Deprecated
    public static final k f = new a();
    public int a;

    public class a extends k {
        @Override // xy8.k
        public g pickSubchannel(h hVar) {
            return g.withNoResult();
        }

        public String toString() {
            return "EMPTY_PICKER";
        }
    }

    @h55("https://github.com/grpc/grpc-java/issues/1771")
    public static final class b {
        public final List<nw4> a;
        public final cc0 b;
        public final Object[][] c;

        @h55("https://github.com/grpc/grpc-java/issues/1771")
        public static final class a {
            public List<nw4> a;
            public cc0 b = cc0.c;
            public Object[][] c = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);

            /* JADX INFO: Access modifiers changed from: private */
            public a copyCustomOptions(Object[][] objArr) {
                Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, objArr.length, 2);
                this.c = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
                return this;
            }

            public <T> a addOption(C0784b<T> c0784b, T t) {
                bqc.checkNotNull(c0784b, "key");
                bqc.checkNotNull(t, "value");
                int length = 0;
                while (true) {
                    Object[][] objArr = this.c;
                    if (length >= objArr.length) {
                        length = -1;
                        break;
                    }
                    if (c0784b.equals(objArr[length][0])) {
                        break;
                    }
                    length++;
                }
                if (length == -1) {
                    Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, this.c.length + 1, 2);
                    Object[][] objArr3 = this.c;
                    System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
                    this.c = objArr2;
                    length = objArr2.length - 1;
                }
                this.c[length] = new Object[]{c0784b, t};
                return this;
            }

            public b build() {
                return new b(this.a, this.b, this.c, null);
            }

            public a setAddresses(nw4 nw4Var) {
                this.a = Collections.singletonList(nw4Var);
                return this;
            }

            public a setAttributes(cc0 cc0Var) {
                this.b = (cc0) bqc.checkNotNull(cc0Var, "attrs");
                return this;
            }

            public a setAddresses(List<nw4> list) {
                bqc.checkArgument(!list.isEmpty(), "addrs is empty");
                this.a = Collections.unmodifiableList(new ArrayList(list));
                return this;
            }
        }

        /* JADX INFO: renamed from: xy8$b$b, reason: collision with other inner class name */
        @h55("https://github.com/grpc/grpc-java/issues/1771")
        public static final class C0784b<T> {
            public final String a;
            public final T b;

            private C0784b(String str, T t) {
                this.a = str;
                this.b = t;
            }

            public static <T> C0784b<T> create(String str) {
                bqc.checkNotNull(str, "debugString");
                return new C0784b<>(str, null);
            }

            public static <T> C0784b<T> createWithDefault(String str, T t) {
                bqc.checkNotNull(str, "debugString");
                return new C0784b<>(str, t);
            }

            public T getDefault() {
                return this.b;
            }

            public String toString() {
                return this.a;
            }
        }

        public /* synthetic */ b(List list, cc0 cc0Var, Object[][] objArr, a aVar) {
            this(list, cc0Var, objArr);
        }

        public static a newBuilder() {
            return new a();
        }

        public List<nw4> getAddresses() {
            return this.a;
        }

        public cc0 getAttributes() {
            return this.b;
        }

        public <T> T getOption(C0784b<T> c0784b) {
            bqc.checkNotNull(c0784b, "key");
            int i = 0;
            while (true) {
                Object[][] objArr = this.c;
                if (i >= objArr.length) {
                    return (T) c0784b.b;
                }
                if (c0784b.equals(objArr[i][0])) {
                    return (T) this.c[i][1];
                }
                i++;
            }
        }

        public a toBuilder() {
            return newBuilder().setAddresses(this.a).setAttributes(this.b).copyCustomOptions(this.c);
        }

        public String toString() {
            return tia.toStringHelper(this).add("addrs", this.a).add("attrs", this.b).add("customOptions", Arrays.deepToString(this.c)).toString();
        }

        private b(List<nw4> list, cc0 cc0Var, Object[][] objArr) {
            this.a = (List) bqc.checkNotNull(list, "addresses are not set");
            this.b = (cc0) bqc.checkNotNull(cc0Var, "attrs");
            this.c = (Object[][]) bqc.checkNotNull(objArr, "customOptions");
        }
    }

    @Deprecated
    public static final class c extends k {
        public final fhf a;

        public c(fhf fhfVar) {
            this.a = (fhf) bqc.checkNotNull(fhfVar, "error");
        }

        @Override // xy8.k
        public g pickSubchannel(h hVar) {
            return g.withError(this.a);
        }

        public String toString() {
            return tia.toStringHelper(this).add("error", this.a).toString();
        }
    }

    @h55("https://github.com/grpc/grpc-java/issues/1771")
    @e9g
    public static abstract class d {
        public abstract xy8 newLoadBalancer(f fVar);
    }

    public static final class e extends k {
        public final g a;

        public e(g gVar) {
            this.a = (g) bqc.checkNotNull(gVar, "result");
        }

        @Override // xy8.k
        public g pickSubchannel(h hVar) {
            return this.a;
        }

        public String toString() {
            return "FixedResultPicker(" + this.a + wja.d;
        }
    }

    @h55("https://github.com/grpc/grpc-java/issues/1771")
    @e9g
    public static abstract class f {
        public he9 createOobChannel(List<nw4> list, String str) {
            throw new UnsupportedOperationException();
        }

        public abstract he9 createOobChannel(nw4 nw4Var, String str);

        public he9 createResolvingOobChannel(String str) {
            return createResolvingOobChannelBuilder(str).build();
        }

        @Deprecated
        public ie9<?> createResolvingOobChannelBuilder(String str) {
            throw new UnsupportedOperationException("Not implemented");
        }

        public j createSubchannel(b bVar) {
            throw new UnsupportedOperationException();
        }

        public abstract String getAuthority();

        public ds1 getChannelCredentials() {
            return getUnsafeChannelCredentials().withoutBearerTokens();
        }

        public os1 getChannelLogger() {
            throw new UnsupportedOperationException();
        }

        public yra.b getNameResolverArgs() {
            throw new UnsupportedOperationException();
        }

        public bsa getNameResolverRegistry() {
            throw new UnsupportedOperationException();
        }

        public ScheduledExecutorService getScheduledExecutorService() {
            throw new UnsupportedOperationException();
        }

        public xsf getSynchronizationContext() {
            throw new UnsupportedOperationException();
        }

        public ds1 getUnsafeChannelCredentials() {
            throw new UnsupportedOperationException();
        }

        @h55("https://github.com/grpc/grpc-java/issues/8088")
        @Deprecated
        public void ignoreRefreshNameResolutionCheck() {
        }

        public void refreshNameResolution() {
            throw new UnsupportedOperationException();
        }

        public abstract void updateBalancingState(@tya ys2 ys2Var, @tya k kVar);

        public void updateOobChannelAddresses(he9 he9Var, nw4 nw4Var) {
            throw new UnsupportedOperationException();
        }

        public ie9<?> createResolvingOobChannelBuilder(String str, ds1 ds1Var) {
            throw new UnsupportedOperationException();
        }

        public void updateOobChannelAddresses(he9 he9Var, List<nw4> list) {
            throw new UnsupportedOperationException();
        }
    }

    @h55("https://github.com/grpc/grpc-java/issues/1771")
    public static abstract class h {
        public abstract bm1 getCallOptions();

        public abstract bda getHeaders();

        public abstract hea<?, ?> getMethodDescriptor();
    }

    @h55("https://github.com/grpc/grpc-java/issues/1771")
    public static final class i {
        public final List<nw4> a;
        public final cc0 b;

        @i1b
        public final Object c;

        @h55("https://github.com/grpc/grpc-java/issues/1771")
        public static final class a {
            public List<nw4> a;
            public cc0 b = cc0.c;

            @i1b
            public Object c;

            public i build() {
                return new i(this.a, this.b, this.c, null);
            }

            public a setAddresses(List<nw4> list) {
                this.a = list;
                return this;
            }

            public a setAttributes(cc0 cc0Var) {
                this.b = cc0Var;
                return this;
            }

            public a setLoadBalancingPolicyConfig(@i1b Object obj) {
                this.c = obj;
                return this;
            }
        }

        public /* synthetic */ i(List list, cc0 cc0Var, Object obj, a aVar) {
            this(list, cc0Var, obj);
        }

        public static a newBuilder() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return v3b.equal(this.a, iVar.a) && v3b.equal(this.b, iVar.b) && v3b.equal(this.c, iVar.c);
        }

        public List<nw4> getAddresses() {
            return this.a;
        }

        public cc0 getAttributes() {
            return this.b;
        }

        @i1b
        public Object getLoadBalancingPolicyConfig() {
            return this.c;
        }

        public int hashCode() {
            return v3b.hashCode(this.a, this.b, this.c);
        }

        public a toBuilder() {
            return newBuilder().setAddresses(this.a).setAttributes(this.b).setLoadBalancingPolicyConfig(this.c);
        }

        public String toString() {
            return tia.toStringHelper(this).add("addresses", this.a).add("attributes", this.b).add("loadBalancingPolicyConfig", this.c).toString();
        }

        private i(List<nw4> list, cc0 cc0Var, Object obj) {
            this.a = Collections.unmodifiableList(new ArrayList((Collection) bqc.checkNotNull(list, "addresses")));
            this.b = (cc0) bqc.checkNotNull(cc0Var, "attributes");
            this.c = obj;
        }
    }

    @h55("https://github.com/grpc/grpc-java/issues/1771")
    public static abstract class j {
        @ex7
        public as1 asChannel() {
            throw new UnsupportedOperationException();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x000f  */
        public final nw4 getAddresses() {
            boolean z;
            List<nw4> allAddresses = getAllAddresses();
            if (allAddresses != null) {
                z = allAddresses.size() == 1;
            }
            bqc.checkState(z, "%s does not have exactly one group", allAddresses);
            return allAddresses.get(0);
        }

        public List<nw4> getAllAddresses() {
            throw new UnsupportedOperationException();
        }

        public abstract cc0 getAttributes();

        public os1 getChannelLogger() {
            throw new UnsupportedOperationException();
        }

        @ex7
        public Object getInternalSubchannel() {
            throw new UnsupportedOperationException();
        }

        public abstract void requestConnection();

        public abstract void shutdown();

        public void start(l lVar) {
            throw new UnsupportedOperationException("Not implemented");
        }

        public void updateAddresses(List<nw4> list) {
            throw new UnsupportedOperationException();
        }
    }

    @h55("https://github.com/grpc/grpc-java/issues/1771")
    @e9g
    public static abstract class k {
        public abstract g pickSubchannel(h hVar);

        @Deprecated
        public void requestConnection() {
        }
    }

    public interface l {
        void onSubchannelState(zs2 zs2Var);
    }

    public fhf acceptResolvedAddresses(i iVar) {
        if (!iVar.getAddresses().isEmpty() || canHandleEmptyAddressListFromNameResolution()) {
            int i2 = this.a;
            this.a = i2 + 1;
            if (i2 == 0) {
                handleResolvedAddresses(iVar);
            }
            this.a = 0;
            return fhf.e;
        }
        fhf fhfVarWithDescription = fhf.t.withDescription("NameResolver returned no usable address. addrs=" + iVar.getAddresses() + ", attrs=" + iVar.getAttributes());
        handleNameResolutionError(fhfVarWithDescription);
        return fhfVarWithDescription;
    }

    public boolean canHandleEmptyAddressListFromNameResolution() {
        return false;
    }

    public abstract void handleNameResolutionError(fhf fhfVar);

    public void handleResolvedAddresses(i iVar) {
        int i2 = this.a;
        this.a = i2 + 1;
        if (i2 == 0) {
            acceptResolvedAddresses(iVar);
        }
        this.a = 0;
    }

    @Deprecated
    public void handleSubchannelState(j jVar, zs2 zs2Var) {
    }

    public void requestConnection() {
    }

    public abstract void shutdown();

    @h55("https://github.com/grpc/grpc-java/issues/1771")
    @ak7
    public static final class g {
        public static final g e = new g(null, null, fhf.e, false);

        @i1b
        public final j a;

        @i1b
        public final f22.a b;
        public final fhf c;
        public final boolean d;

        private g(@i1b j jVar, @i1b f22.a aVar, fhf fhfVar, boolean z) {
            this.a = jVar;
            this.b = aVar;
            this.c = (fhf) bqc.checkNotNull(fhfVar, "status");
            this.d = z;
        }

        public static g withDrop(fhf fhfVar) {
            bqc.checkArgument(!fhfVar.isOk(), "drop status shouldn't be OK");
            return new g(null, null, fhfVar, true);
        }

        public static g withError(fhf fhfVar) {
            bqc.checkArgument(!fhfVar.isOk(), "error status shouldn't be OK");
            return new g(null, null, fhfVar, false);
        }

        public static g withNoResult() {
            return e;
        }

        public static g withSubchannel(j jVar, @i1b f22.a aVar) {
            return new g((j) bqc.checkNotNull(jVar, "subchannel"), aVar, fhf.e, false);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return v3b.equal(this.a, gVar.a) && v3b.equal(this.c, gVar.c) && v3b.equal(this.b, gVar.b) && this.d == gVar.d;
        }

        public fhf getStatus() {
            return this.c;
        }

        @i1b
        public f22.a getStreamTracerFactory() {
            return this.b;
        }

        @i1b
        public j getSubchannel() {
            return this.a;
        }

        public int hashCode() {
            return v3b.hashCode(this.a, this.c, this.b, Boolean.valueOf(this.d));
        }

        public boolean isDrop() {
            return this.d;
        }

        public String toString() {
            return tia.toStringHelper(this).add("subchannel", this.a).add("streamTracerFactory", this.b).add("status", this.c).add("drop", this.d).toString();
        }

        public static g withSubchannel(j jVar) {
            return withSubchannel(jVar, null);
        }
    }
}
