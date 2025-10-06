package com.apm.insight.k;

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

/* loaded from: classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private final String f1140a;

    /* renamed from: b, reason: collision with root package name */
    private HttpURLConnection f1141b;

    /* renamed from: c, reason: collision with root package name */
    private String f1142c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f1143d;

    /* renamed from: e, reason: collision with root package name */
    private f f1144e;

    /* renamed from: f, reason: collision with root package name */
    private m f1145f;

    public j(String str, String str2, boolean z) {
        this.f1142c = str2;
        this.f1143d = z;
        String str3 = "AAA" + System.currentTimeMillis() + "AAA";
        this.f1140a = str3;
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        this.f1141b = httpURLConnection;
        httpURLConnection.setUseCaches(false);
        this.f1141b.setDoOutput(true);
        this.f1141b.setDoInput(true);
        this.f1141b.setRequestMethod("POST");
        this.f1141b.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + str3);
        if (!z) {
            this.f1144e = new f(this.f1141b.getOutputStream());
        } else {
            this.f1141b.setRequestProperty(HttpHeaders.CONTENT_ENCODING, "gzip");
            this.f1145f = new m(this.f1141b.getOutputStream());
        }
    }

    public String a() {
        ArrayList arrayList = new ArrayList();
        byte[] bytes = ("\r\n--" + this.f1140a + "--\r\n").getBytes();
        if (this.f1143d) {
            this.f1145f.write(bytes);
            this.f1145f.b();
            this.f1145f.a();
        } else {
            this.f1144e.write(bytes);
            this.f1144e.flush();
            this.f1144e.a();
        }
        int responseCode = this.f1141b.getResponseCode();
        if (responseCode != 200) {
            throw new IOException("Server returned non-OK status: " + responseCode);
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f1141b.getInputStream()));
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                break;
            }
            arrayList.add(readLine);
        }
        bufferedReader.close();
        this.f1141b.disconnect();
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
        }
        return sb.toString();
    }

    public void a(String str, File file, Map<String, String> map) {
        String name = file.getName();
        StringBuilder sb = new StringBuilder("--");
        sb.append(this.f1140a);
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
        if (this.f1143d) {
            this.f1145f.write(sb.toString().getBytes());
        } else {
            this.f1144e.write(sb.toString().getBytes());
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[8192];
        while (true) {
            int read = fileInputStream.read(bArr);
            if (read == -1) {
                break;
            } else if (this.f1143d) {
                this.f1145f.write(bArr, 0, read);
            } else {
                this.f1144e.write(bArr, 0, read);
            }
        }
        fileInputStream.close();
        if (this.f1143d) {
            this.f1145f.write("\r\n".getBytes());
        } else {
            this.f1144e.write("\r\n".getBytes());
            this.f1144e.flush();
        }
    }

    public void a(String str, String str2) {
        a(str, str2, false);
    }

    public void a(String str, String str2, boolean z) {
        StringBuilder sb = new StringBuilder("--");
        sb.append(this.f1140a);
        sb.append("\r\nContent-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"\r\nContent-Type: text/plain; charset=");
        sb.append(this.f1142c);
        sb.append("\r\n\r\n");
        try {
            if (this.f1143d) {
                this.f1145f.write(sb.toString().getBytes());
            } else {
                this.f1144e.write(sb.toString().getBytes());
            }
        } catch (IOException unused) {
        }
        byte[] bytes = str2.getBytes();
        if (z) {
            bytes = com.apm.insight.i.i().getEncryptImpl().a(bytes);
        }
        try {
            if (this.f1143d) {
                this.f1145f.write(bytes);
                this.f1145f.write("\r\n".getBytes());
            } else {
                this.f1144e.write(bytes);
                this.f1144e.write("\r\n".getBytes());
            }
        } catch (IOException unused2) {
        }
    }

    public void a(String str, File... fileArr) {
        StringBuilder sb = new StringBuilder("--");
        sb.append(this.f1140a);
        sb.append("\r\nContent-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"; filename=\"");
        sb.append(str);
        sb.append("\"\r\nContent-Transfer-Encoding: binary\r\n\r\n");
        if (this.f1143d) {
            this.f1145f.write(sb.toString().getBytes());
        } else {
            this.f1144e.write(sb.toString().getBytes());
        }
        com.apm.insight.l.i.a(this.f1143d ? this.f1145f : this.f1144e, fileArr);
        if (this.f1143d) {
            this.f1145f.write("\r\n".getBytes());
        } else {
            this.f1144e.write("\r\n".getBytes());
            this.f1144e.flush();
        }
    }
}
