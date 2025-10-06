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
import com.mbridge.msdk.foundation.db.k;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.ak;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.g;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.reward.adapter.b;
import com.mbridge.msdk.reward.player.MBRewardVideoActivity;
import com.mbridge.msdk.video.bt.module.b.h;
import com.mbridge.msdk.video.signal.a.j;
import com.mbridge.msdk.videocommon.a;
import com.mbridge.msdk.videocommon.download.i;
import com.mbridge.msdk.videocommon.download.l;
import com.mbridge.msdk.videocommon.download.n;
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
/* loaded from: classes3.dex */
public final class c {
    private int B;
    private int C;
    private int D;
    private CampaignUnit E;
    private CopyOnWriteArrayList<CampaignEx> F;
    private String I;
    private d J;
    private List<CampaignEx> Q;
    private List<CampaignEx> R;

    /* renamed from: l, reason: collision with root package name */
    private Context f15280l;

    /* renamed from: m, reason: collision with root package name */
    private String f15281m;

    /* renamed from: n, reason: collision with root package name */
    private String f15282n;

    /* renamed from: o, reason: collision with root package name */
    private int f15283o;

    /* renamed from: p, reason: collision with root package name */
    private int f15284p;

    /* renamed from: q, reason: collision with root package name */
    private int f15285q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f15286r;

    /* renamed from: s, reason: collision with root package name */
    private String f15287s;
    private h t;
    private volatile com.mbridge.msdk.reward.adapter.a u;
    private com.mbridge.msdk.videocommon.d.c v;
    private boolean y;
    private boolean z;
    private CopyOnWriteArrayList<CampaignEx> w = new CopyOnWriteArrayList<>();
    private int x = 2;
    private String A = "";
    private boolean G = false;
    private long H = 0;
    private boolean K = false;
    private boolean L = false;

    /* renamed from: a, reason: collision with root package name */
    public String f15269a = "";

    /* renamed from: b, reason: collision with root package name */
    public String f15270b = "";

    /* renamed from: c, reason: collision with root package name */
    public String f15271c = "";

    /* renamed from: d, reason: collision with root package name */
    public Object f15272d = new Object();
    private Handler M = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.reward.adapter.c.1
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
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.c.AnonymousClass1.handleMessage(android.os.Message):void");
        }
    };

    /* renamed from: e, reason: collision with root package name */
    boolean f15273e = false;
    private boolean N = false;
    private long O = 0;

    /* renamed from: f, reason: collision with root package name */
    volatile boolean f15274f = false;

    /* renamed from: g, reason: collision with root package name */
    volatile boolean f15275g = false;

    /* renamed from: h, reason: collision with root package name */
    volatile boolean f15276h = false;

    /* renamed from: i, reason: collision with root package name */
    volatile boolean f15277i = false;

    /* renamed from: j, reason: collision with root package name */
    volatile boolean f15278j = false;

    /* renamed from: k, reason: collision with root package name */
    public volatile boolean f15279k = false;
    private String P = "";

    public final String a(boolean z) {
        CopyOnWriteArrayList<CampaignEx> a2;
        CampaignEx campaignEx;
        if (z) {
            if (TextUtils.isEmpty(this.f15270b) && (a2 = com.mbridge.msdk.videocommon.download.c.getInstance().a(this.f15281m)) != null && a2.size() > 0 && (campaignEx = a2.get(0)) != null) {
                this.f15270b = campaignEx.getRequestId();
            }
            return this.f15270b;
        }
        return this.f15269a;
    }

    public final String a() {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.F;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            return com.mbridge.msdk.foundation.same.b.a(this.F);
        }
        return com.mbridge.msdk.foundation.same.b.a(this.R);
    }

    public final void b(boolean z) {
        this.y = z;
    }

    public final void c(boolean z) {
        this.z = z;
    }

    public final void a(String str) {
        this.A = str;
    }

    public final void a(int i2) {
        this.x = i2;
    }

    public final String b() {
        return this.f15281m;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x008d, code lost:
    
        if (r0.e() == com.mbridge.msdk.foundation.b.c.f13303e) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(com.mbridge.msdk.foundation.entity.CampaignEx r19, boolean r20, com.mbridge.msdk.foundation.entity.e r21, int r22) {
        /*
            r18 = this;
            r7 = r18
            r8 = r21
            com.mbridge.msdk.foundation.b.c r0 = new com.mbridge.msdk.foundation.b.c
            r0.<init>()
            com.mbridge.msdk.reward.a.a r1 = new com.mbridge.msdk.reward.a.a
            java.lang.String r2 = r7.f15281m
            boolean r3 = r7.y
            r1.<init>(r2, r3)
            java.lang.String r2 = r7.I
            boolean r2 = r1.a(r2)
            r9 = 0
            if (r2 == 0) goto L1c
            return r9
        L1c:
            boolean r2 = r7.f15279k
            r10 = 1
            if (r2 != 0) goto L92
            r7.f15279k = r10
            com.mbridge.msdk.reward.a.a r11 = new com.mbridge.msdk.reward.a.a
            java.lang.String r0 = r7.f15281m
            boolean r1 = r7.y
            r11.<init>(r0, r1)
            java.lang.String r1 = r7.I
            java.lang.String r2 = r7.f15271c
            r0 = r11
            r3 = r19
            r4 = r21
            r5 = r22
            r6 = r18
            com.mbridge.msdk.foundation.b.c r0 = r0.a(r1, r2, r3, r4, r5, r6)
            if (r0 == 0) goto L90
            int r1 = r0.e()
            int r2 = com.mbridge.msdk.foundation.b.c.f13300b
            if (r1 <= r2) goto L90
            java.util.concurrent.CopyOnWriteArrayList r1 = r0.g()
            if (r1 == 0) goto L62
            java.util.concurrent.CopyOnWriteArrayList r1 = r0.g()
            int r1 = r1.size()
            if (r1 <= 0) goto L62
            java.util.concurrent.CopyOnWriteArrayList r1 = r0.g()
            r2 = r20
            r7.a(r1, r2)
        L60:
            r14 = r0
            goto L9e
        L62:
            int r1 = r0.e()
            int r2 = com.mbridge.msdk.foundation.b.c.f13302d
            if (r1 != r2) goto L87
            if (r8 == 0) goto L90
            int r1 = r21.c()
            r8.a(r1)
            java.lang.String r1 = r21.d()
            r8.a(r1)
            r1 = 21
            r8.b(r1)
            java.lang.String r1 = r0.f()
            r8.b(r1)
            goto L90
        L87:
            int r1 = r0.e()
            int r2 = com.mbridge.msdk.foundation.b.c.f13303e
            if (r1 != r2) goto L90
            goto L60
        L90:
            r14 = r0
            goto L9f
        L92:
            java.lang.String r2 = "isCandidate:false"
            r0.e(r2)
            int r2 = com.mbridge.msdk.foundation.b.c.f13302d
            r0.a(r2)
            r14 = r0
            r11 = r1
        L9e:
            r9 = 1
        L9f:
            java.lang.String r12 = r7.f15271c
            java.lang.String r13 = r7.I
            r15 = 0
            r16 = 0
            r17 = 3
            r11.a(r12, r13, r14, r15, r16, r17)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.c.a(com.mbridge.msdk.foundation.entity.CampaignEx, boolean, com.mbridge.msdk.foundation.entity.e, int):boolean");
    }

    /* compiled from: RewardMVVideoAdapter.java */
    private class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private String f15345b;

        /* renamed from: c, reason: collision with root package name */
        private CampaignEx f15346c;

        /* renamed from: d, reason: collision with root package name */
        private String f15347d;

        /* renamed from: e, reason: collision with root package name */
        private String f15348e;

        /* renamed from: f, reason: collision with root package name */
        private com.mbridge.msdk.videocommon.d.c f15349f;

        /* renamed from: g, reason: collision with root package name */
        private int f15350g;

        /* renamed from: h, reason: collision with root package name */
        private c f15351h;

        public b(String str, CampaignEx campaignEx, String str2, String str3, com.mbridge.msdk.videocommon.d.c cVar, int i2, c cVar2) {
            this.f15345b = str;
            this.f15346c = campaignEx;
            this.f15347d = str2;
            this.f15348e = str3;
            this.f15349f = cVar;
            this.f15350g = i2;
            this.f15351h = cVar2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            j jVar;
            try {
                a.C0306a c0306a = new a.C0306a();
                WindVaneWebView windVaneWebView = new WindVaneWebView(com.mbridge.msdk.foundation.controller.b.d().g());
                c0306a.a(windVaneWebView);
                String b2 = com.mbridge.msdk.video.bt.a.c.a().b();
                c0306a.a(b2);
                if (c.this.E.getAds() != null && c.this.E.getAds().size() > 0) {
                    jVar = new j(null, this.f15346c, c.this.E.getAds());
                } else {
                    jVar = new j(null, this.f15346c);
                }
                j jVar2 = jVar;
                jVar2.a(this.f15350g);
                jVar2.a(this.f15348e);
                jVar2.c(b2);
                jVar2.a(this.f15349f);
                jVar2.d(c.this.G);
                windVaneWebView.setWebViewListener(new a(this.f15347d, this.f15345b, c0306a, this.f15346c, this.f15351h, null, null));
                windVaneWebView.setObject(jVar2);
                windVaneWebView.loadUrl(this.f15347d);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            } catch (Throwable th) {
                aa.a("RewardMVVideoAdapter", th.getMessage());
            }
        }
    }

    /* compiled from: RewardMVVideoAdapter.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.c$c, reason: collision with other inner class name */
    private class RunnableC0287c implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private WindVaneWebView f15353b;

        /* renamed from: c, reason: collision with root package name */
        private String f15354c;

        /* renamed from: d, reason: collision with root package name */
        private CampaignEx f15355d;

        /* renamed from: e, reason: collision with root package name */
        private List<CampaignEx> f15356e;

        /* renamed from: f, reason: collision with root package name */
        private String f15357f;

        /* renamed from: g, reason: collision with root package name */
        private String f15358g;

        /* renamed from: h, reason: collision with root package name */
        private com.mbridge.msdk.videocommon.d.c f15359h;

        /* renamed from: i, reason: collision with root package name */
        private int f15360i;

        /* renamed from: j, reason: collision with root package name */
        private c f15361j;

        public RunnableC0287c(WindVaneWebView windVaneWebView, String str, CampaignEx campaignEx, List<CampaignEx> list, String str2, String str3, com.mbridge.msdk.videocommon.d.c cVar, int i2, c cVar2) {
            this.f15353b = windVaneWebView;
            this.f15354c = str;
            this.f15355d = campaignEx;
            this.f15356e = list;
            this.f15357f = str2;
            this.f15358g = str3;
            this.f15359h = cVar;
            this.f15360i = i2;
            this.f15361j = cVar2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            j jVar;
            try {
                a.C0306a c0306a = new a.C0306a();
                WindVaneWebView windVaneWebView = new WindVaneWebView(com.mbridge.msdk.foundation.controller.b.d().g());
                c0306a.a(windVaneWebView);
                List<CampaignEx> list = this.f15356e;
                if (list != null && list.size() > 0) {
                    jVar = new j(null, this.f15355d, this.f15356e);
                } else {
                    jVar = new j(null, this.f15355d);
                }
                j jVar2 = jVar;
                jVar2.a(this.f15360i);
                jVar2.a(this.f15358g);
                jVar2.a(this.f15359h);
                jVar2.d(c.this.G);
                windVaneWebView.setWebViewListener(new f(this.f15353b, this.f15357f, this.f15354c, c0306a, this.f15355d, this.f15361j, null, null));
                windVaneWebView.setObject(jVar2);
                windVaneWebView.loadUrl(this.f15357f);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            } catch (Throwable th) {
                aa.a("RewardMVVideoAdapter", th.getMessage());
            }
        }
    }

    /* compiled from: RewardMVVideoAdapter.java */
    private static class a extends com.mbridge.msdk.mbsignalcommon.b.a {

        /* renamed from: a, reason: collision with root package name */
        private c f15335a;

        /* renamed from: b, reason: collision with root package name */
        private String f15336b;

        /* renamed from: c, reason: collision with root package name */
        private String f15337c;

        /* renamed from: d, reason: collision with root package name */
        private a.C0306a f15338d;

        /* renamed from: e, reason: collision with root package name */
        private CampaignEx f15339e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f15340f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f15341g;

        /* renamed from: h, reason: collision with root package name */
        private b f15342h;

        /* renamed from: i, reason: collision with root package name */
        private Handler f15343i;

        @Override // com.mbridge.msdk.mbsignalcommon.b.a
        public final void a(WebView webView, String str, String str2, int i2, int i3) {
        }

        public a(String str, String str2, a.C0306a c0306a, CampaignEx campaignEx, c cVar, b bVar, Handler handler) {
            this.f15336b = str;
            this.f15337c = str2;
            this.f15338d = c0306a;
            if (cVar != null) {
                this.f15335a = cVar;
            }
            this.f15339e = campaignEx;
            this.f15342h = bVar;
            this.f15343i = handler;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.b.a, com.mbridge.msdk.mbsignalcommon.windvane.d
        public final void a(WebView webView, int i2) {
            Handler handler;
            if (this.f15341g) {
                return;
            }
            b bVar = this.f15342h;
            if (bVar != null && (handler = this.f15343i) != null) {
                handler.removeCallbacks(bVar);
            }
            i.a().d(this.f15336b, true);
            a.C0306a c0306a = this.f15338d;
            if (c0306a != null) {
                c0306a.a(true);
            }
            List<CampaignEx> a2 = com.mbridge.msdk.videocommon.a.a.a().a(this.f15337c, 1, this.f15335a.z);
            if (a2 != null && a2.size() > 0) {
                Iterator<CampaignEx> it = a2.iterator();
                while (it.hasNext()) {
                    CampaignEx.c rewardTemplateMode = it.next().getRewardTemplateMode();
                    if (rewardTemplateMode != null && !TextUtils.isEmpty(rewardTemplateMode.e()) && !rewardTemplateMode.e().contains(CampaignEx.KEY_IS_CMPT_ENTRY) && TextUtils.equals(rewardTemplateMode.e(), this.f15336b)) {
                        if (TextUtils.isEmpty(this.f15339e.getCMPTEntryUrl()) && this.f15339e.getMof_tplid() == -1) {
                            this.f15339e.getRequestIdNotice();
                        } else {
                            this.f15339e.getMof_tplid();
                            this.f15339e.getRequestIdNotice();
                        }
                        c cVar = this.f15335a;
                        if (cVar != null && cVar.y) {
                            if (this.f15339e.isBidCampaign()) {
                                com.mbridge.msdk.videocommon.a.a(287, this.f15339e.getRequestIdNotice(), this.f15338d);
                            }
                        } else if (this.f15339e.isBidCampaign()) {
                            com.mbridge.msdk.videocommon.a.a(94, this.f15339e.getRequestIdNotice(), this.f15338d);
                        }
                    }
                }
            }
            try {
                c cVar2 = this.f15335a;
                if (cVar2 != null) {
                    synchronized (cVar2) {
                        c cVar3 = this.f15335a;
                        if (cVar3 != null && cVar3.c() && this.f15335a.M != null) {
                            Message obtain = Message.obtain();
                            obtain.what = 6;
                            aa.a("RVWindVaneWebView", "WHAT_ON_RES_LOAD_SUCCESS TPL");
                            obtain.obj = this.f15339e;
                            this.f15335a.M.sendMessage(obtain);
                            this.f15335a.M.removeMessages(5);
                            this.f15335a = null;
                        }
                    }
                }
            } catch (Throwable th) {
                aa.b("RVWindVaneWebView", th.getMessage(), th);
            }
            this.f15341g = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.b.a, com.mbridge.msdk.mbsignalcommon.windvane.d
        public final void a(WebView webView, String str) {
            super.a(webView, str);
            if (this.f15340f) {
                return;
            }
            g.a().a(webView);
            this.f15340f = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.b.a, com.mbridge.msdk.mbsignalcommon.windvane.d
        public final void a(WebView webView, int i2, String str, String str2) {
            super.a(webView, i2, str, str2);
            try {
                c cVar = this.f15335a;
                if (cVar != null) {
                    synchronized (cVar) {
                        c.a(this.f15335a, str, str2);
                        this.f15335a = null;
                    }
                }
            } catch (Throwable th) {
                aa.b("RVWindVaneWebView", th.getMessage(), th);
            }
        }
    }

    /* compiled from: RewardMVVideoAdapter.java */
    private static class f extends com.mbridge.msdk.mbsignalcommon.b.b {

        /* renamed from: a, reason: collision with root package name */
        private c f15368a;

        /* renamed from: b, reason: collision with root package name */
        private WindVaneWebView f15369b;

        /* renamed from: c, reason: collision with root package name */
        private String f15370c;

        /* renamed from: d, reason: collision with root package name */
        private String f15371d;

        /* renamed from: e, reason: collision with root package name */
        private a.C0306a f15372e;

        /* renamed from: f, reason: collision with root package name */
        private CampaignEx f15373f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f15374g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f15375h;

        /* renamed from: i, reason: collision with root package name */
        private RunnableC0287c f15376i;

        /* renamed from: j, reason: collision with root package name */
        private Handler f15377j;

        public f(WindVaneWebView windVaneWebView, String str, String str2, a.C0306a c0306a, CampaignEx campaignEx, c cVar, RunnableC0287c runnableC0287c, Handler handler) {
            this.f15369b = windVaneWebView;
            this.f15370c = str;
            this.f15371d = str2;
            this.f15372e = c0306a;
            if (cVar != null) {
                this.f15368a = cVar;
            }
            this.f15373f = campaignEx;
            this.f15376i = runnableC0287c;
            this.f15377j = handler;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.b.b, com.mbridge.msdk.mbsignalcommon.windvane.d
        public final void a(WebView webView, int i2) {
            Handler handler;
            if (this.f15375h) {
                return;
            }
            RunnableC0287c runnableC0287c = this.f15376i;
            if (runnableC0287c != null && (handler = this.f15377j) != null) {
                handler.removeCallbacks(runnableC0287c);
            }
            String str = this.f15371d + "_" + this.f15370c;
            a.C0306a c0306a = this.f15372e;
            if (c0306a != null) {
                c0306a.a(true);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("type", 1);
                jSONObject.put("id", str);
                jSONObject.put("unitid", this.f15371d);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            i.a().d(this.f15370c, true);
            com.mbridge.msdk.videocommon.a.a.a().a(this.f15371d, 1, this.f15368a.z);
            c cVar = this.f15368a;
            if (cVar != null && cVar.y) {
                if (this.f15373f.isBidCampaign()) {
                    com.mbridge.msdk.videocommon.a.a(287, this.f15373f.getRequestIdNotice(), this.f15372e);
                }
            } else if (this.f15373f.isBidCampaign()) {
                com.mbridge.msdk.videocommon.a.a(94, this.f15373f.getRequestIdNotice(), this.f15372e);
            }
            try {
                c cVar2 = this.f15368a;
                if (cVar2 != null) {
                    synchronized (cVar2) {
                        c cVar3 = this.f15368a;
                        if (cVar3 != null && cVar3.c() && this.f15368a.M != null) {
                            Message obtain = Message.obtain();
                            obtain.what = 6;
                            obtain.obj = this.f15373f;
                            this.f15368a.M.sendMessage(obtain);
                            this.f15368a.M.removeMessages(5);
                            this.f15368a = null;
                        }
                    }
                }
            } catch (Throwable th) {
                aa.b("WindVaneWebView", th.getMessage(), th);
            }
            this.f15375h = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.b.b, com.mbridge.msdk.mbsignalcommon.windvane.d
        public final void a(WebView webView, String str) {
            super.a(webView, str);
            if (this.f15374g) {
                return;
            }
            g.a().a(webView);
            this.f15374g = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.b.b, com.mbridge.msdk.mbsignalcommon.windvane.d
        public final void a(WebView webView, int i2, String str, String str2) {
            super.a(webView, i2, str, str2);
            try {
                c cVar = this.f15368a;
                if (cVar != null) {
                    synchronized (cVar) {
                        c.a(this.f15368a, str, str2);
                        this.f15368a = null;
                    }
                }
            } catch (Throwable th) {
                aa.b("WindVaneWebView", th.getMessage(), th);
            }
        }
    }

    public c(Context context, String str, String str2) {
        try {
            this.f15280l = context.getApplicationContext();
            this.f15281m = str2;
            this.f15282n = str;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(com.mbridge.msdk.videocommon.d.c cVar) {
        try {
            this.v = cVar;
            if (cVar == null || cVar.E() * 1000 == com.mbridge.msdk.foundation.same.a.f13634n) {
                return;
            }
            com.mbridge.msdk.foundation.same.a.f13634n = this.v.E() * 1000;
        } catch (Throwable th) {
            aa.b("RewardMVVideoAdapter", th.getMessage(), th);
        }
    }

    public final boolean a(List<CampaignEx> list, boolean z, int i2) {
        return a(list, z, i2, false);
    }

    public final boolean a(List<CampaignEx> list, boolean z) {
        if (list != null && list.size() > 0) {
            CampaignEx campaignEx = list.get(0);
            if (campaignEx == null) {
                return false;
            }
            com.mbridge.msdk.videocommon.download.c cVar = com.mbridge.msdk.videocommon.download.c.getInstance();
            String str = this.f15281m;
            n c2 = cVar.c(str);
            if (c2 == null) {
                c2 = cVar.createUnitCache(com.mbridge.msdk.foundation.controller.b.d().g(), str, (CopyOnWriteArrayList<CampaignEx>) list, 94, (com.mbridge.msdk.videocommon.listener.a) null);
            }
            if (c2 != null ? c2.a(list, str) : false) {
                if (z) {
                    if (campaignEx.isDynamicView()) {
                        return true;
                    }
                    if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0) {
                        if (campaignEx.getRsIgnoreCheckRule().contains(3)) {
                            aa.b("RewardMVVideoAdapter", "Is not check big template download status");
                            return true;
                        }
                        if (campaignEx.getCMPTEntryUrl().equals(campaignEx.getendcard_url()) && campaignEx.getRsIgnoreCheckRule().contains(2)) {
                            aa.b("RewardMVVideoAdapter", "Is not check big template ENDCARD download status");
                            return true;
                        }
                    }
                    if (i.a().c(this.f15281m + "_" + campaignEx.getRequestId() + "_" + campaignEx.getCMPTEntryUrl())) {
                        aa.a("RewardVideoController", "大模板业务，开始检查大模板预加载情况，大模板预加载成功");
                        return true;
                    }
                } else {
                    if (campaignEx != null && campaignEx.isDynamicView()) {
                        return true;
                    }
                    if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(1)) {
                        aa.b("RewardMVVideoAdapter", "Is not check template download status");
                        return true;
                    }
                    if (campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx.getRewardTemplateMode().e())) {
                        if (i.a().c(this.f15281m + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().e())) {
                            aa.a("RewardVideoController", "非大模板业务，存在播放模板，播放模板预加载成功");
                            return true;
                        }
                    } else {
                        aa.a("RewardVideoController", "非大模板 没有 template");
                        return true;
                    }
                }
            }
        } else {
            aa.a("RewardVideoController", "数据为空");
        }
        return false;
    }

    public final boolean a(List<CampaignEx> list, boolean z, int i2, boolean z2) {
        if (list != null && list.size() > 0) {
            CampaignEx campaignEx = list.get(0);
            if (com.mbridge.msdk.videocommon.download.c.getInstance().a(94, this.f15281m, this.z, list.size(), z, i2, list, z2)) {
                if (z) {
                    if (campaignEx.isDynamicView()) {
                        return true;
                    }
                    if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0) {
                        if (campaignEx.getRsIgnoreCheckRule().contains(3)) {
                            aa.b("RewardMVVideoAdapter", "Is not check big template download status");
                            return true;
                        }
                        if (campaignEx.getCMPTEntryUrl().equals(campaignEx.getendcard_url()) && campaignEx.getRsIgnoreCheckRule().contains(2)) {
                            aa.b("RewardMVVideoAdapter", "Is not check big template of ENDCARD download status");
                            return true;
                        }
                    }
                    if (i.a().c(this.f15281m + "_" + campaignEx.getRequestId() + "_" + campaignEx.getCMPTEntryUrl())) {
                        return true;
                    }
                } else {
                    if (campaignEx != null && campaignEx.isDynamicView()) {
                        return true;
                    }
                    if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(1)) {
                        aa.b("RewardMVVideoAdapter", "Is not check template download status");
                        return true;
                    }
                    if (campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx.getRewardTemplateMode().e())) {
                        if (i.a().c(this.f15281m + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().e())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean c() {
        CopyOnWriteArrayList<CampaignEx> a2 = com.mbridge.msdk.videocommon.a.a.a().a(this.f15281m, 1, this.z, this.A);
        if (a2 != null && a2.size() > 0) {
            CampaignEx campaignEx = a2.get(0);
            int b2 = com.mbridge.msdk.videocommon.a.a.a().b(this.f15281m, 1, this.z, this.A);
            if (TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()) || campaignEx.getNscpt() != 1 || a2.size() >= b2) {
                return a(a2, !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()), campaignEx.getNscpt());
            }
            return false;
        }
        aa.a("RewardVideoController", "database has not can use data");
        return false;
    }

    public final boolean d() {
        List<CampaignEx> c2 = com.mbridge.msdk.videocommon.a.a.a().c(this.f15281m, 1, this.z, this.A);
        if (c2 != null && c2.size() > 0) {
            CampaignEx campaignEx = c2.get(0);
            int b2 = com.mbridge.msdk.videocommon.a.a.a().b(this.f15281m, 1, this.z, this.A);
            if (TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()) || campaignEx.getNscpt() != 1 || c2.size() >= b2) {
                return a(c2, !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()), campaignEx.getNscpt());
            }
            return false;
        }
        aa.a("test_isReay_db", "database has not can use data");
        return false;
    }

    public final void a(h hVar, String str, String str2, int i2, String str3) {
        try {
            this.t = hVar;
            if (this.f15280l != null && !ak.a(this.f15281m)) {
                Intent intent = new Intent(this.f15280l, (Class<?>) MBRewardVideoActivity.class);
                intent.addFlags(268435456);
                intent.putExtra(MBRewardVideoActivity.INTENT_UNITID, this.f15281m);
                intent.putExtra(MBridgeConstans.PLACEMENT_ID, this.f15282n);
                intent.putExtra(MBRewardVideoActivity.INTENT_REWARD, str);
                intent.putExtra(MBRewardVideoActivity.INTENT_MUTE, i2);
                intent.putExtra(MBRewardVideoActivity.INTENT_ISIV, this.y);
                intent.putExtra(MBRewardVideoActivity.INTENT_ISBID, this.z);
                intent.putExtra(MBRewardVideoActivity.INTENT_EXTRADATA, str3);
                CopyOnWriteArrayList<CampaignEx> a2 = com.mbridge.msdk.videocommon.download.c.getInstance().a(this.f15281m);
                boolean z = false;
                if (a2 != null && a2.size() > 0) {
                    CampaignEx campaignEx = a2.get(0);
                    if (campaignEx != null) {
                        this.f15270b = campaignEx.getRequestId();
                        com.mbridge.msdk.reward.b.a.f15382g = campaignEx.getCurrentLRid();
                    }
                    if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl())) {
                        z = true;
                    }
                    f();
                } else {
                    h hVar2 = this.t;
                    if (hVar2 != null) {
                        hVar2.a("load failed");
                        return;
                    }
                }
                intent.putExtra(MBRewardVideoActivity.INTENT_ISBIG_OFFER, z);
                if (this.y) {
                    intent.putExtra(MBRewardVideoActivity.INTENT_IVREWARD_MODETYPE, this.B);
                    intent.putExtra(MBRewardVideoActivity.INTENT_IVREWARD_VALUETYPE, this.C);
                    intent.putExtra(MBRewardVideoActivity.INTENT_IVREWARD_VALUE, this.D);
                }
                if (!TextUtils.isEmpty(str2)) {
                    intent.putExtra(MBRewardVideoActivity.INTENT_USERID, str2);
                }
                RewardUnitCacheManager.getInstance().add(this.f15282n, this.f15281m, this.v);
                this.f15280l.startActivity(intent);
                return;
            }
            h hVar3 = this.t;
            if (hVar3 != null) {
                hVar3.a("context or unitid is null");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            h hVar4 = this.t;
            if (hVar4 != null) {
                hVar4.a("show failed, exception is " + e2.getMessage());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0076 A[Catch: Exception -> 0x009c, TryCatch #0 {Exception -> 0x009c, blocks: (B:11:0x0027, B:13:0x002d, B:14:0x0070, B:16:0x0076, B:18:0x007e, B:24:0x0042, B:26:0x0048, B:27:0x004c, B:29:0x0052, B:32:0x005a, B:35:0x0064), top: B:8:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void f() {
        /*
            r4 = this;
            com.mbridge.msdk.foundation.controller.b r0 = com.mbridge.msdk.foundation.controller.b.d()
            android.content.Context r0 = r0.g()
            com.mbridge.msdk.foundation.db.b r0 = com.mbridge.msdk.foundation.db.b.a(r0)
            java.lang.String r1 = r4.f15281m
            java.lang.String r2 = r4.f15270b
            java.util.List r0 = r0.b(r1, r2)
            if (r0 == 0) goto La6
            int r1 = r0.size()
            java.lang.String r2 = r4.f15281m
            java.lang.String r2 = com.mbridge.msdk.foundation.same.a.d.c(r2)
            if (r1 != 0) goto L23
            return
        L23:
            r3 = 1
            if (r1 != r3) goto L42
            r1 = 0
            java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Exception -> L9c
            if (r3 == 0) goto L6d
            java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Exception -> L9c
            com.mbridge.msdk.foundation.entity.c r3 = (com.mbridge.msdk.foundation.entity.c) r3     // Catch: java.lang.Exception -> L9c
            java.lang.String r3 = r3.c()     // Catch: java.lang.Exception -> L9c
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Exception -> L9c
            com.mbridge.msdk.foundation.entity.c r0 = (com.mbridge.msdk.foundation.entity.c) r0     // Catch: java.lang.Exception -> L9c
            java.lang.String r0 = r0.b()     // Catch: java.lang.Exception -> L9c
            goto L70
        L42:
            boolean r1 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> L9c
            if (r1 != 0) goto L6d
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Exception -> L9c
        L4c:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Exception -> L9c
            if (r1 == 0) goto L6d
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Exception -> L9c
            com.mbridge.msdk.foundation.entity.c r1 = (com.mbridge.msdk.foundation.entity.c) r1     // Catch: java.lang.Exception -> L9c
            if (r1 == 0) goto L4c
            java.lang.String r3 = r1.a()     // Catch: java.lang.Exception -> L9c
            boolean r3 = r2.equals(r3)     // Catch: java.lang.Exception -> L9c
            if (r3 == 0) goto L4c
            java.lang.String r3 = r1.c()     // Catch: java.lang.Exception -> L9c
            java.lang.String r0 = r1.b()     // Catch: java.lang.Exception -> L9c
            goto L70
        L6d:
            java.lang.String r3 = ""
            r0 = r3
        L70:
            boolean r1 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> L9c
            if (r1 != 0) goto La6
            java.lang.String r1 = r4.f15270b     // Catch: java.lang.Exception -> L9c
            boolean r1 = r3.equals(r1)     // Catch: java.lang.Exception -> L9c
            if (r1 == 0) goto La6
            com.mbridge.msdk.foundation.controller.b r1 = com.mbridge.msdk.foundation.controller.b.d()     // Catch: java.lang.Exception -> L9c
            android.content.Context r1 = r1.g()     // Catch: java.lang.Exception -> L9c
            com.mbridge.msdk.foundation.db.b r1 = com.mbridge.msdk.foundation.db.b.a(r1)     // Catch: java.lang.Exception -> L9c
            java.lang.String r3 = r4.f15281m     // Catch: java.lang.Exception -> L9c
            r1.a(r2, r3)     // Catch: java.lang.Exception -> L9c
            java.lang.String r1 = r4.f15281m     // Catch: java.lang.Exception -> L9c
            java.lang.String r2 = r4.f15270b     // Catch: java.lang.Exception -> L9c
            com.mbridge.msdk.foundation.same.a.d.a(r1, r2, r0)     // Catch: java.lang.Exception -> L9c
            java.lang.String r0 = r4.f15281m     // Catch: java.lang.Exception -> L9c
            com.mbridge.msdk.foundation.same.a.d.b(r0)     // Catch: java.lang.Exception -> L9c
            goto La6
        L9c:
            r0 = move-exception
            java.lang.String r1 = "RewardMVVideoAdapter"
            java.lang.String r0 = r0.getMessage()
            com.mbridge.msdk.foundation.tools.aa.a(r1, r0)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.c.f():void");
    }

    public final void d(boolean z) {
        this.N = z;
    }

    public final void a(int i2, int i3, boolean z) {
        a(i2, i3, z, "", this.G, new HashMap());
    }

    public final void a(int i2, int i3, boolean z, String str, boolean z2, Map<String, String> map) {
        boolean z3;
        CampaignEx campaignEx;
        this.f15284p = i2;
        this.f15285q = i3;
        this.f15286r = z;
        this.I = str;
        this.f15279k = false;
        if (map != null && map.containsKey(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID)) {
            this.f15271c = map.get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID);
        }
        this.G = z2;
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.F;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0 && (campaignEx = this.F.get(0)) != null && TextUtils.isEmpty(campaignEx.getNLRid())) {
            this.F.clear();
        }
        List<CampaignEx> list = this.Q;
        if (list != null) {
            list.clear();
        }
        this.f15274f = false;
        this.f15275g = false;
        synchronized (this.f15272d) {
            if (this.f15276h) {
                this.f15276h = false;
            }
        }
        this.f15278j = false;
        this.f15277i = false;
        try {
            z3 = com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.a(this.f15280l);
        } catch (Exception unused) {
            z3 = false;
        }
        if (!z3) {
            a("WebView is not available", 0);
            return;
        }
        if (this.f15280l == null) {
            a("Context is null", 0);
            return;
        }
        if (ak.a(this.f15281m)) {
            a("UnitId is null", 0);
            return;
        }
        if (this.v == null) {
            a("RewardUnitSetting is null", 0);
            return;
        }
        l();
        m();
        h();
        b(str, z2, map);
    }

    private void a(String str, boolean z, final Map<String, String> map) {
        int i2;
        int i3;
        boolean z2;
        String str2 = "1";
        try {
            if (this.f15280l == null) {
                a("Context is null", 0);
                return;
            }
            if (ak.a(this.f15281m)) {
                a("UnitId is null", 0);
                return;
            }
            if (this.v == null) {
                a("RewardUnitSetting is null", 0);
                return;
            }
            if (TextUtils.isEmpty(str)) {
                if (System.currentTimeMillis() - this.H < this.v.a() * 1000) {
                    a(AdError.MEDIAVIEW_MISSING_ERROR_CODE, "EXCEPTION_RETURN_EMPTY", 4);
                    return;
                }
            }
            String h2 = com.mbridge.msdk.foundation.controller.b.d().h();
            String md5 = SameMD5.getMD5(com.mbridge.msdk.foundation.controller.b.d().h() + com.mbridge.msdk.foundation.controller.b.d().j());
            int i4 = this.f15286r ? 2 : 3;
            com.mbridge.msdk.videocommon.d.c cVar = this.v;
            if (cVar != null) {
                i2 = cVar.t();
                i3 = this.v.u();
            } else {
                i2 = 0;
                i3 = 0;
            }
            String str3 = this.f15287s;
            String a2 = com.mbridge.msdk.foundation.same.a.d.a(this.f15281m, "reward");
            this.f15283o = i();
            String k2 = k();
            int i5 = i3;
            int i6 = this.f15284p;
            int i7 = this.y ? 287 : 94;
            com.mbridge.msdk.foundation.same.net.h.d dVar = new com.mbridge.msdk.foundation.same.net.h.d();
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "app_id", h2);
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, MBridgeConstans.PROPERTIES_UNIT_ID, this.f15281m);
            if (!TextUtils.isEmpty(this.f15282n)) {
                com.mbridge.msdk.foundation.same.net.g.b.a(dVar, MBridgeConstans.PLACEMENT_ID, this.f15282n);
            }
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "sign", md5);
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "req_type", i4 + "");
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "ad_num", i2 + "");
            StringBuilder sb = new StringBuilder();
            sb.append(this.y ? 1 : i5);
            sb.append("");
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "tnum", sb.toString());
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "only_impression", "1");
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "ping_mode", "1");
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, com.mbridge.msdk.foundation.same.net.h.d.f13887b, a2);
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, com.mbridge.msdk.foundation.same.net.h.d.f13888c, str3);
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, CampaignEx.JSON_KEY_AD_SOURCE_ID, i6 + "");
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, com.mbridge.msdk.foundation.same.net.h.d.f13886a, k2);
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "ad_type", i7 + "");
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET, this.f15283o + "");
            if (!TextUtils.isEmpty(str)) {
                dVar.a("token", str);
            }
            if (this.y) {
                if (this.B != com.mbridge.msdk.foundation.same.a.f13636p && this.B != com.mbridge.msdk.foundation.same.a.f13635o) {
                    dVar.a("ivrwd", "0");
                }
                dVar.a("ivrwd", "1");
            }
            com.mbridge.msdk.videocommon.d.c a3 = com.mbridge.msdk.videocommon.d.b.a().a(com.mbridge.msdk.foundation.controller.b.d().h(), this.f15281m, this.y);
            if (a3 != null && !TextUtils.isEmpty(a3.k())) {
                dVar.a("u_stid", a3.k());
            }
            com.mbridge.msdk.videocommon.d.a b2 = com.mbridge.msdk.videocommon.d.b.a().b();
            if (b2 != null && !TextUtils.isEmpty(b2.b())) {
                dVar.a("r_stid", b2.b());
            }
            if (!z) {
                str2 = "0";
            }
            dVar.a("rw_plus", str2);
            String h3 = af.h(this.f15281m);
            if (!TextUtils.isEmpty(h3)) {
                dVar.a("j", h3);
            }
            dVar.a(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, map.get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID));
            this.O = System.currentTimeMillis();
            try {
                com.mbridge.msdk.reward.c.a.a(null, this.f15280l, "start load offer from server", this.f15281m, this.z, "", "", System.currentTimeMillis() - this.O);
            } catch (Exception unused) {
            }
            com.mbridge.msdk.reward.d.b bVar = new com.mbridge.msdk.reward.d.b(this.f15280l);
            com.mbridge.msdk.reward.d.a aVar = new com.mbridge.msdk.reward.d.a() { // from class: com.mbridge.msdk.reward.adapter.c.2
                @Override // com.mbridge.msdk.reward.d.a
                public final void a(CampaignUnit campaignUnit) {
                    CampaignEx campaignEx;
                    if (campaignUnit != null) {
                        try {
                            if (campaignUnit.getAds() != null && campaignUnit.getAds().size() > 0) {
                                c.a(c.this, map, campaignUnit, true, 0, 0, this.unitId);
                                try {
                                    CampaignEx campaignEx2 = campaignUnit.getAds().get(0);
                                    Context context = c.this.f15280l;
                                    StringBuilder sb2 = new StringBuilder("load offer success tpl ");
                                    sb2.append(!TextUtils.isEmpty(campaignUnit.getAds().get(0).getCMPTEntryUrl()));
                                    com.mbridge.msdk.reward.c.a.a(campaignEx2, context, sb2.toString(), c.this.f15281m, c.this.z, "", "", System.currentTimeMillis() - c.this.O);
                                } catch (Exception unused2) {
                                }
                            }
                        } catch (Exception e2) {
                            if (MBridgeConstans.DEBUG) {
                                e2.printStackTrace();
                            }
                            if (c.this.F != null && c.this.F.size() > 0 && (campaignEx = (CampaignEx) c.this.F.get(0)) != null && TextUtils.isEmpty(campaignEx.getNLRid())) {
                                c.this.F.clear();
                            }
                            if (c.this.Q != null) {
                                c.this.Q.clear();
                            }
                            c.this.f15274f = false;
                            c.this.f15275g = false;
                            synchronized (c.this.f15272d) {
                                if (c.this.f15276h) {
                                    c.this.f15276h = false;
                                }
                                c.this.f15278j = false;
                                c.this.f15277i = false;
                                try {
                                    com.mbridge.msdk.reward.c.a.a(null, c.this.f15280l, "load offer failed: " + e2.getMessage(), c.this.f15281m, c.this.z, "", "", System.currentTimeMillis() - c.this.O);
                                } catch (Exception unused3) {
                                }
                                c.this.a(AdError.ICONVIEW_MISSING_ERROR_CODE, "exception after load success", 1);
                                c.this.j();
                                return;
                            }
                        }
                    }
                    c.a(c.this, campaignUnit);
                    c.this.f15269a = campaignUnit.getRequestId();
                }

                @Override // com.mbridge.msdk.reward.d.a
                public final void a(int i8, String str4, int i9) {
                    CampaignEx campaignEx;
                    com.mbridge.msdk.reward.c.a.a(null, c.this.f15280l, "load offer failed: " + str4, c.this.f15281m, c.this.z, "", "", System.currentTimeMillis() - c.this.O);
                    if (i8 == -1) {
                        c.this.H = System.currentTimeMillis();
                    }
                    if (c.this.F != null && c.this.F.size() > 0 && (campaignEx = (CampaignEx) c.this.F.get(0)) != null && TextUtils.isEmpty(campaignEx.getNLRid())) {
                        c.this.F.clear();
                    }
                    if (c.this.Q != null) {
                        c.this.Q.clear();
                    }
                    c.this.f15274f = false;
                    c.this.f15275g = false;
                    synchronized (c.this.f15272d) {
                        if (c.this.f15276h) {
                            c.this.f15276h = false;
                        }
                    }
                    c.this.f15278j = false;
                    c.this.f15277i = false;
                    if (!c.this.N) {
                        c.a(c.this, map, null, false, i8, i9, this.unitId);
                        c.this.a(i8, str4, i9);
                    }
                    c.this.j();
                }
            };
            aVar.a(str);
            aVar.setUnitId(this.f15281m);
            aVar.setPlacementId(this.f15282n);
            aVar.setAdType(this.y ? 287 : 94);
            try {
                z2 = l.a().b(this.y ? 287 : 94);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    aa.d("RewardMVVideoAdapter", "isRewardVideoRefactorForCampaignRequest exception " + e2.getMessage());
                }
                z2 = false;
            }
            if (z2) {
                bVar.getCampaign(1, str, dVar, new com.mbridge.msdk.foundation.same.net.b(l.a().a("r_v_c_r_t_c", com.mbridge.msdk.foundation.same.a.y), l.a().a("r_v_c_r_t_r", com.mbridge.msdk.foundation.same.a.z), l.a().a("r_v_c_r_t_w", com.mbridge.msdk.foundation.same.a.z), this.f15285q * 1000, l.a().a("r_v_c_r_r_c", com.mbridge.msdk.foundation.same.a.B), 4), aVar);
            } else {
                int i8 = com.mbridge.msdk.foundation.same.a.z;
                int i9 = com.mbridge.msdk.foundation.same.a.A;
                int i10 = com.mbridge.msdk.foundation.same.a.x;
                int i11 = com.mbridge.msdk.foundation.same.a.B;
                try {
                    com.mbridge.msdk.c.e g2 = com.mbridge.msdk.c.f.a().g(com.mbridge.msdk.foundation.controller.b.d().h());
                    if (g2 != null) {
                        i8 = g2.A();
                        i9 = g2.B();
                        i10 = g2.C();
                        i11 = g2.D();
                    }
                } catch (Exception unused2) {
                }
                bVar.choiceV3OrV5BySetting(1, dVar, aVar, str, new com.mbridge.msdk.foundation.same.net.b(i10, i8, i9, this.f15285q * 1000, i11, 4));
            }
            if (map != null) {
                try {
                    if (com.mbridge.msdk.foundation.same.net.g.c.a().a(dVar) == null) {
                        HashMap hashMap = new HashMap();
                        hashMap.put("auto_load", map.get("isDev"));
                        String str4 = map.get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID);
                        if (TextUtils.isEmpty(str4)) {
                            hashMap.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.f15281m);
                        }
                        m.a().a("2000125", str4, hashMap);
                    }
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        e3.printStackTrace();
                    }
                }
            }
        } catch (Exception e4) {
            e4.printStackTrace();
            a("Load exception", 0);
            j();
        }
    }

    private void g() {
        Handler handler = this.M;
        if (handler != null) {
            handler.sendEmptyMessage(3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, String str, int i3) {
        if (this.M != null) {
            if (TextUtils.isEmpty(str)) {
                this.M.sendEmptyMessage(4);
                return;
            }
            Message obtain = Message.obtain();
            obtain.what = 4;
            obtain.obj = str;
            obtain.arg1 = i2;
            obtain.arg2 = i3;
            if (str.contains("exception")) {
                this.M.sendMessageAtFrontOfQueue(obtain);
            } else {
                this.M.sendMessage(obtain);
            }
        }
    }

    private void a(String str, int i2) {
        if (this.M != null) {
            if (TextUtils.isEmpty(str)) {
                this.M.sendEmptyMessage(4);
                return;
            }
            Message obtain = Message.obtain();
            obtain.what = 4;
            obtain.obj = str;
            obtain.arg2 = i2;
            if (str.contains("exception")) {
                this.M.sendMessageAtFrontOfQueue(obtain);
            } else {
                this.M.sendMessage(obtain);
            }
        }
    }

    private void a(String str, String str2, List<CampaignEx> list) {
        if (com.mbridge.msdk.videocommon.a.a.a() != null) {
            com.mbridge.msdk.videocommon.a.a.a().a(str, str2, list);
        }
    }

    private void h() {
        if (com.mbridge.msdk.videocommon.a.a.a() != null) {
            try {
                com.mbridge.msdk.c.e b2 = com.mbridge.msdk.c.f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
                if (b2 == null) {
                    b2 = com.mbridge.msdk.c.f.a().b();
                }
                com.mbridge.msdk.videocommon.a.a.a().a(b2.Q() * 1000, this.f15281m);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public final void a(com.mbridge.msdk.reward.adapter.a aVar) {
        this.u = aVar;
    }

    public final void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, boolean z) {
        try {
            CampaignEx campaignEx = this.E.getAds().get(0);
            Context context = this.f15280l;
            StringBuilder sb = new StringBuilder("start download resource tpl ");
            sb.append(!TextUtils.isEmpty(this.E.getAds().get(0).getCMPTEntryUrl()));
            com.mbridge.msdk.reward.c.a.a(campaignEx, context, sb.toString(), this.f15281m, this.z, "", "", System.currentTimeMillis() - this.O);
        } catch (Exception unused) {
        }
        a(this.E, copyOnWriteArrayList);
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            aa.b("RewardMVVideoAdapter", "onload load success size:" + copyOnWriteArrayList.size());
            if (z) {
                g();
            }
            CampaignUnit campaignUnit = this.E;
            if (campaignUnit != null) {
                b(campaignUnit.getSessionId());
            }
            b(copyOnWriteArrayList);
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                a(this.f15282n, this.f15281m, copyOnWriteArrayList);
            }
            CampaignEx campaignEx2 = copyOnWriteArrayList.get(0);
            this.F = copyOnWriteArrayList;
            a(campaignEx2);
            return;
        }
        aa.b("RewardMVVideoAdapter", "onload load fail, callback campaign have not video");
        if (TextUtils.isEmpty(this.P)) {
            this.P = "APP ALREADY INSTALLED";
        }
        a(this.E, this.P);
        a(AdError.AD_ASSETS_UNSUPPORTED_TYPE_ERROR_CODE, this.P, 4);
    }

    private void a(final CampaignEx campaignEx) {
        final boolean z = !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl());
        final int nscpt = campaignEx.getNscpt();
        this.f15274f = false;
        this.f15275g = false;
        synchronized (this.f15272d) {
            if (this.f15276h) {
                this.f15276h = false;
            }
        }
        this.f15278j = false;
        this.f15277i = false;
        if (this.z && campaignEx != null) {
            com.mbridge.msdk.foundation.db.b.a(com.mbridge.msdk.foundation.controller.b.d().g()).a(campaignEx.getBidToken(), campaignEx.getCampaignUnitId(), campaignEx.getEncryptPrice());
        }
        b.m.f15268a.a(this.f15280l, z, nscpt, this.z, this.y ? 287 : 94, this.f15282n, this.f15281m, campaignEx.getRequestId(), this.F, new AnonymousClass3(z, campaignEx, nscpt), new b.i() { // from class: com.mbridge.msdk.reward.adapter.c.4
            @Override // com.mbridge.msdk.reward.adapter.b.i
            public final void a(String str, String str2, String str3, String str4) {
            }

            @Override // com.mbridge.msdk.reward.adapter.b.i
            public final void a(String str, final String str2, final String str3, String str4, final com.mbridge.msdk.foundation.entity.e eVar) {
                if (!z && c.this.u != null && c.this.M != null) {
                    if (campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(1)) {
                        c.this.M.post(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.c.4.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                c.a(c.this, str2, c.this.Q, c.this.z);
                                if (c.this.M != null) {
                                    c.this.M.removeMessages(5);
                                }
                                if (c.this.f15278j || c.this.u == null) {
                                    return;
                                }
                                c.this.f15278j = true;
                                if (c.this.Q != null && c.this.Q.size() > 0) {
                                    eVar.b("errorCode: 3202 errorMessage: temp resource download failed");
                                    com.mbridge.msdk.reward.c.a.a((CampaignEx) c.this.Q.get(0), c.this.f15280l, eVar, c.this.f15281m, c.this.z, str3, campaignEx.getRequestIdNotice());
                                }
                                c.this.u.a(c.this.Q, eVar.d());
                            }
                        });
                        return;
                    } else {
                        aa.b("RewardMVVideoAdapter", "template download fail but hit ignoreCheckRule");
                        return;
                    }
                }
                if (nscpt == 1) {
                    if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0) {
                        if (campaignEx.getRsIgnoreCheckRule().contains(3)) {
                            aa.b("RewardMVVideoAdapter", "tpl download fail but hit ignoreCheckRule");
                            return;
                        } else if (campaignEx.getCMPTEntryUrl().equals(campaignEx.getendcard_url()) && campaignEx.getRsIgnoreCheckRule().contains(2)) {
                            aa.b("RewardMVVideoAdapter", "endcard download fail but hit ignoreCheckRule at 3203");
                            return;
                        }
                    }
                    if (c.this.u == null || c.this.M == null) {
                        return;
                    }
                    c.this.M.post(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.c.4.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            c.a(c.this, str2, c.this.Q, c.this.z);
                            if (c.this.M != null) {
                                c.this.M.removeMessages(5);
                            }
                            if (c.this.f15278j || c.this.u == null) {
                                return;
                            }
                            c.this.f15278j = true;
                            if (c.this.Q != null && c.this.Q.size() > 0) {
                                eVar.b("errorCode: 3203 errorMessage: tpl temp resource download failed");
                                com.mbridge.msdk.reward.c.a.a((CampaignEx) c.this.Q.get(0), c.this.f15280l, eVar, c.this.f15281m, c.this.z, str3, campaignEx.getRequestIdNotice());
                            }
                            c.this.u.a(c.this.Q, eVar.d());
                        }
                    });
                }
            }
        });
        if (z) {
            b.m.f15268a.a(this.f15280l, campaignEx, this.f15282n, this.f15281m, campaignEx.getRequestId(), new AnonymousClass5(campaignEx, z, nscpt));
        }
    }

    /* compiled from: RewardMVVideoAdapter.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.c$3, reason: invalid class name */
    final class AnonymousClass3 implements b.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f15291a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f15292b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f15293c;

        AnonymousClass3(boolean z, CampaignEx campaignEx, int i2) {
            this.f15291a = z;
            this.f15292b = campaignEx;
            this.f15293c = i2;
        }

        @Override // com.mbridge.msdk.reward.adapter.b.c
        public final void a(final String str, final String str2, final String str3, final CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            c.this.f15274f = true;
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                try {
                    com.mbridge.msdk.reward.c.a.a(copyOnWriteArrayList.get(0), c.this.f15280l, "resource download success is tpl :" + this.f15291a, c.this.f15281m, c.this.z, str3, this.f15292b.getRequestIdNotice(), System.currentTimeMillis() - c.this.O);
                } catch (Exception unused) {
                }
            }
            if (!this.f15291a) {
                Iterator<CampaignEx> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    final CampaignEx next = it.next();
                    if (next != null && next.getRewardTemplateMode() != null && !TextUtils.isEmpty(next.getRewardTemplateMode().e()) && !next.getRewardTemplateMode().e().contains(CampaignEx.KEY_IS_CMPT_ENTRY) && c.this.M != null) {
                        c.this.M.post(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.c.3.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                b.m.f15268a.a(c.this.G, c.this.M, c.this.y, c.this.z, null, next.getRewardTemplateMode().e(), c.this.x, AnonymousClass3.this.f15292b, c.this.F, com.mbridge.msdk.videocommon.download.g.a().b(next.getRewardTemplateMode().e()), str, str2, str3, next.getRequestIdNotice(), c.this.v, new b.j() { // from class: com.mbridge.msdk.reward.adapter.c.3.1.1
                                    @Override // com.mbridge.msdk.reward.adapter.b.j
                                    public final void a(String str4, String str5, String str6, String str7, String str8, a.C0306a c0306a) {
                                        try {
                                            com.mbridge.msdk.reward.c.a.a((CampaignEx) copyOnWriteArrayList.get(0), c.this.f15280l, "preload template success is tpl :" + AnonymousClass3.this.f15291a, c.this.f15281m, c.this.z, str3, AnonymousClass3.this.f15292b.getRequestIdNotice(), System.currentTimeMillis() - c.this.O);
                                        } catch (Exception unused2) {
                                        }
                                        if (c.this.a(c.this.F, AnonymousClass3.this.f15291a, AnonymousClass3.this.f15293c)) {
                                            c.a(c.this, c.this.f15281m, copyOnWriteArrayList, c.this.R, c.this.z);
                                            if (c.this.M != null) {
                                                c.this.M.removeMessages(5);
                                            }
                                            if (c.this.u == null || c.this.f15277i) {
                                                return;
                                            }
                                            c.this.f15277i = true;
                                            c.this.u.a(c.this.F);
                                            return;
                                        }
                                        c.a(c.this, str6, c.this.Q, c.this.z);
                                        if (c.this.M != null) {
                                            c.this.M.removeMessages(5);
                                        }
                                        if (c.this.u == null || c.this.f15278j) {
                                            return;
                                        }
                                        c.this.f15278j = true;
                                        com.mbridge.msdk.foundation.entity.e eVar = new com.mbridge.msdk.foundation.entity.e(15, "errorCode: 3502 errorMessage: temp preload success but isReady false");
                                        if (!TextUtils.isEmpty(c.this.f15281m) && c.this.F != null && c.this.F.size() > 0) {
                                            try {
                                                com.mbridge.msdk.reward.c.a.a((CampaignEx) c.this.F.get(0), c.this.f15280l, eVar, c.this.f15281m, c.this.z, str7, AnonymousClass3.this.f15292b.getRequestIdNotice());
                                            } catch (Exception unused3) {
                                            }
                                        }
                                        c.this.u.a(c.this.F, eVar.d());
                                    }

                                    @Override // com.mbridge.msdk.reward.adapter.b.j
                                    public final void a(String str4, String str5, String str6, String str7, String str8, a.C0306a c0306a, com.mbridge.msdk.foundation.entity.e eVar) {
                                        try {
                                            com.mbridge.msdk.reward.c.a.a((CampaignEx) copyOnWriteArrayList.get(0), c.this.f15280l, "preload template failed is tpl :" + AnonymousClass3.this.f15291a + " ", c.this.f15281m, c.this.z, str3, AnonymousClass3.this.f15292b.getRequestIdNotice(), System.currentTimeMillis() - c.this.O);
                                        } catch (Exception unused2) {
                                        }
                                        if (AnonymousClass3.this.f15292b.getRsIgnoreCheckRule() == null || AnonymousClass3.this.f15292b.getRsIgnoreCheckRule().size() <= 0 || !AnonymousClass3.this.f15292b.getRsIgnoreCheckRule().contains(1)) {
                                            c.a(c.this, str6, c.this.Q, c.this.z);
                                            if (c.this.M != null) {
                                                c.this.M.removeMessages(5);
                                            }
                                            if (c.this.u == null || c.this.f15278j) {
                                                return;
                                            }
                                            c.this.f15278j = true;
                                            if (!TextUtils.isEmpty(c.this.f15281m) && c.this.Q != null && c.this.Q.size() > 0) {
                                                try {
                                                    try {
                                                        eVar.b("errorCode: 3301 errorMessage: temp preload failed: " + eVar.d());
                                                        com.mbridge.msdk.reward.c.a.a((CampaignEx) c.this.Q.get(0), c.this.f15280l, eVar, c.this.f15281m, c.this.z, str7, AnonymousClass3.this.f15292b.getRequestIdNotice());
                                                    } catch (Exception unused3) {
                                                    }
                                                } catch (Exception unused4) {
                                                }
                                                c.this.u.a(c.this.Q, eVar.d());
                                                return;
                                            }
                                            c.this.u.a(c.this.Q, eVar.d());
                                            return;
                                        }
                                        aa.b("RewardMVVideoAdapter", "template download fail but hit ignoreCheckRule");
                                    }
                                });
                            }
                        });
                    } else {
                        c cVar = c.this;
                        if (cVar.a(cVar.F, this.f15291a, this.f15293c)) {
                            c cVar2 = c.this;
                            c.a(cVar2, cVar2.f15281m, copyOnWriteArrayList, c.this.R, c.this.z);
                            if (c.this.M != null) {
                                c.this.M.removeMessages(5);
                            }
                            if (c.this.u != null && !c.this.f15277i) {
                                c.this.f15277i = true;
                                c.this.u.a(c.this.F);
                            }
                        } else {
                            c cVar3 = c.this;
                            c.a(cVar3, str2, cVar3.Q, c.this.z);
                            if (c.this.M != null) {
                                c.this.M.removeMessages(5);
                            }
                            if (c.this.u != null && !c.this.f15278j) {
                                c.this.f15278j = true;
                                com.mbridge.msdk.foundation.entity.e eVar = new com.mbridge.msdk.foundation.entity.e(15, "errorCode: 3503 errorMessage: have no temp but isReady false");
                                if (!TextUtils.isEmpty(c.this.f15281m) && c.this.F != null && c.this.F.size() > 0) {
                                    try {
                                        com.mbridge.msdk.reward.c.a.a((CampaignEx) c.this.F.get(0), c.this.f15280l, eVar, c.this.f15281m, c.this.z, str3, this.f15292b.getRequestIdNotice());
                                    } catch (Exception unused2) {
                                    }
                                }
                                c.this.u.a(c.this.F, eVar.d());
                            }
                        }
                    }
                }
                return;
            }
            if (!c.this.f15275g || c.this.f15276h || c.this.M == null) {
                return;
            }
            synchronized (c.this.f15272d) {
                if (c.this.f15276h) {
                    return;
                }
                c.this.f15276h = true;
                c.this.M.post(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.c.3.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.m.f15268a.a(c.this.G, c.this.M, c.this.y, c.this.z, str3, AnonymousClass3.this.f15292b.getRequestIdNotice(), c.this.f15282n, str2, AnonymousClass3.this.f15292b.getCMPTEntryUrl(), c.this.x, AnonymousClass3.this.f15292b, c.this.F, com.mbridge.msdk.videocommon.download.g.a().b(AnonymousClass3.this.f15292b.getCMPTEntryUrl()), str2, c.this.v, new b.j() { // from class: com.mbridge.msdk.reward.adapter.c.3.2.1
                            @Override // com.mbridge.msdk.reward.adapter.b.j
                            public final void a(String str4, String str5, String str6, String str7, String str8, a.C0306a c0306a) {
                                try {
                                    com.mbridge.msdk.reward.c.a.a((CampaignEx) copyOnWriteArrayList.get(0), c.this.f15280l, "preload template success is tpl :" + AnonymousClass3.this.f15291a, c.this.f15281m, c.this.z, str3, AnonymousClass3.this.f15292b.getRequestIdNotice(), System.currentTimeMillis() - c.this.O);
                                } catch (Exception unused3) {
                                }
                                if (c.this.a(c.this.F, AnonymousClass3.this.f15291a, AnonymousClass3.this.f15293c)) {
                                    c.a(c.this, c.this.f15281m, copyOnWriteArrayList, c.this.R, c.this.z);
                                    if (c.this.M != null) {
                                        c.this.M.removeMessages(5);
                                    }
                                    if (c.this.u == null || c.this.f15277i) {
                                        return;
                                    }
                                    c.this.f15277i = true;
                                    c.this.u.a(c.this.F);
                                    return;
                                }
                                c.a(c.this, str6, c.this.Q, c.this.z);
                                if (c.this.M != null) {
                                    c.this.M.removeMessages(5);
                                }
                                if (c.this.u == null || c.this.f15278j) {
                                    return;
                                }
                                c.this.f15278j = true;
                                com.mbridge.msdk.foundation.entity.e eVar2 = new com.mbridge.msdk.foundation.entity.e(15, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                                if (!TextUtils.isEmpty(c.this.f15281m) && c.this.Q != null && c.this.Q.size() > 0) {
                                    try {
                                        com.mbridge.msdk.reward.c.a.a((CampaignEx) c.this.Q.get(0), c.this.f15280l, eVar2, c.this.f15281m, c.this.z, str7, AnonymousClass3.this.f15292b.getRequestIdNotice());
                                    } catch (Exception unused4) {
                                    }
                                }
                                c.this.u.a(c.this.Q, eVar2.d());
                            }

                            @Override // com.mbridge.msdk.reward.adapter.b.j
                            public final void a(String str4, String str5, String str6, String str7, String str8, a.C0306a c0306a, com.mbridge.msdk.foundation.entity.e eVar2) {
                                try {
                                    com.mbridge.msdk.reward.c.a.a((CampaignEx) copyOnWriteArrayList.get(0), c.this.f15280l, "preload template failed is tpl :" + AnonymousClass3.this.f15291a + " " + eVar2.d(), c.this.f15281m, c.this.z, str3, AnonymousClass3.this.f15292b.getRequestIdNotice(), System.currentTimeMillis() - c.this.O);
                                } catch (Exception unused3) {
                                }
                                if (AnonymousClass3.this.f15292b.getRsIgnoreCheckRule() == null || AnonymousClass3.this.f15292b.getRsIgnoreCheckRule().size() <= 0 || !AnonymousClass3.this.f15292b.getRsIgnoreCheckRule().contains(3)) {
                                    c.a(c.this, str6, c.this.Q, c.this.z);
                                    if (c.this.M != null) {
                                        c.this.M.removeMessages(5);
                                    }
                                    if (c.this.u == null || c.this.f15278j) {
                                        return;
                                    }
                                    c.this.f15278j = true;
                                    if (c.this.Q != null && c.this.Q.size() > 0) {
                                        try {
                                            try {
                                                eVar2.b("errorCode: 3303 errorMessage: tpl temp preload failed: " + eVar2.d());
                                                com.mbridge.msdk.reward.c.a.a((CampaignEx) c.this.Q.get(0), c.this.f15280l, eVar2, c.this.f15281m, c.this.z, str7, AnonymousClass3.this.f15292b.getRequestIdNotice());
                                            } catch (Exception unused4) {
                                            }
                                        } catch (Exception unused5) {
                                        }
                                        c.this.u.a(c.this.Q, eVar2.d());
                                        return;
                                    }
                                    c.this.u.a(c.this.Q, eVar2.d());
                                    return;
                                }
                                aa.b("RewardMVVideoAdapter", "template download fail but hit ignoreCheckRule");
                            }
                        }, false);
                    }
                });
            }
        }

        @Override // com.mbridge.msdk.reward.adapter.b.c
        public final void a(String str, final String str2, final String str3, final CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, final com.mbridge.msdk.foundation.entity.e eVar) {
            c.this.f15274f = false;
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                try {
                    com.mbridge.msdk.reward.c.a.a(copyOnWriteArrayList.get(0), c.this.f15280l, "resource download failed:  is tpl: " + this.f15291a, c.this.f15281m, c.this.z, str3, this.f15292b.getRequestIdNotice(), System.currentTimeMillis() - c.this.O);
                } catch (Exception unused) {
                }
            }
            if (c.this.u == null || c.this.M == null) {
                return;
            }
            c.this.M.post(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.c.3.3
                @Override // java.lang.Runnable
                public final void run() {
                    CopyOnWriteArrayList copyOnWriteArrayList2;
                    c.a(c.this, str2, c.this.Q, c.this.z);
                    if (c.this.M != null) {
                        c.this.M.removeMessages(5);
                    }
                    if (c.this.f15278j || c.this.u == null) {
                        return;
                    }
                    c.this.f15278j = true;
                    if (!TextUtils.isEmpty(c.this.f15281m) && (copyOnWriteArrayList2 = copyOnWriteArrayList) != null && copyOnWriteArrayList2.size() > 0) {
                        try {
                            eVar.b("errorCode: 3201 errorMessage: campaign resource download failed");
                            com.mbridge.msdk.reward.c.a.a((CampaignEx) copyOnWriteArrayList.get(0), c.this.f15280l, eVar, c.this.f15281m, c.this.z, str3, AnonymousClass3.this.f15292b.getRequestIdNotice());
                        } catch (Exception unused2) {
                        }
                    }
                    c.this.u.a(copyOnWriteArrayList, eVar.d());
                }
            });
        }
    }

    /* compiled from: RewardMVVideoAdapter.java */
    /* renamed from: com.mbridge.msdk.reward.adapter.c$5, reason: invalid class name */
    final class AnonymousClass5 implements b.i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f15324a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f15325b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f15326c;

        AnonymousClass5(CampaignEx campaignEx, boolean z, int i2) {
            this.f15324a = campaignEx;
            this.f15325b = z;
            this.f15326c = i2;
        }

        @Override // com.mbridge.msdk.reward.adapter.b.i
        public final void a(final String str, final String str2, final String str3, String str4) {
            try {
                com.mbridge.msdk.reward.c.a.a(this.f15324a, c.this.f15280l, "resource download success is tpl :" + this.f15325b, c.this.f15281m, c.this.z, str3, this.f15324a.getRequestIdNotice(), System.currentTimeMillis() - c.this.O);
            } catch (Exception unused) {
            }
            c.this.f15275g = true;
            if (!c.this.f15274f || c.this.f15276h || c.this.M == null) {
                return;
            }
            synchronized (c.this.f15272d) {
                if (c.this.f15276h) {
                    return;
                }
                c.this.f15276h = true;
                c.this.M.post(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.c.5.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.m.f15268a.a(c.this.G, c.this.M, c.this.y, c.this.z, str3, AnonymousClass5.this.f15324a.getRequestIdNotice(), str, str2, AnonymousClass5.this.f15324a.getCMPTEntryUrl(), c.this.x, AnonymousClass5.this.f15324a, c.this.F, com.mbridge.msdk.videocommon.download.g.a().b(AnonymousClass5.this.f15324a.getCMPTEntryUrl()), str2, c.this.v, new b.j() { // from class: com.mbridge.msdk.reward.adapter.c.5.1.1
                            @Override // com.mbridge.msdk.reward.adapter.b.j
                            public final void a(String str5, String str6, String str7, String str8, String str9, a.C0306a c0306a) {
                                try {
                                    com.mbridge.msdk.reward.c.a.a(AnonymousClass5.this.f15324a, c.this.f15280l, "preload template success is tpl :" + AnonymousClass5.this.f15325b, c.this.f15281m, c.this.z, str3, AnonymousClass5.this.f15324a.getRequestIdNotice(), System.currentTimeMillis() - c.this.O);
                                } catch (Exception unused2) {
                                }
                                if (c.this.a(c.this.F, AnonymousClass5.this.f15325b, AnonymousClass5.this.f15326c)) {
                                    c.a(c.this, c.this.f15281m, c.this.Q, c.this.R, c.this.z);
                                    if (c.this.M != null) {
                                        c.this.M.removeMessages(5);
                                    }
                                    if (c.this.u == null || c.this.f15277i) {
                                        return;
                                    }
                                    c.this.f15277i = true;
                                    c.this.u.a(c.this.F);
                                    return;
                                }
                                c.a(c.this, str7, c.this.Q, c.this.z);
                                if (c.this.M != null) {
                                    c.this.M.removeMessages(5);
                                }
                                if (c.this.u == null || c.this.f15278j) {
                                    return;
                                }
                                c.this.f15278j = true;
                                com.mbridge.msdk.foundation.entity.e eVar = new com.mbridge.msdk.foundation.entity.e(8, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                                if (c.this.Q != null && c.this.Q.size() > 0) {
                                    try {
                                        com.mbridge.msdk.reward.c.a.a((CampaignEx) c.this.Q.get(0), c.this.f15280l, eVar, c.this.f15281m, c.this.z, str8, AnonymousClass5.this.f15324a.getRequestIdNotice());
                                    } catch (Exception unused3) {
                                    }
                                }
                                c.this.u.a(c.this.Q, eVar.d());
                            }

                            @Override // com.mbridge.msdk.reward.adapter.b.j
                            public final void a(String str5, String str6, String str7, String str8, String str9, a.C0306a c0306a, com.mbridge.msdk.foundation.entity.e eVar) {
                                c.a(c.this, str7, c.this.Q, c.this.z);
                                try {
                                    com.mbridge.msdk.reward.c.a.a(AnonymousClass5.this.f15324a, c.this.f15280l, "preload template failed is tpl :" + AnonymousClass5.this.f15325b + " " + eVar.d(), c.this.f15281m, c.this.z, str3, AnonymousClass5.this.f15324a.getRequestIdNotice(), System.currentTimeMillis() - c.this.O);
                                } catch (Exception unused2) {
                                }
                                if (c.this.M != null) {
                                    c.this.M.removeMessages(5);
                                }
                                if (c.this.u == null || c.this.f15278j) {
                                    return;
                                }
                                c.this.f15278j = true;
                                if (c.this.Q != null && c.this.Q.size() > 0) {
                                    eVar.b("errorCode: 3303 errorMessage: tpl temp preload failed: " + eVar.d());
                                    com.mbridge.msdk.reward.c.a.a((CampaignEx) c.this.Q.get(0), c.this.f15280l, eVar, c.this.f15281m, c.this.z, str8, AnonymousClass5.this.f15324a.getRequestIdNotice());
                                }
                                c.this.u.a(c.this.Q, eVar.d());
                            }
                        }, false);
                    }
                });
            }
        }

        @Override // com.mbridge.msdk.reward.adapter.b.i
        public final void a(String str, String str2, String str3, String str4, com.mbridge.msdk.foundation.entity.e eVar) {
            if (this.f15324a.getRsIgnoreCheckRule() != null && this.f15324a.getRsIgnoreCheckRule().size() > 0) {
                if (this.f15324a.getRsIgnoreCheckRule().contains(3)) {
                    aa.b("RewardMVVideoAdapter", "tpl download fail but hit ignoreCheckRule");
                    return;
                } else if (this.f15324a.getCMPTEntryUrl().equals(this.f15324a.getendcard_url()) && this.f15324a.getRsIgnoreCheckRule().contains(2)) {
                    aa.b("RewardMVVideoAdapter", "endcard download fail but hit ignoreCheckRule at 3203");
                    return;
                }
            }
            c cVar = c.this;
            c.a(cVar, str2, cVar.Q, c.this.z);
            c.this.f15275g = false;
            if (c.this.Q.get(0) != null && c.this.Q.size() > 0) {
                try {
                    com.mbridge.msdk.reward.c.a.a((CampaignEx) c.this.Q.get(0), c.this.f15280l, "resource download failed: " + eVar.d() + " is tpl: " + this.f15325b, c.this.f15281m, c.this.z, str3, ((CampaignEx) c.this.Q.get(0)).getRequestIdNotice(), System.currentTimeMillis() - c.this.O);
                } catch (Exception unused) {
                }
            }
            if (c.this.M != null) {
                c.this.M.removeMessages(5);
            }
            if (c.this.u == null || c.this.f15278j) {
                return;
            }
            c.this.f15278j = true;
            if (c.this.Q != null && c.this.Q.size() > 0) {
                eVar.b("errorCode: 3203 errorMessage: tpl temp resource download failed");
                com.mbridge.msdk.reward.c.a.a((CampaignEx) c.this.Q.get(0), c.this.f15280l, eVar, c.this.f15281m, c.this.z, str3, this.f15324a.getRequestIdNotice());
            }
            c.this.u.a(c.this.Q, eVar.d());
        }
    }

    private void a(CampaignUnit campaignUnit, String str) {
        ArrayList<CampaignEx> ads;
        int l2;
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
                    l2 = af.l(campaignEx.getMof_template_url());
                } else {
                    l2 = af.l(campaignEx.getRewardTemplateMode().e());
                }
                if (l2 != 0) {
                    hashMap.put(MBridgeConstans.DYNAMIC_VIEW_KEY_DY_VIEW, l2 + "");
                }
            }
            if (ads.size() > 1) {
                m.a().b("m_campaign_filtered", this.f15271c, hashMap);
            } else {
                m.a().a("m_campaign_filtered", this.f15271c, hashMap);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public final void e(boolean z) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList;
        if (z || (copyOnWriteArrayList = this.F) == null || copyOnWriteArrayList.size() <= 0) {
            return;
        }
        com.mbridge.msdk.videocommon.a.a.a().a(this.f15281m, this.F);
    }

    public final void f(boolean z) {
        if (z) {
            List<CampaignEx> list = this.R;
            if (list == null || list.size() <= 0) {
                return;
            }
            for (CampaignEx campaignEx : this.R) {
                if (campaignEx != null) {
                    campaignEx.setLoadTimeoutState(0);
                    if (campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx.getRewardTemplateMode().e())) {
                        i.a().d(this.f15281m + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().e(), false);
                    }
                }
            }
            com.mbridge.msdk.videocommon.a.a.a().a(this.f15281m, this.R, "load_timeout", 0);
            return;
        }
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.F;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return;
        }
        Iterator<CampaignEx> it = this.F.iterator();
        while (it.hasNext()) {
            CampaignEx next = it.next();
            if (next != null) {
                next.setLoadTimeoutState(0);
                if (next.getRewardTemplateMode() != null && !TextUtils.isEmpty(next.getRewardTemplateMode().e())) {
                    i.a().d(this.f15281m + "_" + next.getRequestId() + "_" + next.getRewardTemplateMode().e(), false);
                }
            }
        }
        com.mbridge.msdk.videocommon.a.a.a().a(this.f15281m, this.F, "load_timeout", 0);
    }

    public final boolean g(boolean z) {
        if (z) {
            List<CampaignEx> list = this.R;
            if (list == null || list.size() <= 0) {
                return false;
            }
            for (CampaignEx campaignEx : this.R) {
                if (campaignEx != null) {
                    campaignEx.setLoadTimeoutState(1);
                    if (campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx.getRewardTemplateMode().e())) {
                        i.a().d(this.f15281m + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().e(), true);
                    }
                }
            }
            com.mbridge.msdk.videocommon.a.a.a().a(this.f15281m, this.R, "load_timeout", 1);
            return true;
        }
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.F;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return false;
        }
        Iterator<CampaignEx> it = this.F.iterator();
        while (it.hasNext()) {
            CampaignEx next = it.next();
            if (next != null) {
                next.setLoadTimeoutState(1);
                if (next.getRewardTemplateMode() != null && !TextUtils.isEmpty(next.getRewardTemplateMode().e())) {
                    i.a().d(this.f15281m + "_" + next.getRequestId() + "_" + next.getRewardTemplateMode().e(), true);
                }
            }
        }
        com.mbridge.msdk.videocommon.a.a.a().a(this.f15281m, this.F, "load_timeout", 1);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005d A[Catch: Exception -> 0x00ba, TryCatch #0 {Exception -> 0x00ba, blocks: (B:48:0x0002, B:50:0x0008, B:52:0x0011, B:3:0x0027, B:5:0x002d, B:6:0x003b, B:8:0x0041, B:10:0x004a, B:12:0x0050, B:13:0x0057, B:15:0x005d, B:18:0x0065, B:24:0x0083, B:26:0x0089, B:27:0x008d, B:29:0x0093, B:32:0x009b, B:37:0x00a7), top: B:47:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0093 A[Catch: Exception -> 0x00ba, TryCatch #0 {Exception -> 0x00ba, blocks: (B:48:0x0002, B:50:0x0008, B:52:0x0011, B:3:0x0027, B:5:0x002d, B:6:0x003b, B:8:0x0041, B:10:0x004a, B:12:0x0050, B:13:0x0057, B:15:0x005d, B:18:0x0065, B:24:0x0083, B:26:0x0089, B:27:0x008d, B:29:0x0093, B:32:0x009b, B:37:0x00a7), top: B:47:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x002d A[Catch: Exception -> 0x00ba, TryCatch #0 {Exception -> 0x00ba, blocks: (B:48:0x0002, B:50:0x0008, B:52:0x0011, B:3:0x0027, B:5:0x002d, B:6:0x003b, B:8:0x0041, B:10:0x004a, B:12:0x0050, B:13:0x0057, B:15:0x005d, B:18:0x0065, B:24:0x0083, B:26:0x0089, B:27:0x008d, B:29:0x0093, B:32:0x009b, B:37:0x00a7), top: B:47:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0041 A[Catch: Exception -> 0x00ba, TryCatch #0 {Exception -> 0x00ba, blocks: (B:48:0x0002, B:50:0x0008, B:52:0x0011, B:3:0x0027, B:5:0x002d, B:6:0x003b, B:8:0x0041, B:10:0x004a, B:12:0x0050, B:13:0x0057, B:15:0x005d, B:18:0x0065, B:24:0x0083, B:26:0x0089, B:27:0x008d, B:29:0x0093, B:32:0x009b, B:37:0x00a7), top: B:47:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(java.lang.String r11, java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r12, java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r13) {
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
            com.mbridge.msdk.videocommon.a.a r4 = com.mbridge.msdk.videocommon.a.a.a()     // Catch: java.lang.Exception -> Lba
            if (r4 == 0) goto L3b
            com.mbridge.msdk.videocommon.a.a r4 = com.mbridge.msdk.videocommon.a.a.a()     // Catch: java.lang.Exception -> Lba
            r4.b(r11, r0)     // Catch: java.lang.Exception -> Lba
            com.mbridge.msdk.videocommon.a.a r0 = com.mbridge.msdk.videocommon.a.a.a()     // Catch: java.lang.Exception -> Lba
            r0.b(r11)     // Catch: java.lang.Exception -> Lba
        L3b:
            com.mbridge.msdk.videocommon.a.a r0 = com.mbridge.msdk.videocommon.a.a.a()     // Catch: java.lang.Exception -> Lba
            if (r0 == 0) goto L48
            com.mbridge.msdk.videocommon.a.a r0 = com.mbridge.msdk.videocommon.a.a.a()     // Catch: java.lang.Exception -> Lba
            r0.b(r11, r2)     // Catch: java.lang.Exception -> Lba
        L48:
            if (r12 == 0) goto L81
            int r0 = r12.size()     // Catch: java.lang.Exception -> Lba
            if (r0 <= 0) goto L81
            com.mbridge.msdk.reward.b.a.a(r1, r3)     // Catch: java.lang.Exception -> Lba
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
            com.mbridge.msdk.foundation.same.a.d.a(r1, r2, r3, r4, r6, r8)     // Catch: java.lang.Exception -> Lba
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
            com.mbridge.msdk.foundation.same.a.d.b(r0, r13)     // Catch: java.lang.Exception -> Lba
            goto L8d
        La7:
            com.mbridge.msdk.foundation.same.a.d.b(r11)     // Catch: java.lang.Exception -> Lba
            com.mbridge.msdk.foundation.controller.b r11 = com.mbridge.msdk.foundation.controller.b.d()     // Catch: java.lang.Exception -> Lba
            android.content.Context r11 = r11.g()     // Catch: java.lang.Exception -> Lba
            com.mbridge.msdk.foundation.db.b r11 = com.mbridge.msdk.foundation.db.b.a(r11)     // Catch: java.lang.Exception -> Lba
            r11.a()     // Catch: java.lang.Exception -> Lba
            goto Lc2
        Lba:
            r11 = move-exception
            boolean r12 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r12 == 0) goto Lc2
            r11.printStackTrace()
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.c.a(java.lang.String, java.util.List, java.util.List):void");
    }

    private void b(CampaignEx campaignEx) {
        try {
            com.mbridge.msdk.videocommon.a.a a2 = com.mbridge.msdk.videocommon.a.a.a();
            if (a2 != null) {
                a2.a(campaignEx);
            }
        } catch (Throwable th) {
            aa.b("RewardMVVideoAdapter", th.getMessage(), th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x0188, code lost:
    
        if (com.mbridge.msdk.foundation.tools.ak.a(r4.getVideoUrlEncode()) != false) goto L85;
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> a(com.mbridge.msdk.foundation.entity.CampaignUnit r12) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.c.a(com.mbridge.msdk.foundation.entity.CampaignUnit):java.util.concurrent.CopyOnWriteArrayList");
    }

    private void a(final CampaignUnit campaignUnit, List<CampaignEx> list) {
        com.mbridge.msdk.foundation.same.f.b.a().execute(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.c.6
            @Override // java.lang.Runnable
            public final void run() {
                k.a(com.mbridge.msdk.foundation.db.h.a(c.this.f15280l)).b();
                CampaignUnit campaignUnit2 = campaignUnit;
                if (campaignUnit2 == null || campaignUnit2.getAds() == null || campaignUnit.getAds().size() <= 0) {
                    return;
                }
                c.a(c.this, campaignUnit.getAds());
            }
        });
    }

    private void b(List<CampaignEx> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    this.f15283o += list.size();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        com.mbridge.msdk.videocommon.d.c cVar = this.v;
        if (cVar == null || this.f15283o > cVar.v()) {
            this.f15283o = 0;
        }
        if (ak.b(this.f15281m)) {
            com.mbridge.msdk.reward.b.a.a(this.f15281m, this.f15283o);
        }
    }

    private int i() {
        try {
            int a2 = ak.b(this.f15281m) ? com.mbridge.msdk.reward.b.a.a(this.f15281m) : 0;
            com.mbridge.msdk.videocommon.d.c cVar = this.v;
            if (cVar == null) {
                return 0;
            }
            if (a2 > cVar.v()) {
                return 0;
            }
            return a2;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        try {
            if (ak.b(this.f15281m)) {
                com.mbridge.msdk.reward.b.a.a(this.f15281m, 0);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private String k() {
        try {
            return ak.b(com.mbridge.msdk.reward.b.a.f15381f) ? com.mbridge.msdk.reward.b.a.f15381f : "";
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    private void b(String str) {
        if (ak.b(str)) {
            com.mbridge.msdk.reward.b.a.f15381f = str;
        }
    }

    private void l() {
        try {
            if (com.mbridge.msdk.foundation.same.a.d.f13646a == null || com.mbridge.msdk.foundation.same.a.d.f13646a.size() <= 0) {
                return;
            }
            com.mbridge.msdk.foundation.same.a.d.f13646a.clear();
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    private void m() {
        try {
            com.mbridge.msdk.foundation.db.j.a(com.mbridge.msdk.foundation.db.h.a(this.f15280l)).a(this.f15281m);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    private boolean c(CampaignEx campaignEx) {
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

    public final void a(List<CampaignEx> list) {
        this.R = list;
    }

    public final CopyOnWriteArrayList<CampaignEx> e() {
        return this.F;
    }

    public final void a(int i2, int i3, int i4) {
        this.B = i2;
        this.C = i3;
        this.D = i4;
    }

    public final void a(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return;
        }
        String str = map.get("bid_token");
        if (this.v != null && TextUtils.isEmpty(str)) {
            int b2 = this.v.b() * 1000;
            List<CampaignEx> list = this.R;
            if (list != null && list.size() > 0) {
                if (System.currentTimeMillis() - this.R.get(0).getTimestamp() < b2) {
                    a("hit ltorwc", 0);
                    return;
                }
            }
        }
        a(str, this.G, map);
    }

    /* compiled from: RewardMVVideoAdapter.java */
    public class e implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private String f15366b;

        /* renamed from: c, reason: collision with root package name */
        private Map<String, String> f15367c;

        public e(String str, Map<String, String> map) {
            this.f15366b = str;
            this.f15367c = map;
            map.put("bid_token", str);
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                c cVar = c.this;
                cVar.f15287s = af.b(cVar.f15280l, c.this.f15281m);
                if (c.this.L) {
                    return;
                }
                if (c.this.J != null && c.this.M != null) {
                    c.this.M.removeCallbacks(c.this.J);
                }
                c.this.K = true;
                if (c.this.M != null) {
                    Message obtainMessage = c.this.M.obtainMessage();
                    obtainMessage.obj = this.f15367c;
                    obtainMessage.what = 1;
                    c.this.M.sendMessage(obtainMessage);
                }
                if (TextUtils.isEmpty(c.this.f15287s)) {
                    return;
                }
                aa.d("RewardMVVideoAdapter", "excludeId : " + c.this.f15287s);
            } catch (Exception e2) {
                aa.d("RewardMVVideoAdapter", e2.getMessage());
            }
        }
    }

    /* compiled from: RewardMVVideoAdapter.java */
    public class d implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private String f15363b;

        /* renamed from: c, reason: collision with root package name */
        private Map<String, String> f15364c;

        public d(String str, Map<String, String> map) {
            this.f15363b = str;
            this.f15364c = map;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (c.this.K) {
                    return;
                }
                c.this.L = true;
                if (c.this.M != null) {
                    Message obtainMessage = c.this.M.obtainMessage();
                    obtainMessage.obj = this.f15363b;
                    obtainMessage.what = 2;
                    c.this.M.sendMessage(obtainMessage);
                }
            } catch (Exception e2) {
                aa.d("RewardMVVideoAdapter", e2.getMessage());
            }
        }
    }

    private void b(String str, boolean z, Map<String, String> map) {
        com.mbridge.msdk.foundation.same.f.b.g().execute(new e(str, map));
        if (this.M != null) {
            d dVar = new d(str, map);
            this.J = dVar;
            this.M.postDelayed(dVar, 90000L);
            return;
        }
        a(str, z, map);
    }

    static /* synthetic */ void a(c cVar, String str, List list, List list2, boolean z) {
        com.mbridge.msdk.foundation.db.f.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.b.d().g())).a(str, (List<CampaignEx>) list, (List<CampaignEx>) list2, z);
        if (list2 != null && list2.size() > 0) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                CampaignEx campaignEx = (CampaignEx) it.next();
                if (campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx.getRewardTemplateMode().e())) {
                    com.mbridge.msdk.videocommon.a.b(str + "_" + campaignEx.getId() + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().e());
                    com.mbridge.msdk.videocommon.a.b(campaignEx.getAdType(), campaignEx);
                }
            }
        }
        if (z) {
            cVar.a(str, (List<CampaignEx>) list, (List<CampaignEx>) list2);
        }
        if (list == null || list.size() <= 0) {
            return;
        }
        try {
            CampaignEx campaignEx2 = (CampaignEx) list.get(0);
            new com.mbridge.msdk.reward.a.a(str, cVar.y).a(campaignEx2.getLocalRequestId(), campaignEx2.getRequestId(), 1, campaignEx2.getEcppv());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    static /* synthetic */ void a(c cVar, String str, List list, boolean z) {
        if (TextUtils.isEmpty(str) || list == null || list.size() <= 0) {
            return;
        }
        com.mbridge.msdk.foundation.db.f.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.b.d().g())).a(str, (List<CampaignEx>) list, z);
    }

    static /* synthetic */ void a(c cVar, WindVaneWebView windVaneWebView, String str, CampaignEx campaignEx, List list, String str2, String str3, com.mbridge.msdk.videocommon.d.c cVar2, String str4) {
        j jVar;
        try {
            a.C0306a c0306a = new a.C0306a();
            WindVaneWebView windVaneWebView2 = new WindVaneWebView(com.mbridge.msdk.foundation.controller.b.d().g());
            c0306a.a(windVaneWebView2);
            if (list != null && list.size() > 0) {
                jVar = new j(null, campaignEx, list);
            } else {
                jVar = new j(null, campaignEx);
            }
            j jVar2 = jVar;
            jVar2.a(cVar.x);
            jVar2.a(str3);
            jVar2.a(cVar2);
            jVar2.d(cVar.G);
            RunnableC0287c runnableC0287c = cVar.new RunnableC0287c(windVaneWebView, str3, campaignEx, list, str2, str3, cVar2, cVar.x, cVar);
            windVaneWebView2.setWebViewListener(new f(windVaneWebView, str, str3, c0306a, campaignEx, cVar, runnableC0287c, cVar.M));
            windVaneWebView2.setObject(jVar2);
            windVaneWebView2.loadUrl(str2);
            cVar.M.postDelayed(runnableC0287c, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        } catch (Throwable th) {
            aa.a("RewardMVVideoAdapter", th.getMessage());
        }
    }

    static /* synthetic */ void a(c cVar, String str, CampaignEx campaignEx, String str2, String str3, com.mbridge.msdk.videocommon.d.c cVar2) {
        j jVar;
        try {
            a.C0306a c0306a = new a.C0306a();
            WindVaneWebView windVaneWebView = new WindVaneWebView(com.mbridge.msdk.foundation.controller.b.d().g());
            c0306a.a(windVaneWebView);
            String b2 = com.mbridge.msdk.video.bt.a.c.a().b();
            c0306a.a(b2);
            CampaignUnit campaignUnit = cVar.E;
            if (campaignUnit != null && campaignUnit.getAds() != null && cVar.E.getAds().size() > 0) {
                jVar = new j(null, campaignEx, cVar.E.getAds());
            } else {
                jVar = new j(null, campaignEx);
            }
            j jVar2 = jVar;
            jVar2.a(cVar.x);
            jVar2.a(str3);
            jVar2.c(b2);
            jVar2.a(cVar2);
            jVar2.d(cVar.G);
            b bVar = cVar.new b(str3, campaignEx, str2, str3, cVar2, cVar.x, cVar);
            windVaneWebView.setWebViewListener(new a(str, str3, c0306a, campaignEx, cVar, bVar, cVar.M));
            windVaneWebView.setObject(jVar2);
            windVaneWebView.loadUrl(str2);
            cVar.M.postDelayed(bVar, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        } catch (Throwable th) {
            aa.a("RewardMVVideoAdapter", th.getMessage());
        }
    }

    static /* synthetic */ void a(c cVar, String str, String str2) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList;
        try {
            if (cVar.w != null && !TextUtils.isEmpty(str2)) {
                Iterator<CampaignEx> it = cVar.w.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    CampaignEx next = it.next();
                    if (next != null) {
                        String videoUrlEncode = next.getVideoUrlEncode();
                        if (!TextUtils.isEmpty(videoUrlEncode) && str2.equals(videoUrlEncode)) {
                            cVar.w.remove(next);
                            cVar.b(next);
                            break;
                        }
                        String str3 = next.getendcard_url();
                        if (!TextUtils.isEmpty(str3) && str2.equals(str3)) {
                            cVar.w.remove(next);
                            cVar.b(next);
                            break;
                        }
                        CampaignEx.c rewardTemplateMode = next.getRewardTemplateMode();
                        if (rewardTemplateMode != null) {
                            List<CampaignEx.c.a> f2 = rewardTemplateMode.f();
                            if (f2 != null) {
                                Iterator<CampaignEx.c.a> it2 = f2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    CampaignEx.c.a next2 = it2.next();
                                    if (next2 != null && next2.f13501b != null && next2.f13501b.contains(str2)) {
                                        cVar.w.remove(next);
                                        cVar.b(next);
                                        break;
                                    }
                                }
                            }
                            String e2 = rewardTemplateMode.e();
                            if (!TextUtils.isEmpty(e2) && str2.equals(e2)) {
                                cVar.w.remove(next);
                                cVar.b(next);
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                if (cVar.u == null || (copyOnWriteArrayList = cVar.w) == null || copyOnWriteArrayList.size() != 0) {
                    return;
                }
                Handler handler = cVar.M;
                if (handler != null) {
                    handler.removeMessages(5);
                }
                cVar.a(str, 1);
                cVar.u.a(cVar.w, str);
                return;
            }
            if (cVar.u != null) {
                Handler handler2 = cVar.M;
                if (handler2 != null) {
                    handler2.removeMessages(5);
                }
                cVar.a(str, 1);
                cVar.u.a(cVar.w, str);
            }
        } catch (Throwable th) {
            aa.b("RewardMVVideoAdapter", th.getMessage(), th);
            try {
                if (cVar.u != null) {
                    Handler handler3 = cVar.M;
                    if (handler3 != null) {
                        handler3.removeMessages(5);
                    }
                    cVar.a(str, 1);
                }
            } catch (Throwable th2) {
                aa.b("RewardMVVideoAdapter", th2.getMessage(), th2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0078 A[Catch: Exception -> 0x008c, TryCatch #0 {Exception -> 0x008c, blocks: (B:34:0x0004, B:4:0x0017, B:7:0x003f, B:9:0x0044, B:11:0x004a, B:25:0x0066, B:26:0x0069, B:27:0x0072, B:29:0x0078, B:30:0x007d, B:32:0x006d), top: B:33:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ void a(com.mbridge.msdk.reward.adapter.c r6, java.util.Map r7, com.mbridge.msdk.foundation.entity.CampaignUnit r8, boolean r9, int r10, int r11, java.lang.String r12) {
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
            int r5 = r6.f15285q     // Catch: java.lang.Exception -> L8c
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
            com.mbridge.msdk.foundation.same.report.m r6 = com.mbridge.msdk.foundation.same.report.m.a()     // Catch: java.lang.Exception -> L8c
            java.util.ArrayList r8 = r8.getAds()     // Catch: java.lang.Exception -> L8c
            r6.a(r7, r8, r2)     // Catch: java.lang.Exception -> L8c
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
            java.lang.String r6 = r6.I     // Catch: java.lang.Exception -> L8c
            r2.put(r8, r6)     // Catch: java.lang.Exception -> L8c
            com.mbridge.msdk.foundation.same.report.m r6 = com.mbridge.msdk.foundation.same.report.m.a()     // Catch: java.lang.Exception -> L8c
            r6.a(r7, r1, r2)     // Catch: java.lang.Exception -> L8c
            goto L94
        L8c:
            r6 = move-exception
            boolean r7 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r7 == 0) goto L94
            r6.printStackTrace()
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.c.a(com.mbridge.msdk.reward.adapter.c, java.util.Map, com.mbridge.msdk.foundation.entity.CampaignUnit, boolean, int, int, java.lang.String):void");
    }

    static /* synthetic */ void a(c cVar, CampaignUnit campaignUnit) {
        cVar.E = campaignUnit;
        CopyOnWriteArrayList<CampaignEx> a2 = cVar.a(campaignUnit);
        new com.mbridge.msdk.reward.a.a(cVar.f15281m, cVar.y).a(a2, cVar.I, cVar, cVar.f15281m);
        cVar.a(a2, true);
    }

    static /* synthetic */ void a(c cVar, List list) {
        if (cVar.f15280l == null || list == null || list.size() == 0) {
            return;
        }
        k a2 = k.a(com.mbridge.msdk.foundation.db.h.a(cVar.f15280l));
        for (int i2 = 0; i2 < list.size(); i2++) {
            CampaignEx campaignEx = (CampaignEx) list.get(i2);
            if (campaignEx != null && a2 != null && !a2.a(campaignEx.getId())) {
                com.mbridge.msdk.foundation.entity.g gVar = new com.mbridge.msdk.foundation.entity.g();
                gVar.a(campaignEx.getId());
                gVar.a(campaignEx.getFca());
                gVar.b(campaignEx.getFcb());
                gVar.d(0);
                gVar.c(0);
                gVar.a(System.currentTimeMillis());
                a2.a(gVar);
            }
        }
    }
}
