package com.vungle.ads.internal.load;

import android.util.Log;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.MraidJsError;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.Constants;
import com.vungle.ads.internal.downloader.AssetDownloadListener;
import com.vungle.ads.internal.downloader.DownloadRequest;
import com.vungle.ads.internal.downloader.Downloader;
import com.vungle.ads.internal.util.FileUtility;
import com.vungle.ads.internal.util.PathProvider;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: MraidJsLoader.kt */
@Metadata(m29323d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J9\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u000b0\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m29324d2 = {"Lcom/vungle/ads/internal/load/MraidJsLoader;", "", "()V", "MRAID_AVAILABLE", "", "MRAID_DOWNLOADED", "MRAID_DOWNLOAD_FAILED", "MRAID_INVALID_ENDPOINT", "TAG", "", "downloadJs", "", "pathProvider", "Lcom/vungle/ads/internal/util/PathProvider;", "downloader", "Lcom/vungle/ads/internal/downloader/Downloader;", "downloadListener", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "downloadState", "vungle-ads_release"}, m29325k = 1, m29326mv = {1, 7, 1}, m29328xi = 48)
/* loaded from: classes4.dex */
public final class MraidJsLoader {
    public static final MraidJsLoader INSTANCE = new MraidJsLoader();
    public static final int MRAID_AVAILABLE = 13;
    public static final int MRAID_DOWNLOADED = 10;
    public static final int MRAID_DOWNLOAD_FAILED = 12;
    public static final int MRAID_INVALID_ENDPOINT = 11;
    private static final String TAG = "MraidJsLoader";

    private MraidJsLoader() {
    }

    public final void downloadJs(PathProvider pathProvider, Downloader downloader, final Function1<? super Integer, Unit> downloadListener) {
        Intrinsics.checkNotNullParameter(pathProvider, "pathProvider");
        Intrinsics.checkNotNullParameter(downloader, "downloader");
        Intrinsics.checkNotNullParameter(downloadListener, "downloadListener");
        String mraidEndpoint = ConfigManager.INSTANCE.getMraidEndpoint();
        String str = mraidEndpoint;
        if (str == null || str.length() == 0) {
            downloadListener.invoke(11);
            return;
        }
        final File file = new File(pathProvider.getJsAssetDir(ConfigManager.INSTANCE.getMraidJsVersion()), Constants.MRAID_JS_FILE_NAME);
        if (file.exists()) {
            downloadListener.invoke(13);
            return;
        }
        final File jsDir = pathProvider.getJsDir();
        FileUtility.deleteContents(jsDir);
        downloader.download(new DownloadRequest(DownloadRequest.Priority.HIGH, mraidEndpoint + "/mraid.min.js", file.getAbsolutePath(), null, false, false, null, null, null, 448, null), new AssetDownloadListener() { // from class: com.vungle.ads.internal.load.MraidJsLoader$downloadJs$1
            @Override // com.vungle.ads.internal.downloader.AssetDownloadListener
            public void onProgress(AssetDownloadListener.Progress progress, DownloadRequest downloadRequest) {
                Intrinsics.checkNotNullParameter(progress, "progress");
                Intrinsics.checkNotNullParameter(downloadRequest, "downloadRequest");
            }

            @Override // com.vungle.ads.internal.downloader.AssetDownloadListener
            public void onError(AssetDownloadListener.DownloadError error, DownloadRequest downloadRequest) {
                StringBuilder sb = new StringBuilder("download mraid js error: ");
                sb.append(error != null ? Integer.valueOf(error.getServerCode()) : null);
                sb.append(AbstractJsonLexerKt.COLON);
                sb.append(error != null ? error.getCause() : null);
                String sb2 = sb.toString();
                Log.d("MraidJsLoader", sb2);
                new MraidJsError(sb2).logErrorNoReturnValue$vungle_ads_release();
                FileUtility.deleteContents(jsDir);
                downloadListener.invoke(12);
            }

            @Override // com.vungle.ads.internal.downloader.AssetDownloadListener
            public void onSuccess(File file2, DownloadRequest downloadRequest) {
                Intrinsics.checkNotNullParameter(file2, "file");
                Intrinsics.checkNotNullParameter(downloadRequest, "downloadRequest");
                if (file.exists() && file.length() > 0) {
                    downloadListener.invoke(10);
                    return;
                }
                AnalyticsClient.INSTANCE.logError$vungle_ads_release(131, "Mraid js downloaded but write failure: " + file.getAbsolutePath(), (r13 & 4) != 0 ? null : null, (r13 & 8) != 0 ? null : null, (r13 & 16) != 0 ? null : null);
                FileUtility.deleteContents(jsDir);
                downloadListener.invoke(12);
            }
        });
    }
}
