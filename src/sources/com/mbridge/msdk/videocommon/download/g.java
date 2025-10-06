package com.mbridge.msdk.videocommon.download;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Patterns;
import android.webkit.URLUtil;
import androidx.work.WorkRequest;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.DownloadResourceType;
import com.mbridge.msdk.foundation.download.MBDownloadManager;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.al;
import com.mbridge.msdk.videocommon.download.f;
import com.mbridge.msdk.videocommon.download.h;
import java.net.URL;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: H5DownLoadManager.java */
/* loaded from: classes4.dex */
public class g {

    /* renamed from: c, reason: collision with root package name */
    private static g f16931c;

    /* renamed from: a, reason: collision with root package name */
    private CopyOnWriteArrayList<String> f16932a;

    /* renamed from: b, reason: collision with root package name */
    private ConcurrentMap<String, com.mbridge.msdk.videocommon.download.b> f16933b;

    /* renamed from: d, reason: collision with root package name */
    private k f16934d;

    /* renamed from: e, reason: collision with root package name */
    private h f16935e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f16936f;

    /* renamed from: g, reason: collision with root package name */
    private final String f16937g = CampaignEx.JSON_KEY_LOCAL_REQUEST_ID;

    /* renamed from: h, reason: collision with root package name */
    private final String f16938h = "down_type";

    /* compiled from: H5DownLoadManager.java */
    public interface a {
        void a(String str, String str2);

        void a(String str, String str2, boolean z);
    }

    /* compiled from: H5DownLoadManager.java */
    public interface b extends a {
    }

    /* compiled from: H5DownLoadManager.java */
    public interface c {
        void a();

        void a(String str);

        void a(String str, byte[] bArr, String str2);
    }

    /* compiled from: H5DownLoadManager.java */
    public interface d extends a {
    }

    private g() {
        this.f16936f = false;
        try {
            this.f16934d = k.a();
            this.f16935e = h.a.f16951a;
            this.f16932a = new CopyOnWriteArrayList<>();
            this.f16933b = new ConcurrentHashMap();
            com.mbridge.msdk.c.e b2 = com.mbridge.msdk.c.f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
            if (b2 != null) {
                this.f16936f = b2.i(1);
            }
        } catch (Throwable th) {
            aa.b("H5DownLoadManager", th.getMessage(), th);
        }
    }

    public static synchronized g a() {
        g gVar;
        synchronized (g.class) {
            if (f16931c == null) {
                f16931c = new g();
            }
            gVar = f16931c;
        }
        return gVar;
    }

    public final String a(String str) {
        k kVar = this.f16934d;
        if (kVar != null) {
            return kVar.a(str);
        }
        return null;
    }

    public final void a(final String str, final a aVar) {
        if (this.f16936f) {
            if (TextUtils.isEmpty(str)) {
                if (aVar != null) {
                    aVar.a("zip url is null", str);
                    return;
                }
                return;
            }
            try {
                new URL(str);
                String str2 = com.mbridge.msdk.foundation.same.b.e.b(com.mbridge.msdk.foundation.same.b.c.MBRIDGE_700_HTML) + "/";
                String md5 = SameMD5.getMD5(al.b(str));
                MBDownloadManager.getInstance().download(new DownloadMessage<>(new Object(), str, md5 + ".html", 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_HTML)).withReadTimeout(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS).withConnectTimeout(20000L).withDownloadPriority(DownloadPriority.HIGH).withHttpRetryCounter(1).withDirectoryPathInternal(str2).withDownloadStateListener(new OnDownloadStateListener() { // from class: com.mbridge.msdk.videocommon.download.g.3
                    @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                    public final void onCancelDownload(DownloadMessage downloadMessage) {
                    }

                    @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                    public final void onDownloadStart(DownloadMessage downloadMessage) {
                    }

                    @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                    public final void onDownloadComplete(DownloadMessage downloadMessage) {
                        a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.a(str, "", false);
                        }
                    }

                    @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                    public final void onDownloadError(DownloadMessage downloadMessage, DownloadError downloadError) {
                        a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.a(str, downloadError.getException().getMessage());
                        }
                    }
                }).build().start();
                return;
            } catch (Exception unused) {
                if (aVar != null) {
                    aVar.a("zip url is unlawful", str);
                    return;
                }
                return;
            }
        }
        try {
            aa.d("H5DownLoadManager", "download url:" + str);
            if (this.f16932a.contains(str)) {
                return;
            }
            this.f16932a.add(str);
            f.a.f16930a.a(new com.mbridge.msdk.foundation.same.e.a() { // from class: com.mbridge.msdk.videocommon.download.g.2
                @Override // com.mbridge.msdk.foundation.same.e.a
                public final void b() {
                }

                @Override // com.mbridge.msdk.foundation.same.e.a
                public final void a() {
                    if (!TextUtils.isEmpty(g.this.f16935e.b(str))) {
                        g.this.f16932a.remove(str);
                        a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.a(str, "", true);
                            return;
                        }
                        return;
                    }
                    e.a(str, new c() { // from class: com.mbridge.msdk.videocommon.download.g.2.1
                        @Override // com.mbridge.msdk.videocommon.download.g.c
                        public final void a() {
                        }

                        @Override // com.mbridge.msdk.videocommon.download.g.c
                        public final void a(String str3, byte[] bArr, String str4) {
                            try {
                                g.this.f16932a.remove(str4);
                                if (bArr == null || bArr.length <= 0) {
                                    return;
                                }
                                if (g.this.f16935e.a(str4, bArr)) {
                                    if (aVar != null) {
                                        aVar.a(str4, "", false);
                                    }
                                } else if (aVar != null) {
                                    aVar.a(str4, "save file failed");
                                }
                            } catch (Exception e2) {
                                if (MBridgeConstans.DEBUG) {
                                    e2.printStackTrace();
                                }
                                if (aVar != null) {
                                    aVar.a(str4, e2.getMessage());
                                }
                            }
                        }

                        @Override // com.mbridge.msdk.videocommon.download.g.c
                        public final void a(String str3) {
                            try {
                                g.this.f16932a.remove(str);
                                if (aVar != null) {
                                    aVar.a(str, str3);
                                }
                            } catch (Exception e2) {
                                if (MBridgeConstans.DEBUG) {
                                    e2.printStackTrace();
                                }
                                if (aVar != null) {
                                    aVar.a(str, str3);
                                }
                            }
                        }
                    }, true);
                }
            });
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01b9 A[Catch: Exception -> 0x01d2, TryCatch #8 {Exception -> 0x01d2, blocks: (B:81:0x016e, B:85:0x017e, B:87:0x018b, B:89:0x0195, B:96:0x01a6, B:100:0x01b9, B:102:0x01c0), top: B:80:0x016e, outer: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017e A[Catch: Exception -> 0x01d2, TRY_ENTER, TryCatch #8 {Exception -> 0x01d2, blocks: (B:81:0x016e, B:85:0x017e, B:87:0x018b, B:89:0x0195, B:96:0x01a6, B:100:0x01b9, B:102:0x01c0), top: B:80:0x016e, outer: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ca A[Catch: Exception -> 0x01ee, TRY_LEAVE, TryCatch #1 {Exception -> 0x01ee, blocks: (B:90:0x0198, B:92:0x019e, B:97:0x01c4, B:99:0x01ca), top: B:83:0x017c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.util.Map<java.lang.String, java.lang.String> r20, java.lang.String r21, com.mbridge.msdk.videocommon.download.g.a r22) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.download.g.a(java.util.Map, java.lang.String, com.mbridge.msdk.videocommon.download.g$a):void");
    }

    public final String b(String str) {
        try {
            if (Patterns.WEB_URL.matcher(str).matches() || URLUtil.isValidUrl(str)) {
                Uri parse = Uri.parse(str);
                String path = parse.getPath();
                if (TextUtils.isEmpty(path) || !TextUtils.isEmpty(parse.getQueryParameter("urlDebug"))) {
                    return str;
                }
                if (path.toLowerCase().endsWith(".zip")) {
                    return a(str);
                }
                h hVar = this.f16935e;
                return hVar != null ? hVar.a(str) : str;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return str;
    }
}
