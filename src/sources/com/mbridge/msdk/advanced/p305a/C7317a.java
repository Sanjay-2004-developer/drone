package com.mbridge.msdk.advanced.p305a;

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
import com.mbridge.msdk.advanced.common.C7326b;
import com.mbridge.msdk.advanced.common.C7327c;
import com.mbridge.msdk.advanced.p306b.C7321b;
import com.mbridge.msdk.advanced.p307c.C7324a;
import com.mbridge.msdk.advanced.p308d.AbstractC7330c;
import com.mbridge.msdk.advanced.p308d.C7328a;
import com.mbridge.msdk.advanced.p309js.C7336a;
import com.mbridge.msdk.advanced.p309js.C7337b;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedView;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7592e;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.C7609b;
import com.mbridge.msdk.foundation.same.net.p351g.C7656b;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.same.p339a.C7608d;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7722ak;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.mbsignalcommon.p379b.C7858b;
import com.mbridge.msdk.p312c.C7356h;
import com.mbridge.msdk.videocommon.download.C8522a;
import com.mbridge.msdk.videocommon.download.C8524c;
import com.mbridge.msdk.videocommon.download.C8528g;
import com.mbridge.msdk.videocommon.listener.InterfaceC8536a;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: NativeAdvancedLoadManager.java */
/* renamed from: com.mbridge.msdk.advanced.a.a */
/* loaded from: classes3.dex */
public final class C7317a {

    /* renamed from: a */
    private static String f18668a = "NativeAdvancedLoadManager";

    /* renamed from: b */
    private String f18669b;

    /* renamed from: c */
    private String f18670c;

    /* renamed from: d */
    private long f18671d;

    /* renamed from: e */
    private C7321b f18672e;

    /* renamed from: g */
    private MBNativeAdvancedView f18674g;

    /* renamed from: h */
    private C7356h f18675h;

    /* renamed from: i */
    private CampaignEx f18676i;

    /* renamed from: j */
    private int f18677j;

    /* renamed from: k */
    private int f18678k;

    /* renamed from: l */
    private int f18679l;

    /* renamed from: m */
    private int f18680m;

    /* renamed from: n */
    private String f18681n;

    /* renamed from: o */
    private int f18682o;

    /* renamed from: p */
    private boolean f18683p;

    /* renamed from: q */
    private volatile boolean f18684q;

    /* renamed from: r */
    private InterfaceC8536a f18685r;

    /* renamed from: s */
    private C8528g.d f18686s;

    /* renamed from: t */
    private C8528g.d f18687t;

    /* renamed from: u */
    private String f18688u;

    /* renamed from: v */
    private int f18689v;

    /* renamed from: x */
    private List<CampaignEx> f18691x;

    /* renamed from: w */
    private String f18690w = "";

    /* renamed from: y */
    private Handler f18692y = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.advanced.a.a.1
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
                C7317a.m24000a(C7317a.this, C8528g.m28933a().m28939b(campaignEx.getAdZip()), campaignEx, i3);
                return;
            }
            if (i2 == 2) {
                Object obj3 = message.obj;
                try {
                    if (obj3 instanceof Bundle) {
                        String string = ((Bundle) obj3).getString(NotificationCompat.CATEGORY_MESSAGE);
                        CampaignEx campaignEx2 = (CampaignEx) ((Bundle) obj3).getSerializable("campaignex");
                        C7592e c7592e = new C7592e(6, string);
                        C7317a c7317a = C7317a.this;
                        c7317a.m24005a(c7592e, c7317a.f18681n, C7317a.this.f18682o, campaignEx2);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    C7592e c7592e2 = new C7592e(6, e2.getMessage());
                    C7317a c7317a2 = C7317a.this;
                    c7317a2.m24005a(c7592e2, c7317a2.f18681n, C7317a.this.f18682o, (CampaignEx) null);
                    return;
                }
            }
            if (i2 == 3) {
                Object obj4 = message.obj;
                if (obj4 == null || !(obj4 instanceof CampaignEx)) {
                    return;
                }
                C7317a c7317a3 = C7317a.this;
                c7317a3.m24008b((CampaignEx) obj4, c7317a3.f18682o);
                return;
            }
            if (i2 == 4) {
                Object obj5 = message.obj;
                if (obj5 == null || !(obj5 instanceof CampaignEx)) {
                    return;
                }
                if (C7317a.this.f18674g != null) {
                    C7317a.this.f18674g.setEndCardReady(true);
                }
                C7317a c7317a4 = C7317a.this;
                c7317a4.m24008b((CampaignEx) obj5, c7317a4.f18682o);
                return;
            }
            if (i2 == 5 && (obj = message.obj) != null && (obj instanceof CampaignEx)) {
                if (C7317a.this.f18674g != null) {
                    C7317a.this.f18674g.setVideoReady(true);
                }
                C7317a c7317a5 = C7317a.this;
                c7317a5.m24008b((CampaignEx) obj, c7317a5.f18682o);
            }
        }
    };

    /* renamed from: z */
    private Runnable f18693z = new Runnable() { // from class: com.mbridge.msdk.advanced.a.a.5
        @Override // java.lang.Runnable
        public final void run() {
            C7592e c7592e = new C7592e(2, "load timeout");
            C7317a c7317a = C7317a.this;
            c7317a.m24005a(c7592e, c7317a.f18681n, C7317a.this.f18682o, (CampaignEx) null);
        }
    };

    /* renamed from: f */
    private Context f18673f = C7535b.m25216d().m25238g();

    public C7317a(String str, String str2, long j2) {
        this.f18670c = str;
        this.f18669b = str2;
    }

    /* renamed from: a */
    public final void m24029a(C7356h c7356h) {
        this.f18675h = c7356h;
    }

    /* renamed from: a */
    public final void m24028a(MBNativeAdvancedView mBNativeAdvancedView) {
        this.f18674g = mBNativeAdvancedView;
    }

    /* renamed from: a */
    public final void m24025a(int i2) {
        this.f18677j = i2;
    }

    /* renamed from: a */
    public final void m24026a(int i2, int i3) {
        this.f18680m = i2;
        this.f18679l = i3;
    }

    /* renamed from: a */
    public final void m24030a(String str, int i2) {
        CampaignEx m24075a;
        this.f18684q = false;
        this.f18681n = str;
        this.f18682o = i2;
        this.f18676i = null;
        if (this.f18674g == null) {
            m24005a(new C7592e(0, "MBAdvancedNativeView is null"), str, i2, (CampaignEx) null);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            m24075a = C7319c.m24075a(this.f18674g, this.f18670c, this.f18669b, str, this.f18677j, false, false);
        } else {
            m24075a = C7319c.m24075a(this.f18674g, this.f18670c, this.f18669b, str, this.f18677j, false, true);
        }
        long timestamp = m24075a != null ? m24075a.getTimestamp() : 0L;
        C7356h c7356h = this.f18675h;
        if (c7356h != null && c7356h.m24441n() == 1 && this.f18674g != null && m24075a != null) {
            m24001a(m24075a, i2);
            return;
        }
        this.f18683p = false;
        C7356h c7356h2 = this.f18675h;
        if (c7356h2 != null) {
            List<Integer> m24446s = c7356h2.m24446s();
            if (m24446s != null && m24446s.size() > 0) {
                this.f18671d = m24446s.get(0).intValue() * 1000;
            } else {
                this.f18671d = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
            }
        } else {
            this.f18671d = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
        }
        if (this.f18675h == null || timestamp <= 0 || !TextUtils.isEmpty(str)) {
            m23994a(this.f18671d);
            m23995a(this.f18673f, str, i2);
            return;
        }
        if (System.currentTimeMillis() - timestamp > this.f18675h.m24451x() * 1000) {
            m23994a(this.f18671d);
            m23995a(this.f18673f, str, i2);
        } else {
            m24001a(m24075a, i2);
        }
    }

    /* renamed from: a */
    private void m23994a(long j2) {
        this.f18692y.postDelayed(this.f18693z, j2);
    }

    /* renamed from: a */
    public final String m24023a() {
        return this.f18690w;
    }

    /* renamed from: b */
    public final String m24031b() {
        return C7609b.m25670a(this.f18691x);
    }

    /* renamed from: a */
    private void m23995a(Context context, final String str, final int i2) {
        try {
            if (context == null) {
                m24005a(new C7592e(0, "Context is null"), str, i2, (CampaignEx) null);
                return;
            }
            if (C7722ak.m26317a(this.f18669b)) {
                m24005a(new C7592e(0, "UnitId is null"), str, i2, (CampaignEx) null);
                return;
            }
            try {
                C7319c.m24079a(this.f18669b);
            } catch (Throwable th) {
                C7712aa.m26198d(f18668a, th.getMessage());
            }
            C7663d m23991a = m23991a(i2, this.f18688u);
            if (m23991a == null) {
                m24005a(new C7592e(0, "Load param is null"), str, i2, (CampaignEx) null);
                return;
            }
            if (m23991a != null && !TextUtils.isEmpty(str)) {
                m23991a.m25843a("token", str);
            }
            String m26297h = C7717af.m26297h(this.f18669b);
            if (!TextUtils.isEmpty(m26297h)) {
                m23991a.m25843a("j", m26297h);
            }
            C7328a c7328a = new C7328a(context);
            AbstractC7330c abstractC7330c = new AbstractC7330c(i2) { // from class: com.mbridge.msdk.advanced.a.a.6
                @Override // com.mbridge.msdk.advanced.p308d.AbstractC7330c
                /* renamed from: a */
                public final void mo24042a(final CampaignUnit campaignUnit, final int i3) {
                    try {
                        C7317a c7317a = C7317a.this;
                        C7317a.m23998a(c7317a, campaignUnit, i3, c7317a.f18669b, str);
                        C7317a.this.f18690w = campaignUnit.getRequestId();
                        C7317a.this.f18691x = campaignUnit.getAds();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        if (C7317a.this.f18692y != null) {
                            C7317a.this.f18692y.post(new Runnable() { // from class: com.mbridge.msdk.advanced.a.a.6.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C7592e c7592e = new C7592e(3, "Exception after load success");
                                    C7317a c7317a2 = C7317a.this;
                                    String str2 = str;
                                    int i4 = i3;
                                    CampaignUnit campaignUnit2 = campaignUnit;
                                    c7317a2.m24005a(c7592e, str2, i4, (campaignUnit2 == null || campaignUnit2.getAds() == null || campaignUnit.getAds().size() == 0) ? null : campaignUnit.getAds().get(0));
                                }
                            });
                        }
                        C7317a.this.f18689v = 0;
                    }
                }

                @Override // com.mbridge.msdk.advanced.p308d.AbstractC7330c
                /* renamed from: a */
                public final void mo24041a(int i3, final String str2) {
                    if (C7317a.this.f18692y != null) {
                        C7317a.this.f18692y.post(new Runnable() { // from class: com.mbridge.msdk.advanced.a.a.6.2
                            @Override // java.lang.Runnable
                            public final void run() {
                                C7317a.this.m24005a(new C7592e(3, str2), str, i2, (CampaignEx) null);
                            }
                        });
                    }
                    C7317a.this.f18689v = 0;
                }
            };
            abstractC7330c.m24151a(str);
            abstractC7330c.setUnitId(this.f18669b);
            abstractC7330c.setPlacementId(this.f18670c);
            abstractC7330c.setAdType(298);
            c7328a.choiceV3OrV5BySetting(1, m23991a, abstractC7330c, str);
        } catch (Exception e2) {
            e2.printStackTrace();
            m24005a(new C7592e(1, "Load exception"), str, i2, (CampaignEx) null);
            this.f18689v = 0;
        }
    }

    /* renamed from: a */
    private C7663d m23991a(int i2, String str) {
        String m25239h = C7535b.m25216d().m25239h();
        String md5 = SameMD5.getMD5(C7535b.m25216d().m25239h() + C7535b.m25216d().m25241j());
        C7663d c7663d = new C7663d();
        String m25658a = C7608d.m25658a(this.f18669b, "h5_native");
        String m26269b = C7717af.m26269b(this.f18673f, this.f18669b);
        C7656b.m25819a(c7663d, "app_id", m25239h);
        C7656b.m25819a(c7663d, MBridgeConstans.PROPERTIES_UNIT_ID, this.f18669b);
        if (!TextUtils.isEmpty(this.f18670c)) {
            C7656b.m25819a(c7663d, MBridgeConstans.PLACEMENT_ID, this.f18670c);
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
        C7656b.m25819a(c7663d, "ad_type", "298");
        C7656b.m25819a(c7663d, IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET, this.f18689v + "");
        C7656b.m25819a(c7663d, CampaignUnit.JSON_KEY_UNIT_SIZE, this.f18680m + "x" + this.f18679l);
        return c7663d;
    }

    /* renamed from: a */
    public final void m24027a(C7321b c7321b) {
        this.f18672e = c7321b;
    }

    /* renamed from: c */
    public final void m24032c() {
        if (this.f18672e != null) {
            this.f18672e = null;
        }
        m24005a(new C7592e(3, "LoadManager release"), this.f18681n, this.f18682o, (CampaignEx) null);
        if (this.f18685r != null) {
            this.f18685r = null;
        }
        if (this.f18686s != null) {
            this.f18686s = null;
        }
    }

    /* renamed from: a */
    private void m24001a(CampaignEx campaignEx, int i2) {
        this.f18676i = campaignEx;
        if (C7319c.m24080a(this.f18674g, campaignEx, this.f18670c, this.f18669b)) {
            m24008b(campaignEx, i2);
        } else {
            m24011c(campaignEx, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m24008b(CampaignEx campaignEx, int i2) {
        if (!C7319c.m24080a(this.f18674g, campaignEx, this.f18670c, this.f18669b) || this.f18684q) {
            return;
        }
        m24013d();
        C7319c.m24078a(campaignEx, this.f18669b);
        this.f18684q = true;
        C7321b c7321b = this.f18672e;
        if (c7321b != null) {
            c7321b.m24083a(campaignEx, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m24005a(C7592e c7592e, String str, int i2, CampaignEx campaignEx) {
        if (this.f18683p) {
            this.f18683p = false;
            m24004a(c7592e, i2, str);
        } else {
            m24003a(c7592e, i2, campaignEx);
        }
    }

    /* renamed from: a */
    private void m24004a(C7592e c7592e, int i2, String str) {
        CampaignEx m24075a = C7319c.m24075a(this.f18674g, this.f18670c, this.f18669b, str, this.f18677j, true, true);
        if (m24075a != null) {
            m24001a(m24075a, i2);
        } else {
            m24003a(c7592e, i2, m24075a);
        }
    }

    /* renamed from: a */
    private void m24003a(C7592e c7592e, int i2, CampaignEx campaignEx) {
        if (this.f18684q) {
            return;
        }
        m24013d();
        this.f18684q = true;
        C7321b c7321b = this.f18672e;
        if (c7321b != null) {
            c7321b.m24085a(c7592e, i2, campaignEx);
        }
    }

    /* renamed from: d */
    private void m24013d() {
        this.f18692y.removeCallbacks(this.f18693z);
    }

    /* renamed from: c */
    private void m24011c(CampaignEx campaignEx, int i2) {
        MBNativeAdvancedView mBNativeAdvancedView = this.f18674g;
        if (mBNativeAdvancedView != null) {
            mBNativeAdvancedView.clearResState();
        }
        if (!TextUtils.isEmpty(campaignEx.getAdZip())) {
            m24021h(campaignEx, i2);
        }
        if (!TextUtils.isEmpty(campaignEx.getAdHtml())) {
            m24020g(campaignEx, i2);
        }
        if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
            m24022i(campaignEx, i2);
        }
        if (!TextUtils.isEmpty(campaignEx.getImageUrl())) {
            m24018f(campaignEx, i2);
        }
        if (!TextUtils.isEmpty(campaignEx.getendcard_url())) {
            m24016e(campaignEx, i2);
        }
        if (TextUtils.isEmpty(campaignEx.getGifUrl())) {
            return;
        }
        m24014d(campaignEx, i2);
    }

    /* renamed from: d */
    private void m24014d(final CampaignEx campaignEx, final int i2) {
        C7617b.m25692a(C7535b.m25216d().m25238g()).m25705a(campaignEx.getGifUrl(), new InterfaceC7618c() { // from class: com.mbridge.msdk.advanced.a.a.7
            @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
            public final void onSuccessLoad(Bitmap bitmap, String str) {
                if (C7317a.this.f18692y != null) {
                    C7317a.this.f18692y.post(new Runnable() { // from class: com.mbridge.msdk.advanced.a.a.7.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C7317a.this.m24008b(campaignEx, i2);
                        }
                    });
                }
            }

            @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
            public final void onFailedLoad(String str, String str2) {
                if (C7317a.this.f18692y != null) {
                    C7317a.this.f18692y.post(new Runnable() { // from class: com.mbridge.msdk.advanced.a.a.7.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            C7317a.this.m24008b(campaignEx, i2);
                        }
                    });
                }
            }
        });
    }

    /* renamed from: e */
    private void m24016e(final CampaignEx campaignEx, final int i2) {
        this.f18687t = new C8528g.d() { // from class: com.mbridge.msdk.advanced.a.a.8
            @Override // com.mbridge.msdk.videocommon.download.C8528g.a
            /* renamed from: a */
            public final void mo24034a(String str, String str2, boolean z) {
                if (C7317a.this.f18692y != null) {
                    Message obtain = Message.obtain();
                    obtain.what = 4;
                    obtain.obj = campaignEx;
                    obtain.arg1 = i2;
                    C7317a.this.f18692y.sendMessage(obtain);
                }
            }

            @Override // com.mbridge.msdk.videocommon.download.C8528g.a
            /* renamed from: a */
            public final void mo24033a(String str, String str2) {
                if (C7317a.this.f18674g != null) {
                    C7317a.this.f18674g.setEndCardReady(false);
                }
                C7592e c7592e = new C7592e(7, str);
                C7317a c7317a = C7317a.this;
                c7317a.m24005a(c7592e, c7317a.f18681n, C7317a.this.f18682o, campaignEx);
                Message obtain = Message.obtain();
                obtain.what = 2;
                Bundle bundle = new Bundle();
                bundle.putSerializable("campaignex", campaignEx);
                bundle.putString(NotificationCompat.CATEGORY_MESSAGE, str);
                obtain.obj = bundle;
                C7317a.this.f18692y.sendMessage(obtain);
            }
        };
        HashMap hashMap = new HashMap();
        hashMap.put(MBridgeConstans.KEY_H3C, String.valueOf((campaignEx == null || campaignEx.getAabEntity() == null) ? 0 : campaignEx.getAabEntity().h3c));
        C8528g.m28933a().m28938a(hashMap, campaignEx.getendcard_url(), this.f18687t);
    }

    /* renamed from: f */
    private void m24018f(final CampaignEx campaignEx, final int i2) {
        C7617b.m25692a(C7535b.m25216d().m25238g()).m25705a(campaignEx.getImageUrl(), new InterfaceC7618c() { // from class: com.mbridge.msdk.advanced.a.a.9
            @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
            public final void onSuccessLoad(Bitmap bitmap, String str) {
                if (C7317a.this.f18692y != null) {
                    C7317a.this.f18692y.post(new Runnable() { // from class: com.mbridge.msdk.advanced.a.a.9.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C7317a.this.m24008b(campaignEx, i2);
                        }
                    });
                }
            }

            @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
            public final void onFailedLoad(String str, String str2) {
                if (C7317a.this.f18692y != null) {
                    C7317a.this.f18692y.post(new Runnable() { // from class: com.mbridge.msdk.advanced.a.a.9.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            C7317a.this.m24008b(campaignEx, i2);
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
        r0 = r9.f18692y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d2, code lost:
    
        if (r0 == null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d4, code lost:
    
        r0.post(new com.mbridge.msdk.advanced.p305a.C7317a.AnonymousClass10(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e9, code lost:
    
        if (r4 == null) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0109, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00dd, code lost:
    
        m24005a(new com.mbridge.msdk.foundation.entity.C7592e(6, "html file write failed"), r9.f18681n, r11, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0098, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0096, code lost:
    
        if (r4 != null) goto L25;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m24020g(final com.mbridge.msdk.foundation.entity.CampaignEx r10, final int r11) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.advanced.p305a.C7317a.m24020g(com.mbridge.msdk.foundation.entity.CampaignEx, int):void");
    }

    /* renamed from: h */
    private void m24021h(final CampaignEx campaignEx, final int i2) {
        this.f18686s = new C8528g.d() { // from class: com.mbridge.msdk.advanced.a.a.11
            @Override // com.mbridge.msdk.videocommon.download.C8528g.a
            /* renamed from: a */
            public final void mo24034a(String str, String str2, boolean z) {
                Message obtain = Message.obtain();
                obtain.what = 1;
                obtain.obj = campaignEx;
                obtain.arg1 = i2;
                C7317a.this.f18692y.sendMessage(obtain);
            }

            @Override // com.mbridge.msdk.videocommon.download.C8528g.a
            /* renamed from: a */
            public final void mo24033a(String str, String str2) {
                C7592e c7592e = new C7592e(6, str);
                C7317a c7317a = C7317a.this;
                c7317a.m24005a(c7592e, c7317a.f18681n, C7317a.this.f18682o, campaignEx);
                Message obtain = Message.obtain();
                obtain.what = 2;
                Bundle bundle = new Bundle();
                bundle.putSerializable("campaignex", campaignEx);
                bundle.putString(NotificationCompat.CATEGORY_MESSAGE, str);
                obtain.obj = bundle;
                C7317a.this.f18692y.sendMessage(obtain);
            }
        };
        HashMap hashMap = new HashMap();
        hashMap.put(MBridgeConstans.KEY_H3C, String.valueOf((campaignEx == null || campaignEx.getAabEntity() == null) ? 0 : campaignEx.getAabEntity().h3c));
        C8528g.m28933a().m28938a(hashMap, campaignEx.getAdZip(), this.f18686s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m24002a(CampaignEx campaignEx, String str, int i2) {
        m24005a(new C7592e(9, str), this.f18681n, i2, campaignEx);
        m24009b(campaignEx, str, 2);
    }

    /* renamed from: b */
    private void m24009b(CampaignEx campaignEx, String str, int i2) {
        C7324a.m24132b(C7327c.m24139a().m24146c(campaignEx.getId()).m24144b(this.f18669b).m24147d(campaignEx.getRequestId()).m24150g(campaignEx.getRequestIdNotice()).m24149f(str).m24143b(i2).m24141a(campaignEx.isBidCampaign()), this.f18669b);
    }

    /* renamed from: i */
    private void m24022i(final CampaignEx campaignEx, int i2) {
        this.f18685r = new InterfaceC8536a() { // from class: com.mbridge.msdk.advanced.a.a.4
            @Override // com.mbridge.msdk.videocommon.listener.InterfaceC8536a
            /* renamed from: a */
            public final void mo24039a(String str) {
                Message obtain = Message.obtain();
                obtain.obj = campaignEx;
                obtain.what = 5;
                C7317a.this.f18692y.sendMessage(obtain);
            }

            @Override // com.mbridge.msdk.videocommon.listener.InterfaceC8536a
            /* renamed from: a */
            public final void mo24040a(String str, String str2) {
                C7592e c7592e = new C7592e(6, str);
                C7317a c7317a = C7317a.this;
                c7317a.m24005a(c7592e, c7317a.f18681n, C7317a.this.f18682o, campaignEx);
                Message obtain = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putSerializable("campaignex", campaignEx);
                bundle.putString(NotificationCompat.CATEGORY_MESSAGE, str);
                obtain.obj = bundle;
                obtain.what = 2;
                C7317a.this.f18692y.sendMessage(obtain);
            }
        };
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        copyOnWriteArrayList.add(campaignEx);
        C8524c.getInstance().createUnitCache(this.f18673f, this.f18669b, copyOnWriteArrayList, 298, this.f18685r);
        if (!C8524c.getInstance().m28923a(298, this.f18669b, campaignEx.isBidCampaign())) {
            C8524c.getInstance().load(this.f18669b);
        } else {
            this.f18674g.setVideoReady(true);
            m24008b(campaignEx, i2);
        }
    }

    /* renamed from: a */
    public final String m24024a(String str) {
        if (this.f18676i == null) {
            return "";
        }
        try {
            C8522a m28919a = C8524c.getInstance().m28919a(this.f18669b, this.f18676i.getId() + this.f18676i.getVideoUrlEncode() + this.f18676i.getBidToken());
            if (m28919a == null || m28919a.m28905j() != 5) {
                return str;
            }
            String m28903h = m28919a.m28903h();
            return new File(m28903h).exists() ? m28903h : str;
        } catch (Exception e2) {
            C7712aa.m26198d(f18668a, e2.getMessage());
            return str;
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m24000a(C7317a c7317a, final String str, final CampaignEx campaignEx, final int i2) {
        MBNativeAdvancedView mBNativeAdvancedView = c7317a.f18674g;
        if (mBNativeAdvancedView == null || mBNativeAdvancedView.getAdvancedNativeWebview() == null) {
            return;
        }
        C7324a.m24130a(C7327c.m24139a().m24146c(campaignEx.getId()).m24147d(campaignEx.getRequestId()).m24150g(campaignEx.getRequestIdNotice()).m24144b(c7317a.f18669b).m24141a(campaignEx.isBidCampaign()), c7317a.f18669b);
        C7337b c7337b = new C7337b(c7317a.f18674g.getContext(), c7317a.f18670c, c7317a.f18669b);
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignEx);
        c7337b.m24175a(arrayList);
        c7337b.m24172a(c7317a.f18677j);
        c7337b.m24176b(c7317a.f18678k);
        c7317a.f18674g.setAdvancedNativeSignalCommunicationImpl(c7337b);
        final long currentTimeMillis = System.currentTimeMillis();
        final MBNativeAdvancedWebview advancedNativeWebview = c7317a.f18674g.getAdvancedNativeWebview();
        if (advancedNativeWebview == null) {
            c7317a.m24002a(campaignEx, "webview is null", i2);
            return;
        }
        if (advancedNativeWebview != null && advancedNativeWebview.isDestoryed()) {
            c7317a.m24002a(campaignEx, "webview is destroyed", i2);
            return;
        }
        advancedNativeWebview.setWebViewListener(new C7858b() { // from class: com.mbridge.msdk.advanced.a.a.2
            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
            /* renamed from: a */
            public final void mo24035a(WebView webView, int i3) {
                super.mo24035a(webView, i3);
                if (i3 == 1) {
                    C7317a.this.f18674g.setH5Ready(true);
                    C7326b.m24136a(C7317a.this.f18670c + C7317a.this.f18669b + campaignEx.getRequestId(), true);
                    C7317a.m24007b(C7317a.this, campaignEx, i2);
                    C7324a.m24129a(C7535b.m25216d().m25238g(), campaignEx, C7317a.this.f18669b, "", currentTimeMillis, 1);
                    return;
                }
                C7317a.this.m24002a(campaignEx, "readyState 2", i2);
                C7324a.m24129a(C7535b.m25216d().m25238g(), campaignEx, C7317a.this.f18669b, "readyState 2", currentTimeMillis, 3);
            }

            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
            /* renamed from: a */
            public final void mo24036a(WebView webView, int i3, String str2, String str3) {
                super.mo24036a(webView, i3, str2, str3);
                C7317a.this.m24002a(campaignEx, str2, i2);
                C7324a.m24129a(C7535b.m25216d().m25238g(), campaignEx, C7317a.this.f18669b, "error code:" + i3 + str2, currentTimeMillis, 3);
            }

            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
            /* renamed from: a */
            public final void mo24037a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                super.mo24037a(webView, sslErrorHandler, sslError);
                C7317a.this.m24002a(campaignEx, "onReceivedSslError:" + sslError.getUrl(), i2);
                C7324a.m24129a(C7535b.m25216d().m25238g(), campaignEx, C7317a.this.f18669b, "error url:" + sslError.getUrl(), currentTimeMillis, 3);
            }

            @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
            /* renamed from: a */
            public final void mo24038a(WebView webView, String str2) {
                super.mo24038a(webView, str2);
                if (!campaignEx.isHasMBTplMark()) {
                    C7317a.this.f18674g.setH5Ready(true);
                    C7326b.m24136a(C7317a.this.f18670c + C7317a.this.f18669b + campaignEx.getRequestId(), true);
                    C7317a.m24007b(C7317a.this, campaignEx, i2);
                    C7324a.m24129a(C7535b.m25216d().m25238g(), campaignEx, C7317a.this.f18669b, "", currentTimeMillis, 1);
                }
                C7336a.m24165a(webView);
            }
        });
        if (!advancedNativeWebview.isDestoryed()) {
            Handler handler = c7317a.f18692y;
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
        c7317a.m24005a(new C7592e(9, "webview has destory"), c7317a.f18681n, i2, campaignEx);
        C7324a.m24129a(C7535b.m25216d().m25238g(), campaignEx, c7317a.f18669b, "webview had destory", currentTimeMillis, 3);
    }

    /* renamed from: a */
    static /* synthetic */ void m23998a(C7317a c7317a, CampaignUnit campaignUnit, int i2, String str, String str2) {
        ArrayList arrayList;
        boolean z = true;
        CampaignEx campaignEx = null;
        if (campaignUnit == null || campaignUnit.getAds() == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            CampaignEx campaignEx2 = campaignUnit.getAds().get(0);
            campaignEx2.setCampaignUnitId(c7317a.f18669b);
            c7317a.f18688u = campaignUnit.getSessionId();
            if (campaignEx2.getOfferType() != 99 && (!TextUtils.isEmpty(campaignEx2.getAdZip()) || !TextUtils.isEmpty(campaignEx2.getAdHtml()))) {
                if (C7717af.m26274b(campaignEx2)) {
                    campaignEx2.setRtinsType(C7717af.m26282c(c7317a.f18673f, campaignEx2.getPackageName()) ? 1 : 2);
                }
                if (campaignEx2.getWtick() == 1 || !C7717af.m26282c(c7317a.f18673f, campaignEx2.getPackageName())) {
                    arrayList.add(campaignEx2);
                } else if (C7717af.m26274b(campaignEx2)) {
                    arrayList.add(campaignEx2);
                } else {
                    C7717af.m26260a(c7317a.f18669b, campaignEx2, C7604a.f20499w);
                }
            }
        }
        if (arrayList == null || arrayList.size() <= 0) {
            C7592e c7592e = new C7592e(3, "invalid  campaign");
            if (campaignUnit != null && campaignUnit.getAds() != null && campaignUnit.getAds().size() != 0) {
                campaignEx = campaignUnit.getAds().get(0);
            }
            c7317a.m24005a(c7592e, str2, i2, campaignEx);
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
            int i3 = c7317a.f18689v + 1;
            c7317a.f18689v = i3;
            C7356h c7356h = c7317a.f18675h;
            if (c7356h == null || i3 > c7356h.m24449v()) {
                c7317a.f18689v = 0;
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
        c7317a.m24001a(campaignEx3, i2);
    }

    /* renamed from: b */
    static /* synthetic */ void m24007b(C7317a c7317a, CampaignEx campaignEx, int i2) {
        if (c7317a.f18674g.isH5Ready()) {
            c7317a.m24008b(campaignEx, i2);
            c7317a.m24009b(campaignEx, "", 1);
        }
    }
}
