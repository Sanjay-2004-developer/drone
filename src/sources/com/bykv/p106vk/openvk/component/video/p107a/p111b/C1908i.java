package com.bykv.p106vk.openvk.component.video.p107a.p111b;

import android.net.Uri;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.bykv.p106vk.openvk.component.video.p107a.p118c.C1912a;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.p312c.C7354f;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: Request.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.b.i */
/* loaded from: classes.dex */
public class C1908i {

    /* renamed from: a */
    public final c f6029a;

    /* renamed from: b */
    public final List<b> f6030b;

    /* renamed from: c */
    public final a f6031c;

    public C1908i(c cVar, List<b> list, a aVar) {
        this.f6029a = cVar;
        this.f6030b = list;
        this.f6031c = aVar;
    }

    /* renamed from: a */
    public static C1908i m10338a(InputStream inputStream) throws IOException, d {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, C1912a.f6058a));
        ArrayList arrayList = new ArrayList();
        c cVar = null;
        while (true) {
            String readLine = bufferedReader.readLine();
            if (TextUtils.isEmpty(readLine)) {
                break;
            }
            String trim = readLine.trim();
            if (cVar == null) {
                cVar = c.m10343a(trim);
            } else {
                arrayList.add(b.m10342a(trim));
            }
        }
        if (cVar == null) {
            throw new d("request line is null");
        }
        return new C1908i(cVar, arrayList, a.m10341a(cVar, arrayList));
    }

    /* compiled from: Request.java */
    /* renamed from: com.bykv.vk.openvk.component.video.a.b.i$c */
    static final class c {

        /* renamed from: a */
        final String f6041a;

        /* renamed from: b */
        final String f6042b;

        /* renamed from: c */
        final String f6043c;

        private c(String str, String str2, String str3) {
            this.f6041a = str;
            this.f6042b = str2;
            this.f6043c = str3;
        }

        /* renamed from: a */
        static c m10343a(String str) throws d {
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
            return "RequestLine{method='" + this.f6041a + "', path='" + this.f6042b + "', version='" + this.f6043c + "'}";
        }
    }

    /* compiled from: Request.java */
    /* renamed from: com.bykv.vk.openvk.component.video.a.b.i$b */
    public static final class b {

        /* renamed from: a */
        public final String f6039a;

        /* renamed from: b */
        public final String f6040b;

        public b(String str, String str2) {
            this.f6039a = str;
            this.f6040b = str2;
        }

        /* renamed from: a */
        static b m10342a(String str) throws d {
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
            return "Header{name='" + this.f6039a + "', value='" + this.f6040b + "'}";
        }
    }

    /* compiled from: Request.java */
    /* renamed from: com.bykv.vk.openvk.component.video.a.b.i$a */
    static final class a {

        /* renamed from: a */
        final int f6032a;

        /* renamed from: b */
        final String f6033b;

        /* renamed from: c */
        final String f6034c;

        /* renamed from: d */
        final int f6035d;

        /* renamed from: e */
        final int f6036e;

        /* renamed from: f */
        final String f6037f;

        /* renamed from: g */
        final List<String> f6038g;

        private a(int i2, String str, String str2, int i3, int i4, String str3, List<String> list) {
            this.f6032a = i2;
            this.f6033b = str;
            this.f6034c = str2;
            this.f6035d = i3;
            this.f6036e = i4;
            this.f6037f = str3;
            this.f6038g = list;
        }

        /* renamed from: a */
        static a m10341a(c cVar, List<b> list) throws d {
            String str;
            int i2;
            int i3;
            int indexOf = cVar.f6042b.indexOf("?");
            if (indexOf == -1) {
                throw new d("path format error, path: " + cVar.f6042b);
            }
            ArrayList arrayList = new ArrayList();
            String str2 = null;
            String str3 = null;
            String str4 = null;
            int i4 = 0;
            for (String str5 : cVar.f6042b.substring(indexOf + 1).split(C7198a.i.f17665c)) {
                String[] split = str5.split(C7198a.i.f17663b);
                if (split.length == 2) {
                    if ("rk".equals(split[0])) {
                        str3 = Uri.decode(split[1]);
                    } else if (CampaignEx.JSON_KEY_AD_K.equals(split[0])) {
                        str4 = Uri.decode(split[1]);
                    } else if (split[0].startsWith(ApsMetricsDataMap.APSMETRICS_FIELD_URL)) {
                        arrayList.add(Uri.decode(split[1]));
                    } else if (C7354f.f19060a.equals(split[0]) && C1912a.m10369b(split[1]) == 1) {
                        i4 = 1;
                    }
                }
            }
            if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                throw new d("rawKey or key is empty, path: " + cVar.f6042b);
            }
            if (list != null) {
                i3 = 0;
                int i5 = 0;
                for (b bVar : list) {
                    if (bVar != null && "Range".equalsIgnoreCase(bVar.f6039a)) {
                        int indexOf2 = bVar.f6040b.indexOf(C7198a.i.f17663b);
                        if (indexOf2 == -1) {
                            throw new d("Range format error, Range: " + bVar.f6040b);
                        }
                        if (!"bytes".equalsIgnoreCase(bVar.f6040b.substring(0, indexOf2).trim())) {
                            throw new d("Range format error, Range: " + bVar.f6040b);
                        }
                        String substring = bVar.f6040b.substring(indexOf2 + 1);
                        if (substring.contains(",")) {
                            throw new d("Range format error, Range: " + bVar.f6040b);
                        }
                        int indexOf3 = substring.indexOf("-");
                        if (indexOf3 == -1) {
                            throw new d("Range format error, Range: " + bVar.f6040b);
                        }
                        String trim = substring.substring(0, indexOf3).trim();
                        String trim2 = substring.substring(indexOf3 + 1).trim();
                        try {
                            if (trim.length() > 0) {
                                i3 = Integer.parseInt(trim);
                            }
                            if (trim2.length() > 0 && i3 > (i5 = Integer.parseInt(trim2))) {
                                throw new d("Range format error, Range: " + bVar.f6040b);
                            }
                            str2 = bVar.f6040b;
                        } catch (NumberFormatException unused) {
                            throw new d("Range format error, Range: " + bVar.f6040b);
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
                throw new d("no url found: path: " + cVar.f6042b);
            }
            return new a(i4, str3, str4, i3, i2, str, arrayList);
        }

        public String toString() {
            return "Extra{flag=" + this.f6032a + ", rawKey='" + this.f6033b + "', key='" + this.f6034c + "', from=" + this.f6035d + ", to=" + this.f6036e + ", urls=" + this.f6038g + AbstractJsonLexerKt.END_OBJ;
        }
    }

    /* renamed from: a */
    static String m10339a(String str, String str2, List<String> list) {
        StringBuilder sb = new StringBuilder(512);
        String str3 = null;
        do {
            if (str3 != null) {
                if (list.size() == 1) {
                    return null;
                }
                list.remove(list.size() - 1);
            }
            str3 = m10340a(sb, str, str2, list);
        } while (str3.length() > 3072);
        return str3;
    }

    /* renamed from: a */
    private static String m10340a(StringBuilder sb, String str, String str2, List<String> list) {
        sb.delete(0, sb.length());
        sb.append("rk");
        sb.append(C7198a.i.f17663b);
        sb.append(Uri.encode(str));
        sb.append(C7198a.i.f17665c);
        sb.append(CampaignEx.JSON_KEY_AD_K);
        sb.append(C7198a.i.f17663b);
        sb.append(Uri.encode(str2));
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            sb.append(C7198a.i.f17665c);
            sb.append(ApsMetricsDataMap.APSMETRICS_FIELD_URL);
            sb.append(i2);
            sb.append(C7198a.i.f17663b);
            sb.append(Uri.encode(list.get(i2)));
        }
        return sb.toString();
    }

    public String toString() {
        return "Request{requestLine=" + this.f6029a + ", headers=" + this.f6030b + ", extra=" + this.f6031c + AbstractJsonLexerKt.END_OBJ;
    }

    /* compiled from: Request.java */
    /* renamed from: com.bykv.vk.openvk.component.video.a.b.i$d */
    static final class d extends Exception {
        d(String str) {
            super(str);
        }
    }
}
