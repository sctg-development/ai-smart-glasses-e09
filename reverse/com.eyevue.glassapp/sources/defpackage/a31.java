package defpackage;

import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class a31 extends d31 {
    public final UUID a;

    public a31(UUID uuid) {
        super("Descriptor not found with UUID " + uuid);
        this.a = uuid;
    }

    public UUID getDescriptorUUID() {
        return this.a;
    }
}
