package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public abstract class qnd extends s93 {
    public int M;
    public int N;
    public LayoutInflater Q;

    @Deprecated
    public qnd(Context context, int i, Cursor cursor) {
        super(context, cursor);
        this.N = i;
        this.M = i;
        this.Q = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // defpackage.s93
    public View newDropDownView(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.Q.inflate(this.N, viewGroup, false);
    }

    @Override // defpackage.s93
    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.Q.inflate(this.M, viewGroup, false);
    }

    public void setDropDownViewResource(int i) {
        this.N = i;
    }

    public void setViewResource(int i) {
        this.M = i;
    }

    @Deprecated
    public qnd(Context context, int i, Cursor cursor, boolean z) {
        super(context, cursor, z);
        this.N = i;
        this.M = i;
        this.Q = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    public qnd(Context context, int i, Cursor cursor, int i2) {
        super(context, cursor, i2);
        this.N = i;
        this.M = i;
        this.Q = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
