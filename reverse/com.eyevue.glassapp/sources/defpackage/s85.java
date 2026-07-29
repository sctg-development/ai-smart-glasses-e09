package defpackage;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class s85 {
    private s85() {
    }

    @r1d
    public static void checkContainerInput(boolean z, @l1b String str) throws b1c {
        if (!z) {
            throw b1c.createForMalformedContainer(str, null);
        }
    }

    public static int getMaximumEncodedRateBytesPerSecond(int i) {
        if (i == 20) {
            return qqb.b;
        }
        if (i == 30) {
            return sk4.g;
        }
        switch (i) {
            case 5:
                return x5.a;
            case 6:
                return 768000;
            case 7:
                return sk4.f;
            case 8:
                return sk4.g;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return 7000;
            default:
                switch (i) {
                    case 14:
                        return x5.c;
                    case 15:
                        return 8000;
                    case 16:
                        return j.i;
                    case 17:
                        return b6.t;
                    case 18:
                        return 768000;
                    default:
                        return ij1.f;
                }
        }
    }

    public static boolean peekFullyQuietly(q85 q85Var, byte[] bArr, int i, int i2, boolean z) throws IOException {
        try {
            return q85Var.peekFully(bArr, i, i2, z);
        } catch (EOFException e) {
            if (z) {
                return false;
            }
            throw e;
        }
    }

    public static int peekToLength(q85 q85Var, byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        while (i3 < i2) {
            int iPeek = q85Var.peek(bArr, i + i3, i2 - i3);
            if (iPeek == -1) {
                break;
            }
            i3 += iPeek;
        }
        return i3;
    }

    public static boolean readFullyQuietly(q85 q85Var, byte[] bArr, int i, int i2) throws IOException {
        try {
            q85Var.readFully(bArr, i, i2);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean skipFullyQuietly(q85 q85Var, int i) throws IOException {
        try {
            q85Var.skipFully(i);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
