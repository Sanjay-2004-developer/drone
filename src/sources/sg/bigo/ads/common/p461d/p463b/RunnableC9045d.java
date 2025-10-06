package sg.bigo.ads.common.p461d.p463b;

import com.google.common.net.HttpHeaders;
import com.mbridge.msdk.foundation.download.core.IDownloadTask;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.io.RandomAccessFile;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p471l.C9092c;
import sg.bigo.ads.common.p471l.C9100g;
import sg.bigo.ads.common.p471l.p472a.RunnableC9086e;
import sg.bigo.ads.common.p471l.p473b.C9088a;
import sg.bigo.ads.common.p471l.p473b.C9091d;
import sg.bigo.ads.common.p471l.p474c.C9093a;
import sg.bigo.ads.common.p471l.p474c.C9094b;
import sg.bigo.ads.common.p478p.C9111a;
import sg.bigo.ads.common.utils.C9121f;
import sg.bigo.ads.common.utils.C9122g;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.common.d.b.d */
/* loaded from: classes4.dex */
public final class RunnableC9045d implements Runnable {

    /* renamed from: a */
    private final C9042a f26221a;

    /* renamed from: b */
    private InputStream f26222b;

    /* renamed from: c */
    private final File f26223c;

    public RunnableC9045d(C9042a c9042a) {
        this.f26221a = c9042a;
        this.f26223c = new File(c9042a.f26214b.f26171c, C9121f.m30734c(c9042a.f26214b.f26172d));
    }

    /* renamed from: a */
    private void m30339a() {
        boolean z;
        String str = "the download task error and download state is not loading.";
        m30340a("startDownloadTask");
        if (this.f26222b == null) {
            m30341b("downloadStream is null");
            return;
        }
        this.f26221a.f26217e = C9049h.f26231d;
        C9047f.m30342a().m30345a(this.f26221a.f26213a);
        BufferedInputStream bufferedInputStream = new BufferedInputStream(this.f26222b);
        byte[] bArr = new byte[1048576];
        boolean z2 = false;
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(this.f26223c, "rwd");
                try {
                    long j2 = this.f26221a.f26214b.f26174f;
                    randomAccessFile2.seek(j2);
                    C9080a.m30531a(0, 3, IDownloadTask.TAG, this.f26221a.f26213a + " startDownloadTask.");
                    while (true) {
                        if (this.f26221a.f26217e != C9049h.f26231d) {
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
                        this.f26221a.m30324b(j2);
                        C9047f.m30342a().m30345a(this.f26221a.f26213a);
                    }
                    if (z && j2 > 0 && this.f26223c.length() == j2 && this.f26221a.f26217e == C9049h.f26231d) {
                        this.f26223c.renameTo(new File(this.f26221a.f26214b.f26171c, this.f26221a.f26214b.f26172d));
                        this.f26221a.f26217e = C9049h.f26233f;
                        try {
                            C9047f.m30342a().m30345a(this.f26221a.f26213a);
                            m30340a("download is over.");
                            z2 = true;
                        } catch (Exception e2) {
                            e = e2;
                            randomAccessFile = randomAccessFile2;
                            z2 = true;
                            String message = e.getMessage();
                            if (!z2) {
                                if (!C9132q.m30789a((CharSequence) message)) {
                                    str = message;
                                } else if (this.f26221a.f26214b.f26174f <= 0 || this.f26223c.length() <= 0) {
                                    str = "the download file has a invalid size.";
                                } else if (this.f26221a.f26217e == C9049h.f26231d) {
                                    str = "the download stream has not been read completely.";
                                }
                                m30341b("Failed to download due to: ".concat(String.valueOf(str)));
                            }
                            C9122g.m30740a(randomAccessFile);
                            C9122g.m30740a((Closeable) bufferedInputStream);
                            C9122g.m30740a((Closeable) this.f26222b);
                            return;
                        } catch (Throwable th) {
                            th = th;
                            randomAccessFile = randomAccessFile2;
                            z2 = true;
                            if (!z2) {
                                if (!C9132q.m30789a((CharSequence) "")) {
                                    str = "";
                                } else if (this.f26221a.f26214b.f26174f <= 0 || this.f26223c.length() <= 0) {
                                    str = "the download file has a invalid size.";
                                } else if (this.f26221a.f26217e == C9049h.f26231d) {
                                    str = "the download stream has not been read completely.";
                                }
                                m30341b("Failed to download due to: ".concat(str));
                            }
                            C9122g.m30740a(randomAccessFile);
                            C9122g.m30740a((Closeable) bufferedInputStream);
                            C9122g.m30740a((Closeable) this.f26222b);
                            throw th;
                        }
                    }
                    if (!z2) {
                        if (!C9132q.m30789a((CharSequence) "")) {
                            str = "";
                        } else if (this.f26221a.f26214b.f26174f <= 0 || this.f26223c.length() <= 0) {
                            str = "the download file has a invalid size.";
                        } else if (this.f26221a.f26217e == C9049h.f26231d) {
                            str = "the download stream has not been read completely.";
                        }
                        m30341b("Failed to download due to: ".concat(str));
                    }
                    C9122g.m30740a(randomAccessFile2);
                    C9122g.m30740a((Closeable) bufferedInputStream);
                    C9122g.m30740a((Closeable) this.f26222b);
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

    /* renamed from: a */
    private void m30340a(String str) {
        C9080a.m30531a(0, 3, IDownloadTask.TAG, str + ",taskId=" + this.f26221a.f26213a + ", downloadinfo = " + this.f26221a.toString());
    }

    /* renamed from: b */
    private void m30341b(String str) {
        C9080a.m30532a(0, IDownloadTask.TAG, str + " , " + this.f26221a.f26213a + " has a error ! " + this.f26221a.toString());
        this.f26221a.f26218f = str;
        this.f26221a.f26217e = C9049h.f26234g;
        C9047f.m30342a().m30345a(this.f26221a.f26213a);
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        boolean z;
        while (true) {
            C9088a c9088a = new C9088a(C9111a.m30665a(), new C9091d(this.f26221a.f26214b.f26170b), this.f26221a.f26214b.f26184p);
            c9088a.f26403g = RunnableC9086e.m30567h();
            String str2 = "bytes=" + this.f26221a.f26214b.f26174f + "-";
            c9088a.m30581a("Range", str2);
            m30340a("Range = ".concat(String.valueOf(str2)));
            C9092c<C9093a> m30589a = C9100g.m30589a(c9088a);
            if (m30589a.f26408a != null) {
                C9094b m30586a = C9094b.m30586a(m30589a.f26408a.m30585a(HttpHeaders.CONTENT_RANGE));
                long j2 = m30586a != null ? m30586a.f26416b : 0L;
                if (j2 <= 0) {
                    j2 = m30589a.f26408a.m30584a();
                }
                this.f26221a.m30323a(j2);
                this.f26222b = m30589a.f26408a.f26411b;
                this.f26221a.f26214b.f26183o = m30589a.f26408a.m30585a("Content-Type");
                z = true;
                if (!this.f26223c.exists()) {
                    break;
                }
                long j3 = this.f26221a.f26214b.f26174f;
                long j4 = m30586a != null ? m30586a.f26415a : 0L;
                if (j3 > 0 && j3 == j4) {
                    this.f26221a.f26214b.f26182n = true;
                    z = false;
                    break;
                }
                m30340a("Delete tmp file.");
                if (!C9121f.m30728a(this.f26223c)) {
                    m30341b("Failed to delete temp file.");
                    return;
                }
                this.f26221a.m30324b(0L);
                if (j4 <= 0) {
                    break;
                }
                C9122g.m30740a((Closeable) this.f26222b);
                this.f26222b = null;
            } else {
                if (m30589a.f26409b != null) {
                    str = "Failed to request url. Error code: " + m30589a.f26409b.f26427a + ", error msg: " + m30589a.f26409b.getMessage();
                } else {
                    str = "Failed to request url.";
                }
                m30341b(str);
                return;
            }
        }
        if (z && !C9121f.m30736c(this.f26223c)) {
            m30341b("Failed to create temp file.");
            return;
        }
        this.f26221a.f26217e = C9049h.f26230c;
        C9047f.m30342a().m30345a(this.f26221a.f26213a);
        m30339a();
    }
}
