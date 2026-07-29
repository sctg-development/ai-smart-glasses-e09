package defpackage;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ztg implements xpf {
    public static final int h = 2;
    public static final String i = "Tx3gParser";
    public static final int j = 1937013100;
    public static final int k = 1952608120;
    public static final String l = "Serif";
    public static final int m = 8;
    public static final int n = 2;
    public static final int o = 12;
    public static final int p = 1;
    public static final int q = 2;
    public static final int r = 4;
    public static final int s = 16711680;
    public static final int t = 0;
    public static final int u = 0;
    public static final int v = -1;
    public static final String w = "sans-serif";
    public static final float x = 0.85f;
    public final o0c a = new o0c();
    public final boolean b;
    public final int c;
    public final int d;
    public final String e;
    public final float f;
    public final int g;

    public ztg(List<byte[]> list) {
        if (list.size() != 1 || (list.get(0).length != 48 && list.get(0).length != 53)) {
            this.c = 0;
            this.d = -1;
            this.e = "sans-serif";
            this.b = false;
            this.f = 0.85f;
            this.g = -1;
            return;
        }
        byte[] bArr = list.get(0);
        this.c = bArr[24];
        this.d = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.e = l.equals(x8h.fromUtf8Bytes(bArr, 43, bArr.length - 43)) ? ij1.n : "sans-serif";
        int i2 = bArr[25] * 20;
        this.g = i2;
        boolean z = (bArr[0] & 32) != 0;
        this.b = z;
        if (z) {
            this.f = x8h.constrainValue(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i2, 0.0f, 0.95f);
        } else {
            this.f = 0.85f;
        }
    }

    private void applyStyleRecord(o0c o0cVar, SpannableStringBuilder spannableStringBuilder) {
        r80.checkArgument(o0cVar.bytesLeft() >= 12);
        int unsignedShort = o0cVar.readUnsignedShort();
        int unsignedShort2 = o0cVar.readUnsignedShort();
        o0cVar.skipBytes(2);
        int unsignedByte = o0cVar.readUnsignedByte();
        o0cVar.skipBytes(1);
        int i2 = o0cVar.readInt();
        if (unsignedShort2 > spannableStringBuilder.length()) {
            q49.w(i, "Truncating styl end (" + unsignedShort2 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
            unsignedShort2 = spannableStringBuilder.length();
        }
        if (unsignedShort < unsignedShort2) {
            int i3 = unsignedShort2;
            attachFontFace(spannableStringBuilder, unsignedByte, this.c, unsignedShort, i3, 0);
            attachColor(spannableStringBuilder, i2, this.d, unsignedShort, i3, 0);
            return;
        }
        q49.w(i, "Ignoring styl with start (" + unsignedShort + ") >= end (" + unsignedShort2 + ").");
    }

    private static void attachColor(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4, int i5, int i6) {
        if (i2 != i3) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i2 >>> 8) | ((i2 & 255) << 24)), i4, i5, i6 | 33);
        }
    }

    private static void attachFontFace(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4, int i5, int i6) {
        if (i2 != i3) {
            int i7 = i6 | 33;
            boolean z = (i2 & 1) != 0;
            boolean z2 = (i2 & 2) != 0;
            if (z) {
                if (z2) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i4, i5, i7);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i4, i5, i7);
                }
            } else if (z2) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i4, i5, i7);
            }
            boolean z3 = (i2 & 4) != 0;
            if (z3) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i4, i5, i7);
            }
            if (z3 || z || z2) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i4, i5, i7);
        }
    }

    private static void attachFontFamily(SpannableStringBuilder spannableStringBuilder, String str, int i2, int i3) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i2, i3, 16711713);
        }
    }

    private static String readSubtitleText(o0c o0cVar) {
        r80.checkArgument(o0cVar.bytesLeft() >= 2);
        int unsignedShort = o0cVar.readUnsignedShort();
        if (unsignedShort == 0) {
            return "";
        }
        int position = o0cVar.getPosition();
        Charset utfCharsetFromBom = o0cVar.readUtfCharsetFromBom();
        int position2 = unsignedShort - (o0cVar.getPosition() - position);
        if (utfCharsetFromBom == null) {
            utfCharsetFromBom = StandardCharsets.UTF_8;
        }
        return o0cVar.readString(position2, utfCharsetFromBom);
    }

    @Override // defpackage.xpf
    public int getCueReplacementBehavior() {
        return 2;
    }

    @Override // defpackage.xpf
    public void parse(byte[] bArr, int i2, int i3, xpf.b bVar, qu2<m93> qu2Var) {
        this.a.reset(bArr, i2 + i3);
        this.a.setPosition(i2);
        String subtitleText = readSubtitleText(this.a);
        if (subtitleText.isEmpty()) {
            qu2Var.accept(new m93(qk7.of(), ij1.b, ij1.b));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(subtitleText);
        attachFontFace(spannableStringBuilder, this.c, 0, 0, spannableStringBuilder.length(), s);
        attachColor(spannableStringBuilder, this.d, -1, 0, spannableStringBuilder.length(), s);
        attachFontFamily(spannableStringBuilder, this.e, 0, spannableStringBuilder.length());
        float fConstrainValue = this.f;
        while (this.a.bytesLeft() >= 8) {
            int position = this.a.getPosition();
            int i4 = this.a.readInt();
            int i5 = this.a.readInt();
            if (i5 == 1937013100) {
                r80.checkArgument(this.a.bytesLeft() >= 2);
                int unsignedShort = this.a.readUnsignedShort();
                for (int i6 = 0; i6 < unsignedShort; i6++) {
                    applyStyleRecord(this.a, spannableStringBuilder);
                }
            } else if (i5 == 1952608120 && this.b) {
                r80.checkArgument(this.a.bytesLeft() >= 2);
                fConstrainValue = x8h.constrainValue(this.a.readUnsignedShort() / this.g, 0.0f, 0.95f);
            }
            this.a.setPosition(position + i4);
        }
        qu2Var.accept(new m93(qk7.of(new d93.c().setText(spannableStringBuilder).setLine(fConstrainValue, 0).setLineAnchor(0).build()), ij1.b, ij1.b));
    }
}
