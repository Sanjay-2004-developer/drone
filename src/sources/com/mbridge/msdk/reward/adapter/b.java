package com.mbridge.msdk.reward.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.q;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.n;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.k;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.video.bt.module.MBridgeBTContainer;
import com.mbridge.msdk.videocommon.a;
import com.mbridge.msdk.videocommon.download.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* compiled from: RewardCampaignsResourceManager.java */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    private static ConcurrentHashMap<String, a> f15097b;

    /* renamed from: a, reason: collision with root package name */
    private final h f15098a;

    /* renamed from: c, reason: collision with root package name */
    private boolean f15099c;

    /* renamed from: d, reason: collision with root package name */
    private final String f15100d;

    /* renamed from: e, reason: collision with root package name */
    private final String f15101e;

    /* renamed from: f, reason: collision with root package name */
    private final String f15102f;

    /* renamed from: g, reason: collision with root package name */
    private volatile List<WindVaneWebView> f15103g;

    /* compiled from: RewardCampaignsResourceManager.java */
    public interface c {
        void a(String str, String str2, String str3, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList);

        void a(String str, String str2, String str3, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.foundation.entity.e eVar);
    }

    /* compiled from: RewardCampaignsResourceManager.java */
    public interface i {
        void a(String str, String str2, String str3, String str4);

        void a(String str, String str2, String str3, String str4, com.mbridge.msdk.foundation.entity.e eVar);
    }

    /* compiled from: RewardCampaignsResourceManager.java */
    public interface j {
        void a(String str, String str2, String str3, String str4, String str5, a.C0306a c0306a);

        void a(String str, String str2, String str3, String str4, String str5, a.C0306a c0306a, com.mbridge.msdk.foundation.entity.e eVar);
    }

    private b() {
        this.f15100d = CampaignEx.JSON_KEY_LOCAL_REQUEST_ID;
        this.f15101e = "down_type";
        this.f15102f = "h3c";
        this.f15103g = new ArrayList(6);
        HandlerThread handlerThread = new HandlerThread("mb-reward-load-thread");
        f15097b = new ConcurrentHashMap<>();
        handlerThread.start();
        this.f15098a = new h(handlerThread.getLooper());
    }

    public static b a() {
        return m.f15268a;
    }

    public final synchronized void a(final Context context, boolean z, int i2, boolean z2, final int i3, final String str, final String str2, final String str3, final CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, c cVar, final i iVar) {
        String str4 = str2 + "_" + str3;
        f15097b.put(str4, new a(z, z2, i2, copyOnWriteArrayList.size(), str2, str3, i3, copyOnWriteArrayList));
        this.f15098a.a(str, str2, str3, cVar);
        this.f15098a.a(context);
        this.f15098a.a(str4, copyOnWriteArrayList);
        this.f15098a.post(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.1
            /* JADX WARN: Removed duplicated region for block: B:133:0x028f A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:140:0x025b A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:168:0x0168  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x01c9  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x023c  */
            /* JADX WARN: Removed duplicated region for block: B:58:0x02bb  */
            /* JADX WARN: Removed duplicated region for block: B:77:0x0373  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 976
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.b.AnonymousClass1.run():void");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final int i2, final CampaignEx campaignEx, String str, String str2) {
        com.mbridge.msdk.foundation.tools.k.a(i2, str, str2, new k.a() { // from class: com.mbridge.msdk.reward.adapter.b.2
            @Override // com.mbridge.msdk.foundation.tools.k.a
            public final void a(String str3, String str4, String str5, String str6, boolean z) {
                if (z) {
                    return;
                }
                try {
                    n nVar = new n();
                    int i3 = i2;
                    if (i3 == 0) {
                        nVar.a(1);
                        nVar.e(1);
                        nVar.s("2000045");
                    } else if (i3 == 1) {
                        nVar.a(2);
                        nVar.e(1);
                        nVar.s("2000045");
                    } else if (i3 == 2) {
                        nVar.e(14);
                        nVar.s("2000043");
                        nVar.b(campaignEx.isMraid() ? n.f13601a : n.f13602b);
                        nVar.g("1");
                    }
                    b.a(nVar, campaignEx);
                    nVar.r(campaignEx.getId());
                    nVar.f(str3);
                    nVar.n(campaignEx.getRequestId());
                    nVar.o(campaignEx.getCurrentLRid());
                    nVar.p(campaignEx.getRequestIdNotice());
                    nVar.m(str6);
                    com.mbridge.msdk.foundation.same.report.m.a().a(nVar, campaignEx);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                    }
                }
            }

            @Override // com.mbridge.msdk.foundation.tools.k.a
            public final void a(String str3, DownloadError downloadError) {
                String str4 = "";
                if (downloadError != null) {
                    try {
                        if (downloadError.getException() != null) {
                            str4 = downloadError.getException().getMessage();
                        }
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            e2.printStackTrace();
                            return;
                        }
                        return;
                    }
                }
                n nVar = new n();
                int i3 = i2;
                if (i3 == 0) {
                    nVar.a(1);
                    nVar.e(3);
                    nVar.s("2000045");
                } else if (i3 == 1) {
                    nVar.a(2);
                    nVar.e(3);
                    nVar.s("2000045");
                } else if (i3 == 2) {
                    nVar.a(3);
                    nVar.e(3);
                    nVar.s("2000043");
                    nVar.b(campaignEx.isMraid() ? n.f13601a : n.f13602b);
                    nVar.g("1");
                }
                b.a(nVar, campaignEx);
                nVar.r(campaignEx.getId());
                nVar.f(str3);
                nVar.n(campaignEx.getRequestId());
                nVar.o(campaignEx.getCurrentLRid());
                nVar.p(campaignEx.getRequestIdNotice());
                nVar.t(str4);
                com.mbridge.msdk.foundation.same.report.m.a().a(nVar, campaignEx);
            }
        }, campaignEx);
    }

    public final synchronized void a(final Context context, final CampaignEx campaignEx, final String str, final String str2, final String str3, final i iVar) {
        this.f15098a.a(context);
        if (campaignEx != null) {
            String cMPTEntryUrl = campaignEx.getCMPTEntryUrl();
            if (campaignEx.isDynamicView()) {
                if (af.b(MBridgeConstans.DYNAMIC_VIEW_KEY_DY_VIEW, cMPTEntryUrl)) {
                    a(0, campaignEx, campaignEx.getMof_tplid() + "", cMPTEntryUrl);
                }
                com.mbridge.msdk.videocommon.download.i.a().b(cMPTEntryUrl, true);
                Message obtain = Message.obtain();
                obtain.what = 105;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                bundle.putString("request_id", str3);
                bundle.putString("url", cMPTEntryUrl);
                obtain.setData(bundle);
                this.f15098a.sendMessage(obtain);
                if (iVar != null) {
                    iVar.a(str, str2, str3, cMPTEntryUrl);
                }
                return;
            }
        }
        if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl())) {
            try {
                HashMap hashMap = new HashMap();
                try {
                    hashMap.put(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, campaignEx.getCurrentLRid());
                    hashMap.put("down_type", "1");
                    hashMap.put("h3c", String.valueOf(a(campaignEx)));
                } catch (Exception unused) {
                }
                com.mbridge.msdk.videocommon.download.g.a().a(hashMap, campaignEx.getCMPTEntryUrl(), new g.d() { // from class: com.mbridge.msdk.reward.adapter.b.3
                    @Override // com.mbridge.msdk.videocommon.download.g.a
                    public final void a(String str4, String str5, boolean z) {
                        try {
                            com.mbridge.msdk.videocommon.download.i.a().b(str4, true);
                            Message obtain2 = Message.obtain();
                            obtain2.what = 105;
                            Bundle bundle2 = new Bundle();
                            bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                            bundle2.putString(MBridgeConstans.PLACEMENT_ID, str);
                            bundle2.putString("request_id", str3);
                            bundle2.putString("url", str4);
                            obtain2.setData(bundle2);
                            b.this.f15098a.sendMessage(obtain2);
                            i iVar2 = iVar;
                            if (iVar2 != null) {
                                iVar2.a(str, str2, str3, str4);
                            }
                            if (z) {
                                return;
                            }
                            b.a(b.this, context, 1, campaignEx, str4, "", str2, str5);
                        } catch (Exception e2) {
                            com.mbridge.msdk.videocommon.download.i.a().b(str4, false);
                            Message obtain3 = Message.obtain();
                            obtain3.what = 205;
                            Bundle bundle3 = new Bundle();
                            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                            bundle3.putString(MBridgeConstans.PLACEMENT_ID, str);
                            bundle3.putString("request_id", str3);
                            bundle3.putString("url", str4);
                            obtain3.setData(bundle3);
                            b.this.f15098a.sendMessage(obtain3);
                            if (iVar != null) {
                                try {
                                    iVar.a(str, str2, str3, str4, new com.mbridge.msdk.foundation.entity.e(5, e2.getLocalizedMessage()));
                                } catch (Exception unused2) {
                                }
                            }
                            b.a(b.this, context, 3, campaignEx, str4, e2.getLocalizedMessage(), str2, str5);
                            if (MBridgeConstans.DEBUG) {
                                aa.d("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                            }
                        }
                    }

                    @Override // com.mbridge.msdk.videocommon.download.g.a
                    public final void a(String str4, String str5) {
                        try {
                            com.mbridge.msdk.videocommon.download.i.a().b(str5, false);
                            Message obtain2 = Message.obtain();
                            obtain2.what = 205;
                            Bundle bundle2 = new Bundle();
                            bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                            bundle2.putString(MBridgeConstans.PLACEMENT_ID, str);
                            bundle2.putString("request_id", str3);
                            bundle2.putString("url", str5);
                            bundle2.putString("message", str4);
                            obtain2.setData(bundle2);
                            b.this.f15098a.sendMessage(obtain2);
                            if (iVar != null) {
                                try {
                                    iVar.a(str, str2, str3, str5, new com.mbridge.msdk.foundation.entity.e(5, str4));
                                } catch (Exception unused2) {
                                }
                            }
                            b.a(b.this, context, 3, campaignEx, str5, str4, str2, "");
                        } catch (Exception e2) {
                            com.mbridge.msdk.videocommon.download.i.a().b(str5, false);
                            Message obtain3 = Message.obtain();
                            obtain3.what = 105;
                            Bundle bundle3 = new Bundle();
                            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                            bundle3.putString(MBridgeConstans.PLACEMENT_ID, str);
                            bundle3.putString("request_id", str3);
                            bundle3.putString("url", str5);
                            bundle3.putString("message", e2.getMessage());
                            obtain3.setData(bundle3);
                            b.this.f15098a.sendMessage(obtain3);
                            if (iVar != null) {
                                try {
                                    iVar.a(str, str2, str3, str5, new com.mbridge.msdk.foundation.entity.e(5, str4));
                                } catch (Exception unused3) {
                                }
                            }
                            if (MBridgeConstans.DEBUG) {
                                aa.d("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                            }
                        }
                    }
                });
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    aa.d("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                }
            }
        }
    }

    /* compiled from: RewardCampaignsResourceManager.java */
    private static final class e implements com.mbridge.msdk.foundation.same.c.c {

        /* renamed from: a, reason: collision with root package name */
        private Handler f15182a;

        /* renamed from: b, reason: collision with root package name */
        private int f15183b;

        /* renamed from: c, reason: collision with root package name */
        private String f15184c;

        /* renamed from: d, reason: collision with root package name */
        private String f15185d;

        /* renamed from: e, reason: collision with root package name */
        private String f15186e;

        /* renamed from: f, reason: collision with root package name */
        private CampaignEx f15187f;

        public e(Handler handler, int i2, String str, String str2, String str3, CampaignEx campaignEx) {
            this.f15182a = handler;
            this.f15183b = i2;
            this.f15185d = str;
            this.f15184c = str2;
            this.f15186e = str3;
            this.f15187f = campaignEx;
        }

        @Override // com.mbridge.msdk.foundation.same.c.c
        public final void onSuccessLoad(Bitmap bitmap, String str) {
            com.mbridge.msdk.videocommon.download.i.a().c(str, true);
            Message obtain = Message.obtain();
            obtain.what = this.f15183b == 0 ? 102 : 104;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f15184c);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f15185d);
            bundle.putString("request_id", this.f15186e);
            obtain.setData(bundle);
            this.f15182a.sendMessage(obtain);
        }

        @Override // com.mbridge.msdk.foundation.same.c.c
        public final void onFailedLoad(final String str, String str2) {
            Message obtain = Message.obtain();
            obtain.what = this.f15183b == 0 ? 202 : 204;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f15184c);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f15185d);
            bundle.putString("request_id", this.f15186e);
            obtain.setData(bundle);
            this.f15182a.sendMessage(obtain);
            Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.e.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (e.this.f15187f != null) {
                        try {
                            q a2 = q.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.b.d().g()));
                            aa.a("RewardCampaignsResourceManager", "campaign is null");
                            n nVar = new n();
                            nVar.s("2000044");
                            nVar.d(w.r(com.mbridge.msdk.foundation.controller.b.d().g()));
                            nVar.r(e.this.f15187f.getId());
                            nVar.d(e.this.f15187f.getImageUrl());
                            nVar.n(e.this.f15187f.getRequestId());
                            nVar.p(e.this.f15187f.getRequestIdNotice());
                            nVar.q(e.this.f15184c);
                            nVar.t(str);
                            a2.a(nVar);
                        } catch (Exception e2) {
                            if (MBridgeConstans.DEBUG) {
                                aa.d("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                            }
                        }
                    }
                }
            };
            com.mbridge.msdk.foundation.controller.c.a();
            com.mbridge.msdk.foundation.same.f.b.a().execute(runnable);
        }
    }

    /* compiled from: RewardCampaignsResourceManager.java */
    private static final class f implements com.mbridge.msdk.videocommon.listener.a {

        /* renamed from: a, reason: collision with root package name */
        private Handler f15190a;

        /* renamed from: b, reason: collision with root package name */
        private final String f15191b;

        /* renamed from: c, reason: collision with root package name */
        private final String f15192c;

        /* renamed from: d, reason: collision with root package name */
        private final String f15193d;

        public f(Handler handler, String str, String str2, String str3) {
            this.f15190a = handler;
            this.f15192c = str;
            this.f15191b = str2;
            this.f15193d = str3;
        }

        @Override // com.mbridge.msdk.videocommon.listener.a
        public final void a(String str) {
            com.mbridge.msdk.videocommon.download.i.a().a(str, true);
            Message obtain = Message.obtain();
            obtain.what = 100;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f15191b);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f15192c);
            bundle.putString("request_id", this.f15193d);
            bundle.putString("url", str);
            obtain.setData(bundle);
            this.f15190a.sendMessage(obtain);
        }

        @Override // com.mbridge.msdk.videocommon.listener.a
        public final void a(String str, String str2) {
            com.mbridge.msdk.videocommon.download.i.a().a(str2, false);
            Message obtain = Message.obtain();
            obtain.what = 200;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f15191b);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f15192c);
            bundle.putString("request_id", this.f15193d);
            bundle.putString("url", str2);
            bundle.putString("message", str);
            obtain.setData(bundle);
            this.f15190a.sendMessage(obtain);
        }
    }

    /* compiled from: RewardCampaignsResourceManager.java */
    private static final class g implements g.d {

        /* renamed from: b, reason: collision with root package name */
        private Context f15195b;

        /* renamed from: c, reason: collision with root package name */
        private String f15196c;

        /* renamed from: d, reason: collision with root package name */
        private String f15197d;

        /* renamed from: e, reason: collision with root package name */
        private String f15198e;

        /* renamed from: f, reason: collision with root package name */
        private CampaignEx f15199f;

        /* renamed from: g, reason: collision with root package name */
        private int f15200g;

        /* renamed from: h, reason: collision with root package name */
        private Handler f15201h;

        /* renamed from: i, reason: collision with root package name */
        private i f15202i;

        /* renamed from: j, reason: collision with root package name */
        private CopyOnWriteArrayList<CampaignEx> f15203j;

        /* renamed from: a, reason: collision with root package name */
        private boolean f15194a = false;

        /* renamed from: k, reason: collision with root package name */
        private long f15204k = System.currentTimeMillis();

        public g(Context context, String str, String str2, String str3, CampaignEx campaignEx, int i2, Handler handler, i iVar, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.f15195b = context;
            this.f15197d = str;
            this.f15196c = str2;
            this.f15198e = str3;
            this.f15199f = campaignEx;
            this.f15200g = i2;
            this.f15201h = handler;
            this.f15202i = iVar;
            this.f15203j = copyOnWriteArrayList;
        }

        public final void a(boolean z) {
            this.f15194a = z;
        }

        @Override // com.mbridge.msdk.videocommon.download.g.a
        public final void a(String str, String str2, boolean z) {
            com.mbridge.msdk.videocommon.download.i.a().b(str, true);
            long currentTimeMillis = System.currentTimeMillis() - this.f15204k;
            int i2 = this.f15200g;
            if (i2 == 313) {
                Message obtain = Message.obtain();
                obtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f15196c);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f15197d);
                bundle.putString("request_id", this.f15198e);
                bundle.putString("url", str);
                obtain.setData(bundle);
                this.f15201h.sendMessage(obtain);
                return;
            }
            if (i2 == 497) {
                Message obtain2 = Message.obtain();
                obtain2.what = 101;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f15196c);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.f15197d);
                bundle2.putString("request_id", this.f15198e);
                bundle2.putString("url", str);
                obtain2.setData(bundle2);
                this.f15201h.sendMessage(obtain2);
                if (this.f15194a) {
                    a(14, currentTimeMillis, str, "", str2);
                    return;
                }
                return;
            }
            if (i2 != 859) {
                return;
            }
            Message obtain3 = Message.obtain();
            obtain3.what = 103;
            Bundle bundle3 = new Bundle();
            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f15196c);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.f15197d);
            bundle3.putString("request_id", this.f15198e);
            obtain3.setData(bundle3);
            this.f15201h.sendMessage(obtain3);
            i iVar = this.f15202i;
            if (iVar != null) {
                iVar.a(this.f15197d, this.f15196c, this.f15198e, str);
            }
            if (z) {
                return;
            }
            a(1, str, "", str2);
        }

        private void a(final int i2, final String str, final String str2, final String str3) {
            com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.g.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (g.this.f15199f == null || g.this.f15195b == null) {
                        return;
                    }
                    try {
                        n nVar = new n();
                        nVar.s("2000045");
                        if (g.this.f15195b != null) {
                            nVar.d(w.r(g.this.f15195b.getApplicationContext()));
                        }
                        nVar.e(i2);
                        if (g.this.f15199f != null) {
                            nVar.r(g.this.f15199f.getId());
                            nVar.n(g.this.f15199f.getRequestId());
                            nVar.o(g.this.f15199f.getCurrentLRid());
                            nVar.p(g.this.f15199f.getRequestIdNotice());
                        }
                        nVar.i(str);
                        nVar.t(str2);
                        nVar.q(g.this.f15196c);
                        if (!TextUtils.isEmpty(str3)) {
                            nVar.m(str3);
                        }
                        if (ac.a().a("r_l_b_m_t_r_i", true)) {
                            nVar.a(2);
                            b.a(nVar, g.this.f15199f);
                            com.mbridge.msdk.foundation.same.report.m.a().a(nVar, g.this.f15199f);
                            return;
                        }
                        q.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.b.d().g())).a(nVar);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            aa.d("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                        }
                    }
                }
            });
        }

        private void a(final int i2, final long j2, final String str, final String str2, final String str3) {
            com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.g.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (g.this.f15199f == null) {
                        return;
                    }
                    try {
                        n nVar = new n("2000043", i2, j2 + "", str, g.this.f15199f.getId(), g.this.f15196c, str2, "1");
                        nVar.n(g.this.f15199f.getRequestId());
                        nVar.o(g.this.f15199f.getCurrentLRid());
                        nVar.p(g.this.f15199f.getRequestIdNotice());
                        nVar.r(g.this.f15199f.getId());
                        nVar.c(g.this.f15199f.getAdSpaceT());
                        nVar.m(str3);
                        if (g.this.f15199f.getAdType() != 287) {
                            if (g.this.f15199f.getAdType() == 94) {
                                nVar.h("1");
                            }
                        } else {
                            nVar.h("3");
                        }
                        b.a(nVar, g.this.f15199f);
                        com.mbridge.msdk.foundation.same.report.n.a(nVar, g.this.f15196c, g.this.f15199f);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            aa.d("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                        }
                    }
                }
            });
        }

        @Override // com.mbridge.msdk.videocommon.download.g.a
        public final void a(String str, String str2) {
            com.mbridge.msdk.videocommon.download.i.a().b(str2, false);
            long currentTimeMillis = System.currentTimeMillis() - this.f15204k;
            int i2 = this.f15200g;
            if (i2 == 313) {
                Message obtain = Message.obtain();
                obtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f15196c);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f15197d);
                bundle.putString("request_id", this.f15198e);
                bundle.putString("url", str2);
                bundle.putString("message", str);
                obtain.setData(bundle);
                this.f15201h.sendMessage(obtain);
                return;
            }
            if (i2 == 497) {
                Message obtain2 = Message.obtain();
                obtain2.what = 201;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f15196c);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.f15197d);
                bundle2.putString("request_id", this.f15198e);
                bundle2.putString("url", str2);
                bundle2.putString("message", str);
                obtain2.setData(bundle2);
                this.f15201h.sendMessage(obtain2);
                if (this.f15194a) {
                    a(3, currentTimeMillis, str2, "zip download failed", "");
                    return;
                }
                return;
            }
            if (i2 != 859) {
                return;
            }
            Message obtain3 = Message.obtain();
            obtain3.what = 203;
            Bundle bundle3 = new Bundle();
            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f15196c);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.f15197d);
            bundle3.putString("request_id", this.f15198e);
            bundle3.putString("url", str2);
            bundle3.putString("message", str);
            obtain3.setData(bundle3);
            this.f15201h.sendMessage(obtain3);
            if (this.f15202i != null) {
                try {
                    this.f15202i.a(this.f15197d, this.f15196c, this.f15198e, str2, new com.mbridge.msdk.foundation.entity.e(6, str));
                } catch (Exception unused) {
                }
            }
            a(3, str2, str, "");
        }
    }

    /* compiled from: RewardCampaignsResourceManager.java */
    private static final class d implements g.b {

        /* renamed from: b, reason: collision with root package name */
        private int f15167b;

        /* renamed from: c, reason: collision with root package name */
        private final String f15168c;

        /* renamed from: d, reason: collision with root package name */
        private final String f15169d;

        /* renamed from: e, reason: collision with root package name */
        private final String f15170e;

        /* renamed from: f, reason: collision with root package name */
        private CampaignEx f15171f;

        /* renamed from: g, reason: collision with root package name */
        private i f15172g;

        /* renamed from: h, reason: collision with root package name */
        private Handler f15173h;

        /* renamed from: i, reason: collision with root package name */
        private CopyOnWriteArrayList<CampaignEx> f15174i;

        /* renamed from: a, reason: collision with root package name */
        private boolean f15166a = false;

        /* renamed from: j, reason: collision with root package name */
        private final long f15175j = System.currentTimeMillis();

        public d(int i2, String str, String str2, String str3, CampaignEx campaignEx, i iVar, Handler handler, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.f15167b = i2;
            this.f15168c = str;
            this.f15169d = str2;
            this.f15170e = str3;
            this.f15171f = campaignEx;
            this.f15172g = iVar;
            this.f15173h = handler;
            this.f15174i = copyOnWriteArrayList;
        }

        public final void a(boolean z) {
            this.f15166a = z;
        }

        @Override // com.mbridge.msdk.videocommon.download.g.a
        public final void a(String str, String str2, boolean z) {
            com.mbridge.msdk.videocommon.download.i.a().b(str, true);
            int i2 = this.f15167b;
            if (i2 == 313) {
                Message obtain = Message.obtain();
                obtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f15169d);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f15168c);
                bundle.putString("request_id", this.f15170e);
                bundle.putString("url", str);
                obtain.setData(bundle);
                this.f15173h.sendMessage(obtain);
                return;
            }
            if (i2 == 497) {
                Message obtain2 = Message.obtain();
                obtain2.what = 101;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f15169d);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.f15168c);
                bundle2.putString("request_id", this.f15170e);
                bundle2.putString("url", str);
                obtain2.setData(bundle2);
                this.f15173h.sendMessage(obtain2);
                if (this.f15166a) {
                    a(20, System.currentTimeMillis() - this.f15175j, str, "", str2);
                    return;
                }
                return;
            }
            if (i2 != 859) {
                return;
            }
            Message obtain3 = Message.obtain();
            obtain3.what = 105;
            Bundle bundle3 = new Bundle();
            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f15169d);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.f15168c);
            bundle3.putString("request_id", this.f15170e);
            obtain3.setData(bundle3);
            this.f15173h.sendMessage(obtain3);
            i iVar = this.f15172g;
            if (iVar != null) {
                iVar.a(this.f15168c, this.f15169d, this.f15170e, str);
            }
        }

        private void a(final int i2, final long j2, final String str, final String str2, final String str3) {
            com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.d.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (d.this.f15171f == null) {
                        return;
                    }
                    try {
                        n nVar = new n("2000043", i2, j2 + "", str, d.this.f15171f.getId(), d.this.f15169d, str2, "2");
                        nVar.n(d.this.f15171f.getRequestId());
                        nVar.o(d.this.f15171f.getCurrentLRid());
                        nVar.p(d.this.f15171f.getRequestIdNotice());
                        nVar.r(d.this.f15171f.getId());
                        nVar.c(d.this.f15171f.getAdSpaceT());
                        if (d.this.f15171f.getAdType() != 287) {
                            if (d.this.f15171f.getAdType() == 94) {
                                nVar.h("1");
                            }
                        } else {
                            nVar.h("3");
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            nVar.m(str3);
                        }
                        b.a(nVar, d.this.f15171f);
                        com.mbridge.msdk.foundation.same.report.n.a(nVar, d.this.f15169d, d.this.f15171f);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            aa.d("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                        }
                    }
                }
            });
        }

        @Override // com.mbridge.msdk.videocommon.download.g.a
        public final void a(String str, String str2) {
            com.mbridge.msdk.videocommon.download.i.a().b(str, false);
            int i2 = this.f15167b;
            if (i2 == 313) {
                Message obtain = Message.obtain();
                obtain.what = 201;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f15169d);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f15168c);
                bundle.putString("request_id", this.f15170e);
                bundle.putString("url", str);
                bundle.putString("message", str2);
                obtain.setData(bundle);
                this.f15173h.sendMessage(obtain);
                return;
            }
            if (i2 == 497) {
                Message obtain2 = Message.obtain();
                obtain2.what = 201;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f15169d);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.f15168c);
                bundle2.putString("request_id", this.f15170e);
                bundle2.putString("url", str);
                bundle2.putString("message", str2);
                obtain2.setData(bundle2);
                this.f15173h.sendMessage(obtain2);
                if (this.f15166a) {
                    a(21, System.currentTimeMillis() - this.f15175j, str, "url download failed", "");
                    return;
                }
                return;
            }
            if (i2 != 859) {
                return;
            }
            Message obtain3 = Message.obtain();
            obtain3.what = 205;
            Bundle bundle3 = new Bundle();
            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f15169d);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.f15168c);
            bundle3.putString("request_id", this.f15170e);
            bundle3.putString("message", str2);
            obtain3.setData(bundle3);
            this.f15173h.sendMessage(obtain3);
            if (this.f15172g != null) {
                try {
                    this.f15172g.a(this.f15168c, this.f15169d, this.f15170e, str, new com.mbridge.msdk.foundation.entity.e(6, str2));
                } catch (Exception unused) {
                }
            }
        }
    }

    /* compiled from: RewardCampaignsResourceManager.java */
    private static final class h extends Handler {

        /* renamed from: a, reason: collision with root package name */
        private Context f15216a;

        /* renamed from: b, reason: collision with root package name */
        private ConcurrentHashMap<String, c> f15217b;

        /* renamed from: c, reason: collision with root package name */
        private ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> f15218c;

        public h(Looper looper) {
            super(looper);
            this.f15217b = new ConcurrentHashMap<>();
            this.f15218c = new ConcurrentHashMap<>();
        }

        public final void a(String str, String str2, String str3, c cVar) {
            this.f15217b.put(str2 + "_" + str3, cVar);
        }

        public final void a(Context context) {
            this.f15216a = context;
        }

        public final void a(String str, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.f15218c.put(str, copyOnWriteArrayList);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            boolean z;
            Bundle data = message.getData();
            String string = data.getString(MBridgeConstans.PLACEMENT_ID);
            String string2 = data.getString(MBridgeConstans.PROPERTIES_UNIT_ID);
            String string3 = data.getString("request_id");
            String str = string2 + "_" + string3;
            a aVar = (a) b.f15097b.get(str);
            c cVar = this.f15217b.get(str);
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f15218c.get(str);
            int i2 = message.what;
            switch (i2) {
                case 100:
                case 101:
                case 102:
                case 103:
                case 104:
                case 105:
                case 106:
                    break;
                default:
                    switch (i2) {
                        case 200:
                        case 201:
                        case 203:
                        case 205:
                            if (aVar != null && cVar != null) {
                                String string4 = data.getString("message");
                                if (string4 == null) {
                                    string4 = "";
                                }
                                com.mbridge.msdk.foundation.entity.e eVar = new com.mbridge.msdk.foundation.entity.e(message.what, "resource download failed " + b.b(message.what) + " " + string4, true);
                                CampaignEx campaignEx = (aVar.f15145h == null || aVar.f15145h.size() <= 0) ? null : aVar.f15145h.get(0);
                                try {
                                    try {
                                        if (aVar.f15138a && aVar.f15146i != null) {
                                            if (aVar.f15140c == 1) {
                                                if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0) {
                                                    int i3 = message.what;
                                                    if (i3 != 200) {
                                                        if (i3 != 201) {
                                                            if (i3 != 203) {
                                                                if (i3 == 205) {
                                                                    if (!campaignEx.getRsIgnoreCheckRule().contains(3)) {
                                                                        if (aVar.f15145h != null && aVar.f15145h.size() > 0) {
                                                                            CampaignEx campaignEx2 = aVar.f15145h.get(0);
                                                                            if (campaignEx2.getCMPTEntryUrl().equals(campaignEx2.getendcard_url()) && campaignEx.getRsIgnoreCheckRule().contains(2)) {
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else if (campaignEx.getRsIgnoreCheckRule().contains(1)) {
                                                            }
                                                        } else if (campaignEx.getRsIgnoreCheckRule().contains(2)) {
                                                        }
                                                    } else if (campaignEx.getRsIgnoreCheckRule().contains(0)) {
                                                    }
                                                }
                                                cVar.a(string, string2, string3, aVar.f15145h, eVar);
                                                this.f15217b.remove(str);
                                                b.f15097b.remove(str);
                                                this.f15218c.remove(str);
                                                break;
                                            } else {
                                                String string5 = data.getString("url");
                                                int i4 = message.what;
                                                if (i4 == 200) {
                                                    if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(0)) {
                                                        aa.b("RewardCampaignsResourceManager", "Is TPL but  video download fail but hit ignoreCheckRule");
                                                        break;
                                                    } else {
                                                        for (int i5 = 0; i5 < aVar.f15146i.size(); i5++) {
                                                            if (aVar.f15146i.get(i5).getVideoUrlEncode().equals(string5)) {
                                                                aVar.f15146i.remove(i5);
                                                            }
                                                        }
                                                        b.f15097b.remove(str);
                                                        b.f15097b.put(str, aVar);
                                                    }
                                                } else if (i4 == 201) {
                                                    if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(2)) {
                                                        aa.b("RewardCampaignsResourceManager", "Is TPL but download endcard fail but hit ignoreCheckRule");
                                                        break;
                                                    } else {
                                                        for (int i6 = 0; i6 < aVar.f15146i.size(); i6++) {
                                                            CampaignEx campaignEx3 = aVar.f15146i.get(i6);
                                                            if (campaignEx3.getRewardTemplateMode() != null && campaignEx3.getRewardTemplateMode().d().equals(string5)) {
                                                                aVar.f15146i.remove(i6);
                                                            }
                                                            if (!TextUtils.isEmpty(campaignEx3.getendcard_url()) && campaignEx3.getendcard_url().equals(string5)) {
                                                                aVar.f15146i.remove(i6);
                                                            }
                                                        }
                                                        b.f15097b.remove(str);
                                                        b.f15097b.put(str, aVar);
                                                    }
                                                } else if (i4 == 203) {
                                                    if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(1)) {
                                                        aa.b("RewardCampaignsResourceManager", "Is TPL but download template fail but hit ignoreCheckRule");
                                                        break;
                                                    } else {
                                                        for (int i7 = 0; i7 < aVar.f15146i.size(); i7++) {
                                                            CampaignEx campaignEx4 = aVar.f15146i.get(i7);
                                                            if (campaignEx4.getRewardTemplateMode() != null && campaignEx4.getRewardTemplateMode().e().equals(string5)) {
                                                                aVar.f15146i.remove(i7);
                                                            }
                                                        }
                                                        b.f15097b.remove(str);
                                                        b.f15097b.put(str, aVar);
                                                    }
                                                } else if (i4 == 205) {
                                                    if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(3)) {
                                                        aa.b("RewardCampaignsResourceManager", "Is TPL but download BTL Template fail but hit ignoreCheckRule");
                                                        break;
                                                    } else {
                                                        aVar.f15146i.clear();
                                                        b.f15097b.remove(str);
                                                        b.f15097b.put(str, aVar);
                                                    }
                                                }
                                                if (com.mbridge.msdk.videocommon.download.c.getInstance().a(94, aVar.f15142e, aVar.f15139b, aVar.f15141d, aVar.f15138a, aVar.f15140c, copyOnWriteArrayList)) {
                                                    cVar.a(string, string2, string3, aVar.f15145h);
                                                    this.f15217b.remove(str);
                                                    b.f15097b.remove(str);
                                                    this.f15218c.remove(str);
                                                    break;
                                                } else if (aVar.f15146i.size() == 0) {
                                                    cVar.a(string, string2, string3, aVar.f15145h, eVar);
                                                    this.f15217b.remove(str);
                                                    b.f15097b.remove(str);
                                                    this.f15218c.remove(str);
                                                    break;
                                                }
                                            }
                                        } else {
                                            if (com.mbridge.msdk.videocommon.download.c.getInstance().a(94, aVar.f15142e, aVar.f15139b, aVar.f15141d, aVar.f15138a, aVar.f15140c, copyOnWriteArrayList)) {
                                                cVar.a(string, string2, string3, aVar.f15145h);
                                            } else {
                                                if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0) {
                                                    int i8 = message.what;
                                                    if (i8 != 200) {
                                                        if (i8 != 201) {
                                                            if (i8 == 203) {
                                                                if (campaignEx.getRsIgnoreCheckRule().contains(1)) {
                                                                }
                                                            } else if (i8 == 205 && campaignEx.getRsIgnoreCheckRule().contains(3)) {
                                                            }
                                                        } else if (campaignEx.getRsIgnoreCheckRule().contains(2)) {
                                                        }
                                                    } else if (campaignEx.getRsIgnoreCheckRule().contains(0)) {
                                                    }
                                                }
                                                cVar.a(string, string2, string3, aVar.f15145h, eVar);
                                            }
                                            this.f15217b.remove(str);
                                            b.f15097b.remove(str);
                                            this.f15218c.remove(str);
                                            break;
                                        }
                                    } catch (Exception unused) {
                                        cVar.a(string, string2, string3, aVar.f15145h, eVar);
                                        return;
                                    }
                                } catch (Exception unused2) {
                                }
                            }
                            break;
                    }
                    return;
            }
            if (aVar == null || cVar == null) {
                return;
            }
            try {
                z = com.mbridge.msdk.videocommon.download.c.getInstance().a(94, aVar.f15142e, aVar.f15139b, aVar.f15141d, aVar.f15138a, aVar.f15140c, copyOnWriteArrayList);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    aa.d("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                }
                z = false;
            }
            if (z) {
                cVar.a(string, string2, string3, aVar.f15145h);
                this.f15217b.remove(str);
                b.f15097b.remove(str);
                this.f15218c.remove(str);
            }
        }
    }

    public final synchronized void a(boolean z, Handler handler, boolean z2, boolean z3, WindVaneWebView windVaneWebView, String str, int i2, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, String str2, String str3, String str4, String str5, String str6, com.mbridge.msdk.videocommon.d.c cVar, j jVar) {
        a.C0306a c0306a;
        WindVaneWebView windVaneWebView2;
        com.mbridge.msdk.video.signal.a.j jVar2;
        a.C0306a c0306a2;
        String str7 = str4 + "_" + str;
        long currentTimeMillis = System.currentTimeMillis();
        try {
        } catch (Exception e2) {
            e = e2;
        }
        if (af.i(str)) {
            if (jVar != null) {
                jVar.a(str7, str3, str4, str5, str, null);
            }
            return;
        }
        try {
            com.mbridge.msdk.reward.c.a.a(campaignEx, com.mbridge.msdk.foundation.controller.b.d().g(), "start preload template ", str4, z3, str5, str6, System.currentTimeMillis() - currentTimeMillis);
        } catch (Exception unused) {
        }
        HashMap hashMap = new HashMap();
        hashMap.put("type", "2");
        com.mbridge.msdk.foundation.same.report.m.a().a("2000154", campaignEx, hashMap);
        a.C0306a c0306a3 = new a.C0306a();
        WindVaneWebView a2 = m.f15268a.a(false);
        if (a2 == null) {
            try {
                WindVaneWebView windVaneWebView3 = new WindVaneWebView(com.mbridge.msdk.foundation.controller.b.d().g());
                if (campaignEx != null) {
                    windVaneWebView3.setLocalRequestId(campaignEx.getCurrentLRid());
                }
                windVaneWebView3.setTempTypeForMetrics(2);
                windVaneWebView2 = windVaneWebView3;
                c0306a = c0306a3;
            } catch (Exception e3) {
                if (jVar != null) {
                    c0306a3.a(true);
                    com.mbridge.msdk.videocommon.download.i.a().d(str4 + "_" + str5 + "_" + str, true);
                    try {
                        com.mbridge.msdk.reward.c.a.a(campaignEx, com.mbridge.msdk.foundation.controller.b.d().g(), "WebView exception: " + e3.getMessage(), str4, z3, str5, str6, System.currentTimeMillis() - currentTimeMillis);
                    } catch (Exception unused2) {
                    }
                    jVar.a(str4 + "_" + str, str3, str4, str5, str, c0306a3);
                    return;
                }
                return;
            } catch (Throwable th) {
                if (jVar != null) {
                    c0306a3.a(true);
                    com.mbridge.msdk.videocommon.download.i.a().d(str4 + "_" + str5 + "_" + str, true);
                    try {
                        c0306a2 = c0306a3;
                        try {
                            com.mbridge.msdk.reward.c.a.a(campaignEx, com.mbridge.msdk.foundation.controller.b.d().g(), "WebView exception: " + th.getMessage(), str4, z3, str5, str6, System.currentTimeMillis() - currentTimeMillis);
                        } catch (Exception unused3) {
                        }
                    } catch (Exception unused4) {
                        c0306a2 = c0306a3;
                    }
                    jVar.a(str4 + "_" + str, str3, str4, str5, str, c0306a2);
                    return;
                }
                return;
            }
        } else {
            c0306a = c0306a3;
            windVaneWebView2 = a2;
        }
        c0306a.a(windVaneWebView2);
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            jVar2 = new com.mbridge.msdk.video.signal.a.j(null, campaignEx, copyOnWriteArrayList);
        } else {
            jVar2 = new com.mbridge.msdk.video.signal.a.j(null, campaignEx);
        }
        com.mbridge.msdk.video.signal.a.j jVar3 = jVar2;
        jVar3.a(i2);
        jVar3.a(str4);
        jVar3.a(cVar);
        jVar3.d(z);
        WindVaneWebView windVaneWebView4 = windVaneWebView2;
        try {
            windVaneWebView4.setWebViewListener(new k(handler, null, z2, z3, str5, jVar, windVaneWebView, str, str3, str4, c0306a, campaignEx, copyOnWriteArrayList, currentTimeMillis));
            windVaneWebView4.setObject(jVar3);
            windVaneWebView4.loadUrl(str2);
        } catch (Exception e4) {
            e = e4;
        }
        try {
            windVaneWebView4.setRid(str5);
        } catch (Exception e5) {
            e = e5;
            if (MBridgeConstans.DEBUG) {
                aa.d("RewardCampaignsResourceManager", e.getLocalizedMessage());
            }
            if (jVar != null) {
                jVar.a(str7, str3, str4, str5, str, null, new com.mbridge.msdk.foundation.entity.e(9, e.getLocalizedMessage()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized String b(int i2) {
        synchronized (b.class) {
            return i2 != 200 ? i2 != 201 ? i2 != 203 ? i2 != 205 ? "unknown" : "tpl" : com.ironsource.sdk.precache.a.D : "zip/html" : "video";
        }
    }

    /* compiled from: RewardCampaignsResourceManager.java */
    private static class k extends com.mbridge.msdk.mbsignalcommon.b.b {

        /* renamed from: a, reason: collision with root package name */
        private Handler f15219a;

        /* renamed from: b, reason: collision with root package name */
        private Runnable f15220b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f15221c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f15222d;

        /* renamed from: e, reason: collision with root package name */
        private String f15223e;

        /* renamed from: f, reason: collision with root package name */
        private final j f15224f;

        /* renamed from: g, reason: collision with root package name */
        private final WindVaneWebView f15225g;

        /* renamed from: h, reason: collision with root package name */
        private final String f15226h;

        /* renamed from: i, reason: collision with root package name */
        private final String f15227i;

        /* renamed from: j, reason: collision with root package name */
        private final String f15228j;

        /* renamed from: k, reason: collision with root package name */
        private final a.C0306a f15229k;

        /* renamed from: l, reason: collision with root package name */
        private final CampaignEx f15230l;

        /* renamed from: m, reason: collision with root package name */
        private CopyOnWriteArrayList<CampaignEx> f15231m;

        /* renamed from: n, reason: collision with root package name */
        private long f15232n;

        /* renamed from: o, reason: collision with root package name */
        private boolean f15233o;

        /* renamed from: p, reason: collision with root package name */
        private boolean f15234p;

        /* renamed from: q, reason: collision with root package name */
        private final Runnable f15235q;

        /* renamed from: r, reason: collision with root package name */
        private final Runnable f15236r;

        public k(Handler handler, Runnable runnable, boolean z, final boolean z2, final String str, final j jVar, WindVaneWebView windVaneWebView, final String str2, final String str3, final String str4, final a.C0306a c0306a, final CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, final long j2) {
            this.f15219a = handler;
            this.f15220b = runnable;
            this.f15221c = z;
            this.f15222d = z2;
            this.f15223e = str;
            this.f15224f = jVar;
            this.f15225g = windVaneWebView;
            this.f15226h = str2;
            this.f15227i = str4;
            this.f15228j = str3;
            this.f15229k = c0306a;
            this.f15230l = campaignEx;
            this.f15231m = copyOnWriteArrayList;
            this.f15232n = j2;
            Runnable runnable2 = new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.k.1
                @Override // java.lang.Runnable
                public final void run() {
                    WindVaneWebView a2;
                    a.C0306a c0306a2;
                    if (jVar != null && (c0306a2 = c0306a) != null) {
                        c0306a2.a(true);
                        com.mbridge.msdk.videocommon.download.i.a().d(str4 + "_" + str + "_" + str2, true);
                        try {
                            com.mbridge.msdk.reward.c.a.a(campaignEx, com.mbridge.msdk.foundation.controller.b.d().g(), "WebView onPageFinish timeout exception after 5s", str4, z2, str, campaignEx.getRequestIdNotice(), System.currentTimeMillis() - j2);
                        } catch (Exception unused) {
                        }
                        jVar.a(str4 + "_" + str2, str3, str4, str, str2, c0306a);
                    }
                    a.C0306a c0306a3 = c0306a;
                    if (c0306a3 == null || (a2 = c0306a3.a()) == null) {
                        return;
                    }
                    try {
                        a2.release();
                    } catch (Exception unused2) {
                    }
                }
            };
            this.f15236r = runnable2;
            this.f15235q = new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.k.2
                @Override // java.lang.Runnable
                public final void run() {
                    WindVaneWebView a2;
                    a.C0306a c0306a2;
                    if (jVar != null && (c0306a2 = c0306a) != null) {
                        c0306a2.a(true);
                        com.mbridge.msdk.videocommon.download.i.a().d(str4 + "_" + str + "_" + str2, true);
                        try {
                            com.mbridge.msdk.reward.c.a.a(campaignEx, com.mbridge.msdk.foundation.controller.b.d().g(), "WebView readyState timeout exception after 5s", str4, z2, str, campaignEx.getRequestIdNotice(), System.currentTimeMillis() - j2);
                        } catch (Exception unused) {
                        }
                        jVar.a(str4 + "_" + str2, str3, str4, str, str2, c0306a);
                    }
                    a.C0306a c0306a3 = c0306a;
                    if (c0306a3 == null || (a2 = c0306a3.a()) == null) {
                        return;
                    }
                    try {
                        a2.release();
                    } catch (Exception unused2) {
                    }
                }
            };
            if (handler != null) {
                handler.postDelayed(runnable2, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.b.b, com.mbridge.msdk.mbsignalcommon.windvane.d
        public final void a(WebView webView, int i2) {
            Handler handler;
            Runnable runnable;
            Runnable runnable2;
            super.a(webView, i2);
            Handler handler2 = this.f15219a;
            if (handler2 != null && (runnable2 = this.f15235q) != null) {
                handler2.removeCallbacks(runnable2);
            }
            Handler handler3 = this.f15219a;
            if (handler3 != null && (runnable = this.f15236r) != null) {
                handler3.removeCallbacks(runnable);
            }
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("result", i2 + "");
                hashMap.put("type", "2");
                com.mbridge.msdk.foundation.same.report.m.a().a("2000155", this.f15230l, hashMap);
            } catch (Throwable th) {
                aa.d("WindVaneWebView", th.getMessage());
            }
            if (this.f15234p) {
                return;
            }
            try {
                com.mbridge.msdk.reward.c.a.a(this.f15230l, com.mbridge.msdk.foundation.controller.b.d().g(), "preload temp readState: " + i2, this.f15227i, this.f15222d, this.f15223e, this.f15230l.getRequestIdNotice(), System.currentTimeMillis() - this.f15232n);
            } catch (Exception unused) {
            }
            String str = this.f15227i + "_" + this.f15226h;
            if (i2 == 1) {
                Runnable runnable3 = this.f15220b;
                if (runnable3 != null && (handler = this.f15219a) != null) {
                    handler.removeCallbacks(runnable3);
                }
                com.mbridge.msdk.videocommon.download.i.a().d(this.f15227i + "_" + this.f15223e + "_" + this.f15226h, true);
                a.C0306a c0306a = this.f15229k;
                if (c0306a != null) {
                    c0306a.a(true);
                }
                if (this.f15221c) {
                    if (this.f15222d) {
                        com.mbridge.msdk.videocommon.a.a(287, this.f15230l.getRequestIdNotice(), this.f15229k);
                    } else {
                        com.mbridge.msdk.videocommon.a.b(287, this.f15230l.getRequestIdNotice(), this.f15229k);
                    }
                } else if (this.f15222d) {
                    com.mbridge.msdk.videocommon.a.a(94, this.f15230l.getRequestIdNotice(), this.f15229k);
                } else {
                    com.mbridge.msdk.videocommon.a.b(94, this.f15230l.getRequestIdNotice(), this.f15229k);
                }
                j jVar = this.f15224f;
                if (jVar != null) {
                    jVar.a(str, this.f15228j, this.f15227i, this.f15223e, this.f15226h, this.f15229k);
                }
            } else if (this.f15224f != null) {
                this.f15224f.a(str, this.f15228j, this.f15227i, this.f15223e, this.f15226h, this.f15229k, new com.mbridge.msdk.foundation.entity.e(9, "state " + i2));
            }
            this.f15234p = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.b.b, com.mbridge.msdk.mbsignalcommon.windvane.d
        public final void a(WebView webView, int i2, String str, String str2) {
            super.a(webView, i2, str, str2);
            com.mbridge.msdk.videocommon.download.i.a().d(this.f15227i + "_" + this.f15223e + "_" + this.f15226h, false);
            try {
                com.mbridge.msdk.reward.c.a.a(this.f15230l, com.mbridge.msdk.foundation.controller.b.d().g(), "WebView onReceivedError exception: " + str, this.f15227i, this.f15222d, this.f15223e, this.f15230l.getRequestIdNotice(), System.currentTimeMillis() - this.f15232n);
            } catch (Exception unused) {
            }
            Handler handler = this.f15219a;
            if (handler != null) {
                if (this.f15235q != null) {
                    handler.removeCallbacks(this.f15236r);
                }
                Runnable runnable = this.f15235q;
                if (runnable != null) {
                    this.f15219a.removeCallbacks(runnable);
                }
            }
            try {
                String str3 = this.f15227i + "_" + this.f15226h;
                a.C0306a c0306a = this.f15229k;
                if (c0306a != null) {
                    c0306a.a(false);
                }
                if (this.f15224f != null) {
                    this.f15224f.a(str3, this.f15228j, this.f15227i, this.f15223e, str2, this.f15229k, new com.mbridge.msdk.foundation.entity.e(8, str));
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    aa.d("WindVaneWebView", e2.getLocalizedMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.b.b, com.mbridge.msdk.mbsignalcommon.windvane.d
        public final void a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.a(webView, sslErrorHandler, sslError);
            com.mbridge.msdk.videocommon.download.i.a().d(this.f15227i + "_" + this.f15223e + "_" + this.f15226h, false);
            try {
                CampaignEx campaignEx = this.f15230l;
                Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
                StringBuilder sb = new StringBuilder("WebView onReceivedSslError exception: ");
                sb.append(sslError == null ? "SSLError" : Integer.toString(sslError.getPrimaryError()));
                com.mbridge.msdk.reward.c.a.a(campaignEx, g2, sb.toString(), this.f15227i, this.f15222d, this.f15223e, this.f15230l.getRequestIdNotice(), System.currentTimeMillis() - this.f15232n);
            } catch (Exception unused) {
            }
            Handler handler = this.f15219a;
            if (handler != null) {
                if (this.f15235q != null) {
                    handler.removeCallbacks(this.f15236r);
                }
                Runnable runnable = this.f15235q;
                if (runnable != null) {
                    this.f15219a.removeCallbacks(runnable);
                }
            }
            try {
                String str = this.f15227i + "_" + this.f15226h;
                a.C0306a c0306a = this.f15229k;
                if (c0306a != null) {
                    c0306a.a(false);
                }
                if (this.f15224f != null) {
                    this.f15224f.a(str, this.f15228j, this.f15227i, this.f15223e, this.f15226h, this.f15229k, new com.mbridge.msdk.foundation.entity.e(8, sslError == null ? "" : Integer.toString(sslError.getPrimaryError())));
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    aa.d("WindVaneWebView", e2.getLocalizedMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.b.b, com.mbridge.msdk.mbsignalcommon.windvane.d
        public final void a(WebView webView, String str) {
            Runnable runnable;
            Handler handler;
            Runnable runnable2;
            super.a(webView, str);
            Handler handler2 = this.f15219a;
            if (handler2 != null && (runnable2 = this.f15236r) != null) {
                handler2.removeCallbacks(runnable2);
            }
            if (this.f15233o) {
                return;
            }
            try {
                com.mbridge.msdk.reward.c.a.a(this.f15230l, com.mbridge.msdk.foundation.controller.b.d().g(), "preload temp onPageFinish", this.f15227i, this.f15222d, this.f15223e, this.f15230l.getRequestIdNotice(), System.currentTimeMillis() - this.f15232n);
            } catch (Exception unused) {
            }
            if (!str.contains("wfr=1")) {
                String str2 = this.f15227i + "_" + this.f15226h;
                com.mbridge.msdk.videocommon.download.i.a().d(this.f15227i + "_" + this.f15223e + "_" + this.f15226h, true);
                Runnable runnable3 = this.f15220b;
                if (runnable3 != null && (handler = this.f15219a) != null) {
                    handler.removeCallbacks(runnable3);
                }
                a.C0306a c0306a = this.f15229k;
                if (c0306a != null) {
                    c0306a.a(true);
                }
                if (this.f15221c) {
                    if (this.f15230l.isBidCampaign()) {
                        com.mbridge.msdk.videocommon.a.a(287, this.f15230l.getRequestIdNotice(), this.f15229k);
                    } else {
                        com.mbridge.msdk.videocommon.a.b(287, this.f15230l.getRequestIdNotice(), this.f15229k);
                    }
                } else if (this.f15230l.isBidCampaign()) {
                    com.mbridge.msdk.videocommon.a.a(94, this.f15230l.getRequestIdNotice(), this.f15229k);
                } else {
                    com.mbridge.msdk.videocommon.a.b(94, this.f15230l.getRequestIdNotice(), this.f15229k);
                }
                j jVar = this.f15224f;
                if (jVar != null) {
                    jVar.a(str2, this.f15228j, this.f15227i, this.f15223e, this.f15226h, this.f15229k);
                }
            } else {
                Handler handler3 = this.f15219a;
                if (handler3 != null && (runnable = this.f15235q) != null) {
                    handler3.postDelayed(runnable, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                }
            }
            com.mbridge.msdk.mbsignalcommon.windvane.g.a().a(webView);
            this.f15233o = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x01f4 A[Catch: all -> 0x0222, TRY_ENTER, TryCatch #1 {, blocks: (B:4:0x000d, B:7:0x0033, B:12:0x0047, B:14:0x0064, B:16:0x0089, B:18:0x0098, B:19:0x009f, B:20:0x00a2, B:22:0x00bb, B:24:0x00c1, B:26:0x00cb, B:29:0x00d2, B:31:0x00d8, B:32:0x00e2, B:34:0x00e8, B:36:0x00fc, B:38:0x010a, B:44:0x0113, B:46:0x0117, B:47:0x0124, B:50:0x0175, B:53:0x018b, B:56:0x01ab, B:62:0x01f4, B:63:0x0213, B:65:0x0217, B:73:0x011e), top: B:3:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0217 A[Catch: all -> 0x0222, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x000d, B:7:0x0033, B:12:0x0047, B:14:0x0064, B:16:0x0089, B:18:0x0098, B:19:0x009f, B:20:0x00a2, B:22:0x00bb, B:24:0x00c1, B:26:0x00cb, B:29:0x00d2, B:31:0x00d8, B:32:0x00e2, B:34:0x00e8, B:36:0x00fc, B:38:0x010a, B:44:0x0113, B:46:0x0117, B:47:0x0124, B:50:0x0175, B:53:0x018b, B:56:0x01ab, B:62:0x01f4, B:63:0x0213, B:65:0x0217, B:73:0x011e), top: B:3:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void a(boolean r27, android.os.Handler r28, boolean r29, boolean r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, int r36, com.mbridge.msdk.foundation.entity.CampaignEx r37, java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r38, java.lang.String r39, java.lang.String r40, com.mbridge.msdk.videocommon.d.c r41, com.mbridge.msdk.reward.adapter.b.j r42, boolean r43) {
        /*
            Method dump skipped, instructions count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.b.a(boolean, android.os.Handler, boolean, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, com.mbridge.msdk.foundation.entity.CampaignEx, java.util.concurrent.CopyOnWriteArrayList, java.lang.String, java.lang.String, com.mbridge.msdk.videocommon.d.c, com.mbridge.msdk.reward.adapter.b$j, boolean):void");
    }

    /* compiled from: RewardCampaignsResourceManager.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.b$b, reason: collision with other inner class name */
    private static class C0283b extends com.mbridge.msdk.mbsignalcommon.b.a {

        /* renamed from: a, reason: collision with root package name */
        private final Handler f15147a;

        /* renamed from: b, reason: collision with root package name */
        private final Runnable f15148b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f15149c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f15150d;

        /* renamed from: e, reason: collision with root package name */
        private int f15151e;

        /* renamed from: f, reason: collision with root package name */
        private String f15152f;

        /* renamed from: g, reason: collision with root package name */
        private String f15153g;

        /* renamed from: h, reason: collision with root package name */
        private String f15154h;

        /* renamed from: i, reason: collision with root package name */
        private String f15155i;

        /* renamed from: j, reason: collision with root package name */
        private a.C0306a f15156j;

        /* renamed from: k, reason: collision with root package name */
        private CampaignEx f15157k;

        /* renamed from: l, reason: collision with root package name */
        private CopyOnWriteArrayList<CampaignEx> f15158l;

        /* renamed from: m, reason: collision with root package name */
        private com.mbridge.msdk.videocommon.d.c f15159m;

        /* renamed from: n, reason: collision with root package name */
        private final j f15160n;

        /* renamed from: o, reason: collision with root package name */
        private boolean f15161o;

        /* renamed from: p, reason: collision with root package name */
        private boolean f15162p;

        /* renamed from: q, reason: collision with root package name */
        private boolean f15163q;

        /* renamed from: r, reason: collision with root package name */
        private int f15164r = 0;

        /* renamed from: s, reason: collision with root package name */
        private boolean f15165s;
        private long t;

        public C0283b(boolean z, Handler handler, Runnable runnable, boolean z2, boolean z3, int i2, String str, String str2, String str3, String str4, a.C0306a c0306a, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.videocommon.d.c cVar, j jVar, boolean z4, long j2) {
            this.f15147a = handler;
            this.f15148b = runnable;
            this.f15149c = z2;
            this.f15150d = z3;
            this.f15151e = i2;
            this.f15152f = str;
            this.f15154h = str2;
            this.f15153g = str3;
            this.f15155i = str4;
            this.f15156j = c0306a;
            this.f15157k = campaignEx;
            this.f15158l = copyOnWriteArrayList;
            this.f15159m = cVar;
            this.f15160n = jVar;
            this.f15161o = z4;
            this.f15165s = z;
            this.t = j2;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.b.a, com.mbridge.msdk.mbsignalcommon.windvane.d
        public final void a(WebView webView, int i2) {
            Runnable runnable;
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("result", i2 + "");
                hashMap.put("type", "1");
                com.mbridge.msdk.foundation.same.report.m.a().a("2000155", this.f15157k, hashMap);
            } catch (Throwable th) {
                aa.d("RVWindVaneWebView", th.getMessage());
            }
            if (this.f15163q) {
                return;
            }
            try {
                com.mbridge.msdk.reward.c.a.a(this.f15157k, com.mbridge.msdk.foundation.controller.b.d().g(), "preload tpl readyState: " + i2, this.f15153g, this.f15150d, this.f15155i, this.f15157k.getRequestIdNotice(), System.currentTimeMillis() - this.t);
            } catch (Exception unused) {
            }
            String str = this.f15153g + "_" + this.f15152f;
            if (i2 == 1) {
                if (this.f15161o) {
                    com.mbridge.msdk.videocommon.a.e(this.f15153g + "_" + this.f15155i);
                } else {
                    com.mbridge.msdk.videocommon.a.d(this.f15153g + "_" + this.f15155i);
                }
                com.mbridge.msdk.videocommon.a.a(this.f15153g + "_" + this.f15155i + "_" + this.f15152f, this.f15156j, true, this.f15161o);
                Handler handler = this.f15147a;
                if (handler != null && (runnable = this.f15148b) != null) {
                    handler.removeCallbacks(runnable);
                }
                com.mbridge.msdk.videocommon.download.i.a().d(this.f15153g + "_" + this.f15155i + "_" + this.f15152f, true);
                a.C0306a c0306a = this.f15156j;
                if (c0306a != null) {
                    c0306a.a(true);
                }
                j jVar = this.f15160n;
                if (jVar != null) {
                    jVar.a(str, this.f15154h, this.f15153g, this.f15155i, this.f15152f, this.f15156j);
                }
            } else {
                com.mbridge.msdk.videocommon.download.i.a().d(this.f15153g + "_" + this.f15155i + "_" + this.f15152f, false);
                a.C0306a c0306a2 = this.f15156j;
                if (c0306a2 != null) {
                    c0306a2.a(false);
                }
                if (this.f15160n != null) {
                    this.f15160n.a(str, this.f15154h, this.f15153g, this.f15155i, this.f15152f, this.f15156j, new com.mbridge.msdk.foundation.entity.e(8, "state 2"));
                }
            }
            this.f15163q = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.b.a
        public final void a(WebView webView, String str, String str2, int i2, int i3) {
            boolean z = true;
            if (i2 == 1) {
                try {
                    com.mbridge.msdk.reward.b.a aVar = new com.mbridge.msdk.reward.b.a();
                    aVar.b(false);
                    if (i3 != 2) {
                        z = false;
                    }
                    aVar.a(z);
                    aVar.b(str, str2);
                    aVar.a(new com.mbridge.msdk.video.bt.module.b.a(null));
                    aVar.a(false, (Map<String, String>) new HashMap());
                } catch (Exception unused) {
                }
            }
        }

        /* JADX WARN: Can't wrap try/catch for region: R(6:12|(3:15|16|(3:21|(3:23|24|25)(2:33|(1:38)(1:37))|26))|44|45|46|26) */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x0126, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x0129, code lost:
        
            if (com.mbridge.msdk.MBridgeConstans.DEBUG != false) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x012b, code lost:
        
            com.mbridge.msdk.foundation.tools.aa.d("RewardCampaignsResourceManager", r0.getLocalizedMessage());
         */
        @Override // com.mbridge.msdk.mbsignalcommon.b.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a(java.lang.Object r18, java.lang.String r19) {
            /*
                Method dump skipped, instructions count: 331
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.b.C0283b.a(java.lang.Object, java.lang.String):void");
        }

        @Override // com.mbridge.msdk.mbsignalcommon.b.a, com.mbridge.msdk.mbsignalcommon.windvane.d
        public final void a(WebView webView, String str) {
            Runnable runnable;
            super.a(webView, str);
            if (this.f15162p) {
                return;
            }
            try {
                com.mbridge.msdk.reward.c.a.a(this.f15157k, com.mbridge.msdk.foundation.controller.b.d().g(), "preload tpl onPageFinish", this.f15153g, this.f15150d, this.f15155i, this.f15157k.getRequestIdNotice(), System.currentTimeMillis() - this.t);
            } catch (Exception unused) {
            }
            String str2 = this.f15153g + "_" + this.f15152f;
            if (!str.contains("wfr=1")) {
                com.mbridge.msdk.videocommon.download.i.a().d(this.f15153g + "_" + this.f15155i + "_" + this.f15152f, true);
                Handler handler = this.f15147a;
                if (handler != null && (runnable = this.f15148b) != null) {
                    handler.removeCallbacks(runnable);
                }
                a.C0306a c0306a = this.f15156j;
                if (c0306a != null) {
                    c0306a.a(true);
                }
                j jVar = this.f15160n;
                if (jVar != null) {
                    jVar.a(str2, this.f15154h, this.f15153g, this.f15155i, this.f15152f, this.f15156j);
                }
            }
            com.mbridge.msdk.mbsignalcommon.windvane.g.a().a(webView);
            this.f15162p = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.b.a, com.mbridge.msdk.mbsignalcommon.windvane.d
        public final void a(WebView webView, int i2, String str, String str2) {
            super.a(webView, i2, str, str2);
            com.mbridge.msdk.videocommon.download.i.a().d(this.f15153g + "_" + this.f15155i + "_" + this.f15152f, false);
            if (this.f15160n != null) {
                String str3 = this.f15153g + "_" + this.f15152f;
                a.C0306a c0306a = this.f15156j;
                if (c0306a != null) {
                    c0306a.a(false);
                }
                this.f15160n.a(str3, this.f15154h, this.f15153g, this.f15155i, this.f15152f, this.f15156j, new com.mbridge.msdk.foundation.entity.e(8, str));
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.b.a, com.mbridge.msdk.mbsignalcommon.windvane.d
        public final void a(WebView webView) {
            if (webView != null) {
                try {
                    try {
                        LinkedHashMap<String, View> b2 = com.mbridge.msdk.video.bt.a.c.a().b(this.f15153g, this.f15155i);
                        if (b2 != null && !b2.isEmpty()) {
                            for (View view : b2.values()) {
                                if (view instanceof MBridgeBTContainer) {
                                    ((MBridgeBTContainer) view).addNativeCloseButtonWhenWebViewCrash();
                                }
                            }
                        }
                    } catch (Throwable th) {
                        aa.d("OperateViews", th.getMessage());
                    }
                } catch (Throwable th2) {
                    aa.d("RVWindVaneWebView", th2.getMessage());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RewardCampaignsResourceManager.java */
    static final class m {

        /* renamed from: a, reason: collision with root package name */
        private static final b f15268a = new b();
    }

    /* compiled from: RewardCampaignsResourceManager.java */
    private static class l extends com.mbridge.msdk.mbsignalcommon.b.b {

        /* renamed from: a, reason: collision with root package name */
        private String f15257a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f15258b;

        /* renamed from: c, reason: collision with root package name */
        private final WindVaneWebView f15259c;

        /* renamed from: d, reason: collision with root package name */
        private final String f15260d;

        /* renamed from: e, reason: collision with root package name */
        private final String f15261e;

        /* renamed from: f, reason: collision with root package name */
        private final a.C0306a f15262f;

        /* renamed from: g, reason: collision with root package name */
        private final CampaignEx f15263g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f15264h;

        /* renamed from: i, reason: collision with root package name */
        private String f15265i;

        /* renamed from: j, reason: collision with root package name */
        private boolean f15266j;

        /* renamed from: k, reason: collision with root package name */
        private boolean f15267k;

        public l(String str, boolean z, WindVaneWebView windVaneWebView, String str2, String str3, a.C0306a c0306a, CampaignEx campaignEx, boolean z2, String str4) {
            this.f15258b = z;
            this.f15259c = windVaneWebView;
            this.f15260d = str2;
            this.f15261e = str3;
            this.f15262f = c0306a;
            this.f15263g = campaignEx;
            this.f15257a = str;
            this.f15264h = z2;
            this.f15265i = str4;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.b.b, com.mbridge.msdk.mbsignalcommon.windvane.d
        public final void a(WebView webView, int i2) {
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("result", i2 + "");
                hashMap.put("type", "2");
                com.mbridge.msdk.foundation.same.report.m.a().a("2000155", this.f15263g, hashMap);
            } catch (Throwable th) {
                aa.d("WindVaneWebView", th.getMessage());
            }
            if (this.f15267k) {
                return;
            }
            if (this.f15259c != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", this.f15257a);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", i2);
                    jSONObject2.put("error", "");
                    jSONObject.put("data", jSONObject2);
                    com.mbridge.msdk.mbsignalcommon.windvane.g.a().a((WebView) this.f15259c, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        aa.d("WindVaneWebView", e2.getLocalizedMessage());
                    }
                }
            }
            String str = this.f15261e + "_" + this.f15263g.getId() + "_" + this.f15263g.getRequestId() + "_" + this.f15260d;
            if (i2 == 1) {
                com.mbridge.msdk.videocommon.download.i.a().d(this.f15261e + "_" + this.f15265i + "_" + this.f15260d, true);
                a.C0306a c0306a = this.f15262f;
                if (c0306a != null) {
                    c0306a.a(true);
                }
                if (this.f15258b) {
                    if (this.f15263g.isBidCampaign()) {
                        com.mbridge.msdk.videocommon.a.a(str, this.f15262f, false, this.f15264h);
                    } else {
                        com.mbridge.msdk.videocommon.a.a(str, this.f15262f, false, this.f15264h);
                    }
                } else if (this.f15263g.isBidCampaign()) {
                    com.mbridge.msdk.videocommon.a.a(str, this.f15262f, false, this.f15264h);
                } else {
                    com.mbridge.msdk.videocommon.a.a(str, this.f15262f, false, this.f15264h);
                }
            } else {
                com.mbridge.msdk.videocommon.download.i.a().d(this.f15261e + "_" + this.f15265i + "_" + this.f15260d, false);
                a.C0306a c0306a2 = this.f15262f;
                if (c0306a2 != null) {
                    c0306a2.a(false);
                }
            }
            this.f15267k = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.b.b, com.mbridge.msdk.mbsignalcommon.windvane.d
        public final void a(WebView webView, int i2, String str, String str2) {
            com.mbridge.msdk.videocommon.download.i.a().d(this.f15261e + "_" + this.f15265i + "_" + this.f15260d, false);
            a.C0306a c0306a = this.f15262f;
            if (c0306a != null) {
                c0306a.a(false);
            }
            if (this.f15259c != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", this.f15257a);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", 2);
                    jSONObject2.put("error", str);
                    jSONObject.put("data", jSONObject2);
                    com.mbridge.msdk.mbsignalcommon.windvane.g.a().a((WebView) this.f15259c, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        aa.d("WindVaneWebView", e2.getLocalizedMessage());
                    }
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.b.b, com.mbridge.msdk.mbsignalcommon.windvane.d
        public final void a(WebView webView, String str) {
            if (this.f15266j) {
                return;
            }
            if (!str.contains("wfr=1")) {
                if (this.f15259c != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("id", this.f15257a);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("result", 1);
                        jSONObject2.put("error", "");
                        jSONObject.put("data", jSONObject2);
                        com.mbridge.msdk.mbsignalcommon.windvane.g.a().a((WebView) this.f15259c, "componentReact", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            aa.d("WindVaneWebView", e2.getLocalizedMessage());
                        }
                    }
                }
                com.mbridge.msdk.videocommon.download.i.a().d(this.f15261e + "_" + this.f15265i + "_" + this.f15260d, true);
                a.C0306a c0306a = this.f15262f;
                if (c0306a != null) {
                    c0306a.a(true);
                }
                String str2 = this.f15261e + "_" + this.f15263g.getId() + "_" + this.f15263g.getRequestId() + "_" + this.f15260d;
                if (this.f15258b) {
                    if (this.f15263g.isBidCampaign()) {
                        com.mbridge.msdk.videocommon.a.a(287, this.f15263g.getRequestIdNotice(), this.f15262f);
                    } else {
                        com.mbridge.msdk.videocommon.a.a(str2, this.f15262f, false, this.f15264h);
                    }
                } else if (this.f15263g.isBidCampaign()) {
                    com.mbridge.msdk.videocommon.a.a(94, this.f15263g.getRequestIdNotice(), this.f15262f);
                } else {
                    com.mbridge.msdk.videocommon.a.a(str2, this.f15262f, false, this.f15264h);
                }
            }
            com.mbridge.msdk.mbsignalcommon.windvane.g.a().a(webView);
            this.f15266j = true;
        }
    }

    /* compiled from: RewardCampaignsResourceManager.java */
    private static class a {

        /* renamed from: a, reason: collision with root package name */
        boolean f15138a;

        /* renamed from: b, reason: collision with root package name */
        boolean f15139b;

        /* renamed from: c, reason: collision with root package name */
        int f15140c;

        /* renamed from: d, reason: collision with root package name */
        int f15141d;

        /* renamed from: e, reason: collision with root package name */
        String f15142e;

        /* renamed from: f, reason: collision with root package name */
        String f15143f;

        /* renamed from: g, reason: collision with root package name */
        int f15144g;

        /* renamed from: h, reason: collision with root package name */
        CopyOnWriteArrayList<CampaignEx> f15145h;

        /* renamed from: i, reason: collision with root package name */
        CopyOnWriteArrayList<CampaignEx> f15146i;

        public a(boolean z, boolean z2, int i2, int i3, String str, String str2, int i4, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.f15138a = z;
            this.f15139b = z2;
            this.f15140c = i2;
            this.f15141d = i3;
            this.f15142e = str;
            this.f15143f = str2;
            this.f15144g = i4;
            this.f15145h = copyOnWriteArrayList;
            this.f15146i = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
        }
    }

    private synchronized WindVaneWebView a(boolean z) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return 0;
        }
        try {
            if (campaignEx.getAabEntity() != null) {
                return campaignEx.getAabEntity().h3c;
            }
            return 0;
        } catch (Throwable th) {
            aa.d("RewardCampaignsResourceManager", th.getMessage());
            return 0;
        }
    }

    static /* synthetic */ void a(b bVar, Context context, String str, String str2, String str3, CampaignEx campaignEx, String str4, i iVar, CopyOnWriteArrayList copyOnWriteArrayList) {
        if (TextUtils.isEmpty(str4) || campaignEx.isMraid()) {
            return;
        }
        HashMap hashMap = new HashMap();
        try {
            hashMap.put(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, campaignEx.getCurrentLRid());
            hashMap.put("down_type", "3");
            try {
                hashMap.put("h3c", String.valueOf(bVar.a(campaignEx)));
            } catch (Exception unused) {
                if (!str4.contains(".zip")) {
                }
                boolean isEmpty = TextUtils.isEmpty(com.mbridge.msdk.videocommon.download.h.a().b(str4));
                try {
                    d dVar = new d(497, str, str2, str3, campaignEx, iVar, bVar.f15098a, copyOnWriteArrayList);
                    dVar.a(isEmpty);
                    com.mbridge.msdk.videocommon.download.g.a().a(hashMap, str4, dVar);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        aa.d("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                        return;
                    }
                    return;
                }
            }
        } catch (Exception unused2) {
        }
        if (!str4.contains(".zip") && str4.contains("md5filename")) {
            boolean isEmpty2 = TextUtils.isEmpty(com.mbridge.msdk.videocommon.download.g.a().b(str4));
            try {
                g gVar = new g(context, str, str2, str3, campaignEx, 497, bVar.f15098a, iVar, copyOnWriteArrayList);
                gVar.a(isEmpty2);
                com.mbridge.msdk.videocommon.download.g.a().a(hashMap, str4, gVar);
                return;
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    aa.d("RewardCampaignsResourceManager", e3.getLocalizedMessage());
                    return;
                }
                return;
            }
        }
        boolean isEmpty3 = TextUtils.isEmpty(com.mbridge.msdk.videocommon.download.h.a().b(str4));
        d dVar2 = new d(497, str, str2, str3, campaignEx, iVar, bVar.f15098a, copyOnWriteArrayList);
        dVar2.a(isEmpty3);
        com.mbridge.msdk.videocommon.download.g.a().a(hashMap, str4, dVar2);
    }

    static /* synthetic */ void a(n nVar, CampaignEx campaignEx) {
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
            aa.d("RewardCampaignsResourceManager", e2.getMessage());
        }
    }

    static /* synthetic */ void a(b bVar, final Context context, final int i2, final CampaignEx campaignEx, final String str, final String str2, final String str3, final String str4) {
        com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.4
            @Override // java.lang.Runnable
            public final void run() {
                if (campaignEx == null || context == null) {
                    return;
                }
                try {
                    n nVar = new n();
                    nVar.s("2000045");
                    Context context2 = context;
                    if (context2 != null) {
                        nVar.d(w.r(context2.getApplicationContext()));
                    }
                    nVar.e(i2);
                    CampaignEx campaignEx2 = campaignEx;
                    if (campaignEx2 != null) {
                        nVar.r(campaignEx2.getId());
                        nVar.n(campaignEx.getRequestId());
                        nVar.o(campaignEx.getCurrentLRid());
                        nVar.p(campaignEx.getRequestIdNotice());
                    }
                    nVar.i(str);
                    nVar.t(str2);
                    nVar.q(str3);
                    if (!TextUtils.isEmpty(str4)) {
                        nVar.m(str4);
                    }
                    if (ac.a().a("r_l_b_m_t_r_i", true)) {
                        nVar.a(1);
                        b.a(nVar, campaignEx);
                        com.mbridge.msdk.foundation.same.report.m.a().a(nVar, campaignEx);
                        return;
                    }
                    q.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.b.d().g())).a(nVar);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        aa.d("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                    }
                }
            }
        });
    }

    static /* synthetic */ void a(b bVar, boolean z, WindVaneWebView windVaneWebView, String str, int i2, CampaignEx campaignEx, CopyOnWriteArrayList copyOnWriteArrayList, String str2, String str3, com.mbridge.msdk.videocommon.d.c cVar, String str4, boolean z2) {
        com.mbridge.msdk.video.signal.a.j jVar;
        String requestId;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("type", "2");
            com.mbridge.msdk.foundation.same.report.m.a().a(campaignEx);
            com.mbridge.msdk.foundation.same.report.m.a().a("2000154", campaignEx, hashMap);
            a.C0306a c0306a = new a.C0306a();
            WindVaneWebView a2 = m.f15268a.a(false);
            if (a2 == null) {
                a2 = new WindVaneWebView(com.mbridge.msdk.foundation.controller.b.d().g());
                if (campaignEx != null) {
                    a2.setLocalRequestId(campaignEx.getCurrentLRid());
                    a2.setTempTypeForMetrics(2);
                }
            }
            WindVaneWebView windVaneWebView2 = a2;
            c0306a.a(windVaneWebView2);
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                CopyOnWriteArrayList<CampaignEx> a3 = com.mbridge.msdk.videocommon.download.c.getInstance().a(str3);
                if (a3 != null && a3.size() > 0) {
                    for (int i3 = 0; i3 < copyOnWriteArrayList.size(); i3++) {
                        CampaignEx campaignEx2 = (CampaignEx) copyOnWriteArrayList.get(i3);
                        for (CampaignEx campaignEx3 : a3) {
                            if (campaignEx3.getId().equals(campaignEx2.getId()) && campaignEx3.getRequestId().equals(campaignEx2.getRequestId())) {
                                campaignEx2.setReady(true);
                                copyOnWriteArrayList.set(i3, campaignEx2);
                            }
                        }
                    }
                }
                jVar = new com.mbridge.msdk.video.signal.a.j(null, campaignEx, copyOnWriteArrayList);
                requestId = ((CampaignEx) copyOnWriteArrayList.get(0)).getRequestId();
            } else {
                jVar = new com.mbridge.msdk.video.signal.a.j(null, campaignEx);
                requestId = campaignEx.getRequestId();
            }
            String str5 = requestId;
            com.mbridge.msdk.video.signal.a.j jVar2 = jVar;
            jVar2.a(i2);
            jVar2.a(str3);
            jVar2.c(str4);
            jVar2.a(cVar);
            jVar2.d(z);
            windVaneWebView2.setWebViewListener(new l(str4, false, windVaneWebView, str, str3, c0306a, campaignEx, z2, str5));
            windVaneWebView2.setObject(jVar2);
            windVaneWebView2.loadUrl(str2);
            windVaneWebView2.setRid(str5);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                aa.d("RewardCampaignsResourceManager", e2.getLocalizedMessage());
            }
        }
    }
}
