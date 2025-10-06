package com.bytedance.sdk.component.p189e.p190a.p204f;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.amazon.device.ads.DtbConstants;
import com.bytedance.sdk.component.p189e.p190a.C2480i;
import com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2457c;
import com.bytedance.sdk.component.p189e.p190a.p203e.AbstractRunnableC2469e;
import com.bytedance.sdk.component.p189e.p190a.p203e.InterfaceC2467c;
import com.bytedance.sdk.component.p189e.p190a.p203e.InterfaceC2468d;
import com.bytedance.sdk.component.utils.C2528l;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import org.json.JSONObject;

/* compiled from: TrackAdUrlImpl.java */
/* renamed from: com.bytedance.sdk.component.e.a.f.c */
/* loaded from: classes2.dex */
public class C2473c implements InterfaceC2472b {

    /* renamed from: a */
    private final Context f8501a;

    /* renamed from: b */
    private final InterfaceC2475e f8502b;

    public C2473c(Context context, InterfaceC2475e interfaceC2475e) {
        this.f8501a = context;
        this.f8502b = interfaceC2475e;
    }

    /* renamed from: a */
    public Context m13145a() {
        Context context = this.f8501a;
        return context == null ? C2480i.m13173g().m13192f() : context;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p204f.InterfaceC2472b
    /* renamed from: a */
    public void mo13139a(String str, List<String> list, boolean z, Map<String, String> map) {
        InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
        if (m13201p == null || C2480i.m13173g().m13192f() == null || m13201p.mo13126e() == null || !m13201p.mo13125d() || list == null || list.size() == 0) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            m13201p.mo13126e().execute(new a(new C2474d(UUID.randomUUID().toString() + "_" + System.currentTimeMillis(), it.next(), z, 5), str, map));
        }
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p204f.InterfaceC2472b
    /* renamed from: a */
    public void mo13138a(final String str) {
        InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
        if (m13201p == null || C2480i.m13173g().m13192f() == null || !m13201p.mo13125d()) {
            return;
        }
        AbstractRunnableC2469e abstractRunnableC2469e = new AbstractRunnableC2469e("trackFailedUrls") { // from class: com.bytedance.sdk.component.e.a.f.c.1
            @Override // java.lang.Runnable
            public void run() {
                C2473c.this.m13142a(C2473c.this.f8502b.mo13154a(), str);
            }
        };
        abstractRunnableC2469e.m13115a(1);
        if (m13201p.mo13126e() != null) {
            m13201p.mo13126e().execute(abstractRunnableC2469e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13142a(List<C2474d> list, String str) {
        if (list == null || list.size() == 0) {
            return;
        }
        InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
        for (C2474d c2474d : list) {
            if (m13201p != null && m13201p.mo13126e() != null) {
                m13201p.mo13126e().execute(new a(c2474d, str, null));
            }
        }
    }

    /* compiled from: TrackAdUrlImpl.java */
    /* renamed from: com.bytedance.sdk.component.e.a.f.c$a */
    private class a extends AbstractRunnableC2469e {

        /* renamed from: b */
        private final C2474d f8506b;

        /* renamed from: c */
        private final String f8507c;

        /* renamed from: d */
        private final Map<String, String> f8508d;

        private a(C2474d c2474d, String str, Map<String, String> map) {
            super("AdsStats");
            this.f8506b = c2474d;
            this.f8507c = str;
            this.f8508d = map;
        }

        /* renamed from: c */
        private String m13146c(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            if (str.contains("{TS}") || str.contains("__TS__")) {
                long currentTimeMillis = System.currentTimeMillis();
                str = str.replace("{TS}", String.valueOf(currentTimeMillis)).replace("__TS__", String.valueOf(currentTimeMillis));
            }
            return ((str.contains("{UID}") || str.contains("__UID__")) && !TextUtils.isEmpty(this.f8507c)) ? str.replace("{UID}", this.f8507c).replace("__UID__", this.f8507c) : str;
        }

        /* renamed from: a */
        boolean m13147a(String str) {
            return !TextUtils.isEmpty(str) && (str.startsWith("http://") || str.startsWith(DtbConstants.HTTPS));
        }

        /* renamed from: b */
        String m13148b(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            try {
                return str.replace("[ss_random]", String.valueOf(C2473c.m13144c().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
            } catch (Exception e2) {
                e2.printStackTrace();
                return str;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC2468d interfaceC2468d;
            InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
            if (m13201p == null || C2480i.m13173g().m13192f() == null || !m13201p.mo13125d() || !m13147a(this.f8506b.m13151b())) {
                return;
            }
            if (this.f8506b.m13153d() == 0) {
                C2473c.this.f8502b.mo13157c(this.f8506b);
                return;
            }
            try {
                m13201p.mo13135n();
                if (this.f8506b.m13153d() == 5) {
                    C2473c.this.f8502b.mo13155a(this.f8506b);
                }
                if (m13201p.mo13121a(C2473c.this.m13145a())) {
                    long currentTimeMillis = System.currentTimeMillis();
                    String m13151b = this.f8506b.m13151b();
                    if (m13201p.mo13128g() == 0) {
                        m13151b = m13146c(this.f8506b.m13151b());
                        if (this.f8506b.m13152c()) {
                            m13151b = m13148b(m13151b);
                        }
                    }
                    String str = m13151b;
                    InterfaceC2467c mo13132k = m13201p.mo13132k();
                    if (mo13132k == null) {
                        return;
                    }
                    mo13132k.mo13109a("User-Agent", m13201p.mo13131j());
                    mo13132k.mo13109a("csj_client_source_from", "1");
                    if (this.f8508d != null) {
                        JSONObject jSONObject = new JSONObject();
                        for (Map.Entry<String, String> entry : this.f8508d.entrySet()) {
                            jSONObject.put(entry.getKey(), entry.getValue());
                        }
                        mo13132k.mo13109a("csj_extra_info", jSONObject.toString());
                    }
                    mo13132k.mo13108a(str);
                    try {
                        interfaceC2468d = mo13132k.mo13107a();
                        try {
                            m13201p.mo13118a(interfaceC2468d.mo13110a());
                        } catch (Throwable unused) {
                        }
                    } catch (Throwable unused2) {
                        interfaceC2468d = null;
                    }
                    if (interfaceC2468d != null && interfaceC2468d.mo13110a()) {
                        C2473c.this.f8502b.mo13157c(this.f8506b);
                        C2457c.m13042a("trackurl", "track success : " + this.f8506b.m13151b());
                        m13201p.mo13119a(true, 200, null, str, System.currentTimeMillis() - currentTimeMillis);
                        return;
                    }
                    if (interfaceC2468d != null && interfaceC2468d.mo13111b() == 8848) {
                        C2528l.m13477b("trackurl", "block url : " + interfaceC2468d.mo13112c());
                        C2473c.this.f8502b.mo13157c(this.f8506b);
                    } else {
                        C2457c.m13042a("trackurl", "track fail : " + this.f8506b.m13151b());
                        C2474d c2474d = this.f8506b;
                        c2474d.m13150a(c2474d.m13153d() + (-1));
                        if (this.f8506b.m13153d() == 0) {
                            C2473c.this.f8502b.mo13157c(this.f8506b);
                            C2457c.m13042a("trackurl", "track fail and delete : " + this.f8506b.m13151b());
                        } else {
                            C2473c.this.f8502b.mo13156b(this.f8506b);
                        }
                    }
                    if (interfaceC2468d != null) {
                        m13201p.mo13119a(false, interfaceC2468d.mo13111b(), interfaceC2468d.mo13112c(), str, System.currentTimeMillis());
                    } else {
                        m13201p.mo13119a(false, 0, null, str, System.currentTimeMillis());
                    }
                }
            } catch (Throwable unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static Random m13144c() {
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
