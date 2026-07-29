package androidx.media3.exoplayer.offline;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.StreamKey;
import defpackage.f4h;
import defpackage.h1a;
import defpackage.hfa;
import defpackage.ij1;
import defpackage.j9h;
import defpackage.l1b;
import defpackage.qk7;
import defpackage.r80;
import defpackage.vn1;
import defpackage.x8h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class DownloadRequest implements Parcelable {
    public static final Parcelable.Creator<DownloadRequest> CREATOR = new a();

    @l1b
    public final ByteRange C;

    @l1b
    public final TimeRange F;
    public final String a;
    public final Uri b;

    @l1b
    public final String c;
    public final List<StreamKey> d;

    @l1b
    public final byte[] e;

    @l1b
    public final String f;
    public final byte[] m;

    public class a implements Parcelable.Creator<DownloadRequest> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DownloadRequest createFromParcel(Parcel parcel) {
            return new DownloadRequest(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DownloadRequest[] newArray(int i) {
            return new DownloadRequest[i];
        }
    }

    public static class b {
        public final String a;
        public final Uri b;

        @l1b
        public String c;

        @l1b
        public List<StreamKey> d;

        @l1b
        public byte[] e;

        @l1b
        public String f;

        @l1b
        public byte[] g;

        @l1b
        public ByteRange h = null;

        @l1b
        public TimeRange i = null;

        public b(String str, Uri uri) {
            this.a = str;
            this.b = uri;
        }

        public DownloadRequest build() {
            String str = this.a;
            Uri uri = this.b;
            String str2 = this.c;
            List listOf = this.d;
            if (listOf == null) {
                listOf = qk7.of();
            }
            return new DownloadRequest(str, uri, str2, listOf, this.e, this.f, this.g, this.h, this.i, null);
        }

        @vn1
        public b setByteRange(long j, long j2) {
            this.h = new ByteRange(j, j2);
            return this;
        }

        @vn1
        public b setCustomCacheKey(@l1b String str) {
            this.f = str;
            return this;
        }

        @vn1
        public b setData(@l1b byte[] bArr) {
            this.g = bArr;
            return this;
        }

        @vn1
        public b setKeySetId(@l1b byte[] bArr) {
            this.e = bArr;
            return this;
        }

        @vn1
        public b setMimeType(@l1b String str) {
            this.c = hfa.normalizeMimeType(str);
            return this;
        }

        @vn1
        public b setStreamKeys(@l1b List<StreamKey> list) {
            this.d = list;
            return this;
        }

        @vn1
        public b setTimeRange(long j, long j2) {
            this.i = new TimeRange(j, j2);
            return this;
        }
    }

    public static class c extends IOException {
    }

    public /* synthetic */ DownloadRequest(String str, Uri uri, String str2, List list, byte[] bArr, String str3, byte[] bArr2, ByteRange byteRange, TimeRange timeRange, a aVar) {
        this(str, uri, str2, list, bArr, str3, bArr2, byteRange, timeRange);
    }

    public DownloadRequest copyWithId(String str) {
        return new DownloadRequest(str, this.b, this.c, this.d, this.e, this.f, this.m, this.C, this.F);
    }

    public DownloadRequest copyWithKeySetId(@l1b byte[] bArr) {
        return new DownloadRequest(this.a, this.b, this.c, this.d, bArr, this.f, this.m, this.C, this.F);
    }

    public DownloadRequest copyWithMergedRequest(DownloadRequest downloadRequest) {
        List listEmptyList;
        r80.checkArgument(this.a.equals(downloadRequest.a));
        if (this.d.isEmpty() || downloadRequest.d.isEmpty()) {
            listEmptyList = Collections.emptyList();
        } else {
            listEmptyList = new ArrayList(this.d);
            for (int i = 0; i < downloadRequest.d.size(); i++) {
                StreamKey streamKey = downloadRequest.d.get(i);
                if (!listEmptyList.contains(streamKey)) {
                    listEmptyList.add(streamKey);
                }
            }
        }
        return new DownloadRequest(this.a, downloadRequest.b, downloadRequest.c, listEmptyList, downloadRequest.e, downloadRequest.f, downloadRequest.m, downloadRequest.C, downloadRequest.F);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@l1b Object obj) {
        if (!(obj instanceof DownloadRequest)) {
            return false;
        }
        DownloadRequest downloadRequest = (DownloadRequest) obj;
        return this.a.equals(downloadRequest.a) && this.b.equals(downloadRequest.b) && Objects.equals(this.c, downloadRequest.c) && this.d.equals(downloadRequest.d) && Arrays.equals(this.e, downloadRequest.e) && Objects.equals(this.f, downloadRequest.f) && Arrays.equals(this.m, downloadRequest.m) && Objects.equals(this.C, downloadRequest.C) && Objects.equals(this.F, downloadRequest.F);
    }

    public int hashCode() {
        int iHashCode = ((this.a.hashCode() * 961) + this.b.hashCode()) * 31;
        String str = this.c;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.d.hashCode()) * 31) + Arrays.hashCode(this.e)) * 31;
        String str2 = this.f;
        int iHashCode3 = (((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.m)) * 31;
        ByteRange byteRange = this.C;
        int iHashCode4 = (iHashCode3 + (byteRange != null ? byteRange.hashCode() : 0)) * 31;
        TimeRange timeRange = this.F;
        return iHashCode4 + (timeRange != null ? timeRange.hashCode() : 0);
    }

    public h1a toMediaItem() {
        return toMediaItem(new h1a.c());
    }

    public String toString() {
        return this.c + j9h.c + this.a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b.toString());
        parcel.writeString(this.c);
        parcel.writeInt(this.d.size());
        for (int i2 = 0; i2 < this.d.size(); i2++) {
            parcel.writeParcelable(this.d.get(i2), 0);
        }
        parcel.writeByteArray(this.e);
        parcel.writeString(this.f);
        parcel.writeByteArray(this.m);
        parcel.writeParcelable(this.C, 0);
        parcel.writeParcelable(this.F, 0);
    }

    private DownloadRequest(String str, Uri uri, @l1b String str2, List<StreamKey> list, @l1b byte[] bArr, @l1b String str3, @l1b byte[] bArr2, @l1b ByteRange byteRange, @l1b TimeRange timeRange) {
        int iInferContentTypeForUriAndMimeType = x8h.inferContentTypeForUriAndMimeType(uri, str2);
        if (iInferContentTypeForUriAndMimeType == 0 || iInferContentTypeForUriAndMimeType == 2 || iInferContentTypeForUriAndMimeType == 1) {
            r80.checkArgument(str3 == null, "customCacheKey must be null for type: " + iInferContentTypeForUriAndMimeType);
            this.C = null;
            this.F = timeRange;
        } else {
            this.C = byteRange;
            this.F = null;
        }
        this.a = str;
        this.b = uri;
        this.c = str2;
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        this.d = Collections.unmodifiableList(arrayList);
        this.e = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        this.f = str3;
        this.m = bArr2 != null ? Arrays.copyOf(bArr2, bArr2.length) : x8h.f;
    }

    public h1a toMediaItem(h1a.c cVar) {
        return cVar.setMediaId(this.a).setUri(this.b).setCustomCacheKey(this.f).setMimeType(this.c).setStreamKeys(this.d).build();
    }

    public static final class TimeRange implements Parcelable {
        public static final Parcelable.Creator<TimeRange> CREATOR = new a();
        public final long a;
        public final long b;

        public class a implements Parcelable.Creator<TimeRange> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public TimeRange createFromParcel(Parcel parcel) {
                return new TimeRange(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public TimeRange[] newArray(int i) {
                return new TimeRange[i];
            }
        }

        public TimeRange(long j, long j2) {
            r80.checkArgument(j2 >= 0 || j2 == ij1.b);
            this.a = j;
            this.b = j2;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@l1b Object obj) {
            if (!(obj instanceof TimeRange)) {
                return false;
            }
            TimeRange timeRange = (TimeRange) obj;
            return this.a == timeRange.a && this.b == timeRange.b;
        }

        public int hashCode() {
            return (((int) this.a) * 961) + ((int) this.b);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.a);
            parcel.writeLong(this.b);
        }

        public TimeRange(Parcel parcel) {
            this(parcel.readLong(), parcel.readLong());
        }
    }

    public static final class ByteRange implements Parcelable {
        public static final Parcelable.Creator<ByteRange> CREATOR = new a();
        public final long a;
        public final long b;

        public class a implements Parcelable.Creator<ByteRange> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ByteRange createFromParcel(Parcel parcel) {
                return new ByteRange(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ByteRange[] newArray(int i) {
                return new ByteRange[i];
            }
        }

        public ByteRange(long j, long j2) {
            r80.checkArgument(j >= 0);
            r80.checkArgument(j2 >= 0 || j2 == -1);
            this.a = j;
            this.b = j2;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@l1b Object obj) {
            if (!(obj instanceof ByteRange)) {
                return false;
            }
            ByteRange byteRange = (ByteRange) obj;
            return this.a == byteRange.a && this.b == byteRange.b;
        }

        public int hashCode() {
            return (((int) this.a) * 961) + ((int) this.b);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.a);
            parcel.writeLong(this.b);
        }

        public ByteRange(Parcel parcel) {
            this(parcel.readLong(), parcel.readLong());
        }
    }

    public DownloadRequest(Parcel parcel) {
        this.a = (String) x8h.castNonNull(parcel.readString());
        this.b = Uri.parse((String) x8h.castNonNull(parcel.readString()));
        this.c = parcel.readString();
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add((StreamKey) parcel.readParcelable(StreamKey.class.getClassLoader()));
        }
        this.d = Collections.unmodifiableList(arrayList);
        this.e = parcel.createByteArray();
        this.f = parcel.readString();
        this.m = (byte[]) x8h.castNonNull(parcel.createByteArray());
        this.C = (ByteRange) parcel.readParcelable(ByteRange.class.getClassLoader());
        this.F = (TimeRange) parcel.readParcelable(TimeRange.class.getClassLoader());
    }
}
