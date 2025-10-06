package com.mbridge.msdk.p312c;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* compiled from: MBDNSManager.java */
/* renamed from: com.mbridge.msdk.c.c */
/* loaded from: classes3.dex */
public final class C7351c {

    /* renamed from: a */
    public int f18939a;

    /* renamed from: b */
    private HashMap<String, C7352d> f18940b;

    /* compiled from: MBDNSManager.java */
    /* renamed from: com.mbridge.msdk.c.c$a */
    static class a {

        /* renamed from: a */
        private static final C7351c f18941a = new C7351c();
    }

    private C7351c() {
        this.f18940b = new HashMap<>();
        this.f18939a = 6;
    }

    /* renamed from: a */
    public static C7351c m24224a() {
        return a.f18941a;
    }

    /* renamed from: a */
    public final void m24225a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (this.f18940b == null) {
                this.f18940b = new HashMap<>();
            }
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                String string = jSONObject.getString(next);
                C7352d c7352d = new C7352d();
                c7352d.m24233a(next);
                c7352d.m24236b(string);
                this.f18940b.put(next, c7352d);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    public final String m24226b(String str) {
        HashMap<String, C7352d> hashMap;
        C7352d c7352d;
        if (TextUtils.isEmpty(str) || (hashMap = this.f18940b) == null || !hashMap.containsKey(str) || (c7352d = this.f18940b.get(str)) == null || c7352d.m24235b() >= this.f18939a) {
            return "";
        }
        String m24231a = c7352d.m24231a();
        if (!TextUtils.isEmpty(m24231a)) {
            c7352d.m24234a(true);
        }
        return m24231a;
    }

    /* renamed from: c */
    public final void m24227c(String str) {
        HashMap<String, C7352d> hashMap;
        C7352d c7352d;
        if (TextUtils.isEmpty(str) || (hashMap = this.f18940b) == null || !hashMap.containsKey(str) || (c7352d = this.f18940b.get(str)) == null || c7352d.m24235b() >= this.f18939a) {
            return;
        }
        c7352d.m24232a(c7352d.m24235b() + 1);
    }

    /* renamed from: d */
    public final void m24228d(String str) {
        HashMap<String, C7352d> hashMap;
        C7352d c7352d;
        if (TextUtils.isEmpty(str) || (hashMap = this.f18940b) == null || !hashMap.containsKey(str) || (c7352d = this.f18940b.get(str)) == null || c7352d.m24235b() >= this.f18939a) {
            return;
        }
        c7352d.m24232a(0);
    }

    /* renamed from: e */
    public final int m24229e(String str) {
        HashMap<String, C7352d> hashMap;
        C7352d c7352d;
        if (TextUtils.isEmpty(str) || (hashMap = this.f18940b) == null || !hashMap.containsKey(str) || (c7352d = this.f18940b.get(str)) == null) {
            return 0;
        }
        int i2 = c7352d.m24237c() ? 1 : 2;
        c7352d.m24234a(false);
        return i2;
    }
}
