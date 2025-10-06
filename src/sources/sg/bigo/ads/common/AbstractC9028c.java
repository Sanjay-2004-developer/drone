package sg.bigo.ads.common;

import android.content.Context;
import android.os.Parcel;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9122g;
import sg.bigo.ads.common.utils.C9130o;

/* renamed from: sg.bigo.ads.common.c */
/* loaded from: classes4.dex */
public abstract class AbstractC9028c implements InterfaceC9038d {

    /* renamed from: b */
    public final Context f26127b;

    /* renamed from: a */
    private final Runnable f26126a = new Runnable() { // from class: sg.bigo.ads.common.c.1
        @Override // java.lang.Runnable
        public final void run() {
            AbstractC9028c.this.m30263q();
        }
    };

    /* renamed from: c */
    public boolean f26128c = false;

    /* renamed from: d */
    protected boolean f26129d = false;

    public AbstractC9028c(Context context) {
        this.f26127b = context;
    }

    /* renamed from: r */
    private void m30259r() {
        this.f26128c = true;
        C9080a.m30531a(0, 3, mo29441b(), "onDataSaved, ".concat(String.valueOf(this)));
    }

    /* renamed from: a */
    protected abstract String mo29439a();

    /* renamed from: a */
    public final void m30260a(long j2) {
        C9060c.m30441a(this.f26126a);
        if (j2 <= 0) {
            C9060c.m30439a(1, this.f26126a);
        } else {
            C9060c.m30440a(1, this.f26126a, j2);
        }
    }

    /* renamed from: b */
    protected abstract String mo29441b();

    /* renamed from: o */
    protected void mo30261o() {
        this.f26128c = true;
        C9080a.m30531a(0, 3, mo29441b(), "onDataLoaded, ".concat(String.valueOf(this)));
    }

    /* renamed from: p */
    public final synchronized void m30262p() {
        ByteArrayInputStream byteArrayInputStream = null;
        try {
            try {
                File file = new File(C9077j.m30514a(), mo29439a());
                this.f26129d = file.exists();
                byte[] m30741b = C9122g.m30741b(file);
                if (m30741b == null) {
                    C9080a.m30531a(0, 4, mo29441b(), "data file not exist");
                    mo30261o();
                    return;
                }
                byte[] m30768b = C9130o.m30768b(m30741b);
                if (m30768b == null) {
                    C9080a.m30532a(0, mo29441b(), "data decrypt failed length=" + m30741b.length);
                    file.delete();
                    mo30261o();
                    return;
                }
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(m30768b);
                try {
                    int available = byteArrayInputStream2.available();
                    byte[] bArr = new byte[available];
                    byteArrayInputStream2.read(bArr);
                    Parcel obtain = Parcel.obtain();
                    obtain.unmarshall(bArr, 0, available);
                    obtain.setDataPosition(0);
                    mo29442b(obtain);
                    try {
                        byteArrayInputStream2.close();
                    } catch (IOException unused) {
                        C9080a.m30531a(0, 5, mo29441b(), "close data input stream failed");
                    }
                    mo30261o();
                } catch (Exception unused2) {
                    byteArrayInputStream = byteArrayInputStream2;
                    C9080a.m30531a(0, 5, mo29441b(), "DataFile load failed");
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException unused3) {
                            C9080a.m30531a(0, 5, mo29441b(), "close data input stream failed");
                        }
                    }
                    mo30261o();
                } catch (Throwable th) {
                    th = th;
                    byteArrayInputStream = byteArrayInputStream2;
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException unused4) {
                            C9080a.m30531a(0, 5, mo29441b(), "close data input stream failed");
                        }
                    }
                    mo30261o();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception unused5) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:20|(2:22|(2:24|(2:26|27))(2:28|(2:30|27)))|(2:31|32)|(4:34|35|(1:39)|41)|42|43|44|45|46|47|48) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0136, code lost:
    
        sg.bigo.ads.common.p470k.C9080a.m30531a(0, 5, mo29441b(), "close output stream failed");
     */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void m30263q() {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.common.AbstractC9028c.m30263q():void");
    }
}
