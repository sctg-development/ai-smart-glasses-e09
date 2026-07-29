package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class po3 implements lw2 {
    public static final po3 f = new po3(Collections.emptyMap());
    public int d;
    public final Map<String, byte[]> e;

    public po3() {
        this(Collections.emptyMap());
    }

    private static void addValues(HashMap<String, byte[]> map, Map<String, Object> map2) {
        for (Map.Entry<String, Object> entry : map2.entrySet()) {
            map.put(entry.getKey(), getBytes(entry.getValue()));
        }
    }

    private static Map<String, byte[]> applyMutations(Map<String, byte[]> map, mw2 mw2Var) {
        HashMap map2 = new HashMap(map);
        removeValues(map2, mw2Var.getRemovedValues());
        addValues(map2, mw2Var.getEditedValues());
        return map2;
    }

    private static byte[] getBytes(Object obj) {
        if (obj instanceof Long) {
            return ByteBuffer.allocate(8).putLong(((Long) obj).longValue()).array();
        }
        if (obj instanceof String) {
            return ((String) obj).getBytes(StandardCharsets.UTF_8);
        }
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        throw new IllegalArgumentException();
    }

    private static boolean isMetadataEqual(Map<String, byte[]> map, Map<String, byte[]> map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<String, byte[]> entry : map.entrySet()) {
            if (!Arrays.equals(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    private static void removeValues(HashMap<String, byte[]> map, List<String> list) {
        for (int i = 0; i < list.size(); i++) {
            map.remove(list.get(i));
        }
    }

    @Override // defpackage.lw2
    public final boolean contains(String str) {
        return this.e.containsKey(str);
    }

    public po3 copyWithMutationsApplied(mw2 mw2Var) {
        Map<String, byte[]> mapApplyMutations = applyMutations(this.e, mw2Var);
        return isMetadataEqual(this.e, mapApplyMutations) ? this : new po3(mapApplyMutations);
    }

    public Set<Map.Entry<String, byte[]>> entrySet() {
        return this.e.entrySet();
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || po3.class != obj.getClass()) {
            return false;
        }
        return isMetadataEqual(this.e, ((po3) obj).e);
    }

    @Override // defpackage.lw2
    @l1b
    public final byte[] get(String str, @l1b byte[] bArr) {
        byte[] bArr2 = this.e.get(str);
        return bArr2 != null ? Arrays.copyOf(bArr2, bArr2.length) : bArr;
    }

    public int hashCode() {
        if (this.d == 0) {
            int iHashCode = 0;
            for (Map.Entry<String, byte[]> entry : this.e.entrySet()) {
                iHashCode += Arrays.hashCode(entry.getValue()) ^ entry.getKey().hashCode();
            }
            this.d = iHashCode;
        }
        return this.d;
    }

    public po3(Map<String, byte[]> map) {
        this.e = Collections.unmodifiableMap(map);
    }

    @Override // defpackage.lw2
    @l1b
    public final String get(String str, @l1b String str2) {
        byte[] bArr = this.e.get(str);
        return bArr != null ? new String(bArr, StandardCharsets.UTF_8) : str2;
    }

    @Override // defpackage.lw2
    public final long get(String str, long j) {
        byte[] bArr = this.e.get(str);
        return bArr != null ? ByteBuffer.wrap(bArr).getLong() : j;
    }
}
