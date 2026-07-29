package defpackage;

import android.graphics.Bitmap;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class n11 implements wnd<Bitmap> {
    public static final ypb<Integer> b = ypb.memory("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);
    public static final ypb<Bitmap.CompressFormat> c = ypb.memory("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");
    public static final String d = "BitmapEncoder";

    @l1b
    public final v60 a;

    public n11(@kya v60 v60Var) {
        this.a = v60Var;
    }

    private Bitmap.CompressFormat getFormat(Bitmap bitmap, oqb oqbVar) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) oqbVar.get(c);
        if (compressFormat != null) {
            return compressFormat;
        }
        return bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    @Override // defpackage.wnd
    @kya
    public ys4 getEncodeStrategy(@kya oqb oqbVar) {
        return ys4.TRANSFORMED;
    }

    @Override // defpackage.ft4
    public boolean encode(@kya jnd<Bitmap> jndVar, @kya File file, @kya oqb oqbVar) {
        boolean z;
        Bitmap bitmap = jndVar.get();
        Bitmap.CompressFormat format = getFormat(bitmap, oqbVar);
        wu6.beginSectionFormat("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), format);
        try {
            long logTime = k59.getLogTime();
            int iIntValue = ((Integer) oqbVar.get(b)).intValue();
            OutputStream ve1Var = null;
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        ve1Var = this.a != null ? new ve1(fileOutputStream, this.a) : fileOutputStream;
                        bitmap.compress(format, iIntValue, ve1Var);
                        ve1Var.close();
                        try {
                            ve1Var.close();
                        } catch (IOException unused) {
                        }
                        z = true;
                    } catch (IOException unused2) {
                        ve1Var = fileOutputStream;
                        Log.isLoggable(d, 3);
                        if (ve1Var != null) {
                            try {
                                ve1Var.close();
                            } catch (IOException unused3) {
                            }
                        }
                        z = false;
                    } catch (Throwable th) {
                        th = th;
                        ve1Var = fileOutputStream;
                        if (ve1Var != null) {
                            try {
                                ve1Var.close();
                            } catch (IOException unused4) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException unused5) {
                }
                if (Log.isLoggable(d, 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Compressed with type: ");
                    sb.append(format);
                    sb.append(" of size ");
                    sb.append(z8h.getBitmapByteSize(bitmap));
                    sb.append(" in ");
                    sb.append(k59.getElapsedMillis(logTime));
                    sb.append(", options format: ");
                    sb.append(oqbVar.get(c));
                    sb.append(", hasAlpha: ");
                    sb.append(bitmap.hasAlpha());
                }
                wu6.endSection();
                return z;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            wu6.endSection();
            throw th3;
        }
    }

    @Deprecated
    public n11() {
        this.a = null;
    }
}
