package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
@smd(29)
public final class x1d<DataT> implements jga<Uri, DataT> {
    public final Context a;
    public final jga<File, DataT> b;
    public final jga<Uri, DataT> c;
    public final Class<DataT> d;

    public static abstract class a<DataT> implements kga<Uri, DataT> {
        public final Context a;
        public final Class<DataT> b;

        public a(Context context, Class<DataT> cls) {
            this.a = context;
            this.b = cls;
        }

        @Override // defpackage.kga
        @kya
        public final jga<Uri, DataT> build(@kya dma dmaVar) {
            return new x1d(this.a, dmaVar.build(File.class, this.b), dmaVar.build(Uri.class, this.b), this.b);
        }

        @Override // defpackage.kga
        public final void teardown() {
        }
    }

    @smd(29)
    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    @smd(29)
    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    public static final class d<DataT> implements lf3<DataT> {
        public static final String[] L = {"_data"};
        public final Class<DataT> C;
        public volatile boolean F;

        @l1b
        public volatile lf3<DataT> H;
        public final Context a;
        public final jga<File, DataT> b;
        public final jga<Uri, DataT> c;
        public final Uri d;
        public final int e;
        public final int f;
        public final oqb m;

        public d(Context context, jga<File, DataT> jgaVar, jga<Uri, DataT> jgaVar2, Uri uri, int i, int i2, oqb oqbVar, Class<DataT> cls) {
            this.a = context.getApplicationContext();
            this.b = jgaVar;
            this.c = jgaVar2;
            this.d = uri;
            this.e = i;
            this.f = i2;
            this.m = oqbVar;
            this.C = cls;
        }

        @l1b
        private jga.a<DataT> buildDelegateData() throws FileNotFoundException {
            if (Environment.isExternalStorageLegacy()) {
                return this.b.buildLoadData(queryForFilePath(this.d), this.e, this.f, this.m);
            }
            return this.c.buildLoadData(isAccessMediaLocationGranted() ? MediaStore.setRequireOriginal(this.d) : this.d, this.e, this.f, this.m);
        }

        @l1b
        private lf3<DataT> buildDelegateFetcher() throws FileNotFoundException {
            jga.a<DataT> aVarBuildDelegateData = buildDelegateData();
            if (aVarBuildDelegateData != null) {
                return aVarBuildDelegateData.c;
            }
            return null;
        }

        private boolean isAccessMediaLocationGranted() {
            return this.a.checkSelfPermission(y6c.z) == 0;
        }

        @kya
        private File queryForFilePath(Uri uri) throws FileNotFoundException {
            Cursor cursor = null;
            try {
                Cursor cursorQuery = this.a.getContentResolver().query(uri, L, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    File file = new File(string);
                    cursorQuery.close();
                    return file;
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        }

        @Override // defpackage.lf3
        public void cancel() {
            this.F = true;
            lf3<DataT> lf3Var = this.H;
            if (lf3Var != null) {
                lf3Var.cancel();
            }
        }

        @Override // defpackage.lf3
        public void cleanup() {
            lf3<DataT> lf3Var = this.H;
            if (lf3Var != null) {
                lf3Var.cleanup();
            }
        }

        @Override // defpackage.lf3
        @kya
        public Class<DataT> getDataClass() {
            return this.C;
        }

        @Override // defpackage.lf3
        @kya
        public ig3 getDataSource() {
            return ig3.LOCAL;
        }

        @Override // defpackage.lf3
        public void loadData(@kya Priority priority, @kya lf3.a<? super DataT> aVar) {
            try {
                lf3<DataT> lf3VarBuildDelegateFetcher = buildDelegateFetcher();
                if (lf3VarBuildDelegateFetcher == null) {
                    aVar.onLoadFailed(new IllegalArgumentException("Failed to build fetcher for: " + this.d));
                    return;
                }
                this.H = lf3VarBuildDelegateFetcher;
                if (this.F) {
                    cancel();
                } else {
                    lf3VarBuildDelegateFetcher.loadData(priority, aVar);
                }
            } catch (FileNotFoundException e) {
                aVar.onLoadFailed(e);
            }
        }
    }

    public x1d(Context context, jga<File, DataT> jgaVar, jga<Uri, DataT> jgaVar2, Class<DataT> cls) {
        this.a = context.getApplicationContext();
        this.b = jgaVar;
        this.c = jgaVar2;
        this.d = cls;
    }

    @Override // defpackage.jga
    public jga.a<DataT> buildLoadData(@kya Uri uri, int i, int i2, @kya oqb oqbVar) {
        return new jga.a<>(new h3b(uri), new d(this.a, this.b, this.c, uri, i, i2, oqbVar, this.d));
    }

    @Override // defpackage.jga
    public boolean handles(@kya Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && r9a.isMediaStoreUri(uri);
    }
}
