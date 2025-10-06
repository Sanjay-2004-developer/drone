package com.mbridge.msdk.p327e.p328a.p329a;

import com.google.common.net.HttpHeaders;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.p327e.p328a.C7480g;
import com.mbridge.msdk.p327e.p328a.C7484k;
import com.mbridge.msdk.p327e.p328a.C7495v;
import com.mbridge.msdk.p327e.p328a.InterfaceC7463a;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeSet;

/* compiled from: HttpHeaderParser.java */
/* renamed from: com.mbridge.msdk.e.a.a.e */
/* loaded from: classes3.dex */
public final class C7468e {
    /* renamed from: a */
    public static InterfaceC7463a.a m24805a(C7484k c7484k) {
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long currentTimeMillis = System.currentTimeMillis();
        Map<String, String> map = c7484k.f19898c;
        if (map == null) {
            return null;
        }
        String str = map.get(HttpHeaders.DATE);
        long m24804a = str != null ? m24804a(str) : 0L;
        String str2 = map.get(HttpHeaders.CACHE_CONTROL);
        int i2 = 0;
        if (str2 != null) {
            String[] split = str2.split(",", 0);
            z = false;
            j2 = 0;
            j3 = 0;
            while (i2 < split.length) {
                String trim = split[i2].trim();
                if (trim.equals("no-cache") || trim.equals("no-store")) {
                    return null;
                }
                if (trim.startsWith("max-age=")) {
                    try {
                        j2 = Long.parseLong(trim.substring(8));
                    } catch (Exception unused) {
                    }
                } else if (trim.startsWith("stale-while-revalidate=")) {
                    j3 = Long.parseLong(trim.substring(23));
                } else if (trim.equals("must-revalidate") || trim.equals("proxy-revalidate")) {
                    z = true;
                }
                i2++;
            }
            i2 = 1;
        } else {
            z = false;
            j2 = 0;
            j3 = 0;
        }
        String str3 = map.get(HttpHeaders.EXPIRES);
        long m24804a2 = str3 != null ? m24804a(str3) : 0L;
        String str4 = map.get(HttpHeaders.LAST_MODIFIED);
        long m24804a3 = str4 != null ? m24804a(str4) : 0L;
        String str5 = map.get("ETag");
        if (i2 != 0) {
            j5 = currentTimeMillis + (j2 * 1000);
            if (z) {
                j6 = j5;
            } else {
                Long.signum(j3);
                j6 = (j3 * 1000) + j5;
            }
            j4 = j6;
        } else {
            j4 = 0;
            if (m24804a <= 0 || m24804a2 < m24804a) {
                j5 = 0;
            } else {
                j5 = currentTimeMillis + (m24804a2 - m24804a);
                j4 = j5;
            }
        }
        InterfaceC7463a.a aVar = new InterfaceC7463a.a();
        aVar.f19845a = c7484k.f19897b;
        aVar.f19846b = str5;
        aVar.f19850f = j5;
        aVar.f19849e = j4;
        aVar.f19847c = m24804a;
        aVar.f19848d = m24804a3;
        aVar.f19851g = map;
        aVar.f19852h = c7484k.f19899d;
        return aVar;
    }

    /* renamed from: a */
    private static long m24804a(String str) {
        try {
            Date parse = m24809b("EEE, dd MMM yyyy HH:mm:ss zzz").parse(str);
            if (parse != null) {
                return parse.getTime();
            }
            return 0L;
        } catch (ParseException e2) {
            if ("0".equals(str) || "-1".equals(str)) {
                C7495v.m24887a("Unable to parse dateStr: %s, falling back to 0", str);
            } else {
                C7495v.m24888a(e2, "Unable to parse dateStr: %s, falling back to 0", str);
            }
            return 0L;
        }
    }

    /* renamed from: a */
    static String m24806a(long j2) {
        return m24809b("EEE, dd MMM yyyy HH:mm:ss 'GMT'").format(new Date(j2));
    }

    /* renamed from: b */
    private static SimpleDateFormat m24809b(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }

    /* renamed from: a */
    public static String m24807a(Map<String, String> map, String str) {
        String str2;
        if (map != null && (str2 = map.get("Content-Type")) != null) {
            String[] split = str2.split(";", 0);
            for (int i2 = 1; i2 < split.length; i2++) {
                String[] split2 = split[i2].trim().split(C7198a.i.f17663b, 0);
                if (split2.length == 2 && split2[0].equals(C7199b.f17715K)) {
                    return split2[1];
                }
            }
        }
        return str;
    }

    /* renamed from: a */
    static List<C7480g> m24808a(List<C7480g> list, InterfaceC7463a.a aVar) {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if (!list.isEmpty()) {
            Iterator<C7480g> it = list.iterator();
            while (it.hasNext()) {
                treeSet.add(it.next().m24832a());
            }
        }
        ArrayList arrayList = new ArrayList(list);
        if (aVar.f19852h != null) {
            if (!aVar.f19852h.isEmpty()) {
                for (C7480g c7480g : aVar.f19852h) {
                    if (!treeSet.contains(c7480g.m24832a())) {
                        arrayList.add(c7480g);
                    }
                }
            }
        } else if (!aVar.f19851g.isEmpty()) {
            for (Map.Entry<String, String> entry : aVar.f19851g.entrySet()) {
                if (!treeSet.contains(entry.getKey())) {
                    arrayList.add(new C7480g(entry.getKey(), entry.getValue()));
                }
            }
        }
        return arrayList;
    }
}
