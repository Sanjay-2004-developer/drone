package com.mbridge.msdk.reward.adapter;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.WebView;
import com.facebook.ads.AdError;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7592e;
import com.mbridge.msdk.foundation.entity.C7594g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.p337db.C7540b;
import com.mbridge.msdk.foundation.p337db.C7544f;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7548j;
import com.mbridge.msdk.foundation.p337db.C7549k;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.C7609b;
import com.mbridge.msdk.foundation.same.net.C7636b;
import com.mbridge.msdk.foundation.same.net.p351g.C7656b;
import com.mbridge.msdk.foundation.same.net.p351g.C7657c;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.same.p339a.C7608d;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7722ak;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.mbsignalcommon.p379b.C7857a;
import com.mbridge.msdk.mbsignalcommon.p379b.C7858b;
import com.mbridge.msdk.mbsignalcommon.webEnvCheck.C7874a;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.reward.adapter.C8097b;
import com.mbridge.msdk.reward.p383a.C8093a;
import com.mbridge.msdk.reward.p384b.C8099a;
import com.mbridge.msdk.reward.p385c.C8100a;
import com.mbridge.msdk.reward.p386d.AbstractC8101a;
import com.mbridge.msdk.reward.p386d.C8102b;
import com.mbridge.msdk.reward.player.MBRewardVideoActivity;
import com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h;
import com.mbridge.msdk.video.p396bt.p397a.C8221c;
import com.mbridge.msdk.video.signal.p419a.C8404j;
import com.mbridge.msdk.videocommon.C8511a;
import com.mbridge.msdk.videocommon.download.C8524c;
import com.mbridge.msdk.videocommon.download.C8528g;
import com.mbridge.msdk.videocommon.download.C8530i;
import com.mbridge.msdk.videocommon.download.C8533l;
import com.mbridge.msdk.videocommon.download.C8535n;
import com.mbridge.msdk.videocommon.listener.InterfaceC8536a;
import com.mbridge.msdk.videocommon.p420a.C8512a;
import com.mbridge.msdk.videocommon.p423d.C8519a;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import com.mbridge.msdk.videocommon.p423d.C8521c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: RewardMVVideoAdapter.java */
/* renamed from: com.mbridge.msdk.reward.adapter.c */
/* loaded from: classes3.dex */
public final class C8098c {

    /* renamed from: B */
    private int f22350B;

    /* renamed from: C */
    private int f22351C;

    /* renamed from: D */
    private int f22352D;

    /* renamed from: E */
    private CampaignUnit f22353E;

    /* renamed from: F */
    private CopyOnWriteArrayList<CampaignEx> f22354F;

    /* renamed from: I */
    private String f22357I;

    /* renamed from: J */
    private d f22358J;

    /* renamed from: Q */
    private List<CampaignEx> f22365Q;

    /* renamed from: R */
    private List<CampaignEx> f22366R;

    /* renamed from: l */
    private Context f22378l;

    /* renamed from: m */
    private String f22379m;

    /* renamed from: n */
    private String f22380n;

    /* renamed from: o */
    private int f22381o;

    /* renamed from: p */
    private int f22382p;

    /* renamed from: q */
    private int f22383q;

    /* renamed from: r */
    private boolean f22384r;

    /* renamed from: s */
    private String f22385s;

    /* renamed from: t */
    private InterfaceC8265h f22386t;

    /* renamed from: u */
    private volatile InterfaceC8096a f22387u;

    /* renamed from: v */
    private C8521c f22388v;

    /* renamed from: y */
    private boolean f22391y;

    /* renamed from: z */
    private boolean f22392z;

    /* renamed from: w */
    private CopyOnWriteArrayList<CampaignEx> f22389w = new CopyOnWriteArrayList<>();

    /* renamed from: x */
    private int f22390x = 2;

    /* renamed from: A */
    private String f22349A = "";

    /* renamed from: G */
    private boolean f22355G = false;

    /* renamed from: H */
    private long f22356H = 0;

    /* renamed from: K */
    private boolean f22359K = false;

    /* renamed from: L */
    private boolean f22360L = false;

    /* renamed from: a */
    public String f22367a = "";

    /* renamed from: b */
    public String f22368b = "";

    /* renamed from: c */
    public String f22369c = "";

    /* renamed from: d */
    public Object f22370d = new Object();

    /* renamed from: M */
    private Handler f22361M = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.reward.adapter.c.1
        /* JADX WARN: Code restructure failed: missing block: B:243:0x0501, code lost:
        
            if (r8 == (-1)) goto L188;
         */
        /* JADX WARN: Code restructure failed: missing block: B:244:0x0504, code lost:
        
            if (r8 == (-1)) goto L190;
         */
        /* JADX WARN: Removed duplicated region for block: B:106:0x02fd  */
        /* JADX WARN: Removed duplicated region for block: B:115:0x02cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:133:0x03de A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:148:0x0394 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:95:0x0282  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x0284  */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void handleMessage(android.os.Message r28) {
            /*
                Method dump skipped, instructions count: 1898
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.C8098c.AnonymousClass1.handleMessage(android.os.Message):void");
        }
    };

    /* renamed from: e */
    boolean f22371e = false;

    /* renamed from: N */
    private boolean f22362N = false;

    /* renamed from: O */
    private long f22363O = 0;

    /* renamed from: f */
    volatile boolean f22372f = false;

    /* renamed from: g */
    volatile boolean f22373g = false;

    /* renamed from: h */
    volatile boolean f22374h = false;

    /* renamed from: i */
    volatile boolean f22375i = false;

    /* renamed from: j */
    volatile boolean f22376j = false;

    /* renamed from: k */
    public volatile boolean f22377k = false;

    /* renamed from: P */
    private String f22364P = "";

    /* renamed from: a */
    public final String m27361a(boolean z) {
        CopyOnWriteArrayList<CampaignEx> m28920a;
        CampaignEx campaignEx;
        if (z) {
            if (TextUtils.isEmpty(this.f22368b) && (m28920a = C8524c.getInstance().m28920a(this.f22379m)) != null && m28920a.size() > 0 && (campaignEx = m28920a.get(0)) != null) {
                this.f22368b = campaignEx.getRequestId();
            }
            return this.f22368b;
        }
        return this.f22367a;
    }

    /* renamed from: a */
    public final String m27360a() {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f22354F;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            return C7609b.m25670a(this.f22354F);
        }
        return C7609b.m25670a(this.f22366R);
    }

    /* renamed from: b */
    public final void m27378b(boolean z) {
        this.f22391y = z;
    }

    /* renamed from: c */
    public final void m27379c(boolean z) {
        this.f22392z = z;
    }

    /* renamed from: a */
    public final void m27369a(String str) {
        this.f22349A = str;
    }

    /* renamed from: a */
    public final void m27362a(int i2) {
        this.f22390x = i2;
    }

    /* renamed from: b */
    public final String m27377b() {
        return this.f22379m;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x008d, code lost:
    
        if (r0.m25123e() == com.mbridge.msdk.foundation.p334b.C7528c.f20112e) goto L16;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m27373a(com.mbridge.msdk.foundation.entity.CampaignEx r19, boolean r20, com.mbridge.msdk.foundation.entity.C7592e r21, int r22) {
        /*
            r18 = this;
            r7 = r18
            r8 = r21
            com.mbridge.msdk.foundation.b.c r0 = new com.mbridge.msdk.foundation.b.c
            r0.<init>()
            com.mbridge.msdk.reward.a.a r1 = new com.mbridge.msdk.reward.a.a
            java.lang.String r2 = r7.f22379m
            boolean r3 = r7.f22391y
            r1.<init>(r2, r3)
            java.lang.String r2 = r7.f22357I
            boolean r2 = r1.m27260a(r2)
            r9 = 0
            if (r2 == 0) goto L1c
            return r9
        L1c:
            boolean r2 = r7.f22377k
            r10 = 1
            if (r2 != 0) goto L92
            r7.f22377k = r10
            com.mbridge.msdk.reward.a.a r11 = new com.mbridge.msdk.reward.a.a
            java.lang.String r0 = r7.f22379m
            boolean r1 = r7.f22391y
            r11.<init>(r0, r1)
            java.lang.String r1 = r7.f22357I
            java.lang.String r2 = r7.f22369c
            r0 = r11
            r3 = r19
            r4 = r21
            r5 = r22
            r6 = r18
            com.mbridge.msdk.foundation.b.c r0 = r0.m27256a(r1, r2, r3, r4, r5, r6)
            if (r0 == 0) goto L90
            int r1 = r0.m25123e()
            int r2 = com.mbridge.msdk.foundation.p334b.C7528c.f20109b
            if (r1 <= r2) goto L90
            java.util.concurrent.CopyOnWriteArrayList r1 = r0.m25126g()
            if (r1 == 0) goto L62
            java.util.concurrent.CopyOnWriteArrayList r1 = r0.m25126g()
            int r1 = r1.size()
            if (r1 <= 0) goto L62
            java.util.concurrent.CopyOnWriteArrayList r1 = r0.m25126g()
            r2 = r20
            r7.m27372a(r1, r2)
        L60:
            r14 = r0
            goto L9e
        L62:
            int r1 = r0.m25123e()
            int r2 = com.mbridge.msdk.foundation.p334b.C7528c.f20111d
            if (r1 != r2) goto L87
            if (r8 == 0) goto L90
            int r1 = r21.m25469c()
            r8.m25464a(r1)
            java.lang.String r1 = r21.m25471d()
            r8.m25465a(r1)
            r1 = 21
            r8.m25467b(r1)
            java.lang.String r1 = r0.m25125f()
            r8.m25468b(r1)
            goto L90
        L87:
            int r1 = r0.m25123e()
            int r2 = com.mbridge.msdk.foundation.p334b.C7528c.f20112e
            if (r1 != r2) goto L90
            goto L60
        L90:
            r14 = r0
            goto L9f
        L92:
            java.lang.String r2 = "isCandidate:false"
            r0.m25124e(r2)
            int r2 = com.mbridge.msdk.foundation.p334b.C7528c.f20111d
            r0.m25114a(r2)
            r14 = r0
            r11 = r1
        L9e:
            r9 = 1
        L9f:
            java.lang.String r12 = r7.f22369c
            java.lang.String r13 = r7.f22357I
            r15 = 0
            r16 = 0
            r17 = 3
            r11.m27258a(r12, r13, r14, r15, r16, r17)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.C8098c.m27373a(com.mbridge.msdk.foundation.entity.CampaignEx, boolean, com.mbridge.msdk.foundation.entity.e, int):boolean");
    }

    /* compiled from: RewardMVVideoAdapter.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.c$b */
    private class b implements Runnable {

        /* renamed from: b */
        private String f22450b;

        /* renamed from: c */
        private CampaignEx f22451c;

        /* renamed from: d */
        private String f22452d;

        /* renamed from: e */
        private String f22453e;

        /* renamed from: f */
        private C8521c f22454f;

        /* renamed from: g */
        private int f22455g;

        /* renamed from: h */
        private C8098c f22456h;

        public b(String str, CampaignEx campaignEx, String str2, String str3, C8521c c8521c, int i2, C8098c c8098c) {
            this.f22450b = str;
            this.f22451c = campaignEx;
            this.f22452d = str2;
            this.f22453e = str3;
            this.f22454f = c8521c;
            this.f22455g = i2;
            this.f22456h = c8098c;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C8404j c8404j;
            try {
                C8511a.a aVar = new C8511a.a();
                WindVaneWebView windVaneWebView = new WindVaneWebView(C7535b.m25216d().m25238g());
                aVar.m28691a(windVaneWebView);
                String m27944b = C8221c.m27912a().m27944b();
                aVar.m28692a(m27944b);
                if (C8098c.this.f22353E.getAds() != null && C8098c.this.f22353E.getAds().size() > 0) {
                    c8404j = new C8404j(null, this.f22451c, C8098c.this.f22353E.getAds());
                } else {
                    c8404j = new C8404j(null, this.f22451c);
                }
                C8404j c8404j2 = c8404j;
                c8404j2.mo28508a(this.f22455g);
                c8404j2.mo28513a(this.f22453e);
                c8404j2.m28564c(m27944b);
                c8404j2.mo28512a(this.f22454f);
                c8404j2.m28567d(C8098c.this.f22355G);
                windVaneWebView.setWebViewListener(new a(this.f22452d, this.f22450b, aVar, this.f22451c, this.f22456h, null, null));
                windVaneWebView.setObject(c8404j2);
                windVaneWebView.loadUrl(this.f22452d);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            } catch (Throwable th) {
                C7712aa.m26192a("RewardMVVideoAdapter", th.getMessage());
            }
        }
    }

    /* compiled from: RewardMVVideoAdapter.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.c$c */
    private class c implements Runnable {

        /* renamed from: b */
        private WindVaneWebView f22458b;

        /* renamed from: c */
        private String f22459c;

        /* renamed from: d */
        private CampaignEx f22460d;

        /* renamed from: e */
        private List<CampaignEx> f22461e;

        /* renamed from: f */
        private String f22462f;

        /* renamed from: g */
        private String f22463g;

        /* renamed from: h */
        private C8521c f22464h;

        /* renamed from: i */
        private int f22465i;

        /* renamed from: j */
        private C8098c f22466j;

        public c(WindVaneWebView windVaneWebView, String str, CampaignEx campaignEx, List<CampaignEx> list, String str2, String str3, C8521c c8521c, int i2, C8098c c8098c) {
            this.f22458b = windVaneWebView;
            this.f22459c = str;
            this.f22460d = campaignEx;
            this.f22461e = list;
            this.f22462f = str2;
            this.f22463g = str3;
            this.f22464h = c8521c;
            this.f22465i = i2;
            this.f22466j = c8098c;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C8404j c8404j;
            try {
                C8511a.a aVar = new C8511a.a();
                WindVaneWebView windVaneWebView = new WindVaneWebView(C7535b.m25216d().m25238g());
                aVar.m28691a(windVaneWebView);
                List<CampaignEx> list = this.f22461e;
                if (list != null && list.size() > 0) {
                    c8404j = new C8404j(null, this.f22460d, this.f22461e);
                } else {
                    c8404j = new C8404j(null, this.f22460d);
                }
                C8404j c8404j2 = c8404j;
                c8404j2.mo28508a(this.f22465i);
                c8404j2.mo28513a(this.f22463g);
                c8404j2.mo28512a(this.f22464h);
                c8404j2.m28567d(C8098c.this.f22355G);
                windVaneWebView.setWebViewListener(new f(this.f22458b, this.f22462f, this.f22459c, aVar, this.f22460d, this.f22466j, null, null));
                windVaneWebView.setObject(c8404j2);
                windVaneWebView.loadUrl(this.f22462f);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            } catch (Throwable th) {
                C7712aa.m26192a("RewardMVVideoAdapter", th.getMessage());
            }
        }
    }

    /* compiled from: RewardMVVideoAdapter.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.c$a */
    private static class a extends C7857a {

        /* renamed from: a */
        private C8098c f22440a;

        /* renamed from: b */
        private String f22441b;

        /* renamed from: c */
        private String f22442c;

        /* renamed from: d */
        private C8511a.a f22443d;

        /* renamed from: e */
        private CampaignEx f22444e;

        /* renamed from: f */
        private boolean f22445f;

        /* renamed from: g */
        private boolean f22446g;

        /* renamed from: h */
        private b f22447h;

        /* renamed from: i */
        private Handler f22448i;

        @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7857a
        /* renamed from: a */
        public final void mo27010a(WebView webView, String str, String str2, int i2, int i3) {
        }

        public a(String str, String str2, C8511a.a aVar, CampaignEx campaignEx, C8098c c8098c, b bVar, Handler handler) {
            this.f22441b = str;
            this.f22442c = str2;
            this.f22443d = aVar;
            if (c8098c != null) {
                this.f22440a = c8098c;
            }
            this.f22444e = campaignEx;
            this.f22447h = bVar;
            this.f22448i = handler;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7857a, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
        /* renamed from: a */
        public final void mo24035a(WebView webView, int i2) {
            Handler handler;
            if (this.f22446g) {
                return;
            }
            b bVar = this.f22447h;
            if (bVar != null && (handler = this.f22448i) != null) {
                handler.removeCallbacks(bVar);
            }
            C8530i.m28945a().m28953d(this.f22441b, true);
            C8511a.a aVar = this.f22443d;
            if (aVar != null) {
                aVar.m28693a(true);
            }
            List<CampaignEx> m28698a = C8512a.m28696a().m28698a(this.f22442c, 1, this.f22440a.f22392z);
            if (m28698a != null && m28698a.size() > 0) {
                Iterator<CampaignEx> it = m28698a.iterator();
                while (it.hasNext()) {
                    CampaignEx.C7587c rewardTemplateMode = it.next().getRewardTemplateMode();
                    if (rewardTemplateMode != null && !TextUtils.isEmpty(rewardTemplateMode.m25412e()) && !rewardTemplateMode.m25412e().contains(CampaignEx.KEY_IS_CMPT_ENTRY) && TextUtils.equals(rewardTemplateMode.m25412e(), this.f22441b)) {
                        if (TextUtils.isEmpty(this.f22444e.getCMPTEntryUrl()) && this.f22444e.getMof_tplid() == -1) {
                            this.f22444e.getRequestIdNotice();
                        } else {
                            this.f22444e.getMof_tplid();
                            this.f22444e.getRequestIdNotice();
                        }
                        C8098c c8098c = this.f22440a;
                        if (c8098c != null && c8098c.f22391y) {
                            if (this.f22444e.isBidCampaign()) {
                                C8511a.m28682a(287, this.f22444e.getRequestIdNotice(), this.f22443d);
                            }
                        } else if (this.f22444e.isBidCampaign()) {
                            C8511a.m28682a(94, this.f22444e.getRequestIdNotice(), this.f22443d);
                        }
                    }
                }
            }
            try {
                C8098c c8098c2 = this.f22440a;
                if (c8098c2 != null) {
                    synchronized (c8098c2) {
                        C8098c c8098c3 = this.f22440a;
                        if (c8098c3 != null && c8098c3.m27380c() && this.f22440a.f22361M != null) {
                            Message obtain = Message.obtain();
                            obtain.what = 6;
                            C7712aa.m26192a("RVWindVaneWebView", "WHAT_ON_RES_LOAD_SUCCESS TPL");
                            obtain.obj = this.f22444e;
                            this.f22440a.f22361M.sendMessage(obtain);
                            this.f22440a.f22361M.removeMessages(5);
                            this.f22440a = null;
                        }
                    }
                }
            } catch (Throwable th) {
                C7712aa.m26196b("RVWindVaneWebView", th.getMessage(), th);
            }
            this.f22446g = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7857a, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
        /* renamed from: a */
        public final void mo24038a(WebView webView, String str) {
            super.mo24038a(webView, str);
            if (this.f22445f) {
                return;
            }
            C7883g.m27078a().m27079a(webView);
            this.f22445f = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7857a, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
        /* renamed from: a */
        public final void mo24036a(WebView webView, int i2, String str, String str2) {
            super.mo24036a(webView, i2, str, str2);
            try {
                C8098c c8098c = this.f22440a;
                if (c8098c != null) {
                    synchronized (c8098c) {
                        C8098c.m27315a(this.f22440a, str, str2);
                        this.f22440a = null;
                    }
                }
            } catch (Throwable th) {
                C7712aa.m26196b("RVWindVaneWebView", th.getMessage(), th);
            }
        }
    }

    /* compiled from: RewardMVVideoAdapter.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.c$f */
    private static class f extends C7858b {

        /* renamed from: a */
        private C8098c f22473a;

        /* renamed from: b */
        private WindVaneWebView f22474b;

        /* renamed from: c */
        private String f22475c;

        /* renamed from: d */
        private String f22476d;

        /* renamed from: e */
        private C8511a.a f22477e;

        /* renamed from: f */
        private CampaignEx f22478f;

        /* renamed from: g */
        private boolean f22479g;

        /* renamed from: h */
        private boolean f22480h;

        /* renamed from: i */
        private c f22481i;

        /* renamed from: j */
        private Handler f22482j;

        public f(WindVaneWebView windVaneWebView, String str, String str2, C8511a.a aVar, CampaignEx campaignEx, C8098c c8098c, c cVar, Handler handler) {
            this.f22474b = windVaneWebView;
            this.f22475c = str;
            this.f22476d = str2;
            this.f22477e = aVar;
            if (c8098c != null) {
                this.f22473a = c8098c;
            }
            this.f22478f = campaignEx;
            this.f22481i = cVar;
            this.f22482j = handler;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
        /* renamed from: a */
        public final void mo24035a(WebView webView, int i2) {
            Handler handler;
            if (this.f22480h) {
                return;
            }
            c cVar = this.f22481i;
            if (cVar != null && (handler = this.f22482j) != null) {
                handler.removeCallbacks(cVar);
            }
            String str = this.f22476d + "_" + this.f22475c;
            C8511a.a aVar = this.f22477e;
            if (aVar != null) {
                aVar.m28693a(true);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("type", 1);
                jSONObject.put("id", str);
                jSONObject.put("unitid", this.f22476d);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            C8530i.m28945a().m28953d(this.f22475c, true);
            C8512a.m28696a().m28698a(this.f22476d, 1, this.f22473a.f22392z);
            C8098c c8098c = this.f22473a;
            if (c8098c != null && c8098c.f22391y) {
                if (this.f22478f.isBidCampaign()) {
                    C8511a.m28682a(287, this.f22478f.getRequestIdNotice(), this.f22477e);
                }
            } else if (this.f22478f.isBidCampaign()) {
                C8511a.m28682a(94, this.f22478f.getRequestIdNotice(), this.f22477e);
            }
            try {
                C8098c c8098c2 = this.f22473a;
                if (c8098c2 != null) {
                    synchronized (c8098c2) {
                        C8098c c8098c3 = this.f22473a;
                        if (c8098c3 != null && c8098c3.m27380c() && this.f22473a.f22361M != null) {
                            Message obtain = Message.obtain();
                            obtain.what = 6;
                            obtain.obj = this.f22478f;
                            this.f22473a.f22361M.sendMessage(obtain);
                            this.f22473a.f22361M.removeMessages(5);
                            this.f22473a = null;
                        }
                    }
                }
            } catch (Throwable th) {
                C7712aa.m26196b("WindVaneWebView", th.getMessage(), th);
            }
            this.f22480h = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
        /* renamed from: a */
        public final void mo24038a(WebView webView, String str) {
            super.mo24038a(webView, str);
            if (this.f22479g) {
                return;
            }
            C7883g.m27078a().m27079a(webView);
            this.f22479g = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
        /* renamed from: a */
        public final void mo24036a(WebView webView, int i2, String str, String str2) {
            super.mo24036a(webView, i2, str, str2);
            try {
                C8098c c8098c = this.f22473a;
                if (c8098c != null) {
                    synchronized (c8098c) {
                        C8098c.m27315a(this.f22473a, str, str2);
                        this.f22473a = null;
                    }
                }
            } catch (Throwable th) {
                C7712aa.m26196b("WindVaneWebView", th.getMessage(), th);
            }
        }
    }

    public C8098c(Context context, String str, String str2) {
        try {
            this.f22378l = context.getApplicationContext();
            this.f22379m = str2;
            this.f22380n = str;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public final void m27368a(C8521c c8521c) {
        try {
            this.f22388v = c8521c;
            if (c8521c == null || c8521c.m28782E() * 1000 == C7604a.f20490n) {
                return;
            }
            C7604a.f20490n = this.f22388v.m28782E() * 1000;
        } catch (Throwable th) {
            C7712aa.m26196b("RewardMVVideoAdapter", th.getMessage(), th);
        }
    }

    /* renamed from: a */
    public final boolean m27375a(List<CampaignEx> list, boolean z, int i2) {
        return m27376a(list, z, i2, false);
    }

    /* renamed from: a */
    public final boolean m27374a(List<CampaignEx> list, boolean z) {
        if (list != null && list.size() > 0) {
            CampaignEx campaignEx = list.get(0);
            if (campaignEx == null) {
                return false;
            }
            C8524c c8524c = C8524c.getInstance();
            String str = this.f22379m;
            C8535n m28929c = c8524c.m28929c(str);
            if (m28929c == null) {
                m28929c = c8524c.createUnitCache(C7535b.m25216d().m25238g(), str, (CopyOnWriteArrayList<CampaignEx>) list, 94, (InterfaceC8536a) null);
            }
            if (m28929c != null ? m28929c.m29012a(list, str) : false) {
                if (z) {
                    if (campaignEx.isDynamicView()) {
                        return true;
                    }
                    if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0) {
                        if (campaignEx.getRsIgnoreCheckRule().contains(3)) {
                            C7712aa.m26195b("RewardMVVideoAdapter", "Is not check big template download status");
                            return true;
                        }
                        if (campaignEx.getCMPTEntryUrl().equals(campaignEx.getendcard_url()) && campaignEx.getRsIgnoreCheckRule().contains(2)) {
                            C7712aa.m26195b("RewardMVVideoAdapter", "Is not check big template ENDCARD download status");
                            return true;
                        }
                    }
                    if (C8530i.m28945a().m28952c(this.f22379m + "_" + campaignEx.getRequestId() + "_" + campaignEx.getCMPTEntryUrl())) {
                        C7712aa.m26192a("RewardVideoController", "大模板业务，开始检查大模板预加载情况，大模板预加载成功");
                        return true;
                    }
                } else {
                    if (campaignEx != null && campaignEx.isDynamicView()) {
                        return true;
                    }
                    if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(1)) {
                        C7712aa.m26195b("RewardMVVideoAdapter", "Is not check template download status");
                        return true;
                    }
                    if (campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx.getRewardTemplateMode().m25412e())) {
                        if (C8530i.m28945a().m28952c(this.f22379m + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().m25412e())) {
                            C7712aa.m26192a("RewardVideoController", "非大模板业务，存在播放模板，播放模板预加载成功");
                            return true;
                        }
                    } else {
                        C7712aa.m26192a("RewardVideoController", "非大模板 没有 template");
                        return true;
                    }
                }
            }
        } else {
            C7712aa.m26192a("RewardVideoController", "数据为空");
        }
        return false;
    }

    /* renamed from: a */
    public final boolean m27376a(List<CampaignEx> list, boolean z, int i2, boolean z2) {
        if (list != null && list.size() > 0) {
            CampaignEx campaignEx = list.get(0);
            if (C8524c.getInstance().m28925a(94, this.f22379m, this.f22392z, list.size(), z, i2, list, z2)) {
                if (z) {
                    if (campaignEx.isDynamicView()) {
                        return true;
                    }
                    if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0) {
                        if (campaignEx.getRsIgnoreCheckRule().contains(3)) {
                            C7712aa.m26195b("RewardMVVideoAdapter", "Is not check big template download status");
                            return true;
                        }
                        if (campaignEx.getCMPTEntryUrl().equals(campaignEx.getendcard_url()) && campaignEx.getRsIgnoreCheckRule().contains(2)) {
                            C7712aa.m26195b("RewardMVVideoAdapter", "Is not check big template of ENDCARD download status");
                            return true;
                        }
                    }
                    if (C8530i.m28945a().m28952c(this.f22379m + "_" + campaignEx.getRequestId() + "_" + campaignEx.getCMPTEntryUrl())) {
                        return true;
                    }
                } else {
                    if (campaignEx != null && campaignEx.isDynamicView()) {
                        return true;
                    }
                    if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(1)) {
                        C7712aa.m26195b("RewardMVVideoAdapter", "Is not check template download status");
                        return true;
                    }
                    if (campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx.getRewardTemplateMode().m25412e())) {
                        if (C8530i.m28945a().m28952c(this.f22379m + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().m25412e())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public final boolean m27380c() {
        CopyOnWriteArrayList<CampaignEx> m28701a = C8512a.m28696a().m28701a(this.f22379m, 1, this.f22392z, this.f22349A);
        if (m28701a != null && m28701a.size() > 0) {
            CampaignEx campaignEx = m28701a.get(0);
            int m28710b = C8512a.m28696a().m28710b(this.f22379m, 1, this.f22392z, this.f22349A);
            if (TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()) || campaignEx.getNscpt() != 1 || m28701a.size() >= m28710b) {
                return m27375a(m28701a, !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()), campaignEx.getNscpt());
            }
            return false;
        }
        C7712aa.m26192a("RewardVideoController", "database has not can use data");
        return false;
    }

    /* renamed from: d */
    public final boolean m27382d() {
        List<CampaignEx> m28716c = C8512a.m28696a().m28716c(this.f22379m, 1, this.f22392z, this.f22349A);
        if (m28716c != null && m28716c.size() > 0) {
            CampaignEx campaignEx = m28716c.get(0);
            int m28710b = C8512a.m28696a().m28710b(this.f22379m, 1, this.f22392z, this.f22349A);
            if (TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()) || campaignEx.getNscpt() != 1 || m28716c.size() >= m28710b) {
                return m27375a(m28716c, !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()), campaignEx.getNscpt());
            }
            return false;
        }
        C7712aa.m26192a("test_isReay_db", "database has not can use data");
        return false;
    }

    /* renamed from: a */
    public final void m27367a(InterfaceC8265h interfaceC8265h, String str, String str2, int i2, String str3) {
        try {
            this.f22386t = interfaceC8265h;
            if (this.f22378l != null && !C7722ak.m26317a(this.f22379m)) {
                Intent intent = new Intent(this.f22378l, (Class<?>) MBRewardVideoActivity.class);
                intent.addFlags(268435456);
                intent.putExtra(MBRewardVideoActivity.INTENT_UNITID, this.f22379m);
                intent.putExtra(MBridgeConstans.PLACEMENT_ID, this.f22380n);
                intent.putExtra(MBRewardVideoActivity.INTENT_REWARD, str);
                intent.putExtra(MBRewardVideoActivity.INTENT_MUTE, i2);
                intent.putExtra(MBRewardVideoActivity.INTENT_ISIV, this.f22391y);
                intent.putExtra(MBRewardVideoActivity.INTENT_ISBID, this.f22392z);
                intent.putExtra(MBRewardVideoActivity.INTENT_EXTRADATA, str3);
                CopyOnWriteArrayList<CampaignEx> m28920a = C8524c.getInstance().m28920a(this.f22379m);
                boolean z = false;
                if (m28920a != null && m28920a.size() > 0) {
                    CampaignEx campaignEx = m28920a.get(0);
                    if (campaignEx != null) {
                        this.f22368b = campaignEx.getRequestId();
                        C8099a.f22489g = campaignEx.getCurrentLRid();
                    }
                    if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl())) {
                        z = true;
                    }
                    m27335f();
                } else {
                    InterfaceC8265h interfaceC8265h2 = this.f22386t;
                    if (interfaceC8265h2 != null) {
                        interfaceC8265h2.mo27490a("load failed");
                        return;
                    }
                }
                intent.putExtra(MBRewardVideoActivity.INTENT_ISBIG_OFFER, z);
                if (this.f22391y) {
                    intent.putExtra(MBRewardVideoActivity.INTENT_IVREWARD_MODETYPE, this.f22350B);
                    intent.putExtra(MBRewardVideoActivity.INTENT_IVREWARD_VALUETYPE, this.f22351C);
                    intent.putExtra(MBRewardVideoActivity.INTENT_IVREWARD_VALUE, this.f22352D);
                }
                if (!TextUtils.isEmpty(str2)) {
                    intent.putExtra(MBRewardVideoActivity.INTENT_USERID, str2);
                }
                RewardUnitCacheManager.getInstance().add(this.f22380n, this.f22379m, this.f22388v);
                this.f22378l.startActivity(intent);
                return;
            }
            InterfaceC8265h interfaceC8265h3 = this.f22386t;
            if (interfaceC8265h3 != null) {
                interfaceC8265h3.mo27490a("context or unitid is null");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            InterfaceC8265h interfaceC8265h4 = this.f22386t;
            if (interfaceC8265h4 != null) {
                interfaceC8265h4.mo27490a("show failed, exception is " + e2.getMessage());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0076 A[Catch: Exception -> 0x009c, TryCatch #0 {Exception -> 0x009c, blocks: (B:11:0x0027, B:13:0x002d, B:14:0x0070, B:16:0x0076, B:18:0x007e, B:24:0x0042, B:26:0x0048, B:27:0x004c, B:29:0x0052, B:32:0x005a, B:35:0x0064), top: B:8:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m27335f() {
        /*
            r4 = this;
            com.mbridge.msdk.foundation.controller.b r0 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()
            android.content.Context r0 = r0.m25238g()
            com.mbridge.msdk.foundation.db.b r0 = com.mbridge.msdk.foundation.p337db.C7540b.m25269a(r0)
            java.lang.String r1 = r4.f22379m
            java.lang.String r2 = r4.f22368b
            java.util.List r0 = r0.m25275b(r1, r2)
            if (r0 == 0) goto La6
            int r1 = r0.size()
            java.lang.String r2 = r4.f22379m
            java.lang.String r2 = com.mbridge.msdk.foundation.same.p339a.C7608d.m25667c(r2)
            if (r1 != 0) goto L23
            return
        L23:
            r3 = 1
            if (r1 != r3) goto L42
            r1 = 0
            java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Exception -> L9c
            if (r3 == 0) goto L6d
            java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Exception -> L9c
            com.mbridge.msdk.foundation.entity.c r3 = (com.mbridge.msdk.foundation.entity.C7590c) r3     // Catch: java.lang.Exception -> L9c
            java.lang.String r3 = r3.m25438c()     // Catch: java.lang.Exception -> L9c
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Exception -> L9c
            com.mbridge.msdk.foundation.entity.c r0 = (com.mbridge.msdk.foundation.entity.C7590c) r0     // Catch: java.lang.Exception -> L9c
            java.lang.String r0 = r0.m25435b()     // Catch: java.lang.Exception -> L9c
            goto L70
        L42:
            boolean r1 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> L9c
            if (r1 != 0) goto L6d
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Exception -> L9c
        L4c:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Exception -> L9c
            if (r1 == 0) goto L6d
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Exception -> L9c
            com.mbridge.msdk.foundation.entity.c r1 = (com.mbridge.msdk.foundation.entity.C7590c) r1     // Catch: java.lang.Exception -> L9c
            if (r1 == 0) goto L4c
            java.lang.String r3 = r1.m25432a()     // Catch: java.lang.Exception -> L9c
            boolean r3 = r2.equals(r3)     // Catch: java.lang.Exception -> L9c
            if (r3 == 0) goto L4c
            java.lang.String r3 = r1.m25438c()     // Catch: java.lang.Exception -> L9c
            java.lang.String r0 = r1.m25435b()     // Catch: java.lang.Exception -> L9c
            goto L70
        L6d:
            java.lang.String r3 = ""
            r0 = r3
        L70:
            boolean r1 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> L9c
            if (r1 != 0) goto La6
            java.lang.String r1 = r4.f22368b     // Catch: java.lang.Exception -> L9c
            boolean r1 = r3.equals(r1)     // Catch: java.lang.Exception -> L9c
            if (r1 == 0) goto La6
            com.mbridge.msdk.foundation.controller.b r1 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()     // Catch: java.lang.Exception -> L9c
            android.content.Context r1 = r1.m25238g()     // Catch: java.lang.Exception -> L9c
            com.mbridge.msdk.foundation.db.b r1 = com.mbridge.msdk.foundation.p337db.C7540b.m25269a(r1)     // Catch: java.lang.Exception -> L9c
            java.lang.String r3 = r4.f22379m     // Catch: java.lang.Exception -> L9c
            r1.m25272a(r2, r3)     // Catch: java.lang.Exception -> L9c
            java.lang.String r1 = r4.f22379m     // Catch: java.lang.Exception -> L9c
            java.lang.String r2 = r4.f22368b     // Catch: java.lang.Exception -> L9c
            com.mbridge.msdk.foundation.same.p339a.C7608d.m25662a(r1, r2, r0)     // Catch: java.lang.Exception -> L9c
            java.lang.String r0 = r4.f22379m     // Catch: java.lang.Exception -> L9c
            com.mbridge.msdk.foundation.same.p339a.C7608d.m25664b(r0)     // Catch: java.lang.Exception -> L9c
            goto La6
        L9c:
            r0 = move-exception
            java.lang.String r1 = "RewardMVVideoAdapter"
            java.lang.String r0 = r0.getMessage()
            com.mbridge.msdk.foundation.tools.C7712aa.m26192a(r1, r0)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.C8098c.m27335f():void");
    }

    /* renamed from: d */
    public final void m27381d(boolean z) {
        this.f22362N = z;
    }

    /* renamed from: a */
    public final void m27364a(int i2, int i3, boolean z) {
        m27365a(i2, i3, z, "", this.f22355G, new HashMap());
    }

    /* renamed from: a */
    public final void m27365a(int i2, int i3, boolean z, String str, boolean z2, Map<String, String> map) {
        boolean z3;
        CampaignEx campaignEx;
        this.f22382p = i2;
        this.f22383q = i3;
        this.f22384r = z;
        this.f22357I = str;
        this.f22377k = false;
        if (map != null && map.containsKey(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID)) {
            this.f22369c = map.get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID);
        }
        this.f22355G = z2;
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f22354F;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0 && (campaignEx = this.f22354F.get(0)) != null && TextUtils.isEmpty(campaignEx.getNLRid())) {
            this.f22354F.clear();
        }
        List<CampaignEx> list = this.f22365Q;
        if (list != null) {
            list.clear();
        }
        this.f22372f = false;
        this.f22373g = false;
        synchronized (this.f22370d) {
            if (this.f22374h) {
                this.f22374h = false;
            }
        }
        this.f22376j = false;
        this.f22375i = false;
        try {
            z3 = C7874a.m27063a(this.f22378l);
        } catch (Exception unused) {
            z3 = false;
        }
        if (!z3) {
            m27320a("WebView is not available", 0);
            return;
        }
        if (this.f22378l == null) {
            m27320a("Context is null", 0);
            return;
        }
        if (C7722ak.m26317a(this.f22379m)) {
            m27320a("UnitId is null", 0);
            return;
        }
        if (this.f22388v == null) {
            m27320a("RewardUnitSetting is null", 0);
            return;
        }
        m27347l();
        m27349m();
        m27340h();
        m27328b(str, z2, map);
    }

    /* renamed from: a */
    private void m27323a(String str, boolean z, final Map<String, String> map) {
        int i2;
        int i3;
        boolean z2;
        String str2 = "1";
        try {
            if (this.f22378l == null) {
                m27320a("Context is null", 0);
                return;
            }
            if (C7722ak.m26317a(this.f22379m)) {
                m27320a("UnitId is null", 0);
                return;
            }
            if (this.f22388v == null) {
                m27320a("RewardUnitSetting is null", 0);
                return;
            }
            if (TextUtils.isEmpty(str)) {
                if (System.currentTimeMillis() - this.f22356H < this.f22388v.m28786a() * 1000) {
                    m27307a(AdError.MEDIAVIEW_MISSING_ERROR_CODE, "EXCEPTION_RETURN_EMPTY", 4);
                    return;
                }
            }
            String m25239h = C7535b.m25216d().m25239h();
            String md5 = SameMD5.getMD5(C7535b.m25216d().m25239h() + C7535b.m25216d().m25241j());
            int i4 = this.f22384r ? 2 : 3;
            C8521c c8521c = this.f22388v;
            if (c8521c != null) {
                i2 = c8521c.m28828t();
                i3 = this.f22388v.m28830u();
            } else {
                i2 = 0;
                i3 = 0;
            }
            String str3 = this.f22385s;
            String m25658a = C7608d.m25658a(this.f22379m, "reward");
            this.f22381o = m27341i();
            String m27346k = m27346k();
            int i5 = i3;
            int i6 = this.f22382p;
            int i7 = this.f22391y ? 287 : 94;
            C7663d c7663d = new C7663d();
            C7656b.m25819a(c7663d, "app_id", m25239h);
            C7656b.m25819a(c7663d, MBridgeConstans.PROPERTIES_UNIT_ID, this.f22379m);
            if (!TextUtils.isEmpty(this.f22380n)) {
                C7656b.m25819a(c7663d, MBridgeConstans.PLACEMENT_ID, this.f22380n);
            }
            C7656b.m25819a(c7663d, "sign", md5);
            C7656b.m25819a(c7663d, "req_type", i4 + "");
            C7656b.m25819a(c7663d, "ad_num", i2 + "");
            StringBuilder sb = new StringBuilder();
            sb.append(this.f22391y ? 1 : i5);
            sb.append("");
            C7656b.m25819a(c7663d, "tnum", sb.toString());
            C7656b.m25819a(c7663d, "only_impression", "1");
            C7656b.m25819a(c7663d, "ping_mode", "1");
            C7656b.m25819a(c7663d, C7663d.f20789b, m25658a);
            C7656b.m25819a(c7663d, C7663d.f20790c, str3);
            C7656b.m25819a(c7663d, CampaignEx.JSON_KEY_AD_SOURCE_ID, i6 + "");
            C7656b.m25819a(c7663d, C7663d.f20788a, m27346k);
            C7656b.m25819a(c7663d, "ad_type", i7 + "");
            C7656b.m25819a(c7663d, IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET, this.f22381o + "");
            if (!TextUtils.isEmpty(str)) {
                c7663d.m25843a("token", str);
            }
            if (this.f22391y) {
                if (this.f22350B != C7604a.f20492p && this.f22350B != C7604a.f20491o) {
                    c7663d.m25843a("ivrwd", "0");
                }
                c7663d.m25843a("ivrwd", "1");
            }
            C8521c m28763a = C8520b.m28756a().m28763a(C7535b.m25216d().m25239h(), this.f22379m, this.f22391y);
            if (m28763a != null && !TextUtils.isEmpty(m28763a.m28810k())) {
                c7663d.m25843a("u_stid", m28763a.m28810k());
            }
            C8519a m28768b = C8520b.m28756a().m28768b();
            if (m28768b != null && !TextUtils.isEmpty(m28768b.m28740b())) {
                c7663d.m25843a("r_stid", m28768b.m28740b());
            }
            if (!z) {
                str2 = "0";
            }
            c7663d.m25843a("rw_plus", str2);
            String m26297h = C7717af.m26297h(this.f22379m);
            if (!TextUtils.isEmpty(m26297h)) {
                c7663d.m25843a("j", m26297h);
            }
            c7663d.m25843a(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, map.get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID));
            this.f22363O = System.currentTimeMillis();
            try {
                C8100a.m27502a(null, this.f22378l, "start load offer from server", this.f22379m, this.f22392z, "", "", System.currentTimeMillis() - this.f22363O);
            } catch (Exception unused) {
            }
            C8102b c8102b = new C8102b(this.f22378l);
            AbstractC8101a abstractC8101a = new AbstractC8101a() { // from class: com.mbridge.msdk.reward.adapter.c.2
                @Override // com.mbridge.msdk.reward.p386d.AbstractC8101a
                /* renamed from: a */
                public final void mo27388a(CampaignUnit campaignUnit) {
                    CampaignEx campaignEx;
                    if (campaignUnit != null) {
                        try {
                            if (campaignUnit.getAds() != null && campaignUnit.getAds().size() > 0) {
                                C8098c.m27319a(C8098c.this, map, campaignUnit, true, 0, 0, this.unitId);
                                try {
                                    CampaignEx campaignEx2 = campaignUnit.getAds().get(0);
                                    Context context = C8098c.this.f22378l;
                                    StringBuilder sb2 = new StringBuilder("load offer success tpl ");
                                    sb2.append(!TextUtils.isEmpty(campaignUnit.getAds().get(0).getCMPTEntryUrl()));
                                    C8100a.m27502a(campaignEx2, context, sb2.toString(), C8098c.this.f22379m, C8098c.this.f22392z, "", "", System.currentTimeMillis() - C8098c.this.f22363O);
                                } catch (Exception unused2) {
                                }
                            }
                        } catch (Exception e2) {
                            if (MBridgeConstans.DEBUG) {
                                e2.printStackTrace();
                            }
                            if (C8098c.this.f22354F != null && C8098c.this.f22354F.size() > 0 && (campaignEx = (CampaignEx) C8098c.this.f22354F.get(0)) != null && TextUtils.isEmpty(campaignEx.getNLRid())) {
                                C8098c.this.f22354F.clear();
                            }
                            if (C8098c.this.f22365Q != null) {
                                C8098c.this.f22365Q.clear();
                            }
                            C8098c.this.f22372f = false;
                            C8098c.this.f22373g = false;
                            synchronized (C8098c.this.f22370d) {
                                if (C8098c.this.f22374h) {
                                    C8098c.this.f22374h = false;
                                }
                                C8098c.this.f22376j = false;
                                C8098c.this.f22375i = false;
                                try {
                                    C8100a.m27502a(null, C8098c.this.f22378l, "load offer failed: " + e2.getMessage(), C8098c.this.f22379m, C8098c.this.f22392z, "", "", System.currentTimeMillis() - C8098c.this.f22363O);
                                } catch (Exception unused3) {
                                }
                                C8098c.this.m27307a(AdError.ICONVIEW_MISSING_ERROR_CODE, "exception after load success", 1);
                                C8098c.this.m27344j();
                                return;
                            }
                        }
                    }
                    C8098c.m27312a(C8098c.this, campaignUnit);
                    C8098c.this.f22367a = campaignUnit.getRequestId();
                }

                @Override // com.mbridge.msdk.reward.p386d.AbstractC8101a
                /* renamed from: a */
                public final void mo27387a(int i8, String str4, int i9) {
                    CampaignEx campaignEx;
                    C8100a.m27502a(null, C8098c.this.f22378l, "load offer failed: " + str4, C8098c.this.f22379m, C8098c.this.f22392z, "", "", System.currentTimeMillis() - C8098c.this.f22363O);
                    if (i8 == -1) {
                        C8098c.this.f22356H = System.currentTimeMillis();
                    }
                    if (C8098c.this.f22354F != null && C8098c.this.f22354F.size() > 0 && (campaignEx = (CampaignEx) C8098c.this.f22354F.get(0)) != null && TextUtils.isEmpty(campaignEx.getNLRid())) {
                        C8098c.this.f22354F.clear();
                    }
                    if (C8098c.this.f22365Q != null) {
                        C8098c.this.f22365Q.clear();
                    }
                    C8098c.this.f22372f = false;
                    C8098c.this.f22373g = false;
                    synchronized (C8098c.this.f22370d) {
                        if (C8098c.this.f22374h) {
                            C8098c.this.f22374h = false;
                        }
                    }
                    C8098c.this.f22376j = false;
                    C8098c.this.f22375i = false;
                    if (!C8098c.this.f22362N) {
                        C8098c.m27319a(C8098c.this, map, null, false, i8, i9, this.unitId);
                        C8098c.this.m27307a(i8, str4, i9);
                    }
                    C8098c.this.m27344j();
                }
            };
            abstractC8101a.m27510a(str);
            abstractC8101a.setUnitId(this.f22379m);
            abstractC8101a.setPlacementId(this.f22380n);
            abstractC8101a.setAdType(this.f22391y ? 287 : 94);
            try {
                z2 = C8533l.m28961a().m28964b(this.f22391y ? 287 : 94);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26198d("RewardMVVideoAdapter", "isRewardVideoRefactorForCampaignRequest exception " + e2.getMessage());
                }
                z2 = false;
            }
            if (z2) {
                c8102b.getCampaign(1, str, c7663d, new C7636b(C8533l.m28961a().m28962a("r_v_c_r_t_c", C7604a.f20501y), C8533l.m28961a().m28962a("r_v_c_r_t_r", C7604a.f20502z), C8533l.m28961a().m28962a("r_v_c_r_t_w", C7604a.f20502z), this.f22383q * 1000, C8533l.m28961a().m28962a("r_v_c_r_r_c", C7604a.f20473B), 4), abstractC8101a);
            } else {
                int i8 = C7604a.f20502z;
                int i9 = C7604a.f20472A;
                int i10 = C7604a.f20500x;
                int i11 = C7604a.f20473B;
                try {
                    C7353e m24403g = C7354f.m24384a().m24403g(C7535b.m25216d().m25239h());
                    if (m24403g != null) {
                        i8 = m24403g.m24241A();
                        i9 = m24403g.m24242B();
                        i10 = m24403g.m24243C();
                        i11 = m24403g.m24244D();
                    }
                } catch (Exception unused2) {
                }
                c8102b.choiceV3OrV5BySetting(1, c7663d, abstractC8101a, str, new C7636b(i10, i8, i9, this.f22383q * 1000, i11, 4));
            }
            if (map != null) {
                try {
                    if (C7657c.m25824a().m25825a(c7663d) == null) {
                        HashMap hashMap = new HashMap();
                        hashMap.put("auto_load", map.get("isDev"));
                        String str4 = map.get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID);
                        if (TextUtils.isEmpty(str4)) {
                            hashMap.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.f22379m);
                        }
                        C7697m.m26065a().m26090a("2000125", str4, hashMap);
                    }
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        e3.printStackTrace();
                    }
                }
            }
        } catch (Exception e4) {
            e4.printStackTrace();
            m27320a("Load exception", 0);
            m27344j();
        }
    }

    /* renamed from: g */
    private void m27338g() {
        Handler handler = this.f22361M;
        if (handler != null) {
            handler.sendEmptyMessage(3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m27307a(int i2, String str, int i3) {
        if (this.f22361M != null) {
            if (TextUtils.isEmpty(str)) {
                this.f22361M.sendEmptyMessage(4);
                return;
            }
            Message obtain = Message.obtain();
            obtain.what = 4;
            obtain.obj = str;
            obtain.arg1 = i2;
            obtain.arg2 = i3;
            if (str.contains("exception")) {
                this.f22361M.sendMessageAtFrontOfQueue(obtain);
            } else {
                this.f22361M.sendMessage(obtain);
            }
        }
    }

    /* renamed from: a */
    private void m27320a(String str, int i2) {
        if (this.f22361M != null) {
            if (TextUtils.isEmpty(str)) {
                this.f22361M.sendEmptyMessage(4);
                return;
            }
            Message obtain = Message.obtain();
            obtain.what = 4;
            obtain.obj = str;
            obtain.arg2 = i2;
            if (str.contains("exception")) {
                this.f22361M.sendMessageAtFrontOfQueue(obtain);
            } else {
                this.f22361M.sendMessage(obtain);
            }
        }
    }

    /* renamed from: a */
    private void m27321a(String str, String str2, List<CampaignEx> list) {
        if (C8512a.m28696a() != null) {
            C8512a.m28696a().m28706a(str, str2, list);
        }
    }

    /* renamed from: h */
    private void m27340h() {
        if (C8512a.m28696a() != null) {
            try {
                C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
                if (m24393b == null) {
                    m24393b = C7354f.m24384a().m24392b();
                }
                C8512a.m28696a().m28702a(m24393b.m24257Q() * 1000, this.f22379m);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* renamed from: a */
    public final void m27366a(InterfaceC8096a interfaceC8096a) {
        this.f22387u = interfaceC8096a;
    }

    /* renamed from: a */
    public final void m27372a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, boolean z) {
        try {
            CampaignEx campaignEx = this.f22353E.getAds().get(0);
            Context context = this.f22378l;
            StringBuilder sb = new StringBuilder("start download resource tpl ");
            sb.append(!TextUtils.isEmpty(this.f22353E.getAds().get(0).getCMPTEntryUrl()));
            C8100a.m27502a(campaignEx, context, sb.toString(), this.f22379m, this.f22392z, "", "", System.currentTimeMillis() - this.f22363O);
        } catch (Exception unused) {
        }
        m27310a(this.f22353E, copyOnWriteArrayList);
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            C7712aa.m26195b("RewardMVVideoAdapter", "onload load success size:" + copyOnWriteArrayList.size());
            if (z) {
                m27338g();
            }
            CampaignUnit campaignUnit = this.f22353E;
            if (campaignUnit != null) {
                m27327b(campaignUnit.getSessionId());
            }
            m27329b(copyOnWriteArrayList);
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                m27321a(this.f22380n, this.f22379m, copyOnWriteArrayList);
            }
            CampaignEx campaignEx2 = copyOnWriteArrayList.get(0);
            this.f22354F = copyOnWriteArrayList;
            m27308a(campaignEx2);
            return;
        }
        C7712aa.m26195b("RewardMVVideoAdapter", "onload load fail, callback campaign have not video");
        if (TextUtils.isEmpty(this.f22364P)) {
            this.f22364P = "APP ALREADY INSTALLED";
        }
        m27309a(this.f22353E, this.f22364P);
        m27307a(AdError.AD_ASSETS_UNSUPPORTED_TYPE_ERROR_CODE, this.f22364P, 4);
    }

    /* renamed from: a */
    private void m27308a(final CampaignEx campaignEx) {
        final boolean z = !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl());
        final int nscpt = campaignEx.getNscpt();
        this.f22372f = false;
        this.f22373g = false;
        synchronized (this.f22370d) {
            if (this.f22374h) {
                this.f22374h = false;
            }
        }
        this.f22376j = false;
        this.f22375i = false;
        if (this.f22392z && campaignEx != null) {
            C7540b.m25269a(C7535b.m25216d().m25238g()).m25273a(campaignEx.getBidToken(), campaignEx.getCampaignUnitId(), campaignEx.getEncryptPrice());
        }
        C8097b.m.f22348a.m27278a(this.f22378l, z, nscpt, this.f22392z, this.f22391y ? 287 : 94, this.f22380n, this.f22379m, campaignEx.getRequestId(), this.f22354F, new AnonymousClass3(z, campaignEx, nscpt), new C8097b.i() { // from class: com.mbridge.msdk.reward.adapter.c.4
            @Override // com.mbridge.msdk.reward.adapter.C8097b.i
            /* renamed from: a */
            public final void mo27298a(String str, String str2, String str3, String str4) {
            }

            @Override // com.mbridge.msdk.reward.adapter.C8097b.i
            /* renamed from: a */
            public final void mo27299a(String str, final String str2, final String str3, String str4, final C7592e c7592e) {
                if (!z && C8098c.this.f22387u != null && C8098c.this.f22361M != null) {
                    if (campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(1)) {
                        C8098c.this.f22361M.post(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.c.4.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                C8098c.m27317a(C8098c.this, str2, C8098c.this.f22365Q, C8098c.this.f22392z);
                                if (C8098c.this.f22361M != null) {
                                    C8098c.this.f22361M.removeMessages(5);
                                }
                                if (C8098c.this.f22376j || C8098c.this.f22387u == null) {
                                    return;
                                }
                                C8098c.this.f22376j = true;
                                if (C8098c.this.f22365Q != null && C8098c.this.f22365Q.size() > 0) {
                                    c7592e.m25468b("errorCode: 3202 errorMessage: temp resource download failed");
                                    C8100a.m27501a((CampaignEx) C8098c.this.f22365Q.get(0), C8098c.this.f22378l, c7592e, C8098c.this.f22379m, C8098c.this.f22392z, str3, campaignEx.getRequestIdNotice());
                                }
                                C8098c.this.f22387u.mo24638a(C8098c.this.f22365Q, c7592e.m25471d());
                            }
                        });
                        return;
                    } else {
                        C7712aa.m26195b("RewardMVVideoAdapter", "template download fail but hit ignoreCheckRule");
                        return;
                    }
                }
                if (nscpt == 1) {
                    if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0) {
                        if (campaignEx.getRsIgnoreCheckRule().contains(3)) {
                            C7712aa.m26195b("RewardMVVideoAdapter", "tpl download fail but hit ignoreCheckRule");
                            return;
                        } else if (campaignEx.getCMPTEntryUrl().equals(campaignEx.getendcard_url()) && campaignEx.getRsIgnoreCheckRule().contains(2)) {
                            C7712aa.m26195b("RewardMVVideoAdapter", "endcard download fail but hit ignoreCheckRule at 3203");
                            return;
                        }
                    }
                    if (C8098c.this.f22387u == null || C8098c.this.f22361M == null) {
                        return;
                    }
                    C8098c.this.f22361M.post(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.c.4.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            C8098c.m27317a(C8098c.this, str2, C8098c.this.f22365Q, C8098c.this.f22392z);
                            if (C8098c.this.f22361M != null) {
                                C8098c.this.f22361M.removeMessages(5);
                            }
                            if (C8098c.this.f22376j || C8098c.this.f22387u == null) {
                                return;
                            }
                            C8098c.this.f22376j = true;
                            if (C8098c.this.f22365Q != null && C8098c.this.f22365Q.size() > 0) {
                                c7592e.m25468b("errorCode: 3203 errorMessage: tpl temp resource download failed");
                                C8100a.m27501a((CampaignEx) C8098c.this.f22365Q.get(0), C8098c.this.f22378l, c7592e, C8098c.this.f22379m, C8098c.this.f22392z, str3, campaignEx.getRequestIdNotice());
                            }
                            C8098c.this.f22387u.mo24638a(C8098c.this.f22365Q, c7592e.m25471d());
                        }
                    });
                }
            }
        });
        if (z) {
            C8097b.m.f22348a.m27277a(this.f22378l, campaignEx, this.f22380n, this.f22379m, campaignEx.getRequestId(), new AnonymousClass5(campaignEx, z, nscpt));
        }
    }

    /* compiled from: RewardMVVideoAdapter.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.c$3, reason: invalid class name */
    final class AnonymousClass3 implements C8097b.c {

        /* renamed from: a */
        final /* synthetic */ boolean f22396a;

        /* renamed from: b */
        final /* synthetic */ CampaignEx f22397b;

        /* renamed from: c */
        final /* synthetic */ int f22398c;

        AnonymousClass3(boolean z, CampaignEx campaignEx, int i2) {
            this.f22396a = z;
            this.f22397b = campaignEx;
            this.f22398c = i2;
        }

        @Override // com.mbridge.msdk.reward.adapter.C8097b.c
        /* renamed from: a */
        public final void mo27281a(final String str, final String str2, final String str3, final CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            C8098c.this.f22372f = true;
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                try {
                    C8100a.m27502a(copyOnWriteArrayList.get(0), C8098c.this.f22378l, "resource download success is tpl :" + this.f22396a, C8098c.this.f22379m, C8098c.this.f22392z, str3, this.f22397b.getRequestIdNotice(), System.currentTimeMillis() - C8098c.this.f22363O);
                } catch (Exception unused) {
                }
            }
            if (!this.f22396a) {
                Iterator<CampaignEx> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    final CampaignEx next = it.next();
                    if (next != null && next.getRewardTemplateMode() != null && !TextUtils.isEmpty(next.getRewardTemplateMode().m25412e()) && !next.getRewardTemplateMode().m25412e().contains(CampaignEx.KEY_IS_CMPT_ENTRY) && C8098c.this.f22361M != null) {
                        C8098c.this.f22361M.post(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.c.3.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                C8097b.m.f22348a.m27279a(C8098c.this.f22355G, C8098c.this.f22361M, C8098c.this.f22391y, C8098c.this.f22392z, null, next.getRewardTemplateMode().m25412e(), C8098c.this.f22390x, AnonymousClass3.this.f22397b, C8098c.this.f22354F, C8528g.m28933a().m28939b(next.getRewardTemplateMode().m25412e()), str, str2, str3, next.getRequestIdNotice(), C8098c.this.f22388v, new C8097b.j() { // from class: com.mbridge.msdk.reward.adapter.c.3.1.1
                                    @Override // com.mbridge.msdk.reward.adapter.C8097b.j
                                    /* renamed from: a */
                                    public final void mo27300a(String str4, String str5, String str6, String str7, String str8, C8511a.a aVar) {
                                        try {
                                            C8100a.m27502a((CampaignEx) copyOnWriteArrayList.get(0), C8098c.this.f22378l, "preload template success is tpl :" + AnonymousClass3.this.f22396a, C8098c.this.f22379m, C8098c.this.f22392z, str3, AnonymousClass3.this.f22397b.getRequestIdNotice(), System.currentTimeMillis() - C8098c.this.f22363O);
                                        } catch (Exception unused2) {
                                        }
                                        if (C8098c.this.m27375a(C8098c.this.f22354F, AnonymousClass3.this.f22396a, AnonymousClass3.this.f22398c)) {
                                            C8098c.m27316a(C8098c.this, C8098c.this.f22379m, copyOnWriteArrayList, C8098c.this.f22366R, C8098c.this.f22392z);
                                            if (C8098c.this.f22361M != null) {
                                                C8098c.this.f22361M.removeMessages(5);
                                            }
                                            if (C8098c.this.f22387u == null || C8098c.this.f22375i) {
                                                return;
                                            }
                                            C8098c.this.f22375i = true;
                                            C8098c.this.f22387u.mo24637a(C8098c.this.f22354F);
                                            return;
                                        }
                                        C8098c.m27317a(C8098c.this, str6, C8098c.this.f22365Q, C8098c.this.f22392z);
                                        if (C8098c.this.f22361M != null) {
                                            C8098c.this.f22361M.removeMessages(5);
                                        }
                                        if (C8098c.this.f22387u == null || C8098c.this.f22376j) {
                                            return;
                                        }
                                        C8098c.this.f22376j = true;
                                        C7592e c7592e = new C7592e(15, "errorCode: 3502 errorMessage: temp preload success but isReady false");
                                        if (!TextUtils.isEmpty(C8098c.this.f22379m) && C8098c.this.f22354F != null && C8098c.this.f22354F.size() > 0) {
                                            try {
                                                C8100a.m27501a((CampaignEx) C8098c.this.f22354F.get(0), C8098c.this.f22378l, c7592e, C8098c.this.f22379m, C8098c.this.f22392z, str7, AnonymousClass3.this.f22397b.getRequestIdNotice());
                                            } catch (Exception unused3) {
                                            }
                                        }
                                        C8098c.this.f22387u.mo24638a(C8098c.this.f22354F, c7592e.m25471d());
                                    }

                                    @Override // com.mbridge.msdk.reward.adapter.C8097b.j
                                    /* renamed from: a */
                                    public final void mo27301a(String str4, String str5, String str6, String str7, String str8, C8511a.a aVar, C7592e c7592e) {
                                        try {
                                            C8100a.m27502a((CampaignEx) copyOnWriteArrayList.get(0), C8098c.this.f22378l, "preload template failed is tpl :" + AnonymousClass3.this.f22396a + " ", C8098c.this.f22379m, C8098c.this.f22392z, str3, AnonymousClass3.this.f22397b.getRequestIdNotice(), System.currentTimeMillis() - C8098c.this.f22363O);
                                        } catch (Exception unused2) {
                                        }
                                        if (AnonymousClass3.this.f22397b.getRsIgnoreCheckRule() == null || AnonymousClass3.this.f22397b.getRsIgnoreCheckRule().size() <= 0 || !AnonymousClass3.this.f22397b.getRsIgnoreCheckRule().contains(1)) {
                                            C8098c.m27317a(C8098c.this, str6, C8098c.this.f22365Q, C8098c.this.f22392z);
                                            if (C8098c.this.f22361M != null) {
                                                C8098c.this.f22361M.removeMessages(5);
                                            }
                                            if (C8098c.this.f22387u == null || C8098c.this.f22376j) {
                                                return;
                                            }
                                            C8098c.this.f22376j = true;
                                            if (!TextUtils.isEmpty(C8098c.this.f22379m) && C8098c.this.f22365Q != null && C8098c.this.f22365Q.size() > 0) {
                                                try {
                                                    try {
                                                        c7592e.m25468b("errorCode: 3301 errorMessage: temp preload failed: " + c7592e.m25471d());
                                                        C8100a.m27501a((CampaignEx) C8098c.this.f22365Q.get(0), C8098c.this.f22378l, c7592e, C8098c.this.f22379m, C8098c.this.f22392z, str7, AnonymousClass3.this.f22397b.getRequestIdNotice());
                                                    } catch (Exception unused3) {
                                                    }
                                                } catch (Exception unused4) {
                                                }
                                                C8098c.this.f22387u.mo24638a(C8098c.this.f22365Q, c7592e.m25471d());
                                                return;
                                            }
                                            C8098c.this.f22387u.mo24638a(C8098c.this.f22365Q, c7592e.m25471d());
                                            return;
                                        }
                                        C7712aa.m26195b("RewardMVVideoAdapter", "template download fail but hit ignoreCheckRule");
                                    }
                                });
                            }
                        });
                    } else {
                        C8098c c8098c = C8098c.this;
                        if (c8098c.m27375a(c8098c.f22354F, this.f22396a, this.f22398c)) {
                            C8098c c8098c2 = C8098c.this;
                            C8098c.m27316a(c8098c2, c8098c2.f22379m, copyOnWriteArrayList, C8098c.this.f22366R, C8098c.this.f22392z);
                            if (C8098c.this.f22361M != null) {
                                C8098c.this.f22361M.removeMessages(5);
                            }
                            if (C8098c.this.f22387u != null && !C8098c.this.f22375i) {
                                C8098c.this.f22375i = true;
                                C8098c.this.f22387u.mo24637a(C8098c.this.f22354F);
                            }
                        } else {
                            C8098c c8098c3 = C8098c.this;
                            C8098c.m27317a(c8098c3, str2, c8098c3.f22365Q, C8098c.this.f22392z);
                            if (C8098c.this.f22361M != null) {
                                C8098c.this.f22361M.removeMessages(5);
                            }
                            if (C8098c.this.f22387u != null && !C8098c.this.f22376j) {
                                C8098c.this.f22376j = true;
                                C7592e c7592e = new C7592e(15, "errorCode: 3503 errorMessage: have no temp but isReady false");
                                if (!TextUtils.isEmpty(C8098c.this.f22379m) && C8098c.this.f22354F != null && C8098c.this.f22354F.size() > 0) {
                                    try {
                                        C8100a.m27501a((CampaignEx) C8098c.this.f22354F.get(0), C8098c.this.f22378l, c7592e, C8098c.this.f22379m, C8098c.this.f22392z, str3, this.f22397b.getRequestIdNotice());
                                    } catch (Exception unused2) {
                                    }
                                }
                                C8098c.this.f22387u.mo24638a(C8098c.this.f22354F, c7592e.m25471d());
                            }
                        }
                    }
                }
                return;
            }
            if (!C8098c.this.f22373g || C8098c.this.f22374h || C8098c.this.f22361M == null) {
                return;
            }
            synchronized (C8098c.this.f22370d) {
                if (C8098c.this.f22374h) {
                    return;
                }
                C8098c.this.f22374h = true;
                C8098c.this.f22361M.post(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.c.3.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C8097b.m.f22348a.m27280a(C8098c.this.f22355G, C8098c.this.f22361M, C8098c.this.f22391y, C8098c.this.f22392z, str3, AnonymousClass3.this.f22397b.getRequestIdNotice(), C8098c.this.f22380n, str2, AnonymousClass3.this.f22397b.getCMPTEntryUrl(), C8098c.this.f22390x, AnonymousClass3.this.f22397b, C8098c.this.f22354F, C8528g.m28933a().m28939b(AnonymousClass3.this.f22397b.getCMPTEntryUrl()), str2, C8098c.this.f22388v, new C8097b.j() { // from class: com.mbridge.msdk.reward.adapter.c.3.2.1
                            @Override // com.mbridge.msdk.reward.adapter.C8097b.j
                            /* renamed from: a */
                            public final void mo27300a(String str4, String str5, String str6, String str7, String str8, C8511a.a aVar) {
                                try {
                                    C8100a.m27502a((CampaignEx) copyOnWriteArrayList.get(0), C8098c.this.f22378l, "preload template success is tpl :" + AnonymousClass3.this.f22396a, C8098c.this.f22379m, C8098c.this.f22392z, str3, AnonymousClass3.this.f22397b.getRequestIdNotice(), System.currentTimeMillis() - C8098c.this.f22363O);
                                } catch (Exception unused3) {
                                }
                                if (C8098c.this.m27375a(C8098c.this.f22354F, AnonymousClass3.this.f22396a, AnonymousClass3.this.f22398c)) {
                                    C8098c.m27316a(C8098c.this, C8098c.this.f22379m, copyOnWriteArrayList, C8098c.this.f22366R, C8098c.this.f22392z);
                                    if (C8098c.this.f22361M != null) {
                                        C8098c.this.f22361M.removeMessages(5);
                                    }
                                    if (C8098c.this.f22387u == null || C8098c.this.f22375i) {
                                        return;
                                    }
                                    C8098c.this.f22375i = true;
                                    C8098c.this.f22387u.mo24637a(C8098c.this.f22354F);
                                    return;
                                }
                                C8098c.m27317a(C8098c.this, str6, C8098c.this.f22365Q, C8098c.this.f22392z);
                                if (C8098c.this.f22361M != null) {
                                    C8098c.this.f22361M.removeMessages(5);
                                }
                                if (C8098c.this.f22387u == null || C8098c.this.f22376j) {
                                    return;
                                }
                                C8098c.this.f22376j = true;
                                C7592e c7592e2 = new C7592e(15, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                                if (!TextUtils.isEmpty(C8098c.this.f22379m) && C8098c.this.f22365Q != null && C8098c.this.f22365Q.size() > 0) {
                                    try {
                                        C8100a.m27501a((CampaignEx) C8098c.this.f22365Q.get(0), C8098c.this.f22378l, c7592e2, C8098c.this.f22379m, C8098c.this.f22392z, str7, AnonymousClass3.this.f22397b.getRequestIdNotice());
                                    } catch (Exception unused4) {
                                    }
                                }
                                C8098c.this.f22387u.mo24638a(C8098c.this.f22365Q, c7592e2.m25471d());
                            }

                            @Override // com.mbridge.msdk.reward.adapter.C8097b.j
                            /* renamed from: a */
                            public final void mo27301a(String str4, String str5, String str6, String str7, String str8, C8511a.a aVar, C7592e c7592e2) {
                                try {
                                    C8100a.m27502a((CampaignEx) copyOnWriteArrayList.get(0), C8098c.this.f22378l, "preload template failed is tpl :" + AnonymousClass3.this.f22396a + " " + c7592e2.m25471d(), C8098c.this.f22379m, C8098c.this.f22392z, str3, AnonymousClass3.this.f22397b.getRequestIdNotice(), System.currentTimeMillis() - C8098c.this.f22363O);
                                } catch (Exception unused3) {
                                }
                                if (AnonymousClass3.this.f22397b.getRsIgnoreCheckRule() == null || AnonymousClass3.this.f22397b.getRsIgnoreCheckRule().size() <= 0 || !AnonymousClass3.this.f22397b.getRsIgnoreCheckRule().contains(3)) {
                                    C8098c.m27317a(C8098c.this, str6, C8098c.this.f22365Q, C8098c.this.f22392z);
                                    if (C8098c.this.f22361M != null) {
                                        C8098c.this.f22361M.removeMessages(5);
                                    }
                                    if (C8098c.this.f22387u == null || C8098c.this.f22376j) {
                                        return;
                                    }
                                    C8098c.this.f22376j = true;
                                    if (C8098c.this.f22365Q != null && C8098c.this.f22365Q.size() > 0) {
                                        try {
                                            try {
                                                c7592e2.m25468b("errorCode: 3303 errorMessage: tpl temp preload failed: " + c7592e2.m25471d());
                                                C8100a.m27501a((CampaignEx) C8098c.this.f22365Q.get(0), C8098c.this.f22378l, c7592e2, C8098c.this.f22379m, C8098c.this.f22392z, str7, AnonymousClass3.this.f22397b.getRequestIdNotice());
                                            } catch (Exception unused4) {
                                            }
                                        } catch (Exception unused5) {
                                        }
                                        C8098c.this.f22387u.mo24638a(C8098c.this.f22365Q, c7592e2.m25471d());
                                        return;
                                    }
                                    C8098c.this.f22387u.mo24638a(C8098c.this.f22365Q, c7592e2.m25471d());
                                    return;
                                }
                                C7712aa.m26195b("RewardMVVideoAdapter", "template download fail but hit ignoreCheckRule");
                            }
                        }, false);
                    }
                });
            }
        }

        @Override // com.mbridge.msdk.reward.adapter.C8097b.c
        /* renamed from: a */
        public final void mo27282a(String str, final String str2, final String str3, final CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, final C7592e c7592e) {
            C8098c.this.f22372f = false;
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                try {
                    C8100a.m27502a(copyOnWriteArrayList.get(0), C8098c.this.f22378l, "resource download failed:  is tpl: " + this.f22396a, C8098c.this.f22379m, C8098c.this.f22392z, str3, this.f22397b.getRequestIdNotice(), System.currentTimeMillis() - C8098c.this.f22363O);
                } catch (Exception unused) {
                }
            }
            if (C8098c.this.f22387u == null || C8098c.this.f22361M == null) {
                return;
            }
            C8098c.this.f22361M.post(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.c.3.3
                @Override // java.lang.Runnable
                public final void run() {
                    CopyOnWriteArrayList copyOnWriteArrayList2;
                    C8098c.m27317a(C8098c.this, str2, C8098c.this.f22365Q, C8098c.this.f22392z);
                    if (C8098c.this.f22361M != null) {
                        C8098c.this.f22361M.removeMessages(5);
                    }
                    if (C8098c.this.f22376j || C8098c.this.f22387u == null) {
                        return;
                    }
                    C8098c.this.f22376j = true;
                    if (!TextUtils.isEmpty(C8098c.this.f22379m) && (copyOnWriteArrayList2 = copyOnWriteArrayList) != null && copyOnWriteArrayList2.size() > 0) {
                        try {
                            c7592e.m25468b("errorCode: 3201 errorMessage: campaign resource download failed");
                            C8100a.m27501a((CampaignEx) copyOnWriteArrayList.get(0), C8098c.this.f22378l, c7592e, C8098c.this.f22379m, C8098c.this.f22392z, str3, AnonymousClass3.this.f22397b.getRequestIdNotice());
                        } catch (Exception unused2) {
                        }
                    }
                    C8098c.this.f22387u.mo24638a(copyOnWriteArrayList, c7592e.m25471d());
                }
            });
        }
    }

    /* compiled from: RewardMVVideoAdapter.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.c$5, reason: invalid class name */
    final class AnonymousClass5 implements C8097b.i {

        /* renamed from: a */
        final /* synthetic */ CampaignEx f22429a;

        /* renamed from: b */
        final /* synthetic */ boolean f22430b;

        /* renamed from: c */
        final /* synthetic */ int f22431c;

        AnonymousClass5(CampaignEx campaignEx, boolean z, int i2) {
            this.f22429a = campaignEx;
            this.f22430b = z;
            this.f22431c = i2;
        }

        @Override // com.mbridge.msdk.reward.adapter.C8097b.i
        /* renamed from: a */
        public final void mo27298a(final String str, final String str2, final String str3, String str4) {
            try {
                C8100a.m27502a(this.f22429a, C8098c.this.f22378l, "resource download success is tpl :" + this.f22430b, C8098c.this.f22379m, C8098c.this.f22392z, str3, this.f22429a.getRequestIdNotice(), System.currentTimeMillis() - C8098c.this.f22363O);
            } catch (Exception unused) {
            }
            C8098c.this.f22373g = true;
            if (!C8098c.this.f22372f || C8098c.this.f22374h || C8098c.this.f22361M == null) {
                return;
            }
            synchronized (C8098c.this.f22370d) {
                if (C8098c.this.f22374h) {
                    return;
                }
                C8098c.this.f22374h = true;
                C8098c.this.f22361M.post(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.c.5.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C8097b.m.f22348a.m27280a(C8098c.this.f22355G, C8098c.this.f22361M, C8098c.this.f22391y, C8098c.this.f22392z, str3, AnonymousClass5.this.f22429a.getRequestIdNotice(), str, str2, AnonymousClass5.this.f22429a.getCMPTEntryUrl(), C8098c.this.f22390x, AnonymousClass5.this.f22429a, C8098c.this.f22354F, C8528g.m28933a().m28939b(AnonymousClass5.this.f22429a.getCMPTEntryUrl()), str2, C8098c.this.f22388v, new C8097b.j() { // from class: com.mbridge.msdk.reward.adapter.c.5.1.1
                            @Override // com.mbridge.msdk.reward.adapter.C8097b.j
                            /* renamed from: a */
                            public final void mo27300a(String str5, String str6, String str7, String str8, String str9, C8511a.a aVar) {
                                try {
                                    C8100a.m27502a(AnonymousClass5.this.f22429a, C8098c.this.f22378l, "preload template success is tpl :" + AnonymousClass5.this.f22430b, C8098c.this.f22379m, C8098c.this.f22392z, str3, AnonymousClass5.this.f22429a.getRequestIdNotice(), System.currentTimeMillis() - C8098c.this.f22363O);
                                } catch (Exception unused2) {
                                }
                                if (C8098c.this.m27375a(C8098c.this.f22354F, AnonymousClass5.this.f22430b, AnonymousClass5.this.f22431c)) {
                                    C8098c.m27316a(C8098c.this, C8098c.this.f22379m, C8098c.this.f22365Q, C8098c.this.f22366R, C8098c.this.f22392z);
                                    if (C8098c.this.f22361M != null) {
                                        C8098c.this.f22361M.removeMessages(5);
                                    }
                                    if (C8098c.this.f22387u == null || C8098c.this.f22375i) {
                                        return;
                                    }
                                    C8098c.this.f22375i = true;
                                    C8098c.this.f22387u.mo24637a(C8098c.this.f22354F);
                                    return;
                                }
                                C8098c.m27317a(C8098c.this, str7, C8098c.this.f22365Q, C8098c.this.f22392z);
                                if (C8098c.this.f22361M != null) {
                                    C8098c.this.f22361M.removeMessages(5);
                                }
                                if (C8098c.this.f22387u == null || C8098c.this.f22376j) {
                                    return;
                                }
                                C8098c.this.f22376j = true;
                                C7592e c7592e = new C7592e(8, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                                if (C8098c.this.f22365Q != null && C8098c.this.f22365Q.size() > 0) {
                                    try {
                                        C8100a.m27501a((CampaignEx) C8098c.this.f22365Q.get(0), C8098c.this.f22378l, c7592e, C8098c.this.f22379m, C8098c.this.f22392z, str8, AnonymousClass5.this.f22429a.getRequestIdNotice());
                                    } catch (Exception unused3) {
                                    }
                                }
                                C8098c.this.f22387u.mo24638a(C8098c.this.f22365Q, c7592e.m25471d());
                            }

                            @Override // com.mbridge.msdk.reward.adapter.C8097b.j
                            /* renamed from: a */
                            public final void mo27301a(String str5, String str6, String str7, String str8, String str9, C8511a.a aVar, C7592e c7592e) {
                                C8098c.m27317a(C8098c.this, str7, C8098c.this.f22365Q, C8098c.this.f22392z);
                                try {
                                    C8100a.m27502a(AnonymousClass5.this.f22429a, C8098c.this.f22378l, "preload template failed is tpl :" + AnonymousClass5.this.f22430b + " " + c7592e.m25471d(), C8098c.this.f22379m, C8098c.this.f22392z, str3, AnonymousClass5.this.f22429a.getRequestIdNotice(), System.currentTimeMillis() - C8098c.this.f22363O);
                                } catch (Exception unused2) {
                                }
                                if (C8098c.this.f22361M != null) {
                                    C8098c.this.f22361M.removeMessages(5);
                                }
                                if (C8098c.this.f22387u == null || C8098c.this.f22376j) {
                                    return;
                                }
                                C8098c.this.f22376j = true;
                                if (C8098c.this.f22365Q != null && C8098c.this.f22365Q.size() > 0) {
                                    c7592e.m25468b("errorCode: 3303 errorMessage: tpl temp preload failed: " + c7592e.m25471d());
                                    C8100a.m27501a((CampaignEx) C8098c.this.f22365Q.get(0), C8098c.this.f22378l, c7592e, C8098c.this.f22379m, C8098c.this.f22392z, str8, AnonymousClass5.this.f22429a.getRequestIdNotice());
                                }
                                C8098c.this.f22387u.mo24638a(C8098c.this.f22365Q, c7592e.m25471d());
                            }
                        }, false);
                    }
                });
            }
        }

        @Override // com.mbridge.msdk.reward.adapter.C8097b.i
        /* renamed from: a */
        public final void mo27299a(String str, String str2, String str3, String str4, C7592e c7592e) {
            if (this.f22429a.getRsIgnoreCheckRule() != null && this.f22429a.getRsIgnoreCheckRule().size() > 0) {
                if (this.f22429a.getRsIgnoreCheckRule().contains(3)) {
                    C7712aa.m26195b("RewardMVVideoAdapter", "tpl download fail but hit ignoreCheckRule");
                    return;
                } else if (this.f22429a.getCMPTEntryUrl().equals(this.f22429a.getendcard_url()) && this.f22429a.getRsIgnoreCheckRule().contains(2)) {
                    C7712aa.m26195b("RewardMVVideoAdapter", "endcard download fail but hit ignoreCheckRule at 3203");
                    return;
                }
            }
            C8098c c8098c = C8098c.this;
            C8098c.m27317a(c8098c, str2, c8098c.f22365Q, C8098c.this.f22392z);
            C8098c.this.f22373g = false;
            if (C8098c.this.f22365Q.get(0) != null && C8098c.this.f22365Q.size() > 0) {
                try {
                    C8100a.m27502a((CampaignEx) C8098c.this.f22365Q.get(0), C8098c.this.f22378l, "resource download failed: " + c7592e.m25471d() + " is tpl: " + this.f22430b, C8098c.this.f22379m, C8098c.this.f22392z, str3, ((CampaignEx) C8098c.this.f22365Q.get(0)).getRequestIdNotice(), System.currentTimeMillis() - C8098c.this.f22363O);
                } catch (Exception unused) {
                }
            }
            if (C8098c.this.f22361M != null) {
                C8098c.this.f22361M.removeMessages(5);
            }
            if (C8098c.this.f22387u == null || C8098c.this.f22376j) {
                return;
            }
            C8098c.this.f22376j = true;
            if (C8098c.this.f22365Q != null && C8098c.this.f22365Q.size() > 0) {
                c7592e.m25468b("errorCode: 3203 errorMessage: tpl temp resource download failed");
                C8100a.m27501a((CampaignEx) C8098c.this.f22365Q.get(0), C8098c.this.f22378l, c7592e, C8098c.this.f22379m, C8098c.this.f22392z, str3, this.f22429a.getRequestIdNotice());
            }
            C8098c.this.f22387u.mo24638a(C8098c.this.f22365Q, c7592e.m25471d());
        }
    }

    /* renamed from: a */
    private void m27309a(CampaignUnit campaignUnit, String str) {
        ArrayList<CampaignEx> ads;
        int m26307l;
        if (campaignUnit == null || (ads = campaignUnit.getAds()) == null || ads.size() == 0) {
            return;
        }
        try {
            HashMap hashMap = new HashMap();
            if (!TextUtils.isEmpty(str)) {
                hashMap.put("reason", str);
            }
            CampaignEx campaignEx = ads.get(0);
            if (campaignEx != null && campaignEx.getRewardTemplateMode() != null) {
                if (!TextUtils.isEmpty(campaignEx.getMof_template_url())) {
                    m26307l = C7717af.m26307l(campaignEx.getMof_template_url());
                } else {
                    m26307l = C7717af.m26307l(campaignEx.getRewardTemplateMode().m25412e());
                }
                if (m26307l != 0) {
                    hashMap.put(MBridgeConstans.DYNAMIC_VIEW_KEY_DY_VIEW, m26307l + "");
                }
            }
            if (ads.size() > 1) {
                C7697m.m26065a().m26096b("m_campaign_filtered", this.f22369c, hashMap);
            } else {
                C7697m.m26065a().m26090a("m_campaign_filtered", this.f22369c, hashMap);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: e */
    public final void m27384e(boolean z) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList;
        if (z || (copyOnWriteArrayList = this.f22354F) == null || copyOnWriteArrayList.size() <= 0) {
            return;
        }
        C8512a.m28696a().m28707a(this.f22379m, this.f22354F);
    }

    /* renamed from: f */
    public final void m27385f(boolean z) {
        if (z) {
            List<CampaignEx> list = this.f22366R;
            if (list == null || list.size() <= 0) {
                return;
            }
            for (CampaignEx campaignEx : this.f22366R) {
                if (campaignEx != null) {
                    campaignEx.setLoadTimeoutState(0);
                    if (campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx.getRewardTemplateMode().m25412e())) {
                        C8530i.m28945a().m28953d(this.f22379m + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().m25412e(), false);
                    }
                }
            }
            C8512a.m28696a().m28709a(this.f22379m, this.f22366R, "load_timeout", 0);
            return;
        }
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f22354F;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return;
        }
        Iterator<CampaignEx> it = this.f22354F.iterator();
        while (it.hasNext()) {
            CampaignEx next = it.next();
            if (next != null) {
                next.setLoadTimeoutState(0);
                if (next.getRewardTemplateMode() != null && !TextUtils.isEmpty(next.getRewardTemplateMode().m25412e())) {
                    C8530i.m28945a().m28953d(this.f22379m + "_" + next.getRequestId() + "_" + next.getRewardTemplateMode().m25412e(), false);
                }
            }
        }
        C8512a.m28696a().m28709a(this.f22379m, this.f22354F, "load_timeout", 0);
    }

    /* renamed from: g */
    public final boolean m27386g(boolean z) {
        if (z) {
            List<CampaignEx> list = this.f22366R;
            if (list == null || list.size() <= 0) {
                return false;
            }
            for (CampaignEx campaignEx : this.f22366R) {
                if (campaignEx != null) {
                    campaignEx.setLoadTimeoutState(1);
                    if (campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx.getRewardTemplateMode().m25412e())) {
                        C8530i.m28945a().m28953d(this.f22379m + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().m25412e(), true);
                    }
                }
            }
            C8512a.m28696a().m28709a(this.f22379m, this.f22366R, "load_timeout", 1);
            return true;
        }
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f22354F;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return false;
        }
        Iterator<CampaignEx> it = this.f22354F.iterator();
        while (it.hasNext()) {
            CampaignEx next = it.next();
            if (next != null) {
                next.setLoadTimeoutState(1);
                if (next.getRewardTemplateMode() != null && !TextUtils.isEmpty(next.getRewardTemplateMode().m25412e())) {
                    C8530i.m28945a().m28953d(this.f22379m + "_" + next.getRequestId() + "_" + next.getRewardTemplateMode().m25412e(), true);
                }
            }
        }
        C8512a.m28696a().m28709a(this.f22379m, this.f22354F, "load_timeout", 1);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005d A[Catch: Exception -> 0x00ba, TryCatch #0 {Exception -> 0x00ba, blocks: (B:48:0x0002, B:50:0x0008, B:52:0x0011, B:3:0x0027, B:5:0x002d, B:6:0x003b, B:8:0x0041, B:10:0x004a, B:12:0x0050, B:13:0x0057, B:15:0x005d, B:18:0x0065, B:24:0x0083, B:26:0x0089, B:27:0x008d, B:29:0x0093, B:32:0x009b, B:37:0x00a7), top: B:47:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0093 A[Catch: Exception -> 0x00ba, TryCatch #0 {Exception -> 0x00ba, blocks: (B:48:0x0002, B:50:0x0008, B:52:0x0011, B:3:0x0027, B:5:0x002d, B:6:0x003b, B:8:0x0041, B:10:0x004a, B:12:0x0050, B:13:0x0057, B:15:0x005d, B:18:0x0065, B:24:0x0083, B:26:0x0089, B:27:0x008d, B:29:0x0093, B:32:0x009b, B:37:0x00a7), top: B:47:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x002d A[Catch: Exception -> 0x00ba, TryCatch #0 {Exception -> 0x00ba, blocks: (B:48:0x0002, B:50:0x0008, B:52:0x0011, B:3:0x0027, B:5:0x002d, B:6:0x003b, B:8:0x0041, B:10:0x004a, B:12:0x0050, B:13:0x0057, B:15:0x005d, B:18:0x0065, B:24:0x0083, B:26:0x0089, B:27:0x008d, B:29:0x0093, B:32:0x009b, B:37:0x00a7), top: B:47:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0041 A[Catch: Exception -> 0x00ba, TryCatch #0 {Exception -> 0x00ba, blocks: (B:48:0x0002, B:50:0x0008, B:52:0x0011, B:3:0x0027, B:5:0x002d, B:6:0x003b, B:8:0x0041, B:10:0x004a, B:12:0x0050, B:13:0x0057, B:15:0x005d, B:18:0x0065, B:24:0x0083, B:26:0x0089, B:27:0x008d, B:29:0x0093, B:32:0x009b, B:37:0x00a7), top: B:47:0x0002 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m27322a(java.lang.String r11, java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r12, java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r13) {
        /*
            r10 = this;
            if (r12 == 0) goto L22
            int r0 = r12.size()     // Catch: java.lang.Exception -> Lba
            if (r0 <= 0) goto L22
            r0 = 0
            java.lang.Object r0 = r12.get(r0)     // Catch: java.lang.Exception -> Lba
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = (com.mbridge.msdk.foundation.entity.CampaignEx) r0     // Catch: java.lang.Exception -> Lba
            if (r0 == 0) goto L22
            java.lang.String r1 = r0.getRequestId()     // Catch: java.lang.Exception -> Lba
            int r2 = r0.getVcn()     // Catch: java.lang.Exception -> Lba
            java.lang.String r3 = r0.getBidToken()     // Catch: java.lang.Exception -> Lba
            java.lang.String r0 = r0.getLocalRequestId()     // Catch: java.lang.Exception -> Lba
            goto L27
        L22:
            java.lang.String r1 = ""
            r2 = 1
            r0 = r1
            r3 = r0
        L27:
            com.mbridge.msdk.videocommon.a.a r4 = com.mbridge.msdk.videocommon.p420a.C8512a.m28696a()     // Catch: java.lang.Exception -> Lba
            if (r4 == 0) goto L3b
            com.mbridge.msdk.videocommon.a.a r4 = com.mbridge.msdk.videocommon.p420a.C8512a.m28696a()     // Catch: java.lang.Exception -> Lba
            r4.m28714b(r11, r0)     // Catch: java.lang.Exception -> Lba
            com.mbridge.msdk.videocommon.a.a r0 = com.mbridge.msdk.videocommon.p420a.C8512a.m28696a()     // Catch: java.lang.Exception -> Lba
            r0.m28712b(r11)     // Catch: java.lang.Exception -> Lba
        L3b:
            com.mbridge.msdk.videocommon.a.a r0 = com.mbridge.msdk.videocommon.p420a.C8512a.m28696a()     // Catch: java.lang.Exception -> Lba
            if (r0 == 0) goto L48
            com.mbridge.msdk.videocommon.a.a r0 = com.mbridge.msdk.videocommon.p420a.C8512a.m28696a()     // Catch: java.lang.Exception -> Lba
            r0.m28713b(r11, r2)     // Catch: java.lang.Exception -> Lba
        L48:
            if (r12 == 0) goto L81
            int r0 = r12.size()     // Catch: java.lang.Exception -> Lba
            if (r0 <= 0) goto L81
            com.mbridge.msdk.reward.p384b.C8099a.m27401a(r1, r3)     // Catch: java.lang.Exception -> Lba
            java.util.Iterator r12 = r12.iterator()     // Catch: java.lang.Exception -> Lba
        L57:
            boolean r0 = r12.hasNext()     // Catch: java.lang.Exception -> Lba
            if (r0 == 0) goto L81
            java.lang.Object r0 = r12.next()     // Catch: java.lang.Exception -> Lba
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = (com.mbridge.msdk.foundation.entity.CampaignEx) r0     // Catch: java.lang.Exception -> Lba
            if (r0 == 0) goto L57
            java.lang.String r1 = r0.getCampaignUnitId()     // Catch: java.lang.Exception -> Lba
            java.lang.String r2 = r0.getRequestId()     // Catch: java.lang.Exception -> Lba
            java.lang.String r3 = r0.getId()     // Catch: java.lang.Exception -> Lba
            long r4 = r0.getPlct()     // Catch: java.lang.Exception -> Lba
            long r6 = r0.getPlctb()     // Catch: java.lang.Exception -> Lba
            long r8 = r0.getTimestamp()     // Catch: java.lang.Exception -> Lba
            com.mbridge.msdk.foundation.same.p339a.C7608d.m25663a(r1, r2, r3, r4, r6, r8)     // Catch: java.lang.Exception -> Lba
            goto L57
        L81:
            if (r13 == 0) goto La7
            int r12 = r13.size()     // Catch: java.lang.Exception -> Lba
            if (r12 <= 0) goto La7
            java.util.Iterator r12 = r13.iterator()     // Catch: java.lang.Exception -> Lba
        L8d:
            boolean r13 = r12.hasNext()     // Catch: java.lang.Exception -> Lba
            if (r13 == 0) goto La7
            java.lang.Object r13 = r12.next()     // Catch: java.lang.Exception -> Lba
            com.mbridge.msdk.foundation.entity.CampaignEx r13 = (com.mbridge.msdk.foundation.entity.CampaignEx) r13     // Catch: java.lang.Exception -> Lba
            if (r13 == 0) goto L8d
            java.lang.String r0 = r13.getCampaignUnitId()     // Catch: java.lang.Exception -> Lba
            java.lang.String r13 = r13.getRequestId()     // Catch: java.lang.Exception -> Lba
            com.mbridge.msdk.foundation.same.p339a.C7608d.m25665b(r0, r13)     // Catch: java.lang.Exception -> Lba
            goto L8d
        La7:
            com.mbridge.msdk.foundation.same.p339a.C7608d.m25664b(r11)     // Catch: java.lang.Exception -> Lba
            com.mbridge.msdk.foundation.controller.b r11 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()     // Catch: java.lang.Exception -> Lba
            android.content.Context r11 = r11.m25238g()     // Catch: java.lang.Exception -> Lba
            com.mbridge.msdk.foundation.db.b r11 = com.mbridge.msdk.foundation.p337db.C7540b.m25269a(r11)     // Catch: java.lang.Exception -> Lba
            r11.m25270a()     // Catch: java.lang.Exception -> Lba
            goto Lc2
        Lba:
            r11 = move-exception
            boolean r12 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r12 == 0) goto Lc2
            r11.printStackTrace()
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.C8098c.m27322a(java.lang.String, java.util.List, java.util.List):void");
    }

    /* renamed from: b */
    private void m27326b(CampaignEx campaignEx) {
        try {
            C8512a m28696a = C8512a.m28696a();
            if (m28696a != null) {
                m28696a.m28703a(campaignEx);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("RewardMVVideoAdapter", th.getMessage(), th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x0188, code lost:
    
        if (com.mbridge.msdk.foundation.tools.C7722ak.m26317a(r4.getVideoUrlEncode()) != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x01c4, code lost:
    
        if (r1 != null) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01d0, code lost:
    
        if (r1 == null) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01c6, code lost:
    
        r1.close();
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> m27306a(com.mbridge.msdk.foundation.entity.CampaignUnit r12) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.C8098c.m27306a(com.mbridge.msdk.foundation.entity.CampaignUnit):java.util.concurrent.CopyOnWriteArrayList");
    }

    /* renamed from: a */
    private void m27310a(final CampaignUnit campaignUnit, List<CampaignEx> list) {
        C7630b.m25751a().execute(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.c.6
            @Override // java.lang.Runnable
            public final void run() {
                C7549k.m25353a(C7546h.m25341a(C8098c.this.f22378l)).m25358b();
                CampaignUnit campaignUnit2 = campaignUnit;
                if (campaignUnit2 == null || campaignUnit2.getAds() == null || campaignUnit.getAds().size() <= 0) {
                    return;
                }
                C8098c.m27318a(C8098c.this, campaignUnit.getAds());
            }
        });
    }

    /* renamed from: b */
    private void m27329b(List<CampaignEx> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    this.f22381o += list.size();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        C8521c c8521c = this.f22388v;
        if (c8521c == null || this.f22381o > c8521c.m28832v()) {
            this.f22381o = 0;
        }
        if (C7722ak.m26318b(this.f22379m)) {
            C8099a.m27400a(this.f22379m, this.f22381o);
        }
    }

    /* renamed from: i */
    private int m27341i() {
        try {
            int m27392a = C7722ak.m26318b(this.f22379m) ? C8099a.m27392a(this.f22379m) : 0;
            C8521c c8521c = this.f22388v;
            if (c8521c == null) {
                return 0;
            }
            if (m27392a > c8521c.m28832v()) {
                return 0;
            }
            return m27392a;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m27344j() {
        try {
            if (C7722ak.m26318b(this.f22379m)) {
                C8099a.m27400a(this.f22379m, 0);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: k */
    private String m27346k() {
        try {
            return C7722ak.m26318b(C8099a.f22488f) ? C8099a.f22488f : "";
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    /* renamed from: b */
    private void m27327b(String str) {
        if (C7722ak.m26318b(str)) {
            C8099a.f22488f = str;
        }
    }

    /* renamed from: l */
    private void m27347l() {
        try {
            if (C7608d.f20509a == null || C7608d.f20509a.size() <= 0) {
                return;
            }
            C7608d.f20509a.clear();
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: m */
    private void m27349m() {
        try {
            C7548j.m25349a(C7546h.m25341a(this.f22378l)).m25352a(this.f22379m);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    private boolean m27332c(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return false;
        }
        try {
            return campaignEx.getPlayable_ads_without_video() == 2;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public final void m27370a(List<CampaignEx> list) {
        this.f22366R = list;
    }

    /* renamed from: e */
    public final CopyOnWriteArrayList<CampaignEx> m27383e() {
        return this.f22354F;
    }

    /* renamed from: a */
    public final void m27363a(int i2, int i3, int i4) {
        this.f22350B = i2;
        this.f22351C = i3;
        this.f22352D = i4;
    }

    /* renamed from: a */
    public final void m27371a(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return;
        }
        String str = map.get("bid_token");
        if (this.f22388v != null && TextUtils.isEmpty(str)) {
            int m28791b = this.f22388v.m28791b() * 1000;
            List<CampaignEx> list = this.f22366R;
            if (list != null && list.size() > 0) {
                if (System.currentTimeMillis() - this.f22366R.get(0).getTimestamp() < m28791b) {
                    m27320a("hit ltorwc", 0);
                    return;
                }
            }
        }
        m27323a(str, this.f22355G, map);
    }

    /* compiled from: RewardMVVideoAdapter.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.c$e */
    public class e implements Runnable {

        /* renamed from: b */
        private String f22471b;

        /* renamed from: c */
        private Map<String, String> f22472c;

        public e(String str, Map<String, String> map) {
            this.f22471b = str;
            this.f22472c = map;
            map.put("bid_token", str);
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                C8098c c8098c = C8098c.this;
                c8098c.f22385s = C7717af.m26269b(c8098c.f22378l, C8098c.this.f22379m);
                if (C8098c.this.f22360L) {
                    return;
                }
                if (C8098c.this.f22358J != null && C8098c.this.f22361M != null) {
                    C8098c.this.f22361M.removeCallbacks(C8098c.this.f22358J);
                }
                C8098c.this.f22359K = true;
                if (C8098c.this.f22361M != null) {
                    Message obtainMessage = C8098c.this.f22361M.obtainMessage();
                    obtainMessage.obj = this.f22472c;
                    obtainMessage.what = 1;
                    C8098c.this.f22361M.sendMessage(obtainMessage);
                }
                if (TextUtils.isEmpty(C8098c.this.f22385s)) {
                    return;
                }
                C7712aa.m26198d("RewardMVVideoAdapter", "excludeId : " + C8098c.this.f22385s);
            } catch (Exception e2) {
                C7712aa.m26198d("RewardMVVideoAdapter", e2.getMessage());
            }
        }
    }

    /* compiled from: RewardMVVideoAdapter.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.c$d */
    public class d implements Runnable {

        /* renamed from: b */
        private String f22468b;

        /* renamed from: c */
        private Map<String, String> f22469c;

        public d(String str, Map<String, String> map) {
            this.f22468b = str;
            this.f22469c = map;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (C8098c.this.f22359K) {
                    return;
                }
                C8098c.this.f22360L = true;
                if (C8098c.this.f22361M != null) {
                    Message obtainMessage = C8098c.this.f22361M.obtainMessage();
                    obtainMessage.obj = this.f22468b;
                    obtainMessage.what = 2;
                    C8098c.this.f22361M.sendMessage(obtainMessage);
                }
            } catch (Exception e2) {
                C7712aa.m26198d("RewardMVVideoAdapter", e2.getMessage());
            }
        }
    }

    /* renamed from: b */
    private void m27328b(String str, boolean z, Map<String, String> map) {
        C7630b.m25757g().execute(new e(str, map));
        if (this.f22361M != null) {
            d dVar = new d(str, map);
            this.f22358J = dVar;
            this.f22361M.postDelayed(dVar, 90000L);
            return;
        }
        m27323a(str, z, map);
    }

    /* renamed from: a */
    static /* synthetic */ void m27316a(C8098c c8098c, String str, List list, List list2, boolean z) {
        C7544f.m25294a(C7546h.m25341a(C7535b.m25216d().m25238g())).m25314a(str, (List<CampaignEx>) list, (List<CampaignEx>) list2, z);
        if (list2 != null && list2.size() > 0) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                CampaignEx campaignEx = (CampaignEx) it.next();
                if (campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx.getRewardTemplateMode().m25412e())) {
                    C8511a.m28686b(str + "_" + campaignEx.getId() + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().m25412e());
                    C8511a.m28684b(campaignEx.getAdType(), campaignEx);
                }
            }
        }
        if (z) {
            c8098c.m27322a(str, (List<CampaignEx>) list, (List<CampaignEx>) list2);
        }
        if (list == null || list.size() <= 0) {
            return;
        }
        try {
            CampaignEx campaignEx2 = (CampaignEx) list.get(0);
            new C8093a(str, c8098c.f22391y).m27257a(campaignEx2.getLocalRequestId(), campaignEx2.getRequestId(), 1, campaignEx2.getEcppv());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m27317a(C8098c c8098c, String str, List list, boolean z) {
        if (TextUtils.isEmpty(str) || list == null || list.size() <= 0) {
            return;
        }
        C7544f.m25294a(C7546h.m25341a(C7535b.m25216d().m25238g())).m25315a(str, (List<CampaignEx>) list, z);
    }

    /* renamed from: a */
    static /* synthetic */ void m27313a(C8098c c8098c, WindVaneWebView windVaneWebView, String str, CampaignEx campaignEx, List list, String str2, String str3, C8521c c8521c, String str4) {
        C8404j c8404j;
        try {
            C8511a.a aVar = new C8511a.a();
            WindVaneWebView windVaneWebView2 = new WindVaneWebView(C7535b.m25216d().m25238g());
            aVar.m28691a(windVaneWebView2);
            if (list != null && list.size() > 0) {
                c8404j = new C8404j(null, campaignEx, list);
            } else {
                c8404j = new C8404j(null, campaignEx);
            }
            C8404j c8404j2 = c8404j;
            c8404j2.mo28508a(c8098c.f22390x);
            c8404j2.mo28513a(str3);
            c8404j2.mo28512a(c8521c);
            c8404j2.m28567d(c8098c.f22355G);
            c cVar = c8098c.new c(windVaneWebView, str3, campaignEx, list, str2, str3, c8521c, c8098c.f22390x, c8098c);
            windVaneWebView2.setWebViewListener(new f(windVaneWebView, str, str3, aVar, campaignEx, c8098c, cVar, c8098c.f22361M));
            windVaneWebView2.setObject(c8404j2);
            windVaneWebView2.loadUrl(str2);
            c8098c.f22361M.postDelayed(cVar, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        } catch (Throwable th) {
            C7712aa.m26192a("RewardMVVideoAdapter", th.getMessage());
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m27314a(C8098c c8098c, String str, CampaignEx campaignEx, String str2, String str3, C8521c c8521c) {
        C8404j c8404j;
        try {
            C8511a.a aVar = new C8511a.a();
            WindVaneWebView windVaneWebView = new WindVaneWebView(C7535b.m25216d().m25238g());
            aVar.m28691a(windVaneWebView);
            String m27944b = C8221c.m27912a().m27944b();
            aVar.m28692a(m27944b);
            CampaignUnit campaignUnit = c8098c.f22353E;
            if (campaignUnit != null && campaignUnit.getAds() != null && c8098c.f22353E.getAds().size() > 0) {
                c8404j = new C8404j(null, campaignEx, c8098c.f22353E.getAds());
            } else {
                c8404j = new C8404j(null, campaignEx);
            }
            C8404j c8404j2 = c8404j;
            c8404j2.mo28508a(c8098c.f22390x);
            c8404j2.mo28513a(str3);
            c8404j2.m28564c(m27944b);
            c8404j2.mo28512a(c8521c);
            c8404j2.m28567d(c8098c.f22355G);
            b bVar = c8098c.new b(str3, campaignEx, str2, str3, c8521c, c8098c.f22390x, c8098c);
            windVaneWebView.setWebViewListener(new a(str, str3, aVar, campaignEx, c8098c, bVar, c8098c.f22361M));
            windVaneWebView.setObject(c8404j2);
            windVaneWebView.loadUrl(str2);
            c8098c.f22361M.postDelayed(bVar, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        } catch (Throwable th) {
            C7712aa.m26192a("RewardMVVideoAdapter", th.getMessage());
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m27315a(C8098c c8098c, String str, String str2) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList;
        try {
            if (c8098c.f22389w != null && !TextUtils.isEmpty(str2)) {
                Iterator<CampaignEx> it = c8098c.f22389w.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    CampaignEx next = it.next();
                    if (next != null) {
                        String videoUrlEncode = next.getVideoUrlEncode();
                        if (!TextUtils.isEmpty(videoUrlEncode) && str2.equals(videoUrlEncode)) {
                            c8098c.f22389w.remove(next);
                            c8098c.m27326b(next);
                            break;
                        }
                        String str3 = next.getendcard_url();
                        if (!TextUtils.isEmpty(str3) && str2.equals(str3)) {
                            c8098c.f22389w.remove(next);
                            c8098c.m27326b(next);
                            break;
                        }
                        CampaignEx.C7587c rewardTemplateMode = next.getRewardTemplateMode();
                        if (rewardTemplateMode != null) {
                            List<CampaignEx.C7587c.a> m25413f = rewardTemplateMode.m25413f();
                            if (m25413f != null) {
                                Iterator<CampaignEx.C7587c.a> it2 = m25413f.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    CampaignEx.C7587c.a next2 = it2.next();
                                    if (next2 != null && next2.f20325b != null && next2.f20325b.contains(str2)) {
                                        c8098c.f22389w.remove(next);
                                        c8098c.m27326b(next);
                                        break;
                                    }
                                }
                            }
                            String m25412e = rewardTemplateMode.m25412e();
                            if (!TextUtils.isEmpty(m25412e) && str2.equals(m25412e)) {
                                c8098c.f22389w.remove(next);
                                c8098c.m27326b(next);
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                if (c8098c.f22387u == null || (copyOnWriteArrayList = c8098c.f22389w) == null || copyOnWriteArrayList.size() != 0) {
                    return;
                }
                Handler handler = c8098c.f22361M;
                if (handler != null) {
                    handler.removeMessages(5);
                }
                c8098c.m27320a(str, 1);
                c8098c.f22387u.mo24638a(c8098c.f22389w, str);
                return;
            }
            if (c8098c.f22387u != null) {
                Handler handler2 = c8098c.f22361M;
                if (handler2 != null) {
                    handler2.removeMessages(5);
                }
                c8098c.m27320a(str, 1);
                c8098c.f22387u.mo24638a(c8098c.f22389w, str);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("RewardMVVideoAdapter", th.getMessage(), th);
            try {
                if (c8098c.f22387u != null) {
                    Handler handler3 = c8098c.f22361M;
                    if (handler3 != null) {
                        handler3.removeMessages(5);
                    }
                    c8098c.m27320a(str, 1);
                }
            } catch (Throwable th2) {
                C7712aa.m26196b("RewardMVVideoAdapter", th2.getMessage(), th2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0078 A[Catch: Exception -> 0x008c, TryCatch #0 {Exception -> 0x008c, blocks: (B:34:0x0004, B:4:0x0017, B:7:0x003f, B:9:0x0044, B:11:0x004a, B:25:0x0066, B:26:0x0069, B:27:0x0072, B:29:0x0078, B:30:0x007d, B:32:0x006d), top: B:33:0x0004 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ void m27319a(com.mbridge.msdk.reward.adapter.C8098c r6, java.util.Map r7, com.mbridge.msdk.foundation.entity.CampaignUnit r8, boolean r9, int r10, int r11, java.lang.String r12) {
        /*
            java.lang.String r0 = ""
            if (r7 == 0) goto L15
            java.lang.String r1 = "local_rid"
            java.lang.Object r1 = r7.get(r1)     // Catch: java.lang.Exception -> L8c
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L8c
            java.lang.String r2 = "isDev"
            java.lang.Object r7 = r7.get(r2)     // Catch: java.lang.Exception -> L8c
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L8c
            goto L17
        L15:
            r7 = r0
            r1 = r7
        L17:
            java.util.HashMap r2 = new java.util.HashMap     // Catch: java.lang.Exception -> L8c
            r2.<init>()     // Catch: java.lang.Exception -> L8c
            java.lang.String r3 = "timeout"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L8c
            r4.<init>()     // Catch: java.lang.Exception -> L8c
            int r5 = r6.f22383q     // Catch: java.lang.Exception -> L8c
            r4.append(r5)     // Catch: java.lang.Exception -> L8c
            r4.append(r0)     // Catch: java.lang.Exception -> L8c
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L8c
            r2.put(r3, r0)     // Catch: java.lang.Exception -> L8c
            java.lang.String r0 = "auto_load"
            r2.put(r0, r7)     // Catch: java.lang.Exception -> L8c
            java.lang.String r7 = "2000126"
            java.lang.String r0 = "1"
            java.lang.String r3 = "result"
            if (r9 == 0) goto L59
            r2.put(r3, r0)     // Catch: java.lang.Exception -> L8c
            if (r8 == 0) goto L94
            java.util.ArrayList r6 = r8.getAds()     // Catch: java.lang.Exception -> L8c
            if (r6 == 0) goto L94
            r8.setLocalRequestId(r1)     // Catch: java.lang.Exception -> L8c
            com.mbridge.msdk.foundation.same.report.m r6 = com.mbridge.msdk.foundation.same.report.C7697m.m26065a()     // Catch: java.lang.Exception -> L8c
            java.util.ArrayList r8 = r8.getAds()     // Catch: java.lang.Exception -> L8c
            r6.m26091a(r7, r8, r2)     // Catch: java.lang.Exception -> L8c
            goto L94
        L59:
            r8 = 1
            if (r11 == r8) goto L5f
            r8 = 2
            if (r11 != r8) goto L94
        L5f:
            r8 = 3
            if (r10 == r8) goto L6d
            r8 = 14
            if (r10 == r8) goto L6d
            switch(r10) {
                case 9: goto L6d;
                case 10: goto L6d;
                case 11: goto L6d;
                case 12: goto L6d;
                default: goto L69;
            }     // Catch: java.lang.Exception -> L8c
        L69:
            r2.put(r3, r0)     // Catch: java.lang.Exception -> L8c
            goto L72
        L6d:
            java.lang.String r8 = "2"
            r2.put(r3, r8)     // Catch: java.lang.Exception -> L8c
        L72:
            boolean r8 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L8c
            if (r8 == 0) goto L7d
            java.lang.String r8 = "unit_id"
            r2.put(r8, r12)     // Catch: java.lang.Exception -> L8c
        L7d:
            java.lang.String r8 = "bid_tk"
            java.lang.String r6 = r6.f22357I     // Catch: java.lang.Exception -> L8c
            r2.put(r8, r6)     // Catch: java.lang.Exception -> L8c
            com.mbridge.msdk.foundation.same.report.m r6 = com.mbridge.msdk.foundation.same.report.C7697m.m26065a()     // Catch: java.lang.Exception -> L8c
            r6.m26090a(r7, r1, r2)     // Catch: java.lang.Exception -> L8c
            goto L94
        L8c:
            r6 = move-exception
            boolean r7 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r7 == 0) goto L94
            r6.printStackTrace()
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.C8098c.m27319a(com.mbridge.msdk.reward.adapter.c, java.util.Map, com.mbridge.msdk.foundation.entity.CampaignUnit, boolean, int, int, java.lang.String):void");
    }

    /* renamed from: a */
    static /* synthetic */ void m27312a(C8098c c8098c, CampaignUnit campaignUnit) {
        c8098c.f22353E = campaignUnit;
        CopyOnWriteArrayList<CampaignEx> m27306a = c8098c.m27306a(campaignUnit);
        new C8093a(c8098c.f22379m, c8098c.f22391y).m27259a(m27306a, c8098c.f22357I, c8098c, c8098c.f22379m);
        c8098c.m27372a(m27306a, true);
    }

    /* renamed from: a */
    static /* synthetic */ void m27318a(C8098c c8098c, List list) {
        if (c8098c.f22378l == null || list == null || list.size() == 0) {
            return;
        }
        C7549k m25353a = C7549k.m25353a(C7546h.m25341a(c8098c.f22378l));
        for (int i2 = 0; i2 < list.size(); i2++) {
            CampaignEx campaignEx = (CampaignEx) list.get(i2);
            if (campaignEx != null && m25353a != null && !m25353a.m25356a(campaignEx.getId())) {
                C7594g c7594g = new C7594g();
                c7594g.m25485a(campaignEx.getId());
                c7594g.m25483a(campaignEx.getFca());
                c7594g.m25487b(campaignEx.getFcb());
                c7594g.m25491d(0);
                c7594g.m25489c(0);
                c7594g.m25484a(System.currentTimeMillis());
                m25353a.m25355a(c7594g);
            }
        }
    }
}
