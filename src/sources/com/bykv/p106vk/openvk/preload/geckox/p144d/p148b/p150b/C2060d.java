package com.bykv.p106vk.openvk.preload.geckox.p144d.p148b.p150b;

import android.util.Pair;
import com.bykv.p106vk.openvk.preload.geckox.C2031b;
import com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a;
import com.bykv.p106vk.openvk.preload.geckox.buffer.p142a.C2035a;
import com.bykv.p106vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p106vk.openvk.preload.geckox.p155h.C2081b;
import com.bykv.p106vk.openvk.preload.geckox.utils.BsPatch;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2095c;
import com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d;
import com.bykv.p106vk.openvk.preload.p135b.InterfaceC2003b;
import java.io.File;

/* compiled from: MergePatchZipInterceptor.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.d.b.b.d */
/* loaded from: classes.dex */
public class C2060d extends AbstractC2007d<Pair<InterfaceC2034a, UpdatePackage>, Pair<InterfaceC2034a, UpdatePackage>> {

    /* renamed from: g */
    private C2031b f6663g;

    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo10913a(InterfaceC2003b<Pair<InterfaceC2034a, UpdatePackage>> interfaceC2003b, Pair<InterfaceC2034a, UpdatePackage> pair) throws Throwable {
        return a2(interfaceC2003b, pair);
    }

    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d
    /* renamed from: a */
    public final void mo10928a(Object... objArr) {
        super.mo10928a(objArr);
        this.f6663g = (C2031b) objArr[0];
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static Object a2(InterfaceC2003b<Pair<InterfaceC2034a, UpdatePackage>> interfaceC2003b, Pair<InterfaceC2034a, UpdatePackage> pair) throws Throwable {
        C2081b.m11022a("gecko-debug-tag", "start merge patch zip file, channel:", ((UpdatePackage) pair.second).getChannel());
        InterfaceC2034a interfaceC2034a = (InterfaceC2034a) pair.first;
        File mo10975f = interfaceC2034a.mo10975f();
        interfaceC2034a.mo10965a();
        interfaceC2034a.mo10974e();
        File parentFile = mo10975f.getParentFile().getParentFile();
        UpdatePackage updatePackage = (UpdatePackage) pair.second;
        File file = new File(parentFile, updatePackage.getLocalVersion() + File.separator + "res.zip");
        File file2 = new File(mo10975f.getParentFile(), "res.zip");
        C2095c.m11060a(file2);
        try {
            try {
                BsPatch.m11044a(file, mo10975f, file2.getParentFile(), file2.getName());
                C2095c.m11060a(mo10975f);
                InterfaceC2034a m10976a = C2035a.m10976a(file2, file2.length());
                try {
                    return interfaceC2003b.mo10917a((InterfaceC2003b<Pair<InterfaceC2034a, UpdatePackage>>) new Pair<>(m10976a, updatePackage));
                } finally {
                    m10976a.mo10974e();
                }
            } catch (Exception e2) {
                throw new RuntimeException("merged patch zip file failed, channel：" + updatePackage.getChannel() + ", pkg id:" + updatePackage.getPatch().getId() + ", caused by:" + e2.getMessage(), e2);
            }
        } catch (Throwable th) {
            C2095c.m11060a(mo10975f);
            throw th;
        }
    }
}
