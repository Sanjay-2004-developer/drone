package com.bytedance.sdk.openadsdk.p257d;

import android.util.Pair;
import com.bykv.p106vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.p106vk.openvk.preload.geckox.net.INetWork;
import com.bykv.p106vk.openvk.preload.geckox.net.Response;
import com.bykv.p106vk.openvk.preload.geckox.utils.CloseableUtils;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2340k;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2342m;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2344o;
import com.bytedance.sdk.component.p173b.p174a.C2334e;
import com.bytedance.sdk.component.p173b.p174a.C2335f;
import com.bytedance.sdk.component.p173b.p174a.C2338i;
import com.bytedance.sdk.component.p173b.p174a.C2343n;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: DefaultNetWork.java */
/* renamed from: com.bytedance.sdk.openadsdk.d.a */
/* loaded from: classes2.dex */
public class C3049a implements INetWork {

    /* renamed from: a */
    protected AbstractC2340k f12477a = new AbstractC2340k.a().m12433a(10, TimeUnit.SECONDS).m12438b(10, TimeUnit.SECONDS).m12439c(10, TimeUnit.SECONDS).m12437a();

    /* renamed from: b */
    protected AbstractC2340k f12478b = new AbstractC2340k.a().m12433a(10, TimeUnit.SECONDS).m12438b(30, TimeUnit.SECONDS).m12439c(30, TimeUnit.SECONDS).m12437a();

    @Override // com.bykv.p106vk.openvk.preload.geckox.net.INetWork
    public Response doGet(String str) throws Exception {
        AbstractC2344o mo12309a = this.f12477a.mo12316a(new AbstractC2342m.a().m12449a().m12454a(str).m12457b()).mo12309a();
        return new Response(m17627a(mo12309a.mo12331g()), mo12309a.mo12327c() == 200 ? mo12309a.mo12330f().mo12335b() : null, mo12309a.mo12327c(), mo12309a.mo12329e());
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.net.INetWork
    public Response doPost(String str, List<Pair<String, String>> list) throws Exception {
        C2334e.a aVar = new C2334e.a();
        if (list != null) {
            for (Pair<String, String> pair : list) {
                aVar.m12387a((String) pair.first, (String) pair.second);
            }
        }
        AbstractC2344o mo12309a = this.f12477a.mo12316a(new AbstractC2342m.a().m12454a(str).m12452a((C2343n) aVar.m12388a()).m12457b()).mo12309a();
        return new Response(m17627a(mo12309a.mo12331g()), mo12309a.mo12327c() == 200 ? mo12309a.mo12330f().mo12335b() : null, mo12309a.mo12327c(), mo12309a.mo12329e());
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.net.INetWork
    public Response doPost(String str, String str2) throws Exception {
        AbstractC2344o mo12309a = this.f12477a.mo12316a(new AbstractC2342m.a().m12454a(str).m12452a(C2343n.m12458a(C2338i.m12429a("application/json; charset=utf-8"), str2)).m12457b()).mo12309a();
        return new Response(m17627a(mo12309a.mo12331g()), mo12309a.mo12327c() == 200 ? mo12309a.mo12330f().mo12335b() : null, mo12309a.mo12327c(), mo12309a.mo12329e());
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0079: MOVE (r7 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:32:0x0079 */
    @Override // com.bykv.p106vk.openvk.preload.geckox.net.INetWork
    public void downloadFile(String str, long j2, BufferOutputStream bufferOutputStream) throws Exception {
        Closeable closeable;
        Exception e2;
        int mo12327c;
        BufferedInputStream bufferedInputStream;
        Closeable closeable2 = null;
        int i2 = 0;
        try {
        } catch (Throwable th) {
            th = th;
            closeable2 = closeable;
        }
        try {
            try {
                AbstractC2344o mo12309a = this.f12478b.mo12316a(new AbstractC2342m.a().m12449a().m12454a(str).m12457b()).mo12309a();
                mo12327c = mo12309a.mo12327c();
                try {
                    bufferedInputStream = new BufferedInputStream(mo12309a.mo12330f().mo12336c());
                } catch (Exception e3) {
                    e2 = e3;
                }
            } catch (Exception e4) {
                e2 = e4;
            }
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int read = bufferedInputStream.read(bArr, 0, 2048);
                    if (read != -1) {
                        bufferOutputStream.write(bArr, 0, read);
                    } else {
                        CloseableUtils.close(bufferedInputStream);
                        return;
                    }
                }
            } catch (Exception e5) {
                e2 = e5;
                i2 = mo12327c;
                throw new RuntimeException("downloadFile failed, code: " + i2 + ", url:" + str + ", caused by:" + e2.getMessage(), e2);
            }
        } catch (Throwable th2) {
            th = th2;
            CloseableUtils.close(closeable2);
            throw th;
        }
    }

    /* renamed from: a */
    private Map<String, String> m17627a(C2335f c2335f) {
        if (c2335f == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < c2335f.m12389a(); i2++) {
            hashMap.put(c2335f.m12390a(i2), c2335f.m12391b(i2));
        }
        return hashMap;
    }
}
