package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class ka3 extends la0<Cursor> {
    public final oz8<Cursor>.a a;
    public Uri b;
    public String[] c;
    public String d;
    public String[] e;
    public String f;
    public Cursor g;
    public wo1 h;

    public ka3(@kya Context context) {
        super(context);
        this.a = new oz8.a();
    }

    @Override // defpackage.la0
    public void cancelLoadInBackground() {
        super.cancelLoadInBackground();
        synchronized (this) {
            try {
                wo1 wo1Var = this.h;
                if (wo1Var != null) {
                    wo1Var.cancel();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.la0, defpackage.oz8
    @Deprecated
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.b);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.c));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.d);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.e));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println(this.f);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.g);
        printWriter.print(str);
        printWriter.print("mContentChanged=");
        printWriter.println(this.mContentChanged);
    }

    @l1b
    public String[] getProjection() {
        return this.c;
    }

    @l1b
    public String getSelection() {
        return this.d;
    }

    @l1b
    public String[] getSelectionArgs() {
        return this.e;
    }

    @l1b
    public String getSortOrder() {
        return this.f;
    }

    @kya
    public Uri getUri() {
        return this.b;
    }

    @Override // defpackage.oz8
    public void onReset() {
        super.onReset();
        onStopLoading();
        Cursor cursor = this.g;
        if (cursor != null && !cursor.isClosed()) {
            this.g.close();
        }
        this.g = null;
    }

    @Override // defpackage.oz8
    public void onStartLoading() {
        Cursor cursor = this.g;
        if (cursor != null) {
            deliverResult(cursor);
        }
        if (takeContentChanged() || this.g == null) {
            forceLoad();
        }
    }

    @Override // defpackage.oz8
    public void onStopLoading() {
        cancelLoad();
    }

    public void setProjection(@l1b String[] strArr) {
        this.c = strArr;
    }

    public void setSelection(@l1b String str) {
        this.d = str;
    }

    public void setSelectionArgs(@l1b String[] strArr) {
        this.e = strArr;
    }

    public void setSortOrder(@l1b String str) {
        this.f = str;
    }

    public void setUri(@kya Uri uri) {
        this.b = uri;
    }

    @Override // defpackage.oz8
    public void deliverResult(Cursor cursor) {
        if (isReset()) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        Cursor cursor2 = this.g;
        this.g = cursor;
        if (isStarted()) {
            super.deliverResult(cursor);
        }
        if (cursor2 == null || cursor2 == cursor || cursor2.isClosed()) {
            return;
        }
        cursor2.close();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.la0
    public Cursor loadInBackground() {
        synchronized (this) {
            if (isLoadInBackgroundCanceled()) {
                throw new dpb();
            }
            this.h = new wo1();
        }
        try {
            Cursor cursorQuery = qw2.query(getContext().getContentResolver(), this.b, this.c, this.d, this.e, this.f, this.h);
            if (cursorQuery != null) {
                try {
                    cursorQuery.getCount();
                    cursorQuery.registerContentObserver(this.a);
                } catch (RuntimeException e) {
                    cursorQuery.close();
                    throw e;
                }
            }
            synchronized (this) {
                this.h = null;
            }
            return cursorQuery;
        } catch (Throwable th) {
            synchronized (this) {
                this.h = null;
                throw th;
            }
        }
    }

    @Override // defpackage.la0
    public void onCanceled(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }

    public ka3(@kya Context context, @kya Uri uri, @l1b String[] strArr, @l1b String str, @l1b String[] strArr2, @l1b String str2) {
        super(context);
        this.a = new oz8.a();
        this.b = uri;
        this.c = strArr;
        this.d = str;
        this.e = strArr2;
        this.f = str2;
    }
}
