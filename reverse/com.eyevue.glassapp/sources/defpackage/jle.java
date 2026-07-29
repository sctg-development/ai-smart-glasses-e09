package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class jle {
    public final String a;
    public final Collection<hea<?, ?>> b;
    public final Object c;

    public static final class b {
        public String a;
        public List<hea<?, ?>> b;
        public Object c;

        /* JADX INFO: Access modifiers changed from: private */
        public b addAllMethods(Collection<hea<?, ?>> collection) {
            this.b.addAll(collection);
            return this;
        }

        public b addMethod(hea<?, ?> heaVar) {
            this.b.add((hea) bqc.checkNotNull(heaVar, FirebaseAnalytics.d.v));
            return this;
        }

        public jle build() {
            return new jle(this);
        }

        @h55("https://github.com/grpc/grpc-java/issues/2666")
        public b setName(String str) {
            this.a = (String) bqc.checkNotNull(str, "name");
            return this;
        }

        public b setSchemaDescriptor(@i1b Object obj) {
            this.c = obj;
            return this;
        }

        private b(String str) {
            this.b = new ArrayList();
            setName(str);
        }
    }

    public static void a(String str, Collection<hea<?, ?>> collection) {
        HashSet hashSet = new HashSet(collection.size());
        for (hea<?, ?> heaVar : collection) {
            bqc.checkNotNull(heaVar, FirebaseAnalytics.d.v);
            String serviceName = heaVar.getServiceName();
            bqc.checkArgument(str.equals(serviceName), "service names %s != %s", serviceName, str);
            bqc.checkArgument(hashSet.add(heaVar.getFullMethodName()), "duplicate name %s", heaVar.getFullMethodName());
        }
    }

    public static b newBuilder(String str) {
        return new b(str);
    }

    public Collection<hea<?, ?>> getMethods() {
        return this.b;
    }

    public String getName() {
        return this.a;
    }

    @h55("https://github.com/grpc/grpc-java/issues/2222")
    @i1b
    public Object getSchemaDescriptor() {
        return this.c;
    }

    public String toString() {
        return tia.toStringHelper(this).add("name", this.a).add("schemaDescriptor", this.c).add("methods", this.b).omitNullValues().toString();
    }

    public jle(String str, hea<?, ?>... heaVarArr) {
        this(str, Arrays.asList(heaVarArr));
    }

    public jle(String str, Collection<hea<?, ?>> collection) {
        this(newBuilder(str).addAllMethods((Collection) bqc.checkNotNull(collection, "methods")));
    }

    private jle(b bVar) {
        String str = bVar.a;
        this.a = str;
        a(str, bVar.b);
        this.b = Collections.unmodifiableList(new ArrayList(bVar.b));
        this.c = bVar.c;
    }
}
