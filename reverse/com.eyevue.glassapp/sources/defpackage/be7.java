package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class be7 extends wwe {
    public static final Pattern c = Pattern.compile("(.+?)='(.*?)';", 32);
    public static final String d = "streamtitle";
    public static final String e = "streamurl";
    public final CharsetDecoder a = StandardCharsets.UTF_8.newDecoder();
    public final CharsetDecoder b = StandardCharsets.ISO_8859_1.newDecoder();

    @l1b
    private String decodeToString(ByteBuffer byteBuffer) {
        try {
            String string = this.a.decode(byteBuffer).toString();
            this.a.reset();
            byteBuffer.rewind();
            return string;
        } catch (CharacterCodingException unused) {
            this.a.reset();
            byteBuffer.rewind();
            try {
                return this.b.decode(byteBuffer).toString();
            } catch (CharacterCodingException unused2) {
                return null;
            } finally {
                this.b.reset();
                byteBuffer.rewind();
            }
        } catch (Throwable th) {
            this.a.reset();
            byteBuffer.rewind();
            throw th;
        }
    }

    @Override // defpackage.wwe
    public ada a(tda tdaVar, ByteBuffer byteBuffer) {
        String strDecodeToString = decodeToString(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (strDecodeToString == null) {
            return new ada(new de7(bArr, null, null));
        }
        Matcher matcher = c.matcher(strDecodeToString);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String lowerCase = e80.toLowerCase(strGroup);
                lowerCase.hashCode();
                if (lowerCase.equals(e)) {
                    str2 = strGroup2;
                } else if (lowerCase.equals(d)) {
                    str = strGroup2;
                }
            }
        }
        return new ada(new de7(bArr, str, str2));
    }
}
