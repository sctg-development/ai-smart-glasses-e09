package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import javax.net.ssl.KeyManager;
import javax.net.ssl.TrustManager;

/* JADX INFO: loaded from: classes6.dex */
public final class mdg extends ds1 {
    public final boolean a;
    public final byte[] b;
    public final byte[] c;
    public final String d;
    public final List<KeyManager> e;
    public final byte[] f;
    public final List<TrustManager> g;

    public static final class b {
        public boolean a;
        public byte[] b;
        public byte[] c;
        public String d;
        public List<KeyManager> e;
        public byte[] f;
        public List<TrustManager> g;

        private void clearKeyManagers() {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
        }

        private void clearTrustManagers() {
            this.f = null;
            this.g = null;
        }

        public ds1 build() {
            return new mdg(this);
        }

        public b keyManager(File file, File file2) throws IOException {
            return keyManager(file, file2, (String) null);
        }

        public b requireFakeFeature() {
            this.a = true;
            return this;
        }

        public b trustManager(File file) throws IOException {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                return trustManager(fileInputStream);
            } finally {
                fileInputStream.close();
            }
        }

        private b() {
        }

        public b keyManager(File file, File file2, String str) throws IOException {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                fileInputStream = new FileInputStream(file2);
                try {
                    b bVarKeyManager = keyManager(fileInputStream, fileInputStream, str);
                    fileInputStream.close();
                    return bVarKeyManager;
                } finally {
                    fileInputStream.close();
                }
            } catch (Throwable th) {
                fileInputStream.close();
                throw th;
            }
        }

        public b trustManager(InputStream inputStream) throws IOException {
            byte[] byteArray = si1.toByteArray(inputStream);
            clearTrustManagers();
            this.f = byteArray;
            return this;
        }

        public b trustManager(TrustManager... trustManagerArr) {
            List<TrustManager> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(Arrays.asList(trustManagerArr)));
            clearTrustManagers();
            this.g = listUnmodifiableList;
            return this;
        }

        public b keyManager(InputStream inputStream, InputStream inputStream2) throws IOException {
            return keyManager(inputStream, inputStream2, (String) null);
        }

        public b keyManager(InputStream inputStream, InputStream inputStream2, String str) throws IOException {
            byte[] byteArray = si1.toByteArray(inputStream);
            byte[] byteArray2 = si1.toByteArray(inputStream2);
            clearKeyManagers();
            this.b = byteArray;
            this.c = byteArray2;
            this.d = str;
            return this;
        }

        public b keyManager(KeyManager... keyManagerArr) {
            List<KeyManager> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(Arrays.asList(keyManagerArr)));
            clearKeyManagers();
            this.e = listUnmodifiableList;
            return this;
        }
    }

    public enum c {
        FAKE,
        MTLS,
        CUSTOM_MANAGERS
    }

    public mdg(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.g = bVar.g;
    }

    public static ds1 create() {
        return newBuilder().build();
    }

    public static b newBuilder() {
        return new b();
    }

    private static void requiredFeature(Set<c> set, Set<c> set2, c cVar) {
        if (set.contains(cVar)) {
            return;
        }
        set2.add(cVar);
    }

    public byte[] getCertificateChain() {
        byte[] bArr = this.b;
        if (bArr == null) {
            return null;
        }
        return Arrays.copyOf(bArr, bArr.length);
    }

    public List<KeyManager> getKeyManagers() {
        return this.e;
    }

    public byte[] getPrivateKey() {
        byte[] bArr = this.c;
        if (bArr == null) {
            return null;
        }
        return Arrays.copyOf(bArr, bArr.length);
    }

    public String getPrivateKeyPassword() {
        return this.d;
    }

    public byte[] getRootCertificates() {
        byte[] bArr = this.f;
        if (bArr == null) {
            return null;
        }
        return Arrays.copyOf(bArr, bArr.length);
    }

    public List<TrustManager> getTrustManagers() {
        return this.g;
    }

    public Set<c> incomprehensible(Set<c> set) {
        EnumSet enumSetNoneOf = EnumSet.noneOf(c.class);
        if (this.a) {
            requiredFeature(set, enumSetNoneOf, c.FAKE);
        }
        if (this.f != null || this.c != null || this.e != null) {
            requiredFeature(set, enumSetNoneOf, c.MTLS);
        }
        if (this.e != null || this.g != null) {
            requiredFeature(set, enumSetNoneOf, c.CUSTOM_MANAGERS);
        }
        return Collections.unmodifiableSet(enumSetNoneOf);
    }

    @Override // defpackage.ds1
    public ds1 withoutBearerTokens() {
        return this;
    }
}
