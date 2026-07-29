package com.eyevue.glassapp.utils.photo;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Environment;
import android.util.Base64;
import android.util.Log;
import com.eyevue.common.R;
import defpackage.j43;
import defpackage.pi5;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class ImageUtils {
    private static final String TAG = "ImageUtils";

    /* JADX WARN: Code duplicated, block: B:38:0x0039 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private static boolean copyFileFromResource(Context context, int resId, File targetFile) {
        try {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(resId);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(targetFile);
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i = inputStreamOpenRawResource.read(bArr);
                        if (i == -1) {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            inputStreamOpenRawResource.close();
                            return true;
                        }
                        fileOutputStream.write(bArr, 0, i);
                        if (inputStreamOpenRawResource != null) {
                            try {
                                inputStreamOpenRawResource.close();
                            } catch (Throwable th) {
                                th.addSuppressed(th);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                if (inputStreamOpenRawResource != null) {
                    inputStreamOpenRawResource.close();
                }
                throw th4;
            }
        } catch (IOException e) {
            Log.e(TAG, "Error copying file", e);
            return false;
        }
    }

    private static void copyFilesFromResources(Context context, int[] resIds, String prefix, String extension) {
        File mediaDirectory = FileUtils.getMediaDirectory(context);
        if (!mediaDirectory.exists()) {
            mediaDirectory.mkdirs();
        }
        for (int i : resIds) {
            String str = prefix + j43.m + i + extension;
            File file = new File(mediaDirectory, str);
            if (file.exists()) {
                StringBuilder sb = new StringBuilder();
                sb.append("Media file already exists: ");
                sb.append(str);
            } else if (copyFileFromResource(context, i, file)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Successfully copied: ");
                sb2.append(str);
            } else {
                Log.e(TAG, "Failed to copy: " + str);
            }
        }
    }

    public static void copyMediaFromAssetsToPrivateStorage(Context context) {
        copyFilesFromResources(context, new int[]{R.drawable.image1, R.drawable.image2, R.drawable.image3, R.drawable.image4, R.drawable.image5}, "images", pi5.c0);
    }

    public static String encodeImageToBase64(byte[] imageBytes) {
        if (imageBytes == null || imageBytes.length == 0) {
            return null;
        }
        return Base64.encodeToString(imageBytes, 2);
    }

    public static Bitmap getBitmapFromResource(Context context, int resId) {
        return BitmapFactory.decodeResource(context.getResources(), resId);
    }

    public static boolean saveBitmapToPrivateStorage(Context context, Bitmap bitmap, String fileName) {
        File mediaDirectory = FileUtils.getMediaDirectory(context);
        if (!mediaDirectory.exists()) {
            mediaDirectory.mkdirs();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(mediaDirectory, fileName));
            try {
                boolean zCompress = bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                fileOutputStream.close();
                return zCompress;
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            Log.e(TAG, "Error saving bitmap", e);
            return false;
        }
    }

    public static String saveByteToJpegFile(Context context, ByteArrayOutputStream byteArrayOutputStream, String fileName) {
        File mediaDirectory = FileUtils.getMediaDirectory(context);
        if (!mediaDirectory.exists()) {
            mediaDirectory.mkdirs();
        }
        File file = new File(mediaDirectory, fileName);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file, true);
            try {
                fileOutputStream.write(byteArrayOutputStream.toByteArray());
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return file.getAbsolutePath();
    }

    public static String saveImage(Context context, byte[] imageBytes, String fileName) {
        if (imageBytes == null) {
            return null;
        }
        File file = new File(context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), "/photo");
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, fileName);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                fileOutputStream.write(imageBytes);
                String absolutePath = file2.getAbsolutePath();
                fileOutputStream.close();
                return absolutePath;
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
