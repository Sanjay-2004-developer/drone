package com.mbridge.msdk.splash.c;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.work.WorkRequest;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.ak;
import com.mbridge.msdk.foundation.tools.k;
import com.mbridge.msdk.splash.a.c;
import com.mbridge.msdk.splash.c.a;
import com.mbridge.msdk.splash.c.e;
import com.mbridge.msdk.splash.view.MBSplashView;
import com.mbridge.msdk.videocommon.download.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: SplashLoadManager.java */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private static String f15594a = "SplashLoadManager";

    /* renamed from: b, reason: collision with root package name */
    private String f15595b;

    /* renamed from: c, reason: collision with root package name */
    private String f15596c;

    /* renamed from: d, reason: collision with root package name */
    private long f15597d;

    /* renamed from: e, reason: collision with root package name */
    private long f15598e;

    /* renamed from: f, reason: collision with root package name */
    private com.mbridge.msdk.splash.d.b f15599f;

    /* renamed from: h, reason: collision with root package name */
    private MBSplashView f15601h;

    /* renamed from: i, reason: collision with root package name */
    private h f15602i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f15603j;

    /* renamed from: k, reason: collision with root package name */
    private int f15604k;

    /* renamed from: l, reason: collision with root package name */
    private int f15605l;

    /* renamed from: m, reason: collision with root package name */
    private int f15606m;

    /* renamed from: n, reason: collision with root package name */
    private String f15607n;

    /* renamed from: o, reason: collision with root package name */
    private int f15608o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f15609p;

    /* renamed from: q, reason: collision with root package name */
    private volatile boolean f15610q;

    /* renamed from: r, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.listener.a f15611r;

    /* renamed from: s, reason: collision with root package name */
    private g.d f15612s;
    private String t;
    private int u;
    private List<CampaignEx> w;
    private int x;
    private String v = "";
    private Handler y = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.splash.c.c.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            int i2 = message.what;
            if (i2 == 1) {
                Object obj = message.obj;
                int i3 = message.arg1;
                if (obj instanceof CampaignEx) {
                    CampaignEx campaignEx = (CampaignEx) obj;
                    c.this.a(g.a().b(campaignEx.getAdZip()), campaignEx, i3);
                    return;
                }
                return;
            }
            if (i2 != 2) {
                if (i2 != 3) {
                    return;
                }
                Object obj2 = message.obj;
                if (obj2 instanceof CampaignEx) {
                    c cVar = c.this;
                    cVar.b((CampaignEx) obj2, cVar.f15608o);
                    return;
                }
                return;
            }
            Object obj3 = message.obj;
            try {
                if (obj3 instanceof Bundle) {
                    String string = ((Bundle) obj3).getString(NotificationCompat.CATEGORY_MESSAGE);
                    CampaignEx campaignEx2 = (CampaignEx) ((Bundle) obj3).getSerializable("campaignex");
                    com.mbridge.msdk.foundation.entity.e eVar = new com.mbridge.msdk.foundation.entity.e(6, string);
                    c cVar2 = c.this;
                    cVar2.a(eVar, cVar2.f15607n, c.this.f15608o, campaignEx2);
                }
            } catch (Exception e2) {
                com.mbridge.msdk.foundation.entity.e eVar2 = new com.mbridge.msdk.foundation.entity.e(6, e2.getMessage());
                c cVar3 = c.this;
                cVar3.a(eVar2, cVar3.f15607n, c.this.f15608o, (CampaignEx) null);
            }
        }
    };
    private Runnable z = new Runnable() { // from class: com.mbridge.msdk.splash.c.c.2
        @Override // java.lang.Runnable
        public final void run() {
            com.mbridge.msdk.foundation.entity.e eVar = new com.mbridge.msdk.foundation.entity.e(2, "load timeout");
            c cVar = c.this;
            cVar.a(eVar, cVar.f15607n, c.this.f15608o, (CampaignEx) null);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    private Context f15600g = com.mbridge.msdk.foundation.controller.b.d().g();

    public c(String str, String str2, long j2) {
        this.f15596c = str;
        this.f15595b = str2;
        this.f15598e = j2;
    }

    public final void a(h hVar) {
        this.f15602i = hVar;
    }

    public final void a(MBSplashView mBSplashView) {
        this.f15601h = mBSplashView;
    }

    public final void a(boolean z) {
        this.f15603j = z;
    }

    public final void a(int i2) {
        this.f15604k = i2;
    }

    public final void a(int i2, int i3) {
        this.f15606m = i2;
        this.f15605l = i3;
    }

    public final void b(int i2) {
        this.x = i2;
    }

    public final String a() {
        return this.v;
    }

    public final String b() {
        return com.mbridge.msdk.foundation.same.b.a(this.w);
    }

    public final void a(String str, int i2) {
        this.f15610q = false;
        this.f15607n = str;
        this.f15608o = i2;
        CampaignEx a2 = b.a(this.f15601h, this.f15596c, this.f15595b, str, this.f15603j, this.f15604k, false, false);
        long timestamp = a2 != null ? a2.getTimestamp() : 0L;
        if (this.f15602i.n() == 1 && i2 != 1 && a2 != null) {
            a(a2, i2);
            return;
        }
        this.f15609p = true;
        if (i2 == 1) {
            List<Integer> s2 = this.f15602i.s();
            if (s2 != null && s2.size() > 0) {
                this.f15597d = s2.get(0).intValue() * 1000;
            } else {
                this.f15597d = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
            }
        } else {
            long j2 = this.f15598e;
            if (j2 <= 0) {
                this.f15597d = this.f15602i.o();
            } else {
                this.f15597d = j2;
            }
        }
        if (this.f15602i == null || timestamp <= 0 || !TextUtils.isEmpty(str)) {
            a(this.f15597d);
            a(this.f15600g, str, i2);
            return;
        }
        if (System.currentTimeMillis() - timestamp > this.f15602i.x() * 1000) {
            a(this.f15597d);
            a(this.f15600g, str, i2);
        } else {
            a(a2, i2);
        }
    }

    private void a(long j2) {
        this.y.postDelayed(this.z, j2);
    }

    private void a(Context context, final String str, final int i2) {
        try {
            if (context == null) {
                a(new com.mbridge.msdk.foundation.entity.e(0, "Context is null"), str, i2, (CampaignEx) null);
                return;
            }
            if (ak.a(this.f15595b)) {
                a(new com.mbridge.msdk.foundation.entity.e(0, "UnitId is null"), str, i2, (CampaignEx) null);
                return;
            }
            com.mbridge.msdk.foundation.same.net.h.d a2 = a(i2, this.t);
            if (a2 == null) {
                a(new com.mbridge.msdk.foundation.entity.e(0, "Load param is null"), str, i2, (CampaignEx) null);
                return;
            }
            if (a2 != null && !TextUtils.isEmpty(str)) {
                a2.a("token", str);
            }
            String h2 = af.h(this.f15595b);
            if (!TextUtils.isEmpty(h2)) {
                a2.a("j", h2);
            }
            com.mbridge.msdk.splash.f.b bVar = new com.mbridge.msdk.splash.f.b(context);
            com.mbridge.msdk.splash.f.a aVar = new com.mbridge.msdk.splash.f.a(i2) { // from class: com.mbridge.msdk.splash.c.c.3
                @Override // com.mbridge.msdk.splash.f.a
                public final void a(CampaignUnit campaignUnit, int i3) {
                    try {
                        c cVar = c.this;
                        c.a(cVar, campaignUnit, i3, cVar.f15595b, str);
                        c.this.v = campaignUnit.getRequestId();
                        c.this.w = campaignUnit.getAds();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        c.this.a(new com.mbridge.msdk.foundation.entity.e(3, "Exception after load success"), str, i3, (campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() == 0) ? null : campaignUnit.getAds().get(0));
                        c.this.u = 0;
                    }
                }

                @Override // com.mbridge.msdk.splash.f.a
                public final void a(int i3, String str2) {
                    aa.d(c.f15594a, str2);
                    c.this.a(new com.mbridge.msdk.foundation.entity.e(3, str2), str, i2, (CampaignEx) null);
                    c.this.u = 0;
                }
            };
            aVar.a(str);
            aVar.setUnitId(this.f15595b);
            aVar.setPlacementId(this.f15596c);
            aVar.setAdType(297);
            bVar.choiceV3OrV5BySetting(1, a2, aVar, str);
        } catch (Exception e2) {
            e2.printStackTrace();
            a(new com.mbridge.msdk.foundation.entity.e(1, e2.getMessage()), str, i2, (CampaignEx) null);
            this.u = 0;
        }
    }

    private com.mbridge.msdk.foundation.same.net.h.d a(int i2, String str) {
        String h2 = com.mbridge.msdk.foundation.controller.b.d().h();
        String md5 = SameMD5.getMD5(com.mbridge.msdk.foundation.controller.b.d().h() + com.mbridge.msdk.foundation.controller.b.d().j());
        com.mbridge.msdk.foundation.same.net.h.d dVar = new com.mbridge.msdk.foundation.same.net.h.d();
        String a2 = com.mbridge.msdk.foundation.same.a.d.a(this.f15595b, "splash");
        String b2 = af.b(this.f15600g, this.f15595b);
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "app_id", h2);
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, MBridgeConstans.PROPERTIES_UNIT_ID, this.f15595b);
        if (!TextUtils.isEmpty(this.f15596c)) {
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, MBridgeConstans.PLACEMENT_ID, this.f15596c);
        }
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "sign", md5);
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "req_type", i2 + "");
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "ad_num", "1");
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "tnum", "1");
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "only_impression", "1");
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "ping_mode", "1");
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, com.mbridge.msdk.foundation.same.net.h.d.f13887b, a2);
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, com.mbridge.msdk.foundation.same.net.h.d.f13888c, b2);
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, com.mbridge.msdk.foundation.same.net.h.d.f13886a, str);
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "ad_type", "297");
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET, this.u + "");
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, CampaignUnit.JSON_KEY_UNIT_SIZE, this.f15606m + "x" + this.f15605l);
        return dVar;
    }

    public final void a(com.mbridge.msdk.splash.d.b bVar) {
        this.f15599f = bVar;
    }

    public final void c() {
        if (this.f15599f != null) {
            this.f15599f = null;
        }
        if (this.f15611r != null) {
            this.f15611r = null;
        }
        if (this.f15612s != null) {
            this.f15612s = null;
        }
    }

    private void a(CampaignEx campaignEx, int i2) {
        MBSplashView mBSplashView = this.f15601h;
        if (mBSplashView != null) {
            mBSplashView.setDynamicView(false);
        }
        if (campaignEx.isDynamicView()) {
            d(campaignEx, i2);
        }
        if (b.a(this.f15601h, campaignEx)) {
            b(campaignEx, i2);
        } else {
            c(campaignEx, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(CampaignEx campaignEx, int i2) {
        if (!b.a(this.f15601h, campaignEx) || this.f15610q) {
            return;
        }
        e();
        if (this.f15609p) {
            b.a(campaignEx, this.f15595b);
        }
        this.f15610q = true;
        com.mbridge.msdk.splash.d.b bVar = this.f15599f;
        if (bVar != null) {
            bVar.a(campaignEx, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.mbridge.msdk.foundation.entity.e eVar, String str, int i2, CampaignEx campaignEx) {
        if (this.f15609p) {
            this.f15609p = false;
            a(eVar, i2, str, campaignEx);
        } else {
            a(eVar, i2, campaignEx);
        }
    }

    private void a(com.mbridge.msdk.foundation.entity.e eVar, int i2, String str, CampaignEx campaignEx) {
        CampaignEx a2 = b.a(this.f15601h, this.f15596c, this.f15595b, str, this.f15603j, this.f15604k, true, false);
        if (a2 != null) {
            a(a2, i2);
        } else {
            a(eVar, i2, campaignEx);
        }
    }

    private void a(com.mbridge.msdk.foundation.entity.e eVar, int i2, CampaignEx campaignEx) {
        if (this.f15610q) {
            return;
        }
        e();
        this.f15610q = true;
        com.mbridge.msdk.splash.d.b bVar = this.f15599f;
        if (bVar != null) {
            bVar.a(eVar, i2, campaignEx);
        }
    }

    private void e() {
        this.y.removeCallbacks(this.z);
    }

    private void c(CampaignEx campaignEx, int i2) {
        this.f15601h.clearResState();
        if (!TextUtils.isEmpty(campaignEx.getAdZip())) {
            f(campaignEx, i2);
        }
        if (campaignEx.isDynamicView()) {
            return;
        }
        if (!TextUtils.isEmpty(campaignEx.getAdHtml())) {
            e(campaignEx, i2);
        }
        if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
            g(campaignEx, i2);
        }
        if (TextUtils.isEmpty(campaignEx.getImageUrl())) {
            return;
        }
        d(campaignEx, i2);
    }

    private void d(final CampaignEx campaignEx, final int i2) {
        b.a(this.f15601h, campaignEx, new com.mbridge.msdk.splash.view.nativeview.a() { // from class: com.mbridge.msdk.splash.c.c.4
            @Override // com.mbridge.msdk.splash.view.nativeview.a
            public final void a() {
                if (campaignEx.isDynamicView() && c.this.f15601h != null) {
                    c.this.f15601h.setImageReady(true);
                    c.b(c.this, campaignEx, i2);
                }
                c.this.b(campaignEx, i2);
            }

            @Override // com.mbridge.msdk.splash.view.nativeview.a
            public final void b() {
                if (!campaignEx.isDynamicView() || c.this.f15601h == null) {
                    return;
                }
                c.this.f15601h.setImageReady(false);
                com.mbridge.msdk.foundation.entity.e eVar = new com.mbridge.msdk.foundation.entity.e(4, "Image resource load faile");
                c cVar = c.this;
                cVar.a(eVar, cVar.f15607n, i2, campaignEx);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b6, code lost:
    
        if (r5 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00bd, code lost:
    
        if (r9.exists() == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c3, code lost:
    
        if (r9.isFile() == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c9, code lost:
    
        if (r9.canRead() == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00cb, code lost:
    
        r11.setAdHtml(r9.getAbsolutePath());
        a("file:////" + r9.getAbsolutePath(), r11, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e6, code lost:
    
        a(new com.mbridge.msdk.foundation.entity.e(4, "html file write failed"), r10.f15607n, r12, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009a, code lost:
    
        r5.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0098, code lost:
    
        if (r5 != null) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void e(com.mbridge.msdk.foundation.entity.CampaignEx r11, int r12) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.splash.c.c.e(com.mbridge.msdk.foundation.entity.CampaignEx, int):void");
    }

    private void f(final CampaignEx campaignEx, final int i2) {
        if (campaignEx.isDynamicView()) {
            k.a(campaignEx.getAdZip());
            return;
        }
        this.f15612s = new g.d() { // from class: com.mbridge.msdk.splash.c.c.5
            @Override // com.mbridge.msdk.videocommon.download.g.a
            public final void a(String str, String str2, boolean z) {
                Message obtain = Message.obtain();
                obtain.what = 1;
                obtain.obj = campaignEx;
                obtain.arg1 = i2;
                c.this.y.sendMessage(obtain);
            }

            @Override // com.mbridge.msdk.videocommon.download.g.a
            public final void a(String str, String str2) {
                com.mbridge.msdk.foundation.entity.e eVar = new com.mbridge.msdk.foundation.entity.e(6, str);
                c cVar = c.this;
                cVar.a(eVar, cVar.f15607n, i2, campaignEx);
                Message obtain = Message.obtain();
                obtain.what = 2;
                Bundle bundle = new Bundle();
                bundle.putSerializable("campaignex", campaignEx);
                bundle.putString(NotificationCompat.CATEGORY_MESSAGE, str);
                obtain.obj = bundle;
                c.this.y.sendMessage(obtain);
            }
        };
        HashMap hashMap = new HashMap();
        hashMap.put(MBridgeConstans.KEY_H3C, String.valueOf((campaignEx == null || campaignEx.getAabEntity() == null) ? 0 : campaignEx.getAabEntity().h3c));
        g.a().a(hashMap, campaignEx.getAdZip(), this.f15612s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, final CampaignEx campaignEx, final int i2) {
        e eVar;
        e.c cVar = new e.c();
        cVar.c(this.f15595b);
        cVar.b(this.f15596c);
        cVar.a(campaignEx);
        cVar.a(str);
        cVar.a(this.f15603j);
        cVar.a(this.f15604k);
        e.b bVar = new e.b() { // from class: com.mbridge.msdk.splash.c.c.7
            @Override // com.mbridge.msdk.splash.c.e.b
            public final void a() {
                if (campaignEx.isHasMBTplMark()) {
                    return;
                }
                c.c(c.this, campaignEx, i2);
            }

            @Override // com.mbridge.msdk.splash.c.e.b
            public final void a(String str2) {
                c.a(c.this, str2, i2, campaignEx);
            }

            @Override // com.mbridge.msdk.splash.c.e.b
            public final void a(int i3) {
                if (i3 == 1) {
                    c.c(c.this, campaignEx, i2);
                } else {
                    c.a(c.this, "readyState 2", i2, campaignEx);
                }
            }
        };
        eVar = e.a.f15668a;
        eVar.a(this.f15601h, cVar, bVar);
    }

    private void g(final CampaignEx campaignEx, int i2) {
        this.f15611r = new com.mbridge.msdk.videocommon.listener.a() { // from class: com.mbridge.msdk.splash.c.c.8
            @Override // com.mbridge.msdk.videocommon.listener.a
            public final void a(String str) {
                c.this.f15601h.setVideoReady(true);
                Message obtain = Message.obtain();
                obtain.obj = campaignEx;
                obtain.what = 3;
                c.this.y.sendMessage(obtain);
            }

            @Override // com.mbridge.msdk.videocommon.listener.a
            public final void a(String str, String str2) {
                c.this.f15601h.setVideoReady(false);
                com.mbridge.msdk.foundation.entity.e eVar = new com.mbridge.msdk.foundation.entity.e(4, str);
                c cVar = c.this;
                cVar.a(eVar, cVar.f15607n, c.this.f15608o, campaignEx);
                Message obtain = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putSerializable("campaignex", campaignEx);
                bundle.putString(NotificationCompat.CATEGORY_MESSAGE, str);
                obtain.obj = bundle;
                obtain.what = 2;
                c.this.y.sendMessage(obtain);
            }
        };
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        copyOnWriteArrayList.add(campaignEx);
        com.mbridge.msdk.videocommon.download.c.getInstance().createUnitCache(this.f15600g, this.f15595b, copyOnWriteArrayList, 297, this.f15611r);
        if (!com.mbridge.msdk.videocommon.download.c.getInstance().a(297, this.f15595b, campaignEx.isBidCampaign())) {
            com.mbridge.msdk.videocommon.download.c.getInstance().load(this.f15595b);
        } else {
            this.f15601h.setVideoReady(true);
            b(campaignEx, i2);
        }
    }

    static /* synthetic */ void a(c cVar, CampaignUnit campaignUnit, int i2, String str, String str2) {
        ArrayList arrayList;
        boolean z = true;
        CampaignEx campaignEx = null;
        if (campaignUnit == null || campaignUnit.getAds() == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            CampaignEx campaignEx2 = campaignUnit.getAds().get(0);
            campaignEx2.setCampaignUnitId(cVar.f15595b);
            cVar.t = campaignUnit.getSessionId();
            if (campaignEx2.getOfferType() != 99 && (!TextUtils.isEmpty(campaignEx2.getAdZip()) || !TextUtils.isEmpty(campaignEx2.getAdHtml()))) {
                if (af.b(campaignEx2)) {
                    campaignEx2.setRtinsType(af.c(cVar.f15600g, campaignEx2.getPackageName()) ? 1 : 2);
                }
                if (campaignEx2.getWtick() == 1 || !af.c(cVar.f15600g, campaignEx2.getPackageName())) {
                    arrayList.add(campaignEx2);
                } else if (af.b(campaignEx2)) {
                    arrayList.add(campaignEx2);
                } else {
                    af.a(cVar.f15595b, campaignEx2, com.mbridge.msdk.foundation.same.a.w);
                }
            }
        }
        if (arrayList == null || arrayList.size() <= 0) {
            com.mbridge.msdk.foundation.entity.e eVar = new com.mbridge.msdk.foundation.entity.e(11, "APP ALREADY INSTALLED");
            if (campaignUnit != null && campaignUnit.getAds() != null && campaignUnit.getAds().size() != 0) {
                campaignEx = campaignUnit.getAds().get(0);
            }
            cVar.a(eVar, str2, i2, campaignEx);
            try {
                if (TextUtils.isEmpty(str2)) {
                    z = false;
                }
                q.a(com.mbridge.msdk.foundation.controller.b.d().g(), eVar, str, z, campaignUnit);
                return;
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                    return;
                }
                return;
            }
        }
        try {
            int i3 = cVar.u + 1;
            cVar.u = i3;
            h hVar = cVar.f15602i;
            if (hVar == null || i3 > hVar.v()) {
                cVar.u = 0;
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        CampaignEx campaignEx3 = (CampaignEx) arrayList.get(0);
        if (!TextUtils.isEmpty(campaignEx3.getAdZip()) || (!TextUtils.isEmpty(campaignEx3.getAdHtml()) && campaignEx3.getAdHtml().contains("<MBTPLMARK>"))) {
            campaignEx3.setHasMBTplMark(true);
            campaignEx3.setIsMraid(false);
        } else {
            campaignEx3.setHasMBTplMark(false);
            campaignEx3.setIsMraid(true);
        }
        cVar.a(campaignEx3, i2);
    }

    static /* synthetic */ void b(c cVar, final CampaignEx campaignEx, final int i2) {
        a aVar;
        if (campaignEx.isDynamicView()) {
            c.a aVar2 = new c.a();
            aVar2.b(cVar.f15595b).a(cVar.f15596c).a(cVar.f15603j).a(campaignEx).a(cVar.f15604k).h(cVar.x);
            try {
                if (!TextUtils.isEmpty(campaignEx.getAdZip())) {
                    Uri parse = Uri.parse(campaignEx.getAdZip());
                    String queryParameter = parse.getQueryParameter("hdbtn");
                    String queryParameter2 = parse.getQueryParameter("alecfc");
                    String queryParameter3 = parse.getQueryParameter("hdinfo");
                    String queryParameter4 = parse.getQueryParameter("shake_show");
                    String queryParameter5 = parse.getQueryParameter("shake_strength");
                    String queryParameter6 = parse.getQueryParameter("shake_time");
                    String queryParameter7 = parse.getQueryParameter("n_logo");
                    if (!TextUtils.isEmpty(queryParameter)) {
                        aVar2.b(Integer.parseInt(queryParameter));
                    }
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        aVar2.c(Integer.parseInt(queryParameter2));
                    }
                    if (!TextUtils.isEmpty(queryParameter3)) {
                        aVar2.d(Integer.parseInt(queryParameter3));
                    }
                    if (!TextUtils.isEmpty(queryParameter4)) {
                        aVar2.e(Integer.parseInt(queryParameter4));
                    }
                    if (!TextUtils.isEmpty(queryParameter5)) {
                        aVar2.f(Integer.parseInt(queryParameter5));
                    }
                    if (!TextUtils.isEmpty(queryParameter6)) {
                        aVar2.g(Integer.parseInt(queryParameter6));
                    }
                    if (!TextUtils.isEmpty(queryParameter7)) {
                        aVar2.i(Integer.parseInt(queryParameter7) == 0 ? 0 : 1);
                    }
                }
            } catch (Throwable th) {
                aa.d(f15594a, th.getMessage());
            }
            aVar = a.C0293a.f15585a;
            aVar.a(cVar.f15601h, new com.mbridge.msdk.splash.a.c(aVar2), new com.mbridge.msdk.splash.b.a() { // from class: com.mbridge.msdk.splash.c.c.6
                @Override // com.mbridge.msdk.splash.b.a
                public final void a(View view) {
                    if (c.this.f15601h != null) {
                        c.this.f15601h.setDynamicView(true);
                        c.this.f15601h.setSplashNativeView(view);
                        c.this.b(campaignEx, i2);
                    }
                }

                @Override // com.mbridge.msdk.splash.b.a
                public final void a(String str) {
                    com.mbridge.msdk.foundation.entity.e eVar = new com.mbridge.msdk.foundation.entity.e(9, str);
                    c cVar2 = c.this;
                    cVar2.a(eVar, cVar2.f15607n, i2, campaignEx);
                }
            });
        }
    }

    static /* synthetic */ void c(c cVar, CampaignEx campaignEx, int i2) {
        if (cVar.f15601h.isH5Ready()) {
            return;
        }
        cVar.f15601h.setH5Ready(true);
        cVar.b(campaignEx, i2);
    }

    static /* synthetic */ void a(c cVar, String str, int i2, CampaignEx campaignEx) {
        cVar.a(new com.mbridge.msdk.foundation.entity.e(9, str), cVar.f15607n, i2, campaignEx);
    }
}
