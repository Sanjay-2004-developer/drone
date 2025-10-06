package com.adcolony.sdk;

import android.content.Context;
import com.adcolony.sdk.e0;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.common.net.HttpHeaders;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.ui.AdActivity;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.zip.DataFormatException;

/* loaded from: classes.dex */
class s implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private HttpURLConnection f611a;

    /* renamed from: b, reason: collision with root package name */
    private InputStream f612b;

    /* renamed from: c, reason: collision with root package name */
    private h0 f613c;

    /* renamed from: d, reason: collision with root package name */
    private a f614d;

    /* renamed from: f, reason: collision with root package name */
    private String f616f;

    /* renamed from: i, reason: collision with root package name */
    private Map<String, List<String>> f619i;

    /* renamed from: n, reason: collision with root package name */
    boolean f624n;

    /* renamed from: o, reason: collision with root package name */
    int f625o;

    /* renamed from: p, reason: collision with root package name */
    int f626p;

    /* renamed from: e, reason: collision with root package name */
    private g f615e = null;

    /* renamed from: g, reason: collision with root package name */
    private int f617g = 0;

    /* renamed from: h, reason: collision with root package name */
    private boolean f618h = false;

    /* renamed from: j, reason: collision with root package name */
    private String f620j = "";

    /* renamed from: k, reason: collision with root package name */
    private String f621k = "";

    /* renamed from: l, reason: collision with root package name */
    String f622l = "";

    /* renamed from: m, reason: collision with root package name */
    String f623m = "";

    interface a {
        void a(s sVar, h0 h0Var, Map<String, List<String>> map);
    }

    s(h0 h0Var, a aVar) {
        this.f613c = h0Var;
        this.f614d = aVar;
    }

    private void a(InputStream inputStream, OutputStream outputStream) throws Exception {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int read = bufferedInputStream.read(bArr, 0, 4096);
                    if (read == -1) {
                        String str = C.UTF8_NAME;
                        String str2 = this.f616f;
                        if (str2 != null && !str2.isEmpty()) {
                            str = this.f616f;
                        }
                        if (outputStream instanceof ByteArrayOutputStream) {
                            String headerField = this.f611a.getHeaderField("Content-Type");
                            if (this.f615e == null || headerField == null || !headerField.contains("application/octet-stream") || ((ByteArrayOutputStream) outputStream).size() == 0) {
                                this.f623m = ((ByteArrayOutputStream) outputStream).toString(str);
                            } else {
                                this.f623m = this.f615e.b(((ByteArrayOutputStream) outputStream).toByteArray());
                            }
                        }
                        bufferedInputStream.close();
                        if (inputStream != null) {
                            return;
                        } else {
                            return;
                        }
                    }
                    int i2 = this.f625o + read;
                    this.f625o = i2;
                    if (this.f618h && i2 > this.f617g) {
                        throw new Exception("Data exceeds expected maximum (" + this.f625o + "/" + this.f617g + "): " + this.f611a.getURL().toString());
                    }
                    outputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } finally {
            if (outputStream != null) {
                outputStream.close();
            }
            if (inputStream != null) {
                inputStream.close();
            }
        }
    }

    private boolean c() throws IOException {
        f1 a2 = this.f613c.a();
        String h2 = c0.h(a2, "content_type");
        String h3 = c0.h(a2, AppLovinEventTypes.USER_VIEWED_CONTENT);
        f1 n2 = a2.n("dictionaries");
        f1 n3 = a2.n("dictionaries_mapping");
        this.f622l = c0.h(a2, "url");
        if (n2 != null) {
            g.a(n2.f());
        }
        if (com.adcolony.sdk.a.b().H() && n3 != null) {
            this.f615e = g.a(c0.i(n3, AdActivity.REQUEST_KEY_EXTRA), c0.i(n3, com.ironsource.mediationsdk.utils.n.Y1));
        }
        String h4 = c0.h(a2, "user_agent");
        int a3 = c0.a(a2, "read_timeout", 60000);
        int a4 = c0.a(a2, "connect_timeout", 60000);
        boolean b2 = c0.b(a2, "no_redirect");
        this.f622l = c0.h(a2, "url");
        this.f620j = c0.h(a2, "filepath");
        StringBuilder sb = new StringBuilder();
        sb.append(com.adcolony.sdk.a.b().z().d());
        String str = this.f620j;
        sb.append(str.substring(str.lastIndexOf("/") + 1));
        this.f621k = sb.toString();
        this.f616f = c0.h(a2, "encoding");
        int a5 = c0.a(a2, "max_size", 0);
        this.f617g = a5;
        this.f618h = a5 != 0;
        this.f625o = 0;
        this.f612b = null;
        this.f611a = null;
        this.f619i = null;
        if (!this.f622l.startsWith(AdPayload.FILE_SCHEME)) {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f622l).openConnection();
            this.f611a = httpURLConnection;
            httpURLConnection.setReadTimeout(a3);
            this.f611a.setConnectTimeout(a4);
            this.f611a.setInstanceFollowRedirects(!b2);
            if (h4 != null && !h4.equals("")) {
                this.f611a.setRequestProperty("User-Agent", h4);
            }
            if (this.f615e != null) {
                this.f611a.setRequestProperty("Content-Type", "application/octet-stream");
                this.f611a.setRequestProperty("Req-Dict-Id", this.f615e.b());
                this.f611a.setRequestProperty("Resp-Dict-Id", this.f615e.c());
            } else {
                this.f611a.setRequestProperty(HttpHeaders.ACCEPT_CHARSET, h.f410a.name());
                if (!h2.equals("")) {
                    this.f611a.setRequestProperty("Content-Type", h2);
                }
            }
            if (this.f613c.b().equals("WebServices.post")) {
                this.f611a.setDoOutput(true);
                g gVar = this.f615e;
                if (gVar != null) {
                    byte[] a6 = gVar.a(h3);
                    this.f611a.setFixedLengthStreamingMode(a6.length);
                    this.f611a.getOutputStream().write(a6);
                    this.f611a.getOutputStream().flush();
                } else {
                    this.f611a.setFixedLengthStreamingMode(h3.getBytes(h.f410a).length);
                    new PrintStream(this.f611a.getOutputStream()).print(h3);
                }
            }
        } else if (this.f622l.startsWith("file:///android_asset/")) {
            Context a7 = com.adcolony.sdk.a.a();
            if (a7 != null) {
                this.f612b = a7.getAssets().open(this.f622l.substring(22));
            }
        } else {
            this.f612b = new FileInputStream(this.f622l.substring(7));
        }
        return (this.f611a == null && this.f612b == null) ? false : true;
    }

    private void d() throws Exception {
        OutputStream outputStream;
        String b2 = this.f613c.b();
        if (this.f612b != null) {
            outputStream = this.f620j.length() == 0 ? new ByteArrayOutputStream(4096) : new FileOutputStream(new File(this.f620j).getAbsolutePath());
        } else if (b2.equals("WebServices.download")) {
            this.f612b = this.f611a.getInputStream();
            outputStream = new FileOutputStream(this.f621k);
        } else if (b2.equals("WebServices.get")) {
            this.f612b = this.f611a.getInputStream();
            outputStream = new ByteArrayOutputStream(4096);
        } else if (b2.equals("WebServices.post")) {
            this.f611a.connect();
            this.f612b = (this.f611a.getResponseCode() < 200 || this.f611a.getResponseCode() > 299) ? this.f611a.getErrorStream() : this.f611a.getInputStream();
            outputStream = new ByteArrayOutputStream(4096);
        } else {
            outputStream = null;
        }
        HttpURLConnection httpURLConnection = this.f611a;
        if (httpURLConnection != null) {
            this.f626p = httpURLConnection.getResponseCode();
            this.f619i = this.f611a.getHeaderFields();
        }
        a(this.f612b, outputStream);
    }

    h0 b() {
        return this.f613c;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z;
        boolean z2 = false;
        this.f624n = false;
        try {
            if (c()) {
                d();
                if (this.f613c.b().equals("WebServices.post") && this.f626p != 200) {
                    z = false;
                    this.f624n = z;
                }
                z = true;
                this.f624n = z;
            }
        } catch (AssertionError e2) {
            new e0.a().a("okhttp error: ").a(e2.toString()).a(e0.f365h);
            e2.printStackTrace();
        } catch (IllegalArgumentException e3) {
            new e0.a().a("Exception, possibly response encoded with different dictionary: ").a(e3.toString()).a(e0.f366i);
            e3.printStackTrace();
        } catch (IllegalStateException e4) {
            new e0.a().a("okhttp error: ").a(e4.toString()).a(e0.f365h);
            e4.printStackTrace();
        } catch (MalformedURLException e5) {
            new e0.a().a("MalformedURLException: ").a(e5.toString()).a(e0.f366i);
            this.f624n = true;
        } catch (IOException e6) {
            new e0.a().a("Download of ").a(this.f622l).a(" failed: ").a(e6.toString()).a(e0.f364g);
            int i2 = this.f626p;
            if (i2 == 0) {
                i2 = 504;
            }
            this.f626p = i2;
        } catch (Exception e7) {
            new e0.a().a("Exception: ").a(e7.toString()).a(e0.f365h);
            e7.printStackTrace();
        } catch (OutOfMemoryError unused) {
            new e0.a().a("Out of memory error - disabling AdColony. (").a(this.f625o).a("/").a(this.f617g).a("): " + this.f622l).a(e0.f365h);
            com.adcolony.sdk.a.b().b(true);
        } catch (DataFormatException e8) {
            new e0.a().a("Exception, possibly trying to decompress plain response: ").a(e8.toString()).a(e0.f366i);
            e8.printStackTrace();
        }
        z2 = true;
        if (z2) {
            if (this.f613c.b().equals("WebServices.download")) {
                a(this.f621k, this.f620j);
            }
            this.f614d.a(this, this.f613c, this.f619i);
        }
    }

    private void a(String str, String str2) {
        try {
            String substring = str2.substring(0, str2.lastIndexOf("/") + 1);
            if (str2.equals("") || substring.equals(com.adcolony.sdk.a.b().z().d()) || new File(str).renameTo(new File(str2))) {
                return;
            }
            new e0.a().a("Moving of ").a(str).a(" failed.").a(e0.f364g);
        } catch (Exception e2) {
            new e0.a().a("Exception: ").a(e2.toString()).a(e0.f365h);
            e2.printStackTrace();
        }
    }
}
