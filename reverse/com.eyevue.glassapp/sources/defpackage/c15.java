package defpackage;

import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
@smd(27)
public final class c15 implements ImageHeaderParser {
    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int getOrientation(@kya InputStream inputStream, @kya v60 v60Var) throws IOException {
        int attributeInt = new b15(inputStream).getAttributeInt(b15.C, 1);
        if (attributeInt == 0) {
            return -1;
        }
        return attributeInt;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @kya
    public ImageHeaderParser.ImageType getType(@kya InputStream inputStream) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @kya
    public ImageHeaderParser.ImageType getType(@kya ByteBuffer byteBuffer) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int getOrientation(@kya ByteBuffer byteBuffer, @kya v60 v60Var) throws IOException {
        return getOrientation(di1.toStream(byteBuffer), v60Var);
    }
}
