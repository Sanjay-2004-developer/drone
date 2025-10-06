package com.bykv.vk.openvk.component.video.a.b;

import android.net.Uri;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: Request.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public final c f1586a;

    /* renamed from: b, reason: collision with root package name */
    public final List<b> f1587b;

    /* renamed from: c, reason: collision with root package name */
    public final a f1588c;

    public i(c cVar, List<b> list, a aVar) {
        this.f1586a = cVar;
        this.f1587b = list;
        this.f1588c = aVar;
    }

    public static i a(InputStream inputStream) throws IOException, d {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, com.bykv.vk.openvk.component.video.a.c.a.f1615a));
        ArrayList arrayList = new ArrayList();
        c cVar = null;
        while (true) {
            String readLine = bufferedReader.readLine();
            if (TextUtils.isEmpty(readLine)) {
                break;
            }
            String trim = readLine.trim();
            if (cVar == null) {
                cVar = c.a(trim);
            } else {
                arrayList.add(b.a(trim));
            }
        }
        if (cVar == null) {
            throw new d("request line is null");
        }
        return new i(cVar, arrayList, a.a(cVar, arrayList));
    }

    /* compiled from: Request.java */
    static final class c {

        /* renamed from: a, reason: collision with root package name */
        final String f1598a;

        /* renamed from: b, reason: collision with root package name */
        final String f1599b;

        /* renamed from: c, reason: collision with root package name */
        final String f1600c;

        private c(String str, String str2, String str3) {
            this.f1598a = str;
            this.f1599b = str2;
            this.f1600c = str3;
        }

        static c a(String str) throws d {
            int indexOf = str.indexOf(32);
            if (indexOf == -1) {
                throw new d("request line format error, line: " + str);
            }
            int lastIndexOf = str.lastIndexOf(32);
            if (lastIndexOf <= indexOf) {
                throw new d("request line format error, line: " + str);
            }
            String trim = str.substring(0, indexOf).trim();
            String trim2 = str.substring(indexOf + 1, lastIndexOf).trim();
            String trim3 = str.substring(lastIndexOf + 1).trim();
            if (trim.length() == 0 || trim2.length() == 0 || trim3.length() == 0) {
                throw new d("request line format error, line: " + str);
            }
            return new c(trim, trim2, trim3);
        }

        public String toString() {
            return "RequestLine{method='" + this.f1598a + "', path='" + this.f1599b + "', version='" + this.f1600c + "'}";
        }
    }

    /* compiled from: Request.java */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final String f1596a;

        /* renamed from: b, reason: collision with root package name */
        public final String f1597b;

        public b(String str, String str2) {
            this.f1596a = str;
            this.f1597b = str2;
        }

        static b a(String str) throws d {
            int indexOf = str.indexOf(":");
            if (indexOf == -1) {
                throw new d("request header format error, header: " + str);
            }
            String trim = str.substring(0, indexOf).trim();
            String trim2 = str.substring(indexOf + 1).trim();
            if (trim.length() == 0 || trim2.length() == 0) {
                throw new d("request header format error, header: " + str);
            }
            return new b(trim, trim2);
        }

        public String toString() {
            return "Header{name='" + this.f1596a + "', value='" + this.f1597b + "'}";
        }
    }

    /* compiled from: Request.java */
    static final class a {

        /* renamed from: a, reason: collision with root package name */
        final int f1589a;

        /* renamed from: b, reason: collision with root package name */
        final String f1590b;

        /* renamed from: c, reason: collision with root package name */
        final String f1591c;

        /* renamed from: d, reason: collision with root package name */
        final int f1592d;

        /* renamed from: e, reason: collision with root package name */
        final int f1593e;

        /* renamed from: f, reason: collision with root package name */
        final String f1594f;

        /* renamed from: g, reason: collision with root package name */
        final List<String> f1595g;

        private a(int i2, String str, String str2, int i3, int i4, String str3, List<String> list) {
            this.f1589a = i2;
            this.f1590b = str;
            this.f1591c = str2;
            this.f1592d = i3;
            this.f1593e = i4;
            this.f1594f = str3;
            this.f1595g = list;
        }

        static a a(c cVar, List<b> list) throws d {
            String str;
            int i2;
            int i3;
            int indexOf = cVar.f1599b.indexOf("?");
            if (indexOf == -1) {
                throw new d("path format error, path: " + cVar.f1599b);
            }
            ArrayList arrayList = new ArrayList();
            String str2 = null;
            String str3 = null;
            String str4 = null;
            int i4 = 0;
            for (String str5 : cVar.f1599b.substring(indexOf + 1).split(a.i.f11174c)) {
                String[] split = str5.split(a.i.f11173b);
                if (split.length == 2) {
                    if ("rk".equals(split[0])) {
                        str3 = Uri.decode(split[1]);
                    } else if (CampaignEx.JSON_KEY_AD_K.equals(split[0])) {
                        str4 = Uri.decode(split[1]);
                    } else if (split[0].startsWith(ApsMetricsDataMap.APSMETRICS_FIELD_URL)) {
                        arrayList.add(Uri.decode(split[1]));
                    } else if (com.mbridge.msdk.c.f.f12324a.equals(split[0]) && com.bykv.vk.openvk.component.video.a.c.a.b(split[1]) == 1) {
                        i4 = 1;
                    }
                }
            }
            if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                throw new d("rawKey or key is empty, path: " + cVar.f1599b);
            }
            if (list != null) {
                i3 = 0;
                int i5 = 0;
                for (b bVar : list) {
                    if (bVar != null && "Range".equalsIgnoreCase(bVar.f1596a)) {
                        int indexOf2 = bVar.f1597b.indexOf(a.i.f11173b);
                        if (indexOf2 == -1) {
                            throw new d("Range format error, Range: " + bVar.f1597b);
                        }
                        if (!"bytes".equalsIgnoreCase(bVar.f1597b.substring(0, indexOf2).trim())) {
                            throw new d("Range format error, Range: " + bVar.f1597b);
                        }
                        String substring = bVar.f1597b.substring(indexOf2 + 1);
                        if (substring.contains(",")) {
                            throw new d("Range format error, Range: " + bVar.f1597b);
                        }
                        int indexOf3 = substring.indexOf("-");
                        if (indexOf3 == -1) {
                            throw new d("Range format error, Range: " + bVar.f1597b);
                        }
                        String trim = substring.substring(0, indexOf3).trim();
                        String trim2 = substring.substring(indexOf3 + 1).trim();
                        try {
                            if (trim.length() > 0) {
                                i3 = Integer.parseInt(trim);
                            }
                            if (trim2.length() > 0 && i3 > (i5 = Integer.parseInt(trim2))) {
                                throw new d("Range format error, Range: " + bVar.f1597b);
                            }
                            str2 = bVar.f1597b;
                        } catch (NumberFormatException unused) {
                            throw new d("Range format error, Range: " + bVar.f1597b);
                        }
                    }
                }
                i2 = i5;
                str = str2;
            } else {
                str = null;
                i2 = 0;
                i3 = 0;
            }
            if (arrayList.isEmpty()) {
                throw new d("no url found: path: " + cVar.f1599b);
            }
            return new a(i4, str3, str4, i3, i2, str, arrayList);
        }

        public String toString() {
            return "Extra{flag=" + this.f1589a + ", rawKey='" + this.f1590b + "', key='" + this.f1591c + "', from=" + this.f1592d + ", to=" + this.f1593e + ", urls=" + this.f1595g + AbstractJsonLexerKt.END_OBJ;
        }
    }

    static String a(String str, String str2, List<String> list) {
        StringBuilder sb = new StringBuilder(512);
        String str3 = null;
        do {
            if (str3 != null) {
                if (list.size() == 1) {
                    return null;
                }
                list.remove(list.size() - 1);
            }
            str3 = a(sb, str, str2, list);
        } while (str3.length() > 3072);
        return str3;
    }

    private static String a(StringBuilder sb, String str, String str2, List<String> list) {
        sb.delete(0, sb.length());
        sb.append("rk");
        sb.append(a.i.f11173b);
        sb.append(Uri.encode(str));
        sb.append(a.i.f11174c);
        sb.append(CampaignEx.JSON_KEY_AD_K);
        sb.append(a.i.f11173b);
        sb.append(Uri.encode(str2));
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            sb.append(a.i.f11174c);
            sb.append(ApsMetricsDataMap.APSMETRICS_FIELD_URL);
            sb.append(i2);
            sb.append(a.i.f11173b);
            sb.append(Uri.encode(list.get(i2)));
        }
        return sb.toString();
    }

    public String toString() {
        return "Request{requestLine=" + this.f1586a + ", headers=" + this.f1587b + ", extra=" + this.f1588c + AbstractJsonLexerKt.END_OBJ;
    }

    /* compiled from: Request.java */
    static final class d extends Exception {
        d(String str) {
            super(str);
        }
    }
}
