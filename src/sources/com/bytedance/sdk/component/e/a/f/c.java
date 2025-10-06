package com.bytedance.sdk.component.e.a.f;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.amazon.device.ads.DtbConstants;
import com.bytedance.sdk.component.e.a.i;
import com.bytedance.sdk.component.utils.l;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import org.json.JSONObject;

/* compiled from: TrackAdUrlImpl.java */
/* loaded from: classes2.dex */
public class c implements b {

    /* renamed from: a, reason: collision with root package name */
    private final Context f3803a;

    /* renamed from: b, reason: collision with root package name */
    private final e f3804b;

    public c(Context context, e eVar) {
        this.f3803a = context;
        this.f3804b = eVar;
    }

    public Context a() {
        Context context = this.f3803a;
        return context == null ? i.g().f() : context;
    }

    @Override // com.bytedance.sdk.component.e.a.f.b
    public void a(String str, List<String> list, boolean z, Map<String, String> map) {
        com.bytedance.sdk.component.e.a.f p2 = i.g().p();
        if (p2 == null || i.g().f() == null || p2.e() == null || !p2.d() || list == null || list.size() == 0) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            p2.e().execute(new a(new d(UUID.randomUUID().toString() + "_" + System.currentTimeMillis(), it.next(), z, 5), str, map));
        }
    }

    @Override // com.bytedance.sdk.component.e.a.f.b
    public void a(final String str) {
        com.bytedance.sdk.component.e.a.f p2 = i.g().p();
        if (p2 == null || i.g().f() == null || !p2.d()) {
            return;
        }
        com.bytedance.sdk.component.e.a.e.e eVar = new com.bytedance.sdk.component.e.a.e.e("trackFailedUrls") { // from class: com.bytedance.sdk.component.e.a.f.c.1
            @Override // java.lang.Runnable
            public void run() {
                c.this.a(c.this.f3804b.a(), str);
            }
        };
        eVar.a(1);
        if (p2.e() != null) {
            p2.e().execute(eVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<d> list, String str) {
        if (list == null || list.size() == 0) {
            return;
        }
        com.bytedance.sdk.component.e.a.f p2 = i.g().p();
        for (d dVar : list) {
            if (p2 != null && p2.e() != null) {
                p2.e().execute(new a(dVar, str, null));
            }
        }
    }

    /* compiled from: TrackAdUrlImpl.java */
    private class a extends com.bytedance.sdk.component.e.a.e.e {

        /* renamed from: b, reason: collision with root package name */
        private final d f3808b;

        /* renamed from: c, reason: collision with root package name */
        private final String f3809c;

        /* renamed from: d, reason: collision with root package name */
        private final Map<String, String> f3810d;

        private a(d dVar, String str, Map<String, String> map) {
            super("AdsStats");
            this.f3808b = dVar;
            this.f3809c = str;
            this.f3810d = map;
        }

        private String c(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            if (str.contains("{TS}") || str.contains("__TS__")) {
                long currentTimeMillis = System.currentTimeMillis();
                str = str.replace("{TS}", String.valueOf(currentTimeMillis)).replace("__TS__", String.valueOf(currentTimeMillis));
            }
            return ((str.contains("{UID}") || str.contains("__UID__")) && !TextUtils.isEmpty(this.f3809c)) ? str.replace("{UID}", this.f3809c).replace("__UID__", this.f3809c) : str;
        }

        boolean a(String str) {
            return !TextUtils.isEmpty(str) && (str.startsWith("http://") || str.startsWith(DtbConstants.HTTPS));
        }

        String b(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            try {
                return str.replace("[ss_random]", String.valueOf(c.c().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
            } catch (Exception e2) {
                e2.printStackTrace();
                return str;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.component.e.a.e.d dVar;
            com.bytedance.sdk.component.e.a.f p2 = i.g().p();
            if (p2 == null || i.g().f() == null || !p2.d() || !a(this.f3808b.b())) {
                return;
            }
            if (this.f3808b.d() == 0) {
                c.this.f3804b.c(this.f3808b);
                return;
            }
            try {
                p2.n();
                if (this.f3808b.d() == 5) {
                    c.this.f3804b.a(this.f3808b);
                }
                if (p2.a(c.this.a())) {
                    long currentTimeMillis = System.currentTimeMillis();
                    String b2 = this.f3808b.b();
                    if (p2.g() == 0) {
                        b2 = c(this.f3808b.b());
                        if (this.f3808b.c()) {
                            b2 = b(b2);
                        }
                    }
                    String str = b2;
                    com.bytedance.sdk.component.e.a.e.c k2 = p2.k();
                    if (k2 == null) {
                        return;
                    }
                    k2.a("User-Agent", p2.j());
                    k2.a("csj_client_source_from", "1");
                    if (this.f3810d != null) {
                        JSONObject jSONObject = new JSONObject();
                        for (Map.Entry<String, String> entry : this.f3810d.entrySet()) {
                            jSONObject.put(entry.getKey(), entry.getValue());
                        }
                        k2.a("csj_extra_info", jSONObject.toString());
                    }
                    k2.a(str);
                    try {
                        dVar = k2.a();
                        try {
                            p2.a(dVar.a());
                        } catch (Throwable unused) {
                        }
                    } catch (Throwable unused2) {
                        dVar = null;
                    }
                    if (dVar != null && dVar.a()) {
                        c.this.f3804b.c(this.f3808b);
                        com.bytedance.sdk.component.e.a.c.c.a("trackurl", "track success : " + this.f3808b.b());
                        p2.a(true, 200, null, str, System.currentTimeMillis() - currentTimeMillis);
                        return;
                    }
                    if (dVar != null && dVar.b() == 8848) {
                        l.b("trackurl", "block url : " + dVar.c());
                        c.this.f3804b.c(this.f3808b);
                    } else {
                        com.bytedance.sdk.component.e.a.c.c.a("trackurl", "track fail : " + this.f3808b.b());
                        d dVar2 = this.f3808b;
                        dVar2.a(dVar2.d() + (-1));
                        if (this.f3808b.d() == 0) {
                            c.this.f3804b.c(this.f3808b);
                            com.bytedance.sdk.component.e.a.c.c.a("trackurl", "track fail and delete : " + this.f3808b.b());
                        } else {
                            c.this.f3804b.b(this.f3808b);
                        }
                    }
                    if (dVar != null) {
                        p2.a(false, dVar.b(), dVar.c(), str, System.currentTimeMillis());
                    } else {
                        p2.a(false, 0, null, str, System.currentTimeMillis());
                    }
                }
            } catch (Throwable unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Random c() {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                return SecureRandom.getInstanceStrong();
            } catch (Throwable unused) {
                return new SecureRandom();
            }
        }
        return new SecureRandom();
    }
}
