package com.mbridge.msdk.foundation.same.c;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.DownloadResourceType;
import com.mbridge.msdk.foundation.download.MBDownloadManager;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.download.core.DownloadRequest;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.y;
import java.io.File;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: CommonImageLoaderRefactor.java */
/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final String f13709a;

    /* renamed from: b, reason: collision with root package name */
    private final ThreadPoolExecutor f13710b;

    /* renamed from: c, reason: collision with root package name */
    private final Handler f13711c;

    private d() {
        this.f13711c = new Handler(Looper.getMainLooper());
        this.f13709a = com.mbridge.msdk.foundation.same.b.e.b(com.mbridge.msdk.foundation.same.b.c.MBRIDGE_700_IMG) + File.separator;
        this.f13710b = g.c();
    }

    public final void a(final String str, final h hVar, final c cVar) {
        try {
            this.f13710b.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.d.1
                @Override // java.lang.Runnable
                public final void run() {
                    DownloadRequest a2 = d.this.a(y.d(str), str, hVar, cVar);
                    if (a2 == null) {
                        if (MBridgeConstans.DEBUG) {
                            aa.d("CommonImageLoaderRefactor", "createDownloadRequest error");
                        }
                        if (cVar == null) {
                            return;
                        }
                        d.this.f13711c.post(new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.d.1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                cVar.onFailedLoad("create download request error", str);
                            }
                        });
                        return;
                    }
                    a2.start();
                }
            });
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                aa.b("CommonImageLoaderRefactor", "loadImage error", e2);
            }
        }
    }

    public final Bitmap a(String str) {
        if (MBridgeConstans.DEBUG) {
            aa.a("CommonImageLoaderRefactor", "getImageBitmapByUrl imageUrl = " + str);
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String str2 = this.f13709a + y.d(str);
        File file = new File(str2);
        if (file.isFile() && file.exists()) {
            try {
                return d(str2);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    aa.b("CommonImageLoaderRefactor", "getImageBitmapByUrl error", e2);
                }
            }
        }
        return null;
    }

    public final boolean b(String str) {
        File file;
        if (MBridgeConstans.DEBUG) {
            aa.a("CommonImageLoaderRefactor", "isImageFileExists imageUrl = " + str);
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            try {
                file = new File(this.f13709a + y.d(str));
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    aa.b("CommonImageLoaderRefactor", "isImageFileExists error", e2);
                }
                file = null;
            }
            if (file == null || !file.isFile()) {
                return false;
            }
            return file.exists();
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                aa.b("CommonImageLoaderRefactor", "isImageFileExists error", e3);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DownloadRequest<?> a(String str, String str2, h hVar, c cVar) {
        try {
            return MBDownloadManager.getInstance().download(new DownloadMessage<>(new Object(), str2, str, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_IMAGE)).withReadTimeout(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS).withConnectTimeout(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS).withWriteTimeout(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS).withDownloadPriority(DownloadPriority.LOW).withHttpRetryCounter(1).withDirectoryPathInternal(this.f13709a).withDownloadStateListener(new b(this.f13711c, this.f13710b, str2, this.f13709a, str, hVar, cVar)).withProgressStateListener(null).with("do_us_fi_re", Boolean.FALSE.toString()).build();
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            aa.b("CommonImageLoaderRefactor", "createDownloadRequest error", e2);
            return null;
        }
    }

    /* compiled from: CommonImageLoaderRefactor.java */
    private static final class b implements OnDownloadStateListener<Object> {

        /* renamed from: a, reason: collision with root package name */
        private final Handler f13718a;

        /* renamed from: b, reason: collision with root package name */
        private final ThreadPoolExecutor f13719b;

        /* renamed from: c, reason: collision with root package name */
        private final String f13720c;

        /* renamed from: d, reason: collision with root package name */
        private final String f13721d;

        /* renamed from: e, reason: collision with root package name */
        private final String f13722e;

        /* renamed from: f, reason: collision with root package name */
        private final h f13723f;

        /* renamed from: g, reason: collision with root package name */
        private final c f13724g;

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onCancelDownload(DownloadMessage<Object> downloadMessage) {
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onDownloadStart(DownloadMessage<Object> downloadMessage) {
        }

        public b(Handler handler, ThreadPoolExecutor threadPoolExecutor, String str, String str2, String str3, h hVar, c cVar) {
            this.f13718a = handler;
            this.f13719b = threadPoolExecutor;
            this.f13720c = str;
            this.f13721d = str2;
            this.f13722e = str3;
            this.f13723f = hVar;
            this.f13724g = cVar;
        }

        private Bitmap a(Bitmap bitmap, h hVar) {
            if (hVar == null) {
                return bitmap;
            }
            try {
                return hVar.a(bitmap);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    aa.b("CommonImageLoaderRefactor", "handlerImageTransformation error", e2);
                }
                return bitmap;
            }
        }

        private void a(final String str) {
            if (this.f13724g == null) {
                return;
            }
            this.f13718a.post(new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.d.b.3
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        b.this.f13724g.onFailedLoad(b.this.f13720c, str);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            aa.b("CommonImageLoaderRefactor", "callbackForFailed error", e2);
                        }
                    }
                }
            });
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onDownloadError(DownloadMessage<Object> downloadMessage, DownloadError downloadError) {
            if (MBridgeConstans.DEBUG) {
                aa.a("CommonImageLoaderRefactor", "onDownloadError imageUrl = " + downloadError.getException().getLocalizedMessage());
            }
            a(downloadError.getException().getLocalizedMessage());
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onDownloadComplete(DownloadMessage<Object> downloadMessage) {
            File file;
            if (MBridgeConstans.DEBUG) {
                aa.a("CommonImageLoaderRefactor", "onDownloadComplete imageUrl = " + this.f13720c + " imagePath = " + this.f13721d + this.f13722e);
                try {
                    file = new File(this.f13721d + this.f13722e);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        aa.b("CommonImageLoaderRefactor", "onDownloadComplete error", e2);
                    }
                    file = null;
                }
                if (file != null && file.isFile() && file.exists()) {
                    aa.a("CommonImageLoaderRefactor", "onDownloadComplete file size = " + file.length());
                } else {
                    aa.d("CommonImageLoaderRefactor", "onDownloadComplete file not exist");
                }
            }
            this.f13719b.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.d.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    b.a(b.this);
                }
            });
        }

        static /* synthetic */ void a(b bVar) {
            if (bVar.f13724g == null) {
                return;
            }
            try {
                Bitmap d2 = d.d(bVar.f13721d + bVar.f13722e);
                if (d2 == null) {
                    bVar.a("bitmap decode failed");
                } else {
                    final Bitmap a2 = bVar.a(d2, bVar.f13723f);
                    if (a2 == null) {
                        bVar.a("bitmap transformation failed");
                    } else if (bVar.f13724g != null) {
                        bVar.f13718a.post(new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.d.b.2
                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    b.this.f13724g.onSuccessLoad(a2, b.this.f13720c);
                                } catch (Exception e2) {
                                    if (MBridgeConstans.DEBUG) {
                                        aa.b("CommonImageLoaderRefactor", "callbackForSuccess error", e2);
                                    }
                                }
                            }
                        });
                    }
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    aa.a("CommonImageLoaderRefactor", "onDownloadComplete decodeBitmap error = " + e2.getLocalizedMessage());
                }
                bVar.a("bitmap decode failed");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap d(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        options.inJustDecodeBounds = false;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inDither = true;
        return BitmapFactory.decodeFile(str, options);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CommonImageLoaderRefactor.java */
    static final class a {

        /* renamed from: a, reason: collision with root package name */
        private static final d f13717a = new d();
    }
}
