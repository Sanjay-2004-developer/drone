package com.apm.insight.p008b;

import android.content.Context;
import android.os.SystemClock;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkRequest;
import com.apm.insight.C0749b;
import com.apm.insight.C0761c;
import com.apm.insight.C0790i;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.Npth;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.p020l.C0812a;
import com.apm.insight.p020l.C0813b;
import com.apm.insight.p020l.C0817f;
import com.apm.insight.p020l.C0820i;
import com.apm.insight.p020l.C0823l;
import com.apm.insight.p020l.C0826o;
import com.apm.insight.runtime.C0845a;
import com.apm.insight.runtime.C0871o;
import com.apm.insight.runtime.C0874r;
import com.apm.insight.runtime.p021a.C0847b;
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

/* renamed from: com.apm.insight.b.b */
/* loaded from: classes.dex */
public class C0751b {

    /* renamed from: a */
    static volatile boolean f964a = true;

    /* renamed from: f */
    private static volatile boolean f965f;

    /* renamed from: c */
    private C0752c f972c;

    /* renamed from: d */
    private final Context f973d;

    /* renamed from: e */
    private volatile boolean f974e;

    /* renamed from: j */
    private JSONObject f978j;

    /* renamed from: k */
    private JSONObject f979k;

    /* renamed from: p */
    private JSONArray f984p;

    /* renamed from: q */
    private JSONObject f985q;

    /* renamed from: t */
    private JSONArray f988t;

    /* renamed from: u */
    private JSONArray f989u;

    /* renamed from: v */
    private JSONObject f990v;

    /* renamed from: w */
    private boolean f991w;

    /* renamed from: y */
    private volatile boolean f993y;

    /* renamed from: g */
    private long f975g = -1;

    /* renamed from: h */
    private File f976h = null;

    /* renamed from: i */
    private boolean f977i = true;

    /* renamed from: l */
    private String f980l = "unknown";

    /* renamed from: m */
    private String f981m = "unknown";

    /* renamed from: n */
    private String f982n = "unknown";

    /* renamed from: o */
    private String f983o = "npth_inner_default";

    /* renamed from: r */
    private int f986r = 0;

    /* renamed from: s */
    private long f987s = -1;

    /* renamed from: x */
    private final Object f992x = new Object();

    /* renamed from: z */
    private long f994z = -1;

    /* renamed from: A */
    private long f966A = 0;

    /* renamed from: B */
    private final Runnable f967B = new Runnable() { // from class: com.apm.insight.b.b.1
        @Override // java.lang.Runnable
        public void run() {
            try {
                C0751b.this.m1181a(200, 25);
            } catch (Throwable th) {
                C0761c.m1259a().m1267a("NPTH_CATCH", th);
            }
        }
    };

    /* renamed from: C */
    private int f968C = 0;

    /* renamed from: D */
    private List<Pattern> f969D = null;

    /* renamed from: b */
    Pattern f971b = null;

    /* renamed from: E */
    private File f970E = null;

    public C0751b(Context context) {
        this.f973d = context;
    }

    /* renamed from: a */
    private static String m1162a(float f2) {
        return f2 <= 0.0f ? "0%" : f2 <= 0.1f ? "0% - 10%" : f2 <= 0.3f ? "10% - 30%" : f2 <= 0.6f ? "30% - 60%" : f2 <= 0.9f ? "60% - 90%" : "90% - 100%";
    }

    /* renamed from: a */
    private static String m1163a(float f2, float f3) {
        return f3 > 0.0f ? m1162a(f2 / f3) : f2 > 0.0f ? "100%" : "0%";
    }

    /* renamed from: a */
    private JSONObject m1164a(String str, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray m1702a = C0823l.m1702a(256, 128, jSONArray);
        if (m1702a.length() != jSONArray.length()) {
            this.f986r++;
        }
        try {
            jSONObject.put("thread_name", str);
            jSONObject.put("thread_stack", m1702a);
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m1165a(java.lang.String r30, org.json.JSONObject r31) {
        /*
            Method dump skipped, instructions count: 1126
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.p008b.C0751b.m1165a(java.lang.String, org.json.JSONObject):void");
    }

    /* renamed from: a */
    private static void m1166a(HashMap<String, Float> hashMap, JSONObject jSONObject, String str) {
        String str2;
        String m1163a;
        String str3 = "npth_anr_" + str;
        if (hashMap.isEmpty()) {
            str2 = str3 + "_total";
            m1163a = "not found";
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
            jSONObject.put(str3 + "_total", m1171b(f7));
            jSONObject.put(str3 + "_kernel_user_ratio", m1163a(f3, f7));
            str2 = str3 + "_iowait_user_ratio";
            m1163a = m1163a(f4, f7);
        }
        jSONObject.put(str2, m1163a);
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m1167a(org.json.JSONArray r17) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.p008b.C0751b.m1167a(org.json.JSONArray):void");
    }

    /* renamed from: a */
    private boolean m1168a(long j2) {
        if (this.f993y) {
            this.f993y = false;
            m1172b(j2);
        }
        return false;
    }

    /* renamed from: a */
    private boolean m1170a(String str) {
        if (this.f969D == null) {
            JSONArray m1944c = C0845a.m1944c();
            if (m1944c != null) {
                this.f969D = new LinkedList();
                this.f983o = m1944c.optString(0);
                for (int i2 = 1; i2 < m1944c.length(); i2++) {
                    try {
                        this.f969D.add(Pattern.compile(m1944c.optString(i2)));
                    } catch (Throwable unused) {
                    }
                }
            }
            if (this.f969D == null) {
                LinkedList linkedList = new LinkedList();
                this.f969D = linkedList;
                linkedList.add(Pattern.compile("^main$"));
                this.f969D.add(Pattern.compile("^default_npth_thread$"));
                this.f969D.add(Pattern.compile("^RenderThread$"));
                this.f969D.add(Pattern.compile("^Jit thread pool worker thread.*$"));
            }
        }
        Iterator<Pattern> it = this.f969D.iterator();
        while (it.hasNext()) {
            if (it.next().matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    private static String m1171b(float f2) {
        return m1162a(f2 / 100.0f);
    }

    /* renamed from: b */
    private void m1172b(long j2) {
        if (this.f966A != this.f994z) {
            try {
                this.f987s = System.currentTimeMillis();
                this.f989u = C0756g.m1209b().m1234c();
                this.f988t = C0760k.m1257a(100, j2);
                this.f979k = C0756g.m1209b().m1231a(j2).m1239a();
                JSONObject jSONObject = new JSONObject();
                this.f990v = jSONObject;
                C0812a.m1625a(this.f973d, jSONObject);
                this.f991w = m1177g();
                this.f977i = !Npth.hasCrash();
            } catch (Throwable unused) {
            }
            try {
                this.f975g = this.f987s;
                String m1740b = C0826o.m1740b();
                File file = new File(new File(C0826o.m1751f(this.f973d), m1740b), "trace_" + C0812a.m1632c(this.f973d).replace(AbstractJsonLexerKt.COLON, '_') + ".txt");
                file.getParentFile().mkdirs();
                C0820i.m1672a(file, C0813b.m1637a().format(new Date(System.currentTimeMillis())) + "\n", false);
                C0874r.m2155a("anr_trace", m1740b);
                NativeImpl.m1868i(file.getAbsolutePath());
                try {
                    JSONArray m1683b = C0820i.m1683b(file.getAbsolutePath());
                    this.f984p = m1683b;
                    m1167a(m1683b);
                } catch (IOException unused2) {
                } catch (Throwable th) {
                    C0761c.m1259a().m1267a("NPTH_CATCH", th);
                }
                if (this.f978j == null) {
                    this.f978j = C0753d.m1198a(true);
                }
            } catch (Throwable th2) {
                C0761c.m1259a().m1267a("NPTH_CATCH", th2);
            }
            C0817f.m1655a();
        } else {
            try {
                this.f975g = this.f987s;
                String m1740b2 = C0826o.m1740b();
                File file2 = new File(new File(C0826o.m1751f(this.f973d), m1740b2), "trace" + C0812a.m1632c(this.f973d).replace(AbstractJsonLexerKt.COLON, '_') + ".txt");
                file2.getParentFile().mkdirs();
                C0820i.m1672a(file2, C0813b.m1637a().format(new Date(System.currentTimeMillis())) + "\n", false);
                C0874r.m2155a("anr_trace", m1740b2);
                NativeImpl.m1868i(file2.getAbsolutePath());
                try {
                    JSONArray m1683b2 = C0820i.m1683b(file2.getAbsolutePath());
                    this.f984p = m1683b2;
                    m1167a(m1683b2);
                } catch (IOException unused3) {
                } catch (Throwable th3) {
                    C0761c.m1259a().m1267a("NPTH_CATCH", th3);
                }
                if (this.f978j == null) {
                    this.f978j = C0753d.m1198a(true);
                }
            } catch (Throwable th4) {
                C0761c.m1259a().m1267a("NPTH_CATCH", th4);
            }
        }
        long j3 = this.f994z;
        this.f966A = j3;
        this.f994z = -1L;
        if (j3 == -1) {
            this.f966A = (-1) - 1;
        }
    }

    /* renamed from: b */
    private static void m1173b(String str, JSONArray jSONArray) {
        for (ICrashCallback iCrashCallback : C0871o.m2097a().m2044e()) {
            try {
                if (iCrashCallback instanceof C0749b) {
                    ((C0749b) iCrashCallback).m1158a(CrashType.ANR, str, (Thread) null, jSONArray);
                } else {
                    iCrashCallback.onCrash(CrashType.ANR, str, null);
                }
            } catch (Throwable th) {
                C0761c.m1259a().m1267a("NPTH_CATCH", th);
            }
        }
    }

    /* renamed from: b */
    private int[] m1174b(JSONArray jSONArray) {
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            String optString = jSONArray.optString(i2);
            int indexOf = (optString == null || optString.isEmpty()) ? -1 : optString.indexOf("utm=");
            if (indexOf > 0) {
                if (this.f971b == null) {
                    this.f971b = Pattern.compile("[^0-9]+");
                }
                String[] split = this.f971b.split(optString.substring(indexOf));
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

    /* renamed from: c */
    private String m1175c(long j2) {
        long m1489j = j2 - C0790i.m1489j();
        return m1489j < WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS ? "0 - 30s" : m1489j < ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS ? "30s - 1min" : m1489j < 120000 ? "1min - 2min" : m1489j < PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS ? "2min - 5min" : m1489j < TTAdConstant.AD_MAX_EVENT_TIME ? "5min - 10min" : m1489j < 1800000 ? "10min - 30min" : m1489j < 3600000 ? "30min - 1h" : "1h - ";
    }

    /* renamed from: c */
    private JSONObject m1176c(JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray m1702a = C0823l.m1702a(256, 128, jSONArray);
        if (m1702a.length() != jSONArray.length()) {
            this.f986r++;
        }
        try {
            jSONObject.put("thread_number", 1);
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < m1702a.length(); i2++) {
                sb.append(m1702a.getString(i2));
                sb.append('\n');
            }
            jSONObject.put("mainStackFromTrace", sb.toString());
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: g */
    private boolean m1177g() {
        boolean z = !C0812a.m1629a(this.f973d);
        if (!z || C0847b.m1979d().m2005e() > 2000) {
            return z;
        }
        return false;
    }

    /* renamed from: h */
    private File m1178h() {
        if (this.f970E == null) {
            this.f970E = new File(this.f973d.getFilesDir(), "has_anr_signal_" + C0812a.m1632c(this.f973d).replaceAll(":", "_"));
        }
        return this.f970E;
    }

    /* renamed from: i */
    private boolean m1179i() {
        return C0845a.m1951i();
    }

    /* renamed from: a */
    public void m1180a() {
        if (this.f974e) {
            return;
        }
        this.f972c = new C0752c(this);
        this.f975g = C0790i.m1489j();
        this.f974e = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03e9 A[Catch: all -> 0x048d, TRY_ENTER, TryCatch #8 {all -> 0x048d, blocks: (B:45:0x0183, B:48:0x0200, B:50:0x0205, B:53:0x020e, B:55:0x0212, B:57:0x0218, B:58:0x0220, B:78:0x03e9, B:79:0x0412, B:81:0x0416, B:82:0x041c, B:93:0x0471, B:114:0x021e), top: B:44:0x0183 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0412 A[Catch: all -> 0x048d, TryCatch #8 {all -> 0x048d, blocks: (B:45:0x0183, B:48:0x0200, B:50:0x0205, B:53:0x020e, B:55:0x0212, B:57:0x0218, B:58:0x0220, B:78:0x03e9, B:79:0x0412, B:81:0x0416, B:82:0x041c, B:93:0x0471, B:114:0x021e), top: B:44:0x0183 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean m1181a(int r26, int r27) {
        /*
            Method dump skipped, instructions count: 1179
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.p008b.C0751b.m1181a(int, int):boolean");
    }

    /* renamed from: b */
    public void m1182b() {
        if (this.f974e) {
            this.f974e = false;
            C0752c c0752c = this.f972c;
            if (c0752c != null) {
                c0752c.m1195b();
            }
            this.f972c = null;
        }
    }

    /* renamed from: c */
    public void m1183c() {
        C0752c c0752c = this.f972c;
        if (c0752c != null) {
            c0752c.m1194a();
        }
    }

    /* renamed from: d */
    public void m1184d() {
        if (f965f) {
            return;
        }
        synchronized (this.f992x) {
            if (f965f) {
                return;
            }
            this.f967B.run();
        }
    }

    /* renamed from: e */
    public void m1185e() {
        if (NativeImpl.m1864g()) {
            try {
                C0820i.m1672a(m1178h(), String.valueOf(this.f968C + 1), false);
            } catch (Throwable th) {
                C0761c.m1259a().m1267a("NPTH_CATCH", th);
            }
        }
        this.f994z = SystemClock.uptimeMillis();
        this.f993y = true;
    }

    /* renamed from: f */
    public void m1186f() {
        File m1178h = m1178h();
        try {
            int intValue = Integer.decode(C0820i.m1688c(m1178h.getAbsolutePath())).intValue();
            this.f968C = intValue;
            if (intValue >= 2) {
                NativeImpl.m1846a(false);
            } else {
                NativeImpl.m1846a(true);
            }
        } catch (IOException unused) {
            NativeImpl.m1846a(true);
        } catch (Throwable unused2) {
            C0820i.m1680a(m1178h);
        }
    }
}
