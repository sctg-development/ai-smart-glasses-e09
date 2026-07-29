package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class rke {
    public final jle a;
    public final Map<String, oke<?, ?>> b;

    public static b builder(String str) {
        return new b(str);
    }

    @ex7
    public oke<?, ?> getMethod(String str) {
        return this.b.get(str);
    }

    public Collection<oke<?, ?>> getMethods() {
        return this.b.values();
    }

    public jle getServiceDescriptor() {
        return this.a;
    }

    public static final class b {
        public final String a;
        public final jle b;
        public final Map<String, oke<?, ?>> c;

        public <ReqT, RespT> b addMethod(hea<ReqT, RespT> heaVar, ake<ReqT, RespT> akeVar) {
            return addMethod(oke.create((hea) bqc.checkNotNull(heaVar, "method must not be null"), (ake) bqc.checkNotNull(akeVar, "handler must not be null")));
        }

        public rke build() {
            jle jleVar = this.b;
            if (jleVar == null) {
                ArrayList arrayList = new ArrayList(this.c.size());
                Iterator<oke<?, ?>> it = this.c.values().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getMethodDescriptor());
                }
                jleVar = new jle(this.a, arrayList);
            }
            HashMap map = new HashMap(this.c);
            for (hea<?, ?> heaVar : jleVar.getMethods()) {
                oke okeVar = (oke) map.remove(heaVar.getFullMethodName());
                if (okeVar == null) {
                    throw new IllegalStateException("No method bound for descriptor entry " + heaVar.getFullMethodName());
                }
                if (okeVar.getMethodDescriptor() != heaVar) {
                    throw new IllegalStateException("Bound method for " + heaVar.getFullMethodName() + " not same instance as method in service descriptor");
                }
            }
            if (map.size() <= 0) {
                return new rke(jleVar, this.c);
            }
            throw new IllegalStateException("No entry in descriptor matching bound method " + ((oke) map.values().iterator().next()).getMethodDescriptor().getFullMethodName());
        }

        private b(String str) {
            this.c = new HashMap();
            this.a = (String) bqc.checkNotNull(str, "serviceName");
            this.b = null;
        }

        public <ReqT, RespT> b addMethod(oke<ReqT, RespT> okeVar) {
            hea<ReqT, RespT> methodDescriptor = okeVar.getMethodDescriptor();
            bqc.checkArgument(this.a.equals(methodDescriptor.getServiceName()), "Method name should be prefixed with service name and separated with '/'. Expected service name: '%s'. Actual fully qualifed method name: '%s'.", this.a, methodDescriptor.getFullMethodName());
            String fullMethodName = methodDescriptor.getFullMethodName();
            bqc.checkState(!this.c.containsKey(fullMethodName), "Method by same name already registered: %s", fullMethodName);
            this.c.put(fullMethodName, okeVar);
            return this;
        }

        private b(jle jleVar) {
            this.c = new HashMap();
            this.b = (jle) bqc.checkNotNull(jleVar, "serviceDescriptor");
            this.a = jleVar.getName();
        }
    }

    private rke(jle jleVar, Map<String, oke<?, ?>> map) {
        this.a = (jle) bqc.checkNotNull(jleVar, "serviceDescriptor");
        this.b = Collections.unmodifiableMap(new HashMap(map));
    }

    public static b builder(jle jleVar) {
        return new b(jleVar);
    }
}
