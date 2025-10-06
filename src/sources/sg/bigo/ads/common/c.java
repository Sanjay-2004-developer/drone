package sg.bigo.ads.common;

import android.content.Context;
import android.os.Parcel;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import sg.bigo.ads.common.utils.o;

/* loaded from: classes4.dex */
public abstract class c implements d {

    /* renamed from: b, reason: collision with root package name */
    public final Context f18355b;

    /* renamed from: a, reason: collision with root package name */
    private final Runnable f18354a = new Runnable() { // from class: sg.bigo.ads.common.c.1
        @Override // java.lang.Runnable
        public final void run() {
            c.this.q();
        }
    };

    /* renamed from: c, reason: collision with root package name */
    public boolean f18356c = false;

    /* renamed from: d, reason: collision with root package name */
    protected boolean f18357d = false;

    public c(Context context) {
        this.f18355b = context;
    }

    private void r() {
        this.f18356c = true;
        sg.bigo.ads.common.k.a.a(0, 3, b(), "onDataSaved, ".concat(String.valueOf(this)));
    }

    protected abstract String a();

    public final void a(long j2) {
        sg.bigo.ads.common.f.c.a(this.f18354a);
        if (j2 <= 0) {
            sg.bigo.ads.common.f.c.a(1, this.f18354a);
        } else {
            sg.bigo.ads.common.f.c.a(1, this.f18354a, j2);
        }
    }

    protected abstract String b();

    protected void o() {
        this.f18356c = true;
        sg.bigo.ads.common.k.a.a(0, 3, b(), "onDataLoaded, ".concat(String.valueOf(this)));
    }

    public final synchronized void p() {
        ByteArrayInputStream byteArrayInputStream = null;
        try {
            try {
                File file = new File(j.a(), a());
                this.f18357d = file.exists();
                byte[] b2 = sg.bigo.ads.common.utils.g.b(file);
                if (b2 == null) {
                    sg.bigo.ads.common.k.a.a(0, 4, b(), "data file not exist");
                    o();
                    return;
                }
                byte[] b3 = o.b(b2);
                if (b3 == null) {
                    sg.bigo.ads.common.k.a.a(0, b(), "data decrypt failed length=" + b2.length);
                    file.delete();
                    o();
                    return;
                }
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(b3);
                try {
                    int available = byteArrayInputStream2.available();
                    byte[] bArr = new byte[available];
                    byteArrayInputStream2.read(bArr);
                    Parcel obtain = Parcel.obtain();
                    obtain.unmarshall(bArr, 0, available);
                    obtain.setDataPosition(0);
                    b(obtain);
                    try {
                        byteArrayInputStream2.close();
                    } catch (IOException unused) {
                        sg.bigo.ads.common.k.a.a(0, 5, b(), "close data input stream failed");
                    }
                    o();
                } catch (Exception unused2) {
                    byteArrayInputStream = byteArrayInputStream2;
                    sg.bigo.ads.common.k.a.a(0, 5, b(), "DataFile load failed");
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException unused3) {
                            sg.bigo.ads.common.k.a.a(0, 5, b(), "close data input stream failed");
                        }
                    }
                    o();
                } catch (Throwable th) {
                    th = th;
                    byteArrayInputStream = byteArrayInputStream2;
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException unused4) {
                            sg.bigo.ads.common.k.a.a(0, 5, b(), "close data input stream failed");
                        }
                    }
                    o();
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
    
        sg.bigo.ads.common.k.a.a(0, 5, b(), "close output stream failed");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void q() {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.common.c.q():void");
    }
}
