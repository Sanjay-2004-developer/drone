package com.apm.insight.b;

import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.apm.insight.runtime.u;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class h {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f858b = false;
    private static int t = 2;

    /* renamed from: a, reason: collision with root package name */
    c f859a;

    /* renamed from: c, reason: collision with root package name */
    private int f860c;

    /* renamed from: d, reason: collision with root package name */
    private volatile int f861d;

    /* renamed from: e, reason: collision with root package name */
    private int f862e;

    /* renamed from: f, reason: collision with root package name */
    private int f863f;

    /* renamed from: g, reason: collision with root package name */
    private f f864g;

    /* renamed from: h, reason: collision with root package name */
    private b f865h;

    /* renamed from: i, reason: collision with root package name */
    private long f866i;

    /* renamed from: j, reason: collision with root package name */
    private long f867j;

    /* renamed from: k, reason: collision with root package name */
    private int f868k;

    /* renamed from: l, reason: collision with root package name */
    private long f869l;

    /* renamed from: m, reason: collision with root package name */
    private String f870m;

    /* renamed from: n, reason: collision with root package name */
    private String f871n;

    /* renamed from: o, reason: collision with root package name */
    private com.apm.insight.b.e f872o;

    /* renamed from: p, reason: collision with root package name */
    private volatile boolean f873p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f874q;

    /* renamed from: r, reason: collision with root package name */
    private final u f875r;

    /* renamed from: s, reason: collision with root package name */
    private volatile boolean f876s;
    private Runnable u;

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        long f885a;

        /* renamed from: b, reason: collision with root package name */
        long f886b;

        /* renamed from: c, reason: collision with root package name */
        long f887c;

        /* renamed from: d, reason: collision with root package name */
        boolean f888d;

        /* renamed from: e, reason: collision with root package name */
        int f889e;

        /* renamed from: f, reason: collision with root package name */
        StackTraceElement[] f890f;

        private a() {
        }

        void a() {
            this.f885a = -1L;
            this.f886b = -1L;
            this.f887c = -1L;
            this.f889e = -1;
            this.f890f = null;
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        final int f891a;

        /* renamed from: b, reason: collision with root package name */
        a f892b;

        /* renamed from: c, reason: collision with root package name */
        final List<a> f893c;

        /* renamed from: d, reason: collision with root package name */
        private int f894d = 0;

        public b(int i2) {
            this.f891a = i2;
            this.f893c = new ArrayList(i2);
        }

        a a() {
            a aVar = this.f892b;
            if (aVar == null) {
                return new a();
            }
            this.f892b = null;
            return aVar;
        }

        void a(a aVar) {
            int i2;
            int size = this.f893c.size();
            int i3 = this.f891a;
            if (size < i3) {
                this.f893c.add(aVar);
                i2 = this.f893c.size();
            } else {
                int i4 = this.f894d % i3;
                this.f894d = i4;
                a aVar2 = this.f893c.set(i4, aVar);
                aVar2.a();
                this.f892b = aVar2;
                i2 = this.f894d + 1;
            }
            this.f894d = i2;
        }
    }

    public interface c {
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        long f895a;

        /* renamed from: b, reason: collision with root package name */
        long f896b;

        /* renamed from: c, reason: collision with root package name */
        long f897c;

        /* renamed from: d, reason: collision with root package name */
        long f898d;

        /* renamed from: e, reason: collision with root package name */
        long f899e;
    }

    public static class e {

        /* renamed from: a, reason: collision with root package name */
        public long f900a;

        /* renamed from: b, reason: collision with root package name */
        long f901b;

        /* renamed from: c, reason: collision with root package name */
        long f902c;

        /* renamed from: d, reason: collision with root package name */
        int f903d;

        /* renamed from: e, reason: collision with root package name */
        int f904e;

        /* renamed from: f, reason: collision with root package name */
        long f905f;

        /* renamed from: g, reason: collision with root package name */
        long f906g;

        /* renamed from: h, reason: collision with root package name */
        String f907h;

        /* renamed from: i, reason: collision with root package name */
        public String f908i;

        /* renamed from: j, reason: collision with root package name */
        String f909j;

        /* renamed from: k, reason: collision with root package name */
        d f910k;

        private void a(JSONObject jSONObject) {
            jSONObject.put("block_uuid", this.f909j);
            jSONObject.put("sblock_uuid", this.f909j);
            jSONObject.put("belong_frame", this.f910k != null);
            d dVar = this.f910k;
            if (dVar != null) {
                jSONObject.put("vsyncDelayTime", this.f902c - (dVar.f895a / 1000000));
                jSONObject.put("doFrameTime", (this.f910k.f896b / 1000000) - this.f902c);
                jSONObject.put("inputHandlingTime", (this.f910k.f897c / 1000000) - (this.f910k.f896b / 1000000));
                jSONObject.put("animationsTime", (this.f910k.f898d / 1000000) - (this.f910k.f897c / 1000000));
                jSONObject.put("performTraversalsTime", (this.f910k.f899e / 1000000) - (this.f910k.f898d / 1000000));
                jSONObject.put("drawTime", this.f901b - (this.f910k.f899e / 1000000));
            }
        }

        public JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, h.a(this.f907h));
                jSONObject.put("cpuDuration", this.f906g);
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, this.f905f);
                jSONObject.put("type", this.f903d);
                jSONObject.put("count", this.f904e);
                jSONObject.put("messageCount", this.f904e);
                jSONObject.put("lastDuration", this.f901b - this.f902c);
                jSONObject.put("start", this.f900a);
                jSONObject.put(TtmlNode.END, this.f901b);
                a(jSONObject);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            return jSONObject;
        }

        void b() {
            this.f903d = -1;
            this.f904e = -1;
            this.f905f = -1L;
            this.f907h = null;
            this.f909j = null;
            this.f910k = null;
            this.f908i = null;
        }
    }

    private static class f {

        /* renamed from: a, reason: collision with root package name */
        int f911a;

        /* renamed from: b, reason: collision with root package name */
        int f912b;

        /* renamed from: c, reason: collision with root package name */
        e f913c;

        /* renamed from: d, reason: collision with root package name */
        List<e> f914d = new ArrayList();

        f(int i2) {
            this.f911a = i2;
        }

        e a(int i2) {
            e eVar = this.f913c;
            if (eVar == null) {
                e eVar2 = new e();
                eVar2.f903d = i2;
                return eVar2;
            }
            eVar.f903d = i2;
            e eVar3 = this.f913c;
            this.f913c = null;
            return eVar3;
        }

        List<e> a() {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            if (this.f914d.size() == this.f911a) {
                for (int i3 = this.f912b; i3 < this.f914d.size(); i3++) {
                    arrayList.add(this.f914d.get(i3));
                }
                while (i2 < this.f912b - 1) {
                    arrayList.add(this.f914d.get(i2));
                    i2++;
                }
            } else {
                while (i2 < this.f914d.size()) {
                    arrayList.add(this.f914d.get(i2));
                    i2++;
                }
            }
            return arrayList;
        }

        void a(e eVar) {
            int i2;
            int size = this.f914d.size();
            int i3 = this.f911a;
            if (size < i3) {
                this.f914d.add(eVar);
                i2 = this.f914d.size();
            } else {
                int i4 = this.f912b % i3;
                this.f912b = i4;
                e eVar2 = this.f914d.set(i4, eVar);
                eVar2.b();
                this.f913c = eVar2;
                i2 = this.f912b + 1;
            }
            this.f912b = i2;
        }
    }

    public h(int i2) {
        this(i2, false);
    }

    public h(int i2, boolean z) {
        this.f860c = 0;
        this.f861d = 0;
        this.f862e = 100;
        this.f863f = 200;
        this.f866i = -1L;
        this.f867j = -1L;
        this.f868k = -1;
        this.f869l = -1L;
        this.f873p = false;
        this.f874q = false;
        this.f876s = false;
        this.u = new Runnable() { // from class: com.apm.insight.b.h.2

            /* renamed from: c, reason: collision with root package name */
            private long f880c;

            /* renamed from: b, reason: collision with root package name */
            private long f879b = 0;

            /* renamed from: d, reason: collision with root package name */
            private int f881d = -1;

            /* renamed from: e, reason: collision with root package name */
            private int f882e = 0;

            /* renamed from: f, reason: collision with root package name */
            private int f883f = 0;

            @Override // java.lang.Runnable
            public void run() {
                long uptimeMillis = SystemClock.uptimeMillis();
                a a2 = h.this.f865h.a();
                if (this.f881d == h.this.f861d) {
                    this.f882e++;
                } else {
                    this.f882e = 0;
                    this.f883f = 0;
                    this.f880c = uptimeMillis;
                }
                this.f881d = h.this.f861d;
                int i3 = this.f882e;
                if (i3 > 0 && i3 - this.f883f >= h.t && this.f879b != 0 && uptimeMillis - this.f880c > 700 && h.this.f876s) {
                    a2.f890f = Looper.getMainLooper().getThread().getStackTrace();
                    this.f883f = this.f882e;
                }
                a2.f888d = h.this.f876s;
                a2.f887c = (uptimeMillis - this.f879b) - 300;
                a2.f885a = uptimeMillis;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                this.f879b = uptimeMillis2;
                a2.f886b = uptimeMillis2 - uptimeMillis;
                a2.f889e = h.this.f861d;
                h.this.f875r.a(h.this.u, 300L);
                h.this.f865h.a(a2);
            }
        };
        this.f859a = new c() { // from class: com.apm.insight.b.h.1
        };
        if (!z && !f858b) {
            this.f875r = null;
            return;
        }
        u uVar = new u("looper_monitor");
        this.f875r = uVar;
        uVar.b();
        this.f865h = new b(IjkMediaCodecInfo.RANK_SECURE);
        uVar.a(this.u, 300L);
    }

    private static long a(int i2) {
        if (i2 < 0) {
            return 0L;
        }
        try {
            return com.apm.insight.runtime.g.a(i2);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static String a(String str) {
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

    private void a(int i2, long j2, String str) {
        a(i2, j2, str, true);
    }

    private void a(int i2, long j2, String str, boolean z) {
        this.f874q = true;
        e a2 = this.f864g.a(i2);
        a2.f905f = j2 - this.f866i;
        if (z) {
            long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            a2.f906g = currentThreadTimeMillis - this.f869l;
            this.f869l = currentThreadTimeMillis;
        } else {
            a2.f906g = -1L;
        }
        a2.f904e = this.f860c;
        a2.f907h = str;
        a2.f908i = this.f870m;
        a2.f900a = this.f866i;
        a2.f901b = j2;
        a2.f902c = this.f867j;
        this.f864g.a(a2);
        this.f860c = 0;
        this.f866i = j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, long j2) {
        h hVar;
        int i2;
        String str;
        boolean z2;
        int i3 = this.f861d + 1;
        this.f861d = i3;
        this.f861d = i3 & 65535;
        this.f874q = false;
        if (this.f866i < 0) {
            this.f866i = j2;
        }
        if (this.f867j < 0) {
            this.f867j = j2;
        }
        if (this.f868k < 0) {
            this.f868k = Process.myTid();
            this.f869l = SystemClock.currentThreadTimeMillis();
        }
        long j3 = j2 - this.f866i;
        int i4 = this.f863f;
        if (j3 > i4) {
            long j4 = this.f867j;
            if (j2 - j4 > i4) {
                if (z) {
                    if (this.f860c == 0) {
                        a(1, j2, "no message running");
                    } else {
                        a(9, j4, this.f870m);
                        i2 = 1;
                        str = "no message running";
                        z2 = false;
                    }
                } else if (this.f860c == 0) {
                    i2 = 8;
                    str = this.f871n;
                    z2 = true;
                } else {
                    hVar = this;
                    hVar.a(9, j4, this.f870m, false);
                    i2 = 8;
                    str = this.f871n;
                    z2 = true;
                    hVar.a(i2, j2, str, z2);
                }
                hVar = this;
                hVar.a(i2, j2, str, z2);
            } else {
                a(9, j2, this.f871n);
            }
        }
        this.f867j = j2;
    }

    private void e() {
        this.f862e = 100;
        this.f863f = IjkMediaCodecInfo.RANK_SECURE;
    }

    static /* synthetic */ int f(h hVar) {
        int i2 = hVar.f860c;
        hVar.f860c = i2 + 1;
        return i2;
    }

    public e a(long j2) {
        e eVar = new e();
        eVar.f907h = this.f871n;
        eVar.f908i = this.f870m;
        eVar.f905f = j2 - this.f867j;
        eVar.f906g = a(this.f868k) - this.f869l;
        eVar.f904e = this.f860c;
        return eVar;
    }

    public void a() {
        if (this.f873p) {
            return;
        }
        this.f873p = true;
        e();
        this.f864g = new f(this.f862e);
        this.f872o = new com.apm.insight.b.e() { // from class: com.apm.insight.b.h.3
            @Override // com.apm.insight.b.e
            public void a(String str) {
                h.this.f876s = true;
                h.this.f871n = str;
                super.a(str);
                h.this.a(true, com.apm.insight.b.e.f849a);
            }

            @Override // com.apm.insight.b.e
            public boolean a() {
                return true;
            }

            @Override // com.apm.insight.b.e
            public void b(String str) {
                super.b(str);
                h.f(h.this);
                h.this.a(false, com.apm.insight.b.e.f849a);
                h hVar = h.this;
                hVar.f870m = hVar.f871n;
                h.this.f871n = "no message running";
                h.this.f876s = false;
            }
        };
        i.a();
        i.a(this.f872o);
        k.a(k.a());
    }

    void b() {
        a();
    }

    public JSONArray c() {
        List<e> a2;
        JSONArray jSONArray = new JSONArray();
        try {
            a2 = this.f864g.a();
        } catch (Throwable unused) {
        }
        if (a2 == null) {
            return jSONArray;
        }
        int i2 = 0;
        for (e eVar : a2) {
            if (eVar != null) {
                i2++;
                jSONArray.put(eVar.a().put("id", i2));
            }
        }
        return jSONArray;
    }
}
