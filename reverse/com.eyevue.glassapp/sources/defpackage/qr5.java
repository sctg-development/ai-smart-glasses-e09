package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class qr5 {
    public static final String m = "FlacStreamMetadata";
    public static final int n = -1;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;

    @l1b
    public final a k;

    @l1b
    public final ada l;

    public static class a {
        public final long[] a;
        public final long[] b;

        public a(long[] jArr, long[] jArr2) {
            this.a = jArr;
            this.b = jArr2;
        }
    }

    public qr5(byte[] bArr, int i) {
        n0c n0cVar = new n0c(bArr);
        n0cVar.setPosition(i * 8);
        this.a = n0cVar.readBits(16);
        this.b = n0cVar.readBits(16);
        this.c = n0cVar.readBits(24);
        this.d = n0cVar.readBits(24);
        int bits = n0cVar.readBits(20);
        this.e = bits;
        this.f = getSampleRateLookupKey(bits);
        this.g = n0cVar.readBits(3) + 1;
        int bits2 = n0cVar.readBits(5) + 1;
        this.h = bits2;
        this.i = getBitsPerSampleLookupKey(bits2);
        this.j = n0cVar.readBitsToLong(36);
        this.k = null;
        this.l = null;
    }

    @l1b
    private static ada concatenateVorbisMetadata(List<String> list, List<sec> list2) {
        ada vorbisComments = unh.parseVorbisComments(list);
        if (vorbisComments == null && list2.isEmpty()) {
            return null;
        }
        return new ada(list2).copyWithAppendedEntriesFrom(vorbisComments);
    }

    private static int getBitsPerSampleLookupKey(int i) {
        if (i == 8) {
            return 1;
        }
        if (i == 12) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 20) {
            return 5;
        }
        if (i != 24) {
            return i != 32 ? -1 : 7;
        }
        return 6;
    }

    private static int getSampleRateLookupKey(int i) {
        switch (i) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case oxc.h /* 32000 */:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case sk4.f /* 192000 */:
                return 3;
            default:
                return -1;
        }
    }

    public qr5 copyWithPictureFrames(List<sec> list) {
        return new qr5(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, this.k, getMetadataCopyWithAppendedEntriesFrom(new ada(list)));
    }

    public qr5 copyWithSeekTable(@l1b a aVar) {
        return new qr5(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, aVar, this.l);
    }

    public qr5 copyWithVorbisComments(List<String> list) {
        return new qr5(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, this.k, getMetadataCopyWithAppendedEntriesFrom(unh.parseVorbisComments(list)));
    }

    public long getApproxBytesPerFrame() {
        long j;
        long j2;
        int i = this.d;
        if (i > 0) {
            j = (((long) i) + ((long) this.c)) / 2;
            j2 = 1;
        } else {
            int i2 = this.a;
            j = ((((i2 != this.b || i2 <= 0) ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : i2) * ((long) this.g)) * ((long) this.h)) / 8;
            j2 = 64;
        }
        return j + j2;
    }

    public int getDecodedBitrate() {
        return this.h * this.e * this.g;
    }

    public long getDurationUs() {
        long j = this.j;
        return j == 0 ? ij1.b : (j * 1000000) / ((long) this.e);
    }

    public androidx.media3.common.a getFormat(byte[] bArr, @l1b ada adaVar) {
        bArr[4] = -128;
        int i = this.d;
        if (i <= 0) {
            i = -1;
        }
        return new androidx.media3.common.a.b().setSampleMimeType(hfa.g0).setMaxInputSize(i).setChannelCount(this.g).setSampleRate(this.e).setPcmEncoding(x8h.getPcmEncoding(this.h)).setInitializationData(Collections.singletonList(bArr)).setMetadata(getMetadataCopyWithAppendedEntriesFrom(adaVar)).build();
    }

    public int getMaxDecodedFrameSize() {
        return this.b * this.g * (this.h / 8);
    }

    @l1b
    public ada getMetadataCopyWithAppendedEntriesFrom(@l1b ada adaVar) {
        ada adaVar2 = this.l;
        return adaVar2 == null ? adaVar : adaVar2.copyWithAppendedEntriesFrom(adaVar);
    }

    public long getSampleNumber(long j) {
        return x8h.constrainValue((j * ((long) this.e)) / 1000000, 0L, this.j - 1);
    }

    public qr5(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, ArrayList<String> arrayList, ArrayList<sec> arrayList2) {
        this(i, i2, i3, i4, i5, i6, i7, j, (a) null, concatenateVorbisMetadata(arrayList, arrayList2));
    }

    private qr5(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, @l1b a aVar, @l1b ada adaVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = getSampleRateLookupKey(i5);
        this.g = i6;
        this.h = i7;
        this.i = getBitsPerSampleLookupKey(i7);
        this.j = j;
        this.k = aVar;
        this.l = adaVar;
    }
}
