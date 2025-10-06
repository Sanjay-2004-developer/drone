package com.bykv.p106vk.openvk.preload.geckox.p144d.p148b.p149a;

import android.net.Uri;
import android.util.Pair;
import com.bykv.p106vk.openvk.preload.geckox.C2031b;
import com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a;
import com.bykv.p106vk.openvk.preload.geckox.buffer.p142a.C2035a;
import com.bykv.p106vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.p106vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p106vk.openvk.preload.geckox.p141b.C2032a;
import com.bykv.p106vk.openvk.preload.geckox.p155h.C2081b;
import com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d;
import com.bykv.p106vk.openvk.preload.p135b.InterfaceC2003b;
import java.io.File;

/* compiled from: DownloadFullZipInterceptor.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.d.b.a.b */
/* loaded from: classes.dex */
public class C2054b extends AbstractC2007d<Pair<Uri, UpdatePackage>, Pair<InterfaceC2034a, UpdatePackage>> {

    /* renamed from: g */
    private C2031b f6659g;

    /* renamed from: h */
    private File f6660h;

    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d
    /* renamed from: a */
    public final void mo10928a(Object... objArr) {
        super.mo10928a(objArr);
        this.f6659g = (C2031b) objArr[0];
        this.f6660h = (File) objArr[1];
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public Object mo10913a(InterfaceC2003b<Pair<InterfaceC2034a, UpdatePackage>> interfaceC2003b, Pair<Uri, UpdatePackage> pair) throws Throwable {
        C2081b.m11022a("gecko-debug-tag", "start download full zip file, channel:", ((UpdatePackage) pair.second).getChannel());
        UpdatePackage updatePackage = (UpdatePackage) pair.second;
        String uri = ((Uri) pair.first).toString();
        long length = updatePackage.getFullPackage().getLength();
        File file = new File(this.f6660h, updatePackage.getAccessKey() + File.separator + updatePackage.getChannel() + File.separator + updatePackage.getVersion() + "--updating");
        file.mkdirs();
        InterfaceC2034a m10976a = C2035a.m10976a(new File(file, "res.zip"), length);
        try {
            this.f6659g.f6602f.downloadFile(uri, length, new BufferOutputStream(m10976a));
            try {
                return interfaceC2003b.mo10917a((InterfaceC2003b<Pair<InterfaceC2034a, UpdatePackage>>) new Pair<>(m10976a, updatePackage));
            } finally {
                m10976a.mo10974e();
            }
        } catch (Throwable th) {
            m10976a.mo10974e();
            throw new C2032a("download full zip file failed, url:" + uri + ", channel:" + updatePackage.getChannel() + ", pkg id:" + updatePackage.getFullPackage().getId() + ", caused by:" + th.getMessage(), th);
        }
    }
}
