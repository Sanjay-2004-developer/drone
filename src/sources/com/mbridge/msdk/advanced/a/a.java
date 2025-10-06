package com.mbridge.msdk.advanced.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import androidx.work.WorkRequest;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedView;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.e;
import com.mbridge.msdk.foundation.same.net.h.d;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.ak;
import com.mbridge.msdk.videocommon.download.g;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: NativeAdvancedLoadManager.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static String f12038a = "NativeAdvancedLoadManager";

    /* renamed from: b, reason: collision with root package name */
    private String f12039b;

    /* renamed from: c, reason: collision with root package name */
    private String f12040c;

    /* renamed from: d, reason: collision with root package name */
    private long f12041d;

    /* renamed from: e, reason: collision with root package name */
    private com.mbridge.msdk.advanced.b.b f12042e;

    /* renamed from: g, reason: collision with root package name */
    private MBNativeAdvancedView f12044g;

    /* renamed from: h, reason: collision with root package name */
    private h f12045h;

    /* renamed from: i, reason: collision with root package name */
    private CampaignEx f12046i;

    /* renamed from: j, reason: collision with root package name */
    private int f12047j;

    /* renamed from: k, reason: collision with root package name */
    private int f12048k;

    /* renamed from: l, reason: collision with root package name */
    private int f12049l;

    /* renamed from: m, reason: collision with root package name */
    private int f12050m;

    /* renamed from: n, reason: collision with root package name */
    private String f12051n;

    /* renamed from: o, reason: collision with root package name */
    private int f12052o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f12053p;

    /* renamed from: q, reason: collision with root package name */
    private volatile boolean f12054q;

    /* renamed from: r, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.listener.a f12055r;

    /* renamed from: s, reason: collision with root package name */
    private g.d f12056s;
    private g.d t;
    private String u;
    private int v;
    private List<CampaignEx> x;
    private String w = "";
    private Handler y = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.advanced.a.a.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Object obj;
            super.handleMessage(message);
            int i2 = message.what;
            if (i2 == 1) {
                Object obj2 = message.obj;
                int i3 = message.arg1;
                if (obj2 == null || !(obj2 instanceof CampaignEx)) {
                    return;
                }
                CampaignEx campaignEx = (CampaignEx) obj2;
                a.a(a.this, g.a().b(campaignEx.getAdZip()), campaignEx, i3);
                return;
            }
            if (i2 == 2) {
                Object obj3 = message.obj;
                try {
                    if (obj3 instanceof Bundle) {
                        String string = ((Bundle) obj3).getString(NotificationCompat.CATEGORY_MESSAGE);
                        CampaignEx campaignEx2 = (CampaignEx) ((Bundle) obj3).getSerializable("campaignex");
                        e eVar = new e(6, string);
                        a aVar = a.this;
                        aVar.a(eVar, aVar.f12051n, a.this.f12052o, campaignEx2);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    e eVar2 = new e(6, e2.getMessage());
                    a aVar2 = a.this;
                    aVar2.a(eVar2, aVar2.f12051n, a.this.f12052o, (CampaignEx) null);
                    return;
                }
            }
            if (i2 == 3) {
                Object obj4 = message.obj;
                if (obj4 == null || !(obj4 instanceof CampaignEx)) {
                    return;
                }
                a aVar3 = a.this;
                aVar3.b((CampaignEx) obj4, aVar3.f12052o);
                return;
            }
            if (i2 == 4) {
                Object obj5 = message.obj;
                if (obj5 == null || !(obj5 instanceof CampaignEx)) {
                    return;
                }
                if (a.this.f12044g != null) {
                    a.this.f12044g.setEndCardReady(true);
                }
                a aVar4 = a.this;
                aVar4.b((CampaignEx) obj5, aVar4.f12052o);
                return;
            }
            if (i2 == 5 && (obj = message.obj) != null && (obj instanceof CampaignEx)) {
                if (a.this.f12044g != null) {
                    a.this.f12044g.setVideoReady(true);
                }
                a aVar5 = a.this;
                aVar5.b((CampaignEx) obj, aVar5.f12052o);
            }
        }
    };
    private Runnable z = new Runnable() { // from class: com.mbridge.msdk.advanced.a.a.5
        @Override // java.lang.Runnable
        public final void run() {
            e eVar = new e(2, "load timeout");
            a aVar = a.this;
            aVar.a(eVar, aVar.f12051n, a.this.f12052o, (CampaignEx) null);
        }
    };

    /* renamed from: f, reason: collision with root package name */
    private Context f12043f = com.mbridge.msdk.foundation.controller.b.d().g();

    public a(String str, String str2, long j2) {
        this.f12040c = str;
        this.f12039b = str2;
    }

    public final void a(h hVar) {
        this.f12045h = hVar;
    }

    public final void a(MBNativeAdvancedView mBNativeAdvancedView) {
        this.f12044g = mBNativeAdvancedView;
    }

    public final void a(int i2) {
        this.f12047j = i2;
    }

    public final void a(int i2, int i3) {
        this.f12050m = i2;
        this.f12049l = i3;
    }

    public final void a(String str, int i2) {
        CampaignEx a2;
        this.f12054q = false;
        this.f12051n = str;
        this.f12052o = i2;
        this.f12046i = null;
        if (this.f12044g == null) {
            a(new e(0, "MBAdvancedNativeView is null"), str, i2, (CampaignEx) null);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            a2 = c.a(this.f12044g, this.f12040c, this.f12039b, str, this.f12047j, false, false);
        } else {
            a2 = c.a(this.f12044g, this.f12040c, this.f12039b, str, this.f12047j, false, true);
        }
        long timestamp = a2 != null ? a2.getTimestamp() : 0L;
        h hVar = this.f12045h;
        if (hVar != null && hVar.n() == 1 && this.f12044g != null && a2 != null) {
            a(a2, i2);
            return;
        }
        this.f12053p = false;
        h hVar2 = this.f12045h;
        if (hVar2 != null) {
            List<Integer> s2 = hVar2.s();
            if (s2 != null && s2.size() > 0) {
                this.f12041d = s2.get(0).intValue() * 1000;
            } else {
                this.f12041d = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
            }
        } else {
            this.f12041d = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
        }
        if (this.f12045h == null || timestamp <= 0 || !TextUtils.isEmpty(str)) {
            a(this.f12041d);
            a(this.f12043f, str, i2);
            return;
        }
        if (System.currentTimeMillis() - timestamp > this.f12045h.x() * 1000) {
            a(this.f12041d);
            a(this.f12043f, str, i2);
        } else {
            a(a2, i2);
        }
    }

    private void a(long j2) {
        this.y.postDelayed(this.z, j2);
    }

    public final String a() {
        return this.w;
    }

    public final String b() {
        return com.mbridge.msdk.foundation.same.b.a(this.x);
    }

    private void a(Context context, final String str, final int i2) {
        try {
            if (context == null) {
                a(new e(0, "Context is null"), str, i2, (CampaignEx) null);
                return;
            }
            if (ak.a(this.f12039b)) {
                a(new e(0, "UnitId is null"), str, i2, (CampaignEx) null);
                return;
            }
            try {
                c.a(this.f12039b);
            } catch (Throwable th) {
                aa.d(f12038a, th.getMessage());
            }
            d a2 = a(i2, this.u);
            if (a2 == null) {
                a(new e(0, "Load param is null"), str, i2, (CampaignEx) null);
                return;
            }
            if (a2 != null && !TextUtils.isEmpty(str)) {
                a2.a("token", str);
            }
            String h2 = af.h(this.f12039b);
            if (!TextUtils.isEmpty(h2)) {
                a2.a("j", h2);
            }
            com.mbridge.msdk.advanced.d.a aVar = new com.mbridge.msdk.advanced.d.a(context);
            com.mbridge.msdk.advanced.d.c cVar = new com.mbridge.msdk.advanced.d.c(i2) { // from class: com.mbridge.msdk.advanced.a.a.6
                @Override // com.mbridge.msdk.advanced.d.c
                public final void a(final CampaignUnit campaignUnit, final int i3) {
                    try {
                        a aVar2 = a.this;
                        a.a(aVar2, campaignUnit, i3, aVar2.f12039b, str);
                        a.this.w = campaignUnit.getRequestId();
                        a.this.x = campaignUnit.getAds();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        if (a.this.y != null) {
                            a.this.y.post(new Runnable() { // from class: com.mbridge.msdk.advanced.a.a.6.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    e eVar = new e(3, "Exception after load success");
                                    a aVar3 = a.this;
                                    String str2 = str;
                                    int i4 = i3;
                                    CampaignUnit campaignUnit2 = campaignUnit;
                                    aVar3.a(eVar, str2, i4, (campaignUnit2 == null || campaignUnit2.getAds() == null || campaignUnit.getAds().size() == 0) ? null : campaignUnit.getAds().get(0));
                                }
                            });
                        }
                        a.this.v = 0;
                    }
                }

                @Override // com.mbridge.msdk.advanced.d.c
                public final void a(int i3, final String str2) {
                    if (a.this.y != null) {
                        a.this.y.post(new Runnable() { // from class: com.mbridge.msdk.advanced.a.a.6.2
                            @Override // java.lang.Runnable
                            public final void run() {
                                a.this.a(new e(3, str2), str, i2, (CampaignEx) null);
                            }
                        });
                    }
                    a.this.v = 0;
                }
            };
            cVar.a(str);
            cVar.setUnitId(this.f12039b);
            cVar.setPlacementId(this.f12040c);
            cVar.setAdType(298);
            aVar.choiceV3OrV5BySetting(1, a2, cVar, str);
        } catch (Exception e2) {
            e2.printStackTrace();
            a(new e(1, "Load exception"), str, i2, (CampaignEx) null);
            this.v = 0;
        }
    }

    private d a(int i2, String str) {
        String h2 = com.mbridge.msdk.foundation.controller.b.d().h();
        String md5 = SameMD5.getMD5(com.mbridge.msdk.foundation.controller.b.d().h() + com.mbridge.msdk.foundation.controller.b.d().j());
        d dVar = new d();
        String a2 = com.mbridge.msdk.foundation.same.a.d.a(this.f12039b, "h5_native");
        String b2 = af.b(this.f12043f, this.f12039b);
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "app_id", h2);
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, MBridgeConstans.PROPERTIES_UNIT_ID, this.f12039b);
        if (!TextUtils.isEmpty(this.f12040c)) {
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, MBridgeConstans.PLACEMENT_ID, this.f12040c);
        }
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "sign", md5);
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "req_type", i2 + "");
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "ad_num", "1");
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "tnum", "1");
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "only_impression", "1");
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "ping_mode", "1");
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, d.f13887b, a2);
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, d.f13888c, b2);
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, d.f13886a, str);
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "ad_type", "298");
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET, this.v + "");
        com.mbridge.msdk.foundation.same.net.g.b.a(dVar, CampaignUnit.JSON_KEY_UNIT_SIZE, this.f12050m + "x" + this.f12049l);
        return dVar;
    }

    public final void a(com.mbridge.msdk.advanced.b.b bVar) {
        this.f12042e = bVar;
    }

    public final void c() {
        if (this.f12042e != null) {
            this.f12042e = null;
        }
        a(new e(3, "LoadManager release"), this.f12051n, this.f12052o, (CampaignEx) null);
        if (this.f12055r != null) {
            this.f12055r = null;
        }
        if (this.f12056s != null) {
            this.f12056s = null;
        }
    }

    private void a(CampaignEx campaignEx, int i2) {
        this.f12046i = campaignEx;
        if (c.a(this.f12044g, campaignEx, this.f12040c, this.f12039b)) {
            b(campaignEx, i2);
        } else {
            c(campaignEx, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(CampaignEx campaignEx, int i2) {
        if (!c.a(this.f12044g, campaignEx, this.f12040c, this.f12039b) || this.f12054q) {
            return;
        }
        d();
        c.a(campaignEx, this.f12039b);
        this.f12054q = true;
        com.mbridge.msdk.advanced.b.b bVar = this.f12042e;
        if (bVar != null) {
            bVar.a(campaignEx, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(e eVar, String str, int i2, CampaignEx campaignEx) {
        if (this.f12053p) {
            this.f12053p = false;
            a(eVar, i2, str);
        } else {
            a(eVar, i2, campaignEx);
        }
    }

    private void a(e eVar, int i2, String str) {
        CampaignEx a2 = c.a(this.f12044g, this.f12040c, this.f12039b, str, this.f12047j, true, true);
        if (a2 != null) {
            a(a2, i2);
        } else {
            a(eVar, i2, a2);
        }
    }

    private void a(e eVar, int i2, CampaignEx campaignEx) {
        if (this.f12054q) {
            return;
        }
        d();
        this.f12054q = true;
        com.mbridge.msdk.advanced.b.b bVar = this.f12042e;
        if (bVar != null) {
            bVar.a(eVar, i2, campaignEx);
        }
    }

    private void d() {
        this.y.removeCallbacks(this.z);
    }

    private void c(CampaignEx campaignEx, int i2) {
        MBNativeAdvancedView mBNativeAdvancedView = this.f12044g;
        if (mBNativeAdvancedView != null) {
            mBNativeAdvancedView.clearResState();
        }
        if (!TextUtils.isEmpty(campaignEx.getAdZip())) {
            h(campaignEx, i2);
        }
        if (!TextUtils.isEmpty(campaignEx.getAdHtml())) {
            g(campaignEx, i2);
        }
        if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
            i(campaignEx, i2);
        }
        if (!TextUtils.isEmpty(campaignEx.getImageUrl())) {
            f(campaignEx, i2);
        }
        if (!TextUtils.isEmpty(campaignEx.getendcard_url())) {
            e(campaignEx, i2);
        }
        if (TextUtils.isEmpty(campaignEx.getGifUrl())) {
            return;
        }
        d(campaignEx, i2);
    }

    private void d(final CampaignEx campaignEx, final int i2) {
        com.mbridge.msdk.foundation.same.c.b.a(com.mbridge.msdk.foundation.controller.b.d().g()).a(campaignEx.getGifUrl(), new com.mbridge.msdk.foundation.same.c.c() { // from class: com.mbridge.msdk.advanced.a.a.7
            @Override // com.mbridge.msdk.foundation.same.c.c
            public final void onSuccessLoad(Bitmap bitmap, String str) {
                if (a.this.y != null) {
                    a.this.y.post(new Runnable() { // from class: com.mbridge.msdk.advanced.a.a.7.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.this.b(campaignEx, i2);
                        }
                    });
                }
            }

            @Override // com.mbridge.msdk.foundation.same.c.c
            public final void onFailedLoad(String str, String str2) {
                if (a.this.y != null) {
                    a.this.y.post(new Runnable() { // from class: com.mbridge.msdk.advanced.a.a.7.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.this.b(campaignEx, i2);
                        }
                    });
                }
            }
        });
    }

    private void e(final CampaignEx campaignEx, final int i2) {
        this.t = new g.d() { // from class: com.mbridge.msdk.advanced.a.a.8
            @Override // com.mbridge.msdk.videocommon.download.g.a
            public final void a(String str, String str2, boolean z) {
                if (a.this.y != null) {
                    Message obtain = Message.obtain();
                    obtain.what = 4;
                    obtain.obj = campaignEx;
                    obtain.arg1 = i2;
                    a.this.y.sendMessage(obtain);
                }
            }

            @Override // com.mbridge.msdk.videocommon.download.g.a
            public final void a(String str, String str2) {
                if (a.this.f12044g != null) {
                    a.this.f12044g.setEndCardReady(false);
                }
                e eVar = new e(7, str);
                a aVar = a.this;
                aVar.a(eVar, aVar.f12051n, a.this.f12052o, campaignEx);
                Message obtain = Message.obtain();
                obtain.what = 2;
                Bundle bundle = new Bundle();
                bundle.putSerializable("campaignex", campaignEx);
                bundle.putString(NotificationCompat.CATEGORY_MESSAGE, str);
                obtain.obj = bundle;
                a.this.y.sendMessage(obtain);
            }
        };
        HashMap hashMap = new HashMap();
        hashMap.put(MBridgeConstans.KEY_H3C, String.valueOf((campaignEx == null || campaignEx.getAabEntity() == null) ? 0 : campaignEx.getAabEntity().h3c));
        g.a().a(hashMap, campaignEx.getendcard_url(), this.t);
    }

    private void f(final CampaignEx campaignEx, final int i2) {
        com.mbridge.msdk.foundation.same.c.b.a(com.mbridge.msdk.foundation.controller.b.d().g()).a(campaignEx.getImageUrl(), new com.mbridge.msdk.foundation.same.c.c() { // from class: com.mbridge.msdk.advanced.a.a.9
            @Override // com.mbridge.msdk.foundation.same.c.c
            public final void onSuccessLoad(Bitmap bitmap, String str) {
                if (a.this.y != null) {
                    a.this.y.post(new Runnable() { // from class: com.mbridge.msdk.advanced.a.a.9.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.this.b(campaignEx, i2);
                        }
                    });
                }
            }

            @Override // com.mbridge.msdk.foundation.same.c.c
            public final void onFailedLoad(String str, String str2) {
                if (a.this.y != null) {
                    a.this.y.post(new Runnable() { // from class: com.mbridge.msdk.advanced.a.a.9.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.this.b(campaignEx, i2);
                        }
                    });
                }
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b4, code lost:
    
        if (r4 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00bb, code lost:
    
        if (r8.exists() == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c1, code lost:
    
        if (r8.isFile() == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c7, code lost:
    
        if (r8.canRead() == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c9, code lost:
    
        r10.setAdHtml(r8.getAbsolutePath());
        r0 = r9.y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d2, code lost:
    
        if (r0 == null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d4, code lost:
    
        r0.post(new com.mbridge.msdk.advanced.a.a.AnonymousClass10(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e9, code lost:
    
        if (r4 == null) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0109, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00dd, code lost:
    
        a(new com.mbridge.msdk.foundation.entity.e(6, "html file write failed"), r9.f12051n, r11, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0098, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0096, code lost:
    
        if (r4 != null) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void g(final com.mbridge.msdk.foundation.entity.CampaignEx r10, final int r11) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.advanced.a.a.g(com.mbridge.msdk.foundation.entity.CampaignEx, int):void");
    }

    private void h(final CampaignEx campaignEx, final int i2) {
        this.f12056s = new g.d() { // from class: com.mbridge.msdk.advanced.a.a.11
            @Override // com.mbridge.msdk.videocommon.download.g.a
            public final void a(String str, String str2, boolean z) {
                Message obtain = Message.obtain();
                obtain.what = 1;
                obtain.obj = campaignEx;
                obtain.arg1 = i2;
                a.this.y.sendMessage(obtain);
            }

            @Override // com.mbridge.msdk.videocommon.download.g.a
            public final void a(String str, String str2) {
                e eVar = new e(6, str);
                a aVar = a.this;
                aVar.a(eVar, aVar.f12051n, a.this.f12052o, campaignEx);
                Message obtain = Message.obtain();
                obtain.what = 2;
                Bundle bundle = new Bundle();
                bundle.putSerializable("campaignex", campaignEx);
                bundle.putString(NotificationCompat.CATEGORY_MESSAGE, str);
                obtain.obj = bundle;
                a.this.y.sendMessage(obtain);
            }
        };
        HashMap hashMap = new HashMap();
        hashMap.put(MBridgeConstans.KEY_H3C, String.valueOf((campaignEx == null || campaignEx.getAabEntity() == null) ? 0 : campaignEx.getAabEntity().h3c));
        g.a().a(hashMap, campaignEx.getAdZip(), this.f12056s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CampaignEx campaignEx, String str, int i2) {
        a(new e(9, str), this.f12051n, i2, campaignEx);
        b(campaignEx, str, 2);
    }

    private void b(CampaignEx campaignEx, String str, int i2) {
        com.mbridge.msdk.advanced.c.a.b(com.mbridge.msdk.advanced.common.c.a().c(campaignEx.getId()).b(this.f12039b).d(campaignEx.getRequestId()).g(campaignEx.getRequestIdNotice()).f(str).b(i2).a(campaignEx.isBidCampaign()), this.f12039b);
    }

    private void i(final CampaignEx campaignEx, int i2) {
        this.f12055r = new com.mbridge.msdk.videocommon.listener.a() { // from class: com.mbridge.msdk.advanced.a.a.4
            @Override // com.mbridge.msdk.videocommon.listener.a
            public final void a(String str) {
                Message obtain = Message.obtain();
                obtain.obj = campaignEx;
                obtain.what = 5;
                a.this.y.sendMessage(obtain);
            }

            @Override // com.mbridge.msdk.videocommon.listener.a
            public final void a(String str, String str2) {
                e eVar = new e(6, str);
                a aVar = a.this;
                aVar.a(eVar, aVar.f12051n, a.this.f12052o, campaignEx);
                Message obtain = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putSerializable("campaignex", campaignEx);
                bundle.putString(NotificationCompat.CATEGORY_MESSAGE, str);
                obtain.obj = bundle;
                obtain.what = 2;
                a.this.y.sendMessage(obtain);
            }
        };
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        copyOnWriteArrayList.add(campaignEx);
        com.mbridge.msdk.videocommon.download.c.getInstance().createUnitCache(this.f12043f, this.f12039b, copyOnWriteArrayList, 298, this.f12055r);
        if (!com.mbridge.msdk.videocommon.download.c.getInstance().a(298, this.f12039b, campaignEx.isBidCampaign())) {
            com.mbridge.msdk.videocommon.download.c.getInstance().load(this.f12039b);
        } else {
            this.f12044g.setVideoReady(true);
            b(campaignEx, i2);
        }
    }

    public final String a(String str) {
        if (this.f12046i == null) {
            return "";
        }
        try {
            com.mbridge.msdk.videocommon.download.a a2 = com.mbridge.msdk.videocommon.download.c.getInstance().a(this.f12039b, this.f12046i.getId() + this.f12046i.getVideoUrlEncode() + this.f12046i.getBidToken());
            if (a2 == null || a2.j() != 5) {
                return str;
            }
            String h2 = a2.h();
            return new File(h2).exists() ? h2 : str;
        } catch (Exception e2) {
            aa.d(f12038a, e2.getMessage());
            return str;
        }
    }

    static /* synthetic */ void a(a aVar, final String str, final CampaignEx campaignEx, final int i2) {
        MBNativeAdvancedView mBNativeAdvancedView = aVar.f12044g;
        if (mBNativeAdvancedView == null || mBNativeAdvancedView.getAdvancedNativeWebview() == null) {
            return;
        }
        com.mbridge.msdk.advanced.c.a.a(com.mbridge.msdk.advanced.common.c.a().c(campaignEx.getId()).d(campaignEx.getRequestId()).g(campaignEx.getRequestIdNotice()).b(aVar.f12039b).a(campaignEx.isBidCampaign()), aVar.f12039b);
        com.mbridge.msdk.advanced.js.b bVar = new com.mbridge.msdk.advanced.js.b(aVar.f12044g.getContext(), aVar.f12040c, aVar.f12039b);
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignEx);
        bVar.a(arrayList);
        bVar.a(aVar.f12047j);
        bVar.b(aVar.f12048k);
        aVar.f12044g.setAdvancedNativeSignalCommunicationImpl(bVar);
        final long currentTimeMillis = System.currentTimeMillis();
        final MBNativeAdvancedWebview advancedNativeWebview = aVar.f12044g.getAdvancedNativeWebview();
        if (advancedNativeWebview == null) {
            aVar.a(campaignEx, "webview is null", i2);
            return;
        }
        if (advancedNativeWebview != null && advancedNativeWebview.isDestoryed()) {
            aVar.a(campaignEx, "webview is destroyed", i2);
            return;
        }
        advancedNativeWebview.setWebViewListener(new com.mbridge.msdk.mbsignalcommon.b.b() { // from class: com.mbridge.msdk.advanced.a.a.2
            @Override // com.mbridge.msdk.mbsignalcommon.b.b, com.mbridge.msdk.mbsignalcommon.windvane.d
            public final void a(WebView webView, int i3) {
                super.a(webView, i3);
                if (i3 == 1) {
                    a.this.f12044g.setH5Ready(true);
                    com.mbridge.msdk.advanced.common.b.a(a.this.f12040c + a.this.f12039b + campaignEx.getRequestId(), true);
                    a.b(a.this, campaignEx, i2);
                    com.mbridge.msdk.advanced.c.a.a(com.mbridge.msdk.foundation.controller.b.d().g(), campaignEx, a.this.f12039b, "", currentTimeMillis, 1);
                    return;
                }
                a.this.a(campaignEx, "readyState 2", i2);
                com.mbridge.msdk.advanced.c.a.a(com.mbridge.msdk.foundation.controller.b.d().g(), campaignEx, a.this.f12039b, "readyState 2", currentTimeMillis, 3);
            }

            @Override // com.mbridge.msdk.mbsignalcommon.b.b, com.mbridge.msdk.mbsignalcommon.windvane.d
            public final void a(WebView webView, int i3, String str2, String str3) {
                super.a(webView, i3, str2, str3);
                a.this.a(campaignEx, str2, i2);
                com.mbridge.msdk.advanced.c.a.a(com.mbridge.msdk.foundation.controller.b.d().g(), campaignEx, a.this.f12039b, "error code:" + i3 + str2, currentTimeMillis, 3);
            }

            @Override // com.mbridge.msdk.mbsignalcommon.b.b, com.mbridge.msdk.mbsignalcommon.windvane.d
            public final void a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                super.a(webView, sslErrorHandler, sslError);
                a.this.a(campaignEx, "onReceivedSslError:" + sslError.getUrl(), i2);
                com.mbridge.msdk.advanced.c.a.a(com.mbridge.msdk.foundation.controller.b.d().g(), campaignEx, a.this.f12039b, "error url:" + sslError.getUrl(), currentTimeMillis, 3);
            }

            @Override // com.mbridge.msdk.mbsignalcommon.b.b, com.mbridge.msdk.mbsignalcommon.windvane.d
            public final void a(WebView webView, String str2) {
                super.a(webView, str2);
                if (!campaignEx.isHasMBTplMark()) {
                    a.this.f12044g.setH5Ready(true);
                    com.mbridge.msdk.advanced.common.b.a(a.this.f12040c + a.this.f12039b + campaignEx.getRequestId(), true);
                    a.b(a.this, campaignEx, i2);
                    com.mbridge.msdk.advanced.c.a.a(com.mbridge.msdk.foundation.controller.b.d().g(), campaignEx, a.this.f12039b, "", currentTimeMillis, 1);
                }
                com.mbridge.msdk.advanced.js.a.a(webView);
            }
        });
        if (!advancedNativeWebview.isDestoryed()) {
            Handler handler = aVar.y;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.mbridge.msdk.advanced.a.a.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        advancedNativeWebview.loadUrl(str);
                    }
                });
                return;
            }
            return;
        }
        aVar.a(new e(9, "webview has destory"), aVar.f12051n, i2, campaignEx);
        com.mbridge.msdk.advanced.c.a.a(com.mbridge.msdk.foundation.controller.b.d().g(), campaignEx, aVar.f12039b, "webview had destory", currentTimeMillis, 3);
    }

    static /* synthetic */ void a(a aVar, CampaignUnit campaignUnit, int i2, String str, String str2) {
        ArrayList arrayList;
        boolean z = true;
        CampaignEx campaignEx = null;
        if (campaignUnit == null || campaignUnit.getAds() == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            CampaignEx campaignEx2 = campaignUnit.getAds().get(0);
            campaignEx2.setCampaignUnitId(aVar.f12039b);
            aVar.u = campaignUnit.getSessionId();
            if (campaignEx2.getOfferType() != 99 && (!TextUtils.isEmpty(campaignEx2.getAdZip()) || !TextUtils.isEmpty(campaignEx2.getAdHtml()))) {
                if (af.b(campaignEx2)) {
                    campaignEx2.setRtinsType(af.c(aVar.f12043f, campaignEx2.getPackageName()) ? 1 : 2);
                }
                if (campaignEx2.getWtick() == 1 || !af.c(aVar.f12043f, campaignEx2.getPackageName())) {
                    arrayList.add(campaignEx2);
                } else if (af.b(campaignEx2)) {
                    arrayList.add(campaignEx2);
                } else {
                    af.a(aVar.f12039b, campaignEx2, com.mbridge.msdk.foundation.same.a.w);
                }
            }
        }
        if (arrayList == null || arrayList.size() <= 0) {
            e eVar = new e(3, "invalid  campaign");
            if (campaignUnit != null && campaignUnit.getAds() != null && campaignUnit.getAds().size() != 0) {
                campaignEx = campaignUnit.getAds().get(0);
            }
            aVar.a(eVar, str2, i2, campaignEx);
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
            int i3 = aVar.v + 1;
            aVar.v = i3;
            h hVar = aVar.f12045h;
            if (hVar == null || i3 > hVar.v()) {
                aVar.v = 0;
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
        aVar.a(campaignEx3, i2);
    }

    static /* synthetic */ void b(a aVar, CampaignEx campaignEx, int i2) {
        if (aVar.f12044g.isH5Ready()) {
            aVar.b(campaignEx, i2);
            aVar.b(campaignEx, "", 1);
        }
    }
}
