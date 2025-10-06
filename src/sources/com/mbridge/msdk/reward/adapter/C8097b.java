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
import com.ironsource.sdk.precache.C7271a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.C7536c;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.entity.C7592e;
import com.mbridge.msdk.foundation.entity.C7601n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7555q;
import com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7698n;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7714ac;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7736k;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.mbsignalcommon.p379b.C7857a;
import com.mbridge.msdk.mbsignalcommon.p379b.C7858b;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.reward.p384b.C8099a;
import com.mbridge.msdk.reward.p385c.C8100a;
import com.mbridge.msdk.video.p396bt.module.MBridgeBTContainer;
import com.mbridge.msdk.video.p396bt.module.p399b.C8258a;
import com.mbridge.msdk.video.p396bt.p397a.C8221c;
import com.mbridge.msdk.video.signal.p419a.C8404j;
import com.mbridge.msdk.videocommon.C8511a;
import com.mbridge.msdk.videocommon.download.C8524c;
import com.mbridge.msdk.videocommon.download.C8528g;
import com.mbridge.msdk.videocommon.download.C8529h;
import com.mbridge.msdk.videocommon.download.C8530i;
import com.mbridge.msdk.videocommon.listener.InterfaceC8536a;
import com.mbridge.msdk.videocommon.p423d.C8519a;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import com.mbridge.msdk.videocommon.p423d.C8521c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* compiled from: RewardCampaignsResourceManager.java */
/* renamed from: com.mbridge.msdk.reward.adapter.b */
/* loaded from: classes3.dex */
public final class C8097b {

    /* renamed from: b */
    private static ConcurrentHashMap<String, a> f22176b;

    /* renamed from: a */
    private final h f22177a;

    /* renamed from: c */
    private boolean f22178c;

    /* renamed from: d */
    private final String f22179d;

    /* renamed from: e */
    private final String f22180e;

    /* renamed from: f */
    private final String f22181f;

    /* renamed from: g */
    private volatile List<WindVaneWebView> f22182g;

    /* compiled from: RewardCampaignsResourceManager.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.b$c */
    public interface c {
        /* renamed from: a */
        void mo27281a(String str, String str2, String str3, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList);

        /* renamed from: a */
        void mo27282a(String str, String str2, String str3, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, C7592e c7592e);
    }

    /* compiled from: RewardCampaignsResourceManager.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.b$i */
    public interface i {
        /* renamed from: a */
        void mo27298a(String str, String str2, String str3, String str4);

        /* renamed from: a */
        void mo27299a(String str, String str2, String str3, String str4, C7592e c7592e);
    }

    /* compiled from: RewardCampaignsResourceManager.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.b$j */
    public interface j {
        /* renamed from: a */
        void mo27300a(String str, String str2, String str3, String str4, String str5, C8511a.a aVar);

        /* renamed from: a */
        void mo27301a(String str, String str2, String str3, String str4, String str5, C8511a.a aVar, C7592e c7592e);
    }

    private C8097b() {
        this.f22179d = CampaignEx.JSON_KEY_LOCAL_REQUEST_ID;
        this.f22180e = "down_type";
        this.f22181f = "h3c";
        this.f22182g = new ArrayList(6);
        HandlerThread handlerThread = new HandlerThread("mb-reward-load-thread");
        f22176b = new ConcurrentHashMap<>();
        handlerThread.start();
        this.f22177a = new h(handlerThread.getLooper());
    }

    /* renamed from: a */
    public static C8097b m27266a() {
        return m.f22348a;
    }

    /* renamed from: a */
    public final synchronized void m27278a(final Context context, boolean z, int i2, boolean z2, final int i3, final String str, final String str2, final String str3, final CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, c cVar, final i iVar) {
        String str4 = str2 + "_" + str3;
        f22176b.put(str4, new a(z, z2, i2, copyOnWriteArrayList.size(), str2, str3, i3, copyOnWriteArrayList));
        this.f22177a.m27296a(str, str2, str3, cVar);
        this.f22177a.m27295a(context);
        this.f22177a.m27297a(str4, copyOnWriteArrayList);
        this.f22177a.post(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.1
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
                throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.C8097b.AnonymousClass1.run():void");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m27268a(final int i2, final CampaignEx campaignEx, String str, String str2) {
        C7736k.m26363a(i2, str, str2, new C7736k.a() { // from class: com.mbridge.msdk.reward.adapter.b.2
            @Override // com.mbridge.msdk.foundation.tools.C7736k.a
            /* renamed from: a */
            public final void mo26367a(String str3, String str4, String str5, String str6, boolean z) {
                if (z) {
                    return;
                }
                try {
                    C7601n c7601n = new C7601n();
                    int i3 = i2;
                    if (i3 == 0) {
                        c7601n.m25603a(1);
                        c7601n.m25615e(1);
                        c7601n.m25644s("2000045");
                    } else if (i3 == 1) {
                        c7601n.m25603a(2);
                        c7601n.m25615e(1);
                        c7601n.m25644s("2000045");
                    } else if (i3 == 2) {
                        c7601n.m25615e(14);
                        c7601n.m25644s("2000043");
                        c7601n.m25606b(campaignEx.isMraid() ? C7601n.f20431a : C7601n.f20432b);
                        c7601n.m25620g("1");
                    }
                    C8097b.m27269a(c7601n, campaignEx);
                    c7601n.m25642r(campaignEx.getId());
                    c7601n.m25618f(str3);
                    c7601n.m25634n(campaignEx.getRequestId());
                    c7601n.m25636o(campaignEx.getCurrentLRid());
                    c7601n.m25638p(campaignEx.getRequestIdNotice());
                    c7601n.m25632m(str6);
                    C7697m.m26065a().m26082a(c7601n, campaignEx);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                    }
                }
            }

            @Override // com.mbridge.msdk.foundation.tools.C7736k.a
            /* renamed from: a */
            public final void mo26366a(String str3, DownloadError downloadError) {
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
                C7601n c7601n = new C7601n();
                int i3 = i2;
                if (i3 == 0) {
                    c7601n.m25603a(1);
                    c7601n.m25615e(3);
                    c7601n.m25644s("2000045");
                } else if (i3 == 1) {
                    c7601n.m25603a(2);
                    c7601n.m25615e(3);
                    c7601n.m25644s("2000045");
                } else if (i3 == 2) {
                    c7601n.m25603a(3);
                    c7601n.m25615e(3);
                    c7601n.m25644s("2000043");
                    c7601n.m25606b(campaignEx.isMraid() ? C7601n.f20431a : C7601n.f20432b);
                    c7601n.m25620g("1");
                }
                C8097b.m27269a(c7601n, campaignEx);
                c7601n.m25642r(campaignEx.getId());
                c7601n.m25618f(str3);
                c7601n.m25634n(campaignEx.getRequestId());
                c7601n.m25636o(campaignEx.getCurrentLRid());
                c7601n.m25638p(campaignEx.getRequestIdNotice());
                c7601n.m25646t(str4);
                C7697m.m26065a().m26082a(c7601n, campaignEx);
            }
        }, campaignEx);
    }

    /* renamed from: a */
    public final synchronized void m27277a(final Context context, final CampaignEx campaignEx, final String str, final String str2, final String str3, final i iVar) {
        this.f22177a.m27295a(context);
        if (campaignEx != null) {
            String cMPTEntryUrl = campaignEx.getCMPTEntryUrl();
            if (campaignEx.isDynamicView()) {
                if (C7717af.m26276b(MBridgeConstans.DYNAMIC_VIEW_KEY_DY_VIEW, cMPTEntryUrl)) {
                    m27268a(0, campaignEx, campaignEx.getMof_tplid() + "", cMPTEntryUrl);
                }
                C8530i.m28945a().m28949b(cMPTEntryUrl, true);
                Message obtain = Message.obtain();
                obtain.what = 105;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                bundle.putString("request_id", str3);
                bundle.putString("url", cMPTEntryUrl);
                obtain.setData(bundle);
                this.f22177a.sendMessage(obtain);
                if (iVar != null) {
                    iVar.mo27298a(str, str2, str3, cMPTEntryUrl);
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
                    hashMap.put("h3c", String.valueOf(m27262a(campaignEx)));
                } catch (Exception unused) {
                }
                C8528g.m28933a().m28938a(hashMap, campaignEx.getCMPTEntryUrl(), new C8528g.d() { // from class: com.mbridge.msdk.reward.adapter.b.3
                    @Override // com.mbridge.msdk.videocommon.download.C8528g.a
                    /* renamed from: a */
                    public final void mo24034a(String str4, String str5, boolean z) {
                        try {
                            C8530i.m28945a().m28949b(str4, true);
                            Message obtain2 = Message.obtain();
                            obtain2.what = 105;
                            Bundle bundle2 = new Bundle();
                            bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                            bundle2.putString(MBridgeConstans.PLACEMENT_ID, str);
                            bundle2.putString("request_id", str3);
                            bundle2.putString("url", str4);
                            obtain2.setData(bundle2);
                            C8097b.this.f22177a.sendMessage(obtain2);
                            i iVar2 = iVar;
                            if (iVar2 != null) {
                                iVar2.mo27298a(str, str2, str3, str4);
                            }
                            if (z) {
                                return;
                            }
                            C8097b.m27271a(C8097b.this, context, 1, campaignEx, str4, "", str2, str5);
                        } catch (Exception e2) {
                            C8530i.m28945a().m28949b(str4, false);
                            Message obtain3 = Message.obtain();
                            obtain3.what = 205;
                            Bundle bundle3 = new Bundle();
                            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                            bundle3.putString(MBridgeConstans.PLACEMENT_ID, str);
                            bundle3.putString("request_id", str3);
                            bundle3.putString("url", str4);
                            obtain3.setData(bundle3);
                            C8097b.this.f22177a.sendMessage(obtain3);
                            if (iVar != null) {
                                try {
                                    iVar.mo27299a(str, str2, str3, str4, new C7592e(5, e2.getLocalizedMessage()));
                                } catch (Exception unused2) {
                                }
                            }
                            C8097b.m27271a(C8097b.this, context, 3, campaignEx, str4, e2.getLocalizedMessage(), str2, str5);
                            if (MBridgeConstans.DEBUG) {
                                C7712aa.m26198d("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                            }
                        }
                    }

                    @Override // com.mbridge.msdk.videocommon.download.C8528g.a
                    /* renamed from: a */
                    public final void mo24033a(String str4, String str5) {
                        try {
                            C8530i.m28945a().m28949b(str5, false);
                            Message obtain2 = Message.obtain();
                            obtain2.what = 205;
                            Bundle bundle2 = new Bundle();
                            bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                            bundle2.putString(MBridgeConstans.PLACEMENT_ID, str);
                            bundle2.putString("request_id", str3);
                            bundle2.putString("url", str5);
                            bundle2.putString("message", str4);
                            obtain2.setData(bundle2);
                            C8097b.this.f22177a.sendMessage(obtain2);
                            if (iVar != null) {
                                try {
                                    iVar.mo27299a(str, str2, str3, str5, new C7592e(5, str4));
                                } catch (Exception unused2) {
                                }
                            }
                            C8097b.m27271a(C8097b.this, context, 3, campaignEx, str5, str4, str2, "");
                        } catch (Exception e2) {
                            C8530i.m28945a().m28949b(str5, false);
                            Message obtain3 = Message.obtain();
                            obtain3.what = 105;
                            Bundle bundle3 = new Bundle();
                            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                            bundle3.putString(MBridgeConstans.PLACEMENT_ID, str);
                            bundle3.putString("request_id", str3);
                            bundle3.putString("url", str5);
                            bundle3.putString("message", e2.getMessage());
                            obtain3.setData(bundle3);
                            C8097b.this.f22177a.sendMessage(obtain3);
                            if (iVar != null) {
                                try {
                                    iVar.mo27299a(str, str2, str3, str5, new C7592e(5, str4));
                                } catch (Exception unused3) {
                                }
                            }
                            if (MBridgeConstans.DEBUG) {
                                C7712aa.m26198d("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                            }
                        }
                    }
                });
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26198d("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                }
            }
        }
    }

    /* compiled from: RewardCampaignsResourceManager.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.b$e */
    private static final class e implements InterfaceC7618c {

        /* renamed from: a */
        private Handler f22262a;

        /* renamed from: b */
        private int f22263b;

        /* renamed from: c */
        private String f22264c;

        /* renamed from: d */
        private String f22265d;

        /* renamed from: e */
        private String f22266e;

        /* renamed from: f */
        private CampaignEx f22267f;

        public e(Handler handler, int i2, String str, String str2, String str3, CampaignEx campaignEx) {
            this.f22262a = handler;
            this.f22263b = i2;
            this.f22265d = str;
            this.f22264c = str2;
            this.f22266e = str3;
            this.f22267f = campaignEx;
        }

        @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
        public final void onSuccessLoad(Bitmap bitmap, String str) {
            C8530i.m28945a().m28951c(str, true);
            Message obtain = Message.obtain();
            obtain.what = this.f22263b == 0 ? 102 : 104;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f22264c);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f22265d);
            bundle.putString("request_id", this.f22266e);
            obtain.setData(bundle);
            this.f22262a.sendMessage(obtain);
        }

        @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
        public final void onFailedLoad(final String str, String str2) {
            Message obtain = Message.obtain();
            obtain.what = this.f22263b == 0 ? 202 : 204;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f22264c);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f22265d);
            bundle.putString("request_id", this.f22266e);
            obtain.setData(bundle);
            this.f22262a.sendMessage(obtain);
            Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.e.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (e.this.f22267f != null) {
                        try {
                            C7555q m25390a = C7555q.m25390a(C7546h.m25341a(C7535b.m25216d().m25238g()));
                            C7712aa.m26192a("RewardCampaignsResourceManager", "campaign is null");
                            C7601n c7601n = new C7601n();
                            c7601n.m25644s("2000044");
                            c7601n.m25612d(C7748w.m26456r(C7535b.m25216d().m25238g()));
                            c7601n.m25642r(e.this.f22267f.getId());
                            c7601n.m25613d(e.this.f22267f.getImageUrl());
                            c7601n.m25634n(e.this.f22267f.getRequestId());
                            c7601n.m25638p(e.this.f22267f.getRequestIdNotice());
                            c7601n.m25640q(e.this.f22264c);
                            c7601n.m25646t(str);
                            m25390a.m25392a(c7601n);
                        } catch (Exception e2) {
                            if (MBridgeConstans.DEBUG) {
                                C7712aa.m26198d("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                            }
                        }
                    }
                }
            };
            C7536c.m25244a();
            C7630b.m25751a().execute(runnable);
        }
    }

    /* compiled from: RewardCampaignsResourceManager.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.b$f */
    private static final class f implements InterfaceC8536a {

        /* renamed from: a */
        private Handler f22270a;

        /* renamed from: b */
        private final String f22271b;

        /* renamed from: c */
        private final String f22272c;

        /* renamed from: d */
        private final String f22273d;

        public f(Handler handler, String str, String str2, String str3) {
            this.f22270a = handler;
            this.f22272c = str;
            this.f22271b = str2;
            this.f22273d = str3;
        }

        @Override // com.mbridge.msdk.videocommon.listener.InterfaceC8536a
        /* renamed from: a */
        public final void mo24039a(String str) {
            C8530i.m28945a().m28946a(str, true);
            Message obtain = Message.obtain();
            obtain.what = 100;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f22271b);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f22272c);
            bundle.putString("request_id", this.f22273d);
            bundle.putString("url", str);
            obtain.setData(bundle);
            this.f22270a.sendMessage(obtain);
        }

        @Override // com.mbridge.msdk.videocommon.listener.InterfaceC8536a
        /* renamed from: a */
        public final void mo24040a(String str, String str2) {
            C8530i.m28945a().m28946a(str2, false);
            Message obtain = Message.obtain();
            obtain.what = 200;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f22271b);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f22272c);
            bundle.putString("request_id", this.f22273d);
            bundle.putString("url", str2);
            bundle.putString("message", str);
            obtain.setData(bundle);
            this.f22270a.sendMessage(obtain);
        }
    }

    /* compiled from: RewardCampaignsResourceManager.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.b$g */
    private static final class g implements C8528g.d {

        /* renamed from: b */
        private Context f22275b;

        /* renamed from: c */
        private String f22276c;

        /* renamed from: d */
        private String f22277d;

        /* renamed from: e */
        private String f22278e;

        /* renamed from: f */
        private CampaignEx f22279f;

        /* renamed from: g */
        private int f22280g;

        /* renamed from: h */
        private Handler f22281h;

        /* renamed from: i */
        private i f22282i;

        /* renamed from: j */
        private CopyOnWriteArrayList<CampaignEx> f22283j;

        /* renamed from: a */
        private boolean f22274a = false;

        /* renamed from: k */
        private long f22284k = System.currentTimeMillis();

        public g(Context context, String str, String str2, String str3, CampaignEx campaignEx, int i2, Handler handler, i iVar, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.f22275b = context;
            this.f22277d = str;
            this.f22276c = str2;
            this.f22278e = str3;
            this.f22279f = campaignEx;
            this.f22280g = i2;
            this.f22281h = handler;
            this.f22282i = iVar;
            this.f22283j = copyOnWriteArrayList;
        }

        /* renamed from: a */
        public final void m27294a(boolean z) {
            this.f22274a = z;
        }

        @Override // com.mbridge.msdk.videocommon.download.C8528g.a
        /* renamed from: a */
        public final void mo24034a(String str, String str2, boolean z) {
            C8530i.m28945a().m28949b(str, true);
            long currentTimeMillis = System.currentTimeMillis() - this.f22284k;
            int i2 = this.f22280g;
            if (i2 == 313) {
                Message obtain = Message.obtain();
                obtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f22276c);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f22277d);
                bundle.putString("request_id", this.f22278e);
                bundle.putString("url", str);
                obtain.setData(bundle);
                this.f22281h.sendMessage(obtain);
                return;
            }
            if (i2 == 497) {
                Message obtain2 = Message.obtain();
                obtain2.what = 101;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f22276c);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.f22277d);
                bundle2.putString("request_id", this.f22278e);
                bundle2.putString("url", str);
                obtain2.setData(bundle2);
                this.f22281h.sendMessage(obtain2);
                if (this.f22274a) {
                    m27290a(14, currentTimeMillis, str, "", str2);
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
            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f22276c);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.f22277d);
            bundle3.putString("request_id", this.f22278e);
            obtain3.setData(bundle3);
            this.f22281h.sendMessage(obtain3);
            i iVar = this.f22282i;
            if (iVar != null) {
                iVar.mo27298a(this.f22277d, this.f22276c, this.f22278e, str);
            }
            if (z) {
                return;
            }
            m27291a(1, str, "", str2);
        }

        /* renamed from: a */
        private void m27291a(final int i2, final String str, final String str2, final String str3) {
            C7630b.m25752b().execute(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.g.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (g.this.f22279f == null || g.this.f22275b == null) {
                        return;
                    }
                    try {
                        C7601n c7601n = new C7601n();
                        c7601n.m25644s("2000045");
                        if (g.this.f22275b != null) {
                            c7601n.m25612d(C7748w.m26456r(g.this.f22275b.getApplicationContext()));
                        }
                        c7601n.m25615e(i2);
                        if (g.this.f22279f != null) {
                            c7601n.m25642r(g.this.f22279f.getId());
                            c7601n.m25634n(g.this.f22279f.getRequestId());
                            c7601n.m25636o(g.this.f22279f.getCurrentLRid());
                            c7601n.m25638p(g.this.f22279f.getRequestIdNotice());
                        }
                        c7601n.m25624i(str);
                        c7601n.m25646t(str2);
                        c7601n.m25640q(g.this.f22276c);
                        if (!TextUtils.isEmpty(str3)) {
                            c7601n.m25632m(str3);
                        }
                        if (C7714ac.m26204a().m26215a("r_l_b_m_t_r_i", true)) {
                            c7601n.m25603a(2);
                            C8097b.m27269a(c7601n, g.this.f22279f);
                            C7697m.m26065a().m26082a(c7601n, g.this.f22279f);
                            return;
                        }
                        C7555q.m25390a(C7546h.m25341a(C7535b.m25216d().m25238g())).m25392a(c7601n);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            C7712aa.m26198d("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                        }
                    }
                }
            });
        }

        /* renamed from: a */
        private void m27290a(final int i2, final long j2, final String str, final String str2, final String str3) {
            C7630b.m25752b().execute(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.g.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (g.this.f22279f == null) {
                        return;
                    }
                    try {
                        C7601n c7601n = new C7601n("2000043", i2, j2 + "", str, g.this.f22279f.getId(), g.this.f22276c, str2, "1");
                        c7601n.m25634n(g.this.f22279f.getRequestId());
                        c7601n.m25636o(g.this.f22279f.getCurrentLRid());
                        c7601n.m25638p(g.this.f22279f.getRequestIdNotice());
                        c7601n.m25642r(g.this.f22279f.getId());
                        c7601n.m25609c(g.this.f22279f.getAdSpaceT());
                        c7601n.m25632m(str3);
                        if (g.this.f22279f.getAdType() != 287) {
                            if (g.this.f22279f.getAdType() == 94) {
                                c7601n.m25622h("1");
                            }
                        } else {
                            c7601n.m25622h("3");
                        }
                        C8097b.m27269a(c7601n, g.this.f22279f);
                        C7698n.m26103a(c7601n, g.this.f22276c, g.this.f22279f);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            C7712aa.m26198d("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                        }
                    }
                }
            });
        }

        @Override // com.mbridge.msdk.videocommon.download.C8528g.a
        /* renamed from: a */
        public final void mo24033a(String str, String str2) {
            C8530i.m28945a().m28949b(str2, false);
            long currentTimeMillis = System.currentTimeMillis() - this.f22284k;
            int i2 = this.f22280g;
            if (i2 == 313) {
                Message obtain = Message.obtain();
                obtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f22276c);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f22277d);
                bundle.putString("request_id", this.f22278e);
                bundle.putString("url", str2);
                bundle.putString("message", str);
                obtain.setData(bundle);
                this.f22281h.sendMessage(obtain);
                return;
            }
            if (i2 == 497) {
                Message obtain2 = Message.obtain();
                obtain2.what = 201;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f22276c);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.f22277d);
                bundle2.putString("request_id", this.f22278e);
                bundle2.putString("url", str2);
                bundle2.putString("message", str);
                obtain2.setData(bundle2);
                this.f22281h.sendMessage(obtain2);
                if (this.f22274a) {
                    m27290a(3, currentTimeMillis, str2, "zip download failed", "");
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
            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f22276c);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.f22277d);
            bundle3.putString("request_id", this.f22278e);
            bundle3.putString("url", str2);
            bundle3.putString("message", str);
            obtain3.setData(bundle3);
            this.f22281h.sendMessage(obtain3);
            if (this.f22282i != null) {
                try {
                    this.f22282i.mo27299a(this.f22277d, this.f22276c, this.f22278e, str2, new C7592e(6, str));
                } catch (Exception unused) {
                }
            }
            m27291a(3, str2, str, "");
        }
    }

    /* compiled from: RewardCampaignsResourceManager.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.b$d */
    private static final class d implements C8528g.b {

        /* renamed from: b */
        private int f22247b;

        /* renamed from: c */
        private final String f22248c;

        /* renamed from: d */
        private final String f22249d;

        /* renamed from: e */
        private final String f22250e;

        /* renamed from: f */
        private CampaignEx f22251f;

        /* renamed from: g */
        private i f22252g;

        /* renamed from: h */
        private Handler f22253h;

        /* renamed from: i */
        private CopyOnWriteArrayList<CampaignEx> f22254i;

        /* renamed from: a */
        private boolean f22246a = false;

        /* renamed from: j */
        private final long f22255j = System.currentTimeMillis();

        public d(int i2, String str, String str2, String str3, CampaignEx campaignEx, i iVar, Handler handler, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.f22247b = i2;
            this.f22248c = str;
            this.f22249d = str2;
            this.f22250e = str3;
            this.f22251f = campaignEx;
            this.f22252g = iVar;
            this.f22253h = handler;
            this.f22254i = copyOnWriteArrayList;
        }

        /* renamed from: a */
        public final void m27286a(boolean z) {
            this.f22246a = z;
        }

        @Override // com.mbridge.msdk.videocommon.download.C8528g.a
        /* renamed from: a */
        public final void mo24034a(String str, String str2, boolean z) {
            C8530i.m28945a().m28949b(str, true);
            int i2 = this.f22247b;
            if (i2 == 313) {
                Message obtain = Message.obtain();
                obtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f22249d);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f22248c);
                bundle.putString("request_id", this.f22250e);
                bundle.putString("url", str);
                obtain.setData(bundle);
                this.f22253h.sendMessage(obtain);
                return;
            }
            if (i2 == 497) {
                Message obtain2 = Message.obtain();
                obtain2.what = 101;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f22249d);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.f22248c);
                bundle2.putString("request_id", this.f22250e);
                bundle2.putString("url", str);
                obtain2.setData(bundle2);
                this.f22253h.sendMessage(obtain2);
                if (this.f22246a) {
                    m27284a(20, System.currentTimeMillis() - this.f22255j, str, "", str2);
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
            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f22249d);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.f22248c);
            bundle3.putString("request_id", this.f22250e);
            obtain3.setData(bundle3);
            this.f22253h.sendMessage(obtain3);
            i iVar = this.f22252g;
            if (iVar != null) {
                iVar.mo27298a(this.f22248c, this.f22249d, this.f22250e, str);
            }
        }

        /* renamed from: a */
        private void m27284a(final int i2, final long j2, final String str, final String str2, final String str3) {
            C7630b.m25752b().execute(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.d.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (d.this.f22251f == null) {
                        return;
                    }
                    try {
                        C7601n c7601n = new C7601n("2000043", i2, j2 + "", str, d.this.f22251f.getId(), d.this.f22249d, str2, "2");
                        c7601n.m25634n(d.this.f22251f.getRequestId());
                        c7601n.m25636o(d.this.f22251f.getCurrentLRid());
                        c7601n.m25638p(d.this.f22251f.getRequestIdNotice());
                        c7601n.m25642r(d.this.f22251f.getId());
                        c7601n.m25609c(d.this.f22251f.getAdSpaceT());
                        if (d.this.f22251f.getAdType() != 287) {
                            if (d.this.f22251f.getAdType() == 94) {
                                c7601n.m25622h("1");
                            }
                        } else {
                            c7601n.m25622h("3");
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            c7601n.m25632m(str3);
                        }
                        C8097b.m27269a(c7601n, d.this.f22251f);
                        C7698n.m26103a(c7601n, d.this.f22249d, d.this.f22251f);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            C7712aa.m26198d("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                        }
                    }
                }
            });
        }

        @Override // com.mbridge.msdk.videocommon.download.C8528g.a
        /* renamed from: a */
        public final void mo24033a(String str, String str2) {
            C8530i.m28945a().m28949b(str, false);
            int i2 = this.f22247b;
            if (i2 == 313) {
                Message obtain = Message.obtain();
                obtain.what = 201;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f22249d);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f22248c);
                bundle.putString("request_id", this.f22250e);
                bundle.putString("url", str);
                bundle.putString("message", str2);
                obtain.setData(bundle);
                this.f22253h.sendMessage(obtain);
                return;
            }
            if (i2 == 497) {
                Message obtain2 = Message.obtain();
                obtain2.what = 201;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f22249d);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.f22248c);
                bundle2.putString("request_id", this.f22250e);
                bundle2.putString("url", str);
                bundle2.putString("message", str2);
                obtain2.setData(bundle2);
                this.f22253h.sendMessage(obtain2);
                if (this.f22246a) {
                    m27284a(21, System.currentTimeMillis() - this.f22255j, str, "url download failed", "");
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
            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f22249d);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.f22248c);
            bundle3.putString("request_id", this.f22250e);
            bundle3.putString("message", str2);
            obtain3.setData(bundle3);
            this.f22253h.sendMessage(obtain3);
            if (this.f22252g != null) {
                try {
                    this.f22252g.mo27299a(this.f22248c, this.f22249d, this.f22250e, str, new C7592e(6, str2));
                } catch (Exception unused) {
                }
            }
        }
    }

    /* compiled from: RewardCampaignsResourceManager.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.b$h */
    private static final class h extends Handler {

        /* renamed from: a */
        private Context f22296a;

        /* renamed from: b */
        private ConcurrentHashMap<String, c> f22297b;

        /* renamed from: c */
        private ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> f22298c;

        public h(Looper looper) {
            super(looper);
            this.f22297b = new ConcurrentHashMap<>();
            this.f22298c = new ConcurrentHashMap<>();
        }

        /* renamed from: a */
        public final void m27296a(String str, String str2, String str3, c cVar) {
            this.f22297b.put(str2 + "_" + str3, cVar);
        }

        /* renamed from: a */
        public final void m27295a(Context context) {
            this.f22296a = context;
        }

        /* renamed from: a */
        public final void m27297a(String str, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.f22298c.put(str, copyOnWriteArrayList);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            boolean z;
            Bundle data = message.getData();
            String string = data.getString(MBridgeConstans.PLACEMENT_ID);
            String string2 = data.getString(MBridgeConstans.PROPERTIES_UNIT_ID);
            String string3 = data.getString("request_id");
            String str = string2 + "_" + string3;
            a aVar = (a) C8097b.f22176b.get(str);
            c cVar = this.f22297b.get(str);
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f22298c.get(str);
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
                                C7592e c7592e = new C7592e(message.what, "resource download failed " + C8097b.m27274b(message.what) + " " + string4, true);
                                CampaignEx campaignEx = (aVar.f22224h == null || aVar.f22224h.size() <= 0) ? null : aVar.f22224h.get(0);
                                try {
                                    try {
                                        if (aVar.f22217a && aVar.f22225i != null) {
                                            if (aVar.f22219c == 1) {
                                                if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0) {
                                                    int i3 = message.what;
                                                    if (i3 != 200) {
                                                        if (i3 != 201) {
                                                            if (i3 != 203) {
                                                                if (i3 == 205) {
                                                                    if (!campaignEx.getRsIgnoreCheckRule().contains(3)) {
                                                                        if (aVar.f22224h != null && aVar.f22224h.size() > 0) {
                                                                            CampaignEx campaignEx2 = aVar.f22224h.get(0);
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
                                                cVar.mo27282a(string, string2, string3, aVar.f22224h, c7592e);
                                                this.f22297b.remove(str);
                                                C8097b.f22176b.remove(str);
                                                this.f22298c.remove(str);
                                                break;
                                            } else {
                                                String string5 = data.getString("url");
                                                int i4 = message.what;
                                                if (i4 == 200) {
                                                    if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(0)) {
                                                        C7712aa.m26195b("RewardCampaignsResourceManager", "Is TPL but  video download fail but hit ignoreCheckRule");
                                                        break;
                                                    } else {
                                                        for (int i5 = 0; i5 < aVar.f22225i.size(); i5++) {
                                                            if (aVar.f22225i.get(i5).getVideoUrlEncode().equals(string5)) {
                                                                aVar.f22225i.remove(i5);
                                                            }
                                                        }
                                                        C8097b.f22176b.remove(str);
                                                        C8097b.f22176b.put(str, aVar);
                                                    }
                                                } else if (i4 == 201) {
                                                    if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(2)) {
                                                        C7712aa.m26195b("RewardCampaignsResourceManager", "Is TPL but download endcard fail but hit ignoreCheckRule");
                                                        break;
                                                    } else {
                                                        for (int i6 = 0; i6 < aVar.f22225i.size(); i6++) {
                                                            CampaignEx campaignEx3 = aVar.f22225i.get(i6);
                                                            if (campaignEx3.getRewardTemplateMode() != null && campaignEx3.getRewardTemplateMode().m25411d().equals(string5)) {
                                                                aVar.f22225i.remove(i6);
                                                            }
                                                            if (!TextUtils.isEmpty(campaignEx3.getendcard_url()) && campaignEx3.getendcard_url().equals(string5)) {
                                                                aVar.f22225i.remove(i6);
                                                            }
                                                        }
                                                        C8097b.f22176b.remove(str);
                                                        C8097b.f22176b.put(str, aVar);
                                                    }
                                                } else if (i4 == 203) {
                                                    if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(1)) {
                                                        C7712aa.m26195b("RewardCampaignsResourceManager", "Is TPL but download template fail but hit ignoreCheckRule");
                                                        break;
                                                    } else {
                                                        for (int i7 = 0; i7 < aVar.f22225i.size(); i7++) {
                                                            CampaignEx campaignEx4 = aVar.f22225i.get(i7);
                                                            if (campaignEx4.getRewardTemplateMode() != null && campaignEx4.getRewardTemplateMode().m25412e().equals(string5)) {
                                                                aVar.f22225i.remove(i7);
                                                            }
                                                        }
                                                        C8097b.f22176b.remove(str);
                                                        C8097b.f22176b.put(str, aVar);
                                                    }
                                                } else if (i4 == 205) {
                                                    if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(3)) {
                                                        C7712aa.m26195b("RewardCampaignsResourceManager", "Is TPL but download BTL Template fail but hit ignoreCheckRule");
                                                        break;
                                                    } else {
                                                        aVar.f22225i.clear();
                                                        C8097b.f22176b.remove(str);
                                                        C8097b.f22176b.put(str, aVar);
                                                    }
                                                }
                                                if (C8524c.getInstance().m28924a(94, aVar.f22221e, aVar.f22218b, aVar.f22220d, aVar.f22217a, aVar.f22219c, copyOnWriteArrayList)) {
                                                    cVar.mo27281a(string, string2, string3, aVar.f22224h);
                                                    this.f22297b.remove(str);
                                                    C8097b.f22176b.remove(str);
                                                    this.f22298c.remove(str);
                                                    break;
                                                } else if (aVar.f22225i.size() == 0) {
                                                    cVar.mo27282a(string, string2, string3, aVar.f22224h, c7592e);
                                                    this.f22297b.remove(str);
                                                    C8097b.f22176b.remove(str);
                                                    this.f22298c.remove(str);
                                                    break;
                                                }
                                            }
                                        } else {
                                            if (C8524c.getInstance().m28924a(94, aVar.f22221e, aVar.f22218b, aVar.f22220d, aVar.f22217a, aVar.f22219c, copyOnWriteArrayList)) {
                                                cVar.mo27281a(string, string2, string3, aVar.f22224h);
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
                                                cVar.mo27282a(string, string2, string3, aVar.f22224h, c7592e);
                                            }
                                            this.f22297b.remove(str);
                                            C8097b.f22176b.remove(str);
                                            this.f22298c.remove(str);
                                            break;
                                        }
                                    } catch (Exception unused) {
                                        cVar.mo27282a(string, string2, string3, aVar.f22224h, c7592e);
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
                z = C8524c.getInstance().m28924a(94, aVar.f22221e, aVar.f22218b, aVar.f22220d, aVar.f22217a, aVar.f22219c, copyOnWriteArrayList);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26198d("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                }
                z = false;
            }
            if (z) {
                cVar.mo27281a(string, string2, string3, aVar.f22224h);
                this.f22297b.remove(str);
                C8097b.f22176b.remove(str);
                this.f22298c.remove(str);
            }
        }
    }

    /* renamed from: a */
    public final synchronized void m27279a(boolean z, Handler handler, boolean z2, boolean z3, WindVaneWebView windVaneWebView, String str, int i2, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, String str2, String str3, String str4, String str5, String str6, C8521c c8521c, j jVar) {
        C8511a.a aVar;
        WindVaneWebView windVaneWebView2;
        C8404j c8404j;
        C8511a.a aVar2;
        String str7 = str4 + "_" + str;
        long currentTimeMillis = System.currentTimeMillis();
        try {
        } catch (Exception e2) {
            e = e2;
        }
        if (C7717af.m26301i(str)) {
            if (jVar != null) {
                jVar.mo27300a(str7, str3, str4, str5, str, null);
            }
            return;
        }
        try {
            C8100a.m27502a(campaignEx, C7535b.m25216d().m25238g(), "start preload template ", str4, z3, str5, str6, System.currentTimeMillis() - currentTimeMillis);
        } catch (Exception unused) {
        }
        HashMap hashMap = new HashMap();
        hashMap.put("type", "2");
        C7697m.m26065a().m26083a("2000154", campaignEx, hashMap);
        C8511a.a aVar3 = new C8511a.a();
        WindVaneWebView m27264a = m.f22348a.m27264a(false);
        if (m27264a == null) {
            try {
                WindVaneWebView windVaneWebView3 = new WindVaneWebView(C7535b.m25216d().m25238g());
                if (campaignEx != null) {
                    windVaneWebView3.setLocalRequestId(campaignEx.getCurrentLRid());
                }
                windVaneWebView3.setTempTypeForMetrics(2);
                windVaneWebView2 = windVaneWebView3;
                aVar = aVar3;
            } catch (Exception e3) {
                if (jVar != null) {
                    aVar3.m28693a(true);
                    C8530i.m28945a().m28953d(str4 + "_" + str5 + "_" + str, true);
                    try {
                        C8100a.m27502a(campaignEx, C7535b.m25216d().m25238g(), "WebView exception: " + e3.getMessage(), str4, z3, str5, str6, System.currentTimeMillis() - currentTimeMillis);
                    } catch (Exception unused2) {
                    }
                    jVar.mo27300a(str4 + "_" + str, str3, str4, str5, str, aVar3);
                    return;
                }
                return;
            } catch (Throwable th) {
                if (jVar != null) {
                    aVar3.m28693a(true);
                    C8530i.m28945a().m28953d(str4 + "_" + str5 + "_" + str, true);
                    try {
                        aVar2 = aVar3;
                        try {
                            C8100a.m27502a(campaignEx, C7535b.m25216d().m25238g(), "WebView exception: " + th.getMessage(), str4, z3, str5, str6, System.currentTimeMillis() - currentTimeMillis);
                        } catch (Exception unused3) {
                        }
                    } catch (Exception unused4) {
                        aVar2 = aVar3;
                    }
                    jVar.mo27300a(str4 + "_" + str, str3, str4, str5, str, aVar2);
                    return;
                }
                return;
            }
        } else {
            aVar = aVar3;
            windVaneWebView2 = m27264a;
        }
        aVar.m28691a(windVaneWebView2);
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            c8404j = new C8404j(null, campaignEx, copyOnWriteArrayList);
        } else {
            c8404j = new C8404j(null, campaignEx);
        }
        C8404j c8404j2 = c8404j;
        c8404j2.mo28508a(i2);
        c8404j2.mo28513a(str4);
        c8404j2.mo28512a(c8521c);
        c8404j2.m28567d(z);
        WindVaneWebView windVaneWebView4 = windVaneWebView2;
        try {
            windVaneWebView4.setWebViewListener(new k(handler, null, z2, z3, str5, jVar, windVaneWebView, str, str3, str4, aVar, campaignEx, copyOnWriteArrayList, currentTimeMillis));
            windVaneWebView4.setObject(c8404j2);
            windVaneWebView4.loadUrl(str2);
        } catch (Exception e4) {
            e = e4;
        }
        try {
            windVaneWebView4.setRid(str5);
        } catch (Exception e5) {
            e = e5;
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26198d("RewardCampaignsResourceManager", e.getLocalizedMessage());
            }
            if (jVar != null) {
                jVar.mo27301a(str7, str3, str4, str5, str, null, new C7592e(9, e.getLocalizedMessage()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static synchronized String m27274b(int i2) {
        synchronized (C8097b.class) {
            return i2 != 200 ? i2 != 201 ? i2 != 203 ? i2 != 205 ? "unknown" : "tpl" : C7271a.f18494D : "zip/html" : "video";
        }
    }

    /* compiled from: RewardCampaignsResourceManager.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.b$k */
    private static class k extends C7858b {

        /* renamed from: a */
        private Handler f22299a;

        /* renamed from: b */
        private Runnable f22300b;

        /* renamed from: c */
        private final boolean f22301c;

        /* renamed from: d */
        private final boolean f22302d;

        /* renamed from: e */
        private String f22303e;

        /* renamed from: f */
        private final j f22304f;

        /* renamed from: g */
        private final WindVaneWebView f22305g;

        /* renamed from: h */
        private final String f22306h;

        /* renamed from: i */
        private final String f22307i;

        /* renamed from: j */
        private final String f22308j;

        /* renamed from: k */
        private final C8511a.a f22309k;

        /* renamed from: l */
        private final CampaignEx f22310l;

        /* renamed from: m */
        private CopyOnWriteArrayList<CampaignEx> f22311m;

        /* renamed from: n */
        private long f22312n;

        /* renamed from: o */
        private boolean f22313o;

        /* renamed from: p */
        private boolean f22314p;

        /* renamed from: q */
        private final Runnable f22315q;

        /* renamed from: r */
        private final Runnable f22316r;

        public k(Handler handler, Runnable runnable, boolean z, final boolean z2, final String str, final j jVar, WindVaneWebView windVaneWebView, final String str2, final String str3, final String str4, final C8511a.a aVar, final CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, final long j2) {
            this.f22299a = handler;
            this.f22300b = runnable;
            this.f22301c = z;
            this.f22302d = z2;
            this.f22303e = str;
            this.f22304f = jVar;
            this.f22305g = windVaneWebView;
            this.f22306h = str2;
            this.f22307i = str4;
            this.f22308j = str3;
            this.f22309k = aVar;
            this.f22310l = campaignEx;
            this.f22311m = copyOnWriteArrayList;
            this.f22312n = j2;
            Runnable runnable2 = new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.k.1
                @Override // java.lang.Runnable
                public final void run() {
                    WindVaneWebView m28690a;
                    C8511a.a aVar2;
                    if (jVar != null && (aVar2 = aVar) != null) {
                        aVar2.m28693a(true);
                        C8530i.m28945a().m28953d(str4 + "_" + str + "_" + str2, true);
                        try {
                            C8100a.m27502a(campaignEx, C7535b.m25216d().m25238g(), "WebView onPageFinish timeout exception after 5s", str4, z2, str, campaignEx.getRequestIdNotice(), System.currentTimeMillis() - j2);
                        } catch (Exception unused) {
                        }
                        jVar.mo27300a(str4 + "_" + str2, str3, str4, str, str2, aVar);
                    }
                    C8511a.a aVar3 = aVar;
                    if (aVar3 == null || (m28690a = aVar3.m28690a()) == null) {
                        return;
                    }
                    try {
                        m28690a.release();
                    } catch (Exception unused2) {
                    }
                }
            };
            this.f22316r = runnable2;
            this.f22315q = new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.k.2
                @Override // java.lang.Runnable
                public final void run() {
                    WindVaneWebView m28690a;
                    C8511a.a aVar2;
                    if (jVar != null && (aVar2 = aVar) != null) {
                        aVar2.m28693a(true);
                        C8530i.m28945a().m28953d(str4 + "_" + str + "_" + str2, true);
                        try {
                            C8100a.m27502a(campaignEx, C7535b.m25216d().m25238g(), "WebView readyState timeout exception after 5s", str4, z2, str, campaignEx.getRequestIdNotice(), System.currentTimeMillis() - j2);
                        } catch (Exception unused) {
                        }
                        jVar.mo27300a(str4 + "_" + str2, str3, str4, str, str2, aVar);
                    }
                    C8511a.a aVar3 = aVar;
                    if (aVar3 == null || (m28690a = aVar3.m28690a()) == null) {
                        return;
                    }
                    try {
                        m28690a.release();
                    } catch (Exception unused2) {
                    }
                }
            };
            if (handler != null) {
                handler.postDelayed(runnable2, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
        /* renamed from: a */
        public final void mo24035a(WebView webView, int i2) {
            Handler handler;
            Runnable runnable;
            Runnable runnable2;
            super.mo24035a(webView, i2);
            Handler handler2 = this.f22299a;
            if (handler2 != null && (runnable2 = this.f22315q) != null) {
                handler2.removeCallbacks(runnable2);
            }
            Handler handler3 = this.f22299a;
            if (handler3 != null && (runnable = this.f22316r) != null) {
                handler3.removeCallbacks(runnable);
            }
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("result", i2 + "");
                hashMap.put("type", "2");
                C7697m.m26065a().m26083a("2000155", this.f22310l, hashMap);
            } catch (Throwable th) {
                C7712aa.m26198d("WindVaneWebView", th.getMessage());
            }
            if (this.f22314p) {
                return;
            }
            try {
                C8100a.m27502a(this.f22310l, C7535b.m25216d().m25238g(), "preload temp readState: " + i2, this.f22307i, this.f22302d, this.f22303e, this.f22310l.getRequestIdNotice(), System.currentTimeMillis() - this.f22312n);
            } catch (Exception unused) {
            }
            String str = this.f22307i + "_" + this.f22306h;
            if (i2 == 1) {
                Runnable runnable3 = this.f22300b;
                if (runnable3 != null && (handler = this.f22299a) != null) {
                    handler.removeCallbacks(runnable3);
                }
                C8530i.m28945a().m28953d(this.f22307i + "_" + this.f22303e + "_" + this.f22306h, true);
                C8511a.a aVar = this.f22309k;
                if (aVar != null) {
                    aVar.m28693a(true);
                }
                if (this.f22301c) {
                    if (this.f22302d) {
                        C8511a.m28682a(287, this.f22310l.getRequestIdNotice(), this.f22309k);
                    } else {
                        C8511a.m28685b(287, this.f22310l.getRequestIdNotice(), this.f22309k);
                    }
                } else if (this.f22302d) {
                    C8511a.m28682a(94, this.f22310l.getRequestIdNotice(), this.f22309k);
                } else {
                    C8511a.m28685b(94, this.f22310l.getRequestIdNotice(), this.f22309k);
                }
                j jVar = this.f22304f;
                if (jVar != null) {
                    jVar.mo27300a(str, this.f22308j, this.f22307i, this.f22303e, this.f22306h, this.f22309k);
                }
            } else if (this.f22304f != null) {
                this.f22304f.mo27301a(str, this.f22308j, this.f22307i, this.f22303e, this.f22306h, this.f22309k, new C7592e(9, "state " + i2));
            }
            this.f22314p = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
        /* renamed from: a */
        public final void mo24036a(WebView webView, int i2, String str, String str2) {
            super.mo24036a(webView, i2, str, str2);
            C8530i.m28945a().m28953d(this.f22307i + "_" + this.f22303e + "_" + this.f22306h, false);
            try {
                C8100a.m27502a(this.f22310l, C7535b.m25216d().m25238g(), "WebView onReceivedError exception: " + str, this.f22307i, this.f22302d, this.f22303e, this.f22310l.getRequestIdNotice(), System.currentTimeMillis() - this.f22312n);
            } catch (Exception unused) {
            }
            Handler handler = this.f22299a;
            if (handler != null) {
                if (this.f22315q != null) {
                    handler.removeCallbacks(this.f22316r);
                }
                Runnable runnable = this.f22315q;
                if (runnable != null) {
                    this.f22299a.removeCallbacks(runnable);
                }
            }
            try {
                String str3 = this.f22307i + "_" + this.f22306h;
                C8511a.a aVar = this.f22309k;
                if (aVar != null) {
                    aVar.m28693a(false);
                }
                if (this.f22304f != null) {
                    this.f22304f.mo27301a(str3, this.f22308j, this.f22307i, this.f22303e, str2, this.f22309k, new C7592e(8, str));
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26198d("WindVaneWebView", e2.getLocalizedMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
        /* renamed from: a */
        public final void mo24037a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.mo24037a(webView, sslErrorHandler, sslError);
            C8530i.m28945a().m28953d(this.f22307i + "_" + this.f22303e + "_" + this.f22306h, false);
            try {
                CampaignEx campaignEx = this.f22310l;
                Context m25238g = C7535b.m25216d().m25238g();
                StringBuilder sb = new StringBuilder("WebView onReceivedSslError exception: ");
                sb.append(sslError == null ? "SSLError" : Integer.toString(sslError.getPrimaryError()));
                C8100a.m27502a(campaignEx, m25238g, sb.toString(), this.f22307i, this.f22302d, this.f22303e, this.f22310l.getRequestIdNotice(), System.currentTimeMillis() - this.f22312n);
            } catch (Exception unused) {
            }
            Handler handler = this.f22299a;
            if (handler != null) {
                if (this.f22315q != null) {
                    handler.removeCallbacks(this.f22316r);
                }
                Runnable runnable = this.f22315q;
                if (runnable != null) {
                    this.f22299a.removeCallbacks(runnable);
                }
            }
            try {
                String str = this.f22307i + "_" + this.f22306h;
                C8511a.a aVar = this.f22309k;
                if (aVar != null) {
                    aVar.m28693a(false);
                }
                if (this.f22304f != null) {
                    this.f22304f.mo27301a(str, this.f22308j, this.f22307i, this.f22303e, this.f22306h, this.f22309k, new C7592e(8, sslError == null ? "" : Integer.toString(sslError.getPrimaryError())));
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26198d("WindVaneWebView", e2.getLocalizedMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
        /* renamed from: a */
        public final void mo24038a(WebView webView, String str) {
            Runnable runnable;
            Handler handler;
            Runnable runnable2;
            super.mo24038a(webView, str);
            Handler handler2 = this.f22299a;
            if (handler2 != null && (runnable2 = this.f22316r) != null) {
                handler2.removeCallbacks(runnable2);
            }
            if (this.f22313o) {
                return;
            }
            try {
                C8100a.m27502a(this.f22310l, C7535b.m25216d().m25238g(), "preload temp onPageFinish", this.f22307i, this.f22302d, this.f22303e, this.f22310l.getRequestIdNotice(), System.currentTimeMillis() - this.f22312n);
            } catch (Exception unused) {
            }
            if (!str.contains("wfr=1")) {
                String str2 = this.f22307i + "_" + this.f22306h;
                C8530i.m28945a().m28953d(this.f22307i + "_" + this.f22303e + "_" + this.f22306h, true);
                Runnable runnable3 = this.f22300b;
                if (runnable3 != null && (handler = this.f22299a) != null) {
                    handler.removeCallbacks(runnable3);
                }
                C8511a.a aVar = this.f22309k;
                if (aVar != null) {
                    aVar.m28693a(true);
                }
                if (this.f22301c) {
                    if (this.f22310l.isBidCampaign()) {
                        C8511a.m28682a(287, this.f22310l.getRequestIdNotice(), this.f22309k);
                    } else {
                        C8511a.m28685b(287, this.f22310l.getRequestIdNotice(), this.f22309k);
                    }
                } else if (this.f22310l.isBidCampaign()) {
                    C8511a.m28682a(94, this.f22310l.getRequestIdNotice(), this.f22309k);
                } else {
                    C8511a.m28685b(94, this.f22310l.getRequestIdNotice(), this.f22309k);
                }
                j jVar = this.f22304f;
                if (jVar != null) {
                    jVar.mo27300a(str2, this.f22308j, this.f22307i, this.f22303e, this.f22306h, this.f22309k);
                }
            } else {
                Handler handler3 = this.f22299a;
                if (handler3 != null && (runnable = this.f22315q) != null) {
                    handler3.postDelayed(runnable, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                }
            }
            C7883g.m27078a().m27079a(webView);
            this.f22313o = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x01f4 A[Catch: all -> 0x0222, TRY_ENTER, TryCatch #1 {, blocks: (B:4:0x000d, B:7:0x0033, B:12:0x0047, B:14:0x0064, B:16:0x0089, B:18:0x0098, B:19:0x009f, B:20:0x00a2, B:22:0x00bb, B:24:0x00c1, B:26:0x00cb, B:29:0x00d2, B:31:0x00d8, B:32:0x00e2, B:34:0x00e8, B:36:0x00fc, B:38:0x010a, B:44:0x0113, B:46:0x0117, B:47:0x0124, B:50:0x0175, B:53:0x018b, B:56:0x01ab, B:62:0x01f4, B:63:0x0213, B:65:0x0217, B:73:0x011e), top: B:3:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0217 A[Catch: all -> 0x0222, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x000d, B:7:0x0033, B:12:0x0047, B:14:0x0064, B:16:0x0089, B:18:0x0098, B:19:0x009f, B:20:0x00a2, B:22:0x00bb, B:24:0x00c1, B:26:0x00cb, B:29:0x00d2, B:31:0x00d8, B:32:0x00e2, B:34:0x00e8, B:36:0x00fc, B:38:0x010a, B:44:0x0113, B:46:0x0117, B:47:0x0124, B:50:0x0175, B:53:0x018b, B:56:0x01ab, B:62:0x01f4, B:63:0x0213, B:65:0x0217, B:73:0x011e), top: B:3:0x000d }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void m27280a(boolean r27, android.os.Handler r28, boolean r29, boolean r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, int r36, com.mbridge.msdk.foundation.entity.CampaignEx r37, java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r38, java.lang.String r39, java.lang.String r40, com.mbridge.msdk.videocommon.p423d.C8521c r41, com.mbridge.msdk.reward.adapter.C8097b.j r42, boolean r43) {
        /*
            Method dump skipped, instructions count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.C8097b.m27280a(boolean, android.os.Handler, boolean, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, com.mbridge.msdk.foundation.entity.CampaignEx, java.util.concurrent.CopyOnWriteArrayList, java.lang.String, java.lang.String, com.mbridge.msdk.videocommon.d.c, com.mbridge.msdk.reward.adapter.b$j, boolean):void");
    }

    /* compiled from: RewardCampaignsResourceManager.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.b$b */
    private static class b extends C7857a {

        /* renamed from: a */
        private final Handler f22226a;

        /* renamed from: b */
        private final Runnable f22227b;

        /* renamed from: c */
        private final boolean f22228c;

        /* renamed from: d */
        private final boolean f22229d;

        /* renamed from: e */
        private int f22230e;

        /* renamed from: f */
        private String f22231f;

        /* renamed from: g */
        private String f22232g;

        /* renamed from: h */
        private String f22233h;

        /* renamed from: i */
        private String f22234i;

        /* renamed from: j */
        private C8511a.a f22235j;

        /* renamed from: k */
        private CampaignEx f22236k;

        /* renamed from: l */
        private CopyOnWriteArrayList<CampaignEx> f22237l;

        /* renamed from: m */
        private C8521c f22238m;

        /* renamed from: n */
        private final j f22239n;

        /* renamed from: o */
        private boolean f22240o;

        /* renamed from: p */
        private boolean f22241p;

        /* renamed from: q */
        private boolean f22242q;

        /* renamed from: r */
        private int f22243r = 0;

        /* renamed from: s */
        private boolean f22244s;

        /* renamed from: t */
        private long f22245t;

        public b(boolean z, Handler handler, Runnable runnable, boolean z2, boolean z3, int i2, String str, String str2, String str3, String str4, C8511a.a aVar, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, C8521c c8521c, j jVar, boolean z4, long j2) {
            this.f22226a = handler;
            this.f22227b = runnable;
            this.f22228c = z2;
            this.f22229d = z3;
            this.f22230e = i2;
            this.f22231f = str;
            this.f22233h = str2;
            this.f22232g = str3;
            this.f22234i = str4;
            this.f22235j = aVar;
            this.f22236k = campaignEx;
            this.f22237l = copyOnWriteArrayList;
            this.f22238m = c8521c;
            this.f22239n = jVar;
            this.f22240o = z4;
            this.f22244s = z;
            this.f22245t = j2;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7857a, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
        /* renamed from: a */
        public final void mo24035a(WebView webView, int i2) {
            Runnable runnable;
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("result", i2 + "");
                hashMap.put("type", "1");
                C7697m.m26065a().m26083a("2000155", this.f22236k, hashMap);
            } catch (Throwable th) {
                C7712aa.m26198d("RVWindVaneWebView", th.getMessage());
            }
            if (this.f22242q) {
                return;
            }
            try {
                C8100a.m27502a(this.f22236k, C7535b.m25216d().m25238g(), "preload tpl readyState: " + i2, this.f22232g, this.f22229d, this.f22234i, this.f22236k.getRequestIdNotice(), System.currentTimeMillis() - this.f22245t);
            } catch (Exception unused) {
            }
            String str = this.f22232g + "_" + this.f22231f;
            if (i2 == 1) {
                if (this.f22240o) {
                    C8511a.m28689e(this.f22232g + "_" + this.f22234i);
                } else {
                    C8511a.m28688d(this.f22232g + "_" + this.f22234i);
                }
                C8511a.m28683a(this.f22232g + "_" + this.f22234i + "_" + this.f22231f, this.f22235j, true, this.f22240o);
                Handler handler = this.f22226a;
                if (handler != null && (runnable = this.f22227b) != null) {
                    handler.removeCallbacks(runnable);
                }
                C8530i.m28945a().m28953d(this.f22232g + "_" + this.f22234i + "_" + this.f22231f, true);
                C8511a.a aVar = this.f22235j;
                if (aVar != null) {
                    aVar.m28693a(true);
                }
                j jVar = this.f22239n;
                if (jVar != null) {
                    jVar.mo27300a(str, this.f22233h, this.f22232g, this.f22234i, this.f22231f, this.f22235j);
                }
            } else {
                C8530i.m28945a().m28953d(this.f22232g + "_" + this.f22234i + "_" + this.f22231f, false);
                C8511a.a aVar2 = this.f22235j;
                if (aVar2 != null) {
                    aVar2.m28693a(false);
                }
                if (this.f22239n != null) {
                    this.f22239n.mo27301a(str, this.f22233h, this.f22232g, this.f22234i, this.f22231f, this.f22235j, new C7592e(8, "state 2"));
                }
            }
            this.f22242q = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7857a
        /* renamed from: a */
        public final void mo27010a(WebView webView, String str, String str2, int i2, int i3) {
            boolean z = true;
            if (i2 == 1) {
                try {
                    C8099a c8099a = new C8099a();
                    c8099a.m27462b(false);
                    if (i3 != 2) {
                        z = false;
                    }
                    c8099a.m27457a(z);
                    c8099a.m27461b(str, str2);
                    c8099a.m27454a(new C8258a(null));
                    c8099a.m27459a(false, (Map<String, String>) new HashMap());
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
        
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d("RewardCampaignsResourceManager", r0.getLocalizedMessage());
         */
        @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7857a
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void mo27012a(java.lang.Object r18, java.lang.String r19) {
            /*
                Method dump skipped, instructions count: 331
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.C8097b.b.mo27012a(java.lang.Object, java.lang.String):void");
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7857a, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
        /* renamed from: a */
        public final void mo24038a(WebView webView, String str) {
            Runnable runnable;
            super.mo24038a(webView, str);
            if (this.f22241p) {
                return;
            }
            try {
                C8100a.m27502a(this.f22236k, C7535b.m25216d().m25238g(), "preload tpl onPageFinish", this.f22232g, this.f22229d, this.f22234i, this.f22236k.getRequestIdNotice(), System.currentTimeMillis() - this.f22245t);
            } catch (Exception unused) {
            }
            String str2 = this.f22232g + "_" + this.f22231f;
            if (!str.contains("wfr=1")) {
                C8530i.m28945a().m28953d(this.f22232g + "_" + this.f22234i + "_" + this.f22231f, true);
                Handler handler = this.f22226a;
                if (handler != null && (runnable = this.f22227b) != null) {
                    handler.removeCallbacks(runnable);
                }
                C8511a.a aVar = this.f22235j;
                if (aVar != null) {
                    aVar.m28693a(true);
                }
                j jVar = this.f22239n;
                if (jVar != null) {
                    jVar.mo27300a(str2, this.f22233h, this.f22232g, this.f22234i, this.f22231f, this.f22235j);
                }
            }
            C7883g.m27078a().m27079a(webView);
            this.f22241p = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7857a, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
        /* renamed from: a */
        public final void mo24036a(WebView webView, int i2, String str, String str2) {
            super.mo24036a(webView, i2, str, str2);
            C8530i.m28945a().m28953d(this.f22232g + "_" + this.f22234i + "_" + this.f22231f, false);
            if (this.f22239n != null) {
                String str3 = this.f22232g + "_" + this.f22231f;
                C8511a.a aVar = this.f22235j;
                if (aVar != null) {
                    aVar.m28693a(false);
                }
                this.f22239n.mo27301a(str3, this.f22233h, this.f22232g, this.f22234i, this.f22231f, this.f22235j, new C7592e(8, str));
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7857a, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
        /* renamed from: a */
        public final void mo26789a(WebView webView) {
            if (webView != null) {
                try {
                    try {
                        LinkedHashMap<String, View> m27945b = C8221c.m27912a().m27945b(this.f22232g, this.f22234i);
                        if (m27945b != null && !m27945b.isEmpty()) {
                            for (View view : m27945b.values()) {
                                if (view instanceof MBridgeBTContainer) {
                                    ((MBridgeBTContainer) view).addNativeCloseButtonWhenWebViewCrash();
                                }
                            }
                        }
                    } catch (Throwable th) {
                        C7712aa.m26198d("OperateViews", th.getMessage());
                    }
                } catch (Throwable th2) {
                    C7712aa.m26198d("RVWindVaneWebView", th2.getMessage());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RewardCampaignsResourceManager.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.b$m */
    static final class m {

        /* renamed from: a */
        private static final C8097b f22348a = new C8097b();
    }

    /* compiled from: RewardCampaignsResourceManager.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.b$l */
    private static class l extends C7858b {

        /* renamed from: a */
        private String f22337a;

        /* renamed from: b */
        private final boolean f22338b;

        /* renamed from: c */
        private final WindVaneWebView f22339c;

        /* renamed from: d */
        private final String f22340d;

        /* renamed from: e */
        private final String f22341e;

        /* renamed from: f */
        private final C8511a.a f22342f;

        /* renamed from: g */
        private final CampaignEx f22343g;

        /* renamed from: h */
        private boolean f22344h;

        /* renamed from: i */
        private String f22345i;

        /* renamed from: j */
        private boolean f22346j;

        /* renamed from: k */
        private boolean f22347k;

        public l(String str, boolean z, WindVaneWebView windVaneWebView, String str2, String str3, C8511a.a aVar, CampaignEx campaignEx, boolean z2, String str4) {
            this.f22338b = z;
            this.f22339c = windVaneWebView;
            this.f22340d = str2;
            this.f22341e = str3;
            this.f22342f = aVar;
            this.f22343g = campaignEx;
            this.f22337a = str;
            this.f22344h = z2;
            this.f22345i = str4;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
        /* renamed from: a */
        public final void mo24035a(WebView webView, int i2) {
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("result", i2 + "");
                hashMap.put("type", "2");
                C7697m.m26065a().m26083a("2000155", this.f22343g, hashMap);
            } catch (Throwable th) {
                C7712aa.m26198d("WindVaneWebView", th.getMessage());
            }
            if (this.f22347k) {
                return;
            }
            if (this.f22339c != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", this.f22337a);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", i2);
                    jSONObject2.put("error", "");
                    jSONObject.put("data", jSONObject2);
                    C7883g.m27078a().m27080a((WebView) this.f22339c, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        C7712aa.m26198d("WindVaneWebView", e2.getLocalizedMessage());
                    }
                }
            }
            String str = this.f22341e + "_" + this.f22343g.getId() + "_" + this.f22343g.getRequestId() + "_" + this.f22340d;
            if (i2 == 1) {
                C8530i.m28945a().m28953d(this.f22341e + "_" + this.f22345i + "_" + this.f22340d, true);
                C8511a.a aVar = this.f22342f;
                if (aVar != null) {
                    aVar.m28693a(true);
                }
                if (this.f22338b) {
                    if (this.f22343g.isBidCampaign()) {
                        C8511a.m28683a(str, this.f22342f, false, this.f22344h);
                    } else {
                        C8511a.m28683a(str, this.f22342f, false, this.f22344h);
                    }
                } else if (this.f22343g.isBidCampaign()) {
                    C8511a.m28683a(str, this.f22342f, false, this.f22344h);
                } else {
                    C8511a.m28683a(str, this.f22342f, false, this.f22344h);
                }
            } else {
                C8530i.m28945a().m28953d(this.f22341e + "_" + this.f22345i + "_" + this.f22340d, false);
                C8511a.a aVar2 = this.f22342f;
                if (aVar2 != null) {
                    aVar2.m28693a(false);
                }
            }
            this.f22347k = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
        /* renamed from: a */
        public final void mo24036a(WebView webView, int i2, String str, String str2) {
            C8530i.m28945a().m28953d(this.f22341e + "_" + this.f22345i + "_" + this.f22340d, false);
            C8511a.a aVar = this.f22342f;
            if (aVar != null) {
                aVar.m28693a(false);
            }
            if (this.f22339c != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", this.f22337a);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", 2);
                    jSONObject2.put("error", str);
                    jSONObject.put("data", jSONObject2);
                    C7883g.m27078a().m27080a((WebView) this.f22339c, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        C7712aa.m26198d("WindVaneWebView", e2.getLocalizedMessage());
                    }
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
        /* renamed from: a */
        public final void mo24038a(WebView webView, String str) {
            if (this.f22346j) {
                return;
            }
            if (!str.contains("wfr=1")) {
                if (this.f22339c != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("id", this.f22337a);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("result", 1);
                        jSONObject2.put("error", "");
                        jSONObject.put("data", jSONObject2);
                        C7883g.m27078a().m27080a((WebView) this.f22339c, "componentReact", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            C7712aa.m26198d("WindVaneWebView", e2.getLocalizedMessage());
                        }
                    }
                }
                C8530i.m28945a().m28953d(this.f22341e + "_" + this.f22345i + "_" + this.f22340d, true);
                C8511a.a aVar = this.f22342f;
                if (aVar != null) {
                    aVar.m28693a(true);
                }
                String str2 = this.f22341e + "_" + this.f22343g.getId() + "_" + this.f22343g.getRequestId() + "_" + this.f22340d;
                if (this.f22338b) {
                    if (this.f22343g.isBidCampaign()) {
                        C8511a.m28682a(287, this.f22343g.getRequestIdNotice(), this.f22342f);
                    } else {
                        C8511a.m28683a(str2, this.f22342f, false, this.f22344h);
                    }
                } else if (this.f22343g.isBidCampaign()) {
                    C8511a.m28682a(94, this.f22343g.getRequestIdNotice(), this.f22342f);
                } else {
                    C8511a.m28683a(str2, this.f22342f, false, this.f22344h);
                }
            }
            C7883g.m27078a().m27079a(webView);
            this.f22346j = true;
        }
    }

    /* compiled from: RewardCampaignsResourceManager.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.b$a */
    private static class a {

        /* renamed from: a */
        boolean f22217a;

        /* renamed from: b */
        boolean f22218b;

        /* renamed from: c */
        int f22219c;

        /* renamed from: d */
        int f22220d;

        /* renamed from: e */
        String f22221e;

        /* renamed from: f */
        String f22222f;

        /* renamed from: g */
        int f22223g;

        /* renamed from: h */
        CopyOnWriteArrayList<CampaignEx> f22224h;

        /* renamed from: i */
        CopyOnWriteArrayList<CampaignEx> f22225i;

        public a(boolean z, boolean z2, int i2, int i3, String str, String str2, int i4, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.f22217a = z;
            this.f22218b = z2;
            this.f22219c = i2;
            this.f22220d = i3;
            this.f22221e = str;
            this.f22222f = str2;
            this.f22223g = i4;
            this.f22224h = copyOnWriteArrayList;
            this.f22225i = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
        }
    }

    /* renamed from: a */
    private synchronized WindVaneWebView m27264a(boolean z) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m27262a(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return 0;
        }
        try {
            if (campaignEx.getAabEntity() != null) {
                return campaignEx.getAabEntity().h3c;
            }
            return 0;
        } catch (Throwable th) {
            C7712aa.m26198d("RewardCampaignsResourceManager", th.getMessage());
            return 0;
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m27272a(C8097b c8097b, Context context, String str, String str2, String str3, CampaignEx campaignEx, String str4, i iVar, CopyOnWriteArrayList copyOnWriteArrayList) {
        if (TextUtils.isEmpty(str4) || campaignEx.isMraid()) {
            return;
        }
        HashMap hashMap = new HashMap();
        try {
            hashMap.put(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, campaignEx.getCurrentLRid());
            hashMap.put("down_type", "3");
            try {
                hashMap.put("h3c", String.valueOf(c8097b.m27262a(campaignEx)));
            } catch (Exception unused) {
                if (!str4.contains(".zip")) {
                }
                boolean isEmpty = TextUtils.isEmpty(C8529h.m28940a().m28944b(str4));
                try {
                    d dVar = new d(497, str, str2, str3, campaignEx, iVar, c8097b.f22177a, copyOnWriteArrayList);
                    dVar.m27286a(isEmpty);
                    C8528g.m28933a().m28938a(hashMap, str4, dVar);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        C7712aa.m26198d("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                        return;
                    }
                    return;
                }
            }
        } catch (Exception unused2) {
        }
        if (!str4.contains(".zip") && str4.contains("md5filename")) {
            boolean isEmpty2 = TextUtils.isEmpty(C8528g.m28933a().m28939b(str4));
            try {
                g gVar = new g(context, str, str2, str3, campaignEx, 497, c8097b.f22177a, iVar, copyOnWriteArrayList);
                gVar.m27294a(isEmpty2);
                C8528g.m28933a().m28938a(hashMap, str4, gVar);
                return;
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26198d("RewardCampaignsResourceManager", e3.getLocalizedMessage());
                    return;
                }
                return;
            }
        }
        boolean isEmpty3 = TextUtils.isEmpty(C8529h.m28940a().m28944b(str4));
        d dVar2 = new d(497, str, str2, str3, campaignEx, iVar, c8097b.f22177a, copyOnWriteArrayList);
        dVar2.m27286a(isEmpty3);
        C8528g.m28933a().m28938a(hashMap, str4, dVar2);
    }

    /* renamed from: a */
    static /* synthetic */ void m27269a(C7601n c7601n, CampaignEx campaignEx) {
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
            C7712aa.m26198d("RewardCampaignsResourceManager", e2.getMessage());
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m27271a(C8097b c8097b, final Context context, final int i2, final CampaignEx campaignEx, final String str, final String str2, final String str3, final String str4) {
        C7630b.m25752b().execute(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.4
            @Override // java.lang.Runnable
            public final void run() {
                if (campaignEx == null || context == null) {
                    return;
                }
                try {
                    C7601n c7601n = new C7601n();
                    c7601n.m25644s("2000045");
                    Context context2 = context;
                    if (context2 != null) {
                        c7601n.m25612d(C7748w.m26456r(context2.getApplicationContext()));
                    }
                    c7601n.m25615e(i2);
                    CampaignEx campaignEx2 = campaignEx;
                    if (campaignEx2 != null) {
                        c7601n.m25642r(campaignEx2.getId());
                        c7601n.m25634n(campaignEx.getRequestId());
                        c7601n.m25636o(campaignEx.getCurrentLRid());
                        c7601n.m25638p(campaignEx.getRequestIdNotice());
                    }
                    c7601n.m25624i(str);
                    c7601n.m25646t(str2);
                    c7601n.m25640q(str3);
                    if (!TextUtils.isEmpty(str4)) {
                        c7601n.m25632m(str4);
                    }
                    if (C7714ac.m26204a().m26215a("r_l_b_m_t_r_i", true)) {
                        c7601n.m25603a(1);
                        C8097b.m27269a(c7601n, campaignEx);
                        C7697m.m26065a().m26082a(c7601n, campaignEx);
                        return;
                    }
                    C7555q.m25390a(C7546h.m25341a(C7535b.m25216d().m25238g())).m25392a(c7601n);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        C7712aa.m26198d("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                    }
                }
            }
        });
    }

    /* renamed from: a */
    static /* synthetic */ void m27273a(C8097b c8097b, boolean z, WindVaneWebView windVaneWebView, String str, int i2, CampaignEx campaignEx, CopyOnWriteArrayList copyOnWriteArrayList, String str2, String str3, C8521c c8521c, String str4, boolean z2) {
        C8404j c8404j;
        String requestId;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("type", "2");
            C7697m.m26065a().m26080a(campaignEx);
            C7697m.m26065a().m26083a("2000154", campaignEx, hashMap);
            C8511a.a aVar = new C8511a.a();
            WindVaneWebView m27264a = m.f22348a.m27264a(false);
            if (m27264a == null) {
                m27264a = new WindVaneWebView(C7535b.m25216d().m25238g());
                if (campaignEx != null) {
                    m27264a.setLocalRequestId(campaignEx.getCurrentLRid());
                    m27264a.setTempTypeForMetrics(2);
                }
            }
            WindVaneWebView windVaneWebView2 = m27264a;
            aVar.m28691a(windVaneWebView2);
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                CopyOnWriteArrayList<CampaignEx> m28920a = C8524c.getInstance().m28920a(str3);
                if (m28920a != null && m28920a.size() > 0) {
                    for (int i3 = 0; i3 < copyOnWriteArrayList.size(); i3++) {
                        CampaignEx campaignEx2 = (CampaignEx) copyOnWriteArrayList.get(i3);
                        for (CampaignEx campaignEx3 : m28920a) {
                            if (campaignEx3.getId().equals(campaignEx2.getId()) && campaignEx3.getRequestId().equals(campaignEx2.getRequestId())) {
                                campaignEx2.setReady(true);
                                copyOnWriteArrayList.set(i3, campaignEx2);
                            }
                        }
                    }
                }
                c8404j = new C8404j(null, campaignEx, copyOnWriteArrayList);
                requestId = ((CampaignEx) copyOnWriteArrayList.get(0)).getRequestId();
            } else {
                c8404j = new C8404j(null, campaignEx);
                requestId = campaignEx.getRequestId();
            }
            String str5 = requestId;
            C8404j c8404j2 = c8404j;
            c8404j2.mo28508a(i2);
            c8404j2.mo28513a(str3);
            c8404j2.m28564c(str4);
            c8404j2.mo28512a(c8521c);
            c8404j2.m28567d(z);
            windVaneWebView2.setWebViewListener(new l(str4, false, windVaneWebView, str, str3, aVar, campaignEx, z2, str5));
            windVaneWebView2.setObject(c8404j2);
            windVaneWebView2.loadUrl(str2);
            windVaneWebView2.setRid(str5);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26198d("RewardCampaignsResourceManager", e2.getLocalizedMessage());
            }
        }
    }
}
