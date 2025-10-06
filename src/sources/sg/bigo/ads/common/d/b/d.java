package sg.bigo.ads.common.d.b;

import com.google.common.net.HttpHeaders;
import com.mbridge.msdk.foundation.download.core.IDownloadTask;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.io.RandomAccessFile;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public final class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final a f18449a;

    /* renamed from: b, reason: collision with root package name */
    private InputStream f18450b;

    /* renamed from: c, reason: collision with root package name */
    private final File f18451c;

    public d(a aVar) {
        this.f18449a = aVar;
        this.f18451c = new File(aVar.f18442b.f18399c, sg.bigo.ads.common.utils.f.c(aVar.f18442b.f18400d));
    }

    private void a() {
        boolean z;
        String str = "the download task error and download state is not loading.";
        a("startDownloadTask");
        if (this.f18450b == null) {
            b("downloadStream is null");
            return;
        }
        this.f18449a.f18445e = h.f18459d;
        f.a().a(this.f18449a.f18441a);
        BufferedInputStream bufferedInputStream = new BufferedInputStream(this.f18450b);
        byte[] bArr = new byte[1048576];
        boolean z2 = false;
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(this.f18451c, "rwd");
                try {
                    long j2 = this.f18449a.f18442b.f18402f;
                    randomAccessFile2.seek(j2);
                    sg.bigo.ads.common.k.a.a(0, 3, IDownloadTask.TAG, this.f18449a.f18441a + " startDownloadTask.");
                    while (true) {
                        if (this.f18449a.f18445e != h.f18459d) {
                            z = false;
                            break;
                        }
                        int read = bufferedInputStream.read(bArr, 0, 1048576);
                        if (read == -1) {
                            z = true;
                            break;
                        }
                        randomAccessFile2.write(bArr, 0, read);
                        j2 += read;
                        this.f18449a.b(j2);
                        f.a().a(this.f18449a.f18441a);
                    }
                    if (z && j2 > 0 && this.f18451c.length() == j2 && this.f18449a.f18445e == h.f18459d) {
                        this.f18451c.renameTo(new File(this.f18449a.f18442b.f18399c, this.f18449a.f18442b.f18400d));
                        this.f18449a.f18445e = h.f18461f;
                        try {
                            f.a().a(this.f18449a.f18441a);
                            a("download is over.");
                            z2 = true;
                        } catch (Exception e2) {
                            e = e2;
                            randomAccessFile = randomAccessFile2;
                            z2 = true;
                            String message = e.getMessage();
                            if (!z2) {
                                if (!q.a((CharSequence) message)) {
                                    str = message;
                                } else if (this.f18449a.f18442b.f18402f <= 0 || this.f18451c.length() <= 0) {
                                    str = "the download file has a invalid size.";
                                } else if (this.f18449a.f18445e == h.f18459d) {
                                    str = "the download stream has not been read completely.";
                                }
                                b("Failed to download due to: ".concat(String.valueOf(str)));
                            }
                            sg.bigo.ads.common.utils.g.a(randomAccessFile);
                            sg.bigo.ads.common.utils.g.a((Closeable) bufferedInputStream);
                            sg.bigo.ads.common.utils.g.a((Closeable) this.f18450b);
                            return;
                        } catch (Throwable th) {
                            th = th;
                            randomAccessFile = randomAccessFile2;
                            z2 = true;
                            if (!z2) {
                                if (!q.a((CharSequence) "")) {
                                    str = "";
                                } else if (this.f18449a.f18442b.f18402f <= 0 || this.f18451c.length() <= 0) {
                                    str = "the download file has a invalid size.";
                                } else if (this.f18449a.f18445e == h.f18459d) {
                                    str = "the download stream has not been read completely.";
                                }
                                b("Failed to download due to: ".concat(str));
                            }
                            sg.bigo.ads.common.utils.g.a(randomAccessFile);
                            sg.bigo.ads.common.utils.g.a((Closeable) bufferedInputStream);
                            sg.bigo.ads.common.utils.g.a((Closeable) this.f18450b);
                            throw th;
                        }
                    }
                    if (!z2) {
                        if (!q.a((CharSequence) "")) {
                            str = "";
                        } else if (this.f18449a.f18442b.f18402f <= 0 || this.f18451c.length() <= 0) {
                            str = "the download file has a invalid size.";
                        } else if (this.f18449a.f18445e == h.f18459d) {
                            str = "the download stream has not been read completely.";
                        }
                        b("Failed to download due to: ".concat(str));
                    }
                    sg.bigo.ads.common.utils.g.a(randomAccessFile2);
                    sg.bigo.ads.common.utils.g.a((Closeable) bufferedInputStream);
                    sg.bigo.ads.common.utils.g.a((Closeable) this.f18450b);
                } catch (Exception e3) {
                    e = e3;
                    randomAccessFile = randomAccessFile2;
                } catch (Throwable th2) {
                    th = th2;
                    randomAccessFile = randomAccessFile2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    private void a(String str) {
        sg.bigo.ads.common.k.a.a(0, 3, IDownloadTask.TAG, str + ",taskId=" + this.f18449a.f18441a + ", downloadinfo = " + this.f18449a.toString());
    }

    private void b(String str) {
        sg.bigo.ads.common.k.a.a(0, IDownloadTask.TAG, str + " , " + this.f18449a.f18441a + " has a error ! " + this.f18449a.toString());
        this.f18449a.f18446f = str;
        this.f18449a.f18445e = h.f18462g;
        f.a().a(this.f18449a.f18441a);
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        boolean z;
        while (true) {
            sg.bigo.ads.common.l.b.a aVar = new sg.bigo.ads.common.l.b.a(sg.bigo.ads.common.p.a.a(), new sg.bigo.ads.common.l.b.d(this.f18449a.f18442b.f18398b), this.f18449a.f18442b.f18412p);
            aVar.f18631g = sg.bigo.ads.common.l.a.e.h();
            String str2 = "bytes=" + this.f18449a.f18442b.f18402f + "-";
            aVar.a("Range", str2);
            a("Range = ".concat(String.valueOf(str2)));
            sg.bigo.ads.common.l.c<sg.bigo.ads.common.l.c.a> a2 = sg.bigo.ads.common.l.g.a(aVar);
            if (a2.f18636a != null) {
                sg.bigo.ads.common.l.c.b a3 = sg.bigo.ads.common.l.c.b.a(a2.f18636a.a(HttpHeaders.CONTENT_RANGE));
                long j2 = a3 != null ? a3.f18644b : 0L;
                if (j2 <= 0) {
                    j2 = a2.f18636a.a();
                }
                this.f18449a.a(j2);
                this.f18450b = a2.f18636a.f18639b;
                this.f18449a.f18442b.f18411o = a2.f18636a.a("Content-Type");
                z = true;
                if (!this.f18451c.exists()) {
                    break;
                }
                long j3 = this.f18449a.f18442b.f18402f;
                long j4 = a3 != null ? a3.f18643a : 0L;
                if (j3 > 0 && j3 == j4) {
                    this.f18449a.f18442b.f18410n = true;
                    z = false;
                    break;
                }
                a("Delete tmp file.");
                if (!sg.bigo.ads.common.utils.f.a(this.f18451c)) {
                    b("Failed to delete temp file.");
                    return;
                }
                this.f18449a.b(0L);
                if (j4 <= 0) {
                    break;
                }
                sg.bigo.ads.common.utils.g.a((Closeable) this.f18450b);
                this.f18450b = null;
            } else {
                if (a2.f18637b != null) {
                    str = "Failed to request url. Error code: " + a2.f18637b.f18655a + ", error msg: " + a2.f18637b.getMessage();
                } else {
                    str = "Failed to request url.";
                }
                b(str);
                return;
            }
        }
        if (z && !sg.bigo.ads.common.utils.f.c(this.f18451c)) {
            b("Failed to create temp file.");
            return;
        }
        this.f18449a.f18445e = h.f18458c;
        f.a().a(this.f18449a.f18441a);
        a();
    }
}
