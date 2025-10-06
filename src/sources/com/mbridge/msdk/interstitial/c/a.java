package com.mbridge.msdk.interstitial.c;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.c.g;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.out.InterstitialListener;
import com.mbridge.msdk.out.MBridgeIds;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: InterstitialController.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static String f14409a;

    /* renamed from: c, reason: collision with root package name */
    public static Map<String, Integer> f14410c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static Map<String, Integer> f14411d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public static Map<String, c> f14412e = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    private Context f14415g;

    /* renamed from: h, reason: collision with root package name */
    private String f14416h;

    /* renamed from: i, reason: collision with root package name */
    private String f14417i;

    /* renamed from: j, reason: collision with root package name */
    private String f14418j;

    /* renamed from: k, reason: collision with root package name */
    private MBridgeIds f14419k;

    /* renamed from: l, reason: collision with root package name */
    private String f14420l;

    /* renamed from: m, reason: collision with root package name */
    private Handler f14421m;

    /* renamed from: n, reason: collision with root package name */
    private h f14422n;

    /* renamed from: o, reason: collision with root package name */
    private InterstitialListener f14423o;

    /* renamed from: f, reason: collision with root package name */
    private String f14414f = "InterstitialController";

    /* renamed from: b, reason: collision with root package name */
    public boolean f14413b = false;

    /* renamed from: p, reason: collision with root package name */
    private String f14424p = "";

    /* renamed from: q, reason: collision with root package name */
    private String f14425q = "";

    /* renamed from: r, reason: collision with root package name */
    private String f14426r = "";

    /* renamed from: s, reason: collision with root package name */
    private boolean f14427s = false;

    public static void a(String str, int i2) {
        try {
            if (f14410c == null || TextUtils.isEmpty(str)) {
                return;
            }
            f14410c.put(str, Integer.valueOf(i2));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static int a(String str) {
        Map<String, Integer> map;
        Integer num;
        try {
            if (TextUtils.isEmpty(str) || (map = f14410c) == null || !map.containsKey(str) || (num = f14410c.get(str)) == null) {
                return 0;
            }
            return num.intValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public final void a(InterstitialListener interstitialListener) {
        this.f14423o = interstitialListener;
    }

    public a() {
        try {
            this.f14421m = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.interstitial.c.a.1
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    if (message == null) {
                        return;
                    }
                    int i2 = message.what;
                    if (i2 == 1) {
                        if (a.this.f14423o != null) {
                            a.this.f14423o.onInterstitialLoadSuccess(a.this.f14419k);
                            return;
                        }
                        return;
                    }
                    String str = "";
                    if (i2 == 2) {
                        if (a.this.f14423o != null) {
                            if (message.obj != null && (message.obj instanceof String)) {
                                str = (String) message.obj;
                            }
                            a.this.f14423o.onInterstitialLoadFail(a.this.f14419k, TextUtils.isEmpty(str) ? "can't show because unknow error" : str);
                            return;
                        }
                        return;
                    }
                    try {
                        if (i2 == 3) {
                            a.this.f14413b = true;
                            if (a.this.f14423o != null) {
                                a.this.f14423o.onInterstitialShowSuccess(a.this.f14419k);
                                HashMap hashMap = new HashMap();
                                if (TextUtils.isEmpty(a.this.f14420l)) {
                                    hashMap.put(MBridgeConstans.PROPERTIES_UNIT_ID, a.this.f14419k.getUnitId());
                                }
                                m.a().a("2000130", a.this.f14420l, hashMap);
                                return;
                            }
                            return;
                        }
                        if (i2 == 4) {
                            if (a.this.f14423o != null) {
                                String str2 = (message.obj == null || !(message.obj instanceof String)) ? "" : (String) message.obj;
                                String str3 = TextUtils.isEmpty(str2) ? "can't show because unknow error" : str2;
                                a.this.f14423o.onInterstitialShowFail(a.this.f14419k, str3);
                                HashMap hashMap2 = new HashMap();
                                hashMap2.put("code", "");
                                hashMap2.put("reason", str3);
                                hashMap2.put("failingURL", "");
                                if (TextUtils.isEmpty(a.this.f14420l)) {
                                    hashMap2.put(MBridgeConstans.PROPERTIES_UNIT_ID, a.this.f14419k.getUnitId());
                                }
                                m.a().a("2000131", a.this.f14420l, hashMap2);
                                return;
                            }
                            return;
                        }
                        if (i2 == 6) {
                            if (a.this.f14423o != null) {
                                a.this.f14423o.onInterstitialAdClick(a.this.f14419k);
                            }
                        } else {
                            if (i2 != 7) {
                                return;
                            }
                            a.this.f14413b = false;
                            if (a.this.f14423o != null) {
                                a.this.f14423o.onInterstitialClosed(a.this.f14419k);
                                HashMap hashMap3 = new HashMap();
                                if (TextUtils.isEmpty(a.this.f14420l)) {
                                    hashMap3.put(MBridgeConstans.PROPERTIES_UNIT_ID, a.this.f14419k.getUnitId());
                                }
                                m.a().a("2000152", a.this.f14420l, hashMap3);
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

    public final boolean a(Context context, Map<String, Object> map) {
        try {
            this.f14427s = false;
        } catch (Exception e2) {
            e2.printStackTrace();
            this.f14427s = false;
        }
        if (map != null && context != null && map.containsKey(MBridgeConstans.PROPERTIES_UNIT_ID) && (map.get(MBridgeConstans.PROPERTIES_UNIT_ID) instanceof String)) {
            if (map.containsKey(MBridgeConstans.PROPERTIES_API_REUQEST_CATEGORY) && (map.get(MBridgeConstans.PROPERTIES_API_REUQEST_CATEGORY) instanceof String)) {
                this.f14418j = (String) map.get(MBridgeConstans.PROPERTIES_API_REUQEST_CATEGORY);
            }
            this.f14416h = (String) map.get(MBridgeConstans.PROPERTIES_UNIT_ID);
            this.f14415g = context;
            if (map.containsKey(MBridgeConstans.PLACEMENT_ID) && map.get(MBridgeConstans.PLACEMENT_ID) != null) {
                this.f14417i = (String) map.get(MBridgeConstans.PLACEMENT_ID);
            }
            this.f14419k = new MBridgeIds(this.f14417i, this.f14416h);
            this.f14427s = true;
            return this.f14427s;
        }
        return false;
    }

    public final void a() {
        try {
            if (this.f14415g == null) {
                b("context is null");
                return;
            }
            if (TextUtils.isEmpty(this.f14416h)) {
                b("unitid is null");
                return;
            }
            if (!this.f14427s) {
                b("init error");
                return;
            }
            e();
            try {
                h hVar = this.f14422n;
                if (hVar != null) {
                    int q2 = hVar.q();
                    int v = this.f14422n.v();
                    if (q2 <= 0) {
                        q2 = 1;
                    }
                    if (v <= 0) {
                        v = 1;
                    }
                    int i2 = v * q2;
                    if (f14411d != null && !TextUtils.isEmpty(this.f14416h)) {
                        f14411d.put(this.f14416h, Integer.valueOf(i2));
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            a(false);
        } catch (Exception e3) {
            e3.printStackTrace();
            b("can't show because unknow error");
        }
    }

    public final String b() {
        if (this.f14413b) {
            return this.f14426r;
        }
        return this.f14424p;
    }

    public final String c() {
        return this.f14425q;
    }

    public final void d() {
        try {
            if (this.f14415g == null) {
                c("context is null");
                return;
            }
            if (TextUtils.isEmpty(this.f14416h)) {
                c("unitid is null");
                return;
            }
            if (!this.f14427s) {
                c("init error");
                return;
            }
            MBridgeIds mBridgeIds = this.f14419k;
            if (mBridgeIds != null) {
                this.f14420l = mBridgeIds.getLocalRequestId();
            }
            e();
            b(true);
        } catch (Exception e2) {
            e2.printStackTrace();
            c("can't show because unknow error");
        }
    }

    private void e() {
        try {
            f();
            h e2 = f.a().e(com.mbridge.msdk.foundation.controller.b.d().h(), this.f14416h);
            this.f14422n = e2;
            if (e2 == null) {
                this.f14422n = h.f(this.f14416h);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    private void a(boolean z) {
        try {
            com.mbridge.msdk.interstitial.a.a aVar = new com.mbridge.msdk.interstitial.a.a(this.f14415g, this.f14416h, this.f14417i, this.f14418j, z);
            b bVar = new b(aVar);
            aVar.a(new C0272a(aVar, bVar));
            Handler handler = this.f14421m;
            if (handler != null) {
                handler.postDelayed(bVar, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
            }
            aVar.b();
        } catch (Exception e2) {
            e2.printStackTrace();
            if (z) {
                return;
            }
            b("can't show because unknow error");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        try {
            CampaignEx a2 = new com.mbridge.msdk.interstitial.a.a(this.f14415g, this.f14416h, this.f14417i, this.f14418j, true).a();
            if (a2 != null) {
                a(a2);
            } else if (z) {
                a(true);
            } else {
                c("no ads available can show");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            if (this.f14423o != null) {
                c("can't show because unknow error");
            }
        }
    }

    private void a(CampaignEx campaignEx) {
        c cVar = new c();
        if (f14412e != null && !TextUtils.isEmpty(this.f14416h)) {
            f14412e.put(this.f14416h, cVar);
        }
        Intent intent = new Intent(this.f14415g, (Class<?>) MBInterstitialActivity.class);
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        if (!TextUtils.isEmpty(this.f14416h)) {
            intent.putExtra("unitId", this.f14416h);
        }
        if (campaignEx != null) {
            this.f14426r = campaignEx.getRequestId();
            intent.putExtra(MBInterstitialActivity.INTENT_CAMAPIGN, campaignEx);
        }
        Context context = this.f14415g;
        if (context != null) {
            context.startActivity(intent);
        }
    }

    /* compiled from: InterstitialController.java */
    public class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private com.mbridge.msdk.interstitial.a.a f14433b;

        public b(com.mbridge.msdk.interstitial.a.a aVar) {
            this.f14433b = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                com.mbridge.msdk.interstitial.a.a aVar = this.f14433b;
                if (aVar != null) {
                    if (aVar.c()) {
                        a.this.c("load timeout");
                    } else if (a.this.f14423o != null) {
                        a.this.b("load timeout");
                    }
                    this.f14433b.a((C0272a) null);
                    this.f14433b = null;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* compiled from: InterstitialController.java */
    /* renamed from: com.mbridge.msdk.interstitial.c.a$a, reason: collision with other inner class name */
    public class C0272a {

        /* renamed from: b, reason: collision with root package name */
        private com.mbridge.msdk.interstitial.a.a f14430b;

        /* renamed from: c, reason: collision with root package name */
        private b f14431c;

        public C0272a(com.mbridge.msdk.interstitial.a.a aVar, b bVar) {
            this.f14430b = aVar;
            this.f14431c = bVar;
        }

        public final void a(boolean z, String str) {
            try {
                a.this.f14424p = str;
                try {
                    ArrayList arrayList = new ArrayList();
                    com.mbridge.msdk.interstitial.a.a aVar = this.f14430b;
                    if (aVar != null && aVar.a() != null) {
                        arrayList.add(this.f14430b.a());
                    }
                    a.this.f14425q = com.mbridge.msdk.foundation.same.b.a(arrayList);
                } catch (Exception unused) {
                }
                if (this.f14431c != null) {
                    if (a.this.f14421m != null) {
                        a.this.f14421m.removeCallbacks(this.f14431c);
                    }
                    if (z) {
                        a.this.b(false);
                    } else if (a.this.f14423o != null) {
                        a.e(a.this);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        public final void b(boolean z, String str) {
            try {
                com.mbridge.msdk.interstitial.a.a aVar = this.f14430b;
                if (aVar != null) {
                    aVar.a((C0272a) null);
                    this.f14430b = null;
                }
                if (this.f14431c != null) {
                    if (a.this.f14421m != null) {
                        a.this.f14421m.removeCallbacks(this.f14431c);
                    }
                    if (z) {
                        if (a.this.f14423o != null) {
                            a.this.c(str);
                        }
                    } else if (a.this.f14423o != null) {
                        a.this.b(str);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* compiled from: InterstitialController.java */
    public class c {
        public c() {
        }

        public final void a(String str) {
            try {
                a.this.c(str);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        public final void a() {
            try {
                a.f(a.this);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        public final void b() {
            try {
                if (a.this.f14421m != null) {
                    a.this.f14421m.sendEmptyMessage(7);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        public final void c() {
            try {
                if (a.this.f14421m != null) {
                    a.this.f14421m.sendEmptyMessage(6);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        try {
            if (this.f14421m != null) {
                Message obtain = Message.obtain();
                obtain.obj = str;
                obtain.what = 2;
                this.f14421m.sendMessage(obtain);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        try {
            if (this.f14421m != null) {
                Message obtain = Message.obtain();
                obtain.obj = str;
                obtain.what = 4;
                this.f14421m.sendMessage(obtain);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void f() {
        try {
            new g().a(this.f14415g, (String) null, (String) null, this.f14416h);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    static /* synthetic */ void e(a aVar) {
        Handler handler = aVar.f14421m;
        if (handler != null) {
            handler.sendEmptyMessage(1);
        }
    }

    static /* synthetic */ void f(a aVar) {
        Handler handler = aVar.f14421m;
        if (handler != null) {
            handler.sendEmptyMessage(3);
        }
    }
}
