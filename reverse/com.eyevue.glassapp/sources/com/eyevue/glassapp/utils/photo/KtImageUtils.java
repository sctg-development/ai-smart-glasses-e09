package com.eyevue.glassapp.utils.photo;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import defpackage.ddf;
import defpackage.dza;
import defpackage.fb1;
import defpackage.g32;
import defpackage.g84;
import defpackage.gm6;
import defpackage.ks8;
import defpackage.nj5;
import defpackage.of1;
import defpackage.opd;
import defpackage.r13;
import defpackage.si3;
import defpackage.t08;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import defpackage.yrf;
import defpackage.zvb;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
@ddf(parameters = 1)
public final class KtImageUtils {
    public static final int $stable = 0;

    @dza
    public static final KtImageUtils INSTANCE = new KtImageUtils();

    /* JADX INFO: renamed from: com.eyevue.glassapp.utils.photo.KtImageUtils$saveImageToMedia$1, reason: invalid class name */
    @si3(c = "com.eyevue.glassapp.utils.photo.KtImageUtils$saveImageToMedia$1", f = "KtImageUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ gm6<zvb<String, String>, u1h> $block;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Uri uri, FragmentActivity fragmentActivity, gm6<? super zvb<String, String>, u1h> gm6Var, Bitmap bitmap, uy2<? super AnonymousClass1> uy2Var) {
            super(2, uy2Var);
            this.$uri = uri;
            this.$activity = fragmentActivity;
            this.$block = gm6Var;
            this.$bitmap = bitmap;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return new AnonymousClass1(this.$uri, this.$activity, this.$block, this.$bitmap, uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((AnonymousClass1) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            File file = new File(this.$uri.getPath());
            StringBuilder sb = new StringBuilder();
            sb.append("保存图片，原始地址：url:");
            sb.append(file.getPath());
            sb.append(",文件名字：");
            sb.append(nj5.getNameWithoutExtension(file));
            sb.append(",文件后缀:");
            sb.append(nj5.getExtension(file));
            File file2 = new File(this.$activity.getFilesDir(), "media/" + nj5.getNameWithoutExtension(file) + "_filter." + nj5.getExtension(file));
            File parentFile = file2.getParentFile();
            if (parentFile != null) {
                fb1.boxBoolean(parentFile.mkdirs());
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                this.$bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                fileOutputStream.flush();
                u1h u1hVar = u1h.a;
                g32.closeFinally(fileOutputStream, null);
                this.$block.invoke(new zvb<>(Uri.fromFile(file2).toString(), file2.getName()));
                return u1hVar;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    g32.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        }
    }

    private KtImageUtils() {
    }

    private final float calculateValue(int i) {
        return (float) (Math.rint((((double) ((int) Math.ceil((((double) i) * 165.0d) / ((double) 3000)))) / 165.0d) * 10.0d) / 10.0d);
    }

    private final InputStream getInputStream(Context context, Uri uri) {
        String scheme = uri.getScheme();
        if (scheme != null) {
            int iHashCode = scheme.hashCode();
            if (iHashCode != 3143036) {
                if (iHashCode == 951530617 && scheme.equals("content")) {
                    return context.getContentResolver().openInputStream(uri);
                }
            } else if (scheme.equals("file")) {
                return new FileInputStream(new File(uri.getPath()));
            }
        }
        String path = uri.getPath();
        if (path != null) {
            return new FileInputStream(new File(path));
        }
        return null;
    }

    public final float calculateImageValue(@dza Context context, @dza Uri uri) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(uri, "imageUri");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            InputStream inputStream = getInputStream(context, uri);
            if (inputStream == null) {
                return 1.0f;
            }
            BitmapFactory.decodeStream(inputStream, null, options);
            inputStream.close();
            int i = options.outWidth;
            if (i <= 0) {
                return 1.0f;
            }
            return calculateValue(i);
        } catch (Exception e) {
            e.printStackTrace();
            return 1.0f;
        }
    }

    public final void saveImageToMedia(@dza FragmentActivity fragmentActivity, @dza Uri uri, @dza Bitmap bitmap, @dza gm6<? super zvb<String, String>, u1h> gm6Var) {
        t08.checkNotNullParameter(fragmentActivity, "activity");
        t08.checkNotNullParameter(uri, androidx.media3.exoplayer.offline.a.j);
        t08.checkNotNullParameter(bitmap, "bitmap");
        t08.checkNotNullParameter(gm6Var, "block");
        try {
            of1.launch$default(ks8.getLifecycleScope(fragmentActivity), g84.getIO(), null, new AnonymousClass1(uri, fragmentActivity, gm6Var, bitmap, null), 2, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
