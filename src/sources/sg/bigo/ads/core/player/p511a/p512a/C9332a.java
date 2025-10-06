package sg.bigo.ads.core.player.p511a.p512a;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import sg.bigo.ads.common.p461d.C9039a;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9121f;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.core.player.p511a.InterfaceC9331a;

/* renamed from: sg.bigo.ads.core.player.a.a.a */
/* loaded from: classes4.dex */
public final class C9332a implements InterfaceC9331a {

    /* renamed from: a */
    public File f27801a;

    /* renamed from: b */
    public C9039a f27802b;

    /* renamed from: c */
    private RandomAccessFile f27803c;

    public C9332a(C9039a c9039a) {
        try {
            this.f27802b = c9039a;
            File file = new File(c9039a.m30301a());
            this.f27801a = file;
            this.f27801a = file.exists() ? this.f27801a : new File(this.f27801a.getParentFile(), C9121f.m30734c(this.f27801a.getName()));
            this.f27803c = new RandomAccessFile(this.f27801a, "r");
        } catch (IOException e2) {
            C9080a.m30532a(0, "ProxyCache", "Error using file " + this.f27801a + " as disc cache, error message is : " + e2.toString());
        }
    }

    @Override // sg.bigo.ads.core.player.p511a.InterfaceC9331a
    /* renamed from: a */
    public final synchronized int mo31523a(byte[] bArr, long j2) {
        int i2;
        i2 = 0;
        try {
            this.f27803c.seek(j2);
            i2 = this.f27803c.read(bArr, 0, 8192);
        } catch (IOException e2) {
            C9080a.m30532a(0, "ProxyCache", "Error reading 8192 bytes with offset " + j2 + " from file[" + mo31524a() + " bytes] to buffer[" + bArr.length + " bytes], error message is : " + e2.toString());
        }
        return i2;
    }

    @Override // sg.bigo.ads.core.player.p511a.InterfaceC9331a
    /* renamed from: a */
    public final synchronized long mo31524a() {
        long j2;
        try {
            j2 = this.f27803c.length();
        } catch (IOException e2) {
            C9252a.m31116a(3005, 10112, e2.toString());
            C9080a.m30532a(0, "ProxyCache", "Error reading length of file " + this.f27801a + ", error message is : " + e2.toString());
            j2 = 0;
        }
        return j2;
    }

    @Override // sg.bigo.ads.core.player.p511a.InterfaceC9331a
    /* renamed from: b */
    public final synchronized void mo31525b() {
        try {
            this.f27803c.close();
        } catch (IOException e2) {
            C9080a.m30532a(0, "ProxyCache", "Error closing file " + this.f27801a + ", error message is : " + e2.toString());
        }
    }

    @Override // sg.bigo.ads.core.player.p511a.InterfaceC9331a
    /* renamed from: c */
    public final synchronized boolean mo31526c() {
        return this.f27802b.m30302b();
    }
}
