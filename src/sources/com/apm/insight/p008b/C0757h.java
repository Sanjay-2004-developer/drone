package com.apm.insight.p008b;

import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.apm.insight.runtime.C0863g;
import com.apm.insight.runtime.C0877u;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.apm.insight.b.h */
/* loaded from: classes.dex */
public class C0757h {

    /* renamed from: b */
    public static boolean f1019b = false;

    /* renamed from: t */
    private static int f1020t = 2;

    /* renamed from: a */
    c f1021a;

    /* renamed from: c */
    private int f1022c;

    /* renamed from: d */
    private volatile int f1023d;

    /* renamed from: e */
    private int f1024e;

    /* renamed from: f */
    private int f1025f;

    /* renamed from: g */
    private f f1026g;

    /* renamed from: h */
    private b f1027h;

    /* renamed from: i */
    private long f1028i;

    /* renamed from: j */
    private long f1029j;

    /* renamed from: k */
    private int f1030k;

    /* renamed from: l */
    private long f1031l;

    /* renamed from: m */
    private String f1032m;

    /* renamed from: n */
    private String f1033n;

    /* renamed from: o */
    private AbstractC0754e f1034o;

    /* renamed from: p */
    private volatile boolean f1035p;

    /* renamed from: q */
    private boolean f1036q;

    /* renamed from: r */
    private final C0877u f1037r;

    /* renamed from: s */
    private volatile boolean f1038s;

    /* renamed from: u */
    private Runnable f1039u;

    /* renamed from: com.apm.insight.b.h$a */
    private static class a {

        /* renamed from: a */
        long f1048a;

        /* renamed from: b */
        long f1049b;

        /* renamed from: c */
        long f1050c;

        /* renamed from: d */
        boolean f1051d;

        /* renamed from: e */
        int f1052e;

        /* renamed from: f */
        StackTraceElement[] f1053f;

        private a() {
        }

        /* renamed from: a */
        void m1235a() {
            this.f1048a = -1L;
            this.f1049b = -1L;
            this.f1050c = -1L;
            this.f1052e = -1;
            this.f1053f = null;
        }
    }

    /* renamed from: com.apm.insight.b.h$b */
    private static class b {

        /* renamed from: a */
        final int f1054a;

        /* renamed from: b */
        a f1055b;

        /* renamed from: c */
        final List<a> f1056c;

        /* renamed from: d */
        private int f1057d = 0;

        public b(int i2) {
            this.f1054a = i2;
            this.f1056c = new ArrayList(i2);
        }

        /* renamed from: a */
        a m1236a() {
            a aVar = this.f1055b;
            if (aVar == null) {
                return new a();
            }
            this.f1055b = null;
            return aVar;
        }

        /* renamed from: a */
        void m1237a(a aVar) {
            int i2;
            int size = this.f1056c.size();
            int i3 = this.f1054a;
            if (size < i3) {
                this.f1056c.add(aVar);
                i2 = this.f1056c.size();
            } else {
                int i4 = this.f1057d % i3;
                this.f1057d = i4;
                a aVar2 = this.f1056c.set(i4, aVar);
                aVar2.m1235a();
                this.f1055b = aVar2;
                i2 = this.f1057d + 1;
            }
            this.f1057d = i2;
        }
    }

    /* renamed from: com.apm.insight.b.h$c */
    public interface c {
    }

    /* renamed from: com.apm.insight.b.h$d */
    public static class d {

        /* renamed from: a */
        long f1058a;

        /* renamed from: b */
        long f1059b;

        /* renamed from: c */
        long f1060c;

        /* renamed from: d */
        long f1061d;

        /* renamed from: e */
        long f1062e;
    }

    /* renamed from: com.apm.insight.b.h$e */
    public static class e {

        /* renamed from: a */
        public long f1063a;

        /* renamed from: b */
        long f1064b;

        /* renamed from: c */
        long f1065c;

        /* renamed from: d */
        int f1066d;

        /* renamed from: e */
        int f1067e;

        /* renamed from: f */
        long f1068f;

        /* renamed from: g */
        long f1069g;

        /* renamed from: h */
        String f1070h;

        /* renamed from: i */
        public String f1071i;

        /* renamed from: j */
        String f1072j;

        /* renamed from: k */
        d f1073k;

        /* renamed from: a */
        private void m1238a(JSONObject jSONObject) {
            jSONObject.put("block_uuid", this.f1072j);
            jSONObject.put("sblock_uuid", this.f1072j);
            jSONObject.put("belong_frame", this.f1073k != null);
            d dVar = this.f1073k;
            if (dVar != null) {
                jSONObject.put("vsyncDelayTime", this.f1065c - (dVar.f1058a / 1000000));
                jSONObject.put("doFrameTime", (this.f1073k.f1059b / 1000000) - this.f1065c);
                jSONObject.put("inputHandlingTime", (this.f1073k.f1060c / 1000000) - (this.f1073k.f1059b / 1000000));
                jSONObject.put("animationsTime", (this.f1073k.f1061d / 1000000) - (this.f1073k.f1060c / 1000000));
                jSONObject.put("performTraversalsTime", (this.f1073k.f1062e / 1000000) - (this.f1073k.f1061d / 1000000));
                jSONObject.put("drawTime", this.f1064b - (this.f1073k.f1062e / 1000000));
            }
        }

        /* renamed from: a */
        public JSONObject m1239a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, C0757h.m1216a(this.f1070h));
                jSONObject.put("cpuDuration", this.f1069g);
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, this.f1068f);
                jSONObject.put("type", this.f1066d);
                jSONObject.put("count", this.f1067e);
                jSONObject.put("messageCount", this.f1067e);
                jSONObject.put("lastDuration", this.f1064b - this.f1065c);
                jSONObject.put("start", this.f1063a);
                jSONObject.put(TtmlNode.END, this.f1064b);
                m1238a(jSONObject);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            return jSONObject;
        }

        /* renamed from: b */
        void m1240b() {
            this.f1066d = -1;
            this.f1067e = -1;
            this.f1068f = -1L;
            this.f1070h = null;
            this.f1072j = null;
            this.f1073k = null;
            this.f1071i = null;
        }
    }

    /* renamed from: com.apm.insight.b.h$f */
    private static class f {

        /* renamed from: a */
        int f1074a;

        /* renamed from: b */
        int f1075b;

        /* renamed from: c */
        e f1076c;

        /* renamed from: d */
        List<e> f1077d = new ArrayList();

        f(int i2) {
            this.f1074a = i2;
        }

        /* renamed from: a */
        e m1241a(int i2) {
            e eVar = this.f1076c;
            if (eVar == null) {
                e eVar2 = new e();
                eVar2.f1066d = i2;
                return eVar2;
            }
            eVar.f1066d = i2;
            e eVar3 = this.f1076c;
            this.f1076c = null;
            return eVar3;
        }

        /* renamed from: a */
        List<e> m1242a() {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            if (this.f1077d.size() == this.f1074a) {
                for (int i3 = this.f1075b; i3 < this.f1077d.size(); i3++) {
                    arrayList.add(this.f1077d.get(i3));
                }
                while (i2 < this.f1075b - 1) {
                    arrayList.add(this.f1077d.get(i2));
                    i2++;
                }
            } else {
                while (i2 < this.f1077d.size()) {
                    arrayList.add(this.f1077d.get(i2));
                    i2++;
                }
            }
            return arrayList;
        }

        /* renamed from: a */
        void m1243a(e eVar) {
            int i2;
            int size = this.f1077d.size();
            int i3 = this.f1074a;
            if (size < i3) {
                this.f1077d.add(eVar);
                i2 = this.f1077d.size();
            } else {
                int i4 = this.f1075b % i3;
                this.f1075b = i4;
                e eVar2 = this.f1077d.set(i4, eVar);
                eVar2.m1240b();
                this.f1076c = eVar2;
                i2 = this.f1075b + 1;
            }
            this.f1075b = i2;
        }
    }

    public C0757h(int i2) {
        this(i2, false);
    }

    public C0757h(int i2, boolean z) {
        this.f1022c = 0;
        this.f1023d = 0;
        this.f1024e = 100;
        this.f1025f = 200;
        this.f1028i = -1L;
        this.f1029j = -1L;
        this.f1030k = -1;
        this.f1031l = -1L;
        this.f1035p = false;
        this.f1036q = false;
        this.f1038s = false;
        this.f1039u = new Runnable() { // from class: com.apm.insight.b.h.2

            /* renamed from: c */
            private long f1043c;

            /* renamed from: b */
            private long f1042b = 0;

            /* renamed from: d */
            private int f1044d = -1;

            /* renamed from: e */
            private int f1045e = 0;

            /* renamed from: f */
            private int f1046f = 0;

            @Override // java.lang.Runnable
            public void run() {
                long uptimeMillis = SystemClock.uptimeMillis();
                a m1236a = C0757h.this.f1027h.m1236a();
                if (this.f1044d == C0757h.this.f1023d) {
                    this.f1045e++;
                } else {
                    this.f1045e = 0;
                    this.f1046f = 0;
                    this.f1043c = uptimeMillis;
                }
                this.f1044d = C0757h.this.f1023d;
                int i3 = this.f1045e;
                if (i3 > 0 && i3 - this.f1046f >= C0757h.f1020t && this.f1042b != 0 && uptimeMillis - this.f1043c > 700 && C0757h.this.f1038s) {
                    m1236a.f1053f = Looper.getMainLooper().getThread().getStackTrace();
                    this.f1046f = this.f1045e;
                }
                m1236a.f1051d = C0757h.this.f1038s;
                m1236a.f1050c = (uptimeMillis - this.f1042b) - 300;
                m1236a.f1048a = uptimeMillis;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                this.f1042b = uptimeMillis2;
                m1236a.f1049b = uptimeMillis2 - uptimeMillis;
                m1236a.f1052e = C0757h.this.f1023d;
                C0757h.this.f1037r.m2197a(C0757h.this.f1039u, 300L);
                C0757h.this.f1027h.m1237a(m1236a);
            }
        };
        this.f1021a = new c() { // from class: com.apm.insight.b.h.1
        };
        if (!z && !f1019b) {
            this.f1037r = null;
            return;
        }
        C0877u c0877u = new C0877u("looper_monitor");
        this.f1037r = c0877u;
        c0877u.m2198b();
        this.f1027h = new b(IjkMediaCodecInfo.RANK_SECURE);
        c0877u.m2197a(this.f1039u, 300L);
    }

    /* renamed from: a */
    private static long m1213a(int i2) {
        if (i2 < 0) {
            return 0L;
        }
        try {
            return C0863g.m2068a(i2);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* renamed from: a */
    public static String m1216a(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return "unknown message";
        }
        try {
            String[] split = str.split(":");
            String str3 = split.length == 2 ? split[1] : "";
            if (str.contains("{") && str.contains("}")) {
                str2 = str.split("\\{")[0];
                try {
                    str = str2 + str.split("\\}")[1];
                } catch (Throwable unused) {
                    return str2;
                }
            } else {
                str2 = str;
            }
            if (str.contains("@")) {
                String[] split2 = str.split("@");
                if (split2.length > 1) {
                    str = split2[0];
                }
            }
            if (str.contains("(") && str.contains(")") && !str.endsWith(" null")) {
                String[] split3 = str.split("\\(");
                if (split3.length > 1) {
                    str = split3[1];
                }
                str = str.replace(")", "");
            }
            if (str.startsWith(" ")) {
                str = str.replace(" ", "");
            }
            return str + str3;
        } catch (Throwable unused2) {
            return str;
        }
    }

    /* renamed from: a */
    private void m1217a(int i2, long j2, String str) {
        m1218a(i2, j2, str, true);
    }

    /* renamed from: a */
    private void m1218a(int i2, long j2, String str, boolean z) {
        this.f1036q = true;
        e m1241a = this.f1026g.m1241a(i2);
        m1241a.f1068f = j2 - this.f1028i;
        if (z) {
            long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            m1241a.f1069g = currentThreadTimeMillis - this.f1031l;
            this.f1031l = currentThreadTimeMillis;
        } else {
            m1241a.f1069g = -1L;
        }
        m1241a.f1067e = this.f1022c;
        m1241a.f1070h = str;
        m1241a.f1071i = this.f1032m;
        m1241a.f1063a = this.f1028i;
        m1241a.f1064b = j2;
        m1241a.f1065c = this.f1029j;
        this.f1026g.m1243a(m1241a);
        this.f1022c = 0;
        this.f1028i = j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m1220a(boolean z, long j2) {
        C0757h c0757h;
        int i2;
        String str;
        boolean z2;
        int i3 = this.f1023d + 1;
        this.f1023d = i3;
        this.f1023d = i3 & 65535;
        this.f1036q = false;
        if (this.f1028i < 0) {
            this.f1028i = j2;
        }
        if (this.f1029j < 0) {
            this.f1029j = j2;
        }
        if (this.f1030k < 0) {
            this.f1030k = Process.myTid();
            this.f1031l = SystemClock.currentThreadTimeMillis();
        }
        long j3 = j2 - this.f1028i;
        int i4 = this.f1025f;
        if (j3 > i4) {
            long j4 = this.f1029j;
            if (j2 - j4 > i4) {
                if (z) {
                    if (this.f1022c == 0) {
                        m1217a(1, j2, "no message running");
                    } else {
                        m1217a(9, j4, this.f1032m);
                        i2 = 1;
                        str = "no message running";
                        z2 = false;
                    }
                } else if (this.f1022c == 0) {
                    i2 = 8;
                    str = this.f1033n;
                    z2 = true;
                } else {
                    c0757h = this;
                    c0757h.m1218a(9, j4, this.f1032m, false);
                    i2 = 8;
                    str = this.f1033n;
                    z2 = true;
                    c0757h.m1218a(i2, j2, str, z2);
                }
                c0757h = this;
                c0757h.m1218a(i2, j2, str, z2);
            } else {
                m1217a(9, j2, this.f1033n);
            }
        }
        this.f1029j = j2;
    }

    /* renamed from: e */
    private void m1228e() {
        this.f1024e = 100;
        this.f1025f = IjkMediaCodecInfo.RANK_SECURE;
    }

    /* renamed from: f */
    static /* synthetic */ int m1229f(C0757h c0757h) {
        int i2 = c0757h.f1022c;
        c0757h.f1022c = i2 + 1;
        return i2;
    }

    /* renamed from: a */
    public e m1231a(long j2) {
        e eVar = new e();
        eVar.f1070h = this.f1033n;
        eVar.f1071i = this.f1032m;
        eVar.f1068f = j2 - this.f1029j;
        eVar.f1069g = m1213a(this.f1030k) - this.f1031l;
        eVar.f1067e = this.f1022c;
        return eVar;
    }

    /* renamed from: a */
    public void m1232a() {
        if (this.f1035p) {
            return;
        }
        this.f1035p = true;
        m1228e();
        this.f1026g = new f(this.f1024e);
        this.f1034o = new AbstractC0754e() { // from class: com.apm.insight.b.h.3
            @Override // com.apm.insight.p008b.AbstractC0754e
            /* renamed from: a */
            public void mo1202a(String str) {
                C0757h.this.f1038s = true;
                C0757h.this.f1033n = str;
                super.mo1202a(str);
                C0757h.this.m1220a(true, AbstractC0754e.f1010a);
            }

            @Override // com.apm.insight.p008b.AbstractC0754e
            /* renamed from: a */
            public boolean mo1203a() {
                return true;
            }

            @Override // com.apm.insight.p008b.AbstractC0754e
            /* renamed from: b */
            public void mo1204b(String str) {
                super.mo1204b(str);
                C0757h.m1229f(C0757h.this);
                C0757h.this.m1220a(false, AbstractC0754e.f1010a);
                C0757h c0757h = C0757h.this;
                c0757h.f1032m = c0757h.f1033n;
                C0757h.this.f1033n = "no message running";
                C0757h.this.f1038s = false;
            }
        };
        C0758i.m1244a();
        C0758i.m1245a(this.f1034o);
        C0760k.m1255a(C0760k.m1256a());
    }

    /* renamed from: b */
    void m1233b() {
        m1232a();
    }

    /* renamed from: c */
    public JSONArray m1234c() {
        List<e> m1242a;
        JSONArray jSONArray = new JSONArray();
        try {
            m1242a = this.f1026g.m1242a();
        } catch (Throwable unused) {
        }
        if (m1242a == null) {
            return jSONArray;
        }
        int i2 = 0;
        for (e eVar : m1242a) {
            if (eVar != null) {
                i2++;
                jSONArray.put(eVar.m1239a().put("id", i2));
            }
        }
        return jSONArray;
    }
}
