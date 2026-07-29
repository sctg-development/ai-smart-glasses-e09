package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.q;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.f;
import com.blankj.utilcode.util.k;
import com.eyevue.common.R;
import com.eyevue.common.bean.FileListParser;
import com.eyevue.common.bean.PhotoBean;
import com.eyevue.glassapp.bluetooth.manager.ModBleResponse;
import com.eyevue.glassapp.bluetooth.manager.ModUtils;
import com.eyevue.glassapp.bluetooth.protocol.Command;
import com.eyevue.glassapp.helper.WifiApConnector;
import com.eyevue.glassapp.helper.WifiP2pConnector;
import com.eyevue.glassapp.utils.AudioConverter;
import com.eyevue.glassapp.utils.PhotoUtils;
import com.eyevue.glassapp.utils.photo.FileUtils;
import com.eyevue.glassapp.utils.photo.VideoDurationLoader;
import com.watchfun.base.BaseApplication;
import com.watchfun.voicenotes.database.VoiceNotesBean;
import com.watchfun.voicenotes.database.VoiceNotesDatabase;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes4.dex */
public class iec extends jhh implements otb.f, otb.d, otb.h, otb.b {
    public static final String p1 = "PhotoViewModel";
    public final yoa<Boolean> C;
    public final VideoDurationLoader F;
    public final WifiApConnector H;
    public List<FileListParser.FileItem> L;
    public int M;
    public int N;
    public int Q;
    public int X;
    public f24 Y;
    public d24 Z;
    public final WifiP2pConnector a;
    public final yoa<ArrayList<Uri>> b;
    public final yoa<Set<Uri>> c;
    public final yoa<Boolean> d;
    public final yoa<Boolean> e;
    public final yoa<Integer> f;
    public g24 g1;
    public c24 h1;
    public rf4 i1;
    public double j1;
    public long k1;
    public HashMap<String, String> l1;
    public final yoa<Boolean> m;
    public rf4 m1;
    public long n1;
    public boolean o1;

    public class a implements WifiApConnector.WifiApCallback {
        public a() {
        }

        @Override // com.eyevue.glassapp.helper.WifiApConnector.WifiApCallback
        public void onApWifiConnected() {
            f.e(iec.p1, "AP-WiFi连接成功");
            iec.this.Y.requestData();
            iec.this.C.postValue(Boolean.TRUE);
            vua.setContinueRequestWhenNoNetwork(true);
        }

        @Override // com.eyevue.glassapp.helper.WifiApConnector.WifiApCallback
        public void onError(String message) {
            f.e(iec.p1, "WiFi连接失败: " + message);
            iec.this.C.postValue(Boolean.FALSE);
            iec.this.cancelReceivePhoto();
            vua.setContinueRequestWhenNoNetwork(false);
        }
    }

    public class b implements WifiP2pConnector.WifiDirectCallback {
        public b() {
        }

        @Override // com.eyevue.glassapp.helper.WifiP2pConnector.WifiDirectCallback
        public void onDirectWifiConnected() {
            f.e(iec.p1, "WiFi连接成功");
            iec.this.h1.requestData();
            iec.this.g1.requestData();
            iec.this.Y.requestData();
            iec.this.C.postValue(Boolean.TRUE);
        }

        @Override // com.eyevue.glassapp.helper.WifiP2pConnector.WifiDirectCallback
        public void onError(String message) {
            if (message.equals(WifiP2pConnector.HOTSPOT_OPEN)) {
                ToastUtils.showShort(BaseApplication.getInstance().getString(R.string.string_eyevue_import_media_hotspot_tip));
            }
            f.e(iec.p1, "WiFi连接失败: " + message);
            iec.this.C.postValue(Boolean.FALSE);
            iec.this.cancelReceivePhoto();
        }
    }

    public class c extends te4 {
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public c(final String val$savePath, final String val$fileName) {
            this.b = val$savePath;
            this.c = val$fileName;
        }

        @Override // ox8.a
        public void connected(@kya rf4 task, int blockCount, long currentOffset, long totalLength) {
        }

        @Override // ox8.a
        public void progress(@kya rf4 task, long currentOffset, long totalLength) {
            iec.this.j1 = totalLength;
        }

        @Override // ox8.a
        public void retry(@kya rf4 task, @kya spd cause) {
        }

        @Override // ox8.a
        public void taskEnd(@kya rf4 task, @kya pt4 cause, @l1b Exception realCause, @kya ox8.b model) {
            if (!cause.name().equals("COMPLETED")) {
                boolean zDelete = yi5.delete(this.b);
                StringBuilder sb = new StringBuilder();
                sb.append("下载失败：");
                sb.append(task.getId());
                sb.append(f.z);
                sb.append(task.getUrl());
                sb.append(f.z);
                sb.append(cause.name());
                sb.append(":::");
                sb.append(realCause == null ? "" : realCause.getMessage());
                sb.append(":::删除失败文件:");
                sb.append(zDelete);
                r59.e(iec.p1, sb.toString());
                iec iecVar = iec.this;
                iecVar.Q++;
                iecVar.startDownLoadThumbnailPhotoByWifi();
                return;
            }
            double dCurrentTimeMillis = (System.currentTimeMillis() - iec.this.k1) / 1000.0d;
            double d = iec.this.j1 / 1048576.0d;
            if (dCurrentTimeMillis == 0.0d) {
                dCurrentTimeMillis = 1.0d;
            }
            boolean zMove = yi5.move(this.b, FileUtils.getMediaDirectory(BaseApplication.getInstance()).getAbsolutePath() + rc4.b + this.c);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("下载完成，下载速度：");
            sb2.append(d / dCurrentTimeMillis);
            sb2.append("m/s   时间:");
            sb2.append(dCurrentTimeMillis);
            sb2.append("s   文件大小:");
            iec iecVar2 = iec.this;
            sb2.append(iecVar2.formatRemainingSize((long) iecVar2.j1));
            sb2.append("    移动文件：");
            sb2.append(zMove);
            r59.e(iec.p1, sb2.toString());
            iec iecVar3 = iec.this;
            iecVar3.Q++;
            iecVar3.startDownLoadThumbnailPhotoByWifi();
        }

        @Override // ox8.a
        public void taskStart(@kya rf4 task, @kya ox8.b model) {
            f.e(iec.p1, "开始下载：" + task.getId() + f.z + task.getUrl() + x88.a + this.b);
            iec.this.k1 = System.currentTimeMillis();
        }
    }

    public class d extends te4 {
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public d(final String val$savePath, final String val$fileName) {
            this.b = val$savePath;
            this.c = val$fileName;
        }

        @Override // ox8.a
        public void connected(@kya rf4 task, int blockCount, long currentOffset, long totalLength) {
        }

        @Override // ox8.a
        public void progress(@kya rf4 task, long currentOffset, long totalLength) {
            iec.this.j1 = totalLength;
            int progressPercentage = iec.this.getProgressPercentage(currentOffset, totalLength);
            d1a d1aVar = new d1a();
            d1aVar.a = progressPercentage;
            d1aVar.b = this.c;
            e0b.defaultCenter().publish(d1aVar);
        }

        @Override // ox8.a
        public void retry(@kya rf4 task, @kya spd cause) {
        }

        @Override // ox8.a
        public void taskEnd(@kya rf4 task, @kya pt4 cause, @l1b Exception realCause, @kya ox8.b model) {
            String absolutePath = FileUtils.getMediaDirectory(BaseApplication.getInstance()).getAbsolutePath();
            if (!cause.name().equals("COMPLETED")) {
                d1a d1aVar = new d1a();
                d1aVar.a = -1;
                d1aVar.b = this.c;
                e0b.defaultCenter().publish(d1aVar);
                boolean zDelete = yi5.delete(this.b);
                yi5.delete(absolutePath + "/Thumbnail" + this.c);
                StringBuilder sb = new StringBuilder();
                sb.append("下载失败：");
                sb.append(task.getId());
                sb.append(f.z);
                sb.append(task.getUrl());
                sb.append(f.z);
                sb.append(cause.name());
                sb.append(":::");
                sb.append(realCause == null ? "" : realCause.getMessage());
                sb.append(":::删除失败文件:");
                sb.append(zDelete);
                r59.e(iec.p1, sb.toString());
                iec iecVar = iec.this;
                iecVar.N++;
                iecVar.startDownLoadPhotoByWifi();
                return;
            }
            double dCurrentTimeMillis = (System.currentTimeMillis() - iec.this.k1) / 1000.0d;
            double d = iec.this.j1 / 1048576.0d;
            if (dCurrentTimeMillis == 0.0d) {
                dCurrentTimeMillis = 1.0d;
            }
            double d2 = d / dCurrentTimeMillis;
            String str = absolutePath + rc4.b + this.c;
            boolean zMove = yi5.move(this.b, str);
            if (!zMove) {
                d1a d1aVar2 = new d1a();
                d1aVar2.a = -1;
                d1aVar2.b = this.c;
                e0b.defaultCenter().publish(d1aVar2);
                boolean zDelete2 = yi5.delete(this.b);
                yi5.delete(absolutePath + "/Thumbnail" + this.c);
                r59.e(iec.p1, "下载失败：" + task.getId() + f.z + task.getUrl() + " COMPLETED_BUT_MOVE_FAILED:::删除失败文件:" + zDelete2 + ",  文件名称:" + this.c);
                iec iecVar2 = iec.this;
                iecVar2.N = iecVar2.N + 1;
                iecVar2.startDownLoadPhotoByWifi();
                return;
            }
            d1a d1aVar3 = new d1a();
            d1aVar3.a = 100;
            d1aVar3.b = this.c;
            e0b.defaultCenter().publish(d1aVar3);
            iec.this.Z.requestData(((FileListParser.FileItem) iec.this.L.get(iec.this.N)).getName());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("下载完成，下载速度：");
            sb2.append(d2);
            sb2.append("m/s   时间:");
            sb2.append(dCurrentTimeMillis);
            sb2.append("s   文件大小:");
            iec iecVar3 = iec.this;
            sb2.append(iecVar3.formatRemainingSize((long) iecVar3.j1));
            sb2.append("    移动文件：");
            sb2.append(zMove);
            sb2.append(",  文件名称:");
            sb2.append(this.c);
            r59.e(iec.p1, sb2.toString());
            yi5.delete(absolutePath + "/Thumbnail" + this.c);
            c1a c1aVar = new c1a();
            c1aVar.a = this.c;
            c1aVar.b = str;
            e0b.defaultCenter().publish(c1aVar);
            if ((this.c.toLowerCase().contains(".wav") || this.c.toLowerCase().contains(pi5.C)) && iv6.j) {
                iec.this.saveMp3ToAiRecord(this.c, str);
            }
            iec iecVar4 = iec.this;
            iecVar4.N++;
            iecVar4.X++;
            iecVar4.startDownLoadPhotoByWifi();
        }

        @Override // ox8.a
        public void taskStart(@kya rf4 task, @kya ox8.b model) {
            r59.e(iec.p1, "开始下载：" + task.getId() + f.z + task.getUrl() + x88.a + this.b);
            iec.this.k1 = System.currentTimeMillis();
        }
    }

    public class e implements AudioConverter.ConversionCallback {
        public final /* synthetic */ String a;

        public class a implements VideoDurationLoader.DurationCallback {
            public final /* synthetic */ String a;

            public a(final String val$outputMp3Path) {
                this.a = val$outputMp3Path;
            }

            @Override // com.eyevue.glassapp.utils.photo.VideoDurationLoader.DurationCallback
            public void onDurationLoaded(long duration) {
                f.e(iec.p1, "时长获取成功写入数据库:" + duration);
                VoiceNotesBean voiceNotesBean = new VoiceNotesBean();
                voiceNotesBean.setContent("");
                voiceNotesBean.setCreateTime(System.currentTimeMillis() + "");
                voiceNotesBean.setRecordTime((long) Math.round(((float) duration) / 1000.0f));
                voiceNotesBean.setTitle(e.this.a);
                voiceNotesBean.setRecordPath(this.a);
                VoiceNotesDatabase.getDatabase(BaseApplication.getInstance()).messageDao().saveMeetInfo(voiceNotesBean);
            }
        }

        public e(final String val$fileName) {
            this.a = val$fileName;
        }

        @Override // com.eyevue.glassapp.utils.AudioConverter.ConversionCallback
        public void onFailure(String errorLog) {
        }

        @Override // com.eyevue.glassapp.utils.AudioConverter.ConversionCallback
        public void onSuccess(String outputMp3Path) {
            f.e(iec.p1, "转码成功：" + outputMp3Path);
            iec.this.F.loadDuration(outputMp3Path, new a(outputMp3Path));
        }
    }

    public iec() {
        yoa<ArrayList<Uri>> yoaVar = new yoa<>();
        this.b = yoaVar;
        yoa<Set<Uri>> yoaVar2 = new yoa<>();
        this.c = yoaVar2;
        yoa<Boolean> yoaVar3 = new yoa<>();
        this.d = yoaVar3;
        yoa<Boolean> yoaVar4 = new yoa<>();
        this.e = yoaVar4;
        this.f = new yoa<>();
        yoa<Boolean> yoaVar5 = new yoa<>();
        this.m = yoaVar5;
        this.C = new yoa<>();
        this.L = new ArrayList();
        this.l1 = new HashMap<>();
        this.o1 = false;
        yoaVar.setValue(new ArrayList<>());
        yoaVar2.setValue(new HashSet());
        Boolean bool = Boolean.FALSE;
        yoaVar3.setValue(bool);
        yoaVar4.setValue(bool);
        yoaVar5.setValue(bool);
        this.g1 = new g24(this);
        this.h1 = new c24(this);
        this.a = new WifiP2pConnector(BaseApplication.getInstance());
        this.H = new WifiApConnector(BaseApplication.getInstance());
        this.F = new VideoDurationLoader();
    }

    private String getFileNameWithoutPath(String fullPath) {
        String strSubstring = fullPath.substring(fullPath.lastIndexOf(rc4.b) + 1);
        return TextUtils.isEmpty(strSubstring) ? "" : strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$deleteSelectPhotos$1(Set set, ArrayList arrayList) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Uri uri2 = (Uri) it2.next();
                if (Objects.equals(uri2.getPath(), uri.getPath())) {
                    yi5.getFileName(uri2.getPath());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$setMediaUris$0(PhotoBean photoBean, PhotoBean photoBean2) {
        return photoBean2.getDate().compareTo(photoBean.getDate());
    }

    private void startDownLoad() {
        String str;
        String name = this.L.get(this.N).getName();
        String strTimestampToYmdHms = this.l1.get(name) != null ? this.l1.get(name) : PhotoUtils.timestampToYmdHms(System.currentTimeMillis());
        String absolutePath = FileUtils.getMediaDirectoryTemporary(BaseApplication.getInstance()).getAbsolutePath();
        if (iv6.r) {
            str = f00.h0 + name;
            name = getFileNameWithoutPath(name);
        } else {
            str = f00.f0 + name;
        }
        String str2 = "DH-" + strTimestampToYmdHms + "-" + name.toLowerCase();
        String str3 = absolutePath + rc4.b + str2;
        rf4 rf4VarBuild = new rf4.a(str, absolutePath, str2).setMinIntervalMillisCallbackProcess(500).setPriority(10).setReadBufferSize(32768).setFlushBufferSize(131072).setSyncBufferSize(131072).setSyncBufferIntervalMillis(200).setConnectionCount(1).setPassIfAlreadyCompleted(true).build();
        this.i1 = rf4VarBuild;
        rf4VarBuild.enqueue(new d(str3, str2));
    }

    private void startDownLoadThumbnail() {
        String strConvertDateFormat;
        String str;
        String name = this.L.get(this.Q).getName();
        if (iv6.r) {
            strConvertDateFormat = PhotoUtils.convertTimeCompat(this.L.get(this.Q).getTime());
            if (TextUtils.isEmpty(strConvertDateFormat)) {
                strConvertDateFormat = PhotoUtils.timestampToYmdHms(System.currentTimeMillis());
            }
        } else {
            strConvertDateFormat = PhotoUtils.convertDateFormat(this.L.get(this.Q).getTime()) != null ? PhotoUtils.convertDateFormat(this.L.get(this.Q).getTime()) : PhotoUtils.timestampToYmdHms(System.currentTimeMillis());
        }
        this.l1.put(name, strConvertDateFormat);
        String absolutePath = FileUtils.getMediaDirectoryTemporary(BaseApplication.getInstance()).getAbsolutePath();
        if (iv6.r) {
            str = f00.g0 + name;
            name = getFileNameWithoutPath(name);
        } else {
            str = f00.f0 + name + "?custom=1&cmd=4002";
        }
        String str2 = "ThumbnailDH-" + strConvertDateFormat + "-" + name.toLowerCase();
        String str3 = absolutePath + rc4.b + str2;
        if (TextUtils.isEmpty(name) || !(name.toLowerCase().contains(".wav") || name.toLowerCase().contains(pi5.C))) {
            rf4 rf4VarBuild = new rf4.a(str, absolutePath, str2).setMinIntervalMillisCallbackProcess(500).setPriority(10).setReadBufferSize(32768).setFlushBufferSize(131072).setSyncBufferSize(131072).setSyncBufferIntervalMillis(200).setConnectionCount(1).setPassIfAlreadyCompleted(true).build();
            this.m1 = rf4VarBuild;
            rf4VarBuild.enqueue(new c(str3, str2));
            return;
        }
        boolean zCreateFileByDeleteOldFile = yi5.createFileByDeleteOldFile(FileUtils.getMediaDirectory(BaseApplication.getInstance()).getAbsolutePath() + rc4.b + str2);
        StringBuilder sb = new StringBuilder();
        sb.append("音频文件跳过下载缩略图,创建空文件作为缩略图效果::");
        sb.append(zCreateFileByDeleteOldFile);
        f.e(p1, sb.toString());
        this.Q++;
        startDownLoadThumbnailPhotoByWifi();
    }

    private void updateAllSelectedState() {
        ArrayList<Uri> value = this.b.getValue();
        Set<Uri> value2 = this.c.getValue();
        this.e.setValue(Boolean.valueOf((value == null || value2 == null || value2.size() != value.size()) ? false : true));
    }

    @Override // defpackage.us0
    public void addNetDisposable(p84 disposable) {
    }

    public void cancelReceivePhoto() {
        deleteAllThumbnail();
        stopP2pWifiConnect();
        this.o1 = true;
        this.M = 0;
        this.m.setValue(Boolean.FALSE);
    }

    public void connectP2pWifitoReceivePhoto() {
        this.N = 0;
        this.M = 0;
        this.X = 0;
        this.o1 = false;
        this.m.setValue(Boolean.TRUE);
        this.l1.clear();
        iv6.i = true;
        if (iv6.r) {
            this.H.init();
            ModUtils.sendViaBle().getWifiInfo(Command.Param.GET_WIFI_AP);
        } else {
            this.a.init();
            ModUtils.sendViaBle().getWifiInfo(Command.Param.GET_WIFI_P2P);
        }
        this.Y = new f24(this);
        this.Z = new d24(this);
    }

    public void connectWifi(String ssid, String password) {
        if (iv6.r) {
            this.H.connectApwifi(ssid, password, new a());
        } else {
            this.a.connectToDirectWifi(ssid, password, new b());
        }
    }

    public void deleteAllThumbnail() {
        for (Uri uri : FileUtils.loadMediaFromDirectory(BaseApplication.getInstance(), 0)) {
            if (uri.getPath().contains("Thumbnail")) {
                yi5.delete(uri.getPath());
            }
        }
    }

    public void deleteSelectPhotos() {
        if (getMediaUrisList() == null || getSelectedUris() == null) {
            return;
        }
        final Set<Uri> selectedUris = getSelectedUris();
        final ArrayList<Uri> mediaUrisList = getMediaUrisList();
        k.getCachedPool().execute(new Runnable() { // from class: gec
            @Override // java.lang.Runnable
            public final void run() {
                iec.lambda$deleteSelectPhotos$1(selectedUris, mediaUrisList);
            }
        });
    }

    public void deselectAll() {
        this.c.setValue(new HashSet());
        this.e.setValue(Boolean.FALSE);
    }

    public void enterEditMode() {
        this.d.setValue(Boolean.TRUE);
        deselectAll();
    }

    public void exitEditMode() {
        this.d.setValue(Boolean.FALSE);
        deselectAll();
    }

    public String formatRemainingSize(long remainingBytes) {
        if (remainingBytes < 0) {
            remainingBytes = 0;
        }
        if (remainingBytes >= 1024) {
            return remainingBytes < 1048576 ? String.format("%.1f KB", Double.valueOf(remainingBytes / 1024.0d)) : String.format("%.2f MB", Double.valueOf(remainingBytes / 1048576.0d));
        }
        return remainingBytes + " B";
    }

    public q<Boolean> getEditModeLiveData() {
        return this.d;
    }

    public q<Boolean> getIsAllSelectedLiveData() {
        return this.e;
    }

    public yoa<Boolean> getIsImportingLiveData() {
        return this.m;
    }

    public yoa<Boolean> getIsWifiConnectStateLiveData() {
        return this.C;
    }

    public ArrayList<Uri> getMediaUrisList() {
        ArrayList<Uri> value = this.b.getValue();
        return value != null ? new ArrayList<>(value) : new ArrayList<>();
    }

    public q<ArrayList<Uri>> getMediaUrisLiveData() {
        return this.b;
    }

    @Override // defpackage.us0
    public String getPageName() {
        return "";
    }

    public int getProgressPercentage(long currentOffset, long totalLength) {
        if (totalLength <= 0) {
            return 0;
        }
        return (int) Math.min(Math.max(((currentOffset * 100) + (totalLength / 2)) / totalLength, 0L), 100L);
    }

    public int getSelectedCount() {
        Set<Uri> value = this.c.getValue();
        if (value != null) {
            return value.size();
        }
        return 0;
    }

    public Set<Uri> getSelectedUris() {
        Set<Uri> value = this.c.getValue();
        return value != null ? new HashSet(value) : new HashSet();
    }

    public q<Set<Uri>> getSelectedUrisLiveData() {
        return this.c;
    }

    public yoa<Integer> getUnImportNumLiveData() {
        return this.f;
    }

    public boolean isAllSelected() {
        return this.e.getValue() != null && this.e.getValue().booleanValue();
    }

    public void observeWifiConnectState() {
        ModUtils.modBleResponse().setOnWifiDataListener(new ModBleResponse.OnWifiDataListener() { // from class: hec
            @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnWifiDataListener
            public final void onWifiData(String str, String str2) {
                this.a.connectWifi(str, str2);
            }
        });
    }

    @Override // otb.b
    public void onDataFail(String msg) {
    }

    @Override // otb.b
    public void onDataSuccess(String fileName) {
    }

    @Override // otb.d
    public void onDeleteFail(String msg) {
    }

    @Override // otb.d
    public void onDeleteSuccess(String fileName) {
    }

    @Override // otb.f
    public void onGetDataFail(String msg) {
        r59.e(p1, "请求列表数据失败:" + msg);
        ToastUtils.showShort(R.string.eyevue_network_loss);
        cancelReceivePhoto();
    }

    @Override // otb.f
    public void onGetDataSuccess(List<FileListParser.FileItem> fileItems) {
        f.e(p1, "ssss::" + f07.toJson(fileItems));
        if (fileItems.isEmpty()) {
            this.f.setValue(0);
        } else {
            this.L = fileItems;
            this.N = 0;
            this.Q = 0;
            int size = fileItems.size();
            this.M = size;
            this.f.setValue(Integer.valueOf(size));
        }
        startDownLoadThumbnailPhotoByWifi();
    }

    @Override // otb.h
    public void onTimeFail(String msg) {
    }

    @Override // otb.h
    public void onTimeSuccess(String fileName) {
    }

    @nrf({"RestrictedApi"})
    public void saveMp3ToAiRecord(String name, String filePath) {
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            name = name.substring(0, iLastIndexOf);
        }
        AudioConverter.convertWavToMp3(filePath, FileUtils.getMediaDirectoryMp3(BaseApplication.getInstance()).getAbsolutePath() + rc4.b + name + ".mp3", new e(name));
    }

    public void selectAll() {
        HashSet hashSet = new HashSet();
        ArrayList<Uri> value = this.b.getValue();
        if (value != null) {
            hashSet.addAll(value);
        }
        this.c.setValue(hashSet);
        this.e.setValue(Boolean.TRUE);
        StringBuilder sb = new StringBuilder();
        sb.append("Selected all media files, count: ");
        sb.append(hashSet.size());
    }

    public void setMediaUris(ArrayList<Uri> mediaUris) {
        ArrayList arrayList = new ArrayList();
        if (mediaUris != null) {
            Iterator<Uri> it = mediaUris.iterator();
            while (it.hasNext()) {
                File file = new File(it.next().getPath());
                Date dateFromFileName = PhotoUtils.parseDateFromFileName(file.getName());
                if (dateFromFileName == null) {
                    dateFromFileName = new Date(file.lastModified());
                }
                arrayList.add(new PhotoBean("ID" + file.getName(), Uri.fromFile(file), file.getName(), dateFromFileName));
            }
        }
        arrayList.sort(new Comparator() { // from class: eec
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return iec.lambda$setMediaUris$0((PhotoBean) obj, (PhotoBean) obj2);
            }
        });
        this.b.setValue(new ArrayList<>((List) arrayList.stream().map(new Function() { // from class: fec
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((PhotoBean) obj).getUri();
            }
        }).collect(Collectors.toList())));
        StringBuilder sb = new StringBuilder();
        sb.append("Set ");
        sb.append(mediaUris.size());
        sb.append(" media files");
        updateAllSelectedState();
    }

    public void startDownLoadPhotoByWifi() {
        if (this.L.isEmpty()) {
            cancelReceivePhoto();
            return;
        }
        this.m.setValue(Boolean.TRUE);
        if (this.N < this.M) {
            if (this.o1) {
                this.o1 = false;
                return;
            } else {
                startDownLoad();
                return;
            }
        }
        f.e(p1, "传输完成");
        this.m.setValue(Boolean.FALSE);
        if (this.o1) {
            return;
        }
        k.runOnUiThreadDelayed(new Runnable() { // from class: dec
            @Override // java.lang.Runnable
            public final void run() {
                this.a.stopP2pWifiConnect();
            }
        }, 400L);
    }

    public void startDownLoadThumbnailPhotoByWifi() {
        if (this.L.isEmpty()) {
            cancelReceivePhoto();
            return;
        }
        this.m.setValue(Boolean.TRUE);
        if (this.Q >= this.M) {
            f.e(p1, "缩略图传输完成");
            if (this.o1) {
                return;
            }
            startDownLoadPhotoByWifi();
            return;
        }
        if (this.o1) {
            this.o1 = false;
        } else {
            startDownLoadThumbnail();
        }
    }

    public void stopP2pWifiConnect() {
        int i;
        int i2 = this.X;
        if (i2 == 0 || (i = this.M) == 0) {
            ModUtils.sendViaBle().fileDownloadFinish(Command.Param.WIFI_FILE_DOWNLOAD_FINISH, Command.Param.WIFI_FILE_DOWNLOAD_NOT_CLEAR);
        } else if (i2 == i) {
            ModUtils.sendViaBle().fileDownloadFinish(Command.Param.WIFI_FILE_DOWNLOAD_FINISH, Command.Param.WIFI_FILE_DOWNLOAD_CLEAR_THUMBNAIL);
        } else {
            ModUtils.sendViaBle().fileDownloadFinish(Command.Param.WIFI_FILE_DOWNLOAD_FINISH_NUN, this.X);
        }
        if (iv6.r) {
            WifiApConnector wifiApConnector = this.H;
            if (wifiApConnector != null) {
                wifiApConnector.disconnectAp();
            }
        } else {
            WifiP2pConnector wifiP2pConnector = this.a;
            if (wifiP2pConnector != null) {
                wifiP2pConnector.disconnectP2p();
            }
        }
        iv6.i = false;
        vua.setContinueRequestWhenNoNetwork(false);
    }

    public void toggleSelection(Uri uri) {
        Set<Uri> selectedUris = getSelectedUris();
        if (selectedUris.contains(uri)) {
            selectedUris.remove(uri);
        } else {
            selectedUris.add(uri);
        }
        this.c.setValue(selectedUris);
        StringBuilder sb = new StringBuilder();
        sb.append("Toggled selection at uri ");
        sb.append(uri);
        sb.append(", selected count: ");
        sb.append(selectedUris.size());
        updateAllSelectedState();
    }

    public void toggleSelection(Uri uri, boolean isSelect) {
        Set<Uri> selectedUris = getSelectedUris();
        if (isSelect) {
            if (!selectedUris.contains(uri)) {
                selectedUris.add(uri);
            }
        } else if (selectedUris.contains(uri)) {
            selectedUris.remove(uri);
        }
        this.c.setValue(selectedUris);
        StringBuilder sb = new StringBuilder();
        sb.append("Toggled selection at uri ");
        sb.append(uri);
        sb.append(", selected count: ");
        sb.append(selectedUris.size());
        updateAllSelectedState();
    }
}
