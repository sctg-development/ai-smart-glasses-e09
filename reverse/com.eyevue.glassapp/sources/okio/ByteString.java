package okio;

import com.arthenica.ffmpegkit.MediaInformation;
import defpackage.bkd;
import defpackage.cb8;
import defpackage.dza;
import defpackage.fb8;
import defpackage.g2;
import defpackage.gb8;
import defpackage.k1b;
import defpackage.kj1;
import defpackage.lb8;
import defpackage.oo3;
import defpackage.p9f;
import defpackage.pc2;
import defpackage.q70;
import defpackage.qz3;
import defpackage.svg;
import defpackage.t08;
import defpackage.tu1;
import defpackage.ulf;
import defpackage.uz3;
import defpackage.w9a;
import defpackage.wg9;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ByteString.kt\nokio/ByteString\n+ 2 ByteString.kt\nokio/internal/-ByteString\n+ 3 Util.kt\nokio/-SegmentedByteString\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n43#2,7:365\n53#2:372\n56#2:373\n64#2,4:374\n68#2:379\n70#2:381\n76#2,23:382\n104#2,23:405\n131#2,2:428\n133#2,9:431\n145#2:440\n148#2:441\n151#2:442\n154#2:443\n162#2:444\n172#2,3:445\n171#2:448\n185#2,2:449\n190#2:451\n194#2:452\n198#2:453\n202#2:454\n206#2,7:455\n219#2:462\n223#2,8:463\n235#2,4:471\n244#2,5:475\n253#2,6:480\n259#2,9:487\n322#2,8:496\n131#2,2:504\n133#2,9:507\n333#2,9:516\n68#3:378\n74#3:380\n74#3:486\n1#4:430\n1#4:506\n*S KotlinDebug\n*F\n+ 1 ByteString.kt\nokio/ByteString\n*L\n66#1:365,7\n71#1:372\n108#1:373\n110#1:374,4\n110#1:379\n110#1:381\n112#1:382,23\n114#1:405,23\n118#1:428,2\n118#1:431,9\n120#1:440\n129#1:441\n131#1:442\n133#1:443\n152#1:444\n159#1:445,3\n159#1:448\n166#1:449,2\n168#1:451\n170#1:452\n172#1:453\n174#1:454\n180#1:455,7\n183#1:462\n186#1:463,8\n188#1:471,4\n190#1:475,5\n192#1:480,6\n192#1:487,9\n194#1:496,8\n194#1:504,2\n194#1:507,9\n194#1:516,9\n110#1:378\n110#1:380\n192#1:486\n118#1:430\n194#1:506\n*E\n"})
public class ByteString implements Serializable, Comparable<ByteString> {

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    @cb8
    public static final ByteString EMPTY = new ByteString(new byte[0]);
    private static final long serialVersionUID = 1;

    @dza
    private final byte[] data;
    private transient int hashCode;

    @k1b
    private transient String utf8;

    @p9f({"SMAP\nByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ByteString.kt\nokio/ByteString$Companion\n+ 2 ByteString.kt\nokio/internal/-ByteString\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n271#2:365\n275#2,3:366\n282#2,3:369\n289#2,2:372\n295#2:374\n297#2,7:376\n1#3:375\n1#3:383\n*S KotlinDebug\n*F\n+ 1 ByteString.kt\nokio/ByteString$Companion\n*L\n234#1:365\n239#1:366,3\n251#1:369,3\n259#1:372,2\n262#1:374\n262#1:376,7\n262#1:375\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        public static /* synthetic */ ByteString encodeString$default(Companion companion, String str, Charset charset, int i, Object obj) {
            if ((i & 1) != 0) {
                charset = tu1.b;
            }
            return companion.encodeString(str, charset);
        }

        public static /* synthetic */ ByteString of$default(Companion companion, byte[] bArr, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = SegmentedByteString.getDEFAULT__ByteString_size();
            }
            return companion.of(bArr, i, i2);
        }

        @fb8(name = "-deprecated_decodeBase64")
        @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "string.decodeBase64()", imports = {"okio.ByteString.Companion.decodeBase64"}))
        @k1b
        /* JADX INFO: renamed from: -deprecated_decodeBase64, reason: not valid java name */
        public final ByteString m3755deprecated_decodeBase64(@dza String str) {
            t08.checkNotNullParameter(str, svg.b.e);
            return decodeBase64(str);
        }

        @fb8(name = "-deprecated_decodeHex")
        @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "string.decodeHex()", imports = {"okio.ByteString.Companion.decodeHex"}))
        @dza
        /* JADX INFO: renamed from: -deprecated_decodeHex, reason: not valid java name */
        public final ByteString m3756deprecated_decodeHex(@dza String str) {
            t08.checkNotNullParameter(str, svg.b.e);
            return decodeHex(str);
        }

        @fb8(name = "-deprecated_encodeString")
        @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "string.encode(charset)", imports = {"okio.ByteString.Companion.encode"}))
        @dza
        /* JADX INFO: renamed from: -deprecated_encodeString, reason: not valid java name */
        public final ByteString m3757deprecated_encodeString(@dza String str, @dza Charset charset) {
            t08.checkNotNullParameter(str, svg.b.e);
            t08.checkNotNullParameter(charset, w9a.g);
            return encodeString(str, charset);
        }

        @fb8(name = "-deprecated_encodeUtf8")
        @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "string.encodeUtf8()", imports = {"okio.ByteString.Companion.encodeUtf8"}))
        @dza
        /* JADX INFO: renamed from: -deprecated_encodeUtf8, reason: not valid java name */
        public final ByteString m3758deprecated_encodeUtf8(@dza String str) {
            t08.checkNotNullParameter(str, svg.b.e);
            return encodeUtf8(str);
        }

        @fb8(name = "-deprecated_of")
        @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "buffer.toByteString()", imports = {"okio.ByteString.Companion.toByteString"}))
        @dza
        /* JADX INFO: renamed from: -deprecated_of, reason: not valid java name */
        public final ByteString m3759deprecated_of(@dza ByteBuffer byteBuffer) {
            t08.checkNotNullParameter(byteBuffer, "buffer");
            return of(byteBuffer);
        }

        @fb8(name = "-deprecated_read")
        @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "inputstream.readByteString(byteCount)", imports = {"okio.ByteString.Companion.readByteString"}))
        @dza
        /* JADX INFO: renamed from: -deprecated_read, reason: not valid java name */
        public final ByteString m3761deprecated_read(@dza InputStream inputStream, int i) {
            t08.checkNotNullParameter(inputStream, "inputstream");
            return read(inputStream, i);
        }

        @lb8
        @k1b
        public final ByteString decodeBase64(@dza String str) {
            t08.checkNotNullParameter(str, "<this>");
            byte[] bArrDecodeBase64ToArray = Base64.decodeBase64ToArray(str);
            if (bArrDecodeBase64ToArray != null) {
                return new ByteString(bArrDecodeBase64ToArray);
            }
            return null;
        }

        @lb8
        @dza
        public final ByteString decodeHex(@dza String str) {
            t08.checkNotNullParameter(str, "<this>");
            if (str.length() % 2 != 0) {
                throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) ((okio.internal.ByteString.decodeHexDigit(str.charAt(i2)) << 4) + okio.internal.ByteString.decodeHexDigit(str.charAt(i2 + 1)));
            }
            return new ByteString(bArr);
        }

        @lb8
        @fb8(name = "encodeString")
        @dza
        public final ByteString encodeString(@dza String str, @dza Charset charset) {
            t08.checkNotNullParameter(str, "<this>");
            t08.checkNotNullParameter(charset, w9a.g);
            byte[] bytes = str.getBytes(charset);
            t08.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            return new ByteString(bytes);
        }

        @lb8
        @dza
        public final ByteString encodeUtf8(@dza String str) {
            t08.checkNotNullParameter(str, "<this>");
            ByteString byteString = new ByteString(_JvmPlatformKt.asUtf8ToByteArray(str));
            byteString.setUtf8$okio(str);
            return byteString;
        }

        @lb8
        @fb8(name = "of")
        @dza
        public final ByteString of(@dza ByteBuffer byteBuffer) {
            t08.checkNotNullParameter(byteBuffer, "<this>");
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            return new ByteString(bArr);
        }

        @lb8
        @fb8(name = "read")
        @dza
        public final ByteString read(@dza InputStream inputStream, int i) throws IOException {
            t08.checkNotNullParameter(inputStream, "<this>");
            if (i < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + i).toString());
            }
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int i3 = inputStream.read(bArr, i2, i - i2);
                if (i3 == -1) {
                    throw new EOFException();
                }
                i2 += i3;
            }
            return new ByteString(bArr);
        }

        private Companion() {
        }

        @fb8(name = "-deprecated_of")
        @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "array.toByteString(offset, byteCount)", imports = {"okio.ByteString.Companion.toByteString"}))
        @dza
        /* JADX INFO: renamed from: -deprecated_of, reason: not valid java name */
        public final ByteString m3760deprecated_of(@dza byte[] bArr, int i, int i2) {
            t08.checkNotNullParameter(bArr, "array");
            return of(bArr, i, i2);
        }

        @lb8
        @dza
        public final ByteString of(@dza byte... bArr) {
            t08.checkNotNullParameter(bArr, "data");
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            t08.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
            return new ByteString(bArrCopyOf);
        }

        @lb8
        @fb8(name = "of")
        @dza
        public final ByteString of(@dza byte[] bArr, int i, int i2) {
            t08.checkNotNullParameter(bArr, "<this>");
            int iResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(bArr, i2);
            SegmentedByteString.checkOffsetAndCount(bArr.length, i, iResolveDefaultParameter);
            return new ByteString(q70.copyOfRange(bArr, i, iResolveDefaultParameter + i));
        }
    }

    public ByteString(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "data");
        this.data = bArr;
    }

    public static /* synthetic */ void copyInto$default(ByteString byteString, int i, byte[] bArr, int i2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copyInto");
        }
        if ((i4 & 1) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        byteString.copyInto(i, bArr, i2, i3);
    }

    @lb8
    @k1b
    public static final ByteString decodeBase64(@dza String str) {
        return Companion.decodeBase64(str);
    }

    @lb8
    @dza
    public static final ByteString decodeHex(@dza String str) {
        return Companion.decodeHex(str);
    }

    @lb8
    @fb8(name = "encodeString")
    @dza
    public static final ByteString encodeString(@dza String str, @dza Charset charset) {
        return Companion.encodeString(str, charset);
    }

    @lb8
    @dza
    public static final ByteString encodeUtf8(@dza String str) {
        return Companion.encodeUtf8(str);
    }

    public static /* synthetic */ int indexOf$default(ByteString byteString, ByteString byteString2, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return byteString.indexOf(byteString2, i);
    }

    public static /* synthetic */ int lastIndexOf$default(ByteString byteString, ByteString byteString2, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((i2 & 2) != 0) {
            i = SegmentedByteString.getDEFAULT__ByteString_size();
        }
        return byteString.lastIndexOf(byteString2, i);
    }

    @lb8
    @fb8(name = "of")
    @dza
    public static final ByteString of(@dza ByteBuffer byteBuffer) {
        return Companion.of(byteBuffer);
    }

    @lb8
    @fb8(name = "read")
    @dza
    public static final ByteString read(@dza InputStream inputStream, int i) throws IOException {
        return Companion.read(inputStream, i);
    }

    private final void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, NoSuchFieldException, IOException {
        ByteString byteString = Companion.read(objectInputStream, objectInputStream.readInt());
        Field declaredField = ByteString.class.getDeclaredField("data");
        declaredField.setAccessible(true);
        declaredField.set(this, byteString.data);
    }

    public static /* synthetic */ ByteString substring$default(ByteString byteString, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: substring");
        }
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = SegmentedByteString.getDEFAULT__ByteString_size();
        }
        return byteString.substring(i, i2);
    }

    private final void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.data.length);
        objectOutputStream.write(this.data);
    }

    @fb8(name = "-deprecated_getByte")
    @qz3(level = uz3.ERROR, message = "moved to operator function", replaceWith = @bkd(expression = "this[index]", imports = {}))
    /* JADX INFO: renamed from: -deprecated_getByte, reason: not valid java name */
    public final byte m3753deprecated_getByte(int i) {
        return getByte(i);
    }

    @fb8(name = "-deprecated_size")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = MediaInformation.KEY_SIZE, imports = {}))
    /* JADX INFO: renamed from: -deprecated_size, reason: not valid java name */
    public final int m3754deprecated_size() {
        return size();
    }

    @dza
    public ByteBuffer asByteBuffer() {
        ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(this.data).asReadOnlyBuffer();
        t08.checkNotNullExpressionValue(byteBufferAsReadOnlyBuffer, "wrap(data).asReadOnlyBuffer()");
        return byteBufferAsReadOnlyBuffer;
    }

    @dza
    public String base64() {
        return Base64.encodeBase64$default(getData$okio(), null, 1, null);
    }

    @dza
    public String base64Url() {
        return Base64.encodeBase64(getData$okio(), Base64.getBASE64_URL_SAFE());
    }

    public void copyInto(int i, @dza byte[] bArr, int i2, int i3) {
        t08.checkNotNullParameter(bArr, "target");
        q70.copyInto(getData$okio(), bArr, i2, i, i3 + i);
    }

    @dza
    public ByteString digest$okio(@dza String str) throws NoSuchAlgorithmException {
        t08.checkNotNullParameter(str, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(this.data, 0, size());
        byte[] bArrDigest = messageDigest.digest();
        t08.checkNotNullExpressionValue(bArrDigest, "digestBytes");
        return new ByteString(bArrDigest);
    }

    public final boolean endsWith(@dza ByteString byteString) {
        t08.checkNotNullParameter(byteString, "suffix");
        return rangeEquals(size() - byteString.size(), byteString, 0, byteString.size());
    }

    public boolean equals(@k1b Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == getData$okio().length && byteString.rangeEquals(0, getData$okio(), 0, getData$okio().length)) {
                return true;
            }
        }
        return false;
    }

    @fb8(name = "getByte")
    public final byte getByte(int i) {
        return internalGet$okio(i);
    }

    @dza
    public final byte[] getData$okio() {
        return this.data;
    }

    public final int getHashCode$okio() {
        return this.hashCode;
    }

    public int getSize$okio() {
        return getData$okio().length;
    }

    @k1b
    public final String getUtf8$okio() {
        return this.utf8;
    }

    public int hashCode() {
        int hashCode$okio = getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int iHashCode = Arrays.hashCode(getData$okio());
        setHashCode$okio(iHashCode);
        return iHashCode;
    }

    @dza
    public String hex() {
        char[] cArr = new char[getData$okio().length * 2];
        int i = 0;
        for (byte b : getData$okio()) {
            int i2 = i + 1;
            cArr[i] = okio.internal.ByteString.getHEX_DIGIT_CHARS()[(b >> 4) & 15];
            i += 2;
            cArr[i2] = okio.internal.ByteString.getHEX_DIGIT_CHARS()[b & 15];
        }
        return ulf.concatToString(cArr);
    }

    @dza
    public ByteString hmac$okio(@dza String str, @dza ByteString byteString) throws NoSuchAlgorithmException {
        t08.checkNotNullParameter(str, "algorithm");
        t08.checkNotNullParameter(byteString, "key");
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(byteString.toByteArray(), str));
            byte[] bArrDoFinal = mac.doFinal(this.data);
            t08.checkNotNullExpressionValue(bArrDoFinal, "mac.doFinal(data)");
            return new ByteString(bArrDoFinal);
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @dza
    public ByteString hmacSha1(@dza ByteString byteString) {
        t08.checkNotNullParameter(byteString, "key");
        return hmac$okio("HmacSHA1", byteString);
    }

    @dza
    public ByteString hmacSha256(@dza ByteString byteString) {
        t08.checkNotNullParameter(byteString, "key");
        return hmac$okio("HmacSHA256", byteString);
    }

    @dza
    public ByteString hmacSha512(@dza ByteString byteString) {
        t08.checkNotNullParameter(byteString, "key");
        return hmac$okio("HmacSHA512", byteString);
    }

    @gb8
    public final int indexOf(@dza ByteString byteString) {
        t08.checkNotNullParameter(byteString, "other");
        return indexOf$default(this, byteString, 0, 2, (Object) null);
    }

    @dza
    public byte[] internalArray$okio() {
        return getData$okio();
    }

    public byte internalGet$okio(int i) {
        return getData$okio()[i];
    }

    @gb8
    public final int lastIndexOf(@dza ByteString byteString) {
        t08.checkNotNullParameter(byteString, "other");
        return lastIndexOf$default(this, byteString, 0, 2, (Object) null);
    }

    @dza
    public final ByteString md5() {
        return digest$okio("MD5");
    }

    public boolean rangeEquals(int i, @dza ByteString byteString, int i2, int i3) {
        t08.checkNotNullParameter(byteString, "other");
        return byteString.rangeEquals(i2, getData$okio(), i, i3);
    }

    public final void setHashCode$okio(int i) {
        this.hashCode = i;
    }

    public final void setUtf8$okio(@k1b String str) {
        this.utf8 = str;
    }

    @dza
    public final ByteString sha1() {
        return digest$okio(pc2.a);
    }

    @dza
    public final ByteString sha256() {
        return digest$okio("SHA-256");
    }

    @dza
    public final ByteString sha512() {
        return digest$okio("SHA-512");
    }

    @fb8(name = MediaInformation.KEY_SIZE)
    public final int size() {
        return getSize$okio();
    }

    public final boolean startsWith(@dza ByteString byteString) {
        t08.checkNotNullParameter(byteString, "prefix");
        return rangeEquals(0, byteString, 0, byteString.size());
    }

    @dza
    public String string(@dza Charset charset) {
        t08.checkNotNullParameter(charset, w9a.g);
        return new String(this.data, charset);
    }

    @gb8
    @dza
    public final ByteString substring() {
        return substring$default(this, 0, 0, 3, null);
    }

    @dza
    public ByteString toAsciiLowercase() {
        for (int i = 0; i < getData$okio().length; i++) {
            byte b = getData$okio()[i];
            if (b >= 65 && b <= 90) {
                byte[] data$okio = getData$okio();
                byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
                t08.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
                bArrCopyOf[i] = (byte) (b + 32);
                for (int i2 = i + 1; i2 < bArrCopyOf.length; i2++) {
                    byte b2 = bArrCopyOf[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArrCopyOf[i2] = (byte) (b2 + 32);
                    }
                }
                return new ByteString(bArrCopyOf);
            }
        }
        return this;
    }

    @dza
    public ByteString toAsciiUppercase() {
        for (int i = 0; i < getData$okio().length; i++) {
            byte b = getData$okio()[i];
            if (b >= 97 && b <= 122) {
                byte[] data$okio = getData$okio();
                byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
                t08.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
                bArrCopyOf[i] = (byte) (b - 32);
                for (int i2 = i + 1; i2 < bArrCopyOf.length; i2++) {
                    byte b2 = bArrCopyOf[i2];
                    if (b2 >= 97 && b2 <= 122) {
                        bArrCopyOf[i2] = (byte) (b2 - 32);
                    }
                }
                return new ByteString(bArrCopyOf);
            }
        }
        return this;
    }

    @dza
    public byte[] toByteArray() {
        byte[] data$okio = getData$okio();
        byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
        t08.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
        return bArrCopyOf;
    }

    @dza
    public String toString() {
        String str;
        if (getData$okio().length == 0) {
            str = "[size=0]";
        } else {
            int iCodePointIndexToCharIndex = okio.internal.ByteString.codePointIndexToCharIndex(getData$okio(), 64);
            if (iCodePointIndexToCharIndex != -1) {
                String strUtf8 = utf8();
                String strSubstring = strUtf8.substring(0, iCodePointIndexToCharIndex);
                t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                String strReplace$default = ulf.replace$default(ulf.replace$default(ulf.replace$default(strSubstring, kj1.h, "\\\\", false, 4, (Object) null), "\n", "\\n", false, 4, (Object) null), wg9.d, "\\r", false, 4, (Object) null);
                if (iCodePointIndexToCharIndex >= strUtf8.length()) {
                    return "[text=" + strReplace$default + g2.l;
                }
                return "[size=" + getData$okio().length + " text=" + strReplace$default + "…]";
            }
            if (getData$okio().length > 64) {
                StringBuilder sb = new StringBuilder();
                sb.append("[size=");
                sb.append(getData$okio().length);
                sb.append(" hex=");
                int iResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(this, 64);
                if (iResolveDefaultParameter <= getData$okio().length) {
                    if (iResolveDefaultParameter < 0) {
                        throw new IllegalArgumentException("endIndex < beginIndex");
                    }
                    sb.append((iResolveDefaultParameter == getData$okio().length ? this : new ByteString(q70.copyOfRange(getData$okio(), 0, iResolveDefaultParameter))).hex());
                    sb.append("…]");
                    return sb.toString();
                }
                throw new IllegalArgumentException(("endIndex > length(" + getData$okio().length + ')').toString());
            }
            str = "[hex=" + hex() + g2.l;
        }
        return str;
    }

    @dza
    public String utf8() {
        String utf8$okio = getUtf8$okio();
        if (utf8$okio != null) {
            return utf8$okio;
        }
        String utf8String = _JvmPlatformKt.toUtf8String(internalArray$okio());
        setUtf8$okio(utf8String);
        return utf8String;
    }

    public void write(@dza OutputStream outputStream) throws IOException {
        t08.checkNotNullParameter(outputStream, "out");
        outputStream.write(this.data);
    }

    public void write$okio(@dza Buffer buffer, int i, int i2) {
        t08.checkNotNullParameter(buffer, "buffer");
        okio.internal.ByteString.commonWrite(this, buffer, i, i2);
    }

    public static /* synthetic */ int indexOf$default(ByteString byteString, byte[] bArr, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return byteString.indexOf(bArr, i);
    }

    @lb8
    @dza
    public static final ByteString of(@dza byte... bArr) {
        return Companion.of(bArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (r0 < r1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
    
        if (r7 < r8) goto L9;
     */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int compareTo(@defpackage.dza okio.ByteString r10) {
        /*
            r9 = this;
            java.lang.String r0 = "other"
            defpackage.t08.checkNotNullParameter(r10, r0)
            int r0 = r9.size()
            int r1 = r10.size()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = r3
        L13:
            r5 = -1
            r6 = 1
            if (r4 >= r2) goto L2e
            byte r7 = r9.getByte(r4)
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r8 = r10.getByte(r4)
            r8 = r8 & 255(0xff, float:3.57E-43)
            if (r7 != r8) goto L28
            int r4 = r4 + 1
            goto L13
        L28:
            if (r7 >= r8) goto L2c
        L2a:
            r3 = r5
            goto L34
        L2c:
            r3 = r6
            goto L34
        L2e:
            if (r0 != r1) goto L31
            goto L34
        L31:
            if (r0 >= r1) goto L2c
            goto L2a
        L34:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.ByteString.compareTo(okio.ByteString):int");
    }

    public final boolean endsWith(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "suffix");
        return rangeEquals(size() - bArr.length, bArr, 0, bArr.length);
    }

    @gb8
    public final int indexOf(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "other");
        return indexOf$default(this, bArr, 0, 2, (Object) null);
    }

    @gb8
    public final int lastIndexOf(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "other");
        return lastIndexOf$default(this, bArr, 0, 2, (Object) null);
    }

    public boolean rangeEquals(int i, @dza byte[] bArr, int i2, int i3) {
        t08.checkNotNullParameter(bArr, "other");
        return i >= 0 && i <= getData$okio().length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && SegmentedByteString.arrayRangeEquals(getData$okio(), i, bArr, i2, i3);
    }

    public final boolean startsWith(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "prefix");
        return rangeEquals(0, bArr, 0, bArr.length);
    }

    @gb8
    @dza
    public final ByteString substring(int i) {
        return substring$default(this, i, 0, 2, null);
    }

    public static /* synthetic */ int lastIndexOf$default(ByteString byteString, byte[] bArr, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((i2 & 2) != 0) {
            i = SegmentedByteString.getDEFAULT__ByteString_size();
        }
        return byteString.lastIndexOf(bArr, i);
    }

    @lb8
    @fb8(name = "of")
    @dza
    public static final ByteString of(@dza byte[] bArr, int i, int i2) {
        return Companion.of(bArr, i, i2);
    }

    @gb8
    public final int indexOf(@dza ByteString byteString, int i) {
        t08.checkNotNullParameter(byteString, "other");
        return indexOf(byteString.internalArray$okio(), i);
    }

    @gb8
    public final int lastIndexOf(@dza ByteString byteString, int i) {
        t08.checkNotNullParameter(byteString, "other");
        return lastIndexOf(byteString.internalArray$okio(), i);
    }

    @gb8
    @dza
    public ByteString substring(int i, int i2) {
        int iResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(this, i2);
        if (i >= 0) {
            if (iResolveDefaultParameter <= getData$okio().length) {
                if (iResolveDefaultParameter - i >= 0) {
                    return (i == 0 && iResolveDefaultParameter == getData$okio().length) ? this : new ByteString(q70.copyOfRange(getData$okio(), i, iResolveDefaultParameter));
                }
                throw new IllegalArgumentException("endIndex < beginIndex");
            }
            throw new IllegalArgumentException(("endIndex > length(" + getData$okio().length + ')').toString());
        }
        throw new IllegalArgumentException("beginIndex < 0");
    }

    @gb8
    public int indexOf(@dza byte[] bArr, int i) {
        t08.checkNotNullParameter(bArr, "other");
        int length = getData$okio().length - bArr.length;
        int iMax = Math.max(i, 0);
        if (iMax <= length) {
            while (!SegmentedByteString.arrayRangeEquals(getData$okio(), iMax, bArr, 0, bArr.length)) {
                if (iMax != length) {
                    iMax++;
                }
            }
            return iMax;
        }
        return -1;
    }

    @gb8
    public int lastIndexOf(@dza byte[] bArr, int i) {
        t08.checkNotNullParameter(bArr, "other");
        for (int iMin = Math.min(SegmentedByteString.resolveDefaultParameter(this, i), getData$okio().length - bArr.length); -1 < iMin; iMin--) {
            if (SegmentedByteString.arrayRangeEquals(getData$okio(), iMin, bArr, 0, bArr.length)) {
                return iMin;
            }
        }
        return -1;
    }
}
