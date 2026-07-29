package com.mylhyl.circledialog;

import android.content.DialogInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.mylhyl.circledialog.params.AdParams;
import com.mylhyl.circledialog.params.ButtonParams;
import com.mylhyl.circledialog.params.CloseParams;
import com.mylhyl.circledialog.params.DialogParams;
import com.mylhyl.circledialog.params.InputParams;
import com.mylhyl.circledialog.params.ItemsParams;
import com.mylhyl.circledialog.params.LottieParams;
import com.mylhyl.circledialog.params.PopupParams;
import com.mylhyl.circledialog.params.ProgressParams;
import com.mylhyl.circledialog.params.SubTitleParams;
import com.mylhyl.circledialog.params.TextParams;
import com.mylhyl.circledialog.params.TitleParams;
import defpackage.bmb;
import defpackage.cmb;
import defpackage.elb;
import defpackage.flb;
import defpackage.glb;
import defpackage.hlb;
import defpackage.ilb;
import defpackage.jlb;
import defpackage.klb;
import defpackage.okb;
import defpackage.qi7;
import defpackage.qnb;
import defpackage.tmb;

/* JADX INFO: loaded from: classes5.dex */
public class CircleParams implements Parcelable {
    public static final Parcelable.Creator<CircleParams> CREATOR = new a();
    public DialogInterface.OnCancelListener C;
    public DialogInterface.OnShowListener F;
    public DialogParams H;
    public TitleParams L;
    public SubTitleParams M;
    public TextParams N;
    public ButtonParams Q;
    public ButtonParams X;
    public ItemsParams Y;
    public ProgressParams Z;
    public View.OnClickListener a;
    public View.OnClickListener b;
    public View.OnClickListener c;
    public bmb d;
    public qnb e;
    public tmb f;
    public LottieParams g1;
    public InputParams h1;
    public ButtonParams i1;
    public int j1;
    public View k1;
    public elb l1;
    public DialogInterface.OnDismissListener m;
    public ilb m1;
    public hlb n1;
    public klb o1;
    public jlb p1;
    public glb q1;
    public flb r1;
    public cmb s1;
    public PopupParams t1;
    public boolean u1;
    public CloseParams v1;
    public AdParams w1;
    public qi7 x1;
    public okb y1;

    public static class a implements Parcelable.Creator<CircleParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CircleParams createFromParcel(Parcel parcel) {
            return new CircleParams(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CircleParams[] newArray(int i) {
            return new CircleParams[i];
        }
    }

    public CircleParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.H, i);
        parcel.writeParcelable(this.L, i);
        parcel.writeParcelable(this.M, i);
        parcel.writeParcelable(this.N, i);
        parcel.writeParcelable(this.Q, i);
        parcel.writeParcelable(this.X, i);
        parcel.writeParcelable(this.Y, i);
        parcel.writeParcelable(this.Z, i);
        parcel.writeParcelable(this.g1, i);
        parcel.writeParcelable(this.h1, i);
        parcel.writeParcelable(this.i1, i);
        parcel.writeInt(this.j1);
        parcel.writeParcelable(this.t1, i);
        parcel.writeByte(this.u1 ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.v1, i);
        parcel.writeParcelable(this.w1, i);
    }

    public CircleParams(Parcel parcel) {
        this.a = (View.OnClickListener) parcel.readParcelable(View.OnClickListener.class.getClassLoader());
        this.b = (View.OnClickListener) parcel.readParcelable(View.OnClickListener.class.getClassLoader());
        this.c = (View.OnClickListener) parcel.readParcelable(View.OnClickListener.class.getClassLoader());
        this.d = (bmb) parcel.readParcelable(bmb.class.getClassLoader());
        this.e = (qnb) parcel.readParcelable(qnb.class.getClassLoader());
        this.f = (tmb) parcel.readParcelable(tmb.class.getClassLoader());
        this.m = (DialogInterface.OnDismissListener) parcel.readParcelable(DialogInterface.OnDismissListener.class.getClassLoader());
        this.C = (DialogInterface.OnCancelListener) parcel.readParcelable(DialogInterface.OnCancelListener.class.getClassLoader());
        this.F = (DialogInterface.OnShowListener) parcel.readParcelable(DialogInterface.OnShowListener.class.getClassLoader());
        this.H = (DialogParams) parcel.readParcelable(DialogParams.class.getClassLoader());
        this.L = (TitleParams) parcel.readParcelable(TitleParams.class.getClassLoader());
        this.M = (SubTitleParams) parcel.readParcelable(SubTitleParams.class.getClassLoader());
        this.N = (TextParams) parcel.readParcelable(TextParams.class.getClassLoader());
        this.Q = (ButtonParams) parcel.readParcelable(ButtonParams.class.getClassLoader());
        this.X = (ButtonParams) parcel.readParcelable(ButtonParams.class.getClassLoader());
        this.Y = (ItemsParams) parcel.readParcelable(ItemsParams.class.getClassLoader());
        this.Z = (ProgressParams) parcel.readParcelable(ProgressParams.class.getClassLoader());
        this.g1 = (LottieParams) parcel.readParcelable(LottieParams.class.getClassLoader());
        this.h1 = (InputParams) parcel.readParcelable(InputParams.class.getClassLoader());
        this.i1 = (ButtonParams) parcel.readParcelable(ButtonParams.class.getClassLoader());
        this.j1 = parcel.readInt();
        this.l1 = (elb) parcel.readParcelable(elb.class.getClassLoader());
        this.m1 = (ilb) parcel.readParcelable(ilb.class.getClassLoader());
        this.n1 = (hlb) parcel.readParcelable(hlb.class.getClassLoader());
        this.o1 = (klb) parcel.readParcelable(klb.class.getClassLoader());
        this.p1 = (jlb) parcel.readParcelable(jlb.class.getClassLoader());
        this.q1 = (glb) parcel.readParcelable(glb.class.getClassLoader());
        this.r1 = (flb) parcel.readParcelable(flb.class.getClassLoader());
        this.s1 = (cmb) parcel.readParcelable(cmb.class.getClassLoader());
        this.t1 = (PopupParams) parcel.readParcelable(PopupParams.class.getClassLoader());
        this.u1 = parcel.readByte() != 0;
        this.v1 = (CloseParams) parcel.readParcelable(CloseParams.class.getClassLoader());
        this.w1 = (AdParams) parcel.readParcelable(AdParams.class.getClassLoader());
        this.x1 = (qi7) parcel.readParcelable(qi7.class.getClassLoader());
        this.y1 = (okb) parcel.readParcelable(okb.class.getClassLoader());
    }
}
