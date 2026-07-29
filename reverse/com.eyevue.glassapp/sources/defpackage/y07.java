package defpackage;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.eyevue.common.bean.GuideVideoBean;
import com.eyevue.glassapp.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class y07 extends RecyclerView.Adapter<a> {
    public final q07 c;
    public final List<GuideVideoBean> a = new ArrayList();
    public final List<a> b = new ArrayList();
    public int d = -1;

    public class a extends RecyclerView.ViewHolder {
        public GuideVideoBean C;
        public String F;
        public String H;
        public boolean L;
        public final FrameLayout a;
        public final VideoView b;
        public final TextView c;
        public final TextView d;
        public final TextView e;
        public final TextView f;
        public final ImageView m;

        public a(View itemView) {
            super(itemView);
            this.F = "";
            this.H = "";
            this.a = (FrameLayout) itemView.findViewById(R.id.video_container);
            this.b = (VideoView) itemView.findViewById(R.id.video_view);
            TextView textView = (TextView) itemView.findViewById(R.id.video_start);
            this.c = textView;
            this.d = (TextView) itemView.findViewById(R.id.tv_guide_title);
            this.e = (TextView) itemView.findViewById(R.id.tv_guide_tip);
            this.f = (TextView) itemView.findViewById(R.id.tv_guide_tips);
            this.m = (ImageView) itemView.findViewById(R.id.iv_placeholder);
            textView.setOnClickListener(new View.OnClickListener() { // from class: u07
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$new$0(view);
                }
            });
        }

        private void applyCenterCropLayout(final int videoWidth, final int videoHeight) {
            if (videoWidth <= 0 || videoHeight <= 0) {
                resetVideoLayout();
            } else {
                this.a.post(new Runnable() { // from class: t07
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$applyCenterCropLayout$4(videoWidth, videoHeight);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$applyCenterCropLayout$4(int i, int i2) {
            int width = this.a.getWidth();
            int height = this.a.getHeight();
            if (width <= 0 || height <= 0) {
                resetVideoLayout();
                return;
            }
            float f = i;
            float f2 = i2;
            float fMax = Math.max(width / f, height / f2);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(Math.round(f * fMax), Math.round(f2 * fMax));
            layoutParams.gravity = 17;
            this.b.setLayoutParams(layoutParams);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(View view) {
            j();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$play$1(MediaPlayer mediaPlayer) {
            this.L = true;
            mediaPlayer.setVideoScalingMode(2);
            applyCenterCropLayout(mediaPlayer.getVideoWidth(), mediaPlayer.getVideoHeight());
            this.c.setVisibility(8);
            this.b.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$play$2(MediaPlayer mediaPlayer) {
            this.c.setVisibility(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean lambda$play$3(MediaPlayer mediaPlayer, int i, int i2) {
            this.L = false;
            this.H = "";
            this.c.setVisibility(0);
            ToastUtils.showShort("视频播放失败");
            return true;
        }

        private void resetVideoLayout() {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            this.b.setLayoutParams(layoutParams);
        }

        public void f(GuideVideoBean bean) {
            i();
            this.C = bean;
            resetVideoLayout();
            this.d.setText(bean.getTile());
            this.d.setVisibility(TextUtils.isEmpty(bean.getTile()) ? 8 : 0);
            this.e.setText(bean.getRemark());
            this.e.setVisibility(TextUtils.isEmpty(bean.getRemark()) ? 8 : 0);
            this.f.setText(bean.getTips());
            this.f.setVisibility(TextUtils.isEmpty(bean.getTips()) ? 4 : 0);
            this.F = bean.getVideoUrl();
            y07.this.c.prepareVideo(bean);
            if (TextUtils.isEmpty(this.F)) {
                this.b.setVisibility(8);
                this.m.setVisibility(0);
                this.c.setVisibility(8);
            } else {
                this.b.setVisibility(0);
                this.m.setVisibility(8);
                this.c.setVisibility(8);
            }
        }

        public void g() {
            if (this.b.isPlaying()) {
                this.b.pause();
            }
        }

        public void h() {
            Uri playableUri;
            if (this.C == null || TextUtils.isEmpty(this.F) || (playableUri = y07.this.c.getPlayableUri(this.C)) == null) {
                return;
            }
            String string = playableUri.toString();
            if (TextUtils.equals(this.H, string)) {
                if (!this.L || this.b.isPlaying()) {
                    return;
                }
                this.c.setVisibility(8);
                this.b.start();
                return;
            }
            this.L = false;
            this.H = string;
            this.b.setVideoURI(playableUri);
            this.b.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: v07
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer) {
                    this.a.lambda$play$1(mediaPlayer);
                }
            });
            this.b.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: w07
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer) {
                    this.a.lambda$play$2(mediaPlayer);
                }
            });
            this.b.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: x07
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                    return this.a.lambda$play$3(mediaPlayer, i, i2);
                }
            });
        }

        public void i() {
            this.L = false;
            this.H = "";
            this.c.setVisibility(8);
            resetVideoLayout();
            this.b.setOnPreparedListener(null);
            this.b.setOnCompletionListener(null);
            this.b.setOnErrorListener(null);
            try {
                this.b.stopPlayback();
            } catch (Exception unused) {
            }
        }

        public void j() {
            if (TextUtils.isEmpty(this.F)) {
                return;
            }
            if (!this.L) {
                this.H = "";
                h();
            } else {
                this.c.setVisibility(8);
                this.b.seekTo(0);
                this.b.start();
            }
        }
    }

    public y07(Context context) {
        this.c = new q07(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.a.size();
    }

    public void pauseAll() {
        Iterator<a> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().g();
        }
    }

    public void setCurrentPlayPosition(int position) {
        this.d = position;
        for (a aVar : this.b) {
            if (aVar.getBindingAdapterPosition() == position) {
                aVar.h();
            } else {
                aVar.g();
            }
        }
    }

    public void submitList(List<GuideVideoBean> list) {
        pauseAll();
        this.a.clear();
        this.a.addAll(list);
        this.c.prefetchVideos(this.a);
        this.d = this.a.isEmpty() ? -1 : 0;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya a holder, int position) {
        holder.f(this.a.get(position));
        if (position == this.d) {
            holder.h();
        } else {
            holder.g();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public a onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        return new a(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_eyevue_guide_page, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@kya a holder) {
        super.onViewAttachedToWindow(holder);
        if (!this.b.contains(holder)) {
            this.b.add(holder);
        }
        if (holder.getBindingAdapterPosition() == this.d) {
            holder.h();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(@kya a holder) {
        holder.g();
        this.b.remove(holder);
        super.onViewDetachedFromWindow(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(@kya a holder) {
        holder.i();
        this.b.remove(holder);
        super.onViewRecycled(holder);
    }
}
