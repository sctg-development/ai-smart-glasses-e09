package defpackage;

import android.os.ParcelUuid;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class kzg {
    public static final ParcelUuid b = new ParcelUuid(y4e.r);
    public static final int c = 2;
    public static final int d = 4;
    public static final int e = 16;
    public final y4e a = new y4e();

    public List<UUID> extractUUIDs(byte[] bArr) {
        return this.a.extractUUIDs(bArr);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public u4e parseFromBytes(byte[] bArr) {
        return this.a.parseFromBytes(bArr);
    }

    @kya
    public Set<UUID> toDistinctSet(@l1b UUID[] uuidArr) {
        if (uuidArr == null) {
            uuidArr = new UUID[0];
        }
        return new HashSet(Arrays.asList(uuidArr));
    }
}
