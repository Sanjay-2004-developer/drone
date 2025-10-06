package sg.bigo.ads.core.player.a.a;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import sg.bigo.ads.common.utils.f;

/* loaded from: classes4.dex */
public final class a implements sg.bigo.ads.core.player.a.a {

    /* renamed from: a, reason: collision with root package name */
    public File f19915a;

    /* renamed from: b, reason: collision with root package name */
    public sg.bigo.ads.common.d.a f19916b;

    /* renamed from: c, reason: collision with root package name */
    private RandomAccessFile f19917c;

    public a(sg.bigo.ads.common.d.a aVar) {
        try {
            this.f19916b = aVar;
            File file = new File(aVar.a());
            this.f19915a = file;
            this.f19915a = file.exists() ? this.f19915a : new File(this.f19915a.getParentFile(), f.c(this.f19915a.getName()));
            this.f19917c = new RandomAccessFile(this.f19915a, "r");
        } catch (IOException e2) {
            sg.bigo.ads.common.k.a.a(0, "ProxyCache", "Error using file " + this.f19915a + " as disc cache, error message is : " + e2.toString());
        }
    }

    @Override // sg.bigo.ads.core.player.a.a
    public final synchronized int a(byte[] bArr, long j2) {
        int i2;
        i2 = 0;
        try {
            this.f19917c.seek(j2);
            i2 = this.f19917c.read(bArr, 0, 8192);
        } catch (IOException e2) {
            sg.bigo.ads.common.k.a.a(0, "ProxyCache", "Error reading 8192 bytes with offset " + j2 + " from file[" + a() + " bytes] to buffer[" + bArr.length + " bytes], error message is : " + e2.toString());
        }
        return i2;
    }

    @Override // sg.bigo.ads.core.player.a.a
    public final synchronized long a() {
        long j2;
        try {
            j2 = this.f19917c.length();
        } catch (IOException e2) {
            sg.bigo.ads.core.d.a.a(3005, 10112, e2.toString());
            sg.bigo.ads.common.k.a.a(0, "ProxyCache", "Error reading length of file " + this.f19915a + ", error message is : " + e2.toString());
            j2 = 0;
        }
        return j2;
    }

    @Override // sg.bigo.ads.core.player.a.a
    public final synchronized void b() {
        try {
            this.f19917c.close();
        } catch (IOException e2) {
            sg.bigo.ads.common.k.a.a(0, "ProxyCache", "Error closing file " + this.f19915a + ", error message is : " + e2.toString());
        }
    }

    @Override // sg.bigo.ads.core.player.a.a
    public final synchronized boolean c() {
        return this.f19916b.b();
    }
}
