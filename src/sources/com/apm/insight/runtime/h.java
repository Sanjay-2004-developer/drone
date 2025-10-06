package com.apm.insight.runtime;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private Context f1301a;

    /* renamed from: b, reason: collision with root package name */
    private HashMap<String, Long> f1302b;

    /* renamed from: c, reason: collision with root package name */
    private int f1303c = 50;

    /* renamed from: d, reason: collision with root package name */
    private int f1304d = 100;

    public h(Context context) {
        this.f1302b = null;
        this.f1301a = context;
        this.f1302b = c();
        b();
    }

    private void a(File file) {
        File g2 = com.apm.insight.l.o.g(this.f1301a);
        file.renameTo(new File(g2, String.valueOf(System.currentTimeMillis())));
        String[] list = g2.list();
        if (list != null && list.length > 5) {
            Arrays.sort(list);
            new File(g2, list[0]).delete();
        }
    }

    private void b() {
        this.f1303c = a.a(this.f1303c, "custom_event_settings", "npth_simple_setting", "crash_limit_issue");
        this.f1304d = a.a(this.f1304d, "custom_event_settings", "npth_simple_setting", "crash_limit_all");
    }

    private HashMap<String, Long> c() {
        JSONArray b2;
        File h2 = com.apm.insight.l.o.h(this.f1301a);
        HashMap<String, Long> hashMap = new HashMap<>();
        hashMap.put("time", Long.valueOf(System.currentTimeMillis()));
        try {
            b2 = com.apm.insight.l.i.b(h2.getAbsolutePath());
        } catch (IOException unused) {
        } catch (Throwable th) {
            com.apm.insight.c.a().a("NPTH_CATCH", th);
        }
        if (com.apm.insight.l.l.a(b2)) {
            return hashMap;
        }
        Long decode = Long.decode(b2.optString(0, null));
        if (System.currentTimeMillis() - decode.longValue() > 86400000) {
            a(h2);
            return hashMap;
        }
        hashMap.put("time", decode);
        for (int i2 = 1; i2 < b2.length(); i2++) {
            String[] split = b2.optString(i2, "").split(" ");
            if (split.length == 2) {
                hashMap.put(split[0], Long.decode(split[1]));
            }
        }
        return hashMap;
    }

    public void a() {
        HashMap<String, Long> hashMap = this.f1302b;
        Long remove = hashMap.remove("time");
        if (remove == null) {
            com.apm.insight.c.a().a("NPTH_CATCH", new RuntimeException("err times, no time"));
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
            com.apm.insight.l.i.a(com.apm.insight.l.o.h(this.f1301a), sb.toString(), false);
        } catch (IOException unused) {
        }
    }

    public boolean a(String str) {
        if (str == null) {
            str = "default";
        }
        return com.apm.insight.l.r.a(this.f1302b, str, 1L).longValue() < ((long) this.f1303c) && com.apm.insight.l.r.a(this.f1302b, "all", 1L).longValue() < ((long) this.f1304d);
    }
}
