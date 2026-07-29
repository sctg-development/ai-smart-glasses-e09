package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public class cdh extends bdh {
    public static final boolean B = false;
    public static final String C = "VersionedParcelParcel";
    public int A;
    public final SparseIntArray t;
    public final Parcel u;
    public final int v;
    public final int w;
    public final String x;
    public int y;
    public int z;

    public cdh(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new t60(), new t60(), new t60());
    }

    @Override // defpackage.bdh
    public bdh a() {
        Parcel parcel = this.u;
        int iDataPosition = parcel.dataPosition();
        int i = this.z;
        if (i == this.v) {
            i = this.w;
        }
        return new cdh(parcel, iDataPosition, i, this.x + ou6.a.d, this.a, this.b, this.c);
    }

    @Override // defpackage.bdh
    public void closeField() {
        int i = this.y;
        if (i >= 0) {
            int i2 = this.t.get(i);
            int iDataPosition = this.u.dataPosition();
            this.u.setDataPosition(i2);
            this.u.writeInt(iDataPosition - i2);
            this.u.setDataPosition(iDataPosition);
        }
    }

    @Override // defpackage.bdh
    public CharSequence e() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.u);
    }

    @Override // defpackage.bdh
    public void o(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.u, 0);
    }

    @Override // defpackage.bdh
    public boolean readBoolean() {
        return this.u.readInt() != 0;
    }

    @Override // defpackage.bdh
    public Bundle readBundle() {
        return this.u.readBundle(getClass().getClassLoader());
    }

    @Override // defpackage.bdh
    public byte[] readByteArray() {
        int i = this.u.readInt();
        if (i < 0) {
            return null;
        }
        byte[] bArr = new byte[i];
        this.u.readByteArray(bArr);
        return bArr;
    }

    @Override // defpackage.bdh
    public double readDouble() {
        return this.u.readDouble();
    }

    @Override // defpackage.bdh
    public boolean readField(int i) {
        while (this.z < this.w) {
            int i2 = this.A;
            if (i2 == i) {
                return true;
            }
            if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            this.u.setDataPosition(this.z);
            int i3 = this.u.readInt();
            this.A = this.u.readInt();
            this.z += i3;
        }
        return this.A == i;
    }

    @Override // defpackage.bdh
    public float readFloat() {
        return this.u.readFloat();
    }

    @Override // defpackage.bdh
    public int readInt() {
        return this.u.readInt();
    }

    @Override // defpackage.bdh
    public long readLong() {
        return this.u.readLong();
    }

    @Override // defpackage.bdh
    public <T extends Parcelable> T readParcelable() {
        return (T) this.u.readParcelable(getClass().getClassLoader());
    }

    @Override // defpackage.bdh
    public String readString() {
        return this.u.readString();
    }

    @Override // defpackage.bdh
    public IBinder readStrongBinder() {
        return this.u.readStrongBinder();
    }

    @Override // defpackage.bdh
    public void setOutputField(int i) {
        closeField();
        this.y = i;
        this.t.put(i, this.u.dataPosition());
        writeInt(0);
        writeInt(i);
    }

    @Override // defpackage.bdh
    public void writeBoolean(boolean z) {
        this.u.writeInt(z ? 1 : 0);
    }

    @Override // defpackage.bdh
    public void writeBundle(Bundle bundle) {
        this.u.writeBundle(bundle);
    }

    @Override // defpackage.bdh
    public void writeByteArray(byte[] bArr) {
        if (bArr == null) {
            this.u.writeInt(-1);
        } else {
            this.u.writeInt(bArr.length);
            this.u.writeByteArray(bArr);
        }
    }

    @Override // defpackage.bdh
    public void writeDouble(double d) {
        this.u.writeDouble(d);
    }

    @Override // defpackage.bdh
    public void writeFloat(float f) {
        this.u.writeFloat(f);
    }

    @Override // defpackage.bdh
    public void writeInt(int i) {
        this.u.writeInt(i);
    }

    @Override // defpackage.bdh
    public void writeLong(long j) {
        this.u.writeLong(j);
    }

    @Override // defpackage.bdh
    public void writeParcelable(Parcelable parcelable) {
        this.u.writeParcelable(parcelable, 0);
    }

    @Override // defpackage.bdh
    public void writeString(String str) {
        this.u.writeString(str);
    }

    @Override // defpackage.bdh
    public void writeStrongBinder(IBinder iBinder) {
        this.u.writeStrongBinder(iBinder);
    }

    @Override // defpackage.bdh
    public void writeStrongInterface(IInterface iInterface) {
        this.u.writeStrongInterface(iInterface);
    }

    private cdh(Parcel parcel, int i, int i2, String str, t60<String, Method> t60Var, t60<String, Method> t60Var2, t60<String, Class> t60Var3) {
        super(t60Var, t60Var2, t60Var3);
        this.t = new SparseIntArray();
        this.y = -1;
        this.A = -1;
        this.u = parcel;
        this.v = i;
        this.w = i2;
        this.z = i;
        this.x = str;
    }

    @Override // defpackage.bdh
    public void writeByteArray(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            this.u.writeInt(bArr.length);
            this.u.writeByteArray(bArr, i, i2);
        } else {
            this.u.writeInt(-1);
        }
    }
}
