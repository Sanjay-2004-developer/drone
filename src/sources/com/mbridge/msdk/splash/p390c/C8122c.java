package com.mbridge.msdk.splash.p390c;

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
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7592e;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.C7609b;
import com.mbridge.msdk.foundation.same.net.p351g.C7656b;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.same.p339a.C7608d;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7722ak;
import com.mbridge.msdk.foundation.tools.C7736k;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.p312c.C7356h;
import com.mbridge.msdk.splash.p387a.C8118c;
import com.mbridge.msdk.splash.p389b.InterfaceC8119a;
import com.mbridge.msdk.splash.p390c.C8120a;
import com.mbridge.msdk.splash.p390c.C8124e;
import com.mbridge.msdk.splash.p391d.C8126b;
import com.mbridge.msdk.splash.p393f.AbstractC8130a;
import com.mbridge.msdk.splash.p393f.C8131b;
import com.mbridge.msdk.splash.view.MBSplashView;
import com.mbridge.msdk.splash.view.nativeview.InterfaceC8163a;
import com.mbridge.msdk.videocommon.download.C8524c;
import com.mbridge.msdk.videocommon.download.C8528g;
import com.mbridge.msdk.videocommon.listener.InterfaceC8536a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: SplashLoadManager.java */
/* renamed from: com.mbridge.msdk.splash.c.c */
/* loaded from: classes3.dex */
public final class C8122c {

    /* renamed from: a */
    private static String f22756a = "SplashLoadManager";

    /* renamed from: b */
    private String f22757b;

    /* renamed from: c */
    private String f22758c;

    /* renamed from: d */
    private long f22759d;

    /* renamed from: e */
    private long f22760e;

    /* renamed from: f */
    private C8126b f22761f;

    /* renamed from: h */
    private MBSplashView f22763h;

    /* renamed from: i */
    private C7356h f22764i;

    /* renamed from: j */
    private boolean f22765j;

    /* renamed from: k */
    private int f22766k;

    /* renamed from: l */
    private int f22767l;

    /* renamed from: m */
    private int f22768m;

    /* renamed from: n */
    private String f22769n;

    /* renamed from: o */
    private int f22770o;

    /* renamed from: p */
    private boolean f22771p;

    /* renamed from: q */
    private volatile boolean f22772q;

    /* renamed from: r */
    private InterfaceC8536a f22773r;

    /* renamed from: s */
    private C8528g.d f22774s;

    /* renamed from: t */
    private String f22775t;

    /* renamed from: u */
    private int f22776u;

    /* renamed from: w */
    private List<CampaignEx> f22778w;

    /* renamed from: x */
    private int f22779x;

    /* renamed from: v */
    private String f22777v = "";

    /* renamed from: y */
    private Handler f22780y = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.splash.c.c.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            int i2 = message.what;
            if (i2 == 1) {
                Object obj = message.obj;
                int i3 = message.arg1;
                if (obj instanceof CampaignEx) {
                    CampaignEx campaignEx = (CampaignEx) obj;
                    C8122c.this.m27644a(C8528g.m28933a().m28939b(campaignEx.getAdZip()), campaignEx, i3);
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
                    C8122c c8122c = C8122c.this;
                    c8122c.m27646b((CampaignEx) obj2, c8122c.f22770o);
                    return;
                }
                return;
            }
            Object obj3 = message.obj;
            try {
                if (obj3 instanceof Bundle) {
                    String string = ((Bundle) obj3).getString(NotificationCompat.CATEGORY_MESSAGE);
                    CampaignEx campaignEx2 = (CampaignEx) ((Bundle) obj3).getSerializable("campaignex");
                    C7592e c7592e = new C7592e(6, string);
                    C8122c c8122c2 = C8122c.this;
                    c8122c2.m27638a(c7592e, c8122c2.f22769n, C8122c.this.f22770o, campaignEx2);
                }
            } catch (Exception e2) {
                C7592e c7592e2 = new C7592e(6, e2.getMessage());
                C8122c c8122c3 = C8122c.this;
                c8122c3.m27638a(c7592e2, c8122c3.f22769n, C8122c.this.f22770o, (CampaignEx) null);
            }
        }
    };

    /* renamed from: z */
    private Runnable f22781z = new Runnable() { // from class: com.mbridge.msdk.splash.c.c.2
        @Override // java.lang.Runnable
        public final void run() {
            C7592e c7592e = new C7592e(2, "load timeout");
            C8122c c8122c = C8122c.this;
            c8122c.m27638a(c7592e, c8122c.f22769n, C8122c.this.f22770o, (CampaignEx) null);
        }
    };

    /* renamed from: g */
    private Context f22762g = C7535b.m25216d().m25238g();

    public C8122c(String str, String str2, long j2) {
        this.f22758c = str;
        this.f22757b = str2;
        this.f22760e = j2;
    }

    /* renamed from: a */
    public final void m27663a(C7356h c7356h) {
        this.f22764i = c7356h;
    }

    /* renamed from: a */
    public final void m27665a(MBSplashView mBSplashView) {
        this.f22763h = mBSplashView;
    }

    /* renamed from: a */
    public final void m27667a(boolean z) {
        this.f22765j = z;
    }

    /* renamed from: a */
    public final void m27661a(int i2) {
        this.f22766k = i2;
    }

    /* renamed from: a */
    public final void m27662a(int i2, int i3) {
        this.f22768m = i2;
        this.f22767l = i3;
    }

    /* renamed from: b */
    public final void m27669b(int i2) {
        this.f22779x = i2;
    }

    /* renamed from: a */
    public final String m27660a() {
        return this.f22777v;
    }

    /* renamed from: b */
    public final String m27668b() {
        return C7609b.m25670a(this.f22778w);
    }

    /* renamed from: a */
    public final void m27666a(String str, int i2) {
        this.f22772q = false;
        this.f22769n = str;
        this.f22770o = i2;
        CampaignEx m27618a = C8121b.m27618a(this.f22763h, this.f22758c, this.f22757b, str, this.f22765j, this.f22766k, false, false);
        long timestamp = m27618a != null ? m27618a.getTimestamp() : 0L;
        if (this.f22764i.m24441n() == 1 && i2 != 1 && m27618a != null) {
            m27635a(m27618a, i2);
            return;
        }
        this.f22771p = true;
        if (i2 == 1) {
            List<Integer> m24446s = this.f22764i.m24446s();
            if (m24446s != null && m24446s.size() > 0) {
                this.f22759d = m24446s.get(0).intValue() * 1000;
            } else {
                this.f22759d = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
            }
        } else {
            long j2 = this.f22760e;
            if (j2 <= 0) {
                this.f22759d = this.f22764i.m24442o();
            } else {
                this.f22759d = j2;
            }
        }
        if (this.f22764i == null || timestamp <= 0 || !TextUtils.isEmpty(str)) {
            m27633a(this.f22759d);
            m27634a(this.f22762g, str, i2);
            return;
        }
        if (System.currentTimeMillis() - timestamp > this.f22764i.m24451x() * 1000) {
            m27633a(this.f22759d);
            m27634a(this.f22762g, str, i2);
        } else {
            m27635a(m27618a, i2);
        }
    }

    /* renamed from: a */
    private void m27633a(long j2) {
        this.f22780y.postDelayed(this.f22781z, j2);
    }

    /* renamed from: a */
    private void m27634a(Context context, final String str, final int i2) {
        try {
            if (context == null) {
                m27638a(new C7592e(0, "Context is null"), str, i2, (CampaignEx) null);
                return;
            }
            if (C7722ak.m26317a(this.f22757b)) {
                m27638a(new C7592e(0, "UnitId is null"), str, i2, (CampaignEx) null);
                return;
            }
            C7663d m27629a = m27629a(i2, this.f22775t);
            if (m27629a == null) {
                m27638a(new C7592e(0, "Load param is null"), str, i2, (CampaignEx) null);
                return;
            }
            if (m27629a != null && !TextUtils.isEmpty(str)) {
                m27629a.m25843a("token", str);
            }
            String m26297h = C7717af.m26297h(this.f22757b);
            if (!TextUtils.isEmpty(m26297h)) {
                m27629a.m25843a("j", m26297h);
            }
            C8131b c8131b = new C8131b(context);
            AbstractC8130a abstractC8130a = new AbstractC8130a(i2) { // from class: com.mbridge.msdk.splash.c.c.3
                @Override // com.mbridge.msdk.splash.p393f.AbstractC8130a
                /* renamed from: a */
                public final void mo27672a(CampaignUnit campaignUnit, int i3) {
                    try {
                        C8122c c8122c = C8122c.this;
                        C8122c.m27640a(c8122c, campaignUnit, i3, c8122c.f22757b, str);
                        C8122c.this.f22777v = campaignUnit.getRequestId();
                        C8122c.this.f22778w = campaignUnit.getAds();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        C8122c.this.m27638a(new C7592e(3, "Exception after load success"), str, i3, (campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() == 0) ? null : campaignUnit.getAds().get(0));
                        C8122c.this.f22776u = 0;
                    }
                }

                @Override // com.mbridge.msdk.splash.p393f.AbstractC8130a
                /* renamed from: a */
                public final void mo27671a(int i3, String str2) {
                    C7712aa.m26198d(C8122c.f22756a, str2);
                    C8122c.this.m27638a(new C7592e(3, str2), str, i2, (CampaignEx) null);
                    C8122c.this.f22776u = 0;
                }
            };
            abstractC8130a.m27804a(str);
            abstractC8130a.setUnitId(this.f22757b);
            abstractC8130a.setPlacementId(this.f22758c);
            abstractC8130a.setAdType(297);
            c8131b.choiceV3OrV5BySetting(1, m27629a, abstractC8130a, str);
        } catch (Exception e2) {
            e2.printStackTrace();
            m27638a(new C7592e(1, e2.getMessage()), str, i2, (CampaignEx) null);
            this.f22776u = 0;
        }
    }

    /* renamed from: a */
    private C7663d m27629a(int i2, String str) {
        String m25239h = C7535b.m25216d().m25239h();
        String md5 = SameMD5.getMD5(C7535b.m25216d().m25239h() + C7535b.m25216d().m25241j());
        C7663d c7663d = new C7663d();
        String m25658a = C7608d.m25658a(this.f22757b, "splash");
        String m26269b = C7717af.m26269b(this.f22762g, this.f22757b);
        C7656b.m25819a(c7663d, "app_id", m25239h);
        C7656b.m25819a(c7663d, MBridgeConstans.PROPERTIES_UNIT_ID, this.f22757b);
        if (!TextUtils.isEmpty(this.f22758c)) {
            C7656b.m25819a(c7663d, MBridgeConstans.PLACEMENT_ID, this.f22758c);
        }
        C7656b.m25819a(c7663d, "sign", md5);
        C7656b.m25819a(c7663d, "req_type", i2 + "");
        C7656b.m25819a(c7663d, "ad_num", "1");
        C7656b.m25819a(c7663d, "tnum", "1");
        C7656b.m25819a(c7663d, "only_impression", "1");
        C7656b.m25819a(c7663d, "ping_mode", "1");
        C7656b.m25819a(c7663d, C7663d.f20789b, m25658a);
        C7656b.m25819a(c7663d, C7663d.f20790c, m26269b);
        C7656b.m25819a(c7663d, C7663d.f20788a, str);
        C7656b.m25819a(c7663d, "ad_type", "297");
        C7656b.m25819a(c7663d, IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET, this.f22776u + "");
        C7656b.m25819a(c7663d, CampaignUnit.JSON_KEY_UNIT_SIZE, this.f22768m + "x" + this.f22767l);
        return c7663d;
    }

    /* renamed from: a */
    public final void m27664a(C8126b c8126b) {
        this.f22761f = c8126b;
    }

    /* renamed from: c */
    public final void m27670c() {
        if (this.f22761f != null) {
            this.f22761f = null;
        }
        if (this.f22773r != null) {
            this.f22773r = null;
        }
        if (this.f22774s != null) {
            this.f22774s = null;
        }
    }

    /* renamed from: a */
    private void m27635a(CampaignEx campaignEx, int i2) {
        MBSplashView mBSplashView = this.f22763h;
        if (mBSplashView != null) {
            mBSplashView.setDynamicView(false);
        }
        if (campaignEx.isDynamicView()) {
            m27652d(campaignEx, i2);
        }
        if (C8121b.m27625a(this.f22763h, campaignEx)) {
            m27646b(campaignEx, i2);
        } else {
            m27649c(campaignEx, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m27646b(CampaignEx campaignEx, int i2) {
        if (!C8121b.m27625a(this.f22763h, campaignEx) || this.f22772q) {
            return;
        }
        m27655e();
        if (this.f22771p) {
            C8121b.m27620a(campaignEx, this.f22757b);
        }
        this.f22772q = true;
        C8126b c8126b = this.f22761f;
        if (c8126b != null) {
            c8126b.m27737a(campaignEx, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m27638a(C7592e c7592e, String str, int i2, CampaignEx campaignEx) {
        if (this.f22771p) {
            this.f22771p = false;
            m27637a(c7592e, i2, str, campaignEx);
        } else {
            m27636a(c7592e, i2, campaignEx);
        }
    }

    /* renamed from: a */
    private void m27637a(C7592e c7592e, int i2, String str, CampaignEx campaignEx) {
        CampaignEx m27618a = C8121b.m27618a(this.f22763h, this.f22758c, this.f22757b, str, this.f22765j, this.f22766k, true, false);
        if (m27618a != null) {
            m27635a(m27618a, i2);
        } else {
            m27636a(c7592e, i2, campaignEx);
        }
    }

    /* renamed from: a */
    private void m27636a(C7592e c7592e, int i2, CampaignEx campaignEx) {
        if (this.f22772q) {
            return;
        }
        m27655e();
        this.f22772q = true;
        C8126b c8126b = this.f22761f;
        if (c8126b != null) {
            c8126b.m27738a(c7592e, i2, campaignEx);
        }
    }

    /* renamed from: e */
    private void m27655e() {
        this.f22780y.removeCallbacks(this.f22781z);
    }

    /* renamed from: c */
    private void m27649c(CampaignEx campaignEx, int i2) {
        this.f22763h.clearResState();
        if (!TextUtils.isEmpty(campaignEx.getAdZip())) {
            m27658f(campaignEx, i2);
        }
        if (campaignEx.isDynamicView()) {
            return;
        }
        if (!TextUtils.isEmpty(campaignEx.getAdHtml())) {
            m27656e(campaignEx, i2);
        }
        if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
            m27659g(campaignEx, i2);
        }
        if (TextUtils.isEmpty(campaignEx.getImageUrl())) {
            return;
        }
        m27652d(campaignEx, i2);
    }

    /* renamed from: d */
    private void m27652d(final CampaignEx campaignEx, final int i2) {
        C8121b.m27621a(this.f22763h, campaignEx, new InterfaceC8163a() { // from class: com.mbridge.msdk.splash.c.c.4
            @Override // com.mbridge.msdk.splash.view.nativeview.InterfaceC8163a
            /* renamed from: a */
            public final void mo27673a() {
                if (campaignEx.isDynamicView() && C8122c.this.f22763h != null) {
                    C8122c.this.f22763h.setImageReady(true);
                    C8122c.m27647b(C8122c.this, campaignEx, i2);
                }
                C8122c.this.m27646b(campaignEx, i2);
            }

            @Override // com.mbridge.msdk.splash.view.nativeview.InterfaceC8163a
            /* renamed from: b */
            public final void mo27674b() {
                if (!campaignEx.isDynamicView() || C8122c.this.f22763h == null) {
                    return;
                }
                C8122c.this.f22763h.setImageReady(false);
                C7592e c7592e = new C7592e(4, "Image resource load faile");
                C8122c c8122c = C8122c.this;
                c8122c.m27638a(c7592e, c8122c.f22769n, i2, campaignEx);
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
        m27644a("file:////" + r9.getAbsolutePath(), r11, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e6, code lost:
    
        m27638a(new com.mbridge.msdk.foundation.entity.C7592e(4, "html file write failed"), r10.f22769n, r12, r11);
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
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m27656e(com.mbridge.msdk.foundation.entity.CampaignEx r11, int r12) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.splash.p390c.C8122c.m27656e(com.mbridge.msdk.foundation.entity.CampaignEx, int):void");
    }

    /* renamed from: f */
    private void m27658f(final CampaignEx campaignEx, final int i2) {
        if (campaignEx.isDynamicView()) {
            C7736k.m26362a(campaignEx.getAdZip());
            return;
        }
        this.f22774s = new C8528g.d() { // from class: com.mbridge.msdk.splash.c.c.5
            @Override // com.mbridge.msdk.videocommon.download.C8528g.a
            /* renamed from: a */
            public final void mo24034a(String str, String str2, boolean z) {
                Message obtain = Message.obtain();
                obtain.what = 1;
                obtain.obj = campaignEx;
                obtain.arg1 = i2;
                C8122c.this.f22780y.sendMessage(obtain);
            }

            @Override // com.mbridge.msdk.videocommon.download.C8528g.a
            /* renamed from: a */
            public final void mo24033a(String str, String str2) {
                C7592e c7592e = new C7592e(6, str);
                C8122c c8122c = C8122c.this;
                c8122c.m27638a(c7592e, c8122c.f22769n, i2, campaignEx);
                Message obtain = Message.obtain();
                obtain.what = 2;
                Bundle bundle = new Bundle();
                bundle.putSerializable("campaignex", campaignEx);
                bundle.putString(NotificationCompat.CATEGORY_MESSAGE, str);
                obtain.obj = bundle;
                C8122c.this.f22780y.sendMessage(obtain);
            }
        };
        HashMap hashMap = new HashMap();
        hashMap.put(MBridgeConstans.KEY_H3C, String.valueOf((campaignEx == null || campaignEx.getAabEntity() == null) ? 0 : campaignEx.getAabEntity().h3c));
        C8528g.m28933a().m28938a(hashMap, campaignEx.getAdZip(), this.f22774s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m27644a(String str, final CampaignEx campaignEx, final int i2) {
        C8124e c8124e;
        C8124e.c cVar = new C8124e.c();
        cVar.m27733c(this.f22757b);
        cVar.m27731b(this.f22758c);
        cVar.m27727a(campaignEx);
        cVar.m27728a(str);
        cVar.m27729a(this.f22765j);
        cVar.m27726a(this.f22766k);
        C8124e.b bVar = new C8124e.b() { // from class: com.mbridge.msdk.splash.c.c.7
            @Override // com.mbridge.msdk.splash.p390c.C8124e.b
            /* renamed from: a */
            public final void mo27675a() {
                if (campaignEx.isHasMBTplMark()) {
                    return;
                }
                C8122c.m27650c(C8122c.this, campaignEx, i2);
            }

            @Override // com.mbridge.msdk.splash.p390c.C8124e.b
            /* renamed from: a */
            public final void mo27677a(String str2) {
                C8122c.m27642a(C8122c.this, str2, i2, campaignEx);
            }

            @Override // com.mbridge.msdk.splash.p390c.C8124e.b
            /* renamed from: a */
            public final void mo27676a(int i3) {
                if (i3 == 1) {
                    C8122c.m27650c(C8122c.this, campaignEx, i2);
                } else {
                    C8122c.m27642a(C8122c.this, "readyState 2", i2, campaignEx);
                }
            }
        };
        c8124e = C8124e.a.f22841a;
        c8124e.m27723a(this.f22763h, cVar, bVar);
    }

    /* renamed from: g */
    private void m27659g(final CampaignEx campaignEx, int i2) {
        this.f22773r = new InterfaceC8536a() { // from class: com.mbridge.msdk.splash.c.c.8
            @Override // com.mbridge.msdk.videocommon.listener.InterfaceC8536a
            /* renamed from: a */
            public final void mo24039a(String str) {
                C8122c.this.f22763h.setVideoReady(true);
                Message obtain = Message.obtain();
                obtain.obj = campaignEx;
                obtain.what = 3;
                C8122c.this.f22780y.sendMessage(obtain);
            }

            @Override // com.mbridge.msdk.videocommon.listener.InterfaceC8536a
            /* renamed from: a */
            public final void mo24040a(String str, String str2) {
                C8122c.this.f22763h.setVideoReady(false);
                C7592e c7592e = new C7592e(4, str);
                C8122c c8122c = C8122c.this;
                c8122c.m27638a(c7592e, c8122c.f22769n, C8122c.this.f22770o, campaignEx);
                Message obtain = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putSerializable("campaignex", campaignEx);
                bundle.putString(NotificationCompat.CATEGORY_MESSAGE, str);
                obtain.obj = bundle;
                obtain.what = 2;
                C8122c.this.f22780y.sendMessage(obtain);
            }
        };
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        copyOnWriteArrayList.add(campaignEx);
        C8524c.getInstance().createUnitCache(this.f22762g, this.f22757b, copyOnWriteArrayList, 297, this.f22773r);
        if (!C8524c.getInstance().m28923a(297, this.f22757b, campaignEx.isBidCampaign())) {
            C8524c.getInstance().load(this.f22757b);
        } else {
            this.f22763h.setVideoReady(true);
            m27646b(campaignEx, i2);
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m27640a(C8122c c8122c, CampaignUnit campaignUnit, int i2, String str, String str2) {
        ArrayList arrayList;
        boolean z = true;
        CampaignEx campaignEx = null;
        if (campaignUnit == null || campaignUnit.getAds() == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            CampaignEx campaignEx2 = campaignUnit.getAds().get(0);
            campaignEx2.setCampaignUnitId(c8122c.f22757b);
            c8122c.f22775t = campaignUnit.getSessionId();
            if (campaignEx2.getOfferType() != 99 && (!TextUtils.isEmpty(campaignEx2.getAdZip()) || !TextUtils.isEmpty(campaignEx2.getAdHtml()))) {
                if (C7717af.m26274b(campaignEx2)) {
                    campaignEx2.setRtinsType(C7717af.m26282c(c8122c.f22762g, campaignEx2.getPackageName()) ? 1 : 2);
                }
                if (campaignEx2.getWtick() == 1 || !C7717af.m26282c(c8122c.f22762g, campaignEx2.getPackageName())) {
                    arrayList.add(campaignEx2);
                } else if (C7717af.m26274b(campaignEx2)) {
                    arrayList.add(campaignEx2);
                } else {
                    C7717af.m26260a(c8122c.f22757b, campaignEx2, C7604a.f20499w);
                }
            }
        }
        if (arrayList == null || arrayList.size() <= 0) {
            C7592e c7592e = new C7592e(11, "APP ALREADY INSTALLED");
            if (campaignUnit != null && campaignUnit.getAds() != null && campaignUnit.getAds().size() != 0) {
                campaignEx = campaignUnit.getAds().get(0);
            }
            c8122c.m27638a(c7592e, str2, i2, campaignEx);
            try {
                if (TextUtils.isEmpty(str2)) {
                    z = false;
                }
                C7701q.m26138a(C7535b.m25216d().m25238g(), c7592e, str, z, campaignUnit);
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
            int i3 = c8122c.f22776u + 1;
            c8122c.f22776u = i3;
            C7356h c7356h = c8122c.f22764i;
            if (c7356h == null || i3 > c7356h.m24449v()) {
                c8122c.f22776u = 0;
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
        c8122c.m27635a(campaignEx3, i2);
    }

    /* renamed from: b */
    static /* synthetic */ void m27647b(C8122c c8122c, final CampaignEx campaignEx, final int i2) {
        C8120a c8120a;
        if (campaignEx.isDynamicView()) {
            C8118c.a aVar = new C8118c.a();
            aVar.m27603b(c8122c.f22757b).m27600a(c8122c.f22758c).m27601a(c8122c.f22765j).m27599a(campaignEx).m27598a(c8122c.f22766k).m27609h(c8122c.f22779x);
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
                        aVar.m27602b(Integer.parseInt(queryParameter));
                    }
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        aVar.m27604c(Integer.parseInt(queryParameter2));
                    }
                    if (!TextUtils.isEmpty(queryParameter3)) {
                        aVar.m27605d(Integer.parseInt(queryParameter3));
                    }
                    if (!TextUtils.isEmpty(queryParameter4)) {
                        aVar.m27606e(Integer.parseInt(queryParameter4));
                    }
                    if (!TextUtils.isEmpty(queryParameter5)) {
                        aVar.m27607f(Integer.parseInt(queryParameter5));
                    }
                    if (!TextUtils.isEmpty(queryParameter6)) {
                        aVar.m27608g(Integer.parseInt(queryParameter6));
                    }
                    if (!TextUtils.isEmpty(queryParameter7)) {
                        aVar.m27610i(Integer.parseInt(queryParameter7) == 0 ? 0 : 1);
                    }
                }
            } catch (Throwable th) {
                C7712aa.m26198d(f22756a, th.getMessage());
            }
            c8120a = C8120a.a.f22747a;
            c8120a.m27615a(c8122c.f22763h, new C8118c(aVar), new InterfaceC8119a() { // from class: com.mbridge.msdk.splash.c.c.6
                @Override // com.mbridge.msdk.splash.p389b.InterfaceC8119a
                /* renamed from: a */
                public final void mo27611a(View view) {
                    if (C8122c.this.f22763h != null) {
                        C8122c.this.f22763h.setDynamicView(true);
                        C8122c.this.f22763h.setSplashNativeView(view);
                        C8122c.this.m27646b(campaignEx, i2);
                    }
                }

                @Override // com.mbridge.msdk.splash.p389b.InterfaceC8119a
                /* renamed from: a */
                public final void mo27612a(String str) {
                    C7592e c7592e = new C7592e(9, str);
                    C8122c c8122c2 = C8122c.this;
                    c8122c2.m27638a(c7592e, c8122c2.f22769n, i2, campaignEx);
                }
            });
        }
    }

    /* renamed from: c */
    static /* synthetic */ void m27650c(C8122c c8122c, CampaignEx campaignEx, int i2) {
        if (c8122c.f22763h.isH5Ready()) {
            return;
        }
        c8122c.f22763h.setH5Ready(true);
        c8122c.m27646b(campaignEx, i2);
    }

    /* renamed from: a */
    static /* synthetic */ void m27642a(C8122c c8122c, String str, int i2, CampaignEx campaignEx) {
        c8122c.m27638a(new C7592e(9, str), c8122c.f22769n, i2, campaignEx);
    }
}
