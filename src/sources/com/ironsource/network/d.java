package com.ironsource.network;

import android.net.Uri;
import android.util.Pair;
import com.google.common.net.HttpHeaders;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static final String f10818a = "POST";

    /* renamed from: b, reason: collision with root package name */
    private static final String f10819b = "GET";

    /* renamed from: c, reason: collision with root package name */
    private static final String f10820c = "ISHttpService";

    public static class a {

        /* renamed from: h, reason: collision with root package name */
        private static final int f10821h = 15000;

        /* renamed from: i, reason: collision with root package name */
        private static final int f10822i = 15000;

        /* renamed from: j, reason: collision with root package name */
        private static final String f10823j = "UTF-8";

        /* renamed from: a, reason: collision with root package name */
        final String f10824a;

        /* renamed from: b, reason: collision with root package name */
        final String f10825b;

        /* renamed from: c, reason: collision with root package name */
        final String f10826c;

        /* renamed from: d, reason: collision with root package name */
        final int f10827d;

        /* renamed from: e, reason: collision with root package name */
        final int f10828e;

        /* renamed from: f, reason: collision with root package name */
        final String f10829f;

        /* renamed from: g, reason: collision with root package name */
        ArrayList<Pair<String, String>> f10830g;

        /* renamed from: com.ironsource.network.d$a$a, reason: collision with other inner class name */
        static class C0237a {

            /* renamed from: b, reason: collision with root package name */
            String f10832b;

            /* renamed from: d, reason: collision with root package name */
            String f10834d;

            /* renamed from: a, reason: collision with root package name */
            List<Pair<String, String>> f10831a = new ArrayList();

            /* renamed from: c, reason: collision with root package name */
            String f10833c = "POST";

            /* renamed from: e, reason: collision with root package name */
            int f10835e = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;

            /* renamed from: f, reason: collision with root package name */
            int f10836f = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;

            /* renamed from: g, reason: collision with root package name */
            String f10837g = "UTF-8";

            C0237a() {
            }

            C0237a a(int i2) {
                this.f10835e = i2;
                return this;
            }

            C0237a a(Pair<String, String> pair) {
                this.f10831a.add(pair);
                return this;
            }

            C0237a a(String str) {
                this.f10834d = str;
                return this;
            }

            C0237a a(List<Pair<String, String>> list) {
                this.f10831a.addAll(list);
                return this;
            }

            a a() {
                return new a(this);
            }

            C0237a b(int i2) {
                this.f10836f = i2;
                return this;
            }

            C0237a b(String str) {
                this.f10837g = str;
                return this;
            }

            C0237a c(String str) {
                this.f10832b = str;
                return this;
            }

            C0237a d(String str) {
                this.f10833c = str;
                return this;
            }
        }

        public a(C0237a c0237a) {
            this.f10824a = c0237a.f10832b;
            this.f10825b = c0237a.f10833c;
            this.f10826c = c0237a.f10834d;
            this.f10830g = new ArrayList<>(c0237a.f10831a);
            this.f10827d = c0237a.f10835e;
            this.f10828e = c0237a.f10836f;
            this.f10829f = c0237a.f10837g;
        }

        boolean a() {
            return "POST".equals(this.f10825b);
        }
    }

    public static e a(String str, String str2, List<Pair<String, String>> list) throws Exception {
        Uri build = Uri.parse(str).buildUpon().encodedQuery(str2).build();
        a.C0237a c0237a = new a.C0237a();
        c0237a.c(build.toString()).a(str2).d("GET").a(list);
        return b(c0237a.a());
    }

    private static HttpURLConnection a(a aVar) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(aVar.f10824a).openConnection();
        httpURLConnection.setConnectTimeout(aVar.f10827d);
        httpURLConnection.setReadTimeout(aVar.f10828e);
        httpURLConnection.setRequestMethod(aVar.f10825b);
        return httpURLConnection;
    }

    private static void a(HttpURLConnection httpURLConnection, a aVar) throws Exception {
        if (aVar.a()) {
            byte[] bytes = aVar.f10826c.getBytes(aVar.f10829f);
            httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_LENGTH, Integer.toString(bytes.length));
            a(httpURLConnection, bytes);
        }
    }

    private static void a(HttpURLConnection httpURLConnection, List<Pair<String, String>> list) throws ProtocolException {
        for (Pair<String, String> pair : list) {
            httpURLConnection.setRequestProperty((String) pair.first, (String) pair.second);
        }
    }

    private static void a(HttpURLConnection httpURLConnection, byte[] bArr) throws Exception {
        httpURLConnection.setDoOutput(true);
        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
        try {
            dataOutputStream.write(bArr);
            dataOutputStream.flush();
        } finally {
            dataOutputStream.close();
        }
    }

    private static boolean a(String str, String str2) {
        return (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        if (r2 != null) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ironsource.network.e b(com.ironsource.network.d.a r8) throws java.lang.Exception {
        /*
            java.lang.String r0 = "Failed post to "
            java.lang.String r1 = r8.f10824a
            java.lang.String r2 = r8.f10826c
            boolean r1 = a(r1, r2)
            if (r1 == 0) goto L86
            com.ironsource.network.e r1 = new com.ironsource.network.e
            r1.<init>()
            r2 = 0
            java.net.HttpURLConnection r3 = a(r8)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3d
            java.util.ArrayList<android.util.Pair<java.lang.String, java.lang.String>> r4 = r8.f10830g     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35
            a(r3, r4)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35
            a(r3, r8)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35
            java.io.InputStream r2 = r3.getInputStream()     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35
            int r4 = r3.getResponseCode()     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35
            r1.f10838a = r4     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35
            if (r2 == 0) goto L30
            byte[] r4 = com.ironsource.network.f.a(r2)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35
            r1.f10839b = r4     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35
        L30:
            if (r2 == 0) goto L72
            goto L6d
        L33:
            r8 = move-exception
            goto L7b
        L35:
            r4 = move-exception
            r7 = r3
            r3 = r2
            r2 = r7
            goto L3f
        L3a:
            r8 = move-exception
            r3 = r2
            goto L7b
        L3d:
            r4 = move-exception
            r3 = r2
        L3f:
            if (r2 == 0) goto L76
            int r5 = r2.getResponseCode()     // Catch: java.lang.Throwable -> L77
            r1.f10838a = r5     // Catch: java.lang.Throwable -> L77
            r6 = 400(0x190, float:5.6E-43)
            if (r5 < r6) goto L76
            java.lang.String r4 = "ISHttpService"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L77
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L77
            java.lang.String r8 = r8.f10824a     // Catch: java.lang.Throwable -> L77
            r5.append(r8)     // Catch: java.lang.Throwable -> L77
            java.lang.String r8 = " StatusCode: "
            r5.append(r8)     // Catch: java.lang.Throwable -> L77
            int r8 = r1.f10838a     // Catch: java.lang.Throwable -> L77
            r5.append(r8)     // Catch: java.lang.Throwable -> L77
            java.lang.String r8 = r5.toString()     // Catch: java.lang.Throwable -> L77
            android.util.Log.d(r4, r8)     // Catch: java.lang.Throwable -> L77
            if (r3 == 0) goto L71
            r7 = r3
            r3 = r2
            r2 = r7
        L6d:
            r2.close()
            goto L72
        L71:
            r3 = r2
        L72:
            r3.disconnect()
            return r1
        L76:
            throw r4     // Catch: java.lang.Throwable -> L77
        L77:
            r8 = move-exception
            r7 = r3
            r3 = r2
            r2 = r7
        L7b:
            if (r2 == 0) goto L80
            r2.close()
        L80:
            if (r3 == 0) goto L85
            r3.disconnect()
        L85:
            throw r8
        L86:
            java.security.InvalidParameterException r8 = new java.security.InvalidParameterException
            java.lang.String r0 = "not valid params"
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.network.d.b(com.ironsource.network.d$a):com.ironsource.network.e");
    }

    public static e b(String str, String str2, List<Pair<String, String>> list) throws Exception {
        a.C0237a c0237a = new a.C0237a();
        c0237a.c(str).a(str2).d("POST").a(list);
        return b(c0237a.a());
    }
}
