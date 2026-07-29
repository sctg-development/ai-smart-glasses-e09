package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class eeg {

    @kya
    public final byte[] a;

    @l1b
    public String b;

    @l1b
    public List<byte[]> c;

    private eeg(@kya byte[] bArr) {
        this.a = bArr;
    }

    @kya
    public static eeg b(String str, List<byte[]> list) throws IOException {
        return new eeg(createToken(str, list), str, list);
    }

    @kya
    public static eeg c(@kya byte[] bArr) {
        return new eeg(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int compareByteArrays(byte[] bArr, byte[] bArr2) {
        if (bArr == bArr2) {
            return 0;
        }
        if (bArr == null) {
            return -1;
        }
        if (bArr2 == null) {
            return 1;
        }
        for (int i = 0; i < Math.min(bArr.length, bArr2.length); i++) {
            byte b = bArr[i];
            byte b2 = bArr2[i];
            if (b != b2) {
                return b - b2;
            }
        }
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return 0;
    }

    @kya
    private static byte[] createToken(@kya String str, @kya List<byte[]> list) throws IOException {
        Collections.sort(list, new Comparator() { // from class: deg
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return eeg.compareByteArrays((byte[]) obj, (byte[]) obj2);
            }
        });
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeUTF(str);
        dataOutputStream.writeInt(list.size());
        for (byte[] bArr : list) {
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
        dataOutputStream.flush();
        return byteArrayOutputStream.toByteArray();
    }

    private void parseIfNeeded() throws IOException {
        if (this.b != null) {
            return;
        }
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(this.a));
        this.b = dataInputStream.readUTF();
        int i = dataInputStream.readInt();
        this.c = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = dataInputStream.readInt();
            byte[] bArr = new byte[i3];
            if (dataInputStream.read(bArr) != i3) {
                throw new IllegalStateException("Could not read fingerprint");
            }
            this.c.add(bArr);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || eeg.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((eeg) obj).a);
    }

    @kya
    public byte[] getFingerprint(int i) throws IOException {
        parseIfNeeded();
        List<byte[]> list = this.c;
        if (list != null) {
            return Arrays.copyOf(list.get(i), this.c.get(i).length);
        }
        throw new IllegalStateException();
    }

    public int getFingerprintCount() throws IOException {
        parseIfNeeded();
        List<byte[]> list = this.c;
        if (list != null) {
            return list.size();
        }
        throw new IllegalStateException();
    }

    @kya
    public String getPackageName() throws IOException {
        parseIfNeeded();
        String str = this.b;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException();
    }

    public int hashCode() {
        return Arrays.hashCode(this.a);
    }

    @kya
    public byte[] serialize() {
        byte[] bArr = this.a;
        return Arrays.copyOf(bArr, bArr.length);
    }

    private eeg(@kya byte[] bArr, @kya String str, @kya List<byte[]> list) {
        this.a = bArr;
        this.b = str;
        this.c = new ArrayList(list.size());
        for (byte[] bArr2 : list) {
            this.c.add(Arrays.copyOf(bArr2, bArr2.length));
        }
    }
}
