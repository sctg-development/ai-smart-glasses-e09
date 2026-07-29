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
public final class ndg extends gke {
    public final boolean a;
    public final byte[] b;
    public final byte[] c;
    public final String d;
    public final List<KeyManager> e;
    public final c f;
    public final byte[] g;
    public final List<TrustManager> h;

    public static final class b {
        public boolean a;
        public byte[] b;
        public byte[] c;
        public String d;
        public List<KeyManager> e;
        public c f;
        public byte[] g;
        public List<TrustManager> h;

        private void clearKeyManagers() {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
        }

        private void clearTrustManagers() {
            this.g = null;
            this.h = null;
        }

        public gke build() {
            if (this.b == null && this.e == null) {
                throw new IllegalStateException("A key manager is required");
            }
            return new ndg(this);
        }

        public b clientAuth(c cVar) {
            bqc.checkNotNull(cVar, "clientAuth");
            this.f = cVar;
            return this;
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
            this.f = c.NONE;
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
            this.g = byteArray;
            return this;
        }

        public b trustManager(TrustManager... trustManagerArr) {
            List<TrustManager> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(Arrays.asList(trustManagerArr)));
            clearTrustManagers();
            this.h = listUnmodifiableList;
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
        NONE,
        OPTIONAL,
        REQUIRE
    }

    public enum d {
        FAKE,
        MTLS,
        CUSTOM_MANAGERS
    }

    public ndg(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.g = bVar.g;
        this.h = bVar.h;
    }

    public static gke create(File file, File file2) throws IOException {
        return newBuilder().keyManager(file, file2).build();
    }

    public static b newBuilder() {
        return new b();
    }

    private static void requiredFeature(Set<d> set, Set<d> set2, d dVar) {
        if (set.contains(dVar)) {
            return;
        }
        set2.add(dVar);
    }

    public byte[] getCertificateChain() {
        byte[] bArr = this.b;
        if (bArr == null) {
            return null;
        }
        return Arrays.copyOf(bArr, bArr.length);
    }

    public c getClientAuth() {
        return this.f;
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
        byte[] bArr = this.g;
        if (bArr == null) {
            return null;
        }
        return Arrays.copyOf(bArr, bArr.length);
    }

    public List<TrustManager> getTrustManagers() {
        return this.h;
    }

    public Set<d> incomprehensible(Set<d> set) {
        EnumSet enumSetNoneOf = EnumSet.noneOf(d.class);
        if (this.a) {
            requiredFeature(set, enumSetNoneOf, d.FAKE);
        }
        if (this.f != c.NONE) {
            requiredFeature(set, enumSetNoneOf, d.MTLS);
        }
        if (this.e != null || this.h != null) {
            requiredFeature(set, enumSetNoneOf, d.CUSTOM_MANAGERS);
        }
        return Collections.unmodifiableSet(enumSetNoneOf);
    }

    public static gke create(InputStream inputStream, InputStream inputStream2) throws IOException {
        return newBuilder().keyManager(inputStream, inputStream2).build();
    }
}
