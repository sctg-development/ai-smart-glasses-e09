package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Set;
import org.apache.commons.compress.utils.CharsetNames;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public class ddh extends bdh {
    public static final Charset C = Charset.forName(CharsetNames.UTF_16);
    public static final int D = 0;
    public static final int E = 1;
    public static final int F = 2;
    public static final int G = 3;
    public static final int H = 4;
    public static final int I = 5;
    public static final int J = 6;
    public static final int K = 7;
    public static final int L = 8;
    public static final int M = 9;
    public static final int N = 10;
    public static final int O = 11;
    public static final int P = 12;
    public static final int Q = 13;
    public static final int R = 14;
    public int A;
    public int B;
    public final DataInputStream t;
    public final DataOutputStream u;
    public DataInputStream v;
    public DataOutputStream w;
    public b x;
    public boolean y;
    public int z;

    public static class b {
        public final ByteArrayOutputStream a;
        public final DataOutputStream b;
        public final int c;
        public final DataOutputStream d;

        public b(int i, DataOutputStream dataOutputStream) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            this.a = byteArrayOutputStream;
            this.b = new DataOutputStream(byteArrayOutputStream);
            this.c = i;
            this.d = dataOutputStream;
        }

        public void a() throws IOException {
            this.b.flush();
            int size = this.a.size();
            this.d.writeInt((this.c << 16) | (size >= 65535 ? 65535 : size));
            if (size >= 65535) {
                this.d.writeInt(size);
            }
            this.a.writeTo(this.d);
        }
    }

    public ddh(InputStream inputStream, OutputStream outputStream) {
        this(inputStream, outputStream, new t60(), new t60(), new t60());
    }

    private void readObject(int i, String str, Bundle bundle) {
        switch (i) {
            case 0:
                bundle.putParcelable(str, null);
                return;
            case 1:
                bundle.putBundle(str, readBundle());
                return;
            case 2:
                bundle.putBundle(str, readBundle());
                return;
            case 3:
                bundle.putString(str, readString());
                return;
            case 4:
                bundle.putStringArray(str, (String[]) c(new String[0]));
                return;
            case 5:
                bundle.putBoolean(str, readBoolean());
                return;
            case 6:
                bundle.putBooleanArray(str, d());
                return;
            case 7:
                bundle.putDouble(str, readDouble());
                return;
            case 8:
                bundle.putDoubleArray(str, f());
                return;
            case 9:
                bundle.putInt(str, readInt());
                return;
            case 10:
                bundle.putIntArray(str, i());
                return;
            case 11:
                bundle.putLong(str, readLong());
                return;
            case 12:
                bundle.putLongArray(str, j());
                return;
            case 13:
                bundle.putFloat(str, readFloat());
                return;
            case 14:
                bundle.putFloatArray(str, g());
                return;
            default:
                throw new RuntimeException("Unknown type " + i);
        }
    }

    private void writeObject(Object obj) {
        if (obj == null) {
            writeInt(0);
            return;
        }
        if (obj instanceof Bundle) {
            writeInt(1);
            writeBundle((Bundle) obj);
            return;
        }
        if (obj instanceof String) {
            writeInt(3);
            writeString((String) obj);
            return;
        }
        if (obj instanceof String[]) {
            writeInt(4);
            m((String[]) obj);
            return;
        }
        if (obj instanceof Boolean) {
            writeInt(5);
            writeBoolean(((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof boolean[]) {
            writeInt(6);
            n((boolean[]) obj);
            return;
        }
        if (obj instanceof Double) {
            writeInt(7);
            writeDouble(((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof double[]) {
            writeInt(8);
            p((double[]) obj);
            return;
        }
        if (obj instanceof Integer) {
            writeInt(9);
            writeInt(((Integer) obj).intValue());
            return;
        }
        if (obj instanceof int[]) {
            writeInt(10);
            r((int[]) obj);
            return;
        }
        if (obj instanceof Long) {
            writeInt(11);
            writeLong(((Long) obj).longValue());
            return;
        }
        if (obj instanceof long[]) {
            writeInt(12);
            s((long[]) obj);
            return;
        }
        if (obj instanceof Float) {
            writeInt(13);
            writeFloat(((Float) obj).floatValue());
        } else if (obj instanceof float[]) {
            writeInt(14);
            q((float[]) obj);
        } else {
            throw new IllegalArgumentException("Unsupported type " + obj.getClass());
        }
    }

    @Override // defpackage.bdh
    public bdh a() {
        return new ddh(this.v, this.w, this.a, this.b, this.c);
    }

    @Override // defpackage.bdh
    public void closeField() {
        b bVar = this.x;
        if (bVar != null) {
            try {
                if (bVar.a.size() != 0) {
                    this.x.a();
                }
                this.x = null;
            } catch (IOException e) {
                throw new bdh.b(e);
            }
        }
    }

    @Override // defpackage.bdh
    public CharSequence e() {
        return null;
    }

    @Override // defpackage.bdh
    public boolean isStream() {
        return true;
    }

    @Override // defpackage.bdh
    public void o(CharSequence charSequence) {
        if (!this.y) {
            throw new RuntimeException("CharSequence cannot be written to an OutputStream");
        }
    }

    @Override // defpackage.bdh
    public boolean readBoolean() {
        try {
            return this.v.readBoolean();
        } catch (IOException e) {
            throw new bdh.b(e);
        }
    }

    @Override // defpackage.bdh
    public Bundle readBundle() {
        int i = readInt();
        if (i < 0) {
            return null;
        }
        Bundle bundle = new Bundle();
        for (int i2 = 0; i2 < i; i2++) {
            readObject(readInt(), readString(), bundle);
        }
        return bundle;
    }

    @Override // defpackage.bdh
    public byte[] readByteArray() {
        try {
            int i = this.v.readInt();
            if (i <= 0) {
                return null;
            }
            byte[] bArr = new byte[i];
            this.v.readFully(bArr);
            return bArr;
        } catch (IOException e) {
            throw new bdh.b(e);
        }
    }

    @Override // defpackage.bdh
    public double readDouble() {
        try {
            return this.v.readDouble();
        } catch (IOException e) {
            throw new bdh.b(e);
        }
    }

    @Override // defpackage.bdh
    public boolean readField(int i) {
        while (true) {
            try {
                int i2 = this.A;
                if (i2 == i) {
                    return true;
                }
                if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                    return false;
                }
                int i3 = this.z;
                int i4 = this.B;
                if (i3 < i4) {
                    this.t.skip(i4 - i3);
                }
                this.B = -1;
                int i5 = this.t.readInt();
                this.z = 0;
                int i6 = i5 & 65535;
                if (i6 == 65535) {
                    i6 = this.t.readInt();
                }
                this.A = (i5 >> 16) & 65535;
                this.B = i6;
            } catch (IOException unused) {
                return false;
            }
        }
    }

    @Override // defpackage.bdh
    public float readFloat() {
        try {
            return this.v.readFloat();
        } catch (IOException e) {
            throw new bdh.b(e);
        }
    }

    @Override // defpackage.bdh
    public int readInt() {
        try {
            return this.v.readInt();
        } catch (IOException e) {
            throw new bdh.b(e);
        }
    }

    @Override // defpackage.bdh
    public long readLong() {
        try {
            return this.v.readLong();
        } catch (IOException e) {
            throw new bdh.b(e);
        }
    }

    @Override // defpackage.bdh
    public <T extends Parcelable> T readParcelable() {
        return null;
    }

    @Override // defpackage.bdh
    public String readString() {
        try {
            int i = this.v.readInt();
            if (i <= 0) {
                return null;
            }
            byte[] bArr = new byte[i];
            this.v.readFully(bArr);
            return new String(bArr, C);
        } catch (IOException e) {
            throw new bdh.b(e);
        }
    }

    @Override // defpackage.bdh
    public IBinder readStrongBinder() {
        return null;
    }

    @Override // defpackage.bdh
    public void setOutputField(int i) {
        closeField();
        b bVar = new b(i, this.u);
        this.x = bVar;
        this.w = bVar.b;
    }

    @Override // defpackage.bdh
    public void setSerializationFlags(boolean z, boolean z2) {
        if (!z) {
            throw new RuntimeException("Serialization of this object is not allowed");
        }
        this.y = z2;
    }

    @Override // defpackage.bdh
    public void writeBoolean(boolean z) {
        try {
            this.w.writeBoolean(z);
        } catch (IOException e) {
            throw new bdh.b(e);
        }
    }

    @Override // defpackage.bdh
    public void writeBundle(Bundle bundle) {
        try {
            if (bundle == null) {
                this.w.writeInt(-1);
                return;
            }
            Set<String> setKeySet = bundle.keySet();
            this.w.writeInt(setKeySet.size());
            for (String str : setKeySet) {
                writeString(str);
                writeObject(bundle.get(str));
            }
        } catch (IOException e) {
            throw new bdh.b(e);
        }
    }

    @Override // defpackage.bdh
    public void writeByteArray(byte[] bArr) {
        try {
            if (bArr != null) {
                this.w.writeInt(bArr.length);
                this.w.write(bArr);
            } else {
                this.w.writeInt(-1);
            }
        } catch (IOException e) {
            throw new bdh.b(e);
        }
    }

    @Override // defpackage.bdh
    public void writeDouble(double d) {
        try {
            this.w.writeDouble(d);
        } catch (IOException e) {
            throw new bdh.b(e);
        }
    }

    @Override // defpackage.bdh
    public void writeFloat(float f) {
        try {
            this.w.writeFloat(f);
        } catch (IOException e) {
            throw new bdh.b(e);
        }
    }

    @Override // defpackage.bdh
    public void writeInt(int i) {
        try {
            this.w.writeInt(i);
        } catch (IOException e) {
            throw new bdh.b(e);
        }
    }

    @Override // defpackage.bdh
    public void writeLong(long j) {
        try {
            this.w.writeLong(j);
        } catch (IOException e) {
            throw new bdh.b(e);
        }
    }

    @Override // defpackage.bdh
    public void writeParcelable(Parcelable parcelable) {
        if (!this.y) {
            throw new RuntimeException("Parcelables cannot be written to an OutputStream");
        }
    }

    @Override // defpackage.bdh
    public void writeString(String str) {
        try {
            if (str != null) {
                byte[] bytes = str.getBytes(C);
                this.w.writeInt(bytes.length);
                this.w.write(bytes);
            } else {
                this.w.writeInt(-1);
            }
        } catch (IOException e) {
            throw new bdh.b(e);
        }
    }

    @Override // defpackage.bdh
    public void writeStrongBinder(IBinder iBinder) {
        if (!this.y) {
            throw new RuntimeException("Binders cannot be written to an OutputStream");
        }
    }

    @Override // defpackage.bdh
    public void writeStrongInterface(IInterface iInterface) {
        if (!this.y) {
            throw new RuntimeException("Binders cannot be written to an OutputStream");
        }
    }

    private ddh(InputStream inputStream, OutputStream outputStream, t60<String, Method> t60Var, t60<String, Method> t60Var2, t60<String, Class> t60Var3) {
        super(t60Var, t60Var2, t60Var3);
        this.z = 0;
        this.A = -1;
        this.B = -1;
        DataInputStream dataInputStream = inputStream != null ? new DataInputStream(new a(inputStream)) : null;
        this.t = dataInputStream;
        DataOutputStream dataOutputStream = outputStream != null ? new DataOutputStream(outputStream) : null;
        this.u = dataOutputStream;
        this.v = dataInputStream;
        this.w = dataOutputStream;
    }

    public class a extends FilterInputStream {
        public a(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            ddh ddhVar = ddh.this;
            int i = ddhVar.B;
            if (i != -1 && ddhVar.z >= i) {
                throw new IOException();
            }
            int i2 = super.read();
            ddh.this.z++;
            return i2;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public long skip(long j) throws IOException {
            ddh ddhVar = ddh.this;
            int i = ddhVar.B;
            if (i != -1 && ddhVar.z >= i) {
                throw new IOException();
            }
            long jSkip = super.skip(j);
            if (jSkip > 0) {
                ddh.this.z += (int) jSkip;
            }
            return jSkip;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            ddh ddhVar = ddh.this;
            int i3 = ddhVar.B;
            if (i3 != -1 && ddhVar.z >= i3) {
                throw new IOException();
            }
            int i4 = super.read(bArr, i, i2);
            if (i4 > 0) {
                ddh.this.z += i4;
            }
            return i4;
        }
    }

    @Override // defpackage.bdh
    public void writeByteArray(byte[] bArr, int i, int i2) {
        try {
            if (bArr != null) {
                this.w.writeInt(i2);
                this.w.write(bArr, i, i2);
            } else {
                this.w.writeInt(-1);
            }
        } catch (IOException e) {
            throw new bdh.b(e);
        }
    }
}
