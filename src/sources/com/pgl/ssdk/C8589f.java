package com.pgl.ssdk;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.RouteInfo;
import java.io.BufferedInputStream;
import java.net.Inet6Address;
import java.net.InetAddress;
import org.json.JSONArray;

/* renamed from: com.pgl.ssdk.f */
/* loaded from: classes4.dex */
public class C8589f {
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00e2, code lost:
    
        if (r8.length() == 0) goto L27;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized java.lang.String m29055a(android.content.Context r8) {
        /*
            java.lang.String r0 = "chmod 600 "
            java.lang.String r1 = "chmod 777 "
            java.lang.String r2 = "/cid"
            java.lang.Class<com.pgl.ssdk.f> r3 = com.pgl.ssdk.C8589f.class
            monitor-enter(r3)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lda
            r4.<init>()     // Catch: java.lang.Throwable -> Lda
            java.io.File r5 = r8.getFilesDir()     // Catch: java.lang.Throwable -> Lda
            java.lang.String r5 = r5.getAbsolutePath()     // Catch: java.lang.Throwable -> Lda
            r4.append(r5)     // Catch: java.lang.Throwable -> Lda
            r4.append(r2)     // Catch: java.lang.Throwable -> Lda
            java.lang.String r2 = r4.toString()     // Catch: java.lang.Throwable -> Lda
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> Lda
            r4.<init>(r2)     // Catch: java.lang.Throwable -> Lda
            boolean r4 = r4.exists()     // Catch: java.lang.Throwable -> Lda
            if (r4 == 0) goto L57
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lda
            r4.<init>(r1)     // Catch: java.lang.Throwable -> Lda
            r4.append(r2)     // Catch: java.lang.Throwable -> Lda
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> Lda
            m29057a(r1)     // Catch: java.lang.Throwable -> Lda
            java.lang.String r1 = m29057a(r2)     // Catch: java.lang.Throwable -> Lda
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lda
            r4.<init>(r0)     // Catch: java.lang.Throwable -> Lda
            r4.append(r2)     // Catch: java.lang.Throwable -> Lda
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> Lda
            m29057a(r0)     // Catch: java.lang.Throwable -> Lda
            if (r1 == 0) goto L57
            int r0 = r1.length()     // Catch: java.lang.Throwable -> Lda
            if (r0 <= 0) goto L57
            monitor-exit(r3)
            return r1
        L57:
            android.content.res.Resources r8 = r8.getResources()     // Catch: java.lang.Throwable -> Lda
            android.content.res.AssetManager r8 = r8.getAssets()     // Catch: java.lang.Throwable -> Lda
            java.lang.String r0 = "cid"
            java.io.InputStream r8 = r8.open(r0)     // Catch: java.lang.Throwable -> Lda
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> Lda
            r0.<init>()     // Catch: java.lang.Throwable -> Lda
            r1 = 4096(0x1000, float:5.74E-42)
            byte[] r4 = new byte[r1]     // Catch: java.lang.Throwable -> Lda
        L6e:
            r5 = 0
            int r6 = r8.read(r4, r5, r1)     // Catch: java.lang.Throwable -> Lda
            r7 = -1
            if (r6 == r7) goto L7a
            r0.write(r4, r5, r6)     // Catch: java.lang.Throwable -> Lda
            goto L6e
        L7a:
            java.io.FileOutputStream r8 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> Lda
            r8.<init>(r2)     // Catch: java.lang.Throwable -> Lda
            byte[] r0 = r0.toByteArray()     // Catch: java.lang.Throwable -> Lda
            r8.write(r0)     // Catch: java.lang.Throwable -> Lda
            r8.close()     // Catch: java.lang.Throwable -> Lda
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lda
            r8.<init>()     // Catch: java.lang.Throwable -> Lda
            java.lang.String r0 = "chmod 777 "
            r8.append(r0)     // Catch: java.lang.Throwable -> Lda
            r8.append(r2)     // Catch: java.lang.Throwable -> Lda
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> Lda
            m29057a(r8)     // Catch: java.lang.Throwable -> Lda
            java.lang.String r8 = m29057a(r2)     // Catch: java.lang.Throwable -> Lda
            if (r8 == 0) goto La9
            int r0 = r8.length()     // Catch: java.lang.Throwable -> Lda
            if (r0 != 0) goto Lc5
        La9:
            java.io.RandomAccessFile r8 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> Lda
            java.lang.String r0 = "rw"
            r8.<init>(r2, r0)     // Catch: java.lang.Throwable -> Lda
            r0 = 1
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> Lda
            r1 = 2
            r0[r5] = r1     // Catch: java.lang.Throwable -> Lda
            r4 = 16
            r8.seek(r4)     // Catch: java.lang.Throwable -> Lda
            r8.write(r0)     // Catch: java.lang.Throwable -> Lda
            r8.close()     // Catch: java.lang.Throwable -> Lda
            java.lang.String r8 = m29057a(r2)     // Catch: java.lang.Throwable -> Lda
        Lc5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lda
            r0.<init>()     // Catch: java.lang.Throwable -> Lda
            java.lang.String r1 = "chmod 600 "
            r0.append(r1)     // Catch: java.lang.Throwable -> Lda
            r0.append(r2)     // Catch: java.lang.Throwable -> Lda
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lda
            m29057a(r0)     // Catch: java.lang.Throwable -> Lda
            goto Ldc
        Lda:
            java.lang.String r8 = "0[<!>]EXCEPTION[<!>]"
        Ldc:
            if (r8 == 0) goto Le4
            int r0 = r8.length()     // Catch: java.lang.Throwable -> Le8
            if (r0 != 0) goto Le6
        Le4:
            java.lang.String r8 = "0[<!>]ERROR[<!>]"
        Le6:
            monitor-exit(r3)
            return r8
        Le8:
            r8 = move-exception
            monitor-exit(r3)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.C8589f.m29055a(android.content.Context):java.lang.String");
    }

    /* renamed from: a */
    private static String m29056a(BufferedInputStream bufferedInputStream) {
        int read;
        byte[] bArr = new byte[4096];
        StringBuilder sb = new StringBuilder();
        do {
            try {
                read = bufferedInputStream.read(bArr);
                if (read > 0) {
                    sb.append(new String(bArr, 0, read));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } while (read >= 4096);
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0073, code lost:
    
        if (r1 != null) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0081 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String m29057a(java.lang.String r6) {
        /*
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L58
            java.lang.String r2 = "sh"
            java.lang.Process r1 = r1.exec(r2)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L58
            java.io.BufferedOutputStream r2 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            java.io.OutputStream r3 = r1.getOutputStream()     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            java.io.InputStream r4 = r1.getInputStream()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            byte[] r6 = r6.getBytes()     // Catch: java.lang.Exception -> L48 java.lang.Throwable -> L79
            r2.write(r6)     // Catch: java.lang.Exception -> L48 java.lang.Throwable -> L79
            r6 = 10
            r2.write(r6)     // Catch: java.lang.Exception -> L48 java.lang.Throwable -> L79
            r2.flush()     // Catch: java.lang.Exception -> L48 java.lang.Throwable -> L79
            r2.close()     // Catch: java.lang.Exception -> L48 java.lang.Throwable -> L79
            r1.waitFor()     // Catch: java.lang.Exception -> L48 java.lang.Throwable -> L79
            java.lang.String r6 = m29056a(r3)     // Catch: java.lang.Exception -> L48 java.lang.Throwable -> L79
            r2.close()     // Catch: java.io.IOException -> L3a
            goto L3e
        L3a:
            r0 = move-exception
            r0.printStackTrace()
        L3e:
            r3.close()     // Catch: java.io.IOException -> L42
            goto L46
        L42:
            r0 = move-exception
            r0.printStackTrace()
        L46:
            r0 = r6
            goto L75
        L48:
            r6 = move-exception
            goto L5c
        L4a:
            r6 = move-exception
            goto L7b
        L4c:
            r6 = move-exception
            r3 = r0
            goto L5c
        L4f:
            r6 = move-exception
            goto L55
        L51:
            r6 = move-exception
            goto L5a
        L53:
            r6 = move-exception
            r1 = r0
        L55:
            r2 = r1
            r1 = r0
            goto L7f
        L58:
            r6 = move-exception
            r1 = r0
        L5a:
            r2 = r0
            r3 = r2
        L5c:
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L79
            if (r2 == 0) goto L69
            r2.close()     // Catch: java.io.IOException -> L65
            goto L69
        L65:
            r6 = move-exception
            r6.printStackTrace()
        L69:
            if (r3 == 0) goto L73
            r3.close()     // Catch: java.io.IOException -> L6f
            goto L73
        L6f:
            r6 = move-exception
            r6.printStackTrace()
        L73:
            if (r1 == 0) goto L78
        L75:
            r1.destroy()
        L78:
            return r0
        L79:
            r6 = move-exception
            r0 = r3
        L7b:
            r5 = r1
            r1 = r0
            r0 = r2
            r2 = r5
        L7f:
            if (r0 == 0) goto L89
            r0.close()     // Catch: java.io.IOException -> L85
            goto L89
        L85:
            r0 = move-exception
            r0.printStackTrace()
        L89:
            if (r1 == 0) goto L93
            r1.close()     // Catch: java.io.IOException -> L8f
            goto L93
        L8f:
            r0 = move-exception
            r0.printStackTrace()
        L93:
            if (r2 == 0) goto L98
            r2.destroy()
        L98:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.C8589f.m29057a(java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    private static void m29058a(LinkProperties linkProperties, JSONArray jSONArray) {
        InetAddress gateway;
        for (RouteInfo routeInfo : linkProperties.getRoutes()) {
            if (routeInfo != null && routeInfo.isDefaultRoute() && (gateway = routeInfo.getGateway()) != null && (!(gateway instanceof Inet6Address) || !"::".equals(gateway.getHostAddress()))) {
                jSONArray.put(gateway.getHostAddress());
            }
        }
    }

    /* renamed from: b */
    private static void m29059b(LinkProperties linkProperties, JSONArray jSONArray) {
        for (LinkAddress linkAddress : linkProperties.getLinkAddresses()) {
            if (linkAddress != null && linkAddress.getAddress() != null && !linkAddress.getAddress().isLoopbackAddress()) {
                jSONArray.put(linkAddress.getAddress().getHostAddress());
            }
        }
    }

    /* renamed from: b */
    public static String[] m29060b(Context context) {
        Network[] allNetworks;
        NetworkInfo networkInfo;
        LinkProperties linkProperties;
        int type;
        String[] strArr = new String[5];
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null && (allNetworks = connectivityManager.getAllNetworks()) != null) {
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            JSONArray jSONArray3 = new JSONArray();
            JSONArray jSONArray4 = new JSONArray();
            JSONArray jSONArray5 = new JSONArray();
            for (Network network : allNetworks) {
                if (network != null && (networkInfo = connectivityManager.getNetworkInfo(network)) != null && networkInfo.getState() == NetworkInfo.State.CONNECTED && (linkProperties = connectivityManager.getLinkProperties(network)) != null && ((type = networkInfo.getType()) == 0 || type == 1)) {
                    for (InetAddress inetAddress : linkProperties.getDnsServers()) {
                        if (inetAddress != null) {
                            jSONArray5.put(inetAddress.getHostAddress());
                        }
                    }
                    if (type == 0) {
                        m29059b(linkProperties, jSONArray);
                        m29058a(linkProperties, jSONArray2);
                    } else {
                        m29059b(linkProperties, jSONArray3);
                        m29058a(linkProperties, jSONArray4);
                    }
                }
            }
            strArr[0] = jSONArray3.toString();
            strArr[1] = jSONArray4.toString();
            strArr[2] = jSONArray.toString();
            strArr[3] = jSONArray2.toString();
            strArr[4] = jSONArray5.toString();
        }
        return strArr;
    }
}
