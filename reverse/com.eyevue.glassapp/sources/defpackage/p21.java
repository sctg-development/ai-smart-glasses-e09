package defpackage;

import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class p21 extends d31 {
    public final UUID a;

    public p21(UUID uuid) {
        super("Characteristic not found with UUID " + uuid);
        this.a = uuid;
    }

    public UUID getCharacteristicUUID() {
        return this.a;
    }

    @Deprecated
    public UUID getCharactersisticUUID() {
        return this.a;
    }
}
