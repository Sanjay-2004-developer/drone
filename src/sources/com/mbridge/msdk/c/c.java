package com.mbridge.msdk.c;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* compiled from: MBDNSManager.java */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public int f12288a;

    /* renamed from: b, reason: collision with root package name */
    private HashMap<String, d> f12289b;

    /* compiled from: MBDNSManager.java */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final c f12290a = new c();
    }

    private c() {
        this.f12289b = new HashMap<>();
        this.f12288a = 6;
    }

    public static c a() {
        return a.f12290a;
    }

    public final void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (this.f12289b == null) {
                this.f12289b = new HashMap<>();
            }
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                String string = jSONObject.getString(next);
                d dVar = new d();
                dVar.a(next);
                dVar.b(string);
                this.f12289b.put(next, dVar);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final String b(String str) {
        HashMap<String, d> hashMap;
        d dVar;
        if (TextUtils.isEmpty(str) || (hashMap = this.f12289b) == null || !hashMap.containsKey(str) || (dVar = this.f12289b.get(str)) == null || dVar.b() >= this.f12288a) {
            return "";
        }
        String a2 = dVar.a();
        if (!TextUtils.isEmpty(a2)) {
            dVar.a(true);
        }
        return a2;
    }

    public final void c(String str) {
        HashMap<String, d> hashMap;
        d dVar;
        if (TextUtils.isEmpty(str) || (hashMap = this.f12289b) == null || !hashMap.containsKey(str) || (dVar = this.f12289b.get(str)) == null || dVar.b() >= this.f12288a) {
            return;
        }
        dVar.a(dVar.b() + 1);
    }

    public final void d(String str) {
        HashMap<String, d> hashMap;
        d dVar;
        if (TextUtils.isEmpty(str) || (hashMap = this.f12289b) == null || !hashMap.containsKey(str) || (dVar = this.f12289b.get(str)) == null || dVar.b() >= this.f12288a) {
            return;
        }
        dVar.a(0);
    }

    public final int e(String str) {
        HashMap<String, d> hashMap;
        d dVar;
        if (TextUtils.isEmpty(str) || (hashMap = this.f12289b) == null || !hashMap.containsKey(str) || (dVar = this.f12289b.get(str)) == null) {
            return 0;
        }
        int i2 = dVar.c() ? 1 : 2;
        dVar.a(false);
        return i2;
    }
}
