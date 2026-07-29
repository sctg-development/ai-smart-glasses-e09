package pl.droidsonroids.gif;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.i7d;
import defpackage.kya;
import defpackage.l1b;
import defpackage.nu7;
import defpackage.ui4;
import defpackage.vy0;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Locale;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes7.dex */
public class GifAnimationMetaData implements Serializable, Parcelable {
    public static final Parcelable.Creator<GifAnimationMetaData> CREATOR = new a();
    private static final long serialVersionUID = 5692363926580237325L;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final long f;
    public final long m;

    public class a implements Parcelable.Creator<GifAnimationMetaData> {
        @Override // android.os.Parcelable.Creator
        public GifAnimationMetaData createFromParcel(Parcel parcel) {
            return new GifAnimationMetaData(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        public GifAnimationMetaData[] newArray(int i) {
            return new GifAnimationMetaData[i];
        }
    }

    public /* synthetic */ GifAnimationMetaData(Parcel parcel, a aVar) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getAllocationByteCount() {
        return this.f;
    }

    @vy0
    public long getDrawableAllocationByteCount(@l1b b bVar, @nu7(from = 1, to = WebSocketProtocol.PAYLOAD_SHORT_MAX) int i) {
        if (i >= 1 && i <= 65535) {
            int i2 = i * i;
            return (this.f / ((long) i2)) + ((bVar == null || bVar.f.isRecycled()) ? (((long) (this.d * this.c)) * 4) / ((long) i2) : bVar.f.getAllocationByteCount());
        }
        throw new IllegalStateException("Sample size " + i + " out of range <1, \uffff>");
    }

    public int getDuration() {
        return this.b;
    }

    public int getHeight() {
        return this.c;
    }

    public int getLoopCount() {
        return this.a;
    }

    public long getMetadataAllocationByteCount() {
        return this.m;
    }

    public int getNumberOfFrames() {
        return this.e;
    }

    public int getWidth() {
        return this.d;
    }

    public boolean isAnimated() {
        return this.e > 1 && this.b > 0;
    }

    @kya
    public String toString() {
        int i = this.a;
        String str = String.format(Locale.ENGLISH, "GIF: size: %dx%d, frames: %d, loops: %s, duration: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), Integer.valueOf(this.e), i == 0 ? "Infinity" : Integer.toString(i), Integer.valueOf(this.b));
        if (!isAnimated()) {
            return str;
        }
        return "Animated " + str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeLong(this.m);
        parcel.writeLong(this.f);
    }

    public GifAnimationMetaData(@kya Resources resources, @i7d @ui4 int i) throws Resources.NotFoundException, IOException {
        this(resources.openRawResourceFd(i));
    }

    public GifAnimationMetaData(@kya AssetManager assetManager, @kya String str) throws IOException {
        this(assetManager.openFd(str));
    }

    public GifAnimationMetaData(@kya String str) throws IOException {
        this(new GifInfoHandle(str));
    }

    public GifAnimationMetaData(@kya File file) throws IOException {
        this(file.getPath());
    }

    public GifAnimationMetaData(@kya InputStream inputStream) throws IOException {
        this(new GifInfoHandle(inputStream));
    }

    public GifAnimationMetaData(@kya AssetFileDescriptor assetFileDescriptor) throws IOException {
        this(new GifInfoHandle(assetFileDescriptor));
    }

    public GifAnimationMetaData(@kya FileDescriptor fileDescriptor) throws IOException {
        this(new GifInfoHandle(fileDescriptor));
    }

    public GifAnimationMetaData(@kya byte[] bArr) throws IOException {
        this(new GifInfoHandle(bArr));
    }

    public GifAnimationMetaData(@kya ByteBuffer byteBuffer) throws IOException {
        this(new GifInfoHandle(byteBuffer));
    }

    public GifAnimationMetaData(@l1b ContentResolver contentResolver, @kya Uri uri) throws IOException {
        this(GifInfoHandle.w(contentResolver, uri));
    }

    private GifAnimationMetaData(GifInfoHandle gifInfoHandle) {
        this.a = gifInfoHandle.j();
        this.b = gifInfoHandle.g();
        this.d = gifInfoHandle.p();
        this.c = gifInfoHandle.i();
        this.e = gifInfoHandle.m();
        this.m = gifInfoHandle.k();
        this.f = gifInfoHandle.b();
        gifInfoHandle.y();
    }

    private GifAnimationMetaData(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.m = parcel.readLong();
        this.f = parcel.readLong();
    }
}
