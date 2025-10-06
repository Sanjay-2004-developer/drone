package com.mbridge.msdk.foundation.same.p341c;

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
import com.mbridge.msdk.foundation.same.p340b.C7614e;
import com.mbridge.msdk.foundation.same.p340b.EnumC7612c;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7750y;
import java.io.File;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: CommonImageLoaderRefactor.java */
/* renamed from: com.mbridge.msdk.foundation.same.c.d */
/* loaded from: classes3.dex */
public final class C7619d {

    /* renamed from: a */
    private final String f20572a;

    /* renamed from: b */
    private final ThreadPoolExecutor f20573b;

    /* renamed from: c */
    private final Handler f20574c;

    private C7619d() {
        this.f20574c = new Handler(Looper.getMainLooper());
        this.f20572a = C7614e.m25687b(EnumC7612c.MBRIDGE_700_IMG) + File.separator;
        this.f20573b = C7622g.m25737c();
    }

    /* renamed from: a */
    public final void m25717a(final String str, final InterfaceC7623h interfaceC7623h, final InterfaceC7618c interfaceC7618c) {
        try {
            this.f20573b.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.d.1
                @Override // java.lang.Runnable
                public final void run() {
                    DownloadRequest m25713a = C7619d.this.m25713a(C7750y.m26489d(str), str, interfaceC7623h, interfaceC7618c);
                    if (m25713a == null) {
                        if (MBridgeConstans.DEBUG) {
                            C7712aa.m26198d("CommonImageLoaderRefactor", "createDownloadRequest error");
                        }
                        if (interfaceC7618c == null) {
                            return;
                        }
                        C7619d.this.f20574c.post(new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.d.1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                interfaceC7618c.onFailedLoad("create download request error", str);
                            }
                        });
                        return;
                    }
                    m25713a.start();
                }
            });
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26196b("CommonImageLoaderRefactor", "loadImage error", e2);
            }
        }
    }

    /* renamed from: a */
    public final Bitmap m25716a(String str) {
        if (MBridgeConstans.DEBUG) {
            C7712aa.m26192a("CommonImageLoaderRefactor", "getImageBitmapByUrl imageUrl = " + str);
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String str2 = this.f20572a + C7750y.m26489d(str);
        File file = new File(str2);
        if (file.isFile() && file.exists()) {
            try {
                return m25715d(str2);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26196b("CommonImageLoaderRefactor", "getImageBitmapByUrl error", e2);
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    public final boolean m25718b(String str) {
        File file;
        if (MBridgeConstans.DEBUG) {
            C7712aa.m26192a("CommonImageLoaderRefactor", "isImageFileExists imageUrl = " + str);
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            try {
                file = new File(this.f20572a + C7750y.m26489d(str));
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26196b("CommonImageLoaderRefactor", "isImageFileExists error", e2);
                }
                file = null;
            }
            if (file == null || !file.isFile()) {
                return false;
            }
            return file.exists();
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26196b("CommonImageLoaderRefactor", "isImageFileExists error", e3);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public DownloadRequest<?> m25713a(String str, String str2, InterfaceC7623h interfaceC7623h, InterfaceC7618c interfaceC7618c) {
        try {
            return MBDownloadManager.getInstance().download(new DownloadMessage<>(new Object(), str2, str, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_IMAGE)).withReadTimeout(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS).withConnectTimeout(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS).withWriteTimeout(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS).withDownloadPriority(DownloadPriority.LOW).withHttpRetryCounter(1).withDirectoryPathInternal(this.f20572a).withDownloadStateListener(new b(this.f20574c, this.f20573b, str2, this.f20572a, str, interfaceC7623h, interfaceC7618c)).withProgressStateListener(null).with("do_us_fi_re", Boolean.FALSE.toString()).build();
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            C7712aa.m26196b("CommonImageLoaderRefactor", "createDownloadRequest error", e2);
            return null;
        }
    }

    /* compiled from: CommonImageLoaderRefactor.java */
    /* renamed from: com.mbridge.msdk.foundation.same.c.d$b */
    private static final class b implements OnDownloadStateListener<Object> {

        /* renamed from: a */
        private final Handler f20581a;

        /* renamed from: b */
        private final ThreadPoolExecutor f20582b;

        /* renamed from: c */
        private final String f20583c;

        /* renamed from: d */
        private final String f20584d;

        /* renamed from: e */
        private final String f20585e;

        /* renamed from: f */
        private final InterfaceC7623h f20586f;

        /* renamed from: g */
        private final InterfaceC7618c f20587g;

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onCancelDownload(DownloadMessage<Object> downloadMessage) {
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onDownloadStart(DownloadMessage<Object> downloadMessage) {
        }

        public b(Handler handler, ThreadPoolExecutor threadPoolExecutor, String str, String str2, String str3, InterfaceC7623h interfaceC7623h, InterfaceC7618c interfaceC7618c) {
            this.f20581a = handler;
            this.f20582b = threadPoolExecutor;
            this.f20583c = str;
            this.f20584d = str2;
            this.f20585e = str3;
            this.f20586f = interfaceC7623h;
            this.f20587g = interfaceC7618c;
        }

        /* renamed from: a */
        private Bitmap m25720a(Bitmap bitmap, InterfaceC7623h interfaceC7623h) {
            if (interfaceC7623h == null) {
                return bitmap;
            }
            try {
                return interfaceC7623h.m25738a(bitmap);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26196b("CommonImageLoaderRefactor", "handlerImageTransformation error", e2);
                }
                return bitmap;
            }
        }

        /* renamed from: a */
        private void m25722a(final String str) {
            if (this.f20587g == null) {
                return;
            }
            this.f20581a.post(new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.d.b.3
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        b.this.f20587g.onFailedLoad(b.this.f20583c, str);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            C7712aa.m26196b("CommonImageLoaderRefactor", "callbackForFailed error", e2);
                        }
                    }
                }
            });
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onDownloadError(DownloadMessage<Object> downloadMessage, DownloadError downloadError) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26192a("CommonImageLoaderRefactor", "onDownloadError imageUrl = " + downloadError.getException().getLocalizedMessage());
            }
            m25722a(downloadError.getException().getLocalizedMessage());
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onDownloadComplete(DownloadMessage<Object> downloadMessage) {
            File file;
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26192a("CommonImageLoaderRefactor", "onDownloadComplete imageUrl = " + this.f20583c + " imagePath = " + this.f20584d + this.f20585e);
                try {
                    file = new File(this.f20584d + this.f20585e);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        C7712aa.m26196b("CommonImageLoaderRefactor", "onDownloadComplete error", e2);
                    }
                    file = null;
                }
                if (file != null && file.isFile() && file.exists()) {
                    C7712aa.m26192a("CommonImageLoaderRefactor", "onDownloadComplete file size = " + file.length());
                } else {
                    C7712aa.m26198d("CommonImageLoaderRefactor", "onDownloadComplete file not exist");
                }
            }
            this.f20582b.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.d.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    b.m25721a(b.this);
                }
            });
        }

        /* renamed from: a */
        static /* synthetic */ void m25721a(b bVar) {
            if (bVar.f20587g == null) {
                return;
            }
            try {
                Bitmap m25715d = C7619d.m25715d(bVar.f20584d + bVar.f20585e);
                if (m25715d == null) {
                    bVar.m25722a("bitmap decode failed");
                } else {
                    final Bitmap m25720a = bVar.m25720a(m25715d, bVar.f20586f);
                    if (m25720a == null) {
                        bVar.m25722a("bitmap transformation failed");
                    } else if (bVar.f20587g != null) {
                        bVar.f20581a.post(new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.d.b.2
                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    b.this.f20587g.onSuccessLoad(m25720a, b.this.f20583c);
                                } catch (Exception e2) {
                                    if (MBridgeConstans.DEBUG) {
                                        C7712aa.m26196b("CommonImageLoaderRefactor", "callbackForSuccess error", e2);
                                    }
                                }
                            }
                        });
                    }
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26192a("CommonImageLoaderRefactor", "onDownloadComplete decodeBitmap error = " + e2.getLocalizedMessage());
                }
                bVar.m25722a("bitmap decode failed");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static Bitmap m25715d(String str) {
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
    /* renamed from: com.mbridge.msdk.foundation.same.c.d$a */
    static final class a {

        /* renamed from: a */
        private static final C7619d f20580a = new C7619d();
    }
}
