package com.bytedance.sdk.component.p206f.p209c;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2342m;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2344o;
import com.bytedance.sdk.component.p206f.p210d.C2497c;
import com.bytedance.sdk.component.p206f.p210d.C2500f;
import java.net.InetAddress;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* compiled from: TNCManager.java */
/* renamed from: com.bytedance.sdk.component.f.c.e */
/* loaded from: classes2.dex */
public class C2492e {

    /* renamed from: c */
    private C2488a f8613c;

    /* renamed from: d */
    private boolean f8614d;

    /* renamed from: e */
    private InterfaceC2489b f8615e;

    /* renamed from: g */
    private Context f8617g;

    /* renamed from: h */
    private C2491d f8618h;

    /* renamed from: s */
    private int f8629s;

    /* renamed from: b */
    private long f8612b = 0;

    /* renamed from: f */
    private boolean f8616f = false;

    /* renamed from: i */
    private int f8619i = 0;

    /* renamed from: j */
    private long f8620j = 19700101000L;

    /* renamed from: k */
    private int f8621k = 0;

    /* renamed from: l */
    private HashMap<String, Integer> f8622l = new HashMap<>();

    /* renamed from: m */
    private HashMap<String, Integer> f8623m = new HashMap<>();

    /* renamed from: n */
    private int f8624n = 0;

    /* renamed from: o */
    private HashMap<String, Integer> f8625o = new HashMap<>();

    /* renamed from: p */
    private HashMap<String, Integer> f8626p = new HashMap<>();

    /* renamed from: q */
    private boolean f8627q = true;

    /* renamed from: r */
    private Map<String, Integer> f8628r = new HashMap();

    /* renamed from: a */
    Handler f8611a = new Handler(Looper.getMainLooper()) { // from class: com.bytedance.sdk.component.f.c.e.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 10000) {
                return;
            }
            C2492e.this.m13313b(message.arg1 != 0);
        }
    };

    /* renamed from: a */
    private boolean m13311a(int i2) {
        return i2 >= 200 && i2 < 400;
    }

    private C2492e() {
    }

    public C2492e(int i2) {
        this.f8629s = i2;
    }

    /* renamed from: a */
    public String m13319a() {
        return "ttnet_tnc_config" + this.f8629s;
    }

    /* renamed from: b */
    public C2488a m13326b() {
        return this.f8613c;
    }

    /* renamed from: a */
    public void m13325a(boolean z) {
        this.f8614d = z;
    }

    /* renamed from: a */
    public void m13324a(InterfaceC2489b interfaceC2489b) {
        this.f8615e = interfaceC2489b;
    }

    /* renamed from: c */
    public boolean m13327c() {
        return this.f8614d;
    }

    /* renamed from: d */
    public InterfaceC2489b m13328d() {
        return this.f8615e;
    }

    /* renamed from: e */
    public void m13329e() {
        this.f8628r.clear();
    }

    /* renamed from: a */
    public synchronized void m13321a(Context context, boolean z) {
        if (!this.f8616f) {
            this.f8617g = context;
            this.f8627q = z;
            this.f8618h = new C2491d(context, z, this.f8629s);
            if (z) {
                m13317i();
            }
            C2497c.m13342b("TNCManager", "initTnc, isMainProc: " + z + " probeCmd: " + this.f8619i + " probeVersion: " + this.f8620j);
            this.f8613c = C2494g.m13334a().m13335a(this.f8629s, this.f8617g);
            this.f8616f = true;
        }
    }

    /* renamed from: i */
    private void m13317i() {
        SharedPreferences sharedPreferences = this.f8617g.getSharedPreferences(m13319a(), 0);
        this.f8619i = sharedPreferences.getInt("tnc_probe_cmd", 0);
        this.f8620j = sharedPreferences.getLong("tnc_probe_version", 19700101000L);
    }

    /* renamed from: f */
    public C2490c m13330f() {
        C2491d c2491d = this.f8618h;
        if (c2491d != null) {
            return c2491d.m13306c();
        }
        return null;
    }

    /* renamed from: g */
    public Map<String, String> m13331g() {
        C2490c m13330f = m13330f();
        if (m13330f != null) {
            return m13330f.f8594d;
        }
        return null;
    }

    /* renamed from: h */
    public C2491d m13332h() {
        return this.f8618h;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String m13320a(java.lang.String r7) {
        /*
            r6 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto Lec
            java.lang.String r0 = "/network/get_network"
            boolean r0 = r7.contains(r0)
            if (r0 != 0) goto Lec
            java.lang.String r0 = "/get_domains/v4"
            boolean r0 = r7.contains(r0)
            if (r0 != 0) goto Lec
            java.lang.String r0 = "/ies/speed"
            boolean r0 = r7.contains(r0)
            if (r0 == 0) goto L20
            goto Lec
        L20:
            r0 = 0
            java.net.URL r1 = new java.net.URL     // Catch: java.lang.Throwable -> L31
            r1.<init>(r7)     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = r1.getProtocol()     // Catch: java.lang.Throwable -> L31
            java.lang.String r0 = r1.getHost()     // Catch: java.lang.Throwable -> L2f
            goto L36
        L2f:
            r1 = move-exception
            goto L33
        L31:
            r1 = move-exception
            r2 = r0
        L33:
            r1.printStackTrace()
        L36:
            boolean r1 = android.text.TextUtils.isEmpty(r2)
            if (r1 != 0) goto Lec
            java.lang.String r1 = "http"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L4c
            java.lang.String r1 = "https"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto Lec
        L4c:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L54
            goto Lec
        L54:
            boolean r1 = r6.m13316d(r0)
            java.lang.String r3 = "TNCManager"
            if (r1 == 0) goto L6e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "handleHostMapping, TNC host faild num over limit: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.bytedance.sdk.component.p206f.p210d.C2497c.m13342b(r3, r0)
            return r7
        L6e:
            java.util.Map r1 = r6.m13331g()
            if (r1 == 0) goto Ldb
            boolean r4 = r1.containsKey(r0)
            if (r4 != 0) goto L7b
            goto Ldb
        L7b:
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            boolean r4 = android.text.TextUtils.isEmpty(r1)
            if (r4 == 0) goto L88
            return r7
        L88:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "handleHostMapping, match, origin: "
            r4.<init>(r5)
            r4.append(r7)
            java.lang.String r4 = r4.toString()
            com.bytedance.sdk.component.p206f.p210d.C2497c.m13342b(r3, r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            java.lang.String r5 = "://"
            r4.append(r5)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            r4.append(r5)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            boolean r2 = r7.startsWith(r0)
            if (r2 == 0) goto Lc9
            java.lang.String r7 = r7.replaceFirst(r0, r1)
        Lc9:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "handleHostMapping, target: "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            com.bytedance.sdk.component.p206f.p210d.C2497c.m13342b(r3, r0)
            return r7
        Ldb:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "handleHostMapping, nomatch: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.bytedance.sdk.component.p206f.p210d.C2497c.m13342b(r3, r0)
        Lec:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.p206f.p209c.C2492e.m13320a(java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    public synchronized void m13322a(AbstractC2342m abstractC2342m, AbstractC2344o abstractC2344o) {
        URL url;
        if (abstractC2342m == null || abstractC2344o == null) {
            return;
        }
        if (this.f8627q) {
            if (C2500f.m13351a(this.f8617g)) {
                try {
                    url = abstractC2342m.mo12442b().m12405a();
                } catch (Exception unused) {
                    url = null;
                }
                if (url == null) {
                    return;
                }
                String protocol = url.getProtocol();
                String host = url.getHost();
                String path = url.getPath();
                String m13307a = m13307a(abstractC2342m);
                int mo12327c = abstractC2344o.mo12327c();
                if ("http".equals(protocol) || "https".equals(protocol)) {
                    if (TextUtils.isEmpty(m13307a)) {
                        return;
                    }
                    C2497c.m13342b("TNCManager", "onResponse, url: " + protocol + "://" + host + "#" + m13307a + "#" + mo12327c);
                    C2490c m13330f = m13330f();
                    if (m13330f != null && m13330f.f8592b) {
                        m13308a(abstractC2344o, host);
                    }
                    if (m13330f == null) {
                        return;
                    }
                    C2497c.m13342b("TNCManager", "onResponse, url matched: " + protocol + "://" + host + "#" + m13307a + "#" + mo12327c + " " + this.f8621k + "#" + this.f8622l.size() + "#" + this.f8623m.size() + " " + this.f8624n + "#" + this.f8625o.size() + "#" + this.f8626p.size());
                    if (mo12327c > 0) {
                        if (m13311a(mo12327c)) {
                            if (this.f8621k > 0 || this.f8624n > 0) {
                                m13318j();
                            }
                            m13315c(host);
                        } else if (!m13314b(mo12327c)) {
                            this.f8624n++;
                            this.f8625o.put(path, 0);
                            this.f8626p.put(m13307a, 0);
                            if (this.f8624n >= m13330f.f8598h && this.f8625o.size() >= m13330f.f8599i && this.f8626p.size() >= m13330f.f8600j) {
                                C2497c.m13342b("TNCManager", "onResponse, url doUpdate: " + protocol + "://" + host + "#" + m13307a + "#" + mo12327c);
                                m13310a(false, 0L);
                                m13318j();
                            }
                            m13312b(host);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private String m13307a(AbstractC2342m abstractC2342m) {
        if (abstractC2342m == null || abstractC2342m.mo12442b() == null || abstractC2342m.mo12442b().m12405a() == null) {
            return "";
        }
        try {
            return InetAddress.getByName(abstractC2342m.mo12442b().m12405a().getHost()).getHostAddress();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: b */
    private void m13312b(String str) {
        Map<String, String> m13331g;
        if (TextUtils.isEmpty(str) || (m13331g = m13331g()) == null || !m13331g.containsValue(str)) {
            return;
        }
        if (this.f8628r.get(str) == null) {
            this.f8628r.put(str, 1);
        } else {
            this.f8628r.put(str, Integer.valueOf(this.f8628r.get(str).intValue() + 1));
        }
    }

    /* renamed from: c */
    private void m13315c(String str) {
        if (!TextUtils.isEmpty(str) && this.f8628r.containsKey(str)) {
            this.f8628r.put(str, 0);
        }
    }

    /* renamed from: d */
    private boolean m13316d(String str) {
        Map<String, String> m13331g = m13331g();
        if (m13331g == null) {
            return false;
        }
        String str2 = m13331g.get(str);
        if (TextUtils.isEmpty(str2) || this.f8628r.get(str2) == null || this.f8628r.get(str2).intValue() < 3) {
            return false;
        }
        C2497c.m13342b("TNCManager", "handleHostMapping, TNC host faild num over limit: " + str);
        return true;
    }

    /* renamed from: a */
    public synchronized void m13323a(AbstractC2342m abstractC2342m, Exception exc) {
        URL url;
        if (abstractC2342m != null) {
            if (abstractC2342m.mo12442b() != null && exc != null) {
                if (this.f8627q) {
                    if (C2500f.m13351a(this.f8617g)) {
                        try {
                            url = abstractC2342m.mo12442b().m12405a();
                        } catch (Exception unused) {
                            url = null;
                        }
                        if (url == null) {
                            return;
                        }
                        String protocol = url.getProtocol();
                        String host = url.getHost();
                        String path = url.getPath();
                        String m13307a = m13307a(abstractC2342m);
                        if ("http".equals(protocol) || "https".equals(protocol)) {
                            C2490c m13330f = m13330f();
                            if (m13330f == null) {
                                return;
                            }
                            C2497c.m13342b("TNCManager", "onError, url matched: " + protocol + "://" + host + "#" + m13307a + "# " + this.f8621k + "#" + this.f8622l.size() + "#" + this.f8623m.size() + " " + this.f8624n + "#" + this.f8625o.size() + "#" + this.f8626p.size());
                            this.f8621k = this.f8621k + 1;
                            this.f8622l.put(path, 0);
                            this.f8623m.put(m13307a, 0);
                            if (this.f8621k >= m13330f.f8595e && this.f8622l.size() >= m13330f.f8596f && this.f8623m.size() >= m13330f.f8597g) {
                                C2497c.m13342b("TNCManager", "onError, url doUpate: " + protocol + "://" + host + "#" + m13307a);
                                m13310a(false, 0L);
                                m13318j();
                            }
                            m13312b(host);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0098 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0099  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m13308a(com.bytedance.sdk.component.p173b.p174a.AbstractC2344o r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.p206f.p209c.C2492e.m13308a(com.bytedance.sdk.component.b.a.o, java.lang.String):void");
    }

    /* renamed from: a */
    private void m13310a(boolean z, long j2) {
        if (this.f8611a.hasMessages(10000)) {
            return;
        }
        Message obtainMessage = this.f8611a.obtainMessage();
        obtainMessage.what = 10000;
        obtainMessage.arg1 = z ? 1 : 0;
        if (j2 > 0) {
            this.f8611a.sendMessageDelayed(obtainMessage, j2);
        } else {
            this.f8611a.sendMessage(obtainMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m13313b(boolean z) {
        if (m13330f() == null) {
            return;
        }
        C2497c.m13342b("TNCManager", "doUpdateRemote, " + z);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!z && this.f8612b + (r0.f8601k * 1000) > elapsedRealtime) {
            C2497c.m13342b("TNCManager", "doUpdateRemote, time limit");
        } else {
            this.f8612b = elapsedRealtime;
            C2494g.m13334a().m13335a(this.f8629s, this.f8617g).m13289c();
        }
    }

    /* renamed from: j */
    private void m13318j() {
        C2497c.m13342b("TNCManager", "resetTNCControlState");
        this.f8621k = 0;
        this.f8622l.clear();
        this.f8623m.clear();
        this.f8624n = 0;
        this.f8625o.clear();
        this.f8626p.clear();
    }

    /* renamed from: b */
    private boolean m13314b(int i2) {
        if (i2 < 100 || i2 >= 1000) {
            return true;
        }
        C2490c m13330f = m13330f();
        if (m13330f == null || TextUtils.isEmpty(m13330f.f8603m)) {
            return false;
        }
        String str = m13330f.f8603m;
        StringBuilder sb = new StringBuilder("");
        sb.append(i2);
        return str.contains(sb.toString());
    }
}
