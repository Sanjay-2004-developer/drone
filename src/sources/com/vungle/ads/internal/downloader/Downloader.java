package com.vungle.ads.internal.downloader;

import com.vungle.ads.internal.p424ui.AdActivity;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;

/* compiled from: Downloader.kt */
@Metadata(m29323d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u000b\fJ\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u001c\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH&¨\u0006\r"}, m29324d2 = {"Lcom/vungle/ads/internal/downloader/Downloader;", "", "cancel", "", AdActivity.REQUEST_KEY_EXTRA, "Lcom/vungle/ads/internal/downloader/DownloadRequest;", "cancelAll", "download", "downloadRequest", "downloadListener", "Lcom/vungle/ads/internal/downloader/AssetDownloadListener;", "NetworkType", "RequestException", "vungle-ads_release"}, m29325k = 1, m29326mv = {1, 7, 1}, m29328xi = 48)
/* loaded from: classes4.dex */
public interface Downloader {
    void cancel(DownloadRequest request);

    void cancelAll();

    void download(DownloadRequest downloadRequest, AssetDownloadListener downloadListener);

    /* compiled from: Downloader.kt */
    @Metadata(m29323d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0086\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, m29324d2 = {"Lcom/vungle/ads/internal/downloader/Downloader$NetworkType;", "", "Companion", "vungle-ads_release"}, m29325k = 1, m29326mv = {1, 7, 1}, m29328xi = 48)
    @Retention(RetentionPolicy.RUNTIME)
    public @interface NetworkType {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;

        /* compiled from: Downloader.kt */
        @Metadata(m29323d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u000f"}, m29324d2 = {"Lcom/vungle/ads/internal/downloader/Downloader$NetworkType$Companion;", "", "()V", "ANY", "", "getANY", "()I", "setANY", "(I)V", "CELLULAR", "getCELLULAR", "setCELLULAR", "WIFI", "getWIFI", "setWIFI", "vungle-ads_release"}, m29325k = 1, m29326mv = {1, 7, 1}, m29328xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static int CELLULAR = 1;
            private static int WIFI = 2;
            private static int ANY = 1 | 2;

            private Companion() {
            }

            public final int getCELLULAR() {
                return CELLULAR;
            }

            public final void setCELLULAR(int i2) {
                CELLULAR = i2;
            }

            public final int getWIFI() {
                return WIFI;
            }

            public final void setWIFI(int i2) {
                WIFI = i2;
            }

            public final int getANY() {
                return ANY;
            }

            public final void setANY(int i2) {
                ANY = i2;
            }
        }
    }

    /* compiled from: Downloader.kt */
    @Metadata(m29323d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, m29324d2 = {"Lcom/vungle/ads/internal/downloader/Downloader$RequestException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "(Ljava/lang/String;)V", "vungle-ads_release"}, m29325k = 1, m29326mv = {1, 7, 1}, m29328xi = 48)
    public static final class RequestException extends Exception {
        public RequestException(String str) {
            super(str);
        }
    }
}
