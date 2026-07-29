package defpackage;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class y45 {

    @AutoValue.Builder
    public static abstract class a {
        @kya
        public abstract y45 build();

        @kya
        public abstract a setClearBlob(@l1b byte[] bArr);

        @kya
        public abstract a setEncryptedBlob(@l1b byte[] bArr);
    }

    @kya
    public static a builder() {
        return new dj0.b();
    }

    @l1b
    public abstract byte[] getClearBlob();

    @l1b
    public abstract byte[] getEncryptedBlob();
}
