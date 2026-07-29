package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class z7f {
    public static final int b = 1751476579;
    public static final int c = 4096;
    public static final int a = 1903435808;
    public static final int[] d = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, pka.j, pka.m, pka.n, pka.w, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, a, 1297305174, 1684175153, 1769172332, 1885955686};

    private z7f() {
    }

    private static boolean isCompatibleBrand(int i, boolean z) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        if (i == 1751476579 && z) {
            return true;
        }
        for (int i2 : d) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    @l1b
    public static y7f sniffFragmented(q85 q85Var) throws IOException {
        return sniffInternal(q85Var, true, false);
    }

    /* JADX WARN: Code duplicated, block: B:77:0x011a  */
    /* JADX WARN: Code duplicated, block: B:79:0x011d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0123  */
    /* JADX WARN: Code duplicated, block: B:83:0x0126  */
    /* JADX WARN: Code duplicated, block: B:85:0x0129 A[RETURN] */
    @l1b
    private static y7f sniffInternal(q85 q85Var, boolean z, boolean z2) throws IOException {
        int i;
        int i2;
        int i3;
        boolean z3;
        int[] iArr;
        long length = q85Var.getLength();
        long j = -1;
        long j2 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        if (length != -1 && length <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j2 = length;
        }
        int i4 = (int) j2;
        o0c o0cVar = new o0c(64);
        int i5 = 0;
        int i6 = 0;
        boolean z4 = false;
        while (true) {
            if (i6 < i4) {
                o0cVar.reset(8);
                if (q85Var.peekFully(o0cVar.getData(), i5, 8, true)) {
                    long unsignedInt = o0cVar.readUnsignedInt();
                    int i7 = o0cVar.readInt();
                    if (unsignedInt == 1) {
                        q85Var.peekFully(o0cVar.getData(), 8, 8);
                        i2 = 16;
                        o0cVar.setLimit(16);
                        unsignedInt = o0cVar.readLong();
                    } else {
                        if (unsignedInt == 0) {
                            long length2 = q85Var.getLength();
                            if (length2 != j) {
                                unsignedInt = (length2 - q85Var.getPeekPosition()) + ((long) 8);
                            }
                        }
                        i2 = 8;
                    }
                    long j3 = unsignedInt;
                    long j4 = i2;
                    if (j3 < j4) {
                        return new wa0(i7, j3, i2);
                    }
                    i6 += i2;
                    if (i7 == 1836019574) {
                        i4 += (int) j3;
                        if (length != -1 && i4 > length) {
                            i4 = (int) length;
                        }
                    } else if (i7 == 1836019558 || i7 == 1836475768) {
                        i = 1;
                    } else {
                        long j5 = length;
                        if (i7 == 1835295092) {
                            z4 = true;
                        }
                        if ((((long) i6) + j3) - j4 >= i4) {
                            i = 0;
                        } else {
                            int i8 = (int) (j3 - j4);
                            i6 += i8;
                            if (i7 != 1718909296) {
                                i3 = 0;
                                if (i8 != 0) {
                                    q85Var.advancePeekPosition(i8);
                                }
                            } else {
                                if (i8 < 8) {
                                    return new wa0(i7, i8, 8);
                                }
                                o0cVar.reset(i8);
                                i3 = 0;
                                q85Var.peekFully(o0cVar.getData(), 0, i8);
                                int i9 = o0cVar.readInt();
                                if (isCompatibleBrand(i9, z2)) {
                                    z4 = true;
                                }
                                o0cVar.skipBytes(4);
                                int iBytesLeft = o0cVar.bytesLeft() / 4;
                                if (!z4 && iBytesLeft > 0) {
                                    iArr = new int[iBytesLeft];
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 >= iBytesLeft) {
                                            z3 = z4;
                                            break;
                                        }
                                        int i11 = o0cVar.readInt();
                                        iArr[i10] = i11;
                                        if (isCompatibleBrand(i11, z2)) {
                                            z3 = true;
                                            break;
                                        }
                                        i10++;
                                    }
                                } else {
                                    z3 = z4;
                                    iArr = null;
                                }
                                if (!z3) {
                                    return new h4h(i9, iArr);
                                }
                                z4 = z3;
                            }
                            i5 = i3;
                            length = j5;
                        }
                    }
                    j = -1;
                }
                if (!z4) {
                    return lwa.a;
                }
                if (z != i) {
                    return i != 0 ? xm7.b : xm7.c;
                }
                return null;
            }
            i = i5;
            if (!z4) {
                return lwa.a;
            }
            if (z != i) {
                if (i != 0) {
                }
            }
            return null;
        }
    }

    @l1b
    public static y7f sniffUnfragmented(q85 q85Var, boolean z) throws IOException {
        return sniffInternal(q85Var, false, z);
    }
}
