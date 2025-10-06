package com.apm.insight.b;

import android.content.Context;
import android.os.SystemClock;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkRequest;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.Npth;
import com.apm.insight.l.l;
import com.apm.insight.l.o;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.r;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    static volatile boolean f815a = true;

    /* renamed from: f, reason: collision with root package name */
    private static volatile boolean f816f;

    /* renamed from: c, reason: collision with root package name */
    private c f818c;

    /* renamed from: d, reason: collision with root package name */
    private final Context f819d;

    /* renamed from: e, reason: collision with root package name */
    private volatile boolean f820e;

    /* renamed from: j, reason: collision with root package name */
    private JSONObject f824j;

    /* renamed from: k, reason: collision with root package name */
    private JSONObject f825k;

    /* renamed from: p, reason: collision with root package name */
    private JSONArray f830p;

    /* renamed from: q, reason: collision with root package name */
    private JSONObject f831q;
    private JSONArray t;
    private JSONArray u;
    private JSONObject v;
    private boolean w;
    private volatile boolean y;

    /* renamed from: g, reason: collision with root package name */
    private long f821g = -1;

    /* renamed from: h, reason: collision with root package name */
    private File f822h = null;

    /* renamed from: i, reason: collision with root package name */
    private boolean f823i = true;

    /* renamed from: l, reason: collision with root package name */
    private String f826l = "unknown";

    /* renamed from: m, reason: collision with root package name */
    private String f827m = "unknown";

    /* renamed from: n, reason: collision with root package name */
    private String f828n = "unknown";

    /* renamed from: o, reason: collision with root package name */
    private String f829o = "npth_inner_default";

    /* renamed from: r, reason: collision with root package name */
    private int f832r = 0;

    /* renamed from: s, reason: collision with root package name */
    private long f833s = -1;
    private final Object x = new Object();
    private long z = -1;
    private long A = 0;
    private final Runnable B = new Runnable() { // from class: com.apm.insight.b.b.1
        @Override // java.lang.Runnable
        public void run() {
            try {
                b.this.a(200, 25);
            } catch (Throwable th) {
                com.apm.insight.c.a().a("NPTH_CATCH", th);
            }
        }
    };
    private int C = 0;
    private List<Pattern> D = null;

    /* renamed from: b, reason: collision with root package name */
    Pattern f817b = null;
    private File E = null;

    public b(Context context) {
        this.f819d = context;
    }

    private static String a(float f2) {
        return f2 <= 0.0f ? "0%" : f2 <= 0.1f ? "0% - 10%" : f2 <= 0.3f ? "10% - 30%" : f2 <= 0.6f ? "30% - 60%" : f2 <= 0.9f ? "60% - 90%" : "90% - 100%";
    }

    private static String a(float f2, float f3) {
        return f3 > 0.0f ? a(f2 / f3) : f2 > 0.0f ? "100%" : "0%";
    }

    private JSONObject a(String str, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray a2 = l.a(256, 128, jSONArray);
        if (a2.length() != jSONArray.length()) {
            this.f832r++;
        }
        try {
            jSONObject.put("thread_name", str);
            jSONObject.put("thread_stack", a2);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0207, code lost:
    
        if (r8 != 5) goto L138;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02c6 A[LOOP:2: B:90:0x01f1->B:120:0x02c6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0394 A[EDGE_INSN: B:121:0x0394->B:122:0x0394 BREAK  A[LOOP:2: B:90:0x01f1->B:120:0x02c6], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x03e9 A[EDGE_INSN: B:20:0x03e9->B:21:0x03e9 BREAK  A[LOOP:0: B:2:0x0038->B:8:0x03d2], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x03d2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(java.lang.String r30, org.json.JSONObject r31) {
        /*
            Method dump skipped, instructions count: 1126
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.b.b.a(java.lang.String, org.json.JSONObject):void");
    }

    private static void a(HashMap<String, Float> hashMap, JSONObject jSONObject, String str) {
        String str2;
        String a2;
        String str3 = "npth_anr_" + str;
        if (hashMap.isEmpty()) {
            str2 = str3 + "_total";
            a2 = "not found";
        } else {
            float f2 = 0.0f;
            float f3 = 0.0f;
            float f4 = 0.0f;
            float f5 = 0.0f;
            float f6 = 0.0f;
            for (Map.Entry<String, Float> entry : hashMap.entrySet()) {
                String key = entry.getKey();
                if (key.endsWith("user")) {
                    f2 += entry.getValue().floatValue();
                } else if (key.endsWith("kernel")) {
                    f3 += entry.getValue().floatValue();
                } else if (key.endsWith("iowait")) {
                    f4 += entry.getValue().floatValue();
                } else if (key.endsWith("irq")) {
                    f5 += entry.getValue().floatValue();
                } else if (key.endsWith("softirq")) {
                    f6 += entry.getValue().floatValue();
                }
            }
            float f7 = f2 + f3 + f4 + f5 + f6;
            jSONObject.put(str3 + "_total", b(f7));
            jSONObject.put(str3 + "_kernel_user_ratio", a(f3, f7));
            str2 = str3 + "_iowait_user_ratio";
            a2 = a(f4, f7);
        }
        jSONObject.put(str2, a2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0190, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x017c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(org.json.JSONArray r17) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.b.b.a(org.json.JSONArray):void");
    }

    private boolean a(long j2) {
        if (this.y) {
            this.y = false;
            b(j2);
        }
        return false;
    }

    private boolean a(String str) {
        if (this.D == null) {
            JSONArray c2 = com.apm.insight.runtime.a.c();
            if (c2 != null) {
                this.D = new LinkedList();
                this.f829o = c2.optString(0);
                for (int i2 = 1; i2 < c2.length(); i2++) {
                    try {
                        this.D.add(Pattern.compile(c2.optString(i2)));
                    } catch (Throwable unused) {
                    }
                }
            }
            if (this.D == null) {
                LinkedList linkedList = new LinkedList();
                this.D = linkedList;
                linkedList.add(Pattern.compile("^main$"));
                this.D.add(Pattern.compile("^default_npth_thread$"));
                this.D.add(Pattern.compile("^RenderThread$"));
                this.D.add(Pattern.compile("^Jit thread pool worker thread.*$"));
            }
        }
        Iterator<Pattern> it = this.D.iterator();
        while (it.hasNext()) {
            if (it.next().matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }

    private static String b(float f2) {
        return a(f2 / 100.0f);
    }

    private void b(long j2) {
        if (this.A != this.z) {
            try {
                this.f833s = System.currentTimeMillis();
                this.u = g.b().c();
                this.t = k.a(100, j2);
                this.f825k = g.b().a(j2).a();
                JSONObject jSONObject = new JSONObject();
                this.v = jSONObject;
                com.apm.insight.l.a.a(this.f819d, jSONObject);
                this.w = g();
                this.f823i = !Npth.hasCrash();
            } catch (Throwable unused) {
            }
            try {
                this.f821g = this.f833s;
                String b2 = o.b();
                File file = new File(new File(o.f(this.f819d), b2), "trace_" + com.apm.insight.l.a.c(this.f819d).replace(AbstractJsonLexerKt.COLON, '_') + ".txt");
                file.getParentFile().mkdirs();
                com.apm.insight.l.i.a(file, com.apm.insight.l.b.a().format(new Date(System.currentTimeMillis())) + "\n", false);
                r.a("anr_trace", b2);
                NativeImpl.i(file.getAbsolutePath());
                try {
                    JSONArray b3 = com.apm.insight.l.i.b(file.getAbsolutePath());
                    this.f830p = b3;
                    a(b3);
                } catch (IOException unused2) {
                } catch (Throwable th) {
                    com.apm.insight.c.a().a("NPTH_CATCH", th);
                }
                if (this.f824j == null) {
                    this.f824j = d.a(true);
                }
            } catch (Throwable th2) {
                com.apm.insight.c.a().a("NPTH_CATCH", th2);
            }
            com.apm.insight.l.f.a();
        } else {
            try {
                this.f821g = this.f833s;
                String b4 = o.b();
                File file2 = new File(new File(o.f(this.f819d), b4), "trace" + com.apm.insight.l.a.c(this.f819d).replace(AbstractJsonLexerKt.COLON, '_') + ".txt");
                file2.getParentFile().mkdirs();
                com.apm.insight.l.i.a(file2, com.apm.insight.l.b.a().format(new Date(System.currentTimeMillis())) + "\n", false);
                r.a("anr_trace", b4);
                NativeImpl.i(file2.getAbsolutePath());
                try {
                    JSONArray b5 = com.apm.insight.l.i.b(file2.getAbsolutePath());
                    this.f830p = b5;
                    a(b5);
                } catch (IOException unused3) {
                } catch (Throwable th3) {
                    com.apm.insight.c.a().a("NPTH_CATCH", th3);
                }
                if (this.f824j == null) {
                    this.f824j = d.a(true);
                }
            } catch (Throwable th4) {
                com.apm.insight.c.a().a("NPTH_CATCH", th4);
            }
        }
        long j3 = this.z;
        this.A = j3;
        this.z = -1L;
        if (j3 == -1) {
            this.A = (-1) - 1;
        }
    }

    private static void b(String str, JSONArray jSONArray) {
        for (ICrashCallback iCrashCallback : com.apm.insight.runtime.o.a().e()) {
            try {
                if (iCrashCallback instanceof com.apm.insight.b) {
                    ((com.apm.insight.b) iCrashCallback).a(CrashType.ANR, str, (Thread) null, jSONArray);
                } else {
                    iCrashCallback.onCrash(CrashType.ANR, str, null);
                }
            } catch (Throwable th) {
                com.apm.insight.c.a().a("NPTH_CATCH", th);
            }
        }
    }

    private int[] b(JSONArray jSONArray) {
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            String optString = jSONArray.optString(i2);
            int indexOf = (optString == null || optString.isEmpty()) ? -1 : optString.indexOf("utm=");
            if (indexOf > 0) {
                if (this.f817b == null) {
                    this.f817b = Pattern.compile("[^0-9]+");
                }
                String[] split = this.f817b.split(optString.substring(indexOf));
                if (split == null || split.length < 2) {
                    return null;
                }
                int intValue = Integer.decode(split[1]).intValue();
                int intValue2 = Integer.decode(split[2]).intValue();
                return new int[]{intValue, intValue2, intValue + intValue2};
            }
        }
        return null;
    }

    private String c(long j2) {
        long j3 = j2 - com.apm.insight.i.j();
        return j3 < WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS ? "0 - 30s" : j3 < ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS ? "30s - 1min" : j3 < 120000 ? "1min - 2min" : j3 < PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS ? "2min - 5min" : j3 < TTAdConstant.AD_MAX_EVENT_TIME ? "5min - 10min" : j3 < 1800000 ? "10min - 30min" : j3 < 3600000 ? "30min - 1h" : "1h - ";
    }

    private JSONObject c(JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray a2 = l.a(256, 128, jSONArray);
        if (a2.length() != jSONArray.length()) {
            this.f832r++;
        }
        try {
            jSONObject.put("thread_number", 1);
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < a2.length(); i2++) {
                sb.append(a2.getString(i2));
                sb.append('\n');
            }
            jSONObject.put("mainStackFromTrace", sb.toString());
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private boolean g() {
        boolean z = !com.apm.insight.l.a.a(this.f819d);
        if (!z || com.apm.insight.runtime.a.b.d().e() > 2000) {
            return z;
        }
        return false;
    }

    private File h() {
        if (this.E == null) {
            this.E = new File(this.f819d.getFilesDir(), "has_anr_signal_" + com.apm.insight.l.a.c(this.f819d).replaceAll(":", "_"));
        }
        return this.E;
    }

    private boolean i() {
        return com.apm.insight.runtime.a.i();
    }

    public void a() {
        if (this.f820e) {
            return;
        }
        this.f818c = new c(this);
        this.f821g = com.apm.insight.i.j();
        this.f820e = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03e9 A[Catch: all -> 0x048d, TRY_ENTER, TryCatch #8 {all -> 0x048d, blocks: (B:45:0x0183, B:48:0x0200, B:50:0x0205, B:53:0x020e, B:55:0x0212, B:57:0x0218, B:58:0x0220, B:78:0x03e9, B:79:0x0412, B:81:0x0416, B:82:0x041c, B:93:0x0471, B:114:0x021e), top: B:44:0x0183 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0412 A[Catch: all -> 0x048d, TryCatch #8 {all -> 0x048d, blocks: (B:45:0x0183, B:48:0x0200, B:50:0x0205, B:53:0x020e, B:55:0x0212, B:57:0x0218, B:58:0x0220, B:78:0x03e9, B:79:0x0412, B:81:0x0416, B:82:0x041c, B:93:0x0471, B:114:0x021e), top: B:44:0x0183 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean a(int r26, int r27) {
        /*
            Method dump skipped, instructions count: 1179
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.b.b.a(int, int):boolean");
    }

    public void b() {
        if (this.f820e) {
            this.f820e = false;
            c cVar = this.f818c;
            if (cVar != null) {
                cVar.b();
            }
            this.f818c = null;
        }
    }

    public void c() {
        c cVar = this.f818c;
        if (cVar != null) {
            cVar.a();
        }
    }

    public void d() {
        if (f816f) {
            return;
        }
        synchronized (this.x) {
            if (f816f) {
                return;
            }
            this.B.run();
        }
    }

    public void e() {
        if (NativeImpl.g()) {
            try {
                com.apm.insight.l.i.a(h(), String.valueOf(this.C + 1), false);
            } catch (Throwable th) {
                com.apm.insight.c.a().a("NPTH_CATCH", th);
            }
        }
        this.z = SystemClock.uptimeMillis();
        this.y = true;
    }

    public void f() {
        File h2 = h();
        try {
            int intValue = Integer.decode(com.apm.insight.l.i.c(h2.getAbsolutePath())).intValue();
            this.C = intValue;
            if (intValue >= 2) {
                NativeImpl.a(false);
            } else {
                NativeImpl.a(true);
            }
        } catch (IOException unused) {
            NativeImpl.a(true);
        } catch (Throwable unused2) {
            com.apm.insight.l.i.a(h2);
        }
    }
}
