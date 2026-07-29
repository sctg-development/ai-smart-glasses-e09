package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.emoji2.text.f;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
@c00
@smd(19)
public class fwg {

    @fpd({fpd.a.LIBRARY})
    public static final int d = 0;

    @fpd({fpd.a.LIBRARY})
    public static final int e = 1;

    @fpd({fpd.a.LIBRARY})
    public static final int f = 2;
    public static final ThreadLocal<uda> g = new ThreadLocal<>();
    public final int a;

    @kya
    public final f b;
    public volatile int c = 0;

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    @fpd({fpd.a.LIBRARY})
    public fwg(@kya f fVar, @nu7(from = 0) int i) {
        this.b = fVar;
        this.a = i;
    }

    private uda getMetadataItem() {
        ThreadLocal<uda> threadLocal = g;
        uda udaVar = threadLocal.get();
        if (udaVar == null) {
            udaVar = new uda();
            threadLocal.set(udaVar);
        }
        this.b.getMetadataList().list(udaVar, this.a);
        return udaVar;
    }

    public void draw(@kya Canvas canvas, float f2, float f3, @kya Paint paint) {
        Typeface typefaceC = this.b.c();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(typefaceC);
        canvas.drawText(this.b.getEmojiCharArray(), this.a * 2, 2, f2, f3, paint);
        paint.setTypeface(typeface);
    }

    public int getCodepointAt(int i) {
        return getMetadataItem().codepoints(i);
    }

    public int getCodepointsLength() {
        return getMetadataItem().codepointsLength();
    }

    @fpd({fpd.a.LIBRARY})
    public short getCompatAdded() {
        return getMetadataItem().compatAdded();
    }

    @fpd({fpd.a.LIBRARY})
    @nrf({"KotlinPropertyAccess"})
    public int getHasGlyph() {
        return this.c & 3;
    }

    public int getHeight() {
        return getMetadataItem().height();
    }

    @fpd({fpd.a.LIBRARY})
    public int getId() {
        return getMetadataItem().id();
    }

    @fpd({fpd.a.LIBRARY})
    public short getSdkAdded() {
        return getMetadataItem().sdkAdded();
    }

    @kya
    public Typeface getTypeface() {
        return this.b.c();
    }

    public int getWidth() {
        return getMetadataItem().width();
    }

    public boolean isDefaultEmoji() {
        return getMetadataItem().emojiStyle();
    }

    public boolean isPreferredSystemRender() {
        return (this.c & 4) > 0;
    }

    @fpd({fpd.a.TESTS})
    public void resetHasGlyphCache() {
        if (isPreferredSystemRender()) {
            this.c = 4;
        } else {
            this.c = 0;
        }
    }

    @fpd({fpd.a.LIBRARY})
    public void setExclusion(boolean z) {
        int hasGlyph = getHasGlyph();
        if (z) {
            this.c = hasGlyph | 4;
        } else {
            this.c = hasGlyph;
        }
    }

    @fpd({fpd.a.LIBRARY})
    @nrf({"KotlinPropertyAccess"})
    public void setHasGlyph(boolean z) {
        int i = this.c & 4;
        this.c = z ? i | 2 : i | 1;
    }

    @kya
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        sb.append(Integer.toHexString(getId()));
        sb.append(", codepoints:");
        int codepointsLength = getCodepointsLength();
        for (int i = 0; i < codepointsLength; i++) {
            sb.append(Integer.toHexString(getCodepointAt(i)));
            sb.append(com.blankj.utilcode.util.f.z);
        }
        return sb.toString();
    }
}
