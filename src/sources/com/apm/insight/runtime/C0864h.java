package com.apm.insight.runtime;

import android.content.Context;
import com.apm.insight.C0761c;
import com.apm.insight.p020l.C0820i;
import com.apm.insight.p020l.C0823l;
import com.apm.insight.p020l.C0826o;
import com.apm.insight.p020l.C0829r;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;

/* renamed from: com.apm.insight.runtime.h */
/* loaded from: classes.dex */
public class C0864h {

    /* renamed from: a */
    private Context f1473a;

    /* renamed from: b */
    private HashMap<String, Long> f1474b;

    /* renamed from: c */
    private int f1475c = 50;

    /* renamed from: d */
    private int f1476d = 100;

    public C0864h(Context context) {
        this.f1474b = null;
        this.f1473a = context;
        this.f1474b = m2072c();
        m2071b();
    }

    /* renamed from: a */
    private void m2070a(File file) {
        File m1754g = C0826o.m1754g(this.f1473a);
        file.renameTo(new File(m1754g, String.valueOf(System.currentTimeMillis())));
        String[] list = m1754g.list();
        if (list != null && list.length > 5) {
            Arrays.sort(list);
            new File(m1754g, list[0]).delete();
        }
    }

    /* renamed from: b */
    private void m2071b() {
        this.f1475c = C0845a.m1933a(this.f1475c, "custom_event_settings", "npth_simple_setting", "crash_limit_issue");
        this.f1476d = C0845a.m1933a(this.f1476d, "custom_event_settings", "npth_simple_setting", "crash_limit_all");
    }

    /* renamed from: c */
    private HashMap<String, Long> m2072c() {
        JSONArray m1683b;
        File m1757h = C0826o.m1757h(this.f1473a);
        HashMap<String, Long> hashMap = new HashMap<>();
        hashMap.put("time", Long.valueOf(System.currentTimeMillis()));
        try {
            m1683b = C0820i.m1683b(m1757h.getAbsolutePath());
        } catch (IOException unused) {
        } catch (Throwable th) {
            C0761c.m1259a().m1267a("NPTH_CATCH", th);
        }
        if (C0823l.m1706a(m1683b)) {
            return hashMap;
        }
        Long decode = Long.decode(m1683b.optString(0, null));
        if (System.currentTimeMillis() - decode.longValue() > 86400000) {
            m2070a(m1757h);
            return hashMap;
        }
        hashMap.put("time", decode);
        for (int i2 = 1; i2 < m1683b.length(); i2++) {
            String[] split = m1683b.optString(i2, "").split(" ");
            if (split.length == 2) {
                hashMap.put(split[0], Long.decode(split[1]));
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public void m2073a() {
        HashMap<String, Long> hashMap = this.f1474b;
        Long remove = hashMap.remove("time");
        if (remove == null) {
            C0761c.m1259a().m1267a("NPTH_CATCH", new RuntimeException("err times, no time"));
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(remove);
        sb.append('\n');
        for (Map.Entry<String, Long> entry : hashMap.entrySet()) {
            sb.append(entry.getKey());
            sb.append(' ');
            sb.append(entry.getValue());
            sb.append('\n');
        }
        try {
            C0820i.m1672a(C0826o.m1757h(this.f1473a), sb.toString(), false);
        } catch (IOException unused) {
        }
    }

    /* renamed from: a */
    public boolean m2074a(String str) {
        if (str == null) {
            str = "default";
        }
        return C0829r.m1782a(this.f1474b, str, 1L).longValue() < ((long) this.f1475c) && C0829r.m1782a(this.f1474b, "all", 1L).longValue() < ((long) this.f1476d);
    }
}
