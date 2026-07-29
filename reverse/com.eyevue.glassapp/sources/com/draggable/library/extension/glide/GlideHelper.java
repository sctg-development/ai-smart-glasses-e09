package com.draggable.library.extension.glide;

import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import android.widget.Toast;
import com.bumptech.glide.a;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.RequestOptions;
import defpackage.an6;
import defpackage.cs0;
import defpackage.dza;
import defpackage.gm6;
import defpackage.gug;
import defpackage.gx2;
import defpackage.h2e;
import defpackage.jo7;
import defpackage.jog;
import defpackage.k1b;
import defpackage.kbb;
import defpackage.kxe;
import defpackage.o74;
import defpackage.p84;
import defpackage.rc4;
import defpackage.s74;
import defpackage.su2;
import defpackage.t08;
import defpackage.t7b;
import defpackage.u1h;
import defpackage.v6e;
import defpackage.y6c;
import defpackage.yu;
import defpackage.yu6;
import defpackage.zlf;
import io.reactivex.Observable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes4.dex */
public final class GlideHelper {
    public static final GlideHelper INSTANCE = new GlideHelper();
    private static final String TAG = GlideHelper.class.getSimpleName();
    private static final String DOWNLOAD_FILE_NAME = "Download";

    private GlideHelper() {
    }

    public static final /* synthetic */ String access$getDOWNLOAD_FILE_NAME$p(GlideHelper glideHelper) {
        return DOWNLOAD_FILE_NAME;
    }

    public static final /* synthetic */ String access$getTAG$p(GlideHelper glideHelper) {
        return TAG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean copyFile(File file, String str, String str2) {
        if (file != null && !TextUtils.isEmpty(str)) {
            File file2 = new File(str);
            if (file2.exists()) {
                file2.delete();
            } else {
                try {
                    file2.mkdirs();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            File file3 = new File(str + str2);
            if (file3.exists()) {
                file3.delete();
            } else {
                try {
                    file3.createNewFile();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
            try {
                FileChannel channel = new FileInputStream(file).getChannel();
                FileChannel channel2 = new FileOutputStream(file3).getChannel();
                if (channel == null) {
                    t08.throwNpe();
                }
                channel.transferTo(0L, channel.size(), channel2);
                try {
                    channel.close();
                    if (channel2 == null) {
                        t08.throwNpe();
                    }
                    channel2.close();
                    return true;
                } catch (IOException e3) {
                    e3.printStackTrace();
                    return true;
                }
            } catch (FileNotFoundException e4) {
                e4.printStackTrace();
            } catch (IOException e5) {
                e5.printStackTrace();
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean createFileByDeleteOldFile(String str) {
        return createFileByDeleteOldFile(getFileByPath(str));
    }

    private final boolean createOrExistsDir(File file) {
        if (file != null) {
            if (file.exists() ? file.isDirectory() : file.mkdirs()) {
                return true;
            }
        }
        return false;
    }

    private final File getFileByPath(String str) {
        if (isSpace(str)) {
            return null;
        }
        return new File(str);
    }

    private final boolean isSpace(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveImageToGallery(Context context, File file) {
        try {
            MediaScannerConnection.scanFile(context.getApplicationContext(), new String[]{file.getAbsolutePath()}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: com.draggable.library.extension.glide.GlideHelper.saveImageToGallery.1
                @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                public final void onScanCompleted(String str, Uri uri) {
                }
            });
            Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
            intent.setData(Uri.parse(file.getAbsolutePath()));
            context.sendBroadcast(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toastInScreenCenter(Context context, String str) {
        Toast toastMakeText = Toast.makeText(context, str, 0);
        toastMakeText.setGravity(17, 0, 0);
        toastMakeText.show();
    }

    public final void checkImageIsInMemoryCache(@dza Context context, @dza String str, @dza final gm6<? super Boolean, u1h> gm6Var) {
        t08.checkParameterIsNotNull(context, "context");
        t08.checkParameterIsNotNull(str, "url");
        t08.checkParameterIsNotNull(gm6Var, "callback");
        a.with(context).load(str).apply((cs0<?>) new RequestOptions().onlyRetrieveFromCache(true)).into(new kxe<Drawable>() { // from class: com.draggable.library.extension.glide.GlideHelper.checkImageIsInMemoryCache.1
            @Override // defpackage.gs0, defpackage.kxf
            public void onLoadFailed(@k1b Drawable drawable) {
                super.onLoadFailed(drawable);
                gm6Var.invoke(Boolean.FALSE);
            }

            @Override // defpackage.kxf
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, jog jogVar) {
                onResourceReady((Drawable) obj, (jog<? super Drawable>) jogVar);
            }

            public void onResourceReady(@dza Drawable drawable, @k1b jog<? super Drawable> jogVar) {
                t08.checkParameterIsNotNull(drawable, "resource");
                gm6Var.invoke(Boolean.TRUE);
            }
        });
    }

    @k1b
    public final p84 downloadPicture(@dza final Context context, @dza final String str) {
        t08.checkParameterIsNotNull(context, "context");
        t08.checkParameterIsNotNull(str, "url");
        if (gx2.checkSelfPermission(context, y6c.E) != 0) {
            toastInScreenCenter(context, "没有打开存储权限");
            return null;
        }
        toastInScreenCenter(context, "开始下载");
        return Observable.create(new kbb<T>() { // from class: com.draggable.library.extension.glide.GlideHelper.downloadPicture.1
            @Override // defpackage.kbb
            public final void subscribe(@dza t7b<File> t7bVar) {
                t08.checkParameterIsNotNull(t7bVar, "it");
                t7bVar.onNext(a.with(context).load(str).downloadOnly(Integer.MIN_VALUE, Integer.MIN_VALUE).get());
                t7bVar.onComplete();
            }
        }).subscribeOn(v6e.io()).observeOn(yu.mainThread()).doOnNext(new su2<File>() { // from class: com.draggable.library.extension.glide.GlideHelper.downloadPicture.2
            @Override // defpackage.su2
            public final void accept(File file) {
                String strMd5Encode;
                try {
                    String str2 = Environment.getExternalStorageDirectory().toString() + rc4.b + GlideHelper.access$getDOWNLOAD_FILE_NAME$p(GlideHelper.INSTANCE) + rc4.b;
                    try {
                        String str3 = str;
                        int iLastIndexOf$default = zlf.lastIndexOf$default((CharSequence) str3, rc4.b, 0, false, 6, (Object) null) + 1;
                        int length = str.length();
                        if (str3 == null) {
                            throw new gug("null cannot be cast to non-null type java.lang.String");
                        }
                        String strSubstring = str3.substring(iLastIndexOf$default, length);
                        t08.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        if (zlf.contains$default((CharSequence) strSubstring, (CharSequence) ".", false, 2, (Object) null)) {
                            int iLastIndexOf$default2 = zlf.lastIndexOf$default((CharSequence) strSubstring, ".", 0, false, 6, (Object) null);
                            if (strSubstring == null) {
                                throw new gug("null cannot be cast to non-null type java.lang.String");
                            }
                            strSubstring = strSubstring.substring(0, iLastIndexOf$default2);
                            t08.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        }
                        strMd5Encode = MD5Utils.INSTANCE.md5Encode(strSubstring);
                        GlideHelper glideHelper = GlideHelper.INSTANCE;
                        t08.checkExpressionValueIsNotNull(file, "file");
                        String absolutePath = file.getAbsolutePath();
                        t08.checkExpressionValueIsNotNull(absolutePath, "file.absolutePath");
                        String str4 = strMd5Encode + System.currentTimeMillis() + jo7.c + glideHelper.getImageTypeWithMime(absolutePath);
                        glideHelper.createFileByDeleteOldFile(str2 + str4);
                        GlideHelper.access$getTAG$p(glideHelper);
                        StringBuilder sb = new StringBuilder();
                        sb.append("save file : ");
                        sb.append(str2);
                        sb.append(str4);
                        if (!glideHelper.copyFile(file, str2, str4)) {
                            glideHelper.toastInScreenCenter(context, "保存失败");
                        } else {
                            glideHelper.saveImageToGallery(context, new File(str2, str4));
                            glideHelper.toastInScreenCenter(context, "成功保存到系统相册");
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        strMd5Encode = String.valueOf(System.currentTimeMillis()) + "";
                    }
                } catch (Exception e2) {
                    GlideHelper.access$getTAG$p(GlideHelper.INSTANCE);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("exception : ");
                    sb2.append(e2.getMessage());
                }
            }
        }).doOnError(new su2<Throwable>() { // from class: com.draggable.library.extension.glide.GlideHelper.downloadPicture.3
            @Override // defpackage.su2
            public final void accept(Throwable th) {
                GlideHelper.INSTANCE.toastInScreenCenter(context, "保存失败");
            }
        }).subscribe();
    }

    @dza
    public final String getImageTypeWithMime(@dza String str) {
        t08.checkParameterIsNotNull(str, "path");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        String str2 = options.outMimeType;
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        t08.checkExpressionValueIsNotNull(str2, "type");
        if (str2 == null) {
            throw new gug("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str2.substring(6);
        t08.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public final boolean imageIsInCache(@dza Context context, @dza String str) {
        t08.checkParameterIsNotNull(context, "context");
        t08.checkParameterIsNotNull(str, "url");
        if (str.length() == 0) {
            return false;
        }
        try {
            s74.e eVar = s74.open(new File(context.getCacheDir(), "image_manager_disk_cache"), 1, 1, o74.a.a).get(new h2e().getSafeKey(new yu6(str)));
            return eVar != null && eVar.getFile(0).exists();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void retrieveImageWhRadioFromMemoryCache(@dza Context context, @dza final String str, @dza final an6<? super Boolean, ? super Float, ? super Boolean, u1h> an6Var) {
        t08.checkParameterIsNotNull(context, "context");
        t08.checkParameterIsNotNull(str, "thumbnailImg");
        t08.checkParameterIsNotNull(an6Var, "retrieveCallBack");
        a.with(context).load(str).apply((cs0<?>) new RequestOptions().onlyRetrieveFromCache(true)).into(new kxe<Drawable>() { // from class: com.draggable.library.extension.glide.GlideHelper.retrieveImageWhRadioFromMemoryCache.1
            @Override // defpackage.gs0, defpackage.kxf
            public void onLoadFailed(@k1b Drawable drawable) {
                super.onLoadFailed(drawable);
                an6 an6Var2 = an6Var;
                Boolean bool = Boolean.FALSE;
                an6Var2.invoke(bool, Float.valueOf(-1.0f), bool);
            }

            @Override // defpackage.kxf
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, jog jogVar) {
                onResourceReady((Drawable) obj, (jog<? super Drawable>) jogVar);
            }

            public void onResourceReady(@dza Drawable drawable, @k1b jog<? super Drawable> jogVar) {
                t08.checkParameterIsNotNull(drawable, "resource");
                if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
                    an6 an6Var2 = an6Var;
                    Boolean bool = Boolean.FALSE;
                    an6Var2.invoke(bool, Float.valueOf(-1.0f), bool);
                } else {
                    GlideHelper.access$getTAG$p(GlideHelper.INSTANCE);
                    StringBuilder sb = new StringBuilder();
                    sb.append("从内存中检索到图片！！！！");
                    sb.append(str);
                    an6Var.invoke(Boolean.TRUE, Float.valueOf((drawable.getIntrinsicWidth() * 1.0f) / drawable.getIntrinsicHeight()), Boolean.valueOf(drawable instanceof GifDrawable));
                }
            }
        });
    }

    private final boolean createFileByDeleteOldFile(File file) {
        if (file == null) {
            return false;
        }
        if ((file.exists() && !file.delete()) || !createOrExistsDir(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}
