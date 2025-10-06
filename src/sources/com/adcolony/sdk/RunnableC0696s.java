package com.adcolony.sdk;

import android.content.Context;
import com.adcolony.sdk.C0666e0;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.common.net.HttpHeaders;
import com.ironsource.mediationsdk.utils.C7152n;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.p424ui.AdActivity;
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

/* renamed from: com.adcolony.sdk.s */
/* loaded from: classes.dex */
class RunnableC0696s implements Runnable {

    /* renamed from: a */
    private HttpURLConnection f754a;

    /* renamed from: b */
    private InputStream f755b;

    /* renamed from: c */
    private C0675h0 f756c;

    /* renamed from: d */
    private a f757d;

    /* renamed from: f */
    private String f759f;

    /* renamed from: i */
    private Map<String, List<String>> f762i;

    /* renamed from: n */
    boolean f767n;

    /* renamed from: o */
    int f768o;

    /* renamed from: p */
    int f769p;

    /* renamed from: e */
    private C0671g f758e = null;

    /* renamed from: g */
    private int f760g = 0;

    /* renamed from: h */
    private boolean f761h = false;

    /* renamed from: j */
    private String f763j = "";

    /* renamed from: k */
    private String f764k = "";

    /* renamed from: l */
    String f765l = "";

    /* renamed from: m */
    String f766m = "";

    /* renamed from: com.adcolony.sdk.s$a */
    interface a {
        /* renamed from: a */
        void mo679a(RunnableC0696s runnableC0696s, C0675h0 c0675h0, Map<String, List<String>> map);
    }

    RunnableC0696s(C0675h0 c0675h0, a aVar) {
        this.f756c = c0675h0;
        this.f757d = aVar;
    }

    /* renamed from: a */
    private void m871a(InputStream inputStream, OutputStream outputStream) throws Exception {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int read = bufferedInputStream.read(bArr, 0, 4096);
                    if (read == -1) {
                        String str = C7963C.UTF8_NAME;
                        String str2 = this.f759f;
                        if (str2 != null && !str2.isEmpty()) {
                            str = this.f759f;
                        }
                        if (outputStream instanceof ByteArrayOutputStream) {
                            String headerField = this.f754a.getHeaderField("Content-Type");
                            if (this.f758e == null || headerField == null || !headerField.contains("application/octet-stream") || ((ByteArrayOutputStream) outputStream).size() == 0) {
                                this.f766m = ((ByteArrayOutputStream) outputStream).toString(str);
                            } else {
                                this.f766m = this.f758e.m504b(((ByteArrayOutputStream) outputStream).toByteArray());
                            }
                        }
                        bufferedInputStream.close();
                        if (inputStream != null) {
                            return;
                        } else {
                            return;
                        }
                    }
                    int i2 = this.f768o + read;
                    this.f768o = i2;
                    if (this.f761h && i2 > this.f760g) {
                        throw new Exception("Data exceeds expected maximum (" + this.f768o + "/" + this.f760g + "): " + this.f754a.getURL().toString());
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

    /* renamed from: c */
    private boolean m873c() throws IOException {
        C0670f1 m537a = this.f756c.m537a();
        String m337h = C0660c0.m337h(m537a, "content_type");
        String m337h2 = C0660c0.m337h(m537a, AppLovinEventTypes.USER_VIEWED_CONTENT);
        C0670f1 m491n = m537a.m491n("dictionaries");
        C0670f1 m491n2 = m537a.m491n("dictionaries_mapping");
        this.f765l = C0660c0.m337h(m537a, "url");
        if (m491n != null) {
            C0671g.m498a(m491n.m482f());
        }
        if (C0653a.m159b().m628H() && m491n2 != null) {
            this.f758e = C0671g.m496a(C0660c0.m338i(m491n2, AdActivity.REQUEST_KEY_EXTRA), C0660c0.m338i(m491n2, C7152n.f16851Y1));
        }
        String m337h3 = C0660c0.m337h(m537a, "user_agent");
        int m307a = C0660c0.m307a(m537a, "read_timeout", 60000);
        int m307a2 = C0660c0.m307a(m537a, "connect_timeout", 60000);
        boolean m326b = C0660c0.m326b(m537a, "no_redirect");
        this.f765l = C0660c0.m337h(m537a, "url");
        this.f763j = C0660c0.m337h(m537a, "filepath");
        StringBuilder sb = new StringBuilder();
        sb.append(C0653a.m159b().m675z().m960d());
        String str = this.f763j;
        sb.append(str.substring(str.lastIndexOf("/") + 1));
        this.f764k = sb.toString();
        this.f759f = C0660c0.m337h(m537a, "encoding");
        int m307a3 = C0660c0.m307a(m537a, "max_size", 0);
        this.f760g = m307a3;
        this.f761h = m307a3 != 0;
        this.f768o = 0;
        this.f755b = null;
        this.f754a = null;
        this.f762i = null;
        if (!this.f765l.startsWith(AdPayload.FILE_SCHEME)) {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f765l).openConnection();
            this.f754a = httpURLConnection;
            httpURLConnection.setReadTimeout(m307a);
            this.f754a.setConnectTimeout(m307a2);
            this.f754a.setInstanceFollowRedirects(!m326b);
            if (m337h3 != null && !m337h3.equals("")) {
                this.f754a.setRequestProperty("User-Agent", m337h3);
            }
            if (this.f758e != null) {
                this.f754a.setRequestProperty("Content-Type", "application/octet-stream");
                this.f754a.setRequestProperty("Req-Dict-Id", this.f758e.m503b());
                this.f754a.setRequestProperty("Resp-Dict-Id", this.f758e.m505c());
            } else {
                this.f754a.setRequestProperty(HttpHeaders.ACCEPT_CHARSET, C0674h.f508a.name());
                if (!m337h.equals("")) {
                    this.f754a.setRequestProperty("Content-Type", m337h);
                }
            }
            if (this.f756c.m539b().equals("WebServices.post")) {
                this.f754a.setDoOutput(true);
                C0671g c0671g = this.f758e;
                if (c0671g != null) {
                    byte[] m501a = c0671g.m501a(m337h2);
                    this.f754a.setFixedLengthStreamingMode(m501a.length);
                    this.f754a.getOutputStream().write(m501a);
                    this.f754a.getOutputStream().flush();
                } else {
                    this.f754a.setFixedLengthStreamingMode(m337h2.getBytes(C0674h.f508a).length);
                    new PrintStream(this.f754a.getOutputStream()).print(m337h2);
                }
            }
        } else if (this.f765l.startsWith("file:///android_asset/")) {
            Context m152a = C0653a.m152a();
            if (m152a != null) {
                this.f755b = m152a.getAssets().open(this.f765l.substring(22));
            }
        } else {
            this.f755b = new FileInputStream(this.f765l.substring(7));
        }
        return (this.f754a == null && this.f755b == null) ? false : true;
    }

    /* renamed from: d */
    private void m874d() throws Exception {
        OutputStream outputStream;
        String m539b = this.f756c.m539b();
        if (this.f755b != null) {
            outputStream = this.f763j.length() == 0 ? new ByteArrayOutputStream(4096) : new FileOutputStream(new File(this.f763j).getAbsolutePath());
        } else if (m539b.equals("WebServices.download")) {
            this.f755b = this.f754a.getInputStream();
            outputStream = new FileOutputStream(this.f764k);
        } else if (m539b.equals("WebServices.get")) {
            this.f755b = this.f754a.getInputStream();
            outputStream = new ByteArrayOutputStream(4096);
        } else if (m539b.equals("WebServices.post")) {
            this.f754a.connect();
            this.f755b = (this.f754a.getResponseCode() < 200 || this.f754a.getResponseCode() > 299) ? this.f754a.getErrorStream() : this.f754a.getInputStream();
            outputStream = new ByteArrayOutputStream(4096);
        } else {
            outputStream = null;
        }
        HttpURLConnection httpURLConnection = this.f754a;
        if (httpURLConnection != null) {
            this.f769p = httpURLConnection.getResponseCode();
            this.f762i = this.f754a.getHeaderFields();
        }
        m871a(this.f755b, outputStream);
    }

    /* renamed from: b */
    C0675h0 m875b() {
        return this.f756c;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z;
        boolean z2 = false;
        this.f767n = false;
        try {
            if (m873c()) {
                m874d();
                if (this.f756c.m539b().equals("WebServices.post") && this.f769p != 200) {
                    z = false;
                    this.f767n = z;
                }
                z = true;
                this.f767n = z;
            }
        } catch (AssertionError e2) {
            new C0666e0.a().m427a("okhttp error: ").m427a(e2.toString()).m428a(C0666e0.f463h);
            e2.printStackTrace();
        } catch (IllegalArgumentException e3) {
            new C0666e0.a().m427a("Exception, possibly response encoded with different dictionary: ").m427a(e3.toString()).m428a(C0666e0.f464i);
            e3.printStackTrace();
        } catch (IllegalStateException e4) {
            new C0666e0.a().m427a("okhttp error: ").m427a(e4.toString()).m428a(C0666e0.f463h);
            e4.printStackTrace();
        } catch (MalformedURLException e5) {
            new C0666e0.a().m427a("MalformedURLException: ").m427a(e5.toString()).m428a(C0666e0.f464i);
            this.f767n = true;
        } catch (IOException e6) {
            new C0666e0.a().m427a("Download of ").m427a(this.f765l).m427a(" failed: ").m427a(e6.toString()).m428a(C0666e0.f462g);
            int i2 = this.f769p;
            if (i2 == 0) {
                i2 = 504;
            }
            this.f769p = i2;
        } catch (Exception e7) {
            new C0666e0.a().m427a("Exception: ").m427a(e7.toString()).m428a(C0666e0.f463h);
            e7.printStackTrace();
        } catch (OutOfMemoryError unused) {
            new C0666e0.a().m427a("Out of memory error - disabling AdColony. (").m425a(this.f768o).m427a("/").m425a(this.f760g).m427a("): " + this.f765l).m428a(C0666e0.f463h);
            C0653a.m159b().m646b(true);
        } catch (DataFormatException e8) {
            new C0666e0.a().m427a("Exception, possibly trying to decompress plain response: ").m427a(e8.toString()).m428a(C0666e0.f464i);
            e8.printStackTrace();
        }
        z2 = true;
        if (z2) {
            if (this.f756c.m539b().equals("WebServices.download")) {
                m872a(this.f764k, this.f763j);
            }
            this.f757d.mo679a(this, this.f756c, this.f762i);
        }
    }

    /* renamed from: a */
    private void m872a(String str, String str2) {
        try {
            String substring = str2.substring(0, str2.lastIndexOf("/") + 1);
            if (str2.equals("") || substring.equals(C0653a.m159b().m675z().m960d()) || new File(str).renameTo(new File(str2))) {
                return;
            }
            new C0666e0.a().m427a("Moving of ").m427a(str).m427a(" failed.").m428a(C0666e0.f462g);
        } catch (Exception e2) {
            new C0666e0.a().m427a("Exception: ").m427a(e2.toString()).m428a(C0666e0.f463h);
            e2.printStackTrace();
        }
    }
}
