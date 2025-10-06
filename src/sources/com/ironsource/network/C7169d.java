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

/* renamed from: com.ironsource.network.d */
/* loaded from: classes3.dex */
public class C7169d {

    /* renamed from: a */
    private static final String f17134a = "POST";

    /* renamed from: b */
    private static final String f17135b = "GET";

    /* renamed from: c */
    private static final String f17136c = "ISHttpService";

    /* renamed from: com.ironsource.network.d$a */
    public static class a {

        /* renamed from: h */
        private static final int f17137h = 15000;

        /* renamed from: i */
        private static final int f17138i = 15000;

        /* renamed from: j */
        private static final String f17139j = "UTF-8";

        /* renamed from: a */
        final String f17140a;

        /* renamed from: b */
        final String f17141b;

        /* renamed from: c */
        final String f17142c;

        /* renamed from: d */
        final int f17143d;

        /* renamed from: e */
        final int f17144e;

        /* renamed from: f */
        final String f17145f;

        /* renamed from: g */
        ArrayList<Pair<String, String>> f17146g;

        /* renamed from: com.ironsource.network.d$a$a, reason: collision with other inner class name */
        static class C9453a {

            /* renamed from: b */
            String f17148b;

            /* renamed from: d */
            String f17150d;

            /* renamed from: a */
            List<Pair<String, String>> f17147a = new ArrayList();

            /* renamed from: c */
            String f17149c = "POST";

            /* renamed from: e */
            int f17151e = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;

            /* renamed from: f */
            int f17152f = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;

            /* renamed from: g */
            String f17153g = "UTF-8";

            C9453a() {
            }

            /* renamed from: a */
            C9453a m22866a(int i2) {
                this.f17151e = i2;
                return this;
            }

            /* renamed from: a */
            C9453a m22867a(Pair<String, String> pair) {
                this.f17147a.add(pair);
                return this;
            }

            /* renamed from: a */
            C9453a m22868a(String str) {
                this.f17150d = str;
                return this;
            }

            /* renamed from: a */
            C9453a m22869a(List<Pair<String, String>> list) {
                this.f17147a.addAll(list);
                return this;
            }

            /* renamed from: a */
            a m22870a() {
                return new a(this);
            }

            /* renamed from: b */
            C9453a m22871b(int i2) {
                this.f17152f = i2;
                return this;
            }

            /* renamed from: b */
            C9453a m22872b(String str) {
                this.f17153g = str;
                return this;
            }

            /* renamed from: c */
            C9453a m22873c(String str) {
                this.f17148b = str;
                return this;
            }

            /* renamed from: d */
            C9453a m22874d(String str) {
                this.f17149c = str;
                return this;
            }
        }

        public a(C9453a c9453a) {
            this.f17140a = c9453a.f17148b;
            this.f17141b = c9453a.f17149c;
            this.f17142c = c9453a.f17150d;
            this.f17146g = new ArrayList<>(c9453a.f17147a);
            this.f17143d = c9453a.f17151e;
            this.f17144e = c9453a.f17152f;
            this.f17145f = c9453a.f17153g;
        }

        /* renamed from: a */
        boolean m22865a() {
            return "POST".equals(this.f17141b);
        }
    }

    /* renamed from: a */
    public static C7170e m22857a(String str, String str2, List<Pair<String, String>> list) throws Exception {
        Uri build = Uri.parse(str).buildUpon().encodedQuery(str2).build();
        a.C9453a c9453a = new a.C9453a();
        c9453a.m22873c(build.toString()).m22868a(str2).m22874d("GET").m22869a(list);
        return m22863b(c9453a.m22870a());
    }

    /* renamed from: a */
    private static HttpURLConnection m22858a(a aVar) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(aVar.f17140a).openConnection();
        httpURLConnection.setConnectTimeout(aVar.f17143d);
        httpURLConnection.setReadTimeout(aVar.f17144e);
        httpURLConnection.setRequestMethod(aVar.f17141b);
        return httpURLConnection;
    }

    /* renamed from: a */
    private static void m22859a(HttpURLConnection httpURLConnection, a aVar) throws Exception {
        if (aVar.m22865a()) {
            byte[] bytes = aVar.f17142c.getBytes(aVar.f17145f);
            httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_LENGTH, Integer.toString(bytes.length));
            m22861a(httpURLConnection, bytes);
        }
    }

    /* renamed from: a */
    private static void m22860a(HttpURLConnection httpURLConnection, List<Pair<String, String>> list) throws ProtocolException {
        for (Pair<String, String> pair : list) {
            httpURLConnection.setRequestProperty((String) pair.first, (String) pair.second);
        }
    }

    /* renamed from: a */
    private static void m22861a(HttpURLConnection httpURLConnection, byte[] bArr) throws Exception {
        httpURLConnection.setDoOutput(true);
        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
        try {
            dataOutputStream.write(bArr);
            dataOutputStream.flush();
        } finally {
            dataOutputStream.close();
        }
    }

    /* renamed from: a */
    private static boolean m22862a(String str, String str2) {
        return (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        if (r2 != null) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0082  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ironsource.network.C7170e m22863b(com.ironsource.network.C7169d.a r8) throws java.lang.Exception {
        /*
            java.lang.String r0 = "Failed post to "
            java.lang.String r1 = r8.f17140a
            java.lang.String r2 = r8.f17142c
            boolean r1 = m22862a(r1, r2)
            if (r1 == 0) goto L86
            com.ironsource.network.e r1 = new com.ironsource.network.e
            r1.<init>()
            r2 = 0
            java.net.HttpURLConnection r3 = m22858a(r8)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3d
            java.util.ArrayList<android.util.Pair<java.lang.String, java.lang.String>> r4 = r8.f17146g     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35
            m22860a(r3, r4)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35
            m22859a(r3, r8)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35
            java.io.InputStream r2 = r3.getInputStream()     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35
            int r4 = r3.getResponseCode()     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35
            r1.f17154a = r4     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35
            if (r2 == 0) goto L30
            byte[] r4 = com.ironsource.network.C7171f.m22875a(r2)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35
            r1.f17155b = r4     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35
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
            r1.f17154a = r5     // Catch: java.lang.Throwable -> L77
            r6 = 400(0x190, float:5.6E-43)
            if (r5 < r6) goto L76
            java.lang.String r4 = "ISHttpService"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L77
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L77
            java.lang.String r8 = r8.f17140a     // Catch: java.lang.Throwable -> L77
            r5.append(r8)     // Catch: java.lang.Throwable -> L77
            java.lang.String r8 = " StatusCode: "
            r5.append(r8)     // Catch: java.lang.Throwable -> L77
            int r8 = r1.f17154a     // Catch: java.lang.Throwable -> L77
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.network.C7169d.m22863b(com.ironsource.network.d$a):com.ironsource.network.e");
    }

    /* renamed from: b */
    public static C7170e m22864b(String str, String str2, List<Pair<String, String>> list) throws Exception {
        a.C9453a c9453a = new a.C9453a();
        c9453a.m22873c(str).m22868a(str2).m22874d("POST").m22869a(list);
        return m22863b(c9453a.m22870a());
    }
}
