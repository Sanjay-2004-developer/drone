package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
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
import com.mbridge.msdk.foundation.entity.C7600m;
import com.mbridge.msdk.foundation.entity.C7601n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7554p;
import com.mbridge.msdk.foundation.p337db.C7555q;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.same.p340b.C7614e;
import com.mbridge.msdk.foundation.same.p340b.EnumC7612c;
import com.mbridge.msdk.foundation.same.report.C7695k;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.same.report.p356d.C7687a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7714ac;
import com.mbridge.msdk.foundation.tools.C7750y;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p312c.C7356h;
import com.mbridge.msdk.videocommon.listener.InterfaceC8536a;
import com.mbridge.msdk.videocommon.p420a.C8512a;
import com.mbridge.msdk.videocommon.p423d.C8519a;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import com.mbridge.msdk.videocommon.p423d.C8521c;
import java.io.File;
import java.io.Serializable;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: CampaignDownLoadTask.java */
/* renamed from: com.mbridge.msdk.videocommon.download.a */
/* loaded from: classes4.dex */
public final class C8522a implements Serializable {

    /* renamed from: A */
    private int f24427A;

    /* renamed from: B */
    private boolean f24428B;

    /* renamed from: C */
    private int f24429C;

    /* renamed from: D */
    private File f24430D;

    /* renamed from: F */
    private int f24432F;

    /* renamed from: G */
    private int f24433G;

    /* renamed from: H */
    private int f24434H;

    /* renamed from: I */
    private boolean f24435I;

    /* renamed from: J */
    private C7356h f24436J;

    /* renamed from: K */
    private C8521c f24437K;

    /* renamed from: L */
    private C7356h f24438L;

    /* renamed from: Q */
    private String f24443Q;

    /* renamed from: a */
    private boolean f24448a;

    /* renamed from: c */
    private int f24450c;

    /* renamed from: d */
    private int f24451d;

    /* renamed from: f */
    private volatile int f24453f;

    /* renamed from: h */
    private InterfaceC8536a f24455h;

    /* renamed from: i */
    private InterfaceC8536a f24456i;

    /* renamed from: j */
    private CampaignEx f24457j;

    /* renamed from: k */
    private String f24458k;

    /* renamed from: l */
    private Context f24459l;

    /* renamed from: m */
    private long f24460m;

    /* renamed from: n */
    private String f24461n;

    /* renamed from: o */
    private String f24462o;

    /* renamed from: p */
    private long f24463p;

    /* renamed from: q */
    private String f24464q;

    /* renamed from: s */
    private long f24466s;

    /* renamed from: v */
    private C7554p f24469v;

    /* renamed from: x */
    private String f24471x;

    /* renamed from: y */
    private DownloadRequest f24472y;

    /* renamed from: z */
    private DownloadRequest f24473z;

    /* renamed from: b */
    private boolean f24449b = false;

    /* renamed from: e */
    private boolean f24452e = false;

    /* renamed from: g */
    private CopyOnWriteArrayList<InterfaceC8525d> f24454g = new CopyOnWriteArrayList<>();

    /* renamed from: r */
    private boolean f24465r = false;

    /* renamed from: t */
    private int f24467t = 100;

    /* renamed from: u */
    private boolean f24468u = false;

    /* renamed from: w */
    private boolean f24470w = false;

    /* renamed from: E */
    private int f24431E = 1;

    /* renamed from: M */
    private boolean f24439M = false;

    /* renamed from: N */
    private boolean f24440N = false;

    /* renamed from: O */
    private boolean f24441O = false;

    /* renamed from: P */
    private boolean f24442P = false;

    /* renamed from: R */
    private OnDownloadStateListener f24444R = new OnDownloadStateListener() { // from class: com.mbridge.msdk.videocommon.download.a.1
        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onCancelDownload(DownloadMessage downloadMessage) {
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onDownloadStart(DownloadMessage downloadMessage) {
            try {
                C8522a.this.f24453f = 1;
                if (C8522a.this.f24469v == null) {
                    C8522a.this.f24469v = C7554p.m25381a(C7546h.m25341a(C7535b.m25216d().m25238g()));
                }
                C8522a.this.f24469v.m25383a(C8522a.this.f24457j, C8522a.this.f24460m, C8522a.this.f24464q, C8522a.this.f24453f);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26198d("CampaignDownLoadTask", e2.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onDownloadComplete(DownloadMessage downloadMessage) {
            try {
                if (C8522a.this.f24469v == null) {
                    C8522a.this.f24469v = C7554p.m25381a(C7546h.m25341a(C7535b.m25216d().m25238g()));
                }
                C8522a.this.f24469v.m25384a(C8522a.this.f24461n, C8522a.this.f24463p, 5);
                String str = "";
                if (downloadMessage != null) {
                    try {
                        str = (String) downloadMessage.getExtra("responseHeaders");
                    } catch (Throwable th) {
                        C7712aa.m26198d("CampaignDownLoadTask", th.getMessage());
                    }
                }
                C8522a c8522a = C8522a.this;
                c8522a.m28879a(c8522a.f24463p, false, str);
                C8522a c8522a2 = C8522a.this;
                String m28863f = c8522a2.m28863f(c8522a2.f24427A == 100 ? 3 : 1);
                if (TextUtils.isEmpty(m28863f)) {
                    return;
                }
                C8522a.this.m28858c(m28863f);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26198d("CampaignDownLoadTask", e2.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onDownloadError(DownloadMessage downloadMessage, DownloadError downloadError) {
            try {
                if (C8522a.this.f24473z == null || C8522a.this.f24473z.getStatus() == DownloadStatus.CANCELLED) {
                    return;
                }
                String str = "Video Download Error";
                if (downloadError != null && downloadError.getException() != null) {
                    str = downloadError.getException().getMessage();
                }
                C8522a.this.m28876u();
                C8522a.this.m28845a(3, str, "");
                C8522a.this.m28883a(str);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26198d("CampaignDownLoadTask", e2.getMessage());
                }
            }
        }
    };

    /* renamed from: S */
    private OnProgressStateListener f24445S = new OnProgressStateListener() { // from class: com.mbridge.msdk.videocommon.download.a.2
        @Override // com.mbridge.msdk.foundation.download.OnProgressStateListener
        public final void onProgress(DownloadMessage downloadMessage, DownloadProgress downloadProgress) {
            try {
                C8522a.this.f24463p = downloadProgress.getCurrent();
                C8522a.this.f24460m = downloadProgress.getTotal();
                C8522a.this.f24427A = downloadProgress.getCurrentDownloadRate();
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26198d("CampaignDownLoadTask", e2.getMessage());
                }
            }
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26198d("CampaignDownLoadTask", "name：" + C8522a.this.f24457j.getAppName() + " Rate : " + downloadProgress.getCurrentDownloadRate() + " ReadyRate & cdRate: " + C8522a.this.f24467t + " - " + C8522a.this.f24451d + " total & current: " + downloadProgress.getTotal() + " - " + downloadProgress.getCurrent());
            }
        }
    };

    /* renamed from: T */
    private OnDownloadStateListener f24446T = new OnDownloadStateListener() { // from class: com.mbridge.msdk.videocommon.download.a.3
        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onCancelDownload(DownloadMessage downloadMessage) {
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onDownloadStart(DownloadMessage downloadMessage) {
            C8522a.this.f24453f = 1;
            if (C8522a.this.f24469v == null) {
                C8522a.this.f24469v = C7554p.m25381a(C7546h.m25341a(C7535b.m25216d().m25238g()));
            }
            C8522a.this.f24469v.m25383a(C8522a.this.f24457j, C8522a.this.f24460m, C8522a.this.f24464q, C8522a.this.f24453f);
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
                com.mbridge.msdk.videocommon.download.a r1 = com.mbridge.msdk.videocommon.download.C8522a.this     // Catch: java.lang.Exception -> L97
                long r3 = com.mbridge.msdk.videocommon.download.C8522a.m28865g(r1)     // Catch: java.lang.Exception -> L97
                r2.append(r3)     // Catch: java.lang.Exception -> L97
                java.lang.String r1 = "    "
                r2.append(r1)     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.videocommon.download.a r1 = com.mbridge.msdk.videocommon.download.C8522a.this     // Catch: java.lang.Exception -> L97
                long r3 = com.mbridge.msdk.videocommon.download.C8522a.m28857c(r1)     // Catch: java.lang.Exception -> L97
                r2.append(r3)     // Catch: java.lang.Exception -> L97
                java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r0, r1)     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.videocommon.download.a r1 = com.mbridge.msdk.videocommon.download.C8522a.this     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.foundation.db.p r1 = com.mbridge.msdk.videocommon.download.C8522a.m28842a(r1)     // Catch: java.lang.Exception -> L97
                if (r1 != 0) goto L44
                com.mbridge.msdk.videocommon.download.a r1 = com.mbridge.msdk.videocommon.download.C8522a.this     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.foundation.controller.b r2 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()     // Catch: java.lang.Exception -> L97
                android.content.Context r2 = r2.m25238g()     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.foundation.db.h r2 = com.mbridge.msdk.foundation.p337db.C7546h.m25341a(r2)     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.foundation.db.p r2 = com.mbridge.msdk.foundation.p337db.C7554p.m25381a(r2)     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.videocommon.download.C8522a.m28843a(r1, r2)     // Catch: java.lang.Exception -> L97
            L44:
                com.mbridge.msdk.videocommon.download.a r1 = com.mbridge.msdk.videocommon.download.C8522a.this     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.foundation.db.p r1 = com.mbridge.msdk.videocommon.download.C8522a.m28842a(r1)     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.videocommon.download.a r2 = com.mbridge.msdk.videocommon.download.C8522a.this     // Catch: java.lang.Exception -> L97
                java.lang.String r2 = com.mbridge.msdk.videocommon.download.C8522a.m28864f(r2)     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.videocommon.download.a r3 = com.mbridge.msdk.videocommon.download.C8522a.this     // Catch: java.lang.Exception -> L97
                long r3 = com.mbridge.msdk.videocommon.download.C8522a.m28865g(r3)     // Catch: java.lang.Exception -> L97
                r5 = 5
                r1.m25384a(r2, r3, r5)     // Catch: java.lang.Exception -> L97
                java.lang.String r1 = ""
                if (r8 == 0) goto L79
                java.lang.String r2 = "responseHeaders"
                java.lang.Object r8 = r8.getExtra(r2)     // Catch: java.lang.Throwable -> L6d
                java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> L6d
                com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r0, r8)     // Catch: java.lang.Throwable -> L6b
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
                com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r0, r1)     // Catch: java.lang.Exception -> L97
                goto L7a
            L79:
                r8 = r1
            L7a:
                com.mbridge.msdk.videocommon.download.a r1 = com.mbridge.msdk.videocommon.download.C8522a.this     // Catch: java.lang.Exception -> L97
                long r2 = com.mbridge.msdk.videocommon.download.C8522a.m28865g(r1)     // Catch: java.lang.Exception -> L97
                r4 = 1
                r1.m28879a(r2, r4, r8)     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.videocommon.download.a r8 = com.mbridge.msdk.videocommon.download.C8522a.this     // Catch: java.lang.Exception -> L97
                r1 = 3
                java.lang.String r8 = com.mbridge.msdk.videocommon.download.C8522a.m28854b(r8, r1)     // Catch: java.lang.Exception -> L97
                boolean r1 = android.text.TextUtils.isEmpty(r8)     // Catch: java.lang.Exception -> L97
                if (r1 != 0) goto L9f
                com.mbridge.msdk.videocommon.download.a r1 = com.mbridge.msdk.videocommon.download.C8522a.this     // Catch: java.lang.Exception -> L97
                com.mbridge.msdk.videocommon.download.C8522a.m28849a(r1, r8)     // Catch: java.lang.Exception -> L97
                goto L9f
            L97:
                r8 = move-exception
                java.lang.String r8 = r8.getMessage()
                com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r0, r8)
            L9f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.download.C8522a.AnonymousClass3.onDownloadComplete(com.mbridge.msdk.foundation.download.DownloadMessage):void");
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onDownloadError(DownloadMessage downloadMessage, DownloadError downloadError) {
            if (C8522a.this.f24472y == null || C8522a.this.f24472y.getStatus() == DownloadStatus.CANCELLED) {
                return;
            }
            String message = (downloadError == null || downloadError.getException() == null) ? "Video Download Error" : downloadError.getException().getMessage();
            C8522a.this.m28876u();
            C8522a.this.m28845a(3, message, "");
            C8522a.this.m28883a(message);
        }
    };

    /* renamed from: U */
    private OnProgressStateListener f24447U = new OnProgressStateListener() { // from class: com.mbridge.msdk.videocommon.download.a.4
        @Override // com.mbridge.msdk.foundation.download.OnProgressStateListener
        public final void onProgress(DownloadMessage downloadMessage, DownloadProgress downloadProgress) {
            try {
                C8522a.this.f24463p = downloadProgress.getCurrent();
                C8522a.this.f24460m = downloadProgress.getTotal();
                C8522a.this.f24427A = downloadProgress.getCurrentDownloadRate();
                if (C8522a.this.f24467t != 100 && downloadProgress.getCurrentDownloadRate() >= C8522a.this.f24467t) {
                    C7712aa.m26198d("CampaignDownLoadTask", "Rate : " + downloadProgress.getCurrentDownloadRate() + " ReadyRate & cdRate = " + C8522a.this.f24467t + " " + C8522a.this.f24451d);
                    if (C8522a.this.f24452e) {
                        return;
                    }
                    C8522a.this.f24452e = true;
                    if (!C8522a.this.f24428B) {
                        C8522a c8522a = C8522a.this;
                        c8522a.m28858c(c8522a.m28863f(1));
                        C8522a.this.m28879a(downloadProgress.getCurrent(), false, "");
                    }
                    if (C8522a.this.f24472y == null || C8522a.this.f24431E != 2 || C8522a.this.f24428B) {
                        return;
                    }
                    C8522a.this.f24472y.cancel(downloadMessage);
                }
            } catch (Exception e2) {
                C7712aa.m26198d("CampaignDownLoadTask", e2.getMessage());
            }
        }
    };

    public C8522a(Context context, CampaignEx campaignEx, String str, int i2) {
        File file;
        int i3;
        File file2;
        this.f24448a = false;
        this.f24450c = 1;
        this.f24453f = 0;
        this.f24463p = 0L;
        this.f24435I = false;
        this.f24443Q = "";
        if (context == null && campaignEx == null) {
            return;
        }
        C7353e m24403g = C7354f.m24384a().m24403g(C7535b.m25216d().m25239h());
        if (m24403g != null) {
            this.f24435I = m24403g.m24332f();
        }
        this.f24432F = C7604a.f20475D;
        this.f24433G = C7604a.f20476E;
        this.f24434H = C7604a.f20474C;
        this.f24466s = System.currentTimeMillis();
        this.f24459l = C7535b.m25216d().m25238g();
        this.f24457j = campaignEx;
        this.f24458k = str;
        this.f24450c = i2;
        if (campaignEx != null) {
            this.f24461n = campaignEx.getVideoUrlEncode();
        }
        this.f24471x = C7750y.m26489d(this.f24461n);
        this.f24462o = C7614e.m25687b(EnumC7612c.MBRIDGE_VC) + File.separator;
        this.f24464q = this.f24462o + this.f24471x;
        this.f24448a = C7714ac.m26204a().m26215a("u_n_d_r_r", false);
        C7712aa.m26195b("CampaignDownLoadTask", this.f24457j.getAppName() + " videoLocalPath:" + this.f24464q + " videoUrl: " + this.f24457j.getVideoUrlEncode() + " " + this.f24467t);
        if (campaignEx != null) {
            this.f24443Q = campaignEx.getCurrentLRid();
        }
        try {
            if (TextUtils.isEmpty(this.f24461n)) {
                return;
            }
            if (TextUtils.isEmpty(this.f24462o)) {
                file = null;
            } else {
                file = new File(this.f24462o);
                if (!file.exists()) {
                    file.mkdirs();
                }
            }
            if (file != null && file.exists() && ((file2 = this.f24430D) == null || !file2.exists())) {
                File file3 = new File(file + "/.nomedia");
                this.f24430D = file3;
                if (!file3.exists()) {
                    this.f24430D.createNewFile();
                }
            }
            C7554p m25381a = C7554p.m25381a(C7546h.m25341a(C7535b.m25216d().m25238g()));
            C7600m m25386a = m25381a.m25386a(this.f24461n, "");
            if (m25386a != null) {
                this.f24463p = m25386a.m25577b();
                if (this.f24453f != 2) {
                    this.f24453f = m25386a.m25582d();
                }
                if (this.f24453f == 1) {
                    this.f24453f = 2;
                }
                this.f24460m = m25386a.m25581c();
                if (m25386a.m25573a() > 0) {
                    this.f24466s = m25386a.m25573a();
                }
                if (this.f24453f == 5) {
                    if (Objects.exists(new File(this.f24462o + this.f24471x), this.f24462o, this.f24471x)) {
                        this.f24464q = this.f24462o + this.f24471x;
                    } else {
                        m28875t();
                    }
                } else if (this.f24453f != 0) {
                    this.f24464q = this.f24462o + this.f24471x;
                }
            } else {
                m25381a.m25387a(this.f24461n, this.f24466s);
            }
            String str2 = this.f24461n;
            if (TextUtils.isEmpty(str2)) {
                this.f24456i.mo24040a("VideoUrl is NULL, Please check it.", "");
                return;
            }
            if (this.f24453f == 1) {
                C7712aa.m26192a("CampaignDownLoadTask", "Run : Task is RUNNING, Will return.");
                return;
            }
            if (this.f24453f == 5 && Utils.getDownloadRate(this.f24460m, this.f24463p) >= this.f24467t) {
                C7712aa.m26192a("CampaignDownLoadTask", "Run : Video Done, Will callback.");
                InterfaceC8536a interfaceC8536a = this.f24455h;
                if (interfaceC8536a != null) {
                    interfaceC8536a.mo24039a(this.f24461n);
                }
                InterfaceC8536a interfaceC8536a2 = this.f24456i;
                if (interfaceC8536a2 != null) {
                    interfaceC8536a2.mo24039a(this.f24461n);
                }
                try {
                    File file4 = new File(this.f24464q);
                    if (Objects.exists(file4, this.f24462o, this.f24471x) && file4.isFile()) {
                        file4.setLastModified(System.currentTimeMillis());
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    C7712aa.m26198d("CampaignDownLoadTask", e2.getMessage());
                    return;
                }
            }
            if (this.f24450c == 3) {
                C7712aa.m26192a("CampaignDownLoadTask", "Run : Dlnet is 3, Will callback.");
                m28879a(0L, false, "");
                return;
            }
            try {
                i3 = m28851b(this.f24457j);
            } catch (Exception unused) {
                i3 = 100;
            }
            if (i3 == 0) {
                InterfaceC8536a interfaceC8536a3 = this.f24455h;
                if (interfaceC8536a3 != null) {
                    interfaceC8536a3.mo24039a(this.f24461n);
                }
                InterfaceC8536a interfaceC8536a4 = this.f24456i;
                if (interfaceC8536a4 != null) {
                    interfaceC8536a4.mo24039a(this.f24461n);
                }
            }
            if (i3 != 100 && this.f24448a) {
                DownloadMessage downloadMessage = new DownloadMessage(new Object(), str2, this.f24471x, i3, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_VIDEO);
                downloadMessage.setUseCronetDownload(m28861e(this.f24457j));
                this.f24473z = m28844a(downloadMessage, this.f24444R, this.f24445S);
            }
            DownloadMessage downloadMessage2 = new DownloadMessage(new Object(), str2, this.f24471x, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_VIDEO);
            downloadMessage2.setUseCronetDownload(m28861e(this.f24457j));
            this.f24472y = m28844a(downloadMessage2, this.f24446T, this.f24447U);
        } catch (Exception e3) {
            C7712aa.m26195b("CampaignDownLoadTask", e3.getMessage());
        }
    }

    /* renamed from: a */
    public final void m28884a(boolean z) {
        this.f24439M = z;
    }

    /* renamed from: a */
    public final boolean m28885a() {
        return this.f24439M;
    }

    /* renamed from: b */
    public final void m28889b(boolean z) {
        this.f24440N = z;
    }

    /* renamed from: b */
    public final boolean m28890b() {
        return this.f24440N;
    }

    /* renamed from: c */
    public final void m28892c(boolean z) {
        this.f24441O = z;
    }

    /* renamed from: c */
    public final boolean m28893c() {
        return this.f24441O;
    }

    /* renamed from: d */
    public final void m28895d(boolean z) {
        this.f24442P = z;
    }

    /* renamed from: d */
    public final boolean m28896d() {
        return this.f24442P;
    }

    /* renamed from: e */
    public final String m28897e() {
        return this.f24461n;
    }

    /* renamed from: a */
    public final void m28877a(int i2) {
        this.f24450c = i2;
    }

    /* renamed from: b */
    public final void m28886b(int i2) {
        this.f24451d = i2;
    }

    /* renamed from: f */
    public final boolean m28901f() {
        return this.f24470w;
    }

    /* renamed from: e */
    public final void m28899e(boolean z) {
        this.f24470w = z;
    }

    /* renamed from: g */
    public final long m28902g() {
        return this.f24466s;
    }

    /* renamed from: f */
    public final void m28900f(boolean z) {
        this.f24465r = z;
    }

    /* renamed from: h */
    public final String m28903h() {
        return this.f24464q;
    }

    /* renamed from: i */
    public final long m28904i() {
        return this.f24460m;
    }

    /* renamed from: j */
    public final int m28905j() {
        return this.f24453f;
    }

    /* renamed from: a */
    public final void m28878a(int i2, int i3) {
        this.f24453f = i2;
        if (this.f24469v == null) {
            this.f24469v = C7554p.m25381a(C7546h.m25341a(C7535b.m25216d().m25238g()));
        }
        this.f24469v.m25384a(this.f24461n, i3, i2);
    }

    /* renamed from: k */
    public final CampaignEx m28906k() {
        return this.f24457j;
    }

    /* renamed from: a */
    public final void m28880a(CampaignEx campaignEx) {
        this.f24457j = campaignEx;
        if (campaignEx != null) {
            this.f24443Q = campaignEx.getCurrentLRid();
        }
    }

    /* renamed from: c */
    public final void m28891c(int i2) {
        C7712aa.m26192a("CampaignDownLoadTask", "set ready rate: " + i2);
        this.f24467t = i2;
    }

    /* renamed from: l */
    public final long m28907l() {
        return this.f24463p;
    }

    /* renamed from: d */
    public final void m28894d(int i2) {
        this.f24429C = i2;
    }

    /* renamed from: e */
    public final void m28898e(int i2) {
        this.f24431E = i2;
    }

    /* renamed from: a */
    private DownloadRequest<?> m28844a(DownloadMessage downloadMessage, OnDownloadStateListener onDownloadStateListener, OnProgressStateListener onProgressStateListener) {
        return MBDownloadManager.getInstance().download(downloadMessage).withReadTimeout(this.f24432F).withConnectTimeout(this.f24434H).withWriteTimeout(this.f24433G).withDownloadPriority(DownloadPriority.HIGH).withHttpRetryCounter(1).withDirectoryPathInternal(this.f24462o).withDownloadStateListener(onDownloadStateListener).withProgressStateListener(onProgressStateListener).with("do_us_fi_re", Boolean.toString(this.f24435I)).with(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, this.f24443Q).with("down_type", "4").build();
    }

    /* renamed from: a */
    public final void m28879a(long j2, boolean z, String str) {
        C7554p c7554p;
        C7712aa.m26198d("CampaignDownLoadTask", "setStateToDone ： mProgressSize " + this.f24463p + "  progressSize " + j2 + "  " + this.f24427A + "%   FileSize : " + this.f24460m + "  " + this.f24457j.getAppName());
        if (this.f24467t == 100 && this.f24450c != 3 && j2 != this.f24460m && !z) {
            File file = new File(this.f24464q);
            C7712aa.m26198d("CampaignDownLoadTask", "progressSize = " + j2 + " fileSize = " + this.f24460m + " " + z + " absFileSize = " + (Objects.exists(file, this.f24462o, this.f24471x) ? file.length() : 0L));
            m28883a("File size is not match witch download size.");
            return;
        }
        this.f24453f = 5;
        if (j2 == this.f24460m) {
            m28845a(1, "", str);
        }
        long j3 = this.f24460m;
        if (j3 != 0 && (c7554p = this.f24469v) != null) {
            c7554p.m25388b(this.f24461n, j3);
        }
        this.f24449b = false;
        m28846a(j2, this.f24453f);
    }

    /* renamed from: a */
    public final void m28883a(String str) {
        InterfaceC8536a interfaceC8536a = this.f24455h;
        if (interfaceC8536a != null) {
            interfaceC8536a.mo24040a(str, this.f24461n);
        }
        InterfaceC8536a interfaceC8536a2 = this.f24456i;
        if (interfaceC8536a2 != null) {
            interfaceC8536a2.mo24040a(str, this.f24461n);
        }
        C7712aa.m26198d("CampaignDownLoadTask", "Video download stop : " + str);
        if (this.f24453f == 4 || this.f24453f == 2 || this.f24453f == 5) {
            return;
        }
        this.f24453f = 4;
        CampaignEx campaignEx = this.f24457j;
        if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && this.f24457j.getRsIgnoreCheckRule().size() > 0 && this.f24457j.getRsIgnoreCheckRule().contains(0)) {
            C7712aa.m26195b("CampaignDownLoadTask", "Is not check video download status");
        } else {
            m28846a(this.f24463p, this.f24453f);
        }
    }

    /* renamed from: m */
    public final void m28908m() {
        C7712aa.m26198d("CampaignDownLoadTask", "startForLoadRefactor()");
        try {
            if (TextUtils.isEmpty(this.f24461n)) {
                InterfaceC8536a interfaceC8536a = this.f24455h;
                if (interfaceC8536a != null) {
                    interfaceC8536a.mo24039a(this.f24461n);
                    return;
                }
                return;
            }
            if (this.f24461n != null) {
                C7712aa.m26198d("CampaignDownLoadTask", new URL(this.f24461n).getPath());
            }
            if (this.f24450c == 3) {
                C7712aa.m26198d("CampaignDownLoadTask", "startForLoadRefactor: Dlnet is 3, Will callback.");
                InterfaceC8536a interfaceC8536a2 = this.f24455h;
                if (interfaceC8536a2 != null) {
                    interfaceC8536a2.mo24039a(this.f24461n);
                    return;
                }
                return;
            }
            if (this.f24467t == 0 && this.f24431E == 2) {
                C7712aa.m26198d("CampaignDownLoadTask", "Can not start download because readyRate is 0 and videoCtnType is 2");
                InterfaceC8536a interfaceC8536a3 = this.f24455h;
                if (interfaceC8536a3 != null) {
                    interfaceC8536a3.mo24039a(this.f24461n);
                    return;
                }
                return;
            }
            try {
                if (this.f24453f == 5 && Utils.getDownloadRate(this.f24460m, this.f24463p) >= this.f24467t) {
                    if (Objects.exists(new File(this.f24462o + this.f24471x), this.f24462o, this.f24471x)) {
                        this.f24464q = this.f24462o + this.f24471x;
                        InterfaceC8536a interfaceC8536a4 = this.f24455h;
                        if (interfaceC8536a4 != null) {
                            interfaceC8536a4.mo24039a(this.f24461n);
                            return;
                        }
                        return;
                    }
                }
            } catch (Exception e2) {
                C7712aa.m26198d("CampaignDownLoadTask", "startForLoadRefactor: " + e2.getMessage());
            }
            boolean z = this.f24448a && this.f24431E == 2 && this.f24467t != 100;
            C7712aa.m26198d("CampaignDownLoadTask", "start: ready rate is " + this.f24467t + " and video ctn type is " + this.f24431E + " and isUseNewDownloadReadyRate " + z);
            if (z) {
                DownloadRequest downloadRequest = this.f24473z;
                if (downloadRequest != null) {
                    downloadRequest.start();
                    return;
                }
                DownloadRequest downloadRequest2 = this.f24472y;
                if (downloadRequest2 != null) {
                    downloadRequest2.start();
                    return;
                }
                return;
            }
            DownloadRequest downloadRequest3 = this.f24472y;
            if (downloadRequest3 != null) {
                downloadRequest3.start();
                return;
            }
            DownloadRequest downloadRequest4 = this.f24473z;
            if (downloadRequest4 != null) {
                downloadRequest4.start();
            }
        } catch (Throwable unused) {
            InterfaceC8536a interfaceC8536a5 = this.f24455h;
            if (interfaceC8536a5 != null) {
                interfaceC8536a5.mo24040a("VideoUrl is not illegal, Please check it.", "");
            }
        }
    }

    /* renamed from: n */
    public final void m28909n() {
        C7712aa.m26198d("CampaignDownLoadTask", "start()");
        try {
            if (TextUtils.isEmpty(this.f24461n)) {
                return;
            }
            if (this.f24461n != null) {
                C7712aa.m26198d("CampaignDownLoadTask", new URL(this.f24461n).getPath());
            }
            int i2 = this.f24467t;
            if (i2 == 0 && this.f24431E == 2) {
                C7712aa.m26198d("CampaignDownLoadTask", "Can not start download because readyRate is 0 and videoCtnType is 2");
                return;
            }
            boolean z = this.f24448a && this.f24431E == 2 && i2 != 100;
            C7712aa.m26198d("CampaignDownLoadTask", "start: ready rate is " + this.f24467t + " and video ctn type is " + this.f24431E + " and isUseNewDownloadReadyRate " + z);
            if (z) {
                DownloadRequest downloadRequest = this.f24473z;
                if (downloadRequest != null) {
                    downloadRequest.start();
                    return;
                }
                DownloadRequest downloadRequest2 = this.f24472y;
                if (downloadRequest2 != null) {
                    downloadRequest2.start();
                    return;
                }
                return;
            }
            DownloadRequest downloadRequest3 = this.f24472y;
            if (downloadRequest3 != null) {
                downloadRequest3.start();
                return;
            }
            DownloadRequest downloadRequest4 = this.f24473z;
            if (downloadRequest4 != null) {
                downloadRequest4.start();
            }
        } catch (Throwable unused) {
            InterfaceC8536a interfaceC8536a = this.f24455h;
            if (interfaceC8536a != null) {
                interfaceC8536a.mo24040a("VideoUrl is not illegal, Please check it.", "");
            }
            InterfaceC8536a interfaceC8536a2 = this.f24456i;
            if (interfaceC8536a2 != null) {
                interfaceC8536a2.mo24040a("VideoUrl is not illegal, Please check it.", "");
            }
        }
    }

    /* renamed from: b */
    private int m28851b(CampaignEx campaignEx) {
        int m28855c;
        if (campaignEx == null) {
            return 100;
        }
        if (campaignEx.getReady_rate() != -1) {
            m28855c = campaignEx.getReady_rate();
            C7712aa.m26192a("CampaignDownLoadTask", "ready_rate(campaign): " + m28855c);
        } else {
            m28855c = m28855c(campaignEx);
            C7712aa.m26192a("CampaignDownLoadTask", "ready_rate(reward_unit_setting): " + m28855c);
        }
        try {
            return Math.max(m28855c, 0);
        } catch (Exception unused) {
            return 100;
        }
    }

    /* renamed from: c */
    private int m28855c(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return 100;
        }
        try {
            if (campaignEx.getAdType() == 298) {
                if (this.f24436J == null) {
                    this.f24436J = C7354f.m24384a().m24395c(C7535b.m25216d().m25239h(), this.f24458k);
                }
                return this.f24436J.m24433f();
            }
            if (campaignEx.getAdType() == 42) {
                if (this.f24438L == null) {
                    this.f24438L = C7354f.m24384a().m24399e(C7535b.m25216d().m25239h(), this.f24458k);
                }
                return m28859d((CampaignEx) null);
            }
            if (this.f24437K == null) {
                this.f24437K = C8520b.m28756a().m28763a(C7535b.m25216d().m25239h(), this.f24458k, false);
            }
            return this.f24437K.m28824r();
        } catch (Throwable th) {
            C7712aa.m26196b("CampaignDownLoadTask", th.getMessage(), th);
            return 100;
        }
    }

    /* renamed from: d */
    private int m28859d(CampaignEx campaignEx) {
        try {
            C7356h c7356h = this.f24438L;
            if (c7356h != null) {
                return c7356h.m24433f();
            }
            return 100;
        } catch (Exception unused) {
            return 100;
        }
    }

    /* renamed from: o */
    public final void m28910o() {
        boolean z = true;
        try {
            this.f24428B = true;
            if (this.f24431E == 1) {
                C7712aa.m26198d("CampaignDownLoadTask", "Can not call resume(), because videoCtnType = " + this.f24431E);
                return;
            }
            if (this.f24450c == 3) {
                C7712aa.m26198d("CampaignDownLoadTask", "Can not call resume(), because dlnet = " + this.f24450c);
                return;
            }
            C7712aa.m26198d("CampaignDownLoadTask", "resume()");
            if (!this.f24448a || this.f24431E != 2 || this.f24467t == 100) {
                z = false;
            }
            C7712aa.m26198d("CampaignDownLoadTask", "resume: ready rate is " + this.f24467t + " and video ctn type is " + this.f24431E + " and isUseNewDownloadReadyRate " + z);
            DownloadMessage downloadMessage = new DownloadMessage(new Object(), this.f24461n, this.f24471x, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_VIDEO);
            downloadMessage.setUseCronetDownload(m28861e(this.f24457j));
            if (z) {
                DownloadRequest<?> m28844a = m28844a(downloadMessage, this.f24444R, this.f24445S);
                this.f24473z = m28844a;
                m28844a.start();
            } else {
                DownloadRequest<?> m28844a2 = m28844a(downloadMessage, this.f24446T, this.f24447U);
                this.f24472y = m28844a2;
                m28844a2.start();
            }
            m28858c(m28863f(2));
        } catch (Exception e2) {
            C7712aa.m26198d("CampaignDownLoadTask", e2.getMessage());
        }
    }

    /* renamed from: b */
    public final void m28888b(String str) {
        m28876u();
        m28845a(2, str, "");
        this.f24453f = 4;
    }

    /* renamed from: a */
    public final void m28881a(InterfaceC8525d interfaceC8525d) {
        CopyOnWriteArrayList<InterfaceC8525d> copyOnWriteArrayList = this.f24454g;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(interfaceC8525d);
        }
    }

    /* renamed from: p */
    public final String m28911p() {
        String str = "";
        if (this.f24450c == 3) {
            return "";
        }
        String str2 = this.f24462o + this.f24471x;
        File file = new File(str2);
        try {
            if (!Objects.exists(file, this.f24462o, this.f24471x)) {
                str = "file is not exist ";
            } else if (!file.isFile()) {
                str = "file is not file ";
            } else if (!file.canRead()) {
                str = "file can not read ";
            } else if (file.length() > 0) {
                this.f24464q = str2;
            } else {
                str = "file length is 0 ";
            }
        } catch (Throwable th) {
            C7712aa.m26198d("CampaignDownLoadTask", th.getMessage());
            str = th.getMessage();
        }
        if (this.f24453f == 5 && !TextUtils.isEmpty(str)) {
            m28875t();
        }
        return str;
    }

    /* renamed from: a */
    public final void m28882a(InterfaceC8536a interfaceC8536a) {
        this.f24455h = interfaceC8536a;
    }

    /* renamed from: b */
    public final void m28887b(InterfaceC8536a interfaceC8536a) {
        this.f24456i = interfaceC8536a;
    }

    /* renamed from: a */
    private void m28846a(long j2, int i2) {
        this.f24463p = j2;
        int i3 = this.f24467t;
        if (100 * j2 >= i3 * this.f24460m && !this.f24468u && i2 != 4) {
            if (i3 == 100 && i2 != 5) {
                this.f24453f = 5;
                return;
            }
            this.f24468u = true;
            C7712aa.m26198d("CampaignDownLoadTask", "UpdateListener : state: " + i2 + " progress : " + j2);
            String m28911p = m28911p();
            if (TextUtils.isEmpty(m28911p)) {
                InterfaceC8536a interfaceC8536a = this.f24455h;
                if (interfaceC8536a != null) {
                    interfaceC8536a.mo24039a(this.f24461n);
                }
                InterfaceC8536a interfaceC8536a2 = this.f24456i;
                if (interfaceC8536a2 != null) {
                    interfaceC8536a2.mo24039a(this.f24461n);
                }
            } else {
                InterfaceC8536a interfaceC8536a3 = this.f24455h;
                if (interfaceC8536a3 != null) {
                    interfaceC8536a3.mo24040a("file is not effective " + m28911p, this.f24461n);
                }
                InterfaceC8536a interfaceC8536a4 = this.f24456i;
                if (interfaceC8536a4 != null) {
                    interfaceC8536a4.mo24040a("file is not effective " + m28911p, this.f24461n);
                }
            }
        }
        if (!this.f24449b && j2 > 0) {
            this.f24449b = true;
            if (this.f24469v == null) {
                this.f24469v = C7554p.m25381a(C7546h.m25341a(C7535b.m25216d().m25238g()));
            }
            this.f24469v.m25384a(this.f24461n, j2, this.f24453f);
        }
        CopyOnWriteArrayList<InterfaceC8525d> copyOnWriteArrayList = this.f24454g;
        if (copyOnWriteArrayList != null) {
            Iterator<InterfaceC8525d> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                InterfaceC8525d next = it.next();
                if (next != null) {
                    next.mo28930a(j2, i2);
                }
            }
        }
    }

    /* renamed from: q */
    public final void m28912q() {
        if (this.f24454g != null) {
            this.f24454g = null;
        }
    }

    /* renamed from: t */
    private void m28875t() {
        if (this.f24469v == null) {
            this.f24469v = C7554p.m25381a(C7546h.m25341a(C7535b.m25216d().m25238g()));
        }
        try {
            try {
                this.f24469v.m25389b(this.f24461n);
                if (!C7714ac.m26204a().m26215a("r_d_v_b_l", true)) {
                    File file = new File(this.f24464q);
                    if (file.exists() && file.isFile()) {
                        file.delete();
                    }
                }
            } catch (Throwable unused) {
                C7712aa.m26198d("CampaignDownLoadTask", "del DB or file failed");
            }
        } finally {
            this.f24453f = 0;
        }
    }

    /* renamed from: r */
    public final void m28913r() {
        CampaignEx campaignEx;
        try {
            try {
                m28875t();
                campaignEx = this.f24457j;
            } catch (Exception unused) {
                C7712aa.m26198d("CampaignDownLoadTask", "del file is failed");
            }
            if (campaignEx == null || campaignEx.getPlayable_ads_without_video() != 2) {
                C8512a m28696a = C8512a.m28696a();
                if (m28696a != null) {
                    m28696a.m28703a(this.f24457j);
                }
            }
        } finally {
            this.f24453f = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m28876u() {
        try {
            Class<?> cls = Class.forName("com.mbridge.msdk.reward.b.a");
            cls.getMethod("insertExcludeId", String.class, CampaignEx.class).invoke(cls.newInstance(), this.f24458k, this.f24457j);
            Class<?> cls2 = Class.forName("com.mbridge.msdk.mbnative.controller.NativeController");
            cls2.getMethod("insertExcludeId", String.class, CampaignEx.class).invoke(cls2.newInstance(), this.f24458k, this.f24457j);
        } catch (Exception e2) {
            C7712aa.m26198d("CampaignDownLoadTask", e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m28845a(int i2, String str, String str2) {
        int i3;
        C7601n c7601n = new C7601n(this.f24459l, this.f24457j, i2, Long.toString(this.f24466s != 0 ? System.currentTimeMillis() - this.f24466s : 0L), this.f24460m, this.f24429C);
        c7601n.m25642r(this.f24457j.getId());
        c7601n.m25616e(this.f24457j.getVideoUrlEncode());
        c7601n.m25646t(str);
        c7601n.m25634n(this.f24457j.getRequestId());
        c7601n.m25636o(this.f24457j.getCurrentLRid());
        c7601n.m25638p(this.f24457j.getRequestIdNotice());
        c7601n.m25640q(this.f24458k);
        c7601n.m25632m(str2);
        try {
            i3 = this.f24429C;
        } catch (Exception unused) {
        }
        if (i3 != 94 && i3 != 287) {
            if (i3 == 296) {
                if (C7714ac.m26204a().m26215a("r_l_b_m_t_b", false)) {
                    m28847a(c7601n, this.f24457j);
                    C7697m.m26065a().m26082a(c7601n, this.f24457j);
                    return;
                }
            } else {
                C7555q.m25390a(C7546h.m25341a(C7535b.m25216d().m25238g())).m25392a(c7601n);
            }
        }
        if (C7714ac.m26204a().m26215a("r_l_b_m_t_r_i", true)) {
            m28847a(c7601n, this.f24457j);
            C7697m.m26065a().m26082a(c7601n, this.f24457j);
            return;
        }
        C7555q.m25390a(C7546h.m25341a(C7535b.m25216d().m25238g())).m25392a(c7601n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m28858c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(str);
                return;
            }
            C7687a c7687a = new C7687a(C7535b.m25216d().m25238g());
            C7663d m26126a = C7701q.m26126a(str, C7535b.m25216d().m25238g(), this.f24458k);
            CampaignEx campaignEx = this.f24457j;
            if (campaignEx != null && campaignEx.getAdType() != 42) {
                m26126a.m25843a("r_stid", C8520b.m28756a().m28768b().m28740b());
            }
            c7687a.post(0, C7658d.m25828a().f20754a, m26126a, null);
        } catch (Exception e2) {
            C7712aa.m26198d("CampaignDownLoadTask", e2.getMessage());
        }
    }

    /* renamed from: s */
    public final String m28914s() {
        try {
            File file = new File(this.f24464q);
            if (Objects.exists(file, this.f24462o, this.f24471x) && file.isFile()) {
                return this.f24464q;
            }
        } catch (Exception e2) {
            C7712aa.m26198d("CampaignDownLoadTask", e2.getMessage());
        }
        return this.f24461n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public String m28863f(int i2) {
        if (this.f24457j == null || TextUtils.isEmpty(this.f24458k) || TextUtils.isEmpty(this.f24457j.getRequestId()) || TextUtils.isEmpty(this.f24457j.getVideoUrlEncode())) {
            return "";
        }
        return "key=2000077&unit_id=" + this.f24458k + "&rid=" + this.f24457j.getRequestId() + "&rid_n=" + this.f24457j.getRequestIdNotice() + "&package_name=" + C7535b.m25216d().m25227b() + "&app_id=" + C7535b.m25216d().m25239h() + "&video_url=" + URLEncoder.encode(this.f24457j.getVideoUrlEncode()) + "&process_size=" + this.f24463p + "&file_size=" + this.f24460m + "&ready_rate=" + this.f24467t + "&cd_rate=" + this.f24451d + "&cid=" + this.f24457j.getId() + "&type=" + this.f24453f + "&video_download_status=" + i2;
    }

    /* renamed from: a */
    private static void m28847a(C7601n c7601n, CampaignEx campaignEx) {
        try {
            C8521c m28762a = C8520b.m28756a().m28762a(C7535b.m25216d().m25239h(), campaignEx.getCampaignUnitId());
            if (m28762a != null) {
                c7601n.m25630l(m28762a.m28812l());
            }
            C8519a m28768b = C8520b.m28756a().m28768b();
            if (m28768b != null) {
                c7601n.m25628k(m28768b.m28743c());
            }
        } catch (Exception e2) {
            C7712aa.m26198d("CampaignDownLoadTask", e2.getMessage());
        }
    }

    /* renamed from: e */
    private int m28861e(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return 0;
        }
        try {
            if (campaignEx.getAabEntity() != null) {
                return campaignEx.getAabEntity().h3c;
            }
            return 0;
        } catch (Throwable th) {
            C7712aa.m26198d("CampaignDownLoadTask", th.getMessage());
            return 0;
        }
    }
}
