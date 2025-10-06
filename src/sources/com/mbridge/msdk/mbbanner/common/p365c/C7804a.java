package com.mbridge.msdk.mbbanner.common.p365c;

import android.content.Context;
import android.os.Handler;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7592e;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.mbbanner.common.p363a.C7789b;
import com.mbridge.msdk.mbbanner.common.p363a.C7790c;
import com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7793b;
import com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7795d;
import com.mbridge.msdk.mbbanner.common.p366d.C7807a;
import com.mbridge.msdk.mbbanner.common.util.C7810a;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p312c.C7356h;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: BannerLoadManager.java */
/* renamed from: com.mbridge.msdk.mbbanner.common.c.a */
/* loaded from: classes3.dex */
public class C7804a {

    /* renamed from: a */
    private static final String f21486a = "a";

    /* renamed from: h */
    private static volatile C7804a f21487h;

    /* renamed from: b */
    private Context f21488b = C7535b.m25216d().m25238g();

    /* renamed from: c */
    private C7810a f21489c = new C7810a();

    /* renamed from: d */
    private Map<String, C7790c> f21490d = new ConcurrentHashMap();

    /* renamed from: e */
    private Map<String, Boolean> f21491e = new ConcurrentHashMap();

    /* renamed from: f */
    private Map<String, Handler> f21492f = new ConcurrentHashMap();

    /* renamed from: g */
    private Map<String, Integer> f21493g = new ConcurrentHashMap();

    /* renamed from: a */
    public static C7804a m26717a() {
        if (f21487h == null) {
            synchronized (C7804a.class) {
                if (f21487h == null) {
                    f21487h = new C7804a();
                }
            }
        }
        return f21487h;
    }

    private C7804a() {
    }

    /* renamed from: a */
    public final void m26723a(String str, String str2, final C7789b c7789b, InterfaceC7793b interfaceC7793b) {
        C7790c c7790c;
        if (this.f21488b == null) {
            this.f21489c.m26797a(interfaceC7793b, new C7592e(0, "Banner Context == null!"), str2, null);
            return;
        }
        if (c7789b == null || interfaceC7793b == null) {
            this.f21489c.m26797a(interfaceC7793b, new C7592e(0, "Banner request parameters or callback empty!"), str2, null);
            return;
        }
        Map<String, Boolean> map = this.f21491e;
        if (map != null && map.containsKey(str2) && this.f21491e.get(str2).booleanValue()) {
            this.f21489c.m26797a(interfaceC7793b, new C7592e(16, "Current unit is loading!"), str2, null);
            return;
        }
        this.f21491e.put(str2, true);
        if (this.f21490d.containsKey(str2)) {
            c7790c = this.f21490d.get(str2);
        } else {
            C7356h m24399e = C7354f.m24384a().m24399e(C7535b.m25216d().m25239h(), str2);
            if (m24399e == null) {
                m24399e = C7356h.m24420d(str2);
            }
            C7790c c7790c2 = new C7790c(str2, "", 0, m24399e.m24449v() * 1);
            this.f21490d.put(str2, c7790c2);
            c7790c = c7790c2;
        }
        new C7805b(this.f21488b, c7790c, interfaceC7793b, this.f21489c).m26740a(str, str2, c7789b, new InterfaceC7795d() { // from class: com.mbridge.msdk.mbbanner.common.c.a.1
            @Override // com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7795d
            /* renamed from: a */
            public final void mo26701a(String str3) {
                synchronized (C7804a.m26717a()) {
                    c7789b.m26679a("");
                    C7804a.this.f21491e.put(str3, false);
                }
            }
        });
    }

    /* renamed from: b */
    public final void m26725b(final String str, final String str2, final C7789b c7789b, final InterfaceC7793b interfaceC7793b) {
        Handler handler;
        if (c7789b == null || c7789b.m26681b() <= 0) {
            return;
        }
        if (this.f21492f.containsKey(str2)) {
            handler = this.f21492f.get(str2);
        } else {
            handler = new Handler();
            this.f21492f.put(str2, handler);
        }
        Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.c.a.2
            @Override // java.lang.Runnable
            public final void run() {
                int intValue;
                if (C7804a.this.f21491e != null && C7804a.this.f21491e.containsKey(str2) && ((Boolean) C7804a.this.f21491e.get(str2)).booleanValue()) {
                    return;
                }
                if (C7804a.this.f21493g.containsKey(str2) && ((intValue = ((Integer) C7804a.this.f21493g.get(str2)).intValue()) == 2 || intValue == 4)) {
                    if (C7804a.this.f21489c != null) {
                        C7804a.this.f21489c.m26797a(interfaceC7793b, new C7592e(1, "banner load failed because env is exception"), str2, null);
                    }
                } else {
                    String md5 = SameMD5.getMD5(C7717af.m26279c());
                    try {
                        c7789b.m26680a(true);
                        c7789b.m26684c(md5);
                        C7807a.m26792a("2000123", str2, md5, "auto_load", 296);
                    } catch (Exception unused) {
                    }
                    C7804a.this.m26723a(str, str2, c7789b, interfaceC7793b);
                }
            }
        };
        handler.removeCallbacksAndMessages(null);
        handler.postDelayed(runnable, c7789b.m26681b());
    }

    /* renamed from: a */
    public final void m26722a(String str) {
        if (this.f21492f.containsKey(str)) {
            this.f21492f.get(str).removeCallbacksAndMessages(null);
            this.f21492f.remove(str);
        }
    }

    /* renamed from: a */
    public final void m26721a(int i2, String str, String str2, C7789b c7789b, InterfaceC7793b interfaceC7793b) {
        int intValue = this.f21493g.containsKey(str2) ? this.f21493g.get(str2).intValue() : 0;
        if (i2 == 1) {
            if (this.f21492f.containsKey(str2)) {
                this.f21492f.get(str2).removeCallbacksAndMessages(null);
            }
            this.f21493g.put(str2, Integer.valueOf(i2));
            return;
        }
        if (i2 == 2) {
            if (intValue == 1) {
                if (this.f21492f.containsKey(str2)) {
                    this.f21492f.get(str2).removeCallbacksAndMessages(null);
                }
                this.f21493g.put(str2, Integer.valueOf(i2));
                return;
            }
            return;
        }
        if (i2 == 3) {
            if (intValue == 2 || intValue == 4) {
                this.f21493g.put(str2, 1);
                m26725b(str, str2, c7789b, interfaceC7793b);
                return;
            }
            return;
        }
        if (i2 != 4) {
            return;
        }
        if (intValue == 0) {
            this.f21493g.put(str2, 0);
            return;
        }
        if (this.f21492f.containsKey(str2)) {
            this.f21492f.get(str2).removeCallbacksAndMessages(null);
        }
        this.f21493g.put(str2, Integer.valueOf(i2));
    }

    /* renamed from: b */
    public final void m26724b() {
        Map<String, C7790c> map = this.f21490d;
        if (map != null) {
            map.clear();
        }
        Map<String, Boolean> map2 = this.f21491e;
        if (map2 != null) {
            map2.clear();
        }
        Map<String, Handler> map3 = this.f21492f;
        if (map3 != null) {
            for (Map.Entry<String, Handler> entry : map3.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().removeCallbacksAndMessages(null);
                }
            }
            this.f21492f.clear();
        }
        Map<String, Integer> map4 = this.f21493g;
        if (map4 != null) {
            map4.clear();
        }
    }
}
