package com.mbridge.msdk.interstitial.p359c;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.C7609b;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.interstitial.p357a.C7763a;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.out.InterstitialListener;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p312c.C7355g;
import com.mbridge.msdk.p312c.C7356h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: InterstitialController.java */
/* renamed from: com.mbridge.msdk.interstitial.c.a */
/* loaded from: classes3.dex */
public final class C7765a {

    /* renamed from: a */
    public static String f21336a;

    /* renamed from: c */
    public static Map<String, Integer> f21337c = new HashMap();

    /* renamed from: d */
    public static Map<String, Integer> f21338d = new HashMap();

    /* renamed from: e */
    public static Map<String, c> f21339e = new HashMap();

    /* renamed from: g */
    private Context f21342g;

    /* renamed from: h */
    private String f21343h;

    /* renamed from: i */
    private String f21344i;

    /* renamed from: j */
    private String f21345j;

    /* renamed from: k */
    private MBridgeIds f21346k;

    /* renamed from: l */
    private String f21347l;

    /* renamed from: m */
    private Handler f21348m;

    /* renamed from: n */
    private C7356h f21349n;

    /* renamed from: o */
    private InterstitialListener f21350o;

    /* renamed from: f */
    private String f21341f = "InterstitialController";

    /* renamed from: b */
    public boolean f21340b = false;

    /* renamed from: p */
    private String f21351p = "";

    /* renamed from: q */
    private String f21352q = "";

    /* renamed from: r */
    private String f21353r = "";

    /* renamed from: s */
    private boolean f21354s = false;

    /* renamed from: a */
    public static void m26559a(String str, int i2) {
        try {
            if (f21337c == null || TextUtils.isEmpty(str)) {
                return;
            }
            f21337c.put(str, Integer.valueOf(i2));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static int m26554a(String str) {
        Map<String, Integer> map;
        Integer num;
        try {
            if (TextUtils.isEmpty(str) || (map = f21337c) == null || !map.containsKey(str) || (num = f21337c.get(str)) == null) {
                return 0;
            }
            return num.intValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    /* renamed from: a */
    public final void m26575a(InterstitialListener interstitialListener) {
        this.f21350o = interstitialListener;
    }

    public C7765a() {
        try {
            this.f21348m = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.interstitial.c.a.1
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    if (message == null) {
                        return;
                    }
                    int i2 = message.what;
                    if (i2 == 1) {
                        if (C7765a.this.f21350o != null) {
                            C7765a.this.f21350o.onInterstitialLoadSuccess(C7765a.this.f21346k);
                            return;
                        }
                        return;
                    }
                    String str = "";
                    if (i2 == 2) {
                        if (C7765a.this.f21350o != null) {
                            if (message.obj != null && (message.obj instanceof String)) {
                                str = (String) message.obj;
                            }
                            C7765a.this.f21350o.onInterstitialLoadFail(C7765a.this.f21346k, TextUtils.isEmpty(str) ? "can't show because unknow error" : str);
                            return;
                        }
                        return;
                    }
                    try {
                        if (i2 == 3) {
                            C7765a.this.f21340b = true;
                            if (C7765a.this.f21350o != null) {
                                C7765a.this.f21350o.onInterstitialShowSuccess(C7765a.this.f21346k);
                                HashMap hashMap = new HashMap();
                                if (TextUtils.isEmpty(C7765a.this.f21347l)) {
                                    hashMap.put(MBridgeConstans.PROPERTIES_UNIT_ID, C7765a.this.f21346k.getUnitId());
                                }
                                C7697m.m26065a().m26090a("2000130", C7765a.this.f21347l, hashMap);
                                return;
                            }
                            return;
                        }
                        if (i2 == 4) {
                            if (C7765a.this.f21350o != null) {
                                String str2 = (message.obj == null || !(message.obj instanceof String)) ? "" : (String) message.obj;
                                String str3 = TextUtils.isEmpty(str2) ? "can't show because unknow error" : str2;
                                C7765a.this.f21350o.onInterstitialShowFail(C7765a.this.f21346k, str3);
                                HashMap hashMap2 = new HashMap();
                                hashMap2.put("code", "");
                                hashMap2.put("reason", str3);
                                hashMap2.put("failingURL", "");
                                if (TextUtils.isEmpty(C7765a.this.f21347l)) {
                                    hashMap2.put(MBridgeConstans.PROPERTIES_UNIT_ID, C7765a.this.f21346k.getUnitId());
                                }
                                C7697m.m26065a().m26090a("2000131", C7765a.this.f21347l, hashMap2);
                                return;
                            }
                            return;
                        }
                        if (i2 == 6) {
                            if (C7765a.this.f21350o != null) {
                                C7765a.this.f21350o.onInterstitialAdClick(C7765a.this.f21346k);
                            }
                        } else {
                            if (i2 != 7) {
                                return;
                            }
                            C7765a.this.f21340b = false;
                            if (C7765a.this.f21350o != null) {
                                C7765a.this.f21350o.onInterstitialClosed(C7765a.this.f21346k);
                                HashMap hashMap3 = new HashMap();
                                if (TextUtils.isEmpty(C7765a.this.f21347l)) {
                                    hashMap3.put(MBridgeConstans.PROPERTIES_UNIT_ID, C7765a.this.f21346k.getUnitId());
                                }
                                C7697m.m26065a().m26090a("2000152", C7765a.this.f21347l, hashMap3);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            };
        } catch (Exception e2) {
            try {
                e2.printStackTrace();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public final boolean m26576a(Context context, Map<String, Object> map) {
        try {
            this.f21354s = false;
        } catch (Exception e2) {
            e2.printStackTrace();
            this.f21354s = false;
        }
        if (map != null && context != null && map.containsKey(MBridgeConstans.PROPERTIES_UNIT_ID) && (map.get(MBridgeConstans.PROPERTIES_UNIT_ID) instanceof String)) {
            if (map.containsKey(MBridgeConstans.PROPERTIES_API_REUQEST_CATEGORY) && (map.get(MBridgeConstans.PROPERTIES_API_REUQEST_CATEGORY) instanceof String)) {
                this.f21345j = (String) map.get(MBridgeConstans.PROPERTIES_API_REUQEST_CATEGORY);
            }
            this.f21343h = (String) map.get(MBridgeConstans.PROPERTIES_UNIT_ID);
            this.f21342g = context;
            if (map.containsKey(MBridgeConstans.PLACEMENT_ID) && map.get(MBridgeConstans.PLACEMENT_ID) != null) {
                this.f21344i = (String) map.get(MBridgeConstans.PLACEMENT_ID);
            }
            this.f21346k = new MBridgeIds(this.f21344i, this.f21343h);
            this.f21354s = true;
            return this.f21354s;
        }
        return false;
    }

    /* renamed from: a */
    public final void m26574a() {
        try {
            if (this.f21342g == null) {
                m26563b("context is null");
                return;
            }
            if (TextUtils.isEmpty(this.f21343h)) {
                m26563b("unitid is null");
                return;
            }
            if (!this.f21354s) {
                m26563b("init error");
                return;
            }
            m26570e();
            try {
                C7356h c7356h = this.f21349n;
                if (c7356h != null) {
                    int m24444q = c7356h.m24444q();
                    int m24449v = this.f21349n.m24449v();
                    if (m24444q <= 0) {
                        m24444q = 1;
                    }
                    if (m24449v <= 0) {
                        m24449v = 1;
                    }
                    int i2 = m24449v * m24444q;
                    if (f21338d != null && !TextUtils.isEmpty(this.f21343h)) {
                        f21338d.put(this.f21343h, Integer.valueOf(i2));
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            m26560a(false);
        } catch (Exception e3) {
            e3.printStackTrace();
            m26563b("can't show because unknow error");
        }
    }

    /* renamed from: b */
    public final String m26577b() {
        if (this.f21340b) {
            return this.f21353r;
        }
        return this.f21351p;
    }

    /* renamed from: c */
    public final String m26578c() {
        return this.f21352q;
    }

    /* renamed from: d */
    public final void m26579d() {
        try {
            if (this.f21342g == null) {
                m26567c("context is null");
                return;
            }
            if (TextUtils.isEmpty(this.f21343h)) {
                m26567c("unitid is null");
                return;
            }
            if (!this.f21354s) {
                m26567c("init error");
                return;
            }
            MBridgeIds mBridgeIds = this.f21346k;
            if (mBridgeIds != null) {
                this.f21347l = mBridgeIds.getLocalRequestId();
            }
            m26570e();
            m26564b(true);
        } catch (Exception e2) {
            e2.printStackTrace();
            m26567c("can't show because unknow error");
        }
    }

    /* renamed from: e */
    private void m26570e() {
        try {
            m26572f();
            C7356h m24399e = C7354f.m24384a().m24399e(C7535b.m25216d().m25239h(), this.f21343h);
            this.f21349n = m24399e;
            if (m24399e == null) {
                this.f21349n = C7356h.m24422f(this.f21343h);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m26560a(boolean z) {
        try {
            C7763a c7763a = new C7763a(this.f21342g, this.f21343h, this.f21344i, this.f21345j, z);
            b bVar = new b(c7763a);
            c7763a.m26543a(new a(c7763a, bVar));
            Handler handler = this.f21348m;
            if (handler != null) {
                handler.postDelayed(bVar, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
            }
            c7763a.m26544b();
        } catch (Exception e2) {
            e2.printStackTrace();
            if (z) {
                return;
            }
            m26563b("can't show because unknow error");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m26564b(boolean z) {
        try {
            CampaignEx m26542a = new C7763a(this.f21342g, this.f21343h, this.f21344i, this.f21345j, true).m26542a();
            if (m26542a != null) {
                m26556a(m26542a);
            } else if (z) {
                m26560a(true);
            } else {
                m26567c("no ads available can show");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            if (this.f21350o != null) {
                m26567c("can't show because unknow error");
            }
        }
    }

    /* renamed from: a */
    private void m26556a(CampaignEx campaignEx) {
        c cVar = new c();
        if (f21339e != null && !TextUtils.isEmpty(this.f21343h)) {
            f21339e.put(this.f21343h, cVar);
        }
        Intent intent = new Intent(this.f21342g, (Class<?>) MBInterstitialActivity.class);
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        if (!TextUtils.isEmpty(this.f21343h)) {
            intent.putExtra("unitId", this.f21343h);
        }
        if (campaignEx != null) {
            this.f21353r = campaignEx.getRequestId();
            intent.putExtra(MBInterstitialActivity.INTENT_CAMAPIGN, campaignEx);
        }
        Context context = this.f21342g;
        if (context != null) {
            context.startActivity(intent);
        }
    }

    /* compiled from: InterstitialController.java */
    /* renamed from: com.mbridge.msdk.interstitial.c.a$b */
    public class b implements Runnable {

        /* renamed from: b */
        private C7763a f21360b;

        public b(C7763a c7763a) {
            this.f21360b = c7763a;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                C7763a c7763a = this.f21360b;
                if (c7763a != null) {
                    if (c7763a.m26545c()) {
                        C7765a.this.m26567c("load timeout");
                    } else if (C7765a.this.f21350o != null) {
                        C7765a.this.m26563b("load timeout");
                    }
                    this.f21360b.m26543a((a) null);
                    this.f21360b = null;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* compiled from: InterstitialController.java */
    /* renamed from: com.mbridge.msdk.interstitial.c.a$a */
    public class a {

        /* renamed from: b */
        private C7763a f21357b;

        /* renamed from: c */
        private b f21358c;

        public a(C7763a c7763a, b bVar) {
            this.f21357b = c7763a;
            this.f21358c = bVar;
        }

        /* renamed from: a */
        public final void m26580a(boolean z, String str) {
            try {
                C7765a.this.f21351p = str;
                try {
                    ArrayList arrayList = new ArrayList();
                    C7763a c7763a = this.f21357b;
                    if (c7763a != null && c7763a.m26542a() != null) {
                        arrayList.add(this.f21357b.m26542a());
                    }
                    C7765a.this.f21352q = C7609b.m25670a(arrayList);
                } catch (Exception unused) {
                }
                if (this.f21358c != null) {
                    if (C7765a.this.f21348m != null) {
                        C7765a.this.f21348m.removeCallbacks(this.f21358c);
                    }
                    if (z) {
                        C7765a.this.m26564b(false);
                    } else if (C7765a.this.f21350o != null) {
                        C7765a.m26571e(C7765a.this);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        /* renamed from: b */
        public final void m26581b(boolean z, String str) {
            try {
                C7763a c7763a = this.f21357b;
                if (c7763a != null) {
                    c7763a.m26543a((a) null);
                    this.f21357b = null;
                }
                if (this.f21358c != null) {
                    if (C7765a.this.f21348m != null) {
                        C7765a.this.f21348m.removeCallbacks(this.f21358c);
                    }
                    if (z) {
                        if (C7765a.this.f21350o != null) {
                            C7765a.this.m26567c(str);
                        }
                    } else if (C7765a.this.f21350o != null) {
                        C7765a.this.m26563b(str);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* compiled from: InterstitialController.java */
    /* renamed from: com.mbridge.msdk.interstitial.c.a$c */
    public class c {
        public c() {
        }

        /* renamed from: a */
        public final void m26583a(String str) {
            try {
                C7765a.this.m26567c(str);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        /* renamed from: a */
        public final void m26582a() {
            try {
                C7765a.m26573f(C7765a.this);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        /* renamed from: b */
        public final void m26584b() {
            try {
                if (C7765a.this.f21348m != null) {
                    C7765a.this.f21348m.sendEmptyMessage(7);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        /* renamed from: c */
        public final void m26585c() {
            try {
                if (C7765a.this.f21348m != null) {
                    C7765a.this.f21348m.sendEmptyMessage(6);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m26563b(String str) {
        try {
            if (this.f21348m != null) {
                Message obtain = Message.obtain();
                obtain.obj = str;
                obtain.what = 2;
                this.f21348m.sendMessage(obtain);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m26567c(String str) {
        try {
            if (this.f21348m != null) {
                Message obtain = Message.obtain();
                obtain.obj = str;
                obtain.what = 4;
                this.f21348m.sendMessage(obtain);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: f */
    private void m26572f() {
        try {
            new C7355g().m24415a(this.f21342g, (String) null, (String) null, this.f21343h);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: e */
    static /* synthetic */ void m26571e(C7765a c7765a) {
        Handler handler = c7765a.f21348m;
        if (handler != null) {
            handler.sendEmptyMessage(1);
        }
    }

    /* renamed from: f */
    static /* synthetic */ void m26573f(C7765a c7765a) {
        Handler handler = c7765a.f21348m;
        if (handler != null) {
            handler.sendEmptyMessage(3);
        }
    }
}
