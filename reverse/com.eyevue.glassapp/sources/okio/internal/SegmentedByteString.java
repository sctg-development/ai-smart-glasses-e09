package okio.internal;

import defpackage.an6;
import defpackage.dza;
import defpackage.fb8;
import defpackage.k1b;
import defpackage.p9f;
import defpackage.q70;
import defpackage.t08;
import defpackage.u1h;
import okio.Buffer;
import okio.ByteString;
import okio.C0846SegmentedByteString;
import okio.Segment;

/* JADX INFO: renamed from: okio.internal.-SegmentedByteString, reason: invalid class name */
/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSegmentedByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedByteString.kt\nokio/internal/-SegmentedByteString\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,250:1\n63#1,12:252\n85#1,14:264\n85#1,14:278\n85#1,14:292\n85#1,14:306\n63#1,12:320\n1#2:251\n*S KotlinDebug\n*F\n+ 1 SegmentedByteString.kt\nokio/internal/-SegmentedByteString\n*L\n147#1:252,12\n160#1:264,14\n182#1:278,14\n202#1:292,14\n219#1:306,14\n239#1:320,12\n*E\n"})
@fb8(name = "-SegmentedByteString")
public final class SegmentedByteString {
    public static final int binarySearch(@dza int[] iArr, int i, int i2, int i3) {
        t08.checkNotNullParameter(iArr, "<this>");
        int i4 = i3 - 1;
        while (i2 <= i4) {
            int i5 = (i2 + i4) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i) {
                i2 = i5 + 1;
            } else {
                if (i6 <= i) {
                    return i5;
                }
                i4 = i5 - 1;
            }
        }
        return (-i2) - 1;
    }

    public static final void commonCopyInto(@dza C0846SegmentedByteString c0846SegmentedByteString, int i, @dza byte[] bArr, int i2, int i3) {
        t08.checkNotNullParameter(c0846SegmentedByteString, "<this>");
        t08.checkNotNullParameter(bArr, "target");
        long j = i3;
        okio.SegmentedByteString.checkOffsetAndCount(c0846SegmentedByteString.size(), i, j);
        okio.SegmentedByteString.checkOffsetAndCount(bArr.length, i2, j);
        int i4 = i3 + i;
        int iSegment = segment(c0846SegmentedByteString, i);
        while (i < i4) {
            int i5 = iSegment == 0 ? 0 : c0846SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i6 = c0846SegmentedByteString.getDirectory$okio()[iSegment] - i5;
            int i7 = c0846SegmentedByteString.getDirectory$okio()[c0846SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i4, i6 + i5) - i;
            int i8 = i7 + (i - i5);
            q70.copyInto(c0846SegmentedByteString.getSegments$okio()[iSegment], bArr, i2, i8, i8 + iMin);
            i2 += iMin;
            i += iMin;
            iSegment++;
        }
    }

    public static final boolean commonEquals(@dza C0846SegmentedByteString c0846SegmentedByteString, @k1b Object obj) {
        t08.checkNotNullParameter(c0846SegmentedByteString, "<this>");
        if (obj == c0846SegmentedByteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == c0846SegmentedByteString.size() && c0846SegmentedByteString.rangeEquals(0, byteString, 0, c0846SegmentedByteString.size())) {
                return true;
            }
        }
        return false;
    }

    public static final int commonGetSize(@dza C0846SegmentedByteString c0846SegmentedByteString) {
        t08.checkNotNullParameter(c0846SegmentedByteString, "<this>");
        return c0846SegmentedByteString.getDirectory$okio()[c0846SegmentedByteString.getSegments$okio().length - 1];
    }

    public static final int commonHashCode(@dza C0846SegmentedByteString c0846SegmentedByteString) {
        t08.checkNotNullParameter(c0846SegmentedByteString, "<this>");
        int hashCode$okio = c0846SegmentedByteString.getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int length = c0846SegmentedByteString.getSegments$okio().length;
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        while (i < length) {
            int i4 = c0846SegmentedByteString.getDirectory$okio()[length + i];
            int i5 = c0846SegmentedByteString.getDirectory$okio()[i];
            byte[] bArr = c0846SegmentedByteString.getSegments$okio()[i];
            int i6 = (i5 - i3) + i4;
            while (i4 < i6) {
                i2 = (i2 * 31) + bArr[i4];
                i4++;
            }
            i++;
            i3 = i5;
        }
        c0846SegmentedByteString.setHashCode$okio(i2);
        return i2;
    }

    public static final byte commonInternalGet(@dza C0846SegmentedByteString c0846SegmentedByteString, int i) {
        t08.checkNotNullParameter(c0846SegmentedByteString, "<this>");
        okio.SegmentedByteString.checkOffsetAndCount(c0846SegmentedByteString.getDirectory$okio()[c0846SegmentedByteString.getSegments$okio().length - 1], i, 1L);
        int iSegment = segment(c0846SegmentedByteString, i);
        return c0846SegmentedByteString.getSegments$okio()[iSegment][(i - (iSegment == 0 ? 0 : c0846SegmentedByteString.getDirectory$okio()[iSegment - 1])) + c0846SegmentedByteString.getDirectory$okio()[c0846SegmentedByteString.getSegments$okio().length + iSegment]];
    }

    public static final boolean commonRangeEquals(@dza C0846SegmentedByteString c0846SegmentedByteString, int i, @dza ByteString byteString, int i2, int i3) {
        t08.checkNotNullParameter(c0846SegmentedByteString, "<this>");
        t08.checkNotNullParameter(byteString, "other");
        if (i < 0 || i > c0846SegmentedByteString.size() - i3) {
            return false;
        }
        int i4 = i3 + i;
        int iSegment = segment(c0846SegmentedByteString, i);
        while (i < i4) {
            int i5 = iSegment == 0 ? 0 : c0846SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i6 = c0846SegmentedByteString.getDirectory$okio()[iSegment] - i5;
            int i7 = c0846SegmentedByteString.getDirectory$okio()[c0846SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i4, i6 + i5) - i;
            if (!byteString.rangeEquals(i2, c0846SegmentedByteString.getSegments$okio()[iSegment], i7 + (i - i5), iMin)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iSegment++;
        }
        return true;
    }

    @dza
    public static final ByteString commonSubstring(@dza C0846SegmentedByteString c0846SegmentedByteString, int i, int i2) {
        t08.checkNotNullParameter(c0846SegmentedByteString, "<this>");
        int iResolveDefaultParameter = okio.SegmentedByteString.resolveDefaultParameter(c0846SegmentedByteString, i2);
        if (i < 0) {
            throw new IllegalArgumentException(("beginIndex=" + i + " < 0").toString());
        }
        if (iResolveDefaultParameter > c0846SegmentedByteString.size()) {
            throw new IllegalArgumentException(("endIndex=" + iResolveDefaultParameter + " > length(" + c0846SegmentedByteString.size() + ')').toString());
        }
        int i3 = iResolveDefaultParameter - i;
        if (i3 < 0) {
            throw new IllegalArgumentException(("endIndex=" + iResolveDefaultParameter + " < beginIndex=" + i).toString());
        }
        if (i == 0 && iResolveDefaultParameter == c0846SegmentedByteString.size()) {
            return c0846SegmentedByteString;
        }
        if (i == iResolveDefaultParameter) {
            return ByteString.EMPTY;
        }
        int iSegment = segment(c0846SegmentedByteString, i);
        int iSegment2 = segment(c0846SegmentedByteString, iResolveDefaultParameter - 1);
        byte[][] bArr = (byte[][]) q70.copyOfRange(c0846SegmentedByteString.getSegments$okio(), iSegment, iSegment2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iSegment <= iSegment2) {
            int i4 = iSegment;
            int i5 = 0;
            while (true) {
                iArr[i5] = Math.min(c0846SegmentedByteString.getDirectory$okio()[i4] - i, i3);
                int i6 = i5 + 1;
                iArr[i5 + bArr.length] = c0846SegmentedByteString.getDirectory$okio()[c0846SegmentedByteString.getSegments$okio().length + i4];
                if (i4 == iSegment2) {
                    break;
                }
                i4++;
                i5 = i6;
            }
        }
        int i7 = iSegment != 0 ? c0846SegmentedByteString.getDirectory$okio()[iSegment - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (i - i7);
        return new C0846SegmentedByteString(bArr, iArr);
    }

    @dza
    public static final byte[] commonToByteArray(@dza C0846SegmentedByteString c0846SegmentedByteString) {
        t08.checkNotNullParameter(c0846SegmentedByteString, "<this>");
        byte[] bArr = new byte[c0846SegmentedByteString.size()];
        int length = c0846SegmentedByteString.getSegments$okio().length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int i4 = c0846SegmentedByteString.getDirectory$okio()[length + i];
            int i5 = c0846SegmentedByteString.getDirectory$okio()[i];
            int i6 = i5 - i2;
            q70.copyInto(c0846SegmentedByteString.getSegments$okio()[i], bArr, i3, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    public static final void commonWrite(@dza C0846SegmentedByteString c0846SegmentedByteString, @dza Buffer buffer, int i, int i2) {
        t08.checkNotNullParameter(c0846SegmentedByteString, "<this>");
        t08.checkNotNullParameter(buffer, "buffer");
        int i3 = i + i2;
        int iSegment = segment(c0846SegmentedByteString, i);
        while (i < i3) {
            int i4 = iSegment == 0 ? 0 : c0846SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i5 = c0846SegmentedByteString.getDirectory$okio()[iSegment] - i4;
            int i6 = c0846SegmentedByteString.getDirectory$okio()[c0846SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i3, i5 + i4) - i;
            int i7 = i6 + (i - i4);
            Segment segment = new Segment(c0846SegmentedByteString.getSegments$okio()[iSegment], i7, i7 + iMin, true, false);
            Segment segment2 = buffer.head;
            if (segment2 == null) {
                segment.prev = segment;
                segment.next = segment;
                buffer.head = segment;
            } else {
                t08.checkNotNull(segment2);
                Segment segment3 = segment2.prev;
                t08.checkNotNull(segment3);
                segment3.push(segment);
            }
            i += iMin;
            iSegment++;
        }
        buffer.setSize$okio(buffer.size() + ((long) i2));
    }

    public static final void forEachSegment(@dza C0846SegmentedByteString c0846SegmentedByteString, @dza an6<? super byte[], ? super Integer, ? super Integer, u1h> an6Var) {
        t08.checkNotNullParameter(c0846SegmentedByteString, "<this>");
        t08.checkNotNullParameter(an6Var, "action");
        int length = c0846SegmentedByteString.getSegments$okio().length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = c0846SegmentedByteString.getDirectory$okio()[length + i];
            int i4 = c0846SegmentedByteString.getDirectory$okio()[i];
            an6Var.invoke(c0846SegmentedByteString.getSegments$okio()[i], Integer.valueOf(i3), Integer.valueOf(i4 - i2));
            i++;
            i2 = i4;
        }
    }

    public static final int segment(@dza C0846SegmentedByteString c0846SegmentedByteString, int i) {
        t08.checkNotNullParameter(c0846SegmentedByteString, "<this>");
        int iBinarySearch = binarySearch(c0846SegmentedByteString.getDirectory$okio(), i + 1, 0, c0846SegmentedByteString.getSegments$okio().length);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    private static final void forEachSegment(C0846SegmentedByteString c0846SegmentedByteString, int i, int i2, an6<? super byte[], ? super Integer, ? super Integer, u1h> an6Var) {
        int iSegment = segment(c0846SegmentedByteString, i);
        while (i < i2) {
            int i3 = iSegment == 0 ? 0 : c0846SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i4 = c0846SegmentedByteString.getDirectory$okio()[iSegment] - i3;
            int i5 = c0846SegmentedByteString.getDirectory$okio()[c0846SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i2, i4 + i3) - i;
            an6Var.invoke(c0846SegmentedByteString.getSegments$okio()[iSegment], Integer.valueOf(i5 + (i - i3)), Integer.valueOf(iMin));
            i += iMin;
            iSegment++;
        }
    }

    public static final boolean commonRangeEquals(@dza C0846SegmentedByteString c0846SegmentedByteString, int i, @dza byte[] bArr, int i2, int i3) {
        t08.checkNotNullParameter(c0846SegmentedByteString, "<this>");
        t08.checkNotNullParameter(bArr, "other");
        if (i < 0 || i > c0846SegmentedByteString.size() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int i4 = i3 + i;
        int iSegment = segment(c0846SegmentedByteString, i);
        while (i < i4) {
            int i5 = iSegment == 0 ? 0 : c0846SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i6 = c0846SegmentedByteString.getDirectory$okio()[iSegment] - i5;
            int i7 = c0846SegmentedByteString.getDirectory$okio()[c0846SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i4, i6 + i5) - i;
            if (!okio.SegmentedByteString.arrayRangeEquals(c0846SegmentedByteString.getSegments$okio()[iSegment], i7 + (i - i5), bArr, i2, iMin)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iSegment++;
        }
        return true;
    }
}
