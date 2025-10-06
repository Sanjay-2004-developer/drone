package com.bytedance.sdk.component.f.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.b.a.m;
import com.bytedance.sdk.component.b.a.o;
import java.net.InetAddress;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* compiled from: TNCManager.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: c, reason: collision with root package name */
    private a f3915c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f3916d;

    /* renamed from: e, reason: collision with root package name */
    private b f3917e;

    /* renamed from: g, reason: collision with root package name */
    private Context f3919g;

    /* renamed from: h, reason: collision with root package name */
    private d f3920h;

    /* renamed from: s, reason: collision with root package name */
    private int f3931s;

    /* renamed from: b, reason: collision with root package name */
    private long f3914b = 0;

    /* renamed from: f, reason: collision with root package name */
    private boolean f3918f = false;

    /* renamed from: i, reason: collision with root package name */
    private int f3921i = 0;

    /* renamed from: j, reason: collision with root package name */
    private long f3922j = 19700101000L;

    /* renamed from: k, reason: collision with root package name */
    private int f3923k = 0;

    /* renamed from: l, reason: collision with root package name */
    private HashMap<String, Integer> f3924l = new HashMap<>();

    /* renamed from: m, reason: collision with root package name */
    private HashMap<String, Integer> f3925m = new HashMap<>();

    /* renamed from: n, reason: collision with root package name */
    private int f3926n = 0;

    /* renamed from: o, reason: collision with root package name */
    private HashMap<String, Integer> f3927o = new HashMap<>();

    /* renamed from: p, reason: collision with root package name */
    private HashMap<String, Integer> f3928p = new HashMap<>();

    /* renamed from: q, reason: collision with root package name */
    private boolean f3929q = true;

    /* renamed from: r, reason: collision with root package name */
    private Map<String, Integer> f3930r = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    Handler f3913a = new Handler(Looper.getMainLooper()) { // from class: com.bytedance.sdk.component.f.c.e.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 10000) {
                return;
            }
            e.this.b(message.arg1 != 0);
        }
    };

    private boolean a(int i2) {
        return i2 >= 200 && i2 < 400;
    }

    private e() {
    }

    public e(int i2) {
        this.f3931s = i2;
    }

    public String a() {
        return "ttnet_tnc_config" + this.f3931s;
    }

    public a b() {
        return this.f3915c;
    }

    public void a(boolean z) {
        this.f3916d = z;
    }

    public void a(b bVar) {
        this.f3917e = bVar;
    }

    public boolean c() {
        return this.f3916d;
    }

    public b d() {
        return this.f3917e;
    }

    public void e() {
        this.f3930r.clear();
    }

    public synchronized void a(Context context, boolean z) {
        if (!this.f3918f) {
            this.f3919g = context;
            this.f3929q = z;
            this.f3920h = new d(context, z, this.f3931s);
            if (z) {
                i();
            }
            com.bytedance.sdk.component.f.d.c.b("TNCManager", "initTnc, isMainProc: " + z + " probeCmd: " + this.f3921i + " probeVersion: " + this.f3922j);
            this.f3915c = g.a().a(this.f3931s, this.f3919g);
            this.f3918f = true;
        }
    }

    private void i() {
        SharedPreferences sharedPreferences = this.f3919g.getSharedPreferences(a(), 0);
        this.f3921i = sharedPreferences.getInt("tnc_probe_cmd", 0);
        this.f3922j = sharedPreferences.getLong("tnc_probe_version", 19700101000L);
    }

    public c f() {
        d dVar = this.f3920h;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    public Map<String, String> g() {
        c f2 = f();
        if (f2 != null) {
            return f2.f3896d;
        }
        return null;
    }

    public d h() {
        return this.f3920h;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a(java.lang.String r7) {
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
            boolean r1 = r6.d(r0)
            java.lang.String r3 = "TNCManager"
            if (r1 == 0) goto L6e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "handleHostMapping, TNC host faild num over limit: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.bytedance.sdk.component.f.d.c.b(r3, r0)
            return r7
        L6e:
            java.util.Map r1 = r6.g()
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
            com.bytedance.sdk.component.f.d.c.b(r3, r4)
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
            com.bytedance.sdk.component.f.d.c.b(r3, r0)
            return r7
        Ldb:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "handleHostMapping, nomatch: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.bytedance.sdk.component.f.d.c.b(r3, r0)
        Lec:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.f.c.e.a(java.lang.String):java.lang.String");
    }

    public synchronized void a(m mVar, o oVar) {
        URL url;
        if (mVar == null || oVar == null) {
            return;
        }
        if (this.f3929q) {
            if (com.bytedance.sdk.component.f.d.f.a(this.f3919g)) {
                try {
                    url = mVar.b().a();
                } catch (Exception unused) {
                    url = null;
                }
                if (url == null) {
                    return;
                }
                String protocol = url.getProtocol();
                String host = url.getHost();
                String path = url.getPath();
                String a2 = a(mVar);
                int c2 = oVar.c();
                if ("http".equals(protocol) || "https".equals(protocol)) {
                    if (TextUtils.isEmpty(a2)) {
                        return;
                    }
                    com.bytedance.sdk.component.f.d.c.b("TNCManager", "onResponse, url: " + protocol + "://" + host + "#" + a2 + "#" + c2);
                    c f2 = f();
                    if (f2 != null && f2.f3894b) {
                        a(oVar, host);
                    }
                    if (f2 == null) {
                        return;
                    }
                    com.bytedance.sdk.component.f.d.c.b("TNCManager", "onResponse, url matched: " + protocol + "://" + host + "#" + a2 + "#" + c2 + " " + this.f3923k + "#" + this.f3924l.size() + "#" + this.f3925m.size() + " " + this.f3926n + "#" + this.f3927o.size() + "#" + this.f3928p.size());
                    if (c2 > 0) {
                        if (a(c2)) {
                            if (this.f3923k > 0 || this.f3926n > 0) {
                                j();
                            }
                            c(host);
                        } else if (!b(c2)) {
                            this.f3926n++;
                            this.f3927o.put(path, 0);
                            this.f3928p.put(a2, 0);
                            if (this.f3926n >= f2.f3900h && this.f3927o.size() >= f2.f3901i && this.f3928p.size() >= f2.f3902j) {
                                com.bytedance.sdk.component.f.d.c.b("TNCManager", "onResponse, url doUpdate: " + protocol + "://" + host + "#" + a2 + "#" + c2);
                                a(false, 0L);
                                j();
                            }
                            b(host);
                        }
                    }
                }
            }
        }
    }

    private String a(m mVar) {
        if (mVar == null || mVar.b() == null || mVar.b().a() == null) {
            return "";
        }
        try {
            return InetAddress.getByName(mVar.b().a().getHost()).getHostAddress();
        } catch (Exception unused) {
            return "";
        }
    }

    private void b(String str) {
        Map<String, String> g2;
        if (TextUtils.isEmpty(str) || (g2 = g()) == null || !g2.containsValue(str)) {
            return;
        }
        if (this.f3930r.get(str) == null) {
            this.f3930r.put(str, 1);
        } else {
            this.f3930r.put(str, Integer.valueOf(this.f3930r.get(str).intValue() + 1));
        }
    }

    private void c(String str) {
        if (!TextUtils.isEmpty(str) && this.f3930r.containsKey(str)) {
            this.f3930r.put(str, 0);
        }
    }

    private boolean d(String str) {
        Map<String, String> g2 = g();
        if (g2 == null) {
            return false;
        }
        String str2 = g2.get(str);
        if (TextUtils.isEmpty(str2) || this.f3930r.get(str2) == null || this.f3930r.get(str2).intValue() < 3) {
            return false;
        }
        com.bytedance.sdk.component.f.d.c.b("TNCManager", "handleHostMapping, TNC host faild num over limit: " + str);
        return true;
    }

    public synchronized void a(m mVar, Exception exc) {
        URL url;
        if (mVar != null) {
            if (mVar.b() != null && exc != null) {
                if (this.f3929q) {
                    if (com.bytedance.sdk.component.f.d.f.a(this.f3919g)) {
                        try {
                            url = mVar.b().a();
                        } catch (Exception unused) {
                            url = null;
                        }
                        if (url == null) {
                            return;
                        }
                        String protocol = url.getProtocol();
                        String host = url.getHost();
                        String path = url.getPath();
                        String a2 = a(mVar);
                        if ("http".equals(protocol) || "https".equals(protocol)) {
                            c f2 = f();
                            if (f2 == null) {
                                return;
                            }
                            com.bytedance.sdk.component.f.d.c.b("TNCManager", "onError, url matched: " + protocol + "://" + host + "#" + a2 + "# " + this.f3923k + "#" + this.f3924l.size() + "#" + this.f3925m.size() + " " + this.f3926n + "#" + this.f3927o.size() + "#" + this.f3928p.size());
                            this.f3923k = this.f3923k + 1;
                            this.f3924l.put(path, 0);
                            this.f3925m.put(a2, 0);
                            if (this.f3923k >= f2.f3897e && this.f3924l.size() >= f2.f3898f && this.f3925m.size() >= f2.f3899g) {
                                com.bytedance.sdk.component.f.d.c.b("TNCManager", "onError, url doUpate: " + protocol + "://" + host + "#" + a2);
                                a(false, 0L);
                                j();
                            }
                            b(host);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0098 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(com.bytedance.sdk.component.b.a.o r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.f.c.e.a(com.bytedance.sdk.component.b.a.o, java.lang.String):void");
    }

    private void a(boolean z, long j2) {
        if (this.f3913a.hasMessages(10000)) {
            return;
        }
        Message obtainMessage = this.f3913a.obtainMessage();
        obtainMessage.what = 10000;
        obtainMessage.arg1 = z ? 1 : 0;
        if (j2 > 0) {
            this.f3913a.sendMessageDelayed(obtainMessage, j2);
        } else {
            this.f3913a.sendMessage(obtainMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        if (f() == null) {
            return;
        }
        com.bytedance.sdk.component.f.d.c.b("TNCManager", "doUpdateRemote, " + z);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!z && this.f3914b + (r0.f3903k * 1000) > elapsedRealtime) {
            com.bytedance.sdk.component.f.d.c.b("TNCManager", "doUpdateRemote, time limit");
        } else {
            this.f3914b = elapsedRealtime;
            g.a().a(this.f3931s, this.f3919g).c();
        }
    }

    private void j() {
        com.bytedance.sdk.component.f.d.c.b("TNCManager", "resetTNCControlState");
        this.f3923k = 0;
        this.f3924l.clear();
        this.f3925m.clear();
        this.f3926n = 0;
        this.f3927o.clear();
        this.f3928p.clear();
    }

    private boolean b(int i2) {
        if (i2 < 100 || i2 >= 1000) {
            return true;
        }
        c f2 = f();
        if (f2 == null || TextUtils.isEmpty(f2.f3905m)) {
            return false;
        }
        String str = f2.f3905m;
        StringBuilder sb = new StringBuilder("");
        sb.append(i2);
        return str.contains(sb.toString());
    }
}
