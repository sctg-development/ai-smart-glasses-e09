package defpackage;

import android.widget.SeekBar;

/* JADX INFO: loaded from: classes3.dex */
@w18({@v18(attribute = "android:progress", type = SeekBar.class)})
@fpd({fpd.a.LIBRARY})
public class kbe {

    public class a implements SeekBar.OnSeekBarChangeListener {
        public final /* synthetic */ b a;
        public final /* synthetic */ u18 b;
        public final /* synthetic */ c c;
        public final /* synthetic */ d d;

        public a(b bVar, u18 u18Var, c cVar, d dVar) {
            this.a = bVar;
            this.b = u18Var;
            this.c = cVar;
            this.d = dVar;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            b bVar = this.a;
            if (bVar != null) {
                bVar.onProgressChanged(seekBar, i, z);
            }
            u18 u18Var = this.b;
            if (u18Var != null) {
                u18Var.onChange();
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            c cVar = this.c;
            if (cVar != null) {
                cVar.onStartTrackingTouch(seekBar);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            d dVar = this.d;
            if (dVar != null) {
                dVar.onStopTrackingTouch(seekBar);
            }
        }
    }

    public interface b {
        void onProgressChanged(SeekBar seekBar, int i, boolean z);
    }

    public interface c {
        void onStartTrackingTouch(SeekBar seekBar);
    }

    public interface d {
        void onStopTrackingTouch(SeekBar seekBar);
    }

    @l01(requireAll = false, value = {"android:onStartTrackingTouch", "android:onStopTrackingTouch", "android:onProgressChanged", "android:progressAttrChanged"})
    public static void setOnSeekBarChangeListener(SeekBar seekBar, c cVar, d dVar, b bVar, u18 u18Var) {
        if (cVar == null && dVar == null && bVar == null && u18Var == null) {
            seekBar.setOnSeekBarChangeListener(null);
        } else {
            seekBar.setOnSeekBarChangeListener(new a(bVar, u18Var, cVar, dVar));
        }
    }

    @l01({"android:progress"})
    public static void setProgress(SeekBar seekBar, int i) {
        if (i != seekBar.getProgress()) {
            seekBar.setProgress(i);
        }
    }
}
