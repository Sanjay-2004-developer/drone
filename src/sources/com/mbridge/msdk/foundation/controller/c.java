package com.mbridge.msdk.foundation.controller;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.iab.omid.library.mmadbridge.Omid;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.MBridgeSDK;
import com.mbridge.msdk.c.e;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.c.g;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.entity.l;
import com.mbridge.msdk.foundation.same.net.o;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.p;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.u;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.foundation.tools.y;
import com.mbridge.msdk.out.MBridgeSDKFactory;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: SDKController.java */
/* loaded from: classes3.dex */
public class c {

    /* renamed from: h, reason: collision with root package name */
    private static volatile c f13381h;

    /* renamed from: i, reason: collision with root package name */
    private Context f13389i;

    /* renamed from: j, reason: collision with root package name */
    private String f13390j;

    /* renamed from: k, reason: collision with root package name */
    private String f13391k;

    /* renamed from: l, reason: collision with root package name */
    private String f13392l;

    /* renamed from: m, reason: collision with root package name */
    private String f13393m;

    /* renamed from: o, reason: collision with root package name */
    private com.mbridge.msdk.b.a f13395o;

    /* renamed from: p, reason: collision with root package name */
    private String f13396p;
    private Map<String, Object> t;
    private int u;

    /* renamed from: n, reason: collision with root package name */
    private boolean f13394n = false;

    /* renamed from: a, reason: collision with root package name */
    public final int f13382a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final int f13383b = 2;

    /* renamed from: c, reason: collision with root package name */
    public final int f13384c = 3;

    /* renamed from: d, reason: collision with root package name */
    public final int f13385d = 4;

    /* renamed from: e, reason: collision with root package name */
    public final int f13386e = 5;

    /* renamed from: f, reason: collision with root package name */
    public final int f13387f = 6;

    /* renamed from: q, reason: collision with root package name */
    private boolean f13397q = false;

    /* renamed from: r, reason: collision with root package name */
    private AtomicBoolean f13398r = null;

    /* renamed from: s, reason: collision with root package name */
    private FastKV f13399s = null;

    /* renamed from: g, reason: collision with root package name */
    Handler f13388g = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.foundation.controller.c.5
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            List list;
            try {
                int i2 = message.what;
                if (i2 == 2) {
                    if (!(message.obj instanceof List) || (list = (List) message.obj) == null || list.size() <= 0) {
                        return;
                    }
                    p pVar = new p(c.this.f13389i, 0);
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        l lVar = (l) list.get(i3);
                        boolean z = false;
                        if (i3 == list.size() - 1) {
                            z = true;
                        }
                        pVar.a(lVar, z);
                    }
                    return;
                }
                if (i2 == 3) {
                    File file = (File) message.obj;
                    if (file != null) {
                        String a2 = y.a(file);
                        if (TextUtils.isEmpty(a2)) {
                            return;
                        }
                        String[] split = a2.split("====");
                        if (split.length > 0) {
                            new p(c.this.f13389i).a(split[0], file);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i2 == 4) {
                    String str = (String) message.obj;
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    if (k.a().c()) {
                        k.a().a(str);
                        return;
                    } else {
                        new p(c.this.f13389i, 0).a("click_duration", str, null, null);
                        return;
                    }
                }
                if (i2 == 5) {
                    String str2 = (String) message.obj;
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    if (k.a().c()) {
                        k.a().a(str2);
                        return;
                    } else {
                        new p(c.this.f13389i, 0).a("load_duration", str2, null, null);
                        return;
                    }
                }
                if (i2 == 6) {
                    if (message.obj == null || !(message.obj instanceof String)) {
                        return;
                    }
                    String str3 = (String) message.obj;
                    if (TextUtils.isEmpty(str3)) {
                        return;
                    }
                    if (k.a().c()) {
                        k.a().a(str3);
                        return;
                    } else {
                        new p(c.this.f13389i, 0).a("device_data", str3, null, null);
                        return;
                    }
                }
                if (i2 != 9) {
                    return;
                }
                e eVar = (e) message.obj;
                com.mbridge.msdk.foundation.tools.d f2 = b.d().f();
                if (f2 != null && f2.a() && eVar != null && eVar.M() == 1) {
                    com.mbridge.msdk.foundation.same.report.b.d.a(c.this.f13389i).a();
                }
                if (f2 == null || !f2.b()) {
                    return;
                }
                com.mbridge.msdk.foundation.same.report.b.c.a();
            } catch (Exception e2) {
                aa.d("SDKController", e2.getMessage());
            }
        }
    };

    private c() {
    }

    public static c a() {
        if (f13381h == null) {
            synchronized (c.class) {
                if (f13381h == null) {
                    f13381h = new c();
                }
            }
        }
        return f13381h;
    }

    public final void a(Map map, final Context context) {
        String str;
        String str2;
        List<com.mbridge.msdk.foundation.entity.a> b2;
        Object newInstance;
        Class<?> cls;
        Object newInstance2;
        String str3 = "";
        if (context != null) {
            if (map.containsKey(MBridgeConstans.ID_MBRIDGE_APPID)) {
                this.f13391k = (String) map.get(MBridgeConstans.ID_MBRIDGE_APPID);
            }
            this.f13389i = context.getApplicationContext();
            b.d().b(this.f13389i);
            try {
                String str4 = (String) map.get(MBridgeConstans.ID_MBRIDGE_APPID);
                if (!TextUtils.isEmpty(str4)) {
                    com.mbridge.msdk.foundation.a.a.a.a().a(MBridgeConstans.SDK_APP_ID, str4);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            } catch (Throwable th) {
                th.printStackTrace();
            }
            try {
                o.a(this.f13389i);
            } catch (Exception unused) {
            }
            if (this.f13394n) {
                new p(context).a();
                return;
            }
            w.q(context);
            if (map != null) {
                if (map.containsKey(MBridgeConstans.ID_MBRIDGE_APPID)) {
                    this.f13391k = (String) map.get(MBridgeConstans.ID_MBRIDGE_APPID);
                }
                if (map.containsKey(MBridgeConstans.ID_MBRIDGE_APPKEY)) {
                    this.f13392l = (String) map.get(MBridgeConstans.ID_MBRIDGE_APPKEY);
                }
                if (map.containsKey(MBridgeConstans.ID_MBRIDGE_WX_APPID)) {
                    this.f13393m = (String) map.get(MBridgeConstans.ID_MBRIDGE_WX_APPID);
                }
                if (map.containsKey(MBridgeConstans.PACKAGE_NAME_MANIFEST)) {
                    this.f13396p = (String) map.get(MBridgeConstans.PACKAGE_NAME_MANIFEST);
                }
                if (map.containsKey(MBridgeConstans.ID_MBRIDGE_STARTUPCRASH)) {
                    this.f13390j = (String) map.get(MBridgeConstans.ID_MBRIDGE_STARTUPCRASH);
                }
                try {
                    e b3 = f.a().b(b.d().h());
                    if (b3 != null && (b2 = b3.b()) != null && b2.size() > 0) {
                        for (com.mbridge.msdk.foundation.entity.a aVar : b2) {
                            if (aVar.a() == 287) {
                                Class<?> cls2 = Class.forName("com.mbridge.msdk.interstitialvideo.out.MBInterstitialVideoHandler");
                                if (this.f13389i != null && cls2 != null && (newInstance = cls2.getConstructor(String.class, String.class).newInstance("", aVar.b())) != null) {
                                    cls2.getMethod("loadFormSelfFilling", new Class[0]).invoke(newInstance, new Object[0]);
                                }
                            } else if (aVar.a() == 94 && (cls = Class.forName("com.mbridge.msdk.out.MBRewardVideoHandler")) != null && (newInstance2 = cls.getConstructor(String.class, String.class).newInstance("", aVar.b())) != null) {
                                cls.getMethod("loadFormSelfFilling", new Class[0]).invoke(newInstance2, new Object[0]);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    if (MBridgeConstans.DEBUG) {
                        th2.printStackTrace();
                    }
                }
                b.d().c(this.f13391k);
                b.d().e(this.f13392l);
                b.d().d(this.f13393m);
                b.d().b(this.f13396p);
                b.d().a(new b.a() { // from class: com.mbridge.msdk.foundation.controller.c.6
                }, this.f13388g);
                Context applicationContext = this.f13389i.getApplicationContext();
                try {
                    Omid.activate(applicationContext);
                    if (!Omid.isActive()) {
                        new p(applicationContext, 0).a("", "", "", "", "activate om failed");
                    }
                } catch (IllegalArgumentException e3) {
                    aa.b("SDKController", e3.getMessage(), e3);
                }
                Context applicationContext2 = this.f13389i.getApplicationContext();
                try {
                    if (this.f13399s == null) {
                        try {
                            this.f13399s = new FastKV.Builder(com.mbridge.msdk.foundation.same.b.e.b(com.mbridge.msdk.foundation.same.b.c.MBRIDGE_700_CONFIG), u.b("H+tU+FeXHM==")).build();
                        } catch (Exception unused2) {
                            this.f13399s = null;
                        }
                    }
                    FastKV fastKV = this.f13399s;
                    if (fastKV != null) {
                        try {
                            str = fastKV.getString(u.b("H+tU+bfPhM=="), "");
                            try {
                                str3 = this.f13399s.getString(u.b("H+tU+Fz8"), "");
                            } catch (Exception unused3) {
                            }
                        } catch (Exception unused4) {
                            str = "";
                        }
                        if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f13632l) && TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f13633m)) {
                            com.mbridge.msdk.foundation.same.a.f13632l = com.mbridge.msdk.foundation.a.a.a.a().b("b");
                            com.mbridge.msdk.foundation.same.a.f13633m = com.mbridge.msdk.foundation.a.a.a.a().b(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM);
                        }
                        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str3)) {
                            if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f13632l) || !TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f13633m)) {
                                try {
                                    this.f13399s.putString(u.b("H+tU+bfPhM=="), com.mbridge.msdk.foundation.same.a.f13632l);
                                    this.f13399s.putString(u.b("H+tU+Fz8"), com.mbridge.msdk.foundation.same.a.f13633m);
                                } catch (Exception unused5) {
                                }
                            }
                        } else {
                            com.mbridge.msdk.foundation.same.a.f13632l = str;
                            com.mbridge.msdk.foundation.same.a.f13633m = str3;
                            com.mbridge.msdk.foundation.a.a.a.a().a("b", com.mbridge.msdk.foundation.same.a.f13632l);
                            com.mbridge.msdk.foundation.a.a.a.a().a(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, com.mbridge.msdk.foundation.same.a.f13633m);
                        }
                    } else {
                        SharedPreferences sharedPreferences = applicationContext2.getSharedPreferences(u.b("H+tU+FeXHM=="), 0);
                        if (sharedPreferences != null) {
                            String string = sharedPreferences.getString(u.b("H+tU+bfPhM=="), "");
                            str2 = sharedPreferences.getString(u.b("H+tU+Fz8"), "");
                            str3 = string;
                        } else {
                            str2 = "";
                        }
                        if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f13632l) && TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f13633m)) {
                            com.mbridge.msdk.foundation.same.a.f13632l = com.mbridge.msdk.foundation.a.a.a.a().b("b");
                            com.mbridge.msdk.foundation.same.a.f13633m = com.mbridge.msdk.foundation.a.a.a.a().b(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM);
                        }
                        if (TextUtils.isEmpty(str3) && TextUtils.isEmpty(str2)) {
                            if ((!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f13632l) || !TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f13633m)) && sharedPreferences != null) {
                                SharedPreferences.Editor edit = sharedPreferences.edit();
                                edit.putString(u.b("H+tU+bfPhM=="), com.mbridge.msdk.foundation.same.a.f13632l);
                                edit.putString(u.b("H+tU+Fz8"), com.mbridge.msdk.foundation.same.a.f13633m);
                                edit.apply();
                            }
                        } else {
                            com.mbridge.msdk.foundation.same.a.f13632l = str3;
                            com.mbridge.msdk.foundation.same.a.f13633m = str2;
                            com.mbridge.msdk.foundation.a.a.a.a().a("b", com.mbridge.msdk.foundation.same.a.f13632l);
                            com.mbridge.msdk.foundation.a.a.a.a().a(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, com.mbridge.msdk.foundation.same.a.f13633m);
                        }
                    }
                } catch (Throwable th3) {
                    aa.b("SDKController", th3.getMessage(), th3);
                }
                try {
                    if (MBridgeConstans.INIT_UA_IN) {
                        com.mbridge.msdk.foundation.same.f.b.a().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.controller.c.2
                            @Override // java.lang.Runnable
                            public final void run() {
                                Looper.prepare();
                                c.this.d();
                                c cVar = c.this;
                                c.a(cVar, cVar.f13391k);
                                Looper.loop();
                            }
                        });
                    } else if (Looper.myLooper() == Looper.getMainLooper()) {
                        com.mbridge.msdk.foundation.same.f.b.a().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.controller.c.3
                            @Override // java.lang.Runnable
                            public final void run() {
                                Looper.prepare();
                                c.this.d();
                                Looper.loop();
                            }
                        });
                    } else {
                        d();
                    }
                } catch (Exception e4) {
                    aa.d("SDKController", e4.getMessage());
                }
                com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.controller.c.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.this.c();
                    }
                });
                ad.a(this.f13389i);
                this.f13394n = true;
            }
            long m2 = f.a().g(this.f13391k).m();
            if (m2 != 1300) {
                this.f13388g.postDelayed(new Runnable() { // from class: com.mbridge.msdk.foundation.controller.c.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        w.p(context);
                    }
                }, m2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        try {
            Class<?> cls = Class.forName("com.mbridge.msdk.d.b");
            cls.getDeclaredMethod("start", new Class[0]).invoke(cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]), new Object[0]);
        } catch (Throwable th) {
            aa.b("SDKController", th.getMessage(), th);
        }
    }

    public final void b() {
        Handler handler = this.f13388g;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006b A[Catch: Exception -> 0x026f, TryCatch #0 {Exception -> 0x026f, blocks: (B:6:0x000a, B:9:0x001c, B:14:0x0043, B:16:0x0049, B:17:0x0059, B:19:0x006b, B:20:0x0081, B:22:0x008b, B:24:0x0091, B:26:0x0097, B:27:0x00a0, B:29:0x00a6, B:32:0x00c4, B:33:0x01e3, B:35:0x01e9, B:37:0x01ee, B:39:0x016d, B:41:0x020d, B:42:0x0211, B:43:0x021e, B:45:0x0231, B:47:0x0237, B:49:0x023e, B:51:0x0245, B:60:0x0025, B:62:0x0033), top: B:5:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008b A[Catch: Exception -> 0x026f, TryCatch #0 {Exception -> 0x026f, blocks: (B:6:0x000a, B:9:0x001c, B:14:0x0043, B:16:0x0049, B:17:0x0059, B:19:0x006b, B:20:0x0081, B:22:0x008b, B:24:0x0091, B:26:0x0097, B:27:0x00a0, B:29:0x00a6, B:32:0x00c4, B:33:0x01e3, B:35:0x01e9, B:37:0x01ee, B:39:0x016d, B:41:0x020d, B:42:0x0211, B:43:0x021e, B:45:0x0231, B:47:0x0237, B:49:0x023e, B:51:0x0245, B:60:0x0025, B:62:0x0033), top: B:5:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c() {
        /*
            Method dump skipped, instructions count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.controller.c.c():void");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x007c -> B:25:0x007f). Please report as a decompilation issue!!! */
    public final void a(Map<String, Object> map, int i2) {
        if (MBridgeSDKFactory.getMBridgeSDK().getStatus() != MBridgeSDK.PLUGIN_LOAD_STATUS.COMPLETED) {
            return;
        }
        this.t = map;
        this.u = i2;
        b.d().h();
        if (map != null) {
            if (this.f13395o == null) {
                this.f13395o = new com.mbridge.msdk.b.a();
            }
            try {
                Map<String, Object> map2 = this.t;
                if (map2 != null && map2.size() > 0 && this.t.containsKey(MBridgeConstans.PROPERTIES_LAYOUT_TYPE) && ((Integer) this.t.get(MBridgeConstans.PROPERTIES_LAYOUT_TYPE)).intValue() == 0) {
                    Map<String, Object> map3 = this.t;
                    int i3 = this.u;
                    try {
                        Class<?> cls = Class.forName("com.mbridge.msdk.mbnative.e.a");
                        cls.getMethod("preload", Map.class, Integer.TYPE).invoke(cls.newInstance(), map3, Integer.valueOf(i3));
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    static /* synthetic */ void a(c cVar, String str) {
        if (f.a() == null) {
            return;
        }
        f a2 = f.a();
        if (a2 != null) {
            e b2 = a2.b(str);
            if (b2 != null) {
                MBridgeConstans.OMID_JS_SERVICE_URL = b2.ax();
                MBridgeConstans.OMID_JS_H5_URL = b2.aw();
                if (!TextUtils.isEmpty(b2.E())) {
                    com.mbridge.msdk.foundation.same.net.g.d.a().f13869e = b2.E();
                    com.mbridge.msdk.foundation.same.net.g.d.a().e();
                }
                if (!TextUtils.isEmpty(b2.F())) {
                    com.mbridge.msdk.foundation.same.net.g.d.a().f13870f = b2.F();
                    com.mbridge.msdk.foundation.same.net.g.d.a().f();
                }
            } else {
                MBridgeConstans.OMID_JS_SERVICE_URL = com.mbridge.msdk.c.a.b.f12262a;
                MBridgeConstans.OMID_JS_H5_URL = com.mbridge.msdk.c.a.b.f12263b;
            }
        }
        if (f.a().a(str) && f.a().a(str, 1, (String) null)) {
            new g().a(cVar.f13389i, str, cVar.f13392l);
        } else {
            new p(cVar.f13389i).a();
        }
    }
}
