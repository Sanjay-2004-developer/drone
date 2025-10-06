package com.mbridge.msdk.videocommon.download;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Patterns;
import android.webkit.URLUtil;
import androidx.work.WorkRequest;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.DownloadResourceType;
import com.mbridge.msdk.foundation.download.MBDownloadManager;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p340b.C7614e;
import com.mbridge.msdk.foundation.same.p340b.EnumC7612c;
import com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7723al;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.videocommon.download.C8527f;
import com.mbridge.msdk.videocommon.download.C8529h;
import java.net.URL;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: H5DownLoadManager.java */
/* renamed from: com.mbridge.msdk.videocommon.download.g */
/* loaded from: classes4.dex */
public class C8528g {

    /* renamed from: c */
    private static C8528g f24495c;

    /* renamed from: a */
    private CopyOnWriteArrayList<String> f24496a;

    /* renamed from: b */
    private ConcurrentMap<String, C8523b> f24497b;

    /* renamed from: d */
    private C8532k f24498d;

    /* renamed from: e */
    private C8529h f24499e;

    /* renamed from: f */
    private boolean f24500f;

    /* renamed from: g */
    private final String f24501g = CampaignEx.JSON_KEY_LOCAL_REQUEST_ID;

    /* renamed from: h */
    private final String f24502h = "down_type";

    /* compiled from: H5DownLoadManager.java */
    /* renamed from: com.mbridge.msdk.videocommon.download.g$a */
    public interface a {
        /* renamed from: a */
        void mo24033a(String str, String str2);

        /* renamed from: a */
        void mo24034a(String str, String str2, boolean z);
    }

    /* compiled from: H5DownLoadManager.java */
    /* renamed from: com.mbridge.msdk.videocommon.download.g$b */
    public interface b extends a {
    }

    /* compiled from: H5DownLoadManager.java */
    /* renamed from: com.mbridge.msdk.videocommon.download.g$c */
    public interface c {
        /* renamed from: a */
        void mo28915a();

        /* renamed from: a */
        void mo28917a(String str);

        /* renamed from: a */
        void mo28918a(String str, byte[] bArr, String str2);
    }

    /* compiled from: H5DownLoadManager.java */
    /* renamed from: com.mbridge.msdk.videocommon.download.g$d */
    public interface d extends a {
    }

    private C8528g() {
        this.f24500f = false;
        try {
            this.f24498d = C8532k.m28956a();
            this.f24499e = C8529h.a.f24515a;
            this.f24496a = new CopyOnWriteArrayList<>();
            this.f24497b = new ConcurrentHashMap();
            C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
            if (m24393b != null) {
                this.f24500f = m24393b.m24338i(1);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("H5DownLoadManager", th.getMessage(), th);
        }
    }

    /* renamed from: a */
    public static synchronized C8528g m28933a() {
        C8528g c8528g;
        synchronized (C8528g.class) {
            if (f24495c == null) {
                f24495c = new C8528g();
            }
            c8528g = f24495c;
        }
        return c8528g;
    }

    /* renamed from: a */
    public final String m28936a(String str) {
        C8532k c8532k = this.f24498d;
        if (c8532k != null) {
            return c8532k.m28959a(str);
        }
        return null;
    }

    /* renamed from: a */
    public final void m28937a(final String str, final a aVar) {
        if (this.f24500f) {
            if (TextUtils.isEmpty(str)) {
                if (aVar != null) {
                    aVar.mo24033a("zip url is null", str);
                    return;
                }
                return;
            }
            try {
                new URL(str);
                String str2 = C7614e.m25687b(EnumC7612c.MBRIDGE_700_HTML) + "/";
                String md5 = SameMD5.getMD5(C7723al.m26321b(str));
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
                            aVar2.mo24034a(str, "", false);
                        }
                    }

                    @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                    public final void onDownloadError(DownloadMessage downloadMessage, DownloadError downloadError) {
                        a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.mo24033a(str, downloadError.getException().getMessage());
                        }
                    }
                }).build().start();
                return;
            } catch (Exception unused) {
                if (aVar != null) {
                    aVar.mo24033a("zip url is unlawful", str);
                    return;
                }
                return;
            }
        }
        try {
            C7712aa.m26198d("H5DownLoadManager", "download url:" + str);
            if (this.f24496a.contains(str)) {
                return;
            }
            this.f24496a.add(str);
            C8527f.a.f24494a.m28932a(new AbstractRunnableC7625a() { // from class: com.mbridge.msdk.videocommon.download.g.2
                @Override // com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a
                /* renamed from: b */
                public final void mo24573b() {
                }

                @Override // com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a
                /* renamed from: a */
                public final void mo24570a() {
                    if (!TextUtils.isEmpty(C8528g.this.f24499e.m28944b(str))) {
                        C8528g.this.f24496a.remove(str);
                        a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.mo24034a(str, "", true);
                            return;
                        }
                        return;
                    }
                    C8526e.m28931a(str, new c() { // from class: com.mbridge.msdk.videocommon.download.g.2.1
                        @Override // com.mbridge.msdk.videocommon.download.C8528g.c
                        /* renamed from: a */
                        public final void mo28915a() {
                        }

                        @Override // com.mbridge.msdk.videocommon.download.C8528g.c
                        /* renamed from: a */
                        public final void mo28918a(String str3, byte[] bArr, String str4) {
                            try {
                                C8528g.this.f24496a.remove(str4);
                                if (bArr == null || bArr.length <= 0) {
                                    return;
                                }
                                if (C8528g.this.f24499e.m28943a(str4, bArr)) {
                                    if (aVar != null) {
                                        aVar.mo24034a(str4, "", false);
                                    }
                                } else if (aVar != null) {
                                    aVar.mo24033a(str4, "save file failed");
                                }
                            } catch (Exception e2) {
                                if (MBridgeConstans.DEBUG) {
                                    e2.printStackTrace();
                                }
                                if (aVar != null) {
                                    aVar.mo24033a(str4, e2.getMessage());
                                }
                            }
                        }

                        @Override // com.mbridge.msdk.videocommon.download.C8528g.c
                        /* renamed from: a */
                        public final void mo28917a(String str3) {
                            try {
                                C8528g.this.f24496a.remove(str);
                                if (aVar != null) {
                                    aVar.mo24033a(str, str3);
                                }
                            } catch (Exception e2) {
                                if (MBridgeConstans.DEBUG) {
                                    e2.printStackTrace();
                                }
                                if (aVar != null) {
                                    aVar.mo24033a(str, str3);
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m28938a(java.util.Map<java.lang.String, java.lang.String> r20, java.lang.String r21, com.mbridge.msdk.videocommon.download.C8528g.a r22) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.download.C8528g.m28938a(java.util.Map, java.lang.String, com.mbridge.msdk.videocommon.download.g$a):void");
    }

    /* renamed from: b */
    public final String m28939b(String str) {
        try {
            if (Patterns.WEB_URL.matcher(str).matches() || URLUtil.isValidUrl(str)) {
                Uri parse = Uri.parse(str);
                String path = parse.getPath();
                if (TextUtils.isEmpty(path) || !TextUtils.isEmpty(parse.getQueryParameter("urlDebug"))) {
                    return str;
                }
                if (path.toLowerCase().endsWith(".zip")) {
                    return m28936a(str);
                }
                C8529h c8529h = this.f24499e;
                return c8529h != null ? c8529h.m28942a(str) : str;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return str;
    }
}
