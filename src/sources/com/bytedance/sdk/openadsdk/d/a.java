package com.bytedance.sdk.openadsdk.d;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import com.bytedance.sdk.component.b.a.e;
import com.bytedance.sdk.component.b.a.f;
import com.bytedance.sdk.component.b.a.i;
import com.bytedance.sdk.component.b.a.k;
import com.bytedance.sdk.component.b.a.m;
import com.bytedance.sdk.component.b.a.n;
import com.bytedance.sdk.component.b.a.o;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: DefaultNetWork.java */
/* loaded from: classes2.dex */
public class a implements INetWork {

    /* renamed from: a, reason: collision with root package name */
    protected k f7198a = new k.a().a(10, TimeUnit.SECONDS).b(10, TimeUnit.SECONDS).c(10, TimeUnit.SECONDS).a();

    /* renamed from: b, reason: collision with root package name */
    protected k f7199b = new k.a().a(10, TimeUnit.SECONDS).b(30, TimeUnit.SECONDS).c(30, TimeUnit.SECONDS).a();

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doGet(String str) throws Exception {
        o a2 = this.f7198a.a(new m.a().a().a(str).b()).a();
        return new Response(a(a2.g()), a2.c() == 200 ? a2.f().b() : null, a2.c(), a2.e());
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doPost(String str, List<Pair<String, String>> list) throws Exception {
        e.a aVar = new e.a();
        if (list != null) {
            for (Pair<String, String> pair : list) {
                aVar.a((String) pair.first, (String) pair.second);
            }
        }
        o a2 = this.f7198a.a(new m.a().a(str).a((n) aVar.a()).b()).a();
        return new Response(a(a2.g()), a2.c() == 200 ? a2.f().b() : null, a2.c(), a2.e());
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doPost(String str, String str2) throws Exception {
        o a2 = this.f7198a.a(new m.a().a(str).a(n.a(i.a("application/json; charset=utf-8"), str2)).b()).a();
        return new Response(a(a2.g()), a2.c() == 200 ? a2.f().b() : null, a2.c(), a2.e());
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0079: MOVE (r7 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:32:0x0079 */
    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public void downloadFile(String str, long j2, BufferOutputStream bufferOutputStream) throws Exception {
        Closeable closeable;
        Exception e2;
        int c2;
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
                o a2 = this.f7199b.a(new m.a().a().a(str).b()).a();
                c2 = a2.c();
                try {
                    bufferedInputStream = new BufferedInputStream(a2.f().c());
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
                i2 = c2;
                throw new RuntimeException("downloadFile failed, code: " + i2 + ", url:" + str + ", caused by:" + e2.getMessage(), e2);
            }
        } catch (Throwable th2) {
            th = th2;
            CloseableUtils.close(closeable2);
            throw th;
        }
    }

    private Map<String, String> a(f fVar) {
        if (fVar == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < fVar.a(); i2++) {
            hashMap.put(fVar.a(i2), fVar.b(i2));
        }
        return hashMap;
    }
}
