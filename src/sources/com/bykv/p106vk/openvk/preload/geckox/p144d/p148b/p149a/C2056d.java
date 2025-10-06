package com.bykv.p106vk.openvk.preload.geckox.p144d.p148b.p149a;

import android.util.Pair;
import com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a;
import com.bykv.p106vk.openvk.preload.geckox.buffer.stream.C2038a;
import com.bykv.p106vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p106vk.openvk.preload.geckox.p155h.C2081b;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2095c;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2103k;
import com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d;
import com.bykv.p106vk.openvk.preload.p135b.InterfaceC2003b;
import java.io.File;

/* compiled from: UnzipFullZipInterceptor.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.d.b.a.d */
/* loaded from: classes.dex */
public class C2056d extends AbstractC2007d<Pair<InterfaceC2034a, UpdatePackage>, Pair<File, UpdatePackage>> {
    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo10913a(InterfaceC2003b<Pair<File, UpdatePackage>> interfaceC2003b, Pair<InterfaceC2034a, UpdatePackage> pair) throws Throwable {
        return a2(interfaceC2003b, pair);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static Object a2(InterfaceC2003b<Pair<File, UpdatePackage>> interfaceC2003b, Pair<InterfaceC2034a, UpdatePackage> pair) throws Throwable {
        C2081b.m11022a("gecko-debug-tag", "start unzip full zip file, channel:", ((UpdatePackage) pair.second).getChannel());
        InterfaceC2034a interfaceC2034a = (InterfaceC2034a) pair.first;
        interfaceC2034a.mo10971b(0L);
        UpdatePackage updatePackage = (UpdatePackage) pair.second;
        File parentFile = interfaceC2034a.mo10975f().getParentFile();
        try {
            C2103k.m11071a(new C2038a(interfaceC2034a), parentFile.getAbsolutePath(), updatePackage.getChannel());
            interfaceC2034a.mo10965a();
            File file = new File(parentFile, "res");
            C2095c.m11060a(file);
            if (!new File(parentFile, updatePackage.getChannel()).renameTo(file)) {
                throw new RuntimeException("rename unziped full zip file failed:" + parentFile.getAbsolutePath() + ", dest:" + file.getAbsolutePath() + ", exist?" + file.exists());
            }
            return interfaceC2003b.mo10917a((InterfaceC2003b<Pair<File, UpdatePackage>>) new Pair<>(interfaceC2034a.mo10975f(), updatePackage));
        } catch (Exception e2) {
            throw new RuntimeException("unzip full zip file failed, channel:" + updatePackage.getChannel() + ", pkg id:" + updatePackage.getFullPackage().getId() + ", dir:" + parentFile.getAbsolutePath() + ", caused by:" + e2.getMessage(), e2);
        }
    }
}
