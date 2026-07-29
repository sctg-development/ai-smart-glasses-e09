package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.q;
import androidx.recyclerview.widget.RecyclerView;
import com.arthenica.ffmpegkit.FFmpegKit;
import com.arthenica.ffmpegkit.ReturnCode;
import com.bumptech.glide.request.RequestOptions;
import com.eyevue.common.bean.PhotoBean;
import com.eyevue.common.bean.PhotoLibraryItem;
import com.eyevue.common.widget.CircleProgressView;
import com.eyevue.common.widget.SimplePercentageView;
import com.eyevue.glassapp.R;
import com.eyevue.glassapp.utils.PhotoUtils;
import com.eyevue.glassapp.utils.photo.FileUtils;
import com.eyevue.glassapp.utils.photo.VideoDurationLoader;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
public class fcc extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final int n = 0;
    public static final int o = 1;
    public static final ExecutorService p = Executors.newSingleThreadExecutor();
    public static final Set<String> q = ConcurrentHashMap.newKeySet();
    public Context b;
    public iec c;
    public q<ArrayList<Uri>> d;
    public q<Set<Uri>> e;
    public q<Boolean> f;
    public lcc k;
    public Set<Uri> g = new HashSet();
    public Set<Date> h = new HashSet();
    public boolean i = false;
    public ArrayList<PhotoLibraryItem> j = new ArrayList<>();
    public HashMap<String, Float> l = new HashMap<>();
    public HashMap<String, Integer> m = new HashMap<>();
    public final VideoDurationLoader a = new VideoDurationLoader();

    public class a implements xgb<ArrayList<Uri>> {
        public a() {
        }

        @Override // defpackage.xgb
        public void onChanged(ArrayList<Uri> uris) {
            fcc.this.j.clear();
            if (uris != null) {
                fcc.this.addData(uris);
            }
            fcc.this.notifyDataSetChanged();
        }
    }

    public class b implements xgb<Set<Uri>> {
        public b() {
        }

        @Override // defpackage.xgb
        public void onChanged(Set<Uri> uri) {
            fcc.this.g.clear();
            if (uri != null) {
                fcc.this.g.addAll(uri);
            }
            fcc.this.notifyDataSetChanged();
        }
    }

    public class c implements xgb<Boolean> {
        public c() {
        }

        @Override // defpackage.xgb
        public void onChanged(Boolean editMode) {
            fcc.this.i = editMode.booleanValue();
            fcc.this.notifyDataSetChanged();
        }
    }

    public class d implements View.OnClickListener {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ Date b;

        public d(final boolean val$isSelected, final Date val$date) {
            this.a = val$isSelected;
            this.b = val$date;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (fcc.this.i) {
                if (this.a) {
                    for (PhotoLibraryItem photoLibraryItem : fcc.this.j) {
                        if (photoLibraryItem instanceof PhotoLibraryItem.Photo) {
                            PhotoBean photo = ((PhotoLibraryItem.Photo) photoLibraryItem).getPhoto();
                            if (PhotoUtils.isSameDay(photo.getDate(), this.b)) {
                                fcc.this.c.toggleSelection(photo.getUri(), false);
                            }
                        }
                    }
                    fcc.this.h.remove(this.b);
                } else {
                    for (PhotoLibraryItem photoLibraryItem2 : fcc.this.j) {
                        if (photoLibraryItem2 instanceof PhotoLibraryItem.Photo) {
                            PhotoBean photo2 = ((PhotoLibraryItem.Photo) photoLibraryItem2).getPhoto();
                            if (PhotoUtils.isSameDay(photo2.getDate(), this.b)) {
                                fcc.this.c.toggleSelection(photo2.getUri(), true);
                            }
                        }
                    }
                    fcc.this.h.add(this.b);
                }
                fcc.this.notifyDataSetChanged();
            }
        }
    }

    public class e implements xld<Drawable> {
        public final /* synthetic */ ImageView a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public e(final ImageView val$imageView, final String val$videoTag, final String val$path) {
            this.a = val$imageView;
            this.b = val$videoTag;
            this.c = val$path;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onLoadFailed$0(String str, String str2, ImageView imageView) {
            fcc.this.loadVideoPreviewByFfmpeg(str, str2, imageView);
        }

        @Override // defpackage.xld
        public boolean onLoadFailed(ou6 e, Object model, kxf<Drawable> target, boolean isFirstResource) {
            Object tag = this.a.getTag(R.id.imageView);
            if (tag != null && this.b.equals(tag.toString())) {
                ExecutorService executorService = fcc.p;
                final String str = this.c;
                final String str2 = this.b;
                final ImageView imageView = this.a;
                executorService.execute(new Runnable() { // from class: gcc
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onLoadFailed$0(str, str2, imageView);
                    }
                });
            }
            return true;
        }

        @Override // defpackage.xld
        public boolean onResourceReady(Drawable resource, Object model, kxf<Drawable> target, ig3 dataSource, boolean isFirstResource) {
            return false;
        }
    }

    public class f extends RecyclerView.ViewHolder {
        public TextView a;
        public ImageView b;
        public SimpleDateFormat c;

        public f(View itemView) {
            super(itemView);
            this.c = new SimpleDateFormat("yyyy/M/d", Locale.getDefault());
            this.a = (TextView) itemView.findViewById(R.id.tvDate);
            this.b = (ImageView) itemView.findViewById(R.id.selectionIndicator);
        }

        public void bind(Date date, boolean isSelected) {
            this.a.setText(this.c.format(date));
            this.b.setVisibility(fcc.this.i ? 0 : 8);
            this.b.setSelected(isSelected);
        }
    }

    public class g extends RecyclerView.ViewHolder {
        public ImageView C;
        public ConstraintLayout F;
        public SimplePercentageView H;
        public TextView L;
        public ImageView a;
        public ImageView b;
        public ImageView c;
        public RelativeLayout d;
        public TextView e;
        public CircleProgressView f;
        public ImageView m;

        public class a implements VideoDurationLoader.DurationCallback {
            public a() {
            }

            @Override // com.eyevue.glassapp.utils.photo.VideoDurationLoader.DurationCallback
            public void onDurationLoaded(long duration) {
                if (duration <= 0) {
                    g.this.e.setVisibility(8);
                } else {
                    g.this.e.setVisibility(0);
                    g.this.e.setText(FileUtils.formatDuration(duration));
                }
            }
        }

        public class b implements VideoDurationLoader.DurationCallback {
            public b() {
            }

            @Override // com.eyevue.glassapp.utils.photo.VideoDurationLoader.DurationCallback
            public void onDurationLoaded(long duration) {
                if (duration <= 0) {
                    g.this.e.setVisibility(8);
                } else {
                    g.this.e.setVisibility(0);
                    g.this.e.setText(FileUtils.formatDuration(duration));
                }
            }
        }

        public g(View itemView) {
            super(itemView);
            this.a = (ImageView) itemView.findViewById(R.id.imageView);
            this.b = (ImageView) itemView.findViewById(R.id.selectionIndicator);
            this.c = (ImageView) itemView.findViewById(R.id.videoIndicator);
            this.d = (RelativeLayout) itemView.findViewById(R.id.videoLayout);
            this.e = (TextView) itemView.findViewById(R.id.tv_video_duration);
            this.f = (CircleProgressView) itemView.findViewById(R.id.progress);
            this.m = (ImageView) itemView.findViewById(R.id.iv_thumbnail_bg);
            this.C = (ImageView) itemView.findViewById(R.id.iv_thumbnail_state);
            this.F = (ConstraintLayout) itemView.findViewById(R.id.cl_filter);
            this.H = (SimplePercentageView) itemView.findViewById(R.id.v_percent);
            this.L = (TextView) itemView.findViewById(R.id.tv_percent);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void updateDownloadProgress(Uri uri) {
            if (uri.getLastPathSegment().length() <= 10) {
                return;
            }
            if (!uri.getPath().toLowerCase().contains("thumbnail") || fcc.this.m.containsKey(uri.getLastPathSegment().substring(9))) {
                this.m.setVisibility(8);
                this.C.setVisibility(8);
            } else {
                this.m.setVisibility(0);
                this.C.setVisibility(0);
            }
            if (!fcc.this.m.containsKey(uri.getLastPathSegment().substring(9))) {
                this.f.setVisibility(8);
                return;
            }
            int iIntValue = ((Integer) fcc.this.m.get(uri.getLastPathSegment().substring(9))).intValue();
            if (iIntValue >= 100 || iIntValue < 0) {
                this.f.setVisibility(8);
                this.m.setVisibility(8);
            } else {
                this.f.setVisibility(0);
                this.m.setVisibility(0);
            }
            this.f.setCurrent(iIntValue);
        }

        public void bind(Uri uri, boolean isSelected, boolean isEditMode, int position) {
            this.a.setTag(R.id.imageView, null);
            if (FileUtils.isVideoFile(uri.getPath())) {
                this.d.setVisibility(0);
                fcc.this.a.loadDuration(uri.getPath(), new a());
                fcc.this.loadVideoPreview(uri, this.a);
            } else if (FileUtils.isAudioFile(uri.getPath())) {
                this.d.setVisibility(0);
                fcc.this.a.loadDuration(uri.getPath(), new b());
                com.bumptech.glide.a.with(fcc.this.b).load(Integer.valueOf(com.eyevue.common.R.drawable.ic_default_audio)).centerCrop().into(this.a);
            } else {
                this.d.setVisibility(8);
                com.bumptech.glide.a.with(fcc.this.b).load(uri).diskCacheStrategy(q74.e).signature(new h3b(Long.valueOf(new File(uri.getPath()).lastModified()))).override(500, 500).centerCrop().into(this.a);
            }
            this.b.setVisibility(isEditMode ? 0 : 8);
            this.b.setSelected(isSelected);
            updateDownloadProgress(uri);
            updateProgress(uri);
        }

        public void updateProgress(Uri uri) {
            if (!fcc.this.l.containsKey(uri.toString())) {
                this.H.setVisibility(8);
                this.F.setVisibility(8);
                return;
            }
            float fFloatValue = ((Float) fcc.this.l.get(uri.toString())).floatValue();
            if (fFloatValue >= 99.0f) {
                this.H.setBackgroundResource(com.eyevue.common.R.drawable.shape_99000000_corner_12);
            } else {
                this.H.setBackgroundResource(com.eyevue.common.R.drawable.shape_99000000_corner_bottom_12);
            }
            this.H.setHeightPercentage(fFloatValue / 100.0f);
            int iFloor = (int) Math.floor(fFloatValue);
            this.L.setText(iFloor + bj7.a);
            this.H.setVisibility(0);
            this.F.setVisibility(0);
        }
    }

    public fcc(Context context, iec photoViewModel, lcc listener) {
        this.b = context;
        this.c = photoViewModel;
        this.k = listener;
        this.d = photoViewModel.getMediaUrisLiveData();
        this.e = photoViewModel.getSelectedUrisLiveData();
        this.f = photoViewModel.getEditModeLiveData();
        if (this.d.getValue() != null) {
            addData(this.d.getValue());
        }
        observeDataChanges();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(ArrayList<Uri> uris) {
        ArrayList<PhotoBean> arrayList = new ArrayList();
        if (uris != null) {
            Iterator<Uri> it = uris.iterator();
            while (it.hasNext()) {
                File file = new File(it.next().getPath());
                Date dateFromFileName = PhotoUtils.parseDateFromFileName(file.getName());
                if (dateFromFileName == null) {
                    com.blankj.utilcode.util.f.e("lttttt", "解析的日期为空::" + file.getName());
                    dateFromFileName = new Date(file.lastModified());
                }
                arrayList.add(new PhotoBean("ID" + file.getName(), Uri.fromFile(file), file.getName(), dateFromFileName));
            }
        }
        arrayList.sort(new Comparator() { // from class: acc
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return fcc.lambda$addData$0((PhotoBean) obj, (PhotoBean) obj2);
            }
        });
        HashMap map = new HashMap();
        for (PhotoBean photoBean : arrayList) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(photoBean.getDate());
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            ((List) map.computeIfAbsent(calendar.getTime(), new Function() { // from class: bcc
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return fcc.lambda$addData$1((Date) obj);
                }
            })).add(photoBean);
        }
        final ArrayList arrayList2 = new ArrayList();
        map.entrySet().stream().sorted(new Comparator() { // from class: ccc
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return fcc.lambda$addData$2((Map.Entry) obj, (Map.Entry) obj2);
            }
        }).forEach(new Consumer() { // from class: dcc
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                fcc.lambda$addData$3(arrayList2, (Map.Entry) obj);
            }
        });
        this.j.addAll(arrayList2);
    }

    private void checkSelectData(Date date) {
        HashSet hashSet = new HashSet();
        for (PhotoLibraryItem photoLibraryItem : this.j) {
            if (photoLibraryItem instanceof PhotoLibraryItem.Photo) {
                PhotoBean photo = ((PhotoLibraryItem.Photo) photoLibraryItem).getPhoto();
                if (PhotoUtils.isSameDay(photo.getDate(), date)) {
                    hashSet.add(photo.getUri());
                }
            }
        }
        if (this.g.containsAll(hashSet)) {
            this.h.add(date);
        } else {
            this.h.remove(date);
        }
    }

    private boolean createFfmpegThumbnail(String path, File thumbnailFile) {
        String strQuoteFfmpegPath = quoteFfmpegPath(path);
        String strQuoteFfmpegPath2 = quoteFfmpegPath(thumbnailFile.getAbsolutePath());
        Locale locale = Locale.US;
        String[] strArr = {String.format(locale, "-y -i %s -frames:v 1 -q:v 2 %s", strQuoteFfmpegPath, strQuoteFfmpegPath2), String.format(locale, "-y -ss 0.001 -i %s -frames:v 1 -q:v 2 %s", strQuoteFfmpegPath, strQuoteFfmpegPath2), String.format(locale, "-y -i %s -ss 0.001 -frames:v 1 -q:v 2 %s", strQuoteFfmpegPath, strQuoteFfmpegPath2)};
        for (int i = 0; i < 3; i++) {
            if (ReturnCode.isSuccess(FFmpegKit.execute(strArr[i]).getReturnCode()) && thumbnailFile.exists() && thumbnailFile.length() > 0) {
                return true;
            }
            if (thumbnailFile.exists() && thumbnailFile.length() == 0 && !thumbnailFile.delete()) {
                Log.e("PhotoAdapter", "Delete empty thumbnail failed: " + thumbnailFile.getAbsolutePath());
            }
        }
        return false;
    }

    private File getVideoThumbnailFile(String path) {
        if (TextUtils.isEmpty(path)) {
            return null;
        }
        File file = new File(path);
        if (!file.exists()) {
            return null;
        }
        File file2 = new File(this.b.getCacheDir(), "video_thumbnails");
        if (!file2.exists() && !file2.mkdirs()) {
            return null;
        }
        return new File(file2, file.getName() + j43.m + file.lastModified() + pi5.c0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$addData$0(PhotoBean photoBean, PhotoBean photoBean2) {
        return photoBean2.getDate().compareTo(photoBean.getDate());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$addData$1(Date date) {
        return new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$addData$2(Map.Entry entry, Map.Entry entry2) {
        return ((Date) entry2.getKey()).compareTo((Date) entry.getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addData$3(List list, Map.Entry entry) {
        list.add(new PhotoLibraryItem.Header((Date) entry.getKey()));
        Iterator it = ((List) entry.getValue()).iterator();
        while (it.hasNext()) {
            list.add(new PhotoLibraryItem.Photo((PhotoBean) it.next(), (Date) entry.getKey()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadFfmpegThumbnailFile$5(ImageView imageView, String str, File file) {
        Object tag = imageView.getTag(R.id.imageView);
        if (tag == null || !str.equals(tag.toString())) {
            return;
        }
        com.bumptech.glide.a.with(this.b).load(file).diskCacheStrategy(q74.e).centerCrop().into(imageView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$4(Uri uri, View view) {
        if (this.i) {
            this.c.toggleSelection(uri);
        } else {
            this.k.onPhotoClick(uri);
        }
    }

    private void loadFfmpegThumbnailFile(final File thumbnailFile, final String videoTag, final ImageView imageView) {
        imageView.post(new Runnable() { // from class: zbc
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$loadFfmpegThumbnailFile$5(imageView, videoTag, thumbnailFile);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadVideoPreview(Uri uri, ImageView imageView) {
        String path = uri.getPath();
        String str = "video:" + path;
        imageView.setTag(R.id.imageView, str);
        File videoThumbnailFile = getVideoThumbnailFile(path);
        if (videoThumbnailFile == null || !videoThumbnailFile.exists() || videoThumbnailFile.length() <= 0) {
            loadVideoPreviewAtFrame(uri, imageView, str);
        } else {
            loadFfmpegThumbnailFile(videoThumbnailFile, str, imageView);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void loadVideoPreviewAtFrame(Uri uri, ImageView imageView, String videoTag) {
        String path = uri.getPath();
        File file = TextUtils.isEmpty(path) ? null : new File(path);
        if (file != null && file.exists()) {
            uri = file;
        }
        cs0<?> cs0Var = (RequestOptions) new RequestOptions().frame(0L).set(heh.h, 2).diskCacheStrategy(q74.e).override(500, 500).centerCrop();
        if (file != null && file.exists()) {
            cs0Var = (RequestOptions) cs0Var.signature(new h3b(Long.valueOf(file.lastModified())));
        }
        com.bumptech.glide.a.with(this.b).load(uri).apply(cs0Var).listener(new e(imageView, videoTag, path)).into(imageView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadVideoPreviewByFfmpeg(String path, String videoTag, ImageView imageView) {
        File videoThumbnailFile;
        if (TextUtils.isEmpty(path) || (videoThumbnailFile = getVideoThumbnailFile(path)) == null) {
            return;
        }
        if (!videoThumbnailFile.exists() || videoThumbnailFile.length() == 0) {
            String absolutePath = videoThumbnailFile.getAbsolutePath();
            Set<String> set = q;
            if (!set.add(absolutePath)) {
                return;
            }
            try {
                if (!createFfmpegThumbnail(path, videoThumbnailFile)) {
                    Log.e("PhotoAdapter", "FFmpeg thumbnail failed: " + path);
                    set.remove(absolutePath);
                    return;
                }
                set.remove(absolutePath);
            } catch (Throwable th) {
                q.remove(absolutePath);
                throw th;
            }
        }
        loadFfmpegThumbnailFile(videoThumbnailFile, videoTag, imageView);
    }

    private void observeDataChanges() {
        this.d.observeForever(new a());
        this.e.observeForever(new b());
        this.f.observeForever(new c());
    }

    private String quoteFfmpegPath(String path) {
        return "\"" + path.replace(kj1.h, "\\\\").replace("\"", "\\\"") + "\"";
    }

    public void clearDownloadMap() {
        HashMap<String, Integer> map = this.m;
        if (map != null) {
            map.clear();
        }
    }

    public int getFilterCount() {
        return this.l.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.j.get(position) instanceof PhotoLibraryItem.Header ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya RecyclerView.ViewHolder holder, int position) {
        if (position < this.j.size()) {
            if (holder instanceof f) {
                f fVar = (f) holder;
                Date date = ((PhotoLibraryItem.Header) this.j.get(position)).getDate();
                checkSelectData(date);
                boolean zContains = this.h.contains(date);
                fVar.bind(date, zContains);
                fVar.itemView.setOnClickListener(new d(zContains, date));
                return;
            }
            if (holder instanceof g) {
                g gVar = (g) holder;
                final Uri uri = ((PhotoLibraryItem.Photo) this.j.get(position)).getPhoto().getUri();
                gVar.bind(uri, this.g.contains(uri), this.i, position);
                gVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: ecc
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.lambda$onBindViewHolder$4(uri, view);
                    }
                });
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public RecyclerView.ViewHolder onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        return viewType == 0 ? new f(LayoutInflater.from(this.b).inflate(R.layout.item_photo_header, parent, false)) : new g(LayoutInflater.from(this.b).inflate(R.layout.item_photo, parent, false));
    }

    public void removePhotoFilterProgressMap(String path) {
        if (this.l.containsKey(path)) {
            this.l.remove(path);
        }
    }

    public void setPhotoFilterProgressMap(HashMap<String, Float> progressMap) {
        Log.e("xtest", "图片进度调试，设置图片进度map");
        this.l.putAll(progressMap);
        notifyDataSetChanged();
    }

    public void updateDownloadProgress(int progress, String fileName) {
        for (int i = 0; i < this.j.size(); i++) {
            if ((this.j.get(i) instanceof PhotoLibraryItem.Photo) && ((PhotoLibraryItem.Photo) this.j.get(i)).getPhoto().getName().contains(fileName)) {
                this.m.put(fileName, Integer.valueOf(progress));
                notifyItemChanged(i, "download");
            }
        }
    }

    public void updatePhotoFilterProgress(String path, Float progress) {
        Log.e("xtest", "图片进度调试，更新图片进度,路径：" + path + ",进度：" + progress);
        if (this.l.containsKey(path)) {
            this.l.put(path, progress);
        }
        for (int i = 0; i < this.j.size(); i++) {
            PhotoLibraryItem photoLibraryItem = this.j.get(i);
            if ((photoLibraryItem instanceof PhotoLibraryItem.Photo) && ((PhotoLibraryItem.Photo) photoLibraryItem).getPhoto().getUri().toString().replace(plh.b, "").equals(path.replace(plh.b, ""))) {
                notifyItemChanged(i, "");
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya RecyclerView.ViewHolder holder, int position, @kya List<Object> payloads) {
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, position);
            return;
        }
        if (holder instanceof g) {
            g gVar = (g) holder;
            String string = payloads.get(0).toString();
            if (!TextUtils.isEmpty(string) && string.equals("download")) {
                gVar.updateDownloadProgress(((PhotoLibraryItem.Photo) this.j.get(position)).getPhoto().getUri());
            } else {
                gVar.updateProgress(((PhotoLibraryItem.Photo) this.j.get(position)).getPhoto().getUri());
            }
        }
    }
}
