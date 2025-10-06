package com.mbridge.msdk.p327e.p328a.p329a;

import android.text.TextUtils;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.mbridge.msdk.p327e.p328a.AbstractC7486m;
import com.mbridge.msdk.p327e.p328a.C7480g;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: HurlStack.java */
/* renamed from: com.mbridge.msdk.e.a.a.g */
/* loaded from: classes3.dex */
public final class C7470g extends AbstractC7464a {

    /* renamed from: a */
    private final b f19865a;

    /* renamed from: b */
    private final SSLSocketFactory f19866b;

    /* compiled from: HurlStack.java */
    /* renamed from: com.mbridge.msdk.e.a.a.g$b */
    public interface b extends InterfaceC7474k {
    }

    public C7470g() {
        this(null);
    }

    private C7470g(b bVar) {
        this(bVar, null);
    }

    private C7470g(b bVar, SSLSocketFactory sSLSocketFactory) {
        this.f19865a = bVar;
        this.f19866b = sSLSocketFactory;
    }

    @Override // com.mbridge.msdk.p327e.p328a.p329a.AbstractC7464a
    /* renamed from: a */
    public final C7469f mo24798a(AbstractC7486m<?> abstractC7486m, Map<String, String> map) throws IOException {
        String m24858h;
        SSLSocketFactory sSLSocketFactory;
        if (abstractC7486m.m24856f() != 0) {
            m24858h = abstractC7486m.m24858h();
        } else {
            m24858h = abstractC7486m.m24858h();
            if (TextUtils.isEmpty(m24858h)) {
                m24858h = "";
            } else {
                byte[] m24864n = abstractC7486m.m24864n();
                if (m24864n != null && m24864n.length != 0) {
                    m24858h = m24858h.endsWith("?") ? m24858h + new String(m24864n) : m24858h + "?" + new String(m24864n);
                }
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.putAll(map);
        hashMap.putAll(abstractC7486m.mo24853c());
        b bVar = this.f19865a;
        if (bVar != null) {
            String a2 = bVar.m24823a(m24858h);
            if (a2 == null) {
                throw new IOException("URL blocked by rewriter: " + m24858h);
            }
            m24858h = a2;
        }
        URL url = new URL(m24858h);
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        int m24868r = abstractC7486m.m24868r();
        httpURLConnection.setConnectTimeout(m24868r);
        httpURLConnection.setReadTimeout(m24868r);
        boolean z = false;
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        if ("https".equals(url.getProtocol()) && (sSLSocketFactory = this.f19866b) != null) {
            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLSocketFactory);
        }
        try {
            for (String str : hashMap.keySet()) {
                httpURLConnection.setRequestProperty(str, (String) hashMap.get(str));
            }
            switch (abstractC7486m.m24856f()) {
                case 0:
                    httpURLConnection.setRequestMethod("GET");
                    break;
                case 1:
                    httpURLConnection.setRequestMethod("POST");
                    m24816a(httpURLConnection, abstractC7486m);
                    break;
                case 2:
                    httpURLConnection.setRequestMethod("PUT");
                    m24816a(httpURLConnection, abstractC7486m);
                    break;
                case 3:
                    httpURLConnection.setRequestMethod("DELETE");
                    break;
                case 4:
                    httpURLConnection.setRequestMethod(VersionInfo.GIT_BRANCH);
                    break;
                case 5:
                    httpURLConnection.setRequestMethod("OPTIONS");
                    break;
                case 6:
                    httpURLConnection.setRequestMethod("TRACE");
                    break;
                case 7:
                    httpURLConnection.setRequestMethod("PATCH");
                    m24816a(httpURLConnection, abstractC7486m);
                    break;
                default:
                    throw new IllegalStateException("Unknown method type.");
            }
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == -1) {
                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
            }
            if (!((abstractC7486m.m24856f() == 4 || (100 <= responseCode && responseCode < 200) || responseCode == 204 || responseCode == 304) ? false : true)) {
                C7469f c7469f = new C7469f(responseCode, m24815a(httpURLConnection.getHeaderFields()));
                httpURLConnection.disconnect();
                return c7469f;
            }
            try {
                return new C7469f(responseCode, m24815a(httpURLConnection.getHeaderFields()), httpURLConnection.getContentLength(), new a(httpURLConnection));
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a */
    private static List<C7480g> m24815a(Map<String, List<String>> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    arrayList.add(new C7480g(entry.getKey(), it.next()));
                }
            }
        }
        return arrayList;
    }

    /* compiled from: HurlStack.java */
    /* renamed from: com.mbridge.msdk.e.a.a.g$a */
    static class a extends FilterInputStream {

        /* renamed from: a */
        private final HttpURLConnection f19867a;

        a(HttpURLConnection httpURLConnection) {
            super(C7470g.m24818b(httpURLConnection));
            this.f19867a = httpURLConnection;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            super.close();
            this.f19867a.disconnect();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static InputStream m24818b(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getInputStream();
        } catch (IOException unused) {
            return httpURLConnection.getErrorStream();
        }
    }

    /* renamed from: a */
    private void m24816a(HttpURLConnection httpURLConnection, AbstractC7486m<?> abstractC7486m) throws IOException {
        byte[] m24864n = abstractC7486m.m24864n();
        if (m24864n != null) {
            m24817a(httpURLConnection, abstractC7486m, m24864n);
        }
    }

    /* renamed from: a */
    private void m24817a(HttpURLConnection httpURLConnection, AbstractC7486m<?> abstractC7486m, byte[] bArr) throws IOException {
        httpURLConnection.setDoOutput(true);
        if (!httpURLConnection.getRequestProperties().containsKey("Content-Type")) {
            httpURLConnection.setRequestProperty("Content-Type", abstractC7486m.m24863m());
        }
        int length = bArr.length;
        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
        dataOutputStream.write(bArr);
        dataOutputStream.close();
    }
}
