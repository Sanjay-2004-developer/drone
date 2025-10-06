package com.bykv.p106vk.openvk.preload.geckox.p144d.p148b.p150b;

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

/* compiled from: UnZipMergedZipInterceptor.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.d.b.b.f */
/* loaded from: classes.dex */
public class C2062f extends AbstractC2007d<Pair<InterfaceC2034a, UpdatePackage>, Pair<File, UpdatePackage>> {
    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo10913a(InterfaceC2003b<Pair<File, UpdatePackage>> interfaceC2003b, Pair<InterfaceC2034a, UpdatePackage> pair) throws Throwable {
        return a2(interfaceC2003b, pair);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static Object a2(InterfaceC2003b<Pair<File, UpdatePackage>> interfaceC2003b, Pair<InterfaceC2034a, UpdatePackage> pair) throws Throwable {
        C2081b.m11022a("gecko-debug-tag", "start unzip merged zip file, channel:", ((UpdatePackage) pair.second).getChannel());
        InterfaceC2034a interfaceC2034a = (InterfaceC2034a) pair.first;
        UpdatePackage updatePackage = (UpdatePackage) pair.second;
        interfaceC2034a.mo10971b(0L);
        File parentFile = interfaceC2034a.mo10975f().getParentFile();
        try {
            C2103k.m11071a(new C2038a(interfaceC2034a), parentFile.getAbsolutePath(), updatePackage.getChannel());
            interfaceC2034a.mo10965a();
            File file = new File(parentFile, "res");
            C2095c.m11060a(file);
            if (!new File(parentFile, updatePackage.getChannel()).renameTo(file)) {
                throw new RuntimeException("rename unzip merged zip file failed:" + parentFile.getAbsolutePath());
            }
            return interfaceC2003b.mo10917a((InterfaceC2003b<Pair<File, UpdatePackage>>) new Pair<>(interfaceC2034a.mo10975f(), updatePackage));
        } catch (Exception e2) {
            throw new RuntimeException("unzip merged zip file failed, channel:" + updatePackage.getChannel() + ", pkg id:" + updatePackage.getPatch().getId() + e2.getMessage(), e2);
        }
    }
}
