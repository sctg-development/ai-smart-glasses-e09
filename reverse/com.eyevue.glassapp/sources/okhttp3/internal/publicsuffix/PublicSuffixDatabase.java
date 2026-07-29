package okhttp3.internal.publicsuffix;

import defpackage.d92;
import defpackage.dza;
import defpackage.g32;
import defpackage.jo7;
import defpackage.k1b;
import defpackage.oo3;
import defpackage.s82;
import defpackage.t08;
import defpackage.t82;
import defpackage.u1h;
import defpackage.xge;
import defpackage.zlf;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;
import okio.BufferedSource;
import okio.GzipSource;
import okio.Okio;

/* JADX INFO: loaded from: classes7.dex */
public final class PublicSuffixDatabase {
    private static final char EXCEPTION_MARKER = '!';

    @dza
    public static final String PUBLIC_SUFFIX_RESOURCE = "publicsuffixes.gz";
    private byte[] publicSuffixExceptionListBytes;
    private byte[] publicSuffixListBytes;

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    private static final byte[] WILDCARD_LABEL = {42};

    @dza
    private static final List<String> PREVAILING_RULE = s82.listOf("*");

    @dza
    private static final PublicSuffixDatabase instance = new PublicSuffixDatabase();

    @dza
    private final AtomicBoolean listRead = new AtomicBoolean(false);

    @dza
    private final CountDownLatch readCompleteLatch = new CountDownLatch(1);

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String binarySearch(byte[] bArr, byte[][] bArr2, int i) {
            int i2;
            int iAnd;
            boolean z;
            int iAnd2;
            int length = bArr.length;
            int i3 = 0;
            while (i3 < length) {
                int i4 = (i3 + length) / 2;
                while (i4 > -1 && bArr[i4] != 10) {
                    i4--;
                }
                int i5 = i4 + 1;
                int i6 = 1;
                while (true) {
                    i2 = i5 + i6;
                    if (bArr[i2] == 10) {
                        break;
                    }
                    i6++;
                }
                int i7 = i2 - i5;
                int i8 = i;
                boolean z2 = false;
                int i9 = 0;
                int i10 = 0;
                while (true) {
                    if (z2) {
                        iAnd = 46;
                        z = false;
                    } else {
                        boolean z3 = z2;
                        iAnd = Util.and(bArr2[i8][i9], 255);
                        z = z3;
                    }
                    iAnd2 = iAnd - Util.and(bArr[i5 + i10], 255);
                    if (iAnd2 != 0) {
                        break;
                    }
                    i10++;
                    i9++;
                    if (i10 == i7) {
                        break;
                    }
                    if (bArr2[i8].length != i9) {
                        z2 = z;
                    } else {
                        if (i8 == bArr2.length - 1) {
                            break;
                        }
                        i8++;
                        z2 = true;
                        i9 = -1;
                    }
                }
                if (iAnd2 >= 0) {
                    if (iAnd2 <= 0) {
                        int i11 = i7 - i10;
                        int length2 = bArr2[i8].length - i9;
                        int length3 = bArr2.length;
                        for (int i12 = i8 + 1; i12 < length3; i12++) {
                            length2 += bArr2[i12].length;
                        }
                        if (length2 >= i11) {
                            if (length2 <= i11) {
                                Charset charset = StandardCharsets.UTF_8;
                                t08.checkNotNullExpressionValue(charset, "UTF_8");
                                return new String(bArr, i5, i7, charset);
                            }
                        }
                    }
                    i3 = i2 + 1;
                }
                length = i4;
            }
            return null;
        }

        @dza
        public final PublicSuffixDatabase get() {
            return PublicSuffixDatabase.instance;
        }

        private Companion() {
        }
    }

    private final List<String> findMatchingRule(List<String> list) {
        String str;
        String str2;
        String strBinarySearch;
        if (this.listRead.get() || !this.listRead.compareAndSet(false, true)) {
            try {
                this.readCompleteLatch.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            readTheListUninterruptibly();
        }
        if (this.publicSuffixListBytes == null) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
        }
        int size = list.size();
        byte[][] bArr = new byte[size][];
        for (int i = 0; i < size; i++) {
            String str3 = list.get(i);
            Charset charset = StandardCharsets.UTF_8;
            t08.checkNotNullExpressionValue(charset, "UTF_8");
            byte[] bytes = str3.getBytes(charset);
            t08.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            bArr[i] = bytes;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                str = null;
                break;
            }
            int i3 = i2 + 1;
            Companion companion = Companion;
            byte[] bArr2 = this.publicSuffixListBytes;
            if (bArr2 == null) {
                t08.throwUninitializedPropertyAccessException("publicSuffixListBytes");
                bArr2 = null;
            }
            String strBinarySearch2 = companion.binarySearch(bArr2, bArr, i2);
            if (strBinarySearch2 != null) {
                str = strBinarySearch2;
                break;
            }
            i2 = i3;
        }
        if (size <= 1) {
            str2 = null;
            break;
        }
        byte[][] bArr3 = (byte[][]) bArr.clone();
        int length = bArr3.length - 1;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                str2 = null;
                break;
            }
            int i5 = i4 + 1;
            bArr3[i4] = WILDCARD_LABEL;
            Companion companion2 = Companion;
            byte[] bArr4 = this.publicSuffixListBytes;
            if (bArr4 == null) {
                t08.throwUninitializedPropertyAccessException("publicSuffixListBytes");
                bArr4 = null;
            }
            String strBinarySearch3 = companion2.binarySearch(bArr4, bArr3, i4);
            if (strBinarySearch3 != null) {
                str2 = strBinarySearch3;
                break;
            }
            i4 = i5;
        }
        if (str2 == null) {
            strBinarySearch = null;
            break;
        }
        int i6 = size - 1;
        int i7 = 0;
        while (true) {
            if (i7 >= i6) {
                strBinarySearch = null;
                break;
            }
            int i8 = i7 + 1;
            Companion companion3 = Companion;
            byte[] bArr5 = this.publicSuffixExceptionListBytes;
            if (bArr5 == null) {
                t08.throwUninitializedPropertyAccessException("publicSuffixExceptionListBytes");
                bArr5 = null;
            }
            strBinarySearch = companion3.binarySearch(bArr5, bArr, i7);
            if (strBinarySearch != null) {
                break;
            }
            i7 = i8;
        }
        if (strBinarySearch != null) {
            return zlf.split$default((CharSequence) t08.stringPlus("!", strBinarySearch), new char[]{jo7.c}, false, 0, 6, (Object) null);
        }
        if (str == null && str2 == null) {
            return PREVAILING_RULE;
        }
        List<String> listSplit$default = str == null ? null : zlf.split$default((CharSequence) str, new char[]{jo7.c}, false, 0, 6, (Object) null);
        if (listSplit$default == null) {
            listSplit$default = t82.emptyList();
        }
        List<String> listSplit$default2 = str2 != null ? zlf.split$default((CharSequence) str2, new char[]{jo7.c}, false, 0, 6, (Object) null) : null;
        if (listSplit$default2 == null) {
            listSplit$default2 = t82.emptyList();
        }
        return listSplit$default.size() > listSplit$default2.size() ? listSplit$default : listSplit$default2;
    }

    private final void readTheList() throws IOException {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream(PUBLIC_SUFFIX_RESOURCE);
        if (resourceAsStream == null) {
            return;
        }
        BufferedSource bufferedSourceBuffer = Okio.buffer(new GzipSource(Okio.source(resourceAsStream)));
        try {
            byte[] byteArray = bufferedSourceBuffer.readByteArray(bufferedSourceBuffer.readInt());
            byte[] byteArray2 = bufferedSourceBuffer.readByteArray(bufferedSourceBuffer.readInt());
            u1h u1hVar = u1h.a;
            g32.closeFinally(bufferedSourceBuffer, null);
            synchronized (this) {
                t08.checkNotNull(byteArray);
                this.publicSuffixListBytes = byteArray;
                t08.checkNotNull(byteArray2);
                this.publicSuffixExceptionListBytes = byteArray2;
            }
            this.readCompleteLatch.countDown();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(bufferedSourceBuffer, th);
                throw th2;
            }
        }
    }

    private final void readTheListUninterruptibly() {
        boolean z = false;
        while (true) {
            try {
                try {
                    readTheList();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z = true;
                } catch (IOException e) {
                    Platform.Companion.get().log("Failed to read public suffix list", 5, e);
                    if (z) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    private final List<String> splitDomain(String str) {
        List<String> listSplit$default = zlf.split$default((CharSequence) str, new char[]{jo7.c}, false, 0, 6, (Object) null);
        return t08.areEqual(d92.last((List) listSplit$default), "") ? d92.dropLast(listSplit$default, 1) : listSplit$default;
    }

    @k1b
    public final String getEffectiveTldPlusOne(@dza String str) {
        int size;
        int size2;
        t08.checkNotNullParameter(str, "domain");
        String unicode = IDN.toUnicode(str);
        t08.checkNotNullExpressionValue(unicode, "unicodeDomain");
        List<String> listSplitDomain = splitDomain(unicode);
        List<String> listFindMatchingRule = findMatchingRule(listSplitDomain);
        if (listSplitDomain.size() == listFindMatchingRule.size() && listFindMatchingRule.get(0).charAt(0) != '!') {
            return null;
        }
        if (listFindMatchingRule.get(0).charAt(0) == '!') {
            size = listSplitDomain.size();
            size2 = listFindMatchingRule.size();
        } else {
            size = listSplitDomain.size();
            size2 = listFindMatchingRule.size() + 1;
        }
        return xge.joinToString$default(xge.drop(d92.asSequence(splitDomain(str)), size - size2), ".", null, null, 0, null, null, 62, null);
    }

    public final void setListBytes(@dza byte[] bArr, @dza byte[] bArr2) {
        t08.checkNotNullParameter(bArr, "publicSuffixListBytes");
        t08.checkNotNullParameter(bArr2, "publicSuffixExceptionListBytes");
        this.publicSuffixListBytes = bArr;
        this.publicSuffixExceptionListBytes = bArr2;
        this.listRead.set(true);
        this.readCompleteLatch.countDown();
    }
}
