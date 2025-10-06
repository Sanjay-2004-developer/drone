package com.apm.insight.p019k;

import android.text.TextUtils;
import com.apm.insight.C0790i;
import com.apm.insight.Npth;
import com.apm.insight.p020l.C0822k;
import com.apm.insight.p020l.C0828q;
import com.google.common.net.HttpHeaders;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.Deflater;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.apm.insight.k.e */
/* loaded from: classes.dex */
public class C0803e {

    /* renamed from: a */
    public static boolean f1273a = false;

    /* renamed from: b */
    private static InterfaceC0806h f1274b;

    /* renamed from: com.apm.insight.k.e$a */
    public enum a {
        NONE(0),
        GZIP(1),
        DEFLATER(2);


        /* renamed from: d */
        final int f1279d;

        a(int i2) {
            this.f1279d = i2;
        }
    }

    /* renamed from: com.apm.insight.k.e$b */
    public enum b {
        NONE(0),
        MOBILE(1),
        MOBILE_2G(2),
        MOBILE_3G(3),
        WIFI(4),
        MOBILE_4G(5),
        MOBILE_5G(6),
        WIFI_24GHZ(7),
        WIFI_5GHZ(8),
        MOBILE_3G_H(9),
        MOBILE_3G_HP(10);


        /* renamed from: l */
        final int f1292l;

        b(int i2) {
            this.f1292l = i2;
        }
    }

    /* renamed from: a */
    public static C0810l m1560a(long j2, String str, byte[] bArr, a aVar, String str2, boolean z) {
        String str3;
        String str4;
        StringBuilder sb;
        if (!Npth.isStopUpload() && str != null) {
            if (bArr == null) {
                bArr = new byte[0];
            }
            int length = bArr.length;
            if (a.GZIP == aVar && length > 128) {
                bArr = m1576b(bArr);
                str3 = "gzip";
            } else if (a.DEFLATER != aVar || length <= 128) {
                str3 = null;
            } else {
                bArr = m1571a(bArr);
                str3 = "deflate";
            }
            String str5 = str3;
            byte[] bArr2 = bArr;
            if (bArr2 == null) {
                return new C0810l(202);
            }
            if (!z) {
                return m1564a(str, bArr2, str2, str5, "POST", true, false);
            }
            byte[] mo1273a = C0790i.m1488i().getEncryptImpl().mo1273a(bArr2);
            if (mo1273a != null) {
                if (TextUtils.isEmpty(new URL(str).getQuery())) {
                    str4 = "?";
                    if (!str.endsWith("?")) {
                        sb = new StringBuilder();
                        sb.append(str);
                        sb.append(str4);
                        str = sb.toString();
                    }
                    str = str + "tt_data=a";
                    str2 = "application/octet-stream;tt-data=a";
                    bArr2 = mo1273a;
                } else {
                    str4 = C7198a.i.f17665c;
                    if (!str.endsWith(C7198a.i.f17665c)) {
                        sb = new StringBuilder();
                        sb.append(str);
                        sb.append(str4);
                        str = sb.toString();
                    }
                    str = str + "tt_data=a";
                    str2 = "application/octet-stream;tt-data=a";
                    bArr2 = mo1273a;
                }
            }
            return m1564a(str, bArr2, str2, str5, "POST", true, true);
        }
        return new C0810l(201);
    }

    /* renamed from: a */
    public static C0810l m1561a(String str, String str2) {
        return m1562a(str, str2, m1575b());
    }

    /* renamed from: a */
    public static C0810l m1562a(String str, String str2, boolean z) {
        try {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                return m1560a(2097152L, str, str2.getBytes(), a.GZIP, "application/json; charset=utf-8", z);
            }
            return new C0810l(201);
        } catch (Throwable th) {
            C0828q.m1779b(th);
            return new C0810l(207, th);
        }
    }

    /* renamed from: a */
    public static C0810l m1563a(String str, String str2, File... fileArr) {
        return m1573b(str, str2, fileArr);
    }

    /* renamed from: a */
    private static C0810l m1564a(String str, byte[] bArr, String str2, String str3, String str4, boolean z, boolean z2) {
        return m1574b(str, bArr, str2, str3, str4, z, z2);
    }

    /* renamed from: a */
    private static String m1565a(String str, Map map) {
        if (TextUtils.isDigitsOnly(str) || map == null || map.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        if (!str.contains("?")) {
            sb.append("?");
        }
        try {
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    if (!sb.toString().endsWith("?")) {
                        sb.append(C7198a.i.f17665c);
                    }
                    sb.append(m1581d(entry.getKey().toString(), C7963C.UTF8_NAME));
                    sb.append(C7198a.i.f17663b);
                    sb.append(m1581d(entry.getValue().toString(), C7963C.UTF8_NAME));
                }
            }
            return sb.toString();
        } catch (Exception unused) {
            return str;
        }
    }

    /* renamed from: a */
    public static void m1566a(InterfaceC0806h interfaceC0806h) {
        f1274b = interfaceC0806h;
    }

    /* renamed from: a */
    public static boolean m1567a() {
        return true;
    }

    /* renamed from: a */
    public static boolean m1568a(String str, String str2, String str3, String str4, List<String> list) {
        if (Npth.isStopUpload()) {
            return false;
        }
        try {
            C0808j c0808j = new C0808j(str, C7963C.UTF8_NAME, false);
            c0808j.m1605a("aid", str2);
            c0808j.m1605a("device_id", str3);
            c0808j.m1605a("os", "Android");
            c0808j.m1605a("process_name", str4);
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                File file = new File(it.next());
                if (file.exists()) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("logtype", "alog");
                    hashMap.put("scene", "Crash");
                    c0808j.m1604a(file.getName(), file, hashMap);
                }
            }
            return new JSONObject(c0808j.m1603a()).optInt("errno", -1) == 200;
        } catch (IOException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    private static byte[] m1569a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int read = inputStream.read(bArr);
            if (-1 == read) {
                inputStream.close();
                try {
                    return byteArrayOutputStream.toByteArray();
                } finally {
                    C0822k.m1698a(byteArrayOutputStream);
                }
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    /* renamed from: a */
    public static byte[] m1570a(String str, Map<String, String> map, byte[] bArr) {
        try {
            return m1560a(2097152L, m1565a(str, map), bArr, a.GZIP, "application/json; charset=utf-8", false).m1619b();
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private static byte[] m1571a(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        Deflater deflater = new Deflater();
        deflater.setInput(bArr);
        deflater.finish();
        byte[] bArr2 = new byte[8192];
        while (!deflater.finished()) {
            byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
        }
        deflater.end();
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: b */
    public static C0810l m1572b(String str, String str2) {
        return m1562a(str, str2, m1567a());
    }

    /* renamed from: b */
    public static C0810l m1573b(String str, String str2, File... fileArr) {
        if (Npth.isStopUpload()) {
            return new C0810l(201);
        }
        try {
            C0808j c0808j = new C0808j(m1579c(str, "have_dump=true&encrypt=true"), C7963C.UTF8_NAME, true);
            c0808j.m1606a("json", str2, true);
            c0808j.m1607a(C7198a.h.f17585b, fileArr);
            try {
                return new C0810l(0, new JSONObject(c0808j.m1603a()));
            } catch (JSONException e2) {
                return new C0810l(0, e2);
            }
        } catch (IOException e3) {
            e3.printStackTrace();
            return new C0810l(207);
        }
    }

    /* renamed from: b */
    private static C0810l m1574b(String str, byte[] bArr, String str2, String str3, String str4, boolean z, boolean z2) {
        InputStream inputStream;
        GZIPInputStream gZIPInputStream;
        byte[] m1569a;
        DataOutputStream dataOutputStream;
        HttpURLConnection httpURLConnection = null;
        GZIPInputStream gZIPInputStream2 = null;
        try {
            InterfaceC0806h interfaceC0806h = f1274b;
            if (interfaceC0806h != null) {
                try {
                    str = interfaceC0806h.m1599a(str, bArr);
                } catch (Throwable unused) {
                }
            }
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
            try {
                if (z) {
                    httpURLConnection2.setDoOutput(true);
                } else {
                    httpURLConnection2.setDoOutput(false);
                }
                if (str2 != null) {
                    httpURLConnection2.setRequestProperty("Content-Type", str2);
                }
                if (str3 != null) {
                    httpURLConnection2.setRequestProperty(HttpHeaders.CONTENT_ENCODING, str3);
                }
                httpURLConnection2.setRequestProperty(HttpHeaders.ACCEPT_ENCODING, "gzip");
                if (str4 == null) {
                    throw new IllegalArgumentException("request method is not null");
                }
                httpURLConnection2.setRequestMethod(str4);
                if (bArr != null && bArr.length > 0) {
                    try {
                        dataOutputStream = new DataOutputStream(httpURLConnection2.getOutputStream());
                        try {
                            dataOutputStream.write(bArr);
                            dataOutputStream.flush();
                            C0822k.m1698a(dataOutputStream);
                        } catch (Throwable th) {
                            th = th;
                            C0822k.m1698a(dataOutputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        dataOutputStream = null;
                    }
                }
                int responseCode = httpURLConnection2.getResponseCode();
                if (responseCode != 200) {
                    C0810l c0810l = new C0810l(206, "http response code " + responseCode);
                    if (httpURLConnection2 != null) {
                        try {
                            httpURLConnection2.disconnect();
                        } catch (Exception unused2) {
                        }
                    }
                    C0822k.m1698a((Closeable) null);
                    return c0810l;
                }
                InputStream inputStream2 = httpURLConnection2.getInputStream();
                try {
                    if ("gzip".equalsIgnoreCase(httpURLConnection2.getContentEncoding())) {
                        try {
                            gZIPInputStream = new GZIPInputStream(inputStream2);
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        try {
                            m1569a = m1569a(gZIPInputStream);
                            C0822k.m1698a(gZIPInputStream);
                        } catch (Throwable th4) {
                            th = th4;
                            gZIPInputStream2 = gZIPInputStream;
                            C0822k.m1698a(gZIPInputStream2);
                            throw th;
                        }
                    } else {
                        m1569a = m1569a(inputStream2);
                    }
                    C0810l m1577c = m1577c(m1569a);
                    if (httpURLConnection2 != null) {
                        try {
                            httpURLConnection2.disconnect();
                        } catch (Exception unused3) {
                        }
                    }
                    C0822k.m1698a(inputStream2);
                    return m1577c;
                } catch (Throwable th5) {
                    httpURLConnection = httpURLConnection2;
                    inputStream = inputStream2;
                    th = th5;
                    try {
                        C0828q.m1777a(th);
                        return new C0810l(207, th);
                    } finally {
                        if (httpURLConnection != null) {
                            try {
                                httpURLConnection.disconnect();
                            } catch (Exception unused4) {
                            }
                        }
                        C0822k.m1698a(inputStream);
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                httpURLConnection = httpURLConnection2;
                inputStream = null;
            }
        } catch (Throwable th7) {
            th = th7;
            inputStream = null;
        }
    }

    /* renamed from: b */
    public static boolean m1575b() {
        return true;
    }

    /* renamed from: b */
    private static byte[] m1576b(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                C0828q.m1779b(th);
                gZIPOutputStream.close();
                return null;
            } catch (Throwable th2) {
                gZIPOutputStream.close();
                throw th2;
            }
        }
    }

    /* renamed from: c */
    private static C0810l m1577c(byte[] bArr) {
        return new C0810l(204, bArr);
    }

    /* renamed from: c */
    public static String m1578c() {
        return C0790i.m1488i().getJavaCrashUploadUrl();
    }

    /* renamed from: c */
    private static String m1579c(String str, String str2) {
        try {
            if (TextUtils.isEmpty(new URL(str).getQuery())) {
                if (!str.endsWith("?")) {
                    str = str + "?";
                }
            } else if (!str.endsWith(C7198a.i.f17665c)) {
                str = str + C7198a.i.f17665c;
            }
            return str + str2;
        } catch (Throwable unused) {
            return str;
        }
    }

    /* renamed from: d */
    public static String m1580d() {
        return C0790i.m1488i().getAlogUploadUrl();
    }

    /* renamed from: d */
    private static String m1581d(String str, String str2) {
        if (str2 == null) {
            str2 = C7963C.UTF8_NAME;
        }
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    /* renamed from: e */
    public static String m1582e() {
        return C0790i.m1488i().getLaunchCrashUploadUrl();
    }

    /* renamed from: f */
    public static String m1583f() {
        return C0790i.m1488i().getExceptionUploadUrl();
    }

    /* renamed from: g */
    public static String m1584g() {
        return C0790i.m1488i().getNativeCrashUploadUrl();
    }
}
