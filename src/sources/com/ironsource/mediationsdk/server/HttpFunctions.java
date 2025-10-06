package com.ironsource.mediationsdk.server;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes3.dex */
public class HttpFunctions {
    public static final String ERROR_PREFIX = "ERROR:";

    /* renamed from: a */
    private static final int f16557a = 15000;

    /* renamed from: b */
    private static final String f16558b = "GET";

    /* renamed from: c */
    private static final String f16559c = "POST";

    /* renamed from: d */
    private static final String f16560d = "UTF-8";

    /* renamed from: e */
    private static final String f16561e = "Bad Request - 400";

    /* renamed from: f */
    private static final ExecutorService f16562f = Executors.newSingleThreadExecutor();

    /* renamed from: com.ironsource.mediationsdk.server.HttpFunctions$a */
    class RunnableC7116a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f16563a;

        /* renamed from: b */
        final /* synthetic */ String f16564b;

        /* renamed from: c */
        final /* synthetic */ String f16565c;

        /* renamed from: d */
        final /* synthetic */ String f16566d;

        /* renamed from: e */
        final /* synthetic */ InterfaceC7117a f16567e;

        RunnableC7116a(String str, String str2, String str3, String str4, InterfaceC7117a interfaceC7117a) {
            this.f16563a = str;
            this.f16564b = str2;
            this.f16565c = str3;
            this.f16566d = str4;
            this.f16567e = interfaceC7117a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00c2  */
        /* JADX WARN: Removed duplicated region for block: B:45:? A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r3v0, types: [java.io.OutputStream, java.net.HttpURLConnection] */
        /* JADX WARN: Type inference failed for: r3v1, types: [java.io.OutputStream] */
        /* JADX WARN: Type inference failed for: r3v2 */
        /* JADX WARN: Type inference failed for: r3v3, types: [java.io.OutputStream] */
        /* JADX WARN: Type inference failed for: r3v4 */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r9 = this;
                java.lang.String r0 = "invalid response code "
                java.lang.String r1 = "exception while sending request "
                r2 = 0
                r3 = 0
                java.net.URL r4 = new java.net.URL     // Catch: java.lang.Throwable -> L83 java.lang.Exception -> L86
                java.lang.String r5 = r9.f16563a     // Catch: java.lang.Throwable -> L83 java.lang.Exception -> L86
                r4.<init>(r5)     // Catch: java.lang.Throwable -> L83 java.lang.Exception -> L86
                java.lang.String r5 = r9.f16564b     // Catch: java.lang.Throwable -> L83 java.lang.Exception -> L86
                if (r5 == 0) goto L1a
                java.lang.String r6 = r9.f16565c     // Catch: java.lang.Throwable -> L83 java.lang.Exception -> L86
                if (r6 != 0) goto L16
                goto L1a
            L16:
                com.ironsource.mediationsdk.utils.IronSourceUtils.getBase64Auth(r5, r6)     // Catch: java.lang.Throwable -> L83 java.lang.Exception -> L86
                throw r3     // Catch: java.lang.Throwable -> L83 java.lang.Exception -> L86
            L1a:
                java.net.URLConnection r4 = r4.openConnection()     // Catch: java.lang.Throwable -> L83 java.lang.Exception -> L86
                java.net.HttpURLConnection r4 = (java.net.HttpURLConnection) r4     // Catch: java.lang.Throwable -> L83 java.lang.Exception -> L86
                r5 = 15000(0x3a98, float:2.102E-41)
                r4.setReadTimeout(r5)     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> Lb5
                r4.setConnectTimeout(r5)     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> Lb5
                java.lang.String r5 = "POST"
                r4.setRequestMethod(r5)     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> Lb5
                r5 = 1
                r4.setDoInput(r5)     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> Lb5
                r4.setDoOutput(r5)     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> Lb5
                java.io.OutputStream r3 = r4.getOutputStream()     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> Lb5
                java.io.BufferedWriter r6 = new java.io.BufferedWriter     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> Lb5
                java.io.OutputStreamWriter r7 = new java.io.OutputStreamWriter     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> Lb5
                java.lang.String r8 = "UTF-8"
                r7.<init>(r3, r8)     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> Lb5
                r6.<init>(r7)     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> Lb5
                java.lang.String r7 = r9.f16566d     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> Lb5
                r6.write(r7)     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> Lb5
                r6.flush()     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> Lb5
                r6.close()     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> Lb5
                int r6 = r4.getResponseCode()     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> Lb5
                r7 = 200(0xc8, float:2.8E-43)
                if (r6 != r7) goto L58
                goto L59
            L58:
                r5 = 0
            L59:
                if (r5 != 0) goto L71
                com.ironsource.mediationsdk.logger.IronLog r7 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> Lb5
                java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> Lb5
                r8.<init>(r0)     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> Lb5
                r8.append(r6)     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> Lb5
                java.lang.String r0 = " sending request"
                r8.append(r0)     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> Lb5
                java.lang.String r0 = r8.toString()     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> Lb5
                r7.error(r0)     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> Lb5
            L71:
                com.ironsource.mediationsdk.server.a r0 = r9.f16567e     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> Lb5
                r0.mo21796a(r5)     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> Lb5
                if (r3 == 0) goto Lb1
                r3.close()     // Catch: java.io.IOException -> L7c
                goto Lb1
            L7c:
                r0 = move-exception
                r0.printStackTrace()
                goto Lb1
            L81:
                r0 = move-exception
                goto L88
            L83:
                r0 = move-exception
                r4 = r3
                goto Lb6
            L86:
                r0 = move-exception
                r4 = r3
            L88:
                r0.printStackTrace()     // Catch: java.lang.Throwable -> Lb5
                com.ironsource.mediationsdk.logger.IronLog r5 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL     // Catch: java.lang.Throwable -> Lb5
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb5
                r6.<init>(r1)     // Catch: java.lang.Throwable -> Lb5
                java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> Lb5
                r6.append(r0)     // Catch: java.lang.Throwable -> Lb5
                java.lang.String r0 = r6.toString()     // Catch: java.lang.Throwable -> Lb5
                r5.error(r0)     // Catch: java.lang.Throwable -> Lb5
                com.ironsource.mediationsdk.server.a r0 = r9.f16567e     // Catch: java.lang.Throwable -> Lb5
                r0.mo21796a(r2)     // Catch: java.lang.Throwable -> Lb5
                if (r3 == 0) goto Laf
                r3.close()     // Catch: java.io.IOException -> Lab
                goto Laf
            Lab:
                r0 = move-exception
                r0.printStackTrace()
            Laf:
                if (r4 == 0) goto Lb4
            Lb1:
                r4.disconnect()
            Lb4:
                return
            Lb5:
                r0 = move-exception
            Lb6:
                if (r3 == 0) goto Lc0
                r3.close()     // Catch: java.io.IOException -> Lbc
                goto Lc0
            Lbc:
                r1 = move-exception
                r1.printStackTrace()
            Lc0:
                if (r4 == 0) goto Lc5
                r4.disconnect()
            Lc5:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.server.HttpFunctions.RunnableC7116a.run():void");
        }
    }

    public static String getStringFromURL(String str) throws Exception {
        return getStringFromURL(str, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getStringFromURL(java.lang.String r4, com.ironsource.mediationsdk.C7044g0.c r5) throws java.lang.Exception {
        /*
            r0 = 0
            java.net.URL r1 = new java.net.URL     // Catch: java.lang.Throwable -> L6d java.lang.Exception -> L7a
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L6d java.lang.Exception -> L7a
            java.net.URLConnection r4 = r1.openConnection()     // Catch: java.lang.Throwable -> L6d java.lang.Exception -> L7a
            java.net.HttpURLConnection r4 = (java.net.HttpURLConnection) r4     // Catch: java.lang.Throwable -> L6d java.lang.Exception -> L7a
            r1 = 15000(0x3a98, float:2.102E-41)
            r4.setReadTimeout(r1)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            r4.setConnectTimeout(r1)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            java.lang.String r1 = "GET"
            r4.setRequestMethod(r1)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            r1 = 1
            r4.setDoInput(r1)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            r4.connect()     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            int r1 = r4.getResponseCode()     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            r2 = 400(0x190, float:5.6E-43)
            if (r1 != r2) goto L33
            if (r5 == 0) goto L2f
            java.lang.String r1 = "Bad Request - 400"
            r5.mo21690a(r1)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
        L2f:
            r4.disconnect()
            return r0
        L33:
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            java.io.InputStream r2 = r4.getInputStream()     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L67
            r1.<init>()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L67
        L46:
            java.lang.String r2 = r5.readLine()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L67
            if (r2 == 0) goto L50
            r1.append(r2)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L67
            goto L46
        L50:
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L67
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L67
            r4.disconnect()
            r5.close()
            if (r2 == 0) goto L61
            return r0
        L61:
            return r1
        L62:
            r0 = move-exception
            r3 = r0
            r0 = r5
            r5 = r3
            goto L6f
        L67:
            goto L7d
        L69:
            r5 = move-exception
            goto L6f
        L6b:
            goto L7c
        L6d:
            r5 = move-exception
            r4 = r0
        L6f:
            if (r4 == 0) goto L74
            r4.disconnect()
        L74:
            if (r0 == 0) goto L79
            r0.close()
        L79:
            throw r5
        L7a:
            r4 = r0
        L7c:
            r5 = r0
        L7d:
            if (r4 == 0) goto L82
            r4.disconnect()
        L82:
            if (r5 == 0) goto L87
            r5.close()
        L87:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.server.HttpFunctions.getStringFromURL(java.lang.String, com.ironsource.mediationsdk.g0$c):java.lang.String");
    }

    public static void sendPostRequest(String str, String str2, InterfaceC7117a interfaceC7117a) {
        sendPostRequestWithAutho(str, str2, null, null, interfaceC7117a);
    }

    public static void sendPostRequestWithAutho(String str, String str2, String str3, String str4, InterfaceC7117a interfaceC7117a) {
        f16562f.submit(new RunnableC7116a(str, str3, str4, str2, interfaceC7117a));
    }
}
