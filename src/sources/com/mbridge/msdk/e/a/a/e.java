package com.mbridge.msdk.e.a.a;

import com.google.common.net.HttpHeaders;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.e.a.a;
import com.mbridge.msdk.e.a.v;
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
/* loaded from: classes3.dex */
public final class e {
    public static a.C0257a a(com.mbridge.msdk.e.a.k kVar) {
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long currentTimeMillis = System.currentTimeMillis();
        Map<String, String> map = kVar.f13090c;
        if (map == null) {
            return null;
        }
        String str = map.get(HttpHeaders.DATE);
        long a2 = str != null ? a(str) : 0L;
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
        long a3 = str3 != null ? a(str3) : 0L;
        String str4 = map.get(HttpHeaders.LAST_MODIFIED);
        long a4 = str4 != null ? a(str4) : 0L;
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
            if (a2 <= 0 || a3 < a2) {
                j5 = 0;
            } else {
                j5 = currentTimeMillis + (a3 - a2);
                j4 = j5;
            }
        }
        a.C0257a c0257a = new a.C0257a();
        c0257a.f13037a = kVar.f13089b;
        c0257a.f13038b = str5;
        c0257a.f13042f = j5;
        c0257a.f13041e = j4;
        c0257a.f13039c = a2;
        c0257a.f13040d = a4;
        c0257a.f13043g = map;
        c0257a.f13044h = kVar.f13091d;
        return c0257a;
    }

    private static long a(String str) {
        try {
            Date parse = b("EEE, dd MMM yyyy HH:mm:ss zzz").parse(str);
            if (parse != null) {
                return parse.getTime();
            }
            return 0L;
        } catch (ParseException e2) {
            if ("0".equals(str) || "-1".equals(str)) {
                v.a("Unable to parse dateStr: %s, falling back to 0", str);
            } else {
                v.a(e2, "Unable to parse dateStr: %s, falling back to 0", str);
            }
            return 0L;
        }
    }

    static String a(long j2) {
        return b("EEE, dd MMM yyyy HH:mm:ss 'GMT'").format(new Date(j2));
    }

    private static SimpleDateFormat b(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }

    public static String a(Map<String, String> map, String str) {
        String str2;
        if (map != null && (str2 = map.get("Content-Type")) != null) {
            String[] split = str2.split(";", 0);
            for (int i2 = 1; i2 < split.length; i2++) {
                String[] split2 = split[i2].trim().split(a.i.f11173b, 0);
                if (split2.length == 2 && split2[0].equals(com.ironsource.sdk.constants.b.K)) {
                    return split2[1];
                }
            }
        }
        return str;
    }

    static List<com.mbridge.msdk.e.a.g> a(List<com.mbridge.msdk.e.a.g> list, a.C0257a c0257a) {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if (!list.isEmpty()) {
            Iterator<com.mbridge.msdk.e.a.g> it = list.iterator();
            while (it.hasNext()) {
                treeSet.add(it.next().a());
            }
        }
        ArrayList arrayList = new ArrayList(list);
        if (c0257a.f13044h != null) {
            if (!c0257a.f13044h.isEmpty()) {
                for (com.mbridge.msdk.e.a.g gVar : c0257a.f13044h) {
                    if (!treeSet.contains(gVar.a())) {
                        arrayList.add(gVar);
                    }
                }
            }
        } else if (!c0257a.f13043g.isEmpty()) {
            for (Map.Entry<String, String> entry : c0257a.f13043g.entrySet()) {
                if (!treeSet.contains(entry.getKey())) {
                    arrayList.add(new com.mbridge.msdk.e.a.g(entry.getKey(), entry.getValue()));
                }
            }
        }
        return arrayList;
    }
}
