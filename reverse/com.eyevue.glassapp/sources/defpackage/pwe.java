package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public class pwe extends qnd {

    @fpd({fpd.a.LIBRARY_GROUP})
    public int[] X;

    @fpd({fpd.a.LIBRARY_GROUP})
    public int[] Y;
    public int Z;
    public a g1;
    public b h1;
    public String[] i1;

    public interface a {
        CharSequence convertToString(Cursor cursor);
    }

    public interface b {
        boolean setViewValue(View view, Cursor cursor, int i);
    }

    @Deprecated
    public pwe(Context context, int i, Cursor cursor, String[] strArr, int[] iArr) {
        super(context, i, cursor);
        this.Z = -1;
        this.Y = iArr;
        this.i1 = strArr;
        findColumns(cursor, strArr);
    }

    private void findColumns(Cursor cursor, String[] strArr) {
        if (cursor == null) {
            this.X = null;
            return;
        }
        int length = strArr.length;
        int[] iArr = this.X;
        if (iArr == null || iArr.length != length) {
            this.X = new int[length];
        }
        for (int i = 0; i < length; i++) {
            this.X[i] = cursor.getColumnIndexOrThrow(strArr[i]);
        }
    }

    @Override // defpackage.s93
    public void bindView(View view, Context context, Cursor cursor) {
        b bVar = this.h1;
        int[] iArr = this.Y;
        int length = iArr.length;
        int[] iArr2 = this.X;
        for (int i = 0; i < length; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                if (bVar != null ? bVar.setViewValue(viewFindViewById, cursor, iArr2[i]) : false) {
                    continue;
                } else {
                    String string = cursor.getString(iArr2[i]);
                    if (string == null) {
                        string = "";
                    }
                    if (viewFindViewById instanceof TextView) {
                        setViewText((TextView) viewFindViewById, string);
                    } else {
                        if (!(viewFindViewById instanceof ImageView)) {
                            throw new IllegalStateException(viewFindViewById.getClass().getName() + " is not a  view that can be bounds by this SimpleCursorAdapter");
                        }
                        setViewImage((ImageView) viewFindViewById, string);
                    }
                }
            }
        }
    }

    public void changeCursorAndColumns(Cursor cursor, String[] strArr, int[] iArr) {
        this.i1 = strArr;
        this.Y = iArr;
        findColumns(cursor, strArr);
        super.changeCursor(cursor);
    }

    @Override // defpackage.s93, ia3.a
    public CharSequence convertToString(Cursor cursor) {
        a aVar = this.g1;
        if (aVar != null) {
            return aVar.convertToString(cursor);
        }
        int i = this.Z;
        return i > -1 ? cursor.getString(i) : super.convertToString(cursor);
    }

    public a getCursorToStringConverter() {
        return this.g1;
    }

    public int getStringConversionColumn() {
        return this.Z;
    }

    public b getViewBinder() {
        return this.h1;
    }

    public void setCursorToStringConverter(a aVar) {
        this.g1 = aVar;
    }

    public void setStringConversionColumn(int i) {
        this.Z = i;
    }

    public void setViewBinder(b bVar) {
        this.h1 = bVar;
    }

    public void setViewImage(ImageView imageView, String str) {
        try {
            imageView.setImageResource(Integer.parseInt(str));
        } catch (NumberFormatException unused) {
            imageView.setImageURI(Uri.parse(str));
        }
    }

    public void setViewText(TextView textView, String str) {
        textView.setText(str);
    }

    @Override // defpackage.s93
    public Cursor swapCursor(Cursor cursor) {
        findColumns(cursor, this.i1);
        return super.swapCursor(cursor);
    }

    public pwe(Context context, int i, Cursor cursor, String[] strArr, int[] iArr, int i2) {
        super(context, i, cursor, i2);
        this.Z = -1;
        this.Y = iArr;
        this.i1 = strArr;
        findColumns(cursor, strArr);
    }
}
