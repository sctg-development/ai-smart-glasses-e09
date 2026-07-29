package com.google.zxing.datamatrix.encoder;

import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import defpackage.cea;
import defpackage.ftg;
import defpackage.k17;
import defpackage.l17;
import defpackage.ld4;
import defpackage.lq3;
import defpackage.qm2;
import defpackage.rb2;
import defpackage.u0d;
import defpackage.uq9;
import defpackage.zv6;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes5.dex */
public final class ErrorCorrection {
    private static final int MODULO_VALUE = 301;
    private static final int[] FACTOR_SETS = {5, 7, 10, 11, 12, 14, 18, 20, 24, 28, 36, 42, 48, 56, 62, 68};
    private static final int[][] FACTORS = {new int[]{rb2.j, 48, 15, 111, 62}, new int[]{23, 68, 144, 134, 240, 92, 254}, new int[]{28, 24, 185, uq9.y1, 223, 248, 116, 255, BuiltinOperator.RANK, 61}, new int[]{HideBottomViewOnScrollBehavior.p, 138, 205, 12, rb2.r, 168, 39, 245, 60, 97, 120}, new int[]{41, 153, 158, 91, 61, 42, 142, 213, 97, 178, 100, 242}, new int[]{156, 97, u0d.x, 252, 95, 9, 157, 119, 138, 45, 18, uq9.V1, 83, 185}, new int[]{83, rb2.s, 100, 39, ftg.D, 75, 66, 61, uq9.t2, 213, 109, 129, 94, 254, 225, 48, 90, ftg.D}, new int[]{15, rb2.s, 244, 9, 233, 71, 168, 2, ftg.D, 160, 153, 145, 253, 79, 108, 82, 27, uq9.D1, uq9.V1, ftg.N}, new int[]{52, 190, 88, 205, 109, 39, 176, 21, 155, 197, uq9.B1, 223, 155, 21, 5, ftg.N, 254, 124, 12, 181, k17.u, 96, 50, zv6.u}, new int[]{211, 231, 43, 97, 71, 96, 103, uq9.D1, 37, 151, ld4.f, 53, 75, 34, 249, 121, 17, 138, BuiltinOperator.RANK, 213, 141, 136, 120, 151, 233, 168, 93, 255}, new int[]{245, 127, 242, lq3.j, 130, 250, 162, 181, 102, 120, 84, 179, 220, uq9.B1, 80, l17.r, rb2.k, 18, 2, 4, 68, 33, 101, 137, 95, 119, BuiltinOperator.MATRIX_SET_DIAG, 44, HideBottomViewOnScrollBehavior.p, k17.u, 59, 25, 225, 98, 81, 112}, new int[]{77, zv6.u, 137, 31, 19, 38, 22, 153, 247, 105, 122, 2, 245, 133, 242, 8, HideBottomViewOnScrollBehavior.p, 95, 100, 9, 167, 105, 214, 111, 57, 121, 21, 1, 253, 57, 54, 101, 248, 202, 69, 50, 150, 177, rb2.h, 5, 9, 5}, new int[]{245, 132, ftg.N, 223, 96, 32, 117, 22, uq9.z1, 133, uq9.z1, 231, 205, ftg.D, 237, 87, 191, 106, 16, BuiltinOperator.BUCKETIZE, 118, 23, 37, 90, ld4.f, 205, 131, 88, 120, 100, 66, 138, uq9.V1, 240, 82, 44, 176, 87, uq9.q2, BuiltinOperator.BUCKETIZE, 160, HideBottomViewOnScrollBehavior.p, 69, 213, 92, 253, 225, 19}, new int[]{HideBottomViewOnScrollBehavior.p, 9, 223, uq9.z1, 12, 17, 220, 208, 100, 29, HideBottomViewOnScrollBehavior.p, ld4.f, rb2.l, u0d.x, uq9.E1, 235, 150, 159, 36, 223, 38, 200, 132, 54, rb2.j, 146, lq3.j, 234, 117, 203, 29, rb2.n, 144, uq9.z1, 22, 150, 201, 117, 62, qm2.q, 164, 13, 137, 245, 127, 67, 247, 28, 155, 43, 203, BuiltinOperator.GATHER_ND, 233, 53, 143, 46}, new int[]{242, 93, cea.F, 50, 144, 210, 39, 118, 202, ftg.D, 201, u0d.w, 143, 108, rb2.t, 37, 185, 112, 134, rb2.l, 245, 63, 197, 190, 250, 106, 185, 221, HideBottomViewOnScrollBehavior.p, 64, 114, 71, 161, 44, BuiltinOperator.BUCKETIZE, 6, 27, lq3.j, 51, 63, 87, 10, 40, 130, ftg.D, 17, uq9.t1, 31, 176, ld4.f, 4, BuiltinOperator.GATHER_ND, rb2.n, 7, 94, uq9.y1, 224, 124, 86, 47, 11, qm2.m}, new int[]{220, rb2.j, 173, 89, uq9.B1, 149, 159, 56, 89, 33, BuiltinOperator.BUCKETIZE, 244, 154, 36, 73, 127, 213, 136, 248, 180, 234, 197, 158, 177, 68, 122, 93, 213, 15, 160, rb2.i, 236, 66, 139, 153, 185, 202, 167, 179, 25, 220, rb2.n, 96, 210, 231, 136, 223, 239, 181, uq9.t2, 59, 52, ftg.N, 25, 49, rb2.n, 211, u0d.w, 64, 54, 108, 153, 132, 63, 96, 103, 82, uq9.V1}};
    private static final int[] LOG = new int[256];
    private static final int[] ALOG = new int[255];

    static {
        int i = 1;
        for (int i2 = 0; i2 < 255; i2++) {
            ALOG[i2] = i;
            LOG[i] = i2;
            i <<= 1;
            if (i >= 256) {
                i ^= 301;
            }
        }
    }

    private ErrorCorrection() {
    }

    private static String createECCBlock(CharSequence charSequence, int i) {
        int i2;
        int i3;
        int i4 = 0;
        while (true) {
            int[] iArr = FACTOR_SETS;
            if (i4 >= iArr.length) {
                i4 = -1;
                break;
            }
            if (iArr[i4] == i) {
                break;
            }
            i4++;
        }
        if (i4 < 0) {
            throw new IllegalArgumentException("Illegal number of error correction codewords specified: ".concat(String.valueOf(i)));
        }
        int[] iArr2 = FACTORS[i4];
        char[] cArr = new char[i];
        for (int i5 = 0; i5 < i; i5++) {
            cArr[i5] = 0;
        }
        for (int i6 = 0; i6 < charSequence.length(); i6++) {
            int i7 = i - 1;
            int iCharAt = cArr[i7] ^ charSequence.charAt(i6);
            while (i7 > 0) {
                if (iCharAt == 0 || (i3 = iArr2[i7]) == 0) {
                    cArr[i7] = cArr[i7 - 1];
                } else {
                    char c = cArr[i7 - 1];
                    int[] iArr3 = ALOG;
                    int[] iArr4 = LOG;
                    cArr[i7] = (char) (iArr3[(iArr4[iCharAt] + iArr4[i3]) % 255] ^ c);
                }
                i7--;
            }
            if (iCharAt == 0 || (i2 = iArr2[0]) == 0) {
                cArr[0] = 0;
            } else {
                int[] iArr5 = ALOG;
                int[] iArr6 = LOG;
                cArr[0] = (char) iArr5[(iArr6[iCharAt] + iArr6[i2]) % 255];
            }
        }
        char[] cArr2 = new char[i];
        for (int i8 = 0; i8 < i; i8++) {
            cArr2[i8] = cArr[(i - i8) - 1];
        }
        return String.valueOf(cArr2);
    }

    public static String encodeECC200(String str, SymbolInfo symbolInfo) {
        if (str.length() != symbolInfo.getDataCapacity()) {
            throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
        }
        StringBuilder sb = new StringBuilder(symbolInfo.getDataCapacity() + symbolInfo.getErrorCodewords());
        sb.append(str);
        int interleavedBlockCount = symbolInfo.getInterleavedBlockCount();
        if (interleavedBlockCount == 1) {
            sb.append(createECCBlock(str, symbolInfo.getErrorCodewords()));
        } else {
            sb.setLength(sb.capacity());
            int[] iArr = new int[interleavedBlockCount];
            int[] iArr2 = new int[interleavedBlockCount];
            int i = 0;
            while (i < interleavedBlockCount) {
                int i2 = i + 1;
                iArr[i] = symbolInfo.getDataLengthForInterleavedBlock(i2);
                iArr2[i] = symbolInfo.getErrorLengthForInterleavedBlock(i2);
                i = i2;
            }
            for (int i3 = 0; i3 < interleavedBlockCount; i3++) {
                StringBuilder sb2 = new StringBuilder(iArr[i3]);
                for (int i4 = i3; i4 < symbolInfo.getDataCapacity(); i4 += interleavedBlockCount) {
                    sb2.append(str.charAt(i4));
                }
                String strCreateECCBlock = createECCBlock(sb2.toString(), iArr2[i3]);
                int i5 = 0;
                int i6 = i3;
                while (i6 < iArr2[i3] * interleavedBlockCount) {
                    sb.setCharAt(symbolInfo.getDataCapacity() + i6, strCreateECCBlock.charAt(i5));
                    i6 += interleavedBlockCount;
                    i5++;
                }
            }
        }
        return sb.toString();
    }
}
