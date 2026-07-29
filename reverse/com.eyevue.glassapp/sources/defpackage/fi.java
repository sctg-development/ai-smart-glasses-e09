package defpackage;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class fi {
    public final y4e a = new y4e();

    public List<UUID> extractUUIDs(byte[] bArr) {
        return this.a.extractUUIDs(bArr);
    }

    @kya
    public Set<UUID> toDistinctSet(@l1b UUID[] uuidArr) {
        if (uuidArr == null) {
            uuidArr = new UUID[0];
        }
        return new HashSet(Arrays.asList(uuidArr));
    }
}
