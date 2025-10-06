package com.bykv.p106vk.openvk.component.video.p107a.p118c;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.amazon.device.ads.DtbConstants;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.C1897e;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.C1908i;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p113b.C1886a;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p113b.C1888c;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p116e.AbstractC1898a;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p116e.C1902e;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.p211g.C2511f;
import com.google.common.net.HttpHeaders;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.Closeable;
import java.io.File;
import java.io.FilenameFilter;
import java.io.RandomAccessFile;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* compiled from: Util.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.c.a */
/* loaded from: classes.dex */
public final class C1912a {

    /* renamed from: b */
    private static final Handler f6059b = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public static final Charset f6058a = Charset.forName(C7963C.UTF8_NAME);

    /* renamed from: a */
    public static void m10363a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m10366a(ServerSocket serverSocket) {
        if (serverSocket != null) {
            try {
                serverSocket.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m10367a(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m10364a(RandomAccessFile randomAccessFile) {
        if (randomAccessFile != null) {
            try {
                randomAccessFile.getFD().sync();
                randomAccessFile.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static boolean m10368a(String str) {
        return str != null && (str.startsWith("http://") || str.startsWith(DtbConstants.HTTPS));
    }

    /* renamed from: b */
    public static int m10369b(String str) {
        return m10353a(str, 0);
    }

    /* renamed from: a */
    public static int m10353a(String str, int i2) {
        if (TextUtils.isEmpty(str)) {
            return i2;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i2;
        }
    }

    /* renamed from: a */
    public static String m10357a(AbstractC1898a abstractC1898a, int i2) {
        int m10352a;
        if (abstractC1898a == null || !abstractC1898a.mo10262b()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(abstractC1898a.mo10265e().toUpperCase());
        sb.append(' ');
        sb.append(abstractC1898a.mo10258a());
        sb.append(' ');
        sb.append(abstractC1898a.mo10266f());
        sb.append("\r\n");
        if (C1897e.f5959c) {
            Log.i("TAG_PROXY_headers", abstractC1898a.mo10265e().toUpperCase() + " " + abstractC1898a.mo10258a() + " " + abstractC1898a.mo10266f());
        }
        List<C1908i.b> m10359a = m10359a(abstractC1898a.mo10263c());
        boolean z = true;
        if (m10359a != null) {
            int size = m10359a.size();
            for (int i3 = 0; i3 < size; i3++) {
                C1908i.b bVar = m10359a.get(i3);
                if (bVar != null) {
                    String str = bVar.f6039a;
                    String str2 = bVar.f6040b;
                    sb.append(str);
                    sb.append(": ");
                    sb.append(str2);
                    sb.append("\r\n");
                    if (HttpHeaders.CONTENT_RANGE.equalsIgnoreCase(str) || (HttpHeaders.ACCEPT_RANGES.equalsIgnoreCase(str) && "bytes".equalsIgnoreCase(str2))) {
                        z = false;
                    }
                }
            }
        }
        if (z && (m10352a = m10352a(abstractC1898a)) > 0) {
            sb.append("Content-Range: bytes ");
            sb.append(Math.max(i2, 0));
            sb.append("-");
            sb.append(m10352a - 1);
            sb.append("/");
            sb.append(m10352a);
            sb.append("\r\n");
        }
        sb.append("Connection: close\r\n\r\n");
        String sb2 = sb.toString();
        if (C1897e.f5959c) {
            Log.i("TAG_PROXY_WRITE_TO_MP", sb2);
        }
        return sb2;
    }

    /* renamed from: a */
    public static String m10355a(int i2, int i3) {
        String m10370b = m10370b(i2, i3);
        if (m10370b == null) {
            return null;
        }
        return "bytes=" + m10370b;
    }

    /* renamed from: b */
    public static String m10370b(int i2, int i3) {
        if (i2 >= 0 && i3 > 0) {
            return i2 + "-" + i3;
        }
        if (i2 > 0) {
            return i2 + "-";
        }
        if (i2 >= 0 || i3 <= 0) {
            return null;
        }
        return "-" + i3;
    }

    /* renamed from: a */
    public static List<String> m10361a(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            if (m10368a(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    /* renamed from: a */
    public static String m10356a(C1886a c1886a, int i2) {
        StringBuilder sb = new StringBuilder();
        if (i2 <= 0) {
            sb.append("HTTP/1.1 200 OK\r\n");
        } else {
            sb.append("HTTP/1.1 206 Partial Content\r\n");
        }
        sb.append("Accept-Ranges: bytes\r\nContent-Type: ");
        sb.append(c1886a.f5912b);
        sb.append("\r\n");
        if (i2 <= 0) {
            sb.append("Content-Length: ");
            sb.append(c1886a.f5913c);
            sb.append("\r\n");
        } else {
            sb.append("Content-Range: bytes ");
            sb.append(i2);
            sb.append("-");
            sb.append(c1886a.f5913c - 1);
            sb.append("/");
            sb.append(c1886a.f5913c);
            sb.append("\r\nContent-Length: ");
            sb.append(c1886a.f5913c - i2);
            sb.append("\r\n");
        }
        sb.append("Connection: close\r\n\r\n");
        String sb2 = sb.toString();
        if (C1897e.f5959c) {
            Log.i("TAG_PROXY_WRITE_TO_MP", sb2);
        }
        return sb2;
    }

    /* renamed from: a */
    public static int m10351a() {
        return Math.max(Runtime.getRuntime().availableProcessors(), 1);
    }

    /* compiled from: Util.java */
    /* renamed from: com.bykv.vk.openvk.component.video.a.c.a$1, reason: invalid class name */
    static class AnonymousClass1 implements FilenameFilter {

        /* renamed from: a */
        private Pattern f6060a = Pattern.compile("^cpu[0-9]+$");

        AnonymousClass1() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return this.f6060a.matcher(str).matches();
        }
    }

    /* renamed from: a */
    public static int m10352a(AbstractC1898a abstractC1898a) {
        int lastIndexOf;
        if (abstractC1898a == null) {
            return -1;
        }
        if (abstractC1898a.mo10258a() == 200) {
            return m10353a(abstractC1898a.mo10261a(HttpHeaders.CONTENT_LENGTH, null), -1);
        }
        if (abstractC1898a.mo10258a() == 206) {
            String mo10261a = abstractC1898a.mo10261a(HttpHeaders.CONTENT_RANGE, null);
            if (!TextUtils.isEmpty(mo10261a) && (lastIndexOf = mo10261a.lastIndexOf("/")) >= 0 && lastIndexOf < mo10261a.length() - 1) {
                return m10353a(mo10261a.substring(lastIndexOf + 1), -1);
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static String m10358a(AbstractC1898a abstractC1898a, boolean z, boolean z2) {
        String mo10261a;
        if (abstractC1898a == null) {
            if (C1897e.f5959c) {
                Log.e("TAG_PROXY_Response", "response null");
            }
            return "response null";
        }
        if (!abstractC1898a.mo10262b()) {
            if (C1897e.f5959c) {
                Log.e("TAG_PROXY_Response", "response code: " + abstractC1898a.mo10258a());
            }
            return "response code: " + abstractC1898a.mo10258a();
        }
        String mo10261a2 = abstractC1898a.mo10261a("Content-Type", null);
        if (!m10374c(mo10261a2)) {
            if (C1897e.f5959c) {
                Log.e("TAG_PROXY_Response", "Content-Type: " + mo10261a2);
            }
            return "Content-Type: " + mo10261a2;
        }
        int m10352a = m10352a(abstractC1898a);
        if (m10352a <= 0) {
            if (C1897e.f5959c) {
                Log.e("TAG_PROXY_Response", "Content-Length: " + m10352a);
            }
            return "Content-Length: " + m10352a;
        }
        if (z && ((mo10261a = abstractC1898a.mo10261a(HttpHeaders.ACCEPT_RANGES, null)) == null || !mo10261a.contains("bytes"))) {
            if (C1897e.f5959c) {
                Log.e("TAG_PROXY_Response", "Accept-Ranges: " + mo10261a);
            }
            return "Accept-Ranges: " + mo10261a;
        }
        if (!z2 || abstractC1898a.mo10264d() != null) {
            return null;
        }
        if (C1897e.f5959c) {
            Log.e("TAG_PROXY_Response", "response body null");
        }
        return "response body null";
    }

    /* renamed from: c */
    public static boolean m10374c(String str) {
        return str != null && (str.startsWith("video/") || "application/octet-stream".equals(str) || "binary/octet-stream".equals(str));
    }

    /* renamed from: b */
    public static boolean m10373b() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    /* renamed from: a */
    public static void m10362a(AbstractRunnableC2513h abstractRunnableC2513h) {
        if (abstractRunnableC2513h != null) {
            if (m10373b()) {
                C2511f.m13401b(abstractRunnableC2513h);
                if (C1897e.f5959c) {
                    Log.e("TAG_PROXY_UTIL", "invoke in pool thread");
                    return;
                }
                return;
            }
            abstractRunnableC2513h.run();
            if (C1897e.f5959c) {
                Log.e("TAG_PROXY_UTIL", "invoke calling thread");
            }
        }
    }

    /* renamed from: a */
    public static void m10365a(Runnable runnable) {
        if (runnable != null) {
            if (m10373b()) {
                runnable.run();
            } else {
                f6059b.post(runnable);
            }
        }
    }

    /* renamed from: a */
    public static List<C1908i.b> m10359a(List<C1908i.b> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        if (C1897e.f5959c) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                C1908i.b bVar = list.get(i2);
                if (bVar != null) {
                    Log.i("TAG_PROXY_PRE_FILTER", bVar.f6039a + ": " + bVar.f6039a);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (C1908i.b bVar2 : list) {
            if (HttpHeaders.HOST.equals(bVar2.f6039a) || HttpHeaders.KEEP_ALIVE.equals(bVar2.f6039a) || HttpHeaders.CONNECTION.equals(bVar2.f6039a) || "Proxy-Connection".equals(bVar2.f6039a)) {
                arrayList.add(bVar2);
            }
        }
        list.removeAll(arrayList);
        if (C1897e.f5959c) {
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                C1908i.b bVar3 = list.get(i3);
                if (bVar3 != null) {
                    Log.i("TAG_PROXY_POST_FILTER", bVar3.f6039a + ": " + bVar3.f6040b);
                }
            }
        }
        return list;
    }

    /* renamed from: a */
    public static List<C1908i.b> m10360a(Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            try {
                Set<Map.Entry<String, String>> entrySet = map.entrySet();
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, String> entry : entrySet) {
                    arrayList.add(new C1908i.b(entry.getKey(), entry.getValue()));
                }
                return arrayList;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: a */
    public static C1886a m10354a(AbstractC1898a abstractC1898a, C1888c c1888c, String str, int i2) {
        String str2;
        String str3;
        String str4;
        C1886a m10227a = c1888c.m10227a(str, i2);
        if (m10227a != null) {
            return m10227a;
        }
        int m10352a = m10352a(abstractC1898a);
        String mo10261a = abstractC1898a.mo10261a("Content-Type", null);
        if (m10352a <= 0 || TextUtils.isEmpty(mo10261a)) {
            return m10227a;
        }
        C1902e m10267g = abstractC1898a.m10267g();
        if (m10267g != null) {
            str3 = m10267g.f5973b;
            str2 = m10372b(m10267g.f5976e);
        } else {
            str2 = "";
            str3 = str2;
        }
        String m10371b = m10371b(abstractC1898a.mo10263c());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IronSourceConstants.REQUEST_URL, str3);
            jSONObject.put("requestHeaders", str2);
            jSONObject.put("responseHeaders", m10371b);
            str4 = jSONObject.toString();
        } catch (Throwable unused) {
            str4 = "";
        }
        C1886a c1886a = new C1886a(str, mo10261a, m10352a, i2, str4);
        c1888c.m10229a(c1886a);
        return c1886a;
    }

    /* renamed from: b */
    public static String m10371b(List<C1908i.b> list) {
        if (list == null || list.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            C1908i.b bVar = list.get(0);
            if (bVar != null) {
                sb.append(bVar.f6039a);
                sb.append(": ");
                sb.append(bVar.f6040b);
                sb.append("\r\n");
            }
        }
        return sb.toString();
    }

    /* renamed from: b */
    public static String m10372b(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append((Object) entry.getKey());
            sb.append(": ");
            sb.append((Object) entry.getValue());
            sb.append("\r\n");
        }
        return sb.toString();
    }
}
