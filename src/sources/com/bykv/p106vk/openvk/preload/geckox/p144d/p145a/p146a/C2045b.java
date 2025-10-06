package com.bykv.p106vk.openvk.preload.geckox.p144d.p145a.p146a;

import android.net.Uri;
import android.text.TextUtils;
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

/* compiled from: DownloadFullSingleFileInterceptor.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.d.a.a.b */
/* loaded from: classes.dex */
public class C2045b extends AbstractC2007d<Pair<Uri, UpdatePackage>, Pair<InterfaceC2034a, UpdatePackage>> {

    /* renamed from: g */
    private C2031b f6654g;

    /* renamed from: h */
    private File f6655h;

    /* renamed from: a */
    public static String m10992a(UpdatePackage updatePackage, String str) {
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("url empty, channel:" + updatePackage.getChannel());
        }
        int lastIndexOf = str.lastIndexOf("/");
        if (lastIndexOf == -1) {
            throw new RuntimeException("url path illegal, url:".concat(String.valueOf(str)));
        }
        String substring = str.substring(lastIndexOf + 1);
        if (TextUtils.isEmpty(substring)) {
            throw new RuntimeException("url path illegal, url:".concat(String.valueOf(str)));
        }
        return substring;
    }

    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d
    /* renamed from: a */
    public final void mo10928a(Object... objArr) {
        super.mo10928a(objArr);
        this.f6654g = (C2031b) objArr[0];
        this.f6655h = (File) objArr[1];
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public Object mo10913a(InterfaceC2003b<Pair<InterfaceC2034a, UpdatePackage>> interfaceC2003b, Pair<Uri, UpdatePackage> pair) throws Throwable {
        C2081b.m11022a("gecko-debug-tag", "start download full single file channel:", ((UpdatePackage) pair.second).getChannel());
        UpdatePackage updatePackage = (UpdatePackage) pair.second;
        String uri = ((Uri) pair.first).toString();
        long length = updatePackage.getFullPackage().getLength();
        File file = new File(this.f6655h, updatePackage.getAccessKey() + File.separator + updatePackage.getChannel() + File.separator + updatePackage.getVersion() + "--updating");
        file.mkdirs();
        StringBuilder sb = new StringBuilder("res");
        sb.append(File.separator);
        sb.append(m10992a(updatePackage, uri));
        InterfaceC2034a m10976a = C2035a.m10976a(new File(file, sb.toString()), length);
        try {
            try {
                this.f6654g.f6602f.downloadFile(uri, length, new BufferOutputStream(m10976a));
                try {
                    return interfaceC2003b.mo10917a((InterfaceC2003b<Pair<InterfaceC2034a, UpdatePackage>>) new Pair<>(m10976a, updatePackage));
                } catch (Exception e2) {
                    throw e2;
                }
            } catch (Throwable th) {
                m10976a.mo10974e();
                throw new C2032a("download full single file failed! url:" + uri + ", channel:" + updatePackage.getChannel() + ", pkg id:" + updatePackage.getFullPackage().getId() + ", caused by:" + th.getMessage(), th);
            }
        } finally {
            try {
                m10976a.mo10974e();
            } catch (Exception e3) {
                C2081b.m11021a("gecko-debug-tag", "DownloadFullSingleFile-release:", e3);
            }
        }
    }
}
