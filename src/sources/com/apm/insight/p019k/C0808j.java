package com.apm.insight.p019k;

import com.apm.insight.C0790i;
import com.apm.insight.p020l.C0820i;
import com.google.common.net.HttpHeaders;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.apm.insight.k.j */
/* loaded from: classes.dex */
public class C0808j {

    /* renamed from: a */
    private final String f1303a;

    /* renamed from: b */
    private HttpURLConnection f1304b;

    /* renamed from: c */
    private String f1305c;

    /* renamed from: d */
    private boolean f1306d;

    /* renamed from: e */
    private C0804f f1307e;

    /* renamed from: f */
    private C0811m f1308f;

    public C0808j(String str, String str2, boolean z) {
        this.f1305c = str2;
        this.f1306d = z;
        String str3 = "AAA" + System.currentTimeMillis() + "AAA";
        this.f1303a = str3;
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        this.f1304b = httpURLConnection;
        httpURLConnection.setUseCaches(false);
        this.f1304b.setDoOutput(true);
        this.f1304b.setDoInput(true);
        this.f1304b.setRequestMethod("POST");
        this.f1304b.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + str3);
        if (!z) {
            this.f1307e = new C0804f(this.f1304b.getOutputStream());
        } else {
            this.f1304b.setRequestProperty(HttpHeaders.CONTENT_ENCODING, "gzip");
            this.f1308f = new C0811m(this.f1304b.getOutputStream());
        }
    }

    /* renamed from: a */
    public String m1603a() {
        ArrayList arrayList = new ArrayList();
        byte[] bytes = ("\r\n--" + this.f1303a + "--\r\n").getBytes();
        if (this.f1306d) {
            this.f1308f.write(bytes);
            this.f1308f.m1621b();
            this.f1308f.m1620a();
        } else {
            this.f1307e.write(bytes);
            this.f1307e.flush();
            this.f1307e.m1585a();
        }
        int responseCode = this.f1304b.getResponseCode();
        if (responseCode != 200) {
            throw new IOException("Server returned non-OK status: " + responseCode);
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f1304b.getInputStream()));
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                break;
            }
            arrayList.add(readLine);
        }
        bufferedReader.close();
        this.f1304b.disconnect();
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
        }
        return sb.toString();
    }

    /* renamed from: a */
    public void m1604a(String str, File file, Map<String, String> map) {
        String name = file.getName();
        StringBuilder sb = new StringBuilder("--");
        sb.append(this.f1303a);
        sb.append("\r\nContent-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"; filename=\"");
        sb.append(name);
        sb.append("\"");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append("; ");
            sb.append(entry.getKey());
            sb.append("=\"");
            sb.append(entry.getValue());
            sb.append("\"");
        }
        sb.append("\r\nContent-Transfer-Encoding: binary\r\n\r\n");
        if (this.f1306d) {
            this.f1308f.write(sb.toString().getBytes());
        } else {
            this.f1307e.write(sb.toString().getBytes());
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[8192];
        while (true) {
            int read = fileInputStream.read(bArr);
            if (read == -1) {
                break;
            } else if (this.f1306d) {
                this.f1308f.write(bArr, 0, read);
            } else {
                this.f1307e.write(bArr, 0, read);
            }
        }
        fileInputStream.close();
        if (this.f1306d) {
            this.f1308f.write("\r\n".getBytes());
        } else {
            this.f1307e.write("\r\n".getBytes());
            this.f1307e.flush();
        }
    }

    /* renamed from: a */
    public void m1605a(String str, String str2) {
        m1606a(str, str2, false);
    }

    /* renamed from: a */
    public void m1606a(String str, String str2, boolean z) {
        StringBuilder sb = new StringBuilder("--");
        sb.append(this.f1303a);
        sb.append("\r\nContent-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"\r\nContent-Type: text/plain; charset=");
        sb.append(this.f1305c);
        sb.append("\r\n\r\n");
        try {
            if (this.f1306d) {
                this.f1308f.write(sb.toString().getBytes());
            } else {
                this.f1307e.write(sb.toString().getBytes());
            }
        } catch (IOException unused) {
        }
        byte[] bytes = str2.getBytes();
        if (z) {
            bytes = C0790i.m1488i().getEncryptImpl().mo1273a(bytes);
        }
        try {
            if (this.f1306d) {
                this.f1308f.write(bytes);
                this.f1308f.write("\r\n".getBytes());
            } else {
                this.f1307e.write(bytes);
                this.f1307e.write("\r\n".getBytes());
            }
        } catch (IOException unused2) {
        }
    }

    /* renamed from: a */
    public void m1607a(String str, File... fileArr) {
        StringBuilder sb = new StringBuilder("--");
        sb.append(this.f1303a);
        sb.append("\r\nContent-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"; filename=\"");
        sb.append(str);
        sb.append("\"\r\nContent-Transfer-Encoding: binary\r\n\r\n");
        if (this.f1306d) {
            this.f1308f.write(sb.toString().getBytes());
        } else {
            this.f1307e.write(sb.toString().getBytes());
        }
        C0820i.m1676a(this.f1306d ? this.f1308f : this.f1307e, fileArr);
        if (this.f1306d) {
            this.f1308f.write("\r\n".getBytes());
        } else {
            this.f1307e.write("\r\n".getBytes());
            this.f1307e.flush();
        }
    }
}
