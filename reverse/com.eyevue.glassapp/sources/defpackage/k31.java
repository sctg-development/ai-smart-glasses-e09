package defpackage;

import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class k31 extends RuntimeException {
    public final UUID a;
    public final int b;
    public final int c;

    @fpd({fpd.a.LIBRARY_GROUP})
    public k31(String str, UUID uuid, int i, int i2) {
        super(str);
        this.a = uuid;
        this.b = i;
        this.c = i2;
    }
}
