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
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7588a;
import com.mbridge.msdk.foundation.entity.C7599l;
import com.mbridge.msdk.foundation.p332a.p333a.C7525a;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.net.C7672o;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.p340b.C7614e;
import com.mbridge.msdk.foundation.same.p340b.EnumC7612c;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.same.report.C7695k;
import com.mbridge.msdk.foundation.same.report.C7700p;
import com.mbridge.msdk.foundation.same.report.p354b.C7682c;
import com.mbridge.msdk.foundation.same.report.p354b.C7683d;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7715ad;
import com.mbridge.msdk.foundation.tools.C7729d;
import com.mbridge.msdk.foundation.tools.C7746u;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.foundation.tools.C7750y;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.out.MBridgeSDKFactory;
import com.mbridge.msdk.p310b.C7341a;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p312c.C7355g;
import com.mbridge.msdk.p312c.p313a.C7346b;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: SDKController.java */
/* renamed from: com.mbridge.msdk.foundation.controller.c */
/* loaded from: classes3.dex */
public class C7536c {

    /* renamed from: h */
    private static volatile C7536c f20199h;

    /* renamed from: i */
    private Context f20207i;

    /* renamed from: j */
    private String f20208j;

    /* renamed from: k */
    private String f20209k;

    /* renamed from: l */
    private String f20210l;

    /* renamed from: m */
    private String f20211m;

    /* renamed from: o */
    private C7341a f20213o;

    /* renamed from: p */
    private String f20214p;

    /* renamed from: t */
    private Map<String, Object> f20218t;

    /* renamed from: u */
    private int f20219u;

    /* renamed from: n */
    private boolean f20212n = false;

    /* renamed from: a */
    public final int f20200a = 1;

    /* renamed from: b */
    public final int f20201b = 2;

    /* renamed from: c */
    public final int f20202c = 3;

    /* renamed from: d */
    public final int f20203d = 4;

    /* renamed from: e */
    public final int f20204e = 5;

    /* renamed from: f */
    public final int f20205f = 6;

    /* renamed from: q */
    private boolean f20215q = false;

    /* renamed from: r */
    private AtomicBoolean f20216r = null;

    /* renamed from: s */
    private FastKV f20217s = null;

    /* renamed from: g */
    Handler f20206g = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.foundation.controller.c.5
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            List list;
            try {
                int i2 = message.what;
                if (i2 == 2) {
                    if (!(message.obj instanceof List) || (list = (List) message.obj) == null || list.size() <= 0) {
                        return;
                    }
                    C7700p c7700p = new C7700p(C7536c.this.f20207i, 0);
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        C7599l c7599l = (C7599l) list.get(i3);
                        boolean z = false;
                        if (i3 == list.size() - 1) {
                            z = true;
                        }
                        c7700p.m26115a(c7599l, z);
                    }
                    return;
                }
                if (i2 == 3) {
                    File file = (File) message.obj;
                    if (file != null) {
                        String m26475a = C7750y.m26475a(file);
                        if (TextUtils.isEmpty(m26475a)) {
                            return;
                        }
                        String[] split = m26475a.split("====");
                        if (split.length > 0) {
                            new C7700p(C7536c.this.f20207i).m26117a(split[0], file);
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
                    if (C7695k.m26035a().m26047c()) {
                        C7695k.m26035a().m26045a(str);
                        return;
                    } else {
                        new C7700p(C7536c.this.f20207i, 0).m26119a("click_duration", str, null, null);
                        return;
                    }
                }
                if (i2 == 5) {
                    String str2 = (String) message.obj;
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    if (C7695k.m26035a().m26047c()) {
                        C7695k.m26035a().m26045a(str2);
                        return;
                    } else {
                        new C7700p(C7536c.this.f20207i, 0).m26119a("load_duration", str2, null, null);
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
                    if (C7695k.m26035a().m26047c()) {
                        C7695k.m26035a().m26045a(str3);
                        return;
                    } else {
                        new C7700p(C7536c.this.f20207i, 0).m26119a("device_data", str3, null, null);
                        return;
                    }
                }
                if (i2 != 9) {
                    return;
                }
                C7353e c7353e = (C7353e) message.obj;
                C7729d m25237f = C7535b.m25216d().m25237f();
                if (m25237f != null && m25237f.m26345a() && c7353e != null && c7353e.m24253M() == 1) {
                    C7683d.m26002a(C7536c.this.f20207i).m26016a();
                }
                if (m25237f == null || !m25237f.m26346b()) {
                    return;
                }
                C7682c.m25992a();
            } catch (Exception e2) {
                C7712aa.m26198d("SDKController", e2.getMessage());
            }
        }
    };

    private C7536c() {
    }

    /* renamed from: a */
    public static C7536c m25244a() {
        if (f20199h == null) {
            synchronized (C7536c.class) {
                if (f20199h == null) {
                    f20199h = new C7536c();
                }
            }
        }
        return f20199h;
    }

    /* renamed from: a */
    public final void m25251a(Map map, final Context context) {
        String str;
        String str2;
        List<C7588a> m24311b;
        Object newInstance;
        Class<?> cls;
        Object newInstance2;
        String str3 = "";
        if (context != null) {
            if (map.containsKey(MBridgeConstans.ID_MBRIDGE_APPID)) {
                this.f20209k = (String) map.get(MBridgeConstans.ID_MBRIDGE_APPID);
            }
            this.f20207i = context.getApplicationContext();
            C7535b.m25216d().m25229b(this.f20207i);
            try {
                String str4 = (String) map.get(MBridgeConstans.ID_MBRIDGE_APPID);
                if (!TextUtils.isEmpty(str4)) {
                    C7525a.m25066a().m25070a(MBridgeConstans.SDK_APP_ID, str4);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            } catch (Throwable th) {
                th.printStackTrace();
            }
            try {
                C7672o.m25902a(this.f20207i);
            } catch (Exception unused) {
            }
            if (this.f20212n) {
                new C7700p(context).m26111a();
                return;
            }
            C7748w.m26455q(context);
            if (map != null) {
                if (map.containsKey(MBridgeConstans.ID_MBRIDGE_APPID)) {
                    this.f20209k = (String) map.get(MBridgeConstans.ID_MBRIDGE_APPID);
                }
                if (map.containsKey(MBridgeConstans.ID_MBRIDGE_APPKEY)) {
                    this.f20210l = (String) map.get(MBridgeConstans.ID_MBRIDGE_APPKEY);
                }
                if (map.containsKey(MBridgeConstans.ID_MBRIDGE_WX_APPID)) {
                    this.f20211m = (String) map.get(MBridgeConstans.ID_MBRIDGE_WX_APPID);
                }
                if (map.containsKey(MBridgeConstans.PACKAGE_NAME_MANIFEST)) {
                    this.f20214p = (String) map.get(MBridgeConstans.PACKAGE_NAME_MANIFEST);
                }
                if (map.containsKey(MBridgeConstans.ID_MBRIDGE_STARTUPCRASH)) {
                    this.f20208j = (String) map.get(MBridgeConstans.ID_MBRIDGE_STARTUPCRASH);
                }
                try {
                    C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
                    if (m24393b != null && (m24311b = m24393b.m24311b()) != null && m24311b.size() > 0) {
                        for (C7588a c7588a : m24311b) {
                            if (c7588a.m25414a() == 287) {
                                Class<?> cls2 = Class.forName("com.mbridge.msdk.interstitialvideo.out.MBInterstitialVideoHandler");
                                if (this.f20207i != null && cls2 != null && (newInstance = cls2.getConstructor(String.class, String.class).newInstance("", c7588a.m25415b())) != null) {
                                    cls2.getMethod("loadFormSelfFilling", new Class[0]).invoke(newInstance, new Object[0]);
                                }
                            } else if (c7588a.m25414a() == 94 && (cls = Class.forName("com.mbridge.msdk.out.MBRewardVideoHandler")) != null && (newInstance2 = cls.getConstructor(String.class, String.class).newInstance("", c7588a.m25415b())) != null) {
                                cls.getMethod("loadFormSelfFilling", new Class[0]).invoke(newInstance2, new Object[0]);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    if (MBridgeConstans.DEBUG) {
                        th2.printStackTrace();
                    }
                }
                C7535b.m25216d().m25233c(this.f20209k);
                C7535b.m25216d().m25236e(this.f20210l);
                C7535b.m25216d().m25234d(this.f20211m);
                C7535b.m25216d().m25230b(this.f20214p);
                C7535b.m25216d().m25222a(new C7535b.a() { // from class: com.mbridge.msdk.foundation.controller.c.6
                }, this.f20206g);
                Context applicationContext = this.f20207i.getApplicationContext();
                try {
                    Omid.activate(applicationContext);
                    if (!Omid.isActive()) {
                        new C7700p(applicationContext, 0).m26120a("", "", "", "", "activate om failed");
                    }
                } catch (IllegalArgumentException e3) {
                    C7712aa.m26196b("SDKController", e3.getMessage(), e3);
                }
                Context applicationContext2 = this.f20207i.getApplicationContext();
                try {
                    if (this.f20217s == null) {
                        try {
                            this.f20217s = new FastKV.Builder(C7614e.m25687b(EnumC7612c.MBRIDGE_700_CONFIG), C7746u.m26415b("H+tU+FeXHM==")).build();
                        } catch (Exception unused2) {
                            this.f20217s = null;
                        }
                    }
                    FastKV fastKV = this.f20217s;
                    if (fastKV != null) {
                        try {
                            str = fastKV.getString(C7746u.m26415b("H+tU+bfPhM=="), "");
                            try {
                                str3 = this.f20217s.getString(C7746u.m26415b("H+tU+Fz8"), "");
                            } catch (Exception unused3) {
                            }
                        } catch (Exception unused4) {
                            str = "";
                        }
                        if (TextUtils.isEmpty(C7604a.f20488l) && TextUtils.isEmpty(C7604a.f20489m)) {
                            C7604a.f20488l = C7525a.m25066a().m25072b("b");
                            C7604a.f20489m = C7525a.m25066a().m25072b(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM);
                        }
                        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str3)) {
                            if (!TextUtils.isEmpty(C7604a.f20488l) || !TextUtils.isEmpty(C7604a.f20489m)) {
                                try {
                                    this.f20217s.putString(C7746u.m26415b("H+tU+bfPhM=="), C7604a.f20488l);
                                    this.f20217s.putString(C7746u.m26415b("H+tU+Fz8"), C7604a.f20489m);
                                } catch (Exception unused5) {
                                }
                            }
                        } else {
                            C7604a.f20488l = str;
                            C7604a.f20489m = str3;
                            C7525a.m25066a().m25070a("b", C7604a.f20488l);
                            C7525a.m25066a().m25070a(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, C7604a.f20489m);
                        }
                    } else {
                        SharedPreferences sharedPreferences = applicationContext2.getSharedPreferences(C7746u.m26415b("H+tU+FeXHM=="), 0);
                        if (sharedPreferences != null) {
                            String string = sharedPreferences.getString(C7746u.m26415b("H+tU+bfPhM=="), "");
                            str2 = sharedPreferences.getString(C7746u.m26415b("H+tU+Fz8"), "");
                            str3 = string;
                        } else {
                            str2 = "";
                        }
                        if (TextUtils.isEmpty(C7604a.f20488l) && TextUtils.isEmpty(C7604a.f20489m)) {
                            C7604a.f20488l = C7525a.m25066a().m25072b("b");
                            C7604a.f20489m = C7525a.m25066a().m25072b(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM);
                        }
                        if (TextUtils.isEmpty(str3) && TextUtils.isEmpty(str2)) {
                            if ((!TextUtils.isEmpty(C7604a.f20488l) || !TextUtils.isEmpty(C7604a.f20489m)) && sharedPreferences != null) {
                                SharedPreferences.Editor edit = sharedPreferences.edit();
                                edit.putString(C7746u.m26415b("H+tU+bfPhM=="), C7604a.f20488l);
                                edit.putString(C7746u.m26415b("H+tU+Fz8"), C7604a.f20489m);
                                edit.apply();
                            }
                        } else {
                            C7604a.f20488l = str3;
                            C7604a.f20489m = str2;
                            C7525a.m25066a().m25070a("b", C7604a.f20488l);
                            C7525a.m25066a().m25070a(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, C7604a.f20489m);
                        }
                    }
                } catch (Throwable th3) {
                    C7712aa.m26196b("SDKController", th3.getMessage(), th3);
                }
                try {
                    if (MBridgeConstans.INIT_UA_IN) {
                        C7630b.m25751a().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.controller.c.2
                            @Override // java.lang.Runnable
                            public final void run() {
                                Looper.prepare();
                                C7536c.this.m25249d();
                                C7536c c7536c = C7536c.this;
                                C7536c.m25246a(c7536c, c7536c.f20209k);
                                Looper.loop();
                            }
                        });
                    } else if (Looper.myLooper() == Looper.getMainLooper()) {
                        C7630b.m25751a().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.controller.c.3
                            @Override // java.lang.Runnable
                            public final void run() {
                                Looper.prepare();
                                C7536c.this.m25249d();
                                Looper.loop();
                            }
                        });
                    } else {
                        m25249d();
                    }
                } catch (Exception e4) {
                    C7712aa.m26198d("SDKController", e4.getMessage());
                }
                C7630b.m25752b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.controller.c.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        C7536c.this.m25253c();
                    }
                });
                C7715ad.m26219a(this.f20207i);
                this.f20212n = true;
            }
            long m24345m = C7354f.m24384a().m24403g(this.f20209k).m24345m();
            if (m24345m != 1300) {
                this.f20206g.postDelayed(new Runnable() { // from class: com.mbridge.msdk.foundation.controller.c.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C7748w.m26453p(context);
                    }
                }, m24345m);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m25249d() {
        try {
            Class<?> cls = Class.forName("com.mbridge.msdk.d.b");
            cls.getDeclaredMethod("start", new Class[0]).invoke(cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]), new Object[0]);
        } catch (Throwable th) {
            C7712aa.m26196b("SDKController", th.getMessage(), th);
        }
    }

    /* renamed from: b */
    public final void m25252b() {
        Handler handler = this.f20206g;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006b A[Catch: Exception -> 0x026f, TryCatch #0 {Exception -> 0x026f, blocks: (B:6:0x000a, B:9:0x001c, B:14:0x0043, B:16:0x0049, B:17:0x0059, B:19:0x006b, B:20:0x0081, B:22:0x008b, B:24:0x0091, B:26:0x0097, B:27:0x00a0, B:29:0x00a6, B:32:0x00c4, B:33:0x01e3, B:35:0x01e9, B:37:0x01ee, B:39:0x016d, B:41:0x020d, B:42:0x0211, B:43:0x021e, B:45:0x0231, B:47:0x0237, B:49:0x023e, B:51:0x0245, B:60:0x0025, B:62:0x0033), top: B:5:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008b A[Catch: Exception -> 0x026f, TryCatch #0 {Exception -> 0x026f, blocks: (B:6:0x000a, B:9:0x001c, B:14:0x0043, B:16:0x0049, B:17:0x0059, B:19:0x006b, B:20:0x0081, B:22:0x008b, B:24:0x0091, B:26:0x0097, B:27:0x00a0, B:29:0x00a6, B:32:0x00c4, B:33:0x01e3, B:35:0x01e9, B:37:0x01ee, B:39:0x016d, B:41:0x020d, B:42:0x0211, B:43:0x021e, B:45:0x0231, B:47:0x0237, B:49:0x023e, B:51:0x0245, B:60:0x0025, B:62:0x0033), top: B:5:0x000a }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m25253c() {
        /*
            Method dump skipped, instructions count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.controller.C7536c.m25253c():void");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x007c -> B:25:0x007f). Please report as a decompilation issue!!! */
    /* renamed from: a */
    public final void m25250a(Map<String, Object> map, int i2) {
        if (MBridgeSDKFactory.getMBridgeSDK().getStatus() != MBridgeSDK.PLUGIN_LOAD_STATUS.COMPLETED) {
            return;
        }
        this.f20218t = map;
        this.f20219u = i2;
        C7535b.m25216d().m25239h();
        if (map != null) {
            if (this.f20213o == null) {
                this.f20213o = new C7341a();
            }
            try {
                Map<String, Object> map2 = this.f20218t;
                if (map2 != null && map2.size() > 0 && this.f20218t.containsKey(MBridgeConstans.PROPERTIES_LAYOUT_TYPE) && ((Integer) this.f20218t.get(MBridgeConstans.PROPERTIES_LAYOUT_TYPE)).intValue() == 0) {
                    Map<String, Object> map3 = this.f20218t;
                    int i3 = this.f20219u;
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

    /* renamed from: a */
    static /* synthetic */ void m25246a(C7536c c7536c, String str) {
        if (C7354f.m24384a() == null) {
            return;
        }
        C7354f m24384a = C7354f.m24384a();
        if (m24384a != null) {
            C7353e m24393b = m24384a.m24393b(str);
            if (m24393b != null) {
                MBridgeConstans.OMID_JS_SERVICE_URL = m24393b.m24308ax();
                MBridgeConstans.OMID_JS_H5_URL = m24393b.m24307aw();
                if (!TextUtils.isEmpty(m24393b.m24245E())) {
                    C7658d.m25828a().f20764e = m24393b.m24245E();
                    C7658d.m25828a().m25837e();
                }
                if (!TextUtils.isEmpty(m24393b.m24246F())) {
                    C7658d.m25828a().f20765f = m24393b.m24246F();
                    C7658d.m25828a().m25838f();
                }
            } else {
                MBridgeConstans.OMID_JS_SERVICE_URL = C7346b.f18913a;
                MBridgeConstans.OMID_JS_H5_URL = C7346b.f18914b;
            }
        }
        if (C7354f.m24384a().m24389a(str) && C7354f.m24384a().m24390a(str, 1, (String) null)) {
            new C7355g().m24414a(c7536c.f20207i, str, c7536c.f20210l);
        } else {
            new C7700p(c7536c.f20207i).m26111a();
        }
    }
}
