package com.mbridge.msdk.mbbanner.common.c;

import android.content.Context;
import android.os.Handler;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.e;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.mbbanner.common.b.d;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: BannerLoadManager.java */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f14555a = "a";

    /* renamed from: h, reason: collision with root package name */
    private static volatile a f14556h;

    /* renamed from: b, reason: collision with root package name */
    private Context f14557b = com.mbridge.msdk.foundation.controller.b.d().g();

    /* renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.mbbanner.common.util.a f14558c = new com.mbridge.msdk.mbbanner.common.util.a();

    /* renamed from: d, reason: collision with root package name */
    private Map<String, com.mbridge.msdk.mbbanner.common.a.c> f14559d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    private Map<String, Boolean> f14560e = new ConcurrentHashMap();

    /* renamed from: f, reason: collision with root package name */
    private Map<String, Handler> f14561f = new ConcurrentHashMap();

    /* renamed from: g, reason: collision with root package name */
    private Map<String, Integer> f14562g = new ConcurrentHashMap();

    public static a a() {
        if (f14556h == null) {
            synchronized (a.class) {
                if (f14556h == null) {
                    f14556h = new a();
                }
            }
        }
        return f14556h;
    }

    private a() {
    }

    public final void a(String str, String str2, final com.mbridge.msdk.mbbanner.common.a.b bVar, com.mbridge.msdk.mbbanner.common.b.b bVar2) {
        com.mbridge.msdk.mbbanner.common.a.c cVar;
        if (this.f14557b == null) {
            this.f14558c.a(bVar2, new e(0, "Banner Context == null!"), str2, null);
            return;
        }
        if (bVar == null || bVar2 == null) {
            this.f14558c.a(bVar2, new e(0, "Banner request parameters or callback empty!"), str2, null);
            return;
        }
        Map<String, Boolean> map = this.f14560e;
        if (map != null && map.containsKey(str2) && this.f14560e.get(str2).booleanValue()) {
            this.f14558c.a(bVar2, new e(16, "Current unit is loading!"), str2, null);
            return;
        }
        this.f14560e.put(str2, true);
        if (this.f14559d.containsKey(str2)) {
            cVar = this.f14559d.get(str2);
        } else {
            h e2 = f.a().e(com.mbridge.msdk.foundation.controller.b.d().h(), str2);
            if (e2 == null) {
                e2 = h.d(str2);
            }
            com.mbridge.msdk.mbbanner.common.a.c cVar2 = new com.mbridge.msdk.mbbanner.common.a.c(str2, "", 0, e2.v() * 1);
            this.f14559d.put(str2, cVar2);
            cVar = cVar2;
        }
        new b(this.f14557b, cVar, bVar2, this.f14558c).a(str, str2, bVar, new d() { // from class: com.mbridge.msdk.mbbanner.common.c.a.1
            @Override // com.mbridge.msdk.mbbanner.common.b.d
            public final void a(String str3) {
                synchronized (a.a()) {
                    bVar.a("");
                    a.this.f14560e.put(str3, false);
                }
            }
        });
    }

    public final void b(final String str, final String str2, final com.mbridge.msdk.mbbanner.common.a.b bVar, final com.mbridge.msdk.mbbanner.common.b.b bVar2) {
        Handler handler;
        if (bVar == null || bVar.b() <= 0) {
            return;
        }
        if (this.f14561f.containsKey(str2)) {
            handler = this.f14561f.get(str2);
        } else {
            handler = new Handler();
            this.f14561f.put(str2, handler);
        }
        Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.c.a.2
            @Override // java.lang.Runnable
            public final void run() {
                int intValue;
                if (a.this.f14560e != null && a.this.f14560e.containsKey(str2) && ((Boolean) a.this.f14560e.get(str2)).booleanValue()) {
                    return;
                }
                if (a.this.f14562g.containsKey(str2) && ((intValue = ((Integer) a.this.f14562g.get(str2)).intValue()) == 2 || intValue == 4)) {
                    if (a.this.f14558c != null) {
                        a.this.f14558c.a(bVar2, new e(1, "banner load failed because env is exception"), str2, null);
                    }
                } else {
                    String md5 = SameMD5.getMD5(af.c());
                    try {
                        bVar.a(true);
                        bVar.c(md5);
                        com.mbridge.msdk.mbbanner.common.d.a.a("2000123", str2, md5, "auto_load", 296);
                    } catch (Exception unused) {
                    }
                    a.this.a(str, str2, bVar, bVar2);
                }
            }
        };
        handler.removeCallbacksAndMessages(null);
        handler.postDelayed(runnable, bVar.b());
    }

    public final void a(String str) {
        if (this.f14561f.containsKey(str)) {
            this.f14561f.get(str).removeCallbacksAndMessages(null);
            this.f14561f.remove(str);
        }
    }

    public final void a(int i2, String str, String str2, com.mbridge.msdk.mbbanner.common.a.b bVar, com.mbridge.msdk.mbbanner.common.b.b bVar2) {
        int intValue = this.f14562g.containsKey(str2) ? this.f14562g.get(str2).intValue() : 0;
        if (i2 == 1) {
            if (this.f14561f.containsKey(str2)) {
                this.f14561f.get(str2).removeCallbacksAndMessages(null);
            }
            this.f14562g.put(str2, Integer.valueOf(i2));
            return;
        }
        if (i2 == 2) {
            if (intValue == 1) {
                if (this.f14561f.containsKey(str2)) {
                    this.f14561f.get(str2).removeCallbacksAndMessages(null);
                }
                this.f14562g.put(str2, Integer.valueOf(i2));
                return;
            }
            return;
        }
        if (i2 == 3) {
            if (intValue == 2 || intValue == 4) {
                this.f14562g.put(str2, 1);
                b(str, str2, bVar, bVar2);
                return;
            }
            return;
        }
        if (i2 != 4) {
            return;
        }
        if (intValue == 0) {
            this.f14562g.put(str2, 0);
            return;
        }
        if (this.f14561f.containsKey(str2)) {
            this.f14561f.get(str2).removeCallbacksAndMessages(null);
        }
        this.f14562g.put(str2, Integer.valueOf(i2));
    }

    public final void b() {
        Map<String, com.mbridge.msdk.mbbanner.common.a.c> map = this.f14559d;
        if (map != null) {
            map.clear();
        }
        Map<String, Boolean> map2 = this.f14560e;
        if (map2 != null) {
            map2.clear();
        }
        Map<String, Handler> map3 = this.f14561f;
        if (map3 != null) {
            for (Map.Entry<String, Handler> entry : map3.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().removeCallbacksAndMessages(null);
                }
            }
            this.f14561f.clear();
        }
        Map<String, Integer> map4 = this.f14562g;
        if (map4 != null) {
            map4.clear();
        }
    }
}
