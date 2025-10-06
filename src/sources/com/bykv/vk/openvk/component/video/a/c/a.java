package com.bykv.vk.openvk.component.video.a.c;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.amazon.device.ads.DtbConstants;
import com.bykv.vk.openvk.component.video.a.b.b.c;
import com.bykv.vk.openvk.component.video.a.b.e;
import com.bykv.vk.openvk.component.video.a.b.i;
import com.bytedance.sdk.component.g.f;
import com.bytedance.sdk.component.g.h;
import com.google.common.net.HttpHeaders;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C;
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
/* loaded from: classes.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    private static final Handler f1616b = new Handler(Looper.getMainLooper());

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f1615a = Charset.forName(C.UTF8_NAME);

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(ServerSocket serverSocket) {
        if (serverSocket != null) {
            try {
                serverSocket.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(RandomAccessFile randomAccessFile) {
        if (randomAccessFile != null) {
            try {
                randomAccessFile.getFD().sync();
                randomAccessFile.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean a(String str) {
        return str != null && (str.startsWith("http://") || str.startsWith(DtbConstants.HTTPS));
    }

    public static int b(String str) {
        return a(str, 0);
    }

    public static int a(String str, int i2) {
        if (TextUtils.isEmpty(str)) {
            return i2;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i2;
        }
    }

    public static String a(com.bykv.vk.openvk.component.video.a.b.e.a aVar, int i2) {
        int a2;
        if (aVar == null || !aVar.b()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(aVar.e().toUpperCase());
        sb.append(' ');
        sb.append(aVar.a());
        sb.append(' ');
        sb.append(aVar.f());
        sb.append("\r\n");
        if (e.f1516c) {
            Log.i("TAG_PROXY_headers", aVar.e().toUpperCase() + " " + aVar.a() + " " + aVar.f());
        }
        List<i.b> a3 = a(aVar.c());
        boolean z = true;
        if (a3 != null) {
            int size = a3.size();
            for (int i3 = 0; i3 < size; i3++) {
                i.b bVar = a3.get(i3);
                if (bVar != null) {
                    String str = bVar.f1596a;
                    String str2 = bVar.f1597b;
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
        if (z && (a2 = a(aVar)) > 0) {
            sb.append("Content-Range: bytes ");
            sb.append(Math.max(i2, 0));
            sb.append("-");
            sb.append(a2 - 1);
            sb.append("/");
            sb.append(a2);
            sb.append("\r\n");
        }
        sb.append("Connection: close\r\n\r\n");
        String sb2 = sb.toString();
        if (e.f1516c) {
            Log.i("TAG_PROXY_WRITE_TO_MP", sb2);
        }
        return sb2;
    }

    public static String a(int i2, int i3) {
        String b2 = b(i2, i3);
        if (b2 == null) {
            return null;
        }
        return "bytes=" + b2;
    }

    public static String b(int i2, int i3) {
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

    public static List<String> a(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            if (a(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static String a(com.bykv.vk.openvk.component.video.a.b.b.a aVar, int i2) {
        StringBuilder sb = new StringBuilder();
        if (i2 <= 0) {
            sb.append("HTTP/1.1 200 OK\r\n");
        } else {
            sb.append("HTTP/1.1 206 Partial Content\r\n");
        }
        sb.append("Accept-Ranges: bytes\r\nContent-Type: ");
        sb.append(aVar.f1469b);
        sb.append("\r\n");
        if (i2 <= 0) {
            sb.append("Content-Length: ");
            sb.append(aVar.f1470c);
            sb.append("\r\n");
        } else {
            sb.append("Content-Range: bytes ");
            sb.append(i2);
            sb.append("-");
            sb.append(aVar.f1470c - 1);
            sb.append("/");
            sb.append(aVar.f1470c);
            sb.append("\r\nContent-Length: ");
            sb.append(aVar.f1470c - i2);
            sb.append("\r\n");
        }
        sb.append("Connection: close\r\n\r\n");
        String sb2 = sb.toString();
        if (e.f1516c) {
            Log.i("TAG_PROXY_WRITE_TO_MP", sb2);
        }
        return sb2;
    }

    public static int a() {
        return Math.max(Runtime.getRuntime().availableProcessors(), 1);
    }

    /* compiled from: Util.java */
    /* renamed from: com.bykv.vk.openvk.component.video.a.c.a$1, reason: invalid class name */
    static class AnonymousClass1 implements FilenameFilter {

        /* renamed from: a, reason: collision with root package name */
        private Pattern f1617a = Pattern.compile("^cpu[0-9]+$");

        AnonymousClass1() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return this.f1617a.matcher(str).matches();
        }
    }

    public static int a(com.bykv.vk.openvk.component.video.a.b.e.a aVar) {
        int lastIndexOf;
        if (aVar == null) {
            return -1;
        }
        if (aVar.a() == 200) {
            return a(aVar.a(HttpHeaders.CONTENT_LENGTH, null), -1);
        }
        if (aVar.a() == 206) {
            String a2 = aVar.a(HttpHeaders.CONTENT_RANGE, null);
            if (!TextUtils.isEmpty(a2) && (lastIndexOf = a2.lastIndexOf("/")) >= 0 && lastIndexOf < a2.length() - 1) {
                return a(a2.substring(lastIndexOf + 1), -1);
            }
        }
        return -1;
    }

    public static String a(com.bykv.vk.openvk.component.video.a.b.e.a aVar, boolean z, boolean z2) {
        String a2;
        if (aVar == null) {
            if (e.f1516c) {
                Log.e("TAG_PROXY_Response", "response null");
            }
            return "response null";
        }
        if (!aVar.b()) {
            if (e.f1516c) {
                Log.e("TAG_PROXY_Response", "response code: " + aVar.a());
            }
            return "response code: " + aVar.a();
        }
        String a3 = aVar.a("Content-Type", null);
        if (!c(a3)) {
            if (e.f1516c) {
                Log.e("TAG_PROXY_Response", "Content-Type: " + a3);
            }
            return "Content-Type: " + a3;
        }
        int a4 = a(aVar);
        if (a4 <= 0) {
            if (e.f1516c) {
                Log.e("TAG_PROXY_Response", "Content-Length: " + a4);
            }
            return "Content-Length: " + a4;
        }
        if (z && ((a2 = aVar.a(HttpHeaders.ACCEPT_RANGES, null)) == null || !a2.contains("bytes"))) {
            if (e.f1516c) {
                Log.e("TAG_PROXY_Response", "Accept-Ranges: " + a2);
            }
            return "Accept-Ranges: " + a2;
        }
        if (!z2 || aVar.d() != null) {
            return null;
        }
        if (e.f1516c) {
            Log.e("TAG_PROXY_Response", "response body null");
        }
        return "response body null";
    }

    public static boolean c(String str) {
        return str != null && (str.startsWith("video/") || "application/octet-stream".equals(str) || "binary/octet-stream".equals(str));
    }

    public static boolean b() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    public static void a(h hVar) {
        if (hVar != null) {
            if (b()) {
                f.b(hVar);
                if (e.f1516c) {
                    Log.e("TAG_PROXY_UTIL", "invoke in pool thread");
                    return;
                }
                return;
            }
            hVar.run();
            if (e.f1516c) {
                Log.e("TAG_PROXY_UTIL", "invoke calling thread");
            }
        }
    }

    public static void a(Runnable runnable) {
        if (runnable != null) {
            if (b()) {
                runnable.run();
            } else {
                f1616b.post(runnable);
            }
        }
    }

    public static List<i.b> a(List<i.b> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        if (e.f1516c) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                i.b bVar = list.get(i2);
                if (bVar != null) {
                    Log.i("TAG_PROXY_PRE_FILTER", bVar.f1596a + ": " + bVar.f1596a);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (i.b bVar2 : list) {
            if (HttpHeaders.HOST.equals(bVar2.f1596a) || HttpHeaders.KEEP_ALIVE.equals(bVar2.f1596a) || HttpHeaders.CONNECTION.equals(bVar2.f1596a) || "Proxy-Connection".equals(bVar2.f1596a)) {
                arrayList.add(bVar2);
            }
        }
        list.removeAll(arrayList);
        if (e.f1516c) {
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                i.b bVar3 = list.get(i3);
                if (bVar3 != null) {
                    Log.i("TAG_PROXY_POST_FILTER", bVar3.f1596a + ": " + bVar3.f1597b);
                }
            }
        }
        return list;
    }

    public static List<i.b> a(Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            try {
                Set<Map.Entry<String, String>> entrySet = map.entrySet();
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, String> entry : entrySet) {
                    arrayList.add(new i.b(entry.getKey(), entry.getValue()));
                }
                return arrayList;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }

    public static com.bykv.vk.openvk.component.video.a.b.b.a a(com.bykv.vk.openvk.component.video.a.b.e.a aVar, c cVar, String str, int i2) {
        String str2;
        String str3;
        String str4;
        com.bykv.vk.openvk.component.video.a.b.b.a a2 = cVar.a(str, i2);
        if (a2 != null) {
            return a2;
        }
        int a3 = a(aVar);
        String a4 = aVar.a("Content-Type", null);
        if (a3 <= 0 || TextUtils.isEmpty(a4)) {
            return a2;
        }
        com.bykv.vk.openvk.component.video.a.b.e.e g2 = aVar.g();
        if (g2 != null) {
            str3 = g2.f1530b;
            str2 = b(g2.f1533e);
        } else {
            str2 = "";
            str3 = str2;
        }
        String b2 = b(aVar.c());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IronSourceConstants.REQUEST_URL, str3);
            jSONObject.put("requestHeaders", str2);
            jSONObject.put("responseHeaders", b2);
            str4 = jSONObject.toString();
        } catch (Throwable unused) {
            str4 = "";
        }
        com.bykv.vk.openvk.component.video.a.b.b.a aVar2 = new com.bykv.vk.openvk.component.video.a.b.b.a(str, a4, a3, i2, str4);
        cVar.a(aVar2);
        return aVar2;
    }

    public static String b(List<i.b> list) {
        if (list == null || list.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            i.b bVar = list.get(0);
            if (bVar != null) {
                sb.append(bVar.f1596a);
                sb.append(": ");
                sb.append(bVar.f1597b);
                sb.append("\r\n");
            }
        }
        return sb.toString();
    }

    public static String b(Map<String, String> map) {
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
