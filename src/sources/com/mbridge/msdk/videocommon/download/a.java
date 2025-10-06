package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.p;
import com.mbridge.msdk.foundation.db.q;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.DownloadProgress;
import com.mbridge.msdk.foundation.download.DownloadResourceType;
import com.mbridge.msdk.foundation.download.DownloadStatus;
import com.mbridge.msdk.foundation.download.MBDownloadManager;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.download.OnProgressStateListener;
import com.mbridge.msdk.foundation.download.core.DownloadRequest;
import com.mbridge.msdk.foundation.download.utils.Objects;
import com.mbridge.msdk.foundation.download.utils.Utils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import com.mbridge.msdk.foundation.tools.y;
import java.io.File;
import java.io.Serializable;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: CampaignDownLoadTask.java */
/* loaded from: classes4.dex */
public final class a implements Serializable {
    private int A;
    private boolean B;
    private int C;
    private File D;
    private int F;
    private int G;
    private int H;
    private boolean I;
    private com.mbridge.msdk.c.h J;
    private com.mbridge.msdk.videocommon.d.c K;
    private com.mbridge.msdk.c.h L;
    private String Q;

    /* renamed from: a, reason: collision with root package name */
    private boolean f16891a;

    /* renamed from: c, reason: collision with root package name */
    private int f16893c;

    /* renamed from: d, reason: collision with root package name */
    private int f16894d;

    /* renamed from: f, reason: collision with root package name */
    private volatile int f16896f;

    /* renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.listener.a f16898h;

    /* renamed from: i, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.listener.a f16899i;

    /* renamed from: j, reason: collision with root package name */
    private CampaignEx f16900j;

    /* renamed from: k, reason: collision with root package name */
    private String f16901k;

    /* renamed from: l, reason: collision with root package name */
    private Context f16902l;

    /* renamed from: m, reason: collision with root package name */
    private long f16903m;

    /* renamed from: n, reason: collision with root package name */
    private String f16904n;

    /* renamed from: o, reason: collision with root package name */
    private String f16905o;

    /* renamed from: p, reason: collision with root package name */
    private long f16906p;

    /* renamed from: q, reason: collision with root package name */
    private String f16907q;

    /* renamed from: s, reason: collision with root package name */
    private long f16909s;
    private p v;
    private String x;
    private DownloadRequest y;
    private DownloadRequest z;

    /* renamed from: b, reason: collision with root package name */
    private boolean f16892b = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f16895e = false;

    /* renamed from: g, reason: collision with root package name */
    private CopyOnWriteArrayList<d> f16897g = new CopyOnWriteArrayList<>();

    /* renamed from: r, reason: collision with root package name */
    private boolean f16908r = false;
    private int t = 100;
    private boolean u = false;
    private boolean w = false;
    private int E = 1;
    private boolean M = false;
    private boolean N = false;
    private boolean O = false;
    private boolean P = false;
    private OnDownloadStateListener R = new OnDownloadStateListener() { // from class: com.mbridge.msdk.videocommon.download.a.1
        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onCancelDownload(DownloadMessage downloadMessage) {
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onDownloadStart(DownloadMessage downloadMessage) {
            try {
                a.this.f16896f = 1;
                if (a.this.v == null) {
                    a.this.v = p.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.b.d().g()));
                }
                a.this.v.a(a.this.f16900j, a.this.f16903m, a.this.f16907q, a.this.f16896f);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    aa.d("CampaignDownLoadTask", e2.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onDownloadComplete(DownloadMessage downloadMessage) {
            try {
                if (a.this.v == null) {
                    a.this.v = p.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.b.d().g()));
                }
                a.this.v.a(a.this.f16904n, a.this.f16906p, 5);
                String str = "";
                if (downloadMessage != null) {
                    try {
                        str = (String) downloadMessage.getExtra("responseHeaders");
                    } catch (Throwable th) {
                        aa.d("CampaignDownLoadTask", th.getMessage());
                    }
                }
                a aVar = a.this;
                aVar.a(aVar.f16906p, false, str);
                a aVar2 = a.this;
                String f2 = aVar2.f(aVar2.A == 100 ? 3 : 1);
                if (TextUtils.isEmpty(f2)) {
                    return;
                }
                a.this.c(f2);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    aa.d("CampaignDownLoadTask", e2.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onDownloadError(DownloadMessage downloadMessage, DownloadError downloadError) {
            try {
                if (a.this.z == null || a.this.z.getStatus() == DownloadStatus.CANCELLED) {
                    return;
                }
                String str = "Video Download Error";
                if (downloadError != null && downloadError.getException() != null) {
                    str = downloadError.getException().getMessage();
                }
                a.this.u();
                a.this.a(3, str, "");
                a.this.a(str);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    aa.d("CampaignDownLoadTask", e2.getMessage());
                }
            }
        }
    };
    private OnProgressStateListener S = new OnProgressStateListener() { // from class: com.mbridge.msdk.videocommon.download.a.2
        @Override // com.mbridge.msdk.foundation.download.OnProgressStateListener
        public final void onProgress(DownloadMessage downloadMessage, DownloadProgress downloadProgress) {
            try {
                a.this.f16906p = downloadProgress.getCurrent();
                a.this.f16903m = downloadProgress.getTotal();
                a.this.A = downloadProgress.getCurrentDownloadRate();
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    aa.d("CampaignDownLoadTask", e2.getMessage());
                }
            }
            if (MBridgeConstans.DEBUG) {
                aa.d("CampaignDownLoadTask", "name：" + a.this.f16900j.getAppName() + " Rate : " + downloadProgress.getCurrentDownloadRate() + " ReadyRate & cdRate: " + a.this.t + " - " + a.this.f16894d + " total & current: " + downloadProgress.getTotal() + " - " + downloadProgress.getCurrent());
            }
        }
    };
    private OnDownloadStateListener T = new OnDownloadStateListener() { // from class: com.mbridge.msdk.videocommon.download.a.3
        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onCancelDownload(DownloadMessage downloadMessage) {
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onDownloadStart(DownloadMessage downloadMessage) {
            a.this.f16896f = 1;
            if (a.this.v == null) {
                a.this.v = p.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.b.d().g()));
            }
            a.this.v.a(a.this.f16900j, a.this.f16903m, a.this.f16907q, a.this.f16896f);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0091 A[Catch: Exception -> 0x0097, TRY_LEAVE, TryCatch #0 {Exception -> 0x0097, blocks: (B:3:0x0004, B:5:0x002f, B:6:0x0044, B:23:0x0071, B:9:0x007a, B:11:0x0091), top: B:2:0x0004 }] */
        /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onDownloadComplete(com.mbridge.msdk.foundation.download.DownloadMessage r8) {
            /*
                r7 = this;
                java.lang.String r0 = "CampaignDownLoadTask"
                java.lang.String r1 = "onDownloadComplete callback : "
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L97
                r2.<init>(r1)     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.videocommon.download.a r1 = com.mbridge.msdk.videocommon.download.a.this     // Catch: java.lang.Exception -> L97
                long r3 = com.mbridge.msdk.videocommon.download.a.g(r1)     // Catch: java.lang.Exception -> L97
                r2.append(r3)     // Catch: java.lang.Exception -> L97
                java.lang.String r1 = "    "
                r2.append(r1)     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.videocommon.download.a r1 = com.mbridge.msdk.videocommon.download.a.this     // Catch: java.lang.Exception -> L97
                long r3 = com.mbridge.msdk.videocommon.download.a.c(r1)     // Catch: java.lang.Exception -> L97
                r2.append(r3)     // Catch: java.lang.Exception -> L97
                java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.foundation.tools.aa.d(r0, r1)     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.videocommon.download.a r1 = com.mbridge.msdk.videocommon.download.a.this     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.foundation.db.p r1 = com.mbridge.msdk.videocommon.download.a.a(r1)     // Catch: java.lang.Exception -> L97
                if (r1 != 0) goto L44
                com.mbridge.msdk.videocommon.download.a r1 = com.mbridge.msdk.videocommon.download.a.this     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.foundation.controller.b r2 = com.mbridge.msdk.foundation.controller.b.d()     // Catch: java.lang.Exception -> L97
                android.content.Context r2 = r2.g()     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.foundation.db.h r2 = com.mbridge.msdk.foundation.db.h.a(r2)     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.foundation.db.p r2 = com.mbridge.msdk.foundation.db.p.a(r2)     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.videocommon.download.a.a(r1, r2)     // Catch: java.lang.Exception -> L97
            L44:
                com.mbridge.msdk.videocommon.download.a r1 = com.mbridge.msdk.videocommon.download.a.this     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.foundation.db.p r1 = com.mbridge.msdk.videocommon.download.a.a(r1)     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.videocommon.download.a r2 = com.mbridge.msdk.videocommon.download.a.this     // Catch: java.lang.Exception -> L97
                java.lang.String r2 = com.mbridge.msdk.videocommon.download.a.f(r2)     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.videocommon.download.a r3 = com.mbridge.msdk.videocommon.download.a.this     // Catch: java.lang.Exception -> L97
                long r3 = com.mbridge.msdk.videocommon.download.a.g(r3)     // Catch: java.lang.Exception -> L97
                r5 = 5
                r1.a(r2, r3, r5)     // Catch: java.lang.Exception -> L97
                java.lang.String r1 = ""
                if (r8 == 0) goto L79
                java.lang.String r2 = "responseHeaders"
                java.lang.Object r8 = r8.getExtra(r2)     // Catch: java.lang.Throwable -> L6d
                java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> L6d
                com.mbridge.msdk.foundation.tools.aa.d(r0, r8)     // Catch: java.lang.Throwable -> L6b
                r1 = r8
                goto L79
            L6b:
                r1 = move-exception
                goto L71
            L6d:
                r8 = move-exception
                r6 = r1
                r1 = r8
                r8 = r6
            L71:
                java.lang.String r1 = r1.getMessage()     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.foundation.tools.aa.d(r0, r1)     // Catch: java.lang.Exception -> L97
                goto L7a
            L79:
                r8 = r1
            L7a:
                com.mbridge.msdk.videocommon.download.a r1 = com.mbridge.msdk.videocommon.download.a.this     // Catch: java.lang.Exception -> L97
                long r2 = com.mbridge.msdk.videocommon.download.a.g(r1)     // Catch: java.lang.Exception -> L97
                r4 = 1
                r1.a(r2, r4, r8)     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.videocommon.download.a r8 = com.mbridge.msdk.videocommon.download.a.this     // Catch: java.lang.Exception -> L97
                r1 = 3
                java.lang.String r8 = com.mbridge.msdk.videocommon.download.a.b(r8, r1)     // Catch: java.lang.Exception -> L97
                boolean r1 = android.text.TextUtils.isEmpty(r8)     // Catch: java.lang.Exception -> L97
                if (r1 != 0) goto L9f
                com.mbridge.msdk.videocommon.download.a r1 = com.mbridge.msdk.videocommon.download.a.this     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.videocommon.download.a.a(r1, r8)     // Catch: java.lang.Exception -> L97
                goto L9f
            L97:
                r8 = move-exception
                java.lang.String r8 = r8.getMessage()
                com.mbridge.msdk.foundation.tools.aa.d(r0, r8)
            L9f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.download.a.AnonymousClass3.onDownloadComplete(com.mbridge.msdk.foundation.download.DownloadMessage):void");
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onDownloadError(DownloadMessage downloadMessage, DownloadError downloadError) {
            if (a.this.y == null || a.this.y.getStatus() == DownloadStatus.CANCELLED) {
                return;
            }
            String message = (downloadError == null || downloadError.getException() == null) ? "Video Download Error" : downloadError.getException().getMessage();
            a.this.u();
            a.this.a(3, message, "");
            a.this.a(message);
        }
    };
    private OnProgressStateListener U = new OnProgressStateListener() { // from class: com.mbridge.msdk.videocommon.download.a.4
        @Override // com.mbridge.msdk.foundation.download.OnProgressStateListener
        public final void onProgress(DownloadMessage downloadMessage, DownloadProgress downloadProgress) {
            try {
                a.this.f16906p = downloadProgress.getCurrent();
                a.this.f16903m = downloadProgress.getTotal();
                a.this.A = downloadProgress.getCurrentDownloadRate();
                if (a.this.t != 100 && downloadProgress.getCurrentDownloadRate() >= a.this.t) {
                    aa.d("CampaignDownLoadTask", "Rate : " + downloadProgress.getCurrentDownloadRate() + " ReadyRate & cdRate = " + a.this.t + " " + a.this.f16894d);
                    if (a.this.f16895e) {
                        return;
                    }
                    a.this.f16895e = true;
                    if (!a.this.B) {
                        a aVar = a.this;
                        aVar.c(aVar.f(1));
                        a.this.a(downloadProgress.getCurrent(), false, "");
                    }
                    if (a.this.y == null || a.this.E != 2 || a.this.B) {
                        return;
                    }
                    a.this.y.cancel(downloadMessage);
                }
            } catch (Exception e2) {
                aa.d("CampaignDownLoadTask", e2.getMessage());
            }
        }
    };

    public a(Context context, CampaignEx campaignEx, String str, int i2) {
        File file;
        int i3;
        File file2;
        this.f16891a = false;
        this.f16893c = 1;
        this.f16896f = 0;
        this.f16906p = 0L;
        this.I = false;
        this.Q = "";
        if (context == null && campaignEx == null) {
            return;
        }
        com.mbridge.msdk.c.e g2 = com.mbridge.msdk.c.f.a().g(com.mbridge.msdk.foundation.controller.b.d().h());
        if (g2 != null) {
            this.I = g2.f();
        }
        this.F = com.mbridge.msdk.foundation.same.a.D;
        this.G = com.mbridge.msdk.foundation.same.a.E;
        this.H = com.mbridge.msdk.foundation.same.a.C;
        this.f16909s = System.currentTimeMillis();
        this.f16902l = com.mbridge.msdk.foundation.controller.b.d().g();
        this.f16900j = campaignEx;
        this.f16901k = str;
        this.f16893c = i2;
        if (campaignEx != null) {
            this.f16904n = campaignEx.getVideoUrlEncode();
        }
        this.x = y.d(this.f16904n);
        this.f16905o = com.mbridge.msdk.foundation.same.b.e.b(com.mbridge.msdk.foundation.same.b.c.MBRIDGE_VC) + File.separator;
        this.f16907q = this.f16905o + this.x;
        this.f16891a = ac.a().a("u_n_d_r_r", false);
        aa.b("CampaignDownLoadTask", this.f16900j.getAppName() + " videoLocalPath:" + this.f16907q + " videoUrl: " + this.f16900j.getVideoUrlEncode() + " " + this.t);
        if (campaignEx != null) {
            this.Q = campaignEx.getCurrentLRid();
        }
        try {
            if (TextUtils.isEmpty(this.f16904n)) {
                return;
            }
            if (TextUtils.isEmpty(this.f16905o)) {
                file = null;
            } else {
                file = new File(this.f16905o);
                if (!file.exists()) {
                    file.mkdirs();
                }
            }
            if (file != null && file.exists() && ((file2 = this.D) == null || !file2.exists())) {
                File file3 = new File(file + "/.nomedia");
                this.D = file3;
                if (!file3.exists()) {
                    this.D.createNewFile();
                }
            }
            p a2 = p.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.b.d().g()));
            com.mbridge.msdk.foundation.entity.m a3 = a2.a(this.f16904n, "");
            if (a3 != null) {
                this.f16906p = a3.b();
                if (this.f16896f != 2) {
                    this.f16896f = a3.d();
                }
                if (this.f16896f == 1) {
                    this.f16896f = 2;
                }
                this.f16903m = a3.c();
                if (a3.a() > 0) {
                    this.f16909s = a3.a();
                }
                if (this.f16896f == 5) {
                    if (Objects.exists(new File(this.f16905o + this.x), this.f16905o, this.x)) {
                        this.f16907q = this.f16905o + this.x;
                    } else {
                        t();
                    }
                } else if (this.f16896f != 0) {
                    this.f16907q = this.f16905o + this.x;
                }
            } else {
                a2.a(this.f16904n, this.f16909s);
            }
            String str2 = this.f16904n;
            if (TextUtils.isEmpty(str2)) {
                this.f16899i.a("VideoUrl is NULL, Please check it.", "");
                return;
            }
            if (this.f16896f == 1) {
                aa.a("CampaignDownLoadTask", "Run : Task is RUNNING, Will return.");
                return;
            }
            if (this.f16896f == 5 && Utils.getDownloadRate(this.f16903m, this.f16906p) >= this.t) {
                aa.a("CampaignDownLoadTask", "Run : Video Done, Will callback.");
                com.mbridge.msdk.videocommon.listener.a aVar = this.f16898h;
                if (aVar != null) {
                    aVar.a(this.f16904n);
                }
                com.mbridge.msdk.videocommon.listener.a aVar2 = this.f16899i;
                if (aVar2 != null) {
                    aVar2.a(this.f16904n);
                }
                try {
                    File file4 = new File(this.f16907q);
                    if (Objects.exists(file4, this.f16905o, this.x) && file4.isFile()) {
                        file4.setLastModified(System.currentTimeMillis());
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    aa.d("CampaignDownLoadTask", e2.getMessage());
                    return;
                }
            }
            if (this.f16893c == 3) {
                aa.a("CampaignDownLoadTask", "Run : Dlnet is 3, Will callback.");
                a(0L, false, "");
                return;
            }
            try {
                i3 = b(this.f16900j);
            } catch (Exception unused) {
                i3 = 100;
            }
            if (i3 == 0) {
                com.mbridge.msdk.videocommon.listener.a aVar3 = this.f16898h;
                if (aVar3 != null) {
                    aVar3.a(this.f16904n);
                }
                com.mbridge.msdk.videocommon.listener.a aVar4 = this.f16899i;
                if (aVar4 != null) {
                    aVar4.a(this.f16904n);
                }
            }
            if (i3 != 100 && this.f16891a) {
                DownloadMessage downloadMessage = new DownloadMessage(new Object(), str2, this.x, i3, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_VIDEO);
                downloadMessage.setUseCronetDownload(e(this.f16900j));
                this.z = a(downloadMessage, this.R, this.S);
            }
            DownloadMessage downloadMessage2 = new DownloadMessage(new Object(), str2, this.x, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_VIDEO);
            downloadMessage2.setUseCronetDownload(e(this.f16900j));
            this.y = a(downloadMessage2, this.T, this.U);
        } catch (Exception e3) {
            aa.b("CampaignDownLoadTask", e3.getMessage());
        }
    }

    public final void a(boolean z) {
        this.M = z;
    }

    public final boolean a() {
        return this.M;
    }

    public final void b(boolean z) {
        this.N = z;
    }

    public final boolean b() {
        return this.N;
    }

    public final void c(boolean z) {
        this.O = z;
    }

    public final boolean c() {
        return this.O;
    }

    public final void d(boolean z) {
        this.P = z;
    }

    public final boolean d() {
        return this.P;
    }

    public final String e() {
        return this.f16904n;
    }

    public final void a(int i2) {
        this.f16893c = i2;
    }

    public final void b(int i2) {
        this.f16894d = i2;
    }

    public final boolean f() {
        return this.w;
    }

    public final void e(boolean z) {
        this.w = z;
    }

    public final long g() {
        return this.f16909s;
    }

    public final void f(boolean z) {
        this.f16908r = z;
    }

    public final String h() {
        return this.f16907q;
    }

    public final long i() {
        return this.f16903m;
    }

    public final int j() {
        return this.f16896f;
    }

    public final void a(int i2, int i3) {
        this.f16896f = i2;
        if (this.v == null) {
            this.v = p.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.b.d().g()));
        }
        this.v.a(this.f16904n, i3, i2);
    }

    public final CampaignEx k() {
        return this.f16900j;
    }

    public final void a(CampaignEx campaignEx) {
        this.f16900j = campaignEx;
        if (campaignEx != null) {
            this.Q = campaignEx.getCurrentLRid();
        }
    }

    public final void c(int i2) {
        aa.a("CampaignDownLoadTask", "set ready rate: " + i2);
        this.t = i2;
    }

    public final long l() {
        return this.f16906p;
    }

    public final void d(int i2) {
        this.C = i2;
    }

    public final void e(int i2) {
        this.E = i2;
    }

    private DownloadRequest<?> a(DownloadMessage downloadMessage, OnDownloadStateListener onDownloadStateListener, OnProgressStateListener onProgressStateListener) {
        return MBDownloadManager.getInstance().download(downloadMessage).withReadTimeout(this.F).withConnectTimeout(this.H).withWriteTimeout(this.G).withDownloadPriority(DownloadPriority.HIGH).withHttpRetryCounter(1).withDirectoryPathInternal(this.f16905o).withDownloadStateListener(onDownloadStateListener).withProgressStateListener(onProgressStateListener).with("do_us_fi_re", Boolean.toString(this.I)).with(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, this.Q).with("down_type", "4").build();
    }

    public final void a(long j2, boolean z, String str) {
        p pVar;
        aa.d("CampaignDownLoadTask", "setStateToDone ： mProgressSize " + this.f16906p + "  progressSize " + j2 + "  " + this.A + "%   FileSize : " + this.f16903m + "  " + this.f16900j.getAppName());
        if (this.t == 100 && this.f16893c != 3 && j2 != this.f16903m && !z) {
            File file = new File(this.f16907q);
            aa.d("CampaignDownLoadTask", "progressSize = " + j2 + " fileSize = " + this.f16903m + " " + z + " absFileSize = " + (Objects.exists(file, this.f16905o, this.x) ? file.length() : 0L));
            a("File size is not match witch download size.");
            return;
        }
        this.f16896f = 5;
        if (j2 == this.f16903m) {
            a(1, "", str);
        }
        long j3 = this.f16903m;
        if (j3 != 0 && (pVar = this.v) != null) {
            pVar.b(this.f16904n, j3);
        }
        this.f16892b = false;
        a(j2, this.f16896f);
    }

    public final void a(String str) {
        com.mbridge.msdk.videocommon.listener.a aVar = this.f16898h;
        if (aVar != null) {
            aVar.a(str, this.f16904n);
        }
        com.mbridge.msdk.videocommon.listener.a aVar2 = this.f16899i;
        if (aVar2 != null) {
            aVar2.a(str, this.f16904n);
        }
        aa.d("CampaignDownLoadTask", "Video download stop : " + str);
        if (this.f16896f == 4 || this.f16896f == 2 || this.f16896f == 5) {
            return;
        }
        this.f16896f = 4;
        CampaignEx campaignEx = this.f16900j;
        if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && this.f16900j.getRsIgnoreCheckRule().size() > 0 && this.f16900j.getRsIgnoreCheckRule().contains(0)) {
            aa.b("CampaignDownLoadTask", "Is not check video download status");
        } else {
            a(this.f16906p, this.f16896f);
        }
    }

    public final void m() {
        aa.d("CampaignDownLoadTask", "startForLoadRefactor()");
        try {
            if (TextUtils.isEmpty(this.f16904n)) {
                com.mbridge.msdk.videocommon.listener.a aVar = this.f16898h;
                if (aVar != null) {
                    aVar.a(this.f16904n);
                    return;
                }
                return;
            }
            if (this.f16904n != null) {
                aa.d("CampaignDownLoadTask", new URL(this.f16904n).getPath());
            }
            if (this.f16893c == 3) {
                aa.d("CampaignDownLoadTask", "startForLoadRefactor: Dlnet is 3, Will callback.");
                com.mbridge.msdk.videocommon.listener.a aVar2 = this.f16898h;
                if (aVar2 != null) {
                    aVar2.a(this.f16904n);
                    return;
                }
                return;
            }
            if (this.t == 0 && this.E == 2) {
                aa.d("CampaignDownLoadTask", "Can not start download because readyRate is 0 and videoCtnType is 2");
                com.mbridge.msdk.videocommon.listener.a aVar3 = this.f16898h;
                if (aVar3 != null) {
                    aVar3.a(this.f16904n);
                    return;
                }
                return;
            }
            try {
                if (this.f16896f == 5 && Utils.getDownloadRate(this.f16903m, this.f16906p) >= this.t) {
                    if (Objects.exists(new File(this.f16905o + this.x), this.f16905o, this.x)) {
                        this.f16907q = this.f16905o + this.x;
                        com.mbridge.msdk.videocommon.listener.a aVar4 = this.f16898h;
                        if (aVar4 != null) {
                            aVar4.a(this.f16904n);
                            return;
                        }
                        return;
                    }
                }
            } catch (Exception e2) {
                aa.d("CampaignDownLoadTask", "startForLoadRefactor: " + e2.getMessage());
            }
            boolean z = this.f16891a && this.E == 2 && this.t != 100;
            aa.d("CampaignDownLoadTask", "start: ready rate is " + this.t + " and video ctn type is " + this.E + " and isUseNewDownloadReadyRate " + z);
            if (z) {
                DownloadRequest downloadRequest = this.z;
                if (downloadRequest != null) {
                    downloadRequest.start();
                    return;
                }
                DownloadRequest downloadRequest2 = this.y;
                if (downloadRequest2 != null) {
                    downloadRequest2.start();
                    return;
                }
                return;
            }
            DownloadRequest downloadRequest3 = this.y;
            if (downloadRequest3 != null) {
                downloadRequest3.start();
                return;
            }
            DownloadRequest downloadRequest4 = this.z;
            if (downloadRequest4 != null) {
                downloadRequest4.start();
            }
        } catch (Throwable unused) {
            com.mbridge.msdk.videocommon.listener.a aVar5 = this.f16898h;
            if (aVar5 != null) {
                aVar5.a("VideoUrl is not illegal, Please check it.", "");
            }
        }
    }

    public final void n() {
        aa.d("CampaignDownLoadTask", "start()");
        try {
            if (TextUtils.isEmpty(this.f16904n)) {
                return;
            }
            if (this.f16904n != null) {
                aa.d("CampaignDownLoadTask", new URL(this.f16904n).getPath());
            }
            int i2 = this.t;
            if (i2 == 0 && this.E == 2) {
                aa.d("CampaignDownLoadTask", "Can not start download because readyRate is 0 and videoCtnType is 2");
                return;
            }
            boolean z = this.f16891a && this.E == 2 && i2 != 100;
            aa.d("CampaignDownLoadTask", "start: ready rate is " + this.t + " and video ctn type is " + this.E + " and isUseNewDownloadReadyRate " + z);
            if (z) {
                DownloadRequest downloadRequest = this.z;
                if (downloadRequest != null) {
                    downloadRequest.start();
                    return;
                }
                DownloadRequest downloadRequest2 = this.y;
                if (downloadRequest2 != null) {
                    downloadRequest2.start();
                    return;
                }
                return;
            }
            DownloadRequest downloadRequest3 = this.y;
            if (downloadRequest3 != null) {
                downloadRequest3.start();
                return;
            }
            DownloadRequest downloadRequest4 = this.z;
            if (downloadRequest4 != null) {
                downloadRequest4.start();
            }
        } catch (Throwable unused) {
            com.mbridge.msdk.videocommon.listener.a aVar = this.f16898h;
            if (aVar != null) {
                aVar.a("VideoUrl is not illegal, Please check it.", "");
            }
            com.mbridge.msdk.videocommon.listener.a aVar2 = this.f16899i;
            if (aVar2 != null) {
                aVar2.a("VideoUrl is not illegal, Please check it.", "");
            }
        }
    }

    private int b(CampaignEx campaignEx) {
        int c2;
        if (campaignEx == null) {
            return 100;
        }
        if (campaignEx.getReady_rate() != -1) {
            c2 = campaignEx.getReady_rate();
            aa.a("CampaignDownLoadTask", "ready_rate(campaign): " + c2);
        } else {
            c2 = c(campaignEx);
            aa.a("CampaignDownLoadTask", "ready_rate(reward_unit_setting): " + c2);
        }
        try {
            return Math.max(c2, 0);
        } catch (Exception unused) {
            return 100;
        }
    }

    private int c(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return 100;
        }
        try {
            if (campaignEx.getAdType() == 298) {
                if (this.J == null) {
                    this.J = com.mbridge.msdk.c.f.a().c(com.mbridge.msdk.foundation.controller.b.d().h(), this.f16901k);
                }
                return this.J.f();
            }
            if (campaignEx.getAdType() == 42) {
                if (this.L == null) {
                    this.L = com.mbridge.msdk.c.f.a().e(com.mbridge.msdk.foundation.controller.b.d().h(), this.f16901k);
                }
                return d((CampaignEx) null);
            }
            if (this.K == null) {
                this.K = com.mbridge.msdk.videocommon.d.b.a().a(com.mbridge.msdk.foundation.controller.b.d().h(), this.f16901k, false);
            }
            return this.K.r();
        } catch (Throwable th) {
            aa.b("CampaignDownLoadTask", th.getMessage(), th);
            return 100;
        }
    }

    private int d(CampaignEx campaignEx) {
        try {
            com.mbridge.msdk.c.h hVar = this.L;
            if (hVar != null) {
                return hVar.f();
            }
            return 100;
        } catch (Exception unused) {
            return 100;
        }
    }

    public final void o() {
        boolean z = true;
        try {
            this.B = true;
            if (this.E == 1) {
                aa.d("CampaignDownLoadTask", "Can not call resume(), because videoCtnType = " + this.E);
                return;
            }
            if (this.f16893c == 3) {
                aa.d("CampaignDownLoadTask", "Can not call resume(), because dlnet = " + this.f16893c);
                return;
            }
            aa.d("CampaignDownLoadTask", "resume()");
            if (!this.f16891a || this.E != 2 || this.t == 100) {
                z = false;
            }
            aa.d("CampaignDownLoadTask", "resume: ready rate is " + this.t + " and video ctn type is " + this.E + " and isUseNewDownloadReadyRate " + z);
            DownloadMessage downloadMessage = new DownloadMessage(new Object(), this.f16904n, this.x, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_VIDEO);
            downloadMessage.setUseCronetDownload(e(this.f16900j));
            if (z) {
                DownloadRequest<?> a2 = a(downloadMessage, this.R, this.S);
                this.z = a2;
                a2.start();
            } else {
                DownloadRequest<?> a3 = a(downloadMessage, this.T, this.U);
                this.y = a3;
                a3.start();
            }
            c(f(2));
        } catch (Exception e2) {
            aa.d("CampaignDownLoadTask", e2.getMessage());
        }
    }

    public final void b(String str) {
        u();
        a(2, str, "");
        this.f16896f = 4;
    }

    public final void a(d dVar) {
        CopyOnWriteArrayList<d> copyOnWriteArrayList = this.f16897g;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(dVar);
        }
    }

    public final String p() {
        String str = "";
        if (this.f16893c == 3) {
            return "";
        }
        String str2 = this.f16905o + this.x;
        File file = new File(str2);
        try {
            if (!Objects.exists(file, this.f16905o, this.x)) {
                str = "file is not exist ";
            } else if (!file.isFile()) {
                str = "file is not file ";
            } else if (!file.canRead()) {
                str = "file can not read ";
            } else if (file.length() > 0) {
                this.f16907q = str2;
            } else {
                str = "file length is 0 ";
            }
        } catch (Throwable th) {
            aa.d("CampaignDownLoadTask", th.getMessage());
            str = th.getMessage();
        }
        if (this.f16896f == 5 && !TextUtils.isEmpty(str)) {
            t();
        }
        return str;
    }

    public final void a(com.mbridge.msdk.videocommon.listener.a aVar) {
        this.f16898h = aVar;
    }

    public final void b(com.mbridge.msdk.videocommon.listener.a aVar) {
        this.f16899i = aVar;
    }

    private void a(long j2, int i2) {
        this.f16906p = j2;
        int i3 = this.t;
        if (100 * j2 >= i3 * this.f16903m && !this.u && i2 != 4) {
            if (i3 == 100 && i2 != 5) {
                this.f16896f = 5;
                return;
            }
            this.u = true;
            aa.d("CampaignDownLoadTask", "UpdateListener : state: " + i2 + " progress : " + j2);
            String p2 = p();
            if (TextUtils.isEmpty(p2)) {
                com.mbridge.msdk.videocommon.listener.a aVar = this.f16898h;
                if (aVar != null) {
                    aVar.a(this.f16904n);
                }
                com.mbridge.msdk.videocommon.listener.a aVar2 = this.f16899i;
                if (aVar2 != null) {
                    aVar2.a(this.f16904n);
                }
            } else {
                com.mbridge.msdk.videocommon.listener.a aVar3 = this.f16898h;
                if (aVar3 != null) {
                    aVar3.a("file is not effective " + p2, this.f16904n);
                }
                com.mbridge.msdk.videocommon.listener.a aVar4 = this.f16899i;
                if (aVar4 != null) {
                    aVar4.a("file is not effective " + p2, this.f16904n);
                }
            }
        }
        if (!this.f16892b && j2 > 0) {
            this.f16892b = true;
            if (this.v == null) {
                this.v = p.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.b.d().g()));
            }
            this.v.a(this.f16904n, j2, this.f16896f);
        }
        CopyOnWriteArrayList<d> copyOnWriteArrayList = this.f16897g;
        if (copyOnWriteArrayList != null) {
            Iterator<d> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                d next = it.next();
                if (next != null) {
                    next.a(j2, i2);
                }
            }
        }
    }

    public final void q() {
        if (this.f16897g != null) {
            this.f16897g = null;
        }
    }

    private void t() {
        if (this.v == null) {
            this.v = p.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.b.d().g()));
        }
        try {
            try {
                this.v.b(this.f16904n);
                if (!ac.a().a("r_d_v_b_l", true)) {
                    File file = new File(this.f16907q);
                    if (file.exists() && file.isFile()) {
                        file.delete();
                    }
                }
            } catch (Throwable unused) {
                aa.d("CampaignDownLoadTask", "del DB or file failed");
            }
        } finally {
            this.f16896f = 0;
        }
    }

    public final void r() {
        CampaignEx campaignEx;
        try {
            try {
                t();
                campaignEx = this.f16900j;
            } catch (Exception unused) {
                aa.d("CampaignDownLoadTask", "del file is failed");
            }
            if (campaignEx == null || campaignEx.getPlayable_ads_without_video() != 2) {
                com.mbridge.msdk.videocommon.a.a a2 = com.mbridge.msdk.videocommon.a.a.a();
                if (a2 != null) {
                    a2.a(this.f16900j);
                }
            }
        } finally {
            this.f16896f = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        try {
            Class<?> cls = Class.forName("com.mbridge.msdk.reward.b.a");
            cls.getMethod("insertExcludeId", String.class, CampaignEx.class).invoke(cls.newInstance(), this.f16901k, this.f16900j);
            Class<?> cls2 = Class.forName("com.mbridge.msdk.mbnative.controller.NativeController");
            cls2.getMethod("insertExcludeId", String.class, CampaignEx.class).invoke(cls2.newInstance(), this.f16901k, this.f16900j);
        } catch (Exception e2) {
            aa.d("CampaignDownLoadTask", e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, String str, String str2) {
        int i3;
        com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n(this.f16902l, this.f16900j, i2, Long.toString(this.f16909s != 0 ? System.currentTimeMillis() - this.f16909s : 0L), this.f16903m, this.C);
        nVar.r(this.f16900j.getId());
        nVar.e(this.f16900j.getVideoUrlEncode());
        nVar.t(str);
        nVar.n(this.f16900j.getRequestId());
        nVar.o(this.f16900j.getCurrentLRid());
        nVar.p(this.f16900j.getRequestIdNotice());
        nVar.q(this.f16901k);
        nVar.m(str2);
        try {
            i3 = this.C;
        } catch (Exception unused) {
        }
        if (i3 != 94 && i3 != 287) {
            if (i3 == 296) {
                if (ac.a().a("r_l_b_m_t_b", false)) {
                    a(nVar, this.f16900j);
                    com.mbridge.msdk.foundation.same.report.m.a().a(nVar, this.f16900j);
                    return;
                }
            } else {
                q.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.b.d().g())).a(nVar);
            }
        }
        if (ac.a().a("r_l_b_m_t_r_i", true)) {
            a(nVar, this.f16900j);
            com.mbridge.msdk.foundation.same.report.m.a().a(nVar, this.f16900j);
            return;
        }
        q.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.b.d().g())).a(nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (com.mbridge.msdk.foundation.same.report.k.a().c()) {
                com.mbridge.msdk.foundation.same.report.k.a().a(str);
                return;
            }
            com.mbridge.msdk.foundation.same.report.d.a aVar = new com.mbridge.msdk.foundation.same.report.d.a(com.mbridge.msdk.foundation.controller.b.d().g());
            com.mbridge.msdk.foundation.same.net.h.d a2 = com.mbridge.msdk.foundation.same.report.q.a(str, com.mbridge.msdk.foundation.controller.b.d().g(), this.f16901k);
            CampaignEx campaignEx = this.f16900j;
            if (campaignEx != null && campaignEx.getAdType() != 42) {
                a2.a("r_stid", com.mbridge.msdk.videocommon.d.b.a().b().b());
            }
            aVar.post(0, com.mbridge.msdk.foundation.same.net.g.d.a().f13865a, a2, null);
        } catch (Exception e2) {
            aa.d("CampaignDownLoadTask", e2.getMessage());
        }
    }

    public final String s() {
        try {
            File file = new File(this.f16907q);
            if (Objects.exists(file, this.f16905o, this.x) && file.isFile()) {
                return this.f16907q;
            }
        } catch (Exception e2) {
            aa.d("CampaignDownLoadTask", e2.getMessage());
        }
        return this.f16904n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String f(int i2) {
        if (this.f16900j == null || TextUtils.isEmpty(this.f16901k) || TextUtils.isEmpty(this.f16900j.getRequestId()) || TextUtils.isEmpty(this.f16900j.getVideoUrlEncode())) {
            return "";
        }
        return "key=2000077&unit_id=" + this.f16901k + "&rid=" + this.f16900j.getRequestId() + "&rid_n=" + this.f16900j.getRequestIdNotice() + "&package_name=" + com.mbridge.msdk.foundation.controller.b.d().b() + "&app_id=" + com.mbridge.msdk.foundation.controller.b.d().h() + "&video_url=" + URLEncoder.encode(this.f16900j.getVideoUrlEncode()) + "&process_size=" + this.f16906p + "&file_size=" + this.f16903m + "&ready_rate=" + this.t + "&cd_rate=" + this.f16894d + "&cid=" + this.f16900j.getId() + "&type=" + this.f16896f + "&video_download_status=" + i2;
    }

    private static void a(com.mbridge.msdk.foundation.entity.n nVar, CampaignEx campaignEx) {
        try {
            com.mbridge.msdk.videocommon.d.c a2 = com.mbridge.msdk.videocommon.d.b.a().a(com.mbridge.msdk.foundation.controller.b.d().h(), campaignEx.getCampaignUnitId());
            if (a2 != null) {
                nVar.l(a2.l());
            }
            com.mbridge.msdk.videocommon.d.a b2 = com.mbridge.msdk.videocommon.d.b.a().b();
            if (b2 != null) {
                nVar.k(b2.c());
            }
        } catch (Exception e2) {
            aa.d("CampaignDownLoadTask", e2.getMessage());
        }
    }

    private int e(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return 0;
        }
        try {
            if (campaignEx.getAabEntity() != null) {
                return campaignEx.getAabEntity().h3c;
            }
            return 0;
        } catch (Throwable th) {
            aa.d("CampaignDownLoadTask", th.getMessage());
            return 0;
        }
    }
}
