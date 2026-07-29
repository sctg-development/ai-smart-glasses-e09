package defpackage;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/1704")
@e9g
public final class gk3 {
    public static final g78 c = g78.on(g2.g);
    public static final gk3 d = emptyInstance().with(new l42.a(), true).with(l42.b.a, false);
    public final Map<String, a> a;
    public final byte[] b;

    public static final class a {
        public final fk3 a;
        public final boolean b;

        public a(fk3 fk3Var, boolean z) {
            this.a = (fk3) bqc.checkNotNull(fk3Var, "decompressor");
            this.b = z;
        }
    }

    private gk3(fk3 fk3Var, boolean z, gk3 gk3Var) {
        String messageEncoding = fk3Var.getMessageEncoding();
        bqc.checkArgument(!messageEncoding.contains(","), "Comma is currently not allowed in message encoding");
        int size = gk3Var.a.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap(gk3Var.a.containsKey(fk3Var.getMessageEncoding()) ? size : size + 1);
        for (a aVar : gk3Var.a.values()) {
            String messageEncoding2 = aVar.a.getMessageEncoding();
            if (!messageEncoding2.equals(messageEncoding)) {
                linkedHashMap.put(messageEncoding2, new a(aVar.a, aVar.b));
            }
        }
        linkedHashMap.put(messageEncoding, new a(fk3Var, z));
        this.a = Collections.unmodifiableMap(linkedHashMap);
        this.b = c.join(getAdvertisedMessageEncodings()).getBytes(Charset.forName("US-ASCII"));
    }

    public static gk3 emptyInstance() {
        return new gk3();
    }

    public static gk3 getDefaultInstance() {
        return d;
    }

    public byte[] a() {
        return this.b;
    }

    @h55("https://github.com/grpc/grpc-java/issues/1704")
    public Set<String> getAdvertisedMessageEncodings() {
        HashSet hashSet = new HashSet(this.a.size());
        for (Map.Entry<String, a> entry : this.a.entrySet()) {
            if (entry.getValue().b) {
                hashSet.add(entry.getKey());
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public Set<String> getKnownMessageEncodings() {
        return this.a.keySet();
    }

    @i1b
    public fk3 lookupDecompressor(String str) {
        a aVar = this.a.get(str);
        if (aVar != null) {
            return aVar.a;
        }
        return null;
    }

    public gk3 with(fk3 fk3Var, boolean z) {
        return new gk3(fk3Var, z, this);
    }

    private gk3() {
        this.a = new LinkedHashMap(0);
        this.b = new byte[0];
    }
}
